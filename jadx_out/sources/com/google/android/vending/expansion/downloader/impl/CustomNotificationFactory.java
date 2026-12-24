package com.google.android.vending.expansion.downloader.impl;

import android.os.Build;

/* JADX INFO: loaded from: classes42.dex */
public class CustomNotificationFactory {
    public static DownloadNotification.ICustomNotification createCustomNotification() {
        if (Build.VERSION.SDK_INT > 13) {
            return new V14CustomNotification();
        }
        throw new RuntimeException();
    }
}
