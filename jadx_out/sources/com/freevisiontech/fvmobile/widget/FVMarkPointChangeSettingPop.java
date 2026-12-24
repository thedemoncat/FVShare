package com.freevisiontech.fvmobile.widget;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.utils.ScreenOrientationUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVMarkPointChangeSettingPop {
    private OrientationBroadPopup broad;
    RelativeLayout btnClose;
    TextView btnStandard;
    private FVCameraManager cameraManager;
    private Context context;
    private int height;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private RelativeLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private Context mContext;
    private View parentView;
    private PopupWindow pop;
    private RelativeLayout rl_mark_point_change_smooth;
    private RelativeLayout rl_mark_point_change_speed;
    private SeekBar seekbar_mark_point_change_smooth;
    private SeekBar seekbar_mark_point_change_speed;
    private TextView tv_mark_point_change_smooth_set;
    private TextView tv_mark_point_change_speed_set;
    private View view;
    private int stirPosition = -1;
    private boolean scaleSlide = false;
    private int variValue = 1;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC10736();

    public void init(Context context, View parentView) {
        this.context = context;
        this.parentView = parentView;
        this.mContext = context;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968775, (ViewGroup) null);
        this.btnClose = (RelativeLayout) this.view.findViewById(2131756173);
        this.height = Util.dip2px(context, 256.0f);
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (RelativeLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        int topRange = ((Util.getDeviceSize(context).y - Util.dip2px(context, 256.0f)) / 2) - Util.dip2px(context, 10.0f);
        int iDip2px = (Util.getDeviceSize(context).x - Util.dip2px(context, 256.0f)) / 2;
        LinearLayout.LayoutParams lpsScale = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        lpsScale.setMargins(17, topRange, 0, 0);
        if (this.broad != null) {
            context.unregisterReceiver(this.broad);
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC10681());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC10692());
        this.btnClose.setOnClickListener(new ViewOnClickListenerC10703());
        this.seekbar_mark_point_change_speed = (SeekBar) this.view.findViewById(2131755934);
        this.seekbar_mark_point_change_smooth = (SeekBar) this.view.findViewById(2131755939);
        this.tv_mark_point_change_speed_set = (TextView) this.view.findViewById(2131755935);
        this.tv_mark_point_change_smooth_set = (TextView) this.view.findViewById(2131755940);
        setSeekBarMarkPointSmooth();
        this.rl_mark_point_change_speed = (RelativeLayout) this.view.findViewById(2131755932);
        this.rl_mark_point_change_smooth = (RelativeLayout) this.view.findViewById(2131755936);
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            this.stirPosition = 0;
            if (this.stirPosition == 0) {
                setBackgroundColorSelect(this.stirPosition);
            }
        }
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        CameraUtils.setFrameLayerNumber(45);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMarkPointChangeSettingPop$1 */
    class ViewOnClickListenerC10681 implements View.OnClickListener {
        ViewOnClickListenerC10681() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMarkPointChangeSettingPop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMarkPointChangeSettingPop$2 */
    class ViewOnClickListenerC10692 implements View.OnClickListener {
        ViewOnClickListenerC10692() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMarkPointChangeSettingPop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMarkPointChangeSettingPop$3 */
    class ViewOnClickListenerC10703 implements View.OnClickListener {
        ViewOnClickListenerC10703() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVMarkPointChangeSettingPop.this.pop.dismiss();
        }
    }

    private void setSeekBarMarkPointSmooth() {
        int changeSpeed = ((Integer) SPUtils.get(this.mContext, "camera_mark_point_change_speed", 3)).intValue();
        this.seekbar_mark_point_change_speed.setProgress(changeSpeed);
        this.tv_mark_point_change_speed_set.setText((changeSpeed + 1) + "");
        int changeSmooth = ((Integer) SPUtils.get(this.mContext, "camera_mark_point_change_smooth", 0)).intValue();
        this.seekbar_mark_point_change_smooth.setProgress(changeSmooth);
        this.tv_mark_point_change_smooth_set.setText((changeSmooth + 1) + "");
        this.seekbar_mark_point_change_speed.setOnSeekBarChangeListener(new C10714());
        this.seekbar_mark_point_change_smooth.setOnSeekBarChangeListener(new C10725());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMarkPointChangeSettingPop$4 */
    class C10714 implements SeekBar.OnSeekBarChangeListener {
        C10714() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        @SuppressLint({"LongLogTag"})
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            int progress = seekBar.getProgress();
            FVMarkPointChangeSettingPop.this.tv_mark_point_change_speed_set.setText((progress + 1) + "");
            SPUtils.put(FVMarkPointChangeSettingPop.this.mContext, "camera_mark_point_change_speed", Integer.valueOf(progress));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            FVMarkPointChangeSettingPop.this.tv_mark_point_change_speed_set.setText((progress + 1) + "");
            SPUtils.put(FVMarkPointChangeSettingPop.this.mContext, "camera_mark_point_change_speed", Integer.valueOf(progress));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMarkPointChangeSettingPop$5 */
    class C10725 implements SeekBar.OnSeekBarChangeListener {
        C10725() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        @SuppressLint({"LongLogTag"})
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            int progress = seekBar.getProgress();
            FVMarkPointChangeSettingPop.this.tv_mark_point_change_smooth_set.setText((progress + 1) + "");
            SPUtils.put(FVMarkPointChangeSettingPop.this.mContext, "camera_mark_point_change_smooth", Integer.valueOf(progress));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            FVMarkPointChangeSettingPop.this.tv_mark_point_change_smooth_set.setText((progress + 1) + "");
            SPUtils.put(FVMarkPointChangeSettingPop.this.mContext, "camera_mark_point_change_smooth", Integer.valueOf(progress));
        }
    }

    private void setBackgroundColorSelect(int select) {
        switch (select) {
            case 0:
                this.rl_mark_point_change_speed.setBackgroundColor(this.context.getResources().getColor(2131623962));
                this.rl_mark_point_change_smooth.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.btnClose.setBackground(this.context.getResources().getDrawable(2130837781));
                break;
            case 1:
                this.rl_mark_point_change_speed.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.rl_mark_point_change_smooth.setBackgroundColor(this.context.getResources().getColor(2131623962));
                this.btnClose.setBackground(this.context.getResources().getDrawable(2130837781));
                break;
            case 2:
                this.rl_mark_point_change_speed.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.rl_mark_point_change_smooth.setBackgroundColor(this.context.getResources().getColor(2131624013));
                this.btnClose.setBackgroundColor(this.context.getResources().getColor(2131623962));
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 45 && this.pop != null) {
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVMarkPointChangeSettingPop  210 波轮拨动向下   第一刻度尺,向右滑动   第一刻度尺,向右滑动   向右");
                            setControlSeekBarValue(0, true, 1);
                        } else if (this.stirPosition == 1) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVMarkPointChangeSettingPop  210 波轮拨动向下   第二刻度尺,向右滑动   第二刻度尺,向右滑动   向右");
                            setControlSeekBarValue(1, true, 1);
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
                if (CameraUtils.getFrameLayerNumber() == 45 && this.pop != null) {
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVMarkPointChangeSettingPop  210 波轮拨动向上   第一刻度尺,向左滑动   第一刻度尺,向左滑动   向左");
                            setControlSeekBarValue(0, false, 1);
                        } else if (this.stirPosition == 1) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVMarkPointChangeSettingPop  210 波轮拨动向上   第二刻度尺,向左滑动   第二刻度尺,向左滑动   向左");
                            setControlSeekBarValue(1, false, 1);
                        }
                    } else {
                        this.stirPosition++;
                        if (this.stirPosition > 2) {
                            this.stirPosition = 2;
                        }
                        setBackgroundColorSelect(this.stirPosition);
                    }
                    break;
                }
                break;
            case 107703:
                Log.e("-----------------", "----------  7777  8888  9999   ------- FVMarkPointChangeSettingPop  OK键响应事件   响应事件   响应事件");
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (this.scaleSlide) {
                    this.scaleSlide = false;
                } else {
                    this.scaleSlide = true;
                }
                if (this.scaleSlide) {
                    if (this.stirPosition == 0) {
                        setControlSeekBarColorGrayToYellow(this.rl_mark_point_change_speed);
                        break;
                    } else if (this.stirPosition == 1) {
                        setControlSeekBarColorGrayToYellow(this.rl_mark_point_change_smooth);
                        break;
                    } else if (this.stirPosition == 2 && this.pop != null) {
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                        break;
                    }
                } else {
                    this.seekbar_mark_point_change_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
                    this.seekbar_mark_point_change_speed.setThumb(this.mContext.getResources().getDrawable(2130903313));
                    this.seekbar_mark_point_change_smooth.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
                    this.seekbar_mark_point_change_smooth.setThumb(this.mContext.getResources().getDrawable(2130903313));
                    if (this.stirPosition == 2 && this.pop != null) {
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                        break;
                    }
                }
                break;
            case 107704:
                Log.e("-----------------", "----------  7777  8888  9999   ------- FVMarkPointChangeSettingPop  210 云台操作返回键   云台操作返回键 ");
                if (CameraUtils.getFrameLayerNumber() == 45 && this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
            case 107705:
                Log.e("-----------------", "----------  7777  8888  9999   ------- FVMarkPointChangeSettingPop  210 云台, 弹框消失键   云台, 弹框消失键 ");
                if (CameraUtils.getFrameLayerNumber() == 45 && this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
            case 107766:
                if (CameraUtils.getFrameLayerNumber() == 45 && this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
        }
    }

    private void setControlSeekBarValue(int num, boolean boo, int vaValue) {
        int progress;
        int progress2;
        this.variValue = vaValue;
        switch (num) {
            case 0:
                int progress3 = this.seekbar_mark_point_change_speed.getProgress();
                if (!boo) {
                    progress2 = progress3 - this.variValue;
                    if (progress2 < 0) {
                        progress2 = 0;
                    }
                } else {
                    progress2 = progress3 + this.variValue;
                    if (progress2 > 6) {
                        progress2 = 6;
                    }
                }
                this.tv_mark_point_change_speed_set.setText((progress2 + 1) + "");
                this.seekbar_mark_point_change_speed.setProgress(progress2);
                break;
            case 1:
                int progress4 = this.seekbar_mark_point_change_smooth.getProgress();
                if (!boo) {
                    progress = progress4 - this.variValue;
                    if (progress < 0) {
                        progress = 0;
                    }
                } else {
                    progress = progress4 + this.variValue;
                    if (progress > 4) {
                        progress = 4;
                    }
                }
                this.tv_mark_point_change_smooth_set.setText((progress + 1) + "");
                this.seekbar_mark_point_change_smooth.setProgress(progress);
                break;
        }
    }

    public void setControlSeekBarColorGrayToYellow(View view) {
        switch (view.getId()) {
            case 2131755932:
                this.seekbar_mark_point_change_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
                this.seekbar_mark_point_change_speed.setThumb(this.mContext.getResources().getDrawable(2130903312));
                this.seekbar_mark_point_change_smooth.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
                this.seekbar_mark_point_change_smooth.setThumb(this.mContext.getResources().getDrawable(2130903313));
                break;
            case 2131755936:
                this.seekbar_mark_point_change_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
                this.seekbar_mark_point_change_speed.setThumb(this.mContext.getResources().getDrawable(2130903313));
                this.seekbar_mark_point_change_smooth.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
                this.seekbar_mark_point_change_smooth.setThumb(this.mContext.getResources().getDrawable(2130903312));
                break;
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVMarkPointChangeSettingPop x0, ViewOnClickListenerC10681 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVMarkPointChangeSettingPop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVMarkPointChangeSettingPop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVMarkPointChangeSettingPop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVMarkPointChangeSettingPop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMarkPointChangeSettingPop$6 */
    class HandlerC10736 extends Handler {
        HandlerC10736() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    FVMarkPointChangeSettingPop.this.layout_camera_shortcut_pop_out_linear.setRotation(0.0f);
                    break;
                case 11:
                    FVMarkPointChangeSettingPop.this.layout_camera_shortcut_pop_out_linear.setRotation(-90.0f);
                    break;
                case 12:
                    FVMarkPointChangeSettingPop.this.layout_camera_shortcut_pop_out_linear.setRotation(180.0f);
                    break;
                case 13:
                    FVMarkPointChangeSettingPop.this.layout_camera_shortcut_pop_out_linear.setRotation(90.0f);
                    break;
            }
        }
    }

    private void setHorUiZero180() {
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

    private void setHorUiZero() {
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

    private void setHorUiNinety() {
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
        this.layout_camera_shortcut_pop_out_linear.setRotation(-90.0f);
    }

    private void setHorUiNinety270() {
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
        this.layout_camera_shortcut_pop_out_linear.setRotation(90.0f);
    }

    public void setPop(PopupWindow pop, FVMarkPointChangeSettingPop markPointChangeSettingPop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C10747(markPointChangeSettingPop));
        }
        CameraUtils.setFrameLayerNumber(45);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMarkPointChangeSettingPop$7 */
    class C10747 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVMarkPointChangeSettingPop val$markPointChangeSettingPop;

        C10747(FVMarkPointChangeSettingPop fVMarkPointChangeSettingPop) {
            this.val$markPointChangeSettingPop = fVMarkPointChangeSettingPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVMarkPointChangeSettingPop.this.context.unregisterReceiver(FVMarkPointChangeSettingPop.this.broad);
            EventBus.getDefault().unregister(this.val$markPointChangeSettingPop);
            SPUtils.put(FVMarkPointChangeSettingPop.this.context, "pop_show_outside_click_interceptor", false);
            CameraUtils.setFrameLayerNumber(0);
        }
    }

    public View getView() {
        return this.view;
    }
}
