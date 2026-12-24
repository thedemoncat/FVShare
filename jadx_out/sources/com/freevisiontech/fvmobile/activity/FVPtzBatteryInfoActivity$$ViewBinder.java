package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVPtzBatteryInfoActivity;

/* JADX INFO: loaded from: classes33.dex */
public class FVPtzBatteryInfoActivity$$ViewBinder<T extends FVPtzBatteryInfoActivity> implements ButterKnife.ViewBinder<T> {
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
        View view5 = (View) finder.findRequiredView(source, 2131755500, "field 'textDesignCapacity'");
        target.textDesignCapacity = (TextView) finder.castView(view5, 2131755500, "field 'textDesignCapacity'");
        View view6 = (View) finder.findRequiredView(source, 2131755502, "field 'textChargePercentage'");
        target.textChargePercentage = (TextView) finder.castView(view6, 2131755502, "field 'textChargePercentage'");
        View view7 = (View) finder.findRequiredView(source, 2131755505, "field 'textTemperature'");
        target.textTemperature = (TextView) finder.castView(view7, 2131755505, "field 'textTemperature'");
        View view8 = (View) finder.findRequiredView(source, 2131755504, "field 'textLifePercentage'");
        target.textLifePercentage = (TextView) finder.castView(view8, 2131755504, "field 'textLifePercentage'");
        View view9 = (View) finder.findRequiredView(source, 2131755501, "field 'textCurrentCapacity'");
        target.textCurrentCapacity = (TextView) finder.castView(view9, 2131755501, "field 'textCurrentCapacity'");
        View view10 = (View) finder.findRequiredView(source, 2131755506, "field 'textElectricCurrent'");
        target.textElectricCurrent = (TextView) finder.castView(view10, 2131755506, "field 'textElectricCurrent'");
        View view11 = (View) finder.findRequiredView(source, 2131755503, "field 'textNumDischarges'");
        target.textNumDischarges = (TextView) finder.castView(view11, 2131755503, "field 'textNumDischarges'");
        View view12 = (View) finder.findRequiredView(source, 2131755507, "field 'textVoltage'");
        target.textVoltage = (TextView) finder.castView(view12, 2131755507, "field 'textVoltage'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.img_back = null;
        target.tv_center_title = null;
        target.tv_right = null;
        target.img_right = null;
        target.textDesignCapacity = null;
        target.textChargePercentage = null;
        target.textTemperature = null;
        target.textLifePercentage = null;
        target.textCurrentCapacity = null;
        target.textElectricCurrent = null;
        target.textNumDischarges = null;
        target.textVoltage = null;
    }
}
