package com.freevisiontech.fvmobile.callback.scan;

import android.annotation.TargetApi;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.os.Handler;
import android.os.Looper;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.common.StateScan;
import com.freevisiontech.fvmobile.model.BluetoothLeDevice;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
@TargetApi(21)
public abstract class PeriodLScanCallback extends ScanCallback {
    protected List<ScanFilter> filters;
    protected ScanSettings settings;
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

    public PeriodLScanCallback setViseBluetooth(ViseBluetooth viseBluetooth) {
        this.viseBluetooth = viseBluetooth;
        return this;
    }

    public PeriodLScanCallback setScanTimeout(int scanTimeout) {
        this.scanTimeout = scanTimeout;
        return this;
    }

    public PeriodLScanCallback setScan(boolean scan) {
        this.isScan = scan;
        return this;
    }

    public PeriodLScanCallback setFilters(List<ScanFilter> filters) {
        this.filters = filters;
        return this;
    }

    public PeriodLScanCallback setSettings(ScanSettings settings) {
        this.settings = settings;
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
                    this.handler.postDelayed(new RunnableC06881(), this.scanTimeout);
                }
                this.isScanning = true;
                if (this.viseBluetooth != null) {
                    if (this.filters != null) {
                        this.viseBluetooth.startLeScan(this.filters, this.settings, this);
                        return;
                    } else {
                        this.viseBluetooth.startLeScan(this);
                        return;
                    }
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

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback$1 */
    class RunnableC06881 implements Runnable {
        RunnableC06881() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PeriodLScanCallback.this.isScanning = false;
            if (PeriodLScanCallback.this.viseBluetooth != null) {
                PeriodLScanCallback.this.viseBluetooth.setScanState(StateScan.SCAN_TIMEOUT);
                PeriodLScanCallback.this.viseBluetooth.stopLeScan(PeriodLScanCallback.this);
            }
            PeriodLScanCallback.this.scanTimeout();
        }
    }

    public PeriodLScanCallback removeHandlerMsg() {
        this.handler.removeCallbacksAndMessages(null);
        return this;
    }

    @Override // android.bluetooth.le.ScanCallback
    public void onScanResult(int callbackType, ScanResult result) {
        if (result != null) {
            onDeviceFound(new BluetoothLeDevice(result.getDevice(), result.getRssi(), result.getScanRecord().getBytes(), System.currentTimeMillis()));
        }
    }
}
