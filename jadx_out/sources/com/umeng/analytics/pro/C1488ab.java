package com.umeng.analytics.pro;

import android.content.Context;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ab */
/* JADX INFO: compiled from: IDFATracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1488ab extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f292a = "idfa";

    /* JADX INFO: renamed from: b */
    private Context f293b;

    public C1488ab(Context context) {
        super("idfa");
        this.f293b = context;
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        String strM673a = C1529bp.m673a(this.f293b);
        return strM673a == null ? "" : strM673a;
    }
}
