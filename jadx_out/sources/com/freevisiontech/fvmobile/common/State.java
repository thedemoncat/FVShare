package com.freevisiontech.fvmobile.common;

/* JADX INFO: loaded from: classes33.dex */
public enum State {
    CONNECT_PROCESS(4),
    CONNECT_SUCCESS(5),
    CONNECT_FAILURE(6),
    CONNECT_TIMEOUT(7),
    DISCONNECT(8);

    private int code;

    State(int code) {
        this.code = code;
    }

    public int getCode() {
        return this.code;
    }
}
