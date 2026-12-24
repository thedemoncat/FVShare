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
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockMf;
import com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockMfToAf;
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
public class FVHitchCockStartPlacePop implements View.OnClickListener {
    private BaseRVAdapter adapter;
    private RelativeLayout bg_hitch_cock_start_place_trad_relative_wt;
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
    private Boolean isConnected1;
    private LinearLayoutManager layoutManager;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private ArrayList<String> list;
    private RelativeLayout ll_scale_hitch_cock_start_place_mf;
    private LinearLayout ll_scale_hitch_cock_start_place_wt;
    private Context mContext;
    private View parentView;
    private PopupWindow pop;
    private PopupWindow pop2;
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
    Handler myHandler = new HandlerC10214();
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
        this.view = LayoutInflater.from(context).inflate(2130968768, (ViewGroup) null);
        this.btnClose = (ImageView) this.view.findViewById(2131756070);
        this.btnStandard = (TextView) this.view.findViewById(2131756106);
        this.btnTitleText = (TextView) this.view.findViewById(2131756102);
        this.horizontal_scale_mf_text_af = (TextView) this.view.findViewById(2131756110);
        this.horizontal_scale_mf_text_mf = (TextView) this.view.findViewById(2131756111);
        this.horizontalScaleMf_linear = (LinearLayout) this.view.findViewById(2131756115);
        this.height = Util.dip2px(context, 290.0f);
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (LinearLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        this.ll_scale_hitch_cock_start_place_wt = (LinearLayout) this.view.findViewById(2131756123);
        this.ll_scale_hitch_cock_start_place_mf = (RelativeLayout) this.view.findViewById(2131756124);
        RelativeLayout rl_text_af_and_mf_front = (RelativeLayout) this.view.findViewById(2131756112);
        RelativeLayout rl_text_af_and_mf_black = (RelativeLayout) this.view.findViewById(2131756109);
        int lensMode = ((Integer) SPUtils.get(this.mContext, "camera_lens_mode", 10102)).intValue();
        if (lensMode == 10101) {
            rl_text_af_and_mf_front.setVisibility(0);
            rl_text_af_and_mf_black.setVisibility(8);
        } else {
            rl_text_af_and_mf_front.setVisibility(8);
            rl_text_af_and_mf_black.setVisibility(0);
        }
        int topRange = ((Util.getDeviceSize(context).y - Util.dip2px(context, 290.0f)) / 2) - Util.dip2px(context, 10.0f);
        int iDip2px = (Util.getDeviceSize(context).x - Util.dip2px(context, 290.0f)) / 2;
        LinearLayout.LayoutParams lpsScale = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        lpsScale.setMargins(17, topRange, 0, 0);
        initListener();
        if (this.broad != null) {
            context.unregisterReceiver(this.broad);
        }
        CameraUtils.setHitchCockEndPlacePageAppears(0);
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
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC10121());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC10192());
        CameraUtils.setMoveTimelapseIng(true);
        CameraUtils.setIsHitchCockRecordUI(true);
        this.bg_hitch_cock_start_place_trad_relative_wt = (RelativeLayout) this.view.findViewById(2131756122);
        Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2) {
            new Handler().postDelayed(new RunnableC10203(), 100L);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$1 */
    class ViewOnClickListenerC10121 implements View.OnClickListener {
        ViewOnClickListenerC10121() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVHitchCockStartPlacePop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$2 */
    class ViewOnClickListenerC10192 implements View.OnClickListener {
        ViewOnClickListenerC10192() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVHitchCockStartPlacePop.this.pop != null) {
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$3 */
    class RunnableC10203 implements Runnable {
        RunnableC10203() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVHitchCockStartPlacePop.this.stirPosition = 0;
            if (FVHitchCockStartPlacePop.this.stirPosition == 0) {
                FVHitchCockStartPlacePop.this.setBackgroundColorSelect(FVHitchCockStartPlacePop.this.stirPosition);
            }
            FVHitchCockStartPlacePop.this.mContext.getResources().getColor(2131624138);
            int mStartColorPsRestart0 = FVHitchCockStartPlacePop.this.mContext.getResources().getColor(2131623990);
            int mEndColor0 = FVHitchCockStartPlacePop.this.mContext.getResources().getColor(2131624133);
            FVHitchCockStartPlacePop.this.horizontalScaleScrollViewHitchCockWT.setColor(mStartColorPsRestart0, mEndColor0);
            FVHitchCockStartPlacePop.this.scaleScrollViewHitchCockMf.setColor(mStartColorPsRestart0, mEndColor0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBackgroundColorSelect(int select) {
        switch (select) {
            case 0:
                this.ll_scale_hitch_cock_start_place_wt.setBackground(this.context.getResources().getDrawable(2130837750));
                this.ll_scale_hitch_cock_start_place_mf.setBackgroundColor(this.context.getResources().getColor(2131623965));
                this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837765));
                break;
            case 1:
                this.ll_scale_hitch_cock_start_place_wt.setBackgroundColor(this.context.getResources().getColor(2131623965));
                this.ll_scale_hitch_cock_start_place_mf.setBackground(this.context.getResources().getDrawable(2130837750));
                this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837765));
                break;
            case 2:
                this.ll_scale_hitch_cock_start_place_wt.setBackgroundColor(this.context.getResources().getColor(2131623965));
                this.ll_scale_hitch_cock_start_place_mf.setBackgroundColor(this.context.getResources().getColor(2131623965));
                this.btnStandard.setBackground(this.context.getResources().getDrawable(2130837783));
                break;
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVHitchCockStartPlacePop x0, ViewOnClickListenerC10121 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVHitchCockStartPlacePop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVHitchCockStartPlacePop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVHitchCockStartPlacePop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVHitchCockStartPlacePop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$4 */
    class HandlerC10214 extends Handler {
        HandlerC10214() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    FVHitchCockStartPlacePop.this.setHorUiZero();
                    break;
                case 11:
                    FVHitchCockStartPlacePop.this.setHorUiNinety();
                    break;
                case 12:
                    FVHitchCockStartPlacePop.this.setHorUiZero180();
                    break;
                case 13:
                    FVHitchCockStartPlacePop.this.setHorUiNinety270();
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
        this.horizontalScaleMf_linear.setOnClickListener(this);
        this.horizontal_scale_mf_text_af.setOnClickListener(this);
        this.horizontal_scale_mf_text_mf.setOnClickListener(this);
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
        this.horizontalScaleScrollViewHitchCockWT.setOnScrollListener(new C10225());
        this.scaleScrollViewHitchCockMfToAf = (HorizontalScaleScrollViewHitchCockMfToAf) this.view.findViewById(2131756114);
        this.scaleScrollViewHitchCockMfToAf.setOnScrollListener(new C10236());
        this.scaleScrollViewHitchCockMf = (HorizontalScaleScrollViewHitchCockMf) this.view.findViewById(2131755687);
        this.scaleScrollViewHitchCockMf.setOnScrollListener(new C10247());
        if (CameraUtils.getHitchCockStartPlaceStringMF().equals("MF")) {
            this.horizontalScaleMf_linear.setVisibility(8);
            this.scaleScrollViewHitchCockMfToAf.setVisibility(8);
            this.scaleScrollViewHitchCockMf.setVisibility(0);
        } else {
            this.horizontalScaleMf_linear.setVisibility(0);
            this.scaleScrollViewHitchCockMfToAf.setVisibility(0);
            this.scaleScrollViewHitchCockMf.setVisibility(8);
        }
        new Handler().postDelayed(new RunnableC10258(), 400L);
        new Handler().postDelayed(new RunnableC10269(), 200L);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            new Handler().postDelayed(new RunnableC101310(), 100L);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$5 */
    class C10225 implements BaseScaleViewHitchCockWT.OnScrollListener {
        C10225() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockWT.OnScrollListener
        public void onScaleScroll(int scale) {
            if (FVHitchCockStartPlacePop.this.startFirstWT) {
                double sca = scale;
                FVHitchCockStartPlacePop.this.curScrollScaleWT = (int) sca;
                if (FVHitchCockStartPlacePop.this.curScrollScaleWTOld != FVHitchCockStartPlacePop.this.curScrollScaleWT) {
                    float pro = (float) (((sca / 10.0d) / 2.0d) + 1.0d);
                    Log.e("---------------", "--------  mCountScale 9990 WT  WT sc sc sc ------  scale:   scale:   scale:  scale:" + scale + "  pro:" + pro);
                    FVHitchCockStartPlacePop.this.cameraManager.setZoom(pro);
                    CameraUtils.setHitchCockStartPlaceWT(pro);
                }
                FVHitchCockStartPlacePop.this.curScrollScaleWTOld = FVHitchCockStartPlacePop.this.curScrollScaleWT;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$6 */
    class C10236 implements BaseScaleViewHitchCockMfToAf.OnScrollListener {
        C10236() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockMfToAf.OnScrollListener
        public void onScaleScroll(int scale) {
            if (FVHitchCockStartPlacePop.this.startFirstMFToAF && FVHitchCockStartPlacePop.this.cameraManager.isMaunalFocus()) {
                FVHitchCockStartPlacePop.this.cameraManager.enableMFMode(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$7 */
    class C10247 implements BaseScaleViewHitchCockMf.OnScrollListener {
        C10247() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.hitch.BaseScaleViewHitchCockMf.OnScrollListener
        public void onScaleScroll(int scale) {
            double sca = scale;
            FVHitchCockStartPlacePop.this.curScrollScaleMf = (int) sca;
            if (FVHitchCockStartPlacePop.this.curScrollScaleMfOld != FVHitchCockStartPlacePop.this.curScrollScaleMf && FVHitchCockStartPlacePop.this.startFirstMF) {
                if (!FVHitchCockStartPlacePop.this.cameraManager.isMaunalFocus()) {
                    FVHitchCockStartPlacePop.this.cameraManager.enableMFMode(true);
                }
                FVHitchCockStartPlacePop.this.horizontal_scale_mf_textview.setText(String.valueOf(sca / 10.0d));
                double sc = sca / 10.0d;
                Log.e("---------------", "--------  mCountScale 999 sc sc sc ------  scale:" + scale + "    sc:" + sc + " FocusMax:" + FVHitchCockStartPlacePop.this.cameraManager.getMinFocusDistance());
                if (sc > FVHitchCockStartPlacePop.this.cameraManager.getMinFocusDistance()) {
                    sc = FVHitchCockStartPlacePop.this.cameraManager.getMinFocusDistance();
                } else if (sc < 0.0d) {
                    sc = 0.0d;
                }
                FVHitchCockStartPlacePop.this.cameraManager.setFocusDistance((float) sc);
                CameraUtils.setHitchCockStartPlaceMF(sc);
            }
            FVHitchCockStartPlacePop.this.curScrollScaleMfOld = FVHitchCockStartPlacePop.this.curScrollScaleMf;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$8 */
    class RunnableC10258 implements Runnable {
        RunnableC10258() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVHitchCockStartPlacePop.this.startFirstMF = true;
            FVHitchCockStartPlacePop.this.startFirstMFToAF = true;
            if (!CameraUtils.getHitchCockStartPlaceStringMF().equals("MF")) {
                FVHitchCockStartPlacePop.this.scaleScrollViewHitchCockMfToAf.setCurScale(0);
                return;
            }
            double scaleMF = CameraUtils.getHitchCockStartPlaceMF() * 10.0d;
            Log.e("------------------", "-----------  6666  7777  8888  -------  scaleMF:" + scaleMF);
            FVHitchCockStartPlacePop.this.scaleScrollViewHitchCockMf.setCurScale((int) scaleMF);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$9 */
    class RunnableC10269 implements Runnable {
        RunnableC10269() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVHitchCockStartPlacePop.this.startFirstWT = true;
            double scaleWT = (CameraUtils.getHitchCockStartPlaceWT() - 1.0f) * 10.0f * 2.0f;
            FVHitchCockStartPlacePop.this.horizontalScaleScrollViewHitchCockWT.setCurScale((int) scaleWT);
            float pro = CameraUtils.getHitchCockStartPlaceWT();
            FVHitchCockStartPlacePop.this.cameraManager.setZoom(pro);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$10 */
    class RunnableC101310 implements Runnable {
        RunnableC101310() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVHitchCockStartPlacePop.this.isConnected) {
                FVHitchCockStartPlacePop.this.stirPosition = 0;
                if (FVHitchCockStartPlacePop.this.stirPosition == 0) {
                    FVHitchCockStartPlacePop.this.setBackgroundColorSelect(FVHitchCockStartPlacePop.this.stirPosition);
                }
            }
            FVHitchCockStartPlacePop.this.context.getResources().getColor(2131624138);
            int mStartColorPsRestart0 = FVHitchCockStartPlacePop.this.context.getResources().getColor(2131623990);
            int mEndColor0 = FVHitchCockStartPlacePop.this.context.getResources().getColor(2131624133);
            FVHitchCockStartPlacePop.this.horizontalScaleScrollViewHitchCockWT.setColor(mStartColorPsRestart0, mEndColor0);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106980:
                Log.e("--------------", "-------- 退出移动摄影, 返回上一级弹框 -----");
                if (this.pop != null) {
                    Util.sendIntEventMessge(10008);
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setIsHitchCockRecordUI(false);
                    this.pop.dismiss();
                }
                if (this.pop2 != null) {
                    FVMoveTimelapseSmoothPop.setPopDismiss(this.pop2);
                }
                break;
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 31 && this.pop != null) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVHitchCockStartPlacePop  ");
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVTimeLapsePop  210 波轮拨动向下   第一刻度尺,向右滑动   第一刻度尺,向右滑动   向右");
                            int pos = this.curScrollScaleWT + 10;
                            int numMax = ((Util.getDrawScaleWTMax() * 2) / 10) * 10;
                            if (pos > numMax) {
                                pos = numMax;
                            }
                            this.horizontalScaleScrollViewHitchCockWT.setCurScale(pos);
                            break;
                        } else if (this.stirPosition == 1) {
                            if (!CameraUtils.getHitchCockStartPlaceStringMF().equals("AF")) {
                                int pos2 = this.curScrollScaleMf + 1;
                                int numMax2 = Util.getDrawScaleMFMax() - 10;
                                if (pos2 > numMax2) {
                                    pos2 = numMax2;
                                }
                                this.scaleScrollViewHitchCockMf.setCurScale(pos2);
                            }
                            break;
                        } else if (this.stirPosition == 2) {
                        }
                    } else {
                        this.stirPosition--;
                        if (this.stirPosition < 0) {
                            this.stirPosition = 0;
                        }
                        setBackgroundColorSelect(this.stirPosition);
                        break;
                    }
                }
                break;
            case 107702:
                if (CameraUtils.getFrameLayerNumber() == 31 && this.pop != null) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向下   向下   向下    FVHitchCockStartPlacePop  ");
                    if (this.scaleSlide) {
                        if (this.stirPosition == 0) {
                            Log.e("-----------------", "----------  7777  8888  9999   ------- FVTimeLapsePop  210 波轮拨动向上   第一刻度尺,向左滑动   第一刻度尺,向左滑动   向左");
                            int pos3 = this.curScrollScaleWT - 10;
                            if (pos3 < 0) {
                                pos3 = 0;
                            }
                            this.horizontalScaleScrollViewHitchCockWT.setCurScale(pos3);
                            break;
                        } else if (this.stirPosition == 1 && !CameraUtils.getHitchCockStartPlaceStringMF().equals("AF")) {
                            int pos4 = this.curScrollScaleMf - 1;
                            if (pos4 < 0) {
                                pos4 = 0;
                            }
                            this.scaleScrollViewHitchCockMf.setCurScale(pos4);
                            break;
                        }
                    } else {
                        this.stirPosition++;
                        if (this.stirPosition > 2) {
                            this.stirPosition = 2;
                        }
                        setBackgroundColorSelect(this.stirPosition);
                        break;
                    }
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
                        this.horizontalScaleScrollViewHitchCockWT.setColor(mStartColorPs0, mEndColor0);
                    } else {
                        this.mContext.getResources().getColor(2131624138);
                        int mStartColorPsRestart0 = this.mContext.getResources().getColor(2131623990);
                        int mEndColor1 = this.mContext.getResources().getColor(2131624133);
                        this.horizontalScaleScrollViewHitchCockWT.setColor(mStartColorPsRestart0, mEndColor1);
                    }
                } else if (this.stirPosition == 1) {
                    if (CameraUtils.getHitchCockStartPlaceStringMF().equals("AF")) {
                        this.scaleSlide = false;
                    } else if (this.scaleSlide) {
                        int mStartColorPs1 = this.mContext.getResources().getColor(2131624138);
                        this.mContext.getResources().getColor(2131623990);
                        int mEndColor2 = this.mContext.getResources().getColor(2131624133);
                        this.scaleScrollViewHitchCockMf.setColor(mStartColorPs1, mEndColor2);
                    } else {
                        this.mContext.getResources().getColor(2131624138);
                        int mStartColorPsRestart1 = this.mContext.getResources().getColor(2131623990);
                        int mEndColor3 = this.mContext.getResources().getColor(2131624133);
                        this.scaleScrollViewHitchCockMf.setColor(mStartColorPsRestart1, mEndColor3);
                    }
                } else if (this.stirPosition == 2) {
                    this.scaleSlide = false;
                    hitchCockStartPlacePopNextClick();
                }
                break;
            case 107704:
                Log.e("-----------------", "----------  7777  8888  9999   -------  FVHitchCockStartPlacePop");
                if (CameraUtils.getFrameLayerNumber() == 31) {
                    hitchCockStartPlacePopReturnClick();
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 31) {
                    if (this.pop != null) {
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                    }
                    EventBus.getDefault().unregister(this);
                    CameraUtils.setMoveTimelapseIng(false);
                    CameraUtils.setIsHitchCockRecordUI(false);
                    this.cameraManager.enableMFMode(false);
                    this.cameraManager.enableManualMode(false);
                    CameraUtils.setHitchCockStartPlaceWT(1.0f);
                    CameraUtils.setHitchCockStartPlaceMF(0.0d);
                    CameraUtils.setHitchCockEndPlaceWT(1.0f);
                    CameraUtils.setHitchCockEndPlaceMF(0.0d);
                    CameraUtils.setHitchCockStartPlaceStringMF("AF");
                    CameraUtils.setHitchCockEndPlaceStringMF("AF");
                    this.cameraManager.setZoom(1.0f);
                }
                break;
        }
    }

    private void hitchCockStartPlacePopReturnClick() {
        if (this.isConnected) {
            MoveTimelapseUtil.getInstance().cancelShoot();
        }
        if (this.pop != null) {
            this.pop.dismiss();
        }
        Util.sendIntEventMessge(10008);
        CameraUtils.setMoveTimelapseIng(false);
        CameraUtils.setIsHitchCockRecordUI(false);
        EventBus.getDefault().unregister(this);
        this.cameraManager.enableMFMode(false);
        this.cameraManager.enableManualMode(false);
        CameraUtils.setHitchCockStartPlaceWT(1.0f);
        CameraUtils.setHitchCockStartPlaceMF(0.0d);
        CameraUtils.setHitchCockEndPlaceWT(1.0f);
        CameraUtils.setHitchCockEndPlaceMF(0.0d);
        CameraUtils.setHitchCockStartPlaceStringMF("AF");
        CameraUtils.setHitchCockEndPlaceStringMF("AF");
        this.cameraManager.setZoom(1.0f);
    }

    private void hitchCockStartPlacePopNextClick() {
        EventBus.getDefault().unregister(this);
        if (!this.cameraManager.isMaunalFocus()) {
            double focusDistance = this.cameraManager.getFocusDistance();
            CameraUtils.setHitchCockStartPlaceMF(focusDistance);
        }
        CameraUtils.setHitchCockEndPlaceWT(1.0f);
        showHitchCockEndplacePop();
    }

    public void setPop(PopupWindow pop, FVHitchCockStartPlacePop hitchCockPop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C101411(hitchCockPop));
        }
        CameraUtils.setFrameLayerNumber(31);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$11 */
    class C101411 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVHitchCockStartPlacePop val$hitchCockPop;

        C101411(FVHitchCockStartPlacePop fVHitchCockStartPlacePop) {
            this.val$hitchCockPop = fVHitchCockStartPlacePop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVHitchCockStartPlacePop.this.context.unregisterReceiver(FVHitchCockStartPlacePop.this.broad);
            EventBus.getDefault().unregister(this.val$hitchCockPop);
            Util.sendIntEventMessge(100010);
            SPUtils.put(FVHitchCockStartPlacePop.this.context, "pop_show_outside_click_interceptor", false);
        }
    }

    public View getView() {
        return this.view;
    }

    private void showHitchCockEndplacePop() {
        if (this.pop != null) {
            this.pop.dismiss();
        }
        CameraUtils.setScaleScrollViewMFMaxNums(this.cameraManager.getMinFocusDistance() + 1.0f);
        if (this.cameraManager.getCameraManagerType() != 1) {
            double maxZoom = ((double) this.cameraManager.getMaxZoom()) - 1.0d;
            CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
        }
        Util.sendIntEventMessge(10009);
        Point deviceSize = Util.getDeviceSize(this.context);
        int height = deviceSize.y - Util.dip2px(this.context, 10.0f);
        FVHitchCockEndPlacePop hitchCockEndPop = new FVHitchCockEndPlacePop();
        hitchCockEndPop.init(this.context, this.parentView, false);
        PopupWindow pop2 = new PopupWindow(hitchCockEndPop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427748);
        pop2.setOutsideTouchable(false);
        hitchCockEndPop.setPop(pop2, hitchCockEndPop);
        int right = this.parentView.getRight() + Util.dip2px(this.context, 2.0f);
        pop2.showAtLocation(this.parentView, 17, 17, 17);
        SPUtils.put(this.context, "pop_show_outside_click_interceptor", true);
    }

    private void scaleMfToAfOnClick() {
        this.horizontal_scale_mf_text_af.setBackgroundResource(2130837624);
        this.horizontal_scale_mf_text_mf.setBackgroundResource(2130837640);
        this.horizontal_scale_mf_text_af.setTextColor(this.context.getResources().getColor(2131624133));
        this.horizontal_scale_mf_text_mf.setTextColor(this.context.getResources().getColor(2131623992));
        this.horizontalScaleMf_linear.setVisibility(0);
        if (this.scaleScrollViewHitchCockMfToAf.getVisibility() == 8) {
            this.horizontalScaleMf_linear.setVisibility(0);
            this.scaleScrollViewHitchCockMfToAf.setVisibility(0);
            this.scaleScrollViewHitchCockMf.setVisibility(8);
            if (this.cameraManager.isMaunalFocus()) {
                this.cameraManager.enableMFMode(false);
            }
            new Handler().postDelayed(new RunnableC101512(), 300L);
        }
        CameraUtils.setHitchCockStartPlaceStringMF("AF");
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$12 */
    class RunnableC101512 implements Runnable {
        RunnableC101512() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVHitchCockStartPlacePop.this.scaleScrollViewHitchCockMfToAf.setCurScale(0);
        }
    }

    private void scaleMfToMfOnClick() {
        this.horizontal_scale_mf_text_af.setBackgroundResource(2130837639);
        this.horizontal_scale_mf_text_mf.setBackgroundResource(2130837625);
        this.horizontal_scale_mf_text_af.setTextColor(this.context.getResources().getColor(2131623992));
        this.horizontal_scale_mf_text_mf.setTextColor(this.context.getResources().getColor(2131624133));
        this.horizontalScaleMf_linear.setVisibility(8);
        if (this.scaleScrollViewHitchCockMf.getVisibility() == 8) {
            this.horizontalScaleMf_linear.setVisibility(8);
            this.scaleScrollViewHitchCockMfToAf.setCurScale(30);
            this.scaleScrollViewHitchCockMfToAf.setVisibility(8);
            this.scaleScrollViewHitchCockMf.setVisibility(0);
            if (!this.cameraManager.isMaunalFocus()) {
                this.cameraManager.enableMFMode(true);
            }
            new Handler().postDelayed(new RunnableC101613(), 300L);
        }
        CameraUtils.setHitchCockStartPlaceStringMF("MF");
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$13 */
    class RunnableC101613 implements Runnable {
        RunnableC101613() {
        }

        @Override // java.lang.Runnable
        public void run() {
            double focusDistance = FVHitchCockStartPlacePop.this.cameraManager.getFocusDistance();
            int mf = (int) (10.0d * focusDistance);
            FVHitchCockStartPlacePop.this.scaleScrollViewHitchCockMf.setCurScale(mf);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131756070:
                hitchCockStartPlacePopReturnClick();
                break;
            case 2131756106:
                hitchCockStartPlacePopNextClick();
                break;
            case 2131756110:
                this.horizontal_scale_mf_text_af.setBackgroundResource(2130837624);
                this.horizontal_scale_mf_text_mf.setBackgroundResource(2130837640);
                this.horizontal_scale_mf_text_af.setTextColor(this.context.getResources().getColor(2131624133));
                this.horizontal_scale_mf_text_mf.setTextColor(this.context.getResources().getColor(2131623992));
                this.horizontalScaleMf_linear.setVisibility(0);
                if (this.scaleScrollViewHitchCockMfToAf.getVisibility() == 8) {
                    this.horizontalScaleMf_linear.setVisibility(0);
                    this.scaleScrollViewHitchCockMfToAf.setVisibility(0);
                    this.scaleScrollViewHitchCockMf.setVisibility(8);
                    if (this.cameraManager.isMaunalFocus()) {
                        this.cameraManager.enableMFMode(false);
                    }
                    new Handler().postDelayed(new RunnableC101714(), 300L);
                }
                CameraUtils.setHitchCockStartPlaceStringMF("AF");
                if (CameraUtils.getCurrentPageIndex() == 2 && this.stirPosition == 1) {
                    this.scaleSlide = false;
                    break;
                }
                break;
            case 2131756111:
                this.horizontal_scale_mf_text_af.setBackgroundResource(2130837639);
                this.horizontal_scale_mf_text_mf.setBackgroundResource(2130837625);
                this.horizontal_scale_mf_text_af.setTextColor(this.context.getResources().getColor(2131623992));
                this.horizontal_scale_mf_text_mf.setTextColor(this.context.getResources().getColor(2131624133));
                this.horizontalScaleMf_linear.setVisibility(8);
                if (this.scaleScrollViewHitchCockMf.getVisibility() == 8) {
                    this.horizontalScaleMf_linear.setVisibility(8);
                    this.scaleScrollViewHitchCockMfToAf.setCurScale(30);
                    this.scaleScrollViewHitchCockMfToAf.setVisibility(8);
                    this.scaleScrollViewHitchCockMf.setVisibility(0);
                    if (!this.cameraManager.isMaunalFocus()) {
                        this.cameraManager.enableMFMode(true);
                    }
                    new Handler().postDelayed(new RunnableC101815(), 300L);
                    if (CameraUtils.getCurrentPageIndex() == 2 && this.stirPosition == 1) {
                        this.scaleSlide = false;
                        this.mContext.getResources().getColor(2131624138);
                        int mStartColorPsRestart0 = this.mContext.getResources().getColor(2131623990);
                        int mEndColor0 = this.mContext.getResources().getColor(2131624133);
                        this.scaleScrollViewHitchCockMf.setColor(mStartColorPsRestart0, mEndColor0);
                    }
                }
                CameraUtils.setHitchCockStartPlaceStringMF("MF");
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$14 */
    class RunnableC101714 implements Runnable {
        RunnableC101714() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVHitchCockStartPlacePop.this.scaleScrollViewHitchCockMfToAf.setCurScale(0);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVHitchCockStartPlacePop$15 */
    class RunnableC101815 implements Runnable {
        RunnableC101815() {
        }

        @Override // java.lang.Runnable
        public void run() {
            double focusDistance = FVHitchCockStartPlacePop.this.cameraManager.getFocusDistance();
            int mf = (int) (10.0d * focusDistance);
            FVHitchCockStartPlacePop.this.scaleScrollViewHitchCockMf.setCurScale(mf);
        }
    }
}
