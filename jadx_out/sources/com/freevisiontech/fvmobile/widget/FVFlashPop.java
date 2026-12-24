package com.freevisiontech.fvmobile.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.utils.ScreenOrientationUtil;

/* JADX INFO: loaded from: classes33.dex */
public class FVFlashPop implements View.OnClickListener {
    public static final int Rotation_0 = 0;
    public static final int Rotation_180 = 180;
    public static final int Rotation_270 = 270;
    public static final int Rotation_90 = 90;
    private OrientationBroad broad;
    private ImageView btnFlashAuto;
    private ImageView btnFlashClose;
    private ImageView btnFlashLong;
    private ImageView btnFlashOpen;
    private FVCameraManager cameraManager;
    private Context context;
    private View view;
    private int mStartAngle = 0;
    private Handler mHandler = new HandlerC09771();

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVFlashPop$1 */
    class HandlerC09771 extends Handler {
        HandlerC09771() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 0:
                    if (FVFlashPop.this.mStartAngle == -270) {
                        FVFlashPop.this.rotateView(-360, FVFlashPop.this.btnFlashAuto, FVFlashPop.this.btnFlashOpen, FVFlashPop.this.btnFlashLong, FVFlashPop.this.btnFlashClose);
                    } else {
                        FVFlashPop.this.rotateView(0, FVFlashPop.this.btnFlashAuto, FVFlashPop.this.btnFlashOpen, FVFlashPop.this.btnFlashLong, FVFlashPop.this.btnFlashClose);
                    }
                    break;
                case 90:
                    if (FVFlashPop.this.mStartAngle == -360) {
                        FVFlashPop.this.mStartAngle = 0;
                    }
                    FVFlashPop.this.rotateView(-90, FVFlashPop.this.btnFlashAuto, FVFlashPop.this.btnFlashOpen, FVFlashPop.this.btnFlashLong, FVFlashPop.this.btnFlashClose);
                    break;
                case 180:
                    FVFlashPop.this.rotateView(-180, FVFlashPop.this.btnFlashAuto, FVFlashPop.this.btnFlashOpen, FVFlashPop.this.btnFlashLong, FVFlashPop.this.btnFlashClose);
                    break;
                case 270:
                    if (FVFlashPop.this.mStartAngle == 0) {
                        FVFlashPop.this.mStartAngle = -360;
                    }
                    FVFlashPop.this.rotateView(-270, FVFlashPop.this.btnFlashAuto, FVFlashPop.this.btnFlashOpen, FVFlashPop.this.btnFlashLong, FVFlashPop.this.btnFlashClose);
                    break;
            }
        }
    }

    public void init(Context context) {
        this.context = context;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968759, (ViewGroup) null);
        this.btnFlashClose = (ImageView) this.view.findViewById(2131756094);
        this.btnFlashAuto = (ImageView) this.view.findViewById(2131756095);
        this.btnFlashOpen = (ImageView) this.view.findViewById(2131756096);
        this.btnFlashLong = (ImageView) this.view.findViewById(2131756093);
        this.btnFlashAuto.setOnClickListener(this);
        this.btnFlashOpen.setOnClickListener(this);
        this.btnFlashClose.setOnClickListener(this);
        this.btnFlashLong.setOnClickListener(this);
        this.broad = new OrientationBroad(this, null);
        IntentFilter filter = new IntentFilter();
        filter.addAction("com.freevison.Orientation");
        context.registerReceiver(this.broad, filter);
        getAngle();
    }

    public void unRegisterListener() {
        if (this.broad != null) {
            this.context.unregisterReceiver(this.broad);
        }
    }

    private class OrientationBroad extends BroadcastReceiver {
        private OrientationBroad() {
        }

        /* synthetic */ OrientationBroad(FVFlashPop x0, HandlerC09771 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                FVFlashPop.this.getAngle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAngle() {
        int angle = ScreenOrientationUtil.getInstance().getOrientation();
        if (angle == 0) {
            this.mHandler.sendEmptyMessage(0);
            return;
        }
        if (angle == 90) {
            this.mHandler.sendEmptyMessage(90);
        } else if (angle == 180) {
            this.mHandler.sendEmptyMessage(180);
        } else if (angle == 270) {
            this.mHandler.sendEmptyMessage(270);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotateView(int angle, View... views) {
        for (View view : views) {
            if (angle != this.mStartAngle) {
                ObjectAnimator animator = ObjectAnimator.ofFloat(view, "rotation", this.mStartAngle, angle);
                animator.setDuration(300L);
                animator.setInterpolator(new LinearInterpolator());
                animator.start();
                animator.addListener(new C09782(angle));
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVFlashPop$2 */
    class C09782 extends AnimatorListenerAdapter {
        final /* synthetic */ int val$angle;

        C09782(int i) {
            this.val$angle = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVFlashPop.this.mStartAngle = this.val$angle;
        }
    }

    public View getView() {
        return this.view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131756093:
                Util.sendIntEventMessge(10006);
                SPUtils.put(this.context, "flash_mode", 10006);
                this.cameraManager.setFlashMode(2);
                break;
            case 2131756094:
                Util.sendIntEventMessge(10005);
                SPUtils.put(this.context, "flash_mode", 10005);
                this.cameraManager.setFlashMode(0);
                break;
            case 2131756095:
                Util.sendIntEventMessge(10003);
                SPUtils.put(this.context, "flash_mode", 10003);
                this.cameraManager.setFlashMode(3);
                break;
            case 2131756096:
                Util.sendIntEventMessge(10004);
                SPUtils.put(this.context, "flash_mode", 10004);
                this.cameraManager.setFlashMode(1);
                break;
        }
    }
}
