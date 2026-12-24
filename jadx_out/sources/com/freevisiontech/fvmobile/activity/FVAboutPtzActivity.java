package com.freevisiontech.fvmobile.activity;

import android.bluetooth.BluetoothGattCharacteristic;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.BleUpgradeUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.freevisiontech.fvmobile.widget.SelfDialog;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;
import java.io.File;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVAboutPtzActivity extends BaseActivity implements View.OnClickListener {

    @Bind({2131755249})
    ImageView img_back;

    @Bind({2131756129})
    ImageView img_right;
    private SelfDialog selfDialog;

    @Bind({2131755210})
    TextView textGmuBootstrapProgram;

    @Bind({2131755213})
    TextView textGmuFirmwareUpgrade;

    @Bind({2131755212})
    TextView textGmuFirmwareVersion;

    @Bind({2131755211})
    TextView textGmuHardwareVersion;

    @Bind({2131755205})
    TextView textImuBootstrapProgram;

    @Bind({2131755209})
    TextView textImuFirmwareUpgrade;

    @Bind({2131755207})
    TextView textImuFirmwareVersion;

    @Bind({2131755206})
    TextView textImuHardwareVersion;

    @Bind({2131756127})
    TextView tv_center_title;

    @Bind({2131756128})
    TextView tv_right;
    private BluetoothGattCharacteristic writeCharacteristic;
    private boolean connected = false;
    private byte[] gmuContents = null;
    private byte[] imuContents = null;
    private String gmuServerVersion = "";
    private String gmuDownloadFileDir = "";
    private String gmuFirmwareVersion = "";
    private String gmuIsForce = "";
    private String gmuCrc = "";
    private String imuServerVersion = "";
    private String imuDownloadFileDir = "";
    private String imuFirmwareVersion = "";
    private String imuIsForce = "";
    private String imuCrc = "";
    private int mUpgradeType = 1;
    private Handler handler = new HandlerC05471();

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutPtzActivity$1 */
    class HandlerC05471 extends Handler {
        HandlerC05471() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
        }
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968614);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(128);
        Util.hideBottomUIMenu(this);
        ButterKnife.bind(this);
        initTitle();
        initView();
        initData();
        setErrorText();
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            CameraUtils.setFrameLayerNumber(26);
            if (!EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().register(this);
            }
        }
    }

    private void initData() {
        this.connected = ViseBluetooth.getInstance().isConnected();
        if (this.connected) {
            getPtzBatteryInfo();
            compare2Version(1);
            compare2Version(2);
        }
    }

    private void setErrorText() {
        String currentPtzType = MyApplication.CURRENT_PTZ_TYPE;
        if (currentPtzType.equals("VILTA_MOBILE_FM300") || currentPtzType.equals("VILTA_MOBILE_FM210")) {
            if ("00.00.00.00".equals(this.gmuFirmwareVersion)) {
                this.textGmuFirmwareUpgrade.setText(2131296473);
                this.textGmuFirmwareUpgrade.setTextColor(getResources().getColor(2131623986));
            }
            if ("00.00.00.00".equals(this.imuFirmwareVersion)) {
                this.textImuFirmwareUpgrade.setText(2131296473);
                this.textImuFirmwareUpgrade.setTextColor(getResources().getColor(2131623986));
                return;
            }
            return;
        }
        if (currentPtzType.equals("")) {
            if ("00.00.00.00".equals(this.gmuFirmwareVersion)) {
                this.textGmuFirmwareUpgrade.setText(2131296392);
                this.textGmuFirmwareUpgrade.setTextColor(Color.parseColor("#ff4646"));
            }
            if ("00.00.00.00".equals(this.imuFirmwareVersion)) {
                this.textImuFirmwareUpgrade.setText(2131296392);
                this.textImuFirmwareUpgrade.setTextColor(Color.parseColor("#ff4646"));
            }
        }
    }

    private void compare2Version(int type) {
        String serverVersion;
        String downloadFileDir;
        String isforce;
        String crc32;
        String firmwareVersion;
        String ptzType = MyApplication.CURRENT_PTZ_TYPE;
        if (type == 1) {
            serverVersion = SPUtil.getParam(this, ptzType + "gmuVersion", "").toString();
            this.gmuServerVersion = serverVersion;
            downloadFileDir = SPUtil.getParam(this, ptzType + "gmuDownloadFileDir", "").toString();
            this.gmuDownloadFileDir = downloadFileDir;
            isforce = SPUtil.getParam(this, ptzType + "gmuIsforce", "").toString();
            this.gmuIsForce = isforce;
            crc32 = SPUtil.getParam(this, ptzType + "gmuVerifycode", "").toString();
            this.gmuCrc = crc32;
            firmwareVersion = BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING;
            this.gmuFirmwareVersion = firmwareVersion;
        } else {
            serverVersion = SPUtil.getParam(this, ptzType + "imuVersion", "").toString();
            this.imuServerVersion = serverVersion;
            downloadFileDir = SPUtil.getParam(this, ptzType + "imuDownloadFileDir", "").toString();
            this.imuDownloadFileDir = downloadFileDir;
            isforce = SPUtil.getParam(this, ptzType + "imuIsforce", "").toString();
            this.imuIsForce = isforce;
            crc32 = SPUtil.getParam(this, ptzType + "imuVerifycode", "").toString();
            this.imuCrc = crc32;
            firmwareVersion = BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING;
            this.imuFirmwareVersion = firmwareVersion;
        }
        if (!SPUtil.isEmpty(serverVersion) && !SPUtil.isEmpty(downloadFileDir) && !SPUtil.isEmpty(firmwareVersion) && !SPUtil.isEmpty(isforce) && !SPUtil.isEmpty(crc32)) {
            File gmuFile = new File(downloadFileDir);
            if (gmuFile.exists()) {
                if (serverVersion.compareTo(firmwareVersion) > 0) {
                    if (type == 1) {
                        this.gmuContents = BleUpgradeUtil.getInstance().getGMUBinaryFromSDCard();
                        if (this.gmuContents != null) {
                            this.textGmuFirmwareUpgrade.setText(getString(2131296473));
                            this.textGmuFirmwareUpgrade.setTextColor(getResources().getColor(2131623986));
                            return;
                        } else {
                            this.textGmuFirmwareUpgrade.setText(getString(2131296542));
                            this.textGmuFirmwareUpgrade.setTextColor(getResources().getColor(2131623999));
                            return;
                        }
                    }
                    this.imuContents = BleUpgradeUtil.getInstance().getIMUBinaryFromSDCard();
                    if (this.imuContents != null) {
                        this.textImuFirmwareUpgrade.setText(getString(2131296473));
                        this.textImuFirmwareUpgrade.setTextColor(getResources().getColor(2131623986));
                        return;
                    } else {
                        this.textImuFirmwareUpgrade.setText(getString(2131296542));
                        this.textImuFirmwareUpgrade.setTextColor(getResources().getColor(2131623999));
                        return;
                    }
                }
                if (type == 1) {
                    this.textGmuFirmwareUpgrade.setText(getString(2131296542));
                    this.textGmuFirmwareUpgrade.setTextColor(getResources().getColor(2131623999));
                    return;
                } else {
                    this.textImuFirmwareUpgrade.setText(getString(2131296542));
                    this.textImuFirmwareUpgrade.setTextColor(getResources().getColor(2131623999));
                    return;
                }
            }
            if (type == 1) {
                this.textGmuFirmwareUpgrade.setText(getString(2131296542));
                this.textGmuFirmwareUpgrade.setTextColor(getResources().getColor(2131623999));
                return;
            } else {
                this.textImuFirmwareUpgrade.setText(getString(2131296542));
                this.textImuFirmwareUpgrade.setTextColor(getResources().getColor(2131623999));
                return;
            }
        }
        if (type == 1) {
            this.textGmuFirmwareUpgrade.setText(getString(2131296542));
            this.textGmuFirmwareUpgrade.setTextColor(getResources().getColor(2131623999));
        } else {
            this.textImuFirmwareUpgrade.setText(getString(2131296542));
            this.textImuFirmwareUpgrade.setTextColor(getResources().getColor(2131623999));
        }
    }

    private void getPtzBatteryInfo() {
        this.textImuBootstrapProgram.setText(BlePtzParasConstant.GET_IMU_FIRMWARE_BOOT_VERSION);
        this.textImuHardwareVersion.setText(BlePtzParasConstant.GET_IMU_FIRMWARE_ID + "");
        this.textImuFirmwareVersion.setText(BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING);
        this.textGmuBootstrapProgram.setText(BlePtzParasConstant.GET_GMU_FIRMWARE_BOOT_VERSION);
        this.textGmuHardwareVersion.setText(BlePtzParasConstant.GET_GMU_FIRMWARE_ID + "");
        this.textGmuFirmwareVersion.setText(BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING);
    }

    private void setPtzParamatersText() {
        this.textImuBootstrapProgram.setText("");
        this.textImuHardwareVersion.setText("");
        this.textImuFirmwareVersion.setText("");
        this.textImuFirmwareUpgrade.setText("");
        this.textImuFirmwareUpgrade.setEnabled(false);
        this.textGmuBootstrapProgram.setText("");
        this.textGmuHardwareVersion.setText("");
        this.textGmuFirmwareVersion.setText("");
        this.textGmuFirmwareUpgrade.setText("");
        this.textGmuFirmwareUpgrade.setEnabled(false);
    }

    private void initView() {
        this.textGmuFirmwareUpgrade.setOnClickListener(this);
        this.textImuFirmwareUpgrade.setOnClickListener(this);
    }

    private void initTitle() {
        this.img_back.setVisibility(0);
        this.img_back.setImageResource(2130903072);
        this.tv_center_title.setVisibility(0);
        this.tv_center_title.setText(getResources().getString(2131296279));
        this.tv_right.setVisibility(8);
        this.img_right.setVisibility(8);
        this.img_back.setOnClickListener(new ViewOnClickListenerC05482());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutPtzActivity$2 */
    class ViewOnClickListenerC05482 implements View.OnClickListener {
        ViewOnClickListenerC05482() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FVAboutPtzActivity.this.finish();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107708:
                if (CameraUtils.getFrameLayerNumber() == 26) {
                }
                break;
            case 107709:
                if (CameraUtils.getFrameLayerNumber() == 26) {
                    finish();
                }
                break;
            case 107710:
                if (CameraUtils.getFrameLayerNumber() == 26) {
                }
                break;
            case 107711:
                if (CameraUtils.getFrameLayerNumber() == 26) {
                }
                break;
            case 107718:
                if (CameraUtils.getFrameLayerNumber() == 26) {
                    finish();
                    CameraUtils.setFrameLayerNumber(0);
                }
                break;
        }
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EventBusUtil.unregister(this);
        ButterKnife.unbind(this);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().unregister(this);
            }
            CameraUtils.setFrameLayerNumber(22);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131755209:
                if (this.textImuFirmwareUpgrade.getText().equals(getResources().getString(2131296542))) {
                    Toast.makeText(this, getString(2131296543), 0).show();
                } else if (this.textImuFirmwareUpgrade.getText().equals(getResources().getString(2131296473))) {
                    if (this.connected) {
                        ViseLog.m1222e("imuServerVersion" + this.imuServerVersion);
                        this.mUpgradeType = 2;
                        showMyDialog(this.imuContents, this.mUpgradeType, this.imuCrc, this.imuServerVersion, 0);
                    } else {
                        Toast.makeText(this, getString(2131296491), 0).show();
                    }
                }
                break;
            case 2131755213:
                if (this.textGmuFirmwareUpgrade.getText().equals(getResources().getString(2131296542))) {
                    Toast.makeText(this, getString(2131296543), 0).show();
                } else if (this.textGmuFirmwareUpgrade.getText().equals(getResources().getString(2131296473))) {
                    if (this.connected) {
                        ViseLog.m1222e("gmuServerVersion" + this.gmuServerVersion);
                        this.mUpgradeType = 1;
                        showMyDialog(this.gmuContents, this.mUpgradeType, this.gmuCrc, this.gmuServerVersion, 0);
                    } else {
                        Toast.makeText(this, getString(2131296491), 0).show();
                    }
                }
                break;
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
                this.connected = false;
                setPtzParamatersText();
                break;
        }
    }

    public void showMyDialog(byte[] contents, int type, String crc, String version, int isForce) {
        String releasenotes;
        String ptzType = MyApplication.CURRENT_PTZ_TYPE;
        if (type == 1) {
            releasenotes = SPUtil.getParam(this, ptzType + "gmuReleasenotes", "").toString();
        } else {
            releasenotes = SPUtil.getParam(this, ptzType + "imuReleasenotes", "").toString();
        }
        ViseLog.m1222e("升级更新点" + releasenotes);
        this.selfDialog = new SelfDialog(this, contents, type, crc, version, isForce);
        Window window = this.selfDialog.getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.width = -1;
        lp.height = -2;
        window.setAttributes(lp);
        this.selfDialog.setDialogCancleable(false);
        this.selfDialog.setDialogOutsideCancleable(false);
        this.selfDialog.setUpgradePoint(releasenotes);
        this.selfDialog.setYesOnclickListener(getResources().getString(2131296790), new C05493());
        this.selfDialog.setNoOnclickListener(getResources().getString(2131296783), new C05504());
        this.selfDialog.setFinishOnclickListener(getResources().getString(2131296391), new C05515());
        this.selfDialog.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutPtzActivity$3 */
    class C05493 implements SelfDialog.onYesOnclickListener {
        C05493() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onYesOnclickListener
        public void onYesClick() {
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutPtzActivity$4 */
    class C05504 implements SelfDialog.onNoOnclickListener {
        C05504() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onNoOnclickListener
        public void onNoClick() {
            FVAboutPtzActivity.this.selfDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutPtzActivity$5 */
    class C05515 implements SelfDialog.onFinishOnclickListener {
        C05515() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onFinishOnclickListener
        public void onFinishClick(boolean isUpgradeSuccess) {
            FVAboutPtzActivity.this.selfDialog.dismiss();
            if (isUpgradeSuccess) {
                if (FVAboutPtzActivity.this.connected) {
                    if (FVAboutPtzActivity.this.mUpgradeType == 1) {
                        FVAboutPtzActivity.this.textGmuFirmwareVersion.setText(FVAboutPtzActivity.this.gmuServerVersion);
                        FVAboutPtzActivity.this.textGmuFirmwareUpgrade.setText(FVAboutPtzActivity.this.getResources().getString(2131296542));
                        FVAboutPtzActivity.this.textGmuFirmwareUpgrade.setTextColor(FVAboutPtzActivity.this.getResources().getColor(2131623999));
                        BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING = FVAboutPtzActivity.this.gmuServerVersion;
                        return;
                    }
                    FVAboutPtzActivity.this.textImuFirmwareVersion.setText(FVAboutPtzActivity.this.imuServerVersion);
                    FVAboutPtzActivity.this.textImuFirmwareUpgrade.setText(FVAboutPtzActivity.this.getResources().getString(2131296542));
                    FVAboutPtzActivity.this.textImuFirmwareUpgrade.setTextColor(FVAboutPtzActivity.this.getResources().getColor(2131623999));
                    BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING = FVAboutPtzActivity.this.imuServerVersion;
                    return;
                }
                if (FVAboutPtzActivity.this.mUpgradeType == 1) {
                    BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING = FVAboutPtzActivity.this.gmuServerVersion;
                } else {
                    BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING = FVAboutPtzActivity.this.imuServerVersion;
                }
            }
        }
    }

    private String[] setReleasenotesText(String s) {
        if (s.equals("")) {
            return null;
        }
        String substring = s.substring(3, s.length());
        return substring.split("##");
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (BlePtzParasConstant.isFirmwareUpgrading) {
            Toast.makeText(this, getString(2131296793), 1).show();
        } else {
            super.onBackPressed();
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
