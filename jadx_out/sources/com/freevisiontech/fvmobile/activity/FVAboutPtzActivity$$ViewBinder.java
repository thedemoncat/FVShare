package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVAboutPtzActivity;

/* JADX INFO: loaded from: classes33.dex */
public class FVAboutPtzActivity$$ViewBinder<T extends FVAboutPtzActivity> implements ButterKnife.ViewBinder<T> {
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
        View view5 = (View) finder.findRequiredView(source, 2131755205, "field 'textImuBootstrapProgram'");
        target.textImuBootstrapProgram = (TextView) finder.castView(view5, 2131755205, "field 'textImuBootstrapProgram'");
        View view6 = (View) finder.findRequiredView(source, 2131755206, "field 'textImuHardwareVersion'");
        target.textImuHardwareVersion = (TextView) finder.castView(view6, 2131755206, "field 'textImuHardwareVersion'");
        View view7 = (View) finder.findRequiredView(source, 2131755207, "field 'textImuFirmwareVersion'");
        target.textImuFirmwareVersion = (TextView) finder.castView(view7, 2131755207, "field 'textImuFirmwareVersion'");
        View view8 = (View) finder.findRequiredView(source, 2131755209, "field 'textImuFirmwareUpgrade'");
        target.textImuFirmwareUpgrade = (TextView) finder.castView(view8, 2131755209, "field 'textImuFirmwareUpgrade'");
        View view9 = (View) finder.findRequiredView(source, 2131755210, "field 'textGmuBootstrapProgram'");
        target.textGmuBootstrapProgram = (TextView) finder.castView(view9, 2131755210, "field 'textGmuBootstrapProgram'");
        View view10 = (View) finder.findRequiredView(source, 2131755211, "field 'textGmuHardwareVersion'");
        target.textGmuHardwareVersion = (TextView) finder.castView(view10, 2131755211, "field 'textGmuHardwareVersion'");
        View view11 = (View) finder.findRequiredView(source, 2131755212, "field 'textGmuFirmwareVersion'");
        target.textGmuFirmwareVersion = (TextView) finder.castView(view11, 2131755212, "field 'textGmuFirmwareVersion'");
        View view12 = (View) finder.findRequiredView(source, 2131755213, "field 'textGmuFirmwareUpgrade'");
        target.textGmuFirmwareUpgrade = (TextView) finder.castView(view12, 2131755213, "field 'textGmuFirmwareUpgrade'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.img_back = null;
        target.tv_center_title = null;
        target.tv_right = null;
        target.img_right = null;
        target.textImuBootstrapProgram = null;
        target.textImuHardwareVersion = null;
        target.textImuFirmwareVersion = null;
        target.textImuFirmwareUpgrade = null;
        target.textGmuBootstrapProgram = null;
        target.textGmuHardwareVersion = null;
        target.textGmuFirmwareVersion = null;
        target.textGmuFirmwareUpgrade = null;
    }
}
