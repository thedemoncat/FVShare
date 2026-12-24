package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVCalibrationActivity4;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationActivity4$$ViewBinder<T extends FVCalibrationActivity4> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'btnBack'");
        target.btnBack = (ImageView) finder.castView(view, 2131755249, "field 'btnBack'");
        View view2 = (View) finder.findRequiredView(source, 2131756127, "field 'centerTitle'");
        target.centerTitle = (TextView) finder.castView(view2, 2131756127, "field 'centerTitle'");
        View view3 = (View) finder.findRequiredView(source, 2131755269, "field 'iconGuide'");
        target.iconGuide = (ImageView) finder.castView(view3, 2131755269, "field 'iconGuide'");
        View view4 = (View) finder.findRequiredView(source, 2131755273, "field 'iconGuide2'");
        target.iconGuide2 = (ImageView) finder.castView(view4, 2131755273, "field 'iconGuide2'");
        View view5 = (View) finder.findRequiredView(source, 2131755271, "field 'tvDescription'");
        target.tvDescription = (TextView) finder.castView(view5, 2131755271, "field 'tvDescription'");
        View view6 = (View) finder.findRequiredView(source, 2131755274, "field 'tvDescription2'");
        target.tvDescription2 = (TextView) finder.castView(view6, 2131755274, "field 'tvDescription2'");
        View view7 = (View) finder.findRequiredView(source, 2131755275, "field 'rlMsg2'");
        target.rlMsg2 = (RelativeLayout) finder.castView(view7, 2131755275, "field 'rlMsg2'");
        View view8 = (View) finder.findRequiredView(source, 2131755268, "field 'btnNext'");
        target.btnNext = (Button) finder.castView(view8, 2131755268, "field 'btnNext'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.btnBack = null;
        target.centerTitle = null;
        target.iconGuide = null;
        target.iconGuide2 = null;
        target.tvDescription = null;
        target.tvDescription2 = null;
        target.rlMsg2 = null;
        target.btnNext = null;
    }
}
