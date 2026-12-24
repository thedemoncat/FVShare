package com.freevisiontech.fvmobile.exception.handler;

import com.freevisiontech.fvmobile.exception.BleException;
import com.freevisiontech.fvmobile.exception.ConnectException;
import com.freevisiontech.fvmobile.exception.GattException;
import com.freevisiontech.fvmobile.exception.InitiatedException;
import com.freevisiontech.fvmobile.exception.OtherException;
import com.freevisiontech.fvmobile.exception.TimeoutException;

/* JADX INFO: loaded from: classes33.dex */
public abstract class BleExceptionHandler {
    protected abstract void onConnectException(ConnectException connectException);

    protected abstract void onGattException(GattException gattException);

    protected abstract void onInitiatedException(InitiatedException initiatedException);

    protected abstract void onOtherException(OtherException otherException);

    protected abstract void onTimeoutException(TimeoutException timeoutException);

    public BleExceptionHandler handleException(BleException exception) {
        if (exception != null) {
            if (exception instanceof ConnectException) {
                onConnectException((ConnectException) exception);
            } else if (exception instanceof GattException) {
                onGattException((GattException) exception);
            } else if (exception instanceof TimeoutException) {
                onTimeoutException((TimeoutException) exception);
            } else if (exception instanceof InitiatedException) {
                onInitiatedException((InitiatedException) exception);
            } else {
                onOtherException((OtherException) exception);
            }
        }
        return this;
    }
}
