package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVTeachingVideoSActivity;

/* JADX INFO: loaded from: classes33.dex */
public class FVTeachingVideoSActivity$$ViewBinder<T extends FVTeachingVideoSActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'imgBack'");
        target.imgBack = (ImageView) finder.castView(view, 2131755249, "field 'imgBack'");
        View view2 = (View) finder.findRequiredView(source, 2131756127, "field 'tvCenterTitle'");
        target.tvCenterTitle = (TextView) finder.castView(view2, 2131756127, "field 'tvCenterTitle'");
        View view3 = (View) finder.findRequiredView(source, 2131756128, "field 'tvRight'");
        target.tvRight = (TextView) finder.castView(view3, 2131756128, "field 'tvRight'");
        View view4 = (View) finder.findRequiredView(source, 2131756129, "field 'imgRight'");
        target.imgRight = (ImageView) finder.castView(view4, 2131756129, "field 'imgRight'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.imgBack = null;
        target.tvCenterTitle = null;
        target.tvRight = null;
        target.imgRight = null;
    }
}
