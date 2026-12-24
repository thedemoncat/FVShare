package org.xutils.common.util;

import android.text.TextUtils;
import android.util.Log;
import org.xutils.C1821x;

/* JADX INFO: loaded from: classes51.dex */
public class LogUtil {
    public static String customTagPrefix = "x_log";

    private LogUtil() {
    }

    private static String generateTag() {
        StackTraceElement caller = new Throwable().getStackTrace()[2];
        String callerClazzName = caller.getClassName();
        String tag = String.format("%s.%s(L:%d)", callerClazzName.substring(callerClazzName.lastIndexOf(".") + 1), caller.getMethodName(), Integer.valueOf(caller.getLineNumber()));
        if (!TextUtils.isEmpty(customTagPrefix)) {
            return customTagPrefix + ":" + tag;
        }
        return tag;
    }

    /* JADX INFO: renamed from: d */
    public static void m1251d(String content) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.d(tag, content);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1252d(String content, Throwable tr) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.d(tag, content, tr);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1253e(String content) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.e(tag, content);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1254e(String content, Throwable tr) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.e(tag, content, tr);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m1255i(String content) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.i(tag, content);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m1256i(String content, Throwable tr) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.i(tag, content, tr);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m1257v(String content) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.v(tag, content);
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m1258v(String content, Throwable tr) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.v(tag, content, tr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1259w(String content) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.w(tag, content);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1260w(String content, Throwable tr) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.w(tag, content, tr);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m1261w(Throwable tr) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.w(tag, tr);
        }
    }

    public static void wtf(String content) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.wtf(tag, content);
        }
    }

    public static void wtf(String content, Throwable tr) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.wtf(tag, content, tr);
        }
    }

    public static void wtf(Throwable tr) {
        if (C1821x.isDebug()) {
            String tag = generateTag();
            Log.wtf(tag, tr);
        }
    }
}
