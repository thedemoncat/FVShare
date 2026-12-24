package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.LookAllSceneryPhotoActivity;

/* JADX INFO: loaded from: classes33.dex */
public class LookAllSceneryPhotoActivity$$ViewBinder<T extends LookAllSceneryPhotoActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755360, "field 'act_look_all_scenery_photo_close'");
        target.act_look_all_scenery_photo_close = (ImageView) finder.castView(view, 2131755360, "field 'act_look_all_scenery_photo_close'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.act_look_all_scenery_photo_close = null;
    }
}
