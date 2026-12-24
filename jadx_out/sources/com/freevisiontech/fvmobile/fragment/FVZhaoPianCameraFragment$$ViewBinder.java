package com.freevisiontech.fvmobile.fragment;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FVZhaoPianCameraFragment$$ViewBinder<T extends FVZhaoPianCameraFragment> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755774, "field 'fragment_recycler_zhaopian'");
        target.fragment_recycler_zhaopian = (RecyclerView) finder.castView(view, 2131755774, "field 'fragment_recycler_zhaopian'");
        View view2 = (View) finder.findRequiredView(source, 2131755769, "field 'file_paint_to_activity'");
        target.file_paint_to_activity = (LinearLayout) finder.castView(view2, 2131755769, "field 'file_paint_to_activity'");
        View view3 = (View) finder.findRequiredView(source, 2131755775, "field 'fragment_file_zhaopian_none'");
        target.fragment_file_zhaopian_none = (RelativeLayout) finder.castView(view3, 2131755775, "field 'fragment_file_zhaopian_none'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.fragment_recycler_zhaopian = null;
        target.file_paint_to_activity = null;
        target.fragment_file_zhaopian_none = null;
    }
}
