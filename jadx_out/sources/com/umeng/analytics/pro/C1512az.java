package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.umeng.analytics.pro.az */
/* JADX INFO: compiled from: PreferenceWrapper.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1512az {

    /* JADX INFO: renamed from: a */
    private static final String f413a = "umeng_general_config";

    private C1512az() {
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m304a(Context context, String str) {
        return context.getSharedPreferences(str, 0);
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences m303a(Context context) {
        return context.getSharedPreferences("umeng_general_config", 0);
    }
}
