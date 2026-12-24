package com.freevisiontech.fvmobile.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationActivity4 extends BaseActivity {
    private static final int OVER_CALIBRATION_TIMEOUT = 1001;

    @Bind({2131755249})
    ImageView btnBack;

    @Bind({2131755268})
    Button btnNext;

    @Bind({2131756127})
    TextView centerTitle;

    @Bind({2131755269})
    ImageView iconGuide;

    @Bind({2131755273})
    ImageView iconGuide2;

    @Bind({2131755275})
    RelativeLayout rlMsg2;

    @Bind({2131755271})
    TextView tvDescription;

    @Bind({2131755274})
    TextView tvDescription2;
    private boolean isConnected = false;
    private int startFailCount = 0;
    private Handler mHandler = new HandlerC05671();

    static /* synthetic */ int access$008(FVCalibrationActivity4 x0) {
        int i = x0.startFailCount;
        x0.startFailCount = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity4$1 */
    class HandlerC05671 extends Handler {
        HandlerC05671() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1001:
                    ViseLog.m1222e("退出校准通讯超时");
                    FVCalibrationActivity4.access$008(FVCalibrationActivity4.this);
                    if (FVCalibrationActivity4.this.startFailCount < 3) {
                        if (FVCalibrationActivity4.this.isConnected) {
                            FVCalibrationActivity4.this.sendpTZMessage();
                        }
                    } else {
                        FVCalibrationActivity4.this.startFailCount = 0;
                        FVCalibrationActivity4.this.finish();
                    }
                    break;
            }
        }
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968628);
        ButterKnife.bind(this);
        initView();
        initTitleAndListener();
    }

    private void initView() {
        Intent intent = getIntent();
        boolean success = intent.getBooleanExtra("success", false);
        if (success) {
            this.iconGuide.setVisibility(0);
            this.tvDescription.setVisibility(0);
            this.btnNext.setText(2131296605);
            this.iconGuide2.setVisibility(4);
            this.tvDescription2.setVisibility(4);
            this.rlMsg2.setVisibility(4);
            return;
        }
        this.iconGuide2.setVisibility(0);
        this.tvDescription2.setVisibility(0);
        this.rlMsg2.setVisibility(0);
        this.btnNext.setText(2131296604);
        this.iconGuide.setVisibility(4);
        this.tvDescription.setVisibility(4);
    }

    private void initTitleAndListener() {
        this.btnBack.setVisibility(0);
        this.centerTitle.setVisibility(0);
        this.centerTitle.setText(2131296592);
        this.btnBack.setOnClickListener(new ViewOnClickListenerC05682());
        this.btnNext.setOnClickListener(new ViewOnClickListenerC05693());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity4$2 */
    class ViewOnClickListenerC05682 implements View.OnClickListener {
        ViewOnClickListenerC05682() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationActivity4.this.ptzConnectedSendMsgOrClose();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity4$3 */
    class ViewOnClickListenerC05693 implements View.OnClickListener {
        ViewOnClickListenerC05693() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationActivity4.this.ptzConnectedSendMsgOrClose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendpTZMessage() {
        BleByteUtil.setPTZParameters((byte) 23, (byte) 6);
        this.mHandler.sendEmptyMessageDelayed(1001, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ptzConnectedSendMsgOrClose() {
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        if (this.isConnected) {
            sendpTZMessage();
        } else {
            finish();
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
                this.isConnected = false;
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                ViseLog.m1222e("receive data :FVCalibrationActivity:command" + ((int) value[0]) + "subcommand" + ((int) value[1]));
                if ((value[0] & 255) == 165) {
                    if ((value[0] & 255) == 23 && (value[2] & 255) != 0 && (value[2] & 255) != 1 && (value[2] & 255) != 2 && (value[2] & 255) != 3 && (value[2] & 255) != 4 && (value[2] & 255) != 5) {
                        this.startFailCount = 0;
                        finish();
                        break;
                    }
                } else if ((value[0] & 255) == 165 && (value[1] & 255) == 23 && (value[2] & 255) == 6) {
                    if (this.mHandler != null) {
                        this.mHandler.removeMessages(1001);
                    }
                    ViseLog.m1222e("界面4退出");
                    finish();
                    break;
                }
                break;
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        ptzConnectedSendMsgOrClose();
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.mHandler != null) {
            this.mHandler.removeCallbacksAndMessages(null);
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
