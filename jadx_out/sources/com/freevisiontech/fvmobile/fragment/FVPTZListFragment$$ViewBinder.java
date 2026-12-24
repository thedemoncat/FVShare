package com.freevisiontech.fvmobile.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.fragment.FVPTZListFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FVPTZListFragment$$ViewBinder<T extends FVPTZListFragment> implements ButterKnife.ViewBinder<T> {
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
        View view5 = (View) finder.findRequiredView(source, 2131756212, "field 'iv_ptz_title'");
        target.iv_ptz_title = (ImageView) finder.castView(view5, 2131756212, "field 'iv_ptz_title'");
        View view6 = (View) finder.findRequiredView(source, 2131756193, "field 'indicator_0'");
        target.indicator_0 = (ImageView) finder.castView(view6, 2131756193, "field 'indicator_0'");
        View view7 = (View) finder.findRequiredView(source, 2131756194, "field 'indicator_1'");
        target.indicator_1 = (ImageView) finder.castView(view7, 2131756194, "field 'indicator_1'");
        View view8 = (View) finder.findRequiredView(source, 2131756195, "field 'indicator_2'");
        target.indicator_2 = (ImageView) finder.castView(view8, 2131756195, "field 'indicator_2'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.img_back = null;
        target.tv_center_title = null;
        target.tv_right = null;
        target.img_right = null;
        target.iv_ptz_title = null;
        target.indicator_0 = null;
        target.indicator_1 = null;
        target.indicator_2 = null;
    }
}
