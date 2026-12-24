package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.VideoEditingItemEachActivity;

/* JADX INFO: loaded from: classes33.dex */
public class VideoEditingItemEachActivity$$ViewBinder<T extends VideoEditingItemEachActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131756217, "field 'tv_video_editing_right_share'");
        target.tv_video_editing_right_share = (TextView) finder.castView(view, 2131756217, "field 'tv_video_editing_right_share'");
        View view2 = (View) finder.findRequiredView(source, 2131756216, "field 'tv_video_editing_all_baocun'");
        target.tv_video_editing_all_baocun = (TextView) finder.castView(view2, 2131756216, "field 'tv_video_editing_all_baocun'");
        View view3 = (View) finder.findRequiredView(source, 2131756214, "field 'img_video_editing_back'");
        target.img_video_editing_back = (ImageView) finder.castView(view3, 2131756214, "field 'img_video_editing_back'");
        View view4 = (View) finder.findRequiredView(source, 2131755541, "field 'vv_video'");
        target.vv_video = (VideoView) finder.castView(view4, 2131755541, "field 'vv_video'");
        View view5 = (View) finder.findRequiredView(source, 2131755542, "field 'act_video_editing_item_each_imageview'");
        target.act_video_editing_item_each_imageview = (ImageView) finder.castView(view5, 2131755542, "field 'act_video_editing_item_each_imageview'");
        View view6 = (View) finder.findRequiredView(source, 2131755543, "field 'act_video_editing_item_each_imageview1'");
        target.act_video_editing_item_each_imageview1 = (ImageView) finder.castView(view6, 2131755543, "field 'act_video_editing_item_each_imageview1'");
        View view7 = (View) finder.findRequiredView(source, 2131755544, "field 'act_video_editing_item_each_imageview2'");
        target.act_video_editing_item_each_imageview2 = (ImageView) finder.castView(view7, 2131755544, "field 'act_video_editing_item_each_imageview2'");
        View view8 = (View) finder.findRequiredView(source, 2131755522, "field 'act_video_editing_zhanting'");
        target.act_video_editing_zhanting = (ImageView) finder.castView(view8, 2131755522, "field 'act_video_editing_zhanting'");
        View view9 = (View) finder.findRequiredView(source, 2131755523, "field 'act_video_editing_bofang'");
        target.act_video_editing_bofang = (ImageView) finder.castView(view9, 2131755523, "field 'act_video_editing_bofang'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.tv_video_editing_right_share = null;
        target.tv_video_editing_all_baocun = null;
        target.img_video_editing_back = null;
        target.vv_video = null;
        target.act_video_editing_item_each_imageview = null;
        target.act_video_editing_item_each_imageview1 = null;
        target.act_video_editing_item_each_imageview2 = null;
        target.act_video_editing_zhanting = null;
        target.act_video_editing_bofang = null;
    }
}
