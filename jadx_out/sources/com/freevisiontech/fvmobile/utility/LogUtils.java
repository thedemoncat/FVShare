package com.freevisiontech.fvmobile.utility;

import android.util.Log;

/* JADX INFO: loaded from: classes33.dex */
public class LogUtils {
    private static final String TAG = "default";
    public static boolean isDebug = true;

    private LogUtils() {
        throw new UnsupportedOperationException("cannot be instantiated");
    }

    /* JADX INFO: renamed from: i */
    public static void m27i(String msg) {
        if (isDebug) {
            Log.i("default", msg);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m23d(String msg) {
        if (isDebug) {
            Log.d("default", msg);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m25e(String msg) {
        if (isDebug) {
            Log.e("default", msg);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m31w(String msg) {
        if (isDebug) {
            Log.w("default", msg);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m29v(String msg) {
        if (isDebug) {
            Log.v("default", msg);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m28i(String tag, String msg) {
        if (isDebug) {
            Log.i(tag, msg);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m24d(String tag, String msg) {
        if (isDebug) {
            Log.d(tag, msg);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m26e(String tag, String msg) {
        if (isDebug) {
            Log.e(tag, msg);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m32w(String tag, String msg) {
        if (isDebug) {
            Log.w(tag, msg);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m30v(String tag, String msg) {
        if (isDebug) {
            Log.v(tag, msg);
        }
    }
}
