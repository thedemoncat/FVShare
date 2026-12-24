package com.freevisiontech.fvmobile.common;

/* JADX INFO: loaded from: classes33.dex */
public enum StateScan {
    SCAN_PROCESS(1),
    SCAN_SUCCESS(2),
    SCAN_TIMEOUT(3),
    SCAN_DISSCAN(9);

    private int code;

    StateScan(int code) {
        this.code = code;
    }

    public int getCode() {
        return this.code;
    }
}
