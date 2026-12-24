package com.freevisiontech.fvmobile.widget;

import android.app.Activity;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.adapter.DeviceAdapter;
import com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback;
import com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback;
import com.freevisiontech.fvmobile.common.BleConstant;
import com.freevisiontech.fvmobile.model.BluetoothLeDevice;
import com.freevisiontech.fvmobile.model.BluetoothLeDeviceStore;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.freevisiontech.utils.ScreenOrientationUtil;
import com.vise.log.ViseLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVMainForSearchBluetooth {
    private static final int CONNECTED_AND_NOTIFY_OTHERS = 1003;
    private static final int DISCONECT_AND_RECONNECT = 1002;
    private static final int GET_PTZ_VERSION_FOR_MAIN = 1001;
    public static final String NOTIFY_UUID_CONFIG = "18a50003-11a1-49fc-b05b-be7ede642dc7";
    public static final String WRITE_UUID_CONFIG = "18a50002-11a1-49fc-b05b-be7ede642dc7";
    private DeviceAdapter adapter;
    private BluetoothLeDeviceStore bluetoothLeDeviceStore;
    private OrientationBroadPopup broad;
    private Context context;
    private BluetoothLeDevice device;
    private ListView deviceLv;
    private ImageView iv_search_device;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private Activity mActivity;
    private BluetoothGattCharacteristic mWriteCharacteristic;
    private Animation operatingAnim;
    private View parentView;
    private PeriodLScanCallback periodLScanCallback;
    private PopupWindow pop;
    private TextView tv_no_device;
    private View view;
    private volatile List<BluetoothLeDevice> bluetoothLeDeviceList = new ArrayList();
    private int connectType = 1;
    private boolean isConnected = false;
    private Handler handler = new HandlerC10571();
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC10624();
    private PeriodScanCallback periodScanCallback = new C105911();

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$1 */
    class HandlerC10571 extends Handler {
        HandlerC10571() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case 1002:
                    ViseLog.m1222e("主控切换重连");
                    ViseBluetooth.getInstance().connect(FVMainForSearchBluetooth.this.device, false);
                    break;
                case 1003:
                    if (FVMainForSearchBluetooth.this.isConnected) {
                        EventBusUtil.sendEvent(new Event(120));
                        FVMainForSearchBluetooth.this.pop.dismiss();
                    }
                    break;
            }
        }
    }

    public void init(Activity activity, Context context, int type) {
        this.mActivity = activity;
        this.context = context;
        this.connectType = type;
        this.view = LayoutInflater.from(context).inflate(2130968696, (ViewGroup) null);
        initPop(this.view);
        EventBusUtil.register(this);
        startScanDelay();
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (LinearLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        this.broad = new OrientationBroadPopup(this, null);
        IntentFilter filter = new IntentFilter();
        filter.addAction("com.freevison.Orientation");
        context.registerReceiver(this.broad, filter);
        int orientation = ScreenOrientationUtil.getInstance().getOrientation();
        if (orientation != -1) {
            if (orientation == 0) {
                sendToHandler(10);
            } else if (orientation == 90) {
                sendToHandler(11);
            } else if (orientation == 180) {
                sendToHandler(12);
            } else if (orientation == 270) {
                sendToHandler(13);
            }
        }
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC10602());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC10613());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$2 */
    class ViewOnClickListenerC10602 implements View.OnClickListener {
        ViewOnClickListenerC10602() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMainForSearchBluetooth.this.pop != null) {
                FVMainForSearchBluetooth.this.pop.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$3 */
    class ViewOnClickListenerC10613 implements View.OnClickListener {
        ViewOnClickListenerC10613() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMainForSearchBluetooth.this.pop != null) {
                FVMainForSearchBluetooth.this.pop.dismiss();
            }
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVMainForSearchBluetooth x0, HandlerC10571 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVMainForSearchBluetooth.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVMainForSearchBluetooth.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVMainForSearchBluetooth.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVMainForSearchBluetooth.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$4 */
    class HandlerC10624 extends Handler {
        HandlerC10624() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVMainForSearchBluetooth.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVMainForSearchBluetooth.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVMainForSearchBluetooth.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVMainForSearchBluetooth.this.setHorUiNinety270();
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero180() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = Util.dip2px(this.context, 270.0f);
        linearParams.width = Util.dip2px(this.context, 330.0f);
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = Util.dip2px(this.context, 60.0f);
        linearParams2.width = Util.dip2px(this.context, 330.0f);
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(180.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = Util.dip2px(this.context, 270.0f);
        linearParams.width = Util.dip2px(this.context, 330.0f);
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = Util.dip2px(this.context, 60.0f);
        linearParams2.width = Util.dip2px(this.context, 330.0f);
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = Util.dip2px(this.context, 270.0f);
        linearParams.width = Util.dip2px(this.context, 330.0f);
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = Util.dip2px(this.context, 60.0f);
        linearParams2.width = Util.dip2px(this.context, 330.0f);
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(-90.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety270() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = Util.dip2px(this.context, 270.0f);
        linearParams.width = Util.dip2px(this.context, 330.0f);
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = Util.dip2px(this.context, 60.0f);
        linearParams2.width = Util.dip2px(this.context, 330.0f);
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(90.0f);
    }

    public View getView() {
        return this.view;
    }

    public void setPop(PopupWindow pop, FVMainForSearchBluetooth fvMainForSearchBluetooth) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C10635(fvMainForSearchBluetooth));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$5 */
    class C10635 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVMainForSearchBluetooth val$fvMainForSearchBluetooth;

        C10635(FVMainForSearchBluetooth fVMainForSearchBluetooth) {
            this.val$fvMainForSearchBluetooth = fVMainForSearchBluetooth;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            EventBus.getDefault().unregister(this.val$fvMainForSearchBluetooth);
        }
    }

    public void unRegisterEvent() {
        EventBusUtil.unregister(this);
        if (this.broad != null) {
            this.context.unregisterReceiver(this.broad);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    protected void receiveEvent(Event event) {
        switch (event.getCode()) {
            case 17:
                ViseLog.m1222e("main search connect");
                this.isConnected = true;
                BluetoothGatt bluetoothGatt = (BluetoothGatt) event.getData();
                ViseBluetooth.getInstance().setBluetoothGatt(bluetoothGatt);
                Toast.makeText(this.context, this.context.getResources().getString(2131296656), 0).show();
                getGattSerAndChaAndNotify(bluetoothGatt.getServices());
                break;
            case 18:
                this.isConnected = false;
                Toast.makeText(this.context, this.context.getResources().getString(2131296655), 0).show();
                break;
            case 34:
                ViseLog.m1222e("main search disconnect");
                this.isConnected = false;
                ViseBluetooth.getInstance().close();
                break;
            case 68:
                ViseLog.m1222e("pop write data descriptor");
                if (this.mWriteCharacteristic != null) {
                    this.handler.sendEmptyMessageDelayed(1003, 500L);
                }
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                ViseLog.m1222e("main search data :byte[]:" + Arrays.toString(value) + " ,hex: " + HexUtil.encodeHexStr(value));
                break;
        }
    }

    private void initPop(View view) {
        ImageView iv_close = (ImageView) view.findViewById(2131755608);
        this.iv_search_device = (ImageView) view.findViewById(2131755610);
        this.deviceLv = (ListView) view.findViewById(2131755612);
        this.tv_no_device = (TextView) view.findViewById(2131755611);
        this.operatingAnim = AnimationUtils.loadAnimation(this.context, 2131034136);
        this.operatingAnim.setInterpolator(new LinearInterpolator());
        this.bluetoothLeDeviceStore = new BluetoothLeDeviceStore();
        this.adapter = new DeviceAdapter(this.context);
        this.deviceLv.setAdapter((ListAdapter) this.adapter);
        this.deviceLv.setOnItemClickListener(new C10646());
        if (Build.VERSION.SDK_INT >= 21) {
            this.periodLScanCallback = new C10657();
        }
        iv_close.setOnClickListener(new ViewOnClickListenerC10668());
        this.iv_search_device.setOnClickListener(new ViewOnClickListenerC10679());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$6 */
    class C10646 implements AdapterView.OnItemClickListener {
        C10646() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
            FVMainForSearchBluetooth.this.stopScan();
            FVMainForSearchBluetooth.this.iv_search_device.clearAnimation();
            FVMainForSearchBluetooth.this.device = (BluetoothLeDevice) FVMainForSearchBluetooth.this.adapter.getItem(position);
            if (FVMainForSearchBluetooth.this.device != null) {
                ViseLog.m1222e("connectType" + FVMainForSearchBluetooth.this.connectType);
                ViseBluetooth.getInstance().disconnect();
                BlePtzParasConstant.restoreFactorySettings();
                FVMainForSearchBluetooth.this.handler.sendEmptyMessageDelayed(1002, 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$7 */
    class C10657 extends PeriodLScanCallback {
        C10657() {
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback
        public void scanTimeout() {
            ViseLog.m1222e("scan over");
            if (FVMainForSearchBluetooth.this.iv_search_device != null) {
                FVMainForSearchBluetooth.this.iv_search_device.clearAnimation();
            }
            if (FVMainForSearchBluetooth.this.bluetoothLeDeviceList != null && FVMainForSearchBluetooth.this.bluetoothLeDeviceList.size() <= 0) {
                FVMainForSearchBluetooth.this.deviceLv.setVisibility(8);
                FVMainForSearchBluetooth.this.tv_no_device.setVisibility(0);
            }
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodLScanCallback
        public void onDeviceFound(BluetoothLeDevice bluetoothLeDevice) {
            ViseLog.m1222e("FVMainForSearchBluetooth bluetoothLeDevice: " + bluetoothLeDevice.getName());
            if (FVMainForSearchBluetooth.this.bluetoothLeDeviceStore != null && bluetoothLeDevice != null && bluetoothLeDevice.getName() != null && bluetoothLeDevice.getName().contains("VILTA")) {
                FVMainForSearchBluetooth.this.bluetoothLeDeviceStore.addDevice(bluetoothLeDevice);
                FVMainForSearchBluetooth.this.bluetoothLeDeviceList = FVMainForSearchBluetooth.this.bluetoothLeDeviceStore.getDeviceList();
            }
            FVMainForSearchBluetooth.this.mActivity.runOnUiThread(new AnonymousClass1());
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$7$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVMainForSearchBluetooth.this.adapter.setDeviceList(FVMainForSearchBluetooth.this.bluetoothLeDeviceList);
                FVMainForSearchBluetooth.this.adapter.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$8 */
    class ViewOnClickListenerC10668 implements View.OnClickListener {
        ViewOnClickListenerC10668() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FVMainForSearchBluetooth.this.pop.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$9 */
    class ViewOnClickListenerC10679 implements View.OnClickListener {
        ViewOnClickListenerC10679() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FVMainForSearchBluetooth.this.startScan();
            FVMainForSearchBluetooth.this.iv_search_device.startAnimation(FVMainForSearchBluetooth.this.operatingAnim);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$10 */
    class RunnableC105810 implements Runnable {
        RunnableC105810() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVMainForSearchBluetooth.this.startScan();
            FVMainForSearchBluetooth.this.iv_search_device.startAnimation(FVMainForSearchBluetooth.this.operatingAnim);
        }
    }

    private void startScanDelay() {
        new Handler().postDelayed(new RunnableC105810(), 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startScan() {
        if (this.bluetoothLeDeviceStore != null) {
            this.bluetoothLeDeviceStore.clear();
        }
        if (this.adapter != null && this.bluetoothLeDeviceList != null) {
            this.bluetoothLeDeviceList.clear();
            this.adapter.setDeviceList(this.bluetoothLeDeviceList);
        }
        if (Build.VERSION.SDK_INT >= 21) {
            ViseBluetooth.getInstance().setScanTimeout(15000).startScan(this.periodLScanCallback);
        } else {
            ViseBluetooth.getInstance().setScanTimeout(15000).startScan(this.periodScanCallback);
        }
    }

    public void stopScan() {
        if (Build.VERSION.SDK_INT >= 21) {
            ViseBluetooth.getInstance().stopScan(this.periodLScanCallback);
        } else {
            ViseBluetooth.getInstance().stopScan(this.periodScanCallback);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$11 */
    class C105911 extends PeriodScanCallback {
        C105911() {
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback
        public void scanTimeout() {
            ViseLog.m1222e("scan over");
            FVMainForSearchBluetooth.this.iv_search_device.clearAnimation();
            if (FVMainForSearchBluetooth.this.bluetoothLeDeviceList.size() <= 0) {
                FVMainForSearchBluetooth.this.deviceLv.setVisibility(8);
                FVMainForSearchBluetooth.this.tv_no_device.setVisibility(0);
            }
        }

        @Override // com.freevisiontech.fvmobile.callback.scan.PeriodScanCallback
        public void onDeviceFound(BluetoothLeDevice bluetoothLeDevice) {
            if (FVMainForSearchBluetooth.this.bluetoothLeDeviceStore != null && bluetoothLeDevice != null && bluetoothLeDevice.getName() != null && bluetoothLeDevice.getName().contains("VILTA")) {
                FVMainForSearchBluetooth.this.bluetoothLeDeviceStore.addDevice(bluetoothLeDevice);
                FVMainForSearchBluetooth.this.bluetoothLeDeviceList = FVMainForSearchBluetooth.this.bluetoothLeDeviceStore.getDeviceList();
            }
            FVMainForSearchBluetooth.this.mActivity.runOnUiThread(new AnonymousClass1());
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth$11$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVMainForSearchBluetooth.this.adapter.setDeviceList(FVMainForSearchBluetooth.this.bluetoothLeDeviceList);
            }
        }
    }

    private void getGattSerAndChaAndNotify(List<BluetoothGattService> gattServices) {
        if (gattServices != null) {
            for (BluetoothGattService gattService : gattServices) {
                if (gattService.getUuid().equals(UUID.fromString(BleConstant.SERVICE_UUID_CONFIG))) {
                    ViseLog.m1222e("获取到服务uuid===" + gattService.getUuid());
                    BluetoothGattCharacteristic writeCharacteristic = gattService.getCharacteristic(UUID.fromString("18a50002-11a1-49fc-b05b-be7ede642dc7"));
                    if (writeCharacteristic != null) {
                        ViseLog.m1222e("获取到写入uuid===" + writeCharacteristic.getUuid());
                        this.mWriteCharacteristic = writeCharacteristic;
                        BleByteUtil.setWriteCharacteristic(writeCharacteristic);
                        ViseBluetooth.getInstance().setWriteCharacteristic(writeCharacteristic);
                    }
                    BluetoothGattCharacteristic notifyCharacteristic = gattService.getCharacteristic(UUID.fromString("18a50003-11a1-49fc-b05b-be7ede642dc7"));
                    if (notifyCharacteristic != null) {
                        ViseLog.m1222e("获取到读取uuid=== " + notifyCharacteristic.getUuid());
                        boolean notification = ViseBluetooth.getInstance().enableCharacteristicNotification(notifyCharacteristic, false);
                        ViseLog.m1222e("notification===" + notification);
                    }
                }
            }
        }
    }
}
