package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVAdvancedSettingAvtivity;

/* JADX INFO: loaded from: classes33.dex */
public class FVAdvancedSettingAvtivity$$ViewBinder<T extends FVAdvancedSettingAvtivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'img_back'");
        target.img_back = (ImageView) finder.castView(view, 2131755249, "field 'img_back'");
        View view2 = (View) finder.findRequiredView(source, 2131756127, "field 'tv_center_title'");
        target.tv_center_title = (TextView) finder.castView(view2, 2131756127, "field 'tv_center_title'");
        View view3 = (View) finder.findRequiredView(source, 2131756128, "field 'tv_right'");
        target.tv_right = (TextView) finder.castView(view3, 2131756128, "field 'tv_right'");
        View view4 = (View) finder.findRequiredView(source, 2131756129, "field 'img_right'");
        target.img_right = (ImageView) finder.castView(view4, 2131756129, "field 'img_right'");
        View view5 = (View) finder.findRequiredView(source, 2131755215, "field 'rg_bottom_layout'");
        target.rg_bottom_layout = (RadioGroup) finder.castView(view5, 2131755215, "field 'rg_bottom_layout'");
        View view6 = (View) finder.findRequiredView(source, 2131755216, "field 'btn_camera'");
        target.btn_camera = (RadioButton) finder.castView(view6, 2131755216, "field 'btn_camera'");
        View view7 = (View) finder.findRequiredView(source, 2131755217, "field 'btn_ptz'");
        target.btn_ptz = (RadioButton) finder.castView(view7, 2131755217, "field 'btn_ptz'");
        View view8 = (View) finder.findRequiredView(source, 2131755218, "field 'btn_rocker'");
        target.btn_rocker = (RadioButton) finder.castView(view8, 2131755218, "field 'btn_rocker'");
        View view9 = (View) finder.findRequiredView(source, 2131755219, "field 'btn_info'");
        target.btn_info = (RadioButton) finder.castView(view9, 2131755219, "field 'btn_info'");
        View view10 = (View) finder.findRequiredView(source, 2131755220, "field 'fl_main'");
        target.fl_main = (FrameLayout) finder.castView(view10, 2131755220, "field 'fl_main'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.img_back = null;
        target.tv_center_title = null;
        target.tv_right = null;
        target.img_right = null;
        target.rg_bottom_layout = null;
        target.btn_camera = null;
        target.btn_ptz = null;
        target.btn_rocker = null;
        target.btn_info = null;
        target.fl_main = null;
    }
}
