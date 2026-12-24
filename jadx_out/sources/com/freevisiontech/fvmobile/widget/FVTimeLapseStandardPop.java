package com.freevisiontech.fvmobile.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.provider.Settings;
import android.text.Html;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.alanapi.switchbutton.SwitchButton;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.freevisiontech.fvmobile.widget.view.ScrollPickerView;
import com.freevisiontech.fvmobile.widget.view.StringScrollPicker;
import com.freevisiontech.utils.ScreenOrientationUtil;
import com.vise.log.ViseLog;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVTimeLapseStandardPop {
    private OrientationBroadPopup broad;
    ImageView btnClose;
    Button btnStart;
    private TextView btnTitleText;
    private FVCameraManager cameraManager;
    private Context context;
    private int height;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private LinearLayout layout_lapse_shutter_interval;
    private RelativeLayout layout_lapse_time_duration;
    private LinearLayout layout_lapse_time_visible_or_gone;
    private LinearLayout ll_recording_long_light_switch;
    private List<CharSequence> mData3;
    private List<CharSequence> mData4;
    private View parentView;
    StringScrollPicker pickerDuration;
    StringScrollPicker pickerShutter;
    private PopupWindow pop;
    private SwitchButton recording_long_light_switch;
    private RelativeLayout rl_recording_long_light;
    TextView tvHint;
    TextView tvVideoDuration;
    private View view;
    private String shutter = "0.25";
    private String duration = "1";
    private boolean isConnected = false;
    private ArrayList<String> pointList = new ArrayList<>();
    private ArrayList<String> pointListStatic = new ArrayList<>();
    private boolean isBacked = false;
    private int stirPosition = -1;
    private boolean scaleSlide = false;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC11496();

    public void init(Context context, View parentView, boolean isBacked) {
        this.parentView = parentView;
        this.context = context;
        this.isBacked = isBacked;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968786, (ViewGroup) null);
        this.btnClose = (ImageView) this.view.findViewById(2131756070);
        this.tvHint = (TextView) this.view.findViewById(2131755283);
        this.tvVideoDuration = (TextView) this.view.findViewById(2131756204);
        this.btnStart = (Button) this.view.findViewById(2131756211);
        this.btnStart.setText(2131296574);
        this.layout_lapse_time_visible_or_gone = (LinearLayout) this.view.findViewById(2131756199);
        this.btnTitleText = (TextView) this.view.findViewById(2131756198);
        if (MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
            this.btnTitleText.setText(2131296567);
        } else {
            this.btnTitleText.setText(2131296571);
            this.layout_lapse_time_visible_or_gone.setVisibility(8);
        }
        RelativeLayout msTripodRl = (RelativeLayout) this.view.findViewById(2131756208);
        msTripodRl.setVisibility(8);
        this.pickerShutter = (StringScrollPicker) this.view.findViewById(2131756201);
        this.pickerDuration = (StringScrollPicker) this.view.findViewById(2131756203);
        initData();
        initSystemLight();
        initListener();
        this.height = Util.getDeviceSize(context).y - Util.dip2px(context, 30.0f);
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (LinearLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        this.broad = new OrientationBroadPopup(this, null);
        IntentFilter filter = new IntentFilter();
        filter.addAction("com.freevison.Orientation");
        context.registerReceiver(this.broad, filter);
        int orientation = ScreenOrientationUtil.getInstance().getOrientation();
        if (orientation != -1) {
            if (orientation == 0) {
                sendToHandler(10);
            } else if (orientation == 90) {
                sendToHandler(11);
            } else if (orientation == 180) {
                sendToHandler(12);
            } else if (orientation == 270) {
                sendToHandler(13);
            }
        }
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC11401());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC11452());
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        CameraUtils.setFrameLayerNumber(4);
        this.layout_lapse_shutter_interval = (LinearLayout) this.view.findViewById(2131756199);
        this.layout_lapse_time_duration = (RelativeLayout) this.view.findViewById(2131756202);
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            if (MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
                this.stirPosition = 0;
            } else {
                this.stirPosition = 1;
            }
            setBackgroundColorSelect(this.stirPosition);
        }
        this.pickerShutter.autoScrollToPosition(1, 100L, new LinearInterpolator());
        this.pickerDuration.autoScrollToPosition(1, 100L, new LinearInterpolator());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$1 */
    class ViewOnClickListenerC11401 implements View.OnClickListener {
        ViewOnClickListenerC11401() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapseStandardPop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$2 */
    class ViewOnClickListenerC11452 implements View.OnClickListener {
        ViewOnClickListenerC11452() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapseStandardPop.this.pop != null) {
            }
        }
    }

    private void initSystemLight() {
        this.rl_recording_long_light = (RelativeLayout) this.view.findViewById(2131756205);
        this.recording_long_light_switch = (SwitchButton) this.view.findViewById(2131756206);
        this.recording_long_light_switch.setOnCheckedChangeListener(new C11463());
        int time_lapse_long_light = ((Integer) SPUtil.getParam(this.context, "time_lapse_recording_long_light", 107770)).intValue();
        if (time_lapse_long_light == 107770) {
            this.recording_long_light_switch.setChecked(false);
        } else {
            this.recording_long_light_switch.setChecked(true);
        }
        this.ll_recording_long_light_switch = (LinearLayout) this.view.findViewById(2131756207);
        this.ll_recording_long_light_switch.setVisibility(8);
        if (Build.VERSION.SDK_INT >= 23 && !Settings.System.canWrite(this.context)) {
            SPUtil.setParam(this.context, "time_lapse_recording_long_light", 107771);
            this.recording_long_light_switch.setChecked(true);
            this.recording_long_light_switch.setClickable(false);
            this.ll_recording_long_light_switch.setVisibility(0);
            this.ll_recording_long_light_switch.setOnClickListener(new ViewOnClickListenerC11474());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$3 */
    class C11463 implements CompoundButton.OnCheckedChangeListener {
        C11463() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
            if (isChecked) {
                SPUtil.setParam(FVTimeLapseStandardPop.this.context, "time_lapse_recording_long_light", 107771);
            } else {
                SPUtil.setParam(FVTimeLapseStandardPop.this.context, "time_lapse_recording_long_light", 107770);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$4 */
    class ViewOnClickListenerC11474 implements View.OnClickListener {
        ViewOnClickListenerC11474() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EventBusUtil.sendEvent(new Event(21));
        }
    }

    private void setBgRuleColorSelect(int select) {
        switch (select) {
            case 0:
                int mStartColorPs0 = this.context.getResources().getColor(2131624138);
                int mStartColorPd0 = this.context.getResources().getColor(2131623990);
                int mEndColor0 = this.context.getResources().getColor(2131623998);
                this.pickerShutter.setColor(mStartColorPs0, mEndColor0);
                this.pickerDuration.setColor(mStartColorPd0, mEndColor0);
                break;
            case 1:
                int mStartColorPs1 = this.context.getResources().getColor(2131623990);
                int mStartColorPd1 = this.context.getResources().getColor(2131624138);
                int mEndColor1 = this.context.getResources().getColor(2131623998);
                this.pickerShutter.setColor(mStartColorPs1, mEndColor1);
                this.pickerDuration.setColor(mStartColorPd1, mEndColor1);
                break;
            case 2:
                int mStartColorPs2 = this.context.getResources().getColor(2131623990);
                int mStartColorPd2 = this.context.getResources().getColor(2131623990);
                int mEndColor2 = this.context.getResources().getColor(2131623998);
                this.pickerShutter.setColor(mStartColorPs2, mEndColor2);
                this.pickerDuration.setColor(mStartColorPd2, mEndColor2);
                break;
        }
    }

    private void setBackgroundColorSelect(int select) {
        switch (select) {
            case 0:
                this.layout_lapse_shutter_interval.setBackgroundColor(this.context.getResources().getColor(2131623962));
                this.layout_lapse_time_duration.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.rl_recording_long_light.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.btnStart.setBackground(this.context.getResources().getDrawable(2130837765));
                break;
            case 1:
                this.layout_lapse_shutter_interval.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.layout_lapse_time_duration.setBackgroundColor(this.context.getResources().getColor(2131623962));
                this.rl_recording_long_light.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.btnStart.setBackground(this.context.getResources().getDrawable(2130837765));
                break;
            case 2:
                this.layout_lapse_shutter_interval.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.layout_lapse_time_duration.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.rl_recording_long_light.setBackgroundColor(this.context.getResources().getColor(2131623962));
                this.btnStart.setBackground(this.context.getResources().getDrawable(2130837765));
                break;
            case 3:
                this.layout_lapse_shutter_interval.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.layout_lapse_time_duration.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.rl_recording_long_light.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.btnStart.setBackground(this.context.getResources().getDrawable(2130837783));
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 4 && this.pop != null) {
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            int pos = this.pickerShutter.getSelectedPosition() + 1;
                            if (pos > this.mData3.size() - 1) {
                                pos = this.mData3.size() - 1;
                            }
                            this.pickerShutter.autoScrollToPosition(pos, 300L, new LinearInterpolator());
                        } else if (this.stirPosition == 1) {
                            int pos2 = this.pickerDuration.getSelectedPosition() + 1;
                            if (pos2 > this.mData4.size() - 1) {
                                pos2 = this.mData4.size() - 1;
                            }
                            this.pickerDuration.autoScrollToPosition(pos2, 300L, new LinearInterpolator());
                        }
                    } else {
                        this.stirPosition--;
                        if (this.stirPosition < 0) {
                            this.stirPosition = 0;
                        }
                        setBackgroundColorSelect(this.stirPosition);
                    }
                    break;
                }
                break;
            case 107702:
                if (CameraUtils.getFrameLayerNumber() == 4 && this.pop != null) {
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            int pos3 = this.pickerShutter.getSelectedPosition() - 1;
                            if (pos3 < 0) {
                                pos3 = 0;
                            }
                            this.pickerShutter.autoScrollToPosition(pos3, 300L, new LinearInterpolator());
                        } else if (this.stirPosition == 1) {
                            int pos4 = this.pickerDuration.getSelectedPosition() - 1;
                            if (pos4 < 0) {
                                pos4 = 0;
                            }
                            this.pickerDuration.autoScrollToPosition(pos4, 300L, new LinearInterpolator());
                        }
                    } else {
                        this.stirPosition++;
                        if (this.stirPosition > 3) {
                            this.stirPosition = 3;
                        }
                        setBackgroundColorSelect(this.stirPosition);
                    }
                    break;
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (this.scaleSlide) {
                    this.scaleSlide = false;
                } else {
                    this.scaleSlide = true;
                }
                if (this.stirPosition == 0) {
                    if (this.scaleSlide) {
                        setBgRuleColorSelect(0);
                    } else {
                        setBgRuleColorSelect(2);
                    }
                } else if (this.stirPosition == 1) {
                    if (this.scaleSlide) {
                        setBgRuleColorSelect(1);
                    } else {
                        setBgRuleColorSelect(2);
                    }
                } else if (this.stirPosition == 2) {
                    this.scaleSlide = false;
                    if (this.recording_long_light_switch.isChecked()) {
                        this.recording_long_light_switch.setChecked(false);
                    } else {
                        this.recording_long_light_switch.setChecked(true);
                    }
                } else if (this.stirPosition == 3) {
                    this.scaleSlide = false;
                    new Handler().postDelayed(new RunnableC11485(), 50L);
                }
                break;
            case 107704:
                if (CameraUtils.getFrameLayerNumber() == 4) {
                    showMoveTimeLapseSmoothPop();
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$5 */
    class RunnableC11485 implements Runnable {
        RunnableC11485() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVTimeLapseStandardPop.this.startTimeLapseStandardVideoOnClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimeLapseStandardVideoOnClick() {
        if (this.tvHint.getVisibility() != 0) {
            if (this.isConnected) {
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraFvShareSleep() == 1) {
                    EventBusUtil.sendEvent(new Event(153));
                    return;
                }
                if (Util.isPovReverTimeLapse(this.context)) {
                    ViseLog.m1222e("StandardPop 标准模式各参数");
                    double minute = Double.parseDouble(this.duration);
                    MoveTimelapseUtil.getInstance().setCameraProgressLinear(2);
                    MoveTimelapseUtil.getInstance().setCameraProgressLinearTime((int) (minute * 60.0d));
                    MoveTimelapseUtil.getInstance().setSelectShutter(Float.valueOf(this.shutter).floatValue());
                    MoveTimelapseUtil.getInstance().selectModelCommunication(1, MoveTimelapseUtil.getInstance().getSelectSmoothness(), (int) (60.0d * minute));
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        int cameraHandModel = ((Integer) SPUtils.get(this.context, "label_camera_hand_model", 107211)).intValue();
                        if (cameraHandModel == 107211) {
                            SPUtils.put(this.context, "label_camera_hand_model", 107212);
                            Util.sendIntEventMessge(107212);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            Toast.makeText(this.context, 2131296491, 1).show();
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVTimeLapseStandardPop x0, ViewOnClickListenerC11401 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVTimeLapseStandardPop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVTimeLapseStandardPop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVTimeLapseStandardPop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVTimeLapseStandardPop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$6 */
    class HandlerC11496 extends Handler {
        HandlerC11496() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    FVTimeLapseStandardPop.this.setHorUiZero();
                    break;
                case 11:
                    FVTimeLapseStandardPop.this.setHorUiNinety();
                    break;
                case 12:
                    FVTimeLapseStandardPop.this.setHorUiZero180();
                    break;
                case 13:
                    FVTimeLapseStandardPop.this.setHorUiNinety270();
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero180() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(0);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(0);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = this.height;
        linearParams.width = (this.height * 2) / 3;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height;
        linearParams2.width = this.height / 6;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height;
        linearParams3.width = this.height / 6;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        this.layout_camera_shortcut_pop_out_linear.setRotation(180.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(0);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(0);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = this.height;
        linearParams.width = (this.height * 2) / 3;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height;
        linearParams3.width = this.height / 6;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height;
        linearParams2.width = this.height / 6;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(0);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(0);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = this.height;
        linearParams.width = (this.height * 2) / 3;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height;
        linearParams2.width = this.height / 6;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height;
        linearParams3.width = this.height / 6;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        this.layout_camera_shortcut_pop_out_linear.setRotation(-90.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety270() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(0);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(0);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = this.height;
        linearParams.width = (this.height * 2) / 3;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height;
        linearParams2.width = this.height / 6;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height;
        linearParams3.width = this.height / 6;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        this.layout_camera_shortcut_pop_out_linear.setRotation(90.0f);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$7 */
    class C11507 implements ScrollPickerView.OnSelectedListener {
        C11507() {
        }

        @Override // com.freevisiontech.fvmobile.widget.view.ScrollPickerView.OnSelectedListener
        public void onSelected(ScrollPickerView scrollPickerView, int position) {
            FVTimeLapseStandardPop.this.shutter = (String) FVTimeLapseStandardPop.this.mData3.get(position);
            String videoDuration = FVTimeLapseStandardPop.this.calculateVideoTime(FVTimeLapseStandardPop.this.shutter, FVTimeLapseStandardPop.this.duration);
            String msg = String.format(FVTimeLapseStandardPop.this.context.getString(2131296591), videoDuration);
            FVTimeLapseStandardPop.this.tvVideoDuration.setText(Html.fromHtml(msg.replaceAll(videoDuration, "<font color='#555555'>" + videoDuration + "</font>")));
        }
    }

    private void initListener() {
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        this.pickerShutter.setOnSelectedListener(new C11507());
        this.pickerDuration.setOnSelectedListener(new C11518());
        this.btnClose.setOnClickListener(new ViewOnClickListenerC11529());
        this.btnStart.setOnClickListener(new ViewOnClickListenerC114110());
        MoveTimelapseUtil.getInstance().init(new C114211());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$8 */
    class C11518 implements ScrollPickerView.OnSelectedListener {
        C11518() {
        }

        @Override // com.freevisiontech.fvmobile.widget.view.ScrollPickerView.OnSelectedListener
        public void onSelected(ScrollPickerView scrollPickerView, int position) {
            FVTimeLapseStandardPop.this.duration = (String) FVTimeLapseStandardPop.this.mData4.get(position);
            String videoDuration = MoveTimelapseUtil.getMotionLapseTimeYesOrNo() ? FVTimeLapseStandardPop.this.calculateVideoTime(FVTimeLapseStandardPop.this.shutter, FVTimeLapseStandardPop.this.duration) : FVTimeLapseStandardPop.this.calculateVideoTimeTwo(FVTimeLapseStandardPop.this.duration);
            String msg = String.format(FVTimeLapseStandardPop.this.context.getString(2131296591), videoDuration);
            FVTimeLapseStandardPop.this.tvVideoDuration.setText(Html.fromHtml(msg.replaceAll(videoDuration, "<font color='#555555'>" + videoDuration + "</font>")));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$9 */
    class ViewOnClickListenerC11529 implements View.OnClickListener {
        ViewOnClickListenerC11529() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVTimeLapseStandardPop.this.showMoveTimeLapseSmoothPop();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$10 */
    class ViewOnClickListenerC114110 implements View.OnClickListener {
        ViewOnClickListenerC114110() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapseStandardPop.this.tvHint.getVisibility() != 0) {
                if (!FVTimeLapseStandardPop.this.isConnected) {
                    Toast.makeText(FVTimeLapseStandardPop.this.context, 2131296491, 1).show();
                    return;
                }
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraFvShareSleep() != 1) {
                    if (Util.isPovReverTimeLapse(FVTimeLapseStandardPop.this.context)) {
                        ViseLog.m1222e("StandardPop 标准模式各参数");
                        double minute = Double.parseDouble(FVTimeLapseStandardPop.this.duration);
                        MoveTimelapseUtil.getInstance().setCameraProgressLinear(2);
                        MoveTimelapseUtil.getInstance().setCameraProgressLinearTime((int) (minute * 60.0d));
                        MoveTimelapseUtil.getInstance().setSelectShutter(Float.valueOf(FVTimeLapseStandardPop.this.shutter).floatValue());
                        MoveTimelapseUtil.getInstance().selectModelCommunication(1, MoveTimelapseUtil.getInstance().getSelectSmoothness(), (int) (60.0d * minute));
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            int cameraHandModel = ((Integer) SPUtils.get(FVTimeLapseStandardPop.this.context, "label_camera_hand_model", 107211)).intValue();
                            if (cameraHandModel == 107211) {
                                SPUtils.put(FVTimeLapseStandardPop.this.context, "label_camera_hand_model", 107212);
                                Util.sendIntEventMessge(107212);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                EventBusUtil.sendEvent(new Event(153));
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$11 */
    class C114211 implements MoveTimelapseUtil.MoveTimelapseListener {
        C114211() {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzDisconnected() {
            FVTimeLapseStandardPop.this.isConnected = false;
            MoveTimelapseUtil.getInstance().detroy();
            if (FVTimeLapseStandardPop.this.pop != null) {
                FVTimeLapseStandardPop.this.pop.dismiss();
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isAddOrRemorePictrueOk(int pictrueCount, int addOrRemove, boolean outOfRange) {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isEveryStepTimeout(int failType, int addOrRemoveOrError) {
            if (failType == 1) {
                Toast.makeText(FVTimeLapseStandardPop.this.context, FVTimeLapseStandardPop.this.context.getResources().getString(2131296330), 1).show();
                ViseLog.m1222e("StandardPop 设置模式返回超时");
                return;
            }
            if (failType == 2) {
                Toast.makeText(FVTimeLapseStandardPop.this.context, FVTimeLapseStandardPop.this.context.getResources().getString(2131296330), 1).show();
                ViseLog.m1222e("StandardPop 接受点数据总超时");
                return;
            }
            if (failType == 3) {
                Toast.makeText(FVTimeLapseStandardPop.this.context, FVTimeLapseStandardPop.this.context.getResources().getString(2131296330), 1).show();
                ViseLog.m1222e("StandardPop 云台发起开始拍摄超时");
            } else if (failType == 4) {
                Toast.makeText(FVTimeLapseStandardPop.this.context, FVTimeLapseStandardPop.this.context.getResources().getString(2131296330), 1).show();
                ViseLog.m1222e("StandardPop 手动开启录像超时");
                FVTimeLapseStandardPop.this.stopShootAndListener();
            } else if (failType == 5) {
                Toast.makeText(FVTimeLapseStandardPop.this.context, FVTimeLapseStandardPop.this.context.getResources().getString(2131296330), 1).show();
                ViseLog.m1222e("StandardPop 自由模式发送总点数超时");
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzSendDataComeon(int point, int pointTime) {
            ViseLog.m1222e("StandardPop 点数据 point:" + point + "pointTime:" + pointTime);
            if (MoveTimelapseUtil.getInstance().getSelectPictruePathList().size() == MoveTimelapseUtil.getInstance().getMap().size() + 1) {
                ArrayList arrayList = new ArrayList(MoveTimelapseUtil.getInstance().getMap().values());
                for (int i = 0; i < arrayList.size(); i++) {
                    ViseLog.m1222e("StandardPop 所有点数据" + ((String) arrayList.get(i)));
                }
                FVTimeLapseStandardPop.this.pointList.clear();
                FVTimeLapseStandardPop.this.pointList.addAll(arrayList);
                FVTimeLapseStandardPop.this.pointListStatic.addAll(FVTimeLapseStandardPop.this.pointList);
                FVTimeLapseStandardPop.this.pointListStatic.add(0, "0");
                MoveTimelapseUtil.getInstance().setPointLineStatic(FVTimeLapseStandardPop.this.pointListStatic);
                FVTimeLapseStandardPop.this.showTimeLinePop();
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzStartShootComeon() {
            ViseLog.m1222e("StandardPop 云台发起开始录像");
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzAckShootingComeon() {
            ViseLog.m1222e("StandardPop 云台应答正在录像");
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzShootEnd(int type) {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzCancelShootSuccess(boolean exit) {
            ViseLog.m1222e("StandardPop 退出延时摄影");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopShootAndListener() {
        MoveTimelapseUtil.getInstance().detroy();
        timeDelayCloseLapseMedia("0");
    }

    private void initData() {
        String videoDuration;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.mData3 = new ArrayList();
        this.mData4 = new ArrayList();
        if (MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
            arrayList.addAll(new ArrayList(Arrays.asList("0.25s", "0.5s", "1s", "2s", "3s", "4s", "5s", "6s", "7s", "8s", "9s", "10s", "20s", "30s", "45s", "60s")));
            arrayList2.addAll(new ArrayList(Arrays.asList("1m", "2m", "3m", "4m", "5m", "6m", "7m", "8m", "9m", "10m", "20m", "30m", "40m", "50m", "1h", "2h", "3h", "4h", "5h")));
            this.mData3.addAll(new ArrayList(Arrays.asList("0.25", "0.5", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "20", "30", "45", "60")));
            this.mData4.addAll(new ArrayList(Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "20", "30", "40", "50", "60", "120", "180", "240", "300")));
        } else {
            arrayList.addAll(new ArrayList(Arrays.asList("0.5s", "1s", "2s", "3s", "4s", "5s", "6s", "7s", "8s", "9s", "10s", "20s", "30s", "45s", "60s")));
            arrayList2.addAll(new ArrayList(Arrays.asList("10s", "30s", "1m", "2m", "3m", "4m", "5m", "6m", "7m", "8m", "9m", "10m", "20m", "30m", "40m", "50m", "1h", "2h", "3h", "4h", "5h")));
            this.mData3.addAll(new ArrayList(Arrays.asList("0.5", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "20", "30", "45", "60")));
            this.mData4.addAll(new ArrayList(Arrays.asList("0.17", "0.5", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "20", "30", "40", "50", "60", "120", "180", "240", "300")));
        }
        this.pickerShutter.setData(arrayList);
        this.pickerDuration.setData(arrayList2);
        if (this.isBacked) {
            this.shutter = String.valueOf(MoveTimelapseUtil.getInstance().getSelectShutter());
            this.duration = String.valueOf(MoveTimelapseUtil.getInstance().getSelectDuration() / 60);
            int shutterIndex = this.mData3.indexOf(this.shutter);
            int durationIndex = this.mData4.indexOf(this.duration);
            this.pickerShutter.setSelectedPosition(shutterIndex);
            this.pickerDuration.setSelectedPosition(durationIndex);
        }
        if (MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
            videoDuration = calculateVideoTime(this.shutter, this.duration);
        } else {
            this.duration = "0.17";
            videoDuration = calculateVideoTimeTwo(this.duration);
        }
        String msg = String.format(this.context.getString(2131296591), videoDuration);
        this.tvVideoDuration.setText(Html.fromHtml(msg.replaceAll(videoDuration, "<font color='#555555'>" + videoDuration + "</font>")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String calculateVideoTime(String interval, String duration) {
        float finterval = Float.parseFloat(interval);
        float fduration = Float.parseFloat(duration);
        float totaltime = (2.0f * fduration) / finterval;
        if (totaltime < 1.0f) {
            this.tvHint.setVisibility(0);
        } else {
            this.tvHint.setVisibility(8);
        }
        return Util.secToTime((int) totaltime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String calculateVideoTimeTwo(String duration) {
        float totaltime = Float.parseFloat(duration) * 60.0f;
        if (totaltime < 1.0f) {
            this.tvHint.setVisibility(0);
        } else {
            this.tvHint.setVisibility(8);
        }
        return Util.secToTime((int) totaltime);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$12 */
    class RunnableC114312 implements Runnable {
        RunnableC114312() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVTimeLapseStandardPop.this.cameraManager != null) {
                FVTimeLapseStandardPop.this.cameraManager.stopMediaRecord();
            }
        }
    }

    private void timeDelayCloseLapseMedia(String duration) {
        int time = (int) ((Double.parseDouble(duration) * 1000.0d * 60.0d) + 900.0d);
        new Handler().postDelayed(new RunnableC114312(), time);
    }

    public void setPop(PopupWindow pop, FVTimeLapseStandardPop timeLapsePop) {
        this.pop = pop;
        CameraUtils.setFrameLayerNumber(4);
        if (pop != null) {
            pop.setOnDismissListener(new C114413(timeLapsePop));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseStandardPop$13 */
    class C114413 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVTimeLapseStandardPop val$timeLapsePop;

        C114413(FVTimeLapseStandardPop fVTimeLapseStandardPop) {
            this.val$timeLapsePop = fVTimeLapseStandardPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVTimeLapseStandardPop.this.context.unregisterReceiver(FVTimeLapseStandardPop.this.broad);
            Util.sendIntEventMessge(100010);
            SPUtils.put(FVTimeLapseStandardPop.this.context, "pop_show_outside_click_interceptor", false);
            EventBus.getDefault().unregister(this.val$timeLapsePop);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMoveTimeLapseSmoothPop() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVMoveTimelapseSmoothPop fvMoveTimelapseSmoothPop = new FVMoveTimelapseSmoothPop();
        fvMoveTimelapseSmoothPop.init(this.context, this.parentView, true);
        PopupWindow pop2 = new PopupWindow(fvMoveTimelapseSmoothPop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427749);
        pop2.setOutsideTouchable(false);
        fvMoveTimelapseSmoothPop.setPop(pop2, fvMoveTimelapseSmoothPop);
        int right = this.parentView.getRight() + Util.dip2px(this.context, 2.0f);
        pop2.showAtLocation(this.parentView.findViewById(2131755216), 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTimeLinePop() {
        Log.e("-----------------", "----------  7777  8888  9999   2019-03-04  end ------- FVTimeLapseStandardPop  OK键响应事件   响应事件   响应事件");
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVMoveTimelapseTimeLinePop timeLinePop = new FVMoveTimelapseTimeLinePop();
        timeLinePop.init(this.context, this.parentView);
        PopupWindow pop = new PopupWindow(timeLinePop.getView(), height, height);
        pop.setBackgroundDrawable(new ColorDrawable(0));
        pop.setAnimationStyle(2131427749);
        pop.setOutsideTouchable(false);
        timeLinePop.setPop(pop, timeLinePop);
        timeLinePop.setData(MoveTimelapseUtil.getInstance().getSelectPictruePathList(), this.pointList);
        timeLinePop.setShutterAndDuration(this.shutter, this.duration);
        int right = this.parentView.getRight() + Util.dip2px(this.context, 2.0f);
        pop.showAtLocation(this.parentView.findViewById(2131755216), 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    public View getView() {
        return this.view;
    }
}
