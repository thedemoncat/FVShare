package com.google.android.vending.licensing;

/* JADX INFO: loaded from: classes31.dex */
public class StrictPolicy implements Policy {
    private int mLastResponse = 291;

    @Override // com.google.android.vending.licensing.Policy
    public void processServerResponse(int response, ResponseData rawData) {
        this.mLastResponse = response;
    }

    @Override // com.google.android.vending.licensing.Policy
    public boolean allowAccess() {
        return this.mLastResponse == 256;
    }
}
