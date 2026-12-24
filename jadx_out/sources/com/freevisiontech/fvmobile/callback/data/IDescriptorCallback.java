package com.freevisiontech.fvmobile.callback.data;

import android.bluetooth.BluetoothGattDescriptor;

/* JADX INFO: loaded from: classes33.dex */
public interface IDescriptorCallback extends IBleCallback {
    void onSuccess(BluetoothGattDescriptor bluetoothGattDescriptor);
}
