package com.freevisiontech.fvmobile.fragment;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.fragment.FVAdvancedSetInfoFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FVAdvancedSetInfoFragment$$ViewBinder<T extends FVAdvancedSetInfoFragment> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755953, "field 'rl_battery_info'");
        target.rl_battery_info = (RelativeLayout) finder.castView(view, 2131755953, "field 'rl_battery_info'");
        View view2 = (View) finder.findRequiredView(source, 2131755955, "field 'rl_about_ptz'");
        target.rl_about_ptz = (RelativeLayout) finder.castView(view2, 2131755955, "field 'rl_about_ptz'");
        View view3 = (View) finder.findRequiredView(source, 2131755961, "field 'rl_about_app'");
        target.rl_about_app = (RelativeLayout) finder.castView(view3, 2131755961, "field 'rl_about_app'");
        View view4 = (View) finder.findRequiredView(source, 2131755963, "field 'rl_live'");
        target.rl_live = (RelativeLayout) finder.castView(view4, 2131755963, "field 'rl_live'");
        View view5 = (View) finder.findRequiredView(source, 2131755957, "field 'rl_help'");
        target.rl_help = (RelativeLayout) finder.castView(view5, 2131755957, "field 'rl_help'");
        View view6 = (View) finder.findRequiredView(source, 2131755959, "field 'rl_teach_video'");
        target.rl_teach_video = (RelativeLayout) finder.castView(view6, 2131755959, "field 'rl_teach_video'");
        View view7 = (View) finder.findRequiredView(source, 2131755203, "field 'scrollview'");
        target.scrollview = (ScrollView) finder.castView(view7, 2131755203, "field 'scrollview'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.rl_battery_info = null;
        target.rl_about_ptz = null;
        target.rl_about_app = null;
        target.rl_live = null;
        target.rl_help = null;
        target.rl_teach_video = null;
        target.scrollview = null;
    }
}
