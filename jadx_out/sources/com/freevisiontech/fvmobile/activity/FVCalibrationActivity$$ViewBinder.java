package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVCalibrationActivity;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationActivity$$ViewBinder<T extends FVCalibrationActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'btnBack'");
        target.btnBack = (ImageView) finder.castView(view, 2131755249, "field 'btnBack'");
        View view2 = (View) finder.findRequiredView(source, 2131756127, "field 'centerTitle'");
        target.centerTitle = (TextView) finder.castView(view2, 2131756127, "field 'centerTitle'");
        View view3 = (View) finder.findRequiredView(source, 2131755268, "field 'btnNext'");
        target.btnNext = (Button) finder.castView(view3, 2131755268, "field 'btnNext'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.btnBack = null;
        target.centerTitle = null;
        target.btnNext = null;
    }
}
