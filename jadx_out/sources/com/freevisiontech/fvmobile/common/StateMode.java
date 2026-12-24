package com.freevisiontech.fvmobile.common;

/* JADX INFO: loaded from: classes33.dex */
public enum StateMode {
    PANORAMA_MODE(1),
    MOVE_TIME_LAPSE_MODE(2),
    FOLLOW_MODE(3),
    OTHER_MODE(4);

    private int mode;

    StateMode(int mode) {
        this.mode = mode;
    }

    public int getMode() {
        return this.mode;
    }
}
