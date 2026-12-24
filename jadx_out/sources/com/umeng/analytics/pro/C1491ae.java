package com.umeng.analytics.pro;

import android.content.Context;
import android.telephony.TelephonyManager;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ae */
/* JADX INFO: compiled from: ImeiTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1491ae extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f306a = "imei";

    /* JADX INFO: renamed from: b */
    private Context f307b;

    public C1491ae(Context context) {
        super("imei");
        this.f307b = context;
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f307b.getSystemService("phone");
        if (telephonyManager == null) {
        }
        try {
            if (!C1533bt.m708a(this.f307b, "android.permission.READ_PHONE_STATE")) {
                return null;
            }
            return telephonyManager.getDeviceId();
        } catch (Exception e) {
            return null;
        }
    }
}
