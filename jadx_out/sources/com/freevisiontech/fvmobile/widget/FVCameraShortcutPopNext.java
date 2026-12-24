package com.freevisiontech.fvmobile.widget;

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
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.filterlib.FilterType;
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
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVCameraShortcutPopNext {
    private CameraSettingAdapter adapter;
    private OrientationBroadPopup broad;
    private FVCameraManager cameraManager;
    private Context context;
    private List<CameraSecondItem> datas;
    private int height;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private ListView listview;
    private int mPosition;
    private PopupWindow pop;
    private View view;
    private int selectPosition = -1;
    private int datasSize = 0;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC09585();
    private boolean stirUpDown = false;
    private int stirPosition = -1;

    public void init(Context context, int id, int position, List<CameraSecondItem> datas) {
        this.context = context;
        this.mPosition = position;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968753, (ViewGroup) null);
        TextView title = (TextView) this.view.findViewById(2131755030);
        title.setText(id);
        View btnBack = this.view.findViewById(2131755796);
        btnBack.setVisibility(0);
        btnBack.setOnClickListener(new ViewOnClickListenerC09541());
        this.listview = (ListView) this.view.findViewById(2131756082);
        this.datas = datas;
        initData();
        itemClick();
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC09552());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC09563());
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.datasSize = datas.size();
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            this.stirUpDown = true;
            this.stirPosition = 0;
            if (this.adapter != null) {
                this.adapter.notifyDataSetChanged();
            }
            new Handler().postDelayed(new RunnableC09574(), 200L);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext$1 */
    class ViewOnClickListenerC09541 implements View.OnClickListener {
        ViewOnClickListenerC09541() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraShortcutPopNext.this.pop != null) {
                FVCameraShortcutPopNext.this.pop.dismiss();
                Util.sendIntEventMessge(10007);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext$2 */
    class ViewOnClickListenerC09552 implements View.OnClickListener {
        ViewOnClickListenerC09552() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraShortcutPopNext.this.pop != null) {
                FVCameraShortcutPopNext.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext$3 */
    class ViewOnClickListenerC09563 implements View.OnClickListener {
        ViewOnClickListenerC09563() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraShortcutPopNext.this.pop != null) {
                FVCameraShortcutPopNext.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext$4 */
    class RunnableC09574 implements Runnable {
        RunnableC09574() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVCameraShortcutPopNext.this.pop != null && CameraUtils.getFrameLayerNumber() == 2 && FVCameraShortcutPopNext.this.adapter != null) {
                BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
            }
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVCameraShortcutPopNext x0, ViewOnClickListenerC09541 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVCameraShortcutPopNext.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVCameraShortcutPopNext.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVCameraShortcutPopNext.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVCameraShortcutPopNext.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext$5 */
    class HandlerC09585 extends Handler {
        HandlerC09585() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVCameraShortcutPopNext.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVCameraShortcutPopNext.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVCameraShortcutPopNext.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVCameraShortcutPopNext.this.setHorUiNinety270();
                    break;
                case 50:
                    int position = msg.arg1;
                    FVCameraShortcutPopNext.this.listview.smoothScrollToPositionFromTop(position, 0);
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

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext$6 */
    class C09596 implements AdapterView.OnItemClickListener {
        C09596() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            if (FVCameraShortcutPopNext.this.selectPosition != position) {
                int visiblePosition = FVCameraShortcutPopNext.this.listview.getFirstVisiblePosition();
                ViewHolder holder = (ViewHolder) view.getTag();
                holder.btnSelect.setVisibility(0);
                View childAt = FVCameraShortcutPopNext.this.listview.getChildAt(FVCameraShortcutPopNext.this.selectPosition - visiblePosition);
                if (childAt != null) {
                    ViewHolder holder2 = (ViewHolder) childAt.getTag();
                    holder2.btnSelect.setVisibility(8);
                }
                if (FVCameraShortcutPopNext.this.selectPosition != -1) {
                    ((CameraSecondItem) FVCameraShortcutPopNext.this.datas.get(FVCameraShortcutPopNext.this.selectPosition)).isItemSelect = false;
                }
                ((CameraSecondItem) FVCameraShortcutPopNext.this.datas.get(position)).isItemSelect = true;
                FVCameraShortcutPopNext.this.selectPosition = position;
                FVCameraShortcutPopNext.this.sendMessageEvent();
            }
        }
    }

    private void itemClick() {
        this.listview.setOnItemClickListener(new C09596());
    }

    private void onClickStirPositionItemCustomKey(View view, int position) {
        int visiblePosition = this.listview.getFirstVisiblePosition();
        ViewHolder holder = (ViewHolder) view.getTag();
        holder.btnSelect.setVisibility(0);
        View childAt = this.listview.getChildAt(this.selectPosition - visiblePosition);
        if (childAt != null) {
            ViewHolder holder2 = (ViewHolder) childAt.getTag();
            holder2.btnSelect.setVisibility(8);
        }
        if (this.selectPosition != -1) {
            this.datas.get(this.selectPosition).isItemSelect = false;
        }
        this.datas.get(position).isItemSelect = true;
        this.selectPosition = position;
        this.myHandler.removeMessages(50);
        Message message = Message.obtain();
        message.what = 50;
        message.arg1 = position;
        this.myHandler.sendMessageDelayed(message, 10L);
    }

    private void onClickStirPositionItem(View view, int position) {
        if (this.selectPosition != position) {
            int visiblePosition = this.listview.getFirstVisiblePosition();
            ViewHolder holder = (ViewHolder) view.getTag();
            holder.btnSelect.setVisibility(0);
            View childAt = this.listview.getChildAt(this.selectPosition - visiblePosition);
            if (childAt != null) {
                ViewHolder holder2 = (ViewHolder) childAt.getTag();
                holder2.btnSelect.setVisibility(8);
            }
            if (this.selectPosition != -1) {
                this.datas.get(this.selectPosition).isItemSelect = false;
            }
            this.datas.get(position).isItemSelect = true;
            this.selectPosition = position;
            sendMessageEvent();
            this.myHandler.removeMessages(50);
            Message message = Message.obtain();
            message.what = 50;
            message.arg1 = position;
            this.myHandler.sendMessageDelayed(message, 10L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendMessageEvent() {
        switch (this.mPosition) {
            case 0:
                if (this.selectPosition == 0) {
                    CameraExclusiveUtils.setFilterExclusive(this.context, this.cameraManager, this.selectPosition);
                    SPUtils.put(this.context, "filter_mode", 10300);
                    int wbMode = ((Integer) SPUtils.get(this.context, "wb_mode", 10019)).intValue();
                    if (wbMode != 10019) {
                        new Handler().postDelayed(new RunnableC09607(), 1000L);
                    }
                } else {
                    CameraExclusiveUtils.setFilterExclusive(this.context, this.cameraManager, this.selectPosition);
                    if (this.selectPosition == 1) {
                        setFilter(FilterType.SEPIA);
                        SPUtils.put(this.context, "filter_mode", 10301);
                    } else if (this.selectPosition == 2) {
                        setFilter(FilterType.GRAYSCALE);
                        SPUtils.put(this.context, "filter_mode", 10302);
                    } else if (this.selectPosition == 3) {
                        setFilter(FilterType.SKETCH);
                        SPUtils.put(this.context, "filter_mode", 10306);
                    } else if (this.selectPosition == 4) {
                        setFilter(FilterType.LOOKUP_AMATORKA);
                        SPUtils.put(this.context, "filter_mode", 10307);
                    } else if (this.selectPosition == 5) {
                        setFilter(FilterType.TONE_CURVE);
                        SPUtils.put(this.context, "filter_mode", 10308);
                    } else if (this.selectPosition == 6) {
                        setFilter(FilterType.EMBOSS);
                        SPUtils.put(this.context, "filter_mode", 10310);
                    }
                }
                break;
            case 1:
                CameraExclusiveUtils.setLapsePhotoExclusive(this.context, this.cameraManager, this.selectPosition);
                if (this.selectPosition == 0) {
                    SPUtils.put(this.context, "delay_take_photo_mode", 100011);
                    Util.sendIntEventMessge(100011);
                    Util.sendIntEventMessge(10031);
                } else if (this.selectPosition == 1) {
                    SPUtils.put(this.context, "delay_take_photo_mode", 100012);
                    Util.sendIntEventMessge(100012);
                    Util.sendIntEventMessge(10030);
                } else if (this.selectPosition == 2) {
                    SPUtils.put(this.context, "delay_take_photo_mode", 100013);
                    Util.sendIntEventMessge(100013);
                    Util.sendIntEventMessge(10030);
                } else {
                    SPUtils.put(this.context, "delay_take_photo_mode", 10014);
                    Util.sendIntEventMessge(10014);
                    Util.sendIntEventMessge(10030);
                }
                break;
            case 2:
                CameraExclusiveUtils.setFullShotExclusive(this.context, this.cameraManager, this.selectPosition);
                if (this.selectPosition == 0) {
                    SPUtils.put(this.context, "full_shot", 10024);
                    Util.sendIntEventMessge(100011);
                    Util.sendIntEventMessge(10056);
                } else if (this.selectPosition == 1) {
                    Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                    MoveTimelapseUtil.getInstance();
                    if (MoveTimelapseUtil.getCameraFvShareSleep() == 1 && isConnected.booleanValue()) {
                        EventBusUtil.sendEvent(new Event(153));
                    } else {
                        SPUtils.put(this.context, "full_shot", 10025);
                        Util.sendIntEventMessge(10025);
                        Util.sendIntEventMessge(10055);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            toastAboutMarkPointCancelTV();
                        }
                    }
                } else if (this.selectPosition == 2) {
                    Boolean isConnected2 = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                    MoveTimelapseUtil.getInstance();
                    if (MoveTimelapseUtil.getCameraFvShareSleep() == 1 && isConnected2.booleanValue()) {
                        EventBusUtil.sendEvent(new Event(153));
                    } else {
                        SPUtils.put(this.context, "full_shot", 10026);
                        Util.sendIntEventMessge(10026);
                        Util.sendIntEventMessge(10055);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            toastAboutMarkPointCancelTV();
                        }
                    }
                } else if (this.selectPosition == 3) {
                    Boolean isConnected3 = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                    MoveTimelapseUtil.getInstance();
                    if (MoveTimelapseUtil.getCameraFvShareSleep() == 1 && isConnected3.booleanValue()) {
                        EventBusUtil.sendEvent(new Event(153));
                    } else {
                        SPUtils.put(this.context, "full_shot", 10027);
                        Util.sendIntEventMessge(10027);
                        Util.sendIntEventMessge(10055);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            toastAboutMarkPointCancelTV();
                        }
                    }
                } else if (this.selectPosition == 4) {
                    Boolean isConnected4 = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                    MoveTimelapseUtil.getInstance();
                    if (MoveTimelapseUtil.getCameraFvShareSleep() == 1 && isConnected4.booleanValue()) {
                        EventBusUtil.sendEvent(new Event(153));
                    } else {
                        SPUtils.put(this.context, "full_shot", 10028);
                        Util.sendIntEventMessge(10028);
                        Util.sendIntEventMessge(10055);
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            toastAboutMarkPointCancelTV();
                        }
                    }
                }
                break;
            case 3:
                CameraExclusiveUtils.setLongExposureExclusive(this.context, this.cameraManager, this.selectPosition);
                if (this.selectPosition == 0) {
                    SPUtils.put(this.context, "long_exposure_mode", 106205);
                    Util.sendIntEventMessge(100011);
                    Util.sendIntEventMessge(106202);
                } else if (this.selectPosition == 1) {
                    SPUtils.put(this.context, "long_exposure_mode", 106206);
                    Util.sendIntEventMessge(106206);
                    Util.sendIntEventMessge(106201);
                } else if (this.selectPosition == 2) {
                    SPUtils.put(this.context, "long_exposure_mode", 106207);
                    Util.sendIntEventMessge(106207);
                    Util.sendIntEventMessge(106201);
                }
                break;
            case 6:
                if (this.selectPosition == 0) {
                    SPUtils.put(this.context, "wb_mode", 10019);
                    setWB("auto");
                } else if (this.selectPosition == 1) {
                    SPUtils.put(this.context, "wb_mode", 10020);
                    setWB("daylight");
                } else if (this.selectPosition == 2) {
                    SPUtils.put(this.context, "wb_mode", 10021);
                    setWB("cloudy-daylight");
                } else if (this.selectPosition == 3) {
                    SPUtils.put(this.context, "wb_mode", 10022);
                    setWB("fluorescent");
                } else if (this.selectPosition == 4) {
                    SPUtils.put(this.context, "wb_mode", 10023);
                    setWB("incandescent");
                }
                break;
            case 7:
                if (this.selectPosition == 0) {
                    Util.sendIntEventMessge(10015);
                    SPUtils.put(this.context, "griding_mode", 10015);
                } else if (this.selectPosition == 1) {
                    Util.sendIntEventMessge(10017);
                    SPUtils.put(this.context, "griding_mode", 10017);
                } else if (this.selectPosition == 2) {
                    Util.sendIntEventMessge(10018);
                    SPUtils.put(this.context, "griding_mode", 10018);
                } else if (this.selectPosition == 3) {
                    Util.sendIntEventMessge(10016);
                    SPUtils.put(this.context, "griding_mode", 10016);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext$7 */
    class RunnableC09607 implements Runnable {
        RunnableC09607() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Util.sendIntEventMessge(10010);
        }
    }

    private void toastAboutMarkPointCancelTV() {
        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getMarkPointUIIsVisible()) {
            EventBusUtil.sendEvent(new Event(145));
        }
    }

    public void setPop(PopupWindow pop, FVCameraShortcutPopNext shortcutPopNext) {
        if (CameraUtils.getCurrentPageIndex() == 2) {
            BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
        }
        CameraUtils.setFrameLayerNumber(2);
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C09618(shortcutPopNext));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext$8 */
    class C09618 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVCameraShortcutPopNext val$shortcutPopNext;

        C09618(FVCameraShortcutPopNext fVCameraShortcutPopNext) {
            this.val$shortcutPopNext = fVCameraShortcutPopNext;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (FVCameraShortcutPopNext.this.broad != null) {
                FVCameraShortcutPopNext.this.context.unregisterReceiver(FVCameraShortcutPopNext.this.broad);
            }
            if (EventBus.getDefault().isRegistered(this.val$shortcutPopNext)) {
                EventBus.getDefault().unregister(this.val$shortcutPopNext);
            }
            CameraUtils.setFrameLayerNumber(0);
            Boolean connected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
            if (connected.booleanValue() && CameraUtils.getCurrentPageIndex() == 2) {
                BleByteUtil.setPTZParameters((byte) 71, (byte) 0);
            }
        }
    }

    public void unRegisterListener() {
        if (this.broad != null) {
            this.context.unregisterReceiver(this.broad);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106900:
                if (this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                }
                break;
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                }
                break;
            case 107702:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                onClickStirPositionItem(this.listview.getChildAt(this.stirPosition - this.listview.getFirstVisiblePosition()), this.stirPosition);
                break;
            case 107704:
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVCameraShortcutPopNext" + CameraUtils.getFrameLayerNumber());
                if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
                    this.pop.dismiss();
                    Util.sendIntEventMessge(10007);
                    break;
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
            case 107754:
                int wbMode = ((Integer) SPUtils.get(this.context, "wb_mode", 10019)).intValue();
                if (wbMode == 10019) {
                    onClickStirPositionItemCustomKey(this.listview.getChildAt(0), 0);
                } else if (wbMode == 10020) {
                    onClickStirPositionItemCustomKey(this.listview.getChildAt(1), 1);
                } else if (wbMode == 10021) {
                    onClickStirPositionItemCustomKey(this.listview.getChildAt(2), 2);
                } else if (wbMode == 10022) {
                    onClickStirPositionItemCustomKey(this.listview.getChildAt(3), 3);
                } else if (wbMode == 10023) {
                    onClickStirPositionItemCustomKey(this.listview.getChildAt(4), 4);
                }
                break;
            case 107757:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                    FM210labelCameraStirUp();
                }
                break;
            case 107758:
                if (CameraUtils.getFrameLayerNumber() == 2) {
                    FM210labelCameraStirDown();
                }
                break;
        }
    }

    private void FM210labelCameraStirUp() {
        if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
            this.stirUpDown = true;
            this.stirPosition--;
            if (this.stirPosition < 0) {
                this.stirPosition = 0;
            }
            if (this.adapter != null) {
                this.adapter.notifyDataSetChanged();
            }
            this.listview.setSelectionFromTop(this.stirPosition, 0);
            Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上 " + this.stirPosition);
        }
    }

    private void FM210labelCameraStirDown() {
        if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
            this.stirUpDown = true;
            this.stirPosition++;
            if (this.stirPosition > this.datasSize - 1) {
                this.stirPosition = this.datasSize - 1;
            }
            if (this.adapter != null) {
                this.adapter.notifyDataSetChanged();
            }
            this.listview.setSelectionFromTop(this.stirPosition, 0);
            Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向下   向下   向下" + this.stirPosition);
        }
    }

    public View getView() {
        return this.view;
    }

    private void initData() {
        if (this.datas != null) {
            this.adapter = new CameraSettingAdapter(this, null);
            this.listview.setAdapter((ListAdapter) this.adapter);
        }
    }

    private class CameraSettingAdapter extends BaseAdapter {
        private CameraSettingAdapter() {
        }

        /* synthetic */ CameraSettingAdapter(FVCameraShortcutPopNext x0, ViewOnClickListenerC09541 x1) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return FVCameraShortcutPopNext.this.datas.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return FVCameraShortcutPopNext.this.datas.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder holder;
            ViewHolder holder2;
            CameraSecondItem cameraItem = (CameraSecondItem) FVCameraShortcutPopNext.this.datas.get(position);
            if (cameraItem.type == 0) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(FVCameraShortcutPopNext.this.context).inflate(2130968749, (ViewGroup) null);
                    holder2 = new ViewHolder(FVCameraShortcutPopNext.this, null);
                    convertView.setTag(holder2);
                } else {
                    holder2 = (ViewHolder) convertView.getTag();
                }
                RelativeLayout layout_camera_second_item_relative = (RelativeLayout) convertView.findViewById(2131756080);
                layout_camera_second_item_relative.setBackgroundColor(FVCameraShortcutPopNext.this.context.getResources().getColor(2131624013));
                if (FVCameraShortcutPopNext.this.stirUpDown && position == FVCameraShortcutPopNext.this.stirPosition) {
                    layout_camera_second_item_relative.setBackgroundColor(FVCameraShortcutPopNext.this.context.getResources().getColor(2131623962));
                }
                if (cameraItem.ItemType == 1) {
                    holder2.textView = (TextView) convertView.findViewById(2131755026);
                    holder2.textView.setText(cameraItem.itemID);
                    holder2.textView.setVisibility(0);
                } else {
                    holder2.image = (ImageView) convertView.findViewById(2131755144);
                    holder2.image.setImageResource(cameraItem.itemID);
                    holder2.image.setVisibility(0);
                }
                holder2.btnSelect = (ImageView) convertView.findViewById(2131756081);
                if (cameraItem.isItemSelect) {
                    holder2.btnSelect.setVisibility(0);
                    FVCameraShortcutPopNext.this.selectPosition = position;
                } else {
                    holder2.btnSelect.setVisibility(8);
                }
            } else if (cameraItem.type == 1) {
                if (convertView == null) {
                    convertView = LayoutInflater.from(FVCameraShortcutPopNext.this.context).inflate(2130968750, (ViewGroup) null);
                    holder = new ViewHolder(FVCameraShortcutPopNext.this, null);
                    convertView.setTag(holder);
                } else {
                    holder = (ViewHolder) convertView.getTag();
                }
                RelativeLayout layout_camera_second_item_relative2 = (RelativeLayout) convertView.findViewById(2131756080);
                layout_camera_second_item_relative2.setBackgroundColor(FVCameraShortcutPopNext.this.context.getResources().getColor(2131624013));
                if (FVCameraShortcutPopNext.this.stirUpDown && position == FVCameraShortcutPopNext.this.stirPosition) {
                    layout_camera_second_item_relative2.setBackgroundColor(FVCameraShortcutPopNext.this.context.getResources().getColor(2131623962));
                }
                holder.textView = (TextView) convertView.findViewById(2131755026);
                holder.textView.setText(cameraItem.textID);
                if (Util.isZh(FVCameraShortcutPopNext.this.context)) {
                    holder.textView.setTextSize(1, 14.0f);
                } else {
                    holder.textView.setTextSize(1, 12.0f);
                }
                holder.textView.setVisibility(0);
                holder.image = (ImageView) convertView.findViewById(2131755144);
                holder.image.setImageResource(cameraItem.iconID);
                holder.image.setVisibility(0);
                holder.btnSelect = (ImageView) convertView.findViewById(2131756081);
                if (cameraItem.isItemSelect) {
                    holder.btnSelect.setVisibility(0);
                    FVCameraShortcutPopNext.this.selectPosition = position;
                } else {
                    holder.btnSelect.setVisibility(8);
                }
            }
            return convertView;
        }
    }

    private class ViewHolder {
        private ImageView btnSelect;
        private ImageView image;
        private TextView textView;

        private ViewHolder() {
        }

        /* synthetic */ ViewHolder(FVCameraShortcutPopNext x0, ViewOnClickListenerC09541 x1) {
            this();
        }
    }

    private void setWB(String mode) {
        this.cameraManager.setWhiteBalance(mode);
    }

    private void setFilter(FilterType filterType) {
        this.cameraManager.setFilter(filterType);
    }
}
