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
import android.widget.TextView;
import com.alanapi.switchbutton.SwitchButton;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.bean.CameraSecondItem;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraExclusiveUtils;
import com.freevisiontech.fvmobile.utility.CameraUtils;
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
public class FVCameraShortcutPop {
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
    Handler myHandler = new HandlerC09493();
    private boolean stirUpDown = false;
    private int stirPosition = -1;
    private boolean switchButtonItemValue = false;

    public void init(Context context, View parent) {
        this.context = context;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.parentView = parent;
        this.view = LayoutInflater.from(context).inflate(2130968754, (ViewGroup) null);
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
        this.listview = (ListView) this.view.findViewById(2131756082);
        initData();
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC09471());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC09482());
        CameraUtils.setFrameLayerNumber(1);
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            this.stirUpDown = true;
            if (this.cameraManager.getCameraManagerType() == 1) {
                this.stirPosition = 0;
            } else {
                this.stirPosition = 1;
            }
            if (this.adapter != null) {
                this.adapter.notifyDataSetChanged();
            }
            BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPop$1 */
    class ViewOnClickListenerC09471 implements View.OnClickListener {
        ViewOnClickListenerC09471() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraShortcutPop.this.pop != null) {
                FVCameraShortcutPop.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPop$2 */
    class ViewOnClickListenerC09482 implements View.OnClickListener {
        ViewOnClickListenerC09482() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraShortcutPop.this.pop != null) {
                FVCameraShortcutPop.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVCameraShortcutPop x0, ViewOnClickListenerC09471 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVCameraShortcutPop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVCameraShortcutPop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVCameraShortcutPop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVCameraShortcutPop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPop$3 */
    class HandlerC09493 extends Handler {
        HandlerC09493() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVCameraShortcutPop.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVCameraShortcutPop.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVCameraShortcutPop.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVCameraShortcutPop.this.setHorUiNinety270();
                    break;
                case 50:
                    int position = msg.arg1;
                    FVCameraShortcutPop.this.listview.smoothScrollToPositionFromTop(position, 0);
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
            pop.setOnDismissListener(new C09504());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPop$4 */
    class C09504 implements PopupWindow.OnDismissListener {
        C09504() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVCameraShortcutPop.this.context.unregisterReceiver(FVCameraShortcutPop.this.broad);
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
        this.datas.add(new CameraItem(2131296496, 0, null));
        this.datas.add(new CameraItem(2131296485, 0, null));
        this.datas.add(new CameraItem(2131296529, 0, null));
        this.datas.add(new CameraItem(2131296550, 0, null));
        this.datas.add(new CameraItem(2131296444, 2, null));
        this.datas.add(new CameraItem(2131296539, 2, null));
        this.datas.add(new CameraItem(2131296653, 0, null));
        this.datas.add(new CameraItem(2131296533, 0, null));
        this.datas.add(new CameraItem(2131296453, 2, null));
        this.datas.add(new CameraItem(2131296532, 2, null));
        this.adapter = new CameraSettingAdapter(this.context);
        this.adapter.setList(this.datas);
        this.listview.setAdapter((ListAdapter) this.adapter);
        this.adapter.notifyDataSetChanged();
        this.listview.setOnItemClickListener(new C09515());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPop$5 */
    class C09515 implements AdapterView.OnItemClickListener {
        C09515() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            switch (position) {
                case 0:
                    int filterMode = ((Integer) SPUtils.get(FVCameraShortcutPop.this.context, "filter_mode", 10300)).intValue();
                    List<CameraSecondItem> ItemDates4 = new ArrayList<>();
                    boolean isNone4 = filterMode == 10300;
                    ItemDates4.add(new CameraSecondItem(1, FVCameraShortcutPop.this.context.getString(2131296537), 2130903076, isNone4));
                    boolean isNone5 = filterMode == 10301;
                    ItemDates4.add(new CameraSecondItem(1, FVCameraShortcutPop.this.context.getString(2131296504), 2130903077, isNone5));
                    boolean isNone6 = filterMode == 10302;
                    ItemDates4.add(new CameraSecondItem(1, FVCameraShortcutPop.this.context.getString(2131296499), 2130903074, isNone6));
                    boolean isNone7 = filterMode == 10306;
                    ItemDates4.add(new CameraSecondItem(1, FVCameraShortcutPop.this.context.getString(2131296505), 2130903078, isNone7));
                    boolean isNone8 = filterMode == 10307;
                    ItemDates4.add(new CameraSecondItem(1, FVCameraShortcutPop.this.context.getString(2131296501), 2130903075, isNone8));
                    boolean isNone9 = filterMode == 10308;
                    ItemDates4.add(new CameraSecondItem(1, FVCameraShortcutPop.this.context.getString(2131296507), 2130903079, isNone9));
                    boolean isNone10 = filterMode == 10310;
                    ItemDates4.add(new CameraSecondItem(1, FVCameraShortcutPop.this.context.getString(2131296498), 2130903073, isNone10));
                    FVCameraShortcutPopNext cameraShortcutPopNext4 = new FVCameraShortcutPopNext();
                    cameraShortcutPopNext4.init(FVCameraShortcutPop.this.context, ((CameraItem) FVCameraShortcutPop.this.datas.get(position)).f94id, position, ItemDates4);
                    FVCameraShortcutPop.this.showPop(cameraShortcutPopNext4);
                    break;
                case 1:
                    int delayMode = ((Integer) SPUtils.get(FVCameraShortcutPop.this.context, "delay_take_photo_mode", 100011)).intValue();
                    List<CameraSecondItem> ItemDates = new ArrayList<>();
                    boolean isNone = delayMode == 100011;
                    ItemDates.add(new CameraSecondItem(2131296575, 1, isNone));
                    boolean isNone2 = delayMode == 100012;
                    ItemDates.add(new CameraSecondItem(2130903157, 2, isNone2));
                    boolean isNone3 = delayMode == 100013;
                    ItemDates.add(new CameraSecondItem(2130903161, 2, isNone3));
                    boolean isNone11 = delayMode == 10014;
                    ItemDates.add(new CameraSecondItem(2130903153, 2, isNone11));
                    FVCameraShortcutPopNext cameraShortcutPopNext = new FVCameraShortcutPopNext();
                    cameraShortcutPopNext.init(FVCameraShortcutPop.this.context, ((CameraItem) FVCameraShortcutPop.this.datas.get(position)).f94id, position, ItemDates);
                    FVCameraShortcutPop.this.showPop(cameraShortcutPopNext);
                    break;
                case 2:
                    Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                    MoveTimelapseUtil.getInstance();
                    if (MoveTimelapseUtil.getCameraFvShareSleep() != 1 || !isConnected.booleanValue()) {
                        if (Util.isPovReverPano(FVCameraShortcutPop.this.context)) {
                            int fsMode = ((Integer) SPUtils.get(FVCameraShortcutPop.this.context, "full_shot", 10024)).intValue();
                            List<CameraSecondItem> ItemDates2 = new ArrayList<>();
                            boolean isNone12 = fsMode == 10024;
                            ItemDates2.add(new CameraSecondItem(2131296537, 1, isNone12));
                            boolean isNone13 = fsMode == 10025;
                            ItemDates2.add(new CameraSecondItem(2130903102, 2, isNone13));
                            boolean isNone14 = fsMode == 10026;
                            ItemDates2.add(new CameraSecondItem(2130903105, 2, isNone14));
                            boolean isNone15 = fsMode == 10027;
                            ItemDates2.add(new CameraSecondItem(2130903108, 2, isNone15));
                            boolean isNone16 = fsMode == 10028;
                            ItemDates2.add(new CameraSecondItem(2130903110, 2, isNone16));
                            FVCameraShortcutPopNext cameraShortcutPopNext2 = new FVCameraShortcutPopNext();
                            cameraShortcutPopNext2.init(FVCameraShortcutPop.this.context, ((CameraItem) FVCameraShortcutPop.this.datas.get(position)).f94id, position, ItemDates2);
                            FVCameraShortcutPop.this.showPop(cameraShortcutPopNext2);
                        }
                    } else {
                        EventBusUtil.sendEvent(new Event(153));
                    }
                    break;
                case 3:
                    int leMode = ((Integer) SPUtils.get(FVCameraShortcutPop.this.context, "long_exposure_mode", 106205)).intValue();
                    List<CameraSecondItem> ItemDates3 = new ArrayList<>();
                    boolean isNone17 = leMode == 106205;
                    ItemDates3.add(new CameraSecondItem(2131296537, 1, isNone17));
                    boolean isNone18 = leMode == 106206;
                    ItemDates3.add(new CameraSecondItem(2131296552, 1, isNone18));
                    FVCameraShortcutPopNext cameraShortcutPopNext3 = new FVCameraShortcutPopNext();
                    cameraShortcutPopNext3.init(FVCameraShortcutPop.this.context, ((CameraItem) FVCameraShortcutPop.this.datas.get(position)).f94id, position, ItemDates3);
                    FVCameraShortcutPop.this.showPop(cameraShortcutPopNext3);
                    break;
                case 6:
                    int wbMode = ((Integer) SPUtils.get(FVCameraShortcutPop.this.context, "wb_mode", 10019)).intValue();
                    List<CameraSecondItem> ItemDates7 = new ArrayList<>();
                    boolean isNone19 = wbMode == 10019;
                    ItemDates7.add(new CameraSecondItem(2131296647, 1, isNone19));
                    boolean isNone20 = wbMode == 10020;
                    ItemDates7.add(new CameraSecondItem(2131296651, 1, isNone20));
                    boolean isNone21 = wbMode == 10021;
                    ItemDates7.add(new CameraSecondItem(2131296650, 1, isNone21));
                    boolean isNone22 = wbMode == 10022;
                    ItemDates7.add(new CameraSecondItem(2131296648, 1, isNone22));
                    boolean isNone23 = wbMode == 10023;
                    ItemDates7.add(new CameraSecondItem(2131296649, 1, isNone23));
                    FVCameraShortcutPopNext cameraShortcutPopNext7 = new FVCameraShortcutPopNext();
                    cameraShortcutPopNext7.init(FVCameraShortcutPop.this.context, ((CameraItem) FVCameraShortcutPop.this.datas.get(position)).f94id, position, ItemDates7);
                    FVCameraShortcutPop.this.showPop(cameraShortcutPopNext7);
                    break;
                case 7:
                    int gridMode = ((Integer) SPUtils.get(FVCameraShortcutPop.this.context, "griding_mode", 10015)).intValue();
                    List<CameraSecondItem> ItemDates8 = new ArrayList<>();
                    boolean isNone24 = gridMode == 10015;
                    ItemDates8.add(new CameraSecondItem(2131296537, 1, isNone24));
                    boolean isNone25 = gridMode == 10017;
                    ItemDates8.add(new CameraSecondItem(2131296535, 1, isNone25));
                    boolean isNone26 = gridMode == 10018;
                    ItemDates8.add(new CameraSecondItem(2131296536, 1, isNone26));
                    boolean isNone27 = gridMode == 10016;
                    ItemDates8.add(new CameraSecondItem(2131296534, 1, isNone27));
                    FVCameraShortcutPopNext cameraShortcutPopNext8 = new FVCameraShortcutPopNext();
                    cameraShortcutPopNext8.init(FVCameraShortcutPop.this.context, ((CameraItem) FVCameraShortcutPop.this.datas.get(position)).f94id, position, ItemDates8);
                    FVCameraShortcutPop.this.showPop(cameraShortcutPopNext8);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPop(FVCameraShortcutPopNext shortcutPopNext) {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        this.popupWindow = new PopupWindow(shortcutPopNext.getView(), height, height, true);
        shortcutPopNext.setPop(this.popupWindow, shortcutPopNext);
        this.popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.popupWindow.setOutsideTouchable(true);
        this.popupWindow.setAnimationStyle(2131427749);
        this.popupWindow.setOnDismissListener(new C09526(shortcutPopNext));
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

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPop$6 */
    class C09526 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVCameraShortcutPopNext val$shortcutPopNext;

        C09526(FVCameraShortcutPopNext fVCameraShortcutPopNext) {
            this.val$shortcutPopNext = fVCameraShortcutPopNext;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            CameraUtils.setFrameLayerNumber(0);
            this.val$shortcutPopNext.unRegisterListener();
            EventBus.getDefault().unregister(this.val$shortcutPopNext);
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
                if (this.pop != null) {
                    this.pop.dismiss();
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVCameraShortcutPop" + CameraUtils.getFrameLayerNumber());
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
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVCameraShortcutPop");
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
        if (pos == 4 || pos == 5 || pos == 8 || pos == 9) {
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
                if (cameraLevel == 2) {
                    if (this.stirPosition == 0) {
                        this.stirPosition = 1;
                    } else if (this.stirPosition == 3) {
                        this.stirPosition = 5;
                    } else if (this.stirPosition == 4) {
                        this.stirPosition = 2;
                    } else if (this.stirPosition == 8) {
                        this.stirPosition = 7;
                    }
                } else if (this.stirPosition == 0) {
                    this.stirPosition = 1;
                } else if (this.stirPosition == 3) {
                    this.stirPosition = 5;
                } else if (this.stirPosition == 4) {
                    this.stirPosition = 2;
                }
            } else if (this.stirPosition == 3) {
                this.stirPosition = 2;
            } else if (this.stirPosition == 8) {
                this.stirPosition = 7;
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
            if (this.stirPosition > 9) {
                this.stirPosition = 9;
            }
            int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
            if (this.cameraManager.getCameraManagerType() == 2) {
                if (cameraLevel == 2) {
                    if (this.stirPosition == 0) {
                        this.stirPosition = 1;
                    } else if (this.stirPosition == 3) {
                        this.stirPosition = 5;
                    } else if (this.stirPosition == 4) {
                        this.stirPosition = 2;
                    } else if (this.stirPosition == 8) {
                        this.stirPosition = 7;
                    }
                } else if (this.stirPosition == 0) {
                    this.stirPosition = 1;
                } else if (this.stirPosition == 3) {
                    this.stirPosition = 5;
                } else if (this.stirPosition == 4) {
                    this.stirPosition = 2;
                }
            } else if (this.stirPosition == 3) {
                this.stirPosition = 4;
            } else if (this.stirPosition == 8) {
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
                int filterMode = ((Integer) SPUtils.get(this.context, "filter_mode", 10300)).intValue();
                List<CameraSecondItem> ItemDates4 = new ArrayList<>();
                boolean isNone4 = filterMode == 10300;
                ItemDates4.add(new CameraSecondItem(1, this.context.getString(2131296537), 2130903076, isNone4));
                boolean isNone5 = filterMode == 10301;
                ItemDates4.add(new CameraSecondItem(1, this.context.getString(2131296504), 2130903077, isNone5));
                boolean isNone6 = filterMode == 10302;
                ItemDates4.add(new CameraSecondItem(1, this.context.getString(2131296499), 2130903074, isNone6));
                boolean isNone7 = filterMode == 10306;
                ItemDates4.add(new CameraSecondItem(1, this.context.getString(2131296505), 2130903078, isNone7));
                boolean isNone8 = filterMode == 10307;
                ItemDates4.add(new CameraSecondItem(1, this.context.getString(2131296501), 2130903075, isNone8));
                boolean isNone9 = filterMode == 10308;
                ItemDates4.add(new CameraSecondItem(1, this.context.getString(2131296507), 2130903079, isNone9));
                boolean isNone10 = filterMode == 10310;
                ItemDates4.add(new CameraSecondItem(1, this.context.getString(2131296498), 2130903073, isNone10));
                FVCameraShortcutPopNext cameraShortcutPopNext4 = new FVCameraShortcutPopNext();
                cameraShortcutPopNext4.init(this.context, this.datas.get(position).f94id, position, ItemDates4);
                showPop(cameraShortcutPopNext4);
                break;
            case 1:
                int delayMode = ((Integer) SPUtils.get(this.context, "delay_take_photo_mode", 100011)).intValue();
                List<CameraSecondItem> ItemDates = new ArrayList<>();
                boolean isNone = delayMode == 100011;
                ItemDates.add(new CameraSecondItem(2131296575, 1, isNone));
                boolean isNone2 = delayMode == 100012;
                ItemDates.add(new CameraSecondItem(2130903157, 2, isNone2));
                boolean isNone3 = delayMode == 100013;
                ItemDates.add(new CameraSecondItem(2130903161, 2, isNone3));
                boolean isNone11 = delayMode == 10014;
                ItemDates.add(new CameraSecondItem(2130903153, 2, isNone11));
                FVCameraShortcutPopNext cameraShortcutPopNext = new FVCameraShortcutPopNext();
                cameraShortcutPopNext.init(this.context, this.datas.get(position).f94id, position, ItemDates);
                showPop(cameraShortcutPopNext);
                break;
            case 2:
                Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraFvShareSleep() == 1 && isConnected.booleanValue()) {
                    EventBusUtil.sendEvent(new Event(153));
                } else if (Util.isPovReverPano(this.context)) {
                    int fsMode = ((Integer) SPUtils.get(this.context, "full_shot", 10024)).intValue();
                    List<CameraSecondItem> ItemDates2 = new ArrayList<>();
                    boolean isNone12 = fsMode == 10024;
                    ItemDates2.add(new CameraSecondItem(2131296537, 1, isNone12));
                    boolean isNone13 = fsMode == 10025;
                    ItemDates2.add(new CameraSecondItem(2130903102, 2, isNone13));
                    boolean isNone14 = fsMode == 10026;
                    ItemDates2.add(new CameraSecondItem(2130903105, 2, isNone14));
                    boolean isNone15 = fsMode == 10027;
                    ItemDates2.add(new CameraSecondItem(2130903108, 2, isNone15));
                    boolean isNone16 = fsMode == 10028;
                    ItemDates2.add(new CameraSecondItem(2130903110, 2, isNone16));
                    FVCameraShortcutPopNext cameraShortcutPopNext2 = new FVCameraShortcutPopNext();
                    cameraShortcutPopNext2.init(this.context, this.datas.get(position).f94id, position, ItemDates2);
                    showPop(cameraShortcutPopNext2);
                }
                break;
            case 3:
                int leMode = ((Integer) SPUtils.get(this.context, "long_exposure_mode", 106205)).intValue();
                List<CameraSecondItem> ItemDates3 = new ArrayList<>();
                boolean isNone17 = leMode == 106205;
                ItemDates3.add(new CameraSecondItem(2131296537, 1, isNone17));
                boolean isNone18 = leMode == 106206;
                ItemDates3.add(new CameraSecondItem(2131296552, 1, isNone18));
                FVCameraShortcutPopNext cameraShortcutPopNext3 = new FVCameraShortcutPopNext();
                cameraShortcutPopNext3.init(this.context, this.datas.get(position).f94id, position, ItemDates3);
                showPop(cameraShortcutPopNext3);
                break;
            case 4:
                int beautyMode = ((Integer) SPUtils.get(this.context, "beauty_mode", 10401)).intValue();
                if (beautyMode == 10401) {
                    if (this.pop != null) {
                        this.pop.dismiss();
                    }
                    Util.sendIntEventMessge(107733);
                    CameraExclusiveUtils.setBeautyExclusive(this.context, this.cameraManager, true);
                } else {
                    CameraExclusiveUtils.setBeautyExclusive(this.context, this.cameraManager, false);
                }
                this.adapter.notifyDataSetChanged();
                break;
            case 5:
                int hdrMode = ((Integer) SPUtils.get(this.context, "hdr_mode", 106100)).intValue();
                if (hdrMode == 106100) {
                    CameraExclusiveUtils.setHDRExclusive(this.context, this.cameraManager, true);
                } else {
                    CameraExclusiveUtils.setHDRExclusive(this.context, this.cameraManager, false);
                }
                this.adapter.notifyDataSetChanged();
                break;
            case 6:
                int wbMode = ((Integer) SPUtils.get(this.context, "wb_mode", 10019)).intValue();
                List<CameraSecondItem> ItemDates7 = new ArrayList<>();
                boolean isNone19 = wbMode == 10019;
                ItemDates7.add(new CameraSecondItem(2131296647, 1, isNone19));
                boolean isNone20 = wbMode == 10020;
                ItemDates7.add(new CameraSecondItem(2131296651, 1, isNone20));
                boolean isNone21 = wbMode == 10021;
                ItemDates7.add(new CameraSecondItem(2131296650, 1, isNone21));
                boolean isNone22 = wbMode == 10022;
                ItemDates7.add(new CameraSecondItem(2131296648, 1, isNone22));
                boolean isNone23 = wbMode == 10023;
                ItemDates7.add(new CameraSecondItem(2131296649, 1, isNone23));
                FVCameraShortcutPopNext cameraShortcutPopNext7 = new FVCameraShortcutPopNext();
                cameraShortcutPopNext7.init(this.context, this.datas.get(position).f94id, position, ItemDates7);
                showPop(cameraShortcutPopNext7);
                break;
            case 7:
                int gridMode = ((Integer) SPUtils.get(this.context, "griding_mode", 10015)).intValue();
                List<CameraSecondItem> ItemDates8 = new ArrayList<>();
                boolean isNone24 = gridMode == 10015;
                ItemDates8.add(new CameraSecondItem(2131296537, 1, isNone24));
                boolean isNone25 = gridMode == 10017;
                ItemDates8.add(new CameraSecondItem(2131296535, 1, isNone25));
                boolean isNone26 = gridMode == 10018;
                ItemDates8.add(new CameraSecondItem(2131296536, 1, isNone26));
                boolean isNone27 = gridMode == 10016;
                ItemDates8.add(new CameraSecondItem(2131296534, 1, isNone27));
                FVCameraShortcutPopNext cameraShortcutPopNext8 = new FVCameraShortcutPopNext();
                cameraShortcutPopNext8.init(this.context, this.datas.get(position).f94id, position, ItemDates8);
                showPop(cameraShortcutPopNext8);
                break;
            case 8:
                int cameraHandModel = ((Integer) SPUtils.get(this.context, "label_camera_hand_model", 107212)).intValue();
                if (cameraHandModel == 107212) {
                    CameraExclusiveUtils.setCamHandModelExclusive(this.context, this.cameraManager, true);
                } else {
                    CameraExclusiveUtils.setCamHandModelExclusive(this.context, this.cameraManager, false);
                }
                this.adapter.notifyDataSetChanged();
                break;
            case 9:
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

    private class CameraItem {
        public Class cls;
        public int flag;

        /* JADX INFO: renamed from: id */
        public int f94id;

        public CameraItem(int _id, int _flag, Class _cs) {
            this.f94id = _id;
            this.flag = _flag;
            this.cls = _cs;
        }
    }

    public class CameraSettingAdapter extends BaseAdapter {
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

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                this.holder = new ViewHolder(this, null);
                convertView = this.layoutInflater.inflate(2130968744, (ViewGroup) null);
                this.holder.textView = (TextView) convertView.findViewById(2131755026);
                this.holder.textView2 = (TextView) convertView.findViewById(2131755027);
                this.holder.switchButton = (SwitchButton) convertView.findViewById(2131756011);
                this.holder.layout_camera_item_relative = (LinearLayout) convertView.findViewById(2131756073);
                this.holder.layout_camera_item2_relative = (LinearLayout) convertView.findViewById(2131756075);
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
                this.holder.textView.setText(item.f94id);
                this.holder.textView2.setText(item.f94id);
                if (item.flag == 0) {
                    this.holder.layout_camera_item_relative.setVisibility(0);
                    this.holder.layout_camera_item2_relative.setVisibility(8);
                    if (FVCameraShortcutPop.this.cameraManager.getCameraManagerType() == 2 && position == 0) {
                        this.holder.layout_camera_item_relative_all.setVisibility(8);
                    }
                    if (position == 3) {
                        this.holder.layout_camera_item_relative_all.setVisibility(8);
                    }
                    if (FVCameraShortcutPop.this.stirUpDown) {
                        if (position == FVCameraShortcutPop.this.stirPosition) {
                            this.holder.layout_camera_item_relative_all.setBackgroundColor(this.context.getResources().getColor(2131623962));
                        } else {
                            this.holder.layout_camera_item_relative_all.setBackgroundColor(this.context.getResources().getColor(2131624115));
                        }
                    }
                } else if (item.flag == 2) {
                    this.holder.layout_camera_item_relative.setVisibility(8);
                    this.holder.layout_camera_item2_relative.setVisibility(0);
                    int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
                    if (FVCameraShortcutPop.this.cameraManager.getCameraManagerType() == 2) {
                        if (position == 4) {
                            this.holder.layout_camera_item_relative_all.setVisibility(8);
                        }
                        if (position == 8) {
                            if (cameraLevel == 2) {
                                this.holder.layout_camera_item_relative_all.setVisibility(8);
                            } else {
                                this.holder.layout_camera_item_relative_all.setVisibility(0);
                            }
                        }
                    } else if (position == 8) {
                        this.holder.layout_camera_item_relative_all.setVisibility(8);
                    }
                    if (FVCameraShortcutPop.this.stirUpDown) {
                        if (position == FVCameraShortcutPop.this.stirPosition) {
                            this.holder.layout_camera_item_relative_all.setBackgroundColor(this.context.getResources().getColor(2131623962));
                        } else {
                            this.holder.layout_camera_item_relative_all.setBackgroundColor(this.context.getResources().getColor(2131624115));
                        }
                    }
                    int beautyMode = ((Integer) SPUtils.get(this.context, "beauty_mode", 10401)).intValue();
                    int hdrMode = ((Integer) SPUtils.get(this.context, "hdr_mode", 106100)).intValue();
                    int cameraHandModel = ((Integer) SPUtils.get(this.context, "label_camera_hand_model", 107212)).intValue();
                    int cameraGradienter = ((Integer) SPUtils.get(this.context, "label_gradienter", 107772)).intValue();
                    if (position == 4) {
                        if (beautyMode == 10401) {
                            if (this.holder.switchButton.isChecked()) {
                                this.holder.switchButton.setChecked(false);
                            }
                        } else if (!this.holder.switchButton.isChecked()) {
                            this.holder.switchButton.setChecked(true);
                        }
                    } else if (position == 5) {
                        if (hdrMode == 106100) {
                            if (this.holder.switchButton.isChecked()) {
                                this.holder.switchButton.setChecked(false);
                            }
                        } else if (!this.holder.switchButton.isChecked()) {
                            this.holder.switchButton.setChecked(true);
                        }
                    } else if (position == 8) {
                        if (cameraHandModel == 107212) {
                            if (this.holder.switchButton.isChecked()) {
                                this.holder.switchButton.setChecked(false);
                            }
                        } else if (!this.holder.switchButton.isChecked()) {
                            this.holder.switchButton.setChecked(true);
                        }
                    } else if (position == 9) {
                        if (cameraGradienter == 107772) {
                            if (this.holder.switchButton.isChecked()) {
                                this.holder.switchButton.setChecked(false);
                            }
                        } else if (!this.holder.switchButton.isChecked()) {
                            this.holder.switchButton.setChecked(true);
                        }
                    }
                    this.holder.switchButton.setOnCheckedChangeListener(new C09531(position));
                }
            }
            return convertView;
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPop$CameraSettingAdapter$1 */
        class C09531 implements CompoundButton.OnCheckedChangeListener {
            final /* synthetic */ int val$position;

            C09531(int i) {
                this.val$position = i;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                if (isChecked) {
                    if (this.val$position == 5) {
                        CameraExclusiveUtils.setHDRExclusive(CameraSettingAdapter.this.context, FVCameraShortcutPop.this.cameraManager, true);
                        CameraSettingAdapter.this.notifyDataSetChanged();
                        return;
                    }
                    if (this.val$position == 4) {
                        if (FVCameraShortcutPop.this.pop != null) {
                            FVCameraShortcutPop.this.pop.dismiss();
                        }
                        Util.sendIntEventMessge(107733);
                        CameraExclusiveUtils.setBeautyExclusive(CameraSettingAdapter.this.context, FVCameraShortcutPop.this.cameraManager, true);
                        CameraSettingAdapter.this.notifyDataSetChanged();
                        return;
                    }
                    if (this.val$position == 8) {
                        Log.e("-----------", "------- 555 -- Checked Yes ------");
                        CameraExclusiveUtils.setCamHandModelExclusive(CameraSettingAdapter.this.context, FVCameraShortcutPop.this.cameraManager, true);
                        CameraSettingAdapter.this.notifyDataSetChanged();
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            Util.sendIntEventMessge(107742);
                        }
                        if (FVCameraShortcutPop.this.pop != null) {
                            FVCameraShortcutPop.this.pop.dismiss();
                            return;
                        }
                        return;
                    }
                    if (this.val$position == 9) {
                        Log.e("---------------", "----------  7898  9999 8878  水平仪打开  水平仪打开  --------");
                        SPUtils.put(CameraSettingAdapter.this.context, "label_gradienter", 107773);
                        Util.sendIntEventMessge(107774);
                        return;
                    }
                    return;
                }
                if (this.val$position == 5) {
                    CameraExclusiveUtils.setHDRExclusive(CameraSettingAdapter.this.context, FVCameraShortcutPop.this.cameraManager, false);
                    return;
                }
                if (this.val$position == 4) {
                    CameraExclusiveUtils.setBeautyExclusive(CameraSettingAdapter.this.context, FVCameraShortcutPop.this.cameraManager, false);
                    int wbMode = ((Integer) SPUtils.get(CameraSettingAdapter.this.context, "wb_mode", 10019)).intValue();
                    if (wbMode != 10019) {
                        new Handler().postDelayed(new AnonymousClass1(), 1000L);
                        return;
                    }
                    return;
                }
                if (this.val$position == 8) {
                    Log.e("-----------", "------- 555 -- Checked No ------");
                    CameraExclusiveUtils.setCamHandModelExclusive(CameraSettingAdapter.this.context, FVCameraShortcutPop.this.cameraManager, false);
                } else if (this.val$position == 9) {
                    Log.e("---------------", "----------  7898  9999 8878  水平仪关闭  水平仪关闭  --------");
                    SPUtils.put(CameraSettingAdapter.this.context, "label_gradienter", 107772);
                    Util.sendIntEventMessge(107775);
                }
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPop$CameraSettingAdapter$1$1, reason: invalid class name */
            class AnonymousClass1 implements Runnable {
                AnonymousClass1() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    Util.sendIntEventMessge(10010);
                }
            }
        }

        private class ViewHolder {
            LinearLayout layout_camera_item2_relative;
            LinearLayout layout_camera_item_relative;
            LinearLayout layout_camera_item_relative_all;
            SwitchButton switchButton;
            TextView textView;
            TextView textView2;

            private ViewHolder() {
            }

            /* synthetic */ ViewHolder(CameraSettingAdapter x0, ViewOnClickListenerC09471 x1) {
                this();
            }
        }
    }
}
