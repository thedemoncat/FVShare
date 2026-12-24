package com.freevisiontech.fvmobile.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.os.Handler;
import android.os.Message;
import android.support.v7.widget.LinearLayoutManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockWT;
import com.freevisiontech.fvmobile.widget.scale.hitch.HorizontalScaleScrollViewHitchCockMf;
import com.freevisiontech.fvmobile.widget.scale.hitch.HorizontalScaleScrollViewHitchCockMfToAf;
import com.freevisiontech.fvmobile.widget.scale.hitch.HorizontalScaleScrollViewHitchCockWT;
import com.freevisiontech.utils.ScreenOrientationUtil;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVHitchCockEndPlaceLegacyPop implements View.OnClickListener {
    private BaseRVAdapter adapter;
    private OrientationBroadPopup broad;
    ImageView btnClose;
    TextView btnStandard;
    private TextView btnTitleText;
    private FVCameraManager cameraManager;
    private Context context;
    int curScrollScaleMf;
    int curScrollScaleMfOld;
    int curScrollScaleWT;
    int curScrollScaleWTOld;
    private int height;
    private LinearLayout horizontalScaleMf_linear;
    private HorizontalScaleScrollViewHitchCockWT horizontalScaleScrollViewHitchCockWT;
    private TextView horizontal_scale_mf_text_af;
    private TextView horizontal_scale_mf_text_mf;
    private TextView horizontal_scale_mf_textview;
    private LinearLayoutManager layoutManager;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private RelativeLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private ArrayList<String> list;
    private View parentView;
    private PopupWindow pop;
    private HorizontalScaleScrollViewHitchCockMf scaleScrollViewHitchCockMf;
    private HorizontalScaleScrollViewHitchCockMfToAf scaleScrollViewHitchCockMfToAf;
    private View view;
    private boolean isConnected = false;
    private boolean isBacked = false;
    private boolean isOutOfRange = false;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC09833();
    boolean startFirstMF = false;
    boolean startFirstMFToAF = false;
    boolean startFirstWT = false;

    public void init(Context context, View parentView, boolean isBacked) {
        this.context = context;
        this.parentView = parentView;
        this.isBacked = isBacked;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968762, (ViewGroup) null);
        this.btnClose = (ImageView) this.view.findViewById(2131756070);
        this.btnStandard = (TextView) this.view.findViewById(2131756106);
        this.btnTitleText = (TextView) this.view.findViewById(2131756102);
        this.horizontal_scale_mf_text_af = (TextView) this.view.findViewById(2131756110);
        this.horizontal_scale_mf_text_mf = (TextView) this.view.findViewById(2131756111);
        this.horizontalScaleMf_linear = (LinearLayout) this.view.findViewById(2131756115);
        this.height = Util.dip2px(context, 290.0f);
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (RelativeLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        int topRange = ((Util.getDeviceSize(context).y - Util.dip2px(context, 290.0f)) / 2) - Util.dip2px(context, 10.0f);
        int iDip2px = (Util.getDeviceSize(context).x - Util.dip2px(context, 290.0f)) / 2;
        LinearLayout.LayoutParams lpsScale = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        lpsScale.setMargins(17, topRange, 0, 0);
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC09811());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC09822());
        CameraUtils.setMoveTimelapseIng(true);
        CameraUtils.setIsHitchCockRecordUI(true);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceLegacyPop$1 */
    class ViewOnClickListenerC09811 implements View.OnClickListener {
        ViewOnClickListenerC09811() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVHitchCockEndPlaceLegacyPop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceLegacyPop$2 */
    class ViewOnClickListenerC09822 implements View.OnClickListener {
        ViewOnClickListenerC09822() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVHitchCockEndPlaceLegacyPop.this.pop != null) {
            }
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVHitchCockEndPlaceLegacyPop x0, ViewOnClickListenerC09811 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVHitchCockEndPlaceLegacyPop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVHitchCockEndPlaceLegacyPop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVHitchCockEndPlaceLegacyPop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVHitchCockEndPlaceLegacyPop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceLegacyPop$3 */
    class HandlerC09833 extends Handler {
        HandlerC09833() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    FVHitchCockEndPlaceLegacyPop.this.setHorUiZero();
                    break;
                case 11:
                    FVHitchCockEndPlaceLegacyPop.this.setHorUiNinety();
                    break;
                case 12:
                    FVHitchCockEndPlaceLegacyPop.this.setHorUiZero180();
                    break;
                case 13:
                    FVHitchCockEndPlaceLegacyPop.this.setHorUiNinety270();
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
    }

    private void initListener() {
        this.startFirstMF = false;
        this.startFirstMFToAF = false;
        this.startFirstWT = false;
        this.btnClose.setOnClickListener(this);
        this.btnStandard.setOnClickListener(this);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        this.curScrollScaleMfOld = 0;
        this.curScrollScaleMf = 0;
        this.horizontal_scale_mf_textview = (TextView) this.view.findViewById(2131755705);
        this.curScrollScaleWTOld = 0;
        this.curScrollScaleWT = 0;
        this.horizontalScaleScrollViewHitchCockWT = (HorizontalScaleScrollViewHitchCockWT) this.view.findViewById(2131756103);
        this.horizontalScaleScrollViewHitchCockWT.setOnScrollListener(new C09844());
        new Handler().postDelayed(new RunnableC09855(), 200L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceLegacyPop$4 */
    class C09844 implements BaseScaleViewHitchCockWT.OnScrollListener {
        C09844() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockWT.OnScrollListener
        public void onScaleScroll(int scale) {
            if (FVHitchCockEndPlaceLegacyPop.this.startFirstWT) {
                double sca = scale;
                FVHitchCockEndPlaceLegacyPop.this.curScrollScaleWT = (int) sca;
                if (FVHitchCockEndPlaceLegacyPop.this.curScrollScaleWTOld != FVHitchCockEndPlaceLegacyPop.this.curScrollScaleWT) {
                    float pro = (float) (((sca / 10.0d) / 2.0d) + 1.0d);
                    Log.e("---------------", "--------  mCountScale 9990 WT  WT sc sc sc ------  scale:   scale:   scale:  scale:" + scale + "  pro:" + pro);
                    FVHitchCockEndPlaceLegacyPop.this.cameraManager.setZoom(pro);
                    CameraUtils.setHitchCockEndPlaceWT(pro);
                }
                FVHitchCockEndPlaceLegacyPop.this.curScrollScaleWTOld = FVHitchCockEndPlaceLegacyPop.this.curScrollScaleWT;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceLegacyPop$5 */
    class RunnableC09855 implements Runnable {
        RunnableC09855() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVHitchCockEndPlaceLegacyPop.this.startFirstWT = true;
            double scaleWT = (CameraUtils.getHitchCockEndPlaceWT() - 1.0f) * 10.0f * 2.0f;
            FVHitchCockEndPlaceLegacyPop.this.horizontalScaleScrollViewHitchCockWT.setCurScale((int) scaleWT);
            float pro = CameraUtils.getHitchCockEndPlaceWT();
            FVHitchCockEndPlaceLegacyPop.this.cameraManager.setZoom(pro);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106980:
                Log.e("--------------", "-------- 退出移动摄影, 返回上一级弹框 -----");
                if (this.pop != null) {
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setIsHitchCockRecordUI(false);
                    this.pop.dismiss();
                }
                break;
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 3 && this.pop != null) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVHitchCockEndPlaceLegacyPop  ");
                    break;
                }
                break;
            case 107702:
                if (CameraUtils.getFrameLayerNumber() == 3 && this.pop != null) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向下   向下   向下    FVHitchCockEndPlaceLegacyPop  ");
                    break;
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                break;
            case 107704:
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVHitchCockEndPlaceLegacyPop");
                if (CameraUtils.getFrameLayerNumber() == 3) {
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setIsHitchCockRecordUI(false);
                    hitchCockEndPlaceLegacyPopReturnClick();
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 3 && this.pop != null) {
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setIsHitchCockRecordUI(false);
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
        }
    }

    private void hitchCockEndPlaceLegacyPopReturnClick() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        EventBus.getDefault().unregister(this);
        CameraUtils.setHitchCockEndPlaceWT(1.0f);
        CameraUtils.setHitchCockEndPlaceMF(0.0d);
        showHitchCockStartPlaceLegacyPop();
    }

    private void hitchCockEndPlaceLegacyPopNextClick() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        EventBus.getDefault().unregister(this);
        showHitchCockStartingTimePop();
    }

    public void setPop(PopupWindow pop, FVHitchCockEndPlaceLegacyPop hitchCockPop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C09866(hitchCockPop));
        }
        CameraUtils.setFrameLayerNumber(3);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceLegacyPop$6 */
    class C09866 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVHitchCockEndPlaceLegacyPop val$hitchCockPop;

        C09866(FVHitchCockEndPlaceLegacyPop fVHitchCockEndPlaceLegacyPop) {
            this.val$hitchCockPop = fVHitchCockEndPlaceLegacyPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVHitchCockEndPlaceLegacyPop.this.context.unregisterReceiver(FVHitchCockEndPlaceLegacyPop.this.broad);
            EventBus.getDefault().unregister(this.val$hitchCockPop);
            Util.sendIntEventMessge(100010);
            SPUtils.put(FVHitchCockEndPlaceLegacyPop.this.context, "pop_show_outside_click_interceptor", false);
        }
    }

    public View getView() {
        return this.view;
    }

    private void showHitchCockStartingTimePop() {
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVHitchCockStartingTimeTradPop hitchCockStartingTimePop = new FVHitchCockStartingTimeTradPop();
        hitchCockStartingTimePop.init(this.context, this.parentView, false);
        PopupWindow pop2 = new PopupWindow(hitchCockStartingTimePop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427748);
        pop2.setOutsideTouchable(false);
        hitchCockStartingTimePop.setPop(pop2, hitchCockStartingTimePop);
        int right = this.parentView.getRight() + Util.dip2px(this.context, 2.0f);
        pop2.showAtLocation(this.parentView, 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    private void showHitchCockStartPlaceLegacyPop() {
        if (this.cameraManager.getCameraManagerType() != 1) {
            double maxZoom = ((double) this.cameraManager.getMaxZoom()) - 1.0d;
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVHitchCockStartPlaceLegacyPop hitchCockPop = new FVHitchCockStartPlaceLegacyPop();
        hitchCockPop.init(this.context, this.parentView, false);
        PopupWindow pop2 = new PopupWindow(hitchCockPop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427748);
        pop2.setOutsideTouchable(false);
        hitchCockPop.setPop(pop2, hitchCockPop);
        int right = this.parentView.getRight() + Util.dip2px(this.context, 2.0f);
        pop2.showAtLocation(this.parentView, 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131756070:
                hitchCockEndPlaceLegacyPopReturnClick();
                break;
            case 2131756106:
                hitchCockEndPlaceLegacyPopNextClick();
                break;
        }
    }
}
