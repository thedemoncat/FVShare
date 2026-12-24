package com.freevisiontech.fvmobile.fragment;

import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.fragment.FVBottomBarFragment;
import com.makeramen.roundedimageview.RoundedImageView;

/* JADX INFO: loaded from: classes33.dex */
public class FVBottomBarFragment$$ViewBinder<T extends FVBottomBarFragment> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755633, "field 'btnVideoMode'");
        target.btnVideoMode = (LinearLayout) finder.castView(view, 2131755633, "field 'btnVideoMode'");
        View view2 = (View) finder.findRequiredView(source, 2131755640, "field 'fragment_buttom_bar_photo_check'");
        target.fragment_buttom_bar_photo_check = (RelativeLayout) finder.castView(view2, 2131755640, "field 'fragment_buttom_bar_photo_check'");
        View view3 = (View) finder.findRequiredView(source, 2131755631, "field 'btnPhotoMode'");
        target.btnPhotoMode = (LinearLayout) finder.castView(view3, 2131755631, "field 'btnPhotoMode'");
        View view4 = (View) finder.findRequiredView(source, 2131755641, "field 'fragment_buttom_bar_video_check'");
        target.fragment_buttom_bar_video_check = (RelativeLayout) finder.castView(view4, 2131755641, "field 'fragment_buttom_bar_video_check'");
        View view5 = (View) finder.findRequiredView(source, 2131755643, "field 'btnOpenBeauty'");
        target.btnOpenBeauty = (ImageView) finder.castView(view5, 2131755643, "field 'btnOpenBeauty'");
        View view6 = (View) finder.findRequiredView(source, 2131755642, "field 'btnCommonPop'");
        target.btnCommonPop = (ImageView) finder.castView(view6, 2131755642, "field 'btnCommonPop'");
        View view7 = (View) finder.findRequiredView(source, 2131755644, "field 'btnBleConnect'");
        target.btnBleConnect = (ImageView) finder.castView(view7, 2131755644, "field 'btnBleConnect'");
        View view8 = (View) finder.findRequiredView(source, 2131755638, "field 'btnIconShow'");
        target.btnIconShow = (RoundedImageView) finder.castView(view8, 2131755638, "field 'btnIconShow'");
        View view9 = (View) finder.findRequiredView(source, 2131755637, "field 'btnFollow'");
        target.btnFollow = (ImageView) finder.castView(view9, 2131755637, "field 'btnFollow'");
        View view10 = (View) finder.findRequiredView(source, 2131755636, "field 'btnPhotoVideo'");
        target.btnPhotoVideo = (ImageButton) finder.castView(view10, 2131755636, "field 'btnPhotoVideo'");
        View view11 = (View) finder.findRequiredView(source, 2131755635, "field 'btnLensSwitch'");
        target.btnLensSwitch = (ImageView) finder.castView(view11, 2131755635, "field 'btnLensSwitch'");
        View view12 = (View) finder.findRequiredView(source, 2131755634, "field 'btnFlashSwitch'");
        target.btnFlashSwitch = (ImageView) finder.castView(view12, 2131755634, "field 'btnFlashSwitch'");
        View view13 = (View) finder.findRequiredView(source, 2131755630, "field 'llLayout'");
        target.llLayout = (LinearLayout) finder.castView(view13, 2131755630, "field 'llLayout'");
        View view14 = (View) finder.findRequiredView(source, 2131755650, "field 'llBottomShadow'");
        target.llBottomShadow = (LinearLayout) finder.castView(view14, 2131755650, "field 'llBottomShadow'");
        View view15 = (View) finder.findRequiredView(source, 2131755649, "field 'btn_flash_switch_status'");
        target.btn_flash_switch_status = (ImageView) finder.castView(view15, 2131755649, "field 'btn_flash_switch_status'");
        View view16 = (View) finder.findRequiredView(source, 2131755645, "field 'btn_camera_hand_model_shortcut'");
        target.btn_camera_hand_model_shortcut = (ImageView) finder.castView(view16, 2131755645, "field 'btn_camera_hand_model_shortcut'");
        View view17 = (View) finder.findRequiredView(source, 2131755648, "field 'btn_follow_status'");
        target.btn_follow_status = (ImageView) finder.castView(view17, 2131755648, "field 'btn_follow_status'");
        View view18 = (View) finder.findRequiredView(source, 2131755646, "field 'll_layout_video_starting_volume'");
        target.ll_layout_video_starting_volume = (LinearLayout) finder.castView(view18, 2131755646, "field 'll_layout_video_starting_volume'");
        View view19 = (View) finder.findRequiredView(source, 2131755647, "field 'btn_video_starting_volume'");
        target.btn_video_starting_volume = (ImageView) finder.castView(view19, 2131755647, "field 'btn_video_starting_volume'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.btnVideoMode = null;
        target.fragment_buttom_bar_photo_check = null;
        target.btnPhotoMode = null;
        target.fragment_buttom_bar_video_check = null;
        target.btnOpenBeauty = null;
        target.btnCommonPop = null;
        target.btnBleConnect = null;
        target.btnIconShow = null;
        target.btnFollow = null;
        target.btnPhotoVideo = null;
        target.btnLensSwitch = null;
        target.btnFlashSwitch = null;
        target.llLayout = null;
        target.llBottomShadow = null;
        target.btn_flash_switch_status = null;
        target.btn_camera_hand_model_shortcut = null;
        target.btn_follow_status = null;
        target.ll_layout_video_starting_volume = null;
        target.btn_video_starting_volume = null;
    }
}
