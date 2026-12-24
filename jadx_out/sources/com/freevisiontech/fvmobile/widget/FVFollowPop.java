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
public class FVFollowPop implements View.OnClickListener {
    public static final int Rotation_0 = 0;
    public static final int Rotation_180 = 180;
    public static final int Rotation_270 = 270;
    public static final int Rotation_90 = 90;
    private OrientationBroad broad;
    private ImageView btnFollowCloseGray;
    private ImageView btnFollowDrop;
    private ImageView btnFollowFrame;
    private FVCameraManager cameraManager;
    private Context context;
    private View view;
    private int mStartAngle = 0;
    private Handler mHandler = new HandlerC09791();

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVFollowPop$1 */
    class HandlerC09791 extends Handler {
        HandlerC09791() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 0:
                    if (FVFollowPop.this.mStartAngle == -270) {
                        FVFollowPop.this.rotateView(-360, FVFollowPop.this.btnFollowCloseGray, FVFollowPop.this.btnFollowDrop, FVFollowPop.this.btnFollowFrame);
                    } else {
                        FVFollowPop.this.rotateView(0, FVFollowPop.this.btnFollowCloseGray, FVFollowPop.this.btnFollowDrop, FVFollowPop.this.btnFollowFrame);
                    }
                    break;
                case 90:
                    if (FVFollowPop.this.mStartAngle == -360) {
                        FVFollowPop.this.mStartAngle = 0;
                    }
                    FVFollowPop.this.rotateView(-90, FVFollowPop.this.btnFollowCloseGray, FVFollowPop.this.btnFollowDrop, FVFollowPop.this.btnFollowFrame);
                    break;
                case 180:
                    FVFollowPop.this.rotateView(-180, FVFollowPop.this.btnFollowCloseGray, FVFollowPop.this.btnFollowDrop, FVFollowPop.this.btnFollowFrame);
                    break;
                case 270:
                    if (FVFollowPop.this.mStartAngle == 0) {
                        FVFollowPop.this.mStartAngle = -360;
                    }
                    FVFollowPop.this.rotateView(-270, FVFollowPop.this.btnFollowCloseGray, FVFollowPop.this.btnFollowDrop, FVFollowPop.this.btnFollowFrame);
                    break;
            }
        }
    }

    public void init(Context context) {
        this.context = context;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968761, (ViewGroup) null);
        this.btnFollowCloseGray = (ImageView) this.view.findViewById(2131756097);
        this.btnFollowDrop = (ImageView) this.view.findViewById(2131756098);
        this.btnFollowFrame = (ImageView) this.view.findViewById(2131756099);
        this.btnFollowCloseGray.setOnClickListener(this);
        this.btnFollowDrop.setOnClickListener(this);
        this.btnFollowFrame.setOnClickListener(this);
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

        /* synthetic */ OrientationBroad(FVFollowPop x0, HandlerC09791 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                FVFollowPop.this.getAngle();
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
                animator.addListener(new C09802(angle));
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVFollowPop$2 */
    class C09802 extends AnimatorListenerAdapter {
        final /* synthetic */ int val$angle;

        C09802(int i) {
            this.val$angle = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVFollowPop.this.mStartAngle = this.val$angle;
        }
    }

    public View getView() {
        return this.view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131756097:
                Util.sendIntEventMessge(107501);
                SPUtils.put(this.context, "camera_follow", 107501);
                break;
            case 2131756098:
                Util.sendIntEventMessge(107502);
                break;
            case 2131756099:
                Util.sendIntEventMessge(107503);
                break;
        }
    }
}
