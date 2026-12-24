package com.freevisiontech.fvmobile.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.alanapi.switchbutton.SwitchButton;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.bean.CameraSecondItem;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraExclusiveUtils;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.FileUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.utils.ScreenOrientationUtil;
import java.util.ArrayList;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVCameraVideoShortcutPop {
    private CameraSettingAdapter adapter;
    private OrientationBroadPopup broad;
    private FVCameraManager cameraManager;
    private Context context;
    private List<CameraItem> datas;
    private int height;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private ListView listview;
    private View parentView;
    private PopupWindow pop;
    PopupWindow popupWindow;
    private View view;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC09643();
    private boolean stirUpDown = false;
    private int stirPosition = -1;
    private boolean switchButtonItemValue = false;

    public void init(Context context, View parent) {
        this.context = context;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.parentView = parent;
        this.view = LayoutInflater.from(context).inflate(2130968753, (ViewGroup) null);
        this.listview = (ListView) this.view.findViewById(2131756082);
        initData();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC09621());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC09632());
        CameraUtils.setFrameLayerNumber(1);
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            this.stirUpDown = true;
            this.stirPosition = 0;
            if (this.adapter != null) {
                this.adapter.notifyDataSetChanged();
            }
            BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop$1 */
    class ViewOnClickListenerC09621 implements View.OnClickListener {
        ViewOnClickListenerC09621() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraVideoShortcutPop.this.pop != null) {
                FVCameraVideoShortcutPop.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop$2 */
    class ViewOnClickListenerC09632 implements View.OnClickListener {
        ViewOnClickListenerC09632() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraVideoShortcutPop.this.pop != null) {
                FVCameraVideoShortcutPop.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVCameraVideoShortcutPop x0, ViewOnClickListenerC09621 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVCameraVideoShortcutPop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVCameraVideoShortcutPop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVCameraVideoShortcutPop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVCameraVideoShortcutPop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop$3 */
    class HandlerC09643 extends Handler {
        HandlerC09643() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVCameraVideoShortcutPop.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVCameraVideoShortcutPop.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVCameraVideoShortcutPop.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVCameraVideoShortcutPop.this.setHorUiNinety270();
                    break;
                case 50:
                    int position = msg.arg1;
                    FVCameraVideoShortcutPop.this.listview.smoothScrollToPositionFromTop(position, 0);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero180() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(8);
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
        linearParams2.width = this.height / 3;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height;
        linearParams3.width = this.height / 3;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        this.layout_camera_shortcut_pop_out_linear.setRotation(180.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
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
        linearParams2.width = this.height / 3;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = (this.height * 2) / 3;
        linearParams.width = this.height;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height / 3;
        linearParams2.width = this.height;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(-90.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety270() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(8);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(0);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = (this.height * 2) / 3;
        linearParams.width = this.height;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height / 3;
        linearParams2.width = this.height;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height / 3;
        linearParams3.width = this.height;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        this.layout_camera_shortcut_pop_out_linear.setRotation(90.0f);
    }

    public View getView() {
        return this.view;
    }

    public void setPop(PopupWindow pop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C09654());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop$4 */
    class C09654 implements PopupWindow.OnDismissListener {
        C09654() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVCameraVideoShortcutPop.this.context.unregisterReceiver(FVCameraVideoShortcutPop.this.broad);
            EventBus.getDefault().unregister(this);
            CameraUtils.setFrameLayerNumber(0);
        }
    }

    public void unRegisterListener() {
        if (this.broad != null) {
            this.context.unregisterReceiver(this.broad);
        }
    }

    private void initData() {
        if (this.datas == null) {
            this.datas = new ArrayList();
        } else {
            this.datas.clear();
        }
        this.datas.add(new CameraItem(this, 2131296488, 0, null, null));
        this.datas.add(new CameraItem(this, 2131296487, 0, null, null));
        this.datas.add(new CameraItem(this, 2131296567, 0, null, null));
        this.datas.add(new CameraItem(this, 2131296571, 0, null, null));
        this.datas.add(new CameraItem(this, 2131296653, 0, null, null));
        this.datas.add(new CameraItem(this, 2131296533, 0, null, null));
        this.datas.add(new CameraItem(this, 2131296453, 2, null, null));
        this.datas.add(new CameraItem(this, 2131296540, 0, null, null));
        this.datas.add(new CameraItem(this, 2131296532, 2, null, null));
        this.adapter = new CameraSettingAdapter(this.context);
        this.adapter.setList(this.datas);
        this.listview.setAdapter((ListAdapter) this.adapter);
        this.listview.setOnItemClickListener(new C09665());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop$5 */
    class C09665 implements AdapterView.OnItemClickListener {
        C09665() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            switch (position) {
                case 0:
                    MoveTimelapseUtil.setMotionLapseTimeYesOrNo(true);
                    MoveTimelapseUtil.setTimeLapseStaticOrDynamic(true);
                    FVCameraVideoShortcutPop.this.showTimeLapsePop();
                    break;
                case 1:
                    MoveTimelapseUtil.setMotionLapseTimeYesOrNo(true);
                    MoveTimelapseUtil.setTimeLapseStaticOrDynamic(false);
                    FVCameraVideoShortcutPop.this.showTimeLapsePop();
                    break;
                case 2:
                    Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                    MoveTimelapseUtil.getInstance();
                    if (MoveTimelapseUtil.getCameraFvShareSleep() != 1 || !isConnected.booleanValue()) {
                        if (Util.isPovReverTime(FVCameraVideoShortcutPop.this.context)) {
                            MoveTimelapseUtil.setMoveVideoAndMoveTimeVideo(1);
                            MoveTimelapseUtil.setMotionLapseTimeYesOrNo(true);
                            FVCameraVideoShortcutPop.this.showMoveTimeLapsePop();
                        }
                    } else {
                        EventBusUtil.sendEvent(new Event(153));
                    }
                    break;
                case 3:
                    Boolean isConnected2 = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                    MoveTimelapseUtil.getInstance();
                    if (MoveTimelapseUtil.getCameraFvShareSleep() != 1 || !isConnected2.booleanValue()) {
                        if (Util.isPovReverLapse(FVCameraVideoShortcutPop.this.context)) {
                            MoveTimelapseUtil.setMoveVideoAndMoveTimeVideo(1);
                            MoveTimelapseUtil.setMotionLapseTimeYesOrNo(false);
                            FVCameraVideoShortcutPop.this.showMoveTimeLapsePop();
                        }
                    } else {
                        EventBusUtil.sendEvent(new Event(153));
                    }
                    break;
                case 4:
                    int wbMode = ((Integer) SPUtils.get(FVCameraVideoShortcutPop.this.context, "wb_mode", 10019)).intValue();
                    List<CameraSecondItem> ItemDates3 = new ArrayList<>();
                    boolean isNone3 = wbMode == 10019;
                    ItemDates3.add(new CameraSecondItem(2131296647, 1, isNone3));
                    boolean isNone4 = wbMode == 10020;
                    ItemDates3.add(new CameraSecondItem(2131296651, 1, isNone4));
                    boolean isNone5 = wbMode == 10021;
                    ItemDates3.add(new CameraSecondItem(2131296650, 1, isNone5));
                    boolean isNone6 = wbMode == 10022;
                    ItemDates3.add(new CameraSecondItem(2131296648, 1, isNone6));
                    boolean isNone7 = wbMode == 10023;
                    ItemDates3.add(new CameraSecondItem(2131296649, 1, isNone7));
                    FVCameraVideoShortcutPopNext fvVideoShortcutPopNext3 = new FVCameraVideoShortcutPopNext();
                    fvVideoShortcutPopNext3.init(FVCameraVideoShortcutPop.this.context, ((CameraItem) FVCameraVideoShortcutPop.this.datas.get(position)).f95id, (position - 1) - 1, ItemDates3);
                    FVCameraVideoShortcutPop.this.showPop(fvVideoShortcutPopNext3);
                    break;
                case 5:
                    int gridMode = ((Integer) SPUtils.get(FVCameraVideoShortcutPop.this.context, "griding_mode", 10015)).intValue();
                    List<CameraSecondItem> ItemDates5 = new ArrayList<>();
                    boolean isNone8 = gridMode == 10015;
                    ItemDates5.add(new CameraSecondItem(2131296537, 1, isNone8));
                    boolean isNone9 = gridMode == 10017;
                    ItemDates5.add(new CameraSecondItem(2131296535, 1, isNone9));
                    boolean isNone10 = gridMode == 10018;
                    ItemDates5.add(new CameraSecondItem(2131296536, 1, isNone10));
                    boolean isNone11 = gridMode == 10016;
                    ItemDates5.add(new CameraSecondItem(2131296534, 1, isNone11));
                    FVCameraVideoShortcutPopNext fvVideoShortcutPopNext5 = new FVCameraVideoShortcutPopNext();
                    fvVideoShortcutPopNext5.init(FVCameraVideoShortcutPop.this.context, ((CameraItem) FVCameraVideoShortcutPop.this.datas.get(position)).f95id, (position - 1) - 1, ItemDates5);
                    FVCameraVideoShortcutPop.this.showPop(fvVideoShortcutPopNext5);
                    break;
                case 7:
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        FVCameraVideoShortcutPop.this.toastAboutMarkPointCancelTV();
                    }
                    MoveTimelapseUtil.getInstance();
                    if (MoveTimelapseUtil.getCameraTrackingStart() == 1) {
                        boolean followIng = CameraUtils.isFollowIng();
                        if (followIng) {
                            Util.sendIntEventMessge(106404);
                        }
                    }
                    if (FVCameraVideoShortcutPop.this.cameraManager.getCameraManagerType() == 2) {
                        int cameraLevel = FVCameraManager.GetCameraLevel(FVCameraVideoShortcutPop.this.context);
                        if (cameraLevel == 2) {
                            FVCameraVideoShortcutPop.this.showHitchCockLegacyPop();
                        } else {
                            int cameraHandModel = ((Integer) SPUtils.get(FVCameraVideoShortcutPop.this.context, "label_camera_hand_model", 107211)).intValue();
                            if (cameraHandModel == 107211) {
                                SPUtils.put(FVCameraVideoShortcutPop.this.context, "label_camera_hand_model", 107212);
                                Util.sendIntEventMessge(107212);
                                if (FVCameraVideoShortcutPop.this.adapter != null) {
                                    FVCameraVideoShortcutPop.this.adapter.notifyDataSetChanged();
                                }
                                new Handler().postDelayed(new AnonymousClass1(), 200L);
                            } else {
                                FVCameraVideoShortcutPop.this.showHitchCockPop();
                            }
                        }
                    } else {
                        FVCameraVideoShortcutPop.this.showHitchCockTradPop();
                    }
                    break;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop$5$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVCameraVideoShortcutPop.this.showHitchCockPop();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toastAboutMarkPointCancelTV() {
        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getMarkPointUIIsVisible()) {
            EventBusUtil.sendEvent(new Event(145));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHitchCockLegacyPop() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        CameraUtils.setScaleScrollViewMFMaxNums(this.cameraManager.getMinFocusDistance() + 1.0f);
        CameraUtils.setHitchCockStartPlaceWT(1.0f);
        CameraUtils.setHitchCockStartPlaceMF(0.0d);
        CameraUtils.setHitchCockEndPlaceWT(1.0f);
        CameraUtils.setHitchCockEndPlaceMF(0.0d);
        CameraUtils.setHitchCockStartPlaceStringMF("AF");
        CameraUtils.setHitchCockEndPlaceStringMF("AF");
        this.cameraManager.setZoom(1.0f);
        if (this.cameraManager.getCameraManagerType() != 1) {
            double maxZoom = ((double) this.cameraManager.getMaxZoom()) - 1.0d;
            Log.e("-------------", "-------- 6666  8888  9999   two ------" + maxZoom + "      focusDistance:" + this.cameraManager.getMinFocusDistance());
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
        }
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVHitchCockStartPlaceLegacyPop hitchCockPop = new FVHitchCockStartPlaceLegacyPop();
        hitchCockPop.init(this.context, this.parentView.findViewById(2131755216), false);
        PopupWindow pop2 = new PopupWindow(hitchCockPop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427748);
        pop2.setOutsideTouchable(false);
        hitchCockPop.setPop(pop2, hitchCockPop);
        int right = this.parentView.findViewById(2131755216).getRight() + Util.dip2px(this.context, 2.0f);
        pop2.showAtLocation(this.parentView.findViewById(2131755216), 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHitchCockTradPop() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        CameraUtils.setHitchCockStartPlaceWT(0.0f);
        CameraUtils.setHitchCockEndPlaceWT(0.0f);
        this.cameraManager.setZoom(0.0f);
        CameraUtils.setHitchCockStartPlaceMF(0.0d);
        CameraUtils.setHitchCockEndPlaceMF(0.0d);
        CameraUtils.setHitchCockStartPlaceStringMF("AF");
        CameraUtils.setHitchCockEndPlaceStringMF("AF");
        if (this.cameraManager.getCameraManagerType() == 1) {
            CameraUtils.setScaleScrollViewWTMaxNums(((double) this.cameraManager.getMaxZoom()) / 10.0d);
            CameraUtils.setScaleScrollViewTradWTMaxNums(this.cameraManager.getMaxZoom());
        } else {
            double maxZoom = ((double) this.cameraManager.getMaxZoom()) - 1.0d;
            Log.e("-------------", "-------- 6666  8888  9999   two ------" + maxZoom + "      focusDistance:" + this.cameraManager.getMinFocusDistance());
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
        }
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVHitchCockStartPlaceTradPop hitchCockPop = new FVHitchCockStartPlaceTradPop();
        hitchCockPop.init(this.context, this.parentView.findViewById(2131755216), false);
        PopupWindow pop2 = new PopupWindow(hitchCockPop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427748);
        pop2.setOutsideTouchable(false);
        hitchCockPop.setPop(pop2, hitchCockPop);
        int right = this.parentView.findViewById(2131755216).getRight() + Util.dip2px(this.context, 2.0f);
        pop2.showAtLocation(this.parentView.findViewById(2131755216), 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showHitchCockPop() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        CameraUtils.setScaleScrollViewMFMaxNums(this.cameraManager.getMinFocusDistance() + 1.0f);
        CameraUtils.setHitchCockStartPlaceWT(1.0f);
        CameraUtils.setHitchCockStartPlaceMF(0.0d);
        CameraUtils.setHitchCockEndPlaceWT(1.0f);
        CameraUtils.setHitchCockEndPlaceMF(0.0d);
        CameraUtils.setHitchCockStartPlaceStringMF("AF");
        CameraUtils.setHitchCockEndPlaceStringMF("AF");
        this.cameraManager.setZoom(1.0f);
        if (this.cameraManager.getCameraManagerType() != 1) {
            double maxZoom = ((double) this.cameraManager.getMaxZoom()) - 1.0d;
            Log.e("-------------", "-------- 6666  8888  9999   two ------" + maxZoom + "      focusDistance:" + this.cameraManager.getMinFocusDistance());
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
        }
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVHitchCockStartPlacePop hitchCockPop = new FVHitchCockStartPlacePop();
        hitchCockPop.init(this.context, this.parentView.findViewById(2131755216), false);
        PopupWindow pop2 = new PopupWindow(hitchCockPop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427748);
        pop2.setOutsideTouchable(false);
        hitchCockPop.setPop(pop2, hitchCockPop);
        int right = this.parentView.findViewById(2131755216).getRight() + Util.dip2px(this.context, 2.0f);
        pop2.showAtLocation(this.parentView.findViewById(2131755216), 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPop(FVCameraVideoShortcutPopNext videoShortcutPopNext) {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        this.popupWindow = new PopupWindow(videoShortcutPopNext.getView(), height, height, true);
        videoShortcutPopNext.setPop(this.popupWindow, videoShortcutPopNext);
        this.popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setAnimationStyle(2131427749);
        this.popupWindow.setOnDismissListener(new C09676(videoShortcutPopNext));
        this.popupWindow.setFocusable(false);
        this.popupWindow.update();
        Resources resources = this.context.getResources();
        int resourceId = resources.getIdentifier("status_bar_height", "dimen", "android");
        int statusBarHeight = resources.getDimensionPixelSize(resourceId);
        int[] position = new int[2];
        this.parentView.getLocationOnScreen(position);
        if (position[0] < 40) {
            statusBarHeight = 0;
        }
        int width = this.parentView.getRight() + Util.dip2px(this.context, 2.0f) + statusBarHeight;
        int y = Util.dip2px(this.context, 4.0f);
        this.popupWindow.showAtLocation(this.parentView.findViewById(2131755216), 0, width, y);
        Util.fullScreenImmersive(this.popupWindow.getContentView());
        this.popupWindow.setFocusable(true);
        this.popupWindow.update();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop$6 */
    class C09676 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVCameraVideoShortcutPopNext val$videoShortcutPopNext;

        C09676(FVCameraVideoShortcutPopNext fVCameraVideoShortcutPopNext) {
            this.val$videoShortcutPopNext = fVCameraVideoShortcutPopNext;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            CameraUtils.setFrameLayerNumber(0);
            this.val$videoShortcutPopNext.unRegisterListener();
            EventBus.getDefault().unregister(this.val$videoShortcutPopNext);
            Util.sendIntEventMessge(100010);
            Boolean connected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
            if (connected.booleanValue() && CameraUtils.getCurrentPageIndex() == 2) {
                BleByteUtil.setPTZParameters((byte) 71, (byte) 0);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106900:
                if (this.popupWindow != null) {
                    this.popupWindow.dismiss();
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVCameraShortcutPopVideo" + CameraUtils.getFrameLayerNumber());
                break;
            case 107211:
                if (this.adapter != null) {
                    this.adapter.notifyDataSetChanged();
                }
                break;
            case 107212:
                if (this.adapter != null) {
                    this.adapter.notifyDataSetChanged();
                }
                break;
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 1) {
                    Boolean isSwitchButton = Boolean.valueOf(setControlOnClickIsSwitchButton(this.stirPosition));
                    if (isSwitchButton.booleanValue()) {
                        onClickStirPosition(this.stirPosition);
                    }
                }
                break;
            case 107702:
                if (CameraUtils.getFrameLayerNumber() == 1) {
                    Boolean isSwitchButton2 = Boolean.valueOf(setControlOnClickIsSwitchButton(this.stirPosition));
                    if (isSwitchButton2.booleanValue()) {
                        onClickStirPosition(this.stirPosition);
                    }
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                onClickStirPosition(this.stirPosition);
                break;
            case 107704:
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVCameraVideoShortcutPop");
                if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
            case 107757:
                if (CameraUtils.getFrameLayerNumber() == 1) {
                    FM210labelCameraStirUp();
                }
                break;
            case 107758:
                if (CameraUtils.getFrameLayerNumber() == 1) {
                    FM210labelCameraStirDown();
                }
                break;
        }
    }

    public boolean setControlOnClickIsSwitchButton(int pos) {
        this.switchButtonItemValue = false;
        if (pos == 6 || pos == 8) {
            this.switchButtonItemValue = true;
        }
        return this.switchButtonItemValue;
    }

    private void FM210labelCameraStirUp() {
        if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
            this.stirUpDown = true;
            this.stirPosition--;
            if (this.stirPosition < 0) {
                this.stirPosition = 0;
            }
            int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
            if (this.cameraManager.getCameraManagerType() == 2) {
                if (cameraLevel == 2 && (this.stirPosition == 7 || this.stirPosition == 6)) {
                    this.stirPosition = 5;
                }
            } else if (this.stirPosition == 6) {
                this.stirPosition = 5;
            }
            if (this.adapter != null) {
                this.adapter.notifyDataSetChanged();
            }
            this.listview.setSelectionFromTop(this.stirPosition, 0);
            Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上 " + this.stirPosition);
        }
    }

    private void FM210labelCameraStirDown() {
        if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
            this.stirUpDown = true;
            this.stirPosition++;
            if (this.stirPosition > 8) {
                this.stirPosition = 8;
            }
            int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
            if (this.cameraManager.getCameraManagerType() == 2) {
                if (cameraLevel == 2 && this.stirPosition > 5) {
                    this.stirPosition = 5;
                }
            } else if (this.stirPosition == 6) {
                this.stirPosition = 7;
            }
            if (this.adapter != null) {
                this.adapter.notifyDataSetChanged();
            }
            this.listview.setSelectionFromTop(this.stirPosition, 0);
            Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向下   向下   向下" + this.stirPosition);
        }
    }

    private void onClickStirPosition(int position) {
        switch (position) {
            case 0:
                MoveTimelapseUtil.setMotionLapseTimeYesOrNo(true);
                MoveTimelapseUtil.setTimeLapseStaticOrDynamic(true);
                showTimeLapsePop();
                break;
            case 1:
                MoveTimelapseUtil.setMotionLapseTimeYesOrNo(true);
                MoveTimelapseUtil.setTimeLapseStaticOrDynamic(false);
                showTimeLapsePop();
                break;
            case 2:
                Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraFvShareSleep() == 1 && isConnected.booleanValue()) {
                    EventBusUtil.sendEvent(new Event(153));
                } else if (Util.isPovReverTime(this.context)) {
                    MoveTimelapseUtil.setMoveVideoAndMoveTimeVideo(1);
                    MoveTimelapseUtil.setMotionLapseTimeYesOrNo(true);
                    showMoveTimeLapsePop();
                }
                break;
            case 3:
                Boolean isConnected2 = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraFvShareSleep() == 1 && isConnected2.booleanValue()) {
                    EventBusUtil.sendEvent(new Event(153));
                } else if (Util.isPovReverLapse(this.context)) {
                    MoveTimelapseUtil.setMoveVideoAndMoveTimeVideo(1);
                    MoveTimelapseUtil.setMotionLapseTimeYesOrNo(false);
                    showMoveTimeLapsePop();
                }
                break;
            case 4:
                int wbMode = ((Integer) SPUtils.get(this.context, "wb_mode", 10019)).intValue();
                List<CameraSecondItem> ItemDates3 = new ArrayList<>();
                boolean isNone3 = wbMode == 10019;
                ItemDates3.add(new CameraSecondItem(2131296647, 1, isNone3));
                boolean isNone4 = wbMode == 10020;
                ItemDates3.add(new CameraSecondItem(2131296651, 1, isNone4));
                boolean isNone5 = wbMode == 10021;
                ItemDates3.add(new CameraSecondItem(2131296650, 1, isNone5));
                boolean isNone6 = wbMode == 10022;
                ItemDates3.add(new CameraSecondItem(2131296648, 1, isNone6));
                boolean isNone7 = wbMode == 10023;
                ItemDates3.add(new CameraSecondItem(2131296649, 1, isNone7));
                FVCameraVideoShortcutPopNext fvVideoShortcutPopNext3 = new FVCameraVideoShortcutPopNext();
                fvVideoShortcutPopNext3.init(this.context, this.datas.get(position).f95id, (position - 1) - 1, ItemDates3);
                showPop(fvVideoShortcutPopNext3);
                break;
            case 5:
                int gridMode = ((Integer) SPUtils.get(this.context, "griding_mode", 10015)).intValue();
                List<CameraSecondItem> ItemDates5 = new ArrayList<>();
                boolean isNone8 = gridMode == 10015;
                ItemDates5.add(new CameraSecondItem(2131296537, 1, isNone8));
                boolean isNone9 = gridMode == 10017;
                ItemDates5.add(new CameraSecondItem(2131296535, 1, isNone9));
                boolean isNone10 = gridMode == 10018;
                ItemDates5.add(new CameraSecondItem(2131296536, 1, isNone10));
                boolean isNone11 = gridMode == 10016;
                ItemDates5.add(new CameraSecondItem(2131296534, 1, isNone11));
                FVCameraVideoShortcutPopNext fvVideoShortcutPopNext5 = new FVCameraVideoShortcutPopNext();
                fvVideoShortcutPopNext5.init(this.context, this.datas.get(position).f95id, (position - 1) - 1, ItemDates5);
                showPop(fvVideoShortcutPopNext5);
                break;
            case 6:
                int cameraHandModel2 = ((Integer) SPUtils.get(this.context, "label_camera_hand_model", 107212)).intValue();
                if (cameraHandModel2 == 107212) {
                    CameraExclusiveUtils.setCamHandModelExclusive(this.context, this.cameraManager, true);
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        Util.sendIntEventMessge(107742);
                    }
                    if (this.pop != null) {
                        this.pop.dismiss();
                    }
                } else {
                    CameraExclusiveUtils.setCamHandModelExclusive(this.context, this.cameraManager, false);
                }
                this.adapter.notifyDataSetChanged();
                break;
            case 7:
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    toastAboutMarkPointCancelTV();
                }
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraTrackingStart() == 1) {
                    boolean followIng = CameraUtils.isFollowIng();
                    if (followIng) {
                        Util.sendIntEventMessge(106404);
                    }
                }
                if (this.cameraManager.getCameraManagerType() == 2) {
                    int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
                    if (cameraLevel == 2) {
                        showHitchCockLegacyPop();
                    } else {
                        int cameraHandModel = ((Integer) SPUtils.get(this.context, "label_camera_hand_model", 107211)).intValue();
                        if (cameraHandModel == 107211) {
                            SPUtils.put(this.context, "label_camera_hand_model", 107212);
                            Util.sendIntEventMessge(107212);
                            if (this.adapter != null) {
                                this.adapter.notifyDataSetChanged();
                            }
                            new Handler().postDelayed(new RunnableC09687(), 200L);
                        } else {
                            showHitchCockPop();
                        }
                    }
                } else {
                    showHitchCockTradPop();
                }
                break;
            case 8:
                int cameraGradienter = ((Integer) SPUtils.get(this.context, "label_gradienter", 107772)).intValue();
                if (cameraGradienter == 107772) {
                    SPUtils.put(this.context, "label_gradienter", 107773);
                    Log.e("---------------", "----------  7898  9999 8878  水平仪打开  水平仪打开  --------");
                    Util.sendIntEventMessge(107774);
                } else {
                    SPUtils.put(this.context, "label_gradienter", 107772);
                    Log.e("---------------", "----------  7898  9999 8878  水平仪关闭  水平仪关闭  --------");
                    Util.sendIntEventMessge(107775);
                }
                this.adapter.notifyDataSetChanged();
                break;
        }
        this.myHandler.removeMessages(50);
        Message message = Message.obtain();
        message.what = 50;
        message.arg1 = position;
        this.myHandler.sendMessageDelayed(message, 10L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop$7 */
    class RunnableC09687 implements Runnable {
        RunnableC09687() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVCameraVideoShortcutPop.this.showHitchCockPop();
        }
    }

    private class CameraItem {
        private Class cls;
        private int flag;

        /* JADX INFO: renamed from: id */
        private int f95id;

        /* synthetic */ CameraItem(FVCameraVideoShortcutPop x0, int x1, int x2, Class x3, ViewOnClickListenerC09621 x4) {
            this(x1, x2, x3);
        }

        private CameraItem(int _id, int _flag, Class _cs) {
            this.f95id = _id;
            this.flag = _flag;
            this.cls = _cs;
        }
    }

    private class CameraSettingAdapter extends BaseAdapter {
        private Context context;
        private LayoutInflater layoutInflater;
        private ViewHolder holder = new ViewHolder(this, null);
        private List<CameraItem> list = new ArrayList();

        public CameraSettingAdapter(Context context) {
            this.context = context;
            this.layoutInflater = LayoutInflater.from(context);
        }

        public void setList(List<CameraItem> list) {
            this.list = list;
        }

        public void addList(List<CameraItem> list) {
            this.list.addAll(list);
        }

        public void clearList() {
            this.list.clear();
        }

        public List<CameraItem> getList() {
            return this.list;
        }

        public void removeItem(int position) {
            if (this.list.size() > 0) {
                this.list.remove(position);
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.list.size();
        }

        @Override // android.widget.Adapter
        public CameraItem getItem(int position) {
            return this.list.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        private class ViewHolder {
            RelativeLayout layout_camera_item2_relative;
            RelativeLayout layout_camera_item_relative;
            LinearLayout layout_camera_item_relative_all;
            SwitchButton switchButton;
            TextView textView;
            TextView textView2;

            private ViewHolder() {
            }

            /* synthetic */ ViewHolder(CameraSettingAdapter x0, ViewOnClickListenerC09621 x1) {
                this();
            }
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                this.holder = new ViewHolder(this, null);
                convertView = this.layoutInflater.inflate(2130968743, (ViewGroup) null);
                this.holder.textView = (TextView) convertView.findViewById(2131755026);
                this.holder.textView2 = (TextView) convertView.findViewById(2131755027);
                this.holder.switchButton = (SwitchButton) convertView.findViewById(2131756011);
                this.holder.layout_camera_item_relative = (RelativeLayout) convertView.findViewById(2131756073);
                this.holder.layout_camera_item2_relative = (RelativeLayout) convertView.findViewById(2131756075);
                this.holder.layout_camera_item_relative_all = (LinearLayout) convertView.findViewById(2131756072);
                convertView.setTag(this.holder);
            } else {
                this.holder = (ViewHolder) convertView.getTag();
            }
            this.holder.layout_camera_item_relative_all.setVisibility(0);
            this.holder.layout_camera_item_relative.setVisibility(0);
            this.holder.layout_camera_item2_relative.setVisibility(0);
            CameraItem item = this.list.get(position);
            if (item != null) {
                this.holder.textView.setText(item.f95id);
                this.holder.textView2.setText(item.f95id);
                if (item.flag != 0) {
                    if (item.flag == 2) {
                        this.holder.layout_camera_item_relative.setVisibility(8);
                        this.holder.layout_camera_item2_relative.setVisibility(0);
                        if (FVCameraVideoShortcutPop.this.stirUpDown) {
                            if (position == FVCameraVideoShortcutPop.this.stirPosition) {
                                this.holder.layout_camera_item_relative_all.setBackgroundColor(this.context.getResources().getColor(2131623962));
                            } else {
                                this.holder.layout_camera_item_relative_all.setBackgroundColor(this.context.getResources().getColor(2131624115));
                            }
                        }
                        int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
                        if (FVCameraVideoShortcutPop.this.cameraManager.getCameraManagerType() == 2) {
                            if (position == 6 || position == 7) {
                                if (cameraLevel == 2) {
                                    this.holder.layout_camera_item_relative_all.setVisibility(8);
                                } else {
                                    this.holder.layout_camera_item_relative_all.setVisibility(0);
                                }
                            }
                        } else if (position == 6 || position == 7) {
                            this.holder.layout_camera_item_relative_all.setVisibility(8);
                        }
                        int cameraHandModel = ((Integer) SPUtils.get(this.context, "label_camera_hand_model", 107212)).intValue();
                        int cameraGradienter = ((Integer) SPUtils.get(this.context, "label_gradienter", 107772)).intValue();
                        if (position == 6) {
                            if (cameraHandModel == 107212) {
                                if (this.holder.switchButton.isChecked()) {
                                    this.holder.switchButton.setChecked(false);
                                }
                            } else if (!this.holder.switchButton.isChecked()) {
                                this.holder.switchButton.setChecked(true);
                            }
                        } else if (position == 8) {
                            if (cameraGradienter == 107772) {
                                if (this.holder.switchButton.isChecked()) {
                                    this.holder.switchButton.setChecked(false);
                                }
                            } else if (!this.holder.switchButton.isChecked()) {
                                this.holder.switchButton.setChecked(true);
                            }
                        }
                        this.holder.switchButton.setOnCheckedChangeListener(new C09691(position));
                    }
                } else {
                    this.holder.layout_camera_item_relative.setVisibility(0);
                    this.holder.layout_camera_item2_relative.setVisibility(8);
                    if (FVCameraVideoShortcutPop.this.stirUpDown) {
                        if (position == FVCameraVideoShortcutPop.this.stirPosition) {
                            this.holder.layout_camera_item_relative_all.setBackgroundColor(this.context.getResources().getColor(2131623962));
                        } else {
                            this.holder.layout_camera_item_relative_all.setBackgroundColor(this.context.getResources().getColor(2131624115));
                        }
                    }
                    int cameraLevel2 = FVCameraManager.GetCameraLevel(this.context);
                    if (FVCameraVideoShortcutPop.this.cameraManager.getCameraManagerType() == 2 && position == 7 && cameraLevel2 == 2) {
                        this.holder.layout_camera_item_relative_all.setVisibility(8);
                    }
                }
            }
            return convertView;
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPop$CameraSettingAdapter$1 */
        class C09691 implements CompoundButton.OnCheckedChangeListener {
            final /* synthetic */ int val$position;

            C09691(int i) {
                this.val$position = i;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    if (this.val$position == 6) {
                        Log.e("-----------", "------- 555 -- Checked Yes ------");
                        CameraExclusiveUtils.setCamHandModelExclusive(CameraSettingAdapter.this.context, FVCameraVideoShortcutPop.this.cameraManager, true);
                        CameraSettingAdapter.this.notifyDataSetChanged();
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            Util.sendIntEventMessge(107742);
                        }
                        if (FVCameraVideoShortcutPop.this.pop != null) {
                            FVCameraVideoShortcutPop.this.pop.dismiss();
                            return;
                        }
                        return;
                    }
                    if (this.val$position == 8) {
                        Log.e("---------------", "----------  7898  9999 8878  水平仪打开  水平仪打开  --------");
                        SPUtils.put(CameraSettingAdapter.this.context, "label_gradienter", 107773);
                        Util.sendIntEventMessge(107774);
                        return;
                    }
                    return;
                }
                if (this.val$position == 6) {
                    Log.e("-----------", "------- 555 -- Checked No ------");
                    CameraExclusiveUtils.setCamHandModelExclusive(CameraSettingAdapter.this.context, FVCameraVideoShortcutPop.this.cameraManager, false);
                } else if (this.val$position == 8) {
                    Log.e("---------------", "----------  7898  9999 8878  水平仪关闭  水平仪关闭  --------");
                    SPUtils.put(CameraSettingAdapter.this.context, "label_gradienter", 107772);
                    Util.sendIntEventMessge(107775);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTimeLapsePop() {
        if (!FileUtils.takeVideoMemoryEnough(this.context)) {
            Toast.makeText(this.context, 2131296440, 0).show();
            return;
        }
        if (CameraUtils.getCurrentPageIndex() == 2) {
            toastAboutMarkPointCancelTV();
        }
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        boolean followIng = CameraUtils.isFollowIng();
        if (followIng) {
        }
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVTimeLapsePop timeLapsePop = new FVTimeLapsePop();
        timeLapsePop.init(this.context, this.parentView);
        PopupWindow pop = new PopupWindow(timeLapsePop.getView(), height, height, true);
        pop.setBackgroundDrawable(new ColorDrawable(0));
        pop.setAnimationStyle(2131427749);
        pop.setOutsideTouchable(true);
        timeLapsePop.setPop(pop, timeLapsePop);
        pop.showAtLocation(this.parentView.findViewById(2131755216), 17, 17, 17);
        Util.fullScreenImmersive(pop.getContentView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showMoveTimeLapsePop() {
        if (!FileUtils.takeVideoMemoryEnough(this.context)) {
            Toast.makeText(this.context, 2131296440, 0).show();
            return;
        }
        if (CameraUtils.getCurrentPageIndex() == 2) {
            toastAboutMarkPointCancelTV();
        }
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        boolean followIng = CameraUtils.isFollowIng();
        if (followIng) {
            Util.sendIntEventMessge(106404);
        }
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVMoveTimelapsePop moveTimeLapsePop = new FVMoveTimelapsePop();
        moveTimeLapsePop.init(this.context, this.parentView, false);
        PopupWindow pop2 = new PopupWindow(moveTimeLapsePop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427749);
        pop2.setOutsideTouchable(false);
        moveTimeLapsePop.setPop(pop2, moveTimeLapsePop);
        int right = this.parentView.getRight() + Util.dip2px(this.context, 2.0f);
        pop2.showAtLocation(this.parentView.findViewById(2131755216), 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }
}
