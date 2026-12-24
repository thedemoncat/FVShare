package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C1541ca;

/* JADX INFO: renamed from: com.umeng.analytics.c */
/* JADX INFO: compiled from: InternalConfig.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1482c {

    /* JADX INFO: renamed from: a */
    private static String[] f227a = new String[2];

    /* JADX INFO: renamed from: a */
    public static void m101a(Context context, String str, String str2) {
        f227a[0] = str;
        f227a[1] = str2;
        if (context != null) {
            C1541ca.m803a(context).m810a(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m102a(Context context) {
        String[] strArrM812a;
        if (!TextUtils.isEmpty(f227a[0]) && !TextUtils.isEmpty(f227a[1])) {
            return f227a;
        }
        if (context != null && (strArrM812a = C1541ca.m803a(context).m812a()) != null) {
            f227a[0] = strArrM812a[0];
            f227a[1] = strArrM812a[1];
            return f227a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static void m103b(Context context) {
        f227a[0] = null;
        f227a[1] = null;
        if (context != null) {
            C1541ca.m803a(context).m813b();
        }
    }
}
