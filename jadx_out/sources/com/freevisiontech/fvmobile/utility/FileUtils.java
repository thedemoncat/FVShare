package com.freevisiontech.fvmobile.utility;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import android.text.format.Formatter;
import com.vise.log.ViseLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes33.dex */
public class FileUtils {
    public static String getInternalMemorySize(Context context) {
        File file = Environment.getDataDirectory();
        StatFs statFs = new StatFs(file.getPath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long blockCountLong = statFs.getBlockCountLong();
        long size = blockCountLong * blockSizeLong;
        return Formatter.formatFileSize(context, size);
    }

    public static long getAvailableInternalMemorySize() {
        File file = Environment.getDataDirectory();
        StatFs statFs = new StatFs(file.getPath());
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        long blockSizeLong = statFs.getBlockSizeLong();
        return availableBlocksLong * blockSizeLong;
    }

    public static boolean isExternalStorageAvailable() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public static String getExternalMemorySize(Context context) {
        File file = Environment.getExternalStorageDirectory();
        StatFs statFs = new StatFs(file.getPath());
        long blockSizeLong = statFs.getBlockSizeLong();
        long blockCountLong = statFs.getBlockCountLong();
        return Formatter.formatFileSize(context, blockCountLong * blockSizeLong);
    }

    public static String getAvailableExternalMemorySize(Context context) {
        File file = Environment.getExternalStorageDirectory();
        StatFs statFs = new StatFs(file.getPath());
        long availableBlocksLong = statFs.getAvailableBlocksLong();
        long blockSizeLong = statFs.getBlockSizeLong();
        return Formatter.formatFileSize(context, availableBlocksLong * blockSizeLong);
    }

    public static boolean takePhotoMemoryEnough(Context context) {
        long availableInternalMemorySize = getAvailableInternalMemorySize();
        long mbMount = (availableInternalMemorySize / 1024) / 1024;
        return mbMount > 50;
    }

    public static boolean takeVideoMemoryEnough(Context context) {
        long availableInternalMemorySize = getAvailableInternalMemorySize();
        long mbMount = (availableInternalMemorySize / 1024) / 1024;
        return mbMount > 300;
    }

    public static void copy(String filename, byte[] bytes) {
        try {
            if (Environment.getExternalStorageState().equals("mounted")) {
                FileOutputStream output = new FileOutputStream(filename);
                output.write(bytes);
                ViseLog.m1224i("copy: success，" + filename);
                output.close();
            } else {
                ViseLog.m1224i("copy:fail, " + filename);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
