package com.google.android.vending.licensing;

/* JADX INFO: loaded from: classes31.dex */
public class NullDeviceLimiter implements DeviceLimiter {
    @Override // com.google.android.vending.licensing.DeviceLimiter
    public int isDeviceAllowed(String userId) {
        return 256;
    }
}
