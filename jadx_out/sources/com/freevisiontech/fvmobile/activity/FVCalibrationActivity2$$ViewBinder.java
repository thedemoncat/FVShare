package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVCalibrationActivity2;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationActivity2$$ViewBinder<T extends FVCalibrationActivity2> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'btnBack'");
        target.btnBack = (ImageView) finder.castView(view, 2131755249, "field 'btnBack'");
        View view2 = (View) finder.findRequiredView(source, 2131756127, "field 'centerTitle'");
        target.centerTitle = (TextView) finder.castView(view2, 2131756127, "field 'centerTitle'");
        View view3 = (View) finder.findRequiredView(source, 2131755268, "field 'btnNext'");
        target.btnNext = (Button) finder.castView(view3, 2131755268, "field 'btnNext'");
        View view4 = (View) finder.findRequiredView(source, 2131755269, "field 'icon_guide'");
        target.icon_guide = (ImageView) finder.castView(view4, 2131755269, "field 'icon_guide'");
        View view5 = (View) finder.findRequiredView(source, 2131755270, "field 'text_guide_tv'");
        target.text_guide_tv = (TextView) finder.castView(view5, 2131755270, "field 'text_guide_tv'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.btnBack = null;
        target.centerTitle = null;
        target.btnNext = null;
        target.icon_guide = null;
        target.text_guide_tv = null;
    }
}
