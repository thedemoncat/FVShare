package com.freevisiontech.fvmobile.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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
import com.alanapi.switchbutton.SwitchButton;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.freevisiontech.fvmobile.widget.view.ScrollPickerView;
import com.freevisiontech.fvmobile.widget.view.StringScrollPicker;
import com.freevisiontech.utils.ScreenOrientationUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVTimeLapsePop {
    private OrientationBroadPopup broad;
    ImageView btnClose;
    Button btnStart;
    private FVCameraManager cameraManager;
    private Context context;
    private int height;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private LinearLayout layout_lapse_shutter_interval;
    private RelativeLayout layout_lapse_time_duration;
    private LinearLayout ll_recording_long_light_switch;
    private List<CharSequence> mData3;
    private List<CharSequence> mData4;
    private SwitchButton mTripodSwitch;
    private RelativeLayout msTripodRl;
    private View parentView;
    StringScrollPicker pickerDuration;
    StringScrollPicker pickerShutter;
    private PopupWindow pop;
    private LoadingView progressDialog;
    private SwitchButton recording_long_light_switch;
    private RelativeLayout rl_recording_long_light;
    TextView tvHint;
    TextView tvVideoDuration;
    private View view;
    private String shutter = "0.25";
    private String duration = "1";
    private boolean misTripodCanUse = false;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC11355();
    private int stirPosition = -1;
    private boolean scaleSlide = false;

    public void init(Context context, View parentView) {
        this.parentView = parentView;
        this.context = context;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968786, (ViewGroup) null);
        this.btnClose = (ImageView) this.view.findViewById(2131756070);
        this.tvHint = (TextView) this.view.findViewById(2131755283);
        this.tvVideoDuration = (TextView) this.view.findViewById(2131756204);
        this.btnStart = (Button) this.view.findViewById(2131756211);
        this.pickerShutter = (StringScrollPicker) this.view.findViewById(2131756201);
        this.pickerDuration = (StringScrollPicker) this.view.findViewById(2131756203);
        this.progressDialog = new LoadingView(context);
        this.mTripodSwitch = (SwitchButton) this.view.findViewById(2131756210);
        this.msTripodRl = (RelativeLayout) this.view.findViewById(2131756208);
        checkTripodCanUse();
        initData();
        initSystemLight();
        initListener();
        this.height = Util.getDeviceSize(context).y - Util.dip2px(context, 30.0f);
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (LinearLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        TextView layout_time_lapse_pop_new_title = (TextView) this.view.findViewById(2131756198);
        if (MoveTimelapseUtil.getTimeLapseStaticOrDynamic()) {
            layout_time_lapse_pop_new_title.setText(2131296488);
        } else {
            layout_time_lapse_pop_new_title.setText(2131296487);
        }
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC11271());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC11322());
        CameraUtils.setFrameLayerNumber(2);
        this.layout_lapse_shutter_interval = (LinearLayout) this.view.findViewById(2131756199);
        this.layout_lapse_time_duration = (RelativeLayout) this.view.findViewById(2131756202);
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            this.stirPosition = 0;
            if (this.stirPosition == 0) {
                setBackgroundColorSelect(this.stirPosition);
            }
        }
        CameraUtils.setIsBooleanTimeLapseUIShow(true);
        this.pickerShutter.autoScrollToPosition(1, 100L, new LinearInterpolator());
        this.pickerDuration.autoScrollToPosition(1, 100L, new LinearInterpolator());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$1 */
    class ViewOnClickListenerC11271 implements View.OnClickListener {
        ViewOnClickListenerC11271() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapsePop.this.pop != null) {
                FVTimeLapsePop.this.pop.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$2 */
    class ViewOnClickListenerC11322 implements View.OnClickListener {
        ViewOnClickListenerC11322() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapsePop.this.pop != null) {
                FVTimeLapsePop.this.pop.dismiss();
            }
        }
    }

    private void initSystemLight() {
        this.rl_recording_long_light = (RelativeLayout) this.view.findViewById(2131756205);
        this.recording_long_light_switch = (SwitchButton) this.view.findViewById(2131756206);
        this.recording_long_light_switch.setOnCheckedChangeListener(new C11333());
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
            this.ll_recording_long_light_switch.setOnClickListener(new ViewOnClickListenerC11344());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$3 */
    class C11333 implements CompoundButton.OnCheckedChangeListener {
        C11333() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
            if (isChecked) {
                SPUtil.setParam(FVTimeLapsePop.this.context, "time_lapse_recording_long_light", 107771);
            } else {
                SPUtil.setParam(FVTimeLapsePop.this.context, "time_lapse_recording_long_light", 107770);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$4 */
    class ViewOnClickListenerC11344 implements View.OnClickListener {
        ViewOnClickListenerC11344() {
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

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVTimeLapsePop x0, ViewOnClickListenerC11271 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVTimeLapsePop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVTimeLapsePop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVTimeLapsePop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVTimeLapsePop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$5 */
    class HandlerC11355 extends Handler {
        HandlerC11355() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVTimeLapsePop.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVTimeLapsePop.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVTimeLapsePop.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVTimeLapsePop.this.setHorUiNinety270();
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

    private void initListener() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.pickerShutter.setOnSelectedListener(new C11366());
        this.pickerDuration.setOnSelectedListener(new C11377());
        this.btnClose.setOnClickListener(new ViewOnClickListenerC11388());
        this.btnStart.setOnClickListener(new ViewOnClickListenerC11399());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$6 */
    class C11366 implements ScrollPickerView.OnSelectedListener {
        C11366() {
        }

        @Override // com.freevisiontech.fvmobile.widget.view.ScrollPickerView.OnSelectedListener
        public void onSelected(ScrollPickerView scrollPickerView, int position) {
            FVTimeLapsePop.this.shutter = (String) FVTimeLapsePop.this.mData3.get(position);
            String videoDuration = FVTimeLapsePop.this.calculateVideoTime(FVTimeLapsePop.this.shutter, FVTimeLapsePop.this.duration);
            String msg = String.format(FVTimeLapsePop.this.context.getString(2131296591), videoDuration);
            String msg2 = msg.replaceAll(videoDuration, "<font color='#555555'>" + videoDuration + "</font>");
            if (Integer.valueOf(FVTimeLapsePop.this.duration).intValue() == 99999) {
                FVTimeLapsePop.this.tvVideoDuration.setText(2131296636);
            } else {
                FVTimeLapsePop.this.tvVideoDuration.setText(Html.fromHtml(msg2));
            }
            CameraUtils.setTimeLapseDuration(Integer.valueOf(FVTimeLapsePop.this.duration).intValue());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$7 */
    class C11377 implements ScrollPickerView.OnSelectedListener {
        C11377() {
        }

        @Override // com.freevisiontech.fvmobile.widget.view.ScrollPickerView.OnSelectedListener
        public void onSelected(ScrollPickerView scrollPickerView, int position) {
            FVTimeLapsePop.this.duration = (String) FVTimeLapsePop.this.mData4.get(position);
            String videoDuration = FVTimeLapsePop.this.calculateVideoTime(FVTimeLapsePop.this.shutter, FVTimeLapsePop.this.duration);
            String msg = String.format(FVTimeLapsePop.this.context.getString(2131296591), videoDuration);
            String msg2 = msg.replaceAll(videoDuration, "<font color='#555555'>" + videoDuration + "</font>");
            if (Integer.valueOf(FVTimeLapsePop.this.duration).intValue() == 99999) {
                FVTimeLapsePop.this.tvVideoDuration.setText(2131296636);
            } else {
                FVTimeLapsePop.this.tvVideoDuration.setText(Html.fromHtml(msg2));
            }
            CameraUtils.setTimeLapseDuration(Integer.valueOf(FVTimeLapsePop.this.duration).intValue());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$8 */
    class ViewOnClickListenerC11388 implements View.OnClickListener {
        ViewOnClickListenerC11388() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapsePop.this.pop != null) {
                FVTimeLapsePop.this.pop.dismiss();
            }
            Util.sendIntEventMessge(10008);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$9 */
    class ViewOnClickListenerC11399 implements View.OnClickListener {
        ViewOnClickListenerC11399() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapsePop.this.tvHint.getVisibility() != 0) {
                FVTimeLapsePop.this.misTripodCanUse = true;
                if (MoveTimelapseUtil.getTimeLapseStaticOrDynamic()) {
                    BleByteUtil.setPTZParameters((byte) 55, (byte) 1, (byte) 1);
                    SPUtils.put(FVTimeLapsePop.this.context, "tripod_mod_switch", true);
                } else {
                    BleByteUtil.setPTZParameters((byte) 55, (byte) 0, (byte) 1);
                    SPUtils.put(FVTimeLapsePop.this.context, "tripod_mod_switch", false);
                }
                if (FVTimeLapsePop.this.cameraManager.getCameraManagerType() == 2) {
                    new Handler().postDelayed(new AnonymousClass1(), 200L);
                } else {
                    BleByteUtil.setPTZParameters((byte) 45, (byte) 2);
                }
                int minute = Integer.parseInt(FVTimeLapsePop.this.duration);
                MoveTimelapseUtil.getInstance().setCameraProgressLinear(1);
                MoveTimelapseUtil.getInstance().setCameraProgressLinearTime(minute * 60);
                FVTimeLapsePop.this.startTimeLapseMeida(FVTimeLapsePop.this.shutter);
                FVTimeLapsePop.this.timeDelayCloseLapseMedia(FVTimeLapsePop.this.duration);
                if (FVTimeLapsePop.this.pop != null) {
                    FVTimeLapsePop.this.pop.dismiss();
                }
                CameraUtils.setTimelapseIng(true);
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setCameraVideoSymbolStart(0);
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    int cameraHandModel = ((Integer) SPUtils.get(FVTimeLapsePop.this.context, "label_camera_hand_model", 107211)).intValue();
                    if (cameraHandModel == 107211) {
                        SPUtils.put(FVTimeLapsePop.this.context, "label_camera_hand_model", 107212);
                        Util.sendIntEventMessge(107212);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$9$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BleByteUtil.setPTZParameters((byte) 45, (byte) 2);
            }
        }
    }

    private void startTimeLapseVideoOnClick() {
        if (this.tvHint.getVisibility() != 0) {
            this.myHandler.postDelayed(new RunnableC112810(), 100L);
            if (this.cameraManager.getCameraManagerType() == 2) {
                new Handler().postDelayed(new RunnableC112911(), 200L);
            } else {
                this.myHandler.postDelayed(new RunnableC113012(), 50L);
            }
            int minute = Integer.parseInt(this.duration);
            MoveTimelapseUtil.getInstance().setCameraProgressLinear(1);
            MoveTimelapseUtil.getInstance().setCameraProgressLinearTime(minute * 60);
            startTimeLapseMeida(this.shutter);
            timeDelayCloseLapseMedia(this.duration);
            if (this.pop != null) {
                this.pop.dismiss();
            }
            CameraUtils.setTimelapseIng(true);
            MoveTimelapseUtil.getInstance();
            MoveTimelapseUtil.setCameraVideoSymbolStart(0);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                int cameraHandModel = ((Integer) SPUtils.get(this.context, "label_camera_hand_model", 107211)).intValue();
                if (cameraHandModel == 107211) {
                    SPUtils.put(this.context, "label_camera_hand_model", 107212);
                    Util.sendIntEventMessge(107212);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$10 */
    class RunnableC112810 implements Runnable {
        RunnableC112810() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVTimeLapsePop.this.misTripodCanUse = true;
            if (MoveTimelapseUtil.getTimeLapseStaticOrDynamic()) {
                BleByteUtil.setPTZParameters((byte) 55, (byte) 1, (byte) 1);
                SPUtils.put(FVTimeLapsePop.this.context, "tripod_mod_switch", true);
            } else {
                BleByteUtil.setPTZParameters((byte) 55, (byte) 0, (byte) 1);
                SPUtils.put(FVTimeLapsePop.this.context, "tripod_mod_switch", false);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$11 */
    class RunnableC112911 implements Runnable {
        RunnableC112911() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BleByteUtil.setPTZParameters((byte) 45, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$12 */
    class RunnableC113012 implements Runnable {
        RunnableC113012() {
        }

        @Override // java.lang.Runnable
        public void run() {
            BleByteUtil.setPTZParameters((byte) 45, (byte) 2);
        }
    }

    private void checkTripodCanUse() {
        boolean connected = ViseBluetooth.getInstance().isConnected();
        String ptzType = MyApplication.CURRENT_PTZ_TYPE;
        String gmuFirmwareVersion = BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING;
        String imuFirmwareVersion = BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING;
        if (connected && gmuFirmwareVersion != null && imuFirmwareVersion != null) {
            boolean gmuVersionHigher = true;
            boolean imuVersionHigher = true;
            if (ptzType.equals("")) {
                gmuVersionHigher = gmuFirmwareVersion.compareTo("01.00.00.38") > 0;
                imuVersionHigher = imuFirmwareVersion.compareTo("01.00.00.55") > 0;
            } else if (ptzType.equals("VILTA_MOBILE_FM300")) {
                gmuVersionHigher = gmuFirmwareVersion.compareTo("00.00.02.08") > 0;
                imuVersionHigher = imuFirmwareVersion.compareTo("02.00.00.04") > 0;
            } else if (ptzType.equals("VILTA_MOBILE_FM210")) {
                gmuVersionHigher = true;
                imuVersionHigher = true;
            }
            if (CameraUtils.getCurrentPageIndex() == 0) {
                gmuVersionHigher = gmuFirmwareVersion.compareTo("01.00.00.38") > 0;
                imuVersionHigher = imuFirmwareVersion.compareTo("01.00.00.55") > 0;
            } else if (CameraUtils.getCurrentPageIndex() == 1) {
                gmuVersionHigher = gmuFirmwareVersion.compareTo("00.00.02.08") > 0;
                imuVersionHigher = imuFirmwareVersion.compareTo("02.00.00.04") > 0;
            } else if (CameraUtils.getCurrentPageIndex() == 2) {
                gmuVersionHigher = true;
                imuVersionHigher = true;
            }
            this.misTripodCanUse = gmuVersionHigher && imuVersionHigher;
        } else {
            this.misTripodCanUse = false;
        }
        if (this.misTripodCanUse) {
            this.msTripodRl.setVisibility(8);
            return;
        }
        this.msTripodRl.setVisibility(8);
        RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(this.tvHint.getLayoutParams());
        lp.setMargins(0, 10, 0, 0);
        lp.setMarginStart(this.context.getResources().getDimensionPixelSize(2131361978));
        lp.setMarginEnd(this.context.getResources().getDimensionPixelSize(2131361977));
        this.tvHint.setLayoutParams(lp);
    }

    private void initData() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.mData3 = new ArrayList();
        this.mData4 = new ArrayList();
        arrayList.addAll(new ArrayList(Arrays.asList("0.25s", "0.5s", "1s", "2s", "3s", "4s", "5s", "6s", "7s", "8s", "9s", "10s", "20s", "30s", "45s", "60s")));
        arrayList2.addAll(new ArrayList(Arrays.asList("1m", "2m", "3m", "4m", "5m", "6m", "7m", "8m", "9m", "10m", "20m", "30m", "40m", "50m", "1h", "2h", "3h", "4h", "5h", "M")));
        this.mData3.addAll(new ArrayList(Arrays.asList("0.25", "0.5", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "20", "30", "45", "60")));
        this.mData4.addAll(new ArrayList(Arrays.asList("1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "20", "30", "40", "50", "60", "120", "180", "240", "300", "99999")));
        this.pickerShutter.setData(arrayList);
        this.pickerDuration.setData(arrayList2);
        String videoDuration = calculateVideoTime(this.shutter, this.duration);
        String msg = String.format(this.context.getString(2131296591), videoDuration);
        String msg2 = msg.replaceAll(videoDuration, "<font color='#555555'>" + videoDuration + "</font>");
        if (Integer.valueOf(this.duration).intValue() == 99999) {
            this.tvVideoDuration.setText(2131296636);
        } else {
            this.tvVideoDuration.setText(Html.fromHtml(msg2));
        }
        CameraUtils.setTimeLapseDuration(Integer.valueOf(this.duration).intValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimeLapseMeida(String interval) {
        float fInterval = Float.parseFloat(interval);
        int orientation = ScreenOrientationUtil.getInstance().getOrientation();
        String path = Util.getOutputMoveTimeLapseMediaFile(3, this.context).getPath();
        CameraUtils.setMoveOrDelayTimeLapsePath(path);
        CameraUtils.setMoveOrDelayTimeLapseIng(true);
        CameraUtils.setMoveOrDelayTimeLapseShutter(fInterval);
        int lensMode = ((Integer) SPUtils.get(this.context, "camera_lens_mode", 10102)).intValue();
        if (lensMode == 10101) {
            if (orientation == 90) {
                orientation = 270;
            } else if (orientation == 270) {
                orientation = 90;
            }
        }
        int lensMode2 = ((Integer) SPUtils.get(this.context, "camera_lens_mode", 10102)).intValue();
        if (lensMode2 == 10101) {
            CameraUtils.getCheckMediaRecordFrontSize();
        } else {
            CameraUtils.getCheckMediaRecordSize();
        }
        if (this.cameraManager.getCameraManagerType() == 1) {
            int move_lapse_high_or_low = ((Integer) SPUtils.get(this.context, "set_camera_move_lapse_high_or_low", 107050)).intValue();
            if (move_lapse_high_or_low == 107050) {
                this.cameraManager.startTimeLapseMediaRecordEx(path, 1001, orientation, fInterval);
                return;
            } else {
                this.cameraManager.startTimeLapseMediaRecordEx(path, 1000, orientation, fInterval);
                return;
            }
        }
        int move_lapse_high_or_low2 = ((Integer) SPUtils.get(this.context, "set_camera_move_lapse_high_or_low_camera2", 107050)).intValue();
        if (move_lapse_high_or_low2 == 107050) {
            this.cameraManager.startTimeLapseMediaRecordEx(path, 1001, orientation, fInterval);
        } else {
            this.cameraManager.startTimeLapseMediaRecordEx(path, 1000, orientation, fInterval);
        }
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
    public void timeDelayCloseLapseMedia(String duration) {
        CameraUtils.setTimeLapseDuration(Integer.valueOf(duration).intValue());
        int time = (Integer.valueOf(duration).intValue() * 1000 * 60) + 900;
        Util.sendIntEventMessge(106950, String.valueOf(time));
    }

    public void setPop(PopupWindow pop, FVTimeLapsePop timeLapsePop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C113113(timeLapsePop));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapsePop$13 */
    class C113113 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVTimeLapsePop val$timeLapsePop;

        C113113(FVTimeLapsePop fVTimeLapsePop) {
            this.val$timeLapsePop = fVTimeLapsePop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            CameraUtils.setIsBooleanTimeLapseUIShow(false);
            FVTimeLapsePop.this.context.unregisterReceiver(FVTimeLapsePop.this.broad);
            EventBus.getDefault().unregister(this.val$timeLapsePop);
            Util.sendIntEventMessge(100010);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106900:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                    boolean isConnected = ViseBluetooth.getInstance().isConnected();
                    if (isConnected) {
                        MoveTimelapseUtil.getInstance().cancelShoot();
                    }
                    if (this.pop != null) {
                        this.pop.dismiss();
                    }
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setMoveTimelapseRecording(false);
                }
                break;
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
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
                if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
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
                    startTimeLapseVideoOnClick();
                }
                break;
            case 107704:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                    if (this.pop != null) {
                        this.pop.dismiss();
                    }
                    Util.sendIntEventMessge(10008);
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
        }
    }

    public View getView() {
        return this.view;
    }
}
