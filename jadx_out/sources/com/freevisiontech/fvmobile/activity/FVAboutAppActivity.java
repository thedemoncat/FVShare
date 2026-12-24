package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.umeng.analytics.MobclickAgent;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVAboutAppActivity extends AppCompatActivity {
    private Activity activity;

    @Bind({2131755249})
    ImageView img_back;

    @Bind({2131756129})
    ImageView img_right;

    @Bind({2131755199})
    ImageView iv_logo;

    @Bind({2131755201})
    TextView tv_app_version;

    @Bind({2131756127})
    TextView tv_center_title;

    @Bind({2131756128})
    TextView tv_right;
    private int logoDownNums = 0;
    Handler handlerAboutApp = new HandlerC05443();

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968613);
        this.activity = this;
        BaseActivityManager.getActivityManager().pushActivity(this);
        getWindow().setFlags(1024, 1024);
        Util.hideBottomUIMenu(this);
        ButterKnife.bind(this);
        initTitle();
        initView();
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            CameraUtils.setFrameLayerNumber(28);
            if (!EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().register(this);
            }
        }
    }

    private void initTitle() {
        this.img_back.setVisibility(0);
        this.img_back.setImageResource(2130903072);
        this.tv_center_title.setVisibility(0);
        this.tv_center_title.setText(getResources().getString(2131296278));
        this.tv_right.setVisibility(8);
        this.img_right.setVisibility(8);
        this.img_back.setOnClickListener(new ViewOnClickListenerC05421());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutAppActivity$1 */
    class ViewOnClickListenerC05421 implements View.OnClickListener {
        ViewOnClickListenerC05421() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FVAboutAppActivity.this.finish();
        }
    }

    private void initView() {
        String appVersionName = getAppVersionName(this);
        if (!appVersionName.equals("")) {
            this.tv_app_version.setText(appVersionName);
        }
        this.iv_logo.setOnClickListener(new ViewOnClickListenerC05432());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutAppActivity$2 */
    class ViewOnClickListenerC05432 implements View.OnClickListener {
        ViewOnClickListenerC05432() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVAboutAppActivity.this.dialogShowUI();
            while (FVAboutAppActivity.this.handlerAboutApp.hasMessages(119)) {
                FVAboutAppActivity.this.handlerAboutApp.removeMessages(119);
            }
            FVAboutAppActivity.this.handlerAboutApp.sendEmptyMessageDelayed(119, 5000L);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutAppActivity$3 */
    class HandlerC05443 extends Handler {
        HandlerC05443() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 119:
                    FVAboutAppActivity.this.logoDownNums = 0;
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dialogShowUI() {
        this.logoDownNums++;
        if (this.logoDownNums == 5) {
            AlertDialog.Builder builder = new AlertDialog.Builder(this.activity);
            builder.setMessage("确认要展示210界面吗?");
            builder.setNegativeButton(2131296474, new DialogInterfaceOnClickListenerC05454());
            builder.setPositiveButton(2131296632, new DialogInterfaceOnClickListenerC05465());
            builder.setCancelable(false);
            builder.show();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutAppActivity$4 */
    class DialogInterfaceOnClickListenerC05454 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC05454() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            FVAboutAppActivity.this.logoDownNums = 0;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVAboutAppActivity$5 */
    class DialogInterfaceOnClickListenerC05465 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC05465() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BaseActivityManager.getActivityManager().popActivityOne(FVHomeActivity.class);
            BaseActivityManager.getActivityManager().popActivityOne(FVAboutAppActivity.class);
            BaseActivityManager.getActivityManager().exitApp();
            CameraUtils.setCameraDeviceSum(3);
            SPUtil.setParam(FVAboutAppActivity.this.activity, "ptz_list_camera_device_sum", 3);
            FVAboutAppActivity.this.startActivity(new Intent(FVAboutAppActivity.this, (Class<?>) FVHomeActivity.class));
        }
    }

    public String getAppVersionName(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo info = packageManager.getPackageInfo(context.getPackageName(), 0);
            return info.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            return "";
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107708:
                if (CameraUtils.getFrameLayerNumber() == 28) {
                }
                break;
            case 107709:
                if (CameraUtils.getFrameLayerNumber() == 28) {
                    finish();
                }
                break;
            case 107710:
                if (CameraUtils.getFrameLayerNumber() == 28) {
                }
                break;
            case 107711:
                if (CameraUtils.getFrameLayerNumber() == 28) {
                }
                break;
            case 107718:
                if (CameraUtils.getFrameLayerNumber() == 28) {
                    finish();
                    CameraUtils.setFrameLayerNumber(0);
                }
                break;
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().unregister(this);
            }
            CameraUtils.setFrameLayerNumber(22);
        }
        if (this.handlerAboutApp != null) {
            this.handlerAboutApp.removeCallbacksAndMessages(null);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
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
