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
import com.freevisiontech.fvmobile.utility.Constants;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockStartingTime;
import com.freevisiontech.fvmobile.widget.scale.hitch.HorizontalScaleScrollViewHitchCockStartingTime;
import com.freevisiontech.utils.ScreenOrientationUtil;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVHitchCockStartingTimeTradPop implements View.OnClickListener {
    private BaseRVAdapter adapter;
    private LinearLayout bg_hitch_cock_setting_time_trad_linear_time;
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
    private HorizontalScaleScrollViewHitchCockStartingTime horizontalScaleScrollViewHitchCockStartingTime;
    private LinearLayoutManager layoutManager;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private RelativeLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private ArrayList<String> list;
    private LinearLayout ll_scale_hitch_cock_starting_time;
    private Context mContext;
    private View parentView;
    private PopupWindow pop;
    private PopupWindow pop2;
    private View view;
    private boolean isConnected = false;
    private boolean isBacked = false;
    private boolean isOutOfRange = false;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC10454();
    private int stirPosition = -1;
    private boolean scaleSlide = false;

    public void init(Context context, View parentView, boolean isBacked) {
        this.context = context;
        this.parentView = parentView;
        this.isBacked = isBacked;
        this.mContext = context;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968766, (ViewGroup) null);
        this.btnClose = (ImageView) this.view.findViewById(2131756070);
        this.btnStandard = (TextView) this.view.findViewById(2131756106);
        this.btnTitleText = (TextView) this.view.findViewById(2131756102);
        this.height = Util.dip2px(context, 290.0f);
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (RelativeLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        this.ll_scale_hitch_cock_starting_time = (LinearLayout) this.view.findViewById(2131756117);
        int topRange = ((Util.getDeviceSize(context).y - Util.dip2px(context, 290.0f)) / 2) - Util.dip2px(context, 10.0f);
        int iDip2px = (Util.getDeviceSize(context).x - Util.dip2px(context, 290.0f)) / 2;
        LinearLayout.LayoutParams lpsScale = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        lpsScale.setMargins(17, topRange, 0, 0);
        initListener();
        if (this.broad != null) {
            context.unregisterReceiver(this.broad);
        }
        CameraUtils.setHitchCockEndPlacePageAppears(1);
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC10421());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC10432());
        CameraUtils.setMoveTimelapseIng(true);
        CameraUtils.setIsHitchCockRecordUI(true);
        this.bg_hitch_cock_setting_time_trad_linear_time = (LinearLayout) this.view.findViewById(2131756121);
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        if (CameraUtils.getCurrentPageIndex() == 2) {
            new Handler().postDelayed(new RunnableC10443(), 100L);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartingTimeTradPop$1 */
    class ViewOnClickListenerC10421 implements View.OnClickListener {
        ViewOnClickListenerC10421() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVHitchCockStartingTimeTradPop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartingTimeTradPop$2 */
    class ViewOnClickListenerC10432 implements View.OnClickListener {
        ViewOnClickListenerC10432() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVHitchCockStartingTimeTradPop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartingTimeTradPop$3 */
    class RunnableC10443 implements Runnable {
        RunnableC10443() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVHitchCockStartingTimeTradPop.this.isConnected) {
                FVHitchCockStartingTimeTradPop.this.stirPosition = 0;
                if (FVHitchCockStartingTimeTradPop.this.stirPosition == 0) {
                    FVHitchCockStartingTimeTradPop.this.setBackgroundColorSelect(FVHitchCockStartingTimeTradPop.this.stirPosition);
                }
            }
            FVHitchCockStartingTimeTradPop.this.mContext.getResources().getColor(2131624138);
            int mStartColorPsRestart0 = FVHitchCockStartingTimeTradPop.this.mContext.getResources().getColor(2131623990);
            int mEndColor0 = FVHitchCockStartingTimeTradPop.this.mContext.getResources().getColor(2131624133);
            FVHitchCockStartingTimeTradPop.this.horizontalScaleScrollViewHitchCockStartingTime.setColor(mStartColorPsRestart0, mEndColor0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBackgroundColorSelect(int select) {
        switch (select) {
            case 0:
                this.ll_scale_hitch_cock_starting_time.setBackground(this.context.getResources().getDrawable(2130837750));
                this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837765));
                break;
            case 1:
                this.ll_scale_hitch_cock_starting_time.setBackgroundColor(this.context.getResources().getColor(2131623965));
                this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837783));
                break;
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVHitchCockStartingTimeTradPop x0, ViewOnClickListenerC10421 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVHitchCockStartingTimeTradPop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVHitchCockStartingTimeTradPop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVHitchCockStartingTimeTradPop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVHitchCockStartingTimeTradPop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartingTimeTradPop$4 */
    class HandlerC10454 extends Handler {
        HandlerC10454() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    FVHitchCockStartingTimeTradPop.this.setHorUiZero();
                    break;
                case 11:
                    FVHitchCockStartingTimeTradPop.this.setHorUiNinety();
                    break;
                case 12:
                    FVHitchCockStartingTimeTradPop.this.setHorUiZero180();
                    break;
                case 13:
                    FVHitchCockStartingTimeTradPop.this.setHorUiNinety270();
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
        this.btnClose.setOnClickListener(this);
        this.btnStandard.setOnClickListener(this);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        this.curScrollScaleMfOld = 0;
        this.curScrollScaleMf = 0;
        this.curScrollScaleWTOld = 0;
        this.curScrollScaleWT = 0;
        this.horizontalScaleScrollViewHitchCockStartingTime = (HorizontalScaleScrollViewHitchCockStartingTime) this.view.findViewById(2131756120);
        this.horizontalScaleScrollViewHitchCockStartingTime.setOnScrollListener(new C10465());
        new Handler().postDelayed(new RunnableC10476(), 200L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartingTimeTradPop$5 */
    class C10465 implements BaseScaleViewHitchCockStartingTime.OnScrollListener {
        C10465() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockStartingTime.OnScrollListener
        public void onScaleScroll(int scale) {
            double sca = scale;
            FVHitchCockStartingTimeTradPop.this.curScrollScaleWT = (int) sca;
            int time = ((int) (sca / 10.0d)) + 2;
            CameraUtils.setHitchCockVideoTime(time);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartingTimeTradPop$6 */
    class RunnableC10476 implements Runnable {
        RunnableC10476() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVHitchCockStartingTimeTradPop.this.horizontalScaleScrollViewHitchCockStartingTime.setCurScale(0);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106980:
                if (this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setIsHitchCockRecordUI(false);
                }
                EventBus.getDefault().unregister(this);
                break;
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 36 && this.pop != null) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVHitchCockStartingTimeTradPop  ");
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVHitchCockStartingTimeTradPop  210 波轮拨动向下   第一刻度尺,向右滑动   第一刻度尺,向右滑动   向右");
                            int pos = this.curScrollScaleWT + 10;
                            if (pos > 580) {
                                pos = 580;
                            }
                            this.horizontalScaleScrollViewHitchCockStartingTime.setCurScale(pos);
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
                if (CameraUtils.getFrameLayerNumber() == 36 && this.pop != null) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向下   向下   向下    FVHitchCockStartingTimeTradPop  ");
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVHitchCockStartingTimeTradPop  210 波轮拨动向上   第一刻度尺,向左滑动   第一刻度尺,向左滑动   向左");
                            int pos2 = this.curScrollScaleWT - 10;
                            if (pos2 < 0) {
                                pos2 = 0;
                            }
                            this.horizontalScaleScrollViewHitchCockStartingTime.setCurScale(pos2);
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
                if (this.scaleSlide) {
                    this.scaleSlide = false;
                } else {
                    this.scaleSlide = true;
                }
                if (this.stirPosition == 0) {
                    if (this.scaleSlide) {
                        int mStartColorPs0 = this.mContext.getResources().getColor(2131624138);
                        this.mContext.getResources().getColor(2131623990);
                        int mEndColor0 = this.mContext.getResources().getColor(2131624133);
                        this.horizontalScaleScrollViewHitchCockStartingTime.setColor(mStartColorPs0, mEndColor0);
                    } else {
                        this.mContext.getResources().getColor(2131624138);
                        int mStartColorPsRestart0 = this.mContext.getResources().getColor(2131623990);
                        int mEndColor1 = this.mContext.getResources().getColor(2131624133);
                        this.horizontalScaleScrollViewHitchCockStartingTime.setColor(mStartColorPsRestart0, mEndColor1);
                    }
                }
                if (this.stirPosition == 1) {
                    this.scaleSlide = false;
                    hitchCockStartingTimeTradPopNextClick();
                }
                break;
            case 107704:
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVHitchCockStartPlacePop");
                if (CameraUtils.getFrameLayerNumber() == 36) {
                    hitchCockStartingTimeTradPopReturnClick();
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 36) {
                    if (this.pop != null) {
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                        CameraUtils.setMoveTimelapseIng(false);
                        CameraUtils.setIsHitchCockRecordUI(false);
                    }
                    hitchCockStartingTimePopDismissReturnClick();
                }
                break;
        }
    }

    private void hitchCockStartingTimePopDismissReturnClick() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        EventBus.getDefault().unregister(this);
        int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
        if (this.cameraManager.getCameraManagerType() == 2) {
            if (cameraLevel == 2) {
                CameraUtils.setHitchCockStartPlaceWT(0.0f);
                CameraUtils.setHitchCockEndPlaceWT(0.0f);
                this.cameraManager.setZoom(0.0f);
                return;
            }
            this.cameraManager.enableMFMode(false);
            this.cameraManager.enableManualMode(false);
            CameraUtils.setHitchCockStartPlaceWT(1.0f);
            CameraUtils.setHitchCockStartPlaceMF(0.0d);
            CameraUtils.setHitchCockEndPlaceWT(1.0f);
            CameraUtils.setHitchCockEndPlaceMF(0.0d);
            CameraUtils.setHitchCockStartPlaceStringMF("AF");
            CameraUtils.setHitchCockEndPlaceStringMF("AF");
            this.cameraManager.setZoom(1.0f);
            return;
        }
        CameraUtils.setHitchCockStartPlaceWT(0.0f);
        CameraUtils.setHitchCockEndPlaceWT(0.0f);
        this.cameraManager.setZoom(0.0f);
    }

    private void hitchCockStartingTimeTradPopReturnClick() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        EventBus.getDefault().unregister(this);
        int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
        if (this.cameraManager.getCameraManagerType() == 2) {
            if (cameraLevel == 2) {
                showHitchCockEndPlaceLegacyPop();
                return;
            } else {
                showHitchCockEndPlacePop();
                return;
            }
        }
        showHitchCockEndPlaceTradPop();
    }

    private void hitchCockStartingTimeTradPopNextClick() {
        double startWT = CameraUtils.getHitchCockStartPlaceWT();
        double startMF = CameraUtils.getHitchCockStartPlaceMF();
        double endWT = CameraUtils.getHitchCockEndPlaceWT();
        double endMF = CameraUtils.getHitchCockEndPlaceMF();
        double time = CameraUtils.getHitchCockVideoTime();
        Log.e("--------------", "---------  6666  7777  8888  9999  -------  startWT:" + startWT + "   startMF:" + startMF + "   endWT:" + endWT + "   endMF:" + endMF + "   time:" + time);
        this.cameraManager.setZoom((float) startWT);
        if (this.cameraManager.getCameraManagerType() != 1) {
            this.cameraManager.setFocusDistance((float) startMF);
        }
        if (this.pop != null) {
            this.pop.dismiss();
        }
        CameraUtils.setMoveTimelapseIng(false);
        EventBus.getDefault().unregister(this);
        Util.sendIntEventMessge(107601);
        new Handler().postDelayed(new RunnableC10487(), (((int) time) * 1000) + 600 + 3400);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartingTimeTradPop$7 */
    class RunnableC10487 implements Runnable {
        RunnableC10487() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVHitchCockStartingTimeTradPop.this.cameraManager != null && FVHitchCockStartingTimeTradPop.this.cameraManager.isMediaRecording()) {
                Boolean connected = true;
                FVHitchCockStartingTimeTradPop.this.cameraManager.stopMediaRecord();
                CameraUtils.setTimelapseIng(false);
                if (Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING) {
                    Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING = false;
                    if (connected.booleanValue()) {
                        MoveTimelapseUtil.getInstance().cancelShoot();
                    }
                    MoveTimelapseUtil.getInstance().detroy();
                    CameraUtils.setMoveTimelapseRecording(false);
                } else if (connected.booleanValue()) {
                    BleByteUtil.setPTZParameters((byte) 45, (byte) 0);
                }
                CameraUtils.setMoveOrDelayTimeLapsePath(null);
                CameraUtils.setMoveOrDelayTimeLapseIng(false);
                CameraUtils.setMoveOrDelayTimeLapseCurrentTime(0L);
                CameraUtils.setMoveOrDelayTimeLapseShutter(0.0f);
                new Handler().postDelayed(new AnonymousClass1(), 200L);
                CameraUtils.setFrameLayerNumber(0);
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartingTimeTradPop$7$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVHitchCockStartingTimeTradPop.this.cameraManager.setZoom(1.0f);
            }
        }
    }

    public void setPop(PopupWindow pop, FVHitchCockStartingTimeTradPop hitchCockStartingTimePop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C10498(hitchCockStartingTimePop));
        }
        CameraUtils.setFrameLayerNumber(36);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartingTimeTradPop$8 */
    class C10498 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVHitchCockStartingTimeTradPop val$hitchCockStartingTimePop;

        C10498(FVHitchCockStartingTimeTradPop fVHitchCockStartingTimeTradPop) {
            this.val$hitchCockStartingTimePop = fVHitchCockStartingTimeTradPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVHitchCockStartingTimeTradPop.this.context.unregisterReceiver(FVHitchCockStartingTimeTradPop.this.broad);
            EventBus.getDefault().unregister(this.val$hitchCockStartingTimePop);
            Util.sendIntEventMessge(100010);
            SPUtils.put(FVHitchCockStartingTimeTradPop.this.context, "pop_show_outside_click_interceptor", false);
        }
    }

    public View getView() {
        return this.view;
    }

    private void showHitchCockEndPlaceLegacyPop() {
        if (this.cameraManager.getCameraManagerType() == 1) {
            double maxZoom = ((double) this.cameraManager.getMaxZoom()) / 10.0d;
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
        } else {
            double maxZoom2 = ((double) this.cameraManager.getMaxZoom()) - 1.0d;
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom2);
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVHitchCockEndPlaceLegacyPop hitchCockPop = new FVHitchCockEndPlaceLegacyPop();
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

    private void showHitchCockEndPlaceTradPop() {
        if (this.cameraManager.getCameraManagerType() == 1) {
            double maxZoom = ((double) this.cameraManager.getMaxZoom()) / 10.0d;
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
        } else {
            double maxZoom2 = ((double) this.cameraManager.getMaxZoom()) - 1.0d;
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom2);
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVHitchCockEndPlaceTradPop hitchCockPop = new FVHitchCockEndPlaceTradPop();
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

    private void showHitchCockEndPlacePop() {
        CameraUtils.setScaleScrollViewMFMaxNums(this.cameraManager.getMinFocusDistance() + 1.0f);
        if (this.cameraManager.getCameraManagerType() != 1) {
            double maxZoom = ((double) this.cameraManager.getMaxZoom()) - 1.0d;
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVHitchCockEndPlacePop hitchCockPop = new FVHitchCockEndPlacePop();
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
                hitchCockStartingTimeTradPopReturnClick();
                break;
            case 2131756106:
                hitchCockStartingTimeTradPopNextClick();
                break;
        }
    }
}
