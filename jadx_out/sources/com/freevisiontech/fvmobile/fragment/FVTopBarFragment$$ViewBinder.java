package com.freevisiontech.fvmobile.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.fragment.FVTopBarFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FVTopBarFragment$$ViewBinder<T extends FVTopBarFragment> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755796, "field 'btnBack'");
        target.btnBack = (ImageView) finder.castView(view, 2131755796, "field 'btnBack'");
        View view2 = (View) finder.findRequiredView(source, 2131755808, "field 'rlBack'");
        target.rlBack = (RelativeLayout) finder.castView(view2, 2131755808, "field 'rlBack'");
        View view3 = (View) finder.findRequiredView(source, 2131755216, "field 'btnCamera'");
        target.btnCamera = (ImageView) finder.castView(view3, 2131755216, "field 'btnCamera'");
        View view4 = (View) finder.findRequiredView(source, 2131755798, "field 'btnCameraStatus'");
        target.btnCameraStatus = (ImageView) finder.castView(view4, 2131755798, "field 'btnCameraStatus'");
        View view5 = (View) finder.findRequiredView(source, 2131755797, "field 'rlCamera'");
        target.rlCamera = (RelativeLayout) finder.castView(view5, 2131755797, "field 'rlCamera'");
        View view6 = (View) finder.findRequiredView(source, 2131755800, "field 'btnVilta'");
        target.btnVilta = (ImageView) finder.castView(view6, 2131755800, "field 'btnVilta'");
        View view7 = (View) finder.findRequiredView(source, 2131755801, "field 'btnViltaStatus'");
        target.btnViltaStatus = (ImageView) finder.castView(view7, 2131755801, "field 'btnViltaStatus'");
        View view8 = (View) finder.findRequiredView(source, 2131755799, "field 'rlVilta'");
        target.rlVilta = (RelativeLayout) finder.castView(view8, 2131755799, "field 'rlVilta'");
        View view9 = (View) finder.findRequiredView(source, 2131755282, "field 'btnSetting'");
        target.btnSetting = (ImageView) finder.castView(view9, 2131755282, "field 'btnSetting'");
        View view10 = (View) finder.findRequiredView(source, 2131755806, "field 'rlSetting'");
        target.rlSetting = (RelativeLayout) finder.castView(view10, 2131755806, "field 'rlSetting'");
        View view11 = (View) finder.findRequiredView(source, 2131755795, "field 'llRoot'");
        target.llRoot = (RelativeLayout) finder.castView(view11, 2131755795, "field 'llRoot'");
        View view12 = (View) finder.findRequiredView(source, 2131755817, "field 'tv_ptz_battery_remain'");
        target.tv_ptz_battery_remain = (TextView) finder.castView(view12, 2131755817, "field 'tv_ptz_battery_remain'");
        View view13 = (View) finder.findRequiredView(source, 2131755816, "field 'icon_ptz_battery'");
        target.icon_ptz_battery = (ImageView) finder.castView(view13, 2131755816, "field 'icon_ptz_battery'");
        View view14 = (View) finder.findRequiredView(source, 2131755814, "field 'rl_ptz_battery'");
        target.rl_ptz_battery = (RelativeLayout) finder.castView(view14, 2131755814, "field 'rl_ptz_battery'");
        View view15 = (View) finder.findRequiredView(source, 2131755802, "field 'rl_battery'");
        target.rl_battery = (RelativeLayout) finder.castView(view15, 2131755802, "field 'rl_battery'");
        View view16 = (View) finder.findRequiredView(source, 2131755813, "field 'tv_phone_battery_remain'");
        target.tv_phone_battery_remain = (TextView) finder.castView(view16, 2131755813, "field 'tv_phone_battery_remain'");
        View view17 = (View) finder.findRequiredView(source, 2131755812, "field 'icon_phone_battery'");
        target.icon_phone_battery = (ImageView) finder.castView(view17, 2131755812, "field 'icon_phone_battery'");
        View view18 = (View) finder.findRequiredView(source, 2131755805, "field 'btn_bg_color_yellow'");
        target.btn_bg_color_yellow = (LinearLayout) finder.castView(view18, 2131755805, "field 'btn_bg_color_yellow'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.btnBack = null;
        target.rlBack = null;
        target.btnCamera = null;
        target.btnCameraStatus = null;
        target.rlCamera = null;
        target.btnVilta = null;
        target.btnViltaStatus = null;
        target.rlVilta = null;
        target.btnSetting = null;
        target.rlSetting = null;
        target.llRoot = null;
        target.tv_ptz_battery_remain = null;
        target.icon_ptz_battery = null;
        target.rl_ptz_battery = null;
        target.rl_battery = null;
        target.tv_phone_battery_remain = null;
        target.icon_phone_battery = null;
        target.btn_bg_color_yellow = null;
    }
}
