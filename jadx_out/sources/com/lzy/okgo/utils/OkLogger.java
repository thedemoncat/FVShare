package com.lzy.okgo.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes12.dex */
public class OkLogger {
    private static boolean isLogEnable = true;
    private static String tag = "OkGo";

    public static void debug(boolean isEnable) {
        debug(tag, isEnable);
    }

    public static void debug(String logTag, boolean isEnable) {
        tag = logTag;
        isLogEnable = isEnable;
    }

    /* JADX INFO: renamed from: v */
    public static void m39v(String msg) {
        m40v(tag, msg);
    }

    /* JADX INFO: renamed from: v */
    public static void m40v(String tag2, String msg) {
        if (isLogEnable) {
            Log.v(tag2, msg);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m33d(String msg) {
        m34d(tag, msg);
    }

    /* JADX INFO: renamed from: d */
    public static void m34d(String tag2, String msg) {
        if (isLogEnable) {
            Log.d(tag2, msg);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m37i(String msg) {
        m38i(tag, msg);
    }

    /* JADX INFO: renamed from: i */
    public static void m38i(String tag2, String msg) {
        if (isLogEnable) {
            Log.i(tag2, msg);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m41w(String msg) {
        m42w(tag, msg);
    }

    /* JADX INFO: renamed from: w */
    public static void m42w(String tag2, String msg) {
        if (isLogEnable) {
            Log.w(tag2, msg);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m35e(String msg) {
        m36e(tag, msg);
    }

    /* JADX INFO: renamed from: e */
    public static void m36e(String tag2, String msg) {
        if (isLogEnable) {
            Log.e(tag2, msg);
        }
    }

    public static void printStackTrace(Throwable t) {
        if (!isLogEnable || t == null) {
            return;
        }
        t.printStackTrace();
    }
}
