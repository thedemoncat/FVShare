package org.opencv.android;

import android.util.Log;
import org.opencv.xstitching.XStitcher;

/* JADX INFO: loaded from: classes33.dex */
public class LoadOpenCV {
    private static String TAG = "LoadOpenCV";
    public static boolean LoadOpenCVSccuss = false;
    public static XStitcher xStitcher = null;

    public static boolean LoadOpenCVLib() {
        if (!OpenCVLoader.initDebug()) {
            Log.e(TAG, "OpenCV library not found!");
            LoadOpenCVSccuss = false;
            return false;
        }
        if (xStitcher == null) {
            xStitcher = XStitcher.getInstance(false, false);
        }
        LoadOpenCVSccuss = true;
        return true;
    }
}
