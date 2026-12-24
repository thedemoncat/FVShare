package org.xutils.http.loader;

import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Date;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.cache.DiskCacheFile;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.Callback;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.common.util.ProcessLock;
import org.xutils.http.RequestParams;
import org.xutils.http.request.UriRequest;
import org.xutils.p011ex.FileLockedException;
import org.xutils.p011ex.HttpException;

/* JADX INFO: loaded from: classes51.dex */
public class FileLoader extends Loader<File> {
    private static final int CHECK_SIZE = 512;
    private long contentLength;
    private DiskCacheFile diskCacheFile;
    private boolean isAutoRename;
    private boolean isAutoResume;
    private String responseFileName;
    private String saveFilePath;
    private String tempSaveFilePath;

    @Override // org.xutils.http.loader.Loader
    public Loader<File> newInstance() {
        return new FileLoader();
    }

    @Override // org.xutils.http.loader.Loader
    public void setParams(RequestParams params) {
        if (params != null) {
            this.params = params;
            this.isAutoResume = params.isAutoResume();
            this.isAutoRename = params.isAutoRename();
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.http.loader.Loader
    public File load(InputStream in) throws Throwable {
        FileOutputStream fileOutputStream;
        BufferedInputStream bis = null;
        BufferedOutputStream bos = null;
        try {
            File targetFile = new File(this.tempSaveFilePath);
            try {
                if (targetFile.isDirectory()) {
                    IOUtil.deleteFileOrDir(targetFile);
                }
                if (!targetFile.exists()) {
                    File dir = targetFile.getParentFile();
                    if (dir.exists() || dir.mkdirs()) {
                        targetFile.createNewFile();
                    }
                }
                long targetFileLen = targetFile.length();
                if (this.isAutoResume && targetFileLen > 0) {
                    FileInputStream fis = null;
                    long filePos = targetFileLen - 512;
                    try {
                        if (filePos <= 0) {
                            IOUtil.deleteFileOrDir(targetFile);
                            throw new RuntimeException("need retry");
                        }
                        FileInputStream fis2 = new FileInputStream(targetFile);
                        try {
                            byte[] fileCheckBuffer = IOUtil.readBytes(fis2, filePos, 512);
                            byte[] checkBuffer = IOUtil.readBytes(in, 0L, 512);
                            if (!Arrays.equals(checkBuffer, fileCheckBuffer)) {
                                IOUtil.closeQuietly(fis2);
                                IOUtil.deleteFileOrDir(targetFile);
                                throw new RuntimeException("need retry");
                            }
                            this.contentLength -= 512;
                            IOUtil.closeQuietly(fis2);
                        } catch (Throwable th) {
                            th = th;
                            fis = fis2;
                            IOUtil.closeQuietly(fis);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                long current = 0;
                if (this.isAutoResume) {
                    current = targetFileLen;
                    fileOutputStream = new FileOutputStream(targetFile, true);
                } else {
                    fileOutputStream = new FileOutputStream(targetFile);
                }
                long total = this.contentLength + current;
                BufferedInputStream bis2 = new BufferedInputStream(in);
                try {
                    BufferedOutputStream bos2 = new BufferedOutputStream(fileOutputStream);
                    try {
                        if (this.progressHandler != null && !this.progressHandler.updateProgress(total, current, true)) {
                            throw new Callback.CancelledException("download stopped!");
                        }
                        byte[] tmp = new byte[4096];
                        while (true) {
                            int len = bis2.read(tmp);
                            if (len == -1) {
                                bos2.flush();
                                File targetFile2 = this.diskCacheFile != null ? this.diskCacheFile.commit() : targetFile;
                                try {
                                    if (this.progressHandler != null) {
                                        this.progressHandler.updateProgress(total, current, true);
                                    }
                                    IOUtil.closeQuietly(bis2);
                                    IOUtil.closeQuietly(bos2);
                                    return autoRename(targetFile2);
                                } catch (Throwable th3) {
                                    th = th3;
                                    bos = bos2;
                                    bis = bis2;
                                    IOUtil.closeQuietly(bis);
                                    IOUtil.closeQuietly(bos);
                                    throw th;
                                }
                            }
                            if (!targetFile.getParentFile().exists()) {
                                targetFile.getParentFile().mkdirs();
                                throw new IOException("parent be deleted!");
                            }
                            bos2.write(tmp, 0, len);
                            current += (long) len;
                            if (this.progressHandler != null && !this.progressHandler.updateProgress(total, current, false)) {
                                bos2.flush();
                                throw new Callback.CancelledException("download stopped!");
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bos = bos2;
                        bis = bis2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    bis = bis2;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.http.loader.Loader
    public File load(UriRequest request) throws Throwable {
        File result;
        File result2;
        try {
            try {
                this.saveFilePath = this.params.getSaveFilePath();
                this.diskCacheFile = null;
                if (TextUtils.isEmpty(this.saveFilePath)) {
                    if (this.progressHandler != null && !this.progressHandler.updateProgress(0L, 0L, false)) {
                        throw new Callback.CancelledException("download stopped!");
                    }
                    initDiskCacheFile(request);
                } else {
                    this.tempSaveFilePath = this.saveFilePath + ".tmp";
                }
                if (this.progressHandler != null && !this.progressHandler.updateProgress(0L, 0L, false)) {
                    throw new Callback.CancelledException("download stopped!");
                }
                ProcessLock processLock = ProcessLock.tryLock(this.saveFilePath + "_lock", true);
                if (processLock == null || !processLock.isValid()) {
                    throw new FileLockedException("download exists: " + this.saveFilePath);
                }
                this.params = request.getParams();
                long range = 0;
                if (this.isAutoResume) {
                    File tempFile = new File(this.tempSaveFilePath);
                    long fileLen = tempFile.length();
                    if (fileLen <= 512) {
                        IOUtil.deleteFileOrDir(tempFile);
                        range = 0;
                    } else {
                        range = fileLen - 512;
                    }
                }
                this.params.setHeader("RANGE", "bytes=" + range + "-");
                if (this.progressHandler != null && !this.progressHandler.updateProgress(0L, 0L, false)) {
                    throw new Callback.CancelledException("download stopped!");
                }
                request.sendRequest();
                this.contentLength = request.getContentLength();
                if (this.isAutoRename) {
                    this.responseFileName = getResponseFileName(request);
                }
                if (this.isAutoResume) {
                    this.isAutoResume = isSupportRange(request);
                }
                if (this.progressHandler != null && !this.progressHandler.updateProgress(0L, 0L, false)) {
                    throw new Callback.CancelledException("download stopped!");
                }
                if (this.diskCacheFile != null) {
                    DiskCacheEntity entity = this.diskCacheFile.getCacheEntity();
                    entity.setLastAccess(System.currentTimeMillis());
                    entity.setEtag(request.getETag());
                    entity.setExpires(request.getExpiration());
                    entity.setLastModify(new Date(request.getLastModified()));
                }
                result2 = load(request.getInputStream());
                IOUtil.closeQuietly(processLock);
                IOUtil.closeQuietly(this.diskCacheFile);
                return result2;
            } catch (HttpException httpException) {
                if (httpException.getCode() == 416) {
                    if (this.diskCacheFile != null) {
                        result = this.diskCacheFile.commit();
                    } else {
                        File result3 = new File(this.tempSaveFilePath);
                        result = result3;
                    }
                    if (result != null && result.exists()) {
                        if (this.isAutoRename) {
                            this.responseFileName = getResponseFileName(request);
                        }
                        result2 = autoRename(result);
                        IOUtil.closeQuietly((Closeable) null);
                        IOUtil.closeQuietly(this.diskCacheFile);
                    } else {
                        IOUtil.deleteFileOrDir(result);
                        throw new IllegalStateException("cache file not found" + request.getCacheKey());
                    }
                } else {
                    throw httpException;
                }
            }
        } catch (Throwable th) {
            IOUtil.closeQuietly((Closeable) null);
            IOUtil.closeQuietly(this.diskCacheFile);
            throw th;
        }
    }

    private void initDiskCacheFile(UriRequest request) throws Throwable {
        DiskCacheEntity entity = new DiskCacheEntity();
        entity.setKey(request.getCacheKey());
        this.diskCacheFile = LruDiskCache.getDiskCache(this.params.getCacheDirName()).createDiskCacheFile(entity);
        if (this.diskCacheFile != null) {
            this.saveFilePath = this.diskCacheFile.getAbsolutePath();
            this.tempSaveFilePath = this.saveFilePath;
            this.isAutoRename = false;
            return;
        }
        throw new IOException("create cache file error:" + request.getCacheKey());
    }

    private File autoRename(File loadedFile) {
        if (this.isAutoRename && loadedFile.exists() && !TextUtils.isEmpty(this.responseFileName)) {
            File newFile = new File(loadedFile.getParent(), this.responseFileName);
            while (newFile.exists()) {
                newFile = new File(loadedFile.getParent(), System.currentTimeMillis() + this.responseFileName);
            }
            return loadedFile.renameTo(newFile) ? newFile : loadedFile;
        }
        if (this.saveFilePath.equals(this.tempSaveFilePath)) {
            return loadedFile;
        }
        File newFile2 = new File(this.saveFilePath);
        return !loadedFile.renameTo(newFile2) ? loadedFile : newFile2;
    }

    private static String getResponseFileName(UriRequest request) {
        int startIndex;
        if (request == null) {
            return null;
        }
        String disposition = request.getResponseHeader("Content-Disposition");
        if (!TextUtils.isEmpty(disposition) && (startIndex = disposition.indexOf("filename=")) > 0) {
            int startIndex2 = startIndex + 9;
            int endIndex = disposition.indexOf(";", startIndex2);
            if (endIndex < 0) {
                endIndex = disposition.length();
            }
            if (endIndex > startIndex2) {
                try {
                    String name = URLDecoder.decode(disposition.substring(startIndex2, endIndex), request.getParams().getCharset());
                    if (name.startsWith("\"") && name.endsWith("\"")) {
                        return name.substring(1, name.length() - 1);
                    }
                    return name;
                } catch (UnsupportedEncodingException ex) {
                    LogUtil.m1254e(ex.getMessage(), ex);
                }
            }
        }
        return null;
    }

    private static boolean isSupportRange(UriRequest request) {
        if (request == null) {
            return false;
        }
        String ranges = request.getResponseHeader("Accept-Ranges");
        if (ranges != null) {
            return ranges.contains("bytes");
        }
        String ranges2 = request.getResponseHeader("Content-Range");
        return ranges2 != null && ranges2.contains("bytes");
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.http.loader.Loader
    public File loadFromCache(DiskCacheEntity cacheEntity) throws Throwable {
        return LruDiskCache.getDiskCache(this.params.getCacheDirName()).getDiskCacheFile(cacheEntity.getKey());
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest request) {
    }
}
