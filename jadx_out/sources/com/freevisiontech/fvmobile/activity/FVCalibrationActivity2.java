package com.freevisiontech.fvmobile.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v7.app.AlertDialog;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.widget.FVCalibrationExitPop;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationActivity2 extends BaseActivity {
    private static final int START_CALIBRATION_TIMEOUT = 1001;

    @Bind({2131755249})
    ImageView btnBack;

    @Bind({2131755268})
    Button btnNext;

    @Bind({2131756127})
    TextView centerTitle;

    @Bind({2131755269})
    ImageView icon_guide;

    @Bind({2131755270})
    TextView text_guide_tv;
    private boolean isConnected = false;
    private int startFailCount = 0;
    private String mCurrentPtzType = "";
    private Handler mHandler = new HandlerC05601();

    static /* synthetic */ int access$008(FVCalibrationActivity2 x0) {
        int i = x0.startFailCount;
        x0.startFailCount = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity2$1 */
    class HandlerC05601 extends Handler {
        HandlerC05601() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1001:
                    ViseLog.m1222e("开始校准通讯超时");
                    FVCalibrationActivity2.access$008(FVCalibrationActivity2.this);
                    if (FVCalibrationActivity2.this.startFailCount < 3) {
                        if (FVCalibrationActivity2.this.isConnected) {
                            FVCalibrationActivity2.this.sendpTZMessage();
                        }
                    } else {
                        FVCalibrationActivity2.this.startFailCount = 0;
                        Toast.makeText(FVCalibrationActivity2.this, FVCalibrationActivity2.this.getString(2131296330), 1).show();
                    }
                    break;
            }
        }
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968626);
        ButterKnife.bind(this);
        initTitleAndListener();
        changePtzResByType();
    }

    private void changePtzResByType() {
        this.mCurrentPtzType = (String) SPUtils.get(this, "current_ptz_type", "");
        if (this.mCurrentPtzType.equals("VILTA_MOBILE_FM300")) {
            this.icon_guide.setImageResource(2130903137);
        } else if (this.mCurrentPtzType.equals("VILTA_MOBILE_FM210")) {
            this.icon_guide.setImageResource(2130903136);
        }
        this.text_guide_tv.setText(2131296596);
    }

    private void initTitleAndListener() {
        this.btnBack.setVisibility(0);
        this.centerTitle.setVisibility(0);
        this.centerTitle.setText(2131296592);
        this.btnBack.setOnClickListener(new ViewOnClickListenerC05612());
        this.btnNext.setOnClickListener(new ViewOnClickListenerC05623());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity2$2 */
    class ViewOnClickListenerC05612 implements View.OnClickListener {
        ViewOnClickListenerC05612() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationActivity2.this.showExitPop();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity2$3 */
    class ViewOnClickListenerC05623 implements View.OnClickListener {
        ViewOnClickListenerC05623() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationActivity2.this.checkConnectedAndSendMessage();
        }
    }

    private void gotoActivity() {
        Intent intent = new Intent(this, (Class<?>) FVCalibrationActivity3.class);
        startActivity(intent);
        overridePendingTransition(2131034150, 2131034151);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkConnectedAndSendMessage() {
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        if (this.isConnected) {
            sendpTZMessage();
        } else {
            showPtzDisConnectedDialog();
        }
    }

    private void showPtzDisConnectedDialog() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setMessage(2131296657);
        dialog.setCancelable(false);
        dialog.setPositiveButton(2131296632, new DialogInterfaceOnClickListenerC05634());
        dialog.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity2$4 */
    class DialogInterfaceOnClickListenerC05634 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC05634() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            FVCalibrationActivity2.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendpTZMessage() {
        BleByteUtil.setPTZParameters((byte) 23, (byte) 2);
        this.mHandler.sendEmptyMessageDelayed(1001, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showExitPop() {
        FVCalibrationExitPop exitPop = new FVCalibrationExitPop(this);
        exitPop.show(this.btnBack);
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity
    protected boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity
    protected void receiveEvent(Event event) {
        switch (event.getCode()) {
            case 34:
                this.isConnected = false;
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                ViseLog.m1222e("receive data :FVCalibrationActivity:command" + ((int) value[0]) + "subcommand" + ((int) value[1]));
                if ((value[0] & 255) == 165 && (value[1] & 255) == 23 && (value[2] & 255) != 0 && (value[2] & 255) != 1) {
                    if ((value[2] & 255) == 2) {
                        if (this.mHandler != null) {
                            this.mHandler.removeMessages(1001);
                        }
                        this.startFailCount = 0;
                        gotoActivity();
                        break;
                    } else if ((value[2] & 255) != 3 && (value[2] & 255) != 4 && (value[2] & 255) != 5) {
                        finish();
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        showExitPop();
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.mHandler != null) {
            this.mHandler.removeMessages(1001);
        }
        EventBusUtil.unregister(this);
        ButterKnife.unbind(this);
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
