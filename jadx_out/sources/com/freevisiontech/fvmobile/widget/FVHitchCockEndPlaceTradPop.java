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
import com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockTradWT;
import com.freevisiontech.fvmobile.widget.scale.hitch.HorizontalScaleScrollViewHitchCockTradWT;
import com.freevisiontech.utils.ScreenOrientationUtil;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVHitchCockEndPlaceTradPop implements View.OnClickListener {
    private BaseRVAdapter adapter;
    private LinearLayout bg_hitch_cock_end_place_trad_linear_wt;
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
    private HorizontalScaleScrollViewHitchCockTradWT horizontalScaleScrollViewHitchCockTradWT;
    private TextView horizontal_scale_mf_textview;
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
    Handler myHandler = new HandlerC10024();
    boolean startFirstMF = false;
    boolean startFirstMFToAF = false;
    boolean startFirstWT = false;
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
        this.view = LayoutInflater.from(context).inflate(2130968764, (ViewGroup) null);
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC09991());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC10002());
        CameraUtils.setMoveTimelapseIng(true);
        CameraUtils.setIsHitchCockRecordUI(true);
        this.bg_hitch_cock_end_place_trad_linear_wt = (LinearLayout) this.view.findViewById(2131756116);
        this.isConnected = ViseBluetooth.getInstance().isConnected();
        if (CameraUtils.getCurrentPageIndex() == 2) {
            new Handler().postDelayed(new RunnableC10013(), 100L);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceTradPop$1 */
    class ViewOnClickListenerC09991 implements View.OnClickListener {
        ViewOnClickListenerC09991() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVHitchCockEndPlaceTradPop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceTradPop$2 */
    class ViewOnClickListenerC10002 implements View.OnClickListener {
        ViewOnClickListenerC10002() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVHitchCockEndPlaceTradPop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceTradPop$3 */
    class RunnableC10013 implements Runnable {
        RunnableC10013() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVHitchCockEndPlaceTradPop.this.isConnected) {
                FVHitchCockEndPlaceTradPop.this.stirPosition = 0;
                if (FVHitchCockEndPlaceTradPop.this.stirPosition == 0) {
                    FVHitchCockEndPlaceTradPop.this.setBackgroundColorSelect(FVHitchCockEndPlaceTradPop.this.stirPosition);
                }
            }
            FVHitchCockEndPlaceTradPop.this.mContext.getResources().getColor(2131624138);
            int mStartColorPsRestart0 = FVHitchCockEndPlaceTradPop.this.mContext.getResources().getColor(2131623990);
            int mEndColor0 = FVHitchCockEndPlaceTradPop.this.mContext.getResources().getColor(2131624133);
            FVHitchCockEndPlaceTradPop.this.horizontalScaleScrollViewHitchCockTradWT.setColor(mStartColorPsRestart0, mEndColor0);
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

        /* synthetic */ OrientationBroadPopup(FVHitchCockEndPlaceTradPop x0, ViewOnClickListenerC09991 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVHitchCockEndPlaceTradPop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVHitchCockEndPlaceTradPop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVHitchCockEndPlaceTradPop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVHitchCockEndPlaceTradPop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceTradPop$4 */
    class HandlerC10024 extends Handler {
        HandlerC10024() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    FVHitchCockEndPlaceTradPop.this.setHorUiZero();
                    break;
                case 11:
                    FVHitchCockEndPlaceTradPop.this.setHorUiNinety();
                    break;
                case 12:
                    FVHitchCockEndPlaceTradPop.this.setHorUiZero180();
                    break;
                case 13:
                    FVHitchCockEndPlaceTradPop.this.setHorUiNinety270();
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
        this.horizontalScaleScrollViewHitchCockTradWT = (HorizontalScaleScrollViewHitchCockTradWT) this.view.findViewById(2131756118);
        this.horizontalScaleScrollViewHitchCockTradWT.setOnScrollListener(new C10035());
        new Handler().postDelayed(new RunnableC10046(), 200L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceTradPop$5 */
    class C10035 implements BaseScaleViewHitchCockTradWT.OnScrollListener {
        C10035() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockTradWT.OnScrollListener
        public void onScaleScroll(int scale) {
            if (FVHitchCockEndPlaceTradPop.this.startFirstWT) {
                double sca = scale;
                FVHitchCockEndPlaceTradPop.this.curScrollScaleWT = (int) sca;
                if (FVHitchCockEndPlaceTradPop.this.curScrollScaleWTOld != FVHitchCockEndPlaceTradPop.this.curScrollScaleWT) {
                    float pro = (float) (sca / 2.0d);
                    Log.e("---------------", "--------  mCountScale 9990 WT  WT sc sc sc ------  scale:   scale:   scale:  scale:" + scale + "  pro:" + pro);
                    FVHitchCockEndPlaceTradPop.this.cameraManager.setZoom(pro);
                    CameraUtils.setHitchCockEndPlaceWT(pro);
                }
                FVHitchCockEndPlaceTradPop.this.curScrollScaleWTOld = FVHitchCockEndPlaceTradPop.this.curScrollScaleWT;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceTradPop$6 */
    class RunnableC10046 implements Runnable {
        RunnableC10046() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVHitchCockEndPlaceTradPop.this.startFirstWT = true;
            double scaleWT = CameraUtils.getHitchCockEndPlaceWT() * 2.0f;
            FVHitchCockEndPlaceTradPop.this.horizontalScaleScrollViewHitchCockTradWT.setCurScale((int) scaleWT);
            float pro = CameraUtils.getHitchCockEndPlaceWT();
            FVHitchCockEndPlaceTradPop.this.cameraManager.setZoom(pro);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 35 && this.pop != null) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVHitchCockEndPlaceTradPop  ");
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVTimeLapsePop  210 波轮拨动向下   第一刻度尺,向右滑动   第一刻度尺,向右滑动   向右");
                            int pos = this.curScrollScaleWT + 10;
                            int numMax = ((Util.getDrawScaleWTMax() * 2) / 10) * 10;
                            if (pos > numMax) {
                                pos = numMax;
                            }
                            this.horizontalScaleScrollViewHitchCockTradWT.setCurScale(pos);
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
                if (CameraUtils.getFrameLayerNumber() == 35 && this.pop != null) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向下   向下   向下    FVHitchCockEndPlaceTradPop  ");
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVTimeLapsePop  210 波轮拨动向上   第一刻度尺,向左滑动   第一刻度尺,向左滑动   向左");
                            int pos2 = this.curScrollScaleWT - 10;
                            if (pos2 < 0) {
                                pos2 = 0;
                            }
                            this.horizontalScaleScrollViewHitchCockTradWT.setCurScale(pos2);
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
                        this.horizontalScaleScrollViewHitchCockTradWT.setColor(mStartColorPs0, mEndColor0);
                    } else {
                        this.mContext.getResources().getColor(2131624138);
                        int mStartColorPsRestart0 = this.mContext.getResources().getColor(2131623990);
                        int mEndColor1 = this.mContext.getResources().getColor(2131624133);
                        this.horizontalScaleScrollViewHitchCockTradWT.setColor(mStartColorPsRestart0, mEndColor1);
                    }
                }
                if (this.stirPosition == 1) {
                    this.scaleSlide = false;
                    hitchCockEndPlaceTradPopNextClick();
                }
                break;
            case 107704:
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVHitchCockEndPlaceTradPop");
                if (CameraUtils.getFrameLayerNumber() == 35) {
                    hitchCockEndPlaceTradPopReturnClick();
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 35) {
                    if (this.pop != null) {
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                    }
                    EventBus.getDefault().unregister(this);
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setIsHitchCockRecordUI(false);
                    CameraUtils.setHitchCockStartPlaceWT(0.0f);
                    CameraUtils.setHitchCockEndPlaceWT(0.0f);
                    this.cameraManager.setZoom(0.0f);
                }
                break;
        }
    }

    private void hitchCockEndPlaceTradPopReturnClick() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        EventBus.getDefault().unregister(this);
        CameraUtils.setHitchCockEndPlaceWT(0.0f);
        showHitchCockStartPlacePop();
    }

    private void hitchCockEndPlaceTradPopNextClick() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        EventBus.getDefault().unregister(this);
        showHitchCockStartingTimePop();
    }

    public void setPop(PopupWindow pop, FVHitchCockEndPlaceTradPop hitchCockPop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C10057(hitchCockPop));
        }
        CameraUtils.setFrameLayerNumber(35);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockEndPlaceTradPop$7 */
    class C10057 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVHitchCockEndPlaceTradPop val$hitchCockPop;

        C10057(FVHitchCockEndPlaceTradPop fVHitchCockEndPlaceTradPop) {
            this.val$hitchCockPop = fVHitchCockEndPlaceTradPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVHitchCockEndPlaceTradPop.this.context.unregisterReceiver(FVHitchCockEndPlaceTradPop.this.broad);
            EventBus.getDefault().unregister(this.val$hitchCockPop);
            Util.sendIntEventMessge(100010);
            SPUtils.put(FVHitchCockEndPlaceTradPop.this.context, "pop_show_outside_click_interceptor", false);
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

    private void showHitchCockStartPlacePop() {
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
        FVHitchCockStartPlaceTradPop hitchCockPop = new FVHitchCockStartPlaceTradPop();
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
                hitchCockEndPlaceTradPopReturnClick();
                break;
            case 2131756106:
                hitchCockEndPlaceTradPopNextClick();
                break;
        }
    }
}
