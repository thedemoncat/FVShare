package com.umeng.analytics.pro;

import android.os.Build;

/* JADX INFO: renamed from: com.umeng.analytics.pro.aj */
/* JADX INFO: compiled from: SerialTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1496aj extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f338a = "serial";

    public C1496aj() {
        super("serial");
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        if (Build.VERSION.SDK_INT >= 9) {
            return Build.SERIAL;
        }
        return null;
    }
}
