package org.xutils.common.util;

import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.xutils.C1821x;

/* JADX INFO: loaded from: classes51.dex */
public class FileUtil {
    private FileUtil() {
    }

    public static File getCacheDir(String dirName) {
        File result;
        if (existsSdcard().booleanValue()) {
            File cacheDir = C1821x.app().getExternalCacheDir();
            if (cacheDir == null) {
                result = new File(Environment.getExternalStorageDirectory(), "Android/data/" + C1821x.app().getPackageName() + "/cache/" + dirName);
            } else {
                result = new File(cacheDir, dirName);
            }
        } else {
            result = new File(C1821x.app().getCacheDir(), dirName);
        }
        if (result.exists() || result.mkdirs()) {
            return result;
        }
        return null;
    }

    public static boolean isDiskAvailable() {
        long size = getDiskAvailableSize();
        return size > 10485760;
    }

    public static long getDiskAvailableSize() {
        if (!existsSdcard().booleanValue()) {
            return 0L;
        }
        File path = Environment.getExternalStorageDirectory();
        StatFs stat = new StatFs(path.getAbsolutePath());
        long blockSize = stat.getBlockSize();
        long availableBlocks = stat.getAvailableBlocks();
        return availableBlocks * blockSize;
    }

    public static Boolean existsSdcard() {
        return Boolean.valueOf(Environment.getExternalStorageState().equals("mounted"));
    }

    public static long getFileOrDirSize(File file) {
        if (!file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return file.length();
        }
        long length = 0;
        File[] list = file.listFiles();
        if (list == null) {
            return 0L;
        }
        for (File item : list) {
            length += getFileOrDirSize(item);
        }
        return length;
    }

    public static boolean copy(String fromPath, String toPath) throws Throwable {
        boolean result = false;
        File from = new File(fromPath);
        if (!from.exists()) {
            return false;
        }
        File toFile = new File(toPath);
        IOUtil.deleteFileOrDir(toFile);
        File toDir = toFile.getParentFile();
        if (toDir.exists() || toDir.mkdirs()) {
            FileInputStream in = null;
            FileOutputStream out = null;
            try {
                try {
                    FileInputStream in2 = new FileInputStream(from);
                    try {
                        FileOutputStream out2 = new FileOutputStream(toFile);
                        try {
                            IOUtil.copy(in2, out2);
                            result = true;
                            IOUtil.closeQuietly(in2);
                            IOUtil.closeQuietly(out2);
                        } catch (Throwable th) {
                            th = th;
                            out = out2;
                            in = in2;
                            IOUtil.closeQuietly(in);
                            IOUtil.closeQuietly(out);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        in = in2;
                    }
                } catch (Throwable th3) {
                    ex = th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return result;
    }
}
