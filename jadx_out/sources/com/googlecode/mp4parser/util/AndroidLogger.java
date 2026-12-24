package com.googlecode.mp4parser.util;

import android.util.Log;

/* JADX INFO: loaded from: classes16.dex */
public class AndroidLogger extends Logger {
    private static final String TAG = "isoparser";
    String name;

    public AndroidLogger(String name) {
        this.name = name;
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logDebug(String message) {
        Log.d("isoparser", String.valueOf(this.name) + ":" + message);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logWarn(String message) {
        Log.w("isoparser", String.valueOf(this.name) + ":" + message);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logError(String message) {
        Log.e("isoparser", String.valueOf(this.name) + ":" + message);
    }
}
