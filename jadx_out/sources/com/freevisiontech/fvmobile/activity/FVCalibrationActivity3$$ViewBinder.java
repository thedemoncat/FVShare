package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVCalibrationActivity3;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationActivity3$$ViewBinder<T extends FVCalibrationActivity3> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'btnBack'");
        target.btnBack = (ImageView) finder.castView(view, 2131755249, "field 'btnBack'");
        View view2 = (View) finder.findRequiredView(source, 2131756127, "field 'centerTitle'");
        target.centerTitle = (TextView) finder.castView(view2, 2131756127, "field 'centerTitle'");
        View view3 = (View) finder.findRequiredView(source, 2131755272, "field 'progressBar'");
        target.progressBar = (ProgressBar) finder.castView(view3, 2131755272, "field 'progressBar'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.btnBack = null;
        target.centerTitle = null;
        target.progressBar = null;
    }
}
