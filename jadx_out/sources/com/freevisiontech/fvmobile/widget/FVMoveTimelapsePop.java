package com.freevisiontech.fvmobile.widget;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Message;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVKcfFreestyleActivity;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.utils.ScreenOrientationUtil;
import com.vise.log.ViseLog;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVMoveTimelapsePop implements View.OnClickListener {
    private BaseRVAdapter adapter;
    private OrientationBroadPopup broad;
    ImageView btnClose;
    TextView btnFreestyle;
    TextView btnStandard;
    private TextView btnTitleText;
    private FVCameraManager cameraManager;
    private Context context;
    private int height;
    private LinearLayoutManager layoutManager;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private ArrayList<String> list;
    private View parentView;
    private PopupWindow pop;
    private PopupWindow pop2;
    private RecyclerView recyclerView;
    private View view;
    private boolean isConnected = false;
    private boolean isBacked = false;
    private boolean isOutOfRange = false;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC10773();
    private int stirPosition = -1;

    public void init(Context context, View parentView, boolean isBacked) {
        this.context = context;
        this.parentView = parentView;
        this.isBacked = isBacked;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968778, (ViewGroup) null);
        this.recyclerView = (RecyclerView) this.view.findViewById(2131756179);
        this.btnClose = (ImageView) this.view.findViewById(2131756070);
        this.btnStandard = (TextView) this.view.findViewById(2131756106);
        this.btnFreestyle = (TextView) this.view.findViewById(2131756180);
        this.btnTitleText = (TextView) this.view.findViewById(2131756102);
        if (MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
            this.btnTitleText.setText(2131296567);
        } else {
            this.btnTitleText.setText(2131296571);
        }
        this.height = Util.getDeviceSize(context).y - Util.dip2px(context, 30.0f);
        String systemModel = Util.getSystemModel();
        if ("SM-G9250".equals(systemModel)) {
            this.height = Util.getDeviceSize(context).y - Util.dip2px(context, 40.0f);
        }
        if (CameraUtils.getCurrentPageIndex() == 1) {
            CameraUtils.setBlueConnectBoolean300(true);
        } else {
            CameraUtils.setBlueConnectBoolean300(false);
        }
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (LinearLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        initAdapter();
        initListener();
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC10751());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC10762());
        CameraUtils.setMoveTimelapseIng(true);
        MoveTimelapseUtil.getInstance();
        MoveTimelapseUtil.setTakenPictrueCommun(true);
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        if (CameraUtils.getCurrentPageIndex() == 2 && this.isConnected) {
            this.stirPosition = 0;
            this.adapter.notifyDataSetChanged();
            this.btnFreestyle.setBackground(context.getResources().getDrawable(2130837765));
            this.btnStandard.setBackground(context.getResources().getDrawable(2130837765));
            this.recyclerView.scrollToPosition(this.stirPosition);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapsePop$1 */
    class ViewOnClickListenerC10751 implements View.OnClickListener {
        ViewOnClickListenerC10751() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMoveTimelapsePop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapsePop$2 */
    class ViewOnClickListenerC10762 implements View.OnClickListener {
        ViewOnClickListenerC10762() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVMoveTimelapsePop.this.pop != null) {
            }
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVMoveTimelapsePop x0, ViewOnClickListenerC10751 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVMoveTimelapsePop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVMoveTimelapsePop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVMoveTimelapsePop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVMoveTimelapsePop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapsePop$3 */
    class HandlerC10773 extends Handler {
        HandlerC10773() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    FVMoveTimelapsePop.this.setHorUiZero();
                    break;
                case 11:
                    FVMoveTimelapsePop.this.setHorUiNinety();
                    break;
                case 12:
                    FVMoveTimelapsePop.this.setHorUiZero180();
                    break;
                case 13:
                    FVMoveTimelapsePop.this.setHorUiNinety270();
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
        String systemModel = Util.getSystemModel();
        if ("SM-G9250".equals(systemModel)) {
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
            lps.topMargin = Util.dip2px(this.context, 0.0f);
            this.layout_camera_shortcut_pop_out_linear.setLayoutParams(lps);
        }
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
        String systemModel = Util.getSystemModel();
        if ("SM-G9250".equals(systemModel)) {
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
            lps.topMargin = Util.dip2px(this.context, 0.0f);
            this.layout_camera_shortcut_pop_out_linear.setLayoutParams(lps);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety() {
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
        String systemModel = Util.getSystemModel();
        if ("SM-G9250".equals(systemModel)) {
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
            lps.topMargin = Util.dip2px(this.context, 0.0f);
            this.layout_camera_shortcut_pop_out_linear.setLayoutParams(lps);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety270() {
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
        String systemModel = Util.getSystemModel();
        if ("SM-G9250".equals(systemModel)) {
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
            lps.topMargin = Util.dip2px(this.context, 0.0f);
            this.layout_camera_shortcut_pop_out_linear.setLayoutParams(lps);
        }
    }

    private void initListener() {
        this.btnClose.setOnClickListener(this);
        this.btnStandard.setOnClickListener(this);
        this.btnFreestyle.setOnClickListener(this);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        MoveTimelapseUtil.getInstance().init(new C10784());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapsePop$4 */
    class C10784 implements MoveTimelapseUtil.MoveTimelapseListener {
        C10784() {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzDisconnected() {
            FVMoveTimelapsePop.this.isConnected = false;
            MoveTimelapseUtil.getInstance().detroy();
            if (FVMoveTimelapsePop.this.pop != null) {
                FVMoveTimelapsePop.this.pop.dismiss();
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isAddOrRemorePictrueOk(int pictrueCount, int addOrRemove, boolean outOfRange) {
            FVMoveTimelapsePop.this.isOutOfRange = outOfRange;
            if (FVMoveTimelapsePop.this.isOutOfRange) {
                FVMoveTimelapsePop.this.btnFreestyle.setEnabled(false);
            } else {
                FVMoveTimelapsePop.this.btnFreestyle.setEnabled(true);
            }
            if (addOrRemove == 0) {
                ViseLog.m1222e("FVMoveTimelapsePop 进行拍照");
                SPUtils.put(FVMoveTimelapsePop.this.context, "move_time_lapse_photo_mode", true);
                Util.sendIntEventMessge(10500);
            } else if (addOrRemove == 1) {
                ViseLog.m1222e("FVMoveTimelapsePop 删除位置成功" + System.currentTimeMillis());
                FVMoveTimelapsePop.this.list.remove(pictrueCount - 1);
                if (!FVMoveTimelapsePop.this.list.contains("click")) {
                    FVMoveTimelapsePop.this.list.add("click");
                }
                FVMoveTimelapsePop.this.adapter.notifyDataSetChanged();
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isEveryStepTimeout(int failType, int addOrRemoveOrError) {
            ViseLog.m1222e("FVMoveTimelapsePop 选择图片超时");
            if (failType == 0) {
                if (addOrRemoveOrError == 0) {
                    Toast.makeText(FVMoveTimelapsePop.this.context, FVMoveTimelapsePop.this.context.getResources().getString(2131296330), 1).show();
                } else if (addOrRemoveOrError == 1) {
                    Toast.makeText(FVMoveTimelapsePop.this.context, FVMoveTimelapsePop.this.context.getResources().getString(2131296330), 1).show();
                } else if (addOrRemoveOrError == 2) {
                    Toast.makeText(FVMoveTimelapsePop.this.context, FVMoveTimelapsePop.this.context.getResources().getString(2131296680), 1).show();
                }
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzSendDataComeon(int point, int pointTime) {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzStartShootComeon() {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzAckShootingComeon() {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzShootEnd(int type) {
        }

        @Override // com.freevisiontech.fvmobile.utils.MoveTimelapseUtil.MoveTimelapseListener
        public void isPtzCancelShootSuccess(boolean exit) {
            ViseLog.m1222e("FVMoveTimelapsePop 退出延时摄影");
            MoveTimelapseUtil.getInstance().detroy();
            if (FVMoveTimelapsePop.this.pop != null) {
                FVMoveTimelapsePop.this.pop.dismiss();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106303:
                String path = (String) fvModeSelectEvent.getMessage();
                if (!Util.isEmpty(path) && this.list != null) {
                    this.list.add(this.list.size() - 1, path);
                    if (this.list.size() >= 11) {
                        this.list.remove(this.list.get(this.list.size() - 1));
                    }
                    this.adapter.notifyDataSetChanged();
                    this.recyclerView.scrollToPosition(this.list.size() - 1);
                    SPUtils.put(this.context, "move_time_lapse_photo_mode", false);
                    break;
                }
                break;
            case 106306:
                this.btnFreestyle.setBackgroundResource(2130837765);
                this.btnFreestyle.setEnabled(true);
                break;
            case 106307:
                this.btnFreestyle.setBackgroundResource(2130837768);
                this.btnFreestyle.setEnabled(false);
                break;
            case 106980:
                Log.e("--------------", "-------- 退出移动摄影, 返回上一级弹框 -----");
                if (this.pop != null) {
                    if (this.isConnected) {
                        MoveTimelapseUtil.getInstance().cancelShoot();
                    }
                    Util.sendIntEventMessge(10008);
                    CameraUtils.setMoveTimelapseIng(false);
                    this.pop.dismiss();
                }
                if (this.pop2 != null) {
                    FVMoveTimelapseSmoothPop.setPopDismiss(this.pop2);
                }
                break;
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
                    this.stirPosition--;
                    if (this.stirPosition < 0) {
                        this.stirPosition = 0;
                    }
                    Log.e("------------------", "-----------  5555   8888   2222   3333  --------- 向上   stirPosition:" + this.stirPosition);
                    if (this.stirPosition == this.list.size()) {
                        this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837783));
                        this.adapter.notifyDataSetChanged();
                        this.btnFreestyle.setBackground(this.context.getResources().getDrawable(2130837765));
                    } else if (this.stirPosition == this.list.size() + 1) {
                        this.btnFreestyle.setBackground(this.context.getResources().getDrawable(2130837783));
                        this.adapter.notifyDataSetChanged();
                        this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837765));
                    } else if (this.stirPosition == this.list.size() - 1) {
                        this.adapter.notifyDataSetChanged();
                        this.btnFreestyle.setBackground(this.context.getResources().getDrawable(2130837765));
                        this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837765));
                        this.recyclerView.scrollToPosition(this.stirPosition);
                    } else {
                        this.adapter.notifyDataSetChanged();
                        this.btnFreestyle.setBackground(this.context.getResources().getDrawable(2130837765));
                        this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837765));
                        this.recyclerView.scrollToPosition(this.stirPosition);
                    }
                    break;
                }
                break;
            case 107702:
                if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
                    this.stirPosition++;
                    if (this.stirPosition > this.list.size() + 1) {
                        this.stirPosition = this.list.size() + 1;
                    }
                    Log.e("------------------", "-----------  5555   8888   2222   3333  --------- 向下   stirPosition:" + this.stirPosition);
                    if (this.stirPosition == this.list.size()) {
                        this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837783));
                        this.adapter.notifyDataSetChanged();
                        this.btnFreestyle.setBackground(this.context.getResources().getDrawable(2130837765));
                    } else if (this.stirPosition == this.list.size() + 1) {
                        this.btnFreestyle.setBackground(this.context.getResources().getDrawable(2130837783));
                        this.adapter.notifyDataSetChanged();
                        this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837765));
                        this.recyclerView.scrollToPosition(this.stirPosition);
                    } else if (this.stirPosition == this.list.size() - 1) {
                        this.adapter.notifyDataSetChanged();
                        this.btnFreestyle.setBackground(this.context.getResources().getDrawable(2130837765));
                        this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837765));
                        this.recyclerView.scrollToPosition(this.stirPosition);
                    } else {
                        this.adapter.notifyDataSetChanged();
                        this.btnFreestyle.setBackground(this.context.getResources().getDrawable(2130837765));
                        this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837765));
                        this.recyclerView.scrollToPosition(this.stirPosition);
                    }
                    break;
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
                    if (this.stirPosition == this.list.size() - 1) {
                        if (this.isConnected) {
                            ViseLog.m1222e("position" + this.stirPosition);
                            MoveTimelapseUtil.getInstance().selectPictrueCommunication(this.stirPosition + 1, 0);
                        } else {
                            Toast.makeText(this.context, 2131296491, 1).show();
                        }
                    } else if (this.stirPosition == this.list.size()) {
                        btnStandardOnClick();
                    } else if (this.stirPosition == this.list.size() + 1) {
                        btnFreestyleOnClick();
                    } else {
                        ViseLog.m1222e("FVMoveTimelapsePop 删除position" + this.stirPosition);
                        if (this.isConnected) {
                            MoveTimelapseUtil.getInstance();
                            MoveTimelapseUtil.setDeletePictrueCommun(true);
                            MoveTimelapseUtil.getInstance().selectPictrueCommunication(this.stirPosition + 1, 1);
                        } else {
                            Toast.makeText(this.context, 2131296491, 1).show();
                        }
                    }
                    break;
                }
                break;
            case 107704:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                    if (this.isConnected) {
                        MoveTimelapseUtil.getInstance().cancelShoot();
                    }
                    if (this.pop != null) {
                        this.pop.dismiss();
                    }
                    Util.sendIntEventMessge(10008);
                    CameraUtils.setMoveTimelapseIng(false);
                    EventBus.getDefault().unregister(this);
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                    if (this.isConnected) {
                        MoveTimelapseUtil.getInstance().cancelShoot();
                    }
                    if (this.pop != null) {
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                    }
                    CameraUtils.setMoveTimelapseIng(false);
                    EventBus.getDefault().unregister(this);
                }
                break;
        }
    }

    private void initAdapter() {
        this.list = new ArrayList<>();
        if (this.isBacked) {
            ArrayList<String> selectPictruePathList = MoveTimelapseUtil.getInstance().getSelectPictruePathList();
            if (selectPictruePathList != null && selectPictruePathList.size() > 0) {
                if (selectPictruePathList.size() == 10) {
                    this.list.addAll(selectPictruePathList);
                } else {
                    this.list.addAll(selectPictruePathList);
                    this.list.add("click");
                }
            }
        } else {
            this.list.add("click");
        }
        this.layoutManager = new LinearLayoutManager(this.context, 1, false);
        this.recyclerView.setLayoutManager(this.layoutManager);
        this.adapter = new C10795(this.context, this.list);
        this.recyclerView.setAdapter(this.adapter);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapsePop$5 */
    class C10795 extends BaseRVAdapter<String> {
        C10795(Context context, List list) {
            super(context, list);
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968776;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            RelativeLayout rlAdd = (RelativeLayout) holder.getView(2131756174);
            ImageView btnAdd = (ImageView) holder.getView(2131756175);
            ImageView btnIcon = (ImageView) holder.getView(2131756177);
            RelativeLayout rlIcon = (RelativeLayout) holder.getView(2131756176);
            ImageView btnDelete = (ImageView) holder.getView(2131756178);
            TextView tvDesc = (TextView) holder.getView(2131755784);
            String path = (String) FVMoveTimelapsePop.this.list.get(position);
            if ("click".equals(path)) {
                rlAdd.setVisibility(0);
                tvDesc.setVisibility(0);
                rlIcon.setVisibility(8);
                btnAdd.setOnClickListener(new AnonymousClass1(position));
                rlAdd.setBackground(FVMoveTimelapsePop.this.context.getDrawable(2130837779));
                if (position == FVMoveTimelapsePop.this.stirPosition) {
                    rlAdd.setBackground(FVMoveTimelapsePop.this.context.getDrawable(2130837784));
                    return;
                }
                return;
            }
            rlAdd.setVisibility(8);
            tvDesc.setVisibility(8);
            rlIcon.setVisibility(0);
            Glide.with(FVMoveTimelapsePop.this.context).load(path).into(btnIcon);
            btnDelete.setOnClickListener(new AnonymousClass2(position));
            rlIcon.setBackgroundColor(FVMoveTimelapsePop.this.context.getResources().getColor(2131624115));
            if (position == FVMoveTimelapsePop.this.stirPosition) {
                rlIcon.setBackground(FVMoveTimelapsePop.this.context.getDrawable(2130837784));
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapsePop$5$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ int val$position;

            AnonymousClass1(int i) {
                this.val$position = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (!FVMoveTimelapsePop.this.isConnected) {
                    Toast.makeText(FVMoveTimelapsePop.this.context, 2131296491, 1).show();
                } else {
                    ViseLog.m1222e("position" + this.val$position);
                    MoveTimelapseUtil.getInstance().selectPictrueCommunication(this.val$position + 1, 0);
                }
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapsePop$5$2, reason: invalid class name */
        class AnonymousClass2 implements View.OnClickListener {
            final /* synthetic */ int val$position;

            AnonymousClass2(int i) {
                this.val$position = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ViseLog.m1222e("FVMoveTimelapsePop 删除position" + this.val$position);
                if (!FVMoveTimelapsePop.this.isConnected) {
                    Toast.makeText(FVMoveTimelapsePop.this.context, 2131296491, 1).show();
                    return;
                }
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setDeletePictrueCommun(true);
                MoveTimelapseUtil.getInstance().selectPictrueCommunication(this.val$position + 1, 1);
            }
        }
    }

    public void setPop(PopupWindow pop, FVMoveTimelapsePop moveTimeLapsePop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C10806(moveTimeLapsePop));
        }
        CameraUtils.setFrameLayerNumber(2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVMoveTimelapsePop$6 */
    class C10806 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVMoveTimelapsePop val$moveTimeLapsePop;

        C10806(FVMoveTimelapsePop fVMoveTimelapsePop) {
            this.val$moveTimeLapsePop = fVMoveTimelapsePop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVMoveTimelapsePop.this.context.unregisterReceiver(FVMoveTimelapsePop.this.broad);
            EventBus.getDefault().unregister(this.val$moveTimeLapsePop);
            Util.sendIntEventMessge(100010);
            SPUtils.put(FVMoveTimelapsePop.this.context, "pop_show_outside_click_interceptor", false);
        }
    }

    public View getView() {
        return this.view;
    }

    private void showMoveTimeLapseSmoothPop() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        int[] location = new int[2];
        this.parentView.getLocationOnScreen(location);
        int popHeight = this.parentView.getMeasuredWidth();
        int i = location[0] + popHeight;
        int iDip2px = location[1] - Util.dip2px(this.context, 10.0f);
        DisplayMetrics displayMetrics = Util.getDisplayMetrics((Activity) this.context);
        int height = displayMetrics.heightPixels - Util.dip2px(this.context, 20.0f);
        FVMoveTimelapseSmoothPop fvMoveTimelapseSmoothPop = new FVMoveTimelapseSmoothPop();
        fvMoveTimelapseSmoothPop.init(this.context, this.parentView, false);
        this.pop2 = new PopupWindow(fvMoveTimelapseSmoothPop.getView(), height, height);
        this.pop2.setBackgroundDrawable(new ColorDrawable(0));
        this.pop2.setAnimationStyle(2131427749);
        this.pop2.setOutsideTouchable(false);
        fvMoveTimelapseSmoothPop.setPop(this.pop2, fvMoveTimelapseSmoothPop);
        this.pop2.showAtLocation(this.parentView, 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131756070:
                if (this.isConnected) {
                    MoveTimelapseUtil.getInstance().cancelShoot();
                }
                if (this.pop != null) {
                    this.pop.dismiss();
                }
                Util.sendIntEventMessge(10008);
                CameraUtils.setMoveTimelapseIng(false);
                EventBus.getDefault().unregister(this);
                break;
            case 2131756106:
                if (this.isConnected) {
                    if (this.list.size() > 2) {
                        if (this.list.get(this.list.size() - 1).equals("click")) {
                            this.list.remove(this.list.size() - 1);
                        }
                        MoveTimelapseUtil.getInstance().setSelectPictruePathList(this.list);
                        MoveTimelapseUtil.getInstance().setContext(this.context);
                        MoveTimelapseUtil.getInstance().setParentView(this.parentView);
                        showMoveTimeLapseSmoothPop();
                    } else {
                        Toast.makeText(this.context, this.context.getResources().getString(2131296712), 1).show();
                    }
                } else {
                    Toast.makeText(this.context, 2131296491, 1).show();
                }
                break;
            case 2131756180:
                if (this.isConnected) {
                    if (this.list.size() > 1) {
                        if (this.list.get(this.list.size() - 1).equals("click")) {
                            this.list.remove(this.list.size() - 1);
                        }
                        MoveTimelapseUtil.getInstance().setSelectPictruePathList(this.list);
                        MoveTimelapseUtil.getInstance().setContext(this.context);
                        MoveTimelapseUtil.getInstance().setParentView(this.parentView);
                        Intent intent = new Intent(this.context, (Class<?>) FVKcfFreestyleActivity.class);
                        intent.putExtra("enterorback", 1);
                        intent.putStringArrayListExtra("videos_path", this.list);
                        this.context.startActivity(intent);
                        if (this.pop != null) {
                            this.pop.dismiss();
                        }
                    } else {
                        Toast.makeText(this.context, this.context.getResources().getString(2131296711), 1).show();
                    }
                } else {
                    Toast.makeText(this.context, 2131296491, 1).show();
                }
                break;
        }
    }

    private void btnStandardOnClick() {
        if (this.isConnected) {
            if (this.list.size() > 2) {
                if (this.list.get(this.list.size() - 1).equals("click")) {
                    this.list.remove(this.list.size() - 1);
                }
                MoveTimelapseUtil.getInstance().setSelectPictruePathList(this.list);
                MoveTimelapseUtil.getInstance().setContext(this.context);
                MoveTimelapseUtil.getInstance().setParentView(this.parentView);
                showMoveTimeLapseSmoothPop();
                return;
            }
            Toast.makeText(this.context, this.context.getResources().getString(2131296712), 1).show();
            return;
        }
        Toast.makeText(this.context, 2131296491, 1).show();
    }

    private void btnFreestyleOnClick() {
        if (this.isConnected) {
            if (this.list.size() > 1) {
                if (this.list.get(this.list.size() - 1).equals("click")) {
                    this.list.remove(this.list.size() - 1);
                }
                MoveTimelapseUtil.getInstance().setSelectPictruePathList(this.list);
                MoveTimelapseUtil.getInstance().setContext(this.context);
                MoveTimelapseUtil.getInstance().setParentView(this.parentView);
                Intent intent = new Intent(this.context, (Class<?>) FVKcfFreestyleActivity.class);
                intent.putExtra("enterorback", 1);
                intent.putStringArrayListExtra("videos_path", this.list);
                this.context.startActivity(intent);
                if (this.pop != null) {
                    this.pop.dismiss();
                    return;
                }
                return;
            }
            Toast.makeText(this.context, this.context.getResources().getString(2131296711), 1).show();
            return;
        }
        Toast.makeText(this.context, 2131296491, 1).show();
    }
}
