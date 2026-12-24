package org.xutils.common.util;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xutils.C1821x;

/* JADX INFO: loaded from: classes51.dex */
public final class ProcessLock implements Closeable {
    private static final DecimalFormat FORMAT;
    private static final String LOCK_FILE_DIR = "process_lock";
    private static final DoubleKeyValueMap<String, Integer, ProcessLock> LOCK_MAP = new DoubleKeyValueMap<>();
    private final File mFile;
    private final FileLock mFileLock;
    private final String mLockName;
    private final Closeable mStream;
    private final boolean mWriteMode;

    static {
        File dir = C1821x.app().getDir("process_lock", 0);
        IOUtil.deleteFileOrDir(dir);
        FORMAT = new DecimalFormat("0.##################");
    }

    private ProcessLock(String lockName, File file, FileLock fileLock, Closeable stream, boolean writeMode) {
        this.mLockName = lockName;
        this.mFileLock = fileLock;
        this.mFile = file;
        this.mStream = stream;
        this.mWriteMode = writeMode;
    }

    public static ProcessLock tryLock(String lockName, boolean writeMode) {
        return tryLockInternal(lockName, customHash(lockName), writeMode);
    }

    public static ProcessLock tryLock(String lockName, boolean writeMode, long maxWaitTimeMillis) throws InterruptedException {
        ProcessLock lock = null;
        long expiryTime = System.currentTimeMillis() + maxWaitTimeMillis;
        String hash = customHash(lockName);
        while (System.currentTimeMillis() < expiryTime && (lock = tryLockInternal(lockName, hash, writeMode)) == null) {
            try {
                Thread.sleep(1L);
            } catch (InterruptedException iex) {
                throw iex;
            }
        }
        return lock;
    }

    public boolean isValid() {
        return isValid(this.mFileLock);
    }

    public void release() {
        release(this.mLockName, this.mFileLock, this.mFile, this.mStream);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        release();
    }

    private static boolean isValid(FileLock fileLock) {
        return fileLock != null && fileLock.isValid();
    }

    private static void release(String lockName, FileLock fileLock, File file, Closeable stream) {
        synchronized (LOCK_MAP) {
            if (fileLock != null) {
                try {
                    try {
                        LOCK_MAP.remove(lockName, Integer.valueOf(fileLock.hashCode()));
                        ConcurrentHashMap<Integer, ProcessLock> locks = LOCK_MAP.get(lockName);
                        if (locks == null || locks.isEmpty()) {
                            IOUtil.deleteFileOrDir(file);
                        }
                        if (fileLock.channel().isOpen()) {
                            fileLock.release();
                        }
                        IOUtil.closeQuietly(fileLock.channel());
                    } catch (Throwable ex) {
                        LogUtil.m1254e(ex.getMessage(), ex);
                        IOUtil.closeQuietly(fileLock.channel());
                    }
                } catch (Throwable th) {
                    IOUtil.closeQuietly(fileLock.channel());
                    throw th;
                }
            }
            IOUtil.closeQuietly(stream);
        }
    }

    private static String customHash(String str) {
        if (TextUtils.isEmpty(str)) {
            return "0";
        }
        double hash = 0.0d;
        byte[] bytes = str.getBytes();
        for (int i = 0; i < str.length(); i++) {
            hash = ((255.0d * hash) + ((double) bytes[i])) * 0.005d;
        }
        return FORMAT.format(hash);
    }

    private static ProcessLock tryLockInternal(String lockName, String hash, boolean writeMode) {
        FileChannel channel;
        Closeable stream;
        synchronized (LOCK_MAP) {
            ConcurrentHashMap<Integer, ProcessLock> locks = LOCK_MAP.get(lockName);
            if (locks != null && !locks.isEmpty()) {
                Iterator<Map.Entry<Integer, ProcessLock>> itr = locks.entrySet().iterator();
                while (itr.hasNext()) {
                    Map.Entry<Integer, ProcessLock> entry = itr.next();
                    ProcessLock value = entry.getValue();
                    if (value != null) {
                        if (!value.isValid()) {
                            itr.remove();
                        } else {
                            if (writeMode) {
                                return null;
                            }
                            if (value.mWriteMode) {
                                return null;
                            }
                        }
                    } else {
                        itr.remove();
                    }
                }
            }
            try {
                File file = new File(C1821x.app().getDir("process_lock", 0), hash);
                if (file.exists() || file.createNewFile()) {
                    if (writeMode) {
                        FileOutputStream out = new FileOutputStream(file, false);
                        channel = out.getChannel();
                        stream = out;
                    } else {
                        FileInputStream in = new FileInputStream(file);
                        channel = in.getChannel();
                        stream = in;
                    }
                    if (channel != null) {
                        FileLock fileLock = channel.tryLock(0L, Long.MAX_VALUE, !writeMode);
                        if (isValid(fileLock)) {
                            ProcessLock result = new ProcessLock(lockName, file, fileLock, stream, writeMode);
                            LOCK_MAP.put(lockName, Integer.valueOf(fileLock.hashCode()), result);
                            return result;
                        }
                        release(lockName, fileLock, file, stream);
                    } else {
                        throw new IOException("can not get file channel:" + file.getAbsolutePath());
                    }
                }
            } catch (Throwable ignored) {
                LogUtil.m1251d("tryLock: " + lockName + ", " + ignored.getMessage());
                IOUtil.closeQuietly((Closeable) null);
                IOUtil.closeQuietly((Closeable) null);
            }
            return null;
        }
    }

    public String toString() {
        return this.mLockName + ": " + this.mFile.getName();
    }

    protected void finalize() throws Throwable {
        super.finalize();
        release();
    }
}
