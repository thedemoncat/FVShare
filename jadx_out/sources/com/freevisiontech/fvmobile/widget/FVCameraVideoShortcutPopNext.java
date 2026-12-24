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
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.bean.CameraSecondItem;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.utils.ScreenOrientationUtil;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVCameraVideoShortcutPopNext {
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
    Handler myHandler = new HandlerC09745();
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
        btnBack.setOnClickListener(new ViewOnClickListenerC09701());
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC09712());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC09723());
        CameraUtils.setFrameLayerNumber(2);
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
            new Handler().postDelayed(new RunnableC09734(), 200L);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPopNext$1 */
    class ViewOnClickListenerC09701 implements View.OnClickListener {
        ViewOnClickListenerC09701() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraVideoShortcutPopNext.this.pop != null) {
                FVCameraVideoShortcutPopNext.this.pop.dismiss();
                Util.sendIntEventMessge(10008);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPopNext$2 */
    class ViewOnClickListenerC09712 implements View.OnClickListener {
        ViewOnClickListenerC09712() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraVideoShortcutPopNext.this.pop != null) {
                FVCameraVideoShortcutPopNext.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPopNext$3 */
    class ViewOnClickListenerC09723 implements View.OnClickListener {
        ViewOnClickListenerC09723() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraVideoShortcutPopNext.this.pop != null) {
                FVCameraVideoShortcutPopNext.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPopNext$4 */
    class RunnableC09734 implements Runnable {
        RunnableC09734() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVCameraVideoShortcutPopNext.this.pop != null && CameraUtils.getFrameLayerNumber() == 2 && FVCameraVideoShortcutPopNext.this.adapter != null) {
                BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
            }
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVCameraVideoShortcutPopNext x0, ViewOnClickListenerC09701 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVCameraVideoShortcutPopNext.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVCameraVideoShortcutPopNext.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVCameraVideoShortcutPopNext.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVCameraVideoShortcutPopNext.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPopNext$5 */
    class HandlerC09745 extends Handler {
        HandlerC09745() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVCameraVideoShortcutPopNext.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVCameraVideoShortcutPopNext.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVCameraVideoShortcutPopNext.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVCameraVideoShortcutPopNext.this.setHorUiNinety270();
                    break;
                case 50:
                    int position = msg.arg1;
                    FVCameraVideoShortcutPopNext.this.listview.smoothScrollToPositionFromTop(position, 0);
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

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPopNext$6 */
    class C09756 implements AdapterView.OnItemClickListener {
        C09756() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
            if (FVCameraVideoShortcutPopNext.this.selectPosition != position) {
                ViewHolder holder = (ViewHolder) view.getTag();
                holder.btnSelect.setVisibility(0);
                int visiblePosition = FVCameraVideoShortcutPopNext.this.listview.getFirstVisiblePosition();
                View childAt = FVCameraVideoShortcutPopNext.this.listview.getChildAt(FVCameraVideoShortcutPopNext.this.selectPosition - visiblePosition);
                if (childAt != null) {
                    ViewHolder holder2 = (ViewHolder) childAt.getTag();
                    holder2.btnSelect.setVisibility(8);
                }
                if (FVCameraVideoShortcutPopNext.this.selectPosition != -1) {
                    ((CameraSecondItem) FVCameraVideoShortcutPopNext.this.datas.get(FVCameraVideoShortcutPopNext.this.selectPosition)).isItemSelect = false;
                }
                ((CameraSecondItem) FVCameraVideoShortcutPopNext.this.datas.get(position)).isItemSelect = true;
                FVCameraVideoShortcutPopNext.this.selectPosition = position;
                FVCameraVideoShortcutPopNext.this.sendMessageEvent();
            }
        }
    }

    private void itemClick() {
        this.listview.setOnItemClickListener(new C09756());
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
            case 2:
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
            case 3:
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

    public void setPop(PopupWindow pop, FVCameraVideoShortcutPopNext videoShortcutPopNext) {
        if (CameraUtils.getCurrentPageIndex() == 2) {
            BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
        }
        CameraUtils.setFrameLayerNumber(2);
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C09767(videoShortcutPopNext));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraVideoShortcutPopNext$7 */
    class C09767 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVCameraVideoShortcutPopNext val$videoShortcutPopNext;

        C09767(FVCameraVideoShortcutPopNext fVCameraVideoShortcutPopNext) {
            this.val$videoShortcutPopNext = fVCameraVideoShortcutPopNext;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (FVCameraVideoShortcutPopNext.this.broad != null) {
                FVCameraVideoShortcutPopNext.this.context.unregisterReceiver(FVCameraVideoShortcutPopNext.this.broad);
            }
            if (EventBus.getDefault().isRegistered(this.val$videoShortcutPopNext)) {
                EventBus.getDefault().unregister(this.val$videoShortcutPopNext);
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

    public View getView() {
        return this.view;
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
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVCameraVideoShortcutPopNext" + CameraUtils.getFrameLayerNumber());
                if (CameraUtils.getFrameLayerNumber() == 2 && this.pop != null) {
                    this.pop.dismiss();
                    Util.sendIntEventMessge(10008);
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

    private void initData() {
        if (this.datas != null) {
            this.adapter = new CameraSettingAdapter(this, null);
            this.listview.setAdapter((ListAdapter) this.adapter);
        }
    }

    private class CameraSettingAdapter extends BaseAdapter {
        private CameraSettingAdapter() {
        }

        /* synthetic */ CameraSettingAdapter(FVCameraVideoShortcutPopNext x0, ViewOnClickListenerC09701 x1) {
            this();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return FVCameraVideoShortcutPopNext.this.datas.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int position) {
            return FVCameraVideoShortcutPopNext.this.datas.get(position);
        }

        @Override // android.widget.Adapter
        public long getItemId(int position) {
            return position;
        }

        @Override // android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            ViewHolder holder;
            CameraSecondItem cameraItem = (CameraSecondItem) FVCameraVideoShortcutPopNext.this.datas.get(position);
            if (convertView == null) {
                convertView = LayoutInflater.from(FVCameraVideoShortcutPopNext.this.context).inflate(2130968749, (ViewGroup) null);
                holder = new ViewHolder(FVCameraVideoShortcutPopNext.this, null);
                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }
            RelativeLayout layout_camera_second_item_relative = (RelativeLayout) convertView.findViewById(2131756080);
            layout_camera_second_item_relative.setBackgroundColor(FVCameraVideoShortcutPopNext.this.context.getResources().getColor(2131624013));
            if (FVCameraVideoShortcutPopNext.this.stirUpDown && position == FVCameraVideoShortcutPopNext.this.stirPosition) {
                layout_camera_second_item_relative.setBackgroundColor(FVCameraVideoShortcutPopNext.this.context.getResources().getColor(2131623962));
            }
            if (cameraItem.ItemType == 1) {
                holder.textView = (TextView) convertView.findViewById(2131755026);
                holder.textView.setText(cameraItem.itemID);
                holder.textView.setVisibility(0);
            } else {
                holder.image = (ImageView) convertView.findViewById(2131755144);
                holder.image.setImageResource(cameraItem.itemID);
                holder.image.setVisibility(0);
            }
            holder.btnSelect = (ImageView) convertView.findViewById(2131756081);
            if (cameraItem.isItemSelect) {
                holder.btnSelect.setVisibility(0);
                FVCameraVideoShortcutPopNext.this.selectPosition = position;
            } else {
                holder.btnSelect.setVisibility(8);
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

        /* synthetic */ ViewHolder(FVCameraVideoShortcutPopNext x0, ViewOnClickListenerC09701 x1) {
            this();
        }
    }

    private void setWB(String mode) {
        this.cameraManager.setWhiteBalance(mode);
    }
}
