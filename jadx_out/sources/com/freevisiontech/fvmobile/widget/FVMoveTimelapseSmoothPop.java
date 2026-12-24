package com.freevisiontech.fvmobile.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.utils.ScreenOrientationUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVMoveTimelapseSmoothPop implements View.OnClickListener {
    private static PopupWindow pop1;
    private static PopupWindow pop2;
    private OrientationBroadPopup broad;
    ImageView btnClose;
    TextView btnNext;
    private TextView btnTitleText;
    private Context context;
    private int height;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private View parentView;
    private PopupWindow pop;
    private RelativeLayout rl_move_time_lapse_smooth_seekbar_bg;
    SeekBar seekBar;
    private View view;
    private boolean isBacked = false;
    private int stirPosition = -1;
    private boolean scaleSlide = false;
    private int seekBarNum = 0;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC10833();

    public void init(Context context, View parentView, boolean isBacked) {
        this.context = context;
        this.parentView = parentView;
        this.isBacked = isBacked;
        this.view = LayoutInflater.from(context).inflate(2130968780, (ViewGroup) null);
        this.btnClose = (ImageView) this.view.findViewById(2131756070);
        this.btnNext = (TextView) this.view.findViewById(2131755268);
        this.seekBar = (SeekBar) this.view.findViewById(2131756065);
        this.btnTitleText = (TextView) this.view.findViewById(2131756102);
        if (MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
            this.btnTitleText.setText(2131296567);
        } else {
            this.btnTitleText.setText(2131296571);
        }
        this.height = Util.getDeviceSize(context).y - Util.dip2px(context, 30.0f);
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (LinearLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        this.rl_move_time_lapse_smooth_seekbar_bg = (RelativeLayout) this.view.findViewById(2131756183);
        initListener();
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC10811());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC10822());
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            this.stirPosition = 0;
            if (this.stirPosition == 0) {
                setBackgroundColorSelect(this.stirPosition);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseSmoothPop$1 */
    class ViewOnClickListenerC10811 implements View.OnClickListener {
        ViewOnClickListenerC10811() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMoveTimelapseSmoothPop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseSmoothPop$2 */
    class ViewOnClickListenerC10822 implements View.OnClickListener {
        ViewOnClickListenerC10822() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMoveTimelapseSmoothPop.this.pop != null) {
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 3 && this.pop != null) {
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            this.seekBarNum++;
                            if (this.seekBarNum > 5) {
                                this.seekBarNum = 5;
                            }
                            this.seekBar.setProgress(this.seekBarNum);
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
                if (CameraUtils.getFrameLayerNumber() == 3 && this.pop != null) {
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            this.seekBarNum--;
                            if (this.seekBarNum < 0) {
                                this.seekBarNum = 0;
                            }
                            this.seekBar.setProgress(this.seekBarNum);
                        }
                    } else {
                        this.stirPosition++;
                        if (this.stirPosition > 1) {
                            this.stirPosition = 1;
                        }
                        setBackgroundColorSelect(this.stirPosition);
                    }
                    break;
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (CameraUtils.getFrameLayerNumber() == 3 && this.pop != null) {
                    if (this.scaleSlide) {
                        this.scaleSlide = false;
                    } else {
                        this.scaleSlide = true;
                    }
                    if (this.stirPosition == 0) {
                        if (this.scaleSlide) {
                            this.seekBar.setProgressDrawable(this.context.getResources().getDrawable(2130837755));
                            this.seekBar.setThumb(this.context.getResources().getDrawable(2130903312));
                        } else {
                            this.seekBar.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                            this.seekBar.setThumb(this.context.getResources().getDrawable(2130903313));
                        }
                    }
                    if (this.stirPosition == 1) {
                        this.scaleSlide = false;
                        showTimeLapsePop();
                    }
                    break;
                }
                break;
            case 107704:
                if (CameraUtils.getFrameLayerNumber() == 3) {
                    showMoveTimeLapsePop();
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 3) {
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
        }
    }

    private void setBackgroundColorSelect(int select) {
        switch (select) {
            case 0:
                this.rl_move_time_lapse_smooth_seekbar_bg.setBackgroundColor(this.context.getResources().getColor(2131623962));
                this.btnNext.setBackground(this.context.getResources().getDrawable(2130837765));
                break;
            case 1:
                this.rl_move_time_lapse_smooth_seekbar_bg.setBackgroundColor(this.context.getResources().getColor(2131624115));
                this.btnNext.setBackground(this.context.getResources().getDrawable(2130837783));
                break;
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVMoveTimelapseSmoothPop x0, ViewOnClickListenerC10811 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVMoveTimelapseSmoothPop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVMoveTimelapseSmoothPop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVMoveTimelapseSmoothPop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVMoveTimelapseSmoothPop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseSmoothPop$3 */
    class HandlerC10833 extends Handler {
        HandlerC10833() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVMoveTimelapseSmoothPop.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVMoveTimelapseSmoothPop.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVMoveTimelapseSmoothPop.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVMoveTimelapseSmoothPop.this.setHorUiNinety270();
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
        this.btnClose.setOnClickListener(this);
        this.btnNext.setOnClickListener(this);
        if (this.isBacked) {
            int selectSmoothness = MoveTimelapseUtil.getInstance().getSelectSmoothness();
            this.seekBar.setProgress(selectSmoothness);
        }
        this.seekBar.setOnSeekBarChangeListener(new C10844());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseSmoothPop$4 */
    class C10844 implements SeekBar.OnSeekBarChangeListener {
        C10844() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            MoveTimelapseUtil.getInstance().setSelectSmoothness(progress);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public void setPop(PopupWindow pop, FVMoveTimelapseSmoothPop fvMoveTimelapseSmoothPop) {
        this.pop = pop;
        CameraUtils.setFrameLayerNumber(3);
        if (pop != null) {
            pop.setOnDismissListener(new C10855(fvMoveTimelapseSmoothPop));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseSmoothPop$5 */
    class C10855 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVMoveTimelapseSmoothPop val$fvMoveTimelapseSmoothPop;

        C10855(FVMoveTimelapseSmoothPop fVMoveTimelapseSmoothPop) {
            this.val$fvMoveTimelapseSmoothPop = fVMoveTimelapseSmoothPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (FVMoveTimelapseSmoothPop.this.broad != null) {
                FVMoveTimelapseSmoothPop.this.context.unregisterReceiver(FVMoveTimelapseSmoothPop.this.broad);
            }
            Util.sendIntEventMessge(100010);
            SPUtils.put(FVMoveTimelapseSmoothPop.this.context, "pop_show_outside_click_interceptor", false);
            EventBus.getDefault().unregister(this.val$fvMoveTimelapseSmoothPop);
        }
    }

    public static void setPopDismiss(PopupWindow pop) {
        if (pop != null) {
            pop.dismiss();
        }
        if (pop1 != null) {
            pop1.dismiss();
        }
        if (pop2 != null) {
            pop2.dismiss();
        }
    }

    public View getView() {
        return this.view;
    }

    private void showTimeLapsePop() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVTimeLapseStandardPop timeLapsePop = new FVTimeLapseStandardPop();
        timeLapsePop.init(this.context, this.parentView, false);
        pop1 = new PopupWindow(timeLapsePop.getView(), height, height);
        pop1.setBackgroundDrawable(new ColorDrawable(0));
        pop1.setAnimationStyle(2131427749);
        pop1.setOutsideTouchable(false);
        timeLapsePop.setPop(pop1, timeLapsePop);
        int right = this.parentView.getRight() + Util.dip2px(this.context, 2.0f);
        pop1.showAtLocation(this.parentView.findViewById(2131755216), 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    private void showMoveTimeLapsePop() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVMoveTimelapsePop moveTimeLapsePop = new FVMoveTimelapsePop();
        moveTimeLapsePop.init(this.context, this.parentView, true);
        pop2 = new PopupWindow(moveTimeLapsePop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427749);
        pop2.setOutsideTouchable(false);
        moveTimeLapsePop.setPop(pop2, moveTimeLapsePop);
        int right = this.parentView.getRight() + Util.dip2px(this.context, 2.0f);
        pop2.showAtLocation(this.parentView.findViewById(2131755216), 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755268:
                showTimeLapsePop();
                break;
            case 2131756070:
                showMoveTimeLapsePop();
                break;
        }
    }
}
