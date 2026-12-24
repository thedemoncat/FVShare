package com.freevisiontech.fvmobile;

import android.annotation.TargetApi;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.ParcelUuid;
import android.util.Log;
import com.freevisiontech.fvmobile.callback.IConnectCallback;
import com.freevisiontech.fvmobile.callback.data.IBleCallback;
import com.freevisiontech.fvmobile.callback.data.ICharacteristicCallback;
import com.freevisiontech.fvmobile.callback.data.IDescriptorCallback;
import com.freevisiontech.fvmobile.callback.data.IRssiCallback;
import com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback;
import com.freevisiontech.fvmobile.callback.scan.PeriodMacScanCallback;
import com.freevisiontech.fvmobile.callback.scan.PeriodNameScanCallback;
import com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback;
import com.freevisiontech.fvmobile.common.BleConstant;
import com.freevisiontech.fvmobile.common.State;
import com.freevisiontech.fvmobile.common.StateScan;
import com.freevisiontech.fvmobile.exception.GattException;
import com.freevisiontech.fvmobile.exception.InitiatedException;
import com.freevisiontech.fvmobile.exception.OtherException;
import com.freevisiontech.fvmobile.exception.TimeoutException;
import com.freevisiontech.fvmobile.model.BluetoothLeDevice;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.vise.log.ViseLog;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes33.dex */
public class ViseBluetooth {
    private static ViseBluetooth viseBluetooth;
    public static BluetoothGattCharacteristic writeCharacteristic;
    private BluetoothAdapter bluetoothAdapter;
    private BluetoothDevice bluetoothDevice;
    private BluetoothGatt bluetoothGatt;
    private BluetoothManager bluetoothManager;
    private BluetoothGattCharacteristic characteristic;
    private BluetoothLeDevice connDevice;
    private Context context;
    private BluetoothGattDescriptor descriptor;
    private BluetoothGattService service;
    private IBleCallback tempBleCallback;
    private long tempTimeMillis;
    private volatile Set<IBleCallback> bleCallbacks = new LinkedHashSet();
    private volatile Set<Long> bleLongTimes = new LinkedHashSet();
    private State state = State.DISCONNECT;
    private StateScan scanState = StateScan.SCAN_DISSCAN;
    private int scanTimeout = 20000;
    private int connectTimeout = 15000;
    private int operateTimeout = 1000;
    private boolean isFound = false;
    private Handler handler = new HandlerC05251(Looper.getMainLooper());
    private BluetoothGattCallback coreGattCallback = new C05302();

    public static ViseBluetooth getInstance() {
        if (viseBluetooth == null) {
            synchronized (ViseBluetooth.class) {
                if (viseBluetooth == null) {
                    viseBluetooth = new ViseBluetooth();
                }
            }
        }
        return viseBluetooth;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$1 */
    class HandlerC05251 extends Handler {
        HandlerC05251(Looper x0) {
            super(x0);
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == 6) {
                if (ViseBluetooth.this.state != State.CONNECT_SUCCESS) {
                    ViseBluetooth.this.close();
                    ViseBluetooth.this.state = State.CONNECT_TIMEOUT;
                    EventBusUtil.sendEvent(new Event(18));
                }
            } else if (msg.what == 1) {
                Long timeMills = (Long) msg.obj;
                Event<Integer> event = new Event<>(102, 97);
                EventBusUtil.sendEvent(event);
                ViseBluetooth.this.removeBleCallback(timeMills.longValue());
            } else if (msg.what == 8) {
                if (ViseBluetooth.this.state != State.CONNECT_SUCCESS) {
                }
            } else {
                IBleCallback bleCallback = (IBleCallback) msg.obj;
                if (bleCallback != null) {
                    bleCallback.onFailure(new TimeoutException());
                    ViseBluetooth.this.removeBleCallback(bleCallback);
                }
            }
            msg.obj = null;
        }
    }

    public List<BluetoothGattService> getSupportedGattServices() {
        if (this.bluetoothGatt == null) {
            return null;
        }
        return this.bluetoothGatt.getServices();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$2 */
    class C05302 extends BluetoothGattCallback {
        C05302() {
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onConnectionStateChange(BluetoothGatt gatt, int status, int newState) {
            ViseLog.m1222e("onConnectionStateChange  status: " + status + " ,newState: " + newState + "  ,thread: " + Thread.currentThread().getId());
            if (newState == 2) {
                BlePtzParasConstant.GET_CURRENT_PTZ_UUID = BleConstant.SERVICE_UUID_CONFIG;
                gatt.discoverServices();
                return;
            }
            if (newState == 0) {
                ViseBluetooth.this.state = State.DISCONNECT;
                if (ViseBluetooth.this.handler != null) {
                    ViseBluetooth.this.handler.removeMessages(6);
                }
                ViseBluetooth.this.close();
                ViseBluetooth.this.runOnMainThread(new AnonymousClass1());
                return;
            }
            if (newState == 1) {
                ViseBluetooth.this.state = State.CONNECT_PROCESS;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$2$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                EventBusUtil.sendEvent(new Event(34));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onServicesDiscovered(BluetoothGatt gatt, int status) {
            ViseLog.m1222e("onServicesDiscovered  status: " + status);
            if (ViseBluetooth.this.handler != null) {
                ViseBluetooth.this.handler.removeMessages(6);
            }
            if (status == 0) {
                ViseBluetooth.this.bluetoothGatt = gatt;
                ViseBluetooth.this.bluetoothDevice = gatt.getDevice();
                ViseBluetooth.this.state = State.CONNECT_SUCCESS;
                ViseBluetooth.this.refreshDeviceCache();
                ViseBluetooth.this.runOnMainThread(new AnonymousClass2(gatt));
                return;
            }
            ViseBluetooth.this.state = State.CONNECT_FAILURE;
            ViseBluetooth.this.close();
            ViseBluetooth.this.runOnMainThread(new AnonymousClass3());
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$2$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ BluetoothGatt val$gatt;

            AnonymousClass2(BluetoothGatt bluetoothGatt) {
                this.val$gatt = bluetoothGatt;
            }

            @Override // java.lang.Runnable
            public void run() {
                Event<BluetoothGatt> event = new Event<>(17, this.val$gatt);
                EventBusUtil.sendEvent(event);
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$2$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                EventBusUtil.sendEvent(new Event(34));
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
            ViseLog.m1222e("onCharacteristicRead  status: " + status + ", data:" + HexUtil.encodeHexStr(characteristic.getValue()));
            ViseLog.m1222e("on Characteristic Read  Uuid: " + characteristic.getUuid());
            if (ViseBluetooth.this.bleCallbacks != null) {
                if (ViseBluetooth.this.handler != null) {
                    ViseBluetooth.this.handler.removeMessages(3);
                }
                ViseBluetooth.this.runOnMainThread(new AnonymousClass4(status, characteristic));
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$2$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            final /* synthetic */ BluetoothGattCharacteristic val$characteristic;
            final /* synthetic */ int val$status;

            AnonymousClass4(int i, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
                this.val$status = i;
                this.val$characteristic = bluetoothGattCharacteristic;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (IBleCallback bleCallback : ViseBluetooth.this.bleCallbacks) {
                    if (bleCallback instanceof ICharacteristicCallback) {
                        if (this.val$status == 0) {
                            ((ICharacteristicCallback) bleCallback).onSuccess(this.val$characteristic);
                        } else {
                            bleCallback.onFailure(new GattException(this.val$status));
                        }
                    }
                }
                ViseBluetooth.this.removeBleCallback(ViseBluetooth.this.tempBleCallback);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicWrite(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int status) {
            if (characteristic != null && characteristic.getValue() != null) {
                ViseLog.m1222e("onCharacteristicWrite  status: " + status + ", data:" + HexUtil.encodeHexStr(characteristic.getValue()));
            }
            if (ViseBluetooth.this.handler != null) {
                ViseBluetooth.this.handler.removeMessages(1);
            }
            ViseBluetooth.this.runOnMainThread(new AnonymousClass5(status));
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$2$5, reason: invalid class name */
        class AnonymousClass5 implements Runnable {
            final /* synthetic */ int val$status;

            AnonymousClass5(int i) {
                this.val$status = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.val$status == 0) {
                    EventBusUtil.sendEvent(new Event(85));
                } else {
                    EventBusUtil.sendEvent(new Event(85));
                }
                ViseBluetooth.this.removeBleCallback(ViseBluetooth.this.tempTimeMillis);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onCharacteristicChanged(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic) {
            byte[] value = characteristic.getValue();
            if ((value[1] & 255) != 31 && (value[1] & 255) != 14) {
                ViseLog.m1222e("onCharacteristicChanged data : " + HexUtil.encodeHexStr(characteristic.getValue()));
            }
            if ((value[0] & 255) == 90) {
                Log.i("KBein", "ViseBluetooth.onCharacteristicChanged():--ACTION_DATA_AVAILABLE---0x5a---" + HexUtil.encodeHexStr(value));
            }
            byte[] replyAckArray = new byte[20];
            System.arraycopy(value, 0, replyAckArray, 0, value.length);
            ViseBluetooth.this.replyAck(replyAckArray);
            Event<byte[]> event = new Event<>(119, value);
            EventBusUtil.sendEvent(event);
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorRead(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
            ViseLog.m1222e("onDescriptorRead  status: " + status + ", data:" + HexUtil.encodeHexStr(descriptor.getValue()));
            if (ViseBluetooth.this.bleCallbacks != null) {
                if (ViseBluetooth.this.handler != null) {
                    ViseBluetooth.this.handler.removeMessages(4);
                }
                ViseBluetooth.this.runOnMainThread(new AnonymousClass6(status, descriptor));
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$2$6, reason: invalid class name */
        class AnonymousClass6 implements Runnable {
            final /* synthetic */ BluetoothGattDescriptor val$descriptor;
            final /* synthetic */ int val$status;

            AnonymousClass6(int i, BluetoothGattDescriptor bluetoothGattDescriptor) {
                this.val$status = i;
                this.val$descriptor = bluetoothGattDescriptor;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (IBleCallback bleCallback : ViseBluetooth.this.bleCallbacks) {
                    if (bleCallback instanceof IDescriptorCallback) {
                        if (this.val$status == 0) {
                            ((IDescriptorCallback) bleCallback).onSuccess(this.val$descriptor);
                        } else {
                            bleCallback.onFailure(new GattException(this.val$status));
                        }
                    }
                }
                ViseBluetooth.this.removeBleCallback(ViseBluetooth.this.tempBleCallback);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onDescriptorWrite(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, int status) {
            ViseLog.m1222e("onDescriptorWrite  status: " + status + ", data:" + HexUtil.encodeHexStr(descriptor.getValue()));
            EventBusUtil.sendEvent(new Event(68));
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReadRemoteRssi(BluetoothGatt gatt, int rssi, int status) {
            ViseLog.m1222e("onReadRemoteRssi  status: " + status + ", rssi:" + rssi);
            if (ViseBluetooth.this.bleCallbacks != null) {
                if (ViseBluetooth.this.handler != null) {
                    ViseBluetooth.this.handler.removeMessages(5);
                }
                ViseBluetooth.this.runOnMainThread(new AnonymousClass7(status, rssi));
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$2$7, reason: invalid class name */
        class AnonymousClass7 implements Runnable {
            final /* synthetic */ int val$rssi;
            final /* synthetic */ int val$status;

            AnonymousClass7(int i, int i2) {
                this.val$status = i;
                this.val$rssi = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (IBleCallback bleCallback : ViseBluetooth.this.bleCallbacks) {
                    if (bleCallback instanceof IRssiCallback) {
                        if (this.val$status == 0) {
                            ((IRssiCallback) bleCallback).onSuccess(this.val$rssi);
                        } else {
                            bleCallback.onFailure(new GattException(this.val$status));
                        }
                    }
                }
                ViseBluetooth.this.removeBleCallback(ViseBluetooth.this.tempBleCallback);
            }
        }

        @Override // android.bluetooth.BluetoothGattCallback
        public void onReliableWriteCompleted(BluetoothGatt gatt, int status) {
            super.onReliableWriteCompleted(gatt, status);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void replyAck(byte[] value) {
        if ((value[0] & 255) == 90) {
            value[0] = -91;
            Log.i("KBein", "ViseBluetooth.replyAck():--收到回复--" + HexUtil.encodeHexStr(value));
            BleByteUtil.ackPTZPanorama(value);
        }
    }

    public void getGattSerAndChaAndNotify(List<BluetoothGattService> gattServices) {
        if (gattServices != null) {
            for (BluetoothGattService gattService : gattServices) {
                if (gattService.getUuid().equals(UUID.fromString(BleConstant.SERVICE_UUID_CONFIG))) {
                    Log.e("FVMainActivity", "获取到服务uuid " + gattService.getUuid());
                    List<BluetoothGattCharacteristic> characteristics = gattService.getCharacteristics();
                    for (BluetoothGattCharacteristic characteristic : characteristics) {
                        int charaProp = characteristic.getProperties();
                        if ((charaProp & 8) > 0) {
                            Log.e("FVMainActivity", "获取到写入uuid " + characteristic.getUuid());
                            writeCharacteristic = characteristic;
                            BleByteUtil.setWriteCharacteristic(characteristic);
                        }
                        if ((charaProp & 16) > 0) {
                            Log.e("FVMainActivity", "获取到读取uuid " + characteristic.getUuid());
                            boolean notification = getInstance().enableCharacteristicNotification(characteristic, false);
                            Log.e("FVMainActivity", "notify=== " + notification);
                        }
                    }
                }
            }
        }
    }

    private ViseBluetooth() {
    }

    public void init(Context context) {
        if (this.context == null) {
            this.context = context.getApplicationContext();
            this.bluetoothManager = (BluetoothManager) this.context.getSystemService("bluetooth");
            this.bluetoothAdapter = this.bluetoothManager.getAdapter();
        }
    }

    public void reconnectByName() {
        ViseLog.m1222e("on reconnectByName");
        this.handler.postDelayed(new RunnableC05313(), 30000L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$3 */
    class RunnableC05313 implements Runnable {
        RunnableC05313() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViseLog.m1222e("do reconnect");
            ViseBluetooth.this.bluetoothGatt = ViseBluetooth.this.connect(ViseBluetooth.this.bluetoothDevice, false);
            ViseLog.m1222e("reconnect bluetoothGatt == null: " + (ViseBluetooth.this.bluetoothGatt == null));
        }
    }

    public void startLeScan(BluetoothAdapter.LeScanCallback leScanCallback) {
        if (this.bluetoothAdapter != null) {
            this.bluetoothAdapter.startLeScan(leScanCallback);
            this.scanState = StateScan.SCAN_PROCESS;
        }
    }

    public void startLeScan(UUID[] uuids, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (this.bluetoothAdapter != null && uuids != null && uuids.length != 0) {
            this.bluetoothAdapter.startLeScan(uuids, leScanCallback);
            this.scanState = StateScan.SCAN_PROCESS;
        }
    }

    public void stopLeScan(BluetoothAdapter.LeScanCallback leScanCallback) {
        if (this.bluetoothAdapter != null) {
            this.bluetoothAdapter.stopLeScan(leScanCallback);
        }
    }

    public void startScan(PeriodScanCallback periodScanCallback) {
        if (periodScanCallback == null) {
            throw new IllegalArgumentException("this PeriodScanCallback is Null!");
        }
        periodScanCallback.setViseBluetooth(this).setScan(true).setScanTimeout(this.scanTimeout).scan();
    }

    public void stopScan(PeriodScanCallback periodScanCallback) {
        if (periodScanCallback == null) {
            throw new IllegalArgumentException("this PeriodScanCallback is Null!");
        }
        periodScanCallback.setViseBluetooth(this).setScan(false).removeHandlerMsg().scan();
    }

    @TargetApi(21)
    public void startLeScan(ScanCallback leScanCallback) {
        if (this.bluetoothAdapter != null && this.bluetoothAdapter.getBluetoothLeScanner() != null) {
            this.bluetoothAdapter.getBluetoothLeScanner().startScan(leScanCallback);
            this.scanState = StateScan.SCAN_PROCESS;
        }
    }

    @TargetApi(21)
    public void startLeScan(List<ScanFilter> filters, ScanSettings settings, ScanCallback leScanCallback) {
        if (this.bluetoothAdapter != null && this.bluetoothAdapter.getBluetoothLeScanner() != null) {
            this.bluetoothAdapter.getBluetoothLeScanner().startScan(filters, settings, leScanCallback);
            this.scanState = StateScan.SCAN_PROCESS;
        }
    }

    @TargetApi(21)
    public void stopLeScan(ScanCallback leScanCallback) {
        if (this.bluetoothAdapter != null && this.bluetoothAdapter.getBluetoothLeScanner() != null) {
            this.bluetoothAdapter.getBluetoothLeScanner().stopScan(leScanCallback);
        }
    }

    @TargetApi(21)
    public void startScan(PeriodLScanCallback periodScanCallback) {
        if (periodScanCallback == null) {
            throw new IllegalArgumentException("this PeriodScanCallback is Null!");
        }
        periodScanCallback.setViseBluetooth(this).setScan(true).setScanTimeout(this.scanTimeout).scan();
    }

    @TargetApi(21)
    public void startScan(List<ScanFilter> filters, ScanSettings settings, PeriodLScanCallback periodScanCallback) {
        if (periodScanCallback == null) {
            throw new IllegalArgumentException("this PeriodScanCallback is Null!");
        }
        periodScanCallback.setViseBluetooth(this).setScan(true).setScanTimeout(this.scanTimeout).setFilters(filters).setSettings(settings).scan();
    }

    @TargetApi(21)
    public void stopScan(PeriodLScanCallback periodScanCallback) {
        if (periodScanCallback == null) {
            throw new IllegalArgumentException("this PeriodScanCallback is Null!");
        }
        periodScanCallback.setViseBluetooth(this).setScan(false).removeHandlerMsg().scan();
    }

    @TargetApi(21)
    public ScanSettings buildScanSettings() {
        ScanSettings.Builder builder = new ScanSettings.Builder();
        builder.setScanMode(2);
        return builder.build();
    }

    @TargetApi(21)
    public List<ScanFilter> getScanFileterList() {
        List<ScanFilter> bleScanFilters = new ArrayList<>();
        String uuid = BleConstant.SERVICE_UUIDS[CameraUtils.getCurrentPageIndex()];
        bleScanFilters.add(new ScanFilter.Builder().setServiceUuid(ParcelUuid.fromString(uuid)).build());
        return bleScanFilters;
    }

    public synchronized BluetoothGatt connect(BluetoothDevice bluetoothDevice, boolean autoConnect) {
        try {
            if (bluetoothDevice == null) {
                throw new IllegalArgumentException("this BluetoothDevice or IConnectCallback is Null!");
            }
            if (this.handler != null) {
                Message msg = this.handler.obtainMessage(6, Long.valueOf(System.currentTimeMillis()));
                this.handler.sendMessageDelayed(msg, this.connectTimeout);
            }
            this.state = State.CONNECT_PROCESS;
        } catch (Throwable th) {
            throw th;
        }
        return bluetoothDevice.connectGatt(this.context, autoConnect, this.coreGattCallback);
    }

    public void connect(BluetoothLeDevice bluetoothLeDevice, boolean autoConnect) {
        if (bluetoothLeDevice == null) {
            throw new IllegalArgumentException("this BluetoothLeDevice is Null!");
        }
        connect(bluetoothLeDevice.getDevice(), autoConnect);
    }

    public void connectByName(String name, boolean autoConnect, IConnectCallback connectCallback) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Illegal Name!");
        }
        this.isFound = false;
        startScan(new C05324(name, connectCallback));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$4 */
    class C05324 extends PeriodNameScanCallback {
        final /* synthetic */ IConnectCallback val$connectCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05324(String name, IConnectCallback iConnectCallback) {
            super(name);
            this.val$connectCallback = iConnectCallback;
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$4$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback
        public void onDeviceFound(BluetoothLeDevice bluetoothLeDevice) {
            ViseBluetooth.this.isFound = true;
            ViseBluetooth.this.runOnMainThread(new AnonymousClass1());
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback
        public void scanTimeout() {
            if (ViseBluetooth.this.isFound) {
                ViseBluetooth.this.isFound = false;
            } else {
                ViseBluetooth.this.runOnMainThread(new AnonymousClass2());
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$4$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C05324.this.val$connectCallback != null) {
                    C05324.this.val$connectCallback.onConnectFailure(new TimeoutException());
                }
            }
        }
    }

    public void connectByMac(String mac, boolean autoConnect, IConnectCallback connectCallback) {
        if (mac == null || mac.split(":").length != 6) {
            throw new IllegalArgumentException("Illegal MAC!");
        }
        this.isFound = false;
        startScan(new C05335(mac, connectCallback));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$5 */
    class C05335 extends PeriodMacScanCallback {
        final /* synthetic */ IConnectCallback val$connectCallback;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C05335(String mac, IConnectCallback iConnectCallback) {
            super(mac);
            this.val$connectCallback = iConnectCallback;
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$5$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback
        public void onDeviceFound(BluetoothLeDevice bluetoothLeDevice) {
            ViseBluetooth.this.isFound = true;
            ViseBluetooth.this.runOnMainThread(new AnonymousClass1());
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback
        public void scanTimeout() {
            if (ViseBluetooth.this.isFound) {
                ViseBluetooth.this.isFound = false;
            } else {
                ViseBluetooth.this.runOnMainThread(new AnonymousClass2());
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$5$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C05335.this.val$connectCallback != null) {
                    C05335.this.val$connectCallback.onConnectFailure(new TimeoutException());
                }
            }
        }
    }

    @TargetApi(21)
    public void connectByLName(String name, boolean autoConnect, IConnectCallback connectCallback) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Illegal Name!");
        }
        this.isFound = false;
        List<ScanFilter> bleScanFilters = new ArrayList<>();
        bleScanFilters.add(new ScanFilter.Builder().setDeviceName(name).build());
        startScan(bleScanFilters, null, new C05346(connectCallback));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$6 */
    class C05346 extends PeriodLScanCallback {
        final /* synthetic */ IConnectCallback val$connectCallback;

        C05346(IConnectCallback iConnectCallback) {
            this.val$connectCallback = iConnectCallback;
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$6$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback
        public void onDeviceFound(BluetoothLeDevice bluetoothLeDevice) {
            ViseBluetooth.this.isFound = true;
            ViseBluetooth.this.runOnMainThread(new AnonymousClass1());
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback
        public void scanTimeout() {
            if (ViseBluetooth.this.isFound) {
                ViseBluetooth.this.isFound = false;
            } else {
                ViseBluetooth.this.runOnMainThread(new AnonymousClass2());
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$6$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C05346.this.val$connectCallback != null) {
                    C05346.this.val$connectCallback.onConnectFailure(new TimeoutException());
                }
            }
        }
    }

    @TargetApi(21)
    public void connectByLMac(String mac, boolean autoConnect, IConnectCallback connectCallback) {
        if (mac == null || mac.split(":").length != 6) {
            throw new IllegalArgumentException("Illegal MAC!");
        }
        this.isFound = false;
        List<ScanFilter> bleScanFilters = new ArrayList<>();
        bleScanFilters.add(new ScanFilter.Builder().setDeviceAddress(mac).build());
        startScan(bleScanFilters, null, new C05357(connectCallback));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$7 */
    class C05357 extends PeriodLScanCallback {
        final /* synthetic */ IConnectCallback val$connectCallback;

        C05357(IConnectCallback iConnectCallback) {
            this.val$connectCallback = iConnectCallback;
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$7$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
            }
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback
        public void onDeviceFound(BluetoothLeDevice bluetoothLeDevice) {
            ViseBluetooth.this.isFound = true;
            ViseBluetooth.this.runOnMainThread(new AnonymousClass1());
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback
        public void scanTimeout() {
            if (ViseBluetooth.this.isFound) {
                ViseBluetooth.this.isFound = false;
            } else {
                ViseBluetooth.this.runOnMainThread(new AnonymousClass2());
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$7$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C05357.this.val$connectCallback != null) {
                    C05357.this.val$connectCallback.onConnectFailure(new TimeoutException());
                }
            }
        }
    }

    public ViseBluetooth withUUID(UUID serviceUUID, UUID characteristicUUID, UUID descriptorUUID) {
        if (serviceUUID != null && this.bluetoothGatt != null) {
            this.service = this.bluetoothGatt.getService(serviceUUID);
        }
        if (this.service != null && characteristicUUID != null) {
            this.characteristic = this.service.getCharacteristic(characteristicUUID);
        }
        if (this.characteristic != null && descriptorUUID != null) {
            this.descriptor = this.characteristic.getDescriptor(descriptorUUID);
        }
        return this;
    }

    public ViseBluetooth withUUIDString(String serviceUUID, String characteristicUUID, String descriptorUUID) {
        return withUUID(formUUID(serviceUUID), formUUID(characteristicUUID), formUUID(descriptorUUID));
    }

    private UUID formUUID(String uuid) {
        if (uuid == null) {
            return null;
        }
        return UUID.fromString(uuid);
    }

    public boolean writeCharacteristic(BluetoothGattCharacteristic characteristic, byte[] data, ICharacteristicCallback bleCallback) {
        if (characteristic == null) {
            if (bleCallback != null) {
                runOnMainThread(new RunnableC05368(bleCallback));
            }
            return false;
        }
        ViseLog.m1224i(characteristic.getUuid() + " characteristic write bytes: " + Arrays.toString(data) + " ,hex: " + HexUtil.encodeHexStr(data));
        listenAndTimer(bleCallback, 1);
        characteristic.setValue(data);
        return handleAfterInitialed(getBluetoothGatt().writeCharacteristic(characteristic), bleCallback);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$8 */
    class RunnableC05368 implements Runnable {
        final /* synthetic */ ICharacteristicCallback val$bleCallback;

        RunnableC05368(ICharacteristicCallback iCharacteristicCallback) {
            this.val$bleCallback = iCharacteristicCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$bleCallback.onFailure(new OtherException("this characteristic is null!"));
            ViseBluetooth.this.removeBleCallback(this.val$bleCallback);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$9 */
    class RunnableC05379 implements Runnable {
        final /* synthetic */ long val$timeMillis;

        RunnableC05379(long j) {
            this.val$timeMillis = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViseLog.m1222e("GMU writeCharacteristic FAIL");
            Event<Integer> event = new Event<>(102, 98);
            EventBusUtil.sendEvent(event);
            ViseBluetooth.this.removeBleCallback(this.val$timeMillis);
        }
    }

    public boolean writeCharacteristic(BluetoothGattCharacteristic characteristic, byte[] data, long timeMillis) {
        if (characteristic == null || getBluetoothGatt() == null) {
            runOnMainThread(new RunnableC05379(timeMillis));
            return false;
        }
        ViseLog.m1222e("characteristic write bytes:  " + HexUtil.encodeHexStr(data));
        listenAndTimer(timeMillis, 1);
        characteristic.setValue(data);
        boolean result = getBluetoothGatt().writeCharacteristic(characteristic);
        ViseLog.m1222e("getBluetoothGatt().writeCharacteristic(characteristic) result: " + result);
        if ((data[1] & 255) == 45) {
            Log.i("KBein", "ViseBluetooth.writeCharacteristic():--getBluetoothGatt().writeCharacteristic(characteristic) result: --" + result);
            Log.i("KBein", "ViseBluetooth.writeCharacteristic():--data--" + HexUtil.encodeHexStr(data));
        }
        return handleAfterInitialed(result, timeMillis);
    }

    public boolean writeDescriptor(byte[] data, IDescriptorCallback bleCallback) {
        return writeDescriptor(getDescriptor(), data, bleCallback);
    }

    public boolean writeDescriptor(BluetoothGattDescriptor descriptor, byte[] data, IDescriptorCallback bleCallback) {
        if (descriptor == null) {
            if (bleCallback != null) {
                runOnMainThread(new RunnableC052610(bleCallback));
            }
            return false;
        }
        ViseLog.m1222e(descriptor.getUuid() + " descriptor write bytes: " + Arrays.toString(data) + " ,hex: " + HexUtil.encodeHexStr(data));
        descriptor.setValue(data);
        return handleAfterInitialed(getBluetoothGatt().writeDescriptor(descriptor), bleCallback);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$10 */
    class RunnableC052610 implements Runnable {
        final /* synthetic */ IDescriptorCallback val$bleCallback;

        RunnableC052610(IDescriptorCallback iDescriptorCallback) {
            this.val$bleCallback = iDescriptorCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$bleCallback.onFailure(new OtherException("this descriptor is null!"));
            ViseBluetooth.this.removeBleCallback(this.val$bleCallback);
        }
    }

    public boolean readCharacteristic(ICharacteristicCallback bleCallback) {
        return readCharacteristic(getCharacteristic(), bleCallback);
    }

    public boolean readCharacteristic(BluetoothGattCharacteristic characteristic, ICharacteristicCallback bleCallback) {
        if (characteristic != null && (characteristic.getProperties() | 2) > 0) {
            setCharacteristicNotification(getBluetoothGatt(), characteristic, false, false);
            return handleAfterInitialed(getBluetoothGatt().readCharacteristic(characteristic), bleCallback);
        }
        if (bleCallback == null) {
            return false;
        }
        runOnMainThread(new RunnableC052711(bleCallback));
        return false;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$11 */
    class RunnableC052711 implements Runnable {
        final /* synthetic */ ICharacteristicCallback val$bleCallback;

        RunnableC052711(ICharacteristicCallback iCharacteristicCallback) {
            this.val$bleCallback = iCharacteristicCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$bleCallback.onFailure(new OtherException("Characteristic [is not] readable!"));
            ViseBluetooth.this.removeBleCallback(this.val$bleCallback);
        }
    }

    public boolean readDescriptor(IDescriptorCallback bleCallback) {
        return readDescriptor(getDescriptor(), bleCallback);
    }

    public boolean readDescriptor(BluetoothGattDescriptor descriptor, IDescriptorCallback bleCallback) {
        return handleAfterInitialed(getBluetoothGatt().readDescriptor(descriptor), bleCallback);
    }

    public boolean readRemoteRssi(IRssiCallback bleCallback) {
        return handleAfterInitialed(getBluetoothGatt().readRemoteRssi(), bleCallback);
    }

    public boolean enableCharacteristicNotification(ICharacteristicCallback bleCallback, boolean isIndication) {
        return enableCharacteristicNotification(getCharacteristic(), isIndication);
    }

    public boolean enableCharacteristicNotification(BluetoothGattCharacteristic characteristic, boolean isIndication) {
        if (characteristic == null || (characteristic.getProperties() | 16) <= 0) {
            return false;
        }
        return setCharacteristicNotification(getBluetoothGatt(), characteristic, true, isIndication);
    }

    public boolean setNotification(boolean enable, boolean isIndication) {
        return setNotification(getBluetoothGatt(), getCharacteristic(), getDescriptor(), enable, isIndication);
    }

    public boolean setNotification(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, BluetoothGattDescriptor descriptor, boolean enable, boolean isIndication) {
        return setCharacteristicNotification(gatt, characteristic, enable, isIndication) && setDescriptorNotification(gatt, descriptor, enable);
    }

    public boolean setCharacteristicNotification(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, boolean enable, boolean isIndication) {
        BluetoothGattDescriptor descriptor;
        if (gatt != null && characteristic != null) {
            ViseLog.m1222e("Characteristic set notification value: " + enable);
            ViseLog.m1222e("Characteristic set notification Uuid: " + characteristic.getUuid());
            boolean success = gatt.setCharacteristicNotification(characteristic, enable);
            if (enable && (descriptor = characteristic.getDescriptor(UUID.fromString(BleConstant.CLIENT_CHARACTERISTIC_CONFIG))) != null) {
                if (isIndication) {
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_INDICATION_VALUE);
                } else {
                    descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
                }
                gatt.writeDescriptor(descriptor);
                ViseLog.m1222e("Characteristic set notification is Success!");
                return success;
            }
            return success;
        }
        return false;
    }

    public boolean setDescriptorNotification(BluetoothGatt gatt, BluetoothGattDescriptor descriptor, boolean enable) {
        if (gatt != null && descriptor != null) {
            ViseLog.m1224i("Descriptor set notification value: " + enable);
            if (enable) {
                descriptor.setValue(BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE);
            } else {
                descriptor.setValue(BluetoothGattDescriptor.DISABLE_NOTIFICATION_VALUE);
            }
            return gatt.writeDescriptor(descriptor);
        }
        return false;
    }

    private boolean handleAfterInitialed(boolean initiated, IBleCallback bleCallback) {
        if (bleCallback != null && !initiated) {
            if (this.handler != null) {
                this.handler.removeCallbacksAndMessages(null);
            }
            runOnMainThread(new RunnableC052812(bleCallback));
        }
        return initiated;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$12 */
    class RunnableC052812 implements Runnable {
        final /* synthetic */ IBleCallback val$bleCallback;

        RunnableC052812(IBleCallback iBleCallback) {
            this.val$bleCallback = iBleCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$bleCallback.onFailure(new InitiatedException());
            ViseBluetooth.this.removeBleCallback(this.val$bleCallback);
        }
    }

    private boolean handleAfterInitialed(boolean initiated, long timeMillis) {
        if (!initiated) {
            if (this.handler != null) {
                this.handler.removeCallbacksAndMessages(null);
            } else {
                runOnMainThread(new RunnableC052913(timeMillis));
            }
        }
        return initiated;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.ViseBluetooth$13 */
    class RunnableC052913 implements Runnable {
        final /* synthetic */ long val$timeMillis;

        RunnableC052913(long j) {
            this.val$timeMillis = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            Event<Integer> event = new Event<>(102, 99);
            EventBusUtil.sendEvent(event);
            ViseBluetooth.this.removeBleCallback(this.val$timeMillis);
        }
    }

    private synchronized void listenAndTimer(IBleCallback bleCallback, int what) {
        if (this.bleCallbacks != null && this.handler != null) {
            this.tempBleCallback = bleCallback;
            this.bleCallbacks.add(bleCallback);
            Message msg = this.handler.obtainMessage(what, bleCallback);
            this.handler.sendMessageDelayed(msg, 200L);
        }
    }

    private synchronized void listenAndTimer(long mTimeMillis, int what) {
        if (this.bleLongTimes != null && this.handler != null) {
            this.tempTimeMillis = mTimeMillis;
            this.bleLongTimes.add(Long.valueOf(mTimeMillis));
            Message msg = this.handler.obtainMessage(what, Long.valueOf(mTimeMillis));
            this.handler.sendMessageDelayed(msg, 3000L);
        }
    }

    public boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public void runOnMainThread(Runnable runnable) {
        if (isMainThread()) {
            runnable.run();
        } else if (this.handler != null) {
            this.handler.post(runnable);
        }
    }

    public boolean isConnected() {
        return this.state == State.CONNECT_SUCCESS;
    }

    public synchronized void removeBleCallback(IBleCallback bleCallback) {
        if (this.bleCallbacks != null && this.bleCallbacks.size() > 0) {
            this.bleCallbacks.remove(bleCallback);
        }
    }

    public synchronized void removeBleCallback(long timeMillis) {
        if (this.bleLongTimes != null && this.bleLongTimes.size() > 0) {
            this.bleLongTimes.remove(Long.valueOf(timeMillis));
        }
    }

    public synchronized boolean refreshDeviceCache() {
        boolean success;
        try {
            Method refresh = BluetoothGatt.class.getMethod("refresh", new Class[0]);
            if (refresh == null || this.bluetoothGatt == null) {
                success = false;
            } else {
                success = ((Boolean) refresh.invoke(getBluetoothGatt(), new Object[0])).booleanValue();
                ViseLog.m1224i("Refreshing result: " + success);
            }
        } catch (Exception e) {
            ViseLog.m1222e("An exception occured while refreshing device" + e);
        }
        return success;
    }

    public synchronized void disconnect() {
        if (this.bluetoothGatt != null) {
            this.bluetoothGatt.disconnect();
        }
    }

    public synchronized void close() {
        ViseLog.m1222e("GATT CLOSE");
        if (this.bluetoothGatt != null) {
            this.bluetoothGatt.close();
        }
    }

    public synchronized void clear() {
        ViseLog.m1222e("clear GATT");
        disconnect();
        refreshDeviceCache();
        close();
        this.bluetoothGatt = null;
        this.bluetoothDevice = null;
        if (this.bleCallbacks != null) {
            this.bleCallbacks.clear();
        }
        if (this.handler != null) {
            this.handler.removeCallbacksAndMessages(null);
        }
    }

    public BluetoothManager getBluetoothManager() {
        return this.bluetoothManager;
    }

    public BluetoothAdapter getBluetoothAdapter() {
        return this.bluetoothAdapter;
    }

    public BluetoothGatt getBluetoothGatt() {
        return this.bluetoothGatt;
    }

    public void setBluetoothGatt(BluetoothGatt gatt) {
        this.bluetoothGatt = gatt;
    }

    public Set<IBleCallback> getBleCallbacks() {
        return this.bleCallbacks;
    }

    public BluetoothGattService getService() {
        return this.service;
    }

    public ViseBluetooth setService(BluetoothGattService service) {
        this.service = service;
        return this;
    }

    public BluetoothGattCharacteristic getCharacteristic() {
        return this.characteristic;
    }

    public ViseBluetooth setCharacteristic(BluetoothGattCharacteristic characteristic) {
        this.characteristic = characteristic;
        return this;
    }

    public BluetoothGattCharacteristic getWriteCharacteristic() {
        return writeCharacteristic;
    }

    public ViseBluetooth setWriteCharacteristic(BluetoothGattCharacteristic characteristic) {
        writeCharacteristic = characteristic;
        return this;
    }

    public BluetoothGattDescriptor getDescriptor() {
        return this.descriptor;
    }

    public ViseBluetooth setDescriptor(BluetoothGattDescriptor descriptor) {
        this.descriptor = descriptor;
        return this;
    }

    public int getOperateTimeout() {
        return this.operateTimeout;
    }

    public ViseBluetooth setOperateTimeout(int operateTimeout) {
        this.operateTimeout = operateTimeout;
        return this;
    }

    public int getConnectTimeout() {
        return this.connectTimeout;
    }

    public ViseBluetooth setConnectTimeout(int connectTimeout) {
        this.connectTimeout = connectTimeout;
        return this;
    }

    public int getScanTimeout() {
        return this.scanTimeout;
    }

    public ViseBluetooth setScanTimeout(int scanTimeout) {
        this.scanTimeout = scanTimeout;
        return this;
    }

    public State getState() {
        return this.state;
    }

    public ViseBluetooth setState(State state) {
        this.state = state;
        return this;
    }

    public StateScan getScanState() {
        return this.scanState;
    }

    public void setScanState(StateScan scanState) {
        this.scanState = scanState;
    }

    public BluetoothLeDevice getConnDevice() {
        return this.connDevice;
    }

    public void setConnDevice(BluetoothLeDevice device) {
        this.connDevice = device;
    }
}
