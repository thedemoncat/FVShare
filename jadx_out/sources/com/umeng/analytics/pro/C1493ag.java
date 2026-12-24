package com.umeng.analytics.pro;

import android.content.Context;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ag */
/* JADX INFO: compiled from: MacTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1493ag extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f330a = "mac";

    /* JADX INFO: renamed from: b */
    private Context f331b;

    public C1493ag(Context context) {
        super("mac");
        this.f331b = context;
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        try {
            return C1533bt.m731q(this.f331b);
        } catch (Exception e) {
            return null;
        }
    }
}
