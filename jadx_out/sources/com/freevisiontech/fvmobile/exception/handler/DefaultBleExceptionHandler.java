package com.freevisiontech.fvmobile.exception.handler;

import com.freevisiontech.fvmobile.exception.ConnectException;
import com.freevisiontech.fvmobile.exception.GattException;
import com.freevisiontech.fvmobile.exception.InitiatedException;
import com.freevisiontech.fvmobile.exception.OtherException;
import com.freevisiontech.fvmobile.exception.TimeoutException;
import com.vise.log.ViseLog;

/* JADX INFO: loaded from: classes33.dex */
public class DefaultBleExceptionHandler extends BleExceptionHandler {
    @Override // com.freevisiontech.fvmobile.exception.handler.BleExceptionHandler
    protected void onConnectException(ConnectException e) {
        ViseLog.m1222e(e.getDescription());
    }

    @Override // com.freevisiontech.fvmobile.exception.handler.BleExceptionHandler
    protected void onGattException(GattException e) {
        ViseLog.m1222e(e.getDescription());
    }

    @Override // com.freevisiontech.fvmobile.exception.handler.BleExceptionHandler
    protected void onTimeoutException(TimeoutException e) {
        ViseLog.m1222e(e.getDescription());
    }

    @Override // com.freevisiontech.fvmobile.exception.handler.BleExceptionHandler
    protected void onInitiatedException(InitiatedException e) {
        ViseLog.m1222e(e.getDescription());
    }

    @Override // com.freevisiontech.fvmobile.exception.handler.BleExceptionHandler
    protected void onOtherException(OtherException e) {
        ViseLog.m1222e(e.getDescription());
    }
}
