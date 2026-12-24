package com.umeng.analytics.pro;

import android.content.Context;
import android.provider.Settings;

/* JADX INFO: renamed from: com.umeng.analytics.pro.z */
/* JADX INFO: compiled from: AndroidIdTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1609z extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f1138a = "android_id";

    /* JADX INFO: renamed from: b */
    private Context f1139b;

    public C1609z(Context context) {
        super("android_id");
        this.f1139b = context;
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        try {
            return Settings.Secure.getString(this.f1139b.getContentResolver(), "android_id");
        } catch (Exception e) {
            return null;
        }
    }
}
