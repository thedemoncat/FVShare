package com.umeng.analytics.game;

import android.content.Context;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.C1536bw;
import com.umeng.analytics.social.AbstractC1626d;
import com.umeng.analytics.social.UMPlatformData;
import com.umeng.analytics.social.UMSocialService;

/* JADX INFO: loaded from: classes10.dex */
public class UMGameAgent extends MobclickAgent {

    /* JADX INFO: renamed from: a */
    private static final String f228a = "Input string is null or empty";

    /* JADX INFO: renamed from: b */
    private static final String f229b = "Input string must be less than 64 chars";

    /* JADX INFO: renamed from: c */
    private static final String f230c = "Input value type is negative";

    /* JADX INFO: renamed from: d */
    private static final String f231d = "The int value for 'Pay Channels' ranges between 1 ~ 99 ";

    /* JADX INFO: renamed from: e */
    private static final C1485c f232e = new C1485c();

    /* JADX INFO: renamed from: f */
    private static Context f233f;

    public static void init(Context context) throws Throwable {
        f232e.m125a(context);
        f233f = context.getApplicationContext();
    }

    public static void setTraceSleepTime(boolean z) throws Throwable {
        f232e.m129a(z);
    }

    public static void setPlayerLevel(int i) {
        f232e.m126a(String.valueOf(i));
    }

    public static void startLevel(String str) throws Throwable {
        if (m104a(str)) {
            C1536bw.m777e("Input string is null or empty");
        } else if (str.length() > 64) {
            C1536bw.m777e("Input string must be less than 64 chars");
        } else {
            f232e.m131b(str);
        }
    }

    public static void finishLevel(String str) throws Throwable {
        if (m104a(str)) {
            C1536bw.m777e("Input string is null or empty");
        } else if (str.length() > 64) {
            C1536bw.m777e("Input string must be less than 64 chars");
        } else {
            f232e.m133c(str);
        }
    }

    public static void failLevel(String str) throws Throwable {
        if (m104a(str)) {
            C1536bw.m777e("Input string is null or empty");
        } else if (str.length() > 64) {
            C1536bw.m777e("Input string must be less than 64 chars");
        } else {
            f232e.m134d(str);
        }
    }

    public static void pay(double d, double d2, int i) throws Throwable {
        if (i <= 0 || i >= 100) {
            C1536bw.m777e("The int value for 'Pay Channels' ranges between 1 ~ 99 ");
        } else if (d < 0.0d || d2 < 0.0d) {
            C1536bw.m777e("Input value type is negative");
        } else {
            f232e.m121a(d, d2, i);
        }
    }

    public static void pay(double d, String str, int i, double d2, int i2) throws Throwable {
        if (i2 <= 0 || i2 >= 100) {
            C1536bw.m777e("The int value for 'Pay Channels' ranges between 1 ~ 99 ");
            return;
        }
        if (d < 0.0d || i < 0 || d2 < 0.0d) {
            C1536bw.m777e("Input value type is negative");
        } else if (m104a(str)) {
            C1536bw.m777e("Input string is null or empty");
        } else {
            f232e.m124a(d, str, i, d2, i2);
        }
    }

    public static void exchange(double d, String str, double d2, int i, String str2) throws Throwable {
        if (d < 0.0d || d2 < 0.0d) {
            C1536bw.m777e("Input value type is negative");
        } else if (i <= 0 || i >= 100) {
            C1536bw.m777e("The int value for 'Pay Channels' ranges between 1 ~ 99 ");
        } else {
            f232e.m123a(d, str, d2, i, str2);
        }
    }

    public static void buy(String str, int i, double d) throws Throwable {
        if (m104a(str)) {
            C1536bw.m777e("Input string is null or empty");
        } else if (i < 0 || d < 0.0d) {
            C1536bw.m777e("Input value type is negative");
        } else {
            f232e.m127a(str, i, d);
        }
    }

    public static void use(String str, int i, double d) throws Throwable {
        if (m104a(str)) {
            C1536bw.m777e("Input string is null or empty");
        } else if (i < 0 || d < 0.0d) {
            C1536bw.m777e("Input value type is negative");
        } else {
            f232e.m132b(str, i, d);
        }
    }

    public static void bonus(double d, int i) throws Throwable {
        if (d < 0.0d) {
            C1536bw.m777e("Input value type is negative");
        } else if (i <= 0 || i >= 100) {
            C1536bw.m777e("The int value for 'Pay Channels' ranges between 1 ~ 99 ");
        } else {
            f232e.m122a(d, i);
        }
    }

    public static void bonus(String str, int i, double d, int i2) throws Throwable {
        if (m104a(str)) {
            C1536bw.m777e("Input string is null or empty");
            return;
        }
        if (i < 0 || d < 0.0d) {
            C1536bw.m777e("Input value type is negative");
        } else if (i2 <= 0 || i2 >= 100) {
            C1536bw.m777e("The int value for 'Pay Channels' ranges between 1 ~ 99 ");
        } else {
            f232e.m128a(str, i, d, i2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m104a(String str) {
        return str == null || str.trim().length() <= 0;
    }

    public static void onEvent(String str, String str2) {
        onEvent(f233f, str, str2);
    }

    public static void onSocialEvent(Context context, String str, UMPlatformData... uMPlatformDataArr) throws Throwable {
        if (context == null) {
            C1536bw.m777e("context is null in onShareEvent");
        } else {
            AbstractC1626d.f1161d = "4";
            UMSocialService.share(context, str, uMPlatformDataArr);
        }
    }

    public static void onSocialEvent(Context context, UMPlatformData... uMPlatformDataArr) throws Throwable {
        if (context == null) {
            C1536bw.m777e("context is null in onShareEvent");
        } else {
            AbstractC1626d.f1161d = "4";
            UMSocialService.share(context, uMPlatformDataArr);
        }
    }
}
