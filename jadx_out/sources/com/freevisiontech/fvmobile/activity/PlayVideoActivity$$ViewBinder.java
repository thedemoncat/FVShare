package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.PlayVideoActivity;

/* JADX INFO: loaded from: classes33.dex */
public class PlayVideoActivity$$ViewBinder<T extends PlayVideoActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'img_back'");
        target.img_back = (ImageView) finder.castView(view, 2131755249, "field 'img_back'");
        View view2 = (View) finder.findRequiredView(source, 2131756129, "field 'img_right'");
        target.img_right = (ImageView) finder.castView(view2, 2131756129, "field 'img_right'");
        View view3 = (View) finder.findRequiredView(source, 2131755374, "field 'text_main_delete'");
        target.text_main_delete = (ImageButton) finder.castView(view3, 2131755374, "field 'text_main_delete'");
        View view4 = (View) finder.findRequiredView(source, 2131755243, "field 'text_main_share'");
        target.text_main_share = (ImageButton) finder.castView(view4, 2131755243, "field 'text_main_share'");
        View view5 = (View) finder.findRequiredView(source, 2131756084, "field 'text_main_chuangzuo'");
        target.text_main_chuangzuo = (ImageButton) finder.castView(view5, 2131756084, "field 'text_main_chuangzuo'");
        View view6 = (View) finder.findRequiredView(source, 2131756126, "field 'act_look_photo_title'");
        target.act_look_photo_title = (RelativeLayout) finder.castView(view6, 2131756126, "field 'act_look_photo_title'");
        View view7 = (View) finder.findRequiredView(source, 2131756083, "field 'act_layout_file_buttom'");
        target.act_layout_file_buttom = (LinearLayout) finder.castView(view7, 2131756083, "field 'act_layout_file_buttom'");
        View view8 = (View) finder.findRequiredView(source, 2131756127, "field 'tv_center_title'");
        target.tv_center_title = (TextView) finder.castView(view8, 2131756127, "field 'tv_center_title'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.img_back = null;
        target.img_right = null;
        target.text_main_delete = null;
        target.text_main_share = null;
        target.text_main_chuangzuo = null;
        target.act_look_photo_title = null;
        target.act_layout_file_buttom = null;
        target.tv_center_title = null;
    }
}
