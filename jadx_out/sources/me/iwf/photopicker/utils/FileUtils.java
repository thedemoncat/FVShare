package me.iwf.photopicker.utils;

import java.io.File;

/* JADX INFO: loaded from: classes50.dex */
public class FileUtils {
    public static boolean fileIsExists(String path) {
        if (path == null || path.trim().length() <= 0) {
            return false;
        }
        try {
            File f = new File(path);
            return f.exists();
        } catch (Exception e) {
            return false;
        }
    }
}
