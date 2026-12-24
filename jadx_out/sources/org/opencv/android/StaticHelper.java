package org.opencv.android;

import android.util.Log;
import java.util.StringTokenizer;
import org.opencv.core.Core;

/* JADX INFO: loaded from: classes33.dex */
class StaticHelper {
    private static final String TAG = "OpenCV/StaticHelper";

    private static native String getLibraryList();

    StaticHelper() {
    }

    public static boolean initOpenCV(boolean InitCuda) {
        String libs = "";
        if (InitCuda) {
            loadLibrary("cudart");
            loadLibrary("nppc");
            loadLibrary("nppi");
            loadLibrary("npps");
            loadLibrary("cufft");
            loadLibrary("cublas");
        }
        Log.d("OpenCV/StaticHelper", "Trying to get library list");
        try {
            System.loadLibrary("opencv_info");
            libs = getLibraryList();
        } catch (UnsatisfiedLinkError e) {
            Log.e("OpenCV/StaticHelper", "OpenCV error: Cannot load info library for OpenCV");
        }
        Log.d("OpenCV/StaticHelper", "Library list: \"" + libs + "\"");
        Log.d("OpenCV/StaticHelper", "First attempt to load libs");
        if (initOpenCVLibs(libs)) {
            Log.d("OpenCV/StaticHelper", "First attempt to load libs is OK");
            String eol = System.getProperty("line.separator");
            for (String str : Core.getBuildInformation().split(eol)) {
                Log.i("OpenCV/StaticHelper", str);
            }
            return true;
        }
        Log.d("OpenCV/StaticHelper", "First attempt to load libs fails");
        return false;
    }

    private static boolean loadLibrary(String Name) {
        Log.d("OpenCV/StaticHelper", "Trying to load library " + Name);
        try {
            System.loadLibrary(Name);
            Log.d("OpenCV/StaticHelper", "Library " + Name + " loaded");
            return true;
        } catch (UnsatisfiedLinkError e) {
            Log.d("OpenCV/StaticHelper", "Cannot load library \"" + Name + "\"");
            e.printStackTrace();
            boolean result = true & false;
            return result;
        }
    }

    private static boolean initOpenCVLibs(String Libs) {
        Log.d("OpenCV/StaticHelper", "Trying to init OpenCV libs");
        boolean result = true;
        if (Libs == null || Libs.length() == 0) {
            boolean result2 = true & loadLibrary("opencv_java3");
            return result2;
        }
        Log.d("OpenCV/StaticHelper", "Trying to load libs by dependency list");
        StringTokenizer splitter = new StringTokenizer(Libs, ";");
        while (splitter.hasMoreTokens()) {
            result &= loadLibrary(splitter.nextToken());
        }
        return result;
    }
}
