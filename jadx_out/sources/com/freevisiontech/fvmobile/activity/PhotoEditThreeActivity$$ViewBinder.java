package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.PhotoEditThreeActivity;
import jp.p006co.cyberagent.android.gpuimage.GPUImageView;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoEditThreeActivity$$ViewBinder<T extends PhotoEditThreeActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755378, "field 'act_photo_edit_imageview'");
        target.act_photo_edit_imageview = (GPUImageView) finder.castView(view, 2131755378, "field 'act_photo_edit_imageview'");
        View view2 = (View) finder.findRequiredView(source, 2131755384, "field 'act_photo_edit_jiazai'");
        target.act_photo_edit_jiazai = (TextView) finder.castView(view2, 2131755384, "field 'act_photo_edit_jiazai'");
        View view3 = (View) finder.findRequiredView(source, 2131755479, "field 'act_edit_buttom_tiaojie_layout'");
        target.act_edit_buttom_tiaojie_layout = (LinearLayout) finder.castView(view3, 2131755479, "field 'act_edit_buttom_tiaojie_layout'");
        View view4 = (View) finder.findRequiredView(source, 2131755483, "field 'act_edit_buttom_tiaojie_dismiss'");
        target.act_edit_buttom_tiaojie_dismiss = (ImageView) finder.castView(view4, 2131755483, "field 'act_edit_buttom_tiaojie_dismiss'");
        View view5 = (View) finder.findRequiredView(source, 2131755496, "field 'edit_tiaojie_seekbar_bili'");
        target.edit_tiaojie_seekbar_bili = (TextView) finder.castView(view5, 2131755496, "field 'edit_tiaojie_seekbar_bili'");
        View view6 = (View) finder.findRequiredView(source, 2131755480, "field 'id_edit_buttom_tiaojie_duibi'");
        target.id_edit_buttom_tiaojie_duibi = (RadioButton) finder.castView(view6, 2131755480, "field 'id_edit_buttom_tiaojie_duibi'");
        View view7 = (View) finder.findRequiredView(source, 2131755481, "field 'id_edit_buttom_tiaojie_liang'");
        target.id_edit_buttom_tiaojie_liang = (RadioButton) finder.castView(view7, 2131755481, "field 'id_edit_buttom_tiaojie_liang'");
        View view8 = (View) finder.findRequiredView(source, 2131755482, "field 'id_edit_buttom_tiaojie_bao'");
        target.id_edit_buttom_tiaojie_bao = (RadioButton) finder.castView(view8, 2131755482, "field 'id_edit_buttom_tiaojie_bao'");
        View view9 = (View) finder.findRequiredView(source, 2131755495, "field 'edit_tiaojie_seekbar'");
        target.edit_tiaojie_seekbar = (SeekBar) finder.castView(view9, 2131755495, "field 'edit_tiaojie_seekbar'");
        View view10 = (View) finder.findRequiredView(source, 2131755484, "field 'act_edit_buttom_tiaojie_ok'");
        target.act_edit_buttom_tiaojie_ok = (ImageView) finder.castView(view10, 2131755484, "field 'act_edit_buttom_tiaojie_ok'");
        View view11 = (View) finder.findRequiredView(source, 2131755485, "field 'act_photo_edit_imageview_linear'");
        target.act_photo_edit_imageview_linear = (LinearLayout) finder.castView(view11, 2131755485, "field 'act_photo_edit_imageview_linear'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.act_photo_edit_imageview = null;
        target.act_photo_edit_jiazai = null;
        target.act_edit_buttom_tiaojie_layout = null;
        target.act_edit_buttom_tiaojie_dismiss = null;
        target.edit_tiaojie_seekbar_bili = null;
        target.id_edit_buttom_tiaojie_duibi = null;
        target.id_edit_buttom_tiaojie_liang = null;
        target.id_edit_buttom_tiaojie_bao = null;
        target.edit_tiaojie_seekbar = null;
        target.act_edit_buttom_tiaojie_ok = null;
        target.act_photo_edit_imageview_linear = null;
    }
}
