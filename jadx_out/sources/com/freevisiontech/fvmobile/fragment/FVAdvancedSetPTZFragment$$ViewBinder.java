package com.freevisiontech.fvmobile.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.internal.DebouncingOnClickListener;
import com.alanapi.switchbutton.SwitchButton;
import com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FVAdvancedSetPTZFragment$$ViewBinder<T extends FVAdvancedSetPTZFragment> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755990, "field 'seekbar_pitch_deadzone'");
        target.seekbar_pitch_deadzone = (SeekBar) finder.castView(view, 2131755990, "field 'seekbar_pitch_deadzone'");
        View view2 = (View) finder.findRequiredView(source, 2131755994, "field 'seekbar_yaw_deadzone'");
        target.seekbar_yaw_deadzone = (SeekBar) finder.castView(view2, 2131755994, "field 'seekbar_yaw_deadzone'");
        View view3 = (View) finder.findRequiredView(source, 2131755998, "field 'seekbar_roll_deadzone'");
        target.seekbar_roll_deadzone = (SeekBar) finder.castView(view3, 2131755998, "field 'seekbar_roll_deadzone'");
        View view4 = (View) finder.findRequiredView(source, 2131756010, "field 'phone_check'");
        target.phone_check = (RelativeLayout) finder.castView(view4, 2131756010, "field 'phone_check'");
        View view5 = (View) finder.findRequiredView(source, 2131756012, "field 'calibration'");
        target.calibration = (RelativeLayout) finder.castView(view5, 2131756012, "field 'calibration'");
        View view6 = (View) finder.findRequiredView(source, 2131755991, "field 'tv_pitch_pg_deadzone'");
        target.tv_pitch_pg_deadzone = (TextView) finder.castView(view6, 2131755991, "field 'tv_pitch_pg_deadzone'");
        View view7 = (View) finder.findRequiredView(source, 2131755995, "field 'tv_yaw_pg_deadzone'");
        target.tv_yaw_pg_deadzone = (TextView) finder.castView(view7, 2131755995, "field 'tv_yaw_pg_deadzone'");
        View view8 = (View) finder.findRequiredView(source, 2131755999, "field 'tv_roll_pg_deadzone'");
        target.tv_roll_pg_deadzone = (TextView) finder.castView(view8, 2131755999, "field 'tv_roll_pg_deadzone'");
        View view9 = (View) finder.findRequiredView(source, 2131755980, "field 'seekbar_pitch_speed'");
        target.seekbar_pitch_speed = (SeekBar) finder.castView(view9, 2131755980, "field 'seekbar_pitch_speed'");
        View view10 = (View) finder.findRequiredView(source, 2131755983, "field 'seekbar_yaw_speed'");
        target.seekbar_yaw_speed = (SeekBar) finder.castView(view10, 2131755983, "field 'seekbar_yaw_speed'");
        View view11 = (View) finder.findRequiredView(source, 2131755986, "field 'seekbar_roll_spped'");
        target.seekbar_roll_spped = (SeekBar) finder.castView(view11, 2131755986, "field 'seekbar_roll_spped'");
        View view12 = (View) finder.findRequiredView(source, 2131755981, "field 'tv_pitch_pg_speed'");
        target.tv_pitch_pg_speed = (TextView) finder.castView(view12, 2131755981, "field 'tv_pitch_pg_speed'");
        View view13 = (View) finder.findRequiredView(source, 2131755984, "field 'tv_yaw_pg_speed'");
        target.tv_yaw_pg_speed = (TextView) finder.castView(view13, 2131755984, "field 'tv_yaw_pg_speed'");
        View view14 = (View) finder.findRequiredView(source, 2131755987, "field 'tv_roll_pg_speed'");
        target.tv_roll_pg_speed = (TextView) finder.castView(view14, 2131755987, "field 'tv_roll_pg_speed'");
        View view15 = (View) finder.findRequiredView(source, 2131755965, "field 'll_no_connect_ptz'");
        target.ll_no_connect_ptz = (LinearLayout) finder.castView(view15, 2131755965, "field 'll_no_connect_ptz'");
        View view16 = (View) finder.findRequiredView(source, 2131755203, "field 'scrollview'");
        target.scrollview = (ScrollView) finder.castView(view16, 2131755203, "field 'scrollview'");
        View view17 = (View) finder.findRequiredView(source, 2131755966, "field 'll_connect_ptz'");
        target.ll_connect_ptz = (LinearLayout) finder.castView(view17, 2131755966, "field 'll_connect_ptz'");
        View view18 = (View) finder.findRequiredView(source, 2131755971, "field 'rl_walk_model'");
        target.rl_walk_model = (RelativeLayout) finder.castView(view18, 2131755971, "field 'rl_walk_model'");
        View view19 = (View) finder.findRequiredView(source, 2131755972, "field 'iv_walk_select'");
        target.iv_walk_select = (ImageView) finder.castView(view19, 2131755972, "field 'iv_walk_select'");
        View view20 = (View) finder.findRequiredView(source, 2131755973, "field 'rl_sport_model'");
        target.rl_sport_model = (RelativeLayout) finder.castView(view20, 2131755973, "field 'rl_sport_model'");
        View view21 = (View) finder.findRequiredView(source, 2131755974, "field 'iv_sport_select'");
        target.iv_sport_select = (ImageView) finder.castView(view21, 2131755974, "field 'iv_sport_select'");
        View view22 = (View) finder.findRequiredView(source, 2131755975, "field 'rl_custom_model'");
        target.rl_custom_model = (RelativeLayout) finder.castView(view22, 2131755975, "field 'rl_custom_model'");
        View view23 = (View) finder.findRequiredView(source, 2131755976, "field 'iv_custom_select'");
        target.iv_custom_select = (ImageView) finder.castView(view23, 2131755976, "field 'iv_custom_select'");
        View view24 = (View) finder.findRequiredView(source, 2131756004, "field 'rl_roll_model'");
        target.rl_roll_model = (RelativeLayout) finder.castView(view24, 2131756004, "field 'rl_roll_model'");
        View view25 = (View) finder.findRequiredView(source, 2131756005, "field 'iv_roll_select'");
        target.iv_roll_select = (ImageView) finder.castView(view25, 2131756005, "field 'iv_roll_select'");
        View view26 = (View) finder.findRequiredView(source, 2131756002, "field 'rl_exposure_model'");
        target.rl_exposure_model = (RelativeLayout) finder.castView(view26, 2131756002, "field 'rl_exposure_model'");
        View view27 = (View) finder.findRequiredView(source, 2131756003, "field 'iv_exposure_select'");
        target.iv_exposure_select = (ImageView) finder.castView(view27, 2131756003, "field 'iv_exposure_select'");
        View view28 = (View) finder.findRequiredView(source, 2131755978, "field 'rl_custom_isvisible'");
        target.rl_custom_isvisible = (RelativeLayout) finder.castView(view28, 2131755978, "field 'rl_custom_isvisible'");
        View view29 = (View) finder.findRequiredView(source, 2131756013, "field 'reset_to_default'");
        target.reset_to_default = (RelativeLayout) finder.castView(view29, 2131756013, "field 'reset_to_default'");
        View view30 = (View) finder.findRequiredView(source, 2131756011, "field 'switchButton'");
        target.switchButton = (SwitchButton) finder.castView(view30, 2131756011, "field 'switchButton'");
        View view31 = (View) finder.findRequiredView(source, 2131756000, "field 'layout_advance_dead_zone_what'");
        target.layout_advance_dead_zone_what = (TextView) finder.castView(view31, 2131756000, "field 'layout_advance_dead_zone_what'");
        View view32 = (View) finder.findRequiredView(source, 2131755988, "field 'layout_advance_follow_speed_what'");
        target.layout_advance_follow_speed_what = (TextView) finder.castView(view32, 2131755988, "field 'layout_advance_follow_speed_what'");
        View view33 = (View) finder.findRequiredView(source, 2131756001, "field 'long_click_mode_and_roll_mode_tv'");
        target.long_click_mode_and_roll_mode_tv = (TextView) finder.castView(view33, 2131756001, "field 'long_click_mode_and_roll_mode_tv'");
        View view34 = (View) finder.findRequiredView(source, 2131755969, "field 'seekbar_roll_axle'");
        target.seekbar_roll_axle = (SeekBar) finder.castView(view34, 2131755969, "field 'seekbar_roll_axle'");
        View view35 = (View) finder.findRequiredView(source, 2131755970, "field 'roll_axle_num_tv'");
        target.roll_axle_num_tv = (TextView) finder.castView(view35, 2131755970, "field 'roll_axle_num_tv'");
        View view36 = (View) finder.findRequiredView(source, 2131756007, "field 'long_press_mode_focus_rl'");
        target.long_press_mode_focus_rl = (LinearLayout) finder.castView(view36, 2131756007, "field 'long_press_mode_focus_rl'");
        View view37 = (View) finder.findRequiredView(source, 2131756009, "field 'long_press_mode_focus_switch'");
        target.long_press_mode_focus_switch = (SwitchButton) finder.castView(view37, 2131756009, "field 'long_press_mode_focus_switch'");
        View view38 = (View) finder.findRequiredView(source, 2131756006, "field 'long_press_mode_focus_divider'");
        target.long_press_mode_focus_divider = view38;
        View view39 = (View) finder.findRequiredView(source, 2131755977, "field 'custom_for_speed2_divider'");
        target.custom_for_speed2_divider = view39;
        View view40 = (View) finder.findRequiredView(source, 2131756026, "field 'wireless_charging_rl'");
        target.wireless_charging_rl = (RelativeLayout) finder.castView(view40, 2131756026, "field 'wireless_charging_rl'");
        View view41 = (View) finder.findRequiredView(source, 2131756027, "field 'switchButton_charging'");
        target.switchButton_charging = (com.kyleduo.switchbutton.SwitchButton) finder.castView(view41, 2131756027, "field 'switchButton_charging'");
        View view42 = (View) finder.findRequiredView(source, 2131756028, "field 'wireless_charging_tip'");
        target.wireless_charging_tip = (TextView) finder.castView(view42, 2131756028, "field 'wireless_charging_tip'");
        View view43 = (View) finder.findRequiredView(source, 2131756029, "field 'control_default_camera' and method 'onViewClicked'");
        target.control_default_camera = (RelativeLayout) finder.castView(view43, 2131756029, "field 'control_default_camera'");
        view43.setOnClickListener(new C07051(target));
        View view44 = (View) finder.findRequiredView(source, 2131756030, "field 'controlDefaultCameraDesc'");
        target.controlDefaultCameraDesc = (TextView) finder.castView(view44, 2131756030, "field 'controlDefaultCameraDesc'");
        View view45 = (View) finder.findRequiredView(source, 2131756014, "field 'fn_title_tv'");
        target.fn_title_tv = (TextView) finder.castView(view45, 2131756014, "field 'fn_title_tv'");
        View view46 = (View) finder.findRequiredView(source, 2131756015, "field 'fv_setting_rl'");
        target.fv_setting_rl = (RelativeLayout) finder.castView(view46, 2131756015, "field 'fv_setting_rl'");
        View view47 = (View) finder.findRequiredView(source, 2131756017, "field 'iv_fn_follow_hand'");
        target.iv_fn_follow_hand = (ImageView) finder.castView(view47, 2131756017, "field 'iv_fn_follow_hand'");
        View view48 = (View) finder.findRequiredView(source, 2131756016, "field 'rl_fn_follow_hand'");
        target.rl_fn_follow_hand = (RelativeLayout) finder.castView(view48, 2131756016, "field 'rl_fn_follow_hand'");
        View view49 = (View) finder.findRequiredView(source, 2131756021, "field 'iv_fn_flash'");
        target.iv_fn_flash = (ImageView) finder.castView(view49, 2131756021, "field 'iv_fn_flash'");
        View view50 = (View) finder.findRequiredView(source, 2131756020, "field 'rl_fn_flash'");
        target.rl_fn_flash = (RelativeLayout) finder.castView(view50, 2131756020, "field 'rl_fn_flash'");
        View view51 = (View) finder.findRequiredView(source, 2131756023, "field 'iv_fn_white_balance'");
        target.iv_fn_white_balance = (ImageView) finder.castView(view51, 2131756023, "field 'iv_fn_white_balance'");
        View view52 = (View) finder.findRequiredView(source, 2131756022, "field 'rl_fn_white_balance'");
        target.rl_fn_white_balance = (RelativeLayout) finder.castView(view52, 2131756022, "field 'rl_fn_white_balance'");
        View view53 = (View) finder.findRequiredView(source, 2131756025, "field 'iv_fn_wireless_charging'");
        target.iv_fn_wireless_charging = (ImageView) finder.castView(view53, 2131756025, "field 'iv_fn_wireless_charging'");
        View view54 = (View) finder.findRequiredView(source, 2131756024, "field 'rl_fn_wireless_charging'");
        target.rl_fn_wireless_charging = (RelativeLayout) finder.castView(view54, 2131756024, "field 'rl_fn_wireless_charging'");
        View view55 = (View) finder.findRequiredView(source, 2131756019, "field 'iv_fn_lock_mode'");
        target.iv_fn_lock_mode = (ImageView) finder.castView(view55, 2131756019, "field 'iv_fn_lock_mode'");
        View view56 = (View) finder.findRequiredView(source, 2131756018, "field 'rl_fn_lock_mode'");
        target.rl_fn_lock_mode = (RelativeLayout) finder.castView(view56, 2131756018, "field 'rl_fn_lock_mode'");
        View view57 = (View) finder.findRequiredView(source, 2131755967, "field 'roll_axle_rl'");
        target.roll_axle_rl = (RelativeLayout) finder.castView(view57, 2131755967, "field 'roll_axle_rl'");
        View view58 = (View) finder.findRequiredView(source, 2131755979, "field 'rl_pitch_spped'");
        target.rl_pitch_spped = (RelativeLayout) finder.castView(view58, 2131755979, "field 'rl_pitch_spped'");
        View view59 = (View) finder.findRequiredView(source, 2131755982, "field 'rl_yaw_speed'");
        target.rl_yaw_speed = (RelativeLayout) finder.castView(view59, 2131755982, "field 'rl_yaw_speed'");
        View view60 = (View) finder.findRequiredView(source, 2131755985, "field 'rl_roll_speed'");
        target.rl_roll_speed = (RelativeLayout) finder.castView(view60, 2131755985, "field 'rl_roll_speed'");
        View view61 = (View) finder.findRequiredView(source, 2131755937, "field 'rl_pitch_axis'");
        target.rl_pitch_axis = (RelativeLayout) finder.castView(view61, 2131755937, "field 'rl_pitch_axis'");
        View view62 = (View) finder.findRequiredView(source, 2131755992, "field 'rl_yall_axis'");
        target.rl_yall_axis = (RelativeLayout) finder.castView(view62, 2131755992, "field 'rl_yall_axis'");
        View view63 = (View) finder.findRequiredView(source, 2131755996, "field 'rl_roll_axis'");
        target.rl_roll_axis = (RelativeLayout) finder.castView(view63, 2131755996, "field 'rl_roll_axis'");
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetPTZFragment$$ViewBinder$1 */
    /* JADX INFO: compiled from: FVAdvancedSetPTZFragment$$ViewBinder.java */
    class C07051 extends DebouncingOnClickListener {
        final /* synthetic */ FVAdvancedSetPTZFragment val$target;

        C07051(FVAdvancedSetPTZFragment fVAdvancedSetPTZFragment) {
            this.val$target = fVAdvancedSetPTZFragment;
        }

        @Override // butterknife.internal.DebouncingOnClickListener
        public void doClick(View p0) {
            this.val$target.onViewClicked();
        }
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.seekbar_pitch_deadzone = null;
        target.seekbar_yaw_deadzone = null;
        target.seekbar_roll_deadzone = null;
        target.phone_check = null;
        target.calibration = null;
        target.tv_pitch_pg_deadzone = null;
        target.tv_yaw_pg_deadzone = null;
        target.tv_roll_pg_deadzone = null;
        target.seekbar_pitch_speed = null;
        target.seekbar_yaw_speed = null;
        target.seekbar_roll_spped = null;
        target.tv_pitch_pg_speed = null;
        target.tv_yaw_pg_speed = null;
        target.tv_roll_pg_speed = null;
        target.ll_no_connect_ptz = null;
        target.scrollview = null;
        target.ll_connect_ptz = null;
        target.rl_walk_model = null;
        target.iv_walk_select = null;
        target.rl_sport_model = null;
        target.iv_sport_select = null;
        target.rl_custom_model = null;
        target.iv_custom_select = null;
        target.rl_roll_model = null;
        target.iv_roll_select = null;
        target.rl_exposure_model = null;
        target.iv_exposure_select = null;
        target.rl_custom_isvisible = null;
        target.reset_to_default = null;
        target.switchButton = null;
        target.layout_advance_dead_zone_what = null;
        target.layout_advance_follow_speed_what = null;
        target.long_click_mode_and_roll_mode_tv = null;
        target.seekbar_roll_axle = null;
        target.roll_axle_num_tv = null;
        target.long_press_mode_focus_rl = null;
        target.long_press_mode_focus_switch = null;
        target.long_press_mode_focus_divider = null;
        target.custom_for_speed2_divider = null;
        target.wireless_charging_rl = null;
        target.switchButton_charging = null;
        target.wireless_charging_tip = null;
        target.control_default_camera = null;
        target.controlDefaultCameraDesc = null;
        target.fn_title_tv = null;
        target.fv_setting_rl = null;
        target.iv_fn_follow_hand = null;
        target.rl_fn_follow_hand = null;
        target.iv_fn_flash = null;
        target.rl_fn_flash = null;
        target.iv_fn_white_balance = null;
        target.rl_fn_white_balance = null;
        target.iv_fn_wireless_charging = null;
        target.rl_fn_wireless_charging = null;
        target.iv_fn_lock_mode = null;
        target.rl_fn_lock_mode = null;
        target.roll_axle_rl = null;
        target.rl_pitch_spped = null;
        target.rl_yaw_speed = null;
        target.rl_roll_speed = null;
        target.rl_pitch_axis = null;
        target.rl_yall_axis = null;
        target.rl_roll_axis = null;
    }
}
