package com.freevisiontech.fvmobile.callback.scan;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Looper;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.common.StateScan;
import com.freevisiontech.fvmobile.model.BluetoothLeDevice;

/* JADX INFO: loaded from: classes33.dex */
public abstract class PeriodScanCallback implements BluetoothAdapter.LeScanCallback {
    protected ViseBluetooth viseBluetooth;
    protected Handler handler = new Handler(Looper.getMainLooper());
    protected int scanTimeout = -1;
    protected boolean isScan = true;
    protected boolean isScanning = false;

    public abstract void onDeviceFound(BluetoothLeDevice bluetoothLeDevice);

    public abstract void scanTimeout();

    public ViseBluetooth getViseBluetooth() {
        return this.viseBluetooth;
    }

    public PeriodScanCallback setViseBluetooth(ViseBluetooth viseBluetooth) {
        this.viseBluetooth = viseBluetooth;
        return this;
    }

    public PeriodScanCallback setScanTimeout(int scanTimeout) {
        this.scanTimeout = scanTimeout;
        return this;
    }

    public PeriodScanCallback setScan(boolean scan) {
        this.isScan = scan;
        return this;
    }

    public boolean isScanning() {
        return this.isScanning;
    }

    public int getScanTimeout() {
        return this.scanTimeout;
    }

    public void scan() {
        if (this.isScan) {
            if (!this.isScanning) {
                if (this.scanTimeout > 0) {
                    this.handler.postDelayed(new RunnableC06891(), this.scanTimeout);
                }
                this.isScanning = true;
                if (this.viseBluetooth != null) {
                    this.viseBluetooth.startLeScan(this);
                    return;
                }
                return;
            }
            return;
        }
        this.isScanning = false;
        if (this.viseBluetooth != null) {
            this.viseBluetooth.stopLeScan(this);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback$1 */
    class RunnableC06891 implements Runnable {
        RunnableC06891() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PeriodScanCallback.this.isScanning = false;
            if (PeriodScanCallback.this.viseBluetooth != null) {
                PeriodScanCallback.this.viseBluetooth.setScanState(StateScan.SCAN_TIMEOUT);
                PeriodScanCallback.this.viseBluetooth.stopLeScan(PeriodScanCallback.this);
            }
            PeriodScanCallback.this.scanTimeout();
        }
    }

    public PeriodScanCallback removeHandlerMsg() {
        this.handler.removeCallbacksAndMessages(null);
        return this;
    }

    @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
    public void onLeScan(BluetoothDevice bluetoothDevice, int rssi, byte[] scanRecord) {
        onDeviceFound(new BluetoothLeDevice(bluetoothDevice, rssi, scanRecord, System.currentTimeMillis()));
    }
}
