package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C1533bt;
import com.umeng.analytics.pro.C1536bw;
import com.umeng.analytics.pro.C1541ca;

/* JADX INFO: loaded from: classes10.dex */
public class AnalyticsConfig {
    public static int sLatentWindow;

    /* JADX INFO: renamed from: b */
    private static String f164b = null;

    /* JADX INFO: renamed from: c */
    private static String f165c = null;

    /* JADX INFO: renamed from: d */
    private static String f166d = null;
    public static String mWrapperType = null;
    public static String mWrapperVersion = null;

    /* JADX INFO: renamed from: e */
    private static int f167e = 0;
    public static String GPU_VENDER = "";
    public static String GPU_RENDERER = "";
    public static boolean ACTIVITY_DURATION_OPEN = true;
    public static boolean CATCH_EXCEPTION = true;
    public static long kContinueSessionMillis = 30000;
    public static boolean sEncrypt = false;

    /* JADX INFO: renamed from: a */
    static double[] f163a = null;

    /* JADX INFO: renamed from: a */
    static void m50a(boolean z) {
        sEncrypt = z;
    }

    /* JADX INFO: renamed from: a */
    static void m48a(Context context, String str) throws Throwable {
        if (context == null) {
            f164b = str;
            return;
        }
        String strM730p = C1533bt.m730p(context);
        if (!TextUtils.isEmpty(strM730p)) {
            f164b = strM730p;
            if (!strM730p.equals(str)) {
                C1536bw.m771d("Appkey和AndroidManifest.xml中配置的不一致 ");
                return;
            }
            return;
        }
        String strM815c = C1541ca.m803a(context).m815c();
        if (!TextUtils.isEmpty(strM815c)) {
            if (!strM815c.equals(str)) {
                C1536bw.m771d("Appkey和上次配置的不一致 ");
                C1541ca.m803a(context).m809a(str);
            }
        } else {
            C1541ca.m803a(context).m809a(str);
        }
        f164b = str;
    }

    /* JADX INFO: renamed from: a */
    static void m49a(String str) {
        f165c = str;
    }

    public static String getAppkey(Context context) {
        if (TextUtils.isEmpty(f164b)) {
            f164b = C1533bt.m730p(context);
            if (TextUtils.isEmpty(f164b)) {
                f164b = C1541ca.m803a(context).m815c();
            }
        }
        return f164b;
    }

    public static String getChannel(Context context) {
        if (TextUtils.isEmpty(f165c)) {
            f165c = C1533bt.m733s(context);
        }
        return f165c;
    }

    public static double[] getLocation() {
        return f163a;
    }

    /* JADX INFO: renamed from: b */
    static void m51b(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            f166d = str;
            C1541ca.m803a(context).m816c(f166d);
        }
    }

    public static String getSecretKey(Context context) {
        if (TextUtils.isEmpty(f166d)) {
            f166d = C1541ca.m803a(context).m818e();
        }
        return f166d;
    }

    /* JADX INFO: renamed from: a */
    static void m47a(Context context, int i) {
        f167e = i;
        C1541ca.m803a(context).m808a(f167e);
    }

    public static int getVerticalType(Context context) {
        if (f167e == 0) {
            f167e = C1541ca.m803a(context).m819f();
        }
        return f167e;
    }

    public static String getSDKVersion(Context context) {
        return "6.1.4";
    }
}
