package com.freevisiontech.fvmobile.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.v7.app.AlertDialog;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.widget.FVCalibrationExitPop;
import com.freevisiontech.fvmobile.widget.FVCalibrationMessagePop;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationActivity3 extends BaseActivity {

    @Bind({2131755249})
    ImageView btnBack;

    @Bind({2131756127})
    TextView centerTitle;
    private FVCalibrationMessagePop msgPop;

    @Bind({2131755272})
    ProgressBar progressBar;
    private boolean destroyed = false;
    private boolean moveMode = false;
    private boolean moveTimeout = false;
    private boolean isConnected = false;

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968627);
        ButterKnife.bind(this);
        initTitleAndListener();
        countDownTimer();
    }

    private void initTitleAndListener() {
        this.btnBack.setVisibility(0);
        this.centerTitle.setVisibility(0);
        this.centerTitle.setText(2131296592);
        this.btnBack.setOnClickListener(new ViewOnClickListenerC05641());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity3$1 */
    class ViewOnClickListenerC05641 implements View.OnClickListener {
        ViewOnClickListenerC05641() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationActivity3.this.moveTimeout = true;
            FVCalibrationActivity3.this.destroyed = true;
            FVCalibrationActivity3.this.showExitPop();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity3$2 */
    class RunnableC05652 implements Runnable {
        RunnableC05652() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!FVCalibrationActivity3.this.destroyed) {
                FVCalibrationActivity3.this.moveTimeout = true;
                FVCalibrationActivity3.this.isConnected = ViseBluetooth.getInstance().isConnected();
                if (FVCalibrationActivity3.this.isConnected) {
                    FVCalibrationActivity3.this.showPop(true);
                } else {
                    FVCalibrationActivity3.this.showPtzDisConnectedDialog();
                }
            }
        }
    }

    private void countDownTimer() {
        new Handler().postDelayed(new RunnableC05652(), 30000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPtzDisConnectedDialog() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setMessage(2131296657);
        dialog.setCancelable(false);
        dialog.setPositiveButton(2131296632, new DialogInterfaceOnClickListenerC05663());
        dialog.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCalibrationActivity3$3 */
    class DialogInterfaceOnClickListenerC05663 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC05663() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            FVCalibrationActivity3.this.finish();
        }
    }

    private void gotoActivity(boolean success) {
        this.destroyed = true;
        Intent intent = new Intent(this, (Class<?>) FVCalibrationActivity4.class);
        intent.putExtra("success", success);
        startActivity(intent);
        overridePendingTransition(2131034150, 2131034151);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPop(boolean exit) {
        this.moveMode = exit;
        this.msgPop = new FVCalibrationMessagePop(this, exit);
        this.msgPop.show(this.progressBar);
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
                ViseLog.m1222e("FVCalibrationActivity3:command" + ((int) value[0]) + "subcommand" + ((int) value[1]));
                if ((value[0] & 255) == 90) {
                    if ((value[1] & 255) == 23 && (value[2] & 255) != 0 && (value[2] & 255) != 1) {
                        if ((value[2] & 255) == 2) {
                            if (this.msgPop != null && !this.moveMode) {
                                this.msgPop.dismiss();
                                break;
                            }
                        } else {
                            if ((value[2] & 255) == 3) {
                                BleByteUtil.actPTZSettingChange((byte) 23);
                                gotoActivity(true);
                            } else if ((value[2] & 255) == 4) {
                                BleByteUtil.actPTZSettingChange((byte) 23);
                                gotoActivity(false);
                            } else if ((value[2] & 255) == 5) {
                                BleByteUtil.actPTZSettingChange((byte) 23);
                                if (!this.moveTimeout) {
                                    showPop(false);
                                }
                            } else if ((value[2] & 255) == 6) {
                                finish();
                            }
                            break;
                        }
                    }
                } else if ((value[0] & 255) == 165 && (value[1] & 255) == 23 && (value[2] & 255) == 6) {
                    ViseLog.m1222e("界面3退出");
                    if (this.msgPop != null) {
                        this.msgPop.dismiss();
                    }
                    finish();
                    break;
                }
                break;
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        this.destroyed = true;
        showExitPop();
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.destroyed = true;
        EventBusUtil.unregister(this);
        ButterKnife.unbind(this);
        super.onDestroy();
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
