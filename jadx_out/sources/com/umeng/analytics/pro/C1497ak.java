package com.umeng.analytics.pro;

import android.content.Context;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ak */
/* JADX INFO: compiled from: UMIdTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1497ak extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f339a = "idmd5";

    /* JADX INFO: renamed from: b */
    private Context f340b;

    public C1497ak(Context context) {
        super("idmd5");
        this.f340b = context;
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        return C1533bt.m716d(this.f340b);
    }
}
