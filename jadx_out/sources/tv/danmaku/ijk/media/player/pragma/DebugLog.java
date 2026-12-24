package tv.danmaku.ijk.media.player.pragma;

import android.util.Log;
import java.util.Locale;

/* JADX INFO: loaded from: classes45.dex */
public class DebugLog {
    public static final boolean ENABLE_DEBUG = true;
    public static final boolean ENABLE_ERROR = true;
    public static final boolean ENABLE_INFO = true;
    public static final boolean ENABLE_VERBOSE = true;
    public static final boolean ENABLE_WARN = true;

    /* JADX INFO: renamed from: e */
    public static void m1272e(String tag, String msg) {
        Log.e(tag, msg);
    }

    /* JADX INFO: renamed from: e */
    public static void m1273e(String tag, String msg, Throwable tr) {
        Log.e(tag, msg, tr);
    }

    public static void efmt(String tag, String fmt, Object... args) {
        String msg = String.format(Locale.US, fmt, args);
        Log.e(tag, msg);
    }

    /* JADX INFO: renamed from: i */
    public static void m1274i(String tag, String msg) {
        Log.i(tag, msg);
    }

    /* JADX INFO: renamed from: i */
    public static void m1275i(String tag, String msg, Throwable tr) {
        Log.i(tag, msg, tr);
    }

    public static void ifmt(String tag, String fmt, Object... args) {
        String msg = String.format(Locale.US, fmt, args);
        Log.i(tag, msg);
    }

    /* JADX INFO: renamed from: w */
    public static void m1278w(String tag, String msg) {
        Log.w(tag, msg);
    }

    /* JADX INFO: renamed from: w */
    public static void m1279w(String tag, String msg, Throwable tr) {
        Log.w(tag, msg, tr);
    }

    public static void wfmt(String tag, String fmt, Object... args) {
        String msg = String.format(Locale.US, fmt, args);
        Log.w(tag, msg);
    }

    /* JADX INFO: renamed from: d */
    public static void m1270d(String tag, String msg) {
        Log.d(tag, msg);
    }

    /* JADX INFO: renamed from: d */
    public static void m1271d(String tag, String msg, Throwable tr) {
        Log.d(tag, msg, tr);
    }

    public static void dfmt(String tag, String fmt, Object... args) {
        String msg = String.format(Locale.US, fmt, args);
        Log.d(tag, msg);
    }

    /* JADX INFO: renamed from: v */
    public static void m1276v(String tag, String msg) {
        Log.v(tag, msg);
    }

    /* JADX INFO: renamed from: v */
    public static void m1277v(String tag, String msg, Throwable tr) {
        Log.v(tag, msg, tr);
    }

    public static void vfmt(String tag, String fmt, Object... args) {
        String msg = String.format(Locale.US, fmt, args);
        Log.v(tag, msg);
    }

    public static void printStackTrace(Throwable e) {
        e.printStackTrace();
    }

    public static void printCause(Throwable e) {
        Throwable cause = e.getCause();
        if (cause != null) {
            e = cause;
        }
        printStackTrace(e);
    }
}
