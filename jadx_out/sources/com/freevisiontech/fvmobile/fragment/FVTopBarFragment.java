package com.freevisiontech.fvmobile.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Message;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.util.Log;
import android.util.Range;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.cameralib.Size;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVAdvancedSettingAvtivity;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.LogUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.widget.CustomToast;
import com.freevisiontech.fvmobile.widget.FVCameraShortcutPop;
import com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop;
import com.freevisiontech.fvmobile.widget.FVPTZSettingPop;
import com.freevisiontech.utils.ScreenOrientationUtil;
import com.vise.log.ViseLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVTopBarFragment extends Fragment implements View.OnClickListener {
    public static final int Rotation_0 = 0;
    public static final int Rotation_180 = 180;
    public static final int Rotation_270 = 270;
    public static final int Rotation_90 = 90;

    @Bind({2131755796})
    ImageView btnBack;

    @Bind({2131755216})
    ImageView btnCamera;

    @Bind({2131755798})
    ImageView btnCameraStatus;

    @Bind({2131755282})
    ImageView btnSetting;

    @Bind({2131755800})
    ImageView btnVilta;

    @Bind({2131755801})
    ImageView btnViltaStatus;

    @Bind({2131755805})
    LinearLayout btn_bg_color_yellow;
    private FVCameraManager cameraManager;

    @Bind({2131755812})
    ImageView icon_phone_battery;

    @Bind({2131755816})
    ImageView icon_ptz_battery;

    @Bind({2131755795})
    RelativeLayout llRoot;
    private Intent mBatteryStatusIntent;
    private Context mContext;
    private CustomToast mCustomToast;
    private MyCountDownTimer mMyCountDownTimer;
    private PopupWindow popupWindow;
    private BatteryReceiver receiver;

    @Bind({2131755808})
    RelativeLayout rlBack;

    @Bind({2131755797})
    RelativeLayout rlCamera;

    @Bind({2131755806})
    RelativeLayout rlSetting;

    @Bind({2131755799})
    RelativeLayout rlVilta;

    @Bind({2131755802})
    RelativeLayout rl_battery;

    @Bind({2131755814})
    RelativeLayout rl_ptz_battery;

    @Bind({2131755813})
    TextView tv_phone_battery_remain;

    @Bind({2131755817})
    TextView tv_ptz_battery_remain;
    private View view;
    private boolean connected = false;
    private int mStartAngle = 0;
    private Boolean startVideoThread = true;
    private boolean clickable = true;
    private boolean fullShotInvisible = false;
    private String mChargingType = "";
    private boolean mIsFM210ButtonsEnable = true;
    private boolean mIsCharging = false;
    private Handler handler = new Handler();
    private Handler mHandler = new HandlerC08621();
    private Runnable runnable = new RunnableC08682();

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$1 */
    class HandlerC08621 extends Handler {
        HandlerC08621() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            ViseLog.m1222e("FVTopBarFragment rotate: " + String.valueOf(msg.what));
            switch (msg.what) {
                case 0:
                    if (FVTopBarFragment.this.mStartAngle == -270) {
                        FVTopBarFragment.this.rotateView(-360, FVTopBarFragment.this.btnBack, FVTopBarFragment.this.btnCamera, FVTopBarFragment.this.btnVilta, FVTopBarFragment.this.btnSetting);
                    } else {
                        FVTopBarFragment.this.rotateView(0, FVTopBarFragment.this.btnBack, FVTopBarFragment.this.btnCamera, FVTopBarFragment.this.btnVilta, FVTopBarFragment.this.btnSetting);
                    }
                    break;
                case 90:
                    if (FVTopBarFragment.this.mStartAngle == -360) {
                        FVTopBarFragment.this.mStartAngle = 0;
                    }
                    FVTopBarFragment.this.rotateView(-90, FVTopBarFragment.this.btnBack, FVTopBarFragment.this.btnCamera, FVTopBarFragment.this.btnVilta, FVTopBarFragment.this.btnSetting);
                    break;
                case 180:
                    FVTopBarFragment.this.rotateView(-180, FVTopBarFragment.this.btnBack, FVTopBarFragment.this.btnCamera, FVTopBarFragment.this.btnVilta, FVTopBarFragment.this.btnSetting);
                    break;
                case 270:
                    if (FVTopBarFragment.this.mStartAngle == 0) {
                        FVTopBarFragment.this.mStartAngle = -360;
                    }
                    FVTopBarFragment.this.rotateView(-270, FVTopBarFragment.this.btnBack, FVTopBarFragment.this.btnCamera, FVTopBarFragment.this.btnVilta, FVTopBarFragment.this.btnSetting);
                    break;
            }
        }
    }

    private class BatteryReceiver extends BroadcastReceiver {
        private BatteryReceiver() {
        }

        /* synthetic */ BatteryReceiver(FVTopBarFragment x0, HandlerC08621 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int current = intent.getExtras().getInt("level");
            int total = intent.getExtras().getInt("scale");
            int percent = (current * 100) / total;
            if (intent.getAction() == "android.intent.action.BATTERY_CHANGED") {
                FVTopBarFragment.this.mIsCharging = true;
                int status = intent.getIntExtra("status", 1);
                if (status != 2) {
                    FVTopBarFragment.this.mIsCharging = false;
                    if (percent > 75) {
                        FVTopBarFragment.this.icon_phone_battery.setImageResource(2130903123);
                    } else if (percent > 50) {
                        FVTopBarFragment.this.icon_phone_battery.setImageResource(2130903126);
                    } else if (percent > 30) {
                        FVTopBarFragment.this.icon_phone_battery.setImageResource(2130903124);
                    } else {
                        FVTopBarFragment.this.icon_phone_battery.setImageResource(2130903125);
                    }
                    FVTopBarFragment.this.tv_phone_battery_remain.setText(percent + "%");
                } else {
                    FVTopBarFragment.this.icon_phone_battery.setImageResource(2130903148);
                    int type = intent.getIntExtra("plugged", -1);
                    FVTopBarFragment.this.mChargingType = "";
                    switch (type) {
                        case 1:
                            FVTopBarFragment.this.mChargingType = "acCharging";
                            break;
                        case 2:
                            FVTopBarFragment.this.mChargingType = "usbCharging";
                            break;
                        case 4:
                            FVTopBarFragment.this.mChargingType = "wirelessCharging";
                            break;
                    }
                    FVTopBarFragment.this.tv_phone_battery_remain.setText(percent + "%");
                }
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    FVTopBarFragment.this.checkChargingStatus();
                } else if (CameraUtils.getCurrentPageIndex() == 1 && FVTopBarFragment.this.isPtzCanChargePhone()) {
                    FVTopBarFragment.this.checkChargingStatus();
                }
            }
        }
    }

    private boolean isCanChargeByWireless() {
        if (!isPtzCanChargePhone()) {
            return false;
        }
        ArrayList<String> tempGetList = (ArrayList) SPUtils.getDataList(getActivity(), "ptz_fm300_can_charge_by_wireless_list");
        String brand = Build.BRAND;
        String model = Build.MODEL;
        if (brand == null || model == null || tempGetList == null) {
            return false;
        }
        boolean canCharge = false;
        for (String tempModel : tempGetList) {
            String[] canChargeModelInfo = tempModel.split(",");
            if (brand.equals(canChargeModelInfo[0]) && model.equals(canChargeModelInfo[1])) {
                canCharge = true;
            }
        }
        if (!canCharge) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isPtzCanChargePhone() {
        String sn = BlePtzParasConstant.GET_PTZ_SN_CODE;
        if (sn == null) {
            return false;
        }
        if (!sn.substring(3, 4).equals("C") && !sn.substring(3, 4).equals("D")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$2 */
    class RunnableC08682 implements Runnable {
        RunnableC08682() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVTopBarFragment.this.getPtzBatteryInfo();
        }
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        this.view = inflater.inflate(2130968726, container, false);
        ButterKnife.bind(this, this.view);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mContext = getActivity();
        btnStatusRestart();
        initListener();
        initData();
        return this.view;
    }

    private void btnStatusRestart() {
        topBarBtnStatusRestartBlack();
        CameraUtils.setLabelTopBarSelect(-1);
        CameraUtils.setBtnCameraStatus(0);
        CameraUtils.setBtnViltaStatus(0);
    }

    private void getFVCameraManager() {
        FragmentActivity mainActivity = getActivity();
        FVContentFragment contentFragment = (FVContentFragment) mainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        if (contentFragment != null) {
            this.cameraManager = contentFragment.getCameraManager();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$3 */
    class C08693 implements ScreenOrientationUtil.ScreenOrientationListener {
        C08693() {
        }

        @Override // com.freevisiontech.utils.ScreenOrientationUtil.ScreenOrientationListener
        public void onScreenOrientationChanged(int newOrientation) {
            LogUtils.m30v("topFragment", newOrientation + "...............topbar");
            FVTopBarFragment.this.getAngle();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        ScreenOrientationUtil.getInstance().start(getActivity(), new C08693());
        getAngle();
        IntentFilter filter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        this.receiver = new BatteryReceiver(this, null);
        this.mBatteryStatusIntent = getActivity().registerReceiver(this.receiver, filter);
        this.mIsFM210ButtonsEnable = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkChargingStatus() {
        if (!BlePtzParasConstant.hasToastChargingTip && BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH == 1) {
            if (!Util.isSupportWirelessCharge(this.mContext)) {
                this.mCustomToast.customToast(getString(2131296830), 2130903352, 2131427745, 0);
            } else {
                this.mHandler.postDelayed(new RunnableC08704(), 3000L);
            }
            BlePtzParasConstant.hasToastChargingTip = true;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$4 */
    class RunnableC08704 implements Runnable {
        RunnableC08704() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!FVTopBarFragment.this.mIsCharging && FVTopBarFragment.this.mIsFM210ButtonsEnable) {
                FVTopBarFragment.this.mCustomToast.customToast(FVTopBarFragment.this.getString(2131296829), 2130903352, 2131427745, 0);
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        ScreenOrientationUtil.getInstance().stop();
        getActivity().unregisterReceiver(this.receiver);
        this.mIsFM210ButtonsEnable = false;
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
        rotateBattery(angle);
        for (View view : views) {
            if (angle != this.mStartAngle) {
                LogUtils.m30v("animator", this.mStartAngle + "......" + angle);
                ObjectAnimator animator = ObjectAnimator.ofFloat(view, "rotation", this.mStartAngle, angle);
                animator.setDuration(300L);
                animator.setInterpolator(new LinearInterpolator());
                animator.start();
                animator.addListener(new C08715(angle));
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$5 */
    class C08715 extends AnimatorListenerAdapter {
        final /* synthetic */ int val$angle;

        C08715(int i) {
            this.val$angle = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVTopBarFragment.this.mStartAngle = this.val$angle;
        }
    }

    private void rotateBattery(int angle) {
        ViseLog.m1222e("FVTopBarFragment rotate angle: " + angle);
        if (angle != this.mStartAngle) {
            Util.dip2px(getActivity(), 30.0f);
            LogUtils.m30v("animator", this.mStartAngle + "......" + angle);
            ObjectAnimator animatorRotate = ObjectAnimator.ofFloat(this.rl_battery, "rotation", this.mStartAngle, angle);
            ObjectAnimator phoneAnimatorTranslate = ObjectAnimator.ofFloat(this.rl_battery, "translationY", 0.0f, Math.abs(this.rl_battery.getHeight() - this.rl_battery.getTop()));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(animatorRotate).with(phoneAnimatorTranslate);
            animatorSet.setDuration(300L);
            animatorSet.start();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        switch (event.getCode()) {
            case 17:
                this.rl_ptz_battery.setVisibility(0);
                getPtzBatteryInfo();
                if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 0) {
                    this.btnVilta.setImageResource(2130903280);
                    this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                            this.btnVilta.setImageResource(2130903282);
                            this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                        }
                        CameraUtils.setBtnViltaStatus(1);
                    }
                } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 1) {
                    this.btnVilta.setImageResource(2130903273);
                    this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                            this.btnVilta.setImageResource(2130903275);
                            this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                        }
                        CameraUtils.setBtnViltaStatus(2);
                    }
                } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 2) {
                    this.btnVilta.setImageResource(2130903271);
                    this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                            this.btnVilta.setImageResource(2130903284);
                            this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                        }
                        CameraUtils.setBtnViltaStatus(0);
                    }
                } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 3) {
                    this.btnVilta.setImageResource(2130903277);
                    this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                            this.btnVilta.setImageResource(2130903279);
                            this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                        }
                        CameraUtils.setBtnViltaStatus(3);
                    }
                } else {
                    this.btnVilta.setImageResource(2130903271);
                    this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                            this.btnVilta.setImageResource(2130903284);
                            this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                        }
                        CameraUtils.setBtnViltaStatus(0);
                    }
                }
                break;
            case 34:
                this.btnVilta.setImageResource(2130903271);
                this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                        this.btnVilta.setImageResource(2130903284);
                        this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnViltaStatus(0);
                }
                BlePtzParasConstant.SET_PTZ_FOLLOW_MODE = -1;
                this.rl_ptz_battery.setVisibility(4);
                if (this.handler != null) {
                    this.handler.removeCallbacks(this.runnable);
                }
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                if ((value[1] & 255) != 31) {
                    ViseLog.m1222e("upgrade receive data :byte[]:" + Arrays.toString(value) + " ,hex: " + HexUtil.encodeHexStr(value));
                }
                if ((value[0] & 255) == 90) {
                    if ((value[1] & 255) == 5) {
                        if ((value[2] & 255) == 0) {
                            this.btnVilta.setImageResource(2130903280);
                            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                            if (CameraUtils.getCurrentPageIndex() == 2) {
                                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                                    this.btnVilta.setImageResource(2130903282);
                                    this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                                }
                                CameraUtils.setBtnViltaStatus(1);
                            }
                        } else if ((value[2] & 255) == 1) {
                            this.btnVilta.setImageResource(2130903273);
                            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                            if (CameraUtils.getCurrentPageIndex() == 2) {
                                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                                    this.btnVilta.setImageResource(2130903275);
                                    this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                                }
                                CameraUtils.setBtnViltaStatus(2);
                            }
                        } else if ((value[2] & 255) == 2) {
                            this.btnVilta.setImageResource(2130903271);
                            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                            if (CameraUtils.getCurrentPageIndex() == 2) {
                                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                                    this.btnVilta.setImageResource(2130903284);
                                    this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                                }
                                CameraUtils.setBtnViltaStatus(0);
                            }
                        } else {
                            this.btnVilta.setImageResource(2130903277);
                            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                            if (CameraUtils.getCurrentPageIndex() == 2) {
                                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                                    this.btnVilta.setImageResource(2130903279);
                                    this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                                }
                                CameraUtils.setBtnViltaStatus(3);
                            }
                            boolean interceptor = ((Boolean) SPUtils.get(getActivity(), "pop_show_outside_click_interceptor", false)).booleanValue();
                            if (interceptor) {
                                Util.sendIntEventMessge(106980);
                                Util.isPovReverTimeLapse(getActivity());
                            }
                            if (CameraUtils.isFullShotIng()) {
                                if (this.connected) {
                                    BleByteUtil.actPTZSettingChange((byte) 16);
                                }
                                CameraUtils.setFullCameraErrorCode("3");
                                Util.sendIntEventMessge(106406);
                                Util.isPovReverPano(getActivity());
                            }
                            MoveTimelapseUtil.getInstance();
                            if (MoveTimelapseUtil.getCameraVideoSymbolStart() == 1) {
                                new Handler().postDelayed(new RunnableC08726(), 200L);
                            }
                            MoveTimelapseUtil.getInstance();
                            if (MoveTimelapseUtil.getCameraTrackingStart() == 1) {
                                if (this.connected) {
                                    BleByteUtil.actPTZSettingChange((byte) 16);
                                }
                                boolean followIng = CameraUtils.isFollowIng();
                                if (followIng) {
                                    Util.sendIntEventMessge(106404);
                                    Util.isPovTracking(getActivity());
                                }
                            }
                        }
                        break;
                    } else if ((value[1] & 255) == 24) {
                        BleByteUtil.ackPTZPanorama((byte) 24, (byte) (value[2] & 255));
                        if ((value[2] & 255) == 2) {
                            this.mCustomToast.customToast(getString(2131296821), 2130903352, 2131427745, 0);
                            BleByteUtil.ackPTZPanorama((byte) 24, (byte) 2);
                            break;
                        } else if ((value[2] & 255) == 1 && this.mIsFM210ButtonsEnable) {
                            if (this.mCustomToast != null) {
                                this.mCustomToast.hide();
                            }
                            if (!Util.isSupportWirelessCharge(this.mContext)) {
                                this.mCustomToast.customToast(getString(2131296830), 2130903352, 2131427745, 0);
                            } else {
                                this.mHandler.postDelayed(new RunnableC08737(), 5000L);
                            }
                            break;
                        }
                    } else if ((value[1] & 255) == 70 || (value[1] & 255) == 72 || (value[1] & 255) == 86) {
                        if (this.mIsFM210ButtonsEnable) {
                            processDataForX(value);
                        }
                        break;
                    } else if ((value[1] & 255) == 80) {
                        BleByteUtil.ackPTZPanorama((byte) 80, (byte) 1);
                        Util.sendIntEventMessge(107752);
                        ViseLog.m1222e("ViltaX--CAMERA_FLASH_MODE_CHANGE----闪光灯更改");
                        break;
                    } else if ((value[1] & 255) == 81 && this.mIsFM210ButtonsEnable) {
                        BleByteUtil.ackPTZPanorama((byte) 81, (byte) 1);
                        Util.sendIntEventMessge(107753);
                        ViseLog.m1222e("ViltaX--CAMERA_FLASH_MODE_CHANGE----白平衡更改");
                        break;
                    }
                } else if ((value[0] & 255) == 165 && (value[1] & 255) == 5) {
                    if ((value[2] & 255) == 0) {
                        this.btnVilta.setImageResource(2130903280);
                        this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                                this.btnVilta.setImageResource(2130903282);
                                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                            }
                            CameraUtils.setBtnViltaStatus(1);
                        }
                    } else if ((value[2] & 255) == 1) {
                        this.btnVilta.setImageResource(2130903273);
                        this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                                this.btnVilta.setImageResource(2130903275);
                                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                            }
                            CameraUtils.setBtnViltaStatus(2);
                        }
                    } else if ((value[2] & 255) == 2) {
                        this.btnVilta.setImageResource(2130903271);
                        this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                                this.btnVilta.setImageResource(2130903284);
                                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                            }
                            CameraUtils.setBtnViltaStatus(0);
                        }
                    } else {
                        this.btnVilta.setImageResource(2130903277);
                        this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                                this.btnVilta.setImageResource(2130903279);
                                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                            }
                            CameraUtils.setBtnViltaStatus(3);
                        }
                        boolean interceptor2 = ((Boolean) SPUtils.get(getActivity(), "pop_show_outside_click_interceptor", false)).booleanValue();
                        if (interceptor2) {
                            Util.sendIntEventMessge(106980);
                            Util.isPovReverTimeLapse(getActivity());
                        }
                        if (CameraUtils.isFullShotIng()) {
                            if (this.connected) {
                                BleByteUtil.actPTZSettingChange((byte) 16);
                            }
                            CameraUtils.setFullCameraErrorCode("3");
                            Util.sendIntEventMessge(106406);
                            Util.isPovReverPano(getActivity());
                        }
                        MoveTimelapseUtil.getInstance();
                        if (MoveTimelapseUtil.getCameraVideoSymbolStart() == 1) {
                            new Handler().postDelayed(new RunnableC08748(), 200L);
                        }
                        MoveTimelapseUtil.getInstance();
                        if (MoveTimelapseUtil.getCameraTrackingStart() == 1) {
                            if (this.connected) {
                                BleByteUtil.actPTZSettingChange((byte) 16);
                            }
                            boolean followIng2 = CameraUtils.isFollowIng();
                            if (followIng2) {
                                Util.sendIntEventMessge(106404);
                                Util.isPovTracking(getActivity());
                            }
                        }
                    }
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$6 */
    class RunnableC08726 implements Runnable {
        RunnableC08726() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 2 || MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 3) {
                if (ViseBluetooth.getInstance().isConnected()) {
                    BleByteUtil.actPTZSettingChange((byte) 16);
                }
                Util.sendIntEventMessge(106405);
                Util.isPovReverTimeLapse(FVTopBarFragment.this.getActivity());
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$7 */
    class RunnableC08737 implements Runnable {
        RunnableC08737() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!FVTopBarFragment.this.mIsCharging) {
                FVTopBarFragment.this.mCustomToast.customToast(FVTopBarFragment.this.getString(2131296829), 2130903352, 2131427745, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$8 */
    class RunnableC08748 implements Runnable {
        RunnableC08748() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 2 || MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 3) {
                if (ViseBluetooth.getInstance().isConnected()) {
                    BleByteUtil.actPTZSettingChange((byte) 16);
                }
                Util.sendIntEventMessge(106405);
                Util.isPovReverTimeLapse(FVTopBarFragment.this.getActivity());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setMenuAndReturnKey() {
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (this.popupWindow == null || (!this.popupWindow.isShowing() && CameraUtils.getLlRootBackgroundColor() && CameraUtils.getFrameLayerNumber() == 0)) {
                if (CameraUtils.isRecordingIng() && CameraUtils.getBooRecordStarted()) {
                    if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 1) {
                    }
                    return;
                }
                if (!CameraUtils.isFollowIng() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                    int cameraHandModel3 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107211)).intValue();
                    if (cameraHandModel3 == 107211 && getTopBarBgColorStatusIsYellow() == 0 && CameraUtils.getLabelTopBarSelect() == -1) {
                        int selectValue = CameraUtils.getLabelTopBarSelect();
                        if (selectValue == -1) {
                            selectValue = 0;
                        }
                        topBarBtnStatusOneIsYellow(selectValue);
                    } else {
                        int selectValue2 = CameraUtils.getLabelTopBarSelect();
                        if (selectValue2 == -1) {
                            selectValue2 = 0;
                        }
                        topBarBtnStatusOneIsYellow(selectValue2);
                        int status = getTopBarBgColorStatusIsYellow();
                        new Handler().postDelayed(new RunnableC08759(status), 10L);
                    }
                    if (CameraUtils.getLabelTopBarSelect() == 1) {
                        CameraUtils.setLabelTopBarSelectMemory(4);
                        CameraUtils.setLabelTopBarSelect(4);
                    } else if (CameraUtils.getLabelTopBarSelect() == 2) {
                        CameraUtils.setLabelTopBarSelectMemory(1);
                        CameraUtils.setLabelTopBarSelect(1);
                    } else if (CameraUtils.getLabelTopBarSelect() == 3) {
                        CameraUtils.setLabelTopBarSelectMemory(2);
                        CameraUtils.setLabelTopBarSelect(2);
                    } else if (CameraUtils.getLabelTopBarSelect() == 4) {
                        CameraUtils.setLabelTopBarSelectMemory(3);
                        CameraUtils.setLabelTopBarSelect(3);
                    } else if (CameraUtils.getLabelTopBarSelect() == -1) {
                        int selectMemory = CameraUtils.getLabelTopBarSelectMemory();
                        if (selectMemory == -1) {
                            selectMemory = 3;
                        }
                        CameraUtils.setLabelTopBarSelect(selectMemory);
                        CameraUtils.setLabelTopBarSelectMemory(selectMemory);
                    }
                    int cameraHandModel2 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107211)).intValue();
                    if (cameraHandModel2 == 107211 && getTopBarBgColorStatusIsYellow() == 0 && CameraUtils.getLabelTopBarSelect() != -1) {
                        setTopBarSelectViewColor();
                    } else {
                        setTopBarSelectViewColorAnimation();
                    }
                    int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107211)).intValue();
                    if (cameraHandModel == 107211) {
                        Util.sendIntEventMessge(107745);
                    }
                    if (CameraUtils.getFrameLayerNumber() == 0) {
                        int cameraParameterDisplay = ((Integer) SPUtils.get(this.mContext, "label_camera_parameter_display", 107738)).intValue();
                        if (cameraParameterDisplay == 107738) {
                            Util.sendIntEventMessge(107740);
                        }
                    }
                    if (CameraUtils.getLabelTopBarSelect() == 3 || CameraUtils.getLabelTopBarSelect() == 2) {
                        CameraUtils.setTopBarStatusHaveAnimation(true);
                        Util.sendIntEventMessge(107703);
                        return;
                    }
                    return;
                }
                return;
            }
            if (CameraUtils.isRecordingIng() && CameraUtils.getBooRecordStarted()) {
                if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 1) {
                }
                return;
            }
            if (!CameraUtils.isFollowIng() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                Util.sendIntEventMessge(107704);
                if ((CameraUtils.getLabelTopBarSelect() == 3 || CameraUtils.getLabelTopBarSelect() == 2) && CameraUtils.getFrameLayerNumber() == 0) {
                    new Handler().postDelayed(new RunnableC086310(), 50L);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$9 */
    class RunnableC08759 implements Runnable {
        final /* synthetic */ int val$status;

        RunnableC08759(int i) {
            this.val$status = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            FVTopBarFragment.this.topBarImageStatusAnimation(this.val$status);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$10 */
    class RunnableC086310 implements Runnable {
        RunnableC086310() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVTopBarFragment.this.setMenuAndReturnKey();
        }
    }

    private void processDataForX(byte[] value) {
        String mfA;
        String mfB;
        String wtA;
        String wtB;
        if ((value[0] & 255) == 90) {
            if ((value[1] & 255) == 70) {
                ViseLog.m1222e("ViltaX--0x46--data--" + HexUtil.encodeHexStr(value));
                switch (value[2] & 255) {
                    case 1:
                        ViseLog.m1222e("ViltaX1：菜单键单击：菜单/返回   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 1);
                        setMenuAndReturnKey();
                        break;
                    case 2:
                        ViseLog.m1222e("ViltaX2：菜单键长按：菜单消失   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 2);
                        CameraUtils.setMenuKeyIsLongPress(true);
                        CameraUtils.setLabelTopBarSelectMemory(-1);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            CameraUtils.setLabelTopBarSelect(-1);
                            Util.sendIntEventMessge(107705);
                            int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107211)).intValue();
                            if (cameraHandModel == 107211 && !CameraUtils.getCameraHandModelBgColorIsYellow()) {
                                Util.sendIntEventMessge(107746);
                                break;
                            }
                        }
                        break;
                    case 3:
                        ViseLog.m1222e("ViltaX3：确认键单击：确认/DISP   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            if (CameraUtils.isRecordingIng() && CameraUtils.getBooRecordStarted()) {
                                if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 1) {
                                }
                            } else if (!CameraUtils.isFollowIng() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                                if (CameraUtils.getLabelTopBarSelect() == -1) {
                                    int cameraHandModel2 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
                                    if (cameraHandModel2 == 107212) {
                                        if (CameraUtils.getFrameLayerNumber() == 0) {
                                            if (!CameraUtils.getMarkPointUIIsVisible()) {
                                                Util.sendIntEventMessge(107737);
                                            }
                                        } else {
                                            Util.sendIntEventMessge(107703);
                                        }
                                    } else {
                                        boolean manualOptionOpened = CameraUtils.getCameraHandModel();
                                        if (manualOptionOpened) {
                                            Util.sendIntEventMessge(107213);
                                        }
                                    }
                                } else {
                                    Util.sendIntEventMessge(107703);
                                }
                                break;
                            }
                        }
                        break;
                    case 4:
                        ViseLog.m1222e("ViltaX4：确认键长按：关闭手动调参");
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 4);
                        break;
                    case 5:
                        ViseLog.m1222e("ViltaX5：相册键单击：进入相册");
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 5);
                        EventBusUtil.sendEvent(new Event(56));
                        break;
                    case 6:
                        ViseLog.m1222e("ViltaX6：相册键长按：rsv");
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 6);
                        break;
                    case 7:
                        ViseLog.m1222e("ViltaX7：闪关灯键单击：开/关闪光灯   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 7);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            boolean interceptor = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                            if (!interceptor && !CameraUtils.getIsBooleanTimeLapseUIShow() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1 && !CameraUtils.isFollowIng()) {
                                if (CameraUtils.getFrameLayerNumber() != 0) {
                                    int topBarSelectMemory = CameraUtils.getLabelTopBarSelectMemory();
                                    Util.sendIntEventMessge(107705);
                                    CameraUtils.setLabelTopBarSelectMemory(topBarSelectMemory);
                                    Util.sendIntEventMessge(107744);
                                } else {
                                    int lensMode = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                                    if (lensMode != 10101) {
                                        int flashMode = ((Integer) SPUtils.get(getActivity(), "flash_mode", 10003)).intValue();
                                        if (flashMode == 10003) {
                                            Util.sendIntEventMessge(107721);
                                        } else if (flashMode == 10004) {
                                            Util.sendIntEventMessge(107723);
                                        } else if (flashMode == 10006) {
                                            Util.sendIntEventMessge(107720);
                                        } else if (flashMode == 10005) {
                                            Util.sendIntEventMessge(107722);
                                        }
                                    }
                                }
                                break;
                            }
                        }
                        break;
                    case 8:
                        ViseLog.m1222e("ViltaX8：闪关灯键长按：rsv   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 8);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            Util.sendIntEventMessge(107722);
                        }
                        break;
                    case 9:
                        ViseLog.m1222e("ViltaX9：EV 键单击：EV 调参   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 9);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            boolean interceptor2 = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                            if (!interceptor2 && !CameraUtils.getIsBooleanTimeLapseUIShow() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                                getFVCameraManager();
                                if (this.cameraManager != null && this.cameraManager.isCameraOpened()) {
                                    if (this.cameraManager.getCameraManagerType() == 2) {
                                        int cameraLevel = FVCameraManager.GetCameraLevel(this.mContext);
                                        if (cameraLevel == 2) {
                                            EventBusUtil.sendEvent(new Event(151));
                                        } else {
                                            Util.sendIntEventMessge(107705);
                                            int seMemory = CameraUtils.getLabelTopBarSelectMemory();
                                            Util.sendIntEventMessge(107742);
                                            CameraUtils.setLabelTopBarSelectMemory(seMemory);
                                            Util.sendIntEventMessge(107715);
                                        }
                                    } else {
                                        EventBusUtil.sendEvent(new Event(150));
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    case 10:
                        ViseLog.m1222e("ViltaX10：EV 键长按：rsv   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 16);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            getFVCameraManager();
                            if (this.cameraManager != null && this.cameraManager.isCameraOpened()) {
                                if (this.cameraManager.getCameraManagerType() == 2) {
                                    int cameraLevel2 = FVCameraManager.GetCameraLevel(this.mContext);
                                    if (cameraLevel2 == 2) {
                                        EventBusUtil.sendEvent(new Event(151));
                                    } else {
                                        Util.sendIntEventMessge(107743);
                                        Util.sendIntEventMessge(107212);
                                    }
                                } else {
                                    EventBusUtil.sendEvent(new Event(150));
                                }
                                break;
                            }
                        }
                        break;
                    case 11:
                        ViseLog.m1222e("ViltaXISO 键单击：ISO 调参   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 17);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            boolean interceptor3 = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                            if (!interceptor3 && !CameraUtils.getIsBooleanTimeLapseUIShow() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                                getFVCameraManager();
                                if (this.cameraManager != null && this.cameraManager.isCameraOpened()) {
                                    if (this.cameraManager.getCameraManagerType() == 2) {
                                        int cameraLevel3 = FVCameraManager.GetCameraLevel(this.mContext);
                                        if (cameraLevel3 == 2) {
                                            EventBusUtil.sendEvent(new Event(151));
                                        } else {
                                            Util.sendIntEventMessge(107705);
                                            int seMemory2 = CameraUtils.getLabelTopBarSelectMemory();
                                            Util.sendIntEventMessge(107742);
                                            CameraUtils.setLabelTopBarSelectMemory(seMemory2);
                                            Util.sendIntEventMessge(107717);
                                        }
                                    } else {
                                        EventBusUtil.sendEvent(new Event(150));
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    case 12:
                        ViseLog.m1222e("ViltaX12：ISO 键长按：rsv   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 18);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            getFVCameraManager();
                            if (this.cameraManager != null && this.cameraManager.isCameraOpened()) {
                                if (this.cameraManager.getCameraManagerType() == 2) {
                                    int cameraLevel4 = FVCameraManager.GetCameraLevel(this.mContext);
                                    if (cameraLevel4 == 2) {
                                        EventBusUtil.sendEvent(new Event(151));
                                    } else {
                                        Util.sendIntEventMessge(107743);
                                        Util.sendIntEventMessge(107212);
                                    }
                                } else {
                                    EventBusUtil.sendEvent(new Event(150));
                                }
                                break;
                            }
                        }
                        break;
                    case 13:
                        ViseLog.m1222e("ViltaX13：Shuter 键单击：Shuter 调参   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 19);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            Log.e("---------------", "---------  5555  7777  1111  9999  --------   CamProLinear:" + MoveTimelapseUtil.getInstance().getCameraProgressLinear() + "   TimeLapseUIShow:" + CameraUtils.getIsBooleanTimeLapseUIShow());
                            boolean interceptor4 = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                            if (!interceptor4 && !CameraUtils.getIsBooleanTimeLapseUIShow() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                                getFVCameraManager();
                                if (this.cameraManager != null && this.cameraManager.isCameraOpened()) {
                                    if (this.cameraManager.getCameraManagerType() == 2) {
                                        int cameraLevel5 = FVCameraManager.GetCameraLevel(this.mContext);
                                        if (cameraLevel5 == 2) {
                                            EventBusUtil.sendEvent(new Event(151));
                                        } else {
                                            Util.sendIntEventMessge(107705);
                                            int seMemory3 = CameraUtils.getLabelTopBarSelectMemory();
                                            Util.sendIntEventMessge(107742);
                                            CameraUtils.setLabelTopBarSelectMemory(seMemory3);
                                            Util.sendIntEventMessge(107716);
                                        }
                                    } else {
                                        EventBusUtil.sendEvent(new Event(150));
                                    }
                                    break;
                                }
                            }
                        }
                        break;
                    case 14:
                        ViseLog.m1222e("ViltaX14：Shuter 键长按：rsv   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 20);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            getFVCameraManager();
                            if (this.cameraManager != null && this.cameraManager.isCameraOpened()) {
                                if (this.cameraManager.getCameraManagerType() == 2) {
                                    int cameraLevel6 = FVCameraManager.GetCameraLevel(this.mContext);
                                    if (cameraLevel6 == 2) {
                                        EventBusUtil.sendEvent(new Event(151));
                                    } else {
                                        Util.sendIntEventMessge(107743);
                                        Util.sendIntEventMessge(107212);
                                    }
                                } else {
                                    EventBusUtil.sendEvent(new Event(150));
                                }
                                break;
                            }
                        }
                        break;
                    case 16:
                        ViseLog.m1222e("ViltaX16：X 键长按：rsv");
                        Log.i("KBein", "FVTopBarFragment.processDataForX():--长按 16：X 键长按：rsv--");
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 22);
                        break;
                    case 17:
                        ViseLog.m1222e("ViltaX17：MarkA 键单击：回焦点 A   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 23);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            getFVCameraManager();
                            if (this.cameraManager != null) {
                                if (this.cameraManager.getCameraManagerType() == 2) {
                                    int cameraLevel7 = FVCameraManager.GetCameraLevel(this.mContext);
                                    if (cameraLevel7 == 2) {
                                        EventBusUtil.sendEvent(new Event(147));
                                    } else if (CameraUtils.getMarkPointKeyCanUse(this.mContext)) {
                                        int lensMode2 = ((Integer) SPUtils.get(this.mContext, "camera_lens_mode", 10102)).intValue();
                                        if (lensMode2 == 10101) {
                                            EventBusUtil.sendEvent(new Event(137));
                                        } else if (CameraUtils.getMarkPointUIIsVisible()) {
                                            int mark_point_spacing = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                                            if (mark_point_spacing == 107021) {
                                                if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                                                    Util.sendIntEventMessge(107651, String.valueOf(1.0f));
                                                } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                                                    Util.sendIntEventMessge(107728, String.valueOf(0.0f));
                                                }
                                            } else {
                                                Util.sendIntEventMessge(107726);
                                            }
                                        }
                                    }
                                } else {
                                    EventBusUtil.sendEvent(new Event(146));
                                }
                            }
                        }
                        break;
                    case 18:
                        ViseLog.m1222e("ViltaX18：MarkA 键长按：标记焦点A   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 24);
                        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getCurrentPageIndex() == 2) {
                            getFVCameraManager();
                            if (this.cameraManager != null) {
                                if (this.cameraManager.getCameraManagerType() == 2) {
                                    int cameraLevel8 = FVCameraManager.GetCameraLevel(this.mContext);
                                    if (cameraLevel8 == 2) {
                                        EventBusUtil.sendEvent(new Event(147));
                                    } else {
                                        new Handler().postDelayed(new RunnableC086411(), 200L);
                                    }
                                } else {
                                    EventBusUtil.sendEvent(new Event(146));
                                }
                            }
                            break;
                        }
                        break;
                    case 19:
                        ViseLog.m1222e("ViltaXMarkB 键单击：回焦点 B   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 25);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            getFVCameraManager();
                            if (this.cameraManager != null) {
                                if (this.cameraManager.getCameraManagerType() == 2) {
                                    int cameraLevel9 = FVCameraManager.GetCameraLevel(this.mContext);
                                    if (cameraLevel9 == 2) {
                                        EventBusUtil.sendEvent(new Event(147));
                                    } else if (CameraUtils.getMarkPointKeyCanUse(this.mContext)) {
                                        int lensMode3 = ((Integer) SPUtils.get(this.mContext, "camera_lens_mode", 10102)).intValue();
                                        if (lensMode3 == 10101) {
                                            EventBusUtil.sendEvent(new Event(137));
                                        } else if (CameraUtils.getMarkPointUIIsVisible()) {
                                            int mark_point_spacing2 = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                                            if (mark_point_spacing2 == 107021) {
                                                if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                                                    double maxWT = CameraUtils.getScaleScrollViewWTMaxNums() + 1.0d;
                                                    Util.sendIntEventMessge(107652, String.valueOf(maxWT));
                                                } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                                                    int max = (int) (CameraUtils.getScaleScrollViewMFMaxNums() - 1.0d);
                                                    Util.sendIntEventMessge(107729, String.valueOf(max) + ".00");
                                                }
                                            } else {
                                                Util.sendIntEventMessge(107727);
                                            }
                                        }
                                    }
                                } else {
                                    EventBusUtil.sendEvent(new Event(146));
                                }
                            }
                        }
                        break;
                    case 20:
                        ViseLog.m1222e("ViltaX20：MarkB 键长按：标记焦点B   标识:" + CameraUtils.getFrameLayerNumber());
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 32);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            getFVCameraManager();
                            if (this.cameraManager != null) {
                                if (this.cameraManager.getCameraManagerType() == 2) {
                                    int cameraLevel10 = FVCameraManager.GetCameraLevel(this.mContext);
                                    if (cameraLevel10 == 2) {
                                        EventBusUtil.sendEvent(new Event(147));
                                    } else {
                                        new Handler().postDelayed(new RunnableC086512(), 200L);
                                    }
                                } else {
                                    EventBusUtil.sendEvent(new Event(146));
                                }
                            }
                        }
                        break;
                }
            }
            if ((value[1] & 255) == 72) {
                ViseLog.m1222e("ViltaX--0x48--data--" + HexUtil.encodeHexStr(value));
                switch (value[2] & 255) {
                    case 1:
                        ViseLog.m1222e("ViltaX→");
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 1);
                        break;
                    case 2:
                        ViseLog.m1222e("ViltaX←");
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 2);
                        break;
                    case 3:
                        ViseLog.m1222e("ViltaX↑");
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 3);
                        Util.sendIntEventMessge(107757);
                        break;
                    case 4:
                        ViseLog.m1222e("ViltaX↓");
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 4);
                        Util.sendIntEventMessge(107758);
                        break;
                }
            }
            if ((value[1] & 255) == 86) {
                ViseLog.m1222e("ViltaX15：F/Z键 X 键单击：rsv");
                Log.i("KBein", "FVTopBarFragment.processDataForX():--15：F/Z键 X 键单击：rsv--");
                BleByteUtil.ackPTZPanorama((byte) (value[1] & 255), (byte) (value[2] & 255));
                BlePtzParasConstant.SET_FOCUS_KNOB_FUNCTION = value[2] & 255;
                BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = value[2] & 255;
                if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 1) {
                    BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = 21;
                }
                if (CameraUtils.getFrameLayerNumber() == 1) {
                    Util.sendIntEventMessge(107759);
                }
                getFVCameraManager();
                Util.sendIntEventMessge(107761);
                int mark_point_spacing3 = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                if (mark_point_spacing3 == 107021 && CameraUtils.getMarkPointUIIsVisible()) {
                    if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                        if (CameraUtils.getLlMarkPointWtA() == 1.0f) {
                            wtA = String.valueOf(1.0f);
                        } else {
                            wtA = String.valueOf(CameraUtils.getLlMarkPointWtA());
                        }
                        Util.sendIntEventMessge(107651, wtA);
                        if (CameraUtils.getLlMarkPointWtB() == 1.0f && CameraUtils.getMarkPointWtIsFirst()) {
                            double maxWT2 = CameraUtils.getScaleScrollViewWTMaxNums() + 1.0d;
                            wtB = String.valueOf(maxWT2);
                        } else {
                            wtB = String.valueOf(CameraUtils.getLlMarkPointWtB());
                        }
                        Util.sendIntEventMessge(107652, wtB);
                        return;
                    }
                    if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                        if (CameraUtils.getLlMarkPointMfA() == 0.0f) {
                            mfA = String.valueOf(0.0f);
                        } else {
                            mfA = String.valueOf(CameraUtils.getLlMarkPointMfA());
                        }
                        Util.sendIntEventMessge(107728, mfA);
                        if (CameraUtils.getLlMarkPointMfB() == 0.0f && CameraUtils.getMarkPointMfIsFirst()) {
                            int max2 = (int) (CameraUtils.getScaleScrollViewMFMaxNums() - 1.0d);
                            mfB = String.valueOf(max2) + ".00";
                        } else {
                            mfB = String.valueOf(CameraUtils.getLlMarkPointMfB());
                        }
                        Util.sendIntEventMessge(107729, mfB);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$11 */
    class RunnableC086411 implements Runnable {
        RunnableC086411() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CameraUtils.getMarkPointKeyCanUse(FVTopBarFragment.this.mContext)) {
                int lensMode = ((Integer) SPUtils.get(FVTopBarFragment.this.mContext, "camera_lens_mode", 10102)).intValue();
                if (lensMode != 10101) {
                    int cameraParameterDisplay = ((Integer) SPUtils.get(FVTopBarFragment.this.mContext, "label_camera_parameter_display", 107738)).intValue();
                    if (cameraParameterDisplay == 107738) {
                        Util.sendIntEventMessge(107740);
                    }
                    int mark_point_spacing = ((Integer) SPUtils.get(FVTopBarFragment.this.getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                    if (mark_point_spacing == 107021) {
                        if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                            Util.sendIntEventMessge(107653);
                            return;
                        } else {
                            if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                                Util.sendIntEventMessge(107724);
                                return;
                            }
                            return;
                        }
                    }
                    Util.sendIntEventMessge(107724);
                    return;
                }
                EventBusUtil.sendEvent(new Event(137));
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$12 */
    class RunnableC086512 implements Runnable {
        RunnableC086512() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (CameraUtils.getMarkPointKeyCanUse(FVTopBarFragment.this.mContext)) {
                int lensMode = ((Integer) SPUtils.get(FVTopBarFragment.this.mContext, "camera_lens_mode", 10102)).intValue();
                if (lensMode != 10101) {
                    int cameraParameterDisplay = ((Integer) SPUtils.get(FVTopBarFragment.this.mContext, "label_camera_parameter_display", 107738)).intValue();
                    if (cameraParameterDisplay == 107738) {
                        Util.sendIntEventMessge(107740);
                    }
                    int mark_point_spacing = ((Integer) SPUtils.get(FVTopBarFragment.this.getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                    if (mark_point_spacing == 107021) {
                        if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                            Util.sendIntEventMessge(107654);
                            return;
                        } else {
                            if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                                Util.sendIntEventMessge(107725);
                                return;
                            }
                            return;
                        }
                    }
                    Util.sendIntEventMessge(107725);
                    return;
                }
                EventBusUtil.sendEvent(new Event(137));
            }
        }
    }

    private void initListener() {
        this.rlBack.setOnClickListener(this);
        this.rlCamera.setOnClickListener(this);
        this.rlVilta.setOnClickListener(this);
        this.rlSetting.setOnClickListener(this);
    }

    private void initData() {
        this.connected = ViseBluetooth.getInstance().isConnected();
        if (this.connected) {
            this.rl_ptz_battery.setVisibility(0);
            this.handler.post(this.runnable);
        } else {
            this.rl_ptz_battery.setVisibility(4);
        }
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
            this.mMyCountDownTimer = new MyCountDownTimer(2000L, 1000L);
            this.mMyCountDownTimer.start();
        } else {
            this.mMyCountDownTimer = new MyCountDownTimer(2000L, 1000L);
            this.mMyCountDownTimer.start();
        }
        this.mCustomToast = new CustomToast(getActivity());
    }

    class MyCountDownTimer extends CountDownTimer {
        public MyCountDownTimer(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 0) {
                FVTopBarFragment.this.btnVilta.setImageResource(2130903280);
                FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                        FVTopBarFragment.this.btnVilta.setImageResource(2130903282);
                        FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnViltaStatus(1);
                    return;
                }
                return;
            }
            if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 1) {
                FVTopBarFragment.this.btnVilta.setImageResource(2130903273);
                FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                        FVTopBarFragment.this.btnVilta.setImageResource(2130903275);
                        FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnViltaStatus(2);
                    return;
                }
                return;
            }
            if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 2) {
                FVTopBarFragment.this.btnVilta.setImageResource(2130903271);
                FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                        FVTopBarFragment.this.btnVilta.setImageResource(2130903284);
                        FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnViltaStatus(0);
                    return;
                }
                return;
            }
            if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 3) {
                FVTopBarFragment.this.btnVilta.setImageResource(2130903277);
                FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                        FVTopBarFragment.this.btnVilta.setImageResource(2130903279);
                        FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnViltaStatus(3);
                    return;
                }
                return;
            }
            FVTopBarFragment.this.btnVilta.setImageResource(2130903271);
            FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2131624115));
            if (CameraUtils.getCurrentPageIndex() == 2) {
                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                    FVTopBarFragment.this.btnVilta.setImageResource(2130903284);
                    FVTopBarFragment.this.btnVilta.setBackground(FVTopBarFragment.this.getResources().getDrawable(2130903323));
                }
                CameraUtils.setBtnViltaStatus(0);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 10007:
                showCameraPop(1);
                break;
            case 10008:
                showCameraPop(2);
                break;
            case 10009:
                this.llRoot.setBackground(getResources().getDrawable(2130837780));
                this.btnCameraStatus.setVisibility(0);
                CameraUtils.setLlRootBackgroundColor(false);
                break;
            case 10014:
                this.btnCamera.setImageResource(2130903151);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                        this.btnCamera.setImageResource(2130903154);
                        this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnCameraStatus(3);
                }
                break;
            case 10024:
                this.btnCamera.setImageResource(2130903143);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                        this.btnCamera.setImageResource(2130903147);
                        this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnCameraStatus(0);
                }
                break;
            case 10025:
                this.btnCamera.setImageResource(2130903101);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                        this.btnCamera.setImageResource(2130903103);
                        this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnCameraStatus(4);
                }
                break;
            case 10026:
                this.btnCamera.setImageResource(2130903104);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                        this.btnCamera.setImageResource(2130903106);
                        this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnCameraStatus(5);
                }
                break;
            case 10027:
                this.btnCamera.setImageResource(2130903107);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                        this.btnCamera.setImageResource(2130903109);
                        this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnCameraStatus(6);
                }
                break;
            case 10028:
                this.btnCamera.setImageResource(2130903111);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                        this.btnCamera.setImageResource(2130903112);
                        this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnCameraStatus(7);
                }
                break;
            case 100010:
                if (CameraUtils.getBooRecordStarted()) {
                    this.llRoot.setBackground(getResources().getDrawable(2130837775));
                } else {
                    this.llRoot.setBackground(getResources().getDrawable(2130837776));
                }
                this.btnCameraStatus.setVisibility(8);
                CameraUtils.setLlRootBackgroundColor(true);
                break;
            case 100011:
                this.btnCamera.setImageResource(2130903143);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                        this.btnCamera.setImageResource(2130903147);
                        this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnCameraStatus(0);
                }
                break;
            case 100012:
                this.btnCamera.setImageResource(2130903155);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                        this.btnCamera.setImageResource(2130903158);
                        this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnCameraStatus(1);
                }
                break;
            case 100013:
                this.btnCamera.setImageResource(2130903159);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                        this.btnCamera.setImageResource(2130903162);
                        this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                    }
                    CameraUtils.setBtnCameraStatus(2);
                }
                break;
            case 106206:
                this.btnCamera.setImageResource(2130903256);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                break;
            case 106207:
                this.btnCamera.setImageResource(2130903258);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                break;
            case 106700:
                String value = (String) fvModeSelectEvent.getMessage();
                if (!Util.isEmpty(value)) {
                    if ("1".equals(value)) {
                        this.clickable = false;
                        unClickChangeUI();
                    } else if ("0".equals(value)) {
                        this.clickable = true;
                        recoverClickChangeUI();
                    }
                }
                break;
            case 106900:
                if (this.popupWindow != null) {
                    this.popupWindow.dismiss();
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (this.popupWindow == null || (!this.popupWindow.isShowing() && CameraUtils.getLlRootBackgroundColor() && CameraUtils.getFrameLayerNumber() == 0)) {
                    if (CameraUtils.getLabelTopBarSelect() == 1) {
                        onClickDownView(this.rlSetting);
                    } else if (CameraUtils.getLabelTopBarSelect() == 2) {
                        onClickDownView(this.rlVilta);
                    } else if (CameraUtils.getLabelTopBarSelect() == 3) {
                        onClickDownView(this.rlCamera);
                    } else if (CameraUtils.getLabelTopBarSelect() == 4) {
                        onClickDownView(this.rlBack);
                    }
                }
                break;
            case 107705:
                topBarBtnStatusRestartBlack();
                setBtnImageCameraYellowOrBlack();
                setBtnImageViltaYellowOrBlack();
                this.btnSetting.setImageDrawable(getResources().getDrawable(2130903315));
                this.btnSetting.setBackground(getResources().getDrawable(2131624115));
                this.btnBack.setImageDrawable(getResources().getDrawable(2130903244));
                this.btnBack.setBackground(getResources().getDrawable(2131624115));
                this.btn_bg_color_yellow.setVisibility(8);
                this.btn_bg_color_yellow.clearAnimation();
                break;
            case 107734:
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (this.popupWindow == null || (!this.popupWindow.isShowing() && CameraUtils.getLlRootBackgroundColor() && CameraUtils.getFrameLayerNumber() == 0)) {
                        if (!CameraUtils.isRecordingIng() || !CameraUtils.getBooRecordStarted()) {
                            CameraUtils.setLabelTopBarSelect(1);
                            setTopBarSelectViewColor();
                        }
                    }
                }
                break;
            case 107742:
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    int selectMemory = CameraUtils.getLabelTopBarSelect();
                    if (selectMemory == -1) {
                    }
                    CameraUtils.setLabelTopBarSelectMemory(selectMemory);
                    CameraUtils.setFrameLayerNumber(0);
                    CameraUtils.setLabelTopBarSelect(-1);
                    topBarBtnStatusRestartBlack();
                    setBtnImageCameraYellowOrBlack();
                    setBtnImageViltaYellowOrBlack();
                    this.btnSetting.setImageDrawable(getResources().getDrawable(2130903315));
                    this.btnSetting.setBackground(getResources().getDrawable(2131624115));
                    this.btnBack.setImageDrawable(getResources().getDrawable(2130903244));
                    this.btnBack.setBackground(getResources().getDrawable(2131624115));
                    this.btn_bg_color_yellow.setVisibility(8);
                    this.btn_bg_color_yellow.clearAnimation();
                }
                break;
            case 107743:
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    int seMemory = CameraUtils.getLabelTopBarSelectMemory();
                    if (seMemory == -1) {
                    }
                    CameraUtils.setLabelTopBarSelect(seMemory);
                    topBarBtnStatusOneIsYellow(seMemory);
                    setBtnImageCameraYellowOrBlack();
                    setBtnImageViltaYellowOrBlack();
                    if (CameraUtils.getBtnSettingBgColorIsYellow()) {
                        this.btnSetting.setImageDrawable(getResources().getDrawable(2130903318));
                        this.btnSetting.setBackground(getResources().getDrawable(2130903323));
                    } else {
                        this.btnSetting.setImageDrawable(getResources().getDrawable(2130903315));
                        this.btnSetting.setBackground(getResources().getDrawable(2131624115));
                    }
                    if (CameraUtils.getBtnBackBgColorIsYellow()) {
                        this.btnBack.setImageDrawable(getResources().getDrawable(2130903247));
                        this.btnBack.setBackground(getResources().getDrawable(2130903323));
                    } else {
                        this.btnBack.setImageDrawable(getResources().getDrawable(2130903244));
                        this.btnBack.setBackground(getResources().getDrawable(2131624115));
                    }
                    this.btn_bg_color_yellow.setVisibility(8);
                    this.btn_bg_color_yellow.clearAnimation();
                }
                break;
            case 107744:
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    int seMemory2 = CameraUtils.getLabelTopBarSelectMemory();
                    if (seMemory2 == -1) {
                    }
                    CameraUtils.setLabelTopBarSelect(seMemory2);
                    topBarBtnStatusOneIsYellow(seMemory2);
                    setBtnImageCameraYellowOrBlack();
                    setBtnImageViltaYellowOrBlack();
                    if (CameraUtils.getBtnSettingBgColorIsYellow()) {
                        this.btnSetting.setImageDrawable(getResources().getDrawable(2130903318));
                        this.btnSetting.setBackground(getResources().getDrawable(2130903323));
                    } else {
                        this.btnSetting.setImageDrawable(getResources().getDrawable(2130903315));
                        this.btnSetting.setBackground(getResources().getDrawable(2131624115));
                    }
                    if (CameraUtils.getBtnBackBgColorIsYellow()) {
                        this.btnBack.setImageDrawable(getResources().getDrawable(2130903247));
                        this.btnBack.setBackground(getResources().getDrawable(2130903323));
                    } else {
                        this.btnBack.setImageDrawable(getResources().getDrawable(2130903244));
                        this.btnBack.setBackground(getResources().getDrawable(2131624115));
                    }
                    this.btn_bg_color_yellow.setVisibility(8);
                    this.btn_bg_color_yellow.clearAnimation();
                }
                break;
        }
    }

    private void unClickChangeUI() {
        int fullShot = ((Integer) SPUtils.get(getActivity(), "full_shot", 10024)).intValue();
        int leMode = ((Integer) SPUtils.get(getActivity(), "long_exposure_mode", 106205)).intValue();
        if (fullShot != 10024) {
            this.llRoot.setVisibility(4);
            this.rl_battery.setVisibility(4);
            this.fullShotInvisible = true;
            return;
        }
        this.btnBack.setImageResource(2130903245);
        this.btnBack.setBackground(getResources().getDrawable(2131624115));
        this.btnSetting.setImageResource(2130903316);
        this.btnSetting.setBackground(getResources().getDrawable(2131624115));
        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getBtnSettingBgColorIsYellow()) {
            this.btn_bg_color_yellow.setVisibility(8);
            this.btn_bg_color_yellow.clearAnimation();
        }
        if (leMode != 106205) {
            if (leMode == 106206) {
                this.btnCamera.setImageResource(2130903257);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
            } else if (leMode == 106207) {
                this.btnCamera.setImageResource(2130903259);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
            }
        } else if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getBtnCameraBgColorIsYellow()) {
            this.btn_bg_color_yellow.setVisibility(8);
            this.btn_bg_color_yellow.clearAnimation();
            this.btnCamera.setImageResource(2130903144);
            this.btnCamera.setBackground(getResources().getDrawable(2131624115));
        }
        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getBtnViltaBgColorIsYellow()) {
            if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 0) {
                this.btnVilta.setImageResource(2130903282);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            }
            if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 1) {
                this.btnVilta.setImageResource(2130903275);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 2) {
                this.btnVilta.setImageResource(2130903284);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 3) {
                this.btnVilta.setImageResource(2130903279);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            } else {
                this.btnVilta.setImageResource(2130903284);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            }
        }
        if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 0) {
            this.btnVilta.setImageResource(2130903281);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
            return;
        }
        if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 1) {
            this.btnVilta.setImageResource(2130903274);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
        } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 2) {
            this.btnVilta.setImageResource(2130903276);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
        } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 3) {
            this.btnVilta.setImageResource(2130903278);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
        } else {
            this.btnVilta.setImageResource(2130903276);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
        }
    }

    private void recoverClickChangeUI() {
        int fullShot = ((Integer) SPUtils.get(getActivity(), "full_shot", 10024)).intValue();
        int leMode = ((Integer) SPUtils.get(getActivity(), "long_exposure_mode", 106205)).intValue();
        if (fullShot != 10024) {
            this.llRoot.setVisibility(0);
            this.rl_battery.setVisibility(0);
            this.fullShotInvisible = false;
            return;
        }
        this.btnBack.setImageResource(2130903244);
        this.btnBack.setBackground(getResources().getDrawable(2131624115));
        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getBtnSettingBgColorIsYellow()) {
            this.btnSetting.setImageResource(2130903318);
            this.btnSetting.setBackground(getResources().getDrawable(2130903323));
        } else {
            this.btnSetting.setImageResource(2130903315);
            this.btnSetting.setBackground(getResources().getDrawable(2131624115));
        }
        if (leMode != 106205) {
            if (leMode == 106206) {
                this.btnCamera.setImageResource(2130903256);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
            } else if (leMode == 106207) {
                this.btnCamera.setImageResource(2130903258);
                this.btnCamera.setBackground(getResources().getDrawable(2131624115));
            }
        } else if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getBtnCameraBgColorIsYellow()) {
            this.btnCamera.setImageResource(2130903147);
            this.btnCamera.setBackground(getResources().getDrawable(2130903323));
        } else {
            this.btnCamera.setImageResource(2130903143);
            this.btnCamera.setBackground(getResources().getDrawable(2131624115));
        }
        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getBtnViltaBgColorIsYellow()) {
            if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 0) {
                this.btnVilta.setImageResource(2130903282);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            }
            if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 1) {
                this.btnVilta.setImageResource(2130903275);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 2) {
                this.btnVilta.setImageResource(2130903284);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 3) {
                this.btnVilta.setImageResource(2130903279);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            } else {
                this.btnVilta.setImageResource(2130903284);
                this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                return;
            }
        }
        if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 0) {
            this.btnVilta.setImageResource(2130903280);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
            return;
        }
        if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 1) {
            this.btnVilta.setImageResource(2130903273);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
        } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 2) {
            this.btnVilta.setImageResource(2130903271);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
        } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 3) {
            this.btnVilta.setImageResource(2130903277);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
        } else {
            this.btnVilta.setImageResource(2130903271);
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
        }
    }

    private void onClickDownView(View v) {
        switch (v.getId()) {
            case 2131755797:
                if (this.clickable) {
                    MoveTimelapseUtil.setMoveVideoAndMoveTimeVideo(0);
                    int cameraMode = ((Integer) SPUtils.get(getActivity(), "camera_mode", 10001)).intValue();
                    if (cameraMode == 10001) {
                        showCameraPop(1);
                    } else if (cameraMode == 10002) {
                        showCameraPop(2);
                    }
                }
                break;
            case 2131755799:
                MoveTimelapseUtil.setMoveVideoAndMoveTimeVideo(0);
                showCameraPop(3);
                break;
            case 2131755806:
                if (this.clickable) {
                    getFVCameraManager();
                    if (this.cameraManager != null) {
                        String manufacturer = Build.BRAND.toLowerCase();
                        if (!"smartisan".equals(manufacturer)) {
                            Map<Range<Integer>, Size[]> map1 = this.cameraManager.getSlowMotionFpsResolutionMap();
                            CameraUtils.setCheckMediaHighSpeedRecordMapSize(map1);
                        }
                        Boolean videoStab = Boolean.valueOf(this.cameraManager.isVideoStabilizationSupport());
                        CameraUtils.setVideoStabilizationSupport(videoStab);
                        if (this.cameraManager.getMaxSupportedPictureSize() != null) {
                            String maxSize = String.valueOf(this.cameraManager.getMaxSupportedPictureSize());
                            CameraUtils.setMaxSupPictureSize(maxSize);
                        }
                        if (this.cameraManager.getRecommendPictureSize() != null) {
                            String recSize = String.valueOf(this.cameraManager.getRecommendPictureSize());
                            CameraUtils.setReComPictureSize(recSize);
                        }
                        if (this.cameraManager.getCameraManagerType() == 1) {
                            CameraUtils.setUserCameraOneOrTwo(1);
                            CameraUtils.setMediaRecordSize(this.cameraManager.getSupportedMediaRecordQuality());
                            int[] medRecSize = this.cameraManager.getSupportedMediaRecordQuality();
                            CameraUtils.setMediaRecordSize(medRecSize);
                        } else {
                            CameraUtils.setUserCameraOneOrTwo(2);
                            Size[] medRecSizeNew = this.cameraManager.getSupportedMediaRecordSizes();
                            CameraUtils.setMediaRecordSizeTwo(medRecSizeNew);
                            setVideoResoluCheck();
                        }
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            CameraUtils.setFrameLayerNumber(0);
                            CameraUtils.setLabelTopBarSelect(-1);
                            Util.sendIntEventMessge(107705);
                            Util.sendIntEventMessge(107749);
                            CameraUtils.setLabelTopBarSelectMemory(-1);
                        }
                        new Handler().postDelayed(new RunnableC086613(), 100L);
                    }
                }
                break;
            case 2131755808:
                if (this.clickable) {
                    CameraUtils.clearData();
                    getActivity().setResult(2);
                    getActivity().finish();
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$13 */
    class RunnableC086613 implements Runnable {
        RunnableC086613() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVTopBarFragment.this.cameraManager.getCameraManagerType() == 1) {
                if (CameraUtils.getMediaRecordSize() != null && CameraUtils.getIsCameraOpened() && !"[]".equals(CameraUtils.getMediaRecordSize().toString())) {
                    Intent intent = new Intent(FVTopBarFragment.this.getActivity(), (Class<?>) FVAdvancedSettingAvtivity.class);
                    intent.putExtra("from", 1);
                    FVTopBarFragment.this.startActivity(intent);
                    return;
                }
                return;
            }
            if (CameraUtils.getMediaRecordSizeTwo() != null && CameraUtils.getIsCameraOpened() && !"[]".equals(CameraUtils.getMediaRecordSizeTwo().toString())) {
                Intent intent2 = new Intent(FVTopBarFragment.this.getActivity(), (Class<?>) FVAdvancedSettingAvtivity.class);
                intent2.putExtra("from", 1);
                FVTopBarFragment.this.startActivity(intent2);
            }
        }
    }

    private void setVideoResoluCheck() {
        Size[] medRecSizeNew = this.cameraManager.getSupportedMediaRecordSizes();
        CameraUtils.setMediaRecordSizeTwo(medRecSizeNew);
        int lensMode3 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (lensMode3 == 10101) {
            String strVideoFrontFirst = (String) SPUtils.get(getActivity(), "front_video_resolution_two", "");
            if ("".equals(strVideoFrontFirst)) {
                Size[] recordSizeFirst = CameraUtils.getMediaRecordSizeTwo();
                if (recordSizeFirst.length >= 1) {
                    CameraUtils.setCheckMediaRecordFrontSizeTwo(recordSizeFirst[0]);
                    return;
                }
                return;
            }
            return;
        }
        String strVideoBackFirst = (String) SPUtils.get(getActivity(), "video_resolution_two", "");
        if ("".equals(strVideoBackFirst)) {
            Size[] recordSizeFirst2 = CameraUtils.getMediaRecordSizeTwo();
            if (recordSizeFirst2.length >= 1) {
                CameraUtils.setCheckMediaRecordSizeTwo(recordSizeFirst2[0]);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (CameraUtils.getCurrentPageIndex() == 2) {
            this.btn_bg_color_yellow.setVisibility(8);
            this.btn_bg_color_yellow.clearAnimation();
        }
        onClickDownView(v);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPtzBatteryInfo() {
        int ptzBatteryPercentage = BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY_PERCENTAGE;
        if (!this.fullShotInvisible) {
            if (ptzBatteryPercentage > 0) {
                this.rl_ptz_battery.setVisibility(0);
            } else {
                this.rl_ptz_battery.setVisibility(4);
            }
        }
        if (BlePtzParasConstant.GET_PTZ_BATTERY_CHARGING_NOTIFY == 1) {
            this.icon_ptz_battery.setImageResource(2130903148);
        } else if (ptzBatteryPercentage > 75) {
            this.icon_ptz_battery.setImageResource(2130903123);
        } else if (ptzBatteryPercentage > 50) {
            this.icon_ptz_battery.setImageResource(2130903126);
        } else if (ptzBatteryPercentage > 30) {
            this.icon_ptz_battery.setImageResource(2130903124);
        } else {
            this.icon_ptz_battery.setImageResource(2130903125);
        }
        this.tv_ptz_battery_remain.setText(ptzBatteryPercentage + "%");
        this.handler.postDelayed(this.runnable, 1000L);
    }

    private void setBtnImageViltaYellowOrBlack() {
        this.btn_bg_color_yellow.setVisibility(8);
        int statVilta = CameraUtils.getBtnViltaStatus();
        switch (statVilta) {
            case 0:
                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                    this.btnVilta.setImageResource(2130903284);
                    this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnVilta.setImageResource(2130903271);
                    this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 1:
                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                    this.btnVilta.setImageResource(2130903282);
                    this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnVilta.setImageResource(2130903280);
                    this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 2:
                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                    this.btnVilta.setImageResource(2130903275);
                    this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnVilta.setImageResource(2130903273);
                    this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 3:
                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                    this.btnVilta.setImageResource(2130903279);
                    this.btnVilta.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnVilta.setImageResource(2130903277);
                    this.btnVilta.setBackground(getResources().getDrawable(2131624115));
                }
                break;
        }
    }

    private void setBtnImageCameraYellowOrBlack() {
        this.btn_bg_color_yellow.setVisibility(8);
        int statCamera = CameraUtils.getBtnCameraStatus();
        switch (statCamera) {
            case 0:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903147);
                    this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnCamera.setImageResource(2130903143);
                    this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 1:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903158);
                    this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnCamera.setImageResource(2130903155);
                    this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 2:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903162);
                    this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnCamera.setImageResource(2130903159);
                    this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 3:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903154);
                    this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnCamera.setImageResource(2130903151);
                    this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 4:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903103);
                    this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnCamera.setImageResource(2130903101);
                    this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 5:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903106);
                    this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnCamera.setImageResource(2130903104);
                    this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 6:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903109);
                    this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnCamera.setImageResource(2130903107);
                    this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                }
                break;
            case 7:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903112);
                    this.btnCamera.setBackground(getResources().getDrawable(2130903323));
                } else {
                    this.btnCamera.setImageResource(2130903111);
                    this.btnCamera.setBackground(getResources().getDrawable(2131624115));
                }
                break;
        }
    }

    private void setBtnImageViltaYellowOrBlackAnimation() {
        if (!CameraUtils.getBtnViltaBgColorIsYellow()) {
            this.btnVilta.setBackground(getResources().getDrawable(2131624115));
        }
        int statVilta = CameraUtils.getBtnViltaStatus();
        switch (statVilta) {
            case 0:
                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                    this.btnVilta.setImageResource(2130903284);
                } else {
                    this.btnVilta.setImageResource(2130903271);
                }
                break;
            case 1:
                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                    this.btnVilta.setImageResource(2130903282);
                } else {
                    this.btnVilta.setImageResource(2130903280);
                }
                break;
            case 2:
                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                    this.btnVilta.setImageResource(2130903275);
                } else {
                    this.btnVilta.setImageResource(2130903273);
                }
                break;
            case 3:
                if (CameraUtils.getBtnViltaBgColorIsYellow()) {
                    this.btnVilta.setImageResource(2130903279);
                } else {
                    this.btnVilta.setImageResource(2130903277);
                }
                break;
        }
    }

    private void setBtnImageCameraYellowOrBlackAnimation() {
        if (!CameraUtils.getBtnCameraBgColorIsYellow()) {
            this.btnCamera.setBackground(getResources().getDrawable(2131624115));
        }
        int statCamera = CameraUtils.getBtnCameraStatus();
        switch (statCamera) {
            case 0:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903147);
                } else {
                    this.btnCamera.setImageResource(2130903143);
                }
                break;
            case 1:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903158);
                } else {
                    this.btnCamera.setImageResource(2130903155);
                }
                break;
            case 2:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903162);
                } else {
                    this.btnCamera.setImageResource(2130903159);
                }
                break;
            case 3:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903154);
                } else {
                    this.btnCamera.setImageResource(2130903151);
                }
                break;
            case 4:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903103);
                } else {
                    this.btnCamera.setImageResource(2130903101);
                }
                break;
            case 5:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903106);
                } else {
                    this.btnCamera.setImageResource(2130903104);
                }
                break;
            case 6:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903109);
                } else {
                    this.btnCamera.setImageResource(2130903107);
                }
                break;
            case 7:
                if (CameraUtils.getBtnCameraBgColorIsYellow()) {
                    this.btnCamera.setImageResource(2130903112);
                } else {
                    this.btnCamera.setImageResource(2130903111);
                }
                break;
        }
    }

    private void topBarBtnStatusRestartBlack() {
        CameraUtils.setBtnSettingBgColorIsYellow(false);
        CameraUtils.setBtnViltaBgColorIsYellow(false);
        CameraUtils.setBtnCameraBgColorIsYellow(false);
        CameraUtils.setBtnBackBgColorIsYellow(false);
    }

    private void topBarBtnStatusOneIsYellow(int status) {
        CameraUtils.setBtnSettingBgColorIsYellow(false);
        CameraUtils.setBtnViltaBgColorIsYellow(false);
        CameraUtils.setBtnCameraBgColorIsYellow(false);
        CameraUtils.setBtnBackBgColorIsYellow(false);
        if (status == 1) {
            CameraUtils.setBtnSettingBgColorIsYellow(true);
            return;
        }
        if (status == 2) {
            CameraUtils.setBtnViltaBgColorIsYellow(true);
        } else if (status == 3) {
            CameraUtils.setBtnCameraBgColorIsYellow(true);
        } else if (status == 4) {
            CameraUtils.setBtnBackBgColorIsYellow(true);
        }
    }

    private int getTopBarBgColorStatusIsYellow() {
        if (CameraUtils.getBtnCameraBgColorIsYellow()) {
            return 3;
        }
        if (CameraUtils.getBtnViltaBgColorIsYellow()) {
            return 2;
        }
        if (CameraUtils.getBtnSettingBgColorIsYellow()) {
            return 1;
        }
        if (!CameraUtils.getBtnBackBgColorIsYellow()) {
            return 0;
        }
        return 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void topBarImageStatusAnimation(int index) {
        Util.dip2px(getContext(), 16.0f);
        Util.dip2px(getContext(), 15.0f);
        int[] locationLlRoot = new int[2];
        this.llRoot.getLocationOnScreen(locationLlRoot);
        int xLlRoot = locationLlRoot[0];
        int yLlRoot = locationLlRoot[1];
        int[] locationBtnCamera = new int[2];
        this.rlCamera.getLocationOnScreen(locationBtnCamera);
        int i = locationBtnCamera[0];
        int i2 = locationBtnCamera[1];
        int[] locationBtnVilta = new int[2];
        this.rlVilta.getLocationOnScreen(locationBtnVilta);
        int i3 = locationBtnVilta[0];
        int i4 = locationBtnVilta[1];
        int[] locationBtnSetting = new int[2];
        this.rlSetting.getLocationOnScreen(locationBtnSetting);
        int i5 = locationBtnSetting[0];
        int i6 = locationBtnSetting[1];
        int[] locationBtnBack = new int[2];
        this.rlBack.getLocationOnScreen(locationBtnBack);
        int i7 = locationBtnBack[0];
        int i8 = locationBtnBack[1];
        int yUnitLength = locationBtnVilta[1] - yLlRoot;
        int circleLength = Util.dip2px(getContext(), 37.0f);
        int xLlRootLength = Util.dip2px(getContext(), 50.0f);
        int xAddNum = (xLlRootLength - circleLength) / 2;
        int yAddNum = (yUnitLength - circleLength) / 2;
        int xCamera = (locationBtnCamera[0] - xLlRoot) + xAddNum;
        int yCamera = (locationBtnCamera[1] - yLlRoot) + yAddNum;
        int xVilta = (locationBtnVilta[0] - xLlRoot) + xAddNum;
        int yVilta = (locationBtnVilta[1] - yLlRoot) + yAddNum;
        int xSetting = (locationBtnSetting[0] - xLlRoot) + xAddNum;
        int ySetting = (locationBtnSetting[1] - yLlRoot) + yAddNum;
        int xBack = (locationBtnBack[0] - xLlRoot) + xAddNum;
        int yBack = (locationBtnBack[1] - yLlRoot) + yAddNum;
        switch (index) {
            case 0:
                this.btn_bg_color_yellow.setVisibility(0);
                Animation animation0 = new TranslateAnimation(xCamera, xCamera, (-yCamera) - 20, yCamera);
                animation0.setDuration(400L);
                animation0.setRepeatCount(0);
                animation0.setFillAfter(true);
                this.btn_bg_color_yellow.startAnimation(animation0);
                break;
            case 1:
                setMenuAndReturnKey();
                break;
            case 2:
                this.btn_bg_color_yellow.setVisibility(0);
                Animation animation2 = new TranslateAnimation(xCamera, xCamera, yVilta, ySetting);
                animation2.setDuration(400L);
                animation2.setRepeatCount(0);
                animation2.setFillAfter(true);
                this.btn_bg_color_yellow.startAnimation(animation2);
                break;
            case 3:
                this.btn_bg_color_yellow.setVisibility(0);
                Animation animation3 = new TranslateAnimation(xCamera, xCamera, yCamera, yVilta);
                animation3.setDuration(400L);
                animation3.setRepeatCount(0);
                animation3.setFillAfter(true);
                this.btn_bg_color_yellow.startAnimation(animation3);
                break;
            case 4:
                topBarImageStatusAnimation(0);
                break;
        }
    }

    private void setTopBarSelectViewColor() {
        this.btn_bg_color_yellow.setVisibility(8);
        View view = null;
        if (CameraUtils.getLabelTopBarSelect() == 1) {
            CameraUtils.setLabelTopBarSelectMemory(1);
            view = this.btnSetting;
            topBarBtnStatusOneIsYellow(1);
        } else if (CameraUtils.getLabelTopBarSelect() == 2) {
            CameraUtils.setLabelTopBarSelectMemory(2);
            view = this.btnVilta;
            topBarBtnStatusOneIsYellow(2);
        } else if (CameraUtils.getLabelTopBarSelect() == 3) {
            CameraUtils.setLabelTopBarSelectMemory(3);
            view = this.btnCamera;
            topBarBtnStatusOneIsYellow(3);
        } else if (CameraUtils.getLabelTopBarSelect() == 4) {
            CameraUtils.setLabelTopBarSelectMemory(4);
            view = this.btnBack;
            topBarBtnStatusOneIsYellow(4);
        }
        this.btnSetting.setImageDrawable(getResources().getDrawable(2130903315));
        this.btnSetting.setBackground(getResources().getDrawable(2131624115));
        this.btnBack.setImageDrawable(getResources().getDrawable(2130903244));
        this.btnBack.setBackground(getResources().getDrawable(2131624115));
        if (view == this.btnCamera) {
            setBtnImageCameraYellowOrBlack();
            setBtnImageViltaYellowOrBlack();
            return;
        }
        if (view == this.btnVilta) {
            setBtnImageCameraYellowOrBlack();
            setBtnImageViltaYellowOrBlack();
            return;
        }
        if (view == this.btnSetting) {
            this.btnSetting.setImageDrawable(getResources().getDrawable(2130903318));
            this.btnSetting.setBackground(getResources().getDrawable(2130903323));
            setBtnImageCameraYellowOrBlack();
            setBtnImageViltaYellowOrBlack();
            return;
        }
        if (view == this.btnBack) {
            this.btnBack.setImageDrawable(getResources().getDrawable(2130903247));
            this.btnBack.setBackground(getResources().getDrawable(2130903323));
            setBtnImageCameraYellowOrBlack();
            setBtnImageViltaYellowOrBlack();
        }
    }

    private void setTopBarSelectViewColorAnimation() {
        View view = null;
        if (CameraUtils.getLabelTopBarSelect() == 1) {
            CameraUtils.setLabelTopBarSelectMemory(1);
            view = this.btnSetting;
            topBarBtnStatusOneIsYellow(1);
        } else if (CameraUtils.getLabelTopBarSelect() == 2) {
            CameraUtils.setLabelTopBarSelectMemory(2);
            view = this.btnVilta;
            topBarBtnStatusOneIsYellow(2);
        } else if (CameraUtils.getLabelTopBarSelect() == 3) {
            CameraUtils.setLabelTopBarSelectMemory(3);
            view = this.btnCamera;
            topBarBtnStatusOneIsYellow(3);
        } else if (CameraUtils.getLabelTopBarSelect() == 4) {
            CameraUtils.setLabelTopBarSelectMemory(4);
            view = this.btnBack;
            topBarBtnStatusOneIsYellow(4);
        }
        this.btnSetting.setImageDrawable(getResources().getDrawable(2130903315));
        this.btnSetting.setBackground(getResources().getDrawable(2131624115));
        this.btnBack.setImageDrawable(getResources().getDrawable(2130903244));
        this.btnBack.setBackground(getResources().getDrawable(2131624115));
        if (view == this.btnCamera) {
            setBtnImageCameraYellowOrBlackAnimation();
            setBtnImageViltaYellowOrBlackAnimation();
            return;
        }
        if (view == this.btnVilta) {
            setBtnImageCameraYellowOrBlackAnimation();
            setBtnImageViltaYellowOrBlackAnimation();
        } else if (view == this.btnSetting) {
            this.btnSetting.setImageDrawable(getResources().getDrawable(2130903318));
            setBtnImageCameraYellowOrBlackAnimation();
            setBtnImageViltaYellowOrBlackAnimation();
        } else if (view == this.btnBack) {
            this.btnBack.setImageDrawable(getResources().getDrawable(2130903247));
            setBtnImageCameraYellowOrBlackAnimation();
            setBtnImageViltaYellowOrBlackAnimation();
        }
    }

    private void showCameraPop(int type) {
        if (CameraUtils.getCurrentPageIndex() == 2) {
            this.btnCameraStatus.setImageDrawable(getResources().getDrawable(2130903294));
            this.btnViltaStatus.setImageDrawable(getResources().getDrawable(2130903294));
            if (type == 1) {
                CameraUtils.setLabelTopBarSelect(3);
                topBarBtnStatusOneIsYellow(3);
                if (CameraUtils.getTopBarStatusHaveAnimation()) {
                    setBtnImageCameraYellowOrBlackAnimation();
                    setBtnImageViltaYellowOrBlackAnimation();
                } else {
                    setBtnImageCameraYellowOrBlack();
                    setBtnImageViltaYellowOrBlack();
                }
                CameraUtils.setTopBarStatusHaveAnimation(false);
                this.btnSetting.setImageDrawable(getResources().getDrawable(2130903315));
                this.btnSetting.setBackground(getResources().getDrawable(2131624115));
                this.btnBack.setImageDrawable(getResources().getDrawable(2130903244));
                this.btnBack.setBackground(getResources().getDrawable(2131624115));
            } else if (type == 2) {
                CameraUtils.setLabelTopBarSelect(3);
                topBarBtnStatusOneIsYellow(3);
                if (CameraUtils.getTopBarStatusHaveAnimation()) {
                    setBtnImageCameraYellowOrBlackAnimation();
                    setBtnImageViltaYellowOrBlackAnimation();
                } else {
                    setBtnImageCameraYellowOrBlack();
                    setBtnImageViltaYellowOrBlack();
                }
                CameraUtils.setTopBarStatusHaveAnimation(false);
                this.btnSetting.setImageDrawable(getResources().getDrawable(2130903315));
                this.btnSetting.setBackground(getResources().getDrawable(2131624115));
                this.btnBack.setImageDrawable(getResources().getDrawable(2130903244));
                this.btnBack.setBackground(getResources().getDrawable(2131624115));
            } else {
                CameraUtils.setLabelTopBarSelect(2);
                topBarBtnStatusOneIsYellow(2);
                if (CameraUtils.getTopBarStatusHaveAnimation()) {
                    setBtnImageViltaYellowOrBlackAnimation();
                } else {
                    setBtnImageViltaYellowOrBlack();
                }
                CameraUtils.setTopBarStatusHaveAnimation(false);
                if (!CameraUtils.isRecordingIng() || !CameraUtils.getBooRecordStarted()) {
                    if (CameraUtils.getTopBarStatusHaveAnimation()) {
                        setBtnImageCameraYellowOrBlackAnimation();
                    } else {
                        setBtnImageCameraYellowOrBlack();
                    }
                    CameraUtils.setTopBarStatusHaveAnimation(false);
                    this.btnSetting.setImageDrawable(getResources().getDrawable(2130903315));
                    this.btnSetting.setBackground(getResources().getDrawable(2131624115));
                    this.btnBack.setImageDrawable(getResources().getDrawable(2130903244));
                    this.btnBack.setBackground(getResources().getDrawable(2131624115));
                }
            }
            int selectMemory = CameraUtils.getLabelTopBarSelect();
            if (selectMemory == -1) {
                selectMemory = 3;
            }
            CameraUtils.setLabelTopBarSelectMemory(selectMemory);
            CameraUtils.setMenuKeyIsLongPress(false);
            int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107211)).intValue();
            if (cameraHandModel == 107211) {
                Util.sendIntEventMessge(107745);
            }
        } else {
            this.btnCameraStatus.setImageDrawable(getResources().getDrawable(2130903293));
            this.btnViltaStatus.setImageDrawable(getResources().getDrawable(2130903293));
        }
        this.llRoot.setBackground(getResources().getDrawable(2130837780));
        CameraUtils.setLlRootBackgroundColor(false);
        if (type == 1 || type == 2) {
            this.btnCameraStatus.setVisibility(0);
            this.btnViltaStatus.setVisibility(8);
        } else {
            this.btnViltaStatus.setVisibility(0);
            this.btnCameraStatus.setVisibility(8);
        }
        Point deviceSize = Util.getDeviceSize(getActivity());
        int height = deviceSize.y - Util.dip2px(getActivity(), 10.0f);
        if (this.popupWindow != null) {
            this.popupWindow.dismiss();
        }
        FVCameraShortcutPop fvCameraPop = null;
        FVCameraVideoShortcutPop fvVideoPop = null;
        FVPTZSettingPop fvPTZPop = null;
        if (type == 1) {
            fvCameraPop = new FVCameraShortcutPop();
            fvCameraPop.init(getActivity(), this.llRoot);
            this.popupWindow = new PopupWindow(fvCameraPop.getView(), height, height, true);
            fvCameraPop.setPop(this.popupWindow);
        } else if (type == 2) {
            fvVideoPop = new FVCameraVideoShortcutPop();
            fvVideoPop.init(getActivity(), this.llRoot);
            this.popupWindow = new PopupWindow(fvVideoPop.getView(), height, height, true);
            fvVideoPop.setPop(this.popupWindow);
        } else {
            fvPTZPop = new FVPTZSettingPop();
            fvPTZPop.init(getActivity(), this.llRoot);
            this.popupWindow = new PopupWindow(fvPTZPop.getView(), height, height, true);
            fvPTZPop.setPop(this.popupWindow);
        }
        this.popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setAnimationStyle(2131427750);
        FVPTZSettingPop finalFvPTZPop = fvPTZPop;
        FVCameraShortcutPop finalFvCameraPop = fvCameraPop;
        FVCameraVideoShortcutPop finalFvVideoPop = fvVideoPop;
        this.popupWindow.setOnDismissListener(new C086714(type, finalFvCameraPop, finalFvVideoPop, finalFvPTZPop));
        Resources resources = this.mContext.getResources();
        int resourceId = resources.getIdentifier("status_bar_height", "dimen", "android");
        int statusBarHeight = resources.getDimensionPixelSize(resourceId);
        int[] position = new int[2];
        this.llRoot.getLocationOnScreen(position);
        if (position[0] < 40) {
            statusBarHeight = 0;
        }
        int width = this.llRoot.getRight() + Util.dip2px(getActivity(), 2.0f) + statusBarHeight;
        if (type == 1) {
            this.popupWindow.setFocusable(false);
            this.popupWindow.update();
            int y = Util.dip2px(getActivity(), 4.0f);
            this.popupWindow.showAtLocation(this.btnCamera, 0, width, y);
            Util.fullScreenImmersive(this.popupWindow.getContentView());
            this.popupWindow.setFocusable(true);
            this.popupWindow.update();
        } else if (type == 2) {
            this.popupWindow.setFocusable(false);
            this.popupWindow.update();
            int y2 = Util.dip2px(getActivity(), 4.0f);
            this.popupWindow.showAtLocation(this.btnCamera, 0, width, y2);
            Util.fullScreenImmersive(this.popupWindow.getContentView());
            this.popupWindow.setFocusable(true);
            this.popupWindow.update();
        } else {
            this.popupWindow.setFocusable(false);
            this.popupWindow.update();
            int y3 = Util.dip2px(getActivity(), 4.0f);
            this.popupWindow.showAtLocation(this.btnCamera, 0, width, y3);
            Util.fullScreenImmersive(this.popupWindow.getContentView());
            this.popupWindow.setFocusable(true);
            this.popupWindow.update();
        }
        if (type == 1) {
            Util.sendIntEventMessge(10009);
        } else if (type == 2) {
            Util.sendIntEventMessge(10009);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVTopBarFragment$14 */
    class C086714 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVCameraShortcutPop val$finalFvCameraPop;
        final /* synthetic */ FVPTZSettingPop val$finalFvPTZPop;
        final /* synthetic */ FVCameraVideoShortcutPop val$finalFvVideoPop;
        final /* synthetic */ int val$type;

        C086714(int i, FVCameraShortcutPop fVCameraShortcutPop, FVCameraVideoShortcutPop fVCameraVideoShortcutPop, FVPTZSettingPop fVPTZSettingPop) {
            this.val$type = i;
            this.val$finalFvCameraPop = fVCameraShortcutPop;
            this.val$finalFvVideoPop = fVCameraVideoShortcutPop;
            this.val$finalFvPTZPop = fVPTZSettingPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (FVTopBarFragment.this.connected && CameraUtils.getCurrentPageIndex() == 2) {
                BleByteUtil.setPTZParameters((byte) 71, (byte) 0);
            }
            if (this.val$type == 1) {
                this.val$finalFvCameraPop.unRegisterListener();
                FVTopBarFragment.this.btnCameraStatus.setVisibility(8);
                FVTopBarFragment.this.btnViltaStatus.setVisibility(8);
                EventBus.getDefault().unregister(this.val$finalFvCameraPop);
            } else if (this.val$type == 2) {
                this.val$finalFvVideoPop.unRegisterListener();
                FVTopBarFragment.this.btnCameraStatus.setVisibility(8);
                FVTopBarFragment.this.btnViltaStatus.setVisibility(8);
                EventBus.getDefault().unregister(this.val$finalFvVideoPop);
            } else {
                FVTopBarFragment.this.btnViltaStatus.setVisibility(8);
                FVTopBarFragment.this.btnCameraStatus.setVisibility(8);
                ViseLog.m1222e("ptzpop dismiss");
                this.val$finalFvPTZPop.unRegisterEvent();
            }
            if (CameraUtils.isRecordingIng() && CameraUtils.getBooRecordStarted()) {
                FVTopBarFragment.this.llRoot.setBackground(FVTopBarFragment.this.getResources().getDrawable(2130837775));
            } else {
                FVTopBarFragment.this.llRoot.setBackground(FVTopBarFragment.this.getResources().getDrawable(2130837776));
            }
            CameraUtils.setLlRootBackgroundColor(true);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ViseLog.m1222e("TopFragment onDestroyView");
        this.startVideoThread = false;
        if (this.handler != null) {
            this.handler.removeCallbacks(this.runnable);
        }
        if (this.mHandler != null) {
            this.mHandler.removeCallbacksAndMessages(null);
        }
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
        }
        ButterKnife.unbind(this);
        EventBus.getDefault().unregister(this);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ViseLog.m1222e("TopFragment OnDestroy");
    }
}
