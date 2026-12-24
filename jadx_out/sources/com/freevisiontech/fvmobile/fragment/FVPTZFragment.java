package com.freevisiontech.fvmobile.fragment;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVHelpActivity;
import com.freevisiontech.fvmobile.activity.FVHomeActivity;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.adapter.DeviceAdapter;
import com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback;
import com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback;
import com.freevisiontech.fvmobile.common.BleConstant;
import com.freevisiontech.fvmobile.common.StateScan;
import com.freevisiontech.fvmobile.model.BluetoothLeDevice;
import com.freevisiontech.fvmobile.model.BluetoothLeDeviceStore;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BleDeviceBean;
import com.freevisiontech.fvmobile.utils.BleNotifyDataUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.BlueToothHistoryUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.vise.log.ViseLog;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVPTZFragment extends Fragment implements View.OnClickListener {
    private static final int COMPARE_TO_GMU_AND_IMU_VERSION = 2;
    private static final int DISCONECT_AND_RECONNECT = 3;
    private static final int GET_PTZ_GMU_AND_IMU_VERSION = 1;
    private static final int NEW_BLE_DEVICE_FOUND = 11;
    private static final int SCAN_BLE_DEVICE_TIMEOUT = -1;
    private static final int SCAN_BLE_TIMEOUT_DURATION = 10000;
    public static final String TAG = "FVPTZFragment";
    private DeviceAdapter adapter;
    private BluetoothLeDeviceStore bluetoothLeDeviceStore;
    private String currentPTZType;
    private BluetoothLeDevice device;

    @Bind({2131755612})
    ListView deviceLv;

    @Bind({2131755249})
    ImageView img_back;

    @Bind({2131756263})
    ImageView img_ptz_scan;

    @Bind({2131756129})
    ImageView img_right;

    @Bind({2131756212})
    ImageView iv_ptz_title;

    @Bind({2131755793})
    ImageView iv_refresh_ble;
    private String mImuFirmwareVersion;
    private BluetoothGattCharacteristic mWriteCharacteristic;
    private Animation operatingAnim;
    private PeriodLScanCallback periodLScanCallback;
    private LoadingView progressDialog;
    private FVHomeActivity.PtzMenuSwitcher ptzMenuSwitcher;

    @Bind({2131755786})
    RelativeLayout rl_content_scaning;

    @Bind({2131755789})
    TextView tv_back;

    @Bind({2131756127})
    TextView tv_center_title;

    @Bind({2131755790})
    TextView tv_enter_camera;

    @Bind({2131756261})
    TextView tv_ptz_type_name;

    @Bind({2131756128})
    TextView tv_right;
    private volatile List<BluetoothLeDevice> bluetoothLeDeviceList = new ArrayList();
    private boolean isConnected = false;
    private Boolean autoConnectTimeout = false;
    private boolean isAutoConnect = true;
    private Handler mHandler = new HandlerC08321();
    private PeriodScanCallback periodScanCallback = new C08354();

    public String getCurrentPTZType() {
        return this.currentPTZType;
    }

    public void setCurrentPTZType(String currentPTZType) {
        this.currentPTZType = currentPTZType;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZFragment$1 */
    class HandlerC08321 extends Handler {
        HandlerC08321() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case -1:
                    ViseLog.m1222e("FVPTZFragment SCAN_BLE_DEVICE_TIMEOUT dismiss");
                    if (FVPTZFragment.this.isAutoConnect) {
                        FVPTZFragment.this.ptzMenuSwitcher.onAutoConnectTimeout();
                        FVPTZFragment.this.isAutoConnect = false;
                    } else {
                        if (FVPTZFragment.this.progressDialog != null) {
                            FVPTZFragment.this.progressDialog.dismiss();
                        }
                        FVPTZFragment.this.iv_refresh_ble.clearAnimation();
                    }
                    break;
                case 1:
                    if (FVPTZFragment.this.isConnected) {
                        BleByteUtil.getPTZSingleParameters((byte) 26);
                        FVPTZFragment.this.mHandler.sendEmptyMessageDelayed(2, 500L);
                    }
                    break;
                case 2:
                    FVPTZFragment.this.iv_refresh_ble.clearAnimation();
                    ViseLog.m1222e("FVPTZFragmentCOMPARE_TO_GMU_AND_IMU_VERSION dismiss");
                    FVPTZFragment.this.progressDialog.dismiss();
                    FVPTZFragment.this.ptzMenuSwitcher.hideAutoConnectHint();
                    FVPTZFragment.this.isAutoConnect = false;
                    FVPTZFragment.this.enterMainActivity();
                    break;
                case 3:
                    ViseLog.m1222e("重连");
                    if (FVPTZFragment.this.progressDialog != null) {
                        FVPTZFragment.this.progressDialog.dismiss();
                    }
                    FVPTZFragment.this.progressDialog.show();
                    FVPTZFragment.this.progressDialog.setMessage(FVPTZFragment.this.getString(2131296483));
                    ViseBluetooth.getInstance().connect(FVPTZFragment.this.device, false);
                    break;
                case 11:
                    FVPTZFragment.this.adapter.setDeviceList(FVPTZFragment.this.bluetoothLeDeviceList);
                    if (FVPTZFragment.this.isAutoConnect) {
                        FVPTZFragment.this.checkAutoConnect();
                    }
                    break;
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(2130968812, container, false);
        ButterKnife.bind(this, view);
        initTitle();
        initView();
        initBluetooth();
        return view;
    }

    private void initTitle() {
        this.img_back.setVisibility(8);
        this.tv_right.setVisibility(8);
        this.img_right.setVisibility(0);
        this.img_right.setImageResource(2130903265);
        this.iv_ptz_title.setVisibility(0);
    }

    private void initView() {
        this.img_right.setOnClickListener(this);
        this.tv_back.setOnClickListener(this);
        this.tv_enter_camera.setOnClickListener(this);
        this.iv_refresh_ble.setOnClickListener(this);
        this.ptzMenuSwitcher = ((FVHomeActivity) getActivity()).ptzMenuSwitcher;
        this.operatingAnim = AnimationUtils.loadAnimation(getActivity(), 2131034136);
        this.operatingAnim.setInterpolator(new LinearInterpolator());
        this.progressDialog = new LoadingView(getActivity());
        this.progressDialog.setCancelable(true);
        this.progressDialog.setCanceledOnTouchOutside(false);
    }

    private void initBluetooth() {
        this.bluetoothLeDeviceStore = new BluetoothLeDeviceStore();
        this.adapter = new DeviceAdapter(getActivity());
        this.deviceLv.setAdapter((ListAdapter) this.adapter);
        this.deviceLv.setOnItemClickListener(new C08332());
        if (Build.VERSION.SDK_INT >= 21) {
            this.periodLScanCallback = new C08343();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZFragment$2 */
    class C08332 implements AdapterView.OnItemClickListener {
        C08332() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
            FVPTZFragment.this.stopScan();
            FVPTZFragment.this.iv_refresh_ble.clearAnimation();
            FVPTZFragment.this.device = (BluetoothLeDevice) FVPTZFragment.this.adapter.getItem(position);
            if (FVPTZFragment.this.device != null) {
                if (ViseBluetooth.getInstance().isConnected()) {
                    if (FVPTZFragment.this.device.isConnected()) {
                        ViseLog.m1222e("相同设备,进入主控");
                        FVPTZFragment.this.enterMainActivity();
                        return;
                    }
                    ViseLog.m1222e("不同设备,断开先前设备");
                    if (ViseBluetooth.getInstance().isConnected()) {
                        BleByteUtil.controlDefaultCamSwitch((byte) 87, 1);
                    }
                    ViseBluetooth.getInstance().disconnect();
                    BlePtzParasConstant.restoreFactorySettings();
                    FVPTZFragment.this.mHandler.sendEmptyMessageDelayed(3, 1000L);
                    return;
                }
                ViseLog.m1222e("直接连接");
                if (FVPTZFragment.this.progressDialog != null) {
                    FVPTZFragment.this.progressDialog.dismiss();
                }
                FVPTZFragment.this.progressDialog.show();
                FVPTZFragment.this.progressDialog.setMessage(FVPTZFragment.this.getString(2131296483));
                ViseBluetooth.getInstance().connect(FVPTZFragment.this.device, false);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZFragment$3 */
    class C08343 extends PeriodLScanCallback {
        C08343() {
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback
        public void scanTimeout() {
            ViseLog.m1222e("FVPTZFragment scan over");
            ViseLog.m1222e("FVPTZFragment autoConnect: " + FVPTZFragment.this.autoConnectTimeout);
            ViseLog.m1222e("FVPTZFragment PeriodLScanCallback SCAN_BLE_DEVICE_TIMEOUT dismiss");
            FVPTZFragment.this.mHandler.sendEmptyMessage(-1);
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback
        public void onDeviceFound(BluetoothLeDevice bluetoothLeDevice) {
            if (FVPTZFragment.this.bluetoothLeDeviceStore != null && bluetoothLeDevice != null && bluetoothLeDevice.getName() != null && bluetoothLeDevice.getName().contains("VILTA") && !FVPTZFragment.this.bluetoothLeDeviceStore.getDeviceList().contains(bluetoothLeDevice)) {
                FVPTZFragment.this.bluetoothLeDeviceStore.addDevice(bluetoothLeDevice);
                FVPTZFragment.this.bluetoothLeDeviceList = FVPTZFragment.this.bluetoothLeDeviceStore.getDeviceList();
                FVPTZFragment.this.mHandler.sendEmptyMessageDelayed(11, 100L);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZFragment$4 */
    class C08354 extends PeriodScanCallback {
        C08354() {
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback
        public void scanTimeout() {
            ViseLog.m1222e("FVPTZFragment scan over");
            ViseLog.m1222e("FVPTZFragment autoConnect: " + FVPTZFragment.this.autoConnectTimeout);
            ViseLog.m1222e("FVPTZFragment PeriodScanCallback SCAN_BLE_DEVICE_TIMEOUT dismiss");
            FVPTZFragment.this.mHandler.sendEmptyMessage(-1);
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback
        public void onDeviceFound(BluetoothLeDevice bluetoothLeDevice) {
            if (FVPTZFragment.this.bluetoothLeDeviceStore != null && bluetoothLeDevice != null && bluetoothLeDevice.getName() != null && bluetoothLeDevice.getName().contains("VILTA") && !FVPTZFragment.this.bluetoothLeDeviceStore.getDeviceList().contains(bluetoothLeDevice)) {
                FVPTZFragment.this.bluetoothLeDeviceStore.addDevice(bluetoothLeDevice);
                FVPTZFragment.this.bluetoothLeDeviceList = FVPTZFragment.this.bluetoothLeDeviceStore.getDeviceList();
                FVPTZFragment.this.mHandler.sendEmptyMessageDelayed(11, 100L);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    protected void receiveEvent(Event event) {
        BluetoothLeDevice connDevice;
        switch (event.getCode()) {
            case 17:
                ViseLog.m1222e("FVPTZFragmentConnect Success!");
                this.isConnected = true;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) event.getData();
                ViseBluetooth.getInstance().setBluetoothGatt(bluetoothGatt);
                SPUtils.put(getActivity(), "last_ptz_device_type", this.currentPTZType);
                SPUtils.put(getActivity(), "current_ptz_mac", this.device.getAddress());
                Toast.makeText(getActivity(), getResources().getString(2131296656), 0).show();
                this.device.setConnected(true);
                if (this.adapter != null) {
                    this.adapter.setConnDevice(this.device);
                }
                BleDeviceBean curDevice = new BleDeviceBean();
                curDevice.setPtzType(this.currentPTZType);
                curDevice.setBleName(this.device.getName());
                BlueToothHistoryUtil.saveConnectedDevice(getActivity(), curDevice, this.currentPTZType);
                getGattSerAndChaAndNotify(ViseBluetooth.getInstance().getSupportedGattServices());
                break;
            case 18:
                this.isConnected = false;
                ViseLog.m1222e("FVPTZFragmentACTION_GATT_CONNECTED_TIMEOUT dismiss");
                this.progressDialog.dismiss();
                if (this.autoConnectTimeout.booleanValue()) {
                    showBleList();
                }
                Toast.makeText(getActivity(), getResources().getString(2131296655), 0).show();
                break;
            case 34:
                ViseLog.m1222e("FVPTZFragment Disconnect!");
                if (this.isAutoConnect) {
                    this.ptzMenuSwitcher.hideAutoConnectHint();
                }
                this.isConnected = false;
                boolean isSwitchPTZ = ((Boolean) SPUtils.get(getActivity(), "is_switch_ptz_type", false)).booleanValue();
                if (!isSwitchPTZ) {
                    Toast.makeText(getActivity(), getResources().getString(2131296657), 0).show();
                }
                SPUtils.put(getActivity(), "is_switch_ptz_type", false);
                if (this.adapter != null && (connDevice = this.adapter.getConnDevice()) != null) {
                    connDevice.setConnected(false);
                }
                if (this.progressDialog != null) {
                    this.progressDialog.dismiss();
                }
                this.ptzMenuSwitcher.hideAutoConnectHint();
                if (this.adapter != null) {
                    this.adapter.notifyDataSetChanged();
                }
                break;
            case 68:
                ViseLog.m1222e("write data descriptor");
                if (this.mWriteCharacteristic != null) {
                    this.mHandler.sendEmptyMessageDelayed(1, 500L);
                }
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                if ((value[0] & 255) == 163 && (value[1] & 255) == 26) {
                    ViseLog.m1222e("ptzFragment data :byte[]:" + Arrays.toString(value) + " ,hex: " + HexUtil.encodeHexStr(value));
                    BleNotifyDataUtil.getInstance().init(getActivity());
                    BleNotifyDataUtil.getInstance().setPtzGetParametersNotifyData(value);
                    this.mImuFirmwareVersion = BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING;
                    break;
                }
                break;
        }
    }

    private void getGattSerAndChaAndNotify(List<BluetoothGattService> gattServices) {
        ViseLog.m1222e("gattServices == null :" + (gattServices == null));
        if (gattServices != null) {
            for (BluetoothGattService gattService : gattServices) {
                if (gattService.getUuid().equals(UUID.fromString(BleConstant.SERVICE_UUID_CONFIG))) {
                    Log.e("FVPTZFragment", "获取到服务uuid " + gattService.getUuid());
                    List<BluetoothGattCharacteristic> characteristics = gattService.getCharacteristics();
                    for (BluetoothGattCharacteristic characteristic : characteristics) {
                        int charaProp = characteristic.getProperties();
                        if ((charaProp & 8) > 0) {
                            Log.e("FVPTZFragment", "获取到写入uuid " + characteristic.getUuid());
                            this.mWriteCharacteristic = characteristic;
                            BleByteUtil.setWriteCharacteristic(characteristic);
                            ViseBluetooth.getInstance().setWriteCharacteristic(characteristic);
                        }
                        if ((charaProp & 16) > 0) {
                            Log.e("FVPTZFragment", "获取到读取uuid " + characteristic.getUuid());
                            boolean notification = ViseBluetooth.getInstance().enableCharacteristicNotification(characteristic, false);
                            Log.e("FVPTZFragment", "notify=== " + notification);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startScan(int timeout) {
        ViseLog.m1222e("SERVICE_UUID_CONFIG: " + BleConstant.SERVICE_UUID_CONFIG);
        if (this.bluetoothLeDeviceStore != null) {
            this.bluetoothLeDeviceStore.clear();
        }
        if (this.adapter != null && this.bluetoothLeDeviceList != null) {
            this.bluetoothLeDeviceList.clear();
            this.adapter.setDeviceList(this.bluetoothLeDeviceList);
            this.adapter.notifyDataSetChanged();
        }
        StateScan stateScan = ViseBluetooth.getInstance().getScanState();
        if (stateScan == StateScan.SCAN_PROCESS) {
            stopScan();
        }
        if (Build.VERSION.SDK_INT >= 21) {
            List<ScanFilter> scanFileterList = ViseBluetooth.getInstance().getScanFileterList();
            ScanSettings scanSettings = ViseBluetooth.getInstance().buildScanSettings();
            if (scanFileterList == null || scanSettings == null) {
                throw new IllegalArgumentException("this serviceuuid is Null!");
            }
            ViseBluetooth.getInstance().setScanTimeout(timeout).startScan(scanFileterList, scanSettings, this.periodLScanCallback);
            return;
        }
        String uuid = BleConstant.SERVICE_UUIDS[CameraUtils.getCurrentPageIndex()];
        UUID[] uuids = {UUID.fromString(uuid)};
        ViseBluetooth.getInstance().setScanTimeout(timeout).startLeScan(uuids, this.periodScanCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopScan() {
        if (Build.VERSION.SDK_INT >= 21) {
            ViseBluetooth.getInstance().stopScan(this.periodLScanCallback);
        } else {
            ViseBluetooth.getInstance().stopScan(this.periodScanCallback);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterMainActivity() {
        ViseLog.m1222e("enterMainActivity");
        Intent intent = new Intent(getActivity(), (Class<?>) FVMainActivity.class);
        intent.addFlags(131072);
        startActivityForResult(intent, 0);
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        ViseLog.m1222e("FVHomeActivity ptzfragment resume");
        EventBusUtil.register(this);
    }

    @Override // android.support.v4.app.Fragment
    public void onHiddenChanged(boolean hidden) {
        super.onHiddenChanged(hidden);
        if (hidden) {
            ViseLog.m1222e("PTZFragment hidden true");
            return;
        }
        ViseLog.m1222e("PTZFragment hidden false");
        String lastDeviceType = (String) SPUtils.get(getActivity(), "last_ptz_device_type", "");
        if (this.currentPTZType != null && !this.currentPTZType.equals(lastDeviceType)) {
            ViseLog.m1222e("!currentPTZType.equals(lastDeviceType) ");
            ViseLog.m1222e("disconnect");
            ViseBluetooth.getInstance().disconnect();
        }
        String displayName = "VILTA-M";
        if (CameraUtils.getCurrentPageIndex() == 0) {
            this.img_ptz_scan.setImageResource(2130903048);
            displayName = "VILTA-M";
        } else if (CameraUtils.getCurrentPageIndex() == 1) {
            this.img_ptz_scan.setImageResource(2130903051);
            displayName = "VILTA-S / SE";
        } else if (CameraUtils.getCurrentPageIndex() == 2) {
            this.img_ptz_scan.setImageResource(2130903054);
            displayName = "VILTA-M Pro";
        }
        AssetManager mgr = getActivity().getAssets();
        Typeface tf = Typeface.createFromAsset(mgr, "britannic_bold.ttf");
        this.tv_ptz_type_name.setTextSize(Util.px2sp(38.0f, 1.6f));
        this.tv_ptz_type_name.setTypeface(tf);
        this.tv_ptz_type_name.setText(displayName);
        if (this.adapter != null && this.bluetoothLeDeviceList != null) {
            ViseLog.m1222e("adapter != null :" + (this.adapter != null));
            ViseLog.m1222e("bluetoothLeDeviceList != null :" + (this.bluetoothLeDeviceList != null));
            this.adapter.notifyDataSetChanged();
            startScan(15000);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        ViseLog.m1222e("ptzfragment pause");
        stopScan();
        if (this.iv_refresh_ble != null) {
            this.iv_refresh_ble.clearAnimation();
        }
        EventBusUtil.unregister(this);
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
        ViseLog.m1222e("ptzfragment stop");
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.e("FVPTZFragment", "onDestroy: ptzfragment destory");
        if (this.mHandler != null) {
            this.mHandler.removeCallbacksAndMessages(null);
        }
        ButterKnife.unbind(this);
    }

    public void connectDevice() {
        this.isAutoConnect = true;
        Context context = getActivity();
        this.iv_refresh_ble.startAnimation(this.operatingAnim);
        startScan(5000);
        BluetoothDevice connDevice = getConnectedDevice();
        if (connDevice != null) {
            this.ptzMenuSwitcher.showAutoConnectHint(connDevice.getName());
            if (ViseBluetooth.getInstance().getScanState().equals(StateScan.SCAN_PROCESS)) {
                stopScan();
            }
            this.isAutoConnect = false;
            byte[] scanRecord = new byte[2];
            ViseBluetooth.getInstance().connect(connDevice, false);
            this.device = new BluetoothLeDevice(connDevice, -90, scanRecord, System.currentTimeMillis());
            return;
        }
        if (!BlueToothHistoryUtil.isEmpty(context, this.currentPTZType)) {
            ViseLog.m1222e("!BlueToothHistoryUtil.isEmpty(context,currentPTZType)");
            checkAutoConnect();
        } else {
            this.isAutoConnect = false;
            this.ptzMenuSwitcher.showPtzList();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131755789:
                stopScan();
                this.ptzMenuSwitcher.showPtzSelect();
                break;
            case 2131755790:
                enterMainActivity();
                stopScan();
                break;
            case 2131755793:
                stopScan();
                this.mHandler.postDelayed(new RunnableC08365(), 1000L);
                break;
            case 2131756129:
                Intent intent = new Intent(getActivity(), (Class<?>) FVHelpActivity.class);
                startActivity(intent);
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZFragment$5 */
    class RunnableC08365 implements Runnable {
        RunnableC08365() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVPTZFragment.this.startScan(15000);
            FVPTZFragment.this.iv_refresh_ble.startAnimation(FVPTZFragment.this.operatingAnim);
        }
    }

    private BluetoothDevice getConnectedDevice() {
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        try {
            Method method = BluetoothAdapter.class.getDeclaredMethod("getConnectionState", (Class[]) null);
            method.setAccessible(true);
            int state = ((Integer) method.invoke(adapter, (Object[]) null)).intValue();
            if (state == 2) {
                Set<BluetoothDevice> devices = adapter.getBondedDevices();
                for (BluetoothDevice device : devices) {
                    Method isConnectedMethod = BluetoothDevice.class.getDeclaredMethod("isConnected", (Class[]) null);
                    isConnectedMethod.setAccessible(true);
                    boolean isConnected = ((Boolean) isConnectedMethod.invoke(device, (Object[]) null)).booleanValue();
                    if (isConnected && device.getName().contains("VILTA")) {
                        String ptzType = device.getName().substring(6, 7);
                        if (!ptzType.equals("S") || CameraUtils.getCurrentPageIndex() != 1) {
                            if (!ptzType.equals("X") || CameraUtils.getCurrentPageIndex() != 2) {
                                if (ptzType.equals("M")) {
                                    String tempType = device.getName().substring(6, 11);
                                    if (tempType.equals("M Pro")) {
                                        return device;
                                    }
                                } else if (CameraUtils.getCurrentPageIndex() == 0) {
                                    return device;
                                }
                            } else {
                                return device;
                            }
                        } else {
                            return device;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAutoConnect() {
        String lastPTZDeviceType = (String) SPUtils.get(getActivity(), "last_ptz_device_type", "");
        ViseLog.m1222e("FVPTZFragmentlastPTZDeviceType: " + lastPTZDeviceType);
        ViseLog.m1222e("FVPTZFragmentcurrentPTZTypeName: " + this.currentPTZType);
        ViseLog.m1222e("FVPTZFragmentlastPTZDeviceType.equals(currentPTZTypeName): " + lastPTZDeviceType.equals(this.currentPTZType));
        Log.i("KBein", "FVPTZFragment.checkAutoConnect():--lastPTZDeviceType--" + lastPTZDeviceType);
        Log.i("KBein", "FVPTZFragment.checkAutoConnect():----currentPTZTypeName: " + this.currentPTZType);
        Log.i("KBein", "FVPTZFragment.checkAutoConnect():----lastPTZDeviceType.equals(currentPTZTypeName): " + lastPTZDeviceType.equals(this.currentPTZType));
        if (ViseBluetooth.getInstance().isConnected() && lastPTZDeviceType.equals(this.currentPTZType)) {
            ViseLog.m1222e("ViseBluetooth.getInstance().isConnected()&&lastPTZDeviceType.equals(currentPTZType)");
            this.isAutoConnect = false;
            this.ptzMenuSwitcher.hideAutoConnectHint();
            enterMainActivity();
            return;
        }
        List<BluetoothLeDevice> devices = this.bluetoothLeDeviceStore.getDeviceList();
        int deviceOnline = BlueToothHistoryUtil.findLastDeviceByTypeName(getActivity(), devices, this.currentPTZType);
        ViseLog.m1222e("FVPTZFragmentdeviceOnline: " + deviceOnline);
        if (deviceOnline != -1) {
            ViseLog.m1222e("toConnectLastDevice");
            this.device = devices.get(deviceOnline);
            ViseLog.m1222e("deviceName: " + this.device.getName());
            this.ptzMenuSwitcher.showAutoConnectHint(this.device.getName());
            if (ViseBluetooth.getInstance().getScanState().equals(StateScan.SCAN_PROCESS)) {
                stopScan();
            }
            this.isAutoConnect = false;
            ViseBluetooth.getInstance().connect(this.device, false);
        }
    }

    private void startPropertyAnim(RelativeLayout linearLayout) {
        ObjectAnimator anim = ObjectAnimator.ofFloat(linearLayout, "alpha", 1.0f, 1.0f);
        anim.setDuration(200L);
        anim.addUpdateListener(new C08376());
        anim.start();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZFragment$6 */
    class C08376 implements ValueAnimator.AnimatorUpdateListener {
        C08376() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            float value = ((Float) animation.getAnimatedValue()).floatValue();
            Log.d("zhangphil", value + "");
        }
    }

    private void showBleList() {
        startPropertyAnim(this.rl_content_scaning);
        this.rl_content_scaning.setVisibility(0);
        this.iv_refresh_ble.startAnimation(this.operatingAnim);
        this.autoConnectTimeout = false;
        startScan(15000);
    }
}
