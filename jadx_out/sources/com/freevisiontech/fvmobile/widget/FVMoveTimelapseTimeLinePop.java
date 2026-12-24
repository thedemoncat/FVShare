package com.freevisiontech.fvmobile.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Constants;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.utils.ScreenOrientationUtil;
import com.vise.log.ViseLog;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVMoveTimelapseTimeLinePop implements View.OnClickListener {
    private BaseRVAdapter adapter;
    private OrientationBroadPopup broad;
    ImageView btnClose;
    TextView btnNext;
    private TextView btnTitleText;
    private FVCameraManager cameraManager;
    private Context context;
    private String duration;
    private int height;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private ArrayList<String> list;
    private View parentView;
    private PopupWindow pop;
    RecyclerView recyclerView;
    private String shutter;
    private ArrayList<String> timeList;
    private View view;
    private boolean isConnected = false;
    private boolean isStartShootCome = false;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC10883();

    public void init(Context context, View parentView) {
        this.context = context;
        this.parentView = parentView;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968782, (ViewGroup) null);
        this.btnClose = (ImageView) this.view.findViewById(2131756070);
        this.btnNext = (TextView) this.view.findViewById(2131755268);
        this.btnNext.setText(2131296631);
        this.recyclerView = (RecyclerView) this.view.findViewById(2131756179);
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC10861());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC10872());
        CameraUtils.setMoveTimelapseIng(false);
        CameraUtils.setMoveTimelapseRecording(true);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            this.btnNext.setBackground(context.getResources().getDrawable(2130837783));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseTimeLinePop$1 */
    class ViewOnClickListenerC10861 implements View.OnClickListener {
        ViewOnClickListenerC10861() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMoveTimelapseTimeLinePop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseTimeLinePop$2 */
    class ViewOnClickListenerC10872 implements View.OnClickListener {
        ViewOnClickListenerC10872() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMoveTimelapseTimeLinePop.this.pop != null) {
            }
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVMoveTimelapseTimeLinePop x0, ViewOnClickListenerC10861 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVMoveTimelapseTimeLinePop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVMoveTimelapseTimeLinePop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVMoveTimelapseTimeLinePop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVMoveTimelapseTimeLinePop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseTimeLinePop$3 */
    class HandlerC10883 extends Handler {
        HandlerC10883() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    FVMoveTimelapseTimeLinePop.this.setHorUiZero();
                    break;
                case 11:
                    FVMoveTimelapseTimeLinePop.this.setHorUiNinety();
                    break;
                case 12:
                    FVMoveTimelapseTimeLinePop.this.setHorUiZero180();
                    break;
                case 13:
                    FVMoveTimelapseTimeLinePop.this.setHorUiNinety270();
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106980:
                if (this.pop != null) {
                    if (this.isConnected) {
                        MoveTimelapseUtil.getInstance().cancelShoot();
                    }
                    Util.sendIntEventMessge(10008);
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setMoveTimelapseRecording(false);
                    this.pop.dismiss();
                }
                break;
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 5 && this.pop != null) {
                    this.btnNext.setBackground(this.context.getResources().getDrawable(2130837783));
                    break;
                }
                break;
            case 107702:
                if (CameraUtils.getFrameLayerNumber() == 5 && this.pop != null) {
                    this.btnNext.setBackground(this.context.getResources().getDrawable(2130837783));
                    break;
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (CameraUtils.getFrameLayerNumber() == 5 && this.pop != null) {
                    startButtonOnClick();
                    break;
                }
                break;
            case 107704:
                if (CameraUtils.getFrameLayerNumber() == 5) {
                    if (this.isConnected) {
                        MoveTimelapseUtil.getInstance().cancelShoot();
                    }
                    if (this.pop != null) {
                        this.pop.dismiss();
                    }
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setMoveTimelapseRecording(false);
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 5) {
                    if (this.isConnected) {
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

    private void initListener() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.btnClose.setOnClickListener(this);
        this.btnNext.setOnClickListener(this);
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        MoveTimelapseUtil.getInstance().init(new C10894());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseTimeLinePop$4 */
    class C10894 implements MoveTimelapseUtil.MoveTimelapseListener {
        C10894() {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzDisconnected() {
            FVMoveTimelapseTimeLinePop.this.isConnected = false;
            FVMoveTimelapseTimeLinePop.this.stopShootAndListener();
            if (FVMoveTimelapseTimeLinePop.this.pop != null) {
                FVMoveTimelapseTimeLinePop.this.pop.dismiss();
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isAddOrRemorePictrueOk(int pictrueCount, int addOrRemove, boolean outOfRange) {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isEveryStepTimeout(int failType, int addOrRemoveOrError) {
            if (failType == 1) {
                Toast.makeText(FVMoveTimelapseTimeLinePop.this.context, FVMoveTimelapseTimeLinePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVMoveTimelapseTimeLinePop.this.pop != null) {
                    FVMoveTimelapseTimeLinePop.this.pop.dismiss();
                    return;
                }
                return;
            }
            if (failType == 2) {
                Toast.makeText(FVMoveTimelapseTimeLinePop.this.context, FVMoveTimelapseTimeLinePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVMoveTimelapseTimeLinePop.this.pop != null) {
                    FVMoveTimelapseTimeLinePop.this.pop.dismiss();
                    return;
                }
                return;
            }
            if (failType == 3) {
                Toast.makeText(FVMoveTimelapseTimeLinePop.this.context, FVMoveTimelapseTimeLinePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVMoveTimelapseTimeLinePop.this.pop != null) {
                    MoveTimelapseUtil.getInstance().detroy();
                    FVMoveTimelapseTimeLinePop.this.pop.dismiss();
                    return;
                }
                return;
            }
            if (failType == 4) {
                Toast.makeText(FVMoveTimelapseTimeLinePop.this.context, FVMoveTimelapseTimeLinePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVMoveTimelapseTimeLinePop.this.pop != null) {
                    FVMoveTimelapseTimeLinePop.this.pop.dismiss();
                }
                ViseLog.m1222e("手动开启录像超时");
                return;
            }
            if (failType == 5) {
                Toast.makeText(FVMoveTimelapseTimeLinePop.this.context, FVMoveTimelapseTimeLinePop.this.context.getResources().getString(2131296330), 1).show();
                if (FVMoveTimelapseTimeLinePop.this.pop != null) {
                    FVMoveTimelapseTimeLinePop.this.pop.dismiss();
                }
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzSendDataComeon(int point, int pointTime) {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzStartShootComeon() {
            ViseLog.m1222e("云台发起开始录像");
            FVMoveTimelapseTimeLinePop.this.isStartShootCome = true;
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzAckShootingComeon() {
            ViseLog.m1222e("云台应答手动开始录像");
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzShootEnd(int type) {
            ViseLog.m1222e("录像通讯异常,退出");
            MoveTimelapseUtil.getInstance().detroy();
            if (type == 1) {
                FVMoveTimelapseTimeLinePop.this.stopShootAndListener();
            } else if (type == 2) {
                FVMoveTimelapseTimeLinePop.this.stopShootAndListener();
            } else if (type == 3) {
                FVMoveTimelapseTimeLinePop.this.stopShootAndListener();
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzCancelShootSuccess(boolean exit) {
            ViseLog.m1222e("FVMoveTimelapseTimeLinePop 退出延时摄影");
            if (FVMoveTimelapseTimeLinePop.this.pop != null) {
                FVMoveTimelapseTimeLinePop.this.pop.dismiss();
            }
        }
    }

    private void initAdapter() {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.context, 1, false));
        this.adapter = new C10905(this.context, this.list);
        this.recyclerView.setAdapter(this.adapter);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseTimeLinePop$5 */
    class C10905 extends BaseRVAdapter<String> {
        C10905(Context context, List list) {
            super(context, list);
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968781;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            TextView tvTime = (TextView) holder.getView(2131756186);
            ImageView icon = (ImageView) holder.getView(2131755147);
            View viewShadow = holder.getView(2131756184);
            LinearLayout llTimeLine = (LinearLayout) holder.getView(2131756185);
            int llTimeLineMeasuredHeight = llTimeLine.getMeasuredHeight();
            if (position == 0) {
                if (llTimeLineMeasuredHeight > 0) {
                    ViewGroup.LayoutParams lp = viewShadow.getLayoutParams();
                    lp.width = Util.dip2px(FVMoveTimelapseTimeLinePop.this.context, 1.0f);
                    lp.height = llTimeLineMeasuredHeight / 2;
                    viewShadow.setLayoutParams(lp);
                    viewShadow.setVisibility(0);
                } else {
                    viewShadow.setVisibility(0);
                }
            } else {
                viewShadow.setVisibility(8);
            }
            String time = (String) FVMoveTimelapseTimeLinePop.this.timeList.get(position);
            String path = (String) FVMoveTimelapseTimeLinePop.this.list.get(position);
            if (!Util.isEmpty(time)) {
                time = Util.secToTime(Integer.valueOf(time).intValue());
            }
            tvTime.setText(time);
            Glide.with(FVMoveTimelapseTimeLinePop.this.context).load(path).into(icon);
        }
    }

    public void setPop(PopupWindow pop, FVMoveTimelapseTimeLinePop timeLinePop) {
        this.pop = pop;
        CameraUtils.setFrameLayerNumber(5);
        if (pop != null) {
            pop.setOnDismissListener(new C10916(timeLinePop));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapseTimeLinePop$6 */
    class C10916 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVMoveTimelapseTimeLinePop val$timeLinePop;

        C10916(FVMoveTimelapseTimeLinePop fVMoveTimelapseTimeLinePop) {
            this.val$timeLinePop = fVMoveTimelapseTimeLinePop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ViseLog.m1222e("标准模式销毁");
            if (FVMoveTimelapseTimeLinePop.this.cameraManager == null || !FVMoveTimelapseTimeLinePop.this.cameraManager.isMediaRecording()) {
            }
            if (FVMoveTimelapseTimeLinePop.this.broad != null) {
                FVMoveTimelapseTimeLinePop.this.context.unregisterReceiver(FVMoveTimelapseTimeLinePop.this.broad);
            }
            Util.sendIntEventMessge(100010);
            SPUtils.put(FVMoveTimelapseTimeLinePop.this.context, "pop_show_outside_click_interceptor", false);
            EventBus.getDefault().unregister(this.val$timeLinePop);
        }
    }

    public View getView() {
        return this.view;
    }

    public void setData(List<String> listPath, List<String> listTime) {
        if (listPath != null && listPath.size() > 0) {
            this.list = new ArrayList<>();
            this.list.addAll(listPath);
        }
        if (listTime != null && listTime.size() > 0) {
            this.timeList = new ArrayList<>();
            this.timeList.addAll(listTime);
            this.timeList.add(0, "0");
        }
        if (this.list != null && this.list.size() > 0 && this.timeList != null && this.timeList.size() > 0) {
            initAdapter();
        }
    }

    public void setShutterAndDuration(String shutter, String duration) {
        this.shutter = shutter;
        this.duration = duration;
    }

    private void startTimeLapseMeida(String interval) {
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
                } else {
                    this.cameraManager.startTimeLapseMediaRecordEx(path, 1000, orientation, fInterval);
                }
            } else {
                int move_lapse_high_or_low2 = ((Integer) SPUtils.get(this.context, "set_camera_move_lapse_high_or_low_camera2", 107050)).intValue();
                if (move_lapse_high_or_low2 == 107050) {
                    this.cameraManager.startTimeLapseMediaRecordEx(path, 1001, orientation, fInterval);
                } else {
                    this.cameraManager.startTimeLapseMediaRecordEx(path, 1000, orientation, fInterval);
                }
            }
        } else {
            this.cameraManager.startMediaRecordEx(path, qulity, orientation);
        }
        SPUtils.put(this.context, "current_video_path", path);
    }

    private void timeDelayCloseLapseMedia(String duration) {
        int time = (int) (Double.parseDouble(duration) * 1000.0d * 60.0d);
        Log.e("--------------", "-------  time  time  time  time  -------  " + time);
        Util.sendIntEventMessge(106950, String.valueOf(time));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopShootAndListener() {
        timeDelayCloseLapseMedia("0");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755268:
                if (this.isConnected) {
                    if (this.isStartShootCome) {
                        MoveTimelapseUtil.getInstance();
                        if (MoveTimelapseUtil.getCameraFvShareSleep() == 1) {
                            EventBusUtil.sendEvent(new Event(153));
                        } else if (Util.isPovReverTimeLapse(this.context)) {
                            Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING = true;
                            MoveTimelapseUtil.getInstance().startShoot();
                            startTimeLapseMeida(this.shutter);
                            timeDelayCloseLapseMedia(this.duration);
                            if (this.pop != null) {
                                this.pop.dismiss();
                            }
                        }
                    } else {
                        Toast.makeText(this.context, this.context.getResources().getString(2131296811), 1).show();
                    }
                } else {
                    Toast.makeText(this.context, this.context.getResources().getString(2131296491), 1).show();
                }
                break;
            case 2131756070:
                if (this.isConnected) {
                    MoveTimelapseUtil.getInstance().cancelShoot();
                }
                if (this.pop != null) {
                    this.pop.dismiss();
                }
                CameraUtils.setMoveTimelapseIng(false);
                CameraUtils.setMoveTimelapseRecording(false);
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    CameraUtils.setFrameLayerNumber(0);
                }
                break;
        }
    }

    private void startButtonOnClick() {
        if (this.isConnected) {
            if (this.isStartShootCome) {
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraFvShareSleep() == 1) {
                    EventBusUtil.sendEvent(new Event(153));
                    return;
                }
                if (Util.isPovReverTimeLapse(this.context)) {
                    Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING = true;
                    MoveTimelapseUtil.getInstance().startShoot();
                    startTimeLapseMeida(this.shutter);
                    timeDelayCloseLapseMedia(this.duration);
                    if (this.pop != null) {
                        this.pop.dismiss();
                        return;
                    }
                    return;
                }
                return;
            }
            Toast.makeText(this.context, this.context.getResources().getString(2131296811), 1).show();
            return;
        }
        Toast.makeText(this.context, this.context.getResources().getString(2131296491), 1).show();
    }
}
