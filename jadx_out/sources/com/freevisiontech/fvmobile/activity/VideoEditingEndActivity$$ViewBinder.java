package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.VideoEditingEndActivity;
import com.makeramen.roundedimageview.RoundedImageView;

/* JADX INFO: loaded from: classes33.dex */
public class VideoEditingEndActivity$$ViewBinder<T extends VideoEditingEndActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755539, "field 'act_video_editing_end_image'");
        target.act_video_editing_end_image = (RoundedImageView) finder.castView(view, 2131755539, "field 'act_video_editing_end_image'");
        View view2 = (View) finder.findRequiredView(source, 2131756085, "field 'img_file_back'");
        target.img_file_back = (ImageView) finder.castView(view2, 2131756085, "field 'img_file_back'");
        View view3 = (View) finder.findRequiredView(source, 2131756090, "field 'tv_file_right_select'");
        target.tv_file_right_select = (TextView) finder.castView(view3, 2131756090, "field 'tv_file_right_select'");
        View view4 = (View) finder.findRequiredView(source, 2131755540, "field 'act_video_editing_end_to_play_video'");
        target.act_video_editing_end_to_play_video = (ImageView) finder.castView(view4, 2131755540, "field 'act_video_editing_end_to_play_video'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.act_video_editing_end_image = null;
        target.img_file_back = null;
        target.tv_file_right_select = null;
        target.act_video_editing_end_to_play_video = null;
    }
}
