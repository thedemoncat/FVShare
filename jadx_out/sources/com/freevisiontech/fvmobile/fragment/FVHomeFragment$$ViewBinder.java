package com.freevisiontech.fvmobile.fragment;

import android.view.View;
import android.widget.FrameLayout;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.fragment.FVHomeFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FVHomeFragment$$ViewBinder<T extends FVHomeFragment> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755265, "field 'flTopBar'");
        target.flTopBar = (FrameLayout) finder.castView(view, 2131755265, "field 'flTopBar'");
        View view2 = (View) finder.findRequiredView(source, 2131755264, "field 'flContent'");
        target.flContent = (FrameLayout) finder.castView(view2, 2131755264, "field 'flContent'");
        View view3 = (View) finder.findRequiredView(source, 2131755266, "field 'flBottomBar'");
        target.flBottomBar = (FrameLayout) finder.castView(view3, 2131755266, "field 'flBottomBar'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.flTopBar = null;
        target.flContent = null;
        target.flBottomBar = null;
    }
}
