package com.freevisiontech.fvmobile.activity;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.PhotoEditSixActivity;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoEditSixActivity$$ViewBinder<T extends PhotoEditSixActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755378, "field 'act_photo_edit_imageview'");
        target.act_photo_edit_imageview = (ImageView) finder.castView(view, 2131755378, "field 'act_photo_edit_imageview'");
        View view2 = (View) finder.findRequiredView(source, 2131755384, "field 'act_photo_edit_jiazai'");
        target.act_photo_edit_jiazai = (TextView) finder.castView(view2, 2131755384, "field 'act_photo_edit_jiazai'");
        View view3 = (View) finder.findRequiredView(source, 2131755468, "field 'act_edit_buttom_paint_layout'");
        target.act_edit_buttom_paint_layout = (LinearLayout) finder.castView(view3, 2131755468, "field 'act_edit_buttom_paint_layout'");
        View view4 = (View) finder.findRequiredView(source, 2131755477, "field 'act_edit_buttom_paint_dismiss'");
        target.act_edit_buttom_paint_dismiss = (ImageView) finder.castView(view4, 2131755477, "field 'act_edit_buttom_paint_dismiss'");
        View view5 = (View) finder.findRequiredView(source, 2131755478, "field 'act_edit_buttom_paint_ok'");
        target.act_edit_buttom_paint_ok = (ImageView) finder.castView(view5, 2131755478, "field 'act_edit_buttom_paint_ok'");
        View view6 = (View) finder.findRequiredView(source, 2131755476, "field 'act_edit_buttom_paint_recycler'");
        target.act_edit_buttom_paint_recycler = (RecyclerView) finder.castView(view6, 2131755476, "field 'act_edit_buttom_paint_recycler'");
        View view7 = (View) finder.findRequiredView(source, 2131755492, "field 'photo_edit_paint_view_linear'");
        target.photo_edit_paint_view_linear = (LinearLayout) finder.castView(view7, 2131755492, "field 'photo_edit_paint_view_linear'");
        View view8 = (View) finder.findRequiredView(source, 2131755485, "field 'act_photo_edit_imageview_linear'");
        target.act_photo_edit_imageview_linear = (LinearLayout) finder.castView(view8, 2131755485, "field 'act_photo_edit_imageview_linear'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.act_photo_edit_imageview = null;
        target.act_photo_edit_jiazai = null;
        target.act_edit_buttom_paint_layout = null;
        target.act_edit_buttom_paint_dismiss = null;
        target.act_edit_buttom_paint_ok = null;
        target.act_edit_buttom_paint_recycler = null;
        target.photo_edit_paint_view_linear = null;
        target.act_photo_edit_imageview_linear = null;
    }
}
