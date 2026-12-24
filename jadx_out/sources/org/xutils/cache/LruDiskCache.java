package org.xutils.cache;

import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import org.xutils.C1821x;
import org.xutils.DbManager;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.FileUtil;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.common.util.MD5;
import org.xutils.common.util.ProcessLock;
import org.xutils.config.DbConfigs;
import org.xutils.p010db.sqlite.WhereBuilder;
import org.xutils.p011ex.DbException;
import org.xutils.p011ex.FileLockedException;

/* JADX INFO: loaded from: classes51.dex */
public final class LruDiskCache {
    private static final String CACHE_DIR_NAME = "xUtils_cache";
    private static final HashMap<String, LruDiskCache> DISK_CACHE_MAP = new HashMap<>(5);
    private static final int LIMIT_COUNT = 5000;
    private static final long LIMIT_SIZE = 104857600;
    private static final int LOCK_WAIT = 3000;
    private static final String TEMP_FILE_SUFFIX = ".tmp";
    private static final long TRIM_TIME_SPAN = 1000;
    private boolean available;
    private File cacheDir;
    private long diskCacheSize = 104857600;
    private final Executor trimExecutor = new PriorityExecutor(1, true);
    private long lastTrimTime = 0;
    private final DbManager cacheDb = C1821x.getDb(DbConfigs.HTTP.getConfig());

    public static synchronized LruDiskCache getDiskCache(String dirName) {
        LruDiskCache cache;
        if (TextUtils.isEmpty(dirName)) {
            dirName = "xUtils_cache";
        }
        cache = DISK_CACHE_MAP.get(dirName);
        if (cache == null) {
            cache = new LruDiskCache(dirName);
            DISK_CACHE_MAP.put(dirName, cache);
        }
        return cache;
    }

    private LruDiskCache(String dirName) {
        this.available = false;
        this.cacheDir = FileUtil.getCacheDir(dirName);
        if (this.cacheDir != null && (this.cacheDir.exists() || this.cacheDir.mkdirs())) {
            this.available = true;
        }
        deleteNoIndexFiles();
    }

    public LruDiskCache setMaxSize(long maxSize) {
        if (maxSize > 0) {
            long diskFreeSize = FileUtil.getDiskAvailableSize();
            if (diskFreeSize > maxSize) {
                this.diskCacheSize = maxSize;
            } else {
                this.diskCacheSize = diskFreeSize;
            }
        }
        return this;
    }

    public DiskCacheEntity get(String key) {
        if (!this.available || TextUtils.isEmpty(key)) {
            return null;
        }
        DiskCacheEntity result = null;
        try {
            result = (DiskCacheEntity) this.cacheDb.selector(DiskCacheEntity.class).where("key", "=", key).findFirst();
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
        }
        if (result == null) {
            return result;
        }
        if (result.getExpires() < System.currentTimeMillis()) {
            return null;
        }
        DiskCacheEntity finalResult = result;
        this.trimExecutor.execute(new RunnableC17911(finalResult));
        return result;
    }

    /* JADX INFO: renamed from: org.xutils.cache.LruDiskCache$1 */
    class RunnableC17911 implements Runnable {
        final /* synthetic */ DiskCacheEntity val$finalResult;

        RunnableC17911(DiskCacheEntity diskCacheEntity) {
            this.val$finalResult = diskCacheEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$finalResult.setHits(this.val$finalResult.getHits() + 1);
            this.val$finalResult.setLastAccess(System.currentTimeMillis());
            try {
                LruDiskCache.this.cacheDb.update(this.val$finalResult, "hits", "lastAccess");
            } catch (Throwable ex) {
                LogUtil.m1254e(ex.getMessage(), ex);
            }
        }
    }

    public void put(DiskCacheEntity entity) {
        if (this.available && entity != null && !TextUtils.isEmpty(entity.getTextContent()) && entity.getExpires() >= System.currentTimeMillis()) {
            try {
                this.cacheDb.replace(entity);
            } catch (DbException ex) {
                LogUtil.m1254e(ex.getMessage(), ex);
            }
            trimSize();
        }
    }

    public DiskCacheFile getDiskCacheFile(String key) throws InterruptedException {
        DiskCacheEntity entity;
        ProcessLock processLock;
        if (!this.available || TextUtils.isEmpty(key) || (entity = get(key)) == null || !new File(entity.getPath()).exists() || (processLock = ProcessLock.tryLock(entity.getPath(), false, 3000L)) == null || !processLock.isValid()) {
            return null;
        }
        DiskCacheFile result = new DiskCacheFile(entity, entity.getPath(), processLock);
        if (!result.exists()) {
            try {
                this.cacheDb.delete(entity);
            } catch (DbException ex) {
                LogUtil.m1254e(ex.getMessage(), ex);
            }
            return null;
        }
        return result;
    }

    public DiskCacheFile createDiskCacheFile(DiskCacheEntity entity) throws IOException {
        if (!this.available || entity == null) {
            return null;
        }
        entity.setPath(new File(this.cacheDir, MD5.md5(entity.getKey())).getAbsolutePath());
        String tempFilePath = entity.getPath() + ".tmp";
        ProcessLock processLock = ProcessLock.tryLock(tempFilePath, true);
        if (processLock != null && processLock.isValid()) {
            DiskCacheFile result = new DiskCacheFile(entity, tempFilePath, processLock);
            if (!result.getParentFile().exists()) {
                result.mkdirs();
                return result;
            }
            return result;
        }
        throw new FileLockedException(entity.getPath());
    }

    public void clearCacheFiles() {
        IOUtil.deleteFileOrDir(this.cacheDir);
    }

    DiskCacheFile commitDiskCacheFile(DiskCacheFile cacheFile) throws Throwable {
        if (cacheFile != null && cacheFile.length() < 1) {
            IOUtil.closeQuietly(cacheFile);
            return null;
        }
        if (!this.available || cacheFile == null) {
            return null;
        }
        DiskCacheEntity cacheEntity = cacheFile.cacheEntity;
        if (!cacheFile.getName().endsWith(".tmp")) {
            return cacheFile;
        }
        ProcessLock processLock = null;
        DiskCacheFile destFile = null;
        try {
            try {
                String destPath = cacheEntity.getPath();
                processLock = ProcessLock.tryLock(destPath, true, 3000L);
                if (processLock == null || !processLock.isValid()) {
                    throw new FileLockedException(destPath);
                }
                DiskCacheFile destFile2 = new DiskCacheFile(cacheEntity, destPath, processLock);
                try {
                    if (!cacheFile.renameTo(destFile2)) {
                        throw new IOException("rename:" + cacheFile.getAbsolutePath());
                    }
                    try {
                        this.cacheDb.replace(cacheEntity);
                    } catch (DbException ex) {
                        LogUtil.m1254e(ex.getMessage(), ex);
                    }
                    trimSize();
                    if (destFile2 != null) {
                        IOUtil.closeQuietly(cacheFile);
                        IOUtil.deleteFileOrDir(cacheFile);
                        return destFile2;
                    }
                    IOUtil.closeQuietly(destFile2);
                    IOUtil.closeQuietly(processLock);
                    IOUtil.deleteFileOrDir(destFile2);
                    return cacheFile;
                } catch (InterruptedException e) {
                    ex = e;
                    destFile = destFile2;
                    LogUtil.m1254e(ex.getMessage(), ex);
                    if (cacheFile != null) {
                        IOUtil.closeQuietly(cacheFile);
                        IOUtil.deleteFileOrDir(cacheFile);
                        return cacheFile;
                    }
                    IOUtil.closeQuietly(destFile);
                    IOUtil.closeQuietly(processLock);
                    IOUtil.deleteFileOrDir(destFile);
                    return cacheFile;
                } catch (Throwable th) {
                    th = th;
                    destFile = destFile2;
                    if (0 == 0) {
                        IOUtil.closeQuietly(destFile);
                        IOUtil.closeQuietly(processLock);
                        IOUtil.deleteFileOrDir(destFile);
                    } else {
                        IOUtil.closeQuietly(cacheFile);
                        IOUtil.deleteFileOrDir(cacheFile);
                    }
                    throw th;
                }
            } catch (InterruptedException e2) {
                ex = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: org.xutils.cache.LruDiskCache$2 */
    class RunnableC17922 implements Runnable {
        RunnableC17922() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            List<DiskCacheEntity> rmList;
            if (LruDiskCache.this.available) {
                long current = System.currentTimeMillis();
                if (current - LruDiskCache.this.lastTrimTime >= 1000) {
                    LruDiskCache.this.lastTrimTime = current;
                    LruDiskCache.this.deleteExpiry();
                    try {
                        int count = (int) LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).count();
                        if (count > 5010 && (rmList = LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).orderBy("lastAccess").orderBy("hits").limit(count - 5000).offset(0).findAll()) != null && rmList.size() > 0) {
                            for (DiskCacheEntity entity : rmList) {
                                String path = entity.getPath();
                                if (!TextUtils.isEmpty(path) && LruDiskCache.this.deleteFileWithLock(path) && LruDiskCache.this.deleteFileWithLock(path + ".tmp")) {
                                    LruDiskCache.this.cacheDb.delete(entity);
                                }
                            }
                        }
                    } catch (DbException ex) {
                        LogUtil.m1254e(ex.getMessage(), ex);
                    }
                    while (FileUtil.getFileOrDirSize(LruDiskCache.this.cacheDir) > LruDiskCache.this.diskCacheSize) {
                        try {
                            List<DiskCacheEntity> rmList2 = LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).orderBy("lastAccess").orderBy("hits").limit(10).offset(0).findAll();
                            if (rmList2 != null && rmList2.size() > 0) {
                                for (DiskCacheEntity entity2 : rmList2) {
                                    String path2 = entity2.getPath();
                                    if (!TextUtils.isEmpty(path2) && LruDiskCache.this.deleteFileWithLock(path2) && LruDiskCache.this.deleteFileWithLock(path2 + ".tmp")) {
                                        LruDiskCache.this.cacheDb.delete(entity2);
                                    }
                                }
                            }
                        } catch (DbException ex2) {
                            LogUtil.m1254e(ex2.getMessage(), ex2);
                            return;
                        }
                    }
                }
            }
        }
    }

    private void trimSize() {
        this.trimExecutor.execute(new RunnableC17922());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteExpiry() {
        try {
            WhereBuilder whereBuilder = WhereBuilder.m1267b("expires", "<", Long.valueOf(System.currentTimeMillis()));
            List<DiskCacheEntity> rmList = this.cacheDb.selector(DiskCacheEntity.class).where(whereBuilder).findAll();
            this.cacheDb.delete(DiskCacheEntity.class, whereBuilder);
            if (rmList != null && rmList.size() > 0) {
                for (DiskCacheEntity entity : rmList) {
                    String path = entity.getPath();
                    if (!TextUtils.isEmpty(path)) {
                        deleteFileWithLock(path);
                    }
                }
            }
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
        }
    }

    /* JADX INFO: renamed from: org.xutils.cache.LruDiskCache$3 */
    class RunnableC17933 implements Runnable {
        RunnableC17933() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (LruDiskCache.this.available) {
                try {
                    File[] fileList = LruDiskCache.this.cacheDir.listFiles();
                    if (fileList != null) {
                        for (File file : fileList) {
                            try {
                                long count = LruDiskCache.this.cacheDb.selector(DiskCacheEntity.class).where("path", "=", file.getAbsolutePath()).count();
                                if (count < 1) {
                                    IOUtil.deleteFileOrDir(file);
                                }
                            } catch (Throwable ex) {
                                LogUtil.m1254e(ex.getMessage(), ex);
                            }
                        }
                    }
                } catch (Throwable ex2) {
                    LogUtil.m1254e(ex2.getMessage(), ex2);
                }
            }
        }
    }

    private void deleteNoIndexFiles() {
        this.trimExecutor.execute(new RunnableC17933());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean deleteFileWithLock(String path) {
        ProcessLock processLock = null;
        try {
            processLock = ProcessLock.tryLock(path, true);
            if (processLock != null && processLock.isValid()) {
                File file = new File(path);
                return IOUtil.deleteFileOrDir(file);
            }
            return false;
        } finally {
            IOUtil.closeQuietly(processLock);
        }
    }
}
