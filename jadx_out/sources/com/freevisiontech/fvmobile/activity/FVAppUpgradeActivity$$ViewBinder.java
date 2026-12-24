package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVAppUpgradeActivity;

/* JADX INFO: loaded from: classes33.dex */
public class FVAppUpgradeActivity$$ViewBinder<T extends FVAppUpgradeActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755238, "field 'tv_confirm_upgrade'");
        target.tv_confirm_upgrade = (TextView) finder.castView(view, 2131755238, "field 'tv_confirm_upgrade'");
        View view2 = (View) finder.findRequiredView(source, 2131755237, "field 'tv_cancel_upgrade'");
        target.tv_cancel_upgrade = (TextView) finder.castView(view2, 2131755237, "field 'tv_cancel_upgrade'");
        View view3 = (View) finder.findRequiredView(source, 2131755225, "field 'tv_upgrade_desc1'");
        target.tv_upgrade_desc1 = (TextView) finder.castView(view3, 2131755225, "field 'tv_upgrade_desc1'");
        View view4 = (View) finder.findRequiredView(source, 2131755226, "field 'tv_upgrade_desc2'");
        target.tv_upgrade_desc2 = (TextView) finder.castView(view4, 2131755226, "field 'tv_upgrade_desc2'");
        View view5 = (View) finder.findRequiredView(source, 2131755227, "field 'tv_upgrade_desc3'");
        target.tv_upgrade_desc3 = (TextView) finder.castView(view5, 2131755227, "field 'tv_upgrade_desc3'");
        View view6 = (View) finder.findRequiredView(source, 2131755228, "field 'tv_upgrade_desc4'");
        target.tv_upgrade_desc4 = (TextView) finder.castView(view6, 2131755228, "field 'tv_upgrade_desc4'");
        View view7 = (View) finder.findRequiredView(source, 2131755229, "field 'tv_upgrade_desc5'");
        target.tv_upgrade_desc5 = (TextView) finder.castView(view7, 2131755229, "field 'tv_upgrade_desc5'");
        View view8 = (View) finder.findRequiredView(source, 2131755230, "field 'tv_upgrade_desc6'");
        target.tv_upgrade_desc6 = (TextView) finder.castView(view8, 2131755230, "field 'tv_upgrade_desc6'");
        View view9 = (View) finder.findRequiredView(source, 2131755224, "field 'll_upgrade_point'");
        target.ll_upgrade_point = (LinearLayout) finder.castView(view9, 2131755224, "field 'll_upgrade_point'");
        View view10 = (View) finder.findRequiredView(source, 2131755236, "field 'll_upgrade'");
        target.ll_upgrade = (LinearLayout) finder.castView(view10, 2131755236, "field 'll_upgrade'");
        View view11 = (View) finder.findRequiredView(source, 2131755235, "field 'view_line'");
        target.view_line = view11;
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.tv_confirm_upgrade = null;
        target.tv_cancel_upgrade = null;
        target.tv_upgrade_desc1 = null;
        target.tv_upgrade_desc2 = null;
        target.tv_upgrade_desc3 = null;
        target.tv_upgrade_desc4 = null;
        target.tv_upgrade_desc5 = null;
        target.tv_upgrade_desc6 = null;
        target.ll_upgrade_point = null;
        target.ll_upgrade = null;
        target.view_line = null;
    }
}
