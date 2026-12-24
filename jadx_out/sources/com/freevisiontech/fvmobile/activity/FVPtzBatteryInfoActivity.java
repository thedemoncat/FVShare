package com.freevisiontech.fvmobile.activity;

import android.bluetooth.BluetoothGattCharacteristic;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.umeng.analytics.MobclickAgent;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVPtzBatteryInfoActivity extends BaseActivity {

    @Bind({2131755249})
    ImageView img_back;

    @Bind({2131756129})
    ImageView img_right;

    @Bind({2131755502})
    TextView textChargePercentage;

    @Bind({2131755501})
    TextView textCurrentCapacity;

    @Bind({2131755500})
    TextView textDesignCapacity;

    @Bind({2131755506})
    TextView textElectricCurrent;

    @Bind({2131755504})
    TextView textLifePercentage;

    @Bind({2131755503})
    TextView textNumDischarges;

    @Bind({2131755505})
    TextView textTemperature;

    @Bind({2131755507})
    TextView textVoltage;

    @Bind({2131756127})
    TextView tv_center_title;

    @Bind({2131756128})
    TextView tv_right;
    private BluetoothGattCharacteristic writeCharacteristic;
    private boolean connected = false;
    private Handler handler = new HandlerC06191();
    private Runnable runnable = new RunnableC06202();

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVPtzBatteryInfoActivity$1 */
    class HandlerC06191 extends Handler {
        HandlerC06191() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVPtzBatteryInfoActivity$2 */
    class RunnableC06202 implements Runnable {
        RunnableC06202() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVPtzBatteryInfoActivity.this.getPtzBatteryInfo();
        }
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968659);
        getWindow().setFlags(1024, 1024);
        Util.hideBottomUIMenu(this);
        ButterKnife.bind(this);
        initTitle();
        initView();
        initData();
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            CameraUtils.setFrameLayerNumber(25);
            if (!EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().register(this);
            }
        }
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity
    protected boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity
    protected void receiveEvent(Event event) {
        switch (event.getCode()) {
            case 34:
                setPtzParamatersText();
                break;
        }
    }

    private void initData() {
        this.connected = ViseBluetooth.getInstance().isConnected();
        if (this.connected) {
            this.handler.post(this.runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPtzBatteryInfo() {
        this.textDesignCapacity.setText(BlePtzParasConstant.GET_PTZ_BATTERY_DESIGN_CAPACITY + "mAh");
        this.textChargePercentage.setText(BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY_PERCENTAGE + "%");
        this.textTemperature.setText(BlePtzParasConstant.GET_PTZ_BATTERY_TEMPERATURE + "℃");
        this.textLifePercentage.setText(BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_LIFE_PERCENTAGE + "%");
        this.textCurrentCapacity.setText(BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY + "mAh");
        this.textElectricCurrent.setText(BlePtzParasConstant.GET_PTZ_BATTERY_CAPACITY + "mA");
        this.textNumDischarges.setText(BlePtzParasConstant.GET_PTZ_BATTERY_CIRCULATION_COUNT + "" + getString(2131296442));
        this.textVoltage.setText(BlePtzParasConstant.GET_PTZ_BATTERY_VOLTAGE + "mV");
        this.handler.postDelayed(this.runnable, 1000L);
    }

    private void setPtzParamatersText() {
        this.textDesignCapacity.setText("");
        this.textChargePercentage.setText("");
        this.textTemperature.setText("");
        this.textLifePercentage.setText("");
        this.textCurrentCapacity.setText("");
        this.textElectricCurrent.setText("");
        this.textNumDischarges.setText("");
        this.textVoltage.setText("");
    }

    private void initView() {
    }

    private void initTitle() {
        this.img_back.setVisibility(0);
        this.img_back.setImageResource(2130903072);
        this.tv_center_title.setVisibility(0);
        this.tv_center_title.setText(getResources().getString(2131296691));
        this.tv_right.setVisibility(8);
        this.img_right.setVisibility(8);
        this.img_back.setOnClickListener(new ViewOnClickListenerC06213());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVPtzBatteryInfoActivity$3 */
    class ViewOnClickListenerC06213 implements View.OnClickListener {
        ViewOnClickListenerC06213() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FVPtzBatteryInfoActivity.this.finish();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107708:
                if (CameraUtils.getFrameLayerNumber() == 25) {
                }
                break;
            case 107709:
                if (CameraUtils.getFrameLayerNumber() == 25) {
                    finish();
                }
                break;
            case 107710:
                if (CameraUtils.getFrameLayerNumber() == 25) {
                }
                break;
            case 107711:
                if (CameraUtils.getFrameLayerNumber() == 25) {
                }
                break;
            case 107718:
                if (CameraUtils.getFrameLayerNumber() == 25) {
                    finish();
                    CameraUtils.setFrameLayerNumber(0);
                }
                break;
        }
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.handler != null) {
            this.handler.removeCallbacks(this.runnable);
        }
        EventBusUtil.unregister(this);
        ButterKnife.unbind(this);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().unregister(this);
            }
            CameraUtils.setFrameLayerNumber(22);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }
}
