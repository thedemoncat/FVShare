package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.PhotoEditTwoActivity;
import jp.p006co.cyberagent.android.gpuimage.GPUImageView;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoEditTwoActivity$$ViewBinder<T extends PhotoEditTwoActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755378, "field 'act_photo_edit_imageview'");
        target.act_photo_edit_imageview = (GPUImageView) finder.castView(view, 2131755378, "field 'act_photo_edit_imageview'");
        View view2 = (View) finder.findRequiredView(source, 2131755384, "field 'act_photo_edit_jiazai'");
        target.act_photo_edit_jiazai = (TextView) finder.castView(view2, 2131755384, "field 'act_photo_edit_jiazai'");
        View view3 = (View) finder.findRequiredView(source, 2131755465, "field 'act_edit_buttom_meiyan_layout'");
        target.act_edit_buttom_meiyan_layout = (LinearLayout) finder.castView(view3, 2131755465, "field 'act_edit_buttom_meiyan_layout'");
        View view4 = (View) finder.findRequiredView(source, 2131755466, "field 'act_edit_buttom_meiyan_dismiss'");
        target.act_edit_buttom_meiyan_dismiss = (ImageView) finder.castView(view4, 2131755466, "field 'act_edit_buttom_meiyan_dismiss'");
        View view5 = (View) finder.findRequiredView(source, 2131755498, "field 'edit_meiyan_seekbar'");
        target.edit_meiyan_seekbar = (SeekBar) finder.castView(view5, 2131755498, "field 'edit_meiyan_seekbar'");
        View view6 = (View) finder.findRequiredView(source, 2131755499, "field 'edit_meiyan_seekbar_bili'");
        target.edit_meiyan_seekbar_bili = (TextView) finder.castView(view6, 2131755499, "field 'edit_meiyan_seekbar_bili'");
        View view7 = (View) finder.findRequiredView(source, 2131755467, "field 'act_edit_buttom_meiyan_ok'");
        target.act_edit_buttom_meiyan_ok = (ImageView) finder.castView(view7, 2131755467, "field 'act_edit_buttom_meiyan_ok'");
        View view8 = (View) finder.findRequiredView(source, 2131755485, "field 'act_photo_edit_imageview_linear'");
        target.act_photo_edit_imageview_linear = (LinearLayout) finder.castView(view8, 2131755485, "field 'act_photo_edit_imageview_linear'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.act_photo_edit_imageview = null;
        target.act_photo_edit_jiazai = null;
        target.act_edit_buttom_meiyan_layout = null;
        target.act_edit_buttom_meiyan_dismiss = null;
        target.edit_meiyan_seekbar = null;
        target.edit_meiyan_seekbar_bili = null;
        target.act_edit_buttom_meiyan_ok = null;
        target.act_photo_edit_imageview_linear = null;
    }
}
