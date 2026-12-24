package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.umeng.analytics.pro.al */
/* JADX INFO: compiled from: UOPTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1498al extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f341a = "uop";

    /* JADX INFO: renamed from: b */
    private Context f342b;

    public C1498al(Context context) {
        super("uop");
        this.f342b = context;
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(this.f342b);
        if (sharedPreferencesM303a == null) {
            return "";
        }
        return sharedPreferencesM303a.getString("uopdta", "");
    }
}
