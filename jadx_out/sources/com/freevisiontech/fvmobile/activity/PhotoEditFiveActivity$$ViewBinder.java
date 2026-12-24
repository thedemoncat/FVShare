package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.PhotoEditFiveActivity;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoEditFiveActivity$$ViewBinder<T extends PhotoEditFiveActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755378, "field 'act_photo_edit_imageview'");
        target.act_photo_edit_imageview = (ImageView) finder.castView(view, 2131755378, "field 'act_photo_edit_imageview'");
        View view2 = (View) finder.findRequiredView(source, 2131755384, "field 'act_photo_edit_jiazai'");
        target.act_photo_edit_jiazai = (TextView) finder.castView(view2, 2131755384, "field 'act_photo_edit_jiazai'");
        View view3 = (View) finder.findRequiredView(source, 2131755410, "field 'act_edit_buttom_caijian_layout'");
        target.act_edit_buttom_caijian_layout = (LinearLayout) finder.castView(view3, 2131755410, "field 'act_edit_buttom_caijian_layout'");
        View view4 = (View) finder.findRequiredView(source, 2131755420, "field 'act_edit_buttom_caijian_dismiss'");
        target.act_edit_buttom_caijian_dismiss = (ImageView) finder.castView(view4, 2131755420, "field 'act_edit_buttom_caijian_dismiss'");
        View view5 = (View) finder.findRequiredView(source, 2131755422, "field 'act_edit_buttom_caijian_btXuan'");
        target.act_edit_buttom_caijian_btXuan = (TextView) finder.castView(view5, 2131755422, "field 'act_edit_buttom_caijian_btXuan'");
        View view6 = (View) finder.findRequiredView(source, 2131755421, "field 'act_edit_buttom_caijian_btCai'");
        target.act_edit_buttom_caijian_btCai = (TextView) finder.castView(view6, 2131755421, "field 'act_edit_buttom_caijian_btCai'");
        View view7 = (View) finder.findRequiredView(source, 2131755419, "field 'act_edit_buttom_xuanzhuan_layout'");
        target.act_edit_buttom_xuanzhuan_layout = (LinearLayout) finder.castView(view7, 2131755419, "field 'act_edit_buttom_xuanzhuan_layout'");
        View view8 = (View) finder.findRequiredView(source, 2131755411, "field 'act_edit_buttom_caijian_layout_caijian'");
        target.act_edit_buttom_caijian_layout_caijian = (LinearLayout) finder.castView(view8, 2131755411, "field 'act_edit_buttom_caijian_layout_caijian'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.act_photo_edit_imageview = null;
        target.act_photo_edit_jiazai = null;
        target.act_edit_buttom_caijian_layout = null;
        target.act_edit_buttom_caijian_dismiss = null;
        target.act_edit_buttom_caijian_btXuan = null;
        target.act_edit_buttom_caijian_btCai = null;
        target.act_edit_buttom_xuanzhuan_layout = null;
        target.act_edit_buttom_caijian_layout_caijian = null;
    }
}
