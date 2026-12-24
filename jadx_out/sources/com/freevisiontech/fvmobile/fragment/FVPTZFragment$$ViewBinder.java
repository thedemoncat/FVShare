package com.freevisiontech.fvmobile.fragment;

import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.fragment.FVPTZFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FVPTZFragment$$ViewBinder<T extends FVPTZFragment> implements ButterKnife.ViewBinder<T> {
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
        View view5 = (View) finder.findRequiredView(source, 2131755786, "field 'rl_content_scaning'");
        target.rl_content_scaning = (RelativeLayout) finder.castView(view5, 2131755786, "field 'rl_content_scaning'");
        View view6 = (View) finder.findRequiredView(source, 2131755789, "field 'tv_back'");
        target.tv_back = (TextView) finder.castView(view6, 2131755789, "field 'tv_back'");
        View view7 = (View) finder.findRequiredView(source, 2131755790, "field 'tv_enter_camera'");
        target.tv_enter_camera = (TextView) finder.castView(view7, 2131755790, "field 'tv_enter_camera'");
        View view8 = (View) finder.findRequiredView(source, 2131755793, "field 'iv_refresh_ble'");
        target.iv_refresh_ble = (ImageView) finder.castView(view8, 2131755793, "field 'iv_refresh_ble'");
        View view9 = (View) finder.findRequiredView(source, 2131755612, "field 'deviceLv'");
        target.deviceLv = (ListView) finder.castView(view9, 2131755612, "field 'deviceLv'");
        View view10 = (View) finder.findRequiredView(source, 2131756261, "field 'tv_ptz_type_name'");
        target.tv_ptz_type_name = (TextView) finder.castView(view10, 2131756261, "field 'tv_ptz_type_name'");
        View view11 = (View) finder.findRequiredView(source, 2131756212, "field 'iv_ptz_title'");
        target.iv_ptz_title = (ImageView) finder.castView(view11, 2131756212, "field 'iv_ptz_title'");
        View view12 = (View) finder.findRequiredView(source, 2131756263, "field 'img_ptz_scan'");
        target.img_ptz_scan = (ImageView) finder.castView(view12, 2131756263, "field 'img_ptz_scan'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.img_back = null;
        target.tv_center_title = null;
        target.tv_right = null;
        target.img_right = null;
        target.rl_content_scaning = null;
        target.tv_back = null;
        target.tv_enter_camera = null;
        target.iv_refresh_ble = null;
        target.deviceLv = null;
        target.tv_ptz_type_name = null;
        target.iv_ptz_title = null;
        target.img_ptz_scan = null;
    }
}
