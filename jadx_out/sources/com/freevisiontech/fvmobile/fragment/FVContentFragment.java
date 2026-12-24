package com.freevisiontech.fvmobile.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.hardware.Camera;
import android.hardware.camera2.DngCreator;
import android.hardware.camera2.params.RggbChannelVector;
import android.media.Image;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.app.AlertDialog;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Range;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.OrientationEventListener;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.Chronometer;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.cameralib.FVCamereManagerCallback;
import com.freevisiontech.cameralib.Size;
import com.freevisiontech.cameralib.impl.Camera2.Camera2Manager;
import com.freevisiontech.cameralib.view.CameraView;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.BackgroundMusic;
import com.freevisiontech.fvmobile.utility.CameraExclusiveUtils;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.freevisiontech.fvmobile.widget.FVCountTimer;
import com.freevisiontech.fvmobile.widget.FVHitchCockCountTimer;
import com.freevisiontech.fvmobile.widget.FVMarkPointChangeSettingPop;
import com.freevisiontech.fvmobile.widget.FVProgressCountTimer;
import com.freevisiontech.fvmobile.widget.scale.BaseScaleViewEV;
import com.freevisiontech.fvmobile.widget.scale.BaseScaleViewIsoTwo;
import com.freevisiontech.fvmobile.widget.scale.BaseScaleViewMf;
import com.freevisiontech.fvmobile.widget.scale.BaseScaleViewShutter;
import com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWT;
import com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWbTwo;
import com.freevisiontech.fvmobile.widget.scale.HorizontalScaleScrollViewEV;
import com.freevisiontech.fvmobile.widget.scale.HorizontalScaleScrollViewIsoTwo;
import com.freevisiontech.fvmobile.widget.scale.HorizontalScaleScrollViewMf;
import com.freevisiontech.fvmobile.widget.scale.HorizontalScaleScrollViewShutter;
import com.freevisiontech.fvmobile.widget.scale.HorizontalScaleScrollViewWT;
import com.freevisiontech.fvmobile.widget.scale.HorizontalScaleScrollViewWbTwo;
import com.freevisiontech.fvmobile.widget.view.CustomSurfaceView;
import com.freevisiontech.tracking.FVTrackObserver;
import com.freevisiontech.utils.ScreenOrientationUtil;
import com.github.kayvannj.permission_utils.Func;
import com.github.kayvannj.permission_utils.PermissionUtil;
import com.lzy.okgo.utils.HttpUtils;
import com.vise.log.ViseLog;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Timer;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVContentFragment extends Fragment implements SeekBar.OnSeekBarChangeListener, View.OnClickListener {
    public static final int Progress_Rotation_0 = 0;
    public static final int Progress_Rotation_180 = 180;
    public static final int Progress_Rotation_270 = 270;
    public static final int Progress_Rotation_90 = 90;
    private static final int REQUEST_AUDIO_PERMISSION = 26;
    private static final int REQUEST_CAMERA_PERMISSION = 25;
    public static final int Rotation_0 = 0;
    public static final int Rotation_180 = 180;
    public static final int Rotation_270 = 270;
    public static final int Rotation_90 = 90;
    public static final int SCALE_SCROLL_REVOLVE = 400;
    public static final int SHADOW_MODE = 300;
    private ObjectAnimator alpha;
    private int angle;
    private int angleScrollScale;
    private OrientationBroad broad;

    @Bind({2131755749})
    TextView btnFullShotCancel;

    @Bind({2131755658})
    ImageView btnManualFocus;
    private FVCameraManager cameraManager;
    private CameraZoomExpoThread cameraZoomExpoThread;
    private CameraZoomThread cameraZoomThread;

    @Bind({2131755728})
    TextView chro_all_timer;

    @Bind({2131755726})
    Chronometer chro_timer;

    @Bind({2131755651})
    RelativeLayout contentLayout;

    @Bind({2131755746})
    RelativeLayout content_layout_parameter_display;

    @Bind({2131755745})
    RelativeLayout content_layout_scale;
    private FVCountTimer countTimer;
    private int curBrightOld;
    private int curBrightScale;
    private int curBrightScaleOld;
    int curScrollScaleEV;
    int curScrollScaleEVOld;
    int curScrollScaleGetISO;
    int curScrollScaleGetISOOld;
    int curScrollScaleGetWB;
    int curScrollScaleGetWBOld;
    int curScrollScaleISO;
    int curScrollScaleISOOld;
    int curScrollScaleMf;
    int curScrollScaleMfOld;
    int curScrollScaleShutter;
    int curScrollScaleShutterOld;
    int curScrollScaleWB;
    int curScrollScaleWBOld;
    int curScrollScaleWT;
    int curScrollScaleWTOld;
    private CustomSurfaceView customSurfaceView;
    private float downX;
    private float downX2;
    private float downY;
    private float downY2;
    private Handler expoMixHandler;
    private LinearLayout frag_content_parameter_display_linear;
    private LinearLayout frag_content_scale_linear;
    private ImageView frag_content_scale_linear_image_left;
    private ImageView frag_content_scale_linear_image_right;
    private LinearLayout frag_content_scale_linear_place_buttom;
    private LinearLayout frag_content_scale_linear_place_top;

    @Bind({2131755710})
    LinearLayout fragment_content_two_ll;
    private int ftProgressOld;
    private int heightPingMu;
    private FVHitchCockCountTimer hitchCockCountTimer;
    private HorizontalScaleScrollViewWbTwo horizontalScaleWbTwo;
    private TextView horizontal_parameter_display_ev_textview;
    private TextView horizontal_parameter_display_iso_textview;
    private TextView horizontal_parameter_display_mf_textview;
    private TextView horizontal_parameter_display_shutter_textview;
    private TextView horizontal_parameter_display_wb_textview;
    private TextView horizontal_parameter_display_wt_textview;
    private TextView horizontal_scale_ev_text_title;
    private TextView horizontal_scale_ev_textview;
    private TextView horizontal_scale_iso_text_title;
    private TextView horizontal_scale_iso_textview;
    private TextView horizontal_scale_mf_text_title;
    private TextView horizontal_scale_mf_textview;
    private TextView horizontal_scale_shutter_text_title;
    private TextView horizontal_scale_shutter_textview;
    private TextView horizontal_scale_wb_text_title;
    private TextView horizontal_scale_wb_textview;
    private TextView horizontal_scale_wt_text_title;
    private TextView horizontal_scale_wt_textview;

    @Bind({2131755718})
    TextView ic_seekbar_content_thumb_bubble_text;

    @Bind({2131755748})
    ImageView iconFullShot;

    @Bind({2131755653})
    ImageView iconGriding;

    @Bind({2131755761})
    ImageView iv_gradienter_bg;

    @Bind({2131755762})
    ImageView iv_gradienter_white;
    private ImageView iv_hand_model_scroll_draw_pointer;

    @Bind({2131755715})
    ImageView iv_mark_quit_out;

    @Bind({2131755723})
    ImageView iv_mark_quit_out_vertical;

    @Bind({2131755712})
    ImageView iv_mark_setting_menu;

    @Bind({2131755720})
    ImageView iv_mark_setting_menu_vertical;

    @Bind({2131755724})
    LinearLayout linear_timer;

    @Bind({2131755730})
    ProgressBar linear_timer_progress_bar;

    @Bind({2131755731})
    RecyclerView linear_timer_progress_recycler;

    @Bind({2131755747})
    LinearLayout llFullShot;

    @Bind({2131755654})
    LinearLayout llSeekbar;

    @Bind({2131755716})
    LinearLayout llSeekbarInside;

    @Bind({2131755711})
    LinearLayout ll_mark_point;

    @Bind({2131755713})
    TextView ll_mark_point_a;

    @Bind({2131755721})
    TextView ll_mark_point_a_vertical;

    @Bind({2131755714})
    TextView ll_mark_point_b;

    @Bind({2131755722})
    TextView ll_mark_point_b_vertical;

    @Bind({2131755719})
    LinearLayout ll_mark_point_vertical;

    @Bind({2131755717})
    LinearLayout ll_seekbar_inside_down;

    @Bind({2131755732})
    LinearLayout ll_setting_x_mf;

    @Bind({2131755733})
    TextView ll_setting_x_mf_value;

    @Bind({2131755734})
    LinearLayout ll_start_video_recording_resolution_fps;
    private Context mContext;
    private MyRecordingCountDownTimer mMyRecordingCountDownTimer;
    private OrientationEventListener mOrEventAngleListener;
    private VelocityTracker mTracker;
    private Handler myMixHandler;

    @Bind({2131755752})
    ProgressBar pbSynthesis;
    private int progressHandlerOld;
    private int progressOld;
    private PermissionUtil.PermissionRequestObject requestObject;

    @Bind({2131755757})
    RelativeLayout rlBright;

    @Bind({2131755754})
    RelativeLayout rlBright2;

    @Bind({2131755657})
    RelativeLayout rlFocus;

    @Bind({2131755750})
    RelativeLayout rlPhotoSynthesis;

    @Bind({2131755753})
    RelativeLayout rl_focus_relative;

    @Bind({2131755729})
    RelativeLayout rl_timer_progress_bar;
    private HorizontalScaleScrollViewEV scaleScrollViewEV;
    private HorizontalScaleScrollViewIsoTwo scaleScrollViewIsoTwo;
    private HorizontalScaleScrollViewMf scaleScrollViewMf;
    private HorizontalScaleScrollViewShutter scaleScrollViewShutter;
    private HorizontalScaleScrollViewWT scaleScrollViewWT;
    private SeekBar seekbarBrightness;

    @Bind({2131755756})
    SeekBar seekbarBrightness2;
    private SeekBar seekbarFocalLength;

    @Bind({2131755755})
    View seekbar_brightness2_view;

    @Bind({2131755758})
    View seekbar_brightness_view;
    private AnimatorSet set;
    private float setMFValueOld;
    private CameraView surfaceView;

    @Bind({2131755742})
    Chronometer timer;

    @Bind({2131755738})
    Chronometer timer_horizontal;

    @Bind({2131755744})
    TextView timer_size_all;

    @Bind({2131755740})
    TextView timer_size_all_horizontal;

    @Bind({2131755743})
    TextView timer_size_all_view;

    @Bind({2131755739})
    TextView timer_size_all_view_horizontal;

    @Bind({2131755741})
    LinearLayout timer_video_record_start_linear;

    @Bind({2131755737})
    LinearLayout timer_video_record_start_linear_horizontal;

    @Bind({2131755656})
    TextView tvTimer;

    @Bind({2131755727})
    TextView tv_chro_all_timer_center;

    @Bind({2131755759})
    ImageView tv_setting_x_point_location_a;

    @Bind({2131755760})
    ImageView tv_setting_x_point_location_b;

    @Bind({2131755736})
    TextView tx_start_video_recording_fps;

    @Bind({2131755735})
    TextView tx_start_video_recording_resolution;
    private View view;
    private View viewParameterDisplay;
    private View viewScale;
    private int widthPingMu;
    private int xSpeed;
    private int ySpeed;
    private int mStartAngle = 0;
    private int focusStatus = 0;
    private final int GONE_FOCAL_LENGTH = 10;
    private final int GONE_BRIGHTNESS = 16;
    private final int GONE_BRIGHTNESS_EV = 19;
    private final int GONE_SETTING_MARK_MF = 57;
    private final int GONE_RL_FOCUS = 12;
    private final int TAKE_NONE_PHOTO = 13;
    private final int GONE_BRIGHTNESS_NONE = 14;
    private final int LOCK_AUTO_EXPOSURE = 9;
    private final int SCALE_SCROLL_GET_SHUTTER = 31;
    private final int SCALE_SCROLL_GET_ISO = 32;
    private final int SCALE_SCROLL_GET_WB = 33;
    private final int SCALE_SCROLL_GET_MF = 34;
    private final int SCALE_SCROLL_ISO_START = 35;
    private final int PARAMETER_DISPLAY_GET_EV = 36;
    private final int PARAMETER_DISPLAY_GET_SHUTTER = 37;
    private final int PARAMETER_DISPLAY_GET_ISO = 38;
    private final int PARAMETER_DISPLAY_GET_WB = 39;
    private final int PARAMETER_DISPLAY_GET_MF = 41;
    private final int PARAMETER_DISPLAY_GET_WT = 42;
    private final int SCALE_SCROLL_VIEW_BLUE_VISIBLE_EV = 51;
    private final int SCALE_SCROLL_VIEW_BLUE_VISIBLE_SHUTTER = 52;
    private final int SCALE_SCROLL_VIEW_BLUE_VISIBLE_ISO = 53;
    private final int SCALE_SCROLL_VIEW_BLUE_VISIBLE_WB = 54;
    private final int SCALE_SCROLL_VIEW_BLUE_VISIBLE_MF = 55;
    private final int SCALE_SCROLL_VIEW_BLUE_VISIBLE_WT = 56;
    private final int HAND_MODEL_BG_COLOR_WHITE = 59;
    private final int HAND_MODEL_BG_COLOR_YELLOW = 61;
    private final int SEND_TO_HANDLER_ONE = 71;
    private final int SEND_TO_HANDLER_TWO = 72;
    private final int SEND_TO_HANDLER_MIX_ONE = 81;
    private final int SEND_TO_HANDLER_MIX_TWO = 82;
    private boolean isZoomMode = false;
    private boolean isBrightUp = false;
    private float startDistance = 0.0f;
    private int curFocusLength = 0;
    private int curBright = 0;
    private int curBrightProgress = 50;
    private boolean onResume = false;
    private boolean isShadowShowing = false;
    private boolean camera_hand_model = false;
    private int zoom = 0;
    private Handler handler = new HandlerC07631();
    private boolean onLongClickTouch = false;
    private boolean useCamera2 = true;
    private String systemModel = "";
    private Boolean startShutter = false;
    private Boolean startISO = false;
    private Boolean startWB = false;
    private Boolean startMF = false;
    private Boolean startShutterNew = false;
    private Boolean startISONew = false;
    private Boolean startWT = false;
    private Boolean startEV = false;
    private boolean gradienterColorYellow = false;
    Timer zoomTimer = new Timer();
    LinkedList<Integer> zoomQueue = new LinkedList<>();
    Handler myHandler = new HandlerC081658();
    Handler expoHandler = new HandlerC081759();
    private Handler mRotateHandler = new HandlerC082667();

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1 */
    class HandlerC07631 extends Handler {
        HandlerC07631() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Range<Long> range;
            Range<Long> range2;
            long ranMax;
            switch (msg.what) {
                case 0:
                    FVContentFragment.this.llSeekbarInside.setRotation(0.0f);
                    FVContentFragment.this.rlBright.setVisibility(0);
                    FVContentFragment.this.rlBright2.setVisibility(8);
                    if (FVContentFragment.this.mStartAngle == -270) {
                        FVContentFragment.this.rotateView(-360, FVContentFragment.this.tvTimer, FVContentFragment.this.rlFocus, FVContentFragment.this.ll_start_video_recording_resolution_fps, FVContentFragment.this.ll_setting_x_mf);
                    } else {
                        FVContentFragment.this.rotateView(0, FVContentFragment.this.tvTimer, FVContentFragment.this.rlFocus, FVContentFragment.this.ll_start_video_recording_resolution_fps, FVContentFragment.this.ll_setting_x_mf);
                    }
                    if (FVContentFragment.this.viewScale != null) {
                        int left = (FVContentFragment.this.widthPingMu - Util.dip2px(FVContentFragment.this.mContext, 345.0f)) / 2;
                        int top = (FVContentFragment.this.heightPingMu - Util.dip2px(FVContentFragment.this.mContext, 345.0f)) - Util.dip2px(FVContentFragment.this.mContext, 22.0f);
                        RelativeLayout.LayoutParams lpsScale = (RelativeLayout.LayoutParams) FVContentFragment.this.content_layout_scale.getLayoutParams();
                        lpsScale.setMargins(left, top, 0, 0);
                        FVContentFragment.this.content_layout_scale.setLayoutParams(lpsScale);
                        FVContentFragment.this.frag_content_scale_linear = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755679);
                        FVContentFragment.this.frag_content_scale_linear.setRotation(0.0f);
                        FVContentFragment.this.frag_content_scale_linear_place_top = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755680);
                        FVContentFragment.this.frag_content_scale_linear_place_buttom = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755709);
                        FVContentFragment.this.frag_content_scale_linear_place_top.setVisibility(0);
                        FVContentFragment.this.frag_content_scale_linear_place_buttom.setVisibility(8);
                    }
                    if (FVContentFragment.this.ll_mark_point.getVisibility() == 0 || FVContentFragment.this.ll_mark_point_vertical.getVisibility() == 0) {
                        FVContentFragment.this.ll_mark_point.setVisibility(0);
                        FVContentFragment.this.ll_mark_point_vertical.setVisibility(8);
                        FVContentFragment.this.ll_mark_point.setRotation(0.0f);
                    }
                    if (CameraUtils.isRecordingIng() && CameraUtils.getBooRecordStarted()) {
                        FVContentFragment.this.timer_horizontal.setVisibility(0);
                        FVContentFragment.this.timer_size_all_horizontal.setVisibility(0);
                        FVContentFragment.this.timer_size_all_view_horizontal.setVisibility(0);
                        FVContentFragment.this.timer_video_record_start_linear_horizontal.setRotation(0.0f);
                        FVContentFragment.this.timer.setVisibility(8);
                        FVContentFragment.this.timer_size_all.setVisibility(8);
                        FVContentFragment.this.timer_size_all_view.setVisibility(8);
                        break;
                    }
                    break;
                case 9:
                    if (FVContentFragment.this.cameraManager != null) {
                        FVContentFragment.this.cameraManager.lockAutoExposure(true);
                    }
                    break;
                case 10:
                    if (FVContentFragment.this.llSeekbar != null) {
                        FVContentFragment.this.llSeekbar.setVisibility(8);
                    }
                    break;
                case 12:
                    FVContentFragment.this.rl_focus_relative.setVisibility(0);
                    break;
                case 13:
                    int picSize = CameraUtils.getMaxSupOrReComPictureSize();
                    if (picSize == 0) {
                    }
                    break;
                case 14:
                    if (FVContentFragment.this.handler != null) {
                        while (FVContentFragment.this.handler.hasMessages(16)) {
                            FVContentFragment.this.handler.removeMessages(16);
                        }
                    }
                    break;
                case 16:
                    Log.e("------------", "------ 收到了8秒消失的消息 -----");
                    if (FVContentFragment.this.rlFocus != null && !FVContentFragment.this.onLongClickTouch) {
                        Log.e("------------", "------ 收到了8秒消失的消息 点击事件执行 -----");
                        FVContentFragment.this.onLongClickTouch = false;
                        FVContentFragment.this.rlFocus.setVisibility(8);
                        FVContentFragment.this.recoverBright();
                        if (!CameraUtils.getBooRecordStarted()) {
                            FVContentFragment.this.setAutoFocusModeNewCameraOpen();
                        } else {
                            int camera_focus = ((Integer) SPUtils.get(FVContentFragment.this.getActivity(), "camera_focus_lock_or_move", 107040)).intValue();
                            if (camera_focus == 107040) {
                                FVContentFragment.this.setAutoFocusModeNewCameraOpen();
                            }
                        }
                        FVContentFragment.this.cameraManager.lockAutoExposure(false);
                        break;
                    }
                    break;
                case 19:
                    FVContentFragment.this.onLongClickTouch = false;
                    if (FVContentFragment.this.rlFocus != null && FVContentFragment.this.rlFocus.getVisibility() == 0) {
                        FVContentFragment.this.rlFocus.setVisibility(8);
                    }
                    FVContentFragment.this.curBright = 0;
                    FVContentFragment.this.curBrightProgress = 50;
                    if (FVContentFragment.this.onResume) {
                        CameraUtils.setCamExposureLengthProgress(50);
                        FVContentFragment.this.seekbarBrightness.setProgress(FVContentFragment.this.curBrightProgress);
                        FVContentFragment.this.seekbarBrightness2.setProgress(FVContentFragment.this.curBrightProgress);
                        FVContentFragment.this.cameraManager.setExposureCompensation(0);
                        CameraUtils.setCamExposureLengthProgress(FVContentFragment.this.curBrightProgress);
                    }
                    if (!CameraUtils.getBooRecordStarted()) {
                        FVContentFragment.this.setAutoFocusModeNewCameraOpen();
                    } else {
                        int camera_focus2 = ((Integer) SPUtils.get(FVContentFragment.this.getActivity(), "camera_focus_lock_or_move", 107040)).intValue();
                        if (camera_focus2 == 107040) {
                            FVContentFragment.this.setAutoFocusModeNewCameraOpen();
                        }
                    }
                    FVContentFragment.this.cameraManager.lockAutoExposure(false);
                    break;
                case 31:
                    ((Long) msg.obj).longValue();
                    if (FVContentFragment.this.curScrollScaleShutter == 0 && (range = CameraUtils.getScaleShutterRange()) != null) {
                        long ranMax2 = ((Long) range.getUpper()).longValue();
                        if (ranMax2 < 500000000) {
                            long ranMax3 = ranMax2 * 2;
                            if (FVContentFragment.this.cameraManager.getExposureTime() != 0) {
                                FVContentFragment.this.horizontal_scale_shutter_textview.setText("1/" + (ranMax3 / FVContentFragment.this.cameraManager.getExposureTime()));
                            }
                        } else if (FVContentFragment.this.cameraManager.getExposureTime() != 0) {
                            FVContentFragment.this.horizontal_scale_shutter_textview.setText("1/" + (1000000000 / FVContentFragment.this.cameraManager.getExposureTime()));
                        }
                        break;
                    }
                    break;
                case 32:
                    int iso = ((Integer) msg.obj).intValue();
                    FVContentFragment.this.horizontal_scale_iso_textview.setText(iso + "");
                    break;
                case 33:
                    int wb = ((Integer) msg.obj).intValue();
                    if (FVContentFragment.this.horizontalScaleWbTwo.getVisibility() != 0) {
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(wb + "");
                    } else if (FVContentFragment.this.curScrollScaleWB >= 40) {
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(wb + "");
                    } else if (FVContentFragment.this.curScrollScaleWB == 0) {
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(2131296649);
                    } else if (FVContentFragment.this.curScrollScaleWB == 10) {
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(2131296648);
                    } else if (FVContentFragment.this.curScrollScaleWB == 20) {
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(2131296650);
                    } else if (FVContentFragment.this.curScrollScaleWB == 30) {
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(2131296651);
                    }
                    break;
                case 34:
                    String mf = (String) msg.obj;
                    FVContentFragment.this.horizontal_scale_mf_textview.setText(CameraUtils.strSubTwoLength(mf) + "");
                    break;
                case 35:
                    FVContentFragment.this.scaleScrollViewIsoTwo.scrollToScaleFirst(-22);
                    FVContentFragment.this.startISO = true;
                    break;
                case 36:
                    int disEv = ((Integer) msg.obj).intValue();
                    if (FVContentFragment.this.horizontal_parameter_display_ev_textview != null) {
                        FVContentFragment.this.horizontal_parameter_display_ev_textview.setText(disEv + "");
                    }
                    break;
                case 37:
                    long exposuretime = ((Long) msg.obj).longValue();
                    String shutterText = "";
                    if (FVContentFragment.this.cameraManager != null && (range2 = FVContentFragment.this.cameraManager.getExposureTimeRange()) != null) {
                        long ranMax4 = ((Long) range2.getUpper()).longValue();
                        if (ranMax4 < 500000000) {
                            ranMax = ranMax4 * 2;
                        } else {
                            ranMax = 1000000000;
                        }
                        shutterText = "1/" + (ranMax / exposuretime);
                    }
                    if (FVContentFragment.this.horizontal_parameter_display_shutter_textview != null) {
                        FVContentFragment.this.horizontal_parameter_display_shutter_textview.setText(shutterText + "");
                    }
                    break;
                case 38:
                    int disIso = ((Integer) msg.obj).intValue();
                    if (FVContentFragment.this.horizontal_parameter_display_iso_textview != null) {
                        FVContentFragment.this.horizontal_parameter_display_iso_textview.setText(disIso + "");
                    }
                    break;
                case 39:
                    int disWb = ((Integer) msg.obj).intValue();
                    if (FVContentFragment.this.horizontal_parameter_display_wb_textview != null) {
                        FVContentFragment.this.horizontal_parameter_display_wb_textview.setText(disWb + "");
                    }
                    break;
                case 41:
                    String disMf = (String) msg.obj;
                    if (FVContentFragment.this.horizontal_parameter_display_mf_textview != null) {
                        FVContentFragment.this.horizontal_parameter_display_mf_textview.setText(disMf + "");
                    }
                    String disWt2 = String.valueOf(CameraUtils.getZoomValue());
                    if (FVContentFragment.this.horizontal_parameter_display_wt_textview != null) {
                        FVContentFragment.this.horizontal_parameter_display_wt_textview.setText(CameraUtils.strSubTwoLength(disWt2) + "");
                    }
                    break;
                case 42:
                    int disWt = ((Integer) msg.obj).intValue();
                    if (FVContentFragment.this.horizontal_parameter_display_wt_textview != null) {
                        FVContentFragment.this.horizontal_parameter_display_wt_textview.setText(disWt + "");
                    }
                    break;
                case 51:
                    if (FVContentFragment.this.scaleScrollViewEV.getVisibility() == 8) {
                        FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
                        FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewEV.setVisibility(0);
                        FVContentFragment.this.setContentHandModelVisiStateValue();
                        if (!FVContentFragment.this.startEV.booleanValue()) {
                            new Handler().postDelayed(new AnonymousClass1(), 200L);
                        }
                        FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_ev_textview, FVContentFragment.this.horizontal_scale_ev_text_title);
                    }
                    break;
                case 52:
                    if (FVContentFragment.this.scaleScrollViewShutter.getVisibility() == 8) {
                        FVContentFragment.this.scaleScrollViewShutter.setVisibility(0);
                        FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
                        FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
                        FVContentFragment.this.setContentHandModelVisiStateValue();
                        if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                            if (FVContentFragment.this.startShutter.booleanValue()) {
                                FVContentFragment.this.startShutter = false;
                                new Handler().postDelayed(new AnonymousClass3(), 200L);
                            } else {
                                new Handler().postDelayed(new AnonymousClass2(), 200L);
                            }
                        } else if (!FVContentFragment.this.startShutter.booleanValue()) {
                            new Handler().postDelayed(new AnonymousClass4(), 200L);
                        }
                        FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_shutter_textview, FVContentFragment.this.horizontal_scale_shutter_text_title);
                    }
                    break;
                case 53:
                    if (FVContentFragment.this.scaleScrollViewIsoTwo.getVisibility() == 8) {
                        FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(0);
                        FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
                        FVContentFragment.this.setContentHandModelVisiStateValue();
                        if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                            if (FVContentFragment.this.startISO.booleanValue()) {
                                FVContentFragment.this.startISO = false;
                                new Handler().postDelayed(new AnonymousClass6(), 200L);
                            } else {
                                new Handler().postDelayed(new AnonymousClass5(), 200L);
                            }
                        } else if (!FVContentFragment.this.startISO.booleanValue()) {
                            new Handler().postDelayed(new AnonymousClass7(), 200L);
                        }
                        FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_iso_textview, FVContentFragment.this.horizontal_scale_iso_text_title);
                    }
                    break;
                case 54:
                    if (FVContentFragment.this.horizontalScaleWbTwo.getVisibility() == 8) {
                        if (!FVContentFragment.this.startWB.booleanValue()) {
                            new Handler().postDelayed(new AnonymousClass8(), 200L);
                        }
                        FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
                        FVContentFragment.this.horizontalScaleWbTwo.setVisibility(0);
                        FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
                        FVContentFragment.this.setContentHandModelVisiStateValue();
                        FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_wb_textview, FVContentFragment.this.horizontal_scale_wb_text_title);
                    }
                    break;
                case 55:
                    if (FVContentFragment.this.scaleScrollViewMf.getVisibility() == 8) {
                        FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
                        FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewMf.setVisibility(0);
                        FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
                        FVContentFragment.this.setContentHandModelVisiStateValue();
                        if (!FVContentFragment.this.startMF.booleanValue()) {
                            new Handler().postDelayed(new AnonymousClass9(), 200L);
                        }
                        FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_mf_textview, FVContentFragment.this.horizontal_scale_mf_text_title);
                    }
                    break;
                case 56:
                    if (FVContentFragment.this.scaleScrollViewWT.getVisibility() == 8) {
                        FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
                        FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
                        FVContentFragment.this.scaleScrollViewWT.setVisibility(0);
                        FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
                        FVContentFragment.this.setContentHandModelVisiStateValue();
                        if (!FVContentFragment.this.startWT.booleanValue()) {
                            new Handler().postDelayed(new AnonymousClass10(), 200L);
                        }
                        FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_wt_textview, FVContentFragment.this.horizontal_scale_wt_text_title);
                    }
                    break;
                case 57:
                    if (FVContentFragment.this.ll_setting_x_mf.getVisibility() == 0) {
                        FVContentFragment.this.ll_setting_x_mf.setVisibility(8);
                    }
                    break;
                case 59:
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        FVContentFragment.this.setCameraHandModelBgColor(false);
                    }
                    break;
                case 61:
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        FVContentFragment.this.setCameraHandModelBgColor(true);
                    }
                    break;
                case 90:
                    FVContentFragment.this.llSeekbarInside.setRotation(180.0f);
                    FVContentFragment.this.rlBright.setVisibility(0);
                    FVContentFragment.this.rlBright2.setVisibility(8);
                    if (FVContentFragment.this.focusStatus == 1) {
                        FVContentFragment.this.rlBright2.setVisibility(0);
                        FVContentFragment.this.rlBright.setVisibility(8);
                    }
                    if (FVContentFragment.this.mStartAngle == -360) {
                        FVContentFragment.this.mStartAngle = 0;
                    }
                    FVContentFragment.this.rotateView(-90, FVContentFragment.this.tvTimer, FVContentFragment.this.rlFocus, FVContentFragment.this.ll_start_video_recording_resolution_fps, FVContentFragment.this.ll_setting_x_mf);
                    if (FVContentFragment.this.viewScale != null) {
                        int left2 = (FVContentFragment.this.widthPingMu - Util.dip2px(FVContentFragment.this.mContext, 345.0f)) / 2;
                        int top2 = (FVContentFragment.this.heightPingMu - Util.dip2px(FVContentFragment.this.mContext, 345.0f)) / 2;
                        RelativeLayout.LayoutParams lpsScale2 = (RelativeLayout.LayoutParams) FVContentFragment.this.content_layout_scale.getLayoutParams();
                        lpsScale2.setMargins(left2 + 140, top2, 0, 0);
                        FVContentFragment.this.content_layout_scale.setLayoutParams(lpsScale2);
                        FVContentFragment.this.frag_content_scale_linear = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755679);
                        FVContentFragment.this.frag_content_scale_linear.setRotation(-90.0f);
                        FVContentFragment.this.frag_content_scale_linear_place_top = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755680);
                        FVContentFragment.this.frag_content_scale_linear_place_buttom = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755709);
                        FVContentFragment.this.frag_content_scale_linear_place_top.setVisibility(0);
                        FVContentFragment.this.frag_content_scale_linear_place_buttom.setVisibility(8);
                        Log.e("----------------", "----------  6666  7777  8888  ------- 90  Rotation:90");
                    }
                    if (FVContentFragment.this.ll_mark_point.getVisibility() == 0 || FVContentFragment.this.ll_mark_point_vertical.getVisibility() == 0) {
                        FVContentFragment.this.ll_mark_point.setVisibility(8);
                        FVContentFragment.this.ll_mark_point_vertical.setVisibility(0);
                        FVContentFragment.this.ll_mark_point_vertical.setRotation(0.0f);
                    }
                    if (CameraUtils.isRecordingIng() && CameraUtils.getBooRecordStarted()) {
                        FVContentFragment.this.timer_horizontal.setVisibility(8);
                        FVContentFragment.this.timer_size_all_horizontal.setVisibility(8);
                        FVContentFragment.this.timer_size_all_view_horizontal.setVisibility(8);
                        FVContentFragment.this.timer.setVisibility(0);
                        FVContentFragment.this.timer_size_all.setVisibility(0);
                        FVContentFragment.this.timer_size_all_view.setVisibility(0);
                        FVContentFragment.this.timer_video_record_start_linear.setRotation(-90.0f);
                        break;
                    }
                    break;
                case 180:
                    FVContentFragment.this.llSeekbarInside.setRotation(0.0f);
                    FVContentFragment.this.rlBright.setVisibility(0);
                    FVContentFragment.this.rlBright2.setVisibility(8);
                    FVContentFragment.this.rotateView(-180, FVContentFragment.this.tvTimer, FVContentFragment.this.rlFocus, FVContentFragment.this.ll_start_video_recording_resolution_fps, FVContentFragment.this.ll_setting_x_mf);
                    if (FVContentFragment.this.viewScale != null) {
                        int left3 = (FVContentFragment.this.widthPingMu - Util.dip2px(FVContentFragment.this.mContext, 345.0f)) / 2;
                        int top3 = (FVContentFragment.this.heightPingMu - Util.dip2px(FVContentFragment.this.mContext, 345.0f)) / 2;
                        RelativeLayout.LayoutParams lpsScale3 = (RelativeLayout.LayoutParams) FVContentFragment.this.content_layout_scale.getLayoutParams();
                        lpsScale3.setMargins(left3, top3, 0, 0);
                        FVContentFragment.this.content_layout_scale.setLayoutParams(lpsScale3);
                        FVContentFragment.this.frag_content_scale_linear = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755679);
                        FVContentFragment.this.frag_content_scale_linear.setRotation(180.0f);
                        FVContentFragment.this.frag_content_scale_linear_place_top = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755680);
                        FVContentFragment.this.frag_content_scale_linear_place_buttom = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755709);
                        FVContentFragment.this.frag_content_scale_linear_place_top.setVisibility(0);
                        FVContentFragment.this.frag_content_scale_linear_place_buttom.setVisibility(8);
                        Log.e("----------------", "----------  6666  7777  8888  ------- 180  Rotation:180");
                    }
                    if (FVContentFragment.this.ll_mark_point.getVisibility() == 0 || FVContentFragment.this.ll_mark_point_vertical.getVisibility() == 0) {
                        FVContentFragment.this.ll_mark_point.setVisibility(0);
                        FVContentFragment.this.ll_mark_point.setRotation(180.0f);
                        FVContentFragment.this.ll_mark_point_vertical.setVisibility(8);
                    }
                    if (CameraUtils.isRecordingIng() && CameraUtils.getBooRecordStarted()) {
                        FVContentFragment.this.timer_horizontal.setVisibility(0);
                        FVContentFragment.this.timer_size_all_horizontal.setVisibility(0);
                        FVContentFragment.this.timer_size_all_view_horizontal.setVisibility(0);
                        FVContentFragment.this.timer_video_record_start_linear_horizontal.setRotation(180.0f);
                        FVContentFragment.this.timer.setVisibility(8);
                        FVContentFragment.this.timer_size_all.setVisibility(8);
                        FVContentFragment.this.timer_size_all_view.setVisibility(8);
                        break;
                    }
                    break;
                case 270:
                    FVContentFragment.this.llSeekbarInside.setRotation(180.0f);
                    FVContentFragment.this.rlBright.setVisibility(0);
                    FVContentFragment.this.rlBright2.setVisibility(8);
                    if (FVContentFragment.this.focusStatus == 2) {
                        FVContentFragment.this.rlBright2.setVisibility(0);
                        FVContentFragment.this.rlBright.setVisibility(8);
                    }
                    if (FVContentFragment.this.mStartAngle == 0) {
                        FVContentFragment.this.mStartAngle = -360;
                    }
                    FVContentFragment.this.rotateView(-270, FVContentFragment.this.tvTimer, FVContentFragment.this.rlFocus, FVContentFragment.this.ll_start_video_recording_resolution_fps, FVContentFragment.this.ll_setting_x_mf);
                    if (FVContentFragment.this.viewScale != null) {
                        int left4 = (FVContentFragment.this.widthPingMu - Util.dip2px(FVContentFragment.this.mContext, 345.0f)) / 2;
                        int top4 = (FVContentFragment.this.heightPingMu - Util.dip2px(FVContentFragment.this.mContext, 345.0f)) / 2;
                        RelativeLayout.LayoutParams lpsScale4 = (RelativeLayout.LayoutParams) FVContentFragment.this.content_layout_scale.getLayoutParams();
                        lpsScale4.setMargins(left4 + 140, top4, 0, 0);
                        FVContentFragment.this.content_layout_scale.setLayoutParams(lpsScale4);
                        FVContentFragment.this.frag_content_scale_linear = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755679);
                        FVContentFragment.this.frag_content_scale_linear.setRotation(90.0f);
                        FVContentFragment.this.frag_content_scale_linear_place_top = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755680);
                        FVContentFragment.this.frag_content_scale_linear_place_buttom = (LinearLayout) FVContentFragment.this.viewScale.findViewById(2131755709);
                        FVContentFragment.this.frag_content_scale_linear_place_top.setVisibility(8);
                        FVContentFragment.this.frag_content_scale_linear_place_buttom.setVisibility(0);
                        Log.e("----------------", "----------  6666  7777  8888  ------- 270  Rotation:270");
                    }
                    if (FVContentFragment.this.ll_mark_point.getVisibility() == 0 || FVContentFragment.this.ll_mark_point_vertical.getVisibility() == 0) {
                        FVContentFragment.this.ll_mark_point.setVisibility(8);
                        FVContentFragment.this.ll_mark_point_vertical.setVisibility(0);
                        FVContentFragment.this.ll_mark_point_vertical.setRotation(180.0f);
                    }
                    if (CameraUtils.isRecordingIng() && CameraUtils.getBooRecordStarted()) {
                        FVContentFragment.this.timer_horizontal.setVisibility(8);
                        FVContentFragment.this.timer_size_all_horizontal.setVisibility(8);
                        FVContentFragment.this.timer_size_all_view_horizontal.setVisibility(8);
                        FVContentFragment.this.timer.setVisibility(0);
                        FVContentFragment.this.timer_size_all.setVisibility(0);
                        FVContentFragment.this.timer_size_all_view.setVisibility(0);
                        FVContentFragment.this.timer_video_record_start_linear.setRotation(90.0f);
                        break;
                    }
                    break;
                case 300:
                    FVContentFragment.this.showTakePhotoShadow();
                    break;
                case 400:
                    FVContentFragment.this.revolveScrollScaleLinear();
                    break;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int scaEV = (int) (CameraUtils.getScaleScrollViewEVMaxNums() * 10.0d);
                FVContentFragment.this.scaleScrollViewEV.setCurScale(scaEV);
                FVContentFragment.this.startEV = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewShutter.setCurScale(0);
                FVContentFragment.this.startShutter = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewShutter.setCurScale(0);
                FVContentFragment.this.startShutter = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int getScaleShutterNum;
                Range<Long> range = CameraUtils.getScaleShutterRange();
                if (range != null) {
                    long ranMax = ((Long) range.getUpper()).longValue();
                    if (ranMax < 500000000) {
                        getScaleShutterNum = (int) (ranMax / FVContentFragment.this.cameraManager.getExposureTime());
                    } else {
                        getScaleShutterNum = (int) (1000000000 / FVContentFragment.this.cameraManager.getExposureTime());
                    }
                    int scaleShGet = Util.getDrawScaleShutterNumNear(getScaleShutterNum) * 10;
                    FVContentFragment.this.scaleScrollViewShutter.setCurScale(scaleShGet);
                    FVContentFragment.this.startShutter = true;
                }
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$5, reason: invalid class name */
        class AnonymousClass5 implements Runnable {
            AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewIsoTwo.setCurScale(0);
                FVContentFragment.this.startISO = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$6, reason: invalid class name */
        class AnonymousClass6 implements Runnable {
            AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewIsoTwo.setCurScale(0);
                FVContentFragment.this.startISO = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$7, reason: invalid class name */
        class AnonymousClass7 implements Runnable {
            AnonymousClass7() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int scaleGet = Util.getDrawScaleISONumNear(FVContentFragment.this.cameraManager.getISOValue()) * 10;
                FVContentFragment.this.scaleScrollViewIsoTwo.setCurScale(scaleGet);
                FVContentFragment.this.startISO = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$8, reason: invalid class name */
        class AnonymousClass8 implements Runnable {
            AnonymousClass8() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.horizontalScaleWbTwo.setCurScale(40);
                FVContentFragment.this.startWB = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$9, reason: invalid class name */
        class AnonymousClass9 implements Runnable {
            AnonymousClass9() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewMf.setCurScaleFirst(0);
                FVContentFragment.this.startMF = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$1$10, reason: invalid class name */
        class AnonymousClass10 implements Runnable {
            AnonymousClass10() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewWT.setCurScale(0);
                FVContentFragment.this.startWT = true;
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        if (MoveTimelapseUtil.getCameraSelectOneOrTwo() != 0) {
            int camera_mode_pro_or_trad = ((Integer) SPUtils.get(getActivity(), "camera_mode_pro_or_trad", 107085)).intValue();
            if (camera_mode_pro_or_trad == 107085) {
                MoveTimelapseUtil.setCameraSelectOneOrTwo(2);
            } else {
                MoveTimelapseUtil.setCameraSelectOneOrTwo(1);
            }
        } else {
            int camera_mode_switch = ((Integer) SPUtils.get(getActivity(), "camera_mode_pro_or_trad_switch", 107088)).intValue();
            if (camera_mode_switch != 107088) {
                int camera_mode_pro_or_trad2 = ((Integer) SPUtils.get(getActivity(), "camera_mode_pro_or_trad", 107085)).intValue();
                if (camera_mode_pro_or_trad2 == 107085) {
                    MoveTimelapseUtil.setCameraSelectOneOrTwo(2);
                } else {
                    MoveTimelapseUtil.setCameraSelectOneOrTwo(1);
                }
            }
        }
        int cameraLevel = FVCameraManager.GetCameraLevel(getActivity());
        if (MoveTimelapseUtil.getCameraSelectOneOrTwo() != 0) {
            if (MoveTimelapseUtil.getCameraSelectOneOrTwo() == 1) {
                cameraLevel = -1;
            } else {
                cameraLevel = 3;
            }
        }
        if (MoveTimelapseUtil.getCameraSelectOneOrTwo() == 0) {
            if (cameraLevel == 2) {
                this.view = inflater.inflate(2130968706, container, false);
                this.useCamera2 = false;
            } else if (!Util.versionRelease() && cameraLevel == -1) {
                this.view = inflater.inflate(2130968706, container, false);
                this.useCamera2 = false;
            } else {
                this.view = inflater.inflate(2130968705, container, false);
                this.useCamera2 = true;
            }
        } else if (MoveTimelapseUtil.getCameraSelectOneOrTwo() == 2) {
            this.view = inflater.inflate(2130968705, container, false);
            this.useCamera2 = true;
        } else {
            this.view = inflater.inflate(2130968706, container, false);
            this.useCamera2 = false;
        }
        DisplayMetrics dm = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getRealMetrics(dm);
        this.widthPingMu = dm.widthPixels;
        this.heightPingMu = dm.heightPixels;
        CameraUtils.setWidthPingMu(this.widthPingMu);
        CameraUtils.setHeightPingMu(this.heightPingMu);
        Log.e("-------------", "--------------  widthPingMu: " + this.widthPingMu + "  heightPingMu: " + this.heightPingMu);
        this.surfaceView = (CameraView) this.view.findViewById(2131755652);
        this.seekbarFocalLength = (SeekBar) this.view.findViewById(2131755655);
        this.seekbarBrightness = (SeekBar) this.view.findViewById(2131755659);
        ButterKnife.bind(this, this.view);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mContext = getActivity();
        askPermission();
        initListener();
        initStatus();
        this.fragment_content_two_ll.setVisibility(8);
        if (this.cameraZoomThread != null && this.cameraZoomThread.isAlive()) {
            this.cameraZoomThread.interrupt();
        }
        this.cameraZoomThread = new CameraZoomThread();
        this.cameraZoomThread.start();
        if (this.cameraZoomExpoThread != null && this.cameraZoomExpoThread.isAlive()) {
            this.cameraZoomExpoThread.interrupt();
        }
        this.cameraZoomExpoThread = new CameraZoomExpoThread();
        this.cameraZoomExpoThread.start();
        if (cameraLevel == -1 || cameraLevel != 2 || !Util.versionRelease()) {
        }
        this.systemModel = Util.getSystemModel();
        return this.view;
    }

    private void setParameterListenerNull() {
        this.cameraManager.setCameraStateListner(null);
        this.content_layout_parameter_display.setVisibility(8);
        if (this.viewParameterDisplay != null) {
            this.content_layout_parameter_display.removeView(this.viewParameterDisplay);
        }
        SPUtils.put(this.mContext, "label_camera_parameter_display", 107739);
    }

    private void getParameterListener() {
        SPUtils.put(this.mContext, "label_camera_parameter_display", 107738);
        if (this.viewParameterDisplay != null) {
            this.content_layout_parameter_display.removeView(this.viewParameterDisplay);
        }
        this.content_layout_parameter_display.setVisibility(0);
        this.viewParameterDisplay = LayoutInflater.from(this.mContext).inflate(2130968703, (ViewGroup) null);
        this.content_layout_parameter_display.addView(this.viewParameterDisplay);
        this.frag_content_parameter_display_linear = (LinearLayout) this.viewParameterDisplay.findViewById(2131755660);
        this.frag_content_parameter_display_linear.setVisibility(0);
        this.horizontal_parameter_display_ev_textview = (TextView) this.view.findViewById(2131755663);
        this.horizontal_parameter_display_shutter_textview = (TextView) this.view.findViewById(2131755666);
        this.horizontal_parameter_display_iso_textview = (TextView) this.view.findViewById(2131755669);
        this.horizontal_parameter_display_wb_textview = (TextView) this.view.findViewById(2131755672);
        this.horizontal_parameter_display_mf_textview = (TextView) this.view.findViewById(2131755675);
        this.horizontal_parameter_display_wt_textview = (TextView) this.view.findViewById(2131755678);
        this.cameraManager.setCameraStateListner(new C07742());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$2 */
    class C07742 implements Camera2Manager.CameraStatesListener {
        private double mfScale;

        C07742() {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void isoValue(Integer isovalue) {
            FVContentFragment.this.sendToHandlerScale(38, isovalue);
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void exposureTime(Long exposuretime) {
            FVContentFragment.this.sendToHandlerScale(37, exposuretime);
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void exposureCompensation(Integer ev) {
            FVContentFragment.this.sendToHandlerScale(36, ev);
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void fpsRange(Range<Integer> range) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void frameDuration(Long duration) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void colorCorrectionGains(RggbChannelVector vector) {
            int vet = com.freevisiontech.cameralib.utils.CameraUtils.FactorFromWbTemperature(vector);
            FVContentFragment.this.sendToHandlerScale(39, Integer.valueOf(vet));
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void focalLen(Float len) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void focusDistance(Float focusdistance) {
            String mfStr = String.valueOf(focusdistance);
            if (mfStr.length() > 3) {
                if (mfStr.substring(0, mfStr.indexOf(".")).length() > 1) {
                    mfStr = mfStr.substring(0, 5);
                } else {
                    mfStr = mfStr.substring(0, 4);
                }
            }
            FVContentFragment.this.sendToHandlerScale(41, mfStr);
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void modes(Integer af, Integer ae, Integer awb, Integer flash, Integer control) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void states(Integer af, Integer ae, Integer awb, Integer flash) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void lenState(Integer state) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void aelocked(Boolean locked) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void aftrigger(Integer triggered) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void awblocked(Boolean awblocked) {
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setScrollScaleRestart();
    }

    private void setScrollScaleRestart() {
        SPUtils.put(this.mContext, "label_camera_hand_model", 107212);
        this.camera_hand_model = false;
        CameraUtils.setCameraHandModel(false);
        this.content_layout_scale.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void revolveScrollScaleLinear() {
        this.angleScrollScale = ScreenOrientationUtil.getInstance().getOrientation();
        if (this.angleScrollScale == 0) {
            if (this.viewScale != null) {
                int left = (this.widthPingMu - Util.dip2px(this.mContext, 345.0f)) / 2;
                int top = (this.heightPingMu - Util.dip2px(this.mContext, 345.0f)) - Util.dip2px(this.mContext, 22.0f);
                RelativeLayout.LayoutParams lpsScale = (RelativeLayout.LayoutParams) this.content_layout_scale.getLayoutParams();
                lpsScale.setMargins(left, top, 0, 0);
                this.content_layout_scale.setLayoutParams(lpsScale);
                this.frag_content_scale_linear = (LinearLayout) this.viewScale.findViewById(2131755679);
                this.frag_content_scale_linear.setRotation(0.0f);
                this.frag_content_scale_linear_place_top = (LinearLayout) this.viewScale.findViewById(2131755680);
                this.frag_content_scale_linear_place_buttom = (LinearLayout) this.viewScale.findViewById(2131755709);
                this.frag_content_scale_linear_place_top.setVisibility(0);
                this.frag_content_scale_linear_place_buttom.setVisibility(8);
                return;
            }
            return;
        }
        if (this.angleScrollScale == 90) {
            if (this.viewScale != null) {
                int left2 = (this.widthPingMu - Util.dip2px(this.mContext, 345.0f)) / 2;
                int top2 = (this.heightPingMu - Util.dip2px(this.mContext, 345.0f)) / 2;
                RelativeLayout.LayoutParams lpsScale2 = (RelativeLayout.LayoutParams) this.content_layout_scale.getLayoutParams();
                lpsScale2.setMargins(left2 + 140, top2, 0, 0);
                this.content_layout_scale.setLayoutParams(lpsScale2);
                this.frag_content_scale_linear = (LinearLayout) this.viewScale.findViewById(2131755679);
                this.frag_content_scale_linear.setRotation(-90.0f);
                this.frag_content_scale_linear_place_top = (LinearLayout) this.viewScale.findViewById(2131755680);
                this.frag_content_scale_linear_place_buttom = (LinearLayout) this.viewScale.findViewById(2131755709);
                this.frag_content_scale_linear_place_top.setVisibility(0);
                this.frag_content_scale_linear_place_buttom.setVisibility(8);
                return;
            }
            return;
        }
        if (this.angleScrollScale == 180) {
            if (this.viewScale != null) {
                int left3 = (this.widthPingMu - Util.dip2px(this.mContext, 345.0f)) / 2;
                int top3 = (this.heightPingMu - Util.dip2px(this.mContext, 345.0f)) / 2;
                RelativeLayout.LayoutParams lpsScale3 = (RelativeLayout.LayoutParams) this.content_layout_scale.getLayoutParams();
                lpsScale3.setMargins(left3, top3, 0, 0);
                this.content_layout_scale.setLayoutParams(lpsScale3);
                this.frag_content_scale_linear = (LinearLayout) this.viewScale.findViewById(2131755679);
                this.frag_content_scale_linear.setRotation(180.0f);
                this.frag_content_scale_linear_place_top = (LinearLayout) this.viewScale.findViewById(2131755680);
                this.frag_content_scale_linear_place_buttom = (LinearLayout) this.viewScale.findViewById(2131755709);
                this.frag_content_scale_linear_place_top.setVisibility(0);
                this.frag_content_scale_linear_place_buttom.setVisibility(8);
                return;
            }
            return;
        }
        if (this.angleScrollScale == 270 && this.viewScale != null) {
            int left4 = (this.widthPingMu - Util.dip2px(this.mContext, 345.0f)) / 2;
            int top4 = (this.heightPingMu - Util.dip2px(this.mContext, 345.0f)) / 2;
            RelativeLayout.LayoutParams lpsScale4 = (RelativeLayout.LayoutParams) this.content_layout_scale.getLayoutParams();
            lpsScale4.setMargins(left4 + 140, top4, 0, 0);
            this.content_layout_scale.setLayoutParams(lpsScale4);
            this.frag_content_scale_linear = (LinearLayout) this.viewScale.findViewById(2131755679);
            this.frag_content_scale_linear.setRotation(90.0f);
            this.frag_content_scale_linear_place_top = (LinearLayout) this.viewScale.findViewById(2131755680);
            this.frag_content_scale_linear_place_buttom = (LinearLayout) this.viewScale.findViewById(2131755709);
            this.frag_content_scale_linear_place_top.setVisibility(8);
            this.frag_content_scale_linear_place_buttom.setVisibility(0);
        }
    }

    private void markPointQuitOut() {
        if (this.ll_mark_point.getVisibility() == 0 || this.ll_mark_point_vertical.getVisibility() == 0) {
            this.ll_mark_point.setVisibility(8);
            this.ll_mark_point_vertical.setVisibility(8);
            this.ll_mark_point_a.setText("MF: 0.00");
            this.ll_mark_point_b.setText("MF: 0.00");
            this.ll_mark_point_a_vertical.setText("MF: 0.00");
            this.ll_mark_point_b_vertical.setText("MF: 0.00");
            CameraUtils.setLlMarkPointMfA(0.0f);
            CameraUtils.setLlMarkPointMfB(0.0f);
            CameraUtils.setLlMarkPointWtA(1.0f);
            CameraUtils.setLlMarkPointWtB(1.0f);
            CameraUtils.setMarkPointWtIsFirst(true);
            CameraUtils.setMarkPointMfIsFirst(true);
            CameraUtils.setMarkPointUIIsVisible(false);
            Util.sendIntEventMessge(107755);
            if (CameraUtils.getCurrentPageIndex() == 2 && this.ll_seekbar_inside_down.getVisibility() == 0) {
                this.ll_seekbar_inside_down.setVisibility(8);
            }
            if (this.cameraManager.getCameraManagerType() == 2 && this.cameraManager.isCameraOpened()) {
                if (this.cameraManager.isMaunalFocus()) {
                    this.cameraManager.enableMFMode(false);
                }
                this.cameraManager.enableManualMode(false);
            }
        }
    }

    private void initViewScale() {
        this.startShutter = false;
        this.startISO = false;
        this.startWB = false;
        this.startMF = false;
        this.startWT = false;
        this.startEV = false;
        this.startShutterNew = false;
        this.startISONew = false;
        this.curScrollScaleShutterOld = 0;
        this.curScrollScaleShutter = 0;
        this.curScrollScaleISOOld = 0;
        this.curScrollScaleISO = 0;
        this.curScrollScaleGetISOOld = 0;
        this.curScrollScaleGetISO = 0;
        this.curScrollScaleGetWBOld = 0;
        this.curScrollScaleGetWB = 0;
        this.curScrollScaleWBOld = 0;
        this.curScrollScaleWB = 40;
        this.curScrollScaleMfOld = 0;
        this.curScrollScaleMf = 0;
        this.curScrollScaleEVOld = 0;
        this.curScrollScaleEV = 0;
        this.curScrollScaleWTOld = 0;
        this.curScrollScaleWT = 0;
        this.horizontal_scale_shutter_textview = (TextView) this.view.findViewById(2131755696);
        this.horizontal_scale_shutter_text_title = (TextView) this.view.findViewById(2131755695);
        this.horizontal_scale_iso_textview = (TextView) this.view.findViewById(2131755699);
        this.horizontal_scale_iso_text_title = (TextView) this.view.findViewById(2131755698);
        this.horizontal_scale_wb_textview = (TextView) this.view.findViewById(2131755702);
        this.horizontal_scale_wb_text_title = (TextView) this.view.findViewById(2131755701);
        this.horizontal_scale_mf_textview = (TextView) this.view.findViewById(2131755705);
        this.horizontal_scale_mf_text_title = (TextView) this.view.findViewById(2131755704);
        this.horizontal_scale_ev_textview = (TextView) this.view.findViewById(2131755693);
        this.horizontal_scale_ev_text_title = (TextView) this.view.findViewById(2131755692);
        this.horizontal_scale_wt_textview = (TextView) this.view.findViewById(2131755708);
        this.horizontal_scale_wt_text_title = (TextView) this.view.findViewById(2131755707);
        this.frag_content_scale_linear_image_left = (ImageView) this.view.findViewById(2131755682);
        this.frag_content_scale_linear_image_right = (ImageView) this.view.findViewById(2131755689);
        this.horizontal_scale_shutter_textview.setText("1/50");
        this.horizontal_scale_iso_textview.setText("55");
        this.horizontal_scale_wb_textview.setText("58");
        this.horizontal_scale_mf_textview.setText("0.0");
        this.horizontal_scale_ev_textview.setText("0");
        this.horizontal_scale_wt_textview.setText("1.0");
        this.scaleScrollViewShutter = (HorizontalScaleScrollViewShutter) this.view.findViewById(2131755684);
        this.scaleScrollViewShutter.setOnScrollListener(new C07853());
        this.scaleScrollViewIsoTwo = (HorizontalScaleScrollViewIsoTwo) this.view.findViewById(2131755685);
        this.scaleScrollViewIsoTwo.setOnScrollListener(new C07964());
        this.horizontalScaleWbTwo = (HorizontalScaleScrollViewWbTwo) this.view.findViewById(2131755686);
        this.horizontalScaleWbTwo.setOnScrollListener(new C08075());
        this.scaleScrollViewMf = (HorizontalScaleScrollViewMf) this.view.findViewById(2131755687);
        this.scaleScrollViewMf.setOnScrollListener(new C08186());
        this.scaleScrollViewEV = (HorizontalScaleScrollViewEV) this.view.findViewById(2131755683);
        this.scaleScrollViewEV.setOnScrollListener(new C08277());
        this.scaleScrollViewWT = (HorizontalScaleScrollViewWT) this.view.findViewById(2131755688);
        this.scaleScrollViewWT.setOnScrollListener(new C08288());
        this.scaleScrollViewShutter.setVisibility(0);
        this.scaleScrollViewIsoTwo.setVisibility(0);
        this.horizontalScaleWbTwo.setVisibility(0);
        this.scaleScrollViewMf.setVisibility(0);
        this.scaleScrollViewWT.setVisibility(0);
        this.scaleScrollViewShutter.setVisibility(8);
        this.scaleScrollViewIsoTwo.setVisibility(8);
        this.horizontalScaleWbTwo.setVisibility(8);
        this.scaleScrollViewMf.setVisibility(8);
        this.scaleScrollViewWT.setVisibility(8);
        this.scaleScrollViewEV.setVisibility(0);
        new Handler().postDelayed(new RunnableC08299(), 220L);
        LinearLayout fragment_content_scale_linear_shutter = (LinearLayout) this.view.findViewById(2131755694);
        LinearLayout fragment_content_scale_linear_iso = (LinearLayout) this.view.findViewById(2131755697);
        LinearLayout fragment_content_scale_linear_wb_two = (LinearLayout) this.view.findViewById(2131755700);
        LinearLayout fragment_content_scale_linear_mf = (LinearLayout) this.view.findViewById(2131755703);
        LinearLayout fragment_content_scale_linear_ev = (LinearLayout) this.view.findViewById(2131755691);
        LinearLayout fragment_content_scale_linear_wt = (LinearLayout) this.view.findViewById(2131755706);
        fragment_content_scale_linear_shutter.setOnClickListener(new ViewOnClickListenerC076410());
        fragment_content_scale_linear_iso.setOnClickListener(new ViewOnClickListenerC076511());
        fragment_content_scale_linear_wb_two.setOnClickListener(new ViewOnClickListenerC076612());
        fragment_content_scale_linear_mf.setOnClickListener(new ViewOnClickListenerC076713());
        fragment_content_scale_linear_wt.setOnClickListener(new ViewOnClickListenerC076814());
        fragment_content_scale_linear_ev.setOnClickListener(new ViewOnClickListenerC076915());
        new Handler().postDelayed(new RunnableC077016(), 200L);
        this.cameraManager.setCameraStateListner(new C077117());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$3 */
    class C07853 implements BaseScaleViewShutter.OnScrollListener {
        C07853() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewShutter.OnScrollListener
        public void onScaleScroll(int scale) {
            Range<Long> range;
            double sca = scale;
            FVContentFragment.this.setScaleLinearImageLeftRightVisibleOrGone(scale, 620);
            FVContentFragment.this.curScrollScaleShutter = (int) sca;
            if (FVContentFragment.this.curScrollScaleShutterOld != FVContentFragment.this.curScrollScaleShutter) {
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    FVContentFragment.this.setTopBarFragmentStatusRestart();
                }
                if (scale % 10 == 0 && FVContentFragment.this.startShutter.booleanValue()) {
                    if (CameraUtils.getScaleScrollTouchStateShutter()) {
                        if (scale == 0) {
                            if (FVContentFragment.this.cameraManager.isManualExposure()) {
                                FVContentFragment.this.cameraManager.enableMEMode(false);
                            }
                            FVContentFragment.this.horizontal_scale_shutter_textview.setText(CameraUtils.getScaleScrollShutterAuto());
                        } else {
                            FVContentFragment.this.horizontal_scale_shutter_textview.setText("1/" + Util.getDrawScalePaint(scale));
                            if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                                FVContentFragment.this.cameraManager.enableMEMode(true);
                            }
                        }
                        if (scale != 0 && (range = CameraUtils.getScaleShutterRange()) != null) {
                            long ranMax = ((Long) range.getUpper()).longValue();
                            Log.e("-----------", "-------- 6666 7777 8888 9999 shutter置为非0   44444444444  ------- ranMax: " + ranMax);
                            if (ranMax >= 500000000 || ranMax / ((long) Util.getDrawScalePaint(scale)) >= 1000000000 / Util.getDrawScalePaint(scale)) {
                                FVContentFragment.this.cameraManager.setExposureTime(1000000000 / Util.getDrawScalePaint(scale));
                            } else {
                                FVContentFragment.this.cameraManager.setExposureTime(ranMax / ((long) Util.getDrawScalePaint(scale)));
                            }
                        }
                    } else {
                        new Handler().postDelayed(new AnonymousClass1(scale), 50L);
                    }
                }
            }
            FVContentFragment.this.curScrollScaleShutterOld = FVContentFragment.this.curScrollScaleShutter;
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$3$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ int val$scale;

            AnonymousClass1(int i) {
                this.val$scale = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                Range<Long> range;
                if (CameraUtils.getScaleScrollTouchStateShutter()) {
                    if (this.val$scale == 0) {
                        if (FVContentFragment.this.cameraManager.isManualExposure()) {
                            FVContentFragment.this.cameraManager.enableMEMode(false);
                        }
                        FVContentFragment.this.horizontal_scale_shutter_textview.setText(CameraUtils.getScaleScrollShutterAuto());
                    } else {
                        FVContentFragment.this.horizontal_scale_shutter_textview.setText("1/" + Util.getDrawScalePaint(this.val$scale));
                        if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                            FVContentFragment.this.cameraManager.enableMEMode(true);
                        }
                    }
                    if (this.val$scale != 0 && (range = CameraUtils.getScaleShutterRange()) != null) {
                        long ranMax = ((Long) range.getUpper()).longValue();
                        if (ranMax >= 500000000) {
                            FVContentFragment.this.cameraManager.setExposureTime(1000000000 / Util.getDrawScalePaint(this.val$scale));
                        } else if (ranMax / ((long) Util.getDrawScalePaint(this.val$scale)) < 1000000000 / Util.getDrawScalePaint(this.val$scale)) {
                            FVContentFragment.this.cameraManager.setExposureTime(ranMax / ((long) Util.getDrawScalePaint(this.val$scale)));
                        } else {
                            FVContentFragment.this.cameraManager.setExposureTime(1000000000 / Util.getDrawScalePaint(this.val$scale));
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$4 */
    class C07964 implements BaseScaleViewIsoTwo.OnScrollListener {
        C07964() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewIsoTwo.OnScrollListener
        public void onScaleScroll(int scale) {
            Range<Integer> rangeISO;
            double sca = scale;
            FVContentFragment.this.setScaleLinearImageLeftRightVisibleOrGone(scale, 220);
            FVContentFragment.this.curScrollScaleISO = (int) sca;
            if (FVContentFragment.this.curScrollScaleISOOld != FVContentFragment.this.curScrollScaleISO) {
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    FVContentFragment.this.setTopBarFragmentStatusRestart();
                }
                if (scale % 10 == 0 && FVContentFragment.this.startISO.booleanValue()) {
                    if (scale == 0) {
                        if (FVContentFragment.this.cameraManager.isManualExposure()) {
                            FVContentFragment.this.cameraManager.enableMEMode(false);
                        }
                        if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                            FVContentFragment.this.horizontal_scale_shutter_textview.setText(CameraUtils.getScaleScrollShutterAuto());
                        }
                    } else {
                        FVContentFragment.this.horizontal_scale_iso_textview.setText(Util.getDrawScaleISOPaint(scale) + "");
                        if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                            FVContentFragment.this.cameraManager.enableMEMode(true);
                        }
                    }
                    if (scale != 0 && (rangeISO = CameraUtils.getScaleIsoRange()) != null) {
                        int value = Util.getDrawScaleISOPaint(scale);
                        if (value < ((Integer) rangeISO.getLower()).intValue()) {
                            value = ((Integer) rangeISO.getLower()).intValue();
                        } else if (value > ((Integer) rangeISO.getUpper()).intValue()) {
                            value = ((Integer) rangeISO.getUpper()).intValue();
                        }
                        FVContentFragment.this.cameraManager.setISOValue(value);
                    }
                }
            }
            FVContentFragment.this.curScrollScaleISOOld = FVContentFragment.this.curScrollScaleISO;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$5 */
    class C08075 implements BaseScaleViewWbTwo.OnScrollListener {
        C08075() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWbTwo.OnScrollListener
        public void onScaleScroll(int scale) {
            double sca = scale;
            if (Util.getDrawScaleWBMax() != 40) {
                FVContentFragment.this.setScaleLinearImageLeftRightVisibleOrGone(scale, Util.getDrawScaleWBMax());
            } else {
                FVContentFragment.this.frag_content_scale_linear_image_left.setVisibility(0);
                FVContentFragment.this.frag_content_scale_linear_image_right.setVisibility(0);
            }
            FVContentFragment.this.curScrollScaleWB = (int) sca;
            if (FVContentFragment.this.curScrollScaleWBOld != FVContentFragment.this.curScrollScaleWB) {
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    FVContentFragment.this.setTopBarFragmentStatusRestart();
                }
                if (sca < 35.0d) {
                    if (sca < 5.0d) {
                        SPUtils.put(FVContentFragment.this.mContext, "wb_mode", 10023);
                        FVContentFragment.this.setWB("incandescent");
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(2131296649);
                    } else if (sca >= 5.0d && sca < 15.0d) {
                        SPUtils.put(FVContentFragment.this.mContext, "wb_mode", 10022);
                        FVContentFragment.this.setWB("fluorescent");
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(2131296648);
                    } else if (sca >= 15.0d && sca < 25.0d) {
                        SPUtils.put(FVContentFragment.this.mContext, "wb_mode", 10021);
                        FVContentFragment.this.setWB("cloudy-daylight");
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(2131296650);
                    } else if (sca >= 25.0d && sca < 35.0d) {
                        SPUtils.put(FVContentFragment.this.mContext, "wb_mode", 10020);
                        FVContentFragment.this.setWB("daylight");
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(2131296651);
                    }
                } else if (sca >= 35.0d && sca <= 40.0d) {
                    if (FVContentFragment.this.cameraManager.isManualWhiteBalance()) {
                        FVContentFragment.this.cameraManager.enableMWBMode(false);
                    }
                    SPUtils.put(FVContentFragment.this.mContext, "wb_mode", 10019);
                    FVContentFragment.this.cameraManager.setWhiteBalance("auto");
                    if (FVContentFragment.this.cameraManager.getWBGainFactor() != -1) {
                        FVContentFragment.this.horizontal_scale_wb_textview.setText(FVContentFragment.this.cameraManager.getWBGainFactor() + "");
                    } else {
                        FVContentFragment.this.horizontal_scale_wb_textview.setText("AUTO");
                    }
                } else if (sca > 40.0d) {
                    FVContentFragment.this.horizontal_scale_wb_textview.setText(String.valueOf((int) (sca - 40.0d)));
                    if (!FVContentFragment.this.cameraManager.isManualWhiteBalance()) {
                        FVContentFragment.this.cameraManager.enableMWBMode(true);
                    }
                    FVContentFragment.this.cameraManager.setWBGainValue((int) (sca - 40.0d));
                }
            }
            FVContentFragment.this.curScrollScaleWBOld = FVContentFragment.this.curScrollScaleWB;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$6 */
    class C08186 implements BaseScaleViewMf.OnScrollListener {
        C08186() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewMf.OnScrollListener
        public void onScaleScroll(int scale) {
            double sca = scale;
            FVContentFragment.this.setScaleLinearImageLeftRightVisibleOrGone(scale, Util.getDrawScaleMFMax());
            FVContentFragment.this.curScrollScaleMf = (int) sca;
            if (FVContentFragment.this.curScrollScaleMfOld != FVContentFragment.this.curScrollScaleMf) {
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    FVContentFragment.this.setTopBarFragmentStatusRestart();
                }
                if (sca >= 10.0d) {
                    if (!FVContentFragment.this.cameraManager.isMaunalFocus()) {
                        FVContentFragment.this.cameraManager.enableMFMode(true);
                    }
                    FVContentFragment.this.horizontal_scale_mf_textview.setText(String.valueOf((sca - 10.0d) / 10.0d));
                    double sc = (sca - 10.0d) / 10.0d;
                    FVContentFragment.this.cameraManager.setFocusDistance((float) sc);
                } else if (sca < 5.0d) {
                    FVContentFragment.this.horizontal_scale_mf_textview.setText("AUTO");
                    if (FVContentFragment.this.cameraManager.isMaunalFocus()) {
                        FVContentFragment.this.cameraManager.enableMFMode(false);
                    }
                } else {
                    FVContentFragment.this.horizontal_scale_mf_textview.setText("0.0");
                    if (!FVContentFragment.this.cameraManager.isMaunalFocus()) {
                        FVContentFragment.this.cameraManager.enableMFMode(true);
                    }
                }
            }
            FVContentFragment.this.curScrollScaleMfOld = FVContentFragment.this.curScrollScaleMf;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$7 */
    class C08277 implements BaseScaleViewEV.OnScrollListener {
        C08277() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewEV.OnScrollListener
        public void onScaleScroll(int scale) {
            double sca = scale;
            FVContentFragment.this.setScaleLinearImageLeftRightVisibleOrGone(scale, Util.getDrawScaleEVMax());
            FVContentFragment.this.curScrollScaleEV = (int) sca;
            if (FVContentFragment.this.curScrollScaleEVOld != FVContentFragment.this.curScrollScaleEV) {
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    FVContentFragment.this.setTopBarFragmentStatusRestart();
                }
                if (FVContentFragment.this.startEV.booleanValue()) {
                    int scaBright = (int) (((double) ((int) (sca / 10.0d))) - CameraUtils.getScaleScrollViewEVMaxNums());
                    FVContentFragment.this.horizontal_scale_ev_textview.setText(scaBright + "");
                    FVContentFragment.this.cameraManager.setExposureCompensation(scaBright);
                }
            }
            FVContentFragment.this.curScrollScaleEVOld = FVContentFragment.this.curScrollScaleEV;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$8 */
    class C08288 implements BaseScaleViewWT.OnScrollListener {
        C08288() {
        }

        @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWT.OnScrollListener
        public void onScaleScroll(int scale) {
            if (CameraUtils.getCameraHandModel() && FVContentFragment.this.content_layout_scale.getVisibility() == 0) {
                double sca = scale;
                FVContentFragment.this.setScaleLinearImageLeftRightVisibleOrGone(scale, Util.getDrawScaleWTMax());
                FVContentFragment.this.curScrollScaleWT = (int) sca;
                if (FVContentFragment.this.curScrollScaleWTOld != FVContentFragment.this.curScrollScaleWT) {
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        FVContentFragment.this.setTopBarFragmentStatusRestart();
                    }
                    if (FVContentFragment.this.startWT.booleanValue()) {
                        FVContentFragment.this.horizontal_scale_wt_textview.setText(String.valueOf((sca + 10.0d) / 10.0d));
                        long timeMillis = System.currentTimeMillis();
                        if (Math.abs(timeMillis - CameraUtils.getCurrentTimeMillisHandModel()) > 100) {
                            float pro = ((float) (sca + 10.0d)) / 10.0f;
                            FVContentFragment.this.cameraManager.setZoom(pro);
                            CameraUtils.setZoomValue(pro);
                        }
                    }
                }
                FVContentFragment.this.curScrollScaleWTOld = FVContentFragment.this.curScrollScaleWT;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$9 */
    class RunnableC08299 implements Runnable {
        RunnableC08299() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVContentFragment.this.scaleScrollViewShutter.setCurScale(0);
            FVContentFragment.this.horizontal_scale_shutter_textview.setText(CameraUtils.getScaleScrollShutterAuto());
            int scaEV = (int) (CameraUtils.getScaleScrollViewEVMaxNums() * 10.0d);
            FVContentFragment.this.scaleScrollViewEV.setCurScale(scaEV);
            FVContentFragment.this.startEV = true;
            FVContentFragment.this.horizontal_scale_iso_textview.setText(FVContentFragment.this.cameraManager.getISOValue() + "");
            String str = CameraUtils.strSubTwoLength(String.valueOf(FVContentFragment.this.cameraManager.getFocusDistance()));
            FVContentFragment.this.horizontal_scale_mf_textview.setText(str + "");
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$10 */
    class ViewOnClickListenerC076410 implements View.OnClickListener {
        ViewOnClickListenerC076410() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (CameraUtils.getCurrentPageIndex() == 2) {
                FVContentFragment.this.setTopBarFragmentStatusRestart();
            }
            FVContentFragment.this.scaleScrollViewShutter.setVisibility(0);
            FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
            FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
            FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
            FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
            FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
            FVContentFragment.this.setContentHandModelVisiStateValue();
            if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                if (FVContentFragment.this.startShutter.booleanValue()) {
                    FVContentFragment.this.startShutter = false;
                    new Handler().postDelayed(new AnonymousClass2(), 200L);
                } else {
                    new Handler().postDelayed(new AnonymousClass1(), 200L);
                }
            } else if (!FVContentFragment.this.startShutter.booleanValue()) {
                new Handler().postDelayed(new AnonymousClass3(), 200L);
            } else {
                new Handler().postDelayed(new AnonymousClass4(), 200L);
            }
            FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_shutter_textview, FVContentFragment.this.horizontal_scale_shutter_text_title);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$10$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewShutter.setCurScale(0);
                FVContentFragment.this.startShutter = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$10$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewShutter.setCurScale(0);
                FVContentFragment.this.startShutter = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$10$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int getScaleShutterNum;
                Range<Long> range = CameraUtils.getScaleShutterRange();
                if (range != null) {
                    long ranMax = ((Long) range.getUpper()).longValue();
                    if (ranMax < 500000000) {
                        getScaleShutterNum = (int) (ranMax / FVContentFragment.this.cameraManager.getExposureTime());
                    } else {
                        getScaleShutterNum = (int) (1000000000 / FVContentFragment.this.cameraManager.getExposureTime());
                    }
                    int scaleShGet = Util.getDrawScaleShutterNumNear(getScaleShutterNum) * 10;
                    FVContentFragment.this.scaleScrollViewShutter.setCurScale(scaleShGet);
                    FVContentFragment.this.startShutter = true;
                }
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$10$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int getScaleShutterNum;
                Range<Long> range = CameraUtils.getScaleShutterRange();
                if (range != null) {
                    long ranMax = ((Long) range.getUpper()).longValue();
                    if (ranMax < 500000000) {
                        getScaleShutterNum = (int) (ranMax / FVContentFragment.this.cameraManager.getExposureTime());
                    } else {
                        getScaleShutterNum = (int) (1000000000 / FVContentFragment.this.cameraManager.getExposureTime());
                    }
                    int scaleShGet = Util.getDrawScaleShutterNumNear(getScaleShutterNum) * 10;
                    FVContentFragment.this.scaleScrollViewShutter.setCurScale(scaleShGet);
                    FVContentFragment.this.startShutter = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$11 */
    class ViewOnClickListenerC076511 implements View.OnClickListener {
        ViewOnClickListenerC076511() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (CameraUtils.getCurrentPageIndex() == 2) {
                FVContentFragment.this.setTopBarFragmentStatusRestart();
            }
            FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
            FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(0);
            FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
            FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
            FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
            FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
            FVContentFragment.this.setContentHandModelVisiStateValue();
            if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                if (FVContentFragment.this.startISO.booleanValue()) {
                    FVContentFragment.this.startISO = false;
                    new Handler().postDelayed(new AnonymousClass2(), 200L);
                } else {
                    new Handler().postDelayed(new AnonymousClass1(), 200L);
                }
            } else if (!FVContentFragment.this.startISO.booleanValue()) {
                new Handler().postDelayed(new AnonymousClass3(), 200L);
            } else {
                new Handler().postDelayed(new AnonymousClass4(), 300L);
            }
            FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_iso_textview, FVContentFragment.this.horizontal_scale_iso_text_title);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$11$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewIsoTwo.setCurScale(0);
                FVContentFragment.this.startISO = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$11$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewIsoTwo.setCurScale(0);
                FVContentFragment.this.startISO = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$11$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            AnonymousClass3() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int scaleGet = Util.getDrawScaleISONumNear(FVContentFragment.this.cameraManager.getISOValue()) * 10;
                FVContentFragment.this.scaleScrollViewIsoTwo.setCurScale(scaleGet);
                FVContentFragment.this.startISO = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$11$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int scaleGet = Util.getDrawScaleISONumNear(FVContentFragment.this.cameraManager.getISOValue()) * 10;
                FVContentFragment.this.scaleScrollViewIsoTwo.setCurScale(scaleGet);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$12 */
    class ViewOnClickListenerC076612 implements View.OnClickListener {
        ViewOnClickListenerC076612() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (CameraUtils.getCurrentPageIndex() == 2) {
                FVContentFragment.this.setTopBarFragmentStatusRestart();
            }
            if (!FVContentFragment.this.startWB.booleanValue()) {
                new Handler().postDelayed(new AnonymousClass1(), 200L);
            }
            FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
            FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
            FVContentFragment.this.horizontalScaleWbTwo.setVisibility(0);
            FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
            FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
            FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
            FVContentFragment.this.setContentHandModelVisiStateValue();
            FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_wb_textview, FVContentFragment.this.horizontal_scale_wb_text_title);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$12$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.horizontalScaleWbTwo.setCurScale(40);
                FVContentFragment.this.startWB = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$13 */
    class ViewOnClickListenerC076713 implements View.OnClickListener {
        ViewOnClickListenerC076713() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (CameraUtils.getCurrentPageIndex() == 2) {
                FVContentFragment.this.setTopBarFragmentStatusRestart();
            }
            FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
            FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
            FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
            FVContentFragment.this.scaleScrollViewMf.setVisibility(0);
            FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
            FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
            FVContentFragment.this.setContentHandModelVisiStateValue();
            if (!FVContentFragment.this.startMF.booleanValue()) {
                new Handler().postDelayed(new AnonymousClass1(), 200L);
            }
            FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_mf_textview, FVContentFragment.this.horizontal_scale_mf_text_title);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$13$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewMf.setCurScaleFirst(0);
                FVContentFragment.this.startMF = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$14 */
    class ViewOnClickListenerC076814 implements View.OnClickListener {
        ViewOnClickListenerC076814() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (CameraUtils.getCurrentPageIndex() == 2) {
                FVContentFragment.this.setTopBarFragmentStatusRestart();
            }
            FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
            FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
            FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
            FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
            FVContentFragment.this.scaleScrollViewWT.setVisibility(0);
            FVContentFragment.this.scaleScrollViewEV.setVisibility(8);
            FVContentFragment.this.setContentHandModelVisiStateValue();
            if (!FVContentFragment.this.startWT.booleanValue()) {
                new Handler().postDelayed(new AnonymousClass1(), 200L);
            }
            FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_wt_textview, FVContentFragment.this.horizontal_scale_wt_text_title);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$14$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.scaleScrollViewWT.setCurScale(0);
                FVContentFragment.this.startWT = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$15 */
    class ViewOnClickListenerC076915 implements View.OnClickListener {
        ViewOnClickListenerC076915() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (CameraUtils.getCurrentPageIndex() == 2) {
                FVContentFragment.this.setTopBarFragmentStatusRestart();
            }
            FVContentFragment.this.scaleScrollViewShutter.setVisibility(8);
            FVContentFragment.this.scaleScrollViewIsoTwo.setVisibility(8);
            FVContentFragment.this.horizontalScaleWbTwo.setVisibility(8);
            FVContentFragment.this.scaleScrollViewMf.setVisibility(8);
            FVContentFragment.this.scaleScrollViewWT.setVisibility(8);
            FVContentFragment.this.scaleScrollViewEV.setVisibility(0);
            FVContentFragment.this.setContentHandModelVisiStateValue();
            if (!FVContentFragment.this.startEV.booleanValue()) {
                new Handler().postDelayed(new AnonymousClass1(), 200L);
            }
            FVContentFragment.this.setTextColorWhiteAndYellow(FVContentFragment.this.horizontal_scale_ev_textview, FVContentFragment.this.horizontal_scale_ev_text_title);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$15$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int scaEV = (int) (CameraUtils.getScaleScrollViewEVMaxNums() * 10.0d);
                FVContentFragment.this.scaleScrollViewEV.setCurScale(scaEV);
                FVContentFragment.this.startEV = true;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$16 */
    class RunnableC077016 implements Runnable {
        RunnableC077016() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Range<Long> rangeShutter = FVContentFragment.this.cameraManager.getExposureTimeRange();
            rangeShutter.getLower();
            rangeShutter.getUpper();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$17 */
    class C077117 implements Camera2Manager.CameraStatesListener {
        private double mfScale;

        C077117() {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void isoValue(Integer isovalue) {
            FVContentFragment.this.curScrollScaleGetISO = isovalue.intValue();
            if (FVContentFragment.this.curScrollScaleGetISOOld != FVContentFragment.this.curScrollScaleGetISO && !FVContentFragment.this.cameraManager.isManualExposure()) {
                FVContentFragment.this.sendToHandlerScale(32, isovalue);
            }
            FVContentFragment.this.curScrollScaleGetISOOld = FVContentFragment.this.curScrollScaleGetISO;
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void exposureTime(Long exposuretime) {
            FVContentFragment.this.sendToHandlerScale(31, exposuretime);
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void exposureCompensation(Integer ev) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void fpsRange(Range<Integer> range) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void frameDuration(Long duration) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void colorCorrectionGains(RggbChannelVector vector) {
            int vet = com.freevisiontech.cameralib.utils.CameraUtils.FactorFromWbTemperature(vector);
            FVContentFragment.this.curScrollScaleGetWB = vet;
            if (FVContentFragment.this.curScrollScaleGetWBOld != FVContentFragment.this.curScrollScaleGetWB && FVContentFragment.this.curScrollScaleWB < 41) {
                FVContentFragment.this.sendToHandlerScale(33, Integer.valueOf(vet));
            }
            FVContentFragment.this.curScrollScaleGetWBOld = FVContentFragment.this.curScrollScaleGetWB;
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void focalLen(Float len) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void focusDistance(Float focusdistance) {
            String mfStr = String.valueOf(focusdistance);
            if (mfStr.length() > 3) {
                if (mfStr.substring(0, mfStr.indexOf(".")).length() > 1) {
                    mfStr = mfStr.substring(0, 5);
                } else {
                    mfStr = mfStr.substring(0, 4);
                }
            }
            if (!FVContentFragment.this.cameraManager.isMaunalFocus()) {
                FVContentFragment.this.sendToHandlerScale(34, mfStr);
            }
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void modes(Integer af, Integer ae, Integer awb, Integer flash, Integer control) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void states(Integer af, Integer ae, Integer awb, Integer flash) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void lenState(Integer state) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void aelocked(Boolean locked) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void aftrigger(Integer triggered) {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.CameraStatesListener
        public void awblocked(Boolean awblocked) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setContentHandModelVisiStateValue() {
        if (this.content_layout_scale != null) {
            CameraUtils.setHandModelVisibleStateValue(1);
            this.iv_hand_model_scroll_draw_pointer.setVisibility(8);
            if (CameraUtils.getCameraHandModel() && this.content_layout_scale.getVisibility() == 0) {
                if (this.scaleScrollViewEV.getVisibility() == 0) {
                    CameraUtils.setHandModelVisibleStateValue(1);
                } else if (this.scaleScrollViewShutter.getVisibility() == 0) {
                    CameraUtils.setHandModelVisibleStateValue(2);
                } else if (this.scaleScrollViewIsoTwo.getVisibility() == 0) {
                    CameraUtils.setHandModelVisibleStateValue(3);
                } else if (this.horizontalScaleWbTwo.getVisibility() == 0) {
                    CameraUtils.setHandModelVisibleStateValue(4);
                } else if (this.scaleScrollViewMf.getVisibility() == 0) {
                    CameraUtils.setHandModelVisibleStateValue(5);
                } else if (this.scaleScrollViewWT.getVisibility() == 0) {
                    CameraUtils.setHandModelVisibleStateValue(6);
                }
                if (CameraUtils.getHandModelVisibleStateValue() == 4.0f || CameraUtils.getHandModelVisibleStateValue() == 5.0f || CameraUtils.getHandModelVisibleStateValue() == 6.0f) {
                    new Handler().postDelayed(new RunnableC077218(), 10L);
                } else {
                    this.iv_hand_model_scroll_draw_pointer.setVisibility(8);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$18 */
    class RunnableC077218 implements Runnable {
        RunnableC077218() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int hight = FVContentFragment.this.scaleScrollViewWT.getHeight();
            if (CameraUtils.getHandModelVisibleStateValue() == 6.0f) {
                hight = FVContentFragment.this.scaleScrollViewWT.getHeight();
            } else if (CameraUtils.getHandModelVisibleStateValue() == 5.0f) {
                hight = FVContentFragment.this.scaleScrollViewMf.getHeight();
            } else if (CameraUtils.getHandModelVisibleStateValue() == 4.0f) {
                hight = FVContentFragment.this.horizontalScaleWbTwo.getHeight();
            }
            int h = Util.dip2px(FVContentFragment.this.mContext, 90.0f);
            int topLL = (h - hight) / 2;
            int topS = (((CameraUtils.getRectHeight() - CameraUtils.getScaleMaxHeight()) - CameraUtils.getScaleHeight()) - 5) - 10;
            int topEnd = topS + topLL;
            FVContentFragment.this.iv_hand_model_scroll_draw_pointer.setVisibility(0);
            int left = (CameraUtils.getMidCountScale() * CameraUtils.getScaleMargin()) + Util.dip2px(FVContentFragment.this.mContext, 17.0f);
            RelativeLayout.LayoutParams lpsScale = (RelativeLayout.LayoutParams) FVContentFragment.this.iv_hand_model_scroll_draw_pointer.getLayoutParams();
            lpsScale.setMargins(left - 1, topEnd - 1, 0, 0);
            FVContentFragment.this.iv_hand_model_scroll_draw_pointer.setLayoutParams(lpsScale);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCameraHandModelBgColor(boolean isYellow) {
        int mStartColor;
        int mEndColor;
        if (CameraUtils.getCurrentPageIndex() == 2) {
            int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107211)).intValue();
            if (cameraHandModel == 107211) {
                this.horizontal_scale_shutter_textview.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_shutter_text_title.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_iso_textview.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_iso_text_title.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_wb_textview.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_wb_text_title.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_mf_textview.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_mf_text_title.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_ev_textview.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_ev_text_title.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_wt_textview.setTextColor(getResources().getColor(2131624133));
                this.horizontal_scale_wt_text_title.setTextColor(getResources().getColor(2131624133));
                if (isYellow) {
                    mStartColor = getResources().getColor(2131624010);
                    mEndColor = getResources().getColor(2131624133);
                    if (this.scaleScrollViewEV.getVisibility() == 0) {
                        this.horizontal_scale_ev_textview.setTextColor(getResources().getColor(2131624010));
                        this.horizontal_scale_ev_text_title.setTextColor(getResources().getColor(2131624010));
                    } else if (this.scaleScrollViewShutter.getVisibility() == 0) {
                        this.horizontal_scale_shutter_textview.setTextColor(getResources().getColor(2131624010));
                        this.horizontal_scale_shutter_text_title.setTextColor(getResources().getColor(2131624010));
                    } else if (this.scaleScrollViewIsoTwo.getVisibility() == 0) {
                        this.horizontal_scale_iso_textview.setTextColor(getResources().getColor(2131624010));
                        this.horizontal_scale_iso_text_title.setTextColor(getResources().getColor(2131624010));
                    } else if (this.horizontalScaleWbTwo.getVisibility() == 0) {
                        this.horizontal_scale_wb_textview.setTextColor(getResources().getColor(2131624010));
                        this.horizontal_scale_wb_text_title.setTextColor(getResources().getColor(2131624010));
                    } else if (this.scaleScrollViewMf.getVisibility() == 0) {
                        this.horizontal_scale_mf_textview.setTextColor(getResources().getColor(2131624010));
                        this.horizontal_scale_mf_text_title.setTextColor(getResources().getColor(2131624010));
                    } else if (this.scaleScrollViewWT.getVisibility() == 0) {
                        this.horizontal_scale_wt_textview.setTextColor(getResources().getColor(2131624010));
                        this.horizontal_scale_wt_text_title.setTextColor(getResources().getColor(2131624010));
                    }
                } else {
                    mStartColor = getResources().getColor(2131624055);
                    mEndColor = getResources().getColor(2131624133);
                    if (this.scaleScrollViewEV.getVisibility() == 0) {
                        this.horizontal_scale_ev_textview.setTextColor(getResources().getColor(2131624055));
                        this.horizontal_scale_ev_text_title.setTextColor(getResources().getColor(2131624055));
                    } else if (this.scaleScrollViewShutter.getVisibility() == 0) {
                        this.horizontal_scale_shutter_textview.setTextColor(getResources().getColor(2131624055));
                        this.horizontal_scale_shutter_text_title.setTextColor(getResources().getColor(2131624055));
                    } else if (this.scaleScrollViewIsoTwo.getVisibility() == 0) {
                        this.horizontal_scale_iso_textview.setTextColor(getResources().getColor(2131624055));
                        this.horizontal_scale_iso_text_title.setTextColor(getResources().getColor(2131624055));
                    } else if (this.horizontalScaleWbTwo.getVisibility() == 0) {
                        this.horizontal_scale_wb_textview.setTextColor(getResources().getColor(2131624055));
                        this.horizontal_scale_wb_text_title.setTextColor(getResources().getColor(2131624055));
                    } else if (this.scaleScrollViewMf.getVisibility() == 0) {
                        this.horizontal_scale_mf_textview.setTextColor(getResources().getColor(2131624055));
                        this.horizontal_scale_mf_text_title.setTextColor(getResources().getColor(2131624055));
                    } else if (this.scaleScrollViewWT.getVisibility() == 0) {
                        this.horizontal_scale_wt_textview.setTextColor(getResources().getColor(2131624055));
                        this.horizontal_scale_wt_text_title.setTextColor(getResources().getColor(2131624055));
                    }
                }
                this.scaleScrollViewEV.setColor(mStartColor, mEndColor);
                this.scaleScrollViewShutter.setColor(mStartColor, mEndColor);
                this.scaleScrollViewIsoTwo.setColor(mStartColor, mEndColor);
                this.horizontalScaleWbTwo.setColor(mStartColor, mEndColor);
                this.scaleScrollViewMf.setColor(mStartColor, mEndColor);
                this.scaleScrollViewWT.setColor(mStartColor, mEndColor);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTopBarFragmentStatusRestart() {
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (CameraUtils.getLabelTopBarSelect() != -1) {
                Util.sendIntEventMessge(107742);
            }
            if (!CameraUtils.getCameraHandModelBgColorIsYellow()) {
                Util.sendIntEventMessge(107746);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScaleLinearImageLeftRightVisibleOrGone(int scale, int max) {
        this.frag_content_scale_linear_image_left.setVisibility(0);
        this.frag_content_scale_linear_image_right.setVisibility(0);
        if (scale < 21) {
            this.frag_content_scale_linear_image_left.setVisibility(8);
            this.frag_content_scale_linear_image_right.setVisibility(0);
        } else if (scale > max - 21) {
            this.frag_content_scale_linear_image_left.setVisibility(0);
            this.frag_content_scale_linear_image_right.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTextColorWhiteAndYellow(TextView textOne, TextView textTwo) {
        this.horizontal_scale_shutter_textview.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_shutter_text_title.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_iso_textview.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_iso_text_title.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_wb_textview.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_wb_text_title.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_mf_textview.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_mf_text_title.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_ev_textview.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_ev_text_title.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_wt_textview.setTextColor(getResources().getColor(2131624133));
        this.horizontal_scale_wt_text_title.setTextColor(getResources().getColor(2131624133));
        textOne.setTextColor(getResources().getColor(2131624010));
        textTwo.setTextColor(getResources().getColor(2131624010));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWB(String mode) {
        this.cameraManager.setWhiteBalance(mode);
    }

    class CameraZoomThread extends Thread {
        CameraZoomThread() {
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$CameraZoomThread$1 */
        class HandlerC08311 extends Handler {
            HandlerC08311() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 81:
                        float progress = ((Float) msg.obj).floatValue();
                        String pro = String.valueOf(progress);
                        String pro2 = pro.substring(pro.indexOf("."), pro.length());
                        if (pro2.length() > 3) {
                            pro.substring(0, pro.indexOf(".") + 3);
                        }
                        Log.e("--------------", "--------2343 Zoom Progress SEND_TO_HANDLER_MIX_ONE  收到 -------  progress:" + progress);
                        if (!CameraUtils.getCameraHandModel() || FVContentFragment.this.content_layout_scale.getVisibility() != 0) {
                            if (FVContentFragment.this.cameraManager.getCameraManagerType() == 2) {
                                if (progress <= 1.02f) {
                                    progress = 1.0f;
                                }
                            } else if (progress <= 0.0f) {
                                progress = 0.0f;
                            }
                            long timeMillis = System.currentTimeMillis();
                            if (Math.abs(timeMillis - CameraUtils.getCurrentTimeMillis()) > 33) {
                                CameraUtils.setCurrentTimeMillis(timeMillis);
                                FVContentFragment.this.cameraManager.setZoom(progress);
                                CameraUtils.setZoomValue(progress);
                            }
                        } else {
                            Log.e("--------------", "--------2343 Zoom Progress  210  210 -------  progress:" + progress);
                            if (CameraUtils.getCurrentPageIndex() == 2) {
                                if (FVContentFragment.this.cameraManager.getCameraManagerType() == 2) {
                                    if (progress <= 1.02f) {
                                        progress = 1.0f;
                                    } else if (progress > CameraUtils.getAppMaxZoom()) {
                                        progress = CameraUtils.getAppMaxZoom();
                                    }
                                } else if (progress <= 0.0f) {
                                    progress = 0.0f;
                                }
                                long timeMillis2 = System.currentTimeMillis();
                                if (Math.abs(timeMillis2 - CameraUtils.getCurrentTimeMillisHandModel()) > 33) {
                                    CameraUtils.setCurrentTimeMillisHandModel(timeMillis2);
                                    CameraUtils.setZoomValue(progress);
                                    int progNew = (int) ((progress - 1.0f) * 10.0f);
                                    FVContentFragment.this.curScrollScaleWT = progNew;
                                    if (CameraUtils.getHandModelVisibleStateValue() == 5.0f) {
                                        Util.sendIntEventMessge(107304, String.valueOf(progNew));
                                    } else if (CameraUtils.getHandModelVisibleStateValue() == 6.0f) {
                                        FVContentFragment.this.cameraManager.setZoom(progress);
                                        Util.sendIntEventMessge(107304, String.valueOf(progNew));
                                    } else {
                                        FVContentFragment.this.cameraManager.setZoom(progress);
                                    }
                                }
                            } else {
                                Util.sendIntEventMessge(107301, String.valueOf((int) (progress - 1.0f)));
                            }
                        }
                        break;
                    case 82:
                        float progress2 = ((Float) msg.obj).floatValue();
                        Log.e("--------------", "-------- Zoom Progress -------  progress2:" + progress2);
                        if (!CameraUtils.getCameraHandModel() || FVContentFragment.this.content_layout_scale.getVisibility() != 0) {
                            if (FVContentFragment.this.cameraManager.getCameraManagerType() == 2) {
                                if (progress2 <= 1.02f) {
                                    progress2 = 1.0f;
                                }
                            } else if (progress2 <= 0.0f) {
                                progress2 = 0.0f;
                            }
                            FVContentFragment.this.cameraManager.setZoom(progress2);
                            CameraUtils.setZoomValue(progress2);
                        } else {
                            Util.sendIntEventMessge(107301, String.valueOf((int) ((progress2 - 1.0f) * 10.0f)));
                        }
                        break;
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            FVContentFragment.this.myMixHandler = new HandlerC08311();
            Looper.loop();
        }
    }

    class CameraZoomExpoThread extends Thread {
        CameraZoomExpoThread() {
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$CameraZoomExpoThread$1 */
        class HandlerC08301 extends Handler {
            HandlerC08301() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 17:
                        int progress = ((Integer) msg.obj).intValue();
                        int curBright = FVContentFragment.this.getCurBright(progress);
                        int[] rangerArray = FVContentFragment.this.cameraManager.getExposureCompensationRanger();
                        int rangerArrayOne = Math.abs(rangerArray[1]);
                        if (!CameraUtils.getCameraHandModel()) {
                            FVContentFragment.this.cameraManager.setExposureCompensation(curBright);
                        } else {
                            Util.sendIntEventMessge(107302, String.valueOf((curBright + rangerArrayOne) * 10));
                        }
                        break;
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            FVContentFragment.this.expoMixHandler = new HandlerC08301();
            Looper.loop();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.onResume = true;
        this.surfaceView.onResume();
        this.broad = new OrientationBroad(this, null);
        IntentFilter filter = new IntentFilter();
        filter.addAction("com.freevison.Orientation");
        getActivity().registerReceiver(this.broad, filter);
        getAngle();
        this.curBright = 0;
        this.curBrightProgress = 50;
        int cameraGradienter = ((Integer) SPUtils.get(this.mContext, "label_gradienter", 107772)).intValue();
        if (cameraGradienter != 107772) {
            initGradienterView();
        }
    }

    private void initGradienterView() {
        this.gradienterColorYellow = true;
        this.iv_gradienter_white.setVisibility(0);
        this.iv_gradienter_bg.setVisibility(0);
        if (this.mOrEventAngleListener == null) {
            initOrientationEventAngleListener();
        }
        this.mOrEventAngleListener.enable();
        SPUtils.put(this.mContext, "label_gradienter", 107773);
    }

    private void removeGradienterView() {
        this.iv_gradienter_white.setVisibility(8);
        this.iv_gradienter_bg.setVisibility(8);
        if (this.mOrEventAngleListener != null) {
            this.mOrEventAngleListener.disable();
        }
        SPUtils.put(this.mContext, "label_gradienter", 107772);
        this.gradienterColorYellow = true;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$19 */
    class C077319 extends OrientationEventListener {
        C077319(Context x0) {
            super(x0);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int rotation) {
            Log.e("---------------", "-----------  5878  9685  1898  8958 传感器角度   rotation: " + rotation + "      angle: " + FVContentFragment.this.angle);
            if (rotation == -1) {
                FVContentFragment.this.iv_gradienter_bg.setRotation(0.0f);
            }
            if (rotation != 0 && rotation != 90 && rotation != 180 && rotation != 270 && rotation != -1) {
                if (FVContentFragment.this.gradienterColorYellow) {
                    FVContentFragment.this.iv_gradienter_white.setImageDrawable(null);
                    FVContentFragment.this.iv_gradienter_bg.setImageDrawable(null);
                }
                FVContentFragment.this.iv_gradienter_white.setBackgroundResource(2130903237);
                FVContentFragment.this.iv_gradienter_bg.setBackgroundResource(2130903238);
                FVContentFragment.this.gradienterColorYellow = false;
            } else {
                FVContentFragment.this.iv_gradienter_white.setImageDrawable(null);
                FVContentFragment.this.iv_gradienter_bg.setImageDrawable(null);
                FVContentFragment.this.iv_gradienter_white.setBackgroundResource(2130903239);
                FVContentFragment.this.iv_gradienter_bg.setBackgroundResource(2130903240);
                FVContentFragment.this.gradienterColorYellow = true;
            }
            if (FVContentFragment.this.angle == 270 || FVContentFragment.this.angle == 90) {
                if (FVContentFragment.this.iv_gradienter_bg.getRotation() != 90.0f) {
                    FVContentFragment.this.iv_gradienter_bg.setRotation(90.0f);
                }
                if (rotation == -1) {
                    rotation = 0;
                }
            } else {
                if (FVContentFragment.this.iv_gradienter_bg.getRotation() != 0.0f) {
                    FVContentFragment.this.iv_gradienter_bg.setRotation(0.0f);
                }
                if (rotation == -1) {
                    rotation = 270;
                }
            }
            FVContentFragment.this.iv_gradienter_white.setRotation(270 - rotation);
        }
    }

    private void initOrientationEventAngleListener() {
        this.mOrEventAngleListener = new C077319(this.mContext);
    }

    private void setCameraHandModelShortCutAuto() {
        Util.sendIntEventMessge(107300);
        new Handler().postDelayed(new RunnableC077520(), 30L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$20 */
    class RunnableC077520 implements Runnable {
        RunnableC077520() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVContentFragment.this.cameraManager != null && FVContentFragment.this.cameraManager.isCameraOpened()) {
                Util.sendIntEventMessge(107211);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$21 */
    class RunnableC077621 implements Runnable {
        RunnableC077621() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVContentFragment.this.cameraManager != null && FVContentFragment.this.cameraManager.isCameraOpened()) {
                int scaBright = (int) (((double) (FVContentFragment.this.curScrollScaleEV / 10)) - CameraUtils.getScaleScrollViewEVMaxNums());
                FVContentFragment.this.cameraManager.setExposureCompensation(scaBright);
            }
        }
    }

    private void setCameraHandModelShortCut() {
        Range<Long> range;
        new Handler().postDelayed(new RunnableC077621(), 150L);
        if (this.curScrollScaleShutter != 0 && (range = CameraUtils.getScaleShutterRange()) != null) {
            new Handler().postDelayed(new RunnableC077722(range), 300L);
        }
        if (this.curScrollScaleISO != 0) {
            new Handler().postDelayed(new RunnableC077823(), 200L);
        }
        new Handler().postDelayed(new RunnableC077924(), 10L);
        new Handler().postDelayed(new RunnableC078025(), 50L);
        new Handler().postDelayed(new RunnableC078126(), 100L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$22 */
    class RunnableC077722 implements Runnable {
        final /* synthetic */ Range val$range;

        RunnableC077722(Range range) {
            this.val$range = range;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVContentFragment.this.cameraManager != null && FVContentFragment.this.cameraManager.isCameraOpened()) {
                if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                    FVContentFragment.this.cameraManager.enableMEMode(true);
                }
                long ranMax = ((Long) this.val$range.getUpper()).longValue();
                Log.e("-----------", "-------- 6666 7777 8888 9999 shutter置为非0   44444444444  -------");
                if (ranMax >= 500000000) {
                    FVContentFragment.this.cameraManager.setExposureTime(1000000000 / Util.getDrawScalePaint(FVContentFragment.this.curScrollScaleShutter));
                } else if (ranMax / ((long) Util.getDrawScalePaint(FVContentFragment.this.curScrollScaleShutter)) < 1000000000 / Util.getDrawScalePaint(FVContentFragment.this.curScrollScaleShutter)) {
                    FVContentFragment.this.cameraManager.setExposureTime(ranMax / ((long) Util.getDrawScalePaint(FVContentFragment.this.curScrollScaleShutter)));
                } else {
                    FVContentFragment.this.cameraManager.setExposureTime(1000000000 / Util.getDrawScalePaint(FVContentFragment.this.curScrollScaleShutter));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$23 */
    class RunnableC077823 implements Runnable {
        RunnableC077823() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!FVContentFragment.this.cameraManager.isManualExposure()) {
                FVContentFragment.this.cameraManager.enableMEMode(true);
            }
            FVContentFragment.this.cameraManager.setISOValue(Util.getDrawScaleISOPaint(FVContentFragment.this.curScrollScaleISO));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$24 */
    class RunnableC077924 implements Runnable {
        RunnableC077924() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVContentFragment.this.cameraManager != null && FVContentFragment.this.cameraManager.isCameraOpened()) {
                int sca = FVContentFragment.this.curScrollScaleWB;
                if (sca < 35) {
                    if (sca < 5) {
                        FVContentFragment.this.setWB("incandescent");
                        return;
                    }
                    if (sca >= 5 && sca < 15) {
                        FVContentFragment.this.setWB("fluorescent");
                        return;
                    }
                    if (sca >= 15 && sca < 25) {
                        FVContentFragment.this.setWB("cloudy-daylight");
                        return;
                    } else {
                        if (sca >= 25 && sca < 35) {
                            FVContentFragment.this.setWB("daylight");
                            return;
                        }
                        return;
                    }
                }
                if (sca >= 35 && sca <= 40) {
                    if (FVContentFragment.this.cameraManager.isManualWhiteBalance()) {
                        FVContentFragment.this.cameraManager.enableMWBMode(false);
                    }
                    FVContentFragment.this.cameraManager.setWhiteBalance("auto");
                } else if (sca > 40) {
                    FVContentFragment.this.horizontal_scale_wb_textview.setText(String.valueOf(sca - 40));
                    if (!FVContentFragment.this.cameraManager.isManualWhiteBalance()) {
                        FVContentFragment.this.cameraManager.enableMWBMode(true);
                    }
                    FVContentFragment.this.cameraManager.setWBGainValue(sca - 40);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$25 */
    class RunnableC078025 implements Runnable {
        RunnableC078025() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int scaMf = FVContentFragment.this.curScrollScaleMf;
            if (scaMf >= 10) {
                if (!FVContentFragment.this.cameraManager.isMaunalFocus()) {
                    FVContentFragment.this.cameraManager.enableMFMode(true);
                }
                double sc = (scaMf - 10) / 10;
                FVContentFragment.this.cameraManager.setFocusDistance((float) sc);
                return;
            }
            if (scaMf < 5) {
                if (FVContentFragment.this.cameraManager.isMaunalFocus()) {
                    FVContentFragment.this.cameraManager.enableMFMode(false);
                }
            } else if (!FVContentFragment.this.cameraManager.isMaunalFocus()) {
                FVContentFragment.this.cameraManager.enableMFMode(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$26 */
    class RunnableC078126 implements Runnable {
        RunnableC078126() {
        }

        @Override // java.lang.Runnable
        public void run() {
            float pro = (FVContentFragment.this.curScrollScaleWT + 10) / 10.0f;
            FVContentFragment.this.cameraManager.setZoom(pro);
            CameraUtils.setZoomValue(pro);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        if (this.rlFocus != null) {
            this.rlFocus.setVisibility(8);
        }
        this.seekbarFocalLength.setProgress(0);
        this.ic_seekbar_content_thumb_bubble_text.setText("1.0");
        CameraUtils.setCamLengthProgress(0);
        CameraUtils.setCamWtProRealTimeValue(0);
        this.onResume = false;
        this.surfaceView.onPause();
        if (this.broad != null) {
            getActivity().unregisterReceiver(this.broad);
        }
        if (this.mOrEventAngleListener != null) {
            this.mOrEventAngleListener.disable();
        }
        if (this.countTimer != null) {
            this.countTimer.cancel();
            this.tvTimer.setText("");
        }
        if (this.hitchCockCountTimer != null) {
            this.hitchCockCountTimer.cancel();
            this.tvTimer.setText("");
        }
        if (CameraUtils.isFullShotIng()) {
            cancelFullShot();
        }
        Log.e("-------------", "---------  onPause  onPause  onPause  onPause  ------");
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$28 */
    class C078328 extends Func {
        C078328() {
        }

        @Override // com.github.kayvannj.permission_utils.Func
        protected void call() {
            FVContentFragment.this.initCamera();
        }
    }

    private void askPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            this.requestObject = PermissionUtil.with(this).request("android.permission.CAMERA").onAllGranted(new C078328()).onAnyDenied(new C078227()).ask(25);
        } else {
            initCamera();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$27 */
    class C078227 extends Func {
        C078227() {
        }

        @Override // com.github.kayvannj.permission_utils.Func
        protected void call() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCamera() {
        if (this.useCamera2) {
            initCamera2();
        } else {
            initCamera1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cameraReatartSetValue() {
        if (this.cameraManager != null && this.cameraManager.isCameraOpened()) {
            new Handler().postDelayed(new RunnableC078429(), 150L);
            int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
            if (cameraHandModel != 107212 && this.cameraManager != null && this.cameraManager.isCameraOpened()) {
                setCameraHandModelShortCutAuto();
            }
            int camera_prevent_jitter = ((Integer) SPUtils.get(getActivity(), "camera_prevent_jitter_yes_no", 107015)).intValue();
            if (camera_prevent_jitter == 107017) {
                Util.sendIntEventMessge(10997);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$29 */
    class RunnableC078429 implements Runnable {
        RunnableC078429() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int cameraHandModel = ((Integer) SPUtils.get(FVContentFragment.this.mContext, "label_camera_hand_model", 107212)).intValue();
            if (cameraHandModel != 107212) {
                SPUtils.put(FVContentFragment.this.mContext, "wb_mode", 10019);
            }
            int wbMode = ((Integer) SPUtils.get(FVContentFragment.this.mContext, "wb_mode", 10019)).intValue();
            if (wbMode != 10019) {
                FVContentFragment.this.resetWhiteBalance();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$30 */
    class C078630 implements FVCamereManagerCallback {
        C078630() {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onCameraDisconnected() {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onCameraError(int err) {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onCameraClosed() {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onCameraStarted() {
            Size picsize;
            int lensMode2 = ((Integer) SPUtils.get(FVContentFragment.this.getActivity(), "camera_lens_mode", 10102)).intValue();
            if (lensMode2 == 10101) {
                picsize = CameraUtils.getMaxSupOrReComPictureFrontSize() == 0 ? FVContentFragment.this.cameraManager.getRecommendPictureSize() : FVContentFragment.this.cameraManager.getMaxSupportedPictureSize();
            } else {
                picsize = CameraUtils.getMaxSupOrReComPictureSize() == 0 ? FVContentFragment.this.cameraManager.getRecommendPictureSize() : FVContentFragment.this.cameraManager.getMaxSupportedPictureSize();
            }
            FVContentFragment.this.cameraManager.setPictureResolution(picsize);
            CameraUtils.setAppMaxZoom(FVContentFragment.this.cameraManager.getMaxZoom());
            if (FVContentFragment.this.cameraManager.getCameraManagerType() == 1) {
                FVContentFragment.this.cameraManager.getMaxZoom();
                CameraUtils.setScaleScrollViewTradWTMaxNums(FVContentFragment.this.cameraManager.getMaxZoom());
            } else {
                double maxZoom = ((double) FVContentFragment.this.cameraManager.getMaxZoom()) - 1.0d;
                CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
            }
            CameraUtils.setScaleScrollViewMFMaxNums(FVContentFragment.this.cameraManager.getMinFocusDistance() + 1.0f);
            CameraUtils.setMediaRecordSize(FVContentFragment.this.cameraManager.getSupportedMediaRecordQuality());
            FVContentFragment.this.cameraReatartSetValue();
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onPictureTaken(Bitmap bitmap) {
            File pictureFile;
            CameraUtils.setHasTakePhotoOrVideo(true);
            int fullMode = ((Integer) SPUtils.get(FVContentFragment.this.getActivity(), "full_shot", 10024)).intValue();
            boolean moveTimeLapseMode = ((Boolean) SPUtils.get(FVContentFragment.this.getActivity(), "move_time_lapse_photo_mode", false)).booleanValue();
            System.gc();
            if (fullMode == 10024) {
                File pictureFile2 = moveTimeLapseMode ? Util.getOutputMediaFile(1, 2, FVContentFragment.this.mContext) : Util.getOutputMediaFile(1, 1, FVContentFragment.this.mContext);
                try {
                    if (pictureFile2 == null) {
                        return;
                    }
                    if (FVContentFragment.this.cameraManager.getCurrentCameraMode() == 0 || "samsung,xiaomi,oneplus,sony,google".contains(Build.BRAND.toLowerCase()) || "samsung,xiaomi,oneplus,sony,google".contains(Build.MANUFACTURER.toLowerCase())) {
                        bitmap = Util.rotateBitmapJudgment(FVContentFragment.this.getActivity(), bitmap);
                    }
                    FileOutputStream fos = new FileOutputStream(pictureFile2);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
                    fos.flush();
                    fos.close();
                    if (moveTimeLapseMode) {
                        return;
                    } else {
                        return;
                    }
                } catch (FileNotFoundException e) {
                    Log.d("ASDF", "File not found: " + e.getMessage());
                    if (moveTimeLapseMode) {
                        return;
                    } else {
                        return;
                    }
                } catch (IOException e2) {
                    Log.d("ASDF", "Error accessing file: " + e2.getMessage());
                    if (moveTimeLapseMode) {
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (moveTimeLapseMode) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (moveTimeLapseMode) {
                        MoveTimelapseUtil.getInstance();
                        MoveTimelapseUtil.setTakenPictrueCommun(true);
                        Util.sendIntEventMessge(106303, pictureFile2.getPath());
                    } else {
                        Util.sendIntEventMessge(10505, pictureFile2.getPath());
                        Util.updateGallery(FVContentFragment.this.getContext(), pictureFile2.getPath(), "image/*");
                    }
                }
            }
            int panama_save = ((Integer) SPUtils.get(FVContentFragment.this.getActivity(), "panama_photo_save_yes_no", 107010)).intValue();
            if (panama_save == 107020) {
                pictureFile = Util.getOutputMediaFile(1, 1, FVContentFragment.this.mContext);
                CameraUtils.setHasTakePhotoOrVideo(true);
            } else {
                pictureFile = Util.getOutputMediaFile(1, 2, FVContentFragment.this.mContext);
            }
            try {
                if (pictureFile != null) {
                    if (FVContentFragment.this.cameraManager.getCurrentCameraMode() == 0 || "samsung,xiaomi,oneplus,sony,google".contains(Build.BRAND.toLowerCase()) || "samsung,xiaomi,oneplus,sony,google".contains(Build.MANUFACTURER.toLowerCase())) {
                        bitmap = Util.rotateBitmapJudgment(FVContentFragment.this.getActivity(), bitmap);
                    }
                    FileOutputStream fos2 = new FileOutputStream(pictureFile);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos2);
                    fos2.flush();
                    fos2.close();
                    Util.sendIntEventMessge(105010, pictureFile.getPath());
                }
            } catch (IOException e4) {
                Log.d("ASDF", "Error accessing file: " + e4.getMessage());
            } catch (FileNotFoundException e5) {
                Log.d("ASDF", "File not found: " + e5.getMessage());
            } catch (Exception e6) {
                e6.printStackTrace();
            } finally {
                Util.updateGallery(FVContentFragment.this.getContext(), pictureFile.getPath(), "image/*");
            }
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onPictureTakeError(int reason) {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onPictureTakeCompleted() {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onRawPictureTaken(Image image, DngCreator dngCreator) {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onRecordStarted() {
            FVContentFragment.this.changeWirelessChargeOn(false);
            Util.sendIntEventMessge(10507);
            FVContentFragment.this.startTimer();
            Log.e("--------------", "-------- onRecord  Started  Started ------");
            CameraUtils.setBooRecordStarted(true);
            FVContentFragment.this.setRecordingResolutionFpsUI(true);
            Util.sendIntEventMessge(100010);
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onRecordError(String reason) {
            FVContentFragment.this.changeWirelessChargeOn(true);
            Util.sendIntEventMessge(10506);
            FVContentFragment.this.timer.stop();
            FVContentFragment.this.timer.setVisibility(8);
            FVContentFragment.this.timer_horizontal.stop();
            FVContentFragment.this.timer_horizontal.setVisibility(8);
            FVContentFragment.this.timer.setBase(SystemClock.elapsedRealtime());
            FVContentFragment.this.timer_horizontal.setBase(SystemClock.elapsedRealtime());
            FVContentFragment.this.chro_timer.stop();
            FVContentFragment.this.linear_timer.setVisibility(8);
            MoveTimelapseUtil.getInstance().setIsHitchCockRecord(0);
            CameraUtils.setIsHitchCockRecordUI(false);
            FVContentFragment.this.setCameraHandModelUIVideoVisibleOrGone(false);
            FVContentFragment.this.timer_size_all.setVisibility(8);
            FVContentFragment.this.timer_size_all_view.setVisibility(8);
            FVContentFragment.this.timer_size_all_horizontal.setVisibility(8);
            FVContentFragment.this.timer_size_all_view_horizontal.setVisibility(8);
            if (FVContentFragment.this.mMyRecordingCountDownTimer != null) {
                FVContentFragment.this.mMyRecordingCountDownTimer.cancel();
            }
            FVContentFragment.this.stopScreenBrightnessTimeToDark();
            MoveTimelapseUtil.getInstance();
            MoveTimelapseUtil.setCameraVideoSymbolStart(0);
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 1 && MoveTimelapseUtil.getTimeLapseStaticOrDynamic()) {
                BleByteUtil.setPTZParameters((byte) 55, (byte) 0, (byte) 0);
            }
            MoveTimelapseUtil.getInstance().setCameraProgressLinear(0);
            Log.e("--------------", "-------- onRecord Error Error ------");
            CameraUtils.setBooRecordStarted(false);
            Util.sendIntEventMessge(10998);
            if (FVContentFragment.this.cameraManager.getCameraManagerType() == 1) {
                String systemModel = Util.getSystemModel();
                if ("Redmi Note 5".equals(systemModel)) {
                    BackgroundMusic.getInstance(FVContentFragment.this.getContext()).playRecordSound(FVContentFragment.this.getContext(), "record_end");
                }
            }
            FVContentFragment.this.setRecordingResolutionFpsUI(false);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                CameraUtils.setFrameLayerNumber(0);
            }
            Util.sendIntEventMessge(100010);
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onRecordEnd(String path) {
            FVContentFragment.this.changeWirelessChargeOn(true);
            ViseLog.m1222e("callback onRecordEnd");
            CameraUtils.setBooRecordStarted(false);
            CameraUtils.setHasTakePhotoOrVideo(true);
            FVContentFragment.this.timer.stop();
            FVContentFragment.this.timer.setVisibility(8);
            FVContentFragment.this.timer_horizontal.stop();
            FVContentFragment.this.timer_horizontal.setVisibility(8);
            FVContentFragment.this.timer.setBase(SystemClock.elapsedRealtime());
            FVContentFragment.this.timer_horizontal.setBase(SystemClock.elapsedRealtime());
            FVContentFragment.this.chro_timer.stop();
            FVContentFragment.this.linear_timer.setVisibility(8);
            MoveTimelapseUtil.getInstance().setIsHitchCockRecord(0);
            CameraUtils.setIsHitchCockRecordUI(false);
            FVContentFragment.this.setCameraHandModelUIVideoVisibleOrGone(false);
            FVContentFragment.this.timer_size_all.setVisibility(8);
            FVContentFragment.this.timer_size_all_view.setVisibility(8);
            FVContentFragment.this.timer_size_all_horizontal.setVisibility(8);
            FVContentFragment.this.timer_size_all_view_horizontal.setVisibility(8);
            if (FVContentFragment.this.mMyRecordingCountDownTimer != null) {
                FVContentFragment.this.mMyRecordingCountDownTimer.cancel();
            }
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 1 && MoveTimelapseUtil.getTimeLapseStaticOrDynamic()) {
                BleByteUtil.setPTZParameters((byte) 55, (byte) 0, (byte) 0);
            }
            String path2 = (String) SPUtils.get(FVContentFragment.this.getActivity(), "current_video_path", "");
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 0) {
                if (CameraUtils.getMoveOrDelayTimeLapsePath() != null) {
                    path2 = CameraUtils.getMoveOrDelayTimeLapsePath();
                }
            } else {
                path2 = (String) SPUtils.get(FVContentFragment.this.getActivity(), "current_video_path", "");
            }
            Util.sendIntEventMessge(10506, path2);
            Util.updateGalleryForVideo(FVContentFragment.this.getActivity(), path2);
            FVContentFragment.this.stopScreenBrightnessTimeToDark();
            MoveTimelapseUtil.getInstance();
            MoveTimelapseUtil.setCameraVideoSymbolStart(0);
            MoveTimelapseUtil.getInstance().setCameraProgressLinear(0);
            Util.sendIntEventMessge(10998);
            Log.e("--------------", "-------- onRecord  End  End ------  path  " + path2);
            if (FVContentFragment.this.cameraManager.getCameraManagerType() == 1) {
                String systemModel = Util.getSystemModel();
                if ("Redmi Note 5".equals(systemModel)) {
                    BackgroundMusic.getInstance(FVContentFragment.this.getContext()).playRecordSound(FVContentFragment.this.getContext(), "record_end");
                }
            }
            FVContentFragment.this.setRecordingResolutionFpsUI(false);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                CameraUtils.setFrameLayerNumber(0);
            }
            Util.sendIntEventMessge(100010);
        }
    }

    private void initCamera1() {
        this.cameraManager = FVCameraManager.CreateCamera1Manager(getActivity(), this.surfaceView.toCamera1view(), new C078630());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$31 */
    class C078731 implements FVCamereManagerCallback {
        C078731() {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onCameraDisconnected() {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onCameraError(int err) {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onCameraClosed() {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onCameraStarted() {
            Size picsize;
            int lensMode2 = ((Integer) SPUtils.get(FVContentFragment.this.getActivity(), "camera_lens_mode", 10102)).intValue();
            if (lensMode2 == 10101) {
                picsize = CameraUtils.getMaxSupOrReComPictureFrontSize() == 0 ? FVContentFragment.this.cameraManager.getRecommendPictureSize() : FVContentFragment.this.cameraManager.getMaxSupportedPictureSize();
            } else {
                picsize = CameraUtils.getMaxSupOrReComPictureSize() == 0 ? FVContentFragment.this.cameraManager.getRecommendPictureSize() : FVContentFragment.this.cameraManager.getMaxSupportedPictureSize();
            }
            FVContentFragment.this.cameraManager.setPictureResolution(picsize);
            CameraUtils.setAppMaxZoom(FVContentFragment.this.cameraManager.getMaxZoom());
            if (FVContentFragment.this.cameraManager.getCameraManagerType() == 1) {
                FVContentFragment.this.cameraManager.getMaxZoom();
                CameraUtils.setScaleScrollViewTradWTMaxNums(FVContentFragment.this.cameraManager.getMaxZoom());
            } else {
                double maxZoom = ((double) FVContentFragment.this.cameraManager.getMaxZoom()) - 1.0d;
                CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
            }
            int lensMode = ((Integer) SPUtils.get(FVContentFragment.this.getActivity(), "camera_lens_mode", 10102)).intValue();
            if (lensMode != 10101) {
                CameraUtils.setScaleScrollViewMFMaxNums(FVContentFragment.this.cameraManager.getMinFocusDistance() + 1.0f);
            } else {
                CameraUtils.setScaleScrollViewMFMaxNums(0.0d);
            }
            Size[] medRecSizeNew = FVContentFragment.this.cameraManager.getSupportedMediaRecordSizes();
            CameraUtils.setMediaRecordSizeTwo(medRecSizeNew);
            FVContentFragment.this.cameraReatartSetValue();
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onPictureTaken(Bitmap bitmap) {
            File pictureFile;
            CameraUtils.setHasTakePhotoOrVideo(true);
            int fullMode = ((Integer) SPUtils.get(FVContentFragment.this.getActivity(), "full_shot", 10024)).intValue();
            boolean moveTimeLapseMode = ((Boolean) SPUtils.get(FVContentFragment.this.getActivity(), "move_time_lapse_photo_mode", false)).booleanValue();
            System.gc();
            if (fullMode == 10024) {
                File pictureFile2 = moveTimeLapseMode ? Util.getOutputMediaFile(1, 2, FVContentFragment.this.mContext) : Util.getOutputMediaFile(1, 1, FVContentFragment.this.mContext);
                try {
                    if (pictureFile2 == null) {
                        return;
                    }
                    if (FVContentFragment.this.cameraManager.getCurrentCameraMode() == 0 || "samsung,xiaomi,oneplus,sony,google".contains(Build.BRAND.toLowerCase()) || "samsung,xiaomi,oneplus,sony,google".contains(Build.MANUFACTURER.toLowerCase())) {
                        bitmap = Util.rotateBitmapJudgment(FVContentFragment.this.getActivity(), bitmap);
                    }
                    FileOutputStream fos = new FileOutputStream(pictureFile2);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos);
                    fos.flush();
                    fos.close();
                    if (moveTimeLapseMode) {
                        return;
                    } else {
                        return;
                    }
                } catch (FileNotFoundException e) {
                    Log.d("ASDF", "File not found: " + e.getMessage());
                    if (moveTimeLapseMode) {
                        return;
                    } else {
                        return;
                    }
                } catch (IOException e2) {
                    Log.d("ASDF", "Error accessing file: " + e2.getMessage());
                    if (moveTimeLapseMode) {
                        return;
                    } else {
                        return;
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                    if (moveTimeLapseMode) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (moveTimeLapseMode) {
                        MoveTimelapseUtil.getInstance();
                        MoveTimelapseUtil.setTakenPictrueCommun(true);
                        Util.sendIntEventMessge(106303, pictureFile2.getPath());
                    } else {
                        Util.sendIntEventMessge(10505, pictureFile2.getPath());
                        Util.updateGallery(FVContentFragment.this.getContext(), pictureFile2.getPath(), "image/*");
                    }
                }
            }
            int panama_save = ((Integer) SPUtils.get(FVContentFragment.this.getActivity(), "panama_photo_save_yes_no", 107010)).intValue();
            if (panama_save == 107020) {
                pictureFile = Util.getOutputMediaFile(1, 1, FVContentFragment.this.mContext);
                CameraUtils.setHasTakePhotoOrVideo(true);
            } else {
                pictureFile = Util.getOutputMediaFile(1, 2, FVContentFragment.this.mContext);
            }
            try {
                if (pictureFile != null) {
                    if (FVContentFragment.this.cameraManager.getCurrentCameraMode() == 0 || "samsung,xiaomi,oneplus,sony,google".contains(Build.BRAND.toLowerCase()) || "samsung,xiaomi,oneplus,sony,google".contains(Build.MANUFACTURER.toLowerCase())) {
                        bitmap = Util.rotateBitmapJudgment(FVContentFragment.this.getActivity(), bitmap);
                    }
                    FileOutputStream fos2 = new FileOutputStream(pictureFile);
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fos2);
                    fos2.flush();
                    fos2.close();
                    Util.sendIntEventMessge(105010, pictureFile.getPath());
                }
            } catch (IOException e4) {
                Log.d("ASDF", "Error accessing file: " + e4.getMessage());
            } catch (FileNotFoundException e5) {
                Log.d("ASDF", "File not found: " + e5.getMessage());
            } catch (Exception e6) {
                e6.printStackTrace();
            } finally {
                Util.updateGallery(FVContentFragment.this.getContext(), pictureFile.getPath(), "image/*");
            }
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onPictureTakeError(int reason) {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onPictureTakeCompleted() {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onRawPictureTaken(Image image, DngCreator dngCreator) {
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onRecordStarted() {
            FVContentFragment.this.changeWirelessChargeOn(false);
            Util.sendIntEventMessge(10507);
            FVContentFragment.this.startTimer();
            Log.e("--------------", "-------- onRecord  Started  Started ------");
            CameraUtils.setBooRecordStarted(true);
            FVContentFragment.this.setRecordingResolutionFpsUI(true);
            Util.sendIntEventMessge(100010);
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onRecordError(String reason) {
            FVContentFragment.this.changeWirelessChargeOn(true);
            Util.sendIntEventMessge(10506);
            FVContentFragment.this.timer.stop();
            FVContentFragment.this.timer.setVisibility(8);
            FVContentFragment.this.timer_horizontal.stop();
            FVContentFragment.this.timer_horizontal.setVisibility(8);
            FVContentFragment.this.timer.setBase(SystemClock.elapsedRealtime());
            FVContentFragment.this.timer_horizontal.setBase(SystemClock.elapsedRealtime());
            FVContentFragment.this.chro_timer.stop();
            FVContentFragment.this.linear_timer.setVisibility(8);
            MoveTimelapseUtil.getInstance().setIsHitchCockRecord(0);
            CameraUtils.setIsHitchCockRecordUI(false);
            FVContentFragment.this.setCameraHandModelUIVideoVisibleOrGone(false);
            FVContentFragment.this.timer_size_all.setVisibility(8);
            FVContentFragment.this.timer_size_all_view.setVisibility(8);
            FVContentFragment.this.timer_size_all_horizontal.setVisibility(8);
            FVContentFragment.this.timer_size_all_view_horizontal.setVisibility(8);
            if (FVContentFragment.this.mMyRecordingCountDownTimer != null) {
                FVContentFragment.this.mMyRecordingCountDownTimer.cancel();
            }
            FVContentFragment.this.stopScreenBrightnessTimeToDark();
            MoveTimelapseUtil.getInstance();
            MoveTimelapseUtil.setCameraVideoSymbolStart(0);
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 1 && MoveTimelapseUtil.getTimeLapseStaticOrDynamic()) {
                BleByteUtil.setPTZParameters((byte) 55, (byte) 0, (byte) 0);
            }
            MoveTimelapseUtil.getInstance().setCameraProgressLinear(0);
            Log.e("--------------", "-------- onRecord Error Error ------");
            CameraUtils.setBooRecordStarted(false);
            Util.sendIntEventMessge(10998);
            if (FVContentFragment.this.cameraManager.getCameraManagerType() != 1) {
                BackgroundMusic.getInstance(FVContentFragment.this.getContext()).playRecordSound(FVContentFragment.this.getContext(), "record_end");
            }
            FVContentFragment.this.setRecordingResolutionFpsUI(false);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                CameraUtils.setFrameLayerNumber(0);
            }
            Util.sendIntEventMessge(100010);
        }

        @Override // com.freevisiontech.cameralib.FVCamereManagerCallback
        public void onRecordEnd(String path) {
            FVContentFragment.this.changeWirelessChargeOn(true);
            ViseLog.m1222e("callback onRecordEnd");
            CameraUtils.setBooRecordStarted(false);
            CameraUtils.setHasTakePhotoOrVideo(true);
            FVContentFragment.this.timer.stop();
            FVContentFragment.this.timer.setVisibility(8);
            FVContentFragment.this.timer_horizontal.stop();
            FVContentFragment.this.timer_horizontal.setVisibility(8);
            FVContentFragment.this.timer.setBase(SystemClock.elapsedRealtime());
            FVContentFragment.this.timer_horizontal.setBase(SystemClock.elapsedRealtime());
            FVContentFragment.this.chro_timer.stop();
            FVContentFragment.this.linear_timer.setVisibility(8);
            MoveTimelapseUtil.getInstance().setIsHitchCockRecord(0);
            CameraUtils.setIsHitchCockRecordUI(false);
            FVContentFragment.this.setCameraHandModelUIVideoVisibleOrGone(false);
            FVContentFragment.this.timer_size_all.setVisibility(8);
            FVContentFragment.this.timer_size_all_view.setVisibility(8);
            FVContentFragment.this.timer_size_all_horizontal.setVisibility(8);
            FVContentFragment.this.timer_size_all_view_horizontal.setVisibility(8);
            if (FVContentFragment.this.mMyRecordingCountDownTimer != null) {
                FVContentFragment.this.mMyRecordingCountDownTimer.cancel();
            }
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 1 && MoveTimelapseUtil.getTimeLapseStaticOrDynamic()) {
                BleByteUtil.setPTZParameters((byte) 55, (byte) 0, (byte) 0);
            }
            String path2 = (String) SPUtils.get(FVContentFragment.this.getActivity(), "current_video_path", "");
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 0) {
                if (CameraUtils.getMoveOrDelayTimeLapsePath() != null) {
                    path2 = CameraUtils.getMoveOrDelayTimeLapsePath();
                }
            } else {
                path2 = (String) SPUtils.get(FVContentFragment.this.getActivity(), "current_video_path", "");
            }
            Util.sendIntEventMessge(10506, path2);
            Util.updateGalleryForVideo(FVContentFragment.this.getActivity(), path2);
            FVContentFragment.this.stopScreenBrightnessTimeToDark();
            MoveTimelapseUtil.getInstance();
            MoveTimelapseUtil.setCameraVideoSymbolStart(0);
            MoveTimelapseUtil.getInstance().setCameraProgressLinear(0);
            Util.sendIntEventMessge(10998);
            Log.e("--------------", "-------- onRecord  End  End ------  path  " + path2);
            if (FVContentFragment.this.cameraManager.getCameraManagerType() != 1) {
                BackgroundMusic.getInstance(FVContentFragment.this.getContext()).playRecordSound(FVContentFragment.this.getContext(), "record_end");
            }
            FVContentFragment.this.setRecordingResolutionFpsUI(false);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                CameraUtils.setFrameLayerNumber(0);
            }
            Util.sendIntEventMessge(100010);
        }
    }

    private void initCamera2() {
        this.cameraManager = FVCameraManager.CreateCamera2Manager(getActivity(), this.surfaceView.toCamera2view(), null, new C078731());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRecordingResolutionFpsUI(boolean boo) {
        int qulity;
        if (boo) {
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 0 && MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
                this.ll_start_video_recording_resolution_fps.setVisibility(8);
            } else {
                this.ll_start_video_recording_resolution_fps.setVisibility(0);
            }
        } else {
            this.ll_start_video_recording_resolution_fps.setVisibility(8);
        }
        int lensMode2 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (lensMode2 == 10101) {
            qulity = CameraUtils.getCheckMediaRecordFrontSize();
        } else {
            qulity = CameraUtils.getCheckMediaRecordSize();
        }
        if (this.cameraManager.getCameraManagerType() == 1) {
            this.tx_start_video_recording_resolution.setText(CameraUtils.getRecordSizeText(qulity) + "");
            this.tx_start_video_recording_fps.setText("30fps");
            return;
        }
        int lensMode3 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (lensMode3 == 10101) {
            String highSpeed = SPUtils.get(getActivity(), "front_high_speed_video_resolution", "").toString();
            if ("".equals(highSpeed)) {
                Size size = CameraUtils.getCheckMediaRecordFrontSizeTwo();
                this.tx_start_video_recording_resolution.setText(size.getHeight() + "P");
                this.tx_start_video_recording_fps.setText("30fps");
                return;
            } else {
                String siz = highSpeed.substring(0, highSpeed.indexOf("["));
                Size size2 = CameraUtils.getRecordStringToSize(siz);
                String fps = highSpeed.substring(highSpeed.indexOf("[") + 1, highSpeed.indexOf(","));
                this.tx_start_video_recording_resolution.setText(size2.getHeight() + "P");
                this.tx_start_video_recording_fps.setText(fps + "fps");
                return;
            }
        }
        String highSpeed2 = SPUtils.get(getActivity(), "high_speed_video_resolution", "").toString();
        if ("".equals(highSpeed2)) {
            Size size3 = CameraUtils.getCheckMediaRecordSizeTwo();
            this.tx_start_video_recording_resolution.setText(size3.getHeight() + "P");
            this.tx_start_video_recording_fps.setText("30fps");
        } else {
            String siz2 = highSpeed2.substring(0, highSpeed2.indexOf("["));
            Size size4 = CameraUtils.getRecordStringToSize(siz2);
            String fps2 = highSpeed2.substring(highSpeed2.indexOf("[") + 1, highSpeed2.indexOf(","));
            this.tx_start_video_recording_resolution.setText(size4.getHeight() + "P");
            this.tx_start_video_recording_fps.setText(fps2 + "fps");
        }
    }

    private void setCameraFocusLockOrMove() {
        int camera_focus = ((Integer) SPUtils.get(getActivity(), "camera_focus_lock_or_move", 107040)).intValue();
        if (camera_focus == 107040) {
            setAutoFocusModeNewCameraOpen();
        } else {
            setAutoFocusModeNewCameraLock();
        }
    }

    private void setAutoFocusModeNewCameraLock() {
        if (this.cameraManager.getCameraManagerType() == 1) {
            this.cameraManager.lockFocus(new C078832());
        } else {
            this.cameraManager.lockFocus(new C078933());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$32 */
    class C078832 implements Camera.AutoFocusCallback {
        C078832() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean success, Camera camera) {
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$33 */
    class C078933 implements Camera2Manager.AutoFocusListener {
        C078933() {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusLocked() {
            Log.v("TEST", "autoFocus locked");
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusUnlocked() {
            Log.v("TEST", "autoFocus unlocked");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAutoFocusModeNewCameraOpen() {
        Log.e("------------", "--------333 全景拍照 不锁焦 open ------");
        if (this.cameraManager.getCameraManagerType() == 1) {
            this.cameraManager.cancelAutoFocus();
        } else {
            this.cameraManager.cancelAutoFocus(new C079034());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$34 */
    class C079034 implements Camera2Manager.AutoFocusListener {
        C079034() {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusLocked() {
            Log.v("Camera2", "cancelAutoFocusLock locked");
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusUnlocked() {
            Log.v("Camera2", "cancelAutoFocusLock unlocked");
        }
    }

    private void setAutoFocusModeNewCameraClose() {
        if (this.cameraManager.getCameraManagerType() == 1) {
            Rect rect1 = calculateTapAreaCenter(this.widthPingMu / 2, this.heightPingMu / 2, 1.0f);
            this.cameraManager.autoFocus(rect1, null);
        } else {
            this.cameraManager.autoFocus(this.widthPingMu / 2, this.heightPingMu / 2, false, new C079135());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$35 */
    class C079135 implements Camera2Manager.AutoFocusListener {
        C079135() {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusLocked() {
            Log.v("TEST", "autoFocus locked");
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusUnlocked() {
            Log.v("TEST", "autoFocus unlocked");
        }
    }

    private Rect calculateTapArea(float x, float y, float coefficient) {
        int areaSize = Float.valueOf(200.0f * coefficient).intValue();
        int centerX = (int) (((x / this.cameraManager.getPreviewResolution().getWidth()) * 2000.0f) - 1000.0f);
        int centerY = (int) (((y / this.cameraManager.getPreviewResolution().getHeight()) * 2000.0f) - 1000.0f);
        int left = clamp(centerX - (areaSize / 2), -1000, 1000);
        int top = clamp(centerY - (areaSize / 2), -1000, 1000);
        RectF rectF = new RectF(left, top, left + areaSize, top + areaSize);
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    private Rect calculateTapAreaCenter(float x, float y, float coefficient) {
        int areaSize = Float.valueOf(200.0f * coefficient).intValue();
        int centerX = (int) (((x / this.cameraManager.getPreviewResolution().getWidth()) * 2000.0f) - 1000.0f);
        int centerY = (int) (((y / this.cameraManager.getPreviewResolution().getHeight()) * 2000.0f) - 1000.0f);
        int left = clamp(centerX - (areaSize / 2), -1000, 1000);
        int top = clamp(centerY - (areaSize / 2), -1000, 1000);
        RectF rectF = new RectF(left, top, left + areaSize, top + areaSize);
        return new Rect(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
    }

    private int clamp(int x, int min, int max) {
        if (x > max) {
            return max;
        }
        return x < min ? min : x;
    }

    public FVCameraManager getCameraManager() {
        return this.cameraManager;
    }

    private class OrientationBroad extends BroadcastReceiver {
        private OrientationBroad() {
        }

        /* synthetic */ OrientationBroad(FVContentFragment x0, HandlerC07631 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                FVContentFragment.this.getAngle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAngle() {
        this.angle = ScreenOrientationUtil.getInstance().getOrientation();
        if (this.angle == 0) {
            this.handler.sendEmptyMessage(0);
            this.mRotateHandler.sendEmptyMessage(0);
            return;
        }
        if (this.angle == 90) {
            this.handler.sendEmptyMessage(90);
            this.mRotateHandler.sendEmptyMessage(90);
        } else if (this.angle == 180) {
            this.handler.sendEmptyMessage(180);
            this.mRotateHandler.sendEmptyMessage(180);
        } else if (this.angle == 270) {
            this.handler.sendEmptyMessage(270);
            this.mRotateHandler.sendEmptyMessage(270);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotateView(int angle, View... views) {
        for (View view : views) {
            if (angle != this.mStartAngle) {
                ObjectAnimator animator = ObjectAnimator.ofFloat(view, "rotation", this.mStartAngle, angle);
                animator.setDuration(300L);
                animator.setInterpolator(new LinearInterpolator());
                animator.start();
                animator.addListener(new C079236(angle));
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$36 */
    class C079236 extends AnimatorListenerAdapter {
        final /* synthetic */ int val$angle;

        C079236(int i) {
            this.val$angle = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVContentFragment.this.mStartAngle = this.val$angle;
        }
    }

    private void initStatus() {
        int gridingMode = ((Integer) SPUtils.get(getActivity(), "griding_mode", 10015)).intValue();
        FVModeSelectEvent fvModeSelectEvent = new FVModeSelectEvent();
        fvModeSelectEvent.setMode(gridingMode);
        onModeSwitch(fvModeSelectEvent);
    }

    private void initListener() {
        this.seekbarFocalLength.setOnSeekBarChangeListener(this);
        this.seekbarBrightness.setOnSeekBarChangeListener(this);
        this.seekbarBrightness2.setOnSeekBarChangeListener(this);
        this.btnFullShotCancel.setOnClickListener(this);
        this.iv_mark_quit_out.setOnClickListener(this);
        this.iv_mark_quit_out_vertical.setOnClickListener(this);
        this.iv_mark_setting_menu.setOnClickListener(this);
        this.iv_mark_setting_menu_vertical.setOnClickListener(this);
    }

    private void getGestureOneFingerOnClickListerDown() {
        if (this.rlFocus.getVisibility() == 0) {
            int preBrightProgress = this.curBrightProgress;
            if (this.angle == 0) {
                this.curBrightProgress--;
            } else if (this.angle != 90) {
                if (this.angle == 180) {
                    this.curBrightProgress++;
                } else if (this.angle == 270) {
                }
            }
            if (preBrightProgress != this.curBrightProgress) {
                this.isBrightUp = true;
                this.seekbarBrightness.setProgress(this.curBrightProgress);
                this.seekbarBrightness2.setProgress(this.curBrightProgress);
                CameraUtils.setCamExposureLengthProgress(this.curBrightProgress);
            }
            if (this.handler != null) {
                while (this.handler.hasMessages(16)) {
                    this.handler.removeMessages(16);
                }
                this.handler.removeMessages(16);
                this.handler.sendEmptyMessageDelayed(16, 8000L);
            }
        }
    }

    private void getGestureOneFingerOnClickListerTop() {
        if (this.rlFocus.getVisibility() == 0) {
            int preBrightProgress = this.curBrightProgress;
            if (this.angle == 0) {
                this.curBrightProgress++;
            } else if (this.angle != 90) {
                if (this.angle == 180) {
                    this.curBrightProgress--;
                } else if (this.angle == 270) {
                }
            }
            if (preBrightProgress != this.curBrightProgress) {
                this.isBrightUp = true;
                this.seekbarBrightness.setProgress(this.curBrightProgress);
                this.seekbarBrightness2.setProgress(this.curBrightProgress);
                CameraUtils.setCamExposureLengthProgress(this.curBrightProgress);
            }
            if (this.handler != null) {
                while (this.handler.hasMessages(16)) {
                    this.handler.removeMessages(16);
                }
                this.handler.removeMessages(16);
                this.handler.sendEmptyMessageDelayed(16, 8000L);
            }
        }
    }

    private void getGestureOneFingerOnClickListerRight() {
        if (this.rlFocus.getVisibility() == 0) {
            int preBrightProgress = this.curBrightProgress;
            if (this.angle != 0) {
                if (this.angle == 90) {
                    this.curBrightProgress--;
                } else if (this.angle != 180 && this.angle == 270) {
                    this.curBrightProgress++;
                }
            }
            if (preBrightProgress != this.curBrightProgress) {
                this.isBrightUp = true;
                this.seekbarBrightness.setProgress(this.curBrightProgress);
                this.seekbarBrightness2.setProgress(this.curBrightProgress);
                CameraUtils.setCamExposureLengthProgress(this.curBrightProgress);
            }
            if (this.handler != null) {
                while (this.handler.hasMessages(16)) {
                    this.handler.removeMessages(16);
                }
                this.handler.removeMessages(16);
                this.handler.sendEmptyMessageDelayed(16, 8000L);
            }
        }
    }

    private void getGestureOneFingerOnClickListerLeft() {
        if (this.rlFocus.getVisibility() == 0) {
            int preBrightProgress = this.curBrightProgress;
            if (this.angle != 0) {
                if (this.angle == 90) {
                    this.curBrightProgress++;
                } else if (this.angle != 180 && this.angle == 270) {
                    this.curBrightProgress--;
                }
            }
            if (preBrightProgress != this.curBrightProgress) {
                this.isBrightUp = true;
                this.seekbarBrightness.setProgress(this.curBrightProgress);
                this.seekbarBrightness2.setProgress(this.curBrightProgress);
                CameraUtils.setCamExposureLengthProgress(this.curBrightProgress);
            }
            if (this.handler != null) {
                while (this.handler.hasMessages(16)) {
                    this.handler.removeMessages(16);
                }
                this.handler.removeMessages(16);
                this.handler.sendEmptyMessageDelayed(16, 8000L);
            }
        }
    }

    private void getGestureOneFingerOnClickListerAdd() {
        if (this.rlFocus.getVisibility() == 0) {
            int preBrightProgress = this.curBrightProgress;
            if (preBrightProgress != this.curBrightProgress) {
                this.isBrightUp = true;
                this.seekbarBrightness.setProgress(this.curBrightProgress);
                this.seekbarBrightness2.setProgress(this.curBrightProgress);
                CameraUtils.setCamExposureLengthProgress(this.curBrightProgress);
            }
            if (this.handler != null) {
                while (this.handler.hasMessages(16)) {
                    this.handler.removeMessages(16);
                }
                this.handler.removeMessages(16);
                this.handler.sendEmptyMessageDelayed(16, 8000L);
            }
        }
    }

    private void getGestureOneFingerOnClickLister(MotionEvent motionEventFinger) {
        if (motionEventFinger.getPointerCount() <= 1 && this.rlFocus.getVisibility() == 0) {
            int preBrightProgress = this.curBrightProgress;
            MotionEvent mDownEvent = CameraUtils.getGestureDownMotionEvent();
            this.downX = mDownEvent.getX();
            this.downY = mDownEvent.getY();
            float moveX = motionEventFinger.getX();
            float moveY = motionEventFinger.getY();
            float disY = moveY - this.downY;
            float disX = moveX - this.downX;
            Log.d("FVMainActivity", "     disX: " + disX + "     disY: " + disY + "    motionEventFinger: " + motionEventFinger.getX() + " " + motionEventFinger.getY() + "    downX: " + this.downX + "  downY:" + this.downY);
            if (this.angle == 0) {
                if (disY > 10.0f) {
                    this.curBrightProgress--;
                } else if (disY < -10.0f) {
                    this.curBrightProgress++;
                }
            } else if (this.angle == 90) {
                if (disX > 10.0f) {
                    this.curBrightProgress--;
                } else if (disX < -10.0f) {
                    this.curBrightProgress++;
                }
            } else if (this.angle == 180) {
                if (disY > 10.0f) {
                    this.curBrightProgress++;
                } else if (disY < -10.0f) {
                    this.curBrightProgress--;
                }
            } else if (this.angle == 270) {
                if (disX > 10.0f) {
                    this.curBrightProgress++;
                } else if (disX < -10.0f) {
                    this.curBrightProgress--;
                }
            }
            if (preBrightProgress != this.curBrightProgress) {
                this.isBrightUp = true;
                this.seekbarBrightness.setProgress(this.curBrightProgress);
                this.seekbarBrightness2.setProgress(this.curBrightProgress);
                CameraUtils.setCamExposureLengthProgress(this.curBrightProgress);
            }
            if (this.handler != null) {
                while (this.handler.hasMessages(16)) {
                    this.handler.removeMessages(16);
                }
                this.handler.removeMessages(16);
                this.handler.sendEmptyMessageDelayed(16, 8000L);
            }
        }
    }

    private void getGestureTwoFingerOnClickLister(MotionEvent motionEvent2Finger) {
        if (!this.camera_hand_model && !CameraExclusiveUtils.openStretchLensExclusive(getActivity())) {
            if (CameraUtils.getCurrentPageIndex() == 2) {
                int mark_point_spacing = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                if (mark_point_spacing == 107021 && CameraUtils.getMarkPointUIIsVisible()) {
                    this.ll_seekbar_inside_down.setVisibility(0);
                    this.ll_seekbar_inside_down.setOnClickListener(this);
                    return;
                } else if (this.ll_seekbar_inside_down.getVisibility() == 0) {
                    this.ll_seekbar_inside_down.setVisibility(8);
                }
            }
            this.isZoomMode = true;
            this.llSeekbar.setVisibility(0);
            if (this.isZoomMode && !this.camera_hand_model) {
                setZoomEventGesture(motionEvent2Finger);
            }
        }
    }

    private void getGestureOnClickLister(MotionEvent motionEvent) {
        Log.e("-----------", "------ 点击事件     点击事件     点击事件      -----");
        if (!CameraUtils.isFullShotIng() && !this.camera_hand_model && this.cameraManager.isCameraOpened() && this.ll_mark_point.getVisibility() == 8 && this.ll_mark_point_vertical.getVisibility() == 8) {
            setSeekbarBrightnessBackground(true);
            this.downX2 = motionEvent.getX();
            this.downY2 = motionEvent.getY();
            this.onLongClickTouch = false;
            Point deviceSize = Util.getDeviceSize(getActivity());
            if (this.llSeekbar.getVisibility() == 0) {
                int edgeHeight = deviceSize.y - Util.dip2px(getActivity(), 70.0f);
                if (this.downY2 > edgeHeight) {
                    return;
                }
            }
            Rect rect = calculateTapArea(this.downX2, this.downY2, 1.0f);
            if (this.cameraManager.getCameraManagerType() == 1) {
                this.cameraManager.autoFocus(rect, new C079337());
            } else {
                if (this.cameraManager.isMaunalFocus()) {
                    this.cameraManager.enableMFMode(false);
                }
                this.cameraManager.enableManualMode(false);
                this.cameraManager.autoFocus(this.downX2, this.downY2, true, new C079438());
            }
            int x = deviceSize.x;
            int top = Util.dip2px(getActivity(), 60.0f);
            int bottom = x - Util.dip2px(getActivity(), 110.0f);
            if (this.downX2 > top && this.downX2 < bottom) {
                this.curBright = getCurBright(this.seekbarBrightness.getProgress());
                int measuredWidth = this.rlFocus.getMeasuredWidth();
                int measuredHeight = this.rlFocus.getMeasuredHeight();
                RelativeLayout.LayoutParams layout = new RelativeLayout.LayoutParams(this.rlFocus.getLayoutParams());
                if (this.downY2 < measuredHeight / 2) {
                    this.focusStatus = 1;
                    if (this.angle == 90) {
                        this.rlBright2.setVisibility(0);
                        this.rlBright.setVisibility(8);
                    } else {
                        this.rlBright2.setVisibility(8);
                        this.rlBright.setVisibility(0);
                    }
                    layout.setMargins((((int) this.downX2) - (measuredWidth / 2)) + 20, 0, 0, 0);
                    this.rlFocus.setLayoutParams(layout);
                } else if (Util.getDeviceSize(getActivity()).y - this.downY2 < measuredHeight / 2) {
                    this.focusStatus = 2;
                    if (this.angle == 270) {
                        this.rlBright2.setVisibility(0);
                        this.rlBright.setVisibility(8);
                    } else {
                        this.rlBright2.setVisibility(8);
                        this.rlBright.setVisibility(0);
                    }
                    layout.setMargins((((int) this.downX2) - (measuredWidth / 2)) + 20, (int) ((this.downY2 - (measuredWidth / 2)) - 60.0f), 0, 0);
                    this.rlFocus.setLayoutParams(layout);
                } else {
                    this.focusStatus = 0;
                    this.rlBright2.setVisibility(8);
                    this.rlBright.setVisibility(0);
                    layout.setMargins((((int) this.downX2) - (measuredWidth / 2)) + 20, (((int) this.downY2) - (measuredHeight / 2)) + 20, 0, 0);
                    this.rlFocus.setLayoutParams(layout);
                }
                this.rl_focus_relative.setVisibility(8);
                this.rlFocus.setVisibility(0);
                recoverBright();
                if (this.handler != null) {
                    this.handler.removeMessages(12);
                    this.handler.sendEmptyMessageDelayed(12, 900L);
                }
                if (this.set != null) {
                    this.set.cancel();
                }
                if (this.alpha != null) {
                    this.alpha.cancel();
                }
                ObjectAnimator scaleX = ObjectAnimator.ofFloat(this.btnManualFocus, "scaleX", 1.0f, 1.1f, 1.2f, 1.1f, 1.0f);
                ObjectAnimator scaleY = ObjectAnimator.ofFloat(this.btnManualFocus, "scaleY", 1.0f, 1.1f, 1.2f, 1.1f, 1.0f);
                this.alpha = ObjectAnimator.ofFloat(this.btnManualFocus, "alpha", 1.0f, 0.4f, 1.0f);
                this.alpha.setDuration(400L);
                this.alpha.setInterpolator(new LinearInterpolator());
                this.set = new AnimatorSet();
                this.set.setDuration(500L);
                this.set.setInterpolator(new LinearInterpolator());
                this.set.playTogether(scaleX, scaleY);
                this.set.start();
                this.set.addListener(new C079539());
                if (this.handler != null) {
                    while (this.handler.hasMessages(16)) {
                        this.handler.removeMessages(16);
                    }
                    this.handler.removeMessages(16);
                    this.handler.sendEmptyMessageDelayed(16, 8000L);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$37 */
    class C079337 implements Camera.AutoFocusCallback {
        C079337() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean b, Camera camera) {
            FVContentFragment.this.cameraManager.lockAutoExposure(false);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$38 */
    class C079438 implements Camera2Manager.AutoFocusListener {
        C079438() {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusLocked() {
            Log.v("TEST", "autoFocus locked");
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusUnlocked() {
            Log.v("TEST", "autoFocus unlocked");
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$39 */
    class C079539 extends AnimatorListenerAdapter {
        C079539() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVContentFragment.this.alpha.start();
        }
    }

    private void getCenterOnLongClickLister() {
        setSeekbarBrightnessBackground(false);
        this.onLongClickTouch = true;
        this.rlFocus.setVisibility(8);
        if (this.handler != null) {
            while (this.handler.hasMessages(16)) {
                this.handler.removeMessages(16);
            }
            this.handler.removeMessages(16);
        }
        if (!CameraUtils.isFullShotIng() && !this.camera_hand_model) {
            recoverBright();
            setSeekbarBrightnessBackground(false);
            RelativeLayout.LayoutParams layout = new RelativeLayout.LayoutParams(this.rlFocus.getLayoutParams());
            int measuredWidth = this.rlFocus.getMeasuredWidth();
            int measuredHeight = this.rlFocus.getMeasuredHeight();
            layout.setMargins((Util.getDisplaySize(getActivity()).x / 2) - (measuredWidth / 2), (Util.getDisplaySize(getActivity()).y / 2) - (measuredHeight / 2), 0, 0);
            this.rlFocus.setLayoutParams(layout);
            this.rlFocus.setVisibility(0);
            Rect rect1 = calculateTapAreaCenter(this.widthPingMu / 2, this.heightPingMu / 2, 1.0f);
            if (this.cameraManager.getCameraManagerType() == 1) {
                this.cameraManager.autoFocus(rect1, new C079740());
            } else {
                if (this.cameraManager.isMaunalFocus()) {
                    this.cameraManager.enableMFMode(false);
                }
                this.cameraManager.enableManualMode(false);
                this.cameraManager.autoFocus(this.widthPingMu / 2, this.heightPingMu / 2, true, new C079841());
            }
            this.rl_focus_relative.setVisibility(8);
            this.rlFocus.setVisibility(0);
            if (this.handler != null) {
                this.handler.removeMessages(12);
                this.handler.sendEmptyMessageDelayed(12, 900L);
            }
            if (this.set != null) {
                this.set.cancel();
            }
            if (this.alpha != null) {
                this.alpha.cancel();
            }
            ObjectAnimator scaleX = ObjectAnimator.ofFloat(this.btnManualFocus, "scaleX", 1.0f, 1.1f, 1.2f, 1.1f, 1.0f);
            ObjectAnimator scaleY = ObjectAnimator.ofFloat(this.btnManualFocus, "scaleY", 1.0f, 1.1f, 1.2f, 1.1f, 1.0f);
            this.alpha = ObjectAnimator.ofFloat(this.btnManualFocus, "alpha", 1.0f, 0.4f, 1.0f);
            this.alpha.setDuration(400L);
            this.alpha.setInterpolator(new LinearInterpolator());
            this.set = new AnimatorSet();
            this.set.setDuration(500L);
            this.set.setInterpolator(new LinearInterpolator());
            this.set.playTogether(scaleX, scaleY);
            this.set.start();
            this.set.addListener(new C079942());
            if (this.handler != null) {
                while (this.handler.hasMessages(16)) {
                    this.handler.removeMessages(16);
                }
                this.handler.removeMessages(16);
            }
            EventBusUtil.sendEvent(new Event(152));
            if (this.handler != null) {
                while (this.handler.hasMessages(14)) {
                    this.handler.removeMessages(14);
                }
                this.handler.sendEmptyMessageDelayed(14, 4000L);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$40 */
    class C079740 implements Camera.AutoFocusCallback {
        C079740() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean b, Camera camera) {
            FVContentFragment.this.cameraManager.lockAutoExposure(false);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$41 */
    class C079841 implements Camera2Manager.AutoFocusListener {
        C079841() {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusLocked() {
            Log.v("TEST", "autoFocus locked");
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusUnlocked() {
            Log.v("TEST", "autoFocus unlocked");
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$42 */
    class C079942 extends AnimatorListenerAdapter {
        C079942() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVContentFragment.this.alpha.start();
            if (FVContentFragment.this.handler != null) {
                while (FVContentFragment.this.handler.hasMessages(16)) {
                    FVContentFragment.this.handler.removeMessages(16);
                }
                FVContentFragment.this.handler.removeMessages(16);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void contentLockAutoExposure() {
        if (this.cameraManager.isAutoExposureLock()) {
            this.cameraManager.lockAutoExposure(false);
            while (this.handler.hasMessages(9)) {
                this.handler.removeMessages(9);
            }
            this.handler.sendEmptyMessageDelayed(9, 1000L);
            return;
        }
        this.cameraManager.lockAutoExposure(true);
    }

    private void getGestureOnLongClickLister(MotionEvent MotionEventLong) {
        setSeekbarBrightnessBackground(false);
        this.onLongClickTouch = true;
        this.rlFocus.setVisibility(8);
        if (this.handler != null) {
            while (this.handler.hasMessages(16)) {
                this.handler.removeMessages(16);
            }
            this.handler.removeMessages(16);
        }
        Log.e("-----------", "------ 长按事件产生 长按事件产生 长按事件产生  -----");
        if (!CameraUtils.isFullShotIng() && !this.camera_hand_model && this.ll_mark_point.getVisibility() == 8 && this.ll_mark_point_vertical.getVisibility() == 8) {
            Point deviceSize = Util.getDeviceSize(getActivity());
            if (this.llSeekbar.getVisibility() == 0) {
                int edgeHeight = deviceSize.y - Util.dip2px(getActivity(), 70.0f);
                if (this.downY2 > edgeHeight) {
                    return;
                }
            }
            this.downX2 = MotionEventLong.getX();
            this.downY2 = MotionEventLong.getY();
            Rect rect = calculateTapArea(this.downX2, this.downY2, 1.0f);
            if (this.cameraManager.getCameraManagerType() == 1) {
                this.cameraManager.autoFocus(rect, new C080043());
            } else {
                if (this.cameraManager.isMaunalFocus()) {
                    this.cameraManager.enableMFMode(false);
                }
                this.cameraManager.enableManualMode(false);
                this.cameraManager.autoFocus(this.downX2, this.downY2, true, new C080144());
            }
            int x = deviceSize.x;
            int top = Util.dip2px(getActivity(), 60.0f);
            int bottom = x - Util.dip2px(getActivity(), 110.0f);
            if (this.downX2 > top && this.downX2 < bottom) {
                this.curBright = getCurBright(this.seekbarBrightness.getProgress());
                int measuredWidth = this.rlFocus.getMeasuredWidth();
                int measuredHeight = this.rlFocus.getMeasuredHeight();
                RelativeLayout.LayoutParams layout = new RelativeLayout.LayoutParams(this.rlFocus.getLayoutParams());
                if (this.downY2 < measuredHeight / 2) {
                    this.focusStatus = 1;
                    if (this.angle == 90) {
                        this.rlBright2.setVisibility(0);
                        this.rlBright.setVisibility(8);
                    } else {
                        this.rlBright2.setVisibility(8);
                        this.rlBright.setVisibility(0);
                    }
                    layout.setMargins((((int) this.downX2) - (measuredWidth / 2)) + 20, 0, 0, 0);
                    this.rlFocus.setLayoutParams(layout);
                } else if (Util.getDeviceSize(getActivity()).y - this.downY2 < measuredHeight / 2) {
                    this.focusStatus = 2;
                    if (this.angle == 270) {
                        this.rlBright2.setVisibility(0);
                        this.rlBright.setVisibility(8);
                    } else {
                        this.rlBright2.setVisibility(8);
                        this.rlBright.setVisibility(0);
                    }
                    layout.setMargins((((int) this.downX2) - (measuredWidth / 2)) + 20, (int) ((this.downY2 - (measuredWidth / 2)) - 60.0f), 0, 0);
                    this.rlFocus.setLayoutParams(layout);
                } else {
                    this.focusStatus = 0;
                    this.rlBright2.setVisibility(8);
                    this.rlBright.setVisibility(0);
                    layout.setMargins((((int) this.downX2) - (measuredWidth / 2)) + 20, (((int) this.downY2) - (measuredHeight / 2)) + 20, 0, 0);
                    this.rlFocus.setLayoutParams(layout);
                }
                this.rl_focus_relative.setVisibility(8);
                this.rlFocus.setVisibility(0);
                recoverBright();
                if (this.handler != null) {
                    this.handler.removeMessages(12);
                    this.handler.sendEmptyMessageDelayed(12, 900L);
                }
                if (this.set != null) {
                    this.set.cancel();
                }
                if (this.alpha != null) {
                    this.alpha.cancel();
                }
                ObjectAnimator scaleX = ObjectAnimator.ofFloat(this.btnManualFocus, "scaleX", 1.0f, 1.1f, 1.2f, 1.1f, 1.0f);
                ObjectAnimator scaleY = ObjectAnimator.ofFloat(this.btnManualFocus, "scaleY", 1.0f, 1.1f, 1.2f, 1.1f, 1.0f);
                this.alpha = ObjectAnimator.ofFloat(this.btnManualFocus, "alpha", 1.0f, 0.4f, 1.0f);
                this.alpha.setDuration(400L);
                this.alpha.setInterpolator(new LinearInterpolator());
                this.set = new AnimatorSet();
                this.set.setDuration(500L);
                this.set.setInterpolator(new LinearInterpolator());
                this.set.playTogether(scaleX, scaleY);
                this.set.start();
                this.set.addListener(new C080245());
                if (this.handler != null) {
                    while (this.handler.hasMessages(16)) {
                        this.handler.removeMessages(16);
                    }
                    this.handler.removeMessages(16);
                }
                EventBusUtil.sendEvent(new Event(152));
                if (this.handler != null) {
                    while (this.handler.hasMessages(14)) {
                        this.handler.removeMessages(14);
                    }
                    this.handler.sendEmptyMessageDelayed(14, 4000L);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$43 */
    class C080043 implements Camera.AutoFocusCallback {
        C080043() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean b, Camera camera) {
            FVContentFragment.this.contentLockAutoExposure();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$44 */
    class C080144 implements Camera2Manager.AutoFocusListener {
        C080144() {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusLocked() {
            Log.v("TEST", "autoFocus locked");
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusUnlocked() {
            Log.v("TEST", "autoFocus unlocked");
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$45 */
    class C080245 extends AnimatorListenerAdapter {
        C080245() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVContentFragment.this.alpha.start();
            if (FVContentFragment.this.handler != null) {
                while (FVContentFragment.this.handler.hasMessages(16)) {
                    FVContentFragment.this.handler.removeMessages(16);
                }
                FVContentFragment.this.handler.removeMessages(16);
            }
        }
    }

    private void setZoomEventGesture(MotionEvent event) {
        float endDistance = getDistance(event);
        if (endDistance > 5.0f) {
            if (endDistance > this.startDistance) {
                this.curFocusLength += 20;
                if (this.curFocusLength > 1000) {
                    this.curFocusLength = 1000;
                }
                this.seekbarFocalLength.setProgress(this.curFocusLength);
                changeZoom(this.curFocusLength);
                CameraUtils.setCamLengthProgress(this.curFocusLength);
            } else {
                this.curFocusLength -= 20;
                if (this.curFocusLength < 0) {
                    this.curFocusLength = 0;
                }
                this.seekbarFocalLength.setProgress(this.curFocusLength);
                changeZoom(this.curFocusLength);
                CameraUtils.setCamLengthProgress(this.curFocusLength);
            }
            this.startDistance = endDistance;
        }
    }

    private void setSeekbarBrightnessBackground(Boolean boo) {
        if (boo.booleanValue()) {
            this.btnManualFocus.setBackground(getResources().getDrawable(2130903266));
            this.seekbar_brightness_view.setBackgroundColor(getResources().getColor(2131624046));
            this.seekbar_brightness2_view.setBackgroundColor(getResources().getColor(2131624046));
        } else {
            this.btnManualFocus.setBackground(getResources().getDrawable(2130903267));
            this.seekbar_brightness_view.setBackgroundColor(getResources().getColor(2131624047));
            this.seekbar_brightness2_view.setBackgroundColor(getResources().getColor(2131624047));
        }
    }

    private float getDistance(MotionEvent event) {
        float dx = event.getX(1) - event.getX(0);
        float dy = event.getY(1) - event.getY(0);
        return (float) Math.sqrt((dx * dx) + (dy * dy));
    }

    private int smoothValue(int origin) {
        ViseLog.m1222e("Manual smoothValue: " + ((origin / 2) * 10));
        return (origin / 2) * 10;
    }

    private int refineValue(int origin) {
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (origin > 1) {
                int refine = origin / 2;
                return refine;
            }
            if (origin >= -1) {
                return origin;
            }
            int refine2 = origin / 2;
            return refine2;
        }
        if (origin > 1) {
            int refine3 = origin - 1;
            return refine3;
        }
        if (origin >= -1) {
            return origin;
        }
        int refine4 = origin + 1;
        return refine4;
    }

    private int refineValue10(int origin) {
        int refine = origin;
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (origin > 1 || origin < -1) {
                refine = origin / 2;
            }
        } else if (origin > 1) {
            refine = origin - 1;
        } else if (origin < -1) {
            refine = origin + 1;
        }
        return refine * 10;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        Size picsize;
        String str;
        String str2;
        switch (fvModeSelectEvent.getMode()) {
            case 10010:
                resetWhiteBalance();
                break;
            case 10015:
                this.iconGriding.setVisibility(8);
                break;
            case 10016:
                this.iconGriding.setVisibility(0);
                this.iconGriding.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                this.iconGriding.setImageResource(2130903235);
                break;
            case 10017:
                this.iconGriding.setVisibility(0);
                this.iconGriding.setScaleType(ImageView.ScaleType.CENTER_CROP);
                this.iconGriding.setImageResource(2130903241);
                this.iconGriding.setAlpha(0.5f);
                break;
            case 10018:
                this.iconGriding.setVisibility(0);
                this.iconGriding.setScaleType(ImageView.ScaleType.CENTER_CROP);
                this.iconGriding.setImageResource(2130903242);
                this.iconGriding.setAlpha(0.5f);
                break;
            case 10040:
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    toastAboutMarkPointCancelTV();
                }
                CameraUtils.setFullShotIng(true);
                CameraUtils.setFullCameraErrorCode("");
                Log.e("------------", "-------- 全景拍照  55555 ----");
                int flashMode = ((Integer) SPUtils.get(getActivity(), "flash_mode", 10003)).intValue();
                if (flashMode == 10003) {
                    this.cameraManager.setFlashMode(0);
                }
                if (this.rlFocus != null) {
                    Util.sendIntEventMessge(107201);
                }
                CameraUtils.setBosIsResume(false);
                this.llFullShot.setVisibility(0);
                int fullShotMode = ((Integer) SPUtils.get(getActivity(), "full_shot", 10025)).intValue();
                if (fullShotMode == 10025) {
                    this.iconFullShot.setImageResource(2130903101);
                } else if (fullShotMode == 10026) {
                    this.iconFullShot.setImageResource(2130903104);
                } else if (fullShotMode == 10027) {
                    this.iconFullShot.setImageResource(2130903107);
                } else if (fullShotMode == 10028) {
                    this.iconFullShot.setImageResource(2130903111);
                }
                setCameraHandModelUIVisibleOrGone(true);
                if (this.ll_setting_x_mf != null && this.ll_setting_x_mf.getVisibility() == 0) {
                    this.ll_setting_x_mf.setVisibility(8);
                }
                if (this.llSeekbar != null && this.llSeekbar.getVisibility() == 0) {
                    this.llSeekbar.setVisibility(8);
                    break;
                }
                break;
            case 10041:
                setAutoFocusModeNewCameraOpen();
                this.llFullShot.setVisibility(8);
                this.rlPhotoSynthesis.setVisibility(0);
                this.pbSynthesis.setProgress(10);
                FVProgressCountTimer progressCountTimer = new FVProgressCountTimer(8400L, 1000L, this.pbSynthesis);
                progressCountTimer.start();
                break;
            case 10042:
                setAutoFocusModeNewCameraOpen();
                this.llFullShot.setVisibility(8);
                Util.sendIntEventMessge(10050);
                String mode = (String) fvModeSelectEvent.getMessage();
                if (!Util.isEmpty(mode) && "1".equals(mode)) {
                    fullShotFailedDialog(2131296528);
                }
                CameraUtils.setFullShotIng(false);
                Log.e("------------", "-------- 全景拍照  99999 ----");
                CameraUtils.setBosIsResume(true);
                setCameraHandModelUIVisibleOrGone(false);
                break;
            case 10043:
                Util.sendIntEventMessge(10050);
                this.pbSynthesis.setProgress(100);
                this.rlPhotoSynthesis.setVisibility(8);
                CameraUtils.setFullShotIng(false);
                Log.e("------------", "-------- 全景拍照  444444 ----");
                CameraUtils.setBosIsResume(true);
                int flashMode2 = ((Integer) SPUtils.get(getActivity(), "flash_mode", 10003)).intValue();
                if (flashMode2 == 10003) {
                    this.cameraManager.setFlashMode(3);
                }
                setAutoFocusModeNewCameraOpen();
                this.cameraManager.lockAutoExposure(false);
                setCameraHandModelUIVisibleOrGone(false);
                break;
            case 10044:
                Util.sendIntEventMessge(10050);
                this.rlPhotoSynthesis.setVisibility(8);
                fullShotFailedDialog(2131296527);
                CameraUtils.setFullShotIng(false);
                Log.e("------------", "-------- 全景拍照  333333 ----");
                CameraUtils.setBosIsResume(true);
                int flashMode3 = ((Integer) SPUtils.get(getActivity(), "flash_mode", 10003)).intValue();
                if (flashMode3 == 10003) {
                    this.cameraManager.setFlashMode(3);
                }
                setAutoFocusModeNewCameraOpen();
                this.cameraManager.lockAutoExposure(false);
                setCameraHandModelUIVisibleOrGone(false);
                break;
            case 10200:
                this.handler.sendEmptyMessageDelayed(13, 500L);
                int lensMode2 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (lensMode2 == 10101) {
                    if (CameraUtils.getMaxSupOrReComPictureFrontSize() == 0) {
                        picsize = this.cameraManager.getRecommendPictureSize();
                    } else {
                        picsize = this.cameraManager.getMaxSupportedPictureSize();
                    }
                } else if (CameraUtils.getMaxSupOrReComPictureSize() == 0) {
                    picsize = this.cameraManager.getRecommendPictureSize();
                } else {
                    picsize = this.cameraManager.getMaxSupportedPictureSize();
                }
                this.cameraManager.setPictureResolution(picsize);
                break;
            case 10201:
                this.cameraManager.setPreviewResolutionEx(new Size(1280, 720));
                CameraUtils.setCameraPreviewWidth(720);
                break;
            case 10202:
                this.cameraManager.setPreviewResolutionEx(new Size(720, 480));
                CameraUtils.setCameraPreviewWidth(480);
                break;
            case 10399:
                showTimeDelay();
                break;
            case 10501:
                if (this.isShadowShowing) {
                    if (this.handler != null) {
                        this.handler.removeMessages(300);
                        this.handler.sendEmptyMessageDelayed(300, 200L);
                    }
                } else if (this.handler != null) {
                    this.handler.removeMessages(300);
                    this.handler.sendEmptyMessageDelayed(300, 100L);
                }
                break;
            case 106400:
                this.fragment_content_two_ll.setVisibility(0);
                if (this.customSurfaceView != null) {
                    this.fragment_content_two_ll.removeView(this.customSurfaceView);
                }
                this.customSurfaceView = new CustomSurfaceView(getContext());
                this.fragment_content_two_ll.addView(this.customSurfaceView);
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setCameraTrackingStart(1);
                break;
            case 106401:
                this.customSurfaceView.setUpStartDrawTwo();
                if (this.customSurfaceView != null) {
                    this.fragment_content_two_ll.removeView(this.customSurfaceView);
                }
                this.fragment_content_two_ll.setVisibility(8);
                this.cameraManager.stopTrack();
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setCameraTrackingStart(0);
                break;
            case 106402:
                this.fragment_content_two_ll.setVisibility(0);
                Rect rect = fvModeSelectEvent.getRect();
                getZuoBiaoXYContent(rect);
                break;
            case 106406:
                CameraUtils.setFullShotIng(false);
                Log.e("------------", "-------- 全景拍照  111111 ----");
                if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE != 3) {
                    String str3 = getString(2131296523) + CameraUtils.getFullCameraErrorCode();
                }
                cancelFullShot();
                int flashMode4 = ((Integer) SPUtils.get(getActivity(), "flash_mode", 10003)).intValue();
                if (flashMode4 == 10003) {
                    this.cameraManager.setFlashMode(3);
                }
                setAutoFocusModeNewCameraOpen();
                this.cameraManager.lockAutoExposure(false);
                break;
            case 106501:
                String value = (String) fvModeSelectEvent.getMessage();
                if (!Util.isEmpty(value)) {
                    dealPtzZoom(Integer.valueOf(value).intValue());
                }
                if (CameraUtils.getCurrentPageIndex() == 2 && BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0 && this.ll_setting_x_mf.getVisibility() == 0 && this.ll_mark_point.getVisibility() == 8 && this.ll_mark_point_vertical.getVisibility() == 8) {
                    this.ll_setting_x_mf.setVisibility(8);
                    break;
                }
                break;
            case 106502:
                if (this.llSeekbar != null) {
                    this.isZoomMode = false;
                    this.llSeekbar.setVisibility(8);
                }
                break;
            case 106503:
                Log.e("----------", "------- 结束 结束 结束 结束 -------");
                if (this.myHandler != null) {
                    this.myHandler.removeCallbacksAndMessages(null);
                }
                if (this.myMixHandler != null) {
                    this.myMixHandler.removeCallbacksAndMessages(null);
                }
                break;
            case 106510:
                this.onLongClickTouch = false;
                String value2 = (String) fvModeSelectEvent.getMessage();
                if (!Util.isEmpty(value2)) {
                    dealPtzBright(Integer.valueOf(value2).intValue());
                    setSeekbarBrightnessBackground(true);
                }
                break;
            case 106511:
                if (this.rlFocus != null && !this.onLongClickTouch) {
                    this.rlFocus.setVisibility(8);
                    this.cameraManager.lockAutoExposure(false);
                    CameraUtils.setCamExposureLengthProgress(50);
                    break;
                }
                break;
            case 106512:
                Log.e("----------", "---------  结束 结束 结束曝光 结束曝光  --------");
                if (this.expoHandler != null) {
                    this.expoHandler.removeCallbacksAndMessages(null);
                }
                if (this.expoMixHandler != null) {
                    this.expoMixHandler.removeCallbacksAndMessages(null);
                }
                break;
            case 106513:
                if (this.rlFocus != null) {
                    this.rlFocus.setVisibility(8);
                    CameraUtils.setCamExposureLengthProgress(50);
                }
                break;
            case 106514:
                this.onLongClickTouch = false;
                String value3 = (String) fvModeSelectEvent.getMessage();
                if (!Util.isEmpty(value3)) {
                    if (this.rlFocus != null && this.rlFocus.getVisibility() == 0) {
                        this.rlFocus.setVisibility(8);
                    }
                    if (this.handler != null) {
                        while (this.handler.hasMessages(16)) {
                            this.handler.removeMessages(16);
                        }
                    }
                    if (CameraUtils.getCameraHandModel() && this.content_layout_scale.getVisibility() == 0) {
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            double mf = Double.valueOf(value3).doubleValue() / 10.0d;
                            if (mf < 0.0d) {
                                mf = 0.0d;
                            }
                            String value4 = String.valueOf(mf);
                            String value5 = CameraUtils.strSubTwoLength(value4);
                            if (CameraUtils.getHandModelVisibleStateValue() != 5.0f && CameraUtils.getHandModelVisibleStateValue() != 6.0f && BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION != 0 && BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                                if (mf > CameraUtils.getScaleScrollViewMFMaxNums()) {
                                    mf = CameraUtils.getScaleScrollViewMFMaxNums();
                                }
                                double mfN = mf - 1.0d;
                                if (mfN < 0.0d) {
                                    mfN = 0.0d;
                                }
                                this.horizontal_scale_mf_textview.setText(CameraUtils.strSubTwoLength(String.valueOf(mfN)) + "");
                            }
                            int ftProgress = (int) (Double.valueOf(value5).doubleValue() * 10.0d);
                            Util.getDrawScaleMFMax();
                            if (this.ftProgressOld != ftProgress) {
                                if (ftProgress < 10) {
                                    if (ftProgress < 5) {
                                        Util.sendIntEventMessge(107303, String.valueOf(0));
                                    } else {
                                        if (!this.cameraManager.isMaunalFocus()) {
                                            this.cameraManager.enableMFMode(true);
                                        }
                                        Util.sendIntEventMessge(107303, String.valueOf(10));
                                    }
                                } else {
                                    if (!this.cameraManager.isMaunalFocus()) {
                                        this.cameraManager.enableMFMode(true);
                                    }
                                    Util.sendIntEventMessge(107303, String.valueOf(ftProgress));
                                }
                                this.curScrollScaleMf = ftProgress;
                            }
                            this.ftProgressOld = ftProgress;
                        }
                    } else {
                        double mf2 = (Double.valueOf(value3).doubleValue() / 10.0d) - 1.0d;
                        if (mf2 < 0.0d) {
                            mf2 = 0.0d;
                        }
                        String value6 = String.valueOf(mf2);
                        String value7 = CameraUtils.strSubTwoLength(value6);
                        if (this.llSeekbar != null && this.llSeekbar.getVisibility() == 0) {
                            this.llSeekbar.setVisibility(8);
                        }
                        if (this.ll_setting_x_mf.getVisibility() == 8) {
                            this.ll_setting_x_mf.setVisibility(0);
                            if (CameraUtils.getCurrentPageIndex() == 2 && this.llFullShot.getVisibility() == 0) {
                                this.ll_setting_x_mf.setVisibility(8);
                            }
                        }
                        float setMFValue = Float.valueOf(value7).floatValue();
                        int mark_point_spacing = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                        if (mark_point_spacing == 107021 && CameraUtils.getMarkPointUIIsVisible() && BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21 && CameraUtils.getCurrentPageIndex() == 2) {
                            float markPointMfA = CameraUtils.getLlMarkPointMfA();
                            float markPointMfB = CameraUtils.getLlMarkPointMfB();
                            if (markPointMfA < markPointMfB) {
                                if (setMFValue < markPointMfA) {
                                    setMFValue = markPointMfA;
                                } else if (setMFValue > markPointMfB) {
                                    setMFValue = markPointMfB;
                                }
                            } else if (markPointMfA > markPointMfB) {
                                if (setMFValue < markPointMfB) {
                                    setMFValue = markPointMfB;
                                } else if (setMFValue > markPointMfA) {
                                    setMFValue = markPointMfA;
                                }
                            }
                            String mfV = String.valueOf(setMFValue);
                            this.ll_setting_x_mf_value.setText(CameraUtils.strSubTwoLength(mfV + "000"));
                        } else {
                            this.ll_setting_x_mf_value.setText(value7);
                        }
                        if (this.setMFValueOld != setMFValue) {
                            if (!this.cameraManager.isMaunalFocus()) {
                                this.cameraManager.enableMFMode(true);
                            }
                            this.cameraManager.setFocusDistance(Float.valueOf(value7).floatValue());
                        }
                        this.setMFValueOld = setMFValue;
                        while (this.handler.hasMessages(57)) {
                            this.handler.removeMessages(57);
                        }
                        this.handler.sendEmptyMessageDelayed(57, 5000L);
                    }
                }
                break;
            case 106600:
                this.onLongClickTouch = false;
                if (this.handler != null) {
                    while (this.handler.hasMessages(16)) {
                        this.handler.removeMessages(16);
                    }
                }
                if (!this.camera_hand_model) {
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        if (this.ll_mark_point.getVisibility() == 8 && this.ll_mark_point_vertical.getVisibility() == 8) {
                            boolean interceptor = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                            if (!interceptor && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1 && !CameraUtils.getMarkPointUIIsVisible() && CameraUtils.getFrameLayerNumber() == 0) {
                                focusOnTheCenter();
                                if (this.handler != null) {
                                    this.handler.sendEmptyMessageDelayed(16, 8000L);
                                }
                                break;
                            }
                        }
                    } else {
                        focusOnTheCenter();
                        if (this.handler != null) {
                            this.handler.sendEmptyMessageDelayed(16, 8000L);
                        }
                        break;
                    }
                }
                break;
            case 107201:
                if (this.rlFocus != null) {
                    this.rlFocus.setVisibility(8);
                    this.cameraManager.lockAutoExposure(false);
                    recoverBright();
                    if (this.onLongClickTouch) {
                        Log.e("------------", "------ 小太阳消失 一把锁 -----");
                        setAutoFocusModeNewCameraOpen();
                    }
                }
                this.onLongClickTouch = false;
                break;
            case 107211:
                if (this.content_layout_scale.getVisibility() == 8 && !CameraUtils.getCameraHandModel()) {
                    if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getMarkPointUIIsVisible()) {
                        EventBusUtil.sendEvent(new Event(145));
                    }
                    int cameraParameterDisplay = ((Integer) SPUtils.get(this.mContext, "label_camera_parameter_display", 107738)).intValue();
                    if (cameraParameterDisplay == 107738) {
                        Util.sendIntEventMessge(107740);
                    }
                    int cameraLevel3 = FVCameraManager.GetCameraLevel(this.mContext);
                    if (this.cameraManager.getCameraManagerType() == 2) {
                        if (cameraLevel3 == 2) {
                            EventBusUtil.sendEvent(new Event(151));
                        } else {
                            if (this.llSeekbar.getVisibility() == 0) {
                                this.llSeekbar.setVisibility(8);
                            }
                            List<String> listSca = new ArrayList<>(Arrays.asList("29", "40", "50", "64", "80", "100", "125", "160", "200", "250", "320", "400", "500", "640", "800", "1000", "1250", "1600", "1856", "2000", "2200", "2300"));
                            CameraUtils.setScaleIsoList(listSca);
                            Range<Integer> rangeISO = this.cameraManager.getIsoRange();
                            CameraUtils.setScaleIsoRange(rangeISO);
                            List<String> listISO = CameraUtils.setScaleIsoListToPhone(((Integer) this.cameraManager.getIsoRange().getLower()).intValue());
                            CameraUtils.setScaleIsoList(listISO);
                            int left = (this.widthPingMu - Util.dip2px(this.mContext, 345.0f)) / 2;
                            int top = (this.heightPingMu - Util.dip2px(this.mContext, 345.0f)) - Util.dip2px(this.mContext, 22.0f);
                            RelativeLayout.LayoutParams lpsScale = (RelativeLayout.LayoutParams) this.content_layout_scale.getLayoutParams();
                            lpsScale.setMargins(left, top, 0, 0);
                            String systemModel = Util.getSystemModel();
                            if ("SM-N9500".equals(systemModel)) {
                                lpsScale.setMargins(left + 140, top, 0, 0);
                            }
                            this.content_layout_scale.setLayoutParams(lpsScale);
                            SPUtils.put(this.mContext, "label_camera_hand_model", 107211);
                            this.camera_hand_model = true;
                            CameraUtils.setCameraHandModel(true);
                            CameraUtils.setScaleScrollViewMFMaxNums(this.cameraManager.getMinFocusDistance() + 1.0f);
                            int cameraLevel = FVCameraManager.GetCameraLevel(getActivity());
                            if (cameraLevel == 0 || "H8296".equals(systemModel)) {
                                CameraUtils.setScaleScrollViewWBMaxNums(0.4d);
                            }
                            Util.sendIntEventMessge(106513);
                            if (this.cameraManager.getCameraManagerType() == 1) {
                                this.cameraManager.getMaxZoom();
                            } else {
                                double maxZoom = ((double) this.cameraManager.getMaxZoom()) - 1.0d;
                                CameraUtils.setScaleScrollViewWTMaxNums(maxZoom);
                            }
                            int[] rangerArray = this.cameraManager.getExposureCompensationRanger();
                            int rangerArrayOne = Math.abs(rangerArray[1]);
                            CameraUtils.setScaleScrollViewEVMaxNums(rangerArrayOne);
                            Range<Long> range = this.cameraManager.getExposureTimeRange();
                            CameraUtils.setScaleShutterRange(range);
                            long ranMax = ((Long) range.getUpper()).longValue();
                            if (ranMax < 500000000) {
                                CameraUtils.setScaleScrollShutterAuto("1/" + ((ranMax * 2) / this.cameraManager.getExposureTime()));
                            } else {
                                CameraUtils.setScaleScrollShutterAuto("1/" + (1000000000 / this.cameraManager.getExposureTime()));
                            }
                            CameraUtils.setCameraHandModelSmallImage(true);
                            if (this.viewScale != null) {
                                this.content_layout_scale.removeView(this.viewScale);
                            }
                            if (this.handler != null) {
                                this.handler.sendEmptyMessage(400);
                            }
                            this.content_layout_scale.setVisibility(0);
                            this.viewScale = LayoutInflater.from(this.mContext).inflate(2130968704, (ViewGroup) null);
                            this.content_layout_scale.addView(this.viewScale);
                            this.frag_content_scale_linear = (LinearLayout) this.viewScale.findViewById(2131755679);
                            this.frag_content_scale_linear.setVisibility(0);
                            this.frag_content_scale_linear_place_top = (LinearLayout) this.viewScale.findViewById(2131755680);
                            this.frag_content_scale_linear_place_buttom = (LinearLayout) this.viewScale.findViewById(2131755709);
                            this.iv_hand_model_scroll_draw_pointer = (ImageView) this.viewScale.findViewById(2131755690);
                            initViewScale();
                            Util.sendIntEventMessge(107215);
                            setContentHandModelVisiStateValue();
                        }
                    } else {
                        EventBusUtil.sendEvent(new Event(150));
                    }
                    break;
                }
                break;
            case 107212:
                if (this.content_layout_scale.getVisibility() == 0 || CameraUtils.getCameraHandModel()) {
                    SPUtils.put(this.mContext, "label_camera_hand_model", 107212);
                    this.camera_hand_model = false;
                    CameraUtils.setCameraHandModel(false);
                    Util.sendIntEventMessge(107216);
                    this.content_layout_scale.setVisibility(8);
                    this.scaleScrollViewShutter.setVisibility(8);
                    this.scaleScrollViewIsoTwo.setVisibility(8);
                    this.horizontalScaleWbTwo.setVisibility(8);
                    this.scaleScrollViewMf.setVisibility(8);
                    this.scaleScrollViewWT.setVisibility(8);
                    this.scaleScrollViewEV.setVisibility(0);
                    CameraUtils.setCameraHandModelSmallImage(false);
                    this.frag_content_scale_linear = (LinearLayout) this.viewScale.findViewById(2131755679);
                    this.frag_content_scale_linear.setVisibility(8);
                    this.content_layout_scale.removeView(this.viewScale);
                    this.cameraManager.enableMEMode(false);
                    this.cameraManager.enableMWBMode(false);
                    this.cameraManager.enableMFMode(false);
                    this.cameraManager.enableManualMode(false);
                    this.cameraManager.setCameraStateListner(null);
                    if (this.cameraManager.getCameraManagerType() == 1) {
                        this.cameraManager.setZoom(0.0f);
                    } else {
                        this.cameraManager.setZoom(1.0f);
                    }
                    this.handler.sendEmptyMessageDelayed(19, 1000L);
                    setContentHandModelVisiStateValue();
                    if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getFrameLayerNumber() == 2) {
                        int wbMode = ((Integer) SPUtils.get(this.mContext, "wb_mode", 10019)).intValue();
                        if (wbMode != 10019) {
                            new Handler().postDelayed(new RunnableC081254(), 10L);
                        }
                        break;
                    }
                }
                break;
            case 107213:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (this.scaleScrollViewEV.getVisibility() == 0) {
                    sendToHandlerScale(52, "");
                } else if (this.scaleScrollViewShutter.getVisibility() == 0) {
                    sendToHandlerScale(53, "");
                } else if (this.scaleScrollViewIsoTwo.getVisibility() == 0) {
                    sendToHandlerScale(54, "");
                } else if (this.horizontalScaleWbTwo.getVisibility() == 0) {
                    sendToHandlerScale(55, "");
                } else if (this.scaleScrollViewMf.getVisibility() == 0) {
                    sendToHandlerScale(56, "");
                } else if (this.scaleScrollViewWT.getVisibility() == 0) {
                    sendToHandlerScale(51, "");
                }
                break;
            case 107214:
                int delta = Integer.decode((String) fvModeSelectEvent.getMessage()).intValue();
                ViseLog.m1222e("Manual delta: " + delta);
                if (this.scaleScrollViewEV.getVisibility() == 0) {
                    this.curScrollScaleEV += smoothValue(delta);
                    int maxEV = Util.getDrawScaleEVMax();
                    if (this.curScrollScaleEV > maxEV) {
                        this.curScrollScaleEV = maxEV;
                    }
                    if (this.curScrollScaleEV < 0) {
                        this.curScrollScaleEV = 0;
                    }
                    this.scaleScrollViewEV.setCurScale(this.curScrollScaleEV);
                } else if (this.scaleScrollViewShutter.getVisibility() == 0) {
                    this.curScrollScaleShutter += smoothValue(delta);
                    if (this.curScrollScaleShutter > 620) {
                        this.curScrollScaleShutter = 620;
                    }
                    if (this.curScrollScaleShutter < 0) {
                        this.curScrollScaleShutter = 0;
                    }
                    this.scaleScrollViewShutter.setCurScale(this.curScrollScaleShutter);
                } else if (this.scaleScrollViewIsoTwo.getVisibility() == 0) {
                    ViseLog.m1222e("curScrollScaleISO: " + this.curScrollScaleISO);
                    this.curScrollScaleISO += smoothValue(delta);
                    ViseLog.m1222e("targetScrollScaleISO: " + this.curScrollScaleISO);
                    if (this.curScrollScaleISO > 220) {
                        this.curScrollScaleISO = 220;
                    }
                    if (this.curScrollScaleISO < 0) {
                        this.curScrollScaleISO = 0;
                    }
                    ViseLog.m1222e("smoothISO: " + this.curScrollScaleISO);
                    this.scaleScrollViewIsoTwo.setCurScale(this.curScrollScaleISO);
                } else if (this.horizontalScaleWbTwo.getVisibility() == 0) {
                    if (this.curScrollScaleWB < 40 || (this.curScrollScaleWB == 40 && delta < 0)) {
                        this.curScrollScaleWB += smoothValue(delta);
                        if (this.curScrollScaleWB > 40) {
                            this.curScrollScaleWB = 40;
                        }
                    } else if (this.curScrollScaleWB > 40 && delta < 0 && this.curScrollScaleWB + delta <= 40) {
                        this.curScrollScaleWB = 40;
                    } else {
                        this.curScrollScaleWB += refineValue(delta);
                    }
                    int maxWB = Util.getDrawScaleWBMax();
                    if (this.curScrollScaleWB > maxWB) {
                        this.curScrollScaleWB = maxWB;
                    }
                    if (this.curScrollScaleWB < 0) {
                        this.curScrollScaleWB = 0;
                    }
                    this.horizontalScaleWbTwo.setCurScale(this.curScrollScaleWB);
                } else if (this.scaleScrollViewMf.getVisibility() == 0) {
                    if (this.curScrollScaleMf <= 10 && delta < 0) {
                        this.curScrollScaleMf += smoothValue(delta);
                    } else {
                        if ((CameraUtils.getHandModelVisibleStateValue() == 5.0f || CameraUtils.getHandModelVisibleStateValue() == 6.0f) && CameraUtils.getCurrentPageIndex() == 2) {
                            if (delta > 0 || this.curScrollScaleMf % 10 == 0) {
                                this.curScrollScaleMf = ((this.curScrollScaleMf + refineValue10(delta)) / 10) * 10;
                            } else {
                                this.curScrollScaleMf = (this.curScrollScaleMf / 10) * 10;
                            }
                        } else {
                            this.curScrollScaleMf += refineValue(delta);
                        }
                        if (this.curScrollScaleMf < 10) {
                            this.curScrollScaleMf = 10;
                        }
                    }
                    int maxMF = Util.getDrawScaleMFMax();
                    if (this.curScrollScaleMf > maxMF) {
                        this.curScrollScaleMf = maxMF;
                    }
                    if (this.curScrollScaleMf < 0) {
                        this.curScrollScaleMf = 0;
                    }
                    this.scaleScrollViewMf.setCurScale(this.curScrollScaleMf);
                    CameraUtils.setHandModelScaleValueMF(this.curScrollScaleMf);
                } else if (this.scaleScrollViewWT.getVisibility() == 0) {
                    if ((CameraUtils.getHandModelVisibleStateValue() == 5.0f || CameraUtils.getHandModelVisibleStateValue() == 6.0f) && CameraUtils.getCurrentPageIndex() == 2) {
                        if (delta > 0 || this.curScrollScaleWT % 10 == 0) {
                            this.curScrollScaleWT = ((this.curScrollScaleWT + refineValue10(delta)) / 10) * 10;
                        } else {
                            this.curScrollScaleWT = (this.curScrollScaleWT / 10) * 10;
                        }
                    } else {
                        this.curScrollScaleWT += refineValue(delta);
                    }
                    int maxWT = Util.getDrawScaleWTMax();
                    if (this.curScrollScaleWT > maxWT) {
                        this.curScrollScaleWT = maxWT;
                    }
                    if (this.curScrollScaleWT < 0) {
                        this.curScrollScaleWT = 0;
                    }
                    this.scaleScrollViewWT.setCurScale(this.curScrollScaleWT);
                    double quotientValue = Double.valueOf(this.curScrollScaleWT * 1000).doubleValue() / Double.valueOf(maxWT).doubleValue();
                    CameraUtils.setHandModelScaleValueWT((int) quotientValue);
                }
                break;
            case 107217:
                if (this.content_layout_scale.getVisibility() == 8) {
                    this.content_layout_scale.setVisibility(0);
                    CameraUtils.setCameraHandModelSmallImage(true);
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        if (this.ll_setting_x_mf.getVisibility() == 0) {
                            this.ll_setting_x_mf.setVisibility(8);
                        }
                        if (this.llSeekbar.getVisibility() == 0) {
                            this.llSeekbar.setVisibility(8);
                        }
                        int selectMemory = CameraUtils.getLabelTopBarSelect();
                        if (selectMemory == -1) {
                        }
                        CameraUtils.setLabelTopBarSelectMemory(selectMemory);
                        Util.sendIntEventMessge(107742);
                        if (!CameraUtils.getCameraHandModelBgColorIsYellow()) {
                            Util.sendIntEventMessge(107746);
                        }
                    }
                } else {
                    this.content_layout_scale.setVisibility(8);
                    CameraUtils.setCameraHandModelSmallImage(false);
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        Util.sendIntEventMessge(107743);
                    }
                }
                setContentHandModelVisiStateValue();
                break;
            case 107218:
                int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
                if (cameraHandModel != 107212) {
                    if (CameraUtils.getCameraHandModelSmallImage()) {
                        this.content_layout_scale.setVisibility(0);
                    }
                    Util.sendIntEventMessge(107215);
                    setContentHandModelVisiStateValue();
                }
                break;
            case 107219:
                int cameraHandModel3 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
                if (cameraHandModel3 != 107212) {
                    this.content_layout_scale.setVisibility(8);
                    Util.sendIntEventMessge(107216);
                    setContentHandModelVisiStateValue();
                }
                break;
            case 107300:
                if (this.content_layout_scale.getVisibility() == 0 || CameraUtils.getCameraHandModel()) {
                    SPUtils.put(this.mContext, "label_camera_hand_model", 107212);
                    this.camera_hand_model = false;
                    CameraUtils.setCameraHandModel(false);
                    Util.sendIntEventMessge(107216);
                    if (this.content_layout_scale != null) {
                        this.content_layout_scale.setVisibility(8);
                    }
                    CameraUtils.setCameraHandModelSmallImage(false);
                    this.frag_content_scale_linear = (LinearLayout) this.viewScale.findViewById(2131755679);
                    this.frag_content_scale_linear.setVisibility(8);
                    if (this.content_layout_scale != null) {
                        this.content_layout_scale.removeView(this.viewScale);
                    }
                    this.cameraManager.setCameraStateListner(null);
                }
                break;
            case 107301:
                int deltaExposure = Integer.decode((String) fvModeSelectEvent.getMessage()).intValue();
                float progress = this.seekbarBrightness.getProgress() + deltaExposure;
                if (this.content_layout_scale.getVisibility() == 0 && CameraUtils.getCameraHandModel()) {
                    if (this.scaleScrollViewWT.getVisibility() == 8) {
                        sendToHandlerScale(56, "");
                    }
                    this.scaleScrollViewWT.setCurScale(deltaExposure);
                    break;
                }
                break;
            case 107302:
                int deltaEV = Integer.decode((String) fvModeSelectEvent.getMessage()).intValue();
                if (this.content_layout_scale.getVisibility() == 0 && CameraUtils.getCameraHandModel()) {
                    if (this.scaleScrollViewEV.getVisibility() == 8) {
                        sendToHandlerScale(51, "");
                    }
                    this.scaleScrollViewEV.setCurScale(deltaEV);
                    break;
                }
                break;
            case 107303:
                int deltaMF = Integer.decode((String) fvModeSelectEvent.getMessage()).intValue();
                if (this.content_layout_scale.getVisibility() == 0 && CameraUtils.getCameraHandModel()) {
                    if (CameraUtils.getHandModelVisibleStateValue() == 5.0f || CameraUtils.getHandModelVisibleStateValue() == 6.0f) {
                        if (CameraUtils.getHandModelVisibleStateValue() == 5.0f) {
                            if (this.scaleScrollViewMf.getVisibility() == 8) {
                                sendToHandlerScale(55, "");
                            }
                            this.scaleScrollViewMf.setCurScale(deltaMF);
                        }
                    } else if (deltaMF < 10) {
                        if (deltaMF < 5) {
                            if (this.cameraManager.isMaunalFocus()) {
                                this.cameraManager.enableMFMode(false);
                            }
                        } else {
                            this.cameraManager.setFocusDistance(0.0f);
                        }
                    } else {
                        double mf3 = (Double.valueOf(deltaMF).doubleValue() / 10.0d) - 1.0d;
                        if (mf3 < 0.0d) {
                            mf3 = 0.0d;
                        }
                        String value8 = String.valueOf(mf3);
                        this.cameraManager.setFocusDistance(Float.valueOf(CameraUtils.strSubTwoLength(value8)).floatValue());
                    }
                    break;
                }
                break;
            case 107304:
                int deltaExposure210 = Integer.decode((String) fvModeSelectEvent.getMessage()).intValue();
                float progress2 = this.seekbarBrightness.getProgress() + deltaExposure210;
                if (this.content_layout_scale.getVisibility() == 0 && CameraUtils.getCameraHandModel()) {
                    if (CameraUtils.getHandModelVisibleStateValue() != 5.0f && CameraUtils.getHandModelVisibleStateValue() != 6.0f) {
                        float deltaExposureNew = (Float.valueOf(String.valueOf(deltaExposure210)).floatValue() / 10.0f) + 1.0f;
                        this.cameraManager.setZoom(deltaExposureNew);
                    } else if (CameraUtils.getHandModelVisibleStateValue() == 6.0f) {
                        if (this.scaleScrollViewWT.getVisibility() == 8) {
                            sendToHandlerScale(56, "");
                        }
                        this.scaleScrollViewWT.setCurScale(deltaExposure210);
                    }
                    break;
                }
                break;
            case 107305:
                if (this.content_layout_scale.getVisibility() == 0 && CameraUtils.getCameraHandModel() && this.scaleScrollViewMf.getVisibility() == 8) {
                    sendToHandlerScale(55, "");
                    break;
                }
                break;
            case 107306:
                if (this.content_layout_scale.getVisibility() == 0 && CameraUtils.getCameraHandModel() && this.scaleScrollViewWT.getVisibility() == 8) {
                    sendToHandlerScale(56, "");
                    break;
                }
                break;
            case 107401:
                MotionEvent motionEventUp = (MotionEvent) fvModeSelectEvent.getMessage();
                getGestureOnClickLister(motionEventUp);
                break;
            case 107402:
                MotionEvent motionEventLong = (MotionEvent) fvModeSelectEvent.getMessage();
                getGestureOnLongClickLister(motionEventLong);
                break;
            case 107403:
                MotionEvent motionEvent2Finger = (MotionEvent) fvModeSelectEvent.getMessage();
                getGestureTwoFingerOnClickLister(motionEvent2Finger);
                break;
            case 107404:
                MotionEvent motionEvent1Finger = (MotionEvent) fvModeSelectEvent.getMessage();
                getGestureOneFingerOnClickLister(motionEvent1Finger);
                break;
            case 107405:
                getGestureOneFingerOnClickListerAdd();
                break;
            case 107406:
                getGestureOneFingerOnClickListerTop();
                break;
            case 107407:
                getGestureOneFingerOnClickListerDown();
                break;
            case 107408:
                getGestureOneFingerOnClickListerLeft();
                break;
            case 107409:
                getGestureOneFingerOnClickListerRight();
                break;
            case 107410:
                getCenterOnLongClickLister();
                break;
            case 107505:
                this.surfaceView.onPause();
                this.surfaceView.onResume();
                break;
            case 107602:
                startHitchCockCountTimer(3400L);
                break;
            case 107651:
                if (this.ll_mark_point != null) {
                    String va = (String) fvModeSelectEvent.getMessage();
                    this.ll_mark_point_a.setText("WT: " + va + "x");
                    this.ll_mark_point_a_vertical.setText("WT: " + va + "x");
                    CameraUtils.setLlMarkPointWtA(Float.valueOf(va).floatValue());
                }
                break;
            case 107652:
                if (this.ll_mark_point != null) {
                    String va2 = (String) fvModeSelectEvent.getMessage();
                    this.ll_mark_point_b.setText("WT: " + va2 + "x");
                    this.ll_mark_point_b_vertical.setText("WT: " + va2 + "x");
                    CameraUtils.setLlMarkPointWtB(Float.valueOf(va2).floatValue());
                }
                break;
            case 107653:
                if (this.ll_mark_point != null) {
                    int orientation = ScreenOrientationUtil.getInstance().getOrientation();
                    if (orientation != -1) {
                        if (orientation == 0) {
                            if (this.ll_mark_point.getVisibility() == 8) {
                                this.ll_mark_point.setVisibility(0);
                            }
                            this.ll_mark_point.setRotation(0.0f);
                        } else if (orientation == 90) {
                            if (this.ll_mark_point_vertical.getVisibility() == 8) {
                                this.ll_mark_point_vertical.setVisibility(0);
                            }
                            this.ll_mark_point_vertical.setRotation(0.0f);
                        } else if (orientation == 180) {
                            if (this.ll_mark_point.getVisibility() == 8) {
                                this.ll_mark_point.setVisibility(0);
                            }
                            this.ll_mark_point.setRotation(180.0f);
                        }
                        if (orientation == 270) {
                            if (this.ll_mark_point_vertical.getVisibility() == 8) {
                                this.ll_mark_point_vertical.setVisibility(0);
                            }
                            this.ll_mark_point_vertical.setRotation(180.0f);
                        }
                    }
                    CameraUtils.setMarkPointUIIsVisible(true);
                    if (this.rlFocus != null && this.rlFocus.getVisibility() == 0) {
                        while (this.handler.hasMessages(16)) {
                            this.handler.removeMessages(16);
                        }
                        this.handler.sendEmptyMessageDelayed(16, 10L);
                    }
                    if (this.cameraManager != null) {
                        String str4 = this.ic_seekbar_content_thumb_bubble_text.getText().toString().replace("x", "");
                        if (Float.valueOf(str4).floatValue() <= 1.0f) {
                            str4 = "1.0";
                        }
                        this.ll_mark_point_a.setText("WT: " + str4 + "x");
                        this.ll_mark_point_a_vertical.setText("WT: " + str4 + "x");
                        CameraUtils.setLlMarkPointWtA(Float.valueOf(str4).floatValue());
                        int mark_point_spacing2 = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                        if (mark_point_spacing2 == 107021) {
                            if (CameraUtils.getLlMarkPointWtB() == 1.0f && CameraUtils.getMarkPointWtIsFirst()) {
                                String strV = String.valueOf(CameraUtils.getScaleScrollViewWTMaxNums() + 1.0d);
                                this.ll_mark_point_b.setText("WT: " + strV + "x");
                                this.ll_mark_point_b_vertical.setText("WT: " + strV + "x");
                                CameraUtils.setLlMarkPointWtB(Float.valueOf(strV).floatValue());
                            }
                            CameraUtils.setMarkPointWtIsFirst(false);
                            this.iv_mark_setting_menu.setVisibility(8);
                            this.iv_mark_setting_menu_vertical.setVisibility(8);
                        } else {
                            this.iv_mark_setting_menu.setVisibility(0);
                            this.iv_mark_setting_menu_vertical.setVisibility(0);
                        }
                    }
                }
                break;
            case 107654:
                if (this.ll_mark_point != null) {
                    int orientation2 = ScreenOrientationUtil.getInstance().getOrientation();
                    if (orientation2 != -1) {
                        if (orientation2 == 0) {
                            if (this.ll_mark_point.getVisibility() == 8) {
                                this.ll_mark_point.setVisibility(0);
                            }
                            this.ll_mark_point.setRotation(0.0f);
                        } else if (orientation2 == 90) {
                            if (this.ll_mark_point_vertical.getVisibility() == 8) {
                                this.ll_mark_point_vertical.setVisibility(0);
                            }
                            this.ll_mark_point_vertical.setRotation(0.0f);
                        } else if (orientation2 == 180) {
                            if (this.ll_mark_point.getVisibility() == 8) {
                                this.ll_mark_point.setVisibility(0);
                            }
                            this.ll_mark_point.setRotation(180.0f);
                        }
                        if (orientation2 == 270) {
                            if (this.ll_mark_point_vertical.getVisibility() == 8) {
                                this.ll_mark_point_vertical.setVisibility(0);
                            }
                            this.ll_mark_point_vertical.setRotation(180.0f);
                        }
                    }
                    CameraUtils.setMarkPointUIIsVisible(true);
                    if (this.rlFocus != null && this.rlFocus.getVisibility() == 0) {
                        while (this.handler.hasMessages(16)) {
                            this.handler.removeMessages(16);
                        }
                        this.handler.sendEmptyMessageDelayed(16, 10L);
                    }
                    if (this.cameraManager != null) {
                        String str5 = this.ic_seekbar_content_thumb_bubble_text.getText().toString().replace("x", "");
                        if (Float.valueOf(str5).floatValue() <= 1.0f) {
                            str5 = "1.0";
                        }
                        this.ll_mark_point_b.setText("WT: " + str5 + "x");
                        this.ll_mark_point_b_vertical.setText("WT: " + str5 + "x");
                        CameraUtils.setLlMarkPointWtB(Float.valueOf(str5).floatValue());
                        int mark_point_spacing3 = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                        if (mark_point_spacing3 == 107021) {
                            if (CameraUtils.getLlMarkPointWtA() == 1.0f && CameraUtils.getMarkPointWtIsFirst()) {
                                this.ll_mark_point_a.setText("WT: 1.0x");
                                this.ll_mark_point_a_vertical.setText("WT: 1.0x");
                                CameraUtils.setLlMarkPointWtA(Float.valueOf("1.0").floatValue());
                            }
                            CameraUtils.setMarkPointWtIsFirst(false);
                            this.iv_mark_setting_menu.setVisibility(8);
                            this.iv_mark_setting_menu_vertical.setVisibility(8);
                        } else {
                            this.iv_mark_setting_menu.setVisibility(0);
                            this.iv_mark_setting_menu_vertical.setVisibility(0);
                        }
                    }
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 0) {
                    if (this.tv_setting_x_point_location_a.getVisibility() == 0) {
                        this.tv_setting_x_point_location_a.setVisibility(8);
                        break;
                    } else if (this.tv_setting_x_point_location_b.getVisibility() == 0) {
                        this.tv_setting_x_point_location_b.setVisibility(8);
                        break;
                    } else if (this.ll_mark_point.getVisibility() == 0) {
                    }
                }
                break;
            case 107714:
                cancelFullShot();
                break;
            case 107715:
                if (this.cameraManager.isCameraOpened()) {
                    if (this.cameraManager.getCameraManagerType() == 2) {
                        int cameraLevel2 = FVCameraManager.GetCameraLevel(this.mContext);
                        if (cameraLevel2 == 2) {
                            EventBusUtil.sendEvent(new Event(151));
                        } else {
                            int cameraHandModel4 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
                            if (cameraHandModel4 != 107212) {
                                if (this.content_layout_scale.getVisibility() == 8) {
                                    this.content_layout_scale.setVisibility(0);
                                }
                                CameraUtils.setCameraHandModelSmallImage(true);
                                if (this.scaleScrollViewEV.getVisibility() == 8) {
                                    sendToHandlerScale(51, "");
                                }
                            } else {
                                Util.sendIntEventMessge(107211);
                                new Handler().postDelayed(new RunnableC080649(), 100L);
                            }
                            if (!CameraUtils.getCameraHandModelBgColorIsYellow()) {
                                Util.sendIntEventMessge(107746);
                            }
                        }
                    } else {
                        EventBusUtil.sendEvent(new Event(150));
                    }
                }
                break;
            case 107716:
                if (this.cameraManager.isCameraOpened()) {
                    if (this.cameraManager.getCameraManagerType() == 2) {
                        int cameraLevel4 = FVCameraManager.GetCameraLevel(this.mContext);
                        if (cameraLevel4 == 2) {
                            EventBusUtil.sendEvent(new Event(151));
                        } else {
                            int cameraHandModel5 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
                            if (cameraHandModel5 != 107212) {
                                if (this.content_layout_scale.getVisibility() == 8) {
                                    this.content_layout_scale.setVisibility(0);
                                }
                                CameraUtils.setCameraHandModelSmallImage(true);
                                if (this.scaleScrollViewShutter.getVisibility() == 8) {
                                    sendToHandlerScale(52, "");
                                }
                            } else {
                                Util.sendIntEventMessge(107211);
                                new Handler().postDelayed(new RunnableC080850(), 100L);
                            }
                            if (!CameraUtils.getCameraHandModelBgColorIsYellow()) {
                                Util.sendIntEventMessge(107746);
                            }
                        }
                    } else {
                        EventBusUtil.sendEvent(new Event(150));
                    }
                }
                break;
            case 107717:
                if (this.cameraManager.isCameraOpened()) {
                    if (this.cameraManager.getCameraManagerType() == 2) {
                        int cameraLevel5 = FVCameraManager.GetCameraLevel(this.mContext);
                        if (cameraLevel5 == 2) {
                            EventBusUtil.sendEvent(new Event(151));
                        } else {
                            int cameraHandModel6 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
                            if (cameraHandModel6 != 107212) {
                                if (this.content_layout_scale.getVisibility() == 8) {
                                    this.content_layout_scale.setVisibility(0);
                                }
                                CameraUtils.setCameraHandModelSmallImage(true);
                                if (this.scaleScrollViewIsoTwo.getVisibility() == 8) {
                                    sendToHandlerScale(53, "");
                                }
                            } else {
                                Util.sendIntEventMessge(107211);
                                new Handler().postDelayed(new RunnableC080951(), 100L);
                            }
                            if (!CameraUtils.getCameraHandModelBgColorIsYellow()) {
                                Util.sendIntEventMessge(107746);
                            }
                        }
                    } else {
                        EventBusUtil.sendEvent(new Event(150));
                    }
                }
                break;
            case 107724:
                if (this.ll_mark_point != null) {
                    int orientation3 = ScreenOrientationUtil.getInstance().getOrientation();
                    if (orientation3 != -1) {
                        if (orientation3 == 0) {
                            if (this.ll_mark_point.getVisibility() == 8) {
                                this.ll_mark_point.setVisibility(0);
                            }
                            this.ll_mark_point.setRotation(0.0f);
                        } else if (orientation3 == 90) {
                            if (this.ll_mark_point_vertical.getVisibility() == 8) {
                                this.ll_mark_point_vertical.setVisibility(0);
                            }
                            this.ll_mark_point_vertical.setRotation(0.0f);
                        } else if (orientation3 == 180) {
                            if (this.ll_mark_point.getVisibility() == 8) {
                                this.ll_mark_point.setVisibility(0);
                            }
                            this.ll_mark_point.setRotation(180.0f);
                        }
                        if (orientation3 == 270) {
                            if (this.ll_mark_point_vertical.getVisibility() == 8) {
                                this.ll_mark_point_vertical.setVisibility(0);
                            }
                            this.ll_mark_point_vertical.setRotation(180.0f);
                        }
                    }
                    CameraUtils.setMarkPointUIIsVisible(true);
                    if (this.rlFocus != null && this.rlFocus.getVisibility() == 0) {
                        while (this.handler.hasMessages(16)) {
                            this.handler.removeMessages(16);
                        }
                        this.handler.sendEmptyMessageDelayed(16, 10L);
                    }
                    if (this.cameraManager != null) {
                        if (this.ll_setting_x_mf.getVisibility() == 0) {
                            str2 = this.ll_setting_x_mf_value.getText().toString();
                        } else {
                            String va3 = String.valueOf(this.cameraManager.getFocusDistance());
                            str2 = CameraUtils.strSubTwoLength(va3);
                            Util.sendIntEventMessge(107762, str2);
                        }
                        this.ll_mark_point_a.setText("MF: " + str2);
                        this.ll_mark_point_a_vertical.setText("MF: " + str2);
                        Util.sendIntEventMessge(107765, str2);
                        CameraUtils.setLlMarkPointMfA(Float.valueOf(str2).floatValue());
                        int mark_point_spacing4 = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                        if (mark_point_spacing4 == 107021) {
                            if (CameraUtils.getLlMarkPointMfB() == 0.0f && CameraUtils.getMarkPointMfIsFirst()) {
                                int max = (int) (CameraUtils.getScaleScrollViewMFMaxNums() - 1.0d);
                                String strV2 = String.valueOf(max) + ".00";
                                this.ll_mark_point_b.setText("MF: " + strV2);
                                this.ll_mark_point_b_vertical.setText("MF: " + strV2);
                                CameraUtils.setLlMarkPointMfB(Float.valueOf(strV2).floatValue());
                            }
                            CameraUtils.setMarkPointMfIsFirst(false);
                            this.iv_mark_setting_menu.setVisibility(8);
                            this.iv_mark_setting_menu_vertical.setVisibility(8);
                        } else {
                            this.iv_mark_setting_menu.setVisibility(0);
                            this.iv_mark_setting_menu_vertical.setVisibility(0);
                        }
                    }
                    if (this.cameraManager.isCameraOpened() && !this.cameraManager.isMaunalFocus()) {
                        this.cameraManager.enableMFMode(true);
                        break;
                    }
                }
                break;
            case 107725:
                if (this.ll_mark_point != null) {
                    int orientation4 = ScreenOrientationUtil.getInstance().getOrientation();
                    if (orientation4 != -1) {
                        if (orientation4 == 0) {
                            if (this.ll_mark_point.getVisibility() == 8) {
                                this.ll_mark_point.setVisibility(0);
                            }
                            this.ll_mark_point.setRotation(0.0f);
                        } else if (orientation4 == 90) {
                            if (this.ll_mark_point_vertical.getVisibility() == 8) {
                                this.ll_mark_point_vertical.setVisibility(0);
                            }
                            this.ll_mark_point_vertical.setRotation(0.0f);
                        } else if (orientation4 == 180) {
                            if (this.ll_mark_point.getVisibility() == 8) {
                                this.ll_mark_point.setVisibility(0);
                            }
                            this.ll_mark_point.setRotation(180.0f);
                        }
                        if (orientation4 == 270) {
                            if (this.ll_mark_point_vertical.getVisibility() == 8) {
                                this.ll_mark_point_vertical.setVisibility(0);
                            }
                            this.ll_mark_point_vertical.setRotation(180.0f);
                        }
                    }
                    CameraUtils.setMarkPointUIIsVisible(true);
                    if (this.rlFocus != null && this.rlFocus.getVisibility() == 0) {
                        while (this.handler.hasMessages(16)) {
                            this.handler.removeMessages(16);
                        }
                        this.handler.sendEmptyMessageDelayed(16, 10L);
                    }
                    if (this.cameraManager != null) {
                        if (this.ll_setting_x_mf.getVisibility() == 0) {
                            str = this.ll_setting_x_mf_value.getText().toString();
                        } else {
                            String va4 = String.valueOf(this.cameraManager.getFocusDistance());
                            str = CameraUtils.strSubTwoLength(va4);
                            Util.sendIntEventMessge(107762, str);
                        }
                        this.ll_mark_point_b.setText("MF: " + str);
                        this.ll_mark_point_b_vertical.setText("MF: " + str);
                        Util.sendIntEventMessge(107765, str);
                        CameraUtils.setLlMarkPointMfB(Float.valueOf(str).floatValue());
                        int mark_point_spacing5 = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                        if (mark_point_spacing5 == 107021) {
                            if (CameraUtils.getLlMarkPointMfA() == 0.0f && CameraUtils.getMarkPointMfIsFirst()) {
                                this.ll_mark_point_a.setText("MF: 0.00");
                                this.ll_mark_point_a_vertical.setText("MF: 0.00");
                                CameraUtils.setLlMarkPointMfA(Float.valueOf("0.00").floatValue());
                            }
                            CameraUtils.setMarkPointMfIsFirst(false);
                            this.iv_mark_setting_menu.setVisibility(8);
                            this.iv_mark_setting_menu_vertical.setVisibility(8);
                        } else {
                            this.iv_mark_setting_menu.setVisibility(0);
                            this.iv_mark_setting_menu_vertical.setVisibility(0);
                        }
                    }
                    if (this.cameraManager.isCameraOpened() && !this.cameraManager.isMaunalFocus()) {
                        this.cameraManager.enableMFMode(true);
                        break;
                    }
                }
                break;
            case 107728:
                if (this.ll_mark_point != null) {
                    String va5 = (String) fvModeSelectEvent.getMessage();
                    String str6 = CameraUtils.strSubTwoLength(va5);
                    this.ll_mark_point_a.setText("MF: " + str6);
                    this.ll_mark_point_a_vertical.setText("MF: " + str6);
                    CameraUtils.setLlMarkPointMfA(Float.valueOf(str6).floatValue());
                }
                break;
            case 107729:
                if (this.ll_mark_point != null) {
                    String va6 = (String) fvModeSelectEvent.getMessage();
                    String str7 = CameraUtils.strSubTwoLength(va6);
                    this.ll_mark_point_b.setText("MF: " + str7);
                    this.ll_mark_point_b_vertical.setText("MF: " + str7);
                    CameraUtils.setLlMarkPointMfB(Float.valueOf(str7).floatValue());
                }
                break;
            case 107735:
                if (this.rlFocus != null && this.rlFocus.getVisibility() == 0) {
                    while (this.handler.hasMessages(16)) {
                        this.handler.removeMessages(16);
                    }
                    this.handler.sendEmptyMessageDelayed(16, 10L);
                }
                if (this.ll_setting_x_mf != null && this.ll_setting_x_mf.getVisibility() == 8) {
                    this.ll_setting_x_mf.setVisibility(0);
                }
                if (this.llSeekbar != null && this.llSeekbar.getVisibility() == 0) {
                    this.llSeekbar.setVisibility(8);
                }
                if (!this.cameraManager.isMaunalFocus()) {
                    this.cameraManager.enableMFMode(true);
                }
                float getMf = this.cameraManager.getFocusDistance();
                String valueMF4 = String.valueOf(getMf);
                String valueMF5 = CameraUtils.strSubTwoLength(valueMF4);
                this.ll_setting_x_mf_value.setText(valueMF5);
                while (this.handler.hasMessages(57)) {
                    this.handler.removeMessages(57);
                }
                this.handler.sendEmptyMessageDelayed(57, 5000L);
                break;
            case 107736:
                if (this.llSeekbar != null && this.llSeekbar.getVisibility() == 8) {
                    this.llSeekbar.setVisibility(0);
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        int mark_point_spacing6 = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                        if (mark_point_spacing6 == 107021 && CameraUtils.getMarkPointUIIsVisible()) {
                            this.ll_seekbar_inside_down.setVisibility(0);
                            this.ll_seekbar_inside_down.setOnClickListener(this);
                        } else if (this.ll_seekbar_inside_down.getVisibility() == 0) {
                            this.ll_seekbar_inside_down.setVisibility(8);
                        }
                    }
                }
                if (this.ll_setting_x_mf != null && this.ll_setting_x_mf.getVisibility() == 0) {
                    this.ll_setting_x_mf.setVisibility(8);
                }
                if (this.cameraManager.isMaunalFocus()) {
                    this.cameraManager.enableMFMode(false);
                }
                while (this.handler.hasMessages(10)) {
                    this.handler.removeMessages(10);
                }
                this.handler.sendEmptyMessageDelayed(10, 5000L);
                break;
            case 107737:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (this.content_layout_parameter_display.getVisibility() == 0) {
                    setParameterListenerNull();
                } else if (this.content_layout_parameter_display.getVisibility() == 8) {
                    int cameraLevel6 = FVCameraManager.GetCameraLevel(this.mContext);
                    if (this.cameraManager.isCameraOpened()) {
                        if (this.cameraManager.getCameraManagerType() == 2) {
                            if (cameraLevel6 == 2) {
                                EventBusUtil.sendEvent(new Event(148));
                            } else {
                                getParameterListener();
                            }
                        } else {
                            EventBusUtil.sendEvent(new Event(149));
                        }
                    }
                }
                break;
            case 107740:
                if (this.content_layout_parameter_display.getVisibility() == 0) {
                    setParameterListenerNull();
                }
                break;
            case 107741:
                Log.e("-----------------", "----------  55555  88888   相机重启了   -------");
                break;
            case 107745:
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    CameraUtils.setCameraHandModelBgColorIsYellow(false);
                    this.handler.sendEmptyMessage(59);
                }
                break;
            case 107746:
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    CameraUtils.setCameraHandModelBgColorIsYellow(true);
                    this.handler.sendEmptyMessage(61);
                }
                break;
            case 107749:
                markPointQuitOut();
                break;
            case 107752:
                int lensMode = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (lensMode != 10101) {
                    int flashMode5 = ((Integer) SPUtils.get(getActivity(), "flash_mode", 10003)).intValue();
                    if (flashMode5 == 10003) {
                        Util.sendIntEventMessge(107721);
                    } else if (flashMode5 == 10004) {
                        Util.sendIntEventMessge(107723);
                    } else if (flashMode5 == 10006) {
                        Util.sendIntEventMessge(107720);
                    } else if (flashMode5 == 10005) {
                        Util.sendIntEventMessge(107722);
                    }
                }
                break;
            case 107753:
                if (this.cameraManager != null && this.cameraManager.isCameraOpened()) {
                    if (this.cameraManager.getCameraManagerType() == 2) {
                        int cameraLevel7 = FVCameraManager.GetCameraLevel(this.mContext);
                        if (cameraLevel7 == 2) {
                            EventBusUtil.sendEvent(new Event(151));
                        } else {
                            int cameraHandModel7 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
                            if (cameraHandModel7 != 107212) {
                                if (this.content_layout_scale.getVisibility() == 8) {
                                    this.content_layout_scale.setVisibility(0);
                                }
                                CameraUtils.setCameraHandModelSmallImage(true);
                                if (this.horizontalScaleWbTwo.getVisibility() == 8) {
                                    this.scaleScrollViewShutter.setVisibility(8);
                                    this.scaleScrollViewIsoTwo.setVisibility(8);
                                    this.horizontalScaleWbTwo.setVisibility(0);
                                    this.scaleScrollViewMf.setVisibility(8);
                                    this.scaleScrollViewEV.setVisibility(8);
                                    this.scaleScrollViewWT.setVisibility(8);
                                    setContentHandModelVisiStateValue();
                                    setTextColorWhiteAndYellow(this.horizontal_scale_wb_textview, this.horizontal_scale_wb_text_title);
                                    if (!this.startWB.booleanValue()) {
                                        new Handler().postDelayed(new RunnableC080346(), 50L);
                                    }
                                }
                            } else {
                                Util.sendIntEventMessge(107211);
                                new Handler().postDelayed(new RunnableC080447(), 100L);
                            }
                            if (!CameraUtils.getCameraHandModelBgColorIsYellow()) {
                                Util.sendIntEventMessge(107746);
                            }
                            if (CameraUtils.getFrameLayerNumber() == 2) {
                                new Handler().postDelayed(new RunnableC080548(), 10L);
                            }
                        }
                    } else {
                        EventBusUtil.sendEvent(new Event(150));
                    }
                    break;
                }
                break;
            case 107761:
                if (this.content_layout_scale.getVisibility() == 0 && CameraUtils.getCameraHandModel()) {
                    if (this.cameraManager != null) {
                        if (this.cameraManager.getCameraManagerType() == 2) {
                            int cameraLevel8 = FVCameraManager.GetCameraLevel(this.mContext);
                            if (cameraLevel8 == 2) {
                                EventBusUtil.sendEvent(new Event(151));
                            } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                                Util.sendIntEventMessge(107306);
                            } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                                new Handler().postDelayed(new RunnableC081052(), 100L);
                            }
                        } else {
                            EventBusUtil.sendEvent(new Event(144));
                        }
                    }
                } else if (this.cameraManager != null) {
                    if (this.cameraManager.getCameraManagerType() == 2) {
                        int cameraLevel9 = FVCameraManager.GetCameraLevel(this.mContext);
                        if (cameraLevel9 == 2) {
                            EventBusUtil.sendEvent(new Event(151));
                        } else {
                            int lensMode3 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                            if (lensMode3 == 10101) {
                                EventBusUtil.sendEvent(new Event(134));
                            } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                                BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = 0;
                                Util.sendIntEventMessge(107736);
                            } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                                BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = 21;
                                new Handler().postDelayed(new RunnableC081153(), 100L);
                            }
                        }
                    } else {
                        EventBusUtil.sendEvent(new Event(144));
                    }
                }
                break;
            case 107762:
                String getFrameMf = (String) fvModeSelectEvent.getMessage();
                String valueFrameMF = CameraUtils.strSubTwoLength(getFrameMf);
                int mark_point_spacingM = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                if (mark_point_spacingM == 107021 && CameraUtils.getMarkPointUIIsVisible() && BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21 && CameraUtils.getCurrentPageIndex() == 2) {
                    float markPointMfA2 = CameraUtils.getLlMarkPointMfA();
                    float markPointMfB2 = CameraUtils.getLlMarkPointMfB();
                    float setMFValue2 = Float.valueOf(valueFrameMF).floatValue();
                    if (markPointMfA2 < markPointMfB2) {
                        if (setMFValue2 < markPointMfA2) {
                            setMFValue2 = markPointMfA2;
                        } else if (setMFValue2 > markPointMfB2) {
                            setMFValue2 = markPointMfB2;
                        }
                    } else if (markPointMfA2 > markPointMfB2) {
                        if (setMFValue2 < markPointMfB2) {
                            setMFValue2 = markPointMfB2;
                        } else if (setMFValue2 > markPointMfA2) {
                            setMFValue2 = markPointMfA2;
                        }
                    }
                    String mfV2 = String.valueOf(setMFValue2);
                    this.ll_setting_x_mf_value.setText(CameraUtils.strSubTwoLength(mfV2 + "000"));
                } else {
                    this.ll_setting_x_mf_value.setText(valueFrameMF);
                }
                if (this.ll_setting_x_mf != null && this.ll_setting_x_mf.getVisibility() == 8) {
                    this.ll_setting_x_mf.setVisibility(0);
                }
                while (this.handler.hasMessages(57)) {
                    this.handler.removeMessages(57);
                }
                this.handler.sendEmptyMessageDelayed(57, 5000L);
                break;
            case 107774:
                initGradienterView();
                break;
            case 107775:
                removeGradienterView();
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$46 */
    class RunnableC080346 implements Runnable {
        RunnableC080346() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVContentFragment.this.horizontalScaleWbTwo.setCurScale(40);
            FVContentFragment.this.startWB = true;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$47 */
    class RunnableC080447 implements Runnable {
        RunnableC080447() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVContentFragment.this.sendToHandlerScale(54, "");
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$48 */
    class RunnableC080548 implements Runnable {
        RunnableC080548() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Util.sendIntEventMessge(107754);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$49 */
    class RunnableC080649 implements Runnable {
        RunnableC080649() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVContentFragment.this.scaleScrollViewEV.getVisibility() == 8) {
                FVContentFragment.this.sendToHandlerScale(51, "");
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$50 */
    class RunnableC080850 implements Runnable {
        RunnableC080850() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVContentFragment.this.scaleScrollViewShutter.getVisibility() == 8) {
                FVContentFragment.this.sendToHandlerScale(52, "");
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$51 */
    class RunnableC080951 implements Runnable {
        RunnableC080951() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVContentFragment.this.scaleScrollViewIsoTwo.getVisibility() == 8) {
                FVContentFragment.this.sendToHandlerScale(53, "");
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$52 */
    class RunnableC081052 implements Runnable {
        RunnableC081052() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Util.sendIntEventMessge(107305);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$53 */
    class RunnableC081153 implements Runnable {
        RunnableC081153() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Util.sendIntEventMessge(107735);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$54 */
    class RunnableC081254 implements Runnable {
        RunnableC081254() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SPUtils.put(FVContentFragment.this.mContext, "wb_mode", 10019);
            Util.sendIntEventMessge(107754);
        }
    }

    private void setCameraWbModeChange() {
        int wbMode = ((Integer) SPUtils.get(this.mContext, "wb_mode", 10019)).intValue();
        if (wbMode == 10019) {
            SPUtils.put(this.mContext, "wb_mode", 10020);
            setWB("daylight");
            return;
        }
        if (wbMode == 10020) {
            SPUtils.put(this.mContext, "wb_mode", 10021);
            setWB("cloudy-daylight");
            return;
        }
        if (wbMode == 10021) {
            SPUtils.put(this.mContext, "wb_mode", 10022);
            setWB("fluorescent");
        } else if (wbMode == 10022) {
            SPUtils.put(this.mContext, "wb_mode", 10023);
            setWB("incandescent");
        } else if (wbMode == 10023) {
            SPUtils.put(this.mContext, "wb_mode", 10019);
            setWB("auto");
        }
    }

    private void toastAboutMarkPointCancelTV() {
        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getMarkPointUIIsVisible()) {
            EventBusUtil.sendEvent(new Event(145));
        }
    }

    private void setCameraHandModelUIVisibleOrGone(boolean boo) {
        if (boo) {
            int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
            if (cameraHandModel != 107212) {
                Util.sendIntEventMessge(107219);
                return;
            }
            return;
        }
        int cameraHandModel2 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
        if (cameraHandModel2 != 107212) {
            Util.sendIntEventMessge(107218);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCameraHandModelUIVideoVisibleOrGone(boolean boo) {
        if (boo) {
            int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
            if (cameraHandModel != 107212) {
                Util.sendIntEventMessge(107219);
                return;
            }
            return;
        }
        int cameraHandModel2 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
        if (cameraHandModel2 != 107212 && !CameraUtils.isFollowIng()) {
            Util.sendIntEventMessge(107218);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetWhiteBalance() {
        int wbMode = ((Integer) SPUtils.get(this.mContext, "wb_mode", 10019)).intValue();
        if (wbMode == 10019) {
            this.cameraManager.setWhiteBalance("auto");
            return;
        }
        if (wbMode == 10020) {
            this.cameraManager.setWhiteBalance("daylight");
            return;
        }
        if (wbMode == 10021) {
            this.cameraManager.setWhiteBalance("cloudy-daylight");
        } else if (wbMode == 10022) {
            this.cameraManager.setWhiteBalance("fluorescent");
        } else if (wbMode == 10023) {
            this.cameraManager.setWhiteBalance("incandescent");
        }
    }

    private Rect pingMu2ImageRect(Rect rect) {
        int x1;
        int y1;
        int x2;
        int y2;
        int x1New;
        int x2New;
        int y1New;
        int y2New;
        int lensMode = ((Integer) SPUtils.get(getContext(), "camera_lens_mode", 10102)).intValue();
        if (lensMode == 10101) {
            x1 = this.widthPingMu - rect.left;
            y1 = rect.top;
            x2 = this.widthPingMu - rect.right;
            y2 = rect.bottom;
        } else {
            x1 = rect.left;
            y1 = rect.top;
            x2 = rect.right;
            y2 = rect.bottom;
        }
        Size size = this.cameraManager.getPreviewFrameSize();
        int widthSize = size.getWidth();
        int heightSize = size.getHeight();
        int aaaX1 = (x1 * widthSize) / this.widthPingMu;
        int aaaX2 = (x2 * widthSize) / this.widthPingMu;
        int aaaY1 = (y1 * heightSize) / this.heightPingMu;
        int aaaY2 = (y2 * heightSize) / this.heightPingMu;
        if (aaaX1 >= aaaX2) {
            x1New = aaaX2;
            x2New = aaaX1;
        } else {
            x1New = aaaX1;
            x2New = aaaX2;
        }
        if (aaaY1 >= aaaY2) {
            y1New = aaaY2;
            y2New = aaaY1;
        } else {
            y1New = aaaY1;
            y2New = aaaY2;
        }
        DisplayMetrics dm = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getRealMetrics(dm);
        float density = dm.density;
        CameraUtils.setDisplayDensity(density);
        int widthPingMu = dm.widthPixels;
        int heightPingMu = dm.heightPixels;
        int pingMuMianJi = widthPingMu * heightPingMu;
        float pingMuMianJiFive = pingMuMianJi / 5;
        int paintWidth = (int) Math.sqrt(x2New - x1New);
        int paintHeight = (int) Math.sqrt(y2New - y1New);
        int paintMainJi = paintWidth * paintHeight;
        float s1 = paintWidth;
        float s2 = paintHeight;
        float sss = s1 / s2;
        float zzz = pingMuMianJiFive / sss;
        if (paintMainJi != 0) {
            if (pingMuMianJi / paintMainJi < 5) {
                double w1 = Math.sqrt(zzz);
                double w2 = Math.sqrt(zzz) * ((double) sss);
                int e1 = (int) w1;
                int e2 = (int) w2;
                int zhongX = x1New + ((x2New - x1New) / 2);
                int zhongY = y1New + ((y2New - y1New) / 2);
                int x3 = zhongX - (e2 / 2);
                int y3 = zhongY - (e1 / 2);
                int x4 = zhongX + (e2 / 2);
                int y4 = zhongY + (e1 / 2);
                return new Rect(x3, y3, x4, y4);
            }
            Rect rect2 = new Rect(x1New, y1New, x2New, y2New);
            return rect2;
        }
        Rect rect3 = new Rect(x1New, y1New, x2New, y2New);
        return rect3;
    }

    private void getZuoBiaoXYContent(Rect rect) {
        Rect rectNew = pingMu2ImageRect(rect);
        Log.v("TrackStart", "------rectNew-------" + rectNew + "   startX:" + rectNew.left + "   startY:" + rectNew.top + "   stopX:" + rectNew.right + "   stopY:" + rectNew.bottom);
        this.customSurfaceView.setUpStartDraw();
        int camera_follow_drop = ((Integer) SPUtils.get(this.mContext, "camera_follow", 107502)).intValue();
        if (camera_follow_drop == 107502) {
            Point pot = new Point(rectNew.left, rectNew.top);
            this.cameraManager.startTrack(pot, new C081355());
        } else {
            this.cameraManager.startTrack(rectNew, new C081456());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$55 */
    class C081355 implements FVTrackObserver {
        C081355() {
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void trackRect(org.opencv.core.Rect rect) {
            Log.v("TrackReceive", "------trackRect-------" + rect + "-------x:" + rect.f1204x + "---y:" + rect.f1205y + "--------windth:" + rect.f1204x + rect.width + "----height:" + rect.f1205y + rect.height);
            Size size = FVContentFragment.this.cameraManager.getPreviewFrameSize();
            int widthSize = size.getWidth();
            int heightSize = size.getHeight();
            Log.v("PreviewSize", "getZuoBiaoXYContent perviewsize=" + size);
            int lensMode = ((Integer) SPUtils.get(FVContentFragment.this.getContext(), "camera_lens_mode", 10102)).intValue();
            if (lensMode == 10101) {
                int x1 = rect.f1204x;
                int x2 = rect.f1204x + rect.width;
                int y1 = rect.f1205y;
                int y2 = rect.f1205y + rect.height;
                int aaaX1 = FVContentFragment.this.widthPingMu - ((FVContentFragment.this.widthPingMu * x1) / widthSize);
                int aaaX2 = FVContentFragment.this.widthPingMu - ((FVContentFragment.this.widthPingMu * x2) / widthSize);
                int aaaY1 = (FVContentFragment.this.heightPingMu * y1) / heightSize;
                int aaaY2 = (FVContentFragment.this.heightPingMu * y2) / heightSize;
                if (FVContentFragment.this.customSurfaceView != null) {
                    FVContentFragment.this.customSurfaceView.drawsTwo(aaaX1, aaaY1, aaaX2, aaaY2);
                    return;
                }
                return;
            }
            int x3 = rect.f1204x;
            int x4 = rect.f1204x + rect.width;
            int y3 = rect.f1205y;
            int y4 = rect.f1205y + rect.height;
            int aaaX3 = (FVContentFragment.this.widthPingMu * x3) / widthSize;
            int aaaX4 = (FVContentFragment.this.widthPingMu * x4) / widthSize;
            int aaaY3 = (FVContentFragment.this.heightPingMu * y3) / heightSize;
            int aaaY4 = (FVContentFragment.this.heightPingMu * y4) / heightSize;
            if (FVContentFragment.this.customSurfaceView != null) {
                FVContentFragment.this.customSurfaceView.drawsTwo(aaaX3, aaaY3, aaaX4, aaaY4);
            }
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void trackStarted() {
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void trackStopped() {
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void initTrackFailed() {
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void trackLost() {
            if (FVContentFragment.this.customSurfaceView != null) {
                FVContentFragment.this.customSurfaceView.drawsTwo(0, 0, 0, 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$56 */
    class C081456 implements FVTrackObserver {
        C081456() {
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void trackRect(org.opencv.core.Rect rect) {
            Size size = FVContentFragment.this.cameraManager.getPreviewFrameSize();
            int widthSize = size.getWidth();
            int heightSize = size.getHeight();
            Log.v("PreviewSize", "getZuoBiaoXYContent perviewsize=" + size);
            int lensMode = ((Integer) SPUtils.get(FVContentFragment.this.getContext(), "camera_lens_mode", 10102)).intValue();
            if (lensMode == 10101) {
                int x1 = rect.f1204x;
                int x2 = rect.f1204x + rect.width;
                int y1 = rect.f1205y;
                int y2 = rect.f1205y + rect.height;
                int aaaX1 = FVContentFragment.this.widthPingMu - ((FVContentFragment.this.widthPingMu * x1) / widthSize);
                int aaaX2 = FVContentFragment.this.widthPingMu - ((FVContentFragment.this.widthPingMu * x2) / widthSize);
                int aaaY1 = (FVContentFragment.this.heightPingMu * y1) / heightSize;
                int aaaY2 = (FVContentFragment.this.heightPingMu * y2) / heightSize;
                if (FVContentFragment.this.customSurfaceView != null) {
                    FVContentFragment.this.customSurfaceView.drawsTwo(aaaX1, aaaY1, aaaX2, aaaY2);
                    return;
                }
                return;
            }
            int x3 = rect.f1204x;
            int x4 = rect.f1204x + rect.width;
            int y3 = rect.f1205y;
            int y4 = rect.f1205y + rect.height;
            int aaaX3 = (FVContentFragment.this.widthPingMu * x3) / widthSize;
            int aaaX4 = (FVContentFragment.this.widthPingMu * x4) / widthSize;
            int aaaY3 = (FVContentFragment.this.heightPingMu * y3) / heightSize;
            int aaaY4 = (FVContentFragment.this.heightPingMu * y4) / heightSize;
            if (FVContentFragment.this.customSurfaceView != null) {
                FVContentFragment.this.customSurfaceView.drawsTwo(aaaX3, aaaY3, aaaX4, aaaY4);
            }
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void trackStarted() {
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void trackStopped() {
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void initTrackFailed() {
        }

        @Override // com.freevisiontech.tracking.FVTrackObserver
        public void trackLost() {
            if (FVContentFragment.this.customSurfaceView != null) {
                FVContentFragment.this.customSurfaceView.drawsTwo(0, 0, 0, 0);
            }
        }
    }

    private Size getScreen2CameraSize(int widthPing, int heightPing) {
        Size size = this.cameraManager.getPreviewResolution();
        int widthSize = size.getWidth();
        int returnWidthPing = (widthPing * widthSize) / this.widthPingMu;
        int heightSize = size.getHeight();
        int returnHeightPing = (heightPing * heightSize) / this.heightPingMu;
        Size sizeNew = new Size(returnWidthPing, returnHeightPing);
        return sizeNew;
    }

    private void fullShotFailedDialog(int msg) {
        AlertDialog.Builder dialogFull = new AlertDialog.Builder(getActivity());
        dialogFull.setMessage(msg);
        dialogFull.setCancelable(false);
        dialogFull.setPositiveButton(2131296632, new DialogInterfaceOnClickListenerC081557());
        dialogFull.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$57 */
    class DialogInterfaceOnClickListenerC081557 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC081557() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    public void sendToHandlerScale(int what, Object obj) {
        Message me2 = new Message();
        me2.what = what;
        me2.obj = obj;
        this.handler.sendMessage(me2);
    }

    public void sendToHandler(int what, Object obj) {
        Message me2 = new Message();
        me2.what = what;
        me2.obj = obj;
        this.myHandler.sendMessage(me2);
    }

    public void sendToHandlerMix(int what, Object obj) {
        Message me2 = new Message();
        me2.what = what;
        me2.obj = obj;
        this.myMixHandler.sendMessage(me2);
    }

    public void sendToHandlerExpo(int what, Object obj) {
        Message me2 = new Message();
        me2.what = what;
        me2.obj = obj;
        this.expoHandler.sendMessage(me2);
    }

    public void sendToHandlerExpoMix(int what, Object obj) {
        Message me2 = new Message();
        me2.what = what;
        me2.obj = obj;
        this.expoMixHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$58 */
    class HandlerC081658 extends Handler {
        HandlerC081658() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 71:
                    int progress = ((Integer) msg.obj).intValue();
                    Log.e("------------", "-------- Zoom Progress Start -------  progress:" + progress);
                    boolean zoomSupported = FVContentFragment.this.cameraManager.isZoomSupported();
                    if (zoomSupported) {
                        float zoomChange = FVContentFragment.this.getZoomChange(progress);
                        if (zoomChange > CameraUtils.getAppMaxZoom()) {
                            zoomChange = CameraUtils.getAppMaxZoom();
                        }
                        String zoomChangeStr = String.valueOf(zoomChange);
                        if (!CameraUtils.getCameraHandModel() || FVContentFragment.this.content_layout_scale.getVisibility() != 0) {
                            FVContentFragment.this.seekbarFocalLength.setProgress(progress);
                        } else if (CameraUtils.getHandModelVisibleStateValue() != 5.0f && CameraUtils.getHandModelVisibleStateValue() != 6.0f) {
                            if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                                FVContentFragment.this.horizontal_scale_wt_textview.setText(CameraUtils.strSubTwoLength(zoomChangeStr) + "");
                            } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                            }
                        }
                        Log.e("------------", "-------- Zoom Progress --收到消息 0 0 0 0 -----  zoomChange:" + zoomChange);
                        if (FVContentFragment.this.cameraManager.getCameraManagerType() == 1) {
                            FVContentFragment.this.ic_seekbar_content_thumb_bubble_text.setText(zoomChangeStr.substring(0, zoomChangeStr.indexOf(".") + 2));
                        } else if (zoomChangeStr.length() <= 2) {
                            FVContentFragment.this.ic_seekbar_content_thumb_bubble_text.setText(FVContentFragment.this.setZoomTextViewRange(zoomChangeStr) + "x");
                        } else {
                            String tv2 = zoomChangeStr.substring(0, zoomChangeStr.indexOf(".") + 2);
                            FVContentFragment.this.ic_seekbar_content_thumb_bubble_text.setText(FVContentFragment.this.setZoomTextViewRange(tv2) + "x");
                        }
                        FVContentFragment.this.sendToHandlerMix(81, Float.valueOf(zoomChange));
                    }
                    break;
                case 72:
                    int progress2 = ((Integer) msg.obj).intValue();
                    boolean zoomSupported2 = FVContentFragment.this.cameraManager.isZoomSupported();
                    if (zoomSupported2) {
                        FVContentFragment.this.seekbarFocalLength.setProgress(progress2);
                        float zoomChange2 = FVContentFragment.this.getZoomChange(progress2);
                        String zoomChangeStr2 = String.valueOf(zoomChange2);
                        if (FVContentFragment.this.cameraManager.getCameraManagerType() == 1) {
                            FVContentFragment.this.ic_seekbar_content_thumb_bubble_text.setText(zoomChangeStr2.substring(0, zoomChangeStr2.indexOf(".") + 2));
                        } else if (zoomChangeStr2.length() <= 2) {
                            FVContentFragment.this.ic_seekbar_content_thumb_bubble_text.setText(FVContentFragment.this.setZoomTextViewRange(zoomChangeStr2) + "x");
                        } else {
                            String tv3 = zoomChangeStr2.substring(0, zoomChangeStr2.indexOf(".") + 2);
                            FVContentFragment.this.ic_seekbar_content_thumb_bubble_text.setText(FVContentFragment.this.setZoomTextViewRange(tv3) + "x");
                        }
                        FVContentFragment.this.sendToHandlerMix(82, Float.valueOf(zoomChange2));
                    }
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String setZoomTextViewRange(String valueTextWT) {
        int mark_point_spacing = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
        if (mark_point_spacing == 107021 && CameraUtils.getMarkPointUIIsVisible() && BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0 && CameraUtils.getCurrentPageIndex() == 2) {
            float markPointWtA = CameraUtils.getLlMarkPointWtA();
            float markPointWtB = CameraUtils.getLlMarkPointWtB();
            float setWtValue = Float.valueOf(valueTextWT).floatValue();
            if (markPointWtA < markPointWtB) {
                if (setWtValue < markPointWtA) {
                    setWtValue = markPointWtA;
                } else if (setWtValue > markPointWtB) {
                    setWtValue = markPointWtB;
                }
            } else if (markPointWtA > markPointWtB) {
                if (setWtValue < markPointWtB) {
                    setWtValue = markPointWtB;
                } else if (setWtValue > markPointWtA) {
                    setWtValue = markPointWtA;
                }
            }
            return String.valueOf(setWtValue);
        }
        return valueTextWT;
    }

    public float getZoomChange(int progress) {
        if (this.cameraManager.getCameraManagerType() == 1) {
            double maxZoom = CameraUtils.getAppMaxZoom();
            double oneProZoom = 1000.0d / maxZoom;
            return (float) (((double) progress) / oneProZoom);
        }
        if (CameraUtils.getAppMaxZoom() <= 3.0f) {
            double maxZoom2 = ((double) CameraUtils.getAppMaxZoom()) - 1.0d;
            double oneProZoom2 = 1000.0d / maxZoom2;
            float zoomChange = (float) ((((double) progress) / oneProZoom2) + 1.0d);
            if (zoomChange < 1.0f) {
                return 1.0f;
            }
            return zoomChange;
        }
        if (CameraUtils.getCameraHandModel() && this.content_layout_scale.getVisibility() == 0) {
            if (CameraUtils.getCurrentPageIndex() == 2) {
                double maxZoom3 = ((double) CameraUtils.getAppMaxZoom()) - 1.0d;
                double oneProZoom3 = 1000.0d / maxZoom3;
                float zoomChange2 = (float) ((((double) progress) / oneProZoom3) + 1.0d);
                if (zoomChange2 < 1.0f) {
                    return 1.0f;
                }
                return zoomChange2;
            }
            double wtMax = Util.getDrawScaleWTMax();
            double oneProZoom4 = wtMax / 1000.0d;
            double zoomNew = oneProZoom4 * ((double) progress);
            float zoomChange3 = (float) (1.0d + zoomNew);
            if (zoomChange3 < 1.0f) {
                return 1.0f;
            }
            return zoomChange3;
        }
        double maxZoom4 = ((double) CameraUtils.getAppMaxZoom()) - 1.0d;
        double oneProZoom5 = 1000.0d / maxZoom4;
        float zoomChange4 = (float) ((((double) progress) / oneProZoom5) + 1.0d);
        if (zoomChange4 < 1.0f) {
            return 1.0f;
        }
        return zoomChange4;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$59 */
    class HandlerC081759 extends Handler {
        HandlerC081759() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 18:
                    int progress = ((Integer) msg.obj).intValue();
                    FVContentFragment.this.sendToHandlerExpoMix(17, Integer.valueOf(progress));
                    break;
            }
        }
    }

    private void showTimeDelay() {
        int delay = ((Integer) SPUtils.get(getActivity(), "delay_take_photo_mode", 100011)).intValue();
        if (delay != 100011) {
            if (delay == 100012) {
                startCountTimer(2400L);
            } else if (delay == 100013) {
                startCountTimer(5400L);
            } else if (delay == 10014) {
                startCountTimer(10400L);
            }
        }
    }

    private void startCountTimer(long time) {
        CameraUtils.setBosIsResume(false);
        this.countTimer = new FVCountTimer(time, 1000L, this.tvTimer);
        this.countTimer.start();
        CameraUtils.setDelayPhotoIng(true);
    }

    private void startHitchCockCountTimer(long time) {
        this.hitchCockCountTimer = new FVHitchCockCountTimer(time, 1000L, this.tvTimer);
        this.hitchCockCountTimer.start();
    }

    public void startTimer() {
        if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 0) {
            if (this.angle == 0) {
                this.timer_video_record_start_linear_horizontal.setRotation(0.0f);
            } else if (this.angle == 90) {
                this.timer_video_record_start_linear.setRotation(-90.0f);
            } else if (this.angle == 180) {
                this.timer_video_record_start_linear_horizontal.setRotation(180.0f);
            } else if (this.angle == 270) {
                this.timer_video_record_start_linear.setRotation(90.0f);
            }
            if (this.angle == 0 || this.angle == 180) {
                this.timer_horizontal.setVisibility(0);
                this.timer_size_all_horizontal.setVisibility(0);
                this.timer_size_all_view_horizontal.setVisibility(0);
            } else {
                this.timer.setVisibility(0);
                this.timer_size_all.setVisibility(0);
                this.timer_size_all_view.setVisibility(0);
            }
            int time = (int) CameraUtils.readSDCardSizeNumber(this.mContext);
            this.timer_horizontal.setBase(SystemClock.elapsedRealtime());
            int hour_horizontal = (int) (((SystemClock.elapsedRealtime() - this.timer_horizontal.getBase()) / 1000) / 60);
            this.timer_horizontal.setFormat("0" + String.valueOf(hour_horizontal) + ":%s");
            this.timer_horizontal.start();
            this.timer_horizontal.setOnChronometerTickListener(new C081960());
            this.timer_size_all_horizontal.setText(Util.secToTime(time));
            this.timer.setBase(SystemClock.elapsedRealtime());
            int hour = (int) (((SystemClock.elapsedRealtime() - this.timer.getBase()) / 1000) / 60);
            this.timer.setFormat("0" + String.valueOf(hour) + ":%s");
            this.timer.start();
            this.timer.setOnChronometerTickListener(new C082061());
            this.timer_size_all.setText(Util.secToTime(time));
            if (this.mMyRecordingCountDownTimer != null) {
                this.mMyRecordingCountDownTimer.cancel();
                this.mMyRecordingCountDownTimer = new MyRecordingCountDownTimer(time * 1000, 1000L);
                this.mMyRecordingCountDownTimer.start();
                return;
            } else {
                this.mMyRecordingCountDownTimer = new MyRecordingCountDownTimer(time * 1000, 1000L);
                this.mMyRecordingCountDownTimer.start();
                return;
            }
        }
        setCameraHandModelUIVideoVisibleOrGone(true);
        MoveTimelapseUtil.getInstance();
        MoveTimelapseUtil.setCameraVideoSymbolStart(1);
        int shutter = MoveTimelapseUtil.getInstance().getCameraProgressLinearAllTime();
        this.linear_timer.setVisibility(0);
        this.chro_timer.setBase(SystemClock.elapsedRealtime());
        int hour2 = (int) (((SystemClock.elapsedRealtime() - this.chro_timer.getBase()) / 1000) / 60);
        this.chro_timer.setFormat("0" + String.valueOf(hour2) + ":%s");
        this.chro_timer.start();
        this.chro_timer.setOnChronometerTickListener(new C082162(shutter));
        this.chro_all_timer.setText(Util.secToTime(shutter));
        if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 2) {
            this.linear_timer_progress_recycler.setVisibility(0);
            initProgressBarRecycler();
        } else {
            this.linear_timer_progress_recycler.setVisibility(8);
        }
        int permSystemSetting = ((Integer) SPUtil.getParam(this.mContext, "permission_system_setting", 107768)).intValue();
        int timeLapseLongLight = ((Integer) SPUtil.getParam(this.mContext, "time_lapse_recording_long_light", 107770)).intValue();
        if (timeLapseLongLight == 107770 && permSystemSetting == 107768) {
            EventBusUtil.sendEvent(new Event(19));
        }
        if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 1 && CameraUtils.getTimeLapseDuration() == 99999) {
            this.tv_chro_all_timer_center.setVisibility(8);
            this.chro_all_timer.setVisibility(8);
            this.rl_timer_progress_bar.setVisibility(8);
        } else {
            this.tv_chro_all_timer_center.setVisibility(0);
            this.chro_all_timer.setVisibility(0);
            this.rl_timer_progress_bar.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$60 */
    class C081960 implements Chronometer.OnChronometerTickListener {
        C081960() {
        }

        @Override // android.widget.Chronometer.OnChronometerTickListener
        public void onChronometerTick(Chronometer chronometer) {
            String text = chronometer.getText().toString();
            long timeToSec = Util.timeToSec(text);
            CameraUtils.setMoveOrDelayTimeLapseCurrentTime(timeToSec);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$61 */
    class C082061 implements Chronometer.OnChronometerTickListener {
        C082061() {
        }

        @Override // android.widget.Chronometer.OnChronometerTickListener
        public void onChronometerTick(Chronometer chronometer) {
            String text = chronometer.getText().toString();
            long timeToSec = Util.timeToSec(text);
            CameraUtils.setMoveOrDelayTimeLapseCurrentTime(timeToSec);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$62 */
    class C082162 implements Chronometer.OnChronometerTickListener {
        final /* synthetic */ int val$shutter;

        C082162(int i) {
            this.val$shutter = i;
        }

        @Override // android.widget.Chronometer.OnChronometerTickListener
        public void onChronometerTick(Chronometer chronometer) {
            String text = chronometer.getText().toString();
            long timeToSec = Util.timeToSec(text);
            CameraUtils.setMoveOrDelayTimeLapseCurrentTime(timeToSec);
            int aaa = (int) ((100 * timeToSec) / ((long) this.val$shutter));
            FVContentFragment.this.linear_timer_progress_bar.setProgress(aaa);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopScreenBrightnessTimeToDark() {
        int permSystemSetting = ((Integer) SPUtil.getParam(this.mContext, "permission_system_setting", 107768)).intValue();
        int timeLapseLongLight = ((Integer) SPUtil.getParam(this.mContext, "time_lapse_recording_long_light", 107770)).intValue();
        if (timeLapseLongLight == 107770 && permSystemSetting == 107768 && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 0) {
            EventBusUtil.sendEvent(new Event(20));
        }
    }

    class MyRecordingCountDownTimer extends CountDownTimer {
        public MyRecordingCountDownTimer(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            FVContentFragment.this.timer_size_all.setText(Util.secToTime(((int) millisUntilFinished) / 1000));
            FVContentFragment.this.timer_size_all_horizontal.setText(Util.secToTime(((int) millisUntilFinished) / 1000));
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
        }
    }

    private void initProgressBarRecycler() {
        List<String> proBarList = new ArrayList<>();
        List<Integer> proBarIntegerList = new ArrayList<>();
        proBarList.addAll(MoveTimelapseUtil.getInstance().getPointLineStatic());
        double proBarListItemNum = Double.valueOf(proBarList.get(proBarList.size() - 1)).doubleValue();
        ViewTreeObserver vto2 = this.linear_timer_progress_recycler.getViewTreeObserver();
        vto2.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC082263(proBarList, proBarListItemNum, proBarIntegerList));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$63 */
    class ViewTreeObserverOnGlobalLayoutListenerC082263 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ List val$proBarIntegerList;
        final /* synthetic */ List val$proBarList;
        final /* synthetic */ double val$proBarListItemNum;

        ViewTreeObserverOnGlobalLayoutListenerC082263(List list, double d, List list2) {
            this.val$proBarList = list;
            this.val$proBarListItemNum = d;
            this.val$proBarIntegerList = list2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            double aaa;
            FVContentFragment.this.linear_timer_progress_recycler.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            int progressRecyclerWidth = FVContentFragment.this.linear_timer_progress_recycler.getWidth();
            double w = progressRecyclerWidth - (this.val$proBarList.size() * Util.dip2px(FVContentFragment.this.mContext, 8.0f));
            Double proBarOne = Double.valueOf(w / this.val$proBarListItemNum);
            for (int i = 0; i < this.val$proBarList.size(); i++) {
                if (i == 0) {
                    aaa = 0.0d;
                } else {
                    int s1 = Integer.valueOf((String) this.val$proBarList.get(i)).intValue();
                    int s2 = Integer.valueOf((String) this.val$proBarList.get(i - 1)).intValue();
                    aaa = ((double) (s1 - s2)) * proBarOne.doubleValue();
                }
                this.val$proBarIntegerList.add(Integer.valueOf((int) aaa));
            }
            LinearLayoutManager ll = new LinearLayoutManager(FVContentFragment.this.mContext, 0, false);
            FVContentFragment.this.linear_timer_progress_recycler.setLayoutManager(ll);
            BaseRVAdapter adapter = new AnonymousClass1(FVContentFragment.this.mContext, this.val$proBarIntegerList);
            FVContentFragment.this.linear_timer_progress_recycler.setAdapter(adapter);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$63$1, reason: invalid class name */
        class AnonymousClass1 extends BaseRVAdapter<Integer> {
            AnonymousClass1(Context context, List list) {
                super(context, list);
            }

            @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
            public int getLayoutId(int viewType) {
                return 2130968707;
            }

            @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
            public void onBind(BaseViewHolder holder, int position) {
                LinearLayout fragment_content_video_recycler_progress_bar_item_imagetext_linear = (LinearLayout) holder.getView(2131755764);
                ViewTreeObserver vto2 = fragment_content_video_recycler_progress_bar_item_imagetext_linear.getViewTreeObserver();
                vto2.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC18591(fragment_content_video_recycler_progress_bar_item_imagetext_linear));
                TextView recycler_seekbar_item_view = (TextView) holder.getView(2131755763);
                TextView fragment_content_video_recycler_progress_bar_item_textview = (TextView) holder.getView(2131755766);
                fragment_content_video_recycler_progress_bar_item_textview.setText((position + 1) + "");
                if (position == 0) {
                    recycler_seekbar_item_view.setVisibility(8);
                }
                LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) recycler_seekbar_item_view.getLayoutParams();
                params.width = ((Integer) ViewTreeObserverOnGlobalLayoutListenerC082263.this.val$proBarIntegerList.get(position)).intValue();
                recycler_seekbar_item_view.setLayoutParams(params);
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$63$1$1, reason: invalid class name and collision with other inner class name */
            class ViewTreeObserverOnGlobalLayoutListenerC18591 implements ViewTreeObserver.OnGlobalLayoutListener {

                /* JADX INFO: renamed from: val$fragment_content_video_recycler_progress_bar_item_imagetext_linear */
                final /* synthetic */ LinearLayout f86x610eb254;

                ViewTreeObserverOnGlobalLayoutListenerC18591(LinearLayout linearLayout) {
                    this.f86x610eb254 = linearLayout;
                }

                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    this.f86x610eb254.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                }
            }
        }
    }

    private void dealPtzZoom(int progress) {
        changeZoom(progress);
    }

    private void changeZoom(int progress) {
        this.curFocusLength = progress;
        if (!CameraUtils.getCameraHandModel()) {
            this.llSeekbar.setVisibility(0);
            if (CameraUtils.getCurrentPageIndex() == 2 && this.llFullShot.getVisibility() == 0) {
                this.llSeekbar.setVisibility(8);
            }
        } else if (CameraUtils.getCurrentPageIndex() == 2) {
            if (this.content_layout_scale.getVisibility() == 8 && CameraUtils.getCameraHandModel()) {
                this.llSeekbar.setVisibility(0);
            } else {
                this.llSeekbar.setVisibility(8);
            }
        }
        CameraUtils.setCamWtProRealTimeValue(progress);
        if (this.progressOld != progress) {
            sendToHandler(71, Integer.valueOf(progress));
        }
        this.progressOld = progress;
    }

    private void changeZoomTwo(int progress) {
        this.curFocusLength = progress;
        if (!CameraUtils.getCameraHandModel()) {
            this.llSeekbar.setVisibility(0);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                int mark_point_spacing = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                if (mark_point_spacing == 107021 && CameraUtils.getMarkPointUIIsVisible()) {
                    this.ll_seekbar_inside_down.setVisibility(0);
                    this.ll_seekbar_inside_down.setOnClickListener(this);
                } else if (this.ll_seekbar_inside_down.getVisibility() == 0) {
                    this.ll_seekbar_inside_down.setVisibility(8);
                }
            }
            if (CameraUtils.getCurrentPageIndex() == 2 && this.llFullShot.getVisibility() == 0) {
                this.llSeekbar.setVisibility(8);
            }
        }
        CameraUtils.setCamWtProRealTimeValue(progress);
        if (this.progressOld != progress) {
            if (this.myHandler != null) {
                while (this.myHandler.hasMessages(71)) {
                    this.myHandler.removeMessages(71);
                }
            }
            if (this.myMixHandler != null) {
                while (this.myMixHandler.hasMessages(81)) {
                    this.myMixHandler.removeMessages(81);
                }
            }
            sendToHandler(72, Integer.valueOf(progress));
        }
        this.progressOld = progress;
    }

    private void dealPtzBright(int progress) {
        if (this.cameraManager.isCameraOpened()) {
            if (CameraUtils.getCameraHandModel()) {
                this.rlFocus.setVisibility(8);
            } else {
                this.rlFocus.setVisibility(0);
            }
            this.curBrightProgress = progress;
            this.curBright = getCurBright(progress);
            this.seekbarBrightness.setProgress(progress);
            this.seekbarBrightness2.setProgress(progress);
            if (this.curBrightOld != this.curBright) {
                sendToHandlerExpo(18, Integer.valueOf(progress));
            }
            this.curBrightOld = this.curBright;
            if (this.handler != null) {
                while (this.handler.hasMessages(16)) {
                    this.handler.removeMessages(16);
                }
                this.handler.removeMessages(16);
                this.handler.sendEmptyMessageDelayed(16, 8000L);
            }
        }
    }

    private void setBrightScale(int progress) {
        if (this.cameraManager.isCameraOpened()) {
            this.curBrightScale = getCurBright(progress);
            if (this.curBrightScaleOld != this.curBrightScale) {
                Log.e("---------------", "--------  88888  999999  ------ progress: " + progress);
                sendToHandlerExpo(18, Integer.valueOf(progress));
            }
            this.curBrightScaleOld = this.curBrightScale;
        }
    }

    public int getCurBright(int progress) {
        int[] rangerArray = this.cameraManager.getExposureCompensationRanger();
        int rangerArrayOne = Math.abs(rangerArray[1]);
        if (rangerArrayOne == 0) {
            rangerArrayOne = 5;
        }
        double spaceBet = 50.0d / ((double) rangerArrayOne);
        int curBright = (int) ((((double) progress) / spaceBet) - ((double) rangerArrayOne));
        return curBright;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recoverBright() {
        if (this.seekbarBrightness != null && this.cameraManager != null && this.curBright != 0) {
            this.curBright = 0;
            this.curBrightProgress = 50;
            if (this.onResume) {
                CameraUtils.setCamExposureLengthProgress(50);
                this.seekbarBrightness.setProgress(this.curBrightProgress);
                this.seekbarBrightness2.setProgress(this.curBrightProgress);
                this.cameraManager.setExposureCompensation(0);
                CameraUtils.setCamExposureLengthProgress(this.curBrightProgress);
            }
        }
    }

    private void focusOnTheCenter() {
        recoverBright();
        setSeekbarBrightnessBackground(true);
        RelativeLayout.LayoutParams layout = new RelativeLayout.LayoutParams(this.rlFocus.getLayoutParams());
        int measuredWidth = this.rlFocus.getMeasuredWidth();
        int measuredHeight = this.rlFocus.getMeasuredHeight();
        layout.setMargins((Util.getDisplaySize(getActivity()).x / 2) - (measuredWidth / 2), (Util.getDisplaySize(getActivity()).y / 2) - (measuredHeight / 2), 0, 0);
        this.rlFocus.setLayoutParams(layout);
        this.rlFocus.setVisibility(0);
        Rect rect1 = calculateTapAreaCenter(this.widthPingMu / 2, this.heightPingMu / 2, 1.0f);
        if (this.cameraManager.getCameraManagerType() == 1) {
            this.cameraManager.autoFocus(rect1, new C082364());
            return;
        }
        if (this.cameraManager.isMaunalFocus()) {
            this.cameraManager.enableMFMode(false);
        }
        this.cameraManager.enableManualMode(false);
        this.cameraManager.autoFocus(this.widthPingMu / 2, this.heightPingMu / 2, true, new C082465());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$64 */
    class C082364 implements Camera.AutoFocusCallback {
        C082364() {
        }

        @Override // android.hardware.Camera.AutoFocusCallback
        public void onAutoFocus(boolean b, Camera camera) {
            FVContentFragment.this.cameraManager.lockAutoExposure(false);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$65 */
    class C082465 implements Camera2Manager.AutoFocusListener {
        C082465() {
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusLocked() {
            Log.v("TEST", "autoFocus locked");
        }

        @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
        public void focusUnlocked() {
            Log.v("TEST", "autoFocus unlocked");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showTakePhotoShadow() {
        View flashview = new View(getActivity());
        flashview.setBackgroundColor(getResources().getColor(2131623969));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(-1, -1);
        this.surfaceView.addView(flashview, lp);
        new Thread(new RunnableC082566(flashview)).start();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$66 */
    class RunnableC082566 implements Runnable {
        final /* synthetic */ View val$flashview;

        RunnableC082566(View view) {
            this.val$flashview = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                FVContentFragment.this.isShadowShowing = true;
                Thread.sleep(150L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            HttpUtils.runOnUiThread(new AnonymousClass1());
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$66$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVContentFragment.this.isShadowShowing = false;
                FVContentFragment.this.surfaceView.removeView(RunnableC082566.this.val$flashview);
            }
        }
    }

    private void dealBrightProgressDrawable() {
        if (Build.VERSION.SDK_INT > 23) {
            if (this.angle == 0) {
                this.seekbarBrightness.setProgressDrawable(getResources().getDrawable(2130837760));
            } else {
                this.seekbarBrightness.setProgressDrawable(getResources().getDrawable(2130837757));
            }
        }
    }

    private void cancelFullShot() {
        this.llFullShot.setVisibility(8);
        Util.sendIntEventMessge(10050);
        Util.sendIntEventMessge(105011);
        CameraUtils.setFullShotIng(false);
        Log.e("------------", "-------- 全景拍照  222222 ----");
        CameraUtils.setBosIsResume(true);
        int flashMode = ((Integer) SPUtils.get(getActivity(), "flash_mode", 10003)).intValue();
        if (flashMode == 10003) {
            this.cameraManager.setFlashMode(3);
        }
        setAutoFocusModeNewCameraOpen();
        this.cameraManager.lockAutoExposure(false);
        setCameraHandModelUIVisibleOrGone(false);
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        switch (seekBar.getId()) {
            case 2131755655:
                this.curFocusLength = progress;
                if (MoveTimelapseUtil.getRockerFocalLengthTureOrFalse()) {
                    changeZoomTwo((progress / 10) * 10);
                }
                if (this.handler != null) {
                    while (this.handler.hasMessages(10)) {
                        this.handler.removeMessages(10);
                    }
                    this.handler.sendEmptyMessageDelayed(10, 5000L);
                }
                break;
            case 2131755659:
                if (this.cameraManager.isCameraOpened()) {
                    int[] rangerArray = this.cameraManager.getExposureCompensationRanger();
                    int rangerArrayOne = Math.abs(rangerArray[1]);
                    if (rangerArrayOne == 0) {
                        rangerArrayOne = 5;
                    }
                    double spaceBet = 50.0d / ((double) rangerArrayOne);
                    this.curBrightProgress = progress;
                    if (this.curBright != ((int) ((((double) progress) / spaceBet) - ((double) rangerArrayOne)))) {
                        this.curBright = (int) ((((double) progress) / spaceBet) - ((double) rangerArrayOne));
                        if (this.curBrightOld != this.curBright) {
                            this.cameraManager.setExposureCompensation(this.curBright);
                        }
                        this.curBrightOld = this.curBright;
                    }
                }
                if (this.handler != null) {
                    while (this.handler.hasMessages(16)) {
                        this.handler.removeMessages(16);
                    }
                    this.handler.removeMessages(16);
                    this.handler.sendEmptyMessageDelayed(16, 8000L);
                }
                break;
            case 2131755756:
                if (this.cameraManager.isCameraOpened()) {
                    this.curBrightProgress = progress;
                    int[] rangerArray2 = this.cameraManager.getExposureCompensationRanger();
                    int rangerArrayOne2 = Math.abs(rangerArray2[1]);
                    if (rangerArrayOne2 == 0) {
                        rangerArrayOne2 = 5;
                    }
                    double spaceBet2 = 50.0d / ((double) rangerArrayOne2);
                    if (this.curBright != ((int) ((((double) progress) / spaceBet2) - ((double) rangerArrayOne2)))) {
                        this.curBright = (int) ((((double) progress) / spaceBet2) - ((double) rangerArrayOne2));
                        if (this.curBrightOld != this.curBright) {
                            this.cameraManager.setExposureCompensation(this.curBright);
                        }
                        this.curBrightOld = this.curBright;
                    }
                }
                if (this.handler != null) {
                    while (this.handler.hasMessages(16)) {
                        this.handler.removeMessages(16);
                    }
                    this.handler.removeMessages(16);
                    this.handler.sendEmptyMessageDelayed(16, 8000L);
                }
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        switch (seekBar.getId()) {
            case 2131755655:
                MoveTimelapseUtil.setRockerFocalLengthTureOrFalse(true);
                break;
        }
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        switch (seekBar.getId()) {
            case 2131755655:
                CameraUtils.setCamLengthProgress(seekBar.getProgress());
                MoveTimelapseUtil.setRockerFocalLengthTureOrFalse(false);
                break;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755712:
                FVMainActivity fvMainActivity = (FVMainActivity) this.mContext;
                FVBottomBarFragment bottomBarFragment = (FVBottomBarFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("bottomFragment");
                boolean markRunning = bottomBarFragment.isMarkRunning();
                if (markRunning) {
                    EventBusUtil.sendEvent(new Event(131));
                } else {
                    showMarkPointChangeSettingPop();
                }
                break;
            case 2131755715:
                Util.sendIntEventMessge(107749);
                break;
            case 2131755720:
                FVMainActivity fvMainActivityV = (FVMainActivity) this.mContext;
                FVBottomBarFragment bottomBarFragmentV = (FVBottomBarFragment) fvMainActivityV.getSupportFragmentManager().findFragmentByTag("bottomFragment");
                boolean markRunningV = bottomBarFragmentV.isMarkRunning();
                if (markRunningV) {
                    EventBusUtil.sendEvent(new Event(131));
                } else {
                    showMarkPointChangeSettingPop();
                }
                break;
            case 2131755723:
                Util.sendIntEventMessge(107749);
                break;
            case 2131755749:
                String text = getString(2131296521) + CameraUtils.getFullCameraErrorCode();
                Toast.makeText(this.mContext, text, 0).show();
                cancelFullShot();
                break;
        }
    }

    private void showMarkPointChangeSettingPop() {
        Point deviceSize = Util.getDeviceSize(this.mContext);
        int height = deviceSize.y - Util.dip2px(this.mContext, 10.0f);
        FVMarkPointChangeSettingPop markPointChangeSettingPop = new FVMarkPointChangeSettingPop();
        markPointChangeSettingPop.init(this.mContext, this.iv_mark_setting_menu);
        PopupWindow pop2 = new PopupWindow(markPointChangeSettingPop.getView(), height, height);
        pop2.setBackgroundDrawable(new ColorDrawable(0));
        pop2.setAnimationStyle(2131427748);
        pop2.setOutsideTouchable(false);
        markPointChangeSettingPop.setPop(pop2, markPointChangeSettingPop);
        pop2.showAtLocation(this.iv_mark_setting_menu, 17, 17, 17);
        SPUtils.put(this.mContext, "pop_show_outside_click_interceptor", true);
    }

    @Override // android.support.v4.app.Fragment
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        this.requestObject.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Util.sendIntEventMessge(107212);
        if (this.customSurfaceView != null) {
            this.fragment_content_two_ll.removeView(this.customSurfaceView);
        }
        if (this.viewScale != null) {
            this.content_layout_scale.removeView(this.viewScale);
        }
        if (this.viewParameterDisplay != null) {
            this.content_layout_parameter_display.removeView(this.viewParameterDisplay);
        }
        if (this.handler != null) {
            this.handler.removeCallbacksAndMessages(null);
        }
        if (this.myHandler != null) {
            this.myHandler.removeCallbacksAndMessages(null);
        }
        if (this.expoHandler != null) {
            this.expoHandler.removeCallbacksAndMessages(null);
        }
        if (this.myMixHandler != null) {
            this.myMixHandler.removeCallbacksAndMessages(null);
        }
        if (this.mRotateHandler != null) {
            this.mRotateHandler.removeCallbacksAndMessages(null);
        }
        if (this.cameraManager != null) {
            this.cameraManager.destroy();
        }
        if (this.cameraZoomThread != null && this.cameraZoomThread.isAlive()) {
            this.cameraZoomThread.interrupt();
        }
        if (this.cameraZoomExpoThread != null && this.cameraZoomExpoThread.isAlive()) {
            this.cameraZoomExpoThread.interrupt();
        }
        if (this.mMyRecordingCountDownTimer != null) {
            this.mMyRecordingCountDownTimer.cancel();
        }
        EventBus.getDefault().unregister(this);
        ButterKnife.unbind(this);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVContentFragment$67 */
    class HandlerC082667 extends Handler {
        HandlerC082667() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            ViseLog.m1222e("linear_timer rotate: " + String.valueOf(msg.what));
            RelativeLayout.LayoutParams lp = (RelativeLayout.LayoutParams) FVContentFragment.this.linear_timer.getLayoutParams();
            switch (msg.what) {
                case 0:
                    FVContentFragment.this.setLinearTimerPosition(12, 14, lp);
                    if (FVContentFragment.this.mStartAngle == -270) {
                        FVContentFragment.this.rotateView(-360, FVContentFragment.this.linear_timer);
                    } else {
                        FVContentFragment.this.rotateView(0, FVContentFragment.this.linear_timer);
                    }
                    break;
                case 90:
                    FVContentFragment.this.setLinearTimerPosition(11, 15, lp);
                    if (FVContentFragment.this.mStartAngle == -360) {
                        FVContentFragment.this.mStartAngle = 0;
                    }
                    FVContentFragment.this.rotateView(-90, FVContentFragment.this.linear_timer);
                    break;
                case 180:
                    FVContentFragment.this.setLinearTimerPosition(10, 14, lp);
                    FVContentFragment.this.rotateView(-180, FVContentFragment.this.linear_timer);
                    break;
                case 270:
                    FVContentFragment.this.setLinearTimerPosition(9, 15, lp);
                    FVContentFragment.this.linear_timer.setLayoutParams(lp);
                    if (FVContentFragment.this.mStartAngle == 0) {
                        FVContentFragment.this.mStartAngle = -360;
                    }
                    FVContentFragment.this.rotateView(-270, FVContentFragment.this.linear_timer);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLinearTimerPosition(int alignParentDirection, int centerDirection, RelativeLayout.LayoutParams lp) {
        lp.removeRule(9);
        lp.removeRule(10);
        lp.removeRule(11);
        lp.removeRule(12);
        lp.addRule(alignParentDirection);
        lp.addRule(centerDirection);
        this.linear_timer.setLayoutParams(lp);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ViseLog.m1222e("ContentFragment OnDestroy");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeWirelessChargeOn(boolean isOpen) {
        if (!isOpen) {
            if (getWirelessChargingState()) {
                BleByteUtil.setPTZParameters((byte) 24, (byte) 0);
                BlePtzParasConstant.isTempCloseWirelessCharge = true;
                return;
            }
            return;
        }
        if (BlePtzParasConstant.isTempCloseWirelessCharge) {
            BleByteUtil.setPTZParameters((byte) 24, (byte) 1);
            BlePtzParasConstant.isTempCloseWirelessCharge = false;
        }
    }

    private boolean getWirelessChargingState() {
        return BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH == 1;
    }
}
