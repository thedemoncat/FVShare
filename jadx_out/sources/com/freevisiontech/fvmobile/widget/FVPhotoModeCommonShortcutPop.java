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
import android.widget.PopupWindow;
import android.widget.TextView;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.utils.ScreenOrientationUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVPhotoModeCommonShortcutPop implements View.OnClickListener {
    public static final int Rotation_0 = 0;
    public static final int Rotation_180 = 180;
    public static final int Rotation_270 = 270;
    public static final int Rotation_90 = 90;
    private OrientationBroad broad;
    private ImageView btnItem1;
    private ImageView btnItem2;
    private ImageView btnItem3;
    private ImageView btnItem4;
    private TextView btnNone;
    private FVCameraManager cameraManager;
    private Context context;
    private PopupWindow pop;
    private int type;
    private View view;
    private int mStartAngle = 0;
    private int itemId = 0;
    private Handler mHandler = new HandlerC11091();

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPhotoModeCommonShortcutPop$1 */
    class HandlerC11091 extends Handler {
        HandlerC11091() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 0:
                    if (FVPhotoModeCommonShortcutPop.this.mStartAngle == -270) {
                        FVPhotoModeCommonShortcutPop.this.rotateView(-360, FVPhotoModeCommonShortcutPop.this.btnNone, FVPhotoModeCommonShortcutPop.this.btnItem1, FVPhotoModeCommonShortcutPop.this.btnItem2, FVPhotoModeCommonShortcutPop.this.btnItem3, FVPhotoModeCommonShortcutPop.this.btnItem4);
                    } else {
                        FVPhotoModeCommonShortcutPop.this.rotateView(0, FVPhotoModeCommonShortcutPop.this.btnNone, FVPhotoModeCommonShortcutPop.this.btnItem1, FVPhotoModeCommonShortcutPop.this.btnItem2, FVPhotoModeCommonShortcutPop.this.btnItem3, FVPhotoModeCommonShortcutPop.this.btnItem4);
                    }
                    break;
                case 90:
                    if (FVPhotoModeCommonShortcutPop.this.mStartAngle == -360) {
                        FVPhotoModeCommonShortcutPop.this.mStartAngle = 0;
                    }
                    FVPhotoModeCommonShortcutPop.this.rotateView(-90, FVPhotoModeCommonShortcutPop.this.btnNone, FVPhotoModeCommonShortcutPop.this.btnItem1, FVPhotoModeCommonShortcutPop.this.btnItem2, FVPhotoModeCommonShortcutPop.this.btnItem3, FVPhotoModeCommonShortcutPop.this.btnItem4);
                    break;
                case 180:
                    FVPhotoModeCommonShortcutPop.this.rotateView(-180, FVPhotoModeCommonShortcutPop.this.btnNone, FVPhotoModeCommonShortcutPop.this.btnItem1, FVPhotoModeCommonShortcutPop.this.btnItem2, FVPhotoModeCommonShortcutPop.this.btnItem3, FVPhotoModeCommonShortcutPop.this.btnItem4);
                    break;
                case 270:
                    if (FVPhotoModeCommonShortcutPop.this.mStartAngle == 0) {
                        FVPhotoModeCommonShortcutPop.this.mStartAngle = -360;
                    }
                    FVPhotoModeCommonShortcutPop.this.rotateView(-270, FVPhotoModeCommonShortcutPop.this.btnNone, FVPhotoModeCommonShortcutPop.this.btnItem1, FVPhotoModeCommonShortcutPop.this.btnItem2, FVPhotoModeCommonShortcutPop.this.btnItem3, FVPhotoModeCommonShortcutPop.this.btnItem4);
                    break;
            }
        }
    }

    public void init(Context context, FVCameraManager cameraManager, int type) {
        this.context = context;
        this.cameraManager = cameraManager;
        this.type = type;
        this.view = LayoutInflater.from(context).inflate(2130968783, (ViewGroup) null);
        this.btnNone = (TextView) this.view.findViewById(2131756187);
        this.btnItem1 = (ImageView) this.view.findViewById(2131756188);
        this.btnItem2 = (ImageView) this.view.findViewById(2131756189);
        this.btnItem3 = (ImageView) this.view.findViewById(2131756190);
        this.btnItem4 = (ImageView) this.view.findViewById(2131756191);
        initData();
        initListener();
        getAngle();
    }

    private void initData() {
        switch (this.type) {
            case 0:
                int fsMode = ((Integer) SPUtils.get(this.context, "full_shot", 10024)).intValue();
                if (fsMode == 10025) {
                    this.btnItem1.setAlpha(1.0f);
                    this.itemId = 1;
                } else if (fsMode == 10026) {
                    this.btnItem2.setAlpha(1.0f);
                    this.itemId = 2;
                } else if (fsMode == 10027) {
                    this.btnItem3.setAlpha(1.0f);
                    this.itemId = 3;
                } else if (fsMode == 10028) {
                    this.btnItem4.setAlpha(1.0f);
                    this.itemId = 4;
                }
                this.btnItem1.setVisibility(0);
                this.btnItem1.setImageResource(2130903101);
                this.btnItem2.setVisibility(0);
                this.btnItem2.setImageResource(2130903104);
                this.btnItem3.setVisibility(0);
                this.btnItem3.setImageResource(2130903107);
                this.btnItem4.setVisibility(0);
                this.btnItem4.setImageResource(2130903111);
                break;
            case 1:
                int leMode = ((Integer) SPUtils.get(this.context, "long_exposure_mode", 106205)).intValue();
                if (leMode == 106206) {
                    this.btnItem1.setAlpha(1.0f);
                    this.itemId = 1;
                } else if (leMode == 106207) {
                    this.btnItem2.setAlpha(1.0f);
                    this.itemId = 2;
                }
                this.btnItem1.setVisibility(0);
                this.btnItem1.setImageResource(2130903256);
                break;
            case 2:
                int dpMode = ((Integer) SPUtils.get(this.context, "delay_take_photo_mode", 100011)).intValue();
                if (dpMode == 100012) {
                    this.btnItem1.setAlpha(1.0f);
                    this.itemId = 1;
                } else if (dpMode == 100013) {
                    this.btnItem2.setAlpha(1.0f);
                    this.itemId = 2;
                } else if (dpMode == 10014) {
                    this.btnItem3.setAlpha(1.0f);
                    this.itemId = 3;
                }
                this.btnItem1.setVisibility(0);
                this.btnItem1.setImageResource(2130903155);
                this.btnItem2.setVisibility(0);
                this.btnItem2.setImageResource(2130903159);
                this.btnItem3.setVisibility(0);
                this.btnItem3.setImageResource(2130903151);
                break;
        }
    }

    private void initListener() {
        this.btnNone.setOnClickListener(this);
        this.btnItem1.setOnClickListener(this);
        this.btnItem2.setOnClickListener(this);
        this.btnItem3.setOnClickListener(this);
        this.btnItem4.setOnClickListener(this);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.broad = new OrientationBroad(this, null);
        IntentFilter filter = new IntentFilter();
        filter.addAction("com.freevison.Orientation");
        this.context.registerReceiver(this.broad, filter);
    }

    public void unRegisterListener() {
        if (this.broad != null) {
            this.context.unregisterReceiver(this.broad);
        }
        EventBus.getDefault().unregister(this);
    }

    private class OrientationBroad extends BroadcastReceiver {
        private OrientationBroad() {
        }

        /* synthetic */ OrientationBroad(FVPhotoModeCommonShortcutPop x0, HandlerC11091 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                FVPhotoModeCommonShortcutPop.this.getAngle();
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
            if (this.mStartAngle != angle) {
                ObjectAnimator animator = ObjectAnimator.ofFloat(view, "rotation", this.mStartAngle, angle);
                animator.setDuration(300L);
                animator.setInterpolator(new LinearInterpolator());
                animator.start();
                animator.addListener(new C11102(angle));
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPhotoModeCommonShortcutPop$2 */
    class C11102 extends AnimatorListenerAdapter {
        final /* synthetic */ int val$angle;

        C11102(int i) {
            this.val$angle = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVPhotoModeCommonShortcutPop.this.mStartAngle = this.val$angle;
        }
    }

    public View getView() {
        return this.view;
    }

    public void setPop(PopupWindow pop, FVPhotoModeCommonShortcutPop csPop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C11113(csPop));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPhotoModeCommonShortcutPop$3 */
    class C11113 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVPhotoModeCommonShortcutPop val$csPop;

        C11113(FVPhotoModeCommonShortcutPop fVPhotoModeCommonShortcutPop) {
            this.val$csPop = fVPhotoModeCommonShortcutPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            EventBus.getDefault().unregister(this.val$csPop);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106900:
                if (this.pop != null) {
                    this.pop.dismiss();
                }
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (this.type) {
            case 0:
                switch (v.getId()) {
                    case 2131756187:
                        if (this.pop != null) {
                            this.pop.dismiss();
                        }
                        SPUtils.put(this.context, "full_shot", 10024);
                        Util.sendIntEventMessge(100011);
                        Util.sendIntEventMessge(10056);
                        break;
                    case 2131756188:
                        if (this.itemId != 1) {
                            SPUtils.put(this.context, "full_shot", 10025);
                            Util.sendIntEventMessge(10025);
                            Util.sendIntEventMessge(10055);
                            this.btnItem1.setAlpha(1.0f);
                            this.btnItem3.setAlpha(0.5f);
                            this.btnItem2.setAlpha(0.5f);
                            this.btnItem4.setAlpha(0.5f);
                            this.itemId = 1;
                        }
                        break;
                    case 2131756189:
                        if (this.itemId != 2) {
                            SPUtils.put(this.context, "full_shot", 10026);
                            Util.sendIntEventMessge(10026);
                            Util.sendIntEventMessge(10055);
                            this.btnItem2.setAlpha(1.0f);
                            this.btnItem1.setAlpha(0.5f);
                            this.btnItem3.setAlpha(0.5f);
                            this.btnItem4.setAlpha(0.5f);
                            this.itemId = 2;
                        }
                        break;
                    case 2131756190:
                        if (this.itemId != 3) {
                            SPUtils.put(this.context, "full_shot", 10027);
                            Util.sendIntEventMessge(10027);
                            Util.sendIntEventMessge(10055);
                            this.btnItem3.setAlpha(1.0f);
                            this.btnItem1.setAlpha(0.5f);
                            this.btnItem2.setAlpha(0.5f);
                            this.btnItem4.setAlpha(0.5f);
                            this.itemId = 3;
                        }
                        break;
                    case 2131756191:
                        if (this.itemId != 4) {
                            SPUtils.put(this.context, "full_shot", 10028);
                            Util.sendIntEventMessge(10028);
                            Util.sendIntEventMessge(10055);
                            this.btnItem4.setAlpha(1.0f);
                            this.btnItem1.setAlpha(0.5f);
                            this.btnItem2.setAlpha(0.5f);
                            this.btnItem3.setAlpha(0.5f);
                            this.itemId = 4;
                        }
                        break;
                }
                break;
            case 1:
                switch (v.getId()) {
                    case 2131756187:
                        if (this.pop != null) {
                            this.pop.dismiss();
                        }
                        this.cameraManager.changeCameraManagerMode(1);
                        SPUtils.put(this.context, "long_exposure_mode", 106205);
                        Util.sendIntEventMessge(100011);
                        Util.sendIntEventMessge(106202);
                        break;
                    case 2131756188:
                        if (this.itemId != 1) {
                            SPUtils.put(this.context, "long_exposure_mode", 106206);
                            Util.sendIntEventMessge(106206);
                            Util.sendIntEventMessge(106201);
                            this.btnItem1.setAlpha(1.0f);
                            this.btnItem2.setAlpha(0.5f);
                            this.itemId = 1;
                        }
                        break;
                    case 2131756189:
                        if (this.itemId != 2) {
                            SPUtils.put(this.context, "long_exposure_mode", 106207);
                            Util.sendIntEventMessge(106207);
                            Util.sendIntEventMessge(106201);
                            this.btnItem2.setAlpha(1.0f);
                            this.btnItem1.setAlpha(0.5f);
                            this.itemId = 2;
                        }
                        break;
                }
                break;
            case 2:
                switch (v.getId()) {
                    case 2131756187:
                        if (this.pop != null) {
                            this.pop.dismiss();
                        }
                        SPUtils.put(this.context, "delay_take_photo_mode", 100011);
                        Util.sendIntEventMessge(100011);
                        Util.sendIntEventMessge(10031);
                        break;
                    case 2131756188:
                        if (this.itemId != 1) {
                            SPUtils.put(this.context, "delay_take_photo_mode", 100012);
                            Util.sendIntEventMessge(100012);
                            Util.sendIntEventMessge(10030);
                            this.btnItem1.setAlpha(1.0f);
                            this.btnItem3.setAlpha(0.5f);
                            this.btnItem2.setAlpha(0.5f);
                            this.itemId = 1;
                        }
                        break;
                    case 2131756189:
                        if (this.itemId != 2) {
                            SPUtils.put(this.context, "delay_take_photo_mode", 100013);
                            Util.sendIntEventMessge(100013);
                            Util.sendIntEventMessge(10030);
                            this.btnItem2.setAlpha(1.0f);
                            this.btnItem1.setAlpha(0.5f);
                            this.btnItem3.setAlpha(0.5f);
                            this.itemId = 2;
                        }
                        break;
                    case 2131756190:
                        if (this.itemId != 3) {
                            SPUtils.put(this.context, "delay_take_photo_mode", 10014);
                            Util.sendIntEventMessge(10014);
                            Util.sendIntEventMessge(10030);
                            this.btnItem3.setAlpha(1.0f);
                            this.btnItem1.setAlpha(0.5f);
                            this.btnItem2.setAlpha(0.5f);
                            this.itemId = 3;
                        }
                        break;
                }
                break;
        }
    }
}
