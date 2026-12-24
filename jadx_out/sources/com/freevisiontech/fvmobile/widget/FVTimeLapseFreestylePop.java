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
import android.widget.Toast;
import com.alanapi.switchbutton.SwitchButton;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVKcfFreestyleActivity;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Constants;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.LoadingView;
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
public class FVTimeLapseFreestylePop {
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
    private LoadingView progressDialog;
    private SwitchButton recording_long_light_switch;
    private RelativeLayout rl_recording_long_light;
    TextView tvHint;
    TextView tvVideoDuration;
    private View view;
    private String shutter = "0.25";
    private String duration = "1";
    private int smooothValue = 0;
    private boolean isConnected = false;
    private int type = -1;
    private ArrayList<String> pointList = new ArrayList<>();
    private boolean isBack = false;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC11225();
    private int stirPosition = -1;
    private boolean scaleSlide = false;

    public void init(Context context, View parentView) {
        this.parentView = parentView;
        this.context = context;
        this.isBack = false;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968786, (ViewGroup) null);
        this.btnClose = (ImageView) this.view.findViewById(2131756070);
        this.tvHint = (TextView) this.view.findViewById(2131755283);
        this.tvVideoDuration = (TextView) this.view.findViewById(2131756204);
        this.btnStart = (Button) this.view.findViewById(2131756211);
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
        this.progressDialog = new LoadingView(context);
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC11151());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC11192());
        CameraUtils.setMoveTimelapseIng(false);
        CameraUtils.setMoveTimelapseRecording(true);
        CameraUtils.setFrameLayerNumber(2);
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

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$1 */
    class ViewOnClickListenerC11151 implements View.OnClickListener {
        ViewOnClickListenerC11151() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapseFreestylePop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$2 */
    class ViewOnClickListenerC11192 implements View.OnClickListener {
        ViewOnClickListenerC11192() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapseFreestylePop.this.pop != null) {
            }
        }
    }

    private void initSystemLight() {
        this.rl_recording_long_light = (RelativeLayout) this.view.findViewById(2131756205);
        this.recording_long_light_switch = (SwitchButton) this.view.findViewById(2131756206);
        this.recording_long_light_switch.setOnCheckedChangeListener(new C11203());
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
            this.ll_recording_long_light_switch.setOnClickListener(new ViewOnClickListenerC11214());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$3 */
    class C11203 implements CompoundButton.OnCheckedChangeListener {
        C11203() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
            if (isChecked) {
                SPUtil.setParam(FVTimeLapseFreestylePop.this.context, "time_lapse_recording_long_light", 107771);
            } else {
                SPUtil.setParam(FVTimeLapseFreestylePop.this.context, "time_lapse_recording_long_light", 107770);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$4 */
    class ViewOnClickListenerC11214 implements View.OnClickListener {
        ViewOnClickListenerC11214() {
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

        /* synthetic */ OrientationBroadPopup(FVTimeLapseFreestylePop x0, ViewOnClickListenerC11151 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVTimeLapseFreestylePop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVTimeLapseFreestylePop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVTimeLapseFreestylePop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVTimeLapseFreestylePop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$5 */
    class HandlerC11225 extends Handler {
        HandlerC11225() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVTimeLapseFreestylePop.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVTimeLapseFreestylePop.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVTimeLapseFreestylePop.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVTimeLapseFreestylePop.this.setHorUiNinety270();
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
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        this.pickerShutter.setOnSelectedListener(new C11236());
        this.pickerDuration.setOnSelectedListener(new C11247());
        this.btnClose.setOnClickListener(new ViewOnClickListenerC11258());
        this.btnStart.setOnClickListener(new ViewOnClickListenerC11269());
        MoveTimelapseUtil.getInstance().init(new C111610());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$6 */
    class C11236 implements ScrollPickerView.OnSelectedListener {
        C11236() {
        }

        @Override // com.freevisiontech.fvmobile.widget.view.ScrollPickerView.OnSelectedListener
        public void onSelected(ScrollPickerView scrollPickerView, int position) {
            FVTimeLapseFreestylePop.this.shutter = (String) FVTimeLapseFreestylePop.this.mData3.get(position);
            String videoDuration = FVTimeLapseFreestylePop.this.calculateVideoTime(FVTimeLapseFreestylePop.this.shutter, FVTimeLapseFreestylePop.this.duration);
            String msg = String.format(FVTimeLapseFreestylePop.this.context.getString(2131296591), videoDuration);
            FVTimeLapseFreestylePop.this.tvVideoDuration.setText(Html.fromHtml(msg.replaceAll(videoDuration, "<font color='#555555'>" + videoDuration + "</font>")));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$7 */
    class C11247 implements ScrollPickerView.OnSelectedListener {
        C11247() {
        }

        @Override // com.freevisiontech.fvmobile.widget.view.ScrollPickerView.OnSelectedListener
        public void onSelected(ScrollPickerView scrollPickerView, int position) {
            FVTimeLapseFreestylePop.this.duration = (String) FVTimeLapseFreestylePop.this.mData4.get(position);
            String videoDuration = MoveTimelapseUtil.getMotionLapseTimeYesOrNo() ? FVTimeLapseFreestylePop.this.calculateVideoTime(FVTimeLapseFreestylePop.this.shutter, FVTimeLapseFreestylePop.this.duration) : FVTimeLapseFreestylePop.this.calculateVideoTimeTwo(FVTimeLapseFreestylePop.this.duration);
            String msg = String.format(FVTimeLapseFreestylePop.this.context.getString(2131296591), videoDuration);
            FVTimeLapseFreestylePop.this.tvVideoDuration.setText(Html.fromHtml(msg.replaceAll(videoDuration, "<font color='#555555'>" + videoDuration + "</font>")));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$8 */
    class ViewOnClickListenerC11258 implements View.OnClickListener {
        ViewOnClickListenerC11258() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVTimeLapseFreestylePop.this.isBack = true;
            Intent intent = new Intent(FVTimeLapseFreestylePop.this.context, (Class<?>) FVKcfFreestyleActivity.class);
            intent.putExtra("enterorback", 2);
            intent.putStringArrayListExtra("videos_path", MoveTimelapseUtil.getInstance().getSelectPictruePathList());
            FVTimeLapseFreestylePop.this.context.startActivity(intent);
            if (FVTimeLapseFreestylePop.this.pop != null) {
                FVTimeLapseFreestylePop.this.pop.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$9 */
    class ViewOnClickListenerC11269 implements View.OnClickListener {
        ViewOnClickListenerC11269() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVTimeLapseFreestylePop.this.tvHint.getVisibility() != 0) {
                if (!FVTimeLapseFreestylePop.this.isConnected) {
                    Toast.makeText(FVTimeLapseFreestylePop.this.context, 2131296491, 1).show();
                    return;
                }
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraFvShareSleep() != 1) {
                    if (Util.isPovReverTimeLapse(FVTimeLapseFreestylePop.this.context)) {
                        ViseLog.m1222e("FreeStyle 自由模式离散点.....各流程");
                        FVTimeLapseFreestylePop.this.progressDialog.setMessage(FVTimeLapseFreestylePop.this.context.getString(2131296633));
                        FVTimeLapseFreestylePop.this.progressDialog.show();
                        FVTimeLapseFreestylePop.this.progressDialog.setCancelable(true);
                        FVTimeLapseFreestylePop.this.progressDialog.setCanceledOnTouchOutside(false);
                        double minute = Double.parseDouble(FVTimeLapseFreestylePop.this.duration);
                        MoveTimelapseUtil.getInstance().setCameraProgressLinear(3);
                        MoveTimelapseUtil.getInstance().setCameraProgressLinearTime((int) (minute * 60.0d));
                        MoveTimelapseUtil.getInstance().setSelectShutter(Float.valueOf(FVTimeLapseFreestylePop.this.shutter).floatValue());
                        MoveTimelapseUtil.getInstance().selectModelCommunication(2, 0, (int) (minute * 60.0d));
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            int cameraHandModel = ((Integer) SPUtils.get(FVTimeLapseFreestylePop.this.context, "label_camera_hand_model", 107211)).intValue();
                            if (cameraHandModel == 107211) {
                                SPUtils.put(FVTimeLapseFreestylePop.this.context, "label_camera_hand_model", 107212);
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

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$10 */
    class C111610 implements MoveTimelapseUtil.MoveTimelapseListener {
        C111610() {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzDisconnected() {
            FVTimeLapseFreestylePop.this.isConnected = false;
            if (FVTimeLapseFreestylePop.this.progressDialog != null && FVTimeLapseFreestylePop.this.progressDialog.isShowing()) {
                FVTimeLapseFreestylePop.this.progressDialog.dismiss();
            }
            MoveTimelapseUtil.getInstance().detroy();
            if (FVTimeLapseFreestylePop.this.pop != null && FVTimeLapseFreestylePop.this.pop.isShowing()) {
                FVTimeLapseFreestylePop.this.pop.dismiss();
            }
            FVTimeLapseFreestylePop.this.stopShootAndListener();
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isAddOrRemorePictrueOk(int pictrueCount, int addOrRemove, boolean outOfRange) {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isEveryStepTimeout(int failType, int addOrRemoveOrError) {
            if (FVTimeLapseFreestylePop.this.progressDialog != null) {
                FVTimeLapseFreestylePop.this.progressDialog.dismiss();
            }
            if (failType == 1) {
                Toast.makeText(FVTimeLapseFreestylePop.this.context, FVTimeLapseFreestylePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVTimeLapseFreestylePop.this.pop != null) {
                    FVTimeLapseFreestylePop.this.pop.dismiss();
                    return;
                }
                return;
            }
            if (failType == 2) {
                Toast.makeText(FVTimeLapseFreestylePop.this.context, FVTimeLapseFreestylePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVTimeLapseFreestylePop.this.pop != null) {
                    FVTimeLapseFreestylePop.this.pop.dismiss();
                    return;
                }
                return;
            }
            if (failType == 3) {
                Toast.makeText(FVTimeLapseFreestylePop.this.context, FVTimeLapseFreestylePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVTimeLapseFreestylePop.this.pop != null) {
                    MoveTimelapseUtil.getInstance().detroy();
                    FVTimeLapseFreestylePop.this.pop.dismiss();
                    return;
                }
                return;
            }
            if (failType == 4) {
                Toast.makeText(FVTimeLapseFreestylePop.this.context, FVTimeLapseFreestylePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVTimeLapseFreestylePop.this.pop != null) {
                    FVTimeLapseFreestylePop.this.pop.dismiss();
                }
                ViseLog.m1222e("手动开启录像超时");
                FVTimeLapseFreestylePop.this.stopShootAndListener();
                return;
            }
            if (failType == 5) {
                Toast.makeText(FVTimeLapseFreestylePop.this.context, FVTimeLapseFreestylePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVTimeLapseFreestylePop.this.pop != null) {
                    MoveTimelapseUtil.getInstance().detroy();
                    FVTimeLapseFreestylePop.this.pop.dismiss();
                }
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzSendDataComeon(int point, int pointTime) {
            FVTimeLapseFreestylePop.this.pointList.add(point, pointTime + "");
            ViseLog.m1222e("point:" + point + "pointTime:" + pointTime);
            if (MoveTimelapseUtil.getInstance().getSelectPictruePathList().size() == FVTimeLapseFreestylePop.this.pointList.size() + 1) {
                FVTimeLapseFreestylePop.this.progressDialog.dismiss();
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzStartShootComeon() {
            ViseLog.m1222e("云台发起开始录像");
            if (FVTimeLapseFreestylePop.this.progressDialog != null) {
                FVTimeLapseFreestylePop.this.progressDialog.dismiss();
            }
            if (FVTimeLapseFreestylePop.this.isConnected) {
                Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING = true;
                FVTimeLapseFreestylePop.this.startTimeLapseMeida(FVTimeLapseFreestylePop.this.shutter);
                FVTimeLapseFreestylePop.this.timeDelayCloseLapseMedia(FVTimeLapseFreestylePop.this.duration);
                MoveTimelapseUtil.getInstance().startShoot();
            }
            if (FVTimeLapseFreestylePop.this.pop != null) {
                FVTimeLapseFreestylePop.this.pop.dismiss();
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzAckShootingComeon() {
            ViseLog.m1222e("云台应答正在录像");
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzShootEnd(int type) {
            ViseLog.m1222e("录像异常结束,退出" + type);
            if (type == 1 || type == 2) {
                FVTimeLapseFreestylePop.this.stopShootAndListener();
            } else if (type == 3) {
                MoveTimelapseUtil.getInstance().cancelShoot();
                FVTimeLapseFreestylePop.this.stopShootAndListener();
            }
            if (FVTimeLapseFreestylePop.this.progressDialog != null) {
                FVTimeLapseFreestylePop.this.progressDialog.dismiss();
            }
            if (FVTimeLapseFreestylePop.this.pop != null) {
                FVTimeLapseFreestylePop.this.pop.dismiss();
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzCancelShootSuccess(boolean exit) {
            ViseLog.m1222e("FVTimeLapsePop 退出延时摄影");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopShootAndListener() {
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
    public void startTimeLapseMeida(String interval) {
        String path;
        int qulity;
        float fInterval = Float.parseFloat(interval);
        int orientation = ScreenOrientationUtil.getInstance().getOrientation();
        if (MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
            path = Util.getOutputMoveTimeLapseMediaFile(3, this.context).getPath();
        } else {
            path = Util.getOutputMoveLapseMediaFile(3, this.context).getPath();
        }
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
            qulity = CameraUtils.getCheckMediaRecordFrontSize();
        } else {
            qulity = CameraUtils.getCheckMediaRecordSize();
        }
        if (MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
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
                return;
            } else {
                this.cameraManager.startTimeLapseMediaRecordEx(path, 1000, orientation, fInterval);
                return;
            }
        }
        this.cameraManager.startMediaRecordEx(path, qulity, orientation);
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

    /* JADX INFO: Access modifiers changed from: private */
    public void timeDelayCloseLapseMedia(String duration) {
        int time = (int) ((Double.parseDouble(duration) * 1000.0d * 60.0d) + 900.0d);
        Util.sendIntEventMessge(106950, String.valueOf(time));
    }

    public void setPop(PopupWindow pop, FVTimeLapseFreestylePop timeLapsePop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C111711(timeLapsePop));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$11 */
    class C111711 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVTimeLapseFreestylePop val$timeLapsePop;

        C111711(FVTimeLapseFreestylePop fVTimeLapseFreestylePop) {
            this.val$timeLapsePop = fVTimeLapseFreestylePop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ViseLog.m1222e("自由模式销毁 666 ");
            if (FVTimeLapseFreestylePop.this.cameraManager == null || FVTimeLapseFreestylePop.this.cameraManager.isMediaRecording() || !FVTimeLapseFreestylePop.this.isBack) {
            }
            FVTimeLapseFreestylePop.this.context.unregisterReceiver(FVTimeLapseFreestylePop.this.broad);
            Util.sendIntEventMessge(100010);
            SPUtils.put(FVTimeLapseFreestylePop.this.context, "pop_show_outside_click_interceptor", false);
            EventBus.getDefault().unregister(this.val$timeLapsePop);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106980:
                if (this.pop != null) {
                    Util.sendIntEventMessge(10008);
                    CameraUtils.setMoveTimelapseIng(false);
                    this.pop.dismiss();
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
                    new Handler().postDelayed(new RunnableC111812(), 50L);
                }
                break;
            case 107704:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                    this.isBack = true;
                    Intent intent = new Intent(this.context, (Class<?>) FVKcfFreestyleActivity.class);
                    intent.putExtra("enterorback", 2);
                    intent.putStringArrayListExtra("videos_path", MoveTimelapseUtil.getInstance().getSelectPictruePathList());
                    this.context.startActivity(intent);
                    if (this.pop != null) {
                        this.pop.dismiss();
                    }
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                    boolean isConnected = ViseBluetooth.getInstance().isConnected();
                    if (isConnected) {
                        MoveTimelapseUtil.getInstance().cancelShoot();
                    }
                    if (this.pop != null) {
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                    }
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setMoveTimelapseRecording(false);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVTimeLapseFreestylePop$12 */
    class RunnableC111812 implements Runnable {
        RunnableC111812() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVTimeLapseFreestylePop.this.startTimeLapseFreestyleVideoOnClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startTimeLapseFreestyleVideoOnClick() {
        if (this.tvHint.getVisibility() != 0) {
            if (this.isConnected) {
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraFvShareSleep() == 1) {
                    EventBusUtil.sendEvent(new Event(153));
                    return;
                }
                if (Util.isPovReverTimeLapse(this.context)) {
                    ViseLog.m1222e("FreeStyle 自由模式离散点.....各流程");
                    this.progressDialog.setMessage(this.context.getString(2131296633));
                    this.progressDialog.show();
                    this.progressDialog.setCancelable(true);
                    this.progressDialog.setCanceledOnTouchOutside(false);
                    double minute = Double.parseDouble(this.duration);
                    MoveTimelapseUtil.getInstance().setCameraProgressLinear(3);
                    MoveTimelapseUtil.getInstance().setCameraProgressLinearTime((int) (minute * 60.0d));
                    MoveTimelapseUtil.getInstance().setSelectShutter(Float.valueOf(this.shutter).floatValue());
                    MoveTimelapseUtil.getInstance().selectModelCommunication(2, 0, (int) (minute * 60.0d));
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

    public View getView() {
        return this.view;
    }
}
