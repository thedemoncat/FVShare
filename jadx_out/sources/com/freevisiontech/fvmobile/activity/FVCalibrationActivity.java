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
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationActivity extends BaseActivity {
    private static final int PREPARE_CALIBRATION_TIMEOUT = 1001;

    @Bind({2131755249})
    ImageView btnBack;

    @Bind({2131755268})
    Button btnNext;

    @Bind({2131756127})
    TextView centerTitle;
    private boolean isConnected = false;
    private int startFailCount = 0;
    private Handler mHandler = new HandlerC05561();

    static /* synthetic */ int access$008(FVCalibrationActivity x0) {
        int i = x0.startFailCount;
        x0.startFailCount = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity$1 */
    class HandlerC05561 extends Handler {
        HandlerC05561() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1001:
                    ViseLog.m1222e("准备校准通讯超时");
                    FVCalibrationActivity.access$008(FVCalibrationActivity.this);
                    if (FVCalibrationActivity.this.startFailCount < 3) {
                        if (FVCalibrationActivity.this.isConnected) {
                            FVCalibrationActivity.this.sendPtzMessage();
                        }
                    } else {
                        FVCalibrationActivity.this.startFailCount = 0;
                        Toast.makeText(FVCalibrationActivity.this, FVCalibrationActivity.this.getString(2131296330), 1).show();
                    }
                    break;
            }
        }
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968625);
        ButterKnife.bind(this);
        initTitleAndListener();
    }

    private void initTitleAndListener() {
        this.btnBack.setVisibility(0);
        this.centerTitle.setVisibility(0);
        this.centerTitle.setText(2131296592);
        this.btnBack.setOnClickListener(new ViewOnClickListenerC05572());
        this.btnNext.setOnClickListener(new ViewOnClickListenerC05583());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity$2 */
    class ViewOnClickListenerC05572 implements View.OnClickListener {
        ViewOnClickListenerC05572() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity$3 */
    class ViewOnClickListenerC05583 implements View.OnClickListener {
        ViewOnClickListenerC05583() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationActivity.this.checkConnectedAndSendMessage();
        }
    }

    private void gotoActivity() {
        Intent intent = new Intent(this, (Class<?>) FVCalibrationActivity2.class);
        startActivity(intent);
        overridePendingTransition(2131034150, 2131034151);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkConnectedAndSendMessage() {
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        if (this.isConnected) {
            sendPtzMessage();
        } else {
            showPtzDisConnectedDialog();
        }
    }

    private void showPtzDisConnectedDialog() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setMessage(2131296657);
        dialog.setCancelable(false);
        dialog.setPositiveButton(2131296632, new DialogInterfaceOnClickListenerC05594());
        dialog.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity$4 */
    class DialogInterfaceOnClickListenerC05594 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC05594() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            FVCalibrationActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPtzMessage() {
        BleByteUtil.setPTZParameters((byte) 23, (byte) 1);
        this.mHandler.sendEmptyMessageDelayed(1001, 1000L);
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
                if ((value[0] & 255) == 165 && (value[1] & 255) == 23 && (value[2] & 255) != 0) {
                    if ((value[2] & 255) == 1) {
                        if (this.mHandler != null) {
                            this.mHandler.removeMessages(1001);
                        }
                        this.startFailCount = 0;
                        gotoActivity();
                        break;
                    } else if ((value[2] & 255) == 2 || (value[2] & 255) == 3 || (value[2] & 255) == 4 || (value[2] & 255) != 5) {
                    }
                }
                break;
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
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
