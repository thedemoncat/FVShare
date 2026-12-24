package com.google.android.exoplayer.util;

/* JADX INFO: loaded from: classes44.dex */
public final class SystemClock implements Clock {
    @Override // com.google.android.exoplayer.util.Clock
    public long elapsedRealtime() {
        return android.os.SystemClock.elapsedRealtime();
    }
}
