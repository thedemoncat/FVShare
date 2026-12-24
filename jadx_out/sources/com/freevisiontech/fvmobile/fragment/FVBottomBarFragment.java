package com.freevisiontech.fvmobile.fragment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.hardware.Camera;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Range;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.cameralib.Size;
import com.freevisiontech.cameralib.impl.Camera2.Camera2Manager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVCameraFileTwoActivity;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.bean.MarkPointChangeSmoothBean;
import com.freevisiontech.fvmobile.utility.BackgroundMusic;
import com.freevisiontech.fvmobile.utility.BluetoothHeadsetUtil;
import com.freevisiontech.fvmobile.utility.CameraExclusiveUtils;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Constants;
import com.freevisiontech.fvmobile.utility.FileUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.BleUtil;
import com.freevisiontech.fvmobile.utils.CameraFirstPhotoPaths;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.widget.FVBeautyPop;
import com.freevisiontech.fvmobile.widget.FVFlashPop;
import com.freevisiontech.fvmobile.widget.FVLookAllSceneryPhotoDialog;
import com.freevisiontech.fvmobile.widget.FVMainForSearchBluetooth;
import com.freevisiontech.fvmobile.widget.FVPhotoModeCommonShortcutPop;
import com.freevisiontech.utils.ScreenOrientationUtil;
import com.makeramen.roundedimageview.RoundedImageView;
import com.vise.log.ViseLog;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.opencv.android.LoadOpenCV;

/* JADX INFO: loaded from: classes33.dex */
public class FVBottomBarFragment extends Fragment implements View.OnClickListener {
    public static final int BUTTOM_BAR_IMAGE_SMALL_SHOW = 34;
    private static final int CLOSE_FOLLOW_MODE_TIMEOUT = 9994;
    private static final int DELAYED_TAKE_PHOTO = 9989;
    private static final int DIAPOSE_PICTURE = 9990;
    private static final int EXPOSURE_OF_CAMERA_END = 10000;
    public static final int HITCH_COCK_ROOM_AND_MF_RESTART_ONE = 367;
    public static final int HITCH_COCK_ROOM_AND_MF_RESTART_TWO = 368;
    private static final int LENS_TENSILE_OF_CAMERA_END = 10001;
    public static final int MARK_POINT_MF_A_TO_B = 369;
    public static final int MARK_POINT_MF_B_TO_A = 370;
    public static final int MOVE_OR_TIMELAPSE = 20;
    private static final int PANORAMA_MODE_OVER_TIMEOUT = 9997;
    private static final int PANORAMA_MODE_START_TIMEOUT = 9999;
    private static final int PANORAMA_MODE_STEP_TIMEOUT = 9998;
    private static final int PANORAMA_TAKE_PICTRUE_TIMEOUT = 9996;
    public static final int Rotation_0 = 0;
    public static final int Rotation_180 = 180;
    public static final int Rotation_270 = 270;
    public static final int Rotation_90 = 90;
    public static final int SET_LAYOUT_VIDEO_STARTING_VOLUME_GONE = 37;
    public static final int SET_LAYOUT_VIDEO_STARTING_VOLUME_VISIBLE = 36;
    public static final int SET_TAKE_PHOTO_CAN_OK = 35;
    private static final int START_FOLLOW_MODE_TIMEOUT = 9995;
    public static final String TAG = "BottomFragment";
    public static final int TAKE_PHOTO = 31;
    public static final int TAKE_PHOTO_NEW = 32;
    public static final int VIDEO_BTN_RECOVER_CLICKABLE = 10;
    private OrientationBroad broad;

    @Bind({2131755644})
    ImageView btnBleConnect;

    @Bind({2131755642})
    ImageView btnCommonPop;

    @Bind({2131755634})
    ImageView btnFlashSwitch;

    @Bind({2131755637})
    ImageView btnFollow;

    @Bind({2131755638})
    RoundedImageView btnIconShow;

    @Bind({2131755635})
    ImageView btnLensSwitch;

    @Bind({2131755643})
    ImageView btnOpenBeauty;

    @Bind({2131755631})
    LinearLayout btnPhotoMode;

    @Bind({2131755636})
    ImageButton btnPhotoVideo;

    @Bind({2131755633})
    LinearLayout btnVideoMode;

    @Bind({2131755645})
    ImageView btn_camera_hand_model_shortcut;

    @Bind({2131755649})
    ImageView btn_flash_switch_status;

    @Bind({2131755648})
    ImageView btn_follow_status;

    @Bind({2131755647})
    ImageView btn_video_starting_volume;
    private CameraHitchCockZoomThread cameraHitchCockZoomThread;
    private FVCameraManager cameraManager;
    private int deltaFM210;
    private int deltaNum;

    @Bind({2131755640})
    RelativeLayout fragment_buttom_bar_photo_check;

    @Bind({2131755641})
    RelativeLayout fragment_buttom_bar_video_check;
    private FVBeautyPop fvBeautyPop;
    private PopupWindow fvBeautyPopWindow;
    private boolean hasGotoFile;
    private int heightPingMu;
    private int lastDeltaNum;

    @Bind({2131755650})
    LinearLayout llBottomShadow;

    @Bind({2131755630})
    LinearLayout llLayout;

    @Bind({2131755646})
    LinearLayout ll_layout_video_starting_volume;
    private FVLookAllSceneryPhotoDialog lookSceneryPhotoDialog;
    private Context mContext;
    private MyCountDownTimer mMyCountDownTimer;
    private LoadingView mProgressDialog;
    private MarkPointChangeSmoothBean markPointChangeSmoothBean;
    private List markPointSmoothList;
    private int markPointSmoothPosition;
    private double mfProRealTimeValueEnd210;
    private int mfProRealTimeValueEnd210Old;
    private double mfProRealTimeValueStart210;
    private int mfProScaleForlevel210;
    private Handler myHitchCockHandler;
    private String panoramaPath;
    private PopupWindow popupWindow;
    private PopupWindow popupWindowFollow;
    private LoadingView progressDialog;
    private List<Integer> queue;
    private List<Integer> queueExposure;
    private int queueForlevel;
    private List<Integer> queueHandModel;
    private int queueHandModelPosition;
    private int queuePosition;
    private int queuePositionExposure;
    private int queueScaleForlevel;
    private List<Long> queueTime;
    private List<Long> queueTimeExposure;
    private Rect rect;
    private int scaleForExposurePosition;
    private int scaleForlevelPosition;
    private SeekThreed seekThreed;
    private SeekZoomThreed210 seekZoomThreed210;
    private MediaPlayer shootMP;
    private double startMarkPointAMF;
    private double startMarkPointBMF;
    private double startMarkPointMFHalfSecondValue;
    private double startRealTimeMF;
    private double startRealTimeWT;
    private String systemModel;
    private int timeNums;
    private int timeNumsExposure;
    private int timeWTOld;
    private int widthPingMu;
    private double wtProRealTimeValueEnd210;
    private double wtProRealTimeValueEnd300;
    private double wtProRealTimeValueStart210;
    private double wtProRealTimeValueStart300;
    private int wtProScaleForlevel210;
    private int wtProScaleForlevel300;
    private float yK1;
    private float yK1Exposure;

    /* JADX INFO: renamed from: zK */
    private float f85zK;
    private float zKExposure;
    private boolean isPhotoMode = true;
    private int mStartAngle = 0;
    private boolean connected = false;
    private int takedPictrueCount = 0;
    private int requreTakePictrueCount = 0;
    private int startFailCount = 0;
    private int overFailCount = 0;
    private boolean isPanoramaing = false;
    private boolean isFollowMode = false;
    private ArrayList<String> list = new ArrayList<>();
    private boolean isNeedEnterNextStep = false;
    private boolean startLongExposure = true;
    private boolean beautyOpen = false;
    private boolean longExposureOpen = false;
    private boolean FullShotOpen = false;
    private boolean delayPhotoOpen = false;
    private int commonType = -1;
    private boolean isResume = false;
    private Boolean startSeekThread = false;
    private Boolean startSeekThread300 = false;
    private Boolean startSeekThreadNew300 = false;
    private Boolean startSeekThread210 = false;
    private Boolean startSeekThreadHandModel210 = false;
    private Boolean startSeekThreadNew210 = false;
    private Boolean startSeekThreadExposure = false;
    private Boolean startSeekThreadExposure300 = false;
    private Boolean startSeekThreadMF210 = false;
    private Boolean startHitchCockVideo = false;
    private Boolean startMarkPointMfAToB = false;
    private Boolean startMarkPointMfBToA = false;
    private Boolean startMarkPointMfChangeTimeHalfSecondBoo = false;
    private Boolean startMarkPointAToB = true;
    private Boolean startHitchCockVideoWT = true;
    private Boolean startHitchCockVideoMF = true;
    private float scaleForlevelNew = 0.0f;
    private Boolean takePhotoCanOk = true;
    private Handler mHandler = new HandlerC07381();
    private int[] videoStartingVolume = {2130903348, 2130903345, 2130903347, 2130903346, 2130903344, 2130903343};
    long sleepMillis = 100;
    private final int HANDLERWHITE = 11;
    private Handler handlerWhiteBalance = new HandlerC074819();
    private boolean isBeautyShowed = false;

    static /* synthetic */ int access$1208(FVBottomBarFragment x0) {
        int i = x0.overFailCount;
        x0.overFailCount = i + 1;
        return i;
    }

    static /* synthetic */ int access$4008(FVBottomBarFragment x0) {
        int i = x0.scaleForlevelPosition;
        x0.scaleForlevelPosition = i + 1;
        return i;
    }

    static /* synthetic */ int access$5008(FVBottomBarFragment x0) {
        int i = x0.scaleForExposurePosition;
        x0.scaleForExposurePosition = i + 1;
        return i;
    }

    static /* synthetic */ int access$508(FVBottomBarFragment x0) {
        int i = x0.startFailCount;
        x0.startFailCount = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1 */
    class HandlerC07381 extends Handler {
        HandlerC07381() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Size picsize;
            Size picsize1;
            switch (msg.what) {
                case 0:
                    if (FVBottomBarFragment.this.mStartAngle == -270) {
                        if (FVBottomBarFragment.this.btn_video_starting_volume.getVisibility() == 0) {
                            FVBottomBarFragment.this.rotateView(-360, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut, FVBottomBarFragment.this.btn_video_starting_volume);
                        } else {
                            FVBottomBarFragment.this.rotateView(-360, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut);
                        }
                    } else if (FVBottomBarFragment.this.btn_video_starting_volume.getVisibility() == 0) {
                        FVBottomBarFragment.this.rotateView(0, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut, FVBottomBarFragment.this.btn_video_starting_volume);
                    } else {
                        FVBottomBarFragment.this.rotateView(0, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut);
                    }
                    break;
                case 10:
                    FVBottomBarFragment.this.setBtnPhotoVideoEnable(true);
                    break;
                case 20:
                    if (FVBottomBarFragment.this.cameraManager != null && FVBottomBarFragment.this.cameraManager.isMediaRecording() && CameraUtils.isMoveOrDelayTimeLapseIng()) {
                        FVBottomBarFragment.this.cameraManager.stopMediaRecord();
                        CameraUtils.setTimelapseIng(false);
                        FVBottomBarFragment.this.startHitchCockVideo = false;
                        if (!Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING) {
                            if (FVBottomBarFragment.this.connected) {
                                BleByteUtil.setPTZParameters((byte) 45, (byte) 0);
                            }
                        } else {
                            Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING = false;
                            if (FVBottomBarFragment.this.connected) {
                                MoveTimelapseUtil.getInstance().cancelShoot();
                            }
                            MoveTimelapseUtil.getInstance().detroy();
                            CameraUtils.setMoveTimelapseRecording(false);
                        }
                        CameraUtils.setMoveOrDelayTimeLapsePath(null);
                        CameraUtils.setMoveOrDelayTimeLapseIng(false);
                        CameraUtils.setMoveOrDelayTimeLapseCurrentTime(0L);
                        CameraUtils.setMoveOrDelayTimeLapseShutter(0.0f);
                        break;
                    }
                    break;
                case 31:
                    boolean interceptor = ((Boolean) SPUtils.get(FVBottomBarFragment.this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                    if (interceptor) {
                        Size picsize2 = new Size(1280, 720);
                        int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
                        if (orientation1 == 0 || orientation1 == 180) {
                            FVBottomBarFragment.this.cameraManager.takePhoto(picsize2.getWidth(), picsize2.getHeight());
                        } else {
                            FVBottomBarFragment.this.cameraManager.takePhoto(picsize2.getHeight(), picsize2.getWidth());
                        }
                        FVBottomBarFragment.this.shootSound();
                    } else {
                        int fullMode = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "full_shot", 10024)).intValue();
                        if (fullMode != 10028) {
                            picsize1 = FVBottomBarFragment.this.cameraManager.getRecommendPictureSize();
                        } else {
                            picsize1 = new Size(1280, 720);
                        }
                        if (fullMode != 10024) {
                            if (FVBottomBarFragment.this.list.size() == 0) {
                                Util.sendIntEventMessge(107201);
                                int panama_photo_focus_lock_yes_or_no2 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "panama_photo_focus_lock_yes_or_no", 107080)).intValue();
                                if (panama_photo_focus_lock_yes_or_no2 == 107080) {
                                    if (FVBottomBarFragment.this.cameraManager.getCameraManagerType() == 1) {
                                        new Handler().postDelayed(new AnonymousClass1(picsize1), 3000L);
                                    } else {
                                        new Handler().postDelayed(new AnonymousClass2(picsize1), 3000L);
                                    }
                                } else {
                                    new Handler().postDelayed(new AnonymousClass3(picsize1), 3000L);
                                }
                            } else {
                                int panama_photo_focus_lock_yes_or_no = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "panama_photo_focus_lock_yes_or_no", 107080)).intValue();
                                if (panama_photo_focus_lock_yes_or_no != 107080) {
                                    if (FVBottomBarFragment.this.cameraManager.getCameraManagerType() == 1) {
                                        new Handler().postDelayed(new AnonymousClass5(picsize1), 3000L);
                                    } else {
                                        new Handler().postDelayed(new AnonymousClass6(picsize1), 3000L);
                                    }
                                } else {
                                    new Handler().postDelayed(new AnonymousClass4(picsize1), 500L);
                                }
                            }
                        } else {
                            int orientation2 = ScreenOrientationUtil.getInstance().getOrientation();
                            if (orientation2 == 0 || orientation2 == 180) {
                                FVBottomBarFragment.this.cameraManager.takePhoto(picsize1.getWidth(), picsize1.getHeight());
                            } else {
                                FVBottomBarFragment.this.cameraManager.takePhoto(picsize1.getHeight(), picsize1.getWidth());
                            }
                            FVBottomBarFragment.this.shootSound();
                        }
                    }
                    break;
                case 32:
                    String maxSize = String.valueOf(FVBottomBarFragment.this.cameraManager.getMaxSupportedPictureSize());
                    CameraUtils.setMaxSupPictureSize(maxSize);
                    String recSize = String.valueOf(FVBottomBarFragment.this.cameraManager.getRecommendPictureSize());
                    CameraUtils.setReComPictureSize(recSize);
                    int lensMode2 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode2 == 10101) {
                        picsize = CameraUtils.getMaxSupOrReComPictureFrontSize() == 0 ? FVBottomBarFragment.this.cameraManager.getRecommendPictureSize() : FVBottomBarFragment.this.cameraManager.getMaxSupportedPictureSize();
                    } else {
                        picsize = CameraUtils.getMaxSupOrReComPictureSize() == 0 ? FVBottomBarFragment.this.cameraManager.getRecommendPictureSize() : FVBottomBarFragment.this.cameraManager.getMaxSupportedPictureSize();
                    }
                    int orientation = ScreenOrientationUtil.getInstance().getOrientation();
                    if (orientation == 0 || orientation == 180) {
                        FVBottomBarFragment.this.cameraManager.takePhoto(picsize.getWidth(), picsize.getHeight());
                    } else {
                        FVBottomBarFragment.this.cameraManager.takePhoto(picsize.getHeight(), picsize.getWidth());
                    }
                    FVBottomBarFragment.this.shootSound();
                    break;
                case 34:
                    List<String> imagePathFromSD = CameraFirstPhotoPaths.getImagePathFromSD(FVBottomBarFragment.this.mContext);
                    if (imagePathFromSD != null && imagePathFromSD.size() > 0) {
                        String parentPath = Util.getParentPath(FVBottomBarFragment.this.mContext);
                        String str1 = parentPath + "IMG" + imagePathFromSD.get(0) + ".jpg";
                        String str2 = parentPath + "VID" + imagePathFromSD.get(0) + ".mp4";
                        String str3 = parentPath + "VID" + imagePathFromSD.get(0) + "bianji.mp4";
                        String str4 = parentPath + "IMG" + imagePathFromSD.get(0) + "bianji.jpg";
                        String str5 = parentPath + "IMG" + imagePathFromSD.get(0) + "mosaic.jpg";
                        String str6 = parentPath + "VID" + imagePathFromSD.get(0) + "yidong.mp4";
                        String str7 = parentPath + "IMG" + imagePathFromSD.get(0) + "yidong.mp4";
                        String str8 = parentPath + "VID" + imagePathFromSD.get(0) + "TimeLapse.mp4";
                        String str9 = parentPath + "VID" + imagePathFromSD.get(0) + "Edit.mp4";
                        String str10 = parentPath + "IMG" + imagePathFromSD.get(0) + "TimeLapse.mp4";
                        String str11 = parentPath + "IMG" + imagePathFromSD.get(0) + "Edit.mp4";
                        File file1 = new File(str1);
                        File file2 = new File(str2);
                        File file3 = new File(str3);
                        File file4 = new File(str4);
                        File file5 = new File(str5);
                        File file6 = new File(str6);
                        File file7 = new File(str7);
                        File file8 = new File(str8);
                        File file9 = new File(str9);
                        File file10 = new File(str10);
                        File file11 = new File(str11);
                        if (file1.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str1).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file2.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str2).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file3.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str3).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file4.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str4).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file5.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str5).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file6.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str6).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file7.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str7).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file8.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str8).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file9.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str9).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file10.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str10).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else if (file11.exists()) {
                            if (FVBottomBarFragment.this.mContext != null && FVBottomBarFragment.this.btnIconShow != null) {
                                Glide.with(FVBottomBarFragment.this.mContext).load(str11).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                                break;
                            }
                        } else {
                            FVBottomBarFragment.this.btnIconShow.setImageResource(2130903234);
                            break;
                        }
                    } else {
                        if (FVBottomBarFragment.this.btnIconShow != null) {
                            FVBottomBarFragment.this.btnIconShow.setImageResource(2130903234);
                        }
                        break;
                    }
                    break;
                case 35:
                    FVBottomBarFragment.this.takePhotoCanOk = true;
                    break;
                case 36:
                    if (FVBottomBarFragment.this.ll_layout_video_starting_volume != null && FVBottomBarFragment.this.ll_layout_video_starting_volume.getVisibility() == 8) {
                        FVBottomBarFragment.this.ll_layout_video_starting_volume.setVisibility(0);
                    }
                    if (FVBottomBarFragment.this.btn_video_starting_volume != null) {
                        int cur = ((Integer) msg.obj).intValue();
                        FVBottomBarFragment.this.btn_video_starting_volume.setImageResource(FVBottomBarFragment.this.videoStartingVolume[cur]);
                    }
                    break;
                case 37:
                    if (FVBottomBarFragment.this.ll_layout_video_starting_volume != null && FVBottomBarFragment.this.ll_layout_video_starting_volume.getVisibility() == 0) {
                        FVBottomBarFragment.this.ll_layout_video_starting_volume.setVisibility(8);
                        break;
                    }
                    break;
                case 90:
                    if (FVBottomBarFragment.this.mStartAngle == -360) {
                        FVBottomBarFragment.this.mStartAngle = 0;
                    }
                    if (FVBottomBarFragment.this.btn_video_starting_volume.getVisibility() == 0) {
                        FVBottomBarFragment.this.rotateView(-90, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut, FVBottomBarFragment.this.btn_video_starting_volume);
                    } else {
                        FVBottomBarFragment.this.rotateView(-90, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut);
                    }
                    break;
                case 180:
                    if (FVBottomBarFragment.this.btn_video_starting_volume.getVisibility() == 0) {
                        FVBottomBarFragment.this.rotateView(-180, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut, FVBottomBarFragment.this.btn_video_starting_volume);
                    } else {
                        FVBottomBarFragment.this.rotateView(-180, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut);
                    }
                    break;
                case 270:
                    if (FVBottomBarFragment.this.mStartAngle == 0) {
                        FVBottomBarFragment.this.mStartAngle = -360;
                    }
                    if (FVBottomBarFragment.this.btn_video_starting_volume.getVisibility() == 0) {
                        FVBottomBarFragment.this.rotateView(-270, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut, FVBottomBarFragment.this.btn_video_starting_volume);
                    } else {
                        FVBottomBarFragment.this.rotateView(-270, FVBottomBarFragment.this.btnFlashSwitch, FVBottomBarFragment.this.btnLensSwitch, FVBottomBarFragment.this.btnFollow, FVBottomBarFragment.this.btnIconShow, FVBottomBarFragment.this.btnBleConnect, FVBottomBarFragment.this.btnCommonPop, FVBottomBarFragment.this.btnOpenBeauty, FVBottomBarFragment.this.btn_camera_hand_model_shortcut);
                    }
                    break;
                case 350:
                    float progress = ((Float) msg.obj).floatValue();
                    FVBottomBarFragment.this.cameraManager.setZoom(progress);
                    break;
                case 367:
                    FVBottomBarFragment.this.cameraManager.setZoom(1.0f);
                    break;
                case 368:
                    FVBottomBarFragment.this.cameraManager.setZoom(1.0f);
                    if (FVBottomBarFragment.this.cameraManager.isMaunalFocus()) {
                        FVBottomBarFragment.this.cameraManager.enableMFMode(false);
                    }
                    FVBottomBarFragment.this.cameraManager.enableManualMode(false);
                    break;
                case 369:
                    if (!FVBottomBarFragment.this.startMarkPointMfAToB.booleanValue()) {
                        float markPointMfB2 = CameraUtils.getLlMarkPointMfB();
                        float markPointMfA2 = CameraUtils.getLlMarkPointMfA();
                        if (markPointMfA2 <= markPointMfB2) {
                        }
                        new Handler().postDelayed(new AnonymousClass7(), 5L);
                    }
                    break;
                case 370:
                    if (!FVBottomBarFragment.this.startMarkPointMfBToA.booleanValue()) {
                        float markPointMfB3 = CameraUtils.getLlMarkPointMfB();
                        CameraUtils.getLlMarkPointMfA();
                        if (markPointMfB3 <= markPointMfB3) {
                        }
                        new Handler().postDelayed(new AnonymousClass8(), 5L);
                    }
                    break;
                case 9989:
                    if (FVBottomBarFragment.this.isNeedEnterNextStep) {
                        FVBottomBarFragment.this.takePhoto();
                        if (FVBottomBarFragment.this.mHandler != null) {
                            if (FVBottomBarFragment.this.mHandler != null) {
                                while (FVBottomBarFragment.this.mHandler.hasMessages(9996)) {
                                    FVBottomBarFragment.this.mHandler.removeMessages(9996);
                                }
                            }
                            if (FVBottomBarFragment.this.takedPictrueCount == 0) {
                                FVBottomBarFragment.this.mHandler.sendEmptyMessageDelayed(9996, 8500L);
                            } else {
                                FVBottomBarFragment.this.mHandler.sendEmptyMessageDelayed(9996, 8500L);
                            }
                        }
                    }
                    break;
                case 9990:
                    if (FVBottomBarFragment.this.isNeedEnterNextStep) {
                        FVBottomBarFragment.this.sinleTask();
                    }
                    break;
                case 9994:
                    ViseLog.m1222e("蓝牙通讯异常,关闭跟踪模式失败");
                    break;
                case 9995:
                    ViseLog.m1222e("蓝牙通讯异常,开启跟踪模式失败");
                    Toast.makeText(FVBottomBarFragment.this.getActivity(), 2131296490, 0).show();
                    FVBottomBarFragment.this.btnFollow.setImageResource(2130903226);
                    if (!CameraUtils.getBooRecordStarted()) {
                        FVBottomBarFragment.this.btnLensSwitch.setVisibility(0);
                    }
                    FVBottomBarFragment.this.setCameraHandModelUIVisibleOrGone(false);
                    break;
                case 9996:
                    ViseLog.m1222e("全景拍照通讯超时");
                    FVBottomBarFragment.this.takedPictrueCount = 0;
                    FVBottomBarFragment.this.requreTakePictrueCount = 0;
                    FVBottomBarFragment.this.list.clear();
                    Util.sendIntEventMessge(10042, "2");
                    if (FVBottomBarFragment.this.connected && FVBottomBarFragment.this.isNeedEnterNextStep) {
                        FVBottomBarFragment.this.isNeedEnterNextStep = false;
                        CameraUtils.setFullCameraErrorCode("10");
                        BleByteUtil.setPanoramaCount((byte) 36, (byte) 1);
                        if (FVBottomBarFragment.this.mHandler != null) {
                            while (FVBottomBarFragment.this.mHandler.hasMessages(9997)) {
                                FVBottomBarFragment.this.mHandler.removeMessages(9997);
                            }
                        }
                        FVBottomBarFragment.this.mHandler.sendEmptyMessageDelayed(9997, 8000L);
                    }
                    String text = FVBottomBarFragment.this.getString(2131296521) + CameraUtils.getFullCameraErrorCode();
                    Toast.makeText(FVBottomBarFragment.this.mContext, text, 0).show();
                    break;
                case 9997:
                    ViseLog.m1222e("全景结束通讯超时");
                    FVBottomBarFragment.access$1208(FVBottomBarFragment.this);
                    if (FVBottomBarFragment.this.overFailCount < 3) {
                        if (!FVBottomBarFragment.this.connected) {
                            FVBottomBarFragment.this.takedPictrueCount = 0;
                            FVBottomBarFragment.this.list.clear();
                        } else {
                            BleByteUtil.setPanoramaCount((byte) 36, (byte) 1);
                            if (FVBottomBarFragment.this.mHandler != null) {
                                while (FVBottomBarFragment.this.mHandler.hasMessages(9997)) {
                                    FVBottomBarFragment.this.mHandler.removeMessages(9997);
                                }
                            }
                            FVBottomBarFragment.this.mHandler.sendEmptyMessageDelayed(9997, 8000L);
                        }
                    } else {
                        FVBottomBarFragment.this.overFailCount = 0;
                        FVBottomBarFragment.this.isNeedEnterNextStep = false;
                        CameraUtils.setFullCameraErrorCode("9");
                        FVBottomBarFragment.this.takedPictrueCount = 0;
                        FVBottomBarFragment.this.requreTakePictrueCount = 0;
                        FVBottomBarFragment.this.list.clear();
                        Util.sendIntEventMessge(10042, "2");
                    }
                    break;
                case 9998:
                    ViseLog.m1222e("全景云台位移超时");
                    FVBottomBarFragment.this.takedPictrueCount = 0;
                    FVBottomBarFragment.this.requreTakePictrueCount = 0;
                    FVBottomBarFragment.this.list.clear();
                    Util.sendIntEventMessge(10042, "2");
                    if (FVBottomBarFragment.this.connected && FVBottomBarFragment.this.isNeedEnterNextStep) {
                        FVBottomBarFragment.this.isNeedEnterNextStep = false;
                        CameraUtils.setFullCameraErrorCode("8");
                        BleByteUtil.setPanoramaCount((byte) 36, (byte) 1);
                        if (FVBottomBarFragment.this.mHandler != null) {
                            while (FVBottomBarFragment.this.mHandler.hasMessages(9997)) {
                                FVBottomBarFragment.this.mHandler.removeMessages(9997);
                            }
                        }
                        FVBottomBarFragment.this.mHandler.sendEmptyMessageDelayed(9997, 8000L);
                        break;
                    }
                    break;
                case 9999:
                    ViseLog.m1222e("全景初始化超时");
                    FVBottomBarFragment.access$508(FVBottomBarFragment.this);
                    if (FVBottomBarFragment.this.startFailCount < 3) {
                        if (FVBottomBarFragment.this.requreTakePictrueCount == 5) {
                            if (FVBottomBarFragment.this.connected) {
                                FVBottomBarFragment.this.sendPanormaStart(1);
                            }
                            break;
                        } else if (FVBottomBarFragment.this.requreTakePictrueCount == 7) {
                            if (FVBottomBarFragment.this.connected) {
                                FVBottomBarFragment.this.sendPanormaStart(2);
                            }
                            break;
                        } else if (FVBottomBarFragment.this.requreTakePictrueCount == 9) {
                            if (FVBottomBarFragment.this.connected) {
                                FVBottomBarFragment.this.sendPanormaStart(3);
                            }
                            break;
                        } else if (FVBottomBarFragment.this.requreTakePictrueCount == 15 && FVBottomBarFragment.this.connected) {
                            FVBottomBarFragment.this.sendPanormaStart(4);
                            break;
                        }
                    } else {
                        FVBottomBarFragment.this.startFailCount = 0;
                        Log.e("BottomFragment", "handleMessage: 全景通讯初始化超时");
                        FVBottomBarFragment.this.isNeedEnterNextStep = false;
                        CameraUtils.setFullCameraErrorCode("7");
                        if (FVBottomBarFragment.this.connected) {
                            BleByteUtil.setPanoramaCount((byte) 36, (byte) 1);
                            if (FVBottomBarFragment.this.mHandler != null) {
                                while (FVBottomBarFragment.this.mHandler.hasMessages(9997)) {
                                    FVBottomBarFragment.this.mHandler.removeMessages(9997);
                                }
                            }
                            FVBottomBarFragment.this.mHandler.sendEmptyMessageDelayed(9997, 8000L);
                        }
                        Util.sendIntEventMessge(10042, "2");
                        break;
                    }
                    break;
                case 10000:
                    Util.sendIntEventMessge(106511);
                    break;
                case 10001:
                    Util.sendIntEventMessge(106502);
                    break;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            final /* synthetic */ Size val$picsize1;

            AnonymousClass1(Size size) {
                this.val$picsize1 = size;
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$1$1, reason: invalid class name and collision with other inner class name */
            class C18561 implements Camera.AutoFocusCallback {
                C18561() {
                }

                /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$1$1$1, reason: invalid class name and collision with other inner class name */
                class RunnableC18571 implements Runnable {
                    RunnableC18571() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
                        if (orientation1 == 0 || orientation1 == 180) {
                            FVBottomBarFragment.this.cameraManager.takePhoto(AnonymousClass1.this.val$picsize1.getWidth(), AnonymousClass1.this.val$picsize1.getHeight());
                        } else {
                            FVBottomBarFragment.this.cameraManager.takePhoto(AnonymousClass1.this.val$picsize1.getHeight(), AnonymousClass1.this.val$picsize1.getWidth());
                        }
                        FVBottomBarFragment.this.shootSound();
                    }
                }

                @Override // android.hardware.Camera.AutoFocusCallback
                public void onAutoFocus(boolean success, Camera camera) {
                    new Handler().postDelayed(new RunnableC18571(), 500L);
                }
            }

            @Override // java.lang.Runnable
            public void run() {
                if (FVBottomBarFragment.this.cameraManager.isSupportAutoFocus()) {
                    FVBottomBarFragment.this.cameraManager.lockFocus(new C18561());
                    return;
                }
                int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
                if (orientation1 == 0 || orientation1 == 180) {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getWidth(), this.val$picsize1.getHeight());
                } else {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getHeight(), this.val$picsize1.getWidth());
                }
                FVBottomBarFragment.this.shootSound();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ Size val$picsize1;

            AnonymousClass2(Size size) {
                this.val$picsize1 = size;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean boo = FVBottomBarFragment.this.cameraManager.isSupportAutoFocus();
                if ("H8296".equals(FVBottomBarFragment.this.systemModel)) {
                    boo = false;
                }
                if (boo) {
                    Log.v("HTEST", "autoFocus locked  strat");
                    FVBottomBarFragment.this.cameraManager.lockFocus(new AnonymousClass1());
                    return;
                }
                int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
                if (orientation1 == 0 || orientation1 == 180) {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getWidth(), this.val$picsize1.getHeight());
                } else {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getHeight(), this.val$picsize1.getWidth());
                }
                FVBottomBarFragment.this.shootSound();
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$2$1, reason: invalid class name */
            class AnonymousClass1 implements Camera2Manager.AutoFocusListener {
                AnonymousClass1() {
                }

                /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$2$1$1, reason: invalid class name and collision with other inner class name */
                class RunnableC18581 implements Runnable {
                    RunnableC18581() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        Log.v("HTEST", "takeFullPhotoEvery");
                        int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
                        if (orientation1 == 0 || orientation1 == 180) {
                            FVBottomBarFragment.this.cameraManager.takePhoto(AnonymousClass2.this.val$picsize1.getWidth(), AnonymousClass2.this.val$picsize1.getHeight());
                        } else {
                            FVBottomBarFragment.this.cameraManager.takePhoto(AnonymousClass2.this.val$picsize1.getHeight(), AnonymousClass2.this.val$picsize1.getWidth());
                        }
                        FVBottomBarFragment.this.shootSound();
                    }
                }

                @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
                public void focusLocked() {
                    Log.v("HTEST", "autoFocus locked");
                    new Handler().postDelayed(new RunnableC18581(), 300L);
                }

                @Override // com.freevisiontech.cameralib.impl.Camera2.Camera2Manager.AutoFocusListener
                public void focusUnlocked() {
                    Log.v("TEST", "autoFocus unlocked");
                }
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            final /* synthetic */ Size val$picsize1;

            AnonymousClass3(Size size) {
                this.val$picsize1 = size;
            }

            @Override // java.lang.Runnable
            public void run() {
                int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
                if (orientation1 == 0 || orientation1 == 180) {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getWidth(), this.val$picsize1.getHeight());
                } else {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getHeight(), this.val$picsize1.getWidth());
                }
                FVBottomBarFragment.this.shootSound();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            final /* synthetic */ Size val$picsize1;

            AnonymousClass4(Size size) {
                this.val$picsize1 = size;
            }

            @Override // java.lang.Runnable
            public void run() {
                int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
                if (orientation1 == 0 || orientation1 == 180) {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getWidth(), this.val$picsize1.getHeight());
                } else {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getHeight(), this.val$picsize1.getWidth());
                }
                FVBottomBarFragment.this.shootSound();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$5, reason: invalid class name */
        class AnonymousClass5 implements Runnable {
            final /* synthetic */ Size val$picsize1;

            AnonymousClass5(Size size) {
                this.val$picsize1 = size;
            }

            @Override // java.lang.Runnable
            public void run() {
                int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
                if (orientation1 == 0 || orientation1 == 180) {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getWidth(), this.val$picsize1.getHeight());
                } else {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getHeight(), this.val$picsize1.getWidth());
                }
                FVBottomBarFragment.this.shootSound();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$6, reason: invalid class name */
        class AnonymousClass6 implements Runnable {
            final /* synthetic */ Size val$picsize1;

            AnonymousClass6(Size size) {
                this.val$picsize1 = size;
            }

            @Override // java.lang.Runnable
            public void run() {
                int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
                if (orientation1 == 0 || orientation1 == 180) {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getWidth(), this.val$picsize1.getHeight());
                } else {
                    FVBottomBarFragment.this.cameraManager.takePhoto(this.val$picsize1.getHeight(), this.val$picsize1.getWidth());
                }
                FVBottomBarFragment.this.shootSound();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$7, reason: invalid class name */
        class AnonymousClass7 implements Runnable {
            AnonymousClass7() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVBottomBarFragment.this.startMarkPointMfAToB = true;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$1$8, reason: invalid class name */
        class AnonymousClass8 implements Runnable {
            AnonymousClass8() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVBottomBarFragment.this.startMarkPointMfBToA = true;
            }
        }
    }

    class CameraHitchCockZoomThread extends Thread {
        CameraHitchCockZoomThread() {
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$CameraHitchCockZoomThread$1 */
        class HandlerC07621 extends Handler {
            HandlerC07621() {
            }

            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                switch (msg.what) {
                    case 310:
                        float progress = ((Float) msg.obj).floatValue();
                        if (FVBottomBarFragment.this.cameraManager.getCameraManagerType() != 1) {
                            if (progress <= 1.02f) {
                                progress = 1.0f;
                            }
                            FVBottomBarFragment.this.cameraManager.setZoom(progress);
                        } else {
                            Log.e("---------------", "---------- 5555  666 777  222 ------  progress:" + progress);
                            FVBottomBarFragment.this.sendToHandler(350, Float.valueOf(progress));
                        }
                        break;
                    case 320:
                        float proFocusDistance = ((Float) msg.obj).floatValue();
                        FVBottomBarFragment.this.cameraManager.setFocusDistance(proFocusDistance);
                        break;
                    case 334:
                        FVBottomBarFragment.this.sendToHandler(367, Float.valueOf(1.0f));
                        break;
                    case 335:
                        FVBottomBarFragment.this.sendToHandler(368, Float.valueOf(1.0f));
                        break;
                    case 337:
                        if (!FVBottomBarFragment.this.cameraManager.isMaunalFocus()) {
                            FVBottomBarFragment.this.cameraManager.enableMFMode(true);
                        }
                        float markFocusDistance = ((Float) msg.obj).floatValue();
                        String value = String.valueOf(markFocusDistance);
                        String va = CameraUtils.strSubTwoLength(value);
                        FVBottomBarFragment.this.cameraManager.setFocusDistance(Float.valueOf(va).floatValue());
                        float seekSeekMf = (10.0f * markFocusDistance) + 10.0f;
                        FVBottomBarFragment.this.mfProRealTimeValueStart210 = seekSeekMf;
                        FVBottomBarFragment.this.mfProRealTimeValueEnd210 = seekSeekMf;
                        Util.sendIntEventMessge(107762, String.valueOf(va));
                        break;
                    case 338:
                        String tv2 = (String) msg.obj;
                        Double seekSeekMf2 = Double.valueOf((Double.valueOf(tv2).doubleValue() * 10.0d) + 10.0d);
                        FVBottomBarFragment.this.mfProRealTimeValueStart210 = seekSeekMf2.doubleValue();
                        FVBottomBarFragment.this.mfProRealTimeValueEnd210 = seekSeekMf2.doubleValue();
                        Util.sendIntEventMessge(107762, tv2);
                        break;
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            FVBottomBarFragment.this.myHitchCockHandler = new HandlerC07621();
            Looper.loop();
        }
    }

    public void sendToHandlerHitchCock(int what, Object obj) {
        Message me2 = new Message();
        me2.what = what;
        me2.obj = obj;
        this.myHitchCockHandler.sendMessage(me2);
    }

    private void takeFullPhotoEvery() {
        Size picsize1;
        int fullMode = ((Integer) SPUtils.get(getActivity(), "full_shot", 10024)).intValue();
        if (fullMode == 10028) {
            picsize1 = new Size(1280, 720);
            Log.e("-------------", "------- 1280 X 720  ------");
        } else {
            Log.e("-------------", "------- 1920 X 1080  ------");
            picsize1 = this.cameraManager.getRecommendPictureSize();
        }
        int orientation1 = ScreenOrientationUtil.getInstance().getOrientation();
        if (orientation1 == 0 || orientation1 == 180) {
            this.cameraManager.takePhoto(picsize1.getWidth(), picsize1.getHeight());
        } else {
            this.cameraManager.takePhoto(picsize1.getHeight(), picsize1.getWidth());
        }
        shootSound();
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(2130968701, container, false);
        ButterKnife.bind(this, view);
        initListener();
        initStatus();
        getFVCameraManager();
        this.isResume = true;
        DisplayMetrics dm = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getRealMetrics(dm);
        this.widthPingMu = dm.widthPixels;
        this.heightPingMu = dm.heightPixels;
        this.queue = new ArrayList();
        this.queueTime = new ArrayList();
        this.queueExposure = new ArrayList();
        this.queueTimeExposure = new ArrayList();
        this.startSeekThread = false;
        this.startSeekThread300 = false;
        this.startSeekThreadNew300 = false;
        this.startSeekThread210 = false;
        this.startSeekThreadNew210 = false;
        this.startSeekThreadExposure = false;
        this.startSeekThreadExposure300 = false;
        this.startSeekThreadMF210 = false;
        this.startHitchCockVideo = false;
        this.startHitchCockVideoWT = true;
        this.startHitchCockVideoMF = true;
        this.startSeekThreadHandModel210 = false;
        this.queueHandModel = new ArrayList();
        if (this.seekThreed != null && this.seekThreed.isAlive()) {
            this.seekThreed.interrupt();
        }
        this.seekThreed = new SeekThreed();
        this.seekThreed.start();
        if (this.seekZoomThreed210 != null && this.seekZoomThreed210.isAlive()) {
            this.seekZoomThreed210.interrupt();
        }
        this.seekZoomThreed210 = new SeekZoomThreed210();
        this.seekZoomThreed210.start();
        this.mContext = getActivity();
        this.takePhotoCanOk = true;
        initCameraConfig();
        MediaVolumeTest(this.cameraManager, getActivity());
        if (this.cameraHitchCockZoomThread != null && this.cameraHitchCockZoomThread.isAlive()) {
            this.cameraHitchCockZoomThread.interrupt();
        }
        this.cameraHitchCockZoomThread = new CameraHitchCockZoomThread();
        this.cameraHitchCockZoomThread.start();
        this.systemModel = Util.getSystemModel();
        this.startMarkPointMfAToB = false;
        this.startMarkPointMfBToA = false;
        this.startMarkPointMfChangeTimeHalfSecondBoo = false;
        return view;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$2 */
    class RunnableC07492 implements Runnable {
        final /* synthetic */ FVCameraManager val$manager;

        RunnableC07492(FVCameraManager fVCameraManager) {
            this.val$manager = fVCameraManager;
        }

        /* JADX INFO: Infinite loop detected, blocks: 27, insns: 0 */
        @Override // java.lang.Runnable
        public void run() {
            int current;
            while (true) {
                try {
                    if (CameraUtils.isRecordingIng() && CameraUtils.getBooRecordStarted()) {
                        double d = this.val$manager.getMediaRecordVolumeAmplitude();
                        com.freevisiontech.cameralib.utils.CameraUtils.LogV("MediaVolume", "media volume = " + d);
                        if (d < 5.0d) {
                            current = 0;
                        } else {
                            current = ((((int) d) - 5) / 19) + 1;
                        }
                        if (current > 5) {
                            current = 5;
                        }
                        FVBottomBarFragment.this.sendToHandlerVideoStartingVolume(36, Integer.valueOf(current));
                    } else if (FVBottomBarFragment.this.ll_layout_video_starting_volume != null && FVBottomBarFragment.this.ll_layout_video_starting_volume.getVisibility() == 0) {
                        FVBottomBarFragment.this.sendToHandlerVideoStartingVolume(37, "");
                    }
                    Thread.sleep(500L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void MediaVolumeTest(FVCameraManager manager, Activity activity) {
        Thread t = new Thread(new RunnableC07492(manager));
        t.start();
    }

    public void sendToHandlerVideoStartingVolume(int what, Object obj) {
        Message me2 = new Message();
        me2.what = what;
        me2.obj = obj;
        this.mHandler.sendMessage(me2);
    }

    public void sendToHandler(int what, Object obj) {
        Message me2 = new Message();
        me2.what = what;
        me2.obj = obj;
        this.mHandler.sendMessage(me2);
    }

    private void initCameraConfig() {
        int resolutionLevel = ((Integer) SPUtils.get(getActivity(), "photo_resolution", -1)).intValue();
        int videoResolutionLevel = ((Integer) SPUtils.get(getActivity(), "video_resolution", -1)).intValue();
        int frontResolutionLevel = ((Integer) SPUtils.get(getActivity(), "front_photo_resolution", -1)).intValue();
        int frontVideoResolutionLevel = ((Integer) SPUtils.get(getActivity(), "front_video_resolution", -1)).intValue();
        if (resolutionLevel != -1) {
            CameraUtils.setMaxSupOrReComPictureSize(resolutionLevel);
        } else {
            CameraUtils.setMaxSupOrReComPictureSize(0);
        }
        if (frontResolutionLevel != -1) {
            CameraUtils.setMaxSupOrReComPictureFrontSize(frontResolutionLevel);
        } else {
            CameraUtils.setMaxSupOrReComPictureFrontSize(0);
        }
        if (videoResolutionLevel != -1) {
            CameraUtils.setCheckMediaRecordSize(videoResolutionLevel);
        } else {
            CameraUtils.setCheckMediaRecordSize(6);
        }
        if (frontVideoResolutionLevel != -1) {
            CameraUtils.setCheckMediaRecordFrontSize(frontVideoResolutionLevel);
        } else {
            CameraUtils.setCheckMediaRecordFrontSize(6);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onStart() {
        super.onStart();
        this.isResume = true;
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.isResume = true;
        this.broad = new OrientationBroad(this, null);
        IntentFilter filter = new IntentFilter("com.freevison.Orientation");
        getActivity().registerReceiver(this.broad, filter);
        getAngle();
        getCurrentPic();
        audioChannelCheck();
    }

    @Override // android.support.v4.app.Fragment
    public void onPause() {
        super.onPause();
        closeScoChannel(true);
        this.takePhotoCanOk = true;
        if (this.broad != null) {
            getActivity().unregisterReceiver(this.broad);
        }
        stopRecordOnly();
        if (!this.btnPhotoVideo.isEnabled()) {
            setBtnPhotoVideoEnable(true);
            setChangePhotoVideoModeEnable(true);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ViseLog.m1222e("BottomBarFragment OnDestroy");
        this.isResume = false;
        closeScoChannel(true);
    }

    private void getFVCameraManager() {
        FragmentActivity mainActivity = getActivity();
        FVContentFragment contentFragment = (FVContentFragment) mainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        if (contentFragment != null) {
            this.cameraManager = contentFragment.getCameraManager();
        }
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

    private void initStatus() {
        int flashMode = ((Integer) SPUtils.get(getActivity(), "flash_mode", -1)).intValue();
        switch (flashMode) {
            case 10003:
                this.btnFlashSwitch.setImageResource(2130903216);
                break;
            case 10004:
                this.btnFlashSwitch.setImageResource(2130903223);
                break;
            case 10005:
                this.btnFlashSwitch.setImageResource(2130903219);
                break;
            case 10006:
                this.btnFlashSwitch.setImageResource(2130903221);
                break;
        }
        int cameraMode = ((Integer) SPUtils.get(getActivity(), "camera_mode", -1)).intValue();
        switch (cameraMode) {
            case 10001:
                this.fragment_buttom_bar_photo_check.setVisibility(0);
                this.fragment_buttom_bar_video_check.setVisibility(8);
                this.btnPhotoVideo.setImageDrawable(getResources().getDrawable(2130837763));
                this.isPhotoMode = true;
                break;
            case 10002:
                this.fragment_buttom_bar_photo_check.setVisibility(8);
                this.fragment_buttom_bar_video_check.setVisibility(0);
                this.isPhotoMode = false;
                break;
        }
    }

    private void initListener() {
        this.btnFlashSwitch.setOnClickListener(this);
        this.btnFollow.setOnClickListener(this);
        this.btnIconShow.setOnClickListener(this);
        this.btnLensSwitch.setOnClickListener(this);
        this.btnPhotoMode.setOnClickListener(this);
        this.btnPhotoVideo.setOnClickListener(this);
        this.btnVideoMode.setOnClickListener(this);
        this.btnOpenBeauty.setOnClickListener(this);
        this.btnCommonPop.setOnClickListener(this);
        this.btnBleConnect.setOnClickListener(this);
        this.btn_camera_hand_model_shortcut.setOnClickListener(this);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.progressDialog = new LoadingView(getActivity());
        this.connected = ViseBluetooth.getInstance().isConnected();
        if (this.connected) {
            this.btnBleConnect.setImageResource(2130903128);
        } else {
            this.btnBleConnect.setImageResource(2130903129);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 19:
                Map<Range<Integer>, Size[]> map1 = this.cameraManager.getSlowMotionFpsResolutionMap();
                CameraUtils.setCheckMediaHighSpeedRecordMapSize(map1);
                Boolean videoStab = Boolean.valueOf(this.cameraManager.isVideoStabilizationSupport());
                CameraUtils.setVideoStabilizationSupport(videoStab);
                String maxSize = String.valueOf(this.cameraManager.getMaxSupportedPictureSize());
                CameraUtils.setMaxSupPictureSize(maxSize);
                String recSize = String.valueOf(this.cameraManager.getRecommendPictureSize());
                CameraUtils.setReComPictureSize(recSize);
                CameraUtils.setMediaRecordSize(this.cameraManager.getSupportedMediaRecordQuality());
                if (this.cameraManager.getCameraManagerType() == 1) {
                    CameraUtils.setUserCameraOneOrTwo(1);
                    int[] medRecSize = this.cameraManager.getSupportedMediaRecordQuality();
                    CameraUtils.setMediaRecordSize(medRecSize);
                } else {
                    CameraUtils.setUserCameraOneOrTwo(2);
                    Size[] medRecSizeNew = this.cameraManager.getSupportedMediaRecordSizes();
                    CameraUtils.setMediaRecordSizeTwo(medRecSizeNew);
                    setVideoResoluCheck();
                }
                break;
            case 10003:
                if (this.popupWindow != null) {
                    this.popupWindow.dismiss();
                }
                this.btnFlashSwitch.setImageResource(2130903216);
                this.btnFlashSwitch.setVisibility(0);
                break;
            case 10004:
                if (this.popupWindow != null) {
                    this.popupWindow.dismiss();
                }
                this.btnFlashSwitch.setImageResource(2130903223);
                this.btnFlashSwitch.setVisibility(0);
                break;
            case 10005:
                if (this.popupWindow != null) {
                    this.popupWindow.dismiss();
                }
                this.btnFlashSwitch.setImageResource(2130903219);
                this.btnFlashSwitch.setVisibility(0);
                break;
            case 10006:
                if (this.popupWindow != null) {
                    this.popupWindow.dismiss();
                }
                this.btnFlashSwitch.setImageResource(2130903221);
                this.btnFlashSwitch.setVisibility(0);
                break;
            case 10030:
                this.commonType = 2;
                this.delayPhotoOpen = true;
                setCommonPopStatus(2, true);
                break;
            case 10031:
                this.delayPhotoOpen = false;
                setCommonPopStatus(2, false);
                break;
            case 10050:
                recoverUnclickMode();
                break;
            case 10055:
                this.commonType = 0;
                this.FullShotOpen = true;
                setCommonPopStatus(0, true);
                break;
            case 10056:
                this.FullShotOpen = false;
                setCommonPopStatus(0, false);
                break;
            case 10127:
                int flashMode = ((Integer) SPUtils.get(getActivity(), "flash_mode", 10003)).intValue();
                if (flashMode == 10003) {
                    this.cameraManager.setFlashMode(3);
                }
                setAutoFocusModeNewCameraOpen();
                this.cameraManager.lockAutoExposure(false);
                break;
            case 10400:
                this.beautyOpen = true;
                setCommonPopStatus(3, true);
                break;
            case 10401:
                this.beautyOpen = false;
                setCommonPopStatus(3, false);
                break;
            case 10500:
                takePhoto();
                CameraUtils.setDelayPhotoIng(false);
                break;
            case 10505:
                showCurrentPicByEvent(fvModeSelectEvent);
                setBtnPhotoVideoEnable(true);
                setChangePhotoVideoModeEnable(true);
                setCameraLensEnable(true);
                break;
            case 10506:
                this.btnPhotoVideo.setImageResource(2130903325);
                recoverUnclickMode();
                showCurrentPicByEvent(fvModeSelectEvent);
                break;
            case 10507:
                this.btnPhotoVideo.setImageResource(2130903342);
                dealUnclickableMode();
                break;
            case 10997:
                if (this.cameraManager.isVideoStabilizationOpened()) {
                    boolean result = this.cameraManager.closeVideoStabilizationMode();
                    if (result) {
                    }
                } else {
                    boolean result2 = this.cameraManager.openVideoStabilizationMode();
                    if (result2) {
                    }
                }
                break;
            case 10998:
                boolean followIng = CameraUtils.isFollowIng();
                if (followIng) {
                    this.btnLensSwitch.setVisibility(4);
                } else {
                    this.btnLensSwitch.setVisibility(0);
                }
                break;
            case 105010:
                ViseLog.m1222e("拍摄完成,并转告云台");
                if (this.mHandler != null) {
                    while (this.mHandler.hasMessages(9996)) {
                        this.mHandler.removeMessages(9996);
                    }
                    this.mHandler.removeMessages(9996);
                }
                String filePath = (String) fvModeSelectEvent.getMessage();
                if (filePath != null) {
                    this.list.add(filePath);
                    this.takedPictrueCount++;
                    ViseLog.m1222e("拍摄张数" + this.takedPictrueCount);
                    if (this.takedPictrueCount == this.requreTakePictrueCount) {
                        ViseLog.m1222e("全景图全数拍摄完毕");
                        Util.sendIntEventMessge(10041);
                        if (this.connected) {
                            if (this.isNeedEnterNextStep) {
                                BleByteUtil.setPanoramaCount((byte) 36, (byte) 1);
                                if (this.mHandler != null) {
                                    while (this.mHandler.hasMessages(9997)) {
                                        this.mHandler.removeMessages(9997);
                                    }
                                }
                                this.mHandler.sendEmptyMessageDelayed(9997, 8000L);
                            }
                        } else {
                            ViseLog.m1222e("蓝牙断开,全景拍摄退出失败");
                            this.takedPictrueCount = 0;
                            this.list.clear();
                        }
                    } else if (this.connected) {
                        if (this.isNeedEnterNextStep) {
                            ViseLog.m1222e("告诉云台拍摄完成" + this.takedPictrueCount);
                            BleByteUtil.setPanoramaCount((byte) 35, (byte) this.takedPictrueCount);
                            while (this.mHandler.hasMessages(9998)) {
                                this.mHandler.removeMessages(9998);
                            }
                            this.mHandler.sendEmptyMessageDelayed(9998, 6000L);
                        }
                    } else {
                        this.takedPictrueCount = 0;
                        this.list.clear();
                    }
                    break;
                } else {
                    ViseLog.m1222e("全景拍摄返回路径对象失败");
                    this.takedPictrueCount = 0;
                    this.list.clear();
                    Util.sendIntEventMessge(10042, "2");
                    if (this.connected && this.isNeedEnterNextStep) {
                        this.isNeedEnterNextStep = false;
                        CameraUtils.setFullCameraErrorCode("11");
                        BleByteUtil.setPanoramaCount((byte) 36, (byte) 1);
                        if (this.mHandler != null) {
                            while (this.mHandler.hasMessages(9997)) {
                                this.mHandler.removeMessages(9997);
                            }
                        }
                        this.mHandler.sendEmptyMessageDelayed(9997, 8000L);
                        break;
                    }
                }
                break;
            case 105011:
                ViseLog.m1222e("手动取消全景");
                if (this.mHandler != null) {
                    this.mHandler.removeCallbacksAndMessages(null);
                }
                if (this.connected) {
                    if (this.isNeedEnterNextStep) {
                        this.isNeedEnterNextStep = false;
                        CameraUtils.setFullCameraErrorCode("12");
                        BleByteUtil.setPanoramaCount((byte) 36, (byte) 1);
                        if (this.mHandler != null) {
                            while (this.mHandler.hasMessages(9997)) {
                                this.mHandler.removeMessages(9997);
                            }
                        }
                        this.mHandler.sendEmptyMessageDelayed(9997, 8000L);
                    }
                } else {
                    ViseLog.m1222e("蓝牙断开,全景拍摄退出失败");
                    this.takedPictrueCount = 0;
                    this.list.clear();
                }
                break;
            case 106201:
                this.commonType = 1;
                this.longExposureOpen = true;
                setCommonPopStatus(1, true);
                break;
            case 106202:
                this.longExposureOpen = false;
                setCommonPopStatus(1, false);
                break;
            case 106403:
                this.rect = fvModeSelectEvent.getRect();
                BleByteUtil.setPTZParameters((byte) 21, (byte) 1, (byte) 0);
                this.mHandler.sendEmptyMessageDelayed(9995, 1000L);
                int angle = ScreenOrientationUtil.getInstance().getOrientation();
                if (angle == 0) {
                    CameraUtils.setPhoneAngle(0);
                } else if (angle == 90) {
                    CameraUtils.setPhoneAngle(90);
                } else if (angle == 180) {
                    CameraUtils.setPhoneAngle(180);
                } else if (angle == 270) {
                    CameraUtils.setPhoneAngle(270);
                }
                break;
            case 106404:
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setCameraTrackingStart(0);
                this.isFollowMode = false;
                this.btnFollow.setImageResource(2130903226);
                CameraUtils.setFollowIng(false);
                this.btnLensSwitch.setEnabled(true);
                if (this.connected) {
                    BleByteUtil.setPTZParameters((byte) 21, (byte) 0, (byte) 0);
                    Util.sendIntEventMessge(106401);
                    if (!CameraUtils.getBooRecordStarted()) {
                        this.btnLensSwitch.setVisibility(0);
                    }
                    this.mHandler.sendEmptyMessageDelayed(9994, 1000L);
                }
                setCameraHandModelUIVisibleOrGone(false);
                break;
            case 106405:
                stopRecordOnly();
                break;
            case 106407:
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setCameraTrackingStart(0);
                this.isFollowMode = false;
                this.btnFollow.setImageResource(2130903226);
                CameraUtils.setFollowIng(false);
                this.btnLensSwitch.setEnabled(true);
                Util.sendIntEventMessge(106401);
                if (!CameraUtils.getBooRecordStarted()) {
                    this.btnLensSwitch.setVisibility(0);
                }
                setCameraHandModelUIVisibleOrGone(false);
                break;
            case 106950:
                String timeStr = (String) fvModeSelectEvent.getMessage();
                if (!Util.isEmpty(timeStr) && this.mHandler != null) {
                    this.mHandler.removeMessages(20);
                    this.mHandler.sendEmptyMessageDelayed(20, Integer.valueOf(timeStr).intValue());
                    break;
                }
                break;
            case 107215:
                this.btn_camera_hand_model_shortcut.setVisibility(0);
                break;
            case 107216:
                this.btn_camera_hand_model_shortcut.setVisibility(8);
                break;
            case 107501:
                if (this.popupWindowFollow != null) {
                    this.popupWindowFollow.dismiss();
                }
                BleByteUtil.setPTZParameters((byte) 21, (byte) 0, (byte) 0);
                this.mHandler.sendEmptyMessageDelayed(9994, 1000L);
                break;
            case 107601:
                hitchCockRecord();
                break;
            case 107604:
                new Handler().postDelayed(new RunnableC07564(), 200L);
                break;
            case 107605:
                new Handler().postDelayed(new RunnableC07575(), 200L);
                break;
            case 107720:
                Util.sendIntEventMessge(10005);
                SPUtils.put(this.mContext, "flash_mode", 10005);
                this.cameraManager.setFlashMode(0);
                break;
            case 107721:
                Util.sendIntEventMessge(10004);
                SPUtils.put(this.mContext, "flash_mode", 10004);
                this.cameraManager.setFlashMode(1);
                break;
            case 107722:
                Util.sendIntEventMessge(10003);
                SPUtils.put(this.mContext, "flash_mode", 10003);
                this.cameraManager.setFlashMode(3);
                break;
            case 107723:
                Util.sendIntEventMessge(10006);
                SPUtils.put(this.mContext, "flash_mode", 10006);
                this.cameraManager.setFlashMode(2);
                break;
            case 107726:
                if (this.cameraManager != null && this.cameraManager.getCameraManagerType() == 2) {
                    if (!this.cameraManager.isMaunalFocus()) {
                        this.cameraManager.enableMFMode(true);
                    }
                    if (!this.startMarkPointMfAToB.booleanValue() && !this.startMarkPointMfBToA.booleanValue() && !this.startMarkPointMfChangeTimeHalfSecondBoo.booleanValue() && !this.startMarkPointMfChangeTimeHalfSecondBoo.booleanValue()) {
                        String valueMF = String.valueOf(this.cameraManager.getFocusDistance());
                        String va = CameraUtils.strSubTwoLength(valueMF);
                        if (Math.abs(Float.valueOf(valueMF).floatValue() - CameraUtils.getLlMarkPointMfA()) < 0.4d) {
                            va = String.valueOf(CameraUtils.getLlMarkPointMfA());
                        }
                        Util.sendIntEventMessge(107762, String.valueOf(va));
                    }
                    String value5 = CameraUtils.strSubTwoLength(String.valueOf(this.cameraManager.getFocusDistance()));
                    if (this.startMarkPointMfAToB.booleanValue() || this.startMarkPointMfBToA.booleanValue()) {
                        if (this.startMarkPointMfBToA.booleanValue()) {
                            Log.e("---------------", "----------  6989  3269 8745   2222  2222  2222  --------");
                            if (Math.abs(Float.valueOf(value5).floatValue() - CameraUtils.getLlMarkPointMfA()) < 0.4d) {
                            }
                        } else if (this.startMarkPointMfAToB.booleanValue()) {
                            Log.e("---------------", "----------  6989  3269 8745   3333  3333  3333  --------");
                            this.startMarkPointMfAToB = false;
                            this.startMarkPointMfBToA = false;
                            this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                            this.cameraManager.setFocusDistance(CameraUtils.getLlMarkPointMfB());
                            int changeSpeed = ((Integer) SPUtils.get(getActivity(), "camera_mark_point_change_speed", 3)).intValue();
                            if (changeSpeed == 6) {
                                this.startMarkPointAToB = false;
                                this.startMarkPointMFHalfSecondValue = CameraUtils.getLlMarkPointMfB();
                                this.startMarkPointMfChangeTimeHalfSecondBoo = true;
                                this.startMarkPointMfAToB = false;
                                this.startMarkPointMfBToA = false;
                            } else {
                                if (!this.startMarkPointMfBToA.booleanValue()) {
                                    this.startMarkPointAMF = this.cameraManager.getFocusDistance();
                                }
                                if (this.mHandler != null) {
                                    while (this.mHandler.hasMessages(370)) {
                                        this.mHandler.removeMessages(370);
                                    }
                                }
                                this.mHandler.sendEmptyMessage(370);
                            }
                        }
                    } else if (Math.abs(Float.valueOf(value5).floatValue() - CameraUtils.getLlMarkPointMfB()) < 0.4d) {
                        int changeSpeed2 = ((Integer) SPUtils.get(getActivity(), "camera_mark_point_change_speed", 3)).intValue();
                        if (changeSpeed2 == 6) {
                            this.startMarkPointMFHalfSecondValue = CameraUtils.getLlMarkPointMfB();
                            this.startMarkPointAToB = false;
                            this.startMarkPointMfChangeTimeHalfSecondBoo = true;
                            this.startMarkPointMfAToB = false;
                            this.startMarkPointMfBToA = false;
                        } else {
                            Log.e("---------------", "----------  6989  3269 8745   0000  0000  0000  --------");
                            if (!this.startMarkPointMfBToA.booleanValue()) {
                                this.startMarkPointAMF = CameraUtils.getLlMarkPointMfB();
                            }
                            if (this.mHandler != null) {
                                while (this.mHandler.hasMessages(370)) {
                                    this.mHandler.removeMessages(370);
                                }
                            }
                            this.mHandler.sendEmptyMessage(370);
                        }
                    } else if (Math.abs(Float.valueOf(value5).floatValue() - CameraUtils.getLlMarkPointMfA()) < 0.4d) {
                        Log.e("---------------", "----------  6989  3269 8745   1111  1111  1111  不作处理 不作处理 --------");
                    } else {
                        Log.e("---------------", "----------  6989  3269 8745   1111  1111  1111  --------");
                        if (!this.startMarkPointMfBToA.booleanValue()) {
                            this.startMarkPointAMF = this.cameraManager.getFocusDistance();
                        }
                        if (this.mHandler != null) {
                            while (this.mHandler.hasMessages(370)) {
                                this.mHandler.removeMessages(370);
                            }
                        }
                        this.mHandler.sendEmptyMessage(370);
                    }
                    CameraUtils.getLlMarkPointMfB();
                    CameraUtils.getLlMarkPointMfA();
                    break;
                }
                break;
            case 107727:
                if (this.cameraManager != null && this.cameraManager.getCameraManagerType() == 2) {
                    if (!this.cameraManager.isMaunalFocus()) {
                        this.cameraManager.enableMFMode(true);
                    }
                    if (!this.startMarkPointMfAToB.booleanValue() && !this.startMarkPointMfBToA.booleanValue() && !this.startMarkPointMfChangeTimeHalfSecondBoo.booleanValue() && !this.startMarkPointMfChangeTimeHalfSecondBoo.booleanValue()) {
                        String valueMF2 = String.valueOf(this.cameraManager.getFocusDistance());
                        String va2 = CameraUtils.strSubTwoLength(valueMF2);
                        if (Math.abs(Float.valueOf(valueMF2).floatValue() - CameraUtils.getLlMarkPointMfB()) < 0.4d) {
                            va2 = String.valueOf(CameraUtils.getLlMarkPointMfB());
                        }
                        Util.sendIntEventMessge(107762, String.valueOf(va2));
                    }
                    String value6 = CameraUtils.strSubTwoLength(String.valueOf(this.cameraManager.getFocusDistance()));
                    if (this.startMarkPointMfAToB.booleanValue() || this.startMarkPointMfBToA.booleanValue()) {
                        if (this.startMarkPointMfAToB.booleanValue()) {
                            Log.e("---------------", "----------  6989  3269 8745   6666  6666  6666  --------");
                            if (Math.abs(Float.valueOf(value6).floatValue() - CameraUtils.getLlMarkPointMfB()) < 0.4d) {
                            }
                        } else if (this.startMarkPointMfBToA.booleanValue()) {
                            Log.e("---------------", "----------  6989  3269 8745   7777  7777  7777  --------");
                            this.startMarkPointMfBToA = false;
                            this.startMarkPointMfAToB = false;
                            this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                            int changeSpeed3 = ((Integer) SPUtils.get(getActivity(), "camera_mark_point_change_speed", 3)).intValue();
                            if (changeSpeed3 == 6) {
                                this.cameraManager.setFocusDistance(CameraUtils.getLlMarkPointMfA());
                                this.startMarkPointAToB = true;
                                this.startMarkPointMFHalfSecondValue = CameraUtils.getLlMarkPointMfA();
                                this.startMarkPointMfChangeTimeHalfSecondBoo = true;
                                this.startMarkPointMfAToB = false;
                                this.startMarkPointMfBToA = false;
                            } else {
                                if (!this.startMarkPointMfAToB.booleanValue()) {
                                    this.startMarkPointAMF = this.cameraManager.getFocusDistance();
                                }
                                if (this.mHandler != null) {
                                    while (this.mHandler.hasMessages(369)) {
                                        this.mHandler.removeMessages(369);
                                    }
                                }
                                this.mHandler.sendEmptyMessage(369);
                            }
                        }
                    } else if (Math.abs(Float.valueOf(value6).floatValue() - CameraUtils.getLlMarkPointMfA()) < 0.4d) {
                        int changeSpeed4 = ((Integer) SPUtils.get(getActivity(), "camera_mark_point_change_speed", 3)).intValue();
                        if (changeSpeed4 == 6) {
                            this.startMarkPointAToB = true;
                            this.startMarkPointMFHalfSecondValue = CameraUtils.getLlMarkPointMfA();
                            this.startMarkPointMfChangeTimeHalfSecondBoo = true;
                            this.startMarkPointMfAToB = false;
                            this.startMarkPointMfBToA = false;
                        } else {
                            Log.e("---------------", "----------  6989  3269 8745   4444  4444  4444  --------");
                            if (!this.startMarkPointMfAToB.booleanValue()) {
                                this.startMarkPointAMF = CameraUtils.getLlMarkPointMfA();
                            }
                            if (this.mHandler != null) {
                                while (this.mHandler.hasMessages(369)) {
                                    this.mHandler.removeMessages(369);
                                }
                            }
                            this.mHandler.sendEmptyMessage(369);
                        }
                    } else if (Math.abs(Float.valueOf(value6).floatValue() - CameraUtils.getLlMarkPointMfB()) < 0.4d) {
                        Log.e("---------------", "----------  6989  3269 8745   5555  5555  5555  不作处理 不作处理 --------");
                    } else {
                        Log.e("---------------", "----------  6989  3269 8745   5555  5555  5555  --------");
                        if (!this.startMarkPointMfAToB.booleanValue()) {
                            this.startMarkPointAMF = this.cameraManager.getFocusDistance();
                        }
                        if (this.mHandler != null) {
                            while (this.mHandler.hasMessages(369)) {
                                this.mHandler.removeMessages(369);
                            }
                        }
                        this.mHandler.sendEmptyMessage(369);
                    }
                    CameraUtils.getLlMarkPointMfB();
                    CameraUtils.getLlMarkPointMfA();
                    break;
                }
                break;
            case 107733:
                showBeautyPop();
                new Handler().postDelayed(new RunnableC07553(), 100L);
                break;
            case 107755:
                this.mfProRealTimeValueStart210 = 0.0d;
                this.mfProRealTimeValueEnd210 = 0.0d;
                this.startMarkPointMfAToB = false;
                this.startMarkPointMfBToA = false;
                this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                break;
            case 107756:
                this.startSeekThreadNew210 = false;
                this.startSeekThreadMF210 = false;
                break;
            case 107765:
                String value = (String) fvModeSelectEvent.getMessage();
                float seekSeekMf = (Float.valueOf(value).floatValue() * 10.0f) + 10.0f;
                this.mfProRealTimeValueStart210 = seekSeekMf;
                this.mfProRealTimeValueEnd210 = seekSeekMf;
                break;
            case 107767:
                this.startMarkPointMfAToB = false;
                this.startMarkPointMfBToA = false;
                this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$3 */
    class RunnableC07553 implements Runnable {
        RunnableC07553() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CameraUtils.setFrameLayerNumber(9);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$4 */
    class RunnableC07564 implements Runnable {
        RunnableC07564() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVBottomBarFragment.this.sendToHandlerHitchCock(335, Float.valueOf(1.0f));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$5 */
    class RunnableC07575 implements Runnable {
        RunnableC07575() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVBottomBarFragment.this.sendToHandlerHitchCock(334, Float.valueOf(1.0f));
        }
    }

    private void audioChannelCheck() {
        int microphone_sound_sysytem_or_bouetooth = ((Integer) SPUtils.get(getActivity(), "microphone_sound_sysytem_or_bouetooth", 107091)).intValue();
        closeScoChannel(microphone_sound_sysytem_or_bouetooth == 107091);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    protected void receiveEvent(Event event) {
        String highSpeed;
        int resultDelta;
        switch (event.getCode()) {
            case 34:
                ViseLog.m1222e("disconnect");
                this.connected = false;
                this.isFollowMode = false;
                this.btnFollow.setImageResource(2130903226);
                this.btnBleConnect.setImageResource(2130903129);
                CameraUtils.setFollowIng(false);
                this.btnLensSwitch.setEnabled(true);
                if (this.mHandler != null && (MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1 || !this.mHandler.hasMessages(20))) {
                    this.mHandler.removeCallbacksAndMessages(null);
                }
                if (this.isNeedEnterNextStep) {
                    this.isNeedEnterNextStep = false;
                    CameraUtils.setFullCameraErrorCode("13");
                    this.list.clear();
                    this.takedPictrueCount = 0;
                    Util.sendIntEventMessge(10042, "2");
                }
                setCameraHandModelUIVisibleOrGone(false);
                break;
            case 56:
                boolean interceptor = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                if (!interceptor && !CameraUtils.getIsBooleanTimeLapseUIShow()) {
                    if ((!CameraUtils.isRecordingIng() || !CameraUtils.getBooRecordStarted()) && !CameraUtils.isFollowIng() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                        if (CameraUtils.getFrameLayerNumber() != 0) {
                            int topBarSelectMemory = CameraUtils.getLabelTopBarSelectMemory();
                            Util.sendIntEventMessge(107705);
                            CameraUtils.setLabelTopBarSelectMemory(topBarSelectMemory);
                            Util.sendIntEventMessge(107744);
                        } else {
                            this.btnIconShow.performClick();
                        }
                    }
                    break;
                }
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                if ((value[0] & 255) == 165) {
                    if ((value[1] & 255) == 34) {
                        if (this.mHandler != null) {
                            while (this.mHandler.hasMessages(9999)) {
                                this.mHandler.removeMessages(9999);
                            }
                        }
                        this.isNeedEnterNextStep = true;
                        this.startFailCount = 0;
                        while (this.mHandler.hasMessages(9998)) {
                            this.mHandler.removeMessages(9998);
                        }
                        this.mHandler.sendEmptyMessageDelayed(9998, 6000L);
                        break;
                    } else if ((value[1] & 255) == 36) {
                        if ((value[2] & 255) == 1) {
                            if (this.mHandler != null) {
                                while (this.mHandler.hasMessages(9997)) {
                                    this.mHandler.removeMessages(9997);
                                }
                            }
                            if (this.isNeedEnterNextStep) {
                                this.takedPictrueCount = 0;
                                this.overFailCount = 0;
                                Log.e("BottomFragment", "bottomfragment: 全景拍摄退出成功" + System.currentTimeMillis());
                                this.mHandler.sendEmptyMessage(9990);
                            } else {
                                this.list.clear();
                                this.takedPictrueCount = 0;
                                Log.e("BottomFragment", "bottomfragment: 全景拍摄异常退出成功" + System.currentTimeMillis());
                                Log.e("------------", "-------- 全景拍照  66666 ----");
                                Util.sendIntEventMessge(106406);
                            }
                        }
                        break;
                    } else if ((value[1] & 255) == 35) {
                        ViseLog.m1222e("云台收到第" + (value[2] & 255) + "张拍摄完成并回复");
                        break;
                    } else if ((value[1] & 255) == 21) {
                        if ((value[2] & 255) == 0) {
                            ViseLog.m1222e("自动跟随模式开关关闭");
                            if (this.mHandler != null) {
                                this.mHandler.removeMessages(9994);
                            }
                            if ((value[3] & 255) == 0) {
                                this.isFollowMode = false;
                                Util.sendIntEventMessge(106401);
                                this.btnFollow.setImageResource(2130903226);
                                CameraUtils.setFollowIng(false);
                                this.btnLensSwitch.setEnabled(true);
                                if (!CameraUtils.getBooRecordStarted()) {
                                    this.btnLensSwitch.setVisibility(0);
                                }
                                setCameraHandModelUIVisibleOrGone(false);
                                break;
                            } else if ((value[3] & 255) == 1) {
                            }
                        } else if ((value[2] & 255) == 1) {
                            ViseLog.m1222e("自动跟随模式开关打开");
                            this.isFollowMode = true;
                            if (this.mHandler != null) {
                                this.mHandler.removeMessages(9995);
                            }
                            if ((value[3] & 255) == 0) {
                                Util.sendIntEventMessge(106402, this.rect);
                                break;
                            } else if ((value[3] & 255) == 1) {
                            }
                        }
                    }
                } else if ((value[0] & 255) == 90) {
                    if ((value[1] & 255) == 35) {
                        if (this.mHandler != null) {
                            while (this.mHandler.hasMessages(9998)) {
                                this.mHandler.removeMessages(9998);
                            }
                        }
                        int pictrueCount = value[2] & 255;
                        ViseLog.m1222e("云台第" + pictrueCount + "张移动完成");
                        if (this.connected) {
                            BleByteUtil.ackPTZPanorama((byte) 35, (byte) pictrueCount);
                            this.mHandler.sendEmptyMessageDelayed(9989, 500L);
                        }
                        break;
                    } else if ((value[1] & 255) == 18) {
                        ViseLog.m1222e("turning  manual option switcher");
                        Util.sendIntEventMessge(107212);
                        BleByteUtil.actPTZSettingChange((byte) 18);
                        break;
                    } else if ((value[1] & 255) == 52) {
                        BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = value[2] & 255;
                        byte data = value[2];
                        BleByteUtil.actPTZSettingStateChange((byte) 52, data);
                        ViseLog.m1222e("on impeller mode  change mode: " + BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION);
                        break;
                    } else if ((value[1] & 255) == 53) {
                        ViseLog.m1222e("on impeller  change :byte[]:" + Arrays.toString(value) + " ,hex: " + HexUtil.encodeHexStr(value));
                        ViseLog.m1222e("on impeller  change value[2]: " + ((int) value[2]) + "(value[2] & 0xff): " + (value[2] & 255));
                        ViseLog.m1222e("on impeller  change value[3]: " + ((int) value[3]) + "(value[3] & 0xff): " + (value[3] & 255));
                        int delta = ((value[2] << 0) & 255) + ((value[3] << 8) & 65280);
                        if (delta > 32768) {
                            delta -= 65536;
                        }
                        boolean manualOptionOpened = CameraUtils.getCameraHandModel();
                        if (CameraUtils.getCurrentPageIndex() == 2) {
                            manualOptionOpened = true;
                        }
                        if (manualOptionOpened) {
                            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                                if (CameraUtils.getCurrentPageIndex() == 2) {
                                    if (CameraUtils.getHandModelVisibleStateValue() == 5.0f || CameraUtils.getHandModelVisibleStateValue() != 6.0f) {
                                    }
                                    if (manualOptionOpened) {
                                        int num = Math.abs(delta / 4);
                                        for (int i = 0; i < num; i++) {
                                            if (delta > 0) {
                                                this.queueHandModel.add(4);
                                            } else {
                                                this.queueHandModel.add(-4);
                                            }
                                        }
                                        if (this.queueHandModel.size() <= 3) {
                                            this.sleepMillis = 100L;
                                        } else if (this.queueHandModel.size() > 3 && this.queueHandModel.size() < 5) {
                                            this.sleepMillis = 80L;
                                        } else if (this.queueHandModel.size() >= 5 && this.queueHandModel.size() < 7) {
                                            this.sleepMillis = 60L;
                                        } else if (this.queueHandModel.size() >= 7 && this.queueHandModel.size() < 9) {
                                            this.sleepMillis = 40L;
                                        } else if (this.queueHandModel.size() >= 9 && this.queueHandModel.size() < 25) {
                                            this.sleepMillis = 30L;
                                        } else {
                                            this.sleepMillis = 20L;
                                        }
                                        this.startSeekThreadNew210 = false;
                                        this.startSeekThreadMF210 = false;
                                        this.startSeekThreadHandModel210 = true;
                                    }
                                    if (CameraUtils.getCurrentPageIndex() == 2) {
                                        int beautyMode = ((Integer) SPUtils.get(getContext(), "beauty_mode", 10400)).intValue();
                                        if (beautyMode == 10400) {
                                            if (delta > 0) {
                                                Util.sendIntEventMessge(107701);
                                            } else {
                                                Util.sendIntEventMessge(107702);
                                            }
                                        } else if (CameraUtils.getFrameLayerNumber() != 0) {
                                            if (delta > 0) {
                                                Util.sendIntEventMessge(107701);
                                            } else {
                                                Util.sendIntEventMessge(107702);
                                            }
                                        }
                                    }
                                } else {
                                    if (delta >= 4) {
                                        delta -= 2;
                                    } else if (delta <= -4) {
                                        delta += 2;
                                    }
                                    Util.sendIntEventMessge(107214, String.valueOf(delta));
                                }
                            }
                        } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 1) {
                            int scaleForexposure = delta;
                            if (!getPtzExposureExclusion()) {
                                this.isResume = CameraUtils.getBosIsResume();
                                if (this.isResume) {
                                    this.scaleForExposurePosition = 0;
                                    if (scaleForexposure != 100) {
                                        if (this.queueExposure.size() > 1 && this.queueExposure.get(1).intValue() * this.queueExposure.get(0).intValue() < 0) {
                                            this.yK1Exposure = 0.0f;
                                            this.queueExposure.clear();
                                            this.queueForlevel = scaleForexposure;
                                            this.queueExposure.add(0, Integer.valueOf(this.queueForlevel));
                                            this.startSeekThreadExposure300 = true;
                                        } else {
                                            this.queueForlevel = scaleForexposure;
                                            this.queueExposure.add(0, Integer.valueOf(this.queueForlevel));
                                            this.startSeekThreadExposure300 = true;
                                        }
                                    } else {
                                        this.yK1Exposure = 0.0f;
                                        this.startSeekThreadExposure300 = false;
                                        this.queueExposure.clear();
                                        this.queueTimeExposure.clear();
                                    }
                                    if (this.mHandler != null) {
                                        while (this.mHandler.hasMessages(10000)) {
                                            this.mHandler.removeMessages(10000);
                                        }
                                    }
                                    this.mHandler.sendEmptyMessageDelayed(10000, 8000L);
                                }
                            }
                        } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                            this.wtProScaleForlevel300 = delta * 10;
                            if (!getPtzStretchLensExclusion()) {
                                this.isResume = CameraUtils.getBosIsResume();
                                if (this.isResume) {
                                    this.wtProRealTimeValueStart300 = Double.valueOf(this.wtProRealTimeValueStart300 + Double.valueOf(this.wtProScaleForlevel300).doubleValue()).doubleValue();
                                    if (this.wtProRealTimeValueStart300 >= 1000.0d) {
                                        this.wtProRealTimeValueStart300 = 1000.0d;
                                    } else if (this.wtProRealTimeValueStart300 < 0.0d) {
                                        this.wtProRealTimeValueStart300 = 0.0d;
                                    }
                                    this.startSeekThreadNew300 = true;
                                    if (this.mHandler != null && this.mHandler.hasMessages(10001)) {
                                        this.mHandler.removeMessages(10001);
                                    }
                                    this.mHandler.sendEmptyMessageDelayed(10001, 8000L);
                                }
                            }
                        }
                        break;
                    } else if ((value[1] & 255) == 56) {
                        int delta2 = ((value[2] << 0) & 255) + ((value[3] << 8) & 65280);
                        int resultDelta2 = 0;
                        if (this.lastDeltaNum != 0) {
                            resultDelta2 = delta2 - this.lastDeltaNum;
                        }
                        this.lastDeltaNum = delta2;
                        if (Math.abs(resultDelta2) < 30000) {
                            resultDelta = resultDelta2 / 100;
                            if (resultDelta > 3) {
                                resultDelta = 3;
                            } else if (resultDelta < -3) {
                                resultDelta = -3;
                            }
                        } else {
                            resultDelta = 0;
                        }
                        this.deltaFM210 = resultDelta;
                        ViseLog.m1222e("ViltaX--FM210，在此处进行WT调节--0x38--data--" + HexUtil.encodeHexStr(value) + "      delta:" + this.deltaFM210);
                        if (this.cameraManager.getCameraManagerType() == 1) {
                            BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = 0;
                        } else {
                            int lensMode3 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                            if (lensMode3 == 10101) {
                                BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION = 0;
                            }
                        }
                        boolean manualOptionOpened2 = CameraUtils.getCameraHandModel();
                        if (manualOptionOpened2) {
                            if (CameraUtils.getHandModelVisibleStateValue() == 5.0f) {
                                setFM210ImpellerModeMf();
                            } else if (CameraUtils.getHandModelVisibleStateValue() == 6.0f) {
                                setFM210ImpellerModeZoom();
                            } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                                setFM210ImpellerModeZoom();
                            } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                                setFM210ImpellerModeMf();
                            }
                            break;
                        } else if (!CameraUtils.isHitchCockRecordUI() && MoveTimelapseUtil.getInstance().getIsHitchCockRecord() != 1) {
                            if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 0) {
                                setFM210ImpellerModeZoom();
                            } else if (BlePtzParasConstant.SET_THUMB_WHEEL_SELECTION == 21) {
                                setFM210ImpellerModeMf();
                            }
                            break;
                        }
                    } else if ((value[1] & 255) == 54) {
                        int result = value[2] & 255;
                        if (this.connected) {
                            BleByteUtil.actPTZSettingChange((byte) 54);
                        }
                        if (result == 1) {
                            boolean manualOptionOpened3 = CameraUtils.getCameraHandModel();
                            if (manualOptionOpened3) {
                                Util.sendIntEventMessge(107213);
                            } else {
                                Util.sendIntEventMessge(107211);
                            }
                        }
                        break;
                    } else if ((value[1] & 255) == 36) {
                        if (this.connected) {
                            BleByteUtil.actPTZSettingChange((byte) 36);
                        }
                        if ((value[2] & 255) == 2) {
                            Log.e("BottomFragment", "receiveEvent: 云台全景拍摄位置异常");
                            if (this.connected) {
                                BleByteUtil.actPTZSettingStateChange((byte) 36, (byte) 2);
                            }
                            if (this.mHandler != null) {
                                this.mHandler.removeCallbacksAndMessages(null);
                            }
                            this.isNeedEnterNextStep = false;
                            CameraUtils.setFullCameraErrorCode("14");
                            this.takedPictrueCount = 0;
                            this.list.clear();
                            Util.sendIntEventMessge(10042, "1");
                        }
                        break;
                    } else if ((value[1] & 255) == 19) {
                        ViseLog.m1222e("自拍模式开关");
                        if (this.connected) {
                            BleByteUtil.actPTZSettingChange((byte) 19);
                        }
                        if (!getPtzChangeLensExclusion()) {
                            this.isResume = CameraUtils.getBosIsResume();
                            if (this.isResume) {
                                if (CameraUtils.getCurrentPageIndex() == 2) {
                                    boolean interceptor2 = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                                    if (!interceptor2) {
                                        if ((!CameraUtils.isRecordingIng() || !CameraUtils.getBooRecordStarted()) && !CameraUtils.isFollowIng() && !CameraUtils.getIsBooleanTimeLapseUIShow()) {
                                            if (CameraUtils.getFrameLayerNumber() != 0) {
                                                int topBarSelectMemory2 = CameraUtils.getLabelTopBarSelectMemory();
                                                Util.sendIntEventMessge(107705);
                                                CameraUtils.setLabelTopBarSelectMemory(topBarSelectMemory2);
                                                Util.sendIntEventMessge(107744);
                                            } else {
                                                switchCameraLens();
                                            }
                                        }
                                    }
                                } else {
                                    switchCameraLens();
                                }
                            }
                        }
                        break;
                    } else if ((value[1] & 255) == 40) {
                        ViseLog.m1222e("0x28");
                        ViseLog.m1223e("0x28", " data: byte[]:" + Arrays.toString(value) + " ,hex: " + HexUtil.encodeHexStr(value));
                        ViseLog.m1223e("0x28", " value[2]& 0xff: byte[]:" + (value[2] & 255));
                        if ((value[2] & 255) == 3) {
                            this.mHandler.sendEmptyMessageDelayed(20, 500L);
                        }
                        break;
                    } else if ((value[1] & 255) == 45) {
                        if (this.connected) {
                            BleByteUtil.ackPTZPanorama(value[1], value[2]);
                        }
                        Log.i("KBein", "FVBottomBarFragment.receiveEvent():-- 0x2d--" + HexUtil.encodeHexStr(value));
                        this.isResume = CameraUtils.getBosIsResume();
                        if (this.isResume) {
                            ViseLog.m1222e("相机功能设置====    开始  ====");
                            if ((value[2] & 255) == 0) {
                                ViseLog.m1222e("相机功能设置===停止");
                                if (this.isResume) {
                                    stopRecordOnly();
                                }
                                break;
                            } else if ((value[2] & 255) == 1) {
                                ViseLog.m1222e("相机功能设置===拍照");
                                boolean interceptor3 = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                                if (interceptor3) {
                                    CameraUtils.setMoveTimelapseRecording(true);
                                } else {
                                    CameraUtils.setMoveTimelapseRecording(false);
                                }
                                if (!getPtzTakePhotoExclusion() && this.isResume) {
                                    MoveTimelapseUtil.getInstance();
                                    if (MoveTimelapseUtil.getCameraFvShareSleep() == 1) {
                                        int fsMode = ((Integer) SPUtils.get(getActivity(), "full_shot", 10024)).intValue();
                                        if (fsMode != 10024) {
                                            EventBusUtil.sendEvent(new Event(153));
                                        } else if (this.takePhotoCanOk.booleanValue()) {
                                            if (CameraUtils.getCurrentPageIndex() == 2) {
                                                if ((!CameraUtils.isRecordingIng() || !CameraUtils.getBooRecordStarted()) && !CameraUtils.getIsBooleanTimeLapseUIShow() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                                                    sendPtzPhotoOrVideoDismissPop();
                                                    changeCamera2PhotoMode();
                                                    takePhotoOrVideo();
                                                }
                                            } else {
                                                sendPtzPhotoOrVideoDismissPop();
                                                changeCamera2PhotoMode();
                                                takePhotoOrVideo();
                                            }
                                        }
                                    } else if (this.takePhotoCanOk.booleanValue()) {
                                        if (CameraUtils.getCurrentPageIndex() == 2) {
                                            if ((!CameraUtils.isRecordingIng() || !CameraUtils.getBooRecordStarted()) && !CameraUtils.getIsBooleanTimeLapseUIShow() && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 1) {
                                                sendPtzPhotoOrVideoDismissPop();
                                                changeCamera2PhotoMode();
                                                takePhotoOrVideo();
                                            }
                                        } else {
                                            sendPtzPhotoOrVideoDismissPop();
                                            changeCamera2PhotoMode();
                                            takePhotoOrVideo();
                                        }
                                    }
                                    break;
                                }
                            } else if ((value[2] & 255) == 2) {
                                ViseLog.m1222e("相机功能设置===录像");
                                Log.i("KBein", "FVBottomBarFragment.receiveEvent():--鐩告満鍔熻兘璁剧疆===褰曞儚- 0x02 -");
                                boolean interceptor4 = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
                                if (interceptor4) {
                                    CameraUtils.setMoveTimelapseRecording(true);
                                } else {
                                    CameraUtils.setMoveTimelapseRecording(false);
                                }
                                if (!getPtzRecordExclusion() && this.isResume) {
                                    if (CameraUtils.isFollowIng()) {
                                        int highMode = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                                        if (highMode == 10101) {
                                            highSpeed = SPUtils.get(getActivity(), "front_high_speed_video_resolution", "").toString();
                                        } else {
                                            highSpeed = SPUtils.get(getActivity(), "high_speed_video_resolution", "").toString();
                                        }
                                        if (!"".equals(highSpeed) && !this.cameraManager.isMediaRecording()) {
                                            Toast.makeText(getActivity(), 2131296310, 0).show();
                                        }
                                    }
                                    if (CameraUtils.getCurrentPageIndex() == 2) {
                                        if (!CameraUtils.getIsBooleanTimeLapseUIShow()) {
                                            sendPtzPhotoOrVideoDismissPop();
                                            changeCamera2VideoMode();
                                            record();
                                        }
                                    } else {
                                        sendPtzPhotoOrVideoDismissPop();
                                        changeCamera2VideoMode();
                                        record();
                                    }
                                    break;
                                }
                            }
                        } else if ((value[2] & 255) == 0 || (value[2] & 255) == 1 || (value[2] & 255) == 2) {
                        }
                    } else if ((value[1] & 255) == 46) {
                        int i2 = value[2] & 255;
                        int scaleForlevel = value[3] & 255;
                        if (!getPtzStretchLensExclusion()) {
                            this.isResume = CameraUtils.getBosIsResume();
                            if (this.isResume) {
                                this.scaleForlevelPosition = 0;
                                if (scaleForlevel != 100) {
                                    if (this.queue.size() <= 1) {
                                        this.queueScaleForlevel = scaleForlevel;
                                        this.queue.add(0, Integer.valueOf(this.queueScaleForlevel));
                                        this.startSeekThread = true;
                                    } else if ((this.queue.get(1).intValue() - 100) * (this.queue.get(0).intValue() - 100) < 0) {
                                        this.yK1 = 0.0f;
                                        this.queue.clear();
                                        this.queueScaleForlevel = scaleForlevel;
                                        this.queue.add(0, Integer.valueOf(this.queueScaleForlevel));
                                        this.startSeekThread = false;
                                    } else {
                                        this.queueScaleForlevel = (int) ((((double) this.queueScaleForlevel) * 0.9d) + (((double) scaleForlevel) * 0.1d));
                                        this.queue.add(0, Integer.valueOf(this.queueScaleForlevel));
                                        this.startSeekThread = true;
                                    }
                                } else {
                                    Util.sendIntEventMessge(106503, String.valueOf((int) this.f85zK));
                                    this.yK1 = 0.0f;
                                    this.startSeekThread = false;
                                    this.queue.clear();
                                    this.queueTime.clear();
                                }
                                if (this.mHandler != null) {
                                    this.mHandler.removeMessages(10001);
                                }
                                this.mHandler.sendEmptyMessageDelayed(10001, 8000L);
                            }
                        }
                        break;
                    } else if ((value[1] & 255) == 47) {
                        int i3 = value[2] & 255;
                        int scaleForexposure2 = value[3] & 255;
                        if (!getPtzExposureExclusion()) {
                            this.isResume = CameraUtils.getBosIsResume();
                            if (this.isResume) {
                                this.scaleForExposurePosition = 0;
                                if (scaleForexposure2 != 100) {
                                    if (this.queueExposure.size() <= 1) {
                                        this.queueForlevel = scaleForexposure2;
                                        this.queueExposure.add(0, Integer.valueOf(this.queueForlevel));
                                        this.startSeekThreadExposure = true;
                                    } else if ((this.queueExposure.get(1).intValue() - 100) * (this.queueExposure.get(0).intValue() - 100) < 0) {
                                        this.yK1Exposure = 0.0f;
                                        this.queueExposure.clear();
                                        this.queueForlevel = scaleForexposure2;
                                        this.queueExposure.add(0, Integer.valueOf(this.queueForlevel));
                                        this.startSeekThreadExposure = false;
                                    } else {
                                        this.queueForlevel = (int) ((((double) this.queueForlevel) * 0.9d) + (((double) scaleForexposure2) * 0.1d));
                                        this.queueExposure.add(0, Integer.valueOf(this.queueForlevel));
                                        this.startSeekThreadExposure = true;
                                    }
                                } else {
                                    this.yK1Exposure = 0.0f;
                                    this.startSeekThreadExposure = false;
                                    this.queueExposure.clear();
                                    this.queueTimeExposure.clear();
                                }
                                if (this.mHandler != null) {
                                    while (this.mHandler.hasMessages(10000)) {
                                        this.mHandler.removeMessages(10000);
                                    }
                                }
                                this.mHandler.sendEmptyMessageDelayed(10000, 8000L);
                            }
                        }
                        break;
                    } else if ((value[1] & 255) == 48) {
                        if (this.connected) {
                            if ((value[2] & 255) == 1) {
                                BleByteUtil.actPTZSettingStateChange((byte) 48, (byte) 1);
                                CameraUtils.setCameraFocusing(true);
                            } else if ((value[2] & 255) == 0) {
                                BleByteUtil.actPTZSettingStateChange((byte) 48, (byte) 0);
                                CameraUtils.setCameraFocusing(false);
                                Util.sendIntEventMessge(106503, String.valueOf((int) this.f85zK));
                                Util.sendIntEventMessge(106512, String.valueOf((int) this.zKExposure));
                            } else if ((value[2] & 255) == 2) {
                                BleByteUtil.ackPTZPanorama((byte) 48, (byte) 2);
                                if (CameraUtils.getCurrentPageIndex() == 1) {
                                    Util.sendIntEventMessge(107410);
                                }
                            }
                        }
                        if ((value[2] & 255) == 1 && !getPtzCenterFoucusExclusion()) {
                            this.isResume = CameraUtils.getBosIsResume();
                            if (this.isResume) {
                                boolean isLongPressModeFocusCanUse = ((Boolean) SPUtils.get(getActivity(), "advance_set_ptz_long_press_focus", false)).booleanValue();
                                if (CameraUtils.getCurrentPageIndex() == 1 || CameraUtils.getCurrentPageIndex() == 2) {
                                    isLongPressModeFocusCanUse = true;
                                }
                                if (isLongPressModeFocusCanUse) {
                                    Util.sendIntEventMessge(106600);
                                    if (this.mHandler != null) {
                                        while (this.mHandler.hasMessages(10000)) {
                                            this.mHandler.removeMessages(10000);
                                        }
                                    }
                                    this.mHandler.sendEmptyMessageDelayed(10000, 8000L);
                                }
                            }
                            break;
                        }
                    }
                }
                break;
            case 120:
                this.connected = true;
                this.btnBleConnect.setImageResource(2130903128);
                break;
            case 121:
                showMainSearchPop(1);
                break;
        }
    }

    private void setFM210ImpellerModeZoom() {
        if (!getPtzStretchLensExclusionAnd210()) {
            this.isResume = CameraUtils.getBosIsResume();
            if (this.isResume) {
                if (this.deltaFM210 >= 1) {
                    this.deltaFM210 = 1;
                } else if (this.deltaFM210 <= -1) {
                    this.deltaFM210 = -1;
                }
                this.wtProScaleForlevel210 = this.deltaFM210 * 10;
                if (CameraUtils.getHandModelScaleValueWT() != 0.0f) {
                    this.wtProRealTimeValueStart210 = CameraUtils.getHandModelScaleValueWT();
                    this.wtProRealTimeValueEnd210 = this.wtProRealTimeValueStart210;
                    CameraUtils.setHandModelScaleValueWT(0);
                }
                this.wtProRealTimeValueStart210 = Double.valueOf(this.wtProRealTimeValueStart210 + Double.valueOf(this.wtProScaleForlevel210).doubleValue()).doubleValue();
                int mark_point_spacing = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                if (mark_point_spacing == 107021 && CameraUtils.getMarkPointUIIsVisible()) {
                    this.startSeekThreadNew210 = true;
                    this.startSeekThreadHandModel210 = false;
                    float markPointWtA = CameraUtils.getLlMarkPointWtA();
                    float markPointWtB = CameraUtils.getLlMarkPointWtB();
                    double maxWT = CameraUtils.getScaleScrollViewWTMaxNums() + 1.0d;
                    double realValueA = (((double) (markPointWtA - 1.0f)) * 1000.0d) / (maxWT - 1.0d);
                    double realValueB = (((double) (markPointWtB - 1.0f)) * 1000.0d) / (maxWT - 1.0d);
                    if (markPointWtA < markPointWtB) {
                        if (this.wtProRealTimeValueStart210 >= realValueB) {
                            this.wtProRealTimeValueStart210 = realValueB;
                        } else if (this.wtProRealTimeValueStart210 < realValueA) {
                            this.wtProRealTimeValueStart210 = realValueA;
                        }
                    } else if (this.wtProRealTimeValueStart210 >= realValueA) {
                        this.wtProRealTimeValueStart210 = realValueA;
                    } else if (this.wtProRealTimeValueStart210 < realValueB) {
                        this.wtProRealTimeValueStart210 = realValueB;
                    }
                } else {
                    if (this.wtProRealTimeValueStart210 >= 1000.0d) {
                        this.wtProRealTimeValueStart210 = 1000.0d;
                    } else if (this.wtProRealTimeValueStart210 < 0.0d) {
                        this.wtProRealTimeValueStart210 = 0.0d;
                    }
                    this.startSeekThreadNew210 = true;
                    this.startSeekThreadHandModel210 = false;
                }
                if (this.mHandler != null && this.mHandler.hasMessages(10001)) {
                    this.mHandler.removeMessages(10001);
                }
                this.mHandler.sendEmptyMessageDelayed(10001, 8000L);
            }
        }
    }

    public boolean isMarkRunning() {
        if (this.startMarkPointMfAToB.booleanValue() || this.startMarkPointMfBToA.booleanValue() || this.startMarkPointMfChangeTimeHalfSecondBoo.booleanValue() || this.startMarkPointMfChangeTimeHalfSecondBoo.booleanValue()) {
            return true;
        }
        return false;
    }

    private void setFM210ImpellerModeMf() {
        if (!getPtzStretchLensExclusionAnd210() && this.cameraManager.getCameraManagerType() == 2) {
            if (this.startMarkPointMfAToB.booleanValue() || this.startMarkPointMfBToA.booleanValue() || this.startMarkPointMfChangeTimeHalfSecondBoo.booleanValue() || this.startMarkPointMfChangeTimeHalfSecondBoo.booleanValue()) {
                EventBusUtil.sendEvent(new Event(133));
                return;
            }
            this.isResume = CameraUtils.getBosIsResume();
            if (this.isResume) {
                int maxMF = Util.getDrawScaleMFMax();
                if (this.deltaFM210 >= 1) {
                    this.deltaFM210 = 1;
                } else if (this.deltaFM210 <= -1) {
                    this.deltaFM210 = -1;
                }
                this.mfProScaleForlevel210 = this.deltaFM210;
                if (CameraUtils.getHandModelScaleValueMF() != 0.0f) {
                    this.mfProRealTimeValueStart210 = CameraUtils.getHandModelScaleValueMF();
                    this.mfProRealTimeValueEnd210 = this.mfProRealTimeValueStart210;
                    CameraUtils.setHandModelScaleValueMF(0);
                }
                this.mfProRealTimeValueStart210 = Double.valueOf(this.mfProRealTimeValueStart210 + Double.valueOf(this.mfProScaleForlevel210).doubleValue()).doubleValue();
                int mark_point_spacing = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
                if (mark_point_spacing == 107021 && CameraUtils.getMarkPointUIIsVisible()) {
                    this.startSeekThreadMF210 = true;
                    this.startSeekThreadHandModel210 = false;
                    float markPointMfA = CameraUtils.getLlMarkPointMfA();
                    float markPointMfB = CameraUtils.getLlMarkPointMfB();
                    if (markPointMfA < markPointMfB) {
                        if (this.mfProRealTimeValueStart210 >= (markPointMfB * 10.0f) + 10.0f) {
                            this.mfProRealTimeValueStart210 = (markPointMfB * 10.0f) + 10.0f;
                            this.mfProRealTimeValueEnd210 = this.mfProRealTimeValueStart210;
                            this.startSeekThreadMF210 = false;
                            Util.sendIntEventMessge(107762, String.valueOf(markPointMfB));
                        } else if (this.mfProRealTimeValueStart210 < (markPointMfA * 10.0f) + 10.0f) {
                            this.mfProRealTimeValueStart210 = (markPointMfA * 10.0f) + 10.0f;
                            this.mfProRealTimeValueEnd210 = this.mfProRealTimeValueStart210;
                            this.startSeekThreadMF210 = false;
                            Util.sendIntEventMessge(107762, String.valueOf(markPointMfA));
                        }
                    } else if (this.mfProRealTimeValueStart210 >= (markPointMfA * 10.0f) + 10.0f) {
                        this.mfProRealTimeValueStart210 = (markPointMfA * 10.0f) + 10.0f;
                        this.mfProRealTimeValueEnd210 = this.mfProRealTimeValueStart210;
                        this.startSeekThreadMF210 = false;
                        Util.sendIntEventMessge(107762, String.valueOf(markPointMfA));
                    } else if (this.mfProRealTimeValueStart210 < (markPointMfB * 10.0f) + 10.0f) {
                        this.mfProRealTimeValueStart210 = (markPointMfB * 10.0f) + 10.0f;
                        this.mfProRealTimeValueEnd210 = this.mfProRealTimeValueStart210;
                        this.startSeekThreadMF210 = false;
                        Util.sendIntEventMessge(107762, String.valueOf(markPointMfB));
                    }
                } else {
                    if (this.mfProRealTimeValueStart210 >= maxMF) {
                        this.mfProRealTimeValueStart210 = maxMF;
                    } else if (this.mfProRealTimeValueStart210 < 0.0d) {
                        this.mfProRealTimeValueStart210 = 0.0d;
                    }
                    this.startSeekThreadMF210 = true;
                    this.startSeekThreadHandModel210 = false;
                }
                if (this.mHandler != null) {
                    while (this.mHandler.hasMessages(10000)) {
                        this.mHandler.removeMessages(10000);
                    }
                }
                this.mHandler.sendEmptyMessageDelayed(10000, 8000L);
            }
        }
    }

    class SeekZoomThreed210 extends Thread {
        SeekZoomThreed210() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                if (FVBottomBarFragment.this.startSeekThreadNew210.booleanValue()) {
                    int zoom_velocity_medium_or_slow = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                    if (zoom_velocity_medium_or_slow == 107094) {
                        FVBottomBarFragment.this.wtProRealTimeValueEnd210 *= 0.965d;
                        FVBottomBarFragment.this.wtProRealTimeValueEnd210 += 0.035d * FVBottomBarFragment.this.wtProRealTimeValueStart210;
                    } else {
                        FVBottomBarFragment.this.wtProRealTimeValueEnd210 *= 0.98d;
                        FVBottomBarFragment.this.wtProRealTimeValueEnd210 += 0.02d * FVBottomBarFragment.this.wtProRealTimeValueStart210;
                    }
                    boolean manualOptionOpened = CameraUtils.getCameraHandModel();
                    if (!manualOptionOpened || CameraUtils.getHandModelVisibleStateValue() != 6.0f) {
                        if (FVBottomBarFragment.this.wtProScaleForlevel210 >= 0) {
                            Util.sendIntEventMessge(106501, String.valueOf((int) (FVBottomBarFragment.this.wtProRealTimeValueEnd210 + 10.0d)));
                        } else {
                            Util.sendIntEventMessge(106501, String.valueOf((int) FVBottomBarFragment.this.wtProRealTimeValueEnd210));
                        }
                    } else {
                        int maxWT = (Util.getDrawScaleWTMax() / 10) * 10;
                        int timeWT = ((int) (FVBottomBarFragment.this.wtProRealTimeValueEnd210 * ((double) maxWT))) / 1000;
                        if (Math.abs(1000.0d - FVBottomBarFragment.this.wtProRealTimeValueEnd210) < 5.0d) {
                            timeWT = maxWT;
                        }
                        if (FVBottomBarFragment.this.timeWTOld != timeWT) {
                            Util.sendIntEventMessge(107304, String.valueOf(timeWT));
                        }
                        FVBottomBarFragment.this.timeWTOld = timeWT;
                    }
                    if (Math.abs(FVBottomBarFragment.this.wtProRealTimeValueEnd210 - FVBottomBarFragment.this.wtProRealTimeValueStart210) < 0.01d) {
                        FVBottomBarFragment.this.startSeekThreadNew210 = false;
                    }
                    try {
                        Thread.sleep(10L);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    class SeekThreed extends Thread {
        SeekThreed() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            double startMF;
            double endMF;
            while (!Thread.currentThread().isInterrupted()) {
                if (FVBottomBarFragment.this.startSeekThreadHandModel210.booleanValue()) {
                    if (FVBottomBarFragment.this.queueHandModel.size() > 0) {
                        if (!FVBottomBarFragment.this.queueHandModel.contains(null) && (FVBottomBarFragment.this.queueHandModel.contains(4) || FVBottomBarFragment.this.queueHandModel.contains(-4))) {
                            FVBottomBarFragment.this.queueHandModelPosition = ((Integer) FVBottomBarFragment.this.queueHandModel.get(0)).intValue();
                            FVBottomBarFragment.this.queueHandModel.remove(0);
                            int delta = FVBottomBarFragment.this.queueHandModelPosition;
                            int delta2 = delta / 2;
                            if (CameraUtils.getFrameLayerNumber() == 0) {
                                Util.sendIntEventMessge(107214, String.valueOf(delta2));
                            }
                        }
                    } else {
                        FVBottomBarFragment.this.queueHandModel.clear();
                        FVBottomBarFragment.this.startSeekThreadHandModel210 = false;
                        FVBottomBarFragment.this.sleepMillis = 100L;
                    }
                    try {
                        Thread.sleep(FVBottomBarFragment.this.sleepMillis);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                } else if (!FVBottomBarFragment.this.startSeekThreadNew300.booleanValue()) {
                    if (!FVBottomBarFragment.this.startSeekThread300.booleanValue()) {
                        if (!FVBottomBarFragment.this.startSeekThread210.booleanValue()) {
                            if (!FVBottomBarFragment.this.startSeekThreadMF210.booleanValue()) {
                                if (!FVBottomBarFragment.this.startSeekThreadExposure300.booleanValue()) {
                                    if (!FVBottomBarFragment.this.startSeekThread.booleanValue()) {
                                        if (!FVBottomBarFragment.this.startSeekThreadExposure.booleanValue()) {
                                            if (!FVBottomBarFragment.this.startHitchCockVideo.booleanValue()) {
                                                if (!FVBottomBarFragment.this.startMarkPointMfChangeTimeHalfSecondBoo.booleanValue()) {
                                                    if (!FVBottomBarFragment.this.startMarkPointMfAToB.booleanValue()) {
                                                        if (FVBottomBarFragment.this.startMarkPointMfBToA.booleanValue()) {
                                                            float markPointMfA = CameraUtils.getLlMarkPointMfA();
                                                            CameraUtils.getLlMarkPointMfB();
                                                            double endMF2 = markPointMfA;
                                                            double markPointMfRatio = 0.99d;
                                                            int changeSmooth = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "camera_mark_point_change_smooth", 0)).intValue();
                                                            if (changeSmooth == 0) {
                                                                markPointMfRatio = 0.99d;
                                                            } else if (changeSmooth == 1) {
                                                                markPointMfRatio = 0.985d;
                                                            } else if (changeSmooth == 2) {
                                                                markPointMfRatio = 0.98d;
                                                            } else if (changeSmooth == 3) {
                                                                markPointMfRatio = 0.975d;
                                                            } else if (changeSmooth == 4) {
                                                                markPointMfRatio = 0.97d;
                                                            } else if (changeSmooth == 5) {
                                                                markPointMfRatio = 0.965d;
                                                            }
                                                            if (FVBottomBarFragment.this.startMarkPointAMF < endMF2) {
                                                                FVBottomBarFragment.this.startMarkPointAMF *= markPointMfRatio;
                                                                FVBottomBarFragment.this.startMarkPointAMF += (1.0d - markPointMfRatio) * endMF2;
                                                                if (FVBottomBarFragment.this.startMarkPointAMF > CameraUtils.getScaleScrollViewMFMaxNums()) {
                                                                    FVBottomBarFragment.this.startMarkPointAMF = CameraUtils.getScaleScrollViewMFMaxNums();
                                                                    FVBottomBarFragment.this.startMarkPointMfBToA = false;
                                                                    FVBottomBarFragment.this.startMarkPointMfAToB = false;
                                                                    FVBottomBarFragment.this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                                                                }
                                                                FVBottomBarFragment.this.sendToHandlerHitchCock(337, Float.valueOf((float) FVBottomBarFragment.this.startMarkPointAMF));
                                                            } else {
                                                                FVBottomBarFragment.this.startMarkPointAMF *= markPointMfRatio;
                                                                FVBottomBarFragment.this.startMarkPointAMF += (1.0d - markPointMfRatio) * endMF2;
                                                                if (FVBottomBarFragment.this.startMarkPointAMF < 0.0d) {
                                                                    FVBottomBarFragment.this.startMarkPointAMF = 0.0d;
                                                                    FVBottomBarFragment.this.startMarkPointMfBToA = false;
                                                                    FVBottomBarFragment.this.startMarkPointMfAToB = false;
                                                                    FVBottomBarFragment.this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                                                                }
                                                                FVBottomBarFragment.this.sendToHandlerHitchCock(337, Float.valueOf((float) FVBottomBarFragment.this.startMarkPointAMF));
                                                            }
                                                            if (Math.abs(FVBottomBarFragment.this.startMarkPointAMF - endMF2) < 0.015d) {
                                                                FVBottomBarFragment.this.startMarkPointMfBToA = false;
                                                                FVBottomBarFragment.this.startMarkPointMfAToB = false;
                                                                FVBottomBarFragment.this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                                                                FVBottomBarFragment.this.sendToHandlerHitchCock(338, String.valueOf(markPointMfA));
                                                            }
                                                            int changeSpeed = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "camera_mark_point_change_speed", 3)).intValue();
                                                            int sleepTime = 10 - changeSpeed;
                                                            try {
                                                                Thread.sleep(sleepTime);
                                                            } catch (InterruptedException e2) {
                                                                Thread.currentThread().interrupt();
                                                            }
                                                        }
                                                    } else {
                                                        float markPointMfB = CameraUtils.getLlMarkPointMfB();
                                                        CameraUtils.getLlMarkPointMfA();
                                                        double endMF3 = markPointMfB;
                                                        double markPointMfRatio2 = 0.99d;
                                                        int changeSmooth2 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "camera_mark_point_change_smooth", 0)).intValue();
                                                        if (changeSmooth2 == 0) {
                                                            markPointMfRatio2 = 0.99d;
                                                        } else if (changeSmooth2 == 1) {
                                                            markPointMfRatio2 = 0.985d;
                                                        } else if (changeSmooth2 == 2) {
                                                            markPointMfRatio2 = 0.98d;
                                                        } else if (changeSmooth2 == 3) {
                                                            markPointMfRatio2 = 0.975d;
                                                        } else if (changeSmooth2 == 4) {
                                                            markPointMfRatio2 = 0.97d;
                                                        } else if (changeSmooth2 == 5) {
                                                            markPointMfRatio2 = 0.965d;
                                                        }
                                                        if (FVBottomBarFragment.this.startMarkPointAMF < endMF3) {
                                                            FVBottomBarFragment.this.startMarkPointAMF *= markPointMfRatio2;
                                                            FVBottomBarFragment.this.startMarkPointAMF += (1.0d - markPointMfRatio2) * endMF3;
                                                            if (FVBottomBarFragment.this.startMarkPointAMF > CameraUtils.getScaleScrollViewMFMaxNums()) {
                                                                FVBottomBarFragment.this.startMarkPointAMF = CameraUtils.getScaleScrollViewMFMaxNums();
                                                                FVBottomBarFragment.this.startMarkPointMfAToB = false;
                                                                FVBottomBarFragment.this.startMarkPointMfBToA = false;
                                                                FVBottomBarFragment.this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                                                                FVBottomBarFragment.this.startMarkPointMfAToB = false;
                                                                FVBottomBarFragment.this.startMarkPointMfBToA = false;
                                                            }
                                                            FVBottomBarFragment.this.sendToHandlerHitchCock(337, Float.valueOf((float) FVBottomBarFragment.this.startMarkPointAMF));
                                                        } else {
                                                            FVBottomBarFragment.this.startMarkPointAMF *= markPointMfRatio2;
                                                            FVBottomBarFragment.this.startMarkPointAMF += (1.0d - markPointMfRatio2) * endMF3;
                                                            if (FVBottomBarFragment.this.startMarkPointAMF < 0.0d) {
                                                                FVBottomBarFragment.this.startMarkPointAMF = 0.0d;
                                                                FVBottomBarFragment.this.startMarkPointMfAToB = false;
                                                                FVBottomBarFragment.this.startMarkPointMfBToA = false;
                                                                FVBottomBarFragment.this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                                                            }
                                                            FVBottomBarFragment.this.sendToHandlerHitchCock(337, Float.valueOf((float) FVBottomBarFragment.this.startMarkPointAMF));
                                                        }
                                                        if (Math.abs(FVBottomBarFragment.this.startMarkPointAMF - endMF3) < 0.015d) {
                                                            FVBottomBarFragment.this.startMarkPointMfAToB = false;
                                                            FVBottomBarFragment.this.startMarkPointMfBToA = false;
                                                            FVBottomBarFragment.this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                                                            FVBottomBarFragment.this.sendToHandlerHitchCock(338, String.valueOf(markPointMfB));
                                                        }
                                                        int changeSpeed2 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "camera_mark_point_change_speed", 3)).intValue();
                                                        int sleepTime2 = 10 - changeSpeed2;
                                                        try {
                                                            Thread.sleep(sleepTime2);
                                                        } catch (InterruptedException e3) {
                                                            Thread.currentThread().interrupt();
                                                        }
                                                    }
                                                } else {
                                                    float markPointMfB2 = CameraUtils.getLlMarkPointMfB();
                                                    float markPointMfA2 = CameraUtils.getLlMarkPointMfA();
                                                    if (FVBottomBarFragment.this.startMarkPointAToB.booleanValue()) {
                                                        startMF = markPointMfA2;
                                                        endMF = markPointMfB2;
                                                    } else {
                                                        startMF = markPointMfB2;
                                                        endMF = markPointMfA2;
                                                    }
                                                    double rangeMF = Math.abs(startMF - endMF);
                                                    double rangOneRangeMF = rangeMF / ((double) 16);
                                                    if (startMF < endMF) {
                                                        FVBottomBarFragment.this.startMarkPointMFHalfSecondValue += rangOneRangeMF;
                                                        if (FVBottomBarFragment.this.startMarkPointMFHalfSecondValue > endMF) {
                                                            FVBottomBarFragment.this.startMarkPointMFHalfSecondValue = endMF;
                                                            FVBottomBarFragment.this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                                                            FVBottomBarFragment.this.startMarkPointMfAToB = false;
                                                            FVBottomBarFragment.this.startMarkPointMfBToA = false;
                                                        }
                                                        FVBottomBarFragment.this.sendToHandlerHitchCock(337, Float.valueOf((float) FVBottomBarFragment.this.startMarkPointMFHalfSecondValue));
                                                    } else if (startMF >= endMF) {
                                                        FVBottomBarFragment.this.startMarkPointMFHalfSecondValue -= rangOneRangeMF;
                                                        if (FVBottomBarFragment.this.startMarkPointMFHalfSecondValue < endMF) {
                                                            FVBottomBarFragment.this.startMarkPointMFHalfSecondValue = endMF;
                                                            FVBottomBarFragment.this.startMarkPointMfChangeTimeHalfSecondBoo = false;
                                                            FVBottomBarFragment.this.startMarkPointMfAToB = false;
                                                            FVBottomBarFragment.this.startMarkPointMfBToA = false;
                                                        }
                                                        FVBottomBarFragment.this.sendToHandlerHitchCock(337, Float.valueOf((float) FVBottomBarFragment.this.startMarkPointMFHalfSecondValue));
                                                    }
                                                    try {
                                                        Thread.sleep(30L);
                                                    } catch (InterruptedException e4) {
                                                        Thread.currentThread().interrupt();
                                                    }
                                                }
                                            } else {
                                                double startWT = CameraUtils.getHitchCockStartPlaceWT();
                                                double startMF2 = CameraUtils.getHitchCockStartPlaceMF();
                                                double endWT = CameraUtils.getHitchCockEndPlaceWT();
                                                double endMF4 = CameraUtils.getHitchCockEndPlaceMF();
                                                double time = CameraUtils.getHitchCockVideoTime();
                                                double rangeWT = Math.abs(startWT - endWT);
                                                double rangeMF2 = Math.abs(startMF2 - endMF4);
                                                int nums = (((int) time) * 1000) / 30;
                                                double rangOneRangeWT = rangeWT / ((double) nums);
                                                double rangOneRangeMF2 = rangeMF2 / ((double) nums);
                                                if (startWT < endWT) {
                                                    if (FVBottomBarFragment.this.startRealTimeWT >= endWT) {
                                                        FVBottomBarFragment.this.startHitchCockVideoWT = false;
                                                    } else {
                                                        FVBottomBarFragment.this.startRealTimeWT += rangOneRangeWT;
                                                        if (FVBottomBarFragment.this.cameraManager.getCameraManagerType() == 1) {
                                                            if (FVBottomBarFragment.this.startRealTimeWT > CameraUtils.getScaleScrollViewTradWTMaxNums()) {
                                                                FVBottomBarFragment.this.startRealTimeWT = CameraUtils.getScaleScrollViewTradWTMaxNums();
                                                            }
                                                            FVBottomBarFragment.this.sendToHandlerHitchCock(310, Float.valueOf((int) FVBottomBarFragment.this.startRealTimeWT));
                                                        } else {
                                                            if (FVBottomBarFragment.this.startRealTimeWT > CameraUtils.getScaleScrollViewWTMaxNums() + 1.0d) {
                                                                FVBottomBarFragment.this.startRealTimeWT = CameraUtils.getScaleScrollViewWTMaxNums() + 1.0d;
                                                            }
                                                            FVBottomBarFragment.this.sendToHandlerHitchCock(310, Float.valueOf((float) FVBottomBarFragment.this.startRealTimeWT));
                                                        }
                                                    }
                                                } else if (startWT == endWT || FVBottomBarFragment.this.startRealTimeWT <= endWT) {
                                                    FVBottomBarFragment.this.startHitchCockVideoWT = false;
                                                } else {
                                                    FVBottomBarFragment.this.startRealTimeWT -= rangOneRangeWT;
                                                    if (FVBottomBarFragment.this.cameraManager.getCameraManagerType() == 1) {
                                                        if (FVBottomBarFragment.this.startRealTimeWT < 0.0d) {
                                                            FVBottomBarFragment.this.startRealTimeWT = 0.0d;
                                                        }
                                                        FVBottomBarFragment.this.sendToHandlerHitchCock(310, Float.valueOf((int) FVBottomBarFragment.this.startRealTimeWT));
                                                    } else {
                                                        if (FVBottomBarFragment.this.startRealTimeWT < 1.0d) {
                                                            FVBottomBarFragment.this.startRealTimeWT = 1.0d;
                                                        }
                                                        FVBottomBarFragment.this.sendToHandlerHitchCock(310, Float.valueOf((float) FVBottomBarFragment.this.startRealTimeWT));
                                                    }
                                                }
                                                if (!CameraUtils.getHitchCockStartPlaceStringMF().equals("AF")) {
                                                    if (startMF2 < endMF4) {
                                                        if (FVBottomBarFragment.this.startRealTimeMF >= endMF4) {
                                                            FVBottomBarFragment.this.startHitchCockVideoMF = false;
                                                        } else {
                                                            FVBottomBarFragment.this.startRealTimeMF += rangOneRangeMF2;
                                                            if (FVBottomBarFragment.this.startRealTimeMF > CameraUtils.getScaleScrollViewMFMaxNums()) {
                                                                FVBottomBarFragment.this.startRealTimeMF = CameraUtils.getScaleScrollViewMFMaxNums();
                                                            }
                                                            FVBottomBarFragment.this.sendToHandlerHitchCock(320, Float.valueOf((float) FVBottomBarFragment.this.startRealTimeMF));
                                                        }
                                                    } else if (startMF2 == endMF4 || FVBottomBarFragment.this.startRealTimeMF <= endMF4) {
                                                        FVBottomBarFragment.this.startHitchCockVideoMF = false;
                                                    } else {
                                                        FVBottomBarFragment.this.startRealTimeMF -= rangOneRangeMF2;
                                                        if (FVBottomBarFragment.this.startRealTimeMF < 0.0d) {
                                                            FVBottomBarFragment.this.startRealTimeMF = 0.0d;
                                                        }
                                                        FVBottomBarFragment.this.sendToHandlerHitchCock(320, Float.valueOf((float) FVBottomBarFragment.this.startRealTimeMF));
                                                    }
                                                }
                                                if (!FVBottomBarFragment.this.startHitchCockVideoWT.booleanValue() && !FVBottomBarFragment.this.startHitchCockVideoMF.booleanValue()) {
                                                    FVBottomBarFragment.this.startHitchCockVideo = false;
                                                    Util.sendIntEventMessge(107604);
                                                    Log.e("----------------", "----------   6666  7777  8888  9999  0000   false  false  false  false  false  ");
                                                }
                                                if (FVBottomBarFragment.this.cameraManager.getCameraManagerType() == 2) {
                                                    int cameraLevel = FVCameraManager.GetCameraLevel(FVBottomBarFragment.this.mContext);
                                                    if (cameraLevel == 2) {
                                                        if (!FVBottomBarFragment.this.startHitchCockVideoWT.booleanValue()) {
                                                            FVBottomBarFragment.this.startHitchCockVideo = false;
                                                            Util.sendIntEventMessge(107604);
                                                        }
                                                    } else if (!FVBottomBarFragment.this.startHitchCockVideoWT.booleanValue()) {
                                                        FVBottomBarFragment.this.startHitchCockVideo = false;
                                                        Util.sendIntEventMessge(107604);
                                                        Log.e("----------------", "----------   6666  7777  8888  9999  0000  cameraTwo  false  false  false  false  false  ");
                                                    }
                                                } else {
                                                    if (!FVBottomBarFragment.this.startHitchCockVideoWT.booleanValue()) {
                                                        FVBottomBarFragment.this.startHitchCockVideo = false;
                                                        Util.sendIntEventMessge(107605);
                                                    }
                                                    Log.e("----------------", "----------   6666  7777  8888  9999  0000  cameraOne  false  false  false  false  false  ");
                                                }
                                                try {
                                                    Thread.sleep(30L);
                                                } catch (InterruptedException e5) {
                                                    Thread.currentThread().interrupt();
                                                }
                                            }
                                        } else {
                                            FVBottomBarFragment.access$5008(FVBottomBarFragment.this);
                                            if (FVBottomBarFragment.this.scaleForExposurePosition != 1 || FVBottomBarFragment.this.queueExposure.size() <= 0) {
                                                if (FVBottomBarFragment.this.scaleForExposurePosition >= 13) {
                                                    FVBottomBarFragment.this.startSeekThreadExposure = false;
                                                    Util.sendIntEventMessge(106512, String.valueOf((int) FVBottomBarFragment.this.zKExposure));
                                                } else {
                                                    if (CameraUtils.getCameraHandModel()) {
                                                        FVBottomBarFragment.this.yK1Exposure = (float) (0.006d * ((double) (FVBottomBarFragment.this.queuePositionExposure - 100)));
                                                    } else {
                                                        FVBottomBarFragment.this.yK1Exposure = (float) (0.003d * ((double) (FVBottomBarFragment.this.queuePositionExposure - 100)));
                                                    }
                                                    FVBottomBarFragment.this.zKExposure += FVBottomBarFragment.this.yK1Exposure;
                                                    if (FVBottomBarFragment.this.zKExposure > 100.0f) {
                                                        FVBottomBarFragment.this.zKExposure = 100.0f;
                                                    }
                                                    if (FVBottomBarFragment.this.zKExposure < 0.0f) {
                                                        FVBottomBarFragment.this.zKExposure = 0.0f;
                                                    }
                                                    Util.sendIntEventMessge(106510, String.valueOf((int) FVBottomBarFragment.this.zKExposure));
                                                }
                                            } else {
                                                if (CameraUtils.getCamExposureLengthProgress() != -1) {
                                                    FVBottomBarFragment.this.queuePositionExposure = CameraUtils.getCamExposureLengthProgress();
                                                    FVBottomBarFragment.this.zKExposure = FVBottomBarFragment.this.queuePositionExposure;
                                                    CameraUtils.setCamExposureLengthProgress(-1);
                                                } else {
                                                    FVBottomBarFragment.this.queuePositionExposure = ((Integer) FVBottomBarFragment.this.queueExposure.get(0)).intValue();
                                                }
                                                if (FVBottomBarFragment.this.queueExposure.size() > 0) {
                                                    if (CameraUtils.getCameraHandModel()) {
                                                        FVBottomBarFragment.this.yK1Exposure = (float) ((0.9d * ((double) FVBottomBarFragment.this.yK1Exposure)) + (6.000000000000001E-4d * ((double) (FVBottomBarFragment.this.queuePositionExposure - 100))));
                                                    } else {
                                                        FVBottomBarFragment.this.yK1Exposure = (float) ((0.9d * ((double) FVBottomBarFragment.this.yK1Exposure)) + (3.0000000000000003E-4d * ((double) (FVBottomBarFragment.this.queuePositionExposure - 100))));
                                                    }
                                                    FVBottomBarFragment.this.zKExposure += FVBottomBarFragment.this.yK1Exposure;
                                                    if (FVBottomBarFragment.this.zKExposure > 100.0f) {
                                                        FVBottomBarFragment.this.zKExposure = 100.0f;
                                                    }
                                                    if (FVBottomBarFragment.this.zKExposure < 0.0f) {
                                                        FVBottomBarFragment.this.zKExposure = 0.0f;
                                                    }
                                                    Util.sendIntEventMessge(106510, String.valueOf((int) FVBottomBarFragment.this.zKExposure));
                                                }
                                            }
                                            try {
                                                Thread.sleep(15L);
                                            } catch (InterruptedException e6) {
                                                Thread.currentThread().interrupt();
                                            }
                                        }
                                    } else {
                                        FVBottomBarFragment.access$4008(FVBottomBarFragment.this);
                                        if (FVBottomBarFragment.this.scaleForlevelPosition != 1 || FVBottomBarFragment.this.queue.size() <= 0) {
                                            if (FVBottomBarFragment.this.scaleForlevelPosition >= 13) {
                                                FVBottomBarFragment.this.startSeekThread = false;
                                                Util.sendIntEventMessge(106503, String.valueOf((int) (FVBottomBarFragment.this.f85zK * 10.0f)));
                                            } else {
                                                if (CameraUtils.getCameraHandModel()) {
                                                    int zoom_velocity_medium_or_slow = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                                                    if (zoom_velocity_medium_or_slow == 107094) {
                                                        FVBottomBarFragment.this.yK1 = (float) (0.003d * ((double) (FVBottomBarFragment.this.queuePosition - 100)));
                                                    } else {
                                                        FVBottomBarFragment.this.yK1 = (float) (0.002d * ((double) (FVBottomBarFragment.this.queuePosition - 100)));
                                                    }
                                                } else {
                                                    int zoom_velocity_medium_or_slow2 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                                                    if (zoom_velocity_medium_or_slow2 == 107094) {
                                                        FVBottomBarFragment.this.yK1 = (float) (0.003d * ((double) (FVBottomBarFragment.this.queuePosition - 100)));
                                                    } else {
                                                        FVBottomBarFragment.this.yK1 = (float) (0.002d * ((double) (FVBottomBarFragment.this.queuePosition - 100)));
                                                    }
                                                }
                                                FVBottomBarFragment.this.f85zK += FVBottomBarFragment.this.yK1;
                                                if (FVBottomBarFragment.this.f85zK > 100.0f) {
                                                    FVBottomBarFragment.this.f85zK = 100.0f;
                                                }
                                                if (FVBottomBarFragment.this.f85zK < 0.0f) {
                                                    FVBottomBarFragment.this.f85zK = 0.0f;
                                                }
                                                Util.sendIntEventMessge(106501, String.valueOf((int) (FVBottomBarFragment.this.f85zK * 10.0f)));
                                                Log.e("------------------", "-------777----  FM200镜头拉伸  FM200镜头拉伸  FM200镜头拉伸 --------");
                                            }
                                        } else {
                                            if (CameraUtils.getCamLengthProgress() != -1) {
                                                FVBottomBarFragment.this.queuePosition = CameraUtils.getCamLengthProgress() / 10;
                                                FVBottomBarFragment.this.f85zK = FVBottomBarFragment.this.queuePosition;
                                                CameraUtils.setCamLengthProgress(-1);
                                            } else {
                                                FVBottomBarFragment.this.queuePosition = ((Integer) FVBottomBarFragment.this.queue.get(0)).intValue();
                                            }
                                            if (FVBottomBarFragment.this.queue.size() > 0) {
                                                if (CameraUtils.getCameraHandModel()) {
                                                    int zoom_velocity_medium_or_slow3 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                                                    if (zoom_velocity_medium_or_slow3 == 107094) {
                                                        FVBottomBarFragment.this.yK1 = (float) ((0.9d * ((double) FVBottomBarFragment.this.yK1)) + (3.0000000000000003E-4d * ((double) (FVBottomBarFragment.this.queuePosition - 100))));
                                                    } else {
                                                        FVBottomBarFragment.this.yK1 = (float) ((0.9d * ((double) FVBottomBarFragment.this.yK1)) + (2.0E-4d * ((double) (FVBottomBarFragment.this.queuePosition - 100))));
                                                    }
                                                } else {
                                                    int zoom_velocity_medium_or_slow4 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                                                    if (zoom_velocity_medium_or_slow4 == 107094) {
                                                        FVBottomBarFragment.this.yK1 = (float) ((0.9d * ((double) FVBottomBarFragment.this.yK1)) + (3.0000000000000003E-4d * ((double) (FVBottomBarFragment.this.queuePosition - 100))));
                                                    } else {
                                                        FVBottomBarFragment.this.yK1 = (float) ((0.9d * ((double) FVBottomBarFragment.this.yK1)) + (2.0E-4d * ((double) (FVBottomBarFragment.this.queuePosition - 100))));
                                                    }
                                                }
                                                FVBottomBarFragment.this.f85zK += FVBottomBarFragment.this.yK1;
                                                if (FVBottomBarFragment.this.f85zK > 100.0f) {
                                                    FVBottomBarFragment.this.f85zK = 100.0f;
                                                }
                                                if (FVBottomBarFragment.this.f85zK < 0.0f) {
                                                    FVBottomBarFragment.this.f85zK = 0.0f;
                                                }
                                                Util.sendIntEventMessge(106501, String.valueOf((int) (FVBottomBarFragment.this.f85zK * 10.0f)));
                                                Log.e("------------------", "-------777----  FM200镜头拉伸  FM200镜头拉伸  FM200镜头拉伸 --------");
                                            }
                                        }
                                        try {
                                            Thread.sleep(15L);
                                        } catch (InterruptedException e7) {
                                            Thread.currentThread().interrupt();
                                        }
                                    }
                                } else {
                                    FVBottomBarFragment.access$5008(FVBottomBarFragment.this);
                                    if (FVBottomBarFragment.this.scaleForExposurePosition != 1 || FVBottomBarFragment.this.queueExposure.size() <= 0) {
                                        if (FVBottomBarFragment.this.scaleForExposurePosition >= 13) {
                                            FVBottomBarFragment.this.startSeekThreadExposure300 = false;
                                            Util.sendIntEventMessge(106512, String.valueOf((int) FVBottomBarFragment.this.zKExposure));
                                        } else {
                                            FVBottomBarFragment.this.yK1Exposure = (float) (0.18d * ((double) FVBottomBarFragment.this.queuePositionExposure));
                                            FVBottomBarFragment.this.zKExposure += FVBottomBarFragment.this.yK1Exposure;
                                            if (FVBottomBarFragment.this.zKExposure > 100.0f) {
                                                FVBottomBarFragment.this.zKExposure = 100.0f;
                                            }
                                            if (FVBottomBarFragment.this.zKExposure < 0.0f) {
                                                FVBottomBarFragment.this.zKExposure = 0.0f;
                                            }
                                            Util.sendIntEventMessge(106510, String.valueOf((int) FVBottomBarFragment.this.zKExposure));
                                        }
                                    } else {
                                        if (CameraUtils.getCamExposureLengthProgress() != -1) {
                                            FVBottomBarFragment.this.queuePositionExposure = CameraUtils.getCamExposureLengthProgress();
                                            FVBottomBarFragment.this.zKExposure = FVBottomBarFragment.this.queuePositionExposure;
                                            CameraUtils.setCamExposureLengthProgress(-1);
                                        } else {
                                            FVBottomBarFragment.this.queuePositionExposure = ((Integer) FVBottomBarFragment.this.queueExposure.get(0)).intValue();
                                        }
                                        if (FVBottomBarFragment.this.queueExposure.size() > 0) {
                                            FVBottomBarFragment.this.yK1Exposure = (float) ((0.8d * ((double) FVBottomBarFragment.this.yK1Exposure)) + (0.036d * ((double) FVBottomBarFragment.this.queuePositionExposure)));
                                            FVBottomBarFragment.this.zKExposure += FVBottomBarFragment.this.yK1Exposure;
                                            if (FVBottomBarFragment.this.zKExposure > 100.0f) {
                                                FVBottomBarFragment.this.zKExposure = 100.0f;
                                            }
                                            if (FVBottomBarFragment.this.zKExposure < 0.0f) {
                                                FVBottomBarFragment.this.zKExposure = 0.0f;
                                            }
                                            Util.sendIntEventMessge(106510, String.valueOf((int) FVBottomBarFragment.this.zKExposure));
                                        }
                                    }
                                    try {
                                        Thread.sleep(15L);
                                    } catch (InterruptedException e8) {
                                        Thread.currentThread().interrupt();
                                    }
                                }
                            } else {
                                FVBottomBarFragment.this.mfProRealTimeValueEnd210 *= 0.965d;
                                FVBottomBarFragment.this.mfProRealTimeValueEnd210 += 0.035d * FVBottomBarFragment.this.mfProRealTimeValueStart210;
                                if (FVBottomBarFragment.this.mfProRealTimeValueEnd210Old != ((int) FVBottomBarFragment.this.mfProRealTimeValueEnd210)) {
                                    Log.e("----------------", "------------  8596  3269  8751  0258  ---------  MF: " + ((int) FVBottomBarFragment.this.mfProRealTimeValueEnd210));
                                    if (FVBottomBarFragment.this.mfProScaleForlevel210 >= 0) {
                                        Util.sendIntEventMessge(106514, String.valueOf(((int) FVBottomBarFragment.this.mfProRealTimeValueEnd210) + 1));
                                    } else {
                                        Util.sendIntEventMessge(106514, String.valueOf((int) FVBottomBarFragment.this.mfProRealTimeValueEnd210));
                                    }
                                }
                                FVBottomBarFragment.this.mfProRealTimeValueEnd210Old = (int) FVBottomBarFragment.this.mfProRealTimeValueEnd210;
                                if (Math.abs(FVBottomBarFragment.this.mfProRealTimeValueEnd210 - FVBottomBarFragment.this.mfProRealTimeValueStart210) < 0.01d) {
                                    FVBottomBarFragment.this.startSeekThreadMF210 = false;
                                }
                                try {
                                    Thread.sleep(10L);
                                } catch (InterruptedException e9) {
                                    Thread.currentThread().interrupt();
                                }
                            }
                        } else {
                            FVBottomBarFragment.access$4008(FVBottomBarFragment.this);
                            if (FVBottomBarFragment.this.scaleForlevelPosition != 1 || FVBottomBarFragment.this.queue.size() <= 0) {
                                if (FVBottomBarFragment.this.scaleForlevelPosition >= 13) {
                                    FVBottomBarFragment.this.startSeekThread210 = false;
                                    Util.sendIntEventMessge(106503, String.valueOf((int) FVBottomBarFragment.this.f85zK));
                                } else {
                                    int zoom_velocity_medium_or_slow5 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                                    if (zoom_velocity_medium_or_slow5 == 107094) {
                                        FVBottomBarFragment.this.yK1 = (float) (0.18d * ((double) FVBottomBarFragment.this.queuePosition));
                                    } else {
                                        FVBottomBarFragment.this.yK1 = (float) (0.12d * ((double) FVBottomBarFragment.this.queuePosition));
                                    }
                                    FVBottomBarFragment.this.f85zK += FVBottomBarFragment.this.yK1;
                                    if (FVBottomBarFragment.this.f85zK > 100.0f) {
                                        FVBottomBarFragment.this.f85zK = 100.0f;
                                    }
                                    if (FVBottomBarFragment.this.f85zK < 0.0f) {
                                        FVBottomBarFragment.this.f85zK = 0.0f;
                                    }
                                    Log.e("--------------", "---------  scaleForlevelPosition  scaleForlevelPosition  ------" + FVBottomBarFragment.this.scaleForlevelPosition);
                                    Util.sendIntEventMessge(106501, String.valueOf((int) FVBottomBarFragment.this.f85zK));
                                    Log.e("------------------", "-------777----  FM210镜头拉伸  FM210镜头拉伸  FM210镜头拉伸 --------");
                                }
                            } else {
                                if (CameraUtils.getCamLengthProgress() != -1) {
                                    FVBottomBarFragment.this.queuePosition = CameraUtils.getCamLengthProgress();
                                    FVBottomBarFragment.this.f85zK = FVBottomBarFragment.this.queuePosition;
                                    CameraUtils.setCamLengthProgress(-1);
                                } else {
                                    FVBottomBarFragment.this.queuePosition = ((Integer) FVBottomBarFragment.this.queue.get(0)).intValue();
                                }
                                if (FVBottomBarFragment.this.queue.size() > 0) {
                                    int zoom_velocity_medium_or_slow6 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                                    if (zoom_velocity_medium_or_slow6 == 107094) {
                                        FVBottomBarFragment.this.yK1 = (float) ((0.8d * ((double) FVBottomBarFragment.this.yK1)) + (0.036d * ((double) FVBottomBarFragment.this.queuePosition)));
                                    } else {
                                        FVBottomBarFragment.this.yK1 = (float) ((0.8d * ((double) FVBottomBarFragment.this.yK1)) + (0.024d * ((double) FVBottomBarFragment.this.queuePosition)));
                                    }
                                    FVBottomBarFragment.this.f85zK += FVBottomBarFragment.this.yK1;
                                    if (FVBottomBarFragment.this.f85zK > 100.0f) {
                                        FVBottomBarFragment.this.f85zK = 100.0f;
                                    }
                                    if (FVBottomBarFragment.this.f85zK < 0.0f) {
                                        FVBottomBarFragment.this.f85zK = 0.0f;
                                    }
                                    Util.sendIntEventMessge(106501, String.valueOf((int) FVBottomBarFragment.this.f85zK));
                                    Log.e("------------------", "-------777----  FM210镜头拉伸  FM210镜头拉伸  FM210镜头拉伸 --------");
                                }
                            }
                            try {
                                Thread.sleep(15L);
                            } catch (InterruptedException e10) {
                                Thread.currentThread().interrupt();
                            }
                        }
                    } else {
                        FVBottomBarFragment.access$4008(FVBottomBarFragment.this);
                        if (FVBottomBarFragment.this.scaleForlevelPosition != 1 || FVBottomBarFragment.this.queue.size() <= 0) {
                            if (FVBottomBarFragment.this.scaleForlevelPosition >= 3) {
                                FVBottomBarFragment.this.startSeekThread300 = false;
                                Util.sendIntEventMessge(106503, String.valueOf((int) FVBottomBarFragment.this.f85zK));
                            } else {
                                int zoom_velocity_medium_or_slow7 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                                if (zoom_velocity_medium_or_slow7 == 107094) {
                                    FVBottomBarFragment.this.yK1 = (float) (0.18d * ((double) FVBottomBarFragment.this.queuePosition));
                                } else {
                                    FVBottomBarFragment.this.yK1 = (float) (0.12d * ((double) FVBottomBarFragment.this.queuePosition));
                                }
                                FVBottomBarFragment.this.f85zK += FVBottomBarFragment.this.yK1;
                                if (FVBottomBarFragment.this.f85zK > 100.0f) {
                                    FVBottomBarFragment.this.f85zK = 100.0f;
                                }
                                if (FVBottomBarFragment.this.f85zK < 0.0f) {
                                    FVBottomBarFragment.this.f85zK = 0.0f;
                                }
                                Log.e("--------------", "---------  scaleForlevelPosition  scaleForlevelPosition  ------" + FVBottomBarFragment.this.scaleForlevelPosition);
                                Util.sendIntEventMessge(106501, String.valueOf((int) FVBottomBarFragment.this.f85zK));
                                Log.e("------------------", "-------777----  FM300镜头拉伸  FM300镜头拉伸  FM300镜头拉伸 --------");
                            }
                        } else {
                            if (CameraUtils.getCamLengthProgress() != -1) {
                                FVBottomBarFragment.this.queuePosition = CameraUtils.getCamLengthProgress();
                                FVBottomBarFragment.this.f85zK = FVBottomBarFragment.this.queuePosition;
                                CameraUtils.setCamLengthProgress(-1);
                            } else {
                                FVBottomBarFragment.this.queuePosition = ((Integer) FVBottomBarFragment.this.queue.get(0)).intValue();
                            }
                            if (FVBottomBarFragment.this.queue.size() > 0) {
                                int zoom_velocity_medium_or_slow8 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                                if (zoom_velocity_medium_or_slow8 == 107094) {
                                    FVBottomBarFragment.this.yK1 = (float) ((0.8d * ((double) FVBottomBarFragment.this.yK1)) + (0.036d * ((double) FVBottomBarFragment.this.queuePosition)));
                                } else {
                                    FVBottomBarFragment.this.yK1 = (float) ((0.8d * ((double) FVBottomBarFragment.this.yK1)) + (0.024d * ((double) FVBottomBarFragment.this.queuePosition)));
                                }
                                FVBottomBarFragment.this.f85zK += FVBottomBarFragment.this.yK1;
                                if (FVBottomBarFragment.this.f85zK > 100.0f) {
                                    FVBottomBarFragment.this.f85zK = 100.0f;
                                }
                                if (FVBottomBarFragment.this.f85zK < 0.0f) {
                                    FVBottomBarFragment.this.f85zK = 0.0f;
                                }
                                Util.sendIntEventMessge(106501, String.valueOf((int) FVBottomBarFragment.this.f85zK));
                                Log.e("------------------", "-------777----  FM300镜头拉伸  FM300镜头拉伸  FM300镜头拉伸 --------");
                            }
                        }
                        try {
                            Thread.sleep(15L);
                        } catch (InterruptedException e11) {
                            Thread.currentThread().interrupt();
                        }
                    }
                } else {
                    int zoom_velocity_medium_or_slow9 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
                    if (zoom_velocity_medium_or_slow9 == 107094) {
                        if ("Redmi Note 5".equals(FVBottomBarFragment.this.systemModel)) {
                            FVBottomBarFragment.this.wtProRealTimeValueEnd300 *= 0.965d;
                            FVBottomBarFragment.this.wtProRealTimeValueEnd300 += 0.035d * FVBottomBarFragment.this.wtProRealTimeValueStart300;
                        } else {
                            FVBottomBarFragment.this.wtProRealTimeValueEnd300 *= 0.95d;
                            FVBottomBarFragment.this.wtProRealTimeValueEnd300 += 0.05d * FVBottomBarFragment.this.wtProRealTimeValueStart300;
                        }
                    } else if ("Redmi Note 5".equals(FVBottomBarFragment.this.systemModel)) {
                        FVBottomBarFragment.this.wtProRealTimeValueEnd300 *= 0.98d;
                        FVBottomBarFragment.this.wtProRealTimeValueEnd300 += 0.02d * FVBottomBarFragment.this.wtProRealTimeValueStart300;
                    } else {
                        FVBottomBarFragment.this.wtProRealTimeValueEnd300 *= 0.965d;
                        FVBottomBarFragment.this.wtProRealTimeValueEnd300 += 0.035d * FVBottomBarFragment.this.wtProRealTimeValueStart300;
                    }
                    if (FVBottomBarFragment.this.wtProScaleForlevel300 >= 0) {
                        Util.sendIntEventMessge(106501, String.valueOf((int) (FVBottomBarFragment.this.wtProRealTimeValueEnd300 + 10.0d)));
                    } else {
                        Util.sendIntEventMessge(106501, String.valueOf((int) FVBottomBarFragment.this.wtProRealTimeValueEnd300));
                    }
                    if (Math.abs(FVBottomBarFragment.this.wtProRealTimeValueEnd300 - FVBottomBarFragment.this.wtProRealTimeValueStart300) < 0.001d) {
                        FVBottomBarFragment.this.startSeekThreadNew300 = false;
                    }
                    try {
                        if ("Redmi Note 5".equals(FVBottomBarFragment.this.systemModel)) {
                            Thread.sleep(5L);
                        } else {
                            Thread.sleep(15L);
                        }
                    } catch (InterruptedException e12) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$6 */
    class HandlerC07586 extends Handler {
        HandlerC07586() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int result = msg.getData().getInt("dispose", -1);
            if (result == 0) {
                Util.sendIntEventMessge(10043);
                ViseLog.m1222e("全景图片合成成功666");
                Toast.makeText(FVBottomBarFragment.this.getActivity(), 2131296524, 1).show();
                if (FVBottomBarFragment.this.btnIconShow != null) {
                    Glide.with(FVBottomBarFragment.this.getActivity()).load(FVBottomBarFragment.this.panoramaPath).error(2130903234).into(FVBottomBarFragment.this.btnIconShow);
                }
                Util.updateGallery(FVBottomBarFragment.this.getContext(), FVBottomBarFragment.this.panoramaPath, "image");
                if (FVBottomBarFragment.this.mHandler != null) {
                    while (FVBottomBarFragment.this.mHandler.hasMessages(9997)) {
                        FVBottomBarFragment.this.mHandler.removeMessages(9997);
                    }
                }
                new Handler().postDelayed(new AnonymousClass1(), 500L);
                return;
            }
            if (result == -1) {
                CameraUtils.setFullCameraErrorCode("4");
                Util.sendIntEventMessge(10044);
                ViseLog.m1222e("全景图片合成失败555");
                String text = FVBottomBarFragment.this.getString(2131296523) + CameraUtils.getFullCameraErrorCode();
                Toast.makeText(FVBottomBarFragment.this.getActivity(), text, 1).show();
                Log.e("------------", "-------- 全景拍照  999999 ----");
                return;
            }
            if (result == -2) {
                CameraUtils.setFullCameraErrorCode("5");
                Util.sendIntEventMessge(10044);
                ViseLog.m1222e("全景图片合成失败555");
                String text2 = FVBottomBarFragment.this.getString(2131296523) + CameraUtils.getFullCameraErrorCode();
                Toast.makeText(FVBottomBarFragment.this.getActivity(), text2, 1).show();
                Log.e("------------", "-------- 全景拍照  999999  超时 ----");
                return;
            }
            CameraUtils.setFullCameraErrorCode("6");
            Util.sendIntEventMessge(10044);
            ViseLog.m1222e("全景图片合成失败555");
            String text3 = FVBottomBarFragment.this.getString(2131296523) + CameraUtils.getFullCameraErrorCode();
            Toast.makeText(FVBottomBarFragment.this.getActivity(), text3, 1).show();
            Log.e("------------", "-------- 全景拍照  999999  照片数量不符 ----");
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$6$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (FVBottomBarFragment.this.panoramaPath != null) {
                    List listItemPathLook = new ArrayList();
                    listItemPathLook.add(FVBottomBarFragment.this.panoramaPath);
                    FVBottomBarFragment.this.lookSceneryPhotoDialog = new FVLookAllSceneryPhotoDialog(FVBottomBarFragment.this.mContext, (ArrayList) listItemPathLook);
                    FVBottomBarFragment.this.lookSceneryPhotoDialog.show();
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sinleTask() {
        Handler handler = new HandlerC07586();
        new Thread(new RunnableC07597(handler)).start();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$7 */
    class RunnableC07597 implements Runnable {
        final /* synthetic */ Handler val$handler;

        RunnableC07597(Handler handler) {
            this.val$handler = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            ViseLog.m1222e("进入图片处理阶段" + FVBottomBarFragment.this.list.size() + "aaa线程id" + Thread.currentThread().getId());
            int fitCount = 0;
            ArrayList<String> mList = new ArrayList<>();
            mList.addAll(FVBottomBarFragment.this.list);
            FVBottomBarFragment.this.list.clear();
            if (mList != null && mList.size() > 0) {
                for (int i = 0; i < mList.size(); i++) {
                    String filePath = mList.get(i);
                    if (filePath == null) {
                        FVBottomBarFragment.this.sendDisposeResult(this.val$handler, -1);
                        return;
                    }
                    ViseLog.m1222e("filePath" + filePath);
                    boolean matching = LoadOpenCV.xStitcher.addImageAndMatching(filePath, i);
                    ViseLog.m1222e("单张图片处理返回结果" + matching + "当前处理张数" + fitCount);
                    if (fitCount == 0) {
                        FVBottomBarFragment.this.cameraManager.lockAutoExposure(false);
                    }
                    if (matching) {
                        fitCount++;
                        if (fitCount == mList.size()) {
                            FVBottomBarFragment.this.panoramaPath = Util.getOutputMediaFile(FVBottomBarFragment.this.mContext);
                            ViseLog.m1222e("进入图片合成最终阶段及合成路径" + FVBottomBarFragment.this.panoramaPath);
                            try {
                                try {
                                    int stitching = LoadOpenCV.xStitcher.stitching(FVBottomBarFragment.this.panoramaPath);
                                    FVBottomBarFragment.this.sendDisposeResult(this.val$handler, stitching);
                                } catch (Exception e) {
                                    Log.d("stitching", "stitching is gg: " + e.getMessage());
                                    FVBottomBarFragment.this.sendDisposeResult(this.val$handler, -1);
                                }
                            } catch (Throwable th) {
                                FVBottomBarFragment.this.sendDisposeResult(this.val$handler, -1);
                                throw th;
                            }
                        }
                    } else {
                        Log.e("BottomFragment", "run: 单张合成失败");
                        FVBottomBarFragment.this.sendDisposeResult(this.val$handler, -1);
                        return;
                    }
                }
            }
        }
    }

    private void setAutoFocusModeNewCameraOpen() {
        if (this.cameraManager.getCameraManagerType() == 1) {
            this.cameraManager.cancelAutoFocus();
        } else {
            this.cameraManager.cancelAutoFocus(new C07608());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$8 */
    class C07608 implements Camera2Manager.AutoFocusListener {
        C07608() {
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
            this.cameraManager.autoFocus(this.widthPingMu / 2, this.heightPingMu / 2, false, new C07619());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$9 */
    class C07619 implements Camera2Manager.AutoFocusListener {
        C07619() {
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
    public void sendDisposeResult(Handler handler, int result) {
        Message msg = new Message();
        Bundle bundle = new Bundle();
        bundle.putInt("dispose", result);
        msg.setData(bundle);
        handler.sendMessage(msg);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755631:
                changeCamera2PhotoMode();
                break;
            case 2131755633:
                changeCamera2VideoMode();
                break;
            case 2131755634:
                this.btn_flash_switch_status.setVisibility(0);
                this.llLayout.setBackground(getResources().getDrawable(2130837780));
                FVFlashPop fvFlashPop = new FVFlashPop();
                fvFlashPop.init(getActivity());
                this.popupWindow = new PopupWindow(fvFlashPop.getView(), -2, -2, true);
                this.popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                this.popupWindow.setAnimationStyle(2131427753);
                this.popupWindow.setOutsideTouchable(true);
                this.popupWindow.setOnDismissListener(new C073910(fvFlashPop));
                int[] llLocation = new int[2];
                this.llLayout.getLocationOnScreen(llLocation);
                int popWidth = Util.dip2px(getActivity(), 177.0f);
                int popHeight = Util.dip2px(getActivity(), 44.0f);
                int x = llLocation[0] - popWidth;
                int singleItemWidth = this.llLayout.getHeight() / 5;
                int y = llLocation[1] + (singleItemWidth * 4) + ((singleItemWidth - popHeight) / 2);
                this.popupWindow.setFocusable(false);
                this.popupWindow.update();
                this.popupWindow.showAtLocation(this.btnFlashSwitch, 0, x, y);
                this.popupWindow.setFocusable(true);
                this.popupWindow.update();
                Util.fullScreenImmersive(this.popupWindow.getContentView());
                break;
            case 2131755635:
                switchCameraLens();
                break;
            case 2131755636:
                takePhotoOrVideo();
                break;
            case 2131755637:
                if (this.connected) {
                    if (!Util.isPovTracking(getActivity()) && !CameraExclusiveUtils.openFollowExclusive(getActivity())) {
                        if (!this.isFollowMode) {
                            this.isFollowMode = true;
                            if (LoadOpenCV.LoadOpenCVSccuss) {
                                MoveTimelapseUtil.getInstance();
                                if (MoveTimelapseUtil.getCameraFvShareSleep() == 1) {
                                    EventBusUtil.sendEvent(new Event(153));
                                } else {
                                    this.btnFollow.setImageResource(2130903225);
                                    Util.sendIntEventMessge(106400);
                                    CameraUtils.setFollowIng(true);
                                    this.btnLensSwitch.setEnabled(false);
                                    this.btnLensSwitch.setVisibility(8);
                                    setCameraHandModelUIVisibleOrGone(true);
                                    if (CameraUtils.getCurrentPageIndex() == 2) {
                                        toastAboutMarkPointCancelTV();
                                    }
                                }
                            }
                        } else {
                            BleByteUtil.setPTZParameters((byte) 21, (byte) 0, (byte) 0);
                            this.mHandler.sendEmptyMessageDelayed(9994, 1000L);
                        }
                        break;
                    }
                } else {
                    Toast.makeText(getActivity(), 2131296491, 0).show();
                    break;
                }
                break;
            case 2131755638:
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    CameraUtils.setFrameLayerNumber(0);
                    CameraUtils.setLabelTopBarSelect(-1);
                    Util.sendIntEventMessge(107705);
                    Util.sendIntEventMessge(107749);
                    CameraUtils.setLabelTopBarSelectMemory(-1);
                }
                startActivity(new Intent(getActivity(), (Class<?>) FVCameraFileTwoActivity.class));
                this.hasGotoFile = true;
                break;
            case 2131755642:
                showCommonPop();
                break;
            case 2131755643:
                showBeautyPop();
                break;
            case 2131755645:
                Util.sendIntEventMessge(107217);
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$10 */
    class C073910 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVFlashPop val$fvFlashPop;

        C073910(FVFlashPop fVFlashPop) {
            this.val$fvFlashPop = fVFlashPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.val$fvFlashPop.unRegisterListener();
            FVBottomBarFragment.this.llLayout.setBackground(FVBottomBarFragment.this.getResources().getDrawable(2130837776));
            FVBottomBarFragment.this.btn_flash_switch_status.setVisibility(8);
        }
    }

    private void toastAboutMarkPointCancelTV() {
        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getMarkPointUIIsVisible()) {
            EventBusUtil.sendEvent(new Event(145));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCameraHandModelUIVisibleOrGone(boolean boo) {
        if (boo) {
            int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
            if (cameraHandModel != 107212) {
                Util.sendIntEventMessge(107219);
                return;
            }
            return;
        }
        int cameraHandModel2 = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
        if (cameraHandModel2 != 107212 && MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 0) {
            Util.sendIntEventMessge(107218);
        }
    }

    private void showMainSearchPop(int type) {
        FVMainForSearchBluetooth fvMainForSearchBluetooth = new FVMainForSearchBluetooth();
        fvMainForSearchBluetooth.init(getActivity(), getActivity(), type);
        PopupWindow popupWindow = new PopupWindow(fvMainForSearchBluetooth.getView(), Util.dip2px(getActivity(), 330.0f), Util.dip2px(getActivity(), 330.0f), true);
        fvMainForSearchBluetooth.setPop(popupWindow, fvMainForSearchBluetooth);
        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
        popupWindow.setOutsideTouchable(true);
        popupWindow.setAnimationStyle(2131427748);
        popupWindow.setOnDismissListener(new C074011(fvMainForSearchBluetooth));
        popupWindow.showAtLocation(fvMainForSearchBluetooth.getView(), 17, 0, 0);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$11 */
    class C074011 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVMainForSearchBluetooth val$fvMainForSearchBluetooth;

        C074011(FVMainForSearchBluetooth fVMainForSearchBluetooth) {
            this.val$fvMainForSearchBluetooth = fVMainForSearchBluetooth;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            ViseLog.m1222e("bluetooth pop dismiss");
            this.val$fvMainForSearchBluetooth.unRegisterEvent();
        }
    }

    private void scanBluetooth() {
        if (BleUtil.isBleEnable(getActivity())) {
            showMainSearchPop(1);
        } else {
            BleUtil.enableBluetooth(getActivity(), 3);
        }
    }

    private void takePhotoOrVideo() {
        String highSpeed;
        if (this.isPhotoMode) {
            if (!FileUtils.takePhotoMemoryEnough(getActivity())) {
                Toast.makeText(getActivity(), 2131296440, 0).show();
                return;
            }
            int delay = ((Integer) SPUtils.get(getActivity(), "delay_take_photo_mode", 100011)).intValue();
            int longExposure = ((Integer) SPUtils.get(getActivity(), "long_exposure_mode", 106205)).intValue();
            int fullMode = ((Integer) SPUtils.get(getActivity(), "full_shot", 10024)).intValue();
            if (fullMode == 10024) {
                if (delay == 100011) {
                    if (longExposure != 106205) {
                        if (this.startLongExposure) {
                            dealUnclickableMode();
                            Util.sendIntEventMessge(10501);
                            this.btnPhotoVideo.setImageResource(2130903264);
                            this.cameraManager.startSlowShutter();
                            this.startLongExposure = false;
                            CameraUtils.setLongExposureIng(true);
                            return;
                        }
                        recoverUnclickMode();
                        this.btnPhotoVideo.setImageDrawable(getResources().getDrawable(2130837763));
                        this.cameraManager.stopSlowShutter();
                        this.startLongExposure = true;
                        CameraUtils.setLongExposureIng(false);
                        return;
                    }
                    takePhotoNew();
                    return;
                }
                Util.sendIntEventMessge(10399);
                setBtnPhotoVideoEnable(false);
                setChangePhotoVideoModeEnable(false);
                return;
            }
            if (fullMode == 10025) {
                ViseLog.m1222e("aaa");
                if (this.connected) {
                    if (LoadOpenCV.LoadOpenCVSccuss && Util.isPovReverPano(getActivity()) && cameraVerticalPanoramicCancel(getActivity())) {
                        this.takedPictrueCount = 0;
                        this.requreTakePictrueCount = 5;
                        Util.sendIntEventMessge(10040);
                        dealUnclickableMode();
                        LoadOpenCV.xStitcher.setScanType(0);
                        sendPanormaStart(1);
                        return;
                    }
                    return;
                }
                Toast.makeText(getActivity(), 2131296587, 0).show();
                return;
            }
            if (fullMode == 10026) {
                ViseLog.m1222e("bbb");
                if (this.connected) {
                    if (LoadOpenCV.LoadOpenCVSccuss && Util.isPovReverPano(getActivity()) && cameraVerticalPanoramicCancel(getActivity())) {
                        this.takedPictrueCount = 0;
                        this.requreTakePictrueCount = 7;
                        Util.sendIntEventMessge(10040);
                        dealUnclickableMode();
                        LoadOpenCV.xStitcher.setScanType(6);
                        sendPanormaStart(2);
                        return;
                    }
                    return;
                }
                Toast.makeText(getActivity(), 2131296587, 0).show();
                return;
            }
            if (fullMode == 10027) {
                ViseLog.m1222e("ccc");
                if (this.connected) {
                    if (LoadOpenCV.LoadOpenCVSccuss && Util.isPovReverPano(getActivity()) && cameraVerticalPanoramicCancel(getActivity())) {
                        this.takedPictrueCount = 0;
                        this.requreTakePictrueCount = 9;
                        Util.sendIntEventMessge(10040);
                        dealUnclickableMode();
                        LoadOpenCV.xStitcher.setScanType(2);
                        sendPanormaStart(3);
                        return;
                    }
                    return;
                }
                Toast.makeText(getActivity(), 2131296587, 0).show();
                return;
            }
            if (fullMode == 10028) {
                ViseLog.m1222e("ddd");
                if (this.connected) {
                    if (LoadOpenCV.LoadOpenCVSccuss && Util.isPovReverPano(getActivity()) && cameraVerticalPanoramicCancel(getActivity())) {
                        this.takedPictrueCount = 0;
                        this.requreTakePictrueCount = 15;
                        Util.sendIntEventMessge(10040);
                        dealUnclickableMode();
                        LoadOpenCV.xStitcher.setScanType(5);
                        sendPanormaStart(4);
                        return;
                    }
                    return;
                }
                Toast.makeText(getActivity(), 2131296587, 0).show();
                return;
            }
            return;
        }
        if (CameraUtils.isFollowIng()) {
            int highMode = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
            if (highMode == 10101) {
                highSpeed = SPUtils.get(getActivity(), "front_high_speed_video_resolution", "").toString();
            } else {
                highSpeed = SPUtils.get(getActivity(), "high_speed_video_resolution", "").toString();
            }
            if (!"".equals(highSpeed) && !this.cameraManager.isMediaRecording()) {
                Toast.makeText(getActivity(), 2131296310, 0).show();
                return;
            }
        }
        record();
    }

    private static boolean cameraVerticalPanoramicCancel(Context mContext) {
        int angle = ScreenOrientationUtil.getInstance().getOrientation();
        if (CameraUtils.getCurrentPageIndex() == 0) {
            return true;
        }
        if (angle != 90 && angle != 270) {
            return true;
        }
        Util.sendIntEventMessge(107714);
        Toast.makeText(mContext, 2131296472, 0).show();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPanormaStart(int type) {
        ViseLog.m1222e("全景初始化" + type);
        BleByteUtil.setPanoramaStart((byte) 34, (byte) type, (byte) 0);
        this.mHandler.sendEmptyMessageDelayed(9999, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void takePhoto() {
        if (!FileUtils.takePhotoMemoryEnough(getActivity())) {
            Toast.makeText(getActivity(), 2131296440, 0).show();
            return;
        }
        int filterMode = ((Integer) SPUtils.get(getActivity(), "filter_mode", 10300)).intValue();
        int beautyMode = ((Integer) SPUtils.get(getActivity(), "beauty_mode", 10401)).intValue();
        if (filterMode != 10300 || beautyMode != 10401) {
            setBtnPhotoVideoEnable(false);
            setChangePhotoVideoModeEnable(false);
            setCameraLensEnable(false);
        }
        Util.sendIntEventMessge(10501);
        this.mHandler.sendEmptyMessage(31);
    }

    private void takePhotoNew() {
        if (this.takePhotoCanOk.booleanValue()) {
            this.takePhotoCanOk = false;
            if (!FileUtils.takePhotoMemoryEnough(getActivity())) {
                Toast.makeText(getActivity(), 2131296440, 0).show();
                return;
            }
            int filterMode = ((Integer) SPUtils.get(getActivity(), "filter_mode", 10300)).intValue();
            int beautyMode = ((Integer) SPUtils.get(getActivity(), "beauty_mode", 10401)).intValue();
            if (filterMode != 10300 || beautyMode != 10401) {
                setBtnPhotoVideoEnable(false);
                setChangePhotoVideoModeEnable(false);
                setCameraLensEnable(false);
            }
            Util.sendIntEventMessge(10501);
            this.mHandler.sendEmptyMessage(32);
            CameraUtils.setFrameLayerNumber(0);
        }
    }

    public void shootSound() {
        AudioManager meng = (AudioManager) getContext().getSystemService("audio");
        int volume = meng.getStreamVolume(5);
        if (volume != 0) {
            if (this.shootMP == null) {
                this.shootMP = MediaPlayer.create(getContext(), Uri.parse("file:///system/media/audio/ui/camera_click.ogg"));
            }
            if (this.shootMP != null) {
                this.shootMP.start();
            }
        }
    }

    private void switchCameraLens() {
        setCameraLensEnable(false);
        int cur = this.cameraManager.getFacing();
        if (this.cameraManager.getCameraManagerType() == 1) {
            if (cur == 1) {
                this.cameraManager.setFacing(0);
                SPUtils.put(getActivity(), "camera_lens_mode", 10102);
            } else {
                this.cameraManager.setFacing(1);
                SPUtils.put(getActivity(), "camera_lens_mode", 10101);
            }
        } else if (cur == 0) {
            this.cameraManager.setFacing(1);
            SPUtils.put(getActivity(), "camera_lens_mode", 10102);
        } else {
            this.cameraManager.setFacing(0);
            SPUtils.put(getActivity(), "camera_lens_mode", 10101);
            if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getMarkPointUIIsVisible()) {
                EventBusUtil.sendEvent(new Event(145));
            }
        }
        setFlashStatus();
        Size previewResolution = this.cameraManager.getPreviewResolution();
        CameraUtils.setCameraPreviewWidth(previewResolution.getHeight());
        new Handler().postDelayed(new RunnableC074112(), 500L);
        if (this.mHandler != null) {
            this.mHandler.removeMessages(35);
            this.mHandler.sendEmptyMessageDelayed(35, 1000L);
        }
        int cameraHandModel = ((Integer) SPUtils.get(this.mContext, "label_camera_hand_model", 107212)).intValue();
        if (cameraHandModel != 107212) {
            Util.sendIntEventMessge(107212);
        }
        Util.sendIntEventMessge(106513);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$12 */
    class RunnableC074112 implements Runnable {
        RunnableC074112() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Size picsize;
            FVBottomBarFragment.this.setCameraLensEnable(true);
            int lensMode2 = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "camera_lens_mode", 10102)).intValue();
            if (lensMode2 == 10101) {
                picsize = CameraUtils.getMaxSupOrReComPictureFrontSize() == 0 ? FVBottomBarFragment.this.cameraManager.getRecommendPictureSize() : FVBottomBarFragment.this.cameraManager.getMaxSupportedPictureSize();
            } else {
                picsize = CameraUtils.getMaxSupOrReComPictureSize() == 0 ? FVBottomBarFragment.this.cameraManager.getRecommendPictureSize() : FVBottomBarFragment.this.cameraManager.getMaxSupportedPictureSize();
            }
            FVBottomBarFragment.this.cameraManager.setPictureResolution(picsize);
            int wbMode = ((Integer) SPUtils.get(FVBottomBarFragment.this.getActivity(), "wb_mode", 10019)).intValue();
            if (wbMode != 10019) {
                Util.sendIntEventMessge(10010);
            }
        }
    }

    private void setFlashStatus() {
        int mode = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10101)).intValue();
        int flashMode = ((Integer) SPUtils.get(getActivity(), "flash_mode", 10003)).intValue();
        if (mode == 10101) {
            if (flashMode == 10003) {
                this.btnFlashSwitch.setImageResource(2130903217);
            } else if (flashMode == 10004) {
                this.btnFlashSwitch.setImageResource(2130903224);
            } else if (flashMode == 10005) {
                this.btnFlashSwitch.setImageResource(2130903220);
            } else {
                this.btnFlashSwitch.setImageResource(2130903222);
            }
            this.btnFlashSwitch.setEnabled(false);
            return;
        }
        this.btnFlashSwitch.setEnabled(true);
        if (flashMode == 10003) {
            this.btnFlashSwitch.setImageResource(2130903216);
            return;
        }
        if (flashMode == 10004) {
            this.btnFlashSwitch.setImageResource(2130903223);
        } else if (flashMode == 10005) {
            this.btnFlashSwitch.setImageResource(2130903219);
        } else {
            this.btnFlashSwitch.setImageResource(2130903221);
        }
    }

    private void rotateBeautyPop(int angle) {
        if (this.isBeautyShowed) {
            if (angle == 90 || angle == 270) {
                if (this.fvBeautyPopWindow != null && this.fvBeautyPopWindow.isShowing()) {
                    this.fvBeautyPopWindow.dismiss();
                    showBeautyPop();
                    return;
                }
                return;
            }
            if (angle == 0 || angle == 180) {
                DisplayMetrics displayMetrics = Util.getDisplayMetrics(getActivity());
                int popWidth = displayMetrics.heightPixels - Util.dip2px(getActivity(), 30.0f);
                int[] commonLocation = new int[2];
                this.llLayout.getLocationOnScreen(commonLocation);
                int x = (displayMetrics.widthPixels / 2) - (popWidth / 2);
                int y = commonLocation[1];
                if (this.fvBeautyPop != null && this.fvBeautyPopWindow.isShowing() && this.mStartAngle != angle) {
                    ObjectAnimator animator = ObjectAnimator.ofFloat(this.fvBeautyPopWindow.getContentView(), "rotation", this.mStartAngle, angle);
                    animator.setDuration(300L);
                    animator.setInterpolator(new LinearInterpolator());
                    animator.start();
                    animator.addListener(new C074213(angle));
                    this.fvBeautyPopWindow.dismiss();
                    this.fvBeautyPopWindow.showAtLocation(this.llLayout, 0, x, y);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$13 */
    class C074213 extends AnimatorListenerAdapter {
        final /* synthetic */ int val$angle;

        C074213(int i) {
            this.val$angle = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVBottomBarFragment.this.mStartAngle = this.val$angle;
        }
    }

    private void hitchCockRecord() {
        boolean interceptor = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
        if (interceptor) {
            CameraUtils.setMoveTimelapseRecording(true);
        } else {
            CameraUtils.setMoveTimelapseRecording(false);
        }
        if (this.isResume) {
            sendPtzPhotoOrVideoDismissPop();
            changeCamera2VideoMode();
            new Handler().postDelayed(new RunnableC074314(), 3500L);
            Util.sendIntEventMessge(107602);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$14 */
    class RunnableC074314 implements Runnable {
        RunnableC074314() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MoveTimelapseUtil.getInstance().setIsHitchCockRecord(1);
            FVBottomBarFragment.this.hitchCockRecordStart();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hitchCockRecordStart() {
        if (!FileUtils.takeVideoMemoryEnough(getActivity())) {
            Toast.makeText(getActivity(), 2131296440, 0).show();
            return;
        }
        if (this.cameraManager.getCameramode() != 0) {
            if (this.cameraManager.getCameraManagerType() != 1) {
                setBtnPhotoVideoEnable(false);
                CameraUtils.setRecordingIng(true);
                BackgroundMusic.getInstance(getContext()).playRecordSound(getContext(), "record_start");
                new Handler().postDelayed(new RunnableC074415(), 300L);
                return;
            }
            if ("Redmi Note 5".equals(this.systemModel)) {
                setBtnPhotoVideoEnable(false);
                CameraUtils.setRecordingIng(true);
                BackgroundMusic.getInstance(getContext()).playRecordSound(getContext(), "record_start");
                new Handler().postDelayed(new RunnableC074516(), 300L);
                return;
            }
            this.startHitchCockVideo = true;
            this.startHitchCockVideoWT = true;
            this.startHitchCockVideoMF = true;
            this.startRealTimeWT = CameraUtils.getHitchCockStartPlaceWT();
            this.startRealTimeMF = CameraUtils.getHitchCockStartPlaceMF();
            double endRealTimeMF = CameraUtils.getHitchCockEndPlaceMF();
            int cameraLevel = FVCameraManager.GetCameraLevel(this.mContext);
            if (cameraLevel != 2 && this.startRealTimeMF != endRealTimeMF && !this.cameraManager.isMaunalFocus()) {
                this.cameraManager.enableMFMode(true);
            }
            startVideoRecord();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$15 */
    class RunnableC074415 implements Runnable {
        RunnableC074415() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVBottomBarFragment.this.startHitchCockVideo = true;
            FVBottomBarFragment.this.startHitchCockVideoWT = true;
            FVBottomBarFragment.this.startHitchCockVideoMF = true;
            FVBottomBarFragment.this.startRealTimeWT = CameraUtils.getHitchCockStartPlaceWT();
            FVBottomBarFragment.this.startRealTimeMF = CameraUtils.getHitchCockStartPlaceMF();
            CameraUtils.getHitchCockEndPlaceMF();
            FVBottomBarFragment.this.startVideoRecord();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$16 */
    class RunnableC074516 implements Runnable {
        RunnableC074516() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVBottomBarFragment.this.startHitchCockVideo = true;
            FVBottomBarFragment.this.startHitchCockVideoWT = true;
            FVBottomBarFragment.this.startHitchCockVideoMF = true;
            FVBottomBarFragment.this.startRealTimeWT = CameraUtils.getHitchCockStartPlaceWT();
            FVBottomBarFragment.this.startRealTimeMF = CameraUtils.getHitchCockStartPlaceMF();
            double endRealTimeMF = CameraUtils.getHitchCockEndPlaceMF();
            int cameraLevel = FVCameraManager.GetCameraLevel(FVBottomBarFragment.this.mContext);
            if (cameraLevel != 2 && FVBottomBarFragment.this.startRealTimeMF != endRealTimeMF && !FVBottomBarFragment.this.cameraManager.isMaunalFocus()) {
                FVBottomBarFragment.this.cameraManager.enableMFMode(true);
            }
            FVBottomBarFragment.this.startVideoRecord();
        }
    }

    private void record() {
        if (!FileUtils.takeVideoMemoryEnough(getActivity())) {
            Toast.makeText(getActivity(), 2131296440, 0).show();
            return;
        }
        if (this.cameraManager.getCameramode() != 0) {
            if (this.cameraManager.isMediaRecording()) {
                CameraUtils.setMoveTimelapseRecording(false);
                CameraUtils.setTimelapseIng(false);
                CameraUtils.setLongExposureIng(false);
                CameraUtils.setRecordingIng(false);
                this.cameraManager.stopMediaRecord();
                if (this.startHitchCockVideo.booleanValue()) {
                    new Handler().postDelayed(new RunnableC074617(), 200L);
                    this.startHitchCockVideo = false;
                }
                if (Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING) {
                    BleByteUtil.setPTZParameters((byte) 40, (byte) 3);
                    Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING = false;
                } else {
                    BleByteUtil.setPTZParameters((byte) 45, (byte) 0);
                }
                moveOrTimeLapseVideoLess1S();
                return;
            }
            if (this.cameraManager.getCameraManagerType() != 1) {
                setBtnPhotoVideoEnable(false);
                CameraUtils.setRecordingIng(true);
                startVideoRecord();
            } else {
                if ("Redmi Note 5".equals(this.systemModel)) {
                    setBtnPhotoVideoEnable(false);
                    CameraUtils.setRecordingIng(true);
                    startVideoRecord();
                    return;
                }
                startVideoRecord();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$17 */
    class RunnableC074617 implements Runnable {
        RunnableC074617() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVBottomBarFragment.this.cameraManager.getCameraManagerType() == 2) {
                int cameraLevel = FVCameraManager.GetCameraLevel(FVBottomBarFragment.this.mContext);
                if (cameraLevel != 2) {
                    Util.sendIntEventMessge(107604);
                    return;
                }
                return;
            }
            Util.sendIntEventMessge(107605);
        }
    }

    private void closeScoChannel(boolean isClose) {
        if (BluetoothHeadsetUtil.isHeadSetCanUse()) {
            BluetoothHeadsetUtil.changeBtChannelToSco(this.mContext, !isClose);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startVideoRecord() {
        int qulity;
        Size size;
        if (this.connected) {
            BleByteUtil.setPTZParameters((byte) 45, (byte) 2);
        }
        File file = Util.getOutputMediaFile(3, 1, this.mContext);
        int lensMode2 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (lensMode2 == 10101) {
            qulity = CameraUtils.getCheckMediaRecordFrontSize();
        } else {
            qulity = CameraUtils.getCheckMediaRecordSize();
        }
        if (file != null && qulity > 0) {
            int orientation = ScreenOrientationUtil.getInstance().getOrientation();
            int lensMode = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
            if (lensMode == 10101) {
                if (orientation == 90) {
                    orientation = 270;
                } else if (orientation == 270) {
                    orientation = 90;
                }
            }
            if (this.cameraManager.getCameraManagerType() == 1) {
                this.cameraManager.startMediaRecordEx(file.getPath(), qulity, orientation);
            } else {
                setVideoResoluCheck();
                int lensMode3 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (lensMode3 == 10101) {
                    String highSpeed = SPUtils.get(getActivity(), "front_high_speed_video_resolution", "").toString();
                    if ("".equals(highSpeed)) {
                        size = CameraUtils.getCheckMediaRecordFrontSizeTwo();
                        this.cameraManager.startMediaRecordExt(file.getPath(), size);
                    } else {
                        String siz = highSpeed.substring(0, highSpeed.indexOf("["));
                        size = CameraUtils.getRecordStringToSize(siz);
                        String fps = highSpeed.substring(highSpeed.indexOf("[") + 1, highSpeed.indexOf(","));
                        this.cameraManager.startMediaRecord(file.getPath(), size, Integer.valueOf(fps).intValue());
                        this.btnFollow.setVisibility(4);
                    }
                } else {
                    String highSpeed2 = SPUtils.get(getActivity(), "high_speed_video_resolution", "").toString();
                    if ("".equals(highSpeed2)) {
                        size = CameraUtils.getCheckMediaRecordSizeTwo();
                        this.cameraManager.startMediaRecordExt(file.getPath(), size);
                    } else {
                        String siz2 = highSpeed2.substring(0, highSpeed2.indexOf("["));
                        size = CameraUtils.getRecordStringToSize(siz2);
                        String fps2 = highSpeed2.substring(highSpeed2.indexOf("[") + 1, highSpeed2.indexOf(","));
                        this.cameraManager.startMediaRecord(file.getPath(), size, Integer.valueOf(fps2).intValue());
                        this.btnFollow.setVisibility(4);
                    }
                }
                Log.e("-------------", "------- 6666666  设置  SIZE ------ " + size);
            }
            SPUtils.put(getActivity(), "current_video_path", file.getPath());
            setBtnPhotoVideoEnable(false);
            this.mHandler.sendEmptyMessageDelayed(10, 1100L);
            CameraUtils.setRecordingIng(true);
        }
    }

    private void setVideoResoluCheck() {
        Size[] medRecSizeNew = this.cameraManager.getSupportedMediaRecordSizes();
        CameraUtils.setMediaRecordSizeTwo(medRecSizeNew);
        int lensMode3 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (lensMode3 == 10101) {
            String strVideoFrontFirst = (String) SPUtils.get(getActivity(), "front_video_resolution_two", "");
            if ("".equals(strVideoFrontFirst)) {
                Size[] recordSizeFirst = CameraUtils.getMediaRecordSizeTwo();
                CameraUtils.setCheckMediaRecordFrontSizeTwo(recordSizeFirst[0]);
                return;
            }
            return;
        }
        String strVideoBackFirst = (String) SPUtils.get(getActivity(), "video_resolution_two", "");
        if ("".equals(strVideoBackFirst)) {
            Size[] recordSizeFirst2 = CameraUtils.getMediaRecordSizeTwo();
            CameraUtils.setCheckMediaRecordSizeTwo(recordSizeFirst2[0]);
        }
    }

    private void stopRecordOnly() {
        if (!this.isPhotoMode) {
            if (this.cameraManager.isMediaRecording()) {
                moveOrTimeLapseVideoLess1S();
                CameraUtils.setMoveTimelapseRecording(false);
                CameraUtils.setTimelapseIng(false);
                CameraUtils.setLongExposureIng(false);
                CameraUtils.setRecordingIng(false);
                this.cameraManager.stopMediaRecord();
                if (this.startHitchCockVideo.booleanValue()) {
                    new Handler().postDelayed(new RunnableC074718(), 200L);
                    this.startHitchCockVideo = false;
                }
            }
            if (this.connected) {
                if (Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING) {
                    BleByteUtil.setPTZParameters((byte) 40, (byte) 3);
                    Constants.IS_MOVE_TIME_LAPSE_AND_SHOOTING = false;
                } else {
                    BleByteUtil.setPTZParameters((byte) 45, (byte) 0);
                    ViseBluetooth.getInstance().isConnected();
                    ((Boolean) SPUtils.get(getActivity(), "tripod_mod_switch", false)).booleanValue();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$18 */
    class RunnableC074718 implements Runnable {
        RunnableC074718() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVBottomBarFragment.this.cameraManager.getCameraManagerType() == 2) {
                int cameraLevel = FVCameraManager.GetCameraLevel(FVBottomBarFragment.this.mContext);
                if (cameraLevel != 2) {
                    Util.sendIntEventMessge(107604);
                    return;
                }
                return;
            }
            Util.sendIntEventMessge(107605);
        }
    }

    private void changemode() {
        if (this.cameraManager.getCameramode() == 0) {
            closePhotoModeSetting();
            this.cameraManager.changeCamreMode(1);
            this.btnPhotoVideo.setImageResource(2130903325);
            this.fragment_buttom_bar_video_check.setVisibility(0);
            this.fragment_buttom_bar_photo_check.setVisibility(8);
            return;
        }
        this.cameraManager.changeCamreMode(0);
        this.btnPhotoVideo.setImageDrawable(getResources().getDrawable(2130837763));
        this.fragment_buttom_bar_video_check.setVisibility(8);
        this.fragment_buttom_bar_photo_check.setVisibility(0);
    }

    private void closePhotoModeSetting() {
        this.cameraManager.changeCameraManagerMode(1);
        int beautyMode = ((Integer) SPUtils.get(getActivity(), "beauty_mode", 10400)).intValue();
        if (beautyMode == 10400) {
            SPUtils.put(getActivity(), "beauty_mode", 10401);
        }
        this.btnCommonPop.setVisibility(4);
        this.btnOpenBeauty.setVisibility(4);
        SPUtils.put(getActivity(), "filter_mode", 10300);
        SPUtils.put(getActivity(), "hdr_mode", 106100);
        SPUtils.put(getActivity(), "long_exposure_mode", 106205);
        SPUtils.put(getActivity(), "full_shot", 10024);
        SPUtils.put(getActivity(), "delay_take_photo_mode", 100011);
        this.longExposureOpen = false;
        this.delayPhotoOpen = false;
        this.FullShotOpen = false;
        this.beautyOpen = false;
    }

    private void changeCamera2PhotoMode() {
        if (!this.isPhotoMode) {
            this.cameraManager.setContinuosFocusMode(4);
            this.fragment_buttom_bar_photo_check.setVisibility(0);
            this.fragment_buttom_bar_video_check.setVisibility(8);
            changemode();
            this.isPhotoMode = true;
            SPUtils.put(getActivity(), "camera_mode", 10001);
        }
    }

    private void changeCamera2VideoMode() {
        if (this.isPhotoMode) {
            this.cameraManager.setContinuosFocusMode(3);
            this.fragment_buttom_bar_photo_check.setVisibility(8);
            this.fragment_buttom_bar_video_check.setVisibility(0);
            changemode();
            this.isPhotoMode = false;
            Util.sendIntEventMessge(100011);
            SPUtils.put(getActivity(), "camera_mode", 10002);
            int wbMode = ((Integer) SPUtils.get(this.mContext, "wb_mode", 10019)).intValue();
            if (wbMode != 10019 && this.handlerWhiteBalance != null) {
                while (this.handlerWhiteBalance.hasMessages(11)) {
                    this.handlerWhiteBalance.removeMessages(11);
                }
                this.handlerWhiteBalance.sendEmptyMessageDelayed(11, 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$19 */
    class HandlerC074819 extends Handler {
        HandlerC074819() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 11:
                    if (FVBottomBarFragment.this.cameraManager.isCameraOpened()) {
                        FVBottomBarFragment.this.resetWhiteBalance();
                    }
                    break;
            }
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

    private void moveOrTimeLapseVideoLess1S() {
        if (CameraUtils.isMoveOrDelayTimeLapseIng()) {
            long moveOrDelayTimeCurrentTime = CameraUtils.getMoveOrDelayTimeLapseCurrentTime();
            float moveOrDelayTimeLapseShutter = CameraUtils.getMoveOrDelayTimeLapseShutter();
            if (moveOrDelayTimeCurrentTime / moveOrDelayTimeLapseShutter < 14.0f && MoveTimelapseUtil.getMotionLapseTimeYesOrNo()) {
                Toast.makeText(getActivity(), 2131296568, 0).show();
                if (!Util.isEmpty(CameraUtils.getMoveOrDelayTimeLapsePath())) {
                    File file = new File(CameraUtils.getMoveOrDelayTimeLapsePath());
                    if (file.exists()) {
                        file.delete();
                    }
                }
            }
            CameraUtils.setMoveOrDelayTimeLapsePath(null);
            CameraUtils.setMoveOrDelayTimeLapseIng(false);
            CameraUtils.setMoveOrDelayTimeLapseCurrentTime(0L);
            CameraUtils.setMoveOrDelayTimeLapseShutter(0.0f);
            this.mHandler.removeMessages(20);
        }
    }

    private void showBeautyPop() {
        int x;
        int y;
        int angle = ScreenOrientationUtil.getInstance().getOrientation();
        this.fvBeautyPop = new FVBeautyPop();
        this.fvBeautyPop.init(getActivity(), null, this.cameraManager);
        DisplayMetrics displayMetrics = Util.getDisplayMetrics(getActivity());
        int bottomBarWidth = displayMetrics.heightPixels - Util.dip2px(getActivity(), 30.0f);
        this.fvBeautyPopWindow = new PopupWindow(this.fvBeautyPop.getView(), bottomBarWidth, bottomBarWidth, false);
        this.fvBeautyPopWindow.setBackgroundDrawable(new ColorDrawable(0));
        this.fvBeautyPopWindow.setAnimationStyle(2131427752);
        this.fvBeautyPopWindow.setOutsideTouchable(true);
        this.fvBeautyPop.setPop(this.fvBeautyPopWindow, this.fvBeautyPop);
        int[] commonLocation = new int[2];
        this.llLayout.getLocationOnScreen(commonLocation);
        if (angle == 0) {
            this.fvBeautyPopWindow.getContentView().setRotation(360.0f);
            int popWidth = displayMetrics.heightPixels - Util.dip2px(getActivity(), 30.0f);
            x = (displayMetrics.widthPixels / 2) - (popWidth / 2);
            y = commonLocation[1];
        } else if (angle == 180) {
            this.fvBeautyPopWindow.getContentView().setRotation(180.0f);
            int popWidth2 = displayMetrics.heightPixels - Util.dip2px(getActivity(), 30.0f);
            x = (displayMetrics.widthPixels / 2) - (popWidth2 / 2);
            y = commonLocation[1];
        } else if (angle == 270) {
            this.fvBeautyPopWindow.getContentView().findViewById(2131756067).setRotation(180.0f);
            int iconOffset = Util.dip2px(getActivity(), 46.0f);
            x = (commonLocation[0] - bottomBarWidth) - iconOffset;
            y = (displayMetrics.heightPixels - bottomBarWidth) / 2;
        } else {
            int iconOffset2 = Util.dip2px(getActivity(), 46.0f);
            x = (commonLocation[0] - bottomBarWidth) - iconOffset2;
            y = (displayMetrics.heightPixels - bottomBarWidth) / 2;
        }
        this.fvBeautyPopWindow.setFocusable(false);
        this.fvBeautyPopWindow.update();
        this.fvBeautyPopWindow.showAtLocation(this.llLayout, 0, x, y);
        this.fvBeautyPopWindow.setFocusable(true);
        this.fvBeautyPopWindow.update();
        this.fvBeautyPop.setButtonOnClick(new C075020());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$20 */
    class C075020 implements FVBeautyPop.CheckButtonOnclick {
        C075020() {
        }

        @Override // com.freevisiontech.fvmobile.widget.FVBeautyPop.CheckButtonOnclick
        public void onClick(View view) {
            FVBottomBarFragment.this.fvBeautyPopWindow.dismiss();
            ViseLog.m1222e("onClick isBeautyShowed :" + FVBottomBarFragment.this.isBeautyShowed);
            FVBottomBarFragment.this.isBeautyShowed = false;
        }
    }

    private void showPhotoCommonPop(int type) {
        FVPhotoModeCommonShortcutPop csPop = new FVPhotoModeCommonShortcutPop();
        csPop.init(getActivity(), this.cameraManager, type);
        Point deviceSize = Util.getDeviceSize(getActivity());
        int height = deviceSize.y - Util.dip2px(getActivity(), 30.0f);
        PopupWindow pop = new PopupWindow(csPop.getView(), Util.dip2px(getActivity(), 60.0f), height, true);
        pop.setBackgroundDrawable(new ColorDrawable(0));
        pop.setAnimationStyle(2131427751);
        pop.setOutsideTouchable(true);
        csPop.setPop(pop, csPop);
        pop.setOnDismissListener(new C075121(csPop));
        pop.setFocusable(false);
        pop.update();
        int[] commonLocation = new int[2];
        this.btnCommonPop.getLocationOnScreen(commonLocation);
        int popWidth = Util.dip2px(getActivity(), 60.0f);
        int x = (commonLocation[0] - popWidth) - Util.dip2px(getActivity(), 30.0f);
        int y = Util.dip2px(getActivity(), 15.0f);
        pop.showAtLocation(this.btnCommonPop, 0, x, y);
        Util.fullScreenImmersive(pop.getContentView());
        pop.setFocusable(true);
        pop.update();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$21 */
    class C075121 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVPhotoModeCommonShortcutPop val$csPop;

        C075121(FVPhotoModeCommonShortcutPop fVPhotoModeCommonShortcutPop) {
            this.val$csPop = fVPhotoModeCommonShortcutPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            this.val$csPop.unRegisterListener();
        }
    }

    private void dealUnclickableMode() {
        int fullShot = ((Integer) SPUtils.get(getActivity(), "full_shot", 10024)).intValue();
        if (fullShot != 10024) {
            this.llLayout.setVisibility(4);
            this.btnCommonPop.setVisibility(4);
            this.btnBleConnect.setVisibility(4);
            this.btnOpenBeauty.setEnabled(false);
        } else {
            this.llLayout.setBackgroundColor(getResources().getColor(2131624115));
            this.llBottomShadow.setVisibility(0);
            this.btnIconShow.setVisibility(4);
            this.btnLensSwitch.setVisibility(4);
            this.btnFlashSwitch.setVisibility(4);
            boolean interceptor = ((Boolean) SPUtils.get(this.mContext, "pop_show_outside_click_interceptor", false)).booleanValue();
            if (interceptor) {
                this.btnFollow.setVisibility(4);
            }
            if (MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 3 || MoveTimelapseUtil.getInstance().getCameraProgressLinear() == 2 || MoveTimelapseUtil.getInstance().getIsHitchCockRecord() == 1 || CameraUtils.utilsIsMIUI()) {
                this.btnFollow.setVisibility(4);
            }
        }
        if (this.isPhotoMode) {
            this.fragment_buttom_bar_photo_check.setVisibility(4);
        } else {
            this.fragment_buttom_bar_video_check.setVisibility(4);
        }
        Util.sendIntEventMessge(106700, "1");
    }

    private void recoverUnclickMode() {
        int fullShot = ((Integer) SPUtils.get(getActivity(), "full_shot", 10024)).intValue();
        if (fullShot != 10024) {
            this.llLayout.setVisibility(0);
            this.btnCommonPop.setVisibility(0);
            this.btnBleConnect.setVisibility(0);
            this.btnOpenBeauty.setEnabled(true);
        } else {
            this.llBottomShadow.setVisibility(8);
            this.llLayout.setBackground(getResources().getDrawable(2130837776));
            this.btnIconShow.setVisibility(0);
            this.btnLensSwitch.setVisibility(0);
            this.btnFlashSwitch.setVisibility(0);
            this.btnFollow.setVisibility(0);
        }
        if (this.isPhotoMode) {
            this.fragment_buttom_bar_photo_check.setVisibility(0);
        } else {
            this.fragment_buttom_bar_video_check.setVisibility(0);
        }
        Util.sendIntEventMessge(106700, "0");
    }

    private void getCurrentPic() {
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
            this.mMyCountDownTimer = new MyCountDownTimer(1000L, 1000L);
            this.mMyCountDownTimer.start();
        } else {
            this.mMyCountDownTimer = new MyCountDownTimer(1000L, 1000L);
            this.mMyCountDownTimer.start();
        }
    }

    class MyCountDownTimer extends CountDownTimer {
        public MyCountDownTimer(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            if (FVBottomBarFragment.this.mHandler != null) {
                while (FVBottomBarFragment.this.mHandler.hasMessages(34)) {
                    FVBottomBarFragment.this.mHandler.removeMessages(34);
                }
                FVBottomBarFragment.this.mHandler.sendEmptyMessage(34);
            }
        }
    }

    private void showCurrentPicByEvent(FVModeSelectEvent fvModeSelectEvent) {
        String path = (String) fvModeSelectEvent.getMessage();
        if (!Util.isEmpty(path)) {
            File file = new File(path);
            if (file.exists()) {
                Glide.with(getActivity()).load(path).error(2130903234).into(new C075222(this.btnIconShow));
            } else {
                this.mHandler.sendEmptyMessage(34);
                new Handler().postDelayed(new RunnableC075323(), 100L);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$22 */
    class C075222 extends GlideDrawableImageViewTarget {
        C075222(ImageView x0) {
            super(x0);
        }

        @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget, com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(Object obj, GlideAnimation glideAnimation) {
            onResourceReady((GlideDrawable) obj, (GlideAnimation<? super GlideDrawable>) glideAnimation);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$22$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                FVBottomBarFragment.this.takePhotoCanOk = true;
                Log.e("-----------", "------- 拍照结束 加载 -----" + System.currentTimeMillis());
            }
        }

        @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget
        public void onResourceReady(GlideDrawable resource, GlideAnimation<? super GlideDrawable> animation) {
            super.onResourceReady(resource, animation);
            new Handler().postDelayed(new AnonymousClass1(), 100L);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$23 */
    class RunnableC075323 implements Runnable {
        RunnableC075323() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVBottomBarFragment.this.takePhotoCanOk = true;
            Log.e("-----------", "------- 拍照结束 异常 -----" + System.currentTimeMillis());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBtnPhotoVideoEnable(boolean enable) {
        if (this.btnPhotoVideo != null) {
            this.btnPhotoVideo.setEnabled(enable);
        }
    }

    private void setChangePhotoVideoModeEnable(boolean enable) {
        if (this.isPhotoMode) {
            this.btnVideoMode.setEnabled(enable);
        } else {
            this.btnPhotoMode.setEnabled(enable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCameraLensEnable(boolean enable) {
        if (this.btnLensSwitch != null) {
            this.btnLensSwitch.setEnabled(enable);
        }
    }

    public void sendPtzPhotoOrVideoDismissPop() {
        Util.sendIntEventMessge(106900);
    }

    public boolean getPtzRecordExclusion() {
        return CameraUtils.isFullShotIng() || CameraUtils.isMoveTimelapseIng() || CameraUtils.isMoveTimelapseRecording() || CameraUtils.isTimelapseIng() || CameraUtils.isDelayPhotoIng();
    }

    public boolean getPtzTakePhotoExclusion() {
        return CameraUtils.isFullShotIng() || CameraUtils.isMoveTimelapseIng() || CameraUtils.isMoveTimelapseRecording() || CameraUtils.isTimelapseIng() || CameraUtils.isDelayPhotoIng();
    }

    public boolean getPtzStretchLensExclusion() {
        return CameraUtils.isFullShotIng() || CameraUtils.isLongExposureIng() || CameraUtils.isFollowIng();
    }

    public boolean getPtzStretchLensExclusionAnd210() {
        if (CameraUtils.getCurrentPageIndex() == 2) {
            return CameraUtils.isFullShotIng() || CameraUtils.isLongExposureIng();
        }
        return CameraUtils.isFullShotIng() || CameraUtils.isLongExposureIng() || CameraUtils.isFollowIng();
    }

    public boolean getPtzCenterFoucusExclusion() {
        return CameraUtils.isFullShotIng() || CameraUtils.isLongExposureIng();
    }

    public boolean getPtzExposureExclusion() {
        return CameraUtils.isFullShotIng() || CameraUtils.isLongExposureIng();
    }

    public boolean getPtzChangeLensExclusion() {
        return CameraUtils.isFullShotIng() || CameraUtils.isMoveTimelapseIng() || CameraUtils.isMoveTimelapseRecording() || CameraUtils.isLongExposureIng() || CameraUtils.isTimelapseIng() || CameraUtils.isFollowIng() || CameraUtils.isRecordingIng();
    }

    private void setCommonPopStatus(int type, boolean opened) {
        if (type == 0) {
            if (opened) {
                int fsMode = ((Integer) SPUtils.get(getActivity(), "full_shot", 10024)).intValue();
                if (fsMode == 10025) {
                    this.btnCommonPop.setImageResource(2130903102);
                } else if (fsMode == 10026) {
                    this.btnCommonPop.setImageResource(2130903105);
                } else if (fsMode == 10027) {
                    this.btnCommonPop.setImageResource(2130903108);
                } else if (fsMode == 10028) {
                    this.btnCommonPop.setImageResource(2130903110);
                }
                this.btnCommonPop.setVisibility(0);
                this.btnCommonPop.setTag(0);
                return;
            }
            this.btnCommonPop.setVisibility(4);
            return;
        }
        if (type == 1) {
            if (opened) {
                int leMode = ((Integer) SPUtils.get(getActivity(), "long_exposure_mode", 106205)).intValue();
                if (leMode == 106206) {
                    this.btnCommonPop.setImageResource(2130903256);
                } else if (leMode == 106207) {
                    this.btnCommonPop.setImageResource(2130903258);
                }
                this.btnCommonPop.setVisibility(0);
                this.btnCommonPop.setTag(1);
                return;
            }
            this.btnCommonPop.setVisibility(4);
            return;
        }
        if (type == 2) {
            if (opened) {
                int dpMode = ((Integer) SPUtils.get(getActivity(), "delay_take_photo_mode", 100011)).intValue();
                if (dpMode == 100012) {
                    this.btnCommonPop.setImageResource(2130903156);
                } else if (dpMode == 100013) {
                    this.btnCommonPop.setImageResource(2130903160);
                } else if (dpMode == 10014) {
                    this.btnCommonPop.setImageResource(2130903152);
                }
                if (this.beautyOpen) {
                    this.btnCommonPop.setVisibility(0);
                    this.btnOpenBeauty.setVisibility(0);
                } else {
                    this.btnCommonPop.setVisibility(0);
                }
                this.btnCommonPop.setTag(2);
                return;
            }
            if (this.beautyOpen) {
                this.btnOpenBeauty.setVisibility(4);
                this.btnCommonPop.setImageResource(2130903286);
                this.btnCommonPop.setVisibility(0);
                this.btnCommonPop.setTag(3);
                return;
            }
            this.btnOpenBeauty.setVisibility(4);
            this.btnCommonPop.setVisibility(4);
            return;
        }
        if (type == 3) {
            if (opened) {
                if (this.delayPhotoOpen) {
                    this.btnOpenBeauty.setVisibility(0);
                    return;
                }
                this.btnCommonPop.setImageResource(2130903286);
                this.btnCommonPop.setVisibility(0);
                this.btnOpenBeauty.setVisibility(4);
                this.btnCommonPop.setTag(3);
                return;
            }
            if (this.delayPhotoOpen) {
                this.btnOpenBeauty.setVisibility(4);
            } else {
                this.btnCommonPop.setVisibility(4);
            }
        }
    }

    private void showCommonPop() {
        int type = ((Integer) this.btnCommonPop.getTag()).intValue();
        if (type == 0) {
            showPhotoCommonPop(type);
            return;
        }
        if (type == 1) {
            showPhotoCommonPop(type);
        } else if (type == 2) {
            showPhotoCommonPop(type);
        } else if (type == 3) {
            showBeautyPop();
        }
    }

    private class OrientationBroad extends BroadcastReceiver {
        private OrientationBroad() {
        }

        /* synthetic */ OrientationBroad(FVBottomBarFragment x0, HandlerC07381 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            if (orientation != -1) {
                FVBottomBarFragment.this.getAngle();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getAngle() {
        int angle = ScreenOrientationUtil.getInstance().getOrientation();
        if (angle == 0) {
            this.mHandler.sendEmptyMessage(0);
            return;
        }
        if (angle == 90) {
            this.mHandler.sendEmptyMessage(90);
        } else if (angle == 180) {
            this.mHandler.sendEmptyMessage(180);
        } else if (angle == 270) {
            this.mHandler.sendEmptyMessage(270);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotateView(int angle, View... views) {
        for (View view : views) {
            if (this.mStartAngle != angle) {
                ObjectAnimator animator = ObjectAnimator.ofFloat(view, "rotation", this.mStartAngle, angle);
                animator.setDuration(300L);
                animator.setInterpolator(new LinearInterpolator());
                animator.start();
                animator.addListener(new C075424(angle));
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVBottomBarFragment$24 */
    class C075424 extends AnimatorListenerAdapter {
        final /* synthetic */ int val$angle;

        C075424(int i) {
            this.val$angle = i;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            FVBottomBarFragment.this.mStartAngle = this.val$angle;
        }
    }

    public void showProgress(String msg) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new LoadingView(this.mContext);
            this.mProgressDialog.setCancelable(true);
            this.mProgressDialog.setCanceledOnTouchOutside(true);
        }
        this.mProgressDialog.setMessage(msg);
        this.mProgressDialog.show();
    }

    public void hideProgress() {
        if (this.mProgressDialog != null) {
            this.mProgressDialog.dismiss();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ViseLog.m1222e("BottomBarFragment onDestroyView");
        if (this.mHandler != null) {
            this.mHandler.removeCallbacksAndMessages(null);
        }
        if (this.myHitchCockHandler != null) {
            this.myHitchCockHandler.removeCallbacksAndMessages(null);
        }
        if (this.handlerWhiteBalance != null) {
            this.handlerWhiteBalance.removeCallbacksAndMessages(null);
        }
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
        }
        ButterKnife.unbind(this);
        EventBus.getDefault().unregister(this);
        this.startSeekThread = false;
        this.startSeekThreadExposure = false;
        this.startSeekThread300 = false;
        this.startSeekThreadNew300 = false;
        this.startSeekThread210 = false;
        this.startSeekThreadNew210 = false;
        this.startSeekThreadExposure300 = false;
        this.startSeekThreadMF210 = false;
        this.startHitchCockVideo = false;
        this.startHitchCockVideoWT = true;
        this.startHitchCockVideoMF = true;
        this.startSeekThreadHandModel210 = false;
        if (this.seekThreed != null && this.seekThreed.isAlive()) {
            this.seekThreed.interrupt();
        }
        if (this.seekZoomThreed210 != null && this.seekZoomThreed210.isAlive()) {
            this.seekZoomThreed210.interrupt();
        }
    }
}
