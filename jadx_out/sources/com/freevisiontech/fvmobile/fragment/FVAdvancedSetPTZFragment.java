package com.freevisiontech.fvmobile.fragment;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.v7.app.AlertDialog;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.alanapi.switchbutton.SwitchButton;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVCalibrationActivity;
import com.freevisiontech.fvmobile.activity.FVWebActivity;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BleNotifyDataUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.widget.ControlDefaultCamDialog;
import com.freevisiontech.fvmobile.widget.StorageChangeDialog;
import com.freevisiontech.fvmobile.widget.WirelessChargeDialog;
import com.vise.log.ViseLog;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVAdvancedSetPTZFragment extends BaseFragment implements View.OnClickListener {
    public static final String TAG = "AdvancedSetPTZ";

    @Bind({2131756012})
    RelativeLayout calibration;
    private ControlDefaultCamDialog controlDefaultCamDialog;

    @Bind({2131756030})
    TextView controlDefaultCameraDesc;

    @Bind({2131756029})
    RelativeLayout control_default_camera;

    @Bind({2131755977})
    View custom_for_speed2_divider;

    @Bind({2131756014})
    TextView fn_title_tv;

    @Bind({2131756015})
    RelativeLayout fv_setting_rl;
    private List itemAllOnTouchSort;
    private List itemAllSort;
    private String itemPositionStr;

    @Bind({2131755976})
    ImageView iv_custom_select;

    @Bind({2131756003})
    ImageView iv_exposure_select;

    @Bind({2131756021})
    ImageView iv_fn_flash;

    @Bind({2131756017})
    ImageView iv_fn_follow_hand;

    @Bind({2131756019})
    ImageView iv_fn_lock_mode;

    @Bind({2131756023})
    ImageView iv_fn_white_balance;

    @Bind({2131756025})
    ImageView iv_fn_wireless_charging;

    @Bind({2131756005})
    ImageView iv_roll_select;

    @Bind({2131755974})
    ImageView iv_sport_select;

    @Bind({2131755972})
    ImageView iv_walk_select;

    @Bind({2131756000})
    TextView layout_advance_dead_zone_what;

    @Bind({2131755988})
    TextView layout_advance_follow_speed_what;

    @Bind({2131755966})
    LinearLayout ll_connect_ptz;

    @Bind({2131755965})
    LinearLayout ll_no_connect_ptz;

    @Bind({2131756001})
    TextView long_click_mode_and_roll_mode_tv;

    @Bind({2131756006})
    View long_press_mode_focus_divider;

    @Bind({2131756007})
    LinearLayout long_press_mode_focus_rl;

    @Bind({2131756009})
    SwitchButton long_press_mode_focus_switch;
    private Context mContext;
    private StorageChangeDialog mFnLockModeSupportDialog;
    private Handler mHandler;

    @Bind({2131756010})
    RelativeLayout phone_check;

    @Bind({2131756013})
    RelativeLayout reset_to_default;

    @Bind({2131755978})
    RelativeLayout rl_custom_isvisible;

    @Bind({2131755975})
    RelativeLayout rl_custom_model;

    @Bind({2131756002})
    RelativeLayout rl_exposure_model;

    @Bind({2131756020})
    RelativeLayout rl_fn_flash;

    @Bind({2131756016})
    RelativeLayout rl_fn_follow_hand;

    @Bind({2131756018})
    RelativeLayout rl_fn_lock_mode;

    @Bind({2131756022})
    RelativeLayout rl_fn_white_balance;

    @Bind({2131756024})
    RelativeLayout rl_fn_wireless_charging;

    @Bind({2131755937})
    RelativeLayout rl_pitch_axis;

    @Bind({2131755979})
    RelativeLayout rl_pitch_spped;

    @Bind({2131755996})
    RelativeLayout rl_roll_axis;

    @Bind({2131756004})
    RelativeLayout rl_roll_model;

    @Bind({2131755985})
    RelativeLayout rl_roll_speed;

    @Bind({2131755973})
    RelativeLayout rl_sport_model;

    @Bind({2131755971})
    RelativeLayout rl_walk_model;

    @Bind({2131755992})
    RelativeLayout rl_yall_axis;

    @Bind({2131755982})
    RelativeLayout rl_yaw_speed;

    @Bind({2131755970})
    TextView roll_axle_num_tv;

    @Bind({2131755967})
    RelativeLayout roll_axle_rl;

    @Bind({2131755203})
    ScrollView scrollview;

    @Bind({2131755990})
    SeekBar seekbar_pitch_deadzone;

    @Bind({2131755980})
    SeekBar seekbar_pitch_speed;

    @Bind({2131755969})
    SeekBar seekbar_roll_axle;

    @Bind({2131755998})
    SeekBar seekbar_roll_deadzone;

    @Bind({2131755986})
    SeekBar seekbar_roll_spped;

    @Bind({2131755994})
    SeekBar seekbar_yaw_deadzone;

    @Bind({2131755983})
    SeekBar seekbar_yaw_speed;

    @Bind({2131756011})
    SwitchButton switchButton;

    @Bind({2131756027})
    com.kyleduo.switchbutton.SwitchButton switchButton_charging;

    @Bind({2131755991})
    TextView tv_pitch_pg_deadzone;

    @Bind({2131755981})
    TextView tv_pitch_pg_speed;

    @Bind({2131755999})
    TextView tv_roll_pg_deadzone;

    @Bind({2131755987})
    TextView tv_roll_pg_speed;

    @Bind({2131755995})
    TextView tv_yaw_pg_deadzone;

    @Bind({2131755984})
    TextView tv_yaw_pg_speed;
    private WirelessChargeDialog wirelessChargeDialog;

    @Bind({2131756026})
    RelativeLayout wireless_charging_rl;

    @Bind({2131756028})
    TextView wireless_charging_tip;
    private boolean connected = false;
    private boolean sceneModeChanged = false;
    private boolean ptzModeChanged = false;
    private boolean switchButtonItemValue = false;
    private boolean seekBarItemValue = false;
    private Runnable runnable = new RunnableC07132();
    private int stirPosition = -1;
    private boolean scaleSlide = false;
    private int variValue = 1;
    private SeekBar.OnSeekBarChangeListener mOnRollSeekBarChangeListener = new C070912();

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(2130968737, container, false);
        ButterKnife.bind(this, view);
        this.mContext = getActivity();
        this.mHandler = new Handler();
        setAllParas();
        initView();
        initData();
        if (CameraUtils.getCurrentPageIndex() == 2) {
            newAddJavaAbout210();
            this.long_press_mode_focus_rl.setVisibility(8);
        }
        return view;
    }

    private void newAddJavaAbout210() {
        CameraUtils.setFrameLayerNumber(23);
        this.itemAllSort = new ArrayList(Arrays.asList("roll_axle_rl", "rl_walk_model", "rl_sport_model", "rl_custom_model", "rl_pitch_spped", "rl_yaw_speed", "rl_roll_speed", "rl_pitch_axis", "rl_yall_axis", "rl_roll_axis", "calibration", "reset_to_default", "rl_fn_follow_hand", "rl_fn_lock_mode", "rl_fn_flash", "rl_fn_white_balance", "rl_fn_wireless_charging", "wireless_charging_rl"));
        this.itemAllOnTouchSort = new ArrayList(Arrays.asList("seekbar_roll_axle", "rl_walk_model", "rl_sport_model", "rl_custom_model", "seekbar_pitch_speed", "seekbar_yaw_speed", "seekbar_roll_spped", "seekbar_pitch_deadzone", "seekbar_yaw_deadzone", "seekbar_roll_deadzone", "calibration", "reset_to_default", "rl_fn_follow_hand", "rl_fn_lock_mode", "rl_fn_flash", "rl_fn_white_balance", "rl_fn_wireless_charging", "wireless_charging_rl"));
        addControlDefaultCameraView();
        if (CameraUtils.getCurrentPageIndex() == 2) {
            this.mHandler.postDelayed(new RunnableC07061(), 100L);
        }
        this.mFnLockModeSupportDialog = new StorageChangeDialog(this.mContext);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$1 */
    class RunnableC07061 implements Runnable {
        RunnableC07061() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVAdvancedSetPTZFragment.this.stirPosition = 0;
            FVAdvancedSetPTZFragment.this.setControlOnClickItemBlackgroundColor(FVAdvancedSetPTZFragment.this.controlItemStringToView(FVAdvancedSetPTZFragment.this.itemAllSort.get(FVAdvancedSetPTZFragment.this.stirPosition).toString()));
            FVAdvancedSetPTZFragment.this.getViewVisibleTwoItem();
        }
    }

    private void setStirPositionChangeValue(View view, Boolean viewVisible) {
        if (CameraUtils.getCurrentPageIndex() != 2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getViewVisibleTwoItem() {
        Boolean isConnectedPtz = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (isConnectedPtz.booleanValue() && CameraUtils.getCurrentPageIndex() == 2) {
            if (this.itemAllSort != null) {
                if (this.itemAllSort.get(this.stirPosition).equals("rl_custom_model") || this.itemAllSort.get(this.stirPosition).equals("rl_pitch_spped") || this.itemAllSort.get(this.stirPosition).equals("rl_yaw_speed") || this.itemAllSort.get(this.stirPosition).equals("rl_roll_speed")) {
                    this.stirPosition = 3;
                }
                this.itemPositionStr = this.itemAllSort.get(this.stirPosition).toString();
            }
            if (this.itemAllSort != null) {
                this.itemAllSort.clear();
            }
            if (this.itemAllOnTouchSort != null) {
                this.itemAllOnTouchSort.clear();
            }
            if (this.rl_custom_isvisible.getVisibility() == 0) {
                this.itemAllSort = new ArrayList(Arrays.asList("roll_axle_rl", "rl_walk_model", "rl_sport_model", "rl_custom_model", "rl_pitch_spped", "rl_yaw_speed", "rl_roll_speed", "rl_pitch_axis", "rl_yall_axis", "rl_roll_axis", "calibration", "reset_to_default", "rl_fn_follow_hand", "rl_fn_lock_mode", "rl_fn_flash", "rl_fn_white_balance", "rl_fn_wireless_charging", "wireless_charging_rl"));
                this.itemAllOnTouchSort = new ArrayList(Arrays.asList("seekbar_roll_axle", "rl_walk_model", "rl_sport_model", "rl_custom_model", "seekbar_pitch_speed", "seekbar_yaw_speed", "seekbar_roll_spped", "seekbar_pitch_deadzone", "seekbar_yaw_deadzone", "seekbar_roll_deadzone", "calibration", "reset_to_default", "rl_fn_follow_hand", "rl_fn_lock_mode", "rl_fn_flash", "rl_fn_white_balance", "rl_fn_wireless_charging", "wireless_charging_rl"));
                addControlDefaultCameraView();
            } else if (this.rl_custom_isvisible.getVisibility() == 8) {
                this.itemAllSort = new ArrayList(Arrays.asList("roll_axle_rl", "rl_walk_model", "rl_sport_model", "rl_custom_model", "rl_pitch_axis", "rl_yall_axis", "rl_roll_axis", "calibration", "reset_to_default", "rl_fn_follow_hand", "rl_fn_lock_mode", "rl_fn_flash", "rl_fn_white_balance", "rl_fn_wireless_charging", "wireless_charging_rl"));
                this.itemAllOnTouchSort = new ArrayList(Arrays.asList("seekbar_roll_axle", "rl_walk_model", "rl_sport_model", "rl_custom_model", "seekbar_pitch_speed", "seekbar_yaw_speed", "seekbar_roll_spped", "seekbar_pitch_deadzone", "seekbar_yaw_deadzone", "seekbar_roll_deadzone", "calibration", "reset_to_default", "rl_fn_follow_hand", "rl_fn_lock_mode", "rl_fn_flash", "rl_fn_white_balance", "rl_fn_wireless_charging", "wireless_charging_rl"));
                addControlDefaultCameraView();
            }
            if (this.itemAllSort != null) {
                for (int s = 0; s < this.itemAllSort.size(); s++) {
                    if (this.itemAllSort.get(s).toString().equals(this.itemPositionStr)) {
                        this.stirPosition = s;
                    }
                }
            }
            Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
            if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
                if (this.stirPosition > this.itemAllSort.size() - 1) {
                    this.stirPosition = this.itemAllSort.size() - 1;
                } else if (this.stirPosition < 0) {
                    this.stirPosition = 0;
                }
                setControlOnClickItemBlackgroundColor(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()));
            }
        }
    }

    private void addControlDefaultCameraView() {
        if (isControlDefaultCameraCanUse() && this.itemAllSort != null && this.itemAllOnTouchSort != null) {
            this.itemAllSort.add("control_default_camera");
            this.itemAllOnTouchSort.add("control_default_camera");
            this.control_default_camera.setVisibility(0);
            this.controlDefaultCameraDesc.setVisibility(0);
            this.controlDefaultCamDialog = new ControlDefaultCamDialog(this.mContext);
        }
    }

    public void setControlOnClickItemDownSeekBarColor() {
        this.seekbar_roll_axle.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
        this.seekbar_roll_axle.setThumb(this.mContext.getResources().getDrawable(2130903313));
        this.seekbar_pitch_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
        this.seekbar_pitch_speed.setThumb(this.mContext.getResources().getDrawable(2130903313));
        this.seekbar_yaw_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
        this.seekbar_yaw_speed.setThumb(this.mContext.getResources().getDrawable(2130903313));
        this.seekbar_roll_spped.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
        this.seekbar_roll_spped.setThumb(this.mContext.getResources().getDrawable(2130903313));
        this.seekbar_pitch_deadzone.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
        this.seekbar_pitch_deadzone.setThumb(this.mContext.getResources().getDrawable(2130903313));
        this.seekbar_yaw_deadzone.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
        this.seekbar_yaw_deadzone.setThumb(this.mContext.getResources().getDrawable(2130903313));
        this.seekbar_roll_deadzone.setProgressDrawable(this.mContext.getResources().getDrawable(2130837752));
        this.seekbar_roll_deadzone.setThumb(this.mContext.getResources().getDrawable(2130903313));
    }

    public boolean setControlOnClickIsSwitchButton(View view) {
        this.switchButtonItemValue = false;
        if (view == this.wireless_charging_rl) {
            this.switchButtonItemValue = true;
        }
        return this.switchButtonItemValue;
    }

    public boolean setControlOnClickItemDownIsSeekBar(View view) {
        this.seekBarItemValue = false;
        if (view == this.roll_axle_rl || view == this.rl_pitch_spped || view == this.rl_yaw_speed || view == this.rl_roll_speed || view == this.rl_pitch_axis || view == this.rl_yall_axis || view == this.rl_roll_axis) {
            this.seekBarItemValue = true;
        } else {
            this.seekBarItemValue = false;
        }
        return this.seekBarItemValue;
    }

    public void setControlSeekBarGrayToYellow(View view) {
        if (view == this.roll_axle_rl) {
            this.seekbar_roll_axle.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_roll_axle.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_pitch_spped) {
            this.seekbar_pitch_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_pitch_speed.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_yaw_speed) {
            this.seekbar_yaw_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_yaw_speed.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_roll_speed) {
            this.seekbar_roll_spped.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_roll_spped.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_pitch_axis) {
            this.seekbar_pitch_deadzone.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_pitch_deadzone.setThumb(this.mContext.getResources().getDrawable(2130903312));
        } else if (view == this.rl_yall_axis) {
            this.seekbar_yaw_deadzone.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_yaw_deadzone.setThumb(this.mContext.getResources().getDrawable(2130903312));
        } else if (view == this.rl_roll_axis) {
            this.seekbar_roll_deadzone.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_roll_deadzone.setThumb(this.mContext.getResources().getDrawable(2130903312));
        }
    }

    public void setControlOnClickItemDown(View view) {
        if (view == this.roll_axle_rl) {
            this.seekbar_roll_axle.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_roll_axle.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_walk_model) {
            ViseLog.m1222e("rb_walk_mode");
            this.sceneModeChanged = true;
            this.ptzModeChanged = false;
            clearEnableContextual();
            if (CameraUtils.getCurrentPageIndex() == 2) {
                this.long_press_mode_focus_rl.setVisibility(8);
            }
            if (this.rl_custom_isvisible.getVisibility() == 0) {
                this.rl_custom_isvisible.setVisibility(8);
                setStirPositionChangeValue(this.rl_custom_isvisible, false);
                getViewVisibleTwoItem();
            }
            boolean conn_walk = ViseBluetooth.getInstance().isConnected();
            if (conn_walk) {
                setEnableTrueOrfalse(this.iv_walk_select, this.rl_walk_model);
                BleByteUtil.setPTZParameters((byte) 25, (byte) 1);
                return;
            } else {
                Toast.makeText(getActivity(), getString(2131296491), 1).show();
                return;
            }
        }
        if (view == this.rl_sport_model) {
            ViseLog.m1222e("rb_sport_mode");
            this.sceneModeChanged = true;
            this.ptzModeChanged = false;
            clearEnableContextual();
            if (CameraUtils.getCurrentPageIndex() == 2) {
                this.long_press_mode_focus_rl.setVisibility(8);
            }
            if (this.rl_custom_isvisible.getVisibility() == 0) {
                this.rl_custom_isvisible.setVisibility(8);
                setStirPositionChangeValue(this.rl_custom_isvisible, false);
                getViewVisibleTwoItem();
            }
            boolean connsport = ViseBluetooth.getInstance().isConnected();
            if (connsport) {
                setEnableTrueOrfalse(this.iv_sport_select, this.rl_sport_model);
                BleByteUtil.setPTZParameters((byte) 25, (byte) 2);
                return;
            } else {
                Toast.makeText(getActivity(), getString(2131296491), 1).show();
                return;
            }
        }
        if (view == this.rl_custom_model) {
            ViseLog.m1222e("rb_custom_mode");
            this.sceneModeChanged = true;
            this.ptzModeChanged = false;
            clearEnableContextual();
            if (CameraUtils.getCurrentPageIndex() == 2) {
                this.long_press_mode_focus_rl.setVisibility(8);
            }
            if (this.rl_custom_isvisible.getVisibility() == 8) {
                this.rl_custom_isvisible.setVisibility(0);
                setStirPositionChangeValue(this.rl_custom_isvisible, true);
                getViewVisibleTwoItem();
            }
            boolean connected_custom = ViseBluetooth.getInstance().isConnected();
            if (connected_custom) {
                setEnableTrueOrfalse(this.iv_custom_select, this.rl_custom_model);
                this.custom_for_speed2_divider.setVisibility(0);
                BleByteUtil.setPTZParameters((byte) 25, (byte) 0);
                return;
            }
            Toast.makeText(getActivity(), getString(2131296491), 1).show();
            return;
        }
        if (view == this.rl_pitch_spped) {
            setControlOnClickItemDownSeekBarColor();
            this.seekbar_pitch_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_pitch_speed.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_yaw_speed) {
            setControlOnClickItemDownSeekBarColor();
            this.seekbar_yaw_speed.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_yaw_speed.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_roll_speed) {
            setControlOnClickItemDownSeekBarColor();
            this.seekbar_roll_spped.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_roll_spped.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_pitch_axis) {
            setControlOnClickItemDownSeekBarColor();
            this.seekbar_pitch_deadzone.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_pitch_deadzone.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_yall_axis) {
            setControlOnClickItemDownSeekBarColor();
            this.seekbar_yaw_deadzone.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_yaw_deadzone.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_roll_axis) {
            setControlOnClickItemDownSeekBarColor();
            this.seekbar_roll_deadzone.setProgressDrawable(this.mContext.getResources().getDrawable(2130837756));
            this.seekbar_roll_deadzone.setThumb(this.mContext.getResources().getDrawable(2130903312));
            return;
        }
        if (view == this.rl_exposure_model) {
            this.sceneModeChanged = false;
            this.ptzModeChanged = true;
            clearEnableContextual();
            boolean conn_exposure = ViseBluetooth.getInstance().isConnected();
            if (conn_exposure) {
                setEnableTrueOrfalse(this.iv_exposure_select, this.rl_exposure_model);
                BleByteUtil.setPTZParameters((byte) 49, (byte) 1);
                return;
            } else {
                Toast.makeText(getActivity(), getString(2131296491), 1).show();
                return;
            }
        }
        if (view == this.rl_roll_model) {
            this.sceneModeChanged = false;
            this.ptzModeChanged = true;
            clearEnableContextual();
            boolean conn_roll = ViseBluetooth.getInstance().isConnected();
            if (conn_roll) {
                setEnableTrueOrfalse(this.iv_roll_select, this.rl_roll_model);
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    this.long_press_mode_focus_rl.setVisibility(8);
                }
                this.long_press_mode_focus_divider.setVisibility(0);
                setFocusState(getLongPressModeFocusState());
                BleByteUtil.setPTZParameters((byte) 49, (byte) 0);
                return;
            }
            Toast.makeText(getActivity(), getString(2131296491), 1).show();
            return;
        }
        if (view == this.long_press_mode_focus_rl) {
            if (this.long_press_mode_focus_switch.isChecked()) {
                this.long_press_mode_focus_switch.setChecked(false);
                return;
            } else {
                this.long_press_mode_focus_switch.setChecked(true);
                return;
            }
        }
        if (view == this.phone_check) {
            if (this.switchButton.isChecked()) {
                this.switchButton.setChecked(false);
                return;
            } else {
                this.switchButton.setChecked(true);
                return;
            }
        }
        if (view == this.calibration) {
            Log.e("AdvancedSetPTZ", "onClick: 校准被点击了");
            Intent intent = new Intent(getActivity(), (Class<?>) FVCalibrationActivity.class);
            startActivity(intent);
            return;
        }
        if (view == this.reset_to_default) {
            Log.e("AdvancedSetPTZ", "onClick: 恢复出厂设置被点击了");
            if (this.connected) {
                resetToDefaultDialog();
                return;
            } else {
                Toast.makeText(getActivity(), getActivity().getResources().getString(2131296491), 0).show();
                return;
            }
        }
        if (view == this.rl_fn_follow_hand) {
            this.iv_fn_follow_hand.setVisibility(0);
            this.iv_fn_lock_mode.setVisibility(8);
            this.iv_fn_flash.setVisibility(8);
            this.iv_fn_white_balance.setVisibility(8);
            this.iv_fn_wireless_charging.setVisibility(8);
            BleByteUtil.setPTZParameters((byte) 73, (byte) 0);
            BlePtzParasConstant.GET_PTZ_FN_OPTION = 0;
            return;
        }
        if (view == this.rl_fn_flash) {
            this.iv_fn_follow_hand.setVisibility(8);
            this.iv_fn_lock_mode.setVisibility(8);
            this.iv_fn_flash.setVisibility(0);
            this.iv_fn_white_balance.setVisibility(8);
            this.iv_fn_wireless_charging.setVisibility(8);
            BleByteUtil.setPTZParameters((byte) 73, (byte) 1);
            BlePtzParasConstant.GET_PTZ_FN_OPTION = 1;
            return;
        }
        if (view == this.rl_fn_white_balance) {
            this.iv_fn_follow_hand.setVisibility(8);
            this.iv_fn_lock_mode.setVisibility(8);
            this.iv_fn_flash.setVisibility(8);
            this.iv_fn_white_balance.setVisibility(0);
            this.iv_fn_wireless_charging.setVisibility(8);
            BleByteUtil.setPTZParameters((byte) 73, (byte) 2);
            BlePtzParasConstant.GET_PTZ_FN_OPTION = 2;
            return;
        }
        if (view == this.rl_fn_wireless_charging) {
            this.iv_fn_follow_hand.setVisibility(8);
            this.iv_fn_lock_mode.setVisibility(8);
            this.iv_fn_flash.setVisibility(8);
            this.iv_fn_white_balance.setVisibility(8);
            this.iv_fn_wireless_charging.setVisibility(0);
            BleByteUtil.setPTZParameters((byte) 73, (byte) 3);
            BlePtzParasConstant.GET_PTZ_FN_OPTION = 3;
            return;
        }
        if (view == this.rl_fn_lock_mode) {
            if (isFnLockModeCanUse()) {
                this.iv_fn_follow_hand.setVisibility(8);
                this.iv_fn_lock_mode.setVisibility(0);
                this.iv_fn_flash.setVisibility(8);
                this.iv_fn_white_balance.setVisibility(8);
                this.iv_fn_wireless_charging.setVisibility(8);
                BleByteUtil.setPTZParameters((byte) 73, (byte) 4);
                BlePtzParasConstant.GET_PTZ_FN_OPTION = 4;
                return;
            }
            this.mFnLockModeSupportDialog.show();
            this.mFnLockModeSupportDialog.setMessage(getString(2131296399));
            return;
        }
        if (view == this.wireless_charging_rl) {
            this.switchButton_charging.performClick();
        } else if (view == this.control_default_camera) {
            this.control_default_camera.performClick();
        }
    }

    public void setControlOnClickItemBlackgroundColor(View view) {
        this.roll_axle_rl.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_walk_model.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_sport_model.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_custom_model.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_pitch_spped.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_yaw_speed.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_roll_speed.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_pitch_axis.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_yall_axis.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_roll_axis.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_exposure_model.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_roll_model.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.long_press_mode_focus_rl.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.phone_check.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.calibration.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.reset_to_default.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_fn_follow_hand.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_fn_lock_mode.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_fn_flash.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_fn_white_balance.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_fn_wireless_charging.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.wireless_charging_rl.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.control_default_camera.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        view.setBackgroundColor(this.mContext.getResources().getColor(2131623962));
        this.mHandler.postDelayed(this.runnable, 200L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$2 */
    class RunnableC07132 implements Runnable {
        RunnableC07132() {
        }

        @Override // java.lang.Runnable
        public void run() {
            int stP = FVAdvancedSetPTZFragment.this.getPosMoveToTopDistance(FVAdvancedSetPTZFragment.this.stirPosition);
            if (FVAdvancedSetPTZFragment.this.scrollview != null) {
                FVAdvancedSetPTZFragment.this.scrollview.scrollTo(0, stP);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getPosMoveToTopDistance(int pos) {
        int width = Util.dip2px(this.mContext, 50.0f);
        int dis = Util.dip2px(this.mContext, 15.0f);
        int posMoveToTopDis = (width * pos) + (dis * pos);
        return posMoveToTopDis;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107706:
                if (CameraUtils.getFrameLayerNumber() == 23) {
                    String value2 = (String) fvModeSelectEvent.getMessage();
                    Log.e("-----------------", "----------  7777  8888  9999   -------   波轮拨动向下   波轮拨动向下   波轮拨动向下" + this.stirPosition + "  value2:" + value2);
                    Boolean seekBarItemValue = Boolean.valueOf(setControlOnClickItemDownIsSeekBar(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString())));
                    Boolean isSwitchButton = Boolean.valueOf(setControlOnClickIsSwitchButton(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString())));
                    if (seekBarItemValue.booleanValue()) {
                        Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向下   波轮拨动向下   波轮拨动向下  :" + this.stirPosition + "    查询是seekBar   查询是seekBar  ");
                        setControlSeekBarValue(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()), true, Integer.parseInt(value2));
                        setControlOnClickItemDown(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()));
                        break;
                    } else if (isSwitchButton.booleanValue() && controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()) == this.wireless_charging_rl) {
                        this.switchButton_charging.performClick();
                        break;
                    }
                }
                break;
            case 107707:
                if (CameraUtils.getFrameLayerNumber() == 23) {
                    String value3 = (String) fvModeSelectEvent.getMessage();
                    Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向上   波轮拨动向上   波轮拨动向上" + this.stirPosition + "  value2:" + value3);
                    Boolean seekBarItemValue2 = Boolean.valueOf(setControlOnClickItemDownIsSeekBar(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString())));
                    Boolean isSwitchButton2 = Boolean.valueOf(setControlOnClickIsSwitchButton(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString())));
                    if (seekBarItemValue2.booleanValue()) {
                        Log.e("-----------------", "----------  7777  8888  9999   -------  波轮拨动向上   波轮拨动向上   波轮拨动向上  :" + this.stirPosition + "    查询是seekBar   查询是seekBar  ");
                        setControlSeekBarValue(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()), false, Integer.parseInt(value3));
                        setControlSeekBarGrayToYellow(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()));
                        break;
                    } else if (isSwitchButton2.booleanValue() && controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()) == this.wireless_charging_rl) {
                        this.switchButton_charging.performClick();
                        break;
                    }
                }
                break;
            case 107708:
                if (CameraUtils.getFrameLayerNumber() == 23) {
                    Boolean seekBarItemValue3 = Boolean.valueOf(setControlOnClickItemDownIsSeekBar(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString())));
                    if (!seekBarItemValue3.booleanValue()) {
                        setControlOnClickItemDown(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()));
                    }
                }
                break;
            case 107709:
                if (CameraUtils.getFrameLayerNumber() == 23) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  云台操作返回键 ");
                }
                break;
            case 107710:
                if (CameraUtils.getFrameLayerNumber() == 23) {
                    this.stirPosition--;
                    if (this.stirPosition < 0) {
                        this.stirPosition = 0;
                    }
                    Log.e("-----------------", "----------  7777  8888  9999   -------  210 摇杆拨动向上   向上   向上 " + this.stirPosition);
                    setControlOnClickItemBlackgroundColor(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()));
                    setControlOnClickItemDownSeekBarColor();
                }
                break;
            case 107711:
                if (CameraUtils.getFrameLayerNumber() == 23) {
                    this.stirPosition++;
                    if (this.stirPosition > this.itemAllSort.size() - 1) {
                        this.stirPosition = this.itemAllSort.size() - 1;
                    }
                    Log.e("-----------------", "----------  7777  8888  9999   -------  摇杆拨动向下   向下   向下" + this.stirPosition);
                    setControlOnClickItemBlackgroundColor(controlItemStringToView(this.itemAllSort.get(this.stirPosition).toString()));
                    setControlOnClickItemDownSeekBarColor();
                }
                break;
        }
    }

    private void setControlSeekBarValue(View view, boolean boo, int vaValue) {
        int progress;
        int progress2;
        int progress3;
        int progress4;
        int progress5;
        int progress6;
        int progress7;
        this.variValue = vaValue;
        if (view == this.roll_axle_rl) {
            int progress8 = this.seekbar_roll_axle.getProgress();
            if (!boo) {
                progress7 = progress8 - this.variValue;
                if (progress7 < 0) {
                    progress7 = 0;
                }
            } else {
                progress7 = progress8 + this.variValue;
                if (progress7 > 100) {
                    progress7 = 100;
                }
            }
            this.roll_axle_num_tv.setText(calculatePrgs(progress7, false) + "");
            this.seekbar_roll_axle.setProgress(progress7);
            if (this.connected) {
                BleByteUtil.setPTZParameters((byte) 11, (byte) 0, (byte) calculatePrgs(this.seekbar_roll_axle.getProgress(), false), (byte) 11);
                return;
            } else {
                Toast.makeText(getActivity(), getActivity().getResources().getString(2131296491), 0).show();
                return;
            }
        }
        if (view == this.rl_pitch_spped) {
            int progress9 = this.seekbar_pitch_speed.getProgress();
            if (!boo) {
                progress6 = progress9 - this.variValue;
                if (progress6 < 0) {
                    progress6 = 0;
                }
            } else {
                progress6 = progress9 + this.variValue;
                if (progress6 > 100) {
                    progress6 = 100;
                }
            }
            this.tv_pitch_pg_speed.setText(progress6 + "");
            this.seekbar_pitch_speed.setProgress(progress6);
            if (this.connected) {
                BleByteUtil.setPTZParameters((byte) 9, (byte) progress6, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                return;
            } else {
                Toast.makeText(getActivity(), getActivity().getResources().getString(2131296491), 0).show();
                return;
            }
        }
        if (view == this.rl_yaw_speed) {
            int progress10 = this.seekbar_yaw_speed.getProgress();
            if (!boo) {
                progress5 = progress10 - this.variValue;
                if (progress5 < 0) {
                    progress5 = 0;
                }
            } else {
                progress5 = progress10 + this.variValue;
                if (progress5 > 100) {
                    progress5 = 100;
                }
            }
            this.tv_yaw_pg_speed.setText(progress5 + "");
            this.seekbar_yaw_speed.setProgress(progress5);
            if (this.connected) {
                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress5);
                return;
            } else {
                Toast.makeText(getActivity(), getActivity().getResources().getString(2131296491), 0).show();
                return;
            }
        }
        if (view == this.rl_roll_speed) {
            int progress11 = this.seekbar_roll_spped.getProgress();
            if (!boo) {
                progress4 = progress11 - this.variValue;
                if (progress4 < 0) {
                    progress4 = 0;
                }
            } else {
                progress4 = progress11 + this.variValue;
                if (progress4 > 100) {
                    progress4 = 100;
                }
            }
            this.tv_roll_pg_speed.setText(progress4 + "");
            this.seekbar_roll_spped.setProgress(progress4);
            if (this.connected) {
                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress4, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                return;
            } else {
                Toast.makeText(getActivity(), getActivity().getResources().getString(2131296491), 0).show();
                return;
            }
        }
        if (view == this.rl_pitch_axis) {
            int progress12 = this.seekbar_pitch_deadzone.getProgress();
            if (!boo) {
                progress3 = progress12 - this.variValue;
                if (progress3 < 0) {
                    progress3 = 0;
                }
            } else {
                progress3 = progress12 + this.variValue;
                if (progress3 > 100) {
                    progress3 = 100;
                }
            }
            this.tv_pitch_pg_deadzone.setText(progress3 + "");
            this.seekbar_pitch_deadzone.setProgress(progress3);
            if (this.connected) {
                BleByteUtil.setPTZParameters((byte) 10, (byte) progress3, (byte) BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND, (byte) BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND);
                return;
            } else {
                Toast.makeText(getActivity(), getActivity().getResources().getString(2131296491), 0).show();
                return;
            }
        }
        if (view == this.rl_yall_axis) {
            int progress13 = this.seekbar_yaw_deadzone.getProgress();
            if (!boo) {
                progress2 = progress13 - this.variValue;
                if (progress2 < 0) {
                    progress2 = 0;
                }
            } else {
                progress2 = progress13 + this.variValue;
                if (progress2 > 100) {
                    progress2 = 100;
                }
            }
            this.tv_yaw_pg_deadzone.setText(progress2 + "");
            this.seekbar_yaw_deadzone.setProgress(progress2);
            if (this.connected) {
                BleByteUtil.setPTZParameters((byte) 10, (byte) BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND, (byte) BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND, (byte) progress2);
                return;
            } else {
                Toast.makeText(getActivity(), getActivity().getResources().getString(2131296491), 0).show();
                return;
            }
        }
        if (view == this.rl_roll_axis) {
            int progress14 = this.seekbar_roll_deadzone.getProgress();
            if (!boo) {
                progress = progress14 - this.variValue;
                if (progress < 0) {
                    progress = 0;
                }
            } else {
                progress = progress14 + this.variValue;
                if (progress > 100) {
                    progress = 100;
                }
            }
            this.tv_roll_pg_deadzone.setText(progress + "");
            this.seekbar_roll_deadzone.setProgress(progress);
            if (this.connected) {
                BleByteUtil.setPTZParameters((byte) 10, (byte) BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND, (byte) progress, (byte) BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND);
            } else {
                Toast.makeText(getActivity(), getActivity().getResources().getString(2131296491), 0).show();
            }
        }
    }

    public View controlItemStringToView(String str) {
        if (str.equals("roll_axle_rl")) {
            return this.roll_axle_rl;
        }
        if (str.equals("rl_walk_model")) {
            return this.rl_walk_model;
        }
        if (str.equals("rl_sport_model")) {
            return this.rl_sport_model;
        }
        if (str.equals("rl_custom_model")) {
            return this.rl_custom_model;
        }
        if (str.equals("rl_pitch_spped")) {
            return this.rl_pitch_spped;
        }
        if (str.equals("rl_yaw_speed")) {
            return this.rl_yaw_speed;
        }
        if (str.equals("rl_roll_speed")) {
            return this.rl_roll_speed;
        }
        if (str.equals("rl_pitch_axis")) {
            return this.rl_pitch_axis;
        }
        if (str.equals("rl_yall_axis")) {
            return this.rl_yall_axis;
        }
        if (str.equals("rl_roll_axis")) {
            return this.rl_roll_axis;
        }
        if (str.equals("phone_check")) {
            return this.phone_check;
        }
        if (str.equals("calibration")) {
            return this.calibration;
        }
        if (str.equals("rl_fn_follow_hand")) {
            return this.rl_fn_follow_hand;
        }
        if (str.equals("rl_fn_lock_mode")) {
            return this.rl_fn_lock_mode;
        }
        if (str.equals("rl_fn_flash")) {
            return this.rl_fn_flash;
        }
        if (str.equals("rl_fn_white_balance")) {
            return this.rl_fn_white_balance;
        }
        if (str.equals("rl_fn_wireless_charging")) {
            return this.rl_fn_wireless_charging;
        }
        if (str.equals("wireless_charging_rl")) {
            return this.wireless_charging_rl;
        }
        if (str.equals("control_default_camera")) {
            return this.control_default_camera;
        }
        return this.reset_to_default;
    }

    private void initData() {
        this.connected = ViseBluetooth.getInstance().isConnected();
        if (this.connected) {
            if (this.ll_no_connect_ptz != null) {
                this.ll_no_connect_ptz.setVisibility(8);
            }
            if (this.ll_connect_ptz != null) {
                this.ll_connect_ptz.setVisibility(0);
                return;
            }
            return;
        }
        if (this.ll_no_connect_ptz != null) {
            this.ll_no_connect_ptz.setVisibility(0);
        }
        if (this.ll_connect_ptz != null) {
            this.ll_connect_ptz.setVisibility(8);
        }
    }

    private void initView() {
        String currentPtzType = "";
        if (CameraUtils.getCurrentPageIndex() == 0) {
            currentPtzType = "";
        } else if (CameraUtils.getCurrentPageIndex() == 1) {
            currentPtzType = "VILTA_MOBILE_FM300";
        } else if (CameraUtils.getCurrentPageIndex() == 2) {
            currentPtzType = "VILTA_MOBILE_FM210";
        }
        if (currentPtzType.equals("VILTA_MOBILE_FM300") || currentPtzType.equals("VILTA_MOBILE_FM210")) {
            this.long_click_mode_and_roll_mode_tv.setVisibility(8);
            this.rl_roll_model.setVisibility(8);
            this.rl_exposure_model.setVisibility(8);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                this.long_press_mode_focus_rl.setVisibility(8);
            }
            if (isPtzCanChargePhone() || currentPtzType.equals("VILTA_MOBILE_FM210")) {
                this.wireless_charging_rl.setVisibility(0);
                this.wireless_charging_tip.setVisibility(0);
                changeText();
            }
            this.wirelessChargeDialog = new WirelessChargeDialog(this.mContext);
        }
        if (currentPtzType.equals("VILTA_MOBILE_FM210")) {
            this.fn_title_tv.setVisibility(0);
            this.fv_setting_rl.setVisibility(0);
        }
        if (currentPtzType.equals("VILTA_MOBILE_FM300") || currentPtzType.equals("VILTA_MOBILE_FM210")) {
            this.phone_check.setVisibility(8);
        }
        this.seekbar_roll_axle.setOnSeekBarChangeListener(this.mOnRollSeekBarChangeListener);
        this.layout_advance_follow_speed_what.setOnClickListener(this);
        this.layout_advance_dead_zone_what.setOnClickListener(this);
        this.rl_walk_model.setOnClickListener(this);
        this.rl_sport_model.setOnClickListener(this);
        this.rl_custom_model.setOnClickListener(this);
        this.rl_roll_model.setOnClickListener(this);
        this.rl_exposure_model.setOnClickListener(this);
        this.calibration.setOnClickListener(this);
        this.reset_to_default.setOnClickListener(this);
        this.rl_fn_follow_hand.setOnClickListener(this);
        this.rl_fn_lock_mode.setOnClickListener(this);
        this.rl_fn_flash.setOnClickListener(this);
        this.rl_fn_white_balance.setOnClickListener(this);
        this.rl_fn_wireless_charging.setOnClickListener(this);
        this.wireless_charging_rl.setOnClickListener(this);
        this.switchButton.setOnCheckedChangeListener(new C07143());
        this.long_press_mode_focus_switch.setChecked(getLongPressModeFocusState());
        this.long_press_mode_focus_switch.setOnCheckedChangeListener(new C07154());
        this.seekbar_pitch_speed.setOnSeekBarChangeListener(new C07165());
        this.seekbar_yaw_speed.setOnSeekBarChangeListener(new C07176());
        this.seekbar_roll_spped.setOnSeekBarChangeListener(new C07187());
        this.seekbar_pitch_deadzone.setOnSeekBarChangeListener(new C07198());
        this.seekbar_yaw_deadzone.setOnSeekBarChangeListener(new C07209());
        this.seekbar_roll_deadzone.setOnSeekBarChangeListener(new C070710());
        addControlDefaultCameraView();
        this.switchButton_charging.setBackColorRes(2131624167);
        this.switchButton_charging.setThumbColorRes(2131624013);
        this.switchButton_charging.setOnCheckedChangeListener(new C070811());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$3 */
    class C07143 implements CompoundButton.OnCheckedChangeListener {
        C07143() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
            Log.e("AdvancedSetPTZ", "onClick: 手机检测被点击了");
            if (isChecked) {
                if (FVAdvancedSetPTZFragment.this.connected) {
                    Log.e("AdvancedSetPTZ", "onCheckedChanged: aaa");
                    BleByteUtil.setPTZParameters((byte) 22, (byte) 1);
                    return;
                } else {
                    Toast.makeText(FVAdvancedSetPTZFragment.this.getActivity(), FVAdvancedSetPTZFragment.this.getActivity().getResources().getString(2131296491), 0).show();
                    return;
                }
            }
            if (FVAdvancedSetPTZFragment.this.connected) {
                Log.e("AdvancedSetPTZ", "onCheckedChanged: bbb");
                BleByteUtil.setPTZParameters((byte) 22, (byte) 0);
            } else {
                Toast.makeText(FVAdvancedSetPTZFragment.this.getActivity(), FVAdvancedSetPTZFragment.this.getActivity().getResources().getString(2131296491), 0).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$4 */
    class C07154 implements CompoundButton.OnCheckedChangeListener {
        C07154() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            FVAdvancedSetPTZFragment.this.setLongPressModeFocusState();
            FVAdvancedSetPTZFragment.this.setFocusState(isChecked);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$5 */
    class C07165 implements SeekBar.OnSeekBarChangeListener {
        C07165() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: seekbar_pitch_speed俯仰轴被点击了" + i);
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_pitch_pg_speed.setText(progress + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: 俯仰轴停止点击了" + seekBar.getProgress());
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_pitch_pg_speed.setText(progress + "");
            if (FVAdvancedSetPTZFragment.this.connected) {
                BleByteUtil.setPTZParameters((byte) 9, (byte) progress, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
            } else {
                Toast.makeText(FVAdvancedSetPTZFragment.this.getActivity(), FVAdvancedSetPTZFragment.this.getActivity().getResources().getString(2131296491), 0).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$6 */
    class C07176 implements SeekBar.OnSeekBarChangeListener {
        C07176() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: seekbar_yaw_speed俯仰轴被点击了" + i);
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_yaw_pg_speed.setText(progress + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: 俯仰轴停止点击了" + seekBar.getProgress());
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_yaw_pg_speed.setText(progress + "");
            if (FVAdvancedSetPTZFragment.this.connected) {
                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress);
            } else {
                Toast.makeText(FVAdvancedSetPTZFragment.this.getActivity(), FVAdvancedSetPTZFragment.this.getActivity().getResources().getString(2131296491), 0).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$7 */
    class C07187 implements SeekBar.OnSeekBarChangeListener {
        C07187() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: seekbar_roll_spped俯仰轴被点击了" + i);
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_roll_pg_speed.setText(progress + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: 俯仰轴停止点击了" + seekBar.getProgress());
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_roll_pg_speed.setText(progress + "");
            if (FVAdvancedSetPTZFragment.this.connected) {
                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
            } else {
                Toast.makeText(FVAdvancedSetPTZFragment.this.getActivity(), FVAdvancedSetPTZFragment.this.getActivity().getResources().getString(2131296491), 0).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$8 */
    class C07198 implements SeekBar.OnSeekBarChangeListener {
        C07198() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: seekbar_pitch_deadzone俯仰轴被点击了" + i);
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_pitch_pg_deadzone.setText(progress + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: 俯仰轴停止点击了" + seekBar.getProgress());
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_pitch_pg_deadzone.setText(progress + "");
            if (FVAdvancedSetPTZFragment.this.connected) {
                BleByteUtil.setPTZParameters((byte) 10, (byte) progress, (byte) BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND, (byte) BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND);
            } else {
                Toast.makeText(FVAdvancedSetPTZFragment.this.getActivity(), FVAdvancedSetPTZFragment.this.getActivity().getResources().getString(2131296491), 0).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$9 */
    class C07209 implements SeekBar.OnSeekBarChangeListener {
        C07209() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: seekbar_yaw_deadzone水平轴被点击了" + i);
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_yaw_pg_deadzone.setText(progress + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: 水平轴停止点击了" + seekBar.getProgress());
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_yaw_pg_deadzone.setText(progress + "");
            if (FVAdvancedSetPTZFragment.this.connected) {
                BleByteUtil.setPTZParameters((byte) 10, (byte) BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND, (byte) BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND, (byte) progress);
            } else {
                Toast.makeText(FVAdvancedSetPTZFragment.this.getActivity(), FVAdvancedSetPTZFragment.this.getActivity().getResources().getString(2131296491), 0).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$10 */
    class C070710 implements SeekBar.OnSeekBarChangeListener {
        C070710() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: seekbar_yaw_deadzone水平轴被点击了" + i);
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_roll_pg_deadzone.setText(progress + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Log.e("AdvancedSetPTZ", "onProgressChanged: 水平轴停止点击了" + seekBar.getProgress());
            int progress = seekBar.getProgress();
            FVAdvancedSetPTZFragment.this.tv_roll_pg_deadzone.setText(progress + "");
            if (FVAdvancedSetPTZFragment.this.connected) {
                BleByteUtil.setPTZParameters((byte) 10, (byte) BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND, (byte) progress, (byte) BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND);
            } else {
                Toast.makeText(FVAdvancedSetPTZFragment.this.getActivity(), FVAdvancedSetPTZFragment.this.getActivity().getResources().getString(2131296491), 0).show();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$11 */
    class C070811 implements CompoundButton.OnCheckedChangeListener {
        C070811() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            FVAdvancedSetPTZFragment.this.changeChargingStatus();
        }
    }

    private boolean isFnLockModeCanUse() {
        String gmuFirmwareVersion = BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING;
        return ViseBluetooth.getInstance().isConnected() && gmuFirmwareVersion != null && CameraUtils.getCurrentPageIndex() == 2 && gmuFirmwareVersion.compareTo("01.00.00.53") >= 0;
    }

    private boolean isControlDefaultCameraCanUse() {
        String gmuFirmwareVersion = BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING;
        if (!ViseBluetooth.getInstance().isConnected() || gmuFirmwareVersion == null) {
            return false;
        }
        if (CameraUtils.getCurrentPageIndex() == 0) {
            return gmuFirmwareVersion.compareTo("01.00.00.50") >= 0;
        }
        if (CameraUtils.getCurrentPageIndex() == 1) {
            return gmuFirmwareVersion.compareTo("01.00.02.40") >= 0;
        }
        if (CameraUtils.getCurrentPageIndex() == 2 && gmuFirmwareVersion.compareTo("01.00.00.40") >= 0) {
            return true;
        }
        return false;
    }

    private void changeText() {
        if (Util.isSupportWirelessCharge(this.mContext)) {
            this.wireless_charging_tip.setText(getString(2131296828));
        } else {
            this.wireless_charging_tip.setText(getString(2131296773));
        }
    }

    private boolean isPtzCanChargePhone() {
        String sn = BlePtzParasConstant.GET_PTZ_SN_CODE;
        ViseLog.m1222e("Charge--sn--" + sn);
        if (sn == null) {
            return false;
        }
        if (!sn.substring(3, 4).equals("C") && !sn.substring(3, 4).equals("D")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$12 */
    class C070912 implements SeekBar.OnSeekBarChangeListener {
        C070912() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            FVAdvancedSetPTZFragment.this.roll_axle_num_tv.setText(FVAdvancedSetPTZFragment.this.calculatePrgs(progress, false) + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (FVAdvancedSetPTZFragment.this.connected) {
                BleByteUtil.setPTZParameters((byte) 11, (byte) 0, (byte) FVAdvancedSetPTZFragment.this.calculatePrgs(seekBar.getProgress(), false), (byte) 11);
            } else {
                Toast.makeText(FVAdvancedSetPTZFragment.this.getActivity(), FVAdvancedSetPTZFragment.this.getActivity().getResources().getString(2131296491), 0).show();
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        this.long_press_mode_focus_switch.setChecked(getLongPressModeFocusState());
        this.switchButton_charging.setChecked(getWirelessChargingState());
        if (this.wirelessChargeDialog != null) {
            this.wirelessChargeDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getWirelessChargingState() {
        return BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLongPressModeFocusState() {
        SPUtils.put(getActivity(), "long_press_the_mode_button_to_center_focus", Boolean.valueOf(this.long_press_mode_focus_switch.isChecked()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFocusState(boolean canFocus) {
        SPUtils.put(getActivity(), "advance_set_ptz_long_press_focus", Boolean.valueOf(canFocus));
    }

    private boolean getLongPressModeFocusState() {
        return ((Boolean) SPUtils.get(getActivity(), "long_press_the_mode_button_to_center_focus", false)).booleanValue();
    }

    private void setEnableTrueOrfalse(ImageView image, RelativeLayout rllayout) {
        image.setVisibility(0);
        rllayout.setEnabled(false);
    }

    private void clearEnableContextual() {
        ViseLog.m1222e("clearEnableContextual sceneModeChanged: " + this.sceneModeChanged);
        ViseLog.m1222e("clearEnableContextual ptzModeChanged: " + this.ptzModeChanged);
        if (this.sceneModeChanged) {
            this.iv_walk_select.setVisibility(8);
            this.iv_sport_select.setVisibility(8);
            this.iv_custom_select.setVisibility(8);
            this.custom_for_speed2_divider.setVisibility(8);
        } else if (this.ptzModeChanged) {
            this.iv_roll_select.setVisibility(8);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                this.long_press_mode_focus_rl.setVisibility(8);
            }
            this.long_press_mode_focus_divider.setVisibility(8);
            setFocusState(true);
            this.iv_exposure_select.setVisibility(8);
        } else if (!this.ptzModeChanged && !this.sceneModeChanged) {
            this.iv_walk_select.setVisibility(8);
            this.iv_sport_select.setVisibility(8);
            this.iv_custom_select.setVisibility(8);
            this.custom_for_speed2_divider.setVisibility(8);
            this.iv_roll_select.setVisibility(8);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                this.long_press_mode_focus_rl.setVisibility(8);
            }
            this.long_press_mode_focus_divider.setVisibility(8);
            setFocusState(true);
            this.iv_exposure_select.setVisibility(8);
        }
        this.rl_walk_model.setEnabled(true);
        this.rl_sport_model.setEnabled(true);
        this.rl_custom_model.setEnabled(true);
        this.rl_roll_model.setEnabled(true);
        this.rl_exposure_model.setEnabled(true);
        this.rl_fn_follow_hand.setEnabled(true);
        this.rl_fn_lock_mode.setEnabled(true);
        this.rl_fn_flash.setEnabled(true);
        this.rl_fn_white_balance.setEnabled(true);
        this.rl_fn_wireless_charging.setEnabled(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131755971:
                ViseLog.m1222e("rb_walk_mode");
                this.sceneModeChanged = true;
                this.ptzModeChanged = false;
                clearEnableContextual();
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    this.long_press_mode_focus_rl.setVisibility(8);
                }
                if (this.rl_custom_isvisible.getVisibility() == 0) {
                    this.rl_custom_isvisible.setVisibility(8);
                    setStirPositionChangeValue(this.rl_custom_isvisible, false);
                    getViewVisibleTwoItem();
                }
                boolean conn_walk = ViseBluetooth.getInstance().isConnected();
                if (conn_walk) {
                    setEnableTrueOrfalse(this.iv_walk_select, this.rl_walk_model);
                    BleByteUtil.setPTZParameters((byte) 25, (byte) 1);
                } else {
                    Toast.makeText(getActivity(), getString(2131296491), 1).show();
                }
                break;
            case 2131755973:
                ViseLog.m1222e("rb_sport_mode");
                this.sceneModeChanged = true;
                this.ptzModeChanged = false;
                clearEnableContextual();
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    this.long_press_mode_focus_rl.setVisibility(8);
                }
                if (this.rl_custom_isvisible.getVisibility() == 0) {
                    this.rl_custom_isvisible.setVisibility(8);
                    setStirPositionChangeValue(this.rl_custom_isvisible, false);
                    getViewVisibleTwoItem();
                }
                boolean connsport = ViseBluetooth.getInstance().isConnected();
                if (connsport) {
                    setEnableTrueOrfalse(this.iv_sport_select, this.rl_sport_model);
                    BleByteUtil.setPTZParameters((byte) 25, (byte) 2);
                } else {
                    Toast.makeText(getActivity(), getString(2131296491), 1).show();
                }
                break;
            case 2131755975:
                ViseLog.m1222e("rb_custom_mode");
                this.sceneModeChanged = true;
                this.ptzModeChanged = false;
                clearEnableContextual();
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    this.long_press_mode_focus_rl.setVisibility(8);
                }
                if (this.rl_custom_isvisible.getVisibility() == 8) {
                    this.rl_custom_isvisible.setVisibility(0);
                    setStirPositionChangeValue(this.rl_custom_isvisible, true);
                    getViewVisibleTwoItem();
                }
                boolean connected_custom = ViseBluetooth.getInstance().isConnected();
                if (connected_custom) {
                    setEnableTrueOrfalse(this.iv_custom_select, this.rl_custom_model);
                    this.custom_for_speed2_divider.setVisibility(0);
                    BleByteUtil.setPTZParameters((byte) 25, (byte) 0);
                } else {
                    Toast.makeText(getActivity(), getString(2131296491), 1).show();
                }
                break;
            case 2131755988:
                startActivity(FVWebActivity.creatIntent(getActivity(), "2"));
                break;
            case 2131756000:
                startActivity(FVWebActivity.creatIntent(getActivity(), "1"));
                break;
            case 2131756002:
                this.sceneModeChanged = false;
                this.ptzModeChanged = true;
                clearEnableContextual();
                boolean conn_exposure = ViseBluetooth.getInstance().isConnected();
                if (conn_exposure) {
                    setEnableTrueOrfalse(this.iv_exposure_select, this.rl_exposure_model);
                    BleByteUtil.setPTZParameters((byte) 49, (byte) 1);
                } else {
                    Toast.makeText(getActivity(), getString(2131296491), 1).show();
                }
                break;
            case 2131756004:
                this.sceneModeChanged = false;
                this.ptzModeChanged = true;
                clearEnableContextual();
                boolean conn_roll = ViseBluetooth.getInstance().isConnected();
                if (conn_roll) {
                    setEnableTrueOrfalse(this.iv_roll_select, this.rl_roll_model);
                    if (CameraUtils.getCurrentPageIndex() == 2) {
                        this.long_press_mode_focus_rl.setVisibility(8);
                    }
                    this.long_press_mode_focus_divider.setVisibility(0);
                    setFocusState(getLongPressModeFocusState());
                    BleByteUtil.setPTZParameters((byte) 49, (byte) 0);
                } else {
                    Toast.makeText(getActivity(), getString(2131296491), 1).show();
                }
                break;
            case 2131756012:
                Log.e("AdvancedSetPTZ", "onClick: 校准被点击了");
                Intent intent = new Intent(getActivity(), (Class<?>) FVCalibrationActivity.class);
                startActivity(intent);
                break;
            case 2131756013:
                Log.e("AdvancedSetPTZ", "onClick: 恢复出厂设置被点击了");
                if (this.connected) {
                    resetToDefaultDialog();
                } else {
                    Toast.makeText(getActivity(), getActivity().getResources().getString(2131296491), 0).show();
                }
                break;
            case 2131756016:
                this.iv_fn_follow_hand.setVisibility(0);
                this.iv_fn_lock_mode.setVisibility(8);
                this.iv_fn_flash.setVisibility(8);
                this.iv_fn_white_balance.setVisibility(8);
                this.iv_fn_wireless_charging.setVisibility(8);
                BleByteUtil.setPTZParameters((byte) 73, (byte) 0);
                BlePtzParasConstant.GET_PTZ_FN_OPTION = 0;
                break;
            case 2131756018:
                if (isFnLockModeCanUse()) {
                    this.iv_fn_follow_hand.setVisibility(8);
                    this.iv_fn_lock_mode.setVisibility(0);
                    this.iv_fn_flash.setVisibility(8);
                    this.iv_fn_white_balance.setVisibility(8);
                    this.iv_fn_wireless_charging.setVisibility(8);
                    BleByteUtil.setPTZParameters((byte) 73, (byte) 4);
                    BlePtzParasConstant.GET_PTZ_FN_OPTION = 4;
                } else {
                    this.mFnLockModeSupportDialog.show();
                    this.mFnLockModeSupportDialog.setMessage(getString(2131296399));
                }
                break;
            case 2131756020:
                this.iv_fn_follow_hand.setVisibility(8);
                this.iv_fn_lock_mode.setVisibility(8);
                this.iv_fn_flash.setVisibility(0);
                this.iv_fn_white_balance.setVisibility(8);
                this.iv_fn_wireless_charging.setVisibility(8);
                BleByteUtil.setPTZParameters((byte) 73, (byte) 1);
                BlePtzParasConstant.GET_PTZ_FN_OPTION = 1;
                break;
            case 2131756022:
                this.iv_fn_follow_hand.setVisibility(8);
                this.iv_fn_lock_mode.setVisibility(8);
                this.iv_fn_flash.setVisibility(8);
                this.iv_fn_white_balance.setVisibility(0);
                this.iv_fn_wireless_charging.setVisibility(8);
                BleByteUtil.setPTZParameters((byte) 73, (byte) 2);
                BlePtzParasConstant.GET_PTZ_FN_OPTION = 2;
                break;
            case 2131756024:
                this.iv_fn_follow_hand.setVisibility(8);
                this.iv_fn_lock_mode.setVisibility(8);
                this.iv_fn_flash.setVisibility(8);
                this.iv_fn_white_balance.setVisibility(8);
                this.iv_fn_wireless_charging.setVisibility(0);
                BleByteUtil.setPTZParameters((byte) 73, (byte) 3);
                BlePtzParasConstant.GET_PTZ_FN_OPTION = 3;
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeChargingStatus() {
        if (this.switchButton_charging.isChecked()) {
            BleByteUtil.setPTZParameters((byte) 24, (byte) 1);
            if (!Util.isSupportWirelessCharge(this.mContext)) {
                showWirelessChargeDialog();
                return;
            }
            return;
        }
        BleByteUtil.setPTZParameters((byte) 24, (byte) 0);
        this.wirelessChargeDialog.dismiss();
    }

    private void showWirelessChargeDialog() {
        boolean isShowDialog = ((Boolean) SPUtils.get(getActivity(), "wireless_charge_dialog_display_again", false)).booleanValue();
        if (!isShowDialog && this.wirelessChargeDialog != null && !this.wirelessChargeDialog.isShowing()) {
            this.wirelessChargeDialog.show();
        }
    }

    private void resetToDefaultDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setMessage(2131296713);
        builder.setNegativeButton(2131296474, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(2131296632, new DialogInterfaceOnClickListenerC071013());
        builder.show();
        this.mHandler.postDelayed(new RunnableC071114(), 3000L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$13 */
    class DialogInterfaceOnClickListenerC071013 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC071013() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BleByteUtil.setPTZParameters((byte) 4, (byte) 1);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$14 */
    class RunnableC071114 implements Runnable {
        RunnableC071114() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVAdvancedSetPTZFragment.this.switchButton_charging != null) {
                FVAdvancedSetPTZFragment.this.switchButton_charging.setChecked(FVAdvancedSetPTZFragment.this.getWirelessChargingState());
            }
        }
    }

    @Override // com.freevisiontech.fvmobile.fragment.BaseFragment
    protected boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.freevisiontech.fvmobile.fragment.BaseFragment
    protected void receiveEvent(Event event) {
        switch (event.getCode()) {
            case 34:
                this.connected = false;
                initData();
                break;
            case 54:
                this.switchButton_charging.setChecked(true);
                this.mHandler.postDelayed(new RunnableC071215(), 800L);
                break;
            case 55:
                this.switchButton_charging.setChecked(false);
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                ViseLog.m1222e("receive data :FVAdvancedSetPTZFragment:command" + ((int) value[0]) + "subcommand" + ((int) value[1]));
                if ((value[0] & 255) == 165) {
                    byte settingnotifydata = BleNotifyDataUtil.getInstance().setPtzSettingParametersNotifyData(value);
                    if (settingnotifydata != 9 && settingnotifydata != 10) {
                        if (settingnotifydata == 22) {
                            if ((value[2] & 255) == 1) {
                            }
                        } else if ((value[1] & 255) == 24) {
                            BleByteUtil.ackPTZPanorama((byte) 24, (byte) (value[2] & 255));
                            if ((value[2] & 255) == 0) {
                                this.switchButton_charging.setChecked(false);
                            }
                            break;
                        } else if (settingnotifydata == 25) {
                            if ((value[2] & 255) == 0 || (value[2] & 255) == 1 || (value[2] & 255) != 2) {
                            }
                        } else if (settingnotifydata != 4 && settingnotifydata == 49) {
                            clearEnableContextual();
                            if ((value[2] & 255) == 0) {
                                setEnableTrueOrfalse(this.iv_roll_select, this.rl_roll_model);
                                if (CameraUtils.getCurrentPageIndex() == 2) {
                                    this.long_press_mode_focus_rl.setVisibility(8);
                                }
                                this.long_press_mode_focus_divider.setVisibility(0);
                                setFocusState(getLongPressModeFocusState());
                            } else if ((value[2] & 255) == 1) {
                                setEnableTrueOrfalse(this.iv_exposure_select, this.rl_exposure_model);
                            }
                            break;
                        }
                    }
                } else {
                    if ((value[0] & 255) == 90) {
                        if (BleNotifyDataUtil.getInstance().setPtzSettingParametersNotifyData(value) == 25) {
                            clearEnableContextual();
                            if ((value[2] & 255) == 0) {
                                setEnableTrueOrfalse(this.iv_custom_select, this.rl_custom_model);
                                if (CameraUtils.getCurrentPageIndex() == 2) {
                                    this.long_press_mode_focus_rl.setVisibility(8);
                                }
                                if (this.rl_custom_isvisible.getVisibility() == 8) {
                                    this.rl_custom_isvisible.setVisibility(0);
                                    setStirPositionChangeValue(this.rl_custom_isvisible, true);
                                    getViewVisibleTwoItem();
                                }
                            } else if ((value[2] & 255) == 1) {
                                setEnableTrueOrfalse(this.iv_walk_select, this.rl_walk_model);
                                if (CameraUtils.getCurrentPageIndex() == 2) {
                                    this.long_press_mode_focus_rl.setVisibility(8);
                                }
                                if (this.rl_custom_isvisible.getVisibility() == 0) {
                                    this.rl_custom_isvisible.setVisibility(8);
                                    setStirPositionChangeValue(this.rl_custom_isvisible, false);
                                    getViewVisibleTwoItem();
                                }
                            } else if ((value[2] & 255) == 2) {
                                setEnableTrueOrfalse(this.iv_sport_select, this.rl_sport_model);
                                if (CameraUtils.getCurrentPageIndex() == 2) {
                                    this.long_press_mode_focus_rl.setVisibility(8);
                                }
                                if (this.rl_custom_isvisible.getVisibility() == 0) {
                                    this.rl_custom_isvisible.setVisibility(8);
                                    setStirPositionChangeValue(this.rl_custom_isvisible, false);
                                    getViewVisibleTwoItem();
                                }
                            }
                        } else if ((value[1] & 255) == 24) {
                            BleByteUtil.ackPTZPanorama((byte) 24, (byte) (value[2] & 255));
                            if ((value[2] & 255) == 1) {
                                this.switchButton_charging.setChecked(true);
                            } else {
                                this.switchButton_charging.setChecked(false);
                            }
                        }
                    }
                    break;
                }
                break;
            case 136:
                setAllParas();
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$15 */
    class RunnableC071215 implements Runnable {
        RunnableC071215() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH == 0) {
                FVAdvancedSetPTZFragment.this.switchButton_charging.setChecked(false);
            }
        }
    }

    private void setAllParas() {
        this.sceneModeChanged = false;
        this.ptzModeChanged = false;
        clearEnableContextual();
        if (BlePtzParasConstant.SET_CONTEXTUAL_MODEL == 0) {
            setEnableTrueOrfalse(this.iv_custom_select, this.rl_custom_model);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                this.long_press_mode_focus_rl.setVisibility(8);
            }
            if (this.rl_custom_isvisible.getVisibility() == 8) {
                this.rl_custom_isvisible.setVisibility(0);
                setStirPositionChangeValue(this.rl_custom_isvisible, true);
                getViewVisibleTwoItem();
            }
        } else if (BlePtzParasConstant.SET_CONTEXTUAL_MODEL == 1) {
            setEnableTrueOrfalse(this.iv_walk_select, this.rl_walk_model);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                this.long_press_mode_focus_rl.setVisibility(8);
            }
            if (this.rl_custom_isvisible.getVisibility() == 0) {
                this.rl_custom_isvisible.setVisibility(8);
                setStirPositionChangeValue(this.rl_custom_isvisible, false);
                getViewVisibleTwoItem();
            }
        } else if (BlePtzParasConstant.SET_CONTEXTUAL_MODEL == 2) {
            setEnableTrueOrfalse(this.iv_sport_select, this.rl_sport_model);
            if (CameraUtils.getCurrentPageIndex() == 2) {
                this.long_press_mode_focus_rl.setVisibility(8);
            }
            if (this.rl_custom_isvisible.getVisibility() == 0) {
                this.rl_custom_isvisible.setVisibility(8);
                setStirPositionChangeValue(this.rl_custom_isvisible, false);
                getViewVisibleTwoItem();
            }
        }
        if (BlePtzParasConstant.SET_ROLL_OR_EXPOSURE_MODEL == 0) {
            setEnableTrueOrfalse(this.iv_roll_select, this.rl_roll_model);
            String currentPtzType = (String) SPUtils.get(getActivity(), "current_ptz_type", "");
            if (currentPtzType.equals("") || currentPtzType.equals("VILTA_MOBILE_FM210")) {
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    this.long_press_mode_focus_rl.setVisibility(8);
                }
                this.long_press_mode_focus_divider.setVisibility(0);
                setFocusState(getLongPressModeFocusState());
            }
        } else if (BlePtzParasConstant.SET_ROLL_OR_EXPOSURE_MODEL == 1) {
            setEnableTrueOrfalse(this.iv_exposure_select, this.rl_exposure_model);
        }
        ViseLog.m1222e("手机检车开关数值" + BlePtzParasConstant.SET_PHONE_CHECK_SWICTH);
        if (BlePtzParasConstant.SET_PHONE_CHECK_SWICTH == 1) {
            this.switchButton.setChecked(true);
        } else {
            this.switchButton.setChecked(false);
        }
        this.seekbar_pitch_speed.setProgress(BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR);
        this.seekbar_yaw_speed.setProgress(BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
        this.seekbar_roll_spped.setProgress(BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR);
        this.tv_pitch_pg_speed.setText(BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR + "");
        this.tv_yaw_pg_speed.setText(BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR + "");
        this.tv_roll_pg_speed.setText(BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR + "");
        this.seekbar_pitch_deadzone.setProgress(BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND);
        this.seekbar_yaw_deadzone.setProgress(BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND);
        this.seekbar_roll_deadzone.setProgress(BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND);
        this.tv_pitch_pg_deadzone.setText(BlePtzParasConstant.SET_PITCH_OF_PTZ_FOLLOW_DEADBAND + "");
        this.tv_yaw_pg_deadzone.setText(BlePtzParasConstant.SET_YAW_OF_PTZ_FOLLOW_DEADBAND + "");
        this.tv_roll_pg_deadzone.setText(BlePtzParasConstant.SET_ROLL_OF_PTZ_FOLLOW_DEADBAND + "");
        int recProgress = BlePtzParasConstant.SET_ROLL_OF_PTZ_ATTITUDE_ANGLE_FOR_FINE_TUNING;
        this.roll_axle_num_tv.setText(recProgress + "");
        this.seekbar_roll_axle.setProgress(calculatePrgs(recProgress, true));
        if (BlePtzParasConstant.GET_PTZ_FN_OPTION == 0) {
            this.iv_fn_follow_hand.setVisibility(0);
            this.iv_fn_lock_mode.setVisibility(8);
            this.iv_fn_flash.setVisibility(8);
            this.iv_fn_white_balance.setVisibility(8);
            this.iv_fn_wireless_charging.setVisibility(8);
            return;
        }
        if (BlePtzParasConstant.GET_PTZ_FN_OPTION == 1) {
            this.iv_fn_follow_hand.setVisibility(8);
            this.iv_fn_lock_mode.setVisibility(8);
            this.iv_fn_flash.setVisibility(0);
            this.iv_fn_white_balance.setVisibility(8);
            this.iv_fn_wireless_charging.setVisibility(8);
            return;
        }
        if (BlePtzParasConstant.GET_PTZ_FN_OPTION == 2) {
            this.iv_fn_follow_hand.setVisibility(8);
            this.iv_fn_lock_mode.setVisibility(8);
            this.iv_fn_flash.setVisibility(8);
            this.iv_fn_white_balance.setVisibility(0);
            this.iv_fn_wireless_charging.setVisibility(8);
            return;
        }
        if (BlePtzParasConstant.GET_PTZ_FN_OPTION == 3) {
            this.iv_fn_follow_hand.setVisibility(8);
            this.iv_fn_lock_mode.setVisibility(8);
            this.iv_fn_flash.setVisibility(8);
            this.iv_fn_white_balance.setVisibility(8);
            this.iv_fn_wireless_charging.setVisibility(0);
            return;
        }
        if (BlePtzParasConstant.GET_PTZ_FN_OPTION == 4) {
            this.iv_fn_follow_hand.setVisibility(8);
            this.iv_fn_lock_mode.setVisibility(0);
            this.iv_fn_flash.setVisibility(8);
            this.iv_fn_white_balance.setVisibility(8);
            this.iv_fn_wireless_charging.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int calculatePrgs(int progress, boolean isReceive) {
        if (isReceive) {
            if (progress == -100) {
                return 0;
            }
            if (progress > -100 && progress < 0) {
                int resultProgress = (progress / 2) + 50;
                return resultProgress;
            }
            if (progress == 0) {
                return 50;
            }
            if (progress <= 0) {
                return 0;
            }
            int resultProgress2 = (progress / 2) + 50;
            return resultProgress2;
        }
        if (progress < 50) {
            if (progress > 0 && progress < 50) {
                int resultProgress3 = (progress - 50) * 2;
                return resultProgress3;
            }
            if (progress != 0) {
                return 0;
            }
            return -100;
        }
        if (progress == 50 || progress <= 50) {
            return 0;
        }
        int resultProgress4 = (progress - 50) * 2;
        return resultProgress4;
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Log.e("AdvancedSetPTZ", "onDestroyView: ptz fragment onDestroyView");
        ButterKnife.unbind(this);
    }

    @Override // com.freevisiontech.fvmobile.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Log.e("AdvancedSetPTZ", "onDestroyView: ptz fragment onDestroy");
        EventBusUtil.unregister(this);
        ButterKnife.unbind(this);
    }

    @OnClick({2131756029})
    public void onViewClicked() {
        if (getConnectedDevice() == null) {
            this.controlDefaultCamDialog.show();
        } else {
            startActivity(new Intent("android.media.action.STILL_IMAGE_CAMERA"));
        }
    }

    private BluetoothDevice getConnectedDevice() {
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        try {
            Method method = BluetoothAdapter.class.getDeclaredMethod("getConnectionState", (Class[]) null);
            method.setAccessible(true);
            int state = ((Integer) method.invoke(adapter, (Object[]) null)).intValue();
            if (state == 2) {
                Set<BluetoothDevice> devices = adapter.getBondedDevices();
                for (BluetoothDevice device : devices) {
                    Method isConnectedMethod = BluetoothDevice.class.getDeclaredMethod("isConnected", (Class[]) null);
                    isConnectedMethod.setAccessible(true);
                    boolean isConnected = ((Boolean) isConnectedMethod.invoke(device, (Object[]) null)).booleanValue();
                    if (isConnected) {
                        String ptzType = device.getName().substring(6, 7);
                        if (!ptzType.equals("S") || CameraUtils.getCurrentPageIndex() != 1) {
                            if (!ptzType.equals("X") || CameraUtils.getCurrentPageIndex() != 2) {
                                if (ptzType.equals("M")) {
                                    String tempType = device.getName().substring(6, 11);
                                    if (tempType.equals("M Pro")) {
                                        return device;
                                    }
                                } else if (CameraUtils.getCurrentPageIndex() == 0) {
                                    return device;
                                }
                            } else {
                                return device;
                            }
                        } else {
                            return device;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
