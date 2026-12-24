package com.freevisiontech.fvmobile.fragment;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Environment;
import android.os.Handler;
import android.support.annotation.IdRes;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.util.Range;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.alanapi.switchbutton.SwitchButton;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.cameralib.Size;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVAdvancedSettingAvtivity;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.freevisiontech.fvmobile.utility.BluetoothHeadsetUtil;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.widget.FVCameraCompaModeChangeDialog;
import com.freevisiontech.fvmobile.widget.StorageChangeDialog;
import com.freevisiontech.fvmobile.widget.ToastMicrophoneBluetoothDialog;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVAdvancedSetCameraFragment extends BaseFragment implements RadioGroup.OnCheckedChangeListener, View.OnClickListener {
    public static final String TAG = "FVAdvancedSetCameraFragment";
    private BaseRVAdapter adapterHighSpeed;
    private FVCameraCompaModeChangeDialog cameraCompaModeChangeDialog;
    private RelativeLayout camera_prevent_jitter_setting;
    private LinearLayout camera_prevent_jitter_setting_linear;
    private SwitchButton camera_prevent_jitter_switch_button;
    private int checkHighSpeedPosition;
    private RadioButton high_speed_record_rb_ratio120;
    private RadioButton high_speed_record_rb_ratio240;
    private View high_speed_record_rb_ratio240_view;
    private RadioButton high_speed_record_rb_ratio480;
    private View high_speed_record_rb_ratio480_view;
    private RadioButton high_speed_record_rb_ratio960;
    private RecyclerView high_speed_record_recycler;
    private LinearLayout high_speed_record_recycler_linear;
    private RadioGroup high_speed_record_rg_ratio;
    private List itemAllName;
    private List itemVisible;
    private List itemVisibleSort;
    private ImageView iv_mark_model_setting_auto;
    private ImageView iv_mark_model_setting_hand;
    private ImageView iv_set_camera_lock_focus_select;
    private ImageView iv_set_camera_mode_pro_select;
    private ImageView iv_set_camera_mode_trad_select;
    private ImageView iv_set_camera_move_focus_select;
    private ImageView iv_set_camera_move_lapse_high_select;
    private ImageView iv_set_camera_move_lapse_low_select;
    private ImageView iv_set_camera_panama_lock_no_select;
    private ImageView iv_set_camera_panama_lock_yes_select;
    private ImageView iv_set_mark_velocity_high_select;
    private ImageView iv_set_mark_velocity_medium_select;
    private ImageView iv_set_mark_velocity_slow_select;
    private ImageView iv_set_microphone_sound_bouetooth_select;
    private ImageView iv_set_microphone_sound_system_select;
    private ImageView iv_set_zoom_velocity_medium_select;
    private ImageView iv_set_zoom_velocity_slow_select;
    private ImageView iv_storage_path_album;
    private ImageView iv_storage_path_sd;
    private int linearDistanceTop;
    private List list;
    private LinearLayout ll_camera_focus;
    private LinearLayout ll_camera_panama_save;
    private LinearLayout ll_mark_model_setting;
    private LinearLayout ll_microphone_sound;
    private LinearLayout ll_move_lapse_high_or_low;
    private LinearLayout ll_panama_lock_yes_or_no;
    private LinearLayout ll_photo_resolution;
    private LinearLayout ll_set_mark_velocity;
    private LinearLayout ll_storage_path;
    private LinearLayout ll_video_resolution;
    private LinearLayout ll_zoom_velocity_speed;
    private Context mContext;
    private MyCountDownTimer mMyCountDownTimer;
    private RelativeLayout panama_save_setting;
    private int photoVideoItemVisibilityNums;
    private RadioButton rb_photo_ratio1920;
    private RadioButton rb_photo_ratio2560;
    private View rb_photo_ratio2560_view;
    private RadioButton rb_ratio1080;
    private RadioButton rb_ratio2160;
    private View rb_ratio2160_linear;
    private RadioButton rb_ratio480;
    private View rb_ratio480_linear;
    private RadioButton rb_ratio720;
    private RadioGroup rgRatio;
    private RadioGroup rg_photo_ratio;
    private RelativeLayout rlRecoverCameraSetting;
    private RelativeLayout rl_mark_model_setting_auto;
    private RelativeLayout rl_mark_model_setting_hand;
    private RelativeLayout rl_mark_point_change_smooth;
    private RelativeLayout rl_mark_point_change_speed;
    private RelativeLayout rl_recover_camera_setting;
    private RelativeLayout rl_set_camera_lock_focus;
    private RelativeLayout rl_set_camera_mode_pro;
    private LinearLayout rl_set_camera_mode_pro_linear;
    private RelativeLayout rl_set_camera_mode_trad;
    private RelativeLayout rl_set_camera_move_focus;
    private RelativeLayout rl_set_camera_move_lapse_high;
    private RelativeLayout rl_set_camera_move_lapse_low;
    private RelativeLayout rl_set_camera_panama_lock_no;
    private RelativeLayout rl_set_camera_panama_lock_yes;
    private RelativeLayout rl_set_mark_velocity_high;
    private RelativeLayout rl_set_mark_velocity_medium;
    private RelativeLayout rl_set_mark_velocity_slow;
    private RelativeLayout rl_set_microphone_sound_bouetooth;
    private RelativeLayout rl_set_microphone_sound_system;
    private RelativeLayout rl_set_zoom_velocity_medium;
    private RelativeLayout rl_set_zoom_velocity_slow;
    private RelativeLayout rl_storage_path_album;
    private RelativeLayout rl_storage_path_sd;
    private ScrollView scrollview;
    private SeekBar seekbar_mark_point_change_smooth;
    private SeekBar seekbar_mark_point_change_speed;
    private StorageChangeDialog storageChangeDialog;
    private TextView storage_sd_card_path;
    private SwitchButton switchButtonPanama;
    private ToastMicrophoneBluetoothDialog toastMicrophoneBluetoothDialog;
    private TextView tv_mark_point_change_setting;
    private TextView tv_mark_point_change_smooth_set;
    private TextView tv_mark_point_change_speed_set;
    private View view;
    private boolean isFront = false;
    private int stirPosition = -1;
    private boolean scaleSlide = false;
    private int variValue = 1;
    private boolean switchButtonItemValue = false;
    boolean itemIsSeekBar = false;
    private Runnable runnable = new RunnableC06996();
    private String highSpeed = "";
    private Runnable runnableHighSpeed = new RunnableC07018();

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        this.view = inflater.inflate(2130968735, container, false);
        this.mContext = getActivity();
        this.itemVisible = new ArrayList();
        this.itemAllName = new ArrayList(Arrays.asList("rb_photo_ratio2560", "rb_photo_ratio1920", "rb_ratio1080", "rb_ratio720", "rb_ratio480", "rb_ratio2160", "high_speed_record_recycler_0", "high_speed_record_recycler_1", "high_speed_record_recycler_2", "high_speed_record_recycler_3", "high_speed_record_recycler_4", "rl_set_camera_move_lapse_high", "rl_set_camera_move_lapse_low", "rl_set_camera_mode_pro", "rl_set_camera_mode_trad", "rl_set_camera_panama_lock_yes", "rl_set_camera_panama_lock_no", "rl_set_microphone_sound_system", "rl_set_microphone_sound_bouetooth", "rl_set_zoom_velocity_medium", "rl_set_zoom_velocity_slow", "panama_save_setting", "rl_storage_path_album", "rl_storage_path_sd", "camera_prevent_jitter_setting", "rl_mark_model_setting_auto", "rl_mark_model_setting_hand"));
        this.itemVisible.add("rl_set_camera_move_lapse_high");
        this.itemVisible.add("rl_set_camera_move_lapse_low");
        this.itemVisible.add("rl_set_camera_mode_pro");
        this.itemVisible.add("rl_set_camera_mode_trad");
        this.itemVisible.add("rl_set_camera_panama_lock_yes");
        this.itemVisible.add("rl_set_camera_panama_lock_no");
        this.itemVisible.add("rl_set_microphone_sound_system");
        this.itemVisible.add("rl_set_microphone_sound_bouetooth");
        this.itemVisible.add("rl_set_zoom_velocity_medium");
        this.itemVisible.add("rl_set_zoom_velocity_slow");
        this.itemVisible.add("panama_save_setting");
        this.itemVisible.add("rl_storage_path_album");
        this.itemVisible.add("rl_storage_path_sd");
        this.itemVisible.add("rl_mark_model_setting_auto");
        this.itemVisible.add("rl_mark_model_setting_hand");
        this.ll_photo_resolution = (LinearLayout) this.view.findViewById(2131755857);
        this.ll_video_resolution = (LinearLayout) this.view.findViewById(2131755863);
        this.high_speed_record_recycler_linear = (LinearLayout) this.view.findViewById(2131755872);
        this.ll_move_lapse_high_or_low = (LinearLayout) this.view.findViewById(2131755881);
        this.rl_set_camera_mode_pro_linear = (LinearLayout) this.view.findViewById(2131755887);
        this.ll_camera_focus = (LinearLayout) this.view.findViewById(2131755893);
        this.ll_panama_lock_yes_or_no = (LinearLayout) this.view.findViewById(2131755898);
        this.ll_microphone_sound = (LinearLayout) this.view.findViewById(2131755904);
        this.ll_zoom_velocity_speed = (LinearLayout) this.view.findViewById(2131755910);
        this.ll_camera_panama_save = (LinearLayout) this.view.findViewById(2131755915);
        this.ll_storage_path = (LinearLayout) this.view.findViewById(2131755919);
        this.rl_storage_path_album = (RelativeLayout) this.view.findViewById(2131755920);
        this.rl_storage_path_sd = (RelativeLayout) this.view.findViewById(2131755922);
        this.storage_sd_card_path = (TextView) this.view.findViewById(2131755924);
        this.rl_recover_camera_setting = (RelativeLayout) this.view.findViewById(2131755930);
        this.tv_mark_point_change_setting = (TextView) this.view.findViewById(2131755931);
        this.rl_mark_point_change_speed = (RelativeLayout) this.view.findViewById(2131755932);
        this.rl_mark_point_change_smooth = (RelativeLayout) this.view.findViewById(2131755936);
        this.seekbar_mark_point_change_speed = (SeekBar) this.view.findViewById(2131755934);
        this.seekbar_mark_point_change_smooth = (SeekBar) this.view.findViewById(2131755939);
        this.tv_mark_point_change_speed_set = (TextView) this.view.findViewById(2131755935);
        this.tv_mark_point_change_smooth_set = (TextView) this.view.findViewById(2131755940);
        setSeekBarMarkPointSmooth();
        this.scrollview = (ScrollView) this.view.findViewById(2131755203);
        this.rb_ratio2160 = (RadioButton) this.view.findViewById(2131755870);
        this.rb_ratio1080 = (RadioButton) this.view.findViewById(2131755865);
        this.rb_ratio720 = (RadioButton) this.view.findViewById(2131755866);
        this.rb_ratio480 = (RadioButton) this.view.findViewById(2131755868);
        this.rb_ratio1080.setText("3840x2160");
        this.rb_ratio720.setText("1920x1080");
        this.rb_ratio480.setText("1280x720");
        this.rb_ratio2160.setText("720x480");
        this.rgRatio = (RadioGroup) this.view.findViewById(2131755864);
        this.rb_ratio2160_linear = this.view.findViewById(2131755869);
        this.rb_ratio480_linear = this.view.findViewById(2131755867);
        this.high_speed_record_rb_ratio120 = (RadioButton) this.view.findViewById(2131755875);
        this.high_speed_record_rb_ratio240 = (RadioButton) this.view.findViewById(2131755876);
        this.high_speed_record_rb_ratio480 = (RadioButton) this.view.findViewById(2131755878);
        this.high_speed_record_rb_ratio960 = (RadioButton) this.view.findViewById(2131755880);
        this.high_speed_record_rg_ratio = (RadioGroup) this.view.findViewById(2131755874);
        this.high_speed_record_rb_ratio240_view = this.view.findViewById(2131755877);
        this.high_speed_record_rb_ratio480_view = this.view.findViewById(2131755879);
        this.rlRecoverCameraSetting = (RelativeLayout) this.view.findViewById(2131755930);
        this.rg_photo_ratio = (RadioGroup) this.view.findViewById(2131755858);
        this.rb_photo_ratio2560 = (RadioButton) this.view.findViewById(2131755859);
        this.rb_photo_ratio1920 = (RadioButton) this.view.findViewById(2131755861);
        this.rb_photo_ratio2560_view = this.view.findViewById(2131755860);
        this.switchButtonPanama = (SwitchButton) this.view.findViewById(2131755918);
        this.rl_set_camera_move_focus = (RelativeLayout) this.view.findViewById(2131755894);
        this.iv_set_camera_move_focus_select = (ImageView) this.view.findViewById(2131755895);
        this.rl_set_camera_lock_focus = (RelativeLayout) this.view.findViewById(2131755896);
        this.iv_set_camera_lock_focus_select = (ImageView) this.view.findViewById(2131755897);
        this.rl_set_camera_move_lapse_high = (RelativeLayout) this.view.findViewById(2131755882);
        this.iv_set_camera_move_lapse_high_select = (ImageView) this.view.findViewById(2131755883);
        this.rl_set_camera_move_lapse_low = (RelativeLayout) this.view.findViewById(2131755884);
        this.iv_set_camera_move_lapse_low_select = (ImageView) this.view.findViewById(2131755885);
        this.rl_set_camera_panama_lock_no = (RelativeLayout) this.view.findViewById(2131755901);
        this.iv_set_camera_panama_lock_no_select = (ImageView) this.view.findViewById(2131755902);
        this.rl_set_camera_panama_lock_yes = (RelativeLayout) this.view.findViewById(2131755899);
        this.iv_set_camera_panama_lock_yes_select = (ImageView) this.view.findViewById(2131755900);
        this.rl_set_microphone_sound_system = (RelativeLayout) this.view.findViewById(2131755905);
        this.iv_set_microphone_sound_system_select = (ImageView) this.view.findViewById(2131755906);
        this.rl_set_microphone_sound_bouetooth = (RelativeLayout) this.view.findViewById(2131755907);
        this.iv_set_microphone_sound_bouetooth_select = (ImageView) this.view.findViewById(2131755908);
        this.rl_set_zoom_velocity_medium = (RelativeLayout) this.view.findViewById(2131755911);
        this.iv_set_zoom_velocity_medium_select = (ImageView) this.view.findViewById(2131755912);
        this.rl_set_zoom_velocity_slow = (RelativeLayout) this.view.findViewById(2131755913);
        this.iv_set_zoom_velocity_slow_select = (ImageView) this.view.findViewById(2131755914);
        this.rl_set_camera_mode_pro = (RelativeLayout) this.view.findViewById(2131755888);
        this.iv_set_camera_mode_pro_select = (ImageView) this.view.findViewById(2131755889);
        this.rl_set_camera_mode_trad = (RelativeLayout) this.view.findViewById(2131755890);
        this.iv_set_camera_mode_trad_select = (ImageView) this.view.findViewById(2131755891);
        this.high_speed_record_recycler_linear = (LinearLayout) this.view.findViewById(2131755872);
        this.ll_set_mark_velocity = (LinearLayout) this.view.findViewById(2131755946);
        this.rl_set_mark_velocity_high = (RelativeLayout) this.view.findViewById(2131755947);
        this.rl_set_mark_velocity_medium = (RelativeLayout) this.view.findViewById(2131755949);
        this.rl_set_mark_velocity_slow = (RelativeLayout) this.view.findViewById(2131755951);
        this.iv_set_mark_velocity_high_select = (ImageView) this.view.findViewById(2131755948);
        this.iv_set_mark_velocity_medium_select = (ImageView) this.view.findViewById(2131755950);
        this.iv_set_mark_velocity_slow_select = (ImageView) this.view.findViewById(2131755952);
        this.ll_mark_model_setting = (LinearLayout) this.view.findViewById(2131755941);
        this.rl_mark_model_setting_auto = (RelativeLayout) this.view.findViewById(2131755942);
        this.iv_mark_model_setting_auto = (ImageView) this.view.findViewById(2131755943);
        this.rl_mark_model_setting_hand = (RelativeLayout) this.view.findViewById(2131755944);
        this.iv_mark_model_setting_hand = (ImageView) this.view.findViewById(2131755945);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            this.ll_set_mark_velocity.setVisibility(8);
            this.tv_mark_point_change_setting.setVisibility(8);
            this.rl_mark_point_change_speed.setVisibility(8);
            this.rl_mark_point_change_smooth.setVisibility(8);
            this.ll_mark_model_setting.setVisibility(0);
        } else {
            this.ll_set_mark_velocity.setVisibility(8);
            this.tv_mark_point_change_setting.setVisibility(8);
            this.rl_mark_point_change_speed.setVisibility(8);
            this.rl_mark_point_change_smooth.setVisibility(8);
            this.ll_mark_model_setting.setVisibility(8);
        }
        initStatus();
        initView();
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
            this.mMyCountDownTimer = new MyCountDownTimer(1000L, 1000L);
            this.mMyCountDownTimer.start();
        } else {
            this.mMyCountDownTimer = new MyCountDownTimer(1000L, 1000L);
            this.mMyCountDownTimer.start();
        }
        this.switchButtonPanama.setOnCheckedChangeListener(new C06901());
        int panama_save = ((Integer) SPUtils.get(getActivity(), "panama_photo_save_yes_no", 107010)).intValue();
        if (panama_save == 107020) {
            this.switchButtonPanama.setChecked(true);
        } else {
            this.switchButtonPanama.setChecked(false);
        }
        int mark_point_spacing = ((Integer) SPUtils.get(getActivity(), "mark_point_spacing_yes_no", 107022)).intValue();
        if (mark_point_spacing == 107021) {
            this.iv_mark_model_setting_auto.setVisibility(8);
            this.iv_mark_model_setting_hand.setVisibility(0);
        } else {
            this.iv_mark_model_setting_auto.setVisibility(0);
            this.iv_mark_model_setting_hand.setVisibility(8);
        }
        this.iv_storage_path_album = (ImageView) this.view.findViewById(2131755921);
        this.iv_storage_path_sd = (ImageView) this.view.findViewById(2131755923);
        this.camera_prevent_jitter_setting_linear = (LinearLayout) this.view.findViewById(2131755925);
        this.camera_prevent_jitter_switch_button = (SwitchButton) this.view.findViewById(2131755928);
        this.camera_prevent_jitter_switch_button.setOnCheckedChangeListener(new C06952());
        TextView camera_prevent_jitter_body_text = (TextView) this.view.findViewById(2131755929);
        if (CameraUtils.getVideoStabilizationSupport()) {
            camera_prevent_jitter_body_text.setVisibility(8);
        } else {
            camera_prevent_jitter_body_text.setVisibility(0);
            this.camera_prevent_jitter_switch_button.setClickable(false);
        }
        int camera_prevent_jitter = ((Integer) SPUtils.get(getActivity(), "camera_prevent_jitter_yes_no", 107015)).intValue();
        if (camera_prevent_jitter == 107017) {
            this.camera_prevent_jitter_switch_button.setChecked(true);
        } else {
            this.camera_prevent_jitter_switch_button.setChecked(false);
        }
        int camera_focus = ((Integer) SPUtils.get(getActivity(), "camera_focus_lock_or_move", 107040)).intValue();
        if (camera_focus == 107040) {
            this.iv_set_camera_move_focus_select.setVisibility(0);
            this.iv_set_camera_lock_focus_select.setVisibility(8);
        } else {
            this.iv_set_camera_move_focus_select.setVisibility(8);
            this.iv_set_camera_lock_focus_select.setVisibility(0);
        }
        int panama_photo_focus_lock_yes_or_no = ((Integer) SPUtils.get(getActivity(), "panama_photo_focus_lock_yes_or_no", 107080)).intValue();
        if (panama_photo_focus_lock_yes_or_no == 107080) {
            this.iv_set_camera_panama_lock_no_select.setVisibility(8);
            this.iv_set_camera_panama_lock_yes_select.setVisibility(0);
        } else {
            this.iv_set_camera_panama_lock_no_select.setVisibility(0);
            this.iv_set_camera_panama_lock_yes_select.setVisibility(8);
        }
        int microphone_sound_sysytem_or_bouetooth = ((Integer) SPUtils.get(getActivity(), "microphone_sound_sysytem_or_bouetooth", 107091)).intValue();
        if (microphone_sound_sysytem_or_bouetooth == 107091) {
            this.iv_set_microphone_sound_bouetooth_select.setVisibility(8);
            this.iv_set_microphone_sound_system_select.setVisibility(0);
        } else {
            this.iv_set_microphone_sound_bouetooth_select.setVisibility(0);
            this.iv_set_microphone_sound_system_select.setVisibility(8);
        }
        int zoom_velocity_medium_or_slow = ((Integer) SPUtils.get(getActivity(), "zoom_velocity_medium_or_slow", 107094)).intValue();
        if (zoom_velocity_medium_or_slow == 107094) {
            this.iv_set_zoom_velocity_medium_select.setVisibility(0);
            this.iv_set_zoom_velocity_slow_select.setVisibility(8);
        } else {
            this.iv_set_zoom_velocity_medium_select.setVisibility(8);
            this.iv_set_zoom_velocity_slow_select.setVisibility(0);
        }
        int mark_velocity = ((Integer) SPUtils.get(getActivity(), "camera_vilta_x_mark_velocity", 107730)).intValue();
        if (mark_velocity == 107730) {
            this.iv_set_mark_velocity_high_select.setVisibility(0);
            this.iv_set_mark_velocity_medium_select.setVisibility(8);
            this.iv_set_mark_velocity_slow_select.setVisibility(8);
        } else if (mark_velocity == 107731) {
            this.iv_set_mark_velocity_high_select.setVisibility(8);
            this.iv_set_mark_velocity_medium_select.setVisibility(0);
            this.iv_set_mark_velocity_slow_select.setVisibility(8);
        } else {
            this.iv_set_mark_velocity_high_select.setVisibility(8);
            this.iv_set_mark_velocity_medium_select.setVisibility(8);
            this.iv_set_mark_velocity_slow_select.setVisibility(0);
        }
        int storage_path = ((Integer) SPUtils.get(getActivity(), "save_storage_path", 107750)).intValue();
        if (Util.getSDCardPath() == null || storage_path == 107750) {
            this.iv_storage_path_album.setVisibility(0);
            this.iv_storage_path_sd.setVisibility(8);
            this.storage_sd_card_path.setVisibility(8);
        } else {
            this.iv_storage_path_album.setVisibility(8);
            this.iv_storage_path_sd.setVisibility(0);
            this.storage_sd_card_path.setVisibility(0);
            this.storage_sd_card_path.setText(getString(2131296746) + ":" + Util.getParentPath(this.mContext));
        }
        this.list = new ArrayList();
        int cameraLevel = FVCameraManager.GetCameraLevel(getActivity());
        if (MoveTimelapseUtil.getCameraSelectOneOrTwo() != 0 || cameraLevel == -1 || cameraLevel != 2 || !Util.versionRelease()) {
        }
        if (MoveTimelapseUtil.getCameraSelectOneOrTwo() != 0) {
            if (MoveTimelapseUtil.getCameraSelectOneOrTwo() == 1) {
                this.iv_set_camera_mode_pro_select.setVisibility(8);
                this.iv_set_camera_mode_trad_select.setVisibility(0);
                CameraUtils.setUserCameraOneOrTwo(1);
                setCameraVideoOne();
                setCameraMoveLapseHighOrLowUI(1);
                this.camera_prevent_jitter_setting_linear.setVisibility(8);
            } else {
                this.iv_set_camera_mode_pro_select.setVisibility(0);
                this.iv_set_camera_mode_trad_select.setVisibility(8);
                CameraUtils.setUserCameraOneOrTwo(2);
                setCameraVideoTwo();
                setCameraMoveLapseHighOrLowUI(2);
                String manufacturer = Build.BRAND.toLowerCase();
                if (!"smartisan".equals(manufacturer)) {
                    setCameraHighSpeedRecord();
                }
                this.camera_prevent_jitter_setting_linear.setVisibility(0);
                this.itemVisible.add("camera_prevent_jitter_setting");
            }
        } else if (cameraLevel == 2) {
            this.iv_set_camera_mode_pro_select.setVisibility(8);
            this.iv_set_camera_mode_trad_select.setVisibility(0);
            CameraUtils.setUserCameraOneOrTwo(1);
            setCameraVideoOne();
            setCameraMoveLapseHighOrLowUI(1);
            this.camera_prevent_jitter_setting_linear.setVisibility(8);
        } else if (Util.versionRelease()) {
            this.iv_set_camera_mode_pro_select.setVisibility(0);
            this.iv_set_camera_mode_trad_select.setVisibility(8);
            CameraUtils.setUserCameraOneOrTwo(2);
            setCameraVideoTwo();
            setCameraMoveLapseHighOrLowUI(2);
            String manufacturer2 = Build.BRAND.toLowerCase();
            if (!"smartisan".equals(manufacturer2)) {
                setCameraHighSpeedRecord();
            }
            this.camera_prevent_jitter_setting_linear.setVisibility(0);
            this.itemVisible.add("camera_prevent_jitter_setting");
        } else if (cameraLevel == -1) {
            this.iv_set_camera_mode_pro_select.setVisibility(8);
            this.iv_set_camera_mode_trad_select.setVisibility(0);
            CameraUtils.setUserCameraOneOrTwo(1);
            setCameraVideoOne();
            setCameraMoveLapseHighOrLowUI(1);
            this.camera_prevent_jitter_setting_linear.setVisibility(8);
        } else {
            this.iv_set_camera_mode_pro_select.setVisibility(0);
            this.iv_set_camera_mode_trad_select.setVisibility(8);
            CameraUtils.setUserCameraOneOrTwo(2);
            setCameraVideoTwo();
            setCameraMoveLapseHighOrLowUI(2);
            String manufacturer3 = Build.BRAND.toLowerCase();
            if (!"smartisan".equals(manufacturer3)) {
                setCameraHighSpeedRecord();
            }
            this.camera_prevent_jitter_setting_linear.setVisibility(0);
            this.itemVisible.add("camera_prevent_jitter_setting");
        }
        TextView rl_set_camera_mode_pro_text = (TextView) this.view.findViewById(2131755892);
        if (cameraLevel == 2) {
            rl_set_camera_mode_pro_text.setText(2131296469);
        } else if (!Util.versionRelease() && cameraLevel == -1) {
            rl_set_camera_mode_pro_text.setText(2131296469);
        } else {
            rl_set_camera_mode_pro_text.setText(2131296467);
        }
        setCameraCheckEnableUI();
        this.panama_save_setting = (RelativeLayout) this.view.findViewById(2131755916);
        this.camera_prevent_jitter_setting = (RelativeLayout) this.view.findViewById(2131755926);
        CameraUtils.setFrameLayerNumber(21);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        new Handler().postDelayed(new RunnableC06963(), 100L);
        this.storageChangeDialog = new StorageChangeDialog(this.mContext);
        return this.view;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$1 */
    class C06901 implements CompoundButton.OnCheckedChangeListener {
        C06901() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "panama_photo_save_yes_no", 107020);
            } else {
                SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "panama_photo_save_yes_no", 107010);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$2 */
    class C06952 implements CompoundButton.OnCheckedChangeListener {
        C06952() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                if (!CameraUtils.getVideoStabilizationSupport()) {
                    FVAdvancedSetCameraFragment.this.camera_prevent_jitter_switch_button.setChecked(false);
                    return;
                } else {
                    Log.e("---------------", "--------- 相机防抖  打开  打开  打开 ------");
                    SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_prevent_jitter_yes_no", 107017);
                    return;
                }
            }
            if (!CameraUtils.getVideoStabilizationSupport()) {
                FVAdvancedSetCameraFragment.this.camera_prevent_jitter_switch_button.setChecked(false);
            } else {
                Log.e("---------------", "--------- 相机防抖  关闭  关闭  关闭 ------");
                SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_prevent_jitter_yes_no", 107015);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$3 */
    class RunnableC06963 implements Runnable {
        RunnableC06963() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
            if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
                FVAdvancedSetCameraFragment.this.itemVisibleSort = new ArrayList();
                FVAdvancedSetCameraFragment.this.itemVisibleSort.clear();
                for (int i = 0; i < FVAdvancedSetCameraFragment.this.itemAllName.size(); i++) {
                    for (int a = 0; a < FVAdvancedSetCameraFragment.this.itemVisible.size(); a++) {
                        if (FVAdvancedSetCameraFragment.this.itemAllName.get(i).toString().equals(FVAdvancedSetCameraFragment.this.itemVisible.get(a).toString())) {
                            FVAdvancedSetCameraFragment.this.itemVisibleSort.add(FVAdvancedSetCameraFragment.this.itemAllName.get(i).toString());
                        }
                    }
                }
                Log.e("-----------------", "----------  6666  7777  8888  9999   ---------  itemVisibleSort:" + FVAdvancedSetCameraFragment.this.itemVisibleSort);
                FVAdvancedSetCameraFragment.this.stirPosition = 0;
                FVAdvancedSetCameraFragment.this.setControlOnClickItemBlackgroundColor(FVAdvancedSetCameraFragment.this.controlItemStringToView(FVAdvancedSetCameraFragment.this.itemVisibleSort.get(FVAdvancedSetCameraFragment.this.stirPosition).toString()));
            }
            Log.e("-------------------", "---------   6666   8888   9999   7777   ----------   visNums:" + FVAdvancedSetCameraFragment.this.photoVideoItemVisibilityNums);
        }
    }

    private void setSeekBarMarkPointSmooth() {
        int changeSpeed = ((Integer) SPUtils.get(getActivity(), "camera_mark_point_change_speed", 3)).intValue();
        this.seekbar_mark_point_change_speed.setProgress(changeSpeed);
        this.tv_mark_point_change_speed_set.setText((changeSpeed + 1) + "");
        int changeSmooth = ((Integer) SPUtils.get(getActivity(), "camera_mark_point_change_smooth", 0)).intValue();
        this.seekbar_mark_point_change_smooth.setProgress(changeSmooth);
        this.tv_mark_point_change_smooth_set.setText((changeSmooth + 1) + "");
        this.seekbar_mark_point_change_speed.setOnSeekBarChangeListener(new C06974());
        this.seekbar_mark_point_change_smooth.setOnSeekBarChangeListener(new C06985());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$4 */
    class C06974 implements SeekBar.OnSeekBarChangeListener {
        C06974() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        @SuppressLint({"LongLogTag"})
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            Log.e("FVAdvancedSetCameraFragment", "onProgressChange: change_speed" + i);
            int progress = seekBar.getProgress();
            FVAdvancedSetCameraFragment.this.tv_mark_point_change_speed_set.setText((progress + 1) + "");
            SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_mark_point_change_speed", Integer.valueOf(progress));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            FVAdvancedSetCameraFragment.this.tv_mark_point_change_speed_set.setText((progress + 1) + "");
            SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_mark_point_change_speed", Integer.valueOf(progress));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$5 */
    class C06985 implements SeekBar.OnSeekBarChangeListener {
        C06985() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        @SuppressLint({"LongLogTag"})
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            Log.e("FVAdvancedSetCameraFragment", "onProgressChange: change_speed" + i);
            int progress = seekBar.getProgress();
            FVAdvancedSetCameraFragment.this.tv_mark_point_change_smooth_set.setText((progress + 1) + "");
            SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_mark_point_change_smooth", Integer.valueOf(progress));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            FVAdvancedSetCameraFragment.this.tv_mark_point_change_smooth_set.setText((progress + 1) + "");
            SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_mark_point_change_smooth", Integer.valueOf(progress));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107706:
                if (CameraUtils.getFrameLayerNumber() == 21) {
                    String value2 = (String) fvModeSelectEvent.getMessage();
                    Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向下   波轮拨动向下   波轮拨动向下" + this.stirPosition);
                    controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString());
                    Boolean isSwitchButton = Boolean.valueOf(setControlOnClickIsSwitchButton(controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString())));
                    if (this.itemIsSeekBar) {
                        String str = this.itemVisibleSort.get(this.stirPosition).toString();
                        if (str.equals("rl_mark_point_change_speed")) {
                            setControlSeekBarValue(0, true, Integer.valueOf(value2).intValue());
                        } else if (str.equals("rl_mark_point_change_smooth")) {
                            setControlSeekBarValue(1, true, Integer.valueOf(value2).intValue());
                        }
                        setControlSeekBarColorGrayToYellow(controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()));
                    } else if (isSwitchButton.booleanValue()) {
                        if (controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()) == this.panama_save_setting) {
                            if (this.switchButtonPanama.isChecked()) {
                                this.switchButtonPanama.setChecked(false);
                            } else {
                                this.switchButtonPanama.setChecked(true);
                            }
                        } else if (controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()) == this.camera_prevent_jitter_setting) {
                            if (this.camera_prevent_jitter_switch_button.isChecked()) {
                                this.camera_prevent_jitter_switch_button.setChecked(false);
                            } else {
                                this.camera_prevent_jitter_switch_button.setChecked(true);
                            }
                        }
                    }
                }
                break;
            case 107707:
                if (CameraUtils.getFrameLayerNumber() == 21) {
                    String value3 = (String) fvModeSelectEvent.getMessage();
                    Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向上   波轮拨动向上   波轮拨动向上" + this.stirPosition);
                    controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString());
                    Boolean isSwitchButton2 = Boolean.valueOf(setControlOnClickIsSwitchButton(controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString())));
                    if (this.itemIsSeekBar) {
                        String str2 = this.itemVisibleSort.get(this.stirPosition).toString();
                        if (str2.equals("rl_mark_point_change_speed")) {
                            setControlSeekBarValue(0, false, Integer.valueOf(value3).intValue());
                        } else if (str2.equals("rl_mark_point_change_smooth")) {
                            setControlSeekBarValue(1, false, Integer.valueOf(value3).intValue());
                        }
                        setControlSeekBarColorGrayToYellow(controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()));
                    } else if (isSwitchButton2.booleanValue()) {
                        if (controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()) == this.panama_save_setting) {
                            if (this.switchButtonPanama.isChecked()) {
                                this.switchButtonPanama.setChecked(false);
                            } else {
                                this.switchButtonPanama.setChecked(true);
                            }
                        } else if (controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()) == this.camera_prevent_jitter_setting) {
                            if (this.camera_prevent_jitter_switch_button.isChecked()) {
                                this.camera_prevent_jitter_switch_button.setChecked(false);
                            } else {
                                this.camera_prevent_jitter_switch_button.setChecked(true);
                            }
                        }
                    }
                }
                break;
            case 107708:
                if (CameraUtils.getFrameLayerNumber() == 21) {
                    controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString());
                    if (!this.itemIsSeekBar) {
                        Log.e("-----------------", "----------  7777  8888  9999   -------  OK键  OK键  OK键  OK键" + this.itemVisibleSort.get(this.stirPosition).toString());
                        setControlOnClickItemDown(controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()));
                    }
                }
                break;
            case 107709:
                if (CameraUtils.getFrameLayerNumber() == 21) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  云台操作返回键 ");
                }
                break;
            case 107710:
                if (CameraUtils.getFrameLayerNumber() == 21) {
                    this.stirPosition--;
                    if (this.stirPosition < 0) {
                        this.stirPosition = 0;
                    }
                    Log.e("-----------------", "----------  7777  8888  9999   -------  210 摇杆拨动向上   向上   向上 " + this.stirPosition);
                    setControlOnClickItemBlackgroundColor(controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()));
                    setControlSeekBarColorToGray();
                }
                break;
            case 107711:
                if (CameraUtils.getFrameLayerNumber() == 21) {
                    this.stirPosition++;
                    if (this.stirPosition > this.itemVisibleSort.size() - 1) {
                        this.stirPosition = this.itemVisibleSort.size() - 1;
                    }
                    Log.e("-----------------", "----------  7777  8888  9999   -------  摇杆拨动向下   向下   向下" + this.stirPosition);
                    setControlOnClickItemBlackgroundColor(controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()));
                    setControlSeekBarColorToGray();
                }
                break;
        }
    }

    private void setControlSeekBarColorToGray() {
        this.seekbar_mark_point_change_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
        this.seekbar_mark_point_change_speed.setThumb(this.mContext.getResources().getDrawable(2130903313));
        this.seekbar_mark_point_change_smooth.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
        this.seekbar_mark_point_change_smooth.setThumb(this.mContext.getResources().getDrawable(2130903313));
    }

    private void setControlSeekBarValue(int num, boolean boo, int vaValue) {
        int progress;
        int progress2;
        this.variValue = vaValue;
        switch (num) {
            case 0:
                int progress3 = this.seekbar_mark_point_change_speed.getProgress();
                if (!boo) {
                    progress2 = progress3 - this.variValue;
                    if (progress2 < 0) {
                        progress2 = 0;
                    }
                } else {
                    progress2 = progress3 + this.variValue;
                    if (progress2 > 6) {
                        progress2 = 6;
                    }
                }
                this.tv_mark_point_change_speed_set.setText((progress2 + 1) + "");
                this.seekbar_mark_point_change_speed.setProgress(progress2);
                break;
            case 1:
                int progress4 = this.seekbar_mark_point_change_smooth.getProgress();
                if (!boo) {
                    progress = progress4 - this.variValue;
                    if (progress < 0) {
                        progress = 0;
                    }
                } else {
                    progress = progress4 + this.variValue;
                    if (progress > 4) {
                        progress = 4;
                    }
                }
                this.tv_mark_point_change_smooth_set.setText((progress + 1) + "");
                this.seekbar_mark_point_change_smooth.setProgress(progress);
                break;
        }
    }

    public void setControlSeekBarColorGrayToYellow(View view) {
        switch (view.getId()) {
            case 2131755932:
                this.seekbar_mark_point_change_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
                this.seekbar_mark_point_change_speed.setThumb(this.mContext.getResources().getDrawable(2130903312));
                this.seekbar_mark_point_change_smooth.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
                this.seekbar_mark_point_change_smooth.setThumb(this.mContext.getResources().getDrawable(2130903313));
                break;
            case 2131755936:
                this.seekbar_mark_point_change_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
                this.seekbar_mark_point_change_speed.setThumb(this.mContext.getResources().getDrawable(2130903313));
                this.seekbar_mark_point_change_smooth.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
                this.seekbar_mark_point_change_smooth.setThumb(this.mContext.getResources().getDrawable(2130903312));
                break;
        }
    }

    public void setControlOnClickItemDown(View view) {
        switch (view.getId()) {
            case 2131755859:
                this.rb_photo_ratio2560.setEnabled(false);
                this.rb_photo_ratio1920.setEnabled(true);
                int lensModePhotoMax = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (lensModePhotoMax == 10101) {
                    SPUtils.put(getActivity(), "front_photo_resolution", Integer.valueOf(CameraUtils.MAX_LEVEL));
                    CameraUtils.setMaxSupOrReComPictureFrontSize(CameraUtils.MAX_LEVEL);
                } else {
                    SPUtils.put(getActivity(), "photo_resolution", Integer.valueOf(CameraUtils.MAX_LEVEL));
                    CameraUtils.setMaxSupOrReComPictureSize(CameraUtils.MAX_LEVEL);
                }
                break;
            case 2131755861:
                this.rb_photo_ratio2560.setEnabled(true);
                this.rb_photo_ratio1920.setEnabled(false);
                int lensModePhotoRecommend = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (lensModePhotoRecommend == 10101) {
                    SPUtils.put(getActivity(), "front_photo_resolution", Integer.valueOf(CameraUtils.RECOMMEND_LEVEL));
                    CameraUtils.setMaxSupOrReComPictureFrontSize(CameraUtils.RECOMMEND_LEVEL);
                } else {
                    SPUtils.put(getActivity(), "photo_resolution", Integer.valueOf(CameraUtils.RECOMMEND_LEVEL));
                    CameraUtils.setMaxSupOrReComPictureSize(CameraUtils.RECOMMEND_LEVEL);
                }
                break;
            case 2131755865:
                this.rb_ratio1080.setEnabled(false);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(true);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    int num1080 = CameraUtils.getRecordSizeLevel(Integer.valueOf(this.rb_ratio1080.getText().toString().replace("P", "")).intValue());
                    int lensMode1080 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode1080 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSize(num1080);
                        SPUtils.put(getActivity(), "front_video_resolution", Integer.valueOf(num1080));
                    } else {
                        CameraUtils.setCheckMediaRecordSize(num1080);
                        SPUtils.put(getActivity(), "video_resolution", Integer.valueOf(num1080));
                    }
                } else {
                    Size num1081 = CameraUtils.getRecordStringToSize(this.rb_ratio1080.getText().toString());
                    int lensMode1081 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode1081 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSizeTwo(num1081);
                        SPUtils.put(getActivity(), "front_video_resolution_two", num1081.toString());
                    } else {
                        CameraUtils.setCheckMediaRecordSizeTwo(num1081);
                        SPUtils.put(getActivity(), "video_resolution_two", num1081.toString());
                    }
                }
                setHighSpeedRestart();
                break;
            case 2131755866:
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(false);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(true);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    int num720 = CameraUtils.getRecordSizeLevel(Integer.valueOf(this.rb_ratio720.getText().toString().replace("P", "")).intValue());
                    int lensMode720 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode720 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSize(num720);
                        SPUtils.put(getActivity(), "front_video_resolution", Integer.valueOf(num720));
                    } else {
                        CameraUtils.setCheckMediaRecordSize(num720);
                        SPUtils.put(getActivity(), "video_resolution", Integer.valueOf(num720));
                    }
                } else {
                    int lensMode721 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    Size num721 = CameraUtils.getRecordStringToSize(this.rb_ratio720.getText().toString());
                    if (lensMode721 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSizeTwo(num721);
                        SPUtils.put(getActivity(), "front_video_resolution_two", num721.toString());
                    } else {
                        CameraUtils.setCheckMediaRecordSizeTwo(num721);
                        SPUtils.put(getActivity(), "video_resolution_two", num721.toString());
                    }
                }
                setHighSpeedRestart();
                break;
            case 2131755868:
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(false);
                this.rb_ratio2160.setEnabled(true);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    int num480 = CameraUtils.getRecordSizeLevel(Integer.valueOf(this.rb_ratio480.getText().toString().replace("P", "")).intValue());
                    int lensMode480 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode480 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSize(num480);
                        SPUtils.put(getActivity(), "front_video_resolution", Integer.valueOf(num480));
                    } else {
                        CameraUtils.setCheckMediaRecordSize(num480);
                        SPUtils.put(getActivity(), "video_resolution", Integer.valueOf(num480));
                    }
                } else {
                    int lensMode481 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    Size num481 = CameraUtils.getRecordStringToSize(this.rb_ratio480.getText().toString());
                    if (lensMode481 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSizeTwo(num481);
                        SPUtils.put(getActivity(), "front_video_resolution_two", num481.toString());
                    } else {
                        CameraUtils.setCheckMediaRecordSizeTwo(num481);
                        SPUtils.put(getActivity(), "video_resolution_two", num481.toString());
                    }
                }
                setHighSpeedRestart();
                break;
            case 2131755870:
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(false);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    int num2160 = CameraUtils.getRecordSizeLevel(Integer.valueOf(this.rb_ratio2160.getText().toString().replace("P", "")).intValue());
                    int lensMode2160 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode2160 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSize(num2160);
                        SPUtils.put(getActivity(), "front_video_resolution", Integer.valueOf(num2160));
                    } else {
                        CameraUtils.setCheckMediaRecordSize(num2160);
                        SPUtils.put(getActivity(), "video_resolution", Integer.valueOf(num2160));
                    }
                } else {
                    int lensMode2161 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    Size num2161 = CameraUtils.getRecordStringToSize(this.rb_ratio2160.getText().toString());
                    if (lensMode2161 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSizeTwo(num2161);
                        SPUtils.put(getActivity(), "front_video_resolution_two", num2161.toString());
                    } else {
                        CameraUtils.setCheckMediaRecordSizeTwo(num2161);
                        SPUtils.put(getActivity(), "video_resolution_two", num2161.toString());
                    }
                }
                setHighSpeedRestart();
                break;
            case 2131755873:
                this.checkHighSpeedPosition = this.stirPosition - this.photoVideoItemVisibilityNums;
                int highMode = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (highMode == 10101) {
                    SPUtils.put(getActivity(), "front_high_speed_video_resolution", this.list.get(this.checkHighSpeedPosition).toString());
                } else {
                    SPUtils.put(getActivity(), "high_speed_video_resolution", this.list.get(this.checkHighSpeedPosition).toString());
                }
                this.adapterHighSpeed.notifyDataSetChanged();
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(true);
                break;
            case 2131755882:
                this.iv_set_camera_move_lapse_high_select.setVisibility(0);
                this.iv_set_camera_move_lapse_low_select.setVisibility(8);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    SPUtils.put(getActivity(), "set_camera_move_lapse_high_or_low", 107050);
                } else {
                    SPUtils.put(getActivity(), "set_camera_move_lapse_high_or_low_camera2", 107050);
                }
                break;
            case 2131755884:
                this.iv_set_camera_move_lapse_high_select.setVisibility(8);
                this.iv_set_camera_move_lapse_low_select.setVisibility(0);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    SPUtils.put(getActivity(), "set_camera_move_lapse_high_or_low", 107060);
                } else {
                    SPUtils.put(getActivity(), "set_camera_move_lapse_high_or_low_camera2", 107060);
                }
                break;
            case 2131755888:
                if (this.iv_set_camera_mode_pro_select.getVisibility() == 8) {
                    dialogCameraModeProSelect();
                }
                break;
            case 2131755890:
                if (this.iv_set_camera_mode_trad_select.getVisibility() == 8) {
                    dialogCameraModeTradSelect();
                }
                break;
            case 2131755899:
                this.iv_set_camera_panama_lock_no_select.setVisibility(8);
                this.iv_set_camera_panama_lock_yes_select.setVisibility(0);
                SPUtils.put(getActivity(), "panama_photo_focus_lock_yes_or_no", 107080);
                break;
            case 2131755901:
                this.iv_set_camera_panama_lock_no_select.setVisibility(0);
                this.iv_set_camera_panama_lock_yes_select.setVisibility(8);
                SPUtils.put(getActivity(), "panama_photo_focus_lock_yes_or_no", 107070);
                break;
            case 2131755905:
                this.iv_set_microphone_sound_bouetooth_select.setVisibility(8);
                this.iv_set_microphone_sound_system_select.setVisibility(0);
                SPUtils.put(getActivity(), "microphone_sound_sysytem_or_bouetooth", 107091);
                break;
            case 2131755907:
                if (BluetoothHeadsetUtil.isHeadSetCanUse()) {
                    this.iv_set_microphone_sound_bouetooth_select.setVisibility(0);
                    this.iv_set_microphone_sound_system_select.setVisibility(8);
                    SPUtils.put(getActivity(), "microphone_sound_sysytem_or_bouetooth", 107092);
                } else {
                    toastMicrophoneBluetooth();
                }
                break;
            case 2131755911:
                this.iv_set_zoom_velocity_medium_select.setVisibility(0);
                this.iv_set_zoom_velocity_slow_select.setVisibility(8);
                SPUtils.put(getActivity(), "zoom_velocity_medium_or_slow", 107094);
                break;
            case 2131755913:
                this.iv_set_zoom_velocity_medium_select.setVisibility(8);
                this.iv_set_zoom_velocity_slow_select.setVisibility(0);
                SPUtils.put(getActivity(), "zoom_velocity_medium_or_slow", 107095);
                break;
            case 2131755916:
                if (this.switchButtonPanama.isChecked()) {
                    this.switchButtonPanama.setChecked(false);
                } else {
                    this.switchButtonPanama.setChecked(true);
                }
                break;
            case 2131755920:
                this.iv_storage_path_album.setVisibility(0);
                this.iv_storage_path_sd.setVisibility(8);
                this.storage_sd_card_path.setVisibility(8);
                SPUtils.put(getActivity(), "save_storage_path", 107750);
                SPUtils.put(getActivity(), "save_storage_sd_card_path", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/fvmobile");
                this.storage_sd_card_path.setText("");
                break;
            case 2131755922:
                if (Util.getSDCardPath() == null) {
                    this.storageChangeDialog.show();
                    this.storageChangeDialog.setMessage(getString(2131296749));
                    this.storage_sd_card_path.setText("");
                } else {
                    this.iv_storage_path_album.setVisibility(8);
                    this.iv_storage_path_sd.setVisibility(0);
                    this.storage_sd_card_path.setVisibility(0);
                    this.storageChangeDialog.show();
                    this.storageChangeDialog.setMessage(getString(2131296748));
                    SPUtils.put(getActivity(), "save_storage_path", 107751);
                    saveToSdCard();
                }
                break;
            case 2131755926:
                if (this.camera_prevent_jitter_switch_button.isChecked()) {
                    this.camera_prevent_jitter_switch_button.setChecked(false);
                } else {
                    this.camera_prevent_jitter_switch_button.setChecked(true);
                }
                break;
            case 2131755932:
                this.seekbar_mark_point_change_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
                this.seekbar_mark_point_change_speed.setThumb(this.mContext.getResources().getDrawable(2130903312));
                this.seekbar_mark_point_change_smooth.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
                this.seekbar_mark_point_change_smooth.setThumb(this.mContext.getResources().getDrawable(2130903313));
                break;
            case 2131755936:
                this.seekbar_mark_point_change_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
                this.seekbar_mark_point_change_speed.setThumb(this.mContext.getResources().getDrawable(2130903313));
                this.seekbar_mark_point_change_smooth.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
                this.seekbar_mark_point_change_smooth.setThumb(this.mContext.getResources().getDrawable(2130903312));
                break;
            case 2131755942:
                this.iv_mark_model_setting_auto.setVisibility(0);
                this.iv_mark_model_setting_hand.setVisibility(8);
                SPUtils.put(getActivity(), "mark_point_spacing_yes_no", 107022);
                break;
            case 2131755944:
                this.iv_mark_model_setting_auto.setVisibility(8);
                this.iv_mark_model_setting_hand.setVisibility(0);
                SPUtils.put(getActivity(), "mark_point_spacing_yes_no", 107021);
                break;
            case 2131755947:
                this.iv_set_mark_velocity_high_select.setVisibility(0);
                this.iv_set_mark_velocity_medium_select.setVisibility(8);
                this.iv_set_mark_velocity_slow_select.setVisibility(8);
                SPUtils.put(getActivity(), "camera_vilta_x_mark_velocity", 107730);
                break;
            case 2131755949:
                this.iv_set_mark_velocity_high_select.setVisibility(8);
                this.iv_set_mark_velocity_medium_select.setVisibility(0);
                this.iv_set_mark_velocity_slow_select.setVisibility(8);
                SPUtils.put(getActivity(), "camera_vilta_x_mark_velocity", 107731);
                break;
            case 2131755951:
                this.iv_set_mark_velocity_high_select.setVisibility(8);
                this.iv_set_mark_velocity_medium_select.setVisibility(8);
                this.iv_set_mark_velocity_slow_select.setVisibility(0);
                SPUtils.put(getActivity(), "camera_vilta_x_mark_velocity", 107732);
                break;
        }
    }

    public boolean setControlOnClickIsSwitchButton(View view) {
        this.switchButtonItemValue = false;
        if (view == this.panama_save_setting || view == this.camera_prevent_jitter_setting) {
            this.switchButtonItemValue = true;
        }
        return this.switchButtonItemValue;
    }

    public View controlItemStringToView(String str) {
        if (str.equals("rb_photo_ratio2560")) {
            this.linearDistanceTop = this.ll_photo_resolution.getTop();
            this.itemIsSeekBar = false;
            return this.rb_photo_ratio2560;
        }
        if (str.equals("rb_photo_ratio1920")) {
            this.linearDistanceTop = this.ll_photo_resolution.getTop();
            this.itemIsSeekBar = false;
            return this.rb_photo_ratio1920;
        }
        if (str.equals("rb_ratio1080")) {
            this.linearDistanceTop = this.ll_video_resolution.getTop();
            this.itemIsSeekBar = false;
            return this.rb_ratio1080;
        }
        if (str.equals("rb_ratio720")) {
            this.linearDistanceTop = this.ll_video_resolution.getTop();
            this.itemIsSeekBar = false;
            return this.rb_ratio720;
        }
        if (str.equals("rb_ratio480")) {
            this.linearDistanceTop = this.ll_video_resolution.getTop();
            this.itemIsSeekBar = false;
            return this.rb_ratio480;
        }
        if (str.equals("rb_ratio2160")) {
            this.linearDistanceTop = this.ll_video_resolution.getTop();
            this.itemIsSeekBar = false;
            return this.rb_ratio2160;
        }
        if (str.equals("rl_set_camera_move_lapse_high")) {
            this.linearDistanceTop = this.ll_move_lapse_high_or_low.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_camera_move_lapse_high;
        }
        if (str.equals("rl_set_camera_move_lapse_low")) {
            this.linearDistanceTop = this.ll_move_lapse_high_or_low.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_camera_move_lapse_low;
        }
        if (str.equals("rl_set_camera_mode_pro")) {
            this.linearDistanceTop = this.rl_set_camera_mode_pro_linear.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_camera_mode_pro;
        }
        if (str.equals("rl_set_camera_mode_trad")) {
            this.linearDistanceTop = this.rl_set_camera_mode_pro_linear.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_camera_mode_trad;
        }
        if (str.equals("rl_set_camera_panama_lock_yes")) {
            this.linearDistanceTop = this.ll_panama_lock_yes_or_no.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_camera_panama_lock_yes;
        }
        if (str.equals("rl_set_camera_panama_lock_no")) {
            this.linearDistanceTop = this.ll_panama_lock_yes_or_no.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_camera_panama_lock_no;
        }
        if (str.equals("rl_set_microphone_sound_system")) {
            this.linearDistanceTop = this.ll_microphone_sound.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_microphone_sound_system;
        }
        if (str.equals("rl_set_microphone_sound_bouetooth")) {
            this.linearDistanceTop = this.ll_microphone_sound.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_microphone_sound_bouetooth;
        }
        if (str.equals("rl_set_zoom_velocity_medium")) {
            this.linearDistanceTop = this.ll_zoom_velocity_speed.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_zoom_velocity_medium;
        }
        if (str.equals("rl_set_zoom_velocity_slow")) {
            this.linearDistanceTop = this.ll_zoom_velocity_speed.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_zoom_velocity_slow;
        }
        if (str.equals("panama_save_setting")) {
            this.linearDistanceTop = this.ll_camera_panama_save.getTop();
            this.itemIsSeekBar = false;
            return this.panama_save_setting;
        }
        if (str.equals("rl_storage_path_album")) {
            this.linearDistanceTop = this.ll_storage_path.getTop();
            this.itemIsSeekBar = false;
            return this.rl_storage_path_album;
        }
        if (str.equals("rl_storage_path_sd")) {
            this.linearDistanceTop = this.ll_storage_path.getTop();
            this.itemIsSeekBar = false;
            return this.rl_storage_path_sd;
        }
        if (str.equals("rl_mark_model_setting_auto")) {
            this.linearDistanceTop = this.ll_mark_model_setting.getTop();
            this.itemIsSeekBar = false;
            return this.rl_mark_model_setting_auto;
        }
        if (str.equals("rl_mark_model_setting_hand")) {
            this.linearDistanceTop = this.ll_mark_model_setting.getTop();
            this.itemIsSeekBar = false;
            return this.rl_mark_model_setting_hand;
        }
        if (str.equals("camera_prevent_jitter_setting")) {
            this.linearDistanceTop = this.camera_prevent_jitter_setting_linear.getTop();
            this.itemIsSeekBar = false;
            return this.camera_prevent_jitter_setting;
        }
        if (str.equals("rl_set_mark_velocity_high")) {
            this.linearDistanceTop = this.ll_set_mark_velocity.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_mark_velocity_high;
        }
        if (str.equals("rl_set_mark_velocity_medium")) {
            this.linearDistanceTop = this.ll_set_mark_velocity.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_mark_velocity_medium;
        }
        if (str.equals("rl_set_mark_velocity_slow")) {
            this.linearDistanceTop = this.ll_set_mark_velocity.getTop();
            this.itemIsSeekBar = false;
            return this.rl_set_mark_velocity_slow;
        }
        if (str.equals("rl_mark_point_change_speed")) {
            this.linearDistanceTop = this.rl_mark_point_change_speed.getTop();
            this.itemIsSeekBar = true;
            return this.rl_mark_point_change_speed;
        }
        if (str.equals("rl_mark_point_change_smooth")) {
            this.linearDistanceTop = this.rl_mark_point_change_smooth.getTop();
            this.itemIsSeekBar = true;
            return this.rl_mark_point_change_smooth;
        }
        this.linearDistanceTop = this.high_speed_record_recycler_linear.getTop();
        this.itemIsSeekBar = false;
        return this.high_speed_record_recycler;
    }

    public void setControlOnClickItemBlackgroundColor(View view) {
        this.rb_photo_ratio2560.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rb_photo_ratio1920.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rb_ratio1080.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rb_ratio720.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rb_ratio480.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rb_ratio2160.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_camera_move_lapse_high.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_camera_move_lapse_low.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_camera_mode_pro.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_camera_mode_trad.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_camera_panama_lock_yes.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_camera_panama_lock_no.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_microphone_sound_system.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_microphone_sound_bouetooth.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_zoom_velocity_medium.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_zoom_velocity_slow.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.panama_save_setting.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_storage_path_album.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_storage_path_sd.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_mark_model_setting_auto.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_mark_model_setting_hand.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.camera_prevent_jitter_setting.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_mark_velocity_high.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_mark_velocity_medium.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_set_mark_velocity_slow.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_mark_point_change_speed.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_mark_point_change_smooth.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        new ArrayList(Arrays.asList("high_speed_record_recycler_0", "high_speed_record_recycler_1", "high_speed_record_recycler_2", "high_speed_record_recycler_3", "high_speed_record_recycler_4"));
        if (view == this.high_speed_record_recycler) {
            Log.e("----------------", "---------  5555  8888  6666  recycler --------");
            if (this.adapterHighSpeed != null) {
                this.adapterHighSpeed.notifyDataSetChanged();
            }
            Handler handler = new Handler();
            handler.postDelayed(this.runnable, 200L);
            return;
        }
        view.setBackgroundColor(this.mContext.getResources().getColor(2131623962));
        Log.e("----------------", "---------  5555  8888  6666  item --------");
        Handler handler2 = new Handler();
        handler2.postDelayed(this.runnable, 200L);
        if (this.adapterHighSpeed != null) {
            this.adapterHighSpeed.notifyDataSetChanged();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$6 */
    class RunnableC06996 implements Runnable {
        RunnableC06996() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int stP = FVAdvancedSetCameraFragment.this.linearDistanceTop;
            if (FVAdvancedSetCameraFragment.this.scrollview != null) {
                FVAdvancedSetCameraFragment.this.scrollview.scrollTo(0, stP);
            }
        }
    }

    private void setCameraMoveLapseHighOrLowUI(int select) {
        TextView rl_set_camera_move_lapse_high_body_text = (TextView) this.view.findViewById(2131755886);
        if (select == 1) {
            rl_set_camera_move_lapse_high_body_text.setVisibility(8);
            int move_lapse_high_or_low = ((Integer) SPUtils.get(getActivity(), "set_camera_move_lapse_high_or_low", 107050)).intValue();
            if (move_lapse_high_or_low == 107050) {
                this.iv_set_camera_move_lapse_high_select.setVisibility(0);
                this.iv_set_camera_move_lapse_low_select.setVisibility(8);
                return;
            } else {
                this.iv_set_camera_move_lapse_high_select.setVisibility(8);
                this.iv_set_camera_move_lapse_low_select.setVisibility(0);
                return;
            }
        }
        rl_set_camera_move_lapse_high_body_text.setVisibility(0);
        int move_lapse_high_or_low2 = ((Integer) SPUtils.get(getActivity(), "set_camera_move_lapse_high_or_low_camera2", 107050)).intValue();
        if (move_lapse_high_or_low2 == 107050) {
            this.iv_set_camera_move_lapse_high_select.setVisibility(0);
            this.iv_set_camera_move_lapse_low_select.setVisibility(8);
        } else {
            this.iv_set_camera_move_lapse_high_select.setVisibility(8);
            this.iv_set_camera_move_lapse_low_select.setVisibility(0);
        }
    }

    private void setCameraCheckEnableUI() {
        int cameraLevel = FVCameraManager.GetCameraLevel(getActivity());
        if (MoveTimelapseUtil.getCameraSelectOneOrTwo() != 0) {
            if (MoveTimelapseUtil.getCameraSelectOneOrTwo() == 1) {
                CameraUtils.setUserCameraOneOrTwo(1);
                return;
            } else {
                CameraUtils.setUserCameraOneOrTwo(2);
                return;
            }
        }
        if (cameraLevel == 2) {
            CameraUtils.setUserCameraOneOrTwo(1);
            return;
        }
        if (Util.versionRelease()) {
            CameraUtils.setUserCameraOneOrTwo(2);
        } else if (cameraLevel == -1) {
            CameraUtils.setUserCameraOneOrTwo(1);
        } else {
            CameraUtils.setUserCameraOneOrTwo(2);
        }
    }

    private void setCameraHighSpeedRecord() {
        this.high_speed_record_recycler_linear.setVisibility(0);
        this.high_speed_record_recycler = (RecyclerView) this.view.findViewById(2131755873);
        LinearLayout high_speed_record_recycler_linear = (LinearLayout) this.view.findViewById(2131755872);
        Map<Range<Integer>, Size[]> map1 = CameraUtils.getCheckMediaHighSpeedRecordMapSize();
        int a = 0;
        this.list.clear();
        for (Object obj : map1.keySet()) {
            Object value = map1.get(obj);
            Size[] size = (Size[]) value;
            for (Size size1 : size) {
                a++;
                this.list.add(size1.toString() + obj.toString());
            }
        }
        int size2 = this.list.size();
        for (int i = 0; i < size2 - 1; i++) {
            for (int j = 0; j < (size2 - 1) - i; j++) {
                String posStrJ = this.list.get(j).toString();
                int posIntJ = Integer.valueOf(posStrJ.substring(0, posStrJ.indexOf("x"))).intValue();
                String posStrJ1 = this.list.get(j + 1).toString();
                int posIntJ1 = Integer.valueOf(posStrJ1.substring(0, posStrJ1.indexOf("x"))).intValue();
                if (posIntJ <= posIntJ1) {
                    if (posIntJ < posIntJ1) {
                        this.list.set(j, posStrJ1);
                        this.list.set(j + 1, posStrJ);
                    } else {
                        int fpsIntJ = Integer.valueOf(posStrJ.substring(posStrJ.indexOf("[") + 1, posStrJ.indexOf(","))).intValue();
                        int fpsIntJ1 = Integer.valueOf(posStrJ1.substring(posStrJ1.indexOf("[") + 1, posStrJ1.indexOf(","))).intValue();
                        if (fpsIntJ < fpsIntJ1) {
                            this.list.set(j, posStrJ1);
                            this.list.set(j + 1, posStrJ);
                        }
                    }
                }
            }
        }
        if (this.list.size() > 5) {
            this.list = this.list.subList(0, 5);
        }
        if (this.list.size() != 0) {
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) this.high_speed_record_recycler.getLayoutParams();
            lps.height = this.list.size() * Util.dip2px(this.mContext, 51.0f);
            this.high_speed_record_recycler.setLayoutParams(lps);
        }
        this.high_speed_record_recycler.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        this.adapterHighSpeed = new C07007(getActivity(), this.list);
        this.high_speed_record_recycler.setAdapter(this.adapterHighSpeed);
        this.high_speed_record_rg_ratio.clearCheck();
        if (this.adapterHighSpeed != null) {
            this.adapterHighSpeed.notifyDataSetChanged();
        }
        if (this.list.size() == 0) {
            high_speed_record_recycler_linear.setVisibility(8);
        }
        if (this.list.size() != 0 && CameraUtils.getFvAdvancedSettingActivityIsShow()) {
            Handler handler = new Handler();
            handler.postDelayed(this.runnableHighSpeed, 50L);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$7 */
    class C07007 extends BaseRVAdapter {
        C07007(Context context, List list) {
            super(context, list);
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968814;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            View high_speed_record_recycler_view = holder.getView(2131756273);
            RadioButton high_speed_record_recycler_ratio = (RadioButton) holder.getView(2131756272);
            if (position == FVAdvancedSetCameraFragment.this.stirPosition - FVAdvancedSetCameraFragment.this.photoVideoItemVisibilityNums) {
                high_speed_record_recycler_ratio.setBackgroundColor(this.mContext.getResources().getColor(2131623962));
            } else {
                high_speed_record_recycler_ratio.setBackgroundColor(this.mContext.getResources().getColor(2131624115));
            }
            String highSpeedPos = FVAdvancedSetCameraFragment.this.list.get(position).toString();
            String siz = highSpeedPos.substring(0, highSpeedPos.indexOf("["));
            String fps = highSpeedPos.substring(highSpeedPos.indexOf("[") + 1, highSpeedPos.indexOf(","));
            high_speed_record_recycler_ratio.setText(siz + "  " + fps + "fps");
            high_speed_record_recycler_view.setVisibility(0);
            int highMode = ((Integer) SPUtils.get(FVAdvancedSetCameraFragment.this.getActivity(), "camera_lens_mode", 10102)).intValue();
            if (highMode == 10101) {
                FVAdvancedSetCameraFragment.this.highSpeed = SPUtils.get(FVAdvancedSetCameraFragment.this.getActivity(), "front_high_speed_video_resolution", "").toString();
            } else {
                FVAdvancedSetCameraFragment.this.highSpeed = SPUtils.get(FVAdvancedSetCameraFragment.this.getActivity(), "high_speed_video_resolution", "").toString();
            }
            high_speed_record_recycler_ratio.setEnabled(true);
            if ("".equals(FVAdvancedSetCameraFragment.this.highSpeed)) {
                high_speed_record_recycler_ratio.setEnabled(true);
            } else {
                for (int i = 0; i < FVAdvancedSetCameraFragment.this.list.size(); i++) {
                    if (FVAdvancedSetCameraFragment.this.list.get(position).toString().equals(FVAdvancedSetCameraFragment.this.highSpeed)) {
                        FVAdvancedSetCameraFragment.this.checkHighSpeedPosition = position;
                        if (position == FVAdvancedSetCameraFragment.this.checkHighSpeedPosition) {
                            Log.e("---------------", "----------  66666  77777  88888  99999  position  position -------" + position);
                            high_speed_record_recycler_ratio.setEnabled(false);
                        } else {
                            high_speed_record_recycler_ratio.setEnabled(true);
                        }
                    }
                }
                Log.e("---------------", "----------  66666  77777  88888  99999  checkHighSpeedPosition  checkHighSpeedPosition -------" + FVAdvancedSetCameraFragment.this.checkHighSpeedPosition);
            }
            high_speed_record_recycler_ratio.setOnClickListener(new AnonymousClass1(position));
            if (!FVAdvancedSetCameraFragment.this.itemVisible.contains("high_speed_record_recycler_" + position)) {
                FVAdvancedSetCameraFragment.this.itemVisible.add("high_speed_record_recycler_" + position);
                Log.e("-----------------", "----------  6666  7777  8888  9999   ---------high_speed_record_recycler_" + position);
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$7$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ int val$position;

            AnonymousClass1(int i) {
                this.val$position = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                FVAdvancedSetCameraFragment.this.checkHighSpeedPosition = this.val$position;
                Log.e("----------------", "-------  size1   size1   size1  size1   --------   66666666  " + FVAdvancedSetCameraFragment.this.list.get(this.val$position).toString());
                int highMode = ((Integer) SPUtils.get(FVAdvancedSetCameraFragment.this.getActivity(), "camera_lens_mode", 10102)).intValue();
                if (highMode == 10101) {
                    SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "front_high_speed_video_resolution", FVAdvancedSetCameraFragment.this.list.get(this.val$position).toString());
                } else {
                    SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "high_speed_video_resolution", FVAdvancedSetCameraFragment.this.list.get(this.val$position).toString());
                }
                FVAdvancedSetCameraFragment.this.adapterHighSpeed.notifyDataSetChanged();
                FVAdvancedSetCameraFragment.this.rb_ratio1080.setEnabled(true);
                FVAdvancedSetCameraFragment.this.rb_ratio720.setEnabled(true);
                FVAdvancedSetCameraFragment.this.rb_ratio480.setEnabled(true);
                FVAdvancedSetCameraFragment.this.rb_ratio2160.setEnabled(true);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$8 */
    class RunnableC07018 implements Runnable {
        RunnableC07018() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVAdvancedSetCameraFragment.this.scrollview.scrollTo(0, 0);
        }
    }

    private void setCameraVideoOne() {
        int checkMediaSize;
        this.rgRatio.clearCheck();
        int[] recordSize = CameraUtils.getMediaRecordSize();
        int lensMode2 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (lensMode2 == 10101) {
            checkMediaSize = CameraUtils.getCheckMediaRecordFrontSize();
            if (recordSize.length > 0 && recordSize[0] < checkMediaSize) {
                checkMediaSize = recordSize[0];
                CameraUtils.setCheckMediaRecordFrontSize(checkMediaSize);
            }
        } else {
            checkMediaSize = CameraUtils.getCheckMediaRecordSize();
            if (recordSize.length > 0 && recordSize[0] < checkMediaSize) {
                checkMediaSize = recordSize[0];
                CameraUtils.setCheckMediaRecordSize(checkMediaSize);
            }
        }
        if (recordSize.length == 3) {
            this.rb_ratio1080.setText(CameraUtils.getRecordSizeText(recordSize[0]));
            this.rb_ratio720.setText(CameraUtils.getRecordSizeText(recordSize[1]));
            this.rb_ratio480.setText(CameraUtils.getRecordSizeText(recordSize[2]));
            this.rb_ratio480_linear.setVisibility(0);
            this.rb_ratio480.setVisibility(0);
            int checkNum = 0;
            for (int i = 0; i < recordSize.length; i++) {
                if (recordSize[i] == checkMediaSize) {
                    checkNum = i;
                }
            }
            setCheckEnableUI(checkNum);
            this.itemVisible.add("rb_ratio1080");
            this.itemVisible.add("rb_ratio720");
            this.itemVisible.add("rb_ratio480");
            this.photoVideoItemVisibilityNums += 3;
            return;
        }
        if (recordSize.length == 2) {
            this.rb_ratio1080.setText(CameraUtils.getRecordSizeText(recordSize[0]));
            this.rb_ratio720.setText(CameraUtils.getRecordSizeText(recordSize[1]));
            int checkNum2 = 0;
            for (int i2 = 0; i2 < recordSize.length; i2++) {
                if (recordSize[i2] == checkMediaSize) {
                    checkNum2 = i2;
                }
            }
            setCheckEnableUI(checkNum2);
            this.itemVisible.add("rb_ratio1080");
            this.itemVisible.add("rb_ratio720");
            this.photoVideoItemVisibilityNums += 2;
            return;
        }
        if (recordSize.length == 4) {
            this.rb_ratio1080.setText(CameraUtils.getRecordSizeText(recordSize[0]));
            this.rb_ratio720.setText(CameraUtils.getRecordSizeText(recordSize[1]));
            this.rb_ratio480.setText(CameraUtils.getRecordSizeText(recordSize[2]));
            this.rb_ratio2160.setText(CameraUtils.getRecordSizeText(recordSize[3]));
            this.rb_ratio480_linear.setVisibility(0);
            this.rb_ratio480.setVisibility(0);
            this.rb_ratio2160_linear.setVisibility(0);
            this.rb_ratio2160.setVisibility(0);
            int checkNum3 = 0;
            for (int i3 = 0; i3 < recordSize.length; i3++) {
                if (recordSize[i3] == checkMediaSize) {
                    checkNum3 = i3;
                }
            }
            setCheckEnableUI(checkNum3);
            this.itemVisible.add("rb_ratio1080");
            this.itemVisible.add("rb_ratio720");
            this.itemVisible.add("rb_ratio480");
            this.itemVisible.add("rb_ratio2160");
            this.photoVideoItemVisibilityNums += 4;
        }
    }

    private void setCameraVideoTwo() {
        Size checkMediaSize;
        this.rgRatio.clearCheck();
        Size[] recordSize = CameraUtils.getMediaRecordSizeTwo();
        int lensMode2 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (lensMode2 == 10101) {
            checkMediaSize = CameraUtils.getCheckMediaRecordFrontSizeTwo();
            String str = (String) SPUtils.get(getActivity(), "front_video_resolution_two", "");
            if (!"".equals(str)) {
                checkMediaSize = CameraUtils.getRecordStringToSize(str);
                CameraUtils.setCheckMediaRecordSizeTwo(checkMediaSize);
            }
        } else {
            checkMediaSize = CameraUtils.getCheckMediaRecordSizeTwo();
            String str2 = (String) SPUtils.get(getActivity(), "video_resolution_two", "");
            if (!"".equals(str2)) {
                checkMediaSize = CameraUtils.getRecordStringToSize(str2);
                CameraUtils.setCheckMediaRecordSizeTwo(checkMediaSize);
            }
        }
        this.rb_ratio1080.setText("3840x2160");
        this.rb_ratio720.setText("1920x1080");
        this.rb_ratio480.setText("1280x720");
        this.rb_ratio2160.setText("720x480");
        if (recordSize.length == 1) {
            this.rb_ratio1080.setText(CameraUtils.getRecordSizeText(recordSize[0]));
            this.rb_ratio720.setVisibility(8);
            int checkNum = 0;
            for (int i = 0; i < recordSize.length; i++) {
                if (recordSize[i].toString().equals(checkMediaSize.toString())) {
                    checkNum = i;
                }
            }
            setCheckEnableUI(checkNum);
            this.itemVisible.add("rb_ratio1080");
            this.photoVideoItemVisibilityNums++;
            return;
        }
        if (recordSize.length == 2) {
            this.rb_ratio1080.setText(CameraUtils.getRecordSizeText(recordSize[0]));
            this.rb_ratio720.setText(CameraUtils.getRecordSizeText(recordSize[1]));
            int checkNum2 = 0;
            for (int i2 = 0; i2 < recordSize.length; i2++) {
                if (recordSize[i2].toString().equals(checkMediaSize.toString())) {
                    checkNum2 = i2;
                }
            }
            setCheckEnableUI(checkNum2);
            this.itemVisible.add("rb_ratio1080");
            this.itemVisible.add("rb_ratio720");
            this.photoVideoItemVisibilityNums += 2;
            return;
        }
        if (recordSize.length == 3) {
            this.rb_ratio1080.setText(CameraUtils.getRecordSizeText(recordSize[0]));
            this.rb_ratio720.setText(CameraUtils.getRecordSizeText(recordSize[1]));
            this.rb_ratio480.setText(CameraUtils.getRecordSizeText(recordSize[2]));
            this.rb_ratio480_linear.setVisibility(0);
            this.rb_ratio480.setVisibility(0);
            int checkNum3 = 0;
            for (int i3 = 0; i3 < recordSize.length; i3++) {
                if (recordSize[i3].toString().equals(checkMediaSize.toString())) {
                    checkNum3 = i3;
                }
            }
            setCheckEnableUI(checkNum3);
            this.itemVisible.add("rb_ratio1080");
            this.itemVisible.add("rb_ratio720");
            this.itemVisible.add("rb_ratio480");
            this.photoVideoItemVisibilityNums += 3;
            return;
        }
        if (recordSize.length == 4) {
            this.rb_ratio1080.setText(CameraUtils.getRecordSizeText(recordSize[0]));
            this.rb_ratio720.setText(CameraUtils.getRecordSizeText(recordSize[1]));
            this.rb_ratio480.setText(CameraUtils.getRecordSizeText(recordSize[2]));
            this.rb_ratio2160.setText(CameraUtils.getRecordSizeText(recordSize[3]));
            this.rb_ratio480_linear.setVisibility(0);
            this.rb_ratio480.setVisibility(0);
            this.rb_ratio2160_linear.setVisibility(0);
            this.rb_ratio2160.setVisibility(0);
            int checkNum4 = 0;
            for (int i4 = 0; i4 < recordSize.length; i4++) {
                if (recordSize[i4].toString().equals(checkMediaSize.toString())) {
                    checkNum4 = i4;
                }
            }
            setCheckEnableUI(checkNum4);
            this.itemVisible.add("rb_ratio1080");
            this.itemVisible.add("rb_ratio720");
            this.itemVisible.add("rb_ratio480");
            this.itemVisible.add("rb_ratio2160");
            this.photoVideoItemVisibilityNums += 4;
            return;
        }
        if (recordSize.length > 4) {
            this.rb_ratio1080.setText(CameraUtils.getRecordSizeText(recordSize[0]));
            this.rb_ratio720.setText(CameraUtils.getRecordSizeText(recordSize[1]));
            this.rb_ratio480.setText(CameraUtils.getRecordSizeText(recordSize[2]));
            this.rb_ratio2160.setText(CameraUtils.getRecordSizeText(recordSize[3]));
            this.rb_ratio480_linear.setVisibility(0);
            this.rb_ratio480.setVisibility(0);
            this.rb_ratio2160_linear.setVisibility(0);
            this.rb_ratio2160.setVisibility(0);
            int checkNum5 = 0;
            for (int i5 = 0; i5 < recordSize.length; i5++) {
                if (recordSize[i5].toString().equals(checkMediaSize.toString())) {
                    checkNum5 = i5;
                }
            }
            setCheckEnableUI(checkNum5);
            this.itemVisible.add("rb_ratio1080");
            this.itemVisible.add("rb_ratio720");
            this.itemVisible.add("rb_ratio480");
            this.itemVisible.add("rb_ratio2160");
            this.photoVideoItemVisibilityNums += 4;
        }
    }

    private void initStatus() {
        this.rg_photo_ratio.clearCheck();
        int lensMode3 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (lensMode3 == 10101) {
            this.rb_photo_ratio2560.setText(CameraUtils.getMaxSupPictureSize() + "");
            this.rb_photo_ratio1920.setText(CameraUtils.getReComPictureSize() + "");
            if (CameraUtils.getMaxSupOrReComPictureFrontSize() == CameraUtils.RECOMMEND_LEVEL) {
                this.rb_photo_ratio2560.setEnabled(true);
                this.rb_photo_ratio1920.setEnabled(false);
            } else {
                this.rb_photo_ratio2560.setEnabled(false);
                this.rb_photo_ratio1920.setEnabled(true);
            }
            this.rb_photo_ratio2560_view.setVisibility(8);
            this.rb_photo_ratio2560.setVisibility(8);
            this.itemVisible.add("rb_photo_ratio1920");
            this.photoVideoItemVisibilityNums++;
            return;
        }
        this.rb_photo_ratio2560.setText(CameraUtils.getMaxSupPictureSize() + "");
        this.rb_photo_ratio1920.setText(CameraUtils.getReComPictureSize() + "");
        if (CameraUtils.getMaxSupOrReComPictureSize() == CameraUtils.RECOMMEND_LEVEL) {
            this.rb_photo_ratio2560.setEnabled(true);
            this.rb_photo_ratio1920.setEnabled(false);
        } else {
            this.rb_photo_ratio2560.setEnabled(false);
            this.rb_photo_ratio1920.setEnabled(true);
        }
        this.itemVisible.add("rb_photo_ratio2560");
        this.itemVisible.add("rb_photo_ratio1920");
        this.photoVideoItemVisibilityNums += 2;
    }

    public static int[] clearTenSiz(int[] arr) {
        int count = 0;
        for (int i : arr) {
            if (i == 16) {
                count++;
            }
        }
        int[] newArr = new int[arr.length - count];
        int index = 0;
        for (int i2 = 0; i2 < arr.length; i2++) {
            if (arr[i2] != 16) {
                newArr[index] = arr[i2];
                index++;
            }
        }
        return newArr;
    }

    private void setCheckEnableUI(int num) {
        switch (num) {
            case 0:
                this.rb_ratio1080.setEnabled(false);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(true);
                break;
            case 1:
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(false);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(true);
                break;
            case 2:
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(false);
                this.rb_ratio2160.setEnabled(true);
                break;
            case 3:
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(false);
                break;
        }
        int highMode = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (highMode == 10101) {
            this.highSpeed = SPUtils.get(getActivity(), "front_high_speed_video_resolution", "").toString();
        } else {
            this.highSpeed = SPUtils.get(getActivity(), "high_speed_video_resolution", "").toString();
        }
        if (!"".equals(this.highSpeed) && CameraUtils.getUserCameraOneOrTwo() == 2) {
            this.rb_ratio1080.setEnabled(true);
            this.rb_ratio720.setEnabled(true);
            this.rb_ratio480.setEnabled(true);
            this.rb_ratio2160.setEnabled(true);
        }
    }

    private void setCheckEnableHighSpeedRecordUI(int num) {
        switch (num) {
            case 0:
                this.high_speed_record_rb_ratio120.setEnabled(false);
                this.high_speed_record_rb_ratio240.setEnabled(true);
                this.high_speed_record_rb_ratio480.setEnabled(true);
                this.high_speed_record_rb_ratio960.setEnabled(true);
                break;
            case 1:
                this.high_speed_record_rb_ratio120.setEnabled(true);
                this.high_speed_record_rb_ratio240.setEnabled(false);
                this.high_speed_record_rb_ratio480.setEnabled(true);
                this.high_speed_record_rb_ratio960.setEnabled(true);
                break;
            case 2:
                this.high_speed_record_rb_ratio120.setEnabled(true);
                this.high_speed_record_rb_ratio240.setEnabled(true);
                this.high_speed_record_rb_ratio480.setEnabled(false);
                this.high_speed_record_rb_ratio960.setEnabled(true);
                break;
            case 3:
                this.high_speed_record_rb_ratio120.setEnabled(true);
                this.high_speed_record_rb_ratio240.setEnabled(true);
                this.high_speed_record_rb_ratio480.setEnabled(true);
                this.high_speed_record_rb_ratio960.setEnabled(false);
                break;
        }
    }

    private void initView() {
        this.rgRatio.setOnCheckedChangeListener(this);
        this.high_speed_record_rg_ratio.setOnCheckedChangeListener(this);
        this.rg_photo_ratio.setOnCheckedChangeListener(this);
        this.rlRecoverCameraSetting.setVisibility(8);
        this.rlRecoverCameraSetting.setOnClickListener(this);
        this.rl_set_camera_move_focus.setOnClickListener(this);
        this.rl_set_camera_lock_focus.setOnClickListener(this);
        this.rl_set_camera_move_lapse_high.setOnClickListener(this);
        this.rl_set_camera_move_lapse_low.setOnClickListener(this);
        this.rl_set_camera_panama_lock_no.setOnClickListener(this);
        this.rl_set_camera_panama_lock_yes.setOnClickListener(this);
        this.rl_set_microphone_sound_bouetooth.setOnClickListener(this);
        this.rl_set_microphone_sound_system.setOnClickListener(this);
        this.rl_set_camera_mode_pro.setOnClickListener(this);
        this.rl_set_camera_mode_trad.setOnClickListener(this);
        this.rl_set_zoom_velocity_medium.setOnClickListener(this);
        this.rl_set_zoom_velocity_slow.setOnClickListener(this);
        this.rl_set_mark_velocity_high.setOnClickListener(this);
        this.rl_set_mark_velocity_medium.setOnClickListener(this);
        this.rl_set_mark_velocity_slow.setOnClickListener(this);
        this.rl_storage_path_album.setOnClickListener(this);
        this.rl_storage_path_sd.setOnClickListener(this);
        this.rl_mark_model_setting_auto.setOnClickListener(this);
        this.rl_mark_model_setting_hand.setOnClickListener(this);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, @IdRes int checkedId) {
        Size num2160;
        Size num480;
        Size num720;
        Size num1080;
        switch (checkedId) {
            case 2131755859:
                this.rb_photo_ratio2560.setEnabled(false);
                this.rb_photo_ratio1920.setEnabled(true);
                int lensModePhotoMax = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (lensModePhotoMax == 10101) {
                    SPUtils.put(getActivity(), "front_photo_resolution", Integer.valueOf(CameraUtils.MAX_LEVEL));
                    CameraUtils.setMaxSupOrReComPictureFrontSize(CameraUtils.MAX_LEVEL);
                } else {
                    SPUtils.put(getActivity(), "photo_resolution", Integer.valueOf(CameraUtils.MAX_LEVEL));
                    CameraUtils.setMaxSupOrReComPictureSize(CameraUtils.MAX_LEVEL);
                }
                break;
            case 2131755861:
                this.rb_photo_ratio2560.setEnabled(true);
                this.rb_photo_ratio1920.setEnabled(false);
                int lensModePhotoRecommend = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (lensModePhotoRecommend == 10101) {
                    SPUtils.put(getActivity(), "front_photo_resolution", Integer.valueOf(CameraUtils.RECOMMEND_LEVEL));
                    CameraUtils.setMaxSupOrReComPictureFrontSize(CameraUtils.RECOMMEND_LEVEL);
                } else {
                    SPUtils.put(getActivity(), "photo_resolution", Integer.valueOf(CameraUtils.RECOMMEND_LEVEL));
                    CameraUtils.setMaxSupOrReComPictureSize(CameraUtils.RECOMMEND_LEVEL);
                }
                break;
            case 2131755865:
                this.rb_ratio1080.setEnabled(false);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(true);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    int num1081 = CameraUtils.getRecordSizeLevel(Integer.valueOf(this.rb_ratio1080.getText().toString().replace("P", "")).intValue());
                    int lensMode1080 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode1080 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSize(num1081);
                        SPUtils.put(getActivity(), "front_video_resolution", Integer.valueOf(num1081));
                    } else {
                        CameraUtils.setCheckMediaRecordSize(num1081);
                        SPUtils.put(getActivity(), "video_resolution", Integer.valueOf(num1081));
                    }
                } else {
                    Size[] recordSize = CameraUtils.getMediaRecordSizeTwo();
                    if (recordSize.length > 0) {
                        num1080 = recordSize[0];
                    } else {
                        num1080 = new Size(1920, 1080);
                    }
                    int lensMode1081 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode1081 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSizeTwo(num1080);
                        SPUtils.put(getActivity(), "front_video_resolution_two", num1080.toString());
                    } else {
                        CameraUtils.setCheckMediaRecordSizeTwo(num1080);
                        SPUtils.put(getActivity(), "video_resolution_two", num1080.toString());
                    }
                }
                setHighSpeedRestart();
                break;
            case 2131755866:
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(false);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(true);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    int num721 = CameraUtils.getRecordSizeLevel(Integer.valueOf(this.rb_ratio720.getText().toString().replace("P", "")).intValue());
                    int lensMode720 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode720 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSize(num721);
                        SPUtils.put(getActivity(), "front_video_resolution", Integer.valueOf(num721));
                    } else {
                        CameraUtils.setCheckMediaRecordSize(num721);
                        SPUtils.put(getActivity(), "video_resolution", Integer.valueOf(num721));
                    }
                } else {
                    int lensMode721 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    Size[] recordSize2 = CameraUtils.getMediaRecordSizeTwo();
                    if (recordSize2.length > 1) {
                        num720 = recordSize2[1];
                    } else {
                        num720 = new Size(1920, 1080);
                    }
                    if (lensMode721 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSizeTwo(num720);
                        SPUtils.put(getActivity(), "front_video_resolution_two", num720.toString());
                    } else {
                        CameraUtils.setCheckMediaRecordSizeTwo(num720);
                        SPUtils.put(getActivity(), "video_resolution_two", num720.toString());
                    }
                }
                setHighSpeedRestart();
                break;
            case 2131755868:
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(false);
                this.rb_ratio2160.setEnabled(true);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    int num481 = CameraUtils.getRecordSizeLevel(Integer.valueOf(this.rb_ratio480.getText().toString().replace("P", "")).intValue());
                    int lensMode480 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode480 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSize(num481);
                        SPUtils.put(getActivity(), "front_video_resolution", Integer.valueOf(num481));
                    } else {
                        CameraUtils.setCheckMediaRecordSize(num481);
                        SPUtils.put(getActivity(), "video_resolution", Integer.valueOf(num481));
                    }
                } else {
                    int lensMode481 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    Size[] recordSize3 = CameraUtils.getMediaRecordSizeTwo();
                    if (recordSize3.length > 2) {
                        num480 = recordSize3[2];
                    } else {
                        num480 = new Size(1920, 1080);
                    }
                    if (lensMode481 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSizeTwo(num480);
                        SPUtils.put(getActivity(), "front_video_resolution_two", num480.toString());
                    } else {
                        CameraUtils.setCheckMediaRecordSizeTwo(num480);
                        SPUtils.put(getActivity(), "video_resolution_two", num480.toString());
                    }
                }
                setHighSpeedRestart();
                break;
            case 2131755870:
                this.rb_ratio1080.setEnabled(true);
                this.rb_ratio720.setEnabled(true);
                this.rb_ratio480.setEnabled(true);
                this.rb_ratio2160.setEnabled(false);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    int num2161 = CameraUtils.getRecordSizeLevel(Integer.valueOf(this.rb_ratio2160.getText().toString().replace("P", "")).intValue());
                    int lensMode2160 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    if (lensMode2160 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSize(num2161);
                        SPUtils.put(getActivity(), "front_video_resolution", Integer.valueOf(num2161));
                    } else {
                        CameraUtils.setCheckMediaRecordSize(num2161);
                        SPUtils.put(getActivity(), "video_resolution", Integer.valueOf(num2161));
                    }
                } else {
                    int lensMode2161 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                    Size[] recordSize4 = CameraUtils.getMediaRecordSizeTwo();
                    if (recordSize4.length > 3) {
                        num2160 = recordSize4[3];
                    } else {
                        num2160 = new Size(1920, 1080);
                    }
                    if (lensMode2161 == 10101) {
                        CameraUtils.setCheckMediaRecordFrontSizeTwo(num2160);
                        SPUtils.put(getActivity(), "front_video_resolution_two", num2160.toString());
                    } else {
                        CameraUtils.setCheckMediaRecordSizeTwo(num2160);
                        SPUtils.put(getActivity(), "video_resolution_two", num2160.toString());
                    }
                }
                setHighSpeedRestart();
                break;
            case 2131755875:
                this.high_speed_record_rb_ratio120.setEnabled(false);
                this.high_speed_record_rb_ratio240.setEnabled(true);
                this.high_speed_record_rb_ratio480.setEnabled(true);
                this.high_speed_record_rb_ratio960.setEnabled(true);
                int highMode120 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (highMode120 == 10101) {
                    CameraUtils.setCheckMediaHighSpeedRecordFrontSize(6);
                    SPUtils.put(getActivity(), "front_high_speed_video_resolution", 120);
                } else {
                    CameraUtils.setCheckMediaHighSpeedRecordSize(6);
                    SPUtils.put(getActivity(), "high_speed_video_resolution", 120);
                }
                break;
            case 2131755876:
                this.high_speed_record_rb_ratio120.setEnabled(true);
                this.high_speed_record_rb_ratio240.setEnabled(false);
                this.high_speed_record_rb_ratio480.setEnabled(true);
                this.high_speed_record_rb_ratio960.setEnabled(true);
                int highMode240 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (highMode240 == 10101) {
                    CameraUtils.setCheckMediaHighSpeedRecordFrontSize(6);
                    SPUtils.put(getActivity(), "front_high_speed_video_resolution", 240);
                } else {
                    CameraUtils.setCheckMediaHighSpeedRecordSize(6);
                    SPUtils.put(getActivity(), "high_speed_video_resolution", 240);
                }
                break;
            case 2131755878:
                this.high_speed_record_rb_ratio120.setEnabled(true);
                this.high_speed_record_rb_ratio240.setEnabled(true);
                this.high_speed_record_rb_ratio480.setEnabled(false);
                this.high_speed_record_rb_ratio960.setEnabled(true);
                int highMode480 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (highMode480 == 10101) {
                    CameraUtils.setCheckMediaHighSpeedRecordFrontSize(6);
                    SPUtils.put(getActivity(), "front_high_speed_video_resolution", 480);
                } else {
                    CameraUtils.setCheckMediaHighSpeedRecordSize(6);
                    SPUtils.put(getActivity(), "high_speed_video_resolution", 480);
                }
                break;
            case 2131755880:
                this.high_speed_record_rb_ratio120.setEnabled(true);
                this.high_speed_record_rb_ratio240.setEnabled(true);
                this.high_speed_record_rb_ratio480.setEnabled(true);
                this.high_speed_record_rb_ratio960.setEnabled(false);
                int highMode960 = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
                if (highMode960 == 10101) {
                    CameraUtils.setCheckMediaHighSpeedRecordFrontSize(6);
                    SPUtils.put(getActivity(), "front_high_speed_video_resolution", 960);
                } else {
                    CameraUtils.setCheckMediaHighSpeedRecordSize(6);
                    SPUtils.put(getActivity(), "high_speed_video_resolution", 960);
                }
                break;
        }
    }

    private void setHighSpeedRestart() {
        int highMode = ((Integer) SPUtils.get(getActivity(), "camera_lens_mode", 10102)).intValue();
        if (highMode == 10101) {
            SPUtils.put(getActivity(), "front_high_speed_video_resolution", "");
        } else {
            SPUtils.put(getActivity(), "high_speed_video_resolution", "");
        }
        if (this.adapterHighSpeed != null) {
            this.adapterHighSpeed.notifyDataSetChanged();
        }
    }

    public void toastMicrophoneBluetooth() {
        if (this.toastMicrophoneBluetoothDialog == null || !this.toastMicrophoneBluetoothDialog.isShowing()) {
            this.toastMicrophoneBluetoothDialog = new ToastMicrophoneBluetoothDialog(getContext());
            Window window = this.toastMicrophoneBluetoothDialog.getWindow();
            WindowManager.LayoutParams lp = window.getAttributes();
            lp.width = -1;
            lp.height = -2;
            window.setAttributes(lp);
            this.toastMicrophoneBluetoothDialog.setDialogCancleable(false);
            this.toastMicrophoneBluetoothDialog.setDialogOutsideCancleable(false);
            this.toastMicrophoneBluetoothDialog.setYesOnclickListener(new C07029());
            this.toastMicrophoneBluetoothDialog.show();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$9 */
    class C07029 implements ToastMicrophoneBluetoothDialog.onYesOnclickListener {
        C07029() {
        }

        @Override // com.freevisiontech.fvmobile.widget.ToastMicrophoneBluetoothDialog.onYesOnclickListener
        public void onYesClick() {
            FVAdvancedSetCameraFragment.this.toastMicrophoneBluetoothDialog.dismiss();
            FVAdvancedSetCameraFragment.this.iv_set_microphone_sound_bouetooth_select.setVisibility(8);
            FVAdvancedSetCameraFragment.this.iv_set_microphone_sound_system_select.setVisibility(0);
            SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "microphone_sound_sysytem_or_bouetooth", 107091);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755882:
                this.iv_set_camera_move_lapse_high_select.setVisibility(0);
                this.iv_set_camera_move_lapse_low_select.setVisibility(8);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    SPUtils.put(getActivity(), "set_camera_move_lapse_high_or_low", 107050);
                } else {
                    SPUtils.put(getActivity(), "set_camera_move_lapse_high_or_low_camera2", 107050);
                }
                break;
            case 2131755884:
                this.iv_set_camera_move_lapse_high_select.setVisibility(8);
                this.iv_set_camera_move_lapse_low_select.setVisibility(0);
                if (CameraUtils.getUserCameraOneOrTwo() == 1) {
                    SPUtils.put(getActivity(), "set_camera_move_lapse_high_or_low", 107060);
                } else {
                    SPUtils.put(getActivity(), "set_camera_move_lapse_high_or_low_camera2", 107060);
                }
                break;
            case 2131755888:
                if (this.iv_set_camera_mode_pro_select.getVisibility() == 8) {
                    dialogCameraModeProSelect();
                }
                break;
            case 2131755890:
                if (this.iv_set_camera_mode_trad_select.getVisibility() == 8) {
                    dialogCameraModeTradSelect();
                }
                break;
            case 2131755894:
                this.iv_set_camera_move_focus_select.setVisibility(0);
                this.iv_set_camera_lock_focus_select.setVisibility(8);
                SPUtils.put(getActivity(), "camera_focus_lock_or_move", 107040);
                break;
            case 2131755896:
                this.iv_set_camera_move_focus_select.setVisibility(8);
                this.iv_set_camera_lock_focus_select.setVisibility(0);
                SPUtils.put(getActivity(), "camera_focus_lock_or_move", 107030);
                break;
            case 2131755899:
                this.iv_set_camera_panama_lock_no_select.setVisibility(8);
                this.iv_set_camera_panama_lock_yes_select.setVisibility(0);
                SPUtils.put(getActivity(), "panama_photo_focus_lock_yes_or_no", 107080);
                break;
            case 2131755901:
                this.iv_set_camera_panama_lock_no_select.setVisibility(0);
                this.iv_set_camera_panama_lock_yes_select.setVisibility(8);
                SPUtils.put(getActivity(), "panama_photo_focus_lock_yes_or_no", 107070);
                break;
            case 2131755905:
                this.iv_set_microphone_sound_bouetooth_select.setVisibility(8);
                this.iv_set_microphone_sound_system_select.setVisibility(0);
                SPUtils.put(getActivity(), "microphone_sound_sysytem_or_bouetooth", 107091);
                break;
            case 2131755907:
                if (BluetoothHeadsetUtil.isHeadSetCanUse()) {
                    this.iv_set_microphone_sound_bouetooth_select.setVisibility(0);
                    this.iv_set_microphone_sound_system_select.setVisibility(8);
                    SPUtils.put(getActivity(), "microphone_sound_sysytem_or_bouetooth", 107092);
                } else {
                    toastMicrophoneBluetooth();
                }
                break;
            case 2131755911:
                this.iv_set_zoom_velocity_medium_select.setVisibility(0);
                this.iv_set_zoom_velocity_slow_select.setVisibility(8);
                SPUtils.put(getActivity(), "zoom_velocity_medium_or_slow", 107094);
                break;
            case 2131755913:
                this.iv_set_zoom_velocity_medium_select.setVisibility(8);
                this.iv_set_zoom_velocity_slow_select.setVisibility(0);
                SPUtils.put(getActivity(), "zoom_velocity_medium_or_slow", 107095);
                break;
            case 2131755920:
                this.iv_storage_path_album.setVisibility(0);
                this.iv_storage_path_sd.setVisibility(8);
                this.storage_sd_card_path.setVisibility(8);
                SPUtils.put(getActivity(), "save_storage_path", 107750);
                SPUtils.put(getActivity(), "save_storage_sd_card_path", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/fvmobile");
                this.storage_sd_card_path.setText("");
                break;
            case 2131755922:
                if (Util.getSDCardPath() == null) {
                    this.storageChangeDialog.show();
                    this.storageChangeDialog.setMessage(getString(2131296749));
                    this.storage_sd_card_path.setText("");
                } else {
                    this.iv_storage_path_album.setVisibility(8);
                    this.iv_storage_path_sd.setVisibility(0);
                    this.storage_sd_card_path.setVisibility(0);
                    this.storageChangeDialog.show();
                    this.storageChangeDialog.setMessage(getString(2131296748));
                    SPUtils.put(getActivity(), "save_storage_path", 107751);
                    saveToSdCard();
                }
                break;
            case 2131755942:
                this.iv_mark_model_setting_auto.setVisibility(0);
                this.iv_mark_model_setting_hand.setVisibility(8);
                SPUtils.put(getActivity(), "mark_point_spacing_yes_no", 107022);
                break;
            case 2131755944:
                this.iv_mark_model_setting_auto.setVisibility(8);
                this.iv_mark_model_setting_hand.setVisibility(0);
                SPUtils.put(getActivity(), "mark_point_spacing_yes_no", 107021);
                break;
            case 2131755947:
                this.iv_set_mark_velocity_high_select.setVisibility(0);
                this.iv_set_mark_velocity_medium_select.setVisibility(8);
                this.iv_set_mark_velocity_slow_select.setVisibility(8);
                SPUtils.put(getActivity(), "camera_vilta_x_mark_velocity", 107730);
                break;
            case 2131755949:
                this.iv_set_mark_velocity_high_select.setVisibility(8);
                this.iv_set_mark_velocity_medium_select.setVisibility(0);
                this.iv_set_mark_velocity_slow_select.setVisibility(8);
                SPUtils.put(getActivity(), "camera_vilta_x_mark_velocity", 107731);
                break;
            case 2131755951:
                this.iv_set_mark_velocity_high_select.setVisibility(8);
                this.iv_set_mark_velocity_medium_select.setVisibility(8);
                this.iv_set_mark_velocity_slow_select.setVisibility(0);
                SPUtils.put(getActivity(), "camera_vilta_x_mark_velocity", 107732);
                break;
        }
    }

    private void saveToSdCard() {
        String parentPath = null;
        if (Build.VERSION.SDK_INT >= 19) {
            File[] files = this.mContext.getExternalFilesDirs("mounted");
            for (File file : files) {
                if (file.getPath().contains("-")) {
                    parentPath = file.getPath();
                }
            }
        }
        if (parentPath != null) {
            File file2 = new File(parentPath, "fvmobile");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            if (file2.exists()) {
                SPUtils.put(getActivity(), "save_storage_sd_card_path", file2.getPath() + "/");
                this.storage_sd_card_path.setText(getString(2131296746) + ":" + file2.getPath());
                return;
            }
            return;
        }
        SPUtils.put(getActivity(), "save_storage_sd_card_path", Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/fvmobile/");
    }

    private void dialogCameraModeProSelect() {
        if (this.cameraCompaModeChangeDialog != null) {
            this.cameraCompaModeChangeDialog.dismiss();
        }
        if (this.cameraCompaModeChangeDialog != null && this.cameraCompaModeChangeDialog.isShowing()) {
            this.cameraCompaModeChangeDialog.dismiss();
            return;
        }
        this.cameraCompaModeChangeDialog = new FVCameraCompaModeChangeDialog(getContext());
        Window window = this.cameraCompaModeChangeDialog.getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.width = -1;
        lp.height = -2;
        window.setAttributes(lp);
        this.cameraCompaModeChangeDialog.setDialogCancleable(false);
        this.cameraCompaModeChangeDialog.setDialogOutsideCancleable(false);
        this.cameraCompaModeChangeDialog.setButtonOnClick(new C069110());
        this.cameraCompaModeChangeDialog.setButtonSureOnClick(new C069211());
        this.cameraCompaModeChangeDialog.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$10 */
    class C069110 implements FVCameraCompaModeChangeDialog.CheckButtonOnclick {
        C069110() {
        }

        @Override // com.freevisiontech.fvmobile.widget.FVCameraCompaModeChangeDialog.CheckButtonOnclick
        public void onClick(View view) {
            FVAdvancedSetCameraFragment.this.cameraCompaModeChangeDialog.dismiss();
            Util.hideBottomUIMenu((Activity) FVAdvancedSetCameraFragment.this.mContext);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$11 */
    class C069211 implements FVCameraCompaModeChangeDialog.CheckButtonSureOnclick {
        C069211() {
        }

        @Override // com.freevisiontech.fvmobile.widget.FVCameraCompaModeChangeDialog.CheckButtonSureOnclick
        public void onClick(View view) {
            FVAdvancedSetCameraFragment.this.cameraCompaModeChangeDialog.dismiss();
            MoveTimelapseUtil.setCameraSelectOneOrTwo(2);
            FVAdvancedSetCameraFragment.this.iv_set_camera_mode_pro_select.setVisibility(0);
            FVAdvancedSetCameraFragment.this.iv_set_camera_mode_trad_select.setVisibility(8);
            SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_mode_pro_or_trad", 107085);
            SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_mode_pro_or_trad_switch", 107089);
            BaseActivityManager.getActivityManager().popActivityOne(FVMainActivity.class);
            BaseActivityManager.getActivityManager().popActivityOne(FVAdvancedSettingAvtivity.class);
            FVAdvancedSetCameraFragment.this.getActivity().finish();
        }
    }

    private void dialogCameraModeTradSelect() {
        if (this.cameraCompaModeChangeDialog != null) {
            this.cameraCompaModeChangeDialog.dismiss();
        }
        if (this.cameraCompaModeChangeDialog != null && this.cameraCompaModeChangeDialog.isShowing()) {
            this.cameraCompaModeChangeDialog.dismiss();
            return;
        }
        this.cameraCompaModeChangeDialog = new FVCameraCompaModeChangeDialog(getContext());
        Window window = this.cameraCompaModeChangeDialog.getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.width = -1;
        lp.height = -2;
        window.setAttributes(lp);
        this.cameraCompaModeChangeDialog.setDialogCancleable(false);
        this.cameraCompaModeChangeDialog.setDialogOutsideCancleable(false);
        this.cameraCompaModeChangeDialog.setButtonOnClick(new C069312());
        this.cameraCompaModeChangeDialog.setButtonSureOnClick(new C069413());
        this.cameraCompaModeChangeDialog.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$12 */
    class C069312 implements FVCameraCompaModeChangeDialog.CheckButtonOnclick {
        C069312() {
        }

        @Override // com.freevisiontech.fvmobile.widget.FVCameraCompaModeChangeDialog.CheckButtonOnclick
        public void onClick(View view) {
            FVAdvancedSetCameraFragment.this.cameraCompaModeChangeDialog.dismiss();
            Util.hideBottomUIMenu((Activity) FVAdvancedSetCameraFragment.this.mContext);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetCameraFragment$13 */
    class C069413 implements FVCameraCompaModeChangeDialog.CheckButtonSureOnclick {
        C069413() {
        }

        @Override // com.freevisiontech.fvmobile.widget.FVCameraCompaModeChangeDialog.CheckButtonSureOnclick
        public void onClick(View view) {
            FVAdvancedSetCameraFragment.this.cameraCompaModeChangeDialog.dismiss();
            MoveTimelapseUtil.setCameraSelectOneOrTwo(1);
            FVAdvancedSetCameraFragment.this.iv_set_camera_mode_pro_select.setVisibility(8);
            FVAdvancedSetCameraFragment.this.iv_set_camera_mode_trad_select.setVisibility(0);
            SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_mode_pro_or_trad", 107087);
            SPUtils.put(FVAdvancedSetCameraFragment.this.getActivity(), "camera_mode_pro_or_trad_switch", 107089);
            BaseActivityManager.getActivityManager().popActivityOne(FVMainActivity.class);
            BaseActivityManager.getActivityManager().popActivityOne(FVAdvancedSettingAvtivity.class);
            FVAdvancedSetCameraFragment.this.getActivity().finish();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ButterKnife.unbind(this);
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
        }
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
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
            FVAdvancedSetCameraFragment.this.rb_photo_ratio2560.setText(CameraUtils.getMaxSupPictureSize() + "");
            FVAdvancedSetCameraFragment.this.rb_photo_ratio1920.setText(CameraUtils.getReComPictureSize() + "");
        }
    }
}
