package com.vise.log.inner;

import android.util.Log;

/* JADX INFO: loaded from: classes3.dex */
public class LogcatTree extends Tree {
    @Override // com.vise.log.inner.Tree
    protected void log(int type, String tag, String message) {
        switch (type) {
            case 2:
                Log.v(tag, message);
                break;
            case 3:
                Log.d(tag, message);
                break;
            case 4:
                Log.i(tag, message);
                break;
            case 5:
                Log.w(tag, message);
                break;
            case 6:
                Log.e(tag, message);
                break;
            case 7:
                Log.wtf(tag, message);
                break;
        }
    }
}
