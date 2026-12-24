package com.freevisiontech.fvmobile.callback.data;

import android.bluetooth.BluetoothGattCharacteristic;

/* JADX INFO: loaded from: classes33.dex */
public interface ICharacteristicCallback extends IBleCallback {
    void onSuccess(BluetoothGattCharacteristic bluetoothGattCharacteristic);
}
