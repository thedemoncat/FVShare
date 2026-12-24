package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.ControllerActivity;

/* JADX INFO: loaded from: classes33.dex */
public class ControllerActivity$$ViewBinder<T extends ControllerActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'img_back'");
        target.img_back = (ImageView) finder.castView(view, 2131755249, "field 'img_back'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.img_back = null;
    }
}
