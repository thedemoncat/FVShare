package com.freevisiontech.fvmobile.fragment;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FVShiPingWriteFragment$$ViewBinder<T extends FVShiPingWriteFragment> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755508, "field 'fragment_recycler_shiping'");
        target.fragment_recycler_shiping = (RecyclerView) finder.castView(view, 2131755508, "field 'fragment_recycler_shiping'");
        View view2 = (View) finder.findRequiredView(source, 2131755769, "field 'file_paint_to_activity'");
        target.file_paint_to_activity = (LinearLayout) finder.castView(view2, 2131755769, "field 'file_paint_to_activity'");
        View view3 = (View) finder.findRequiredView(source, 2131755509, "field 'fragment_file_shiping_create'");
        target.fragment_file_shiping_create = (LinearLayout) finder.castView(view3, 2131755509, "field 'fragment_file_shiping_create'");
        View view4 = (View) finder.findRequiredView(source, 2131755772, "field 'fragment_file_shiping_write_none'");
        target.fragment_file_shiping_write_none = (RelativeLayout) finder.castView(view4, 2131755772, "field 'fragment_file_shiping_write_none'");
        View view5 = (View) finder.findRequiredView(source, 2131755773, "field 'video_edit_to_create'");
        target.video_edit_to_create = (TextView) finder.castView(view5, 2131755773, "field 'video_edit_to_create'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.fragment_recycler_shiping = null;
        target.file_paint_to_activity = null;
        target.fragment_file_shiping_create = null;
        target.fragment_file_shiping_write_none = null;
        target.video_edit_to_create = null;
    }
}
