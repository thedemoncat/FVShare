package com.freevisiontech.fvmobile.activity;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVTeachingVideoActivity;

/* JADX INFO: loaded from: classes33.dex */
public class FVTeachingVideoActivity$$ViewBinder<T extends FVTeachingVideoActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'mBackIv'");
        target.mBackIv = (ImageView) finder.castView(view, 2131755249, "field 'mBackIv'");
        View view2 = (View) finder.findRequiredView(source, 2131756127, "field 'mTitleTv'");
        target.mTitleTv = (TextView) finder.castView(view2, 2131756127, "field 'mTitleTv'");
        View view3 = (View) finder.findRequiredView(source, 2131756128, "field 'mRightTv'");
        target.mRightTv = (TextView) finder.castView(view3, 2131756128, "field 'mRightTv'");
        View view4 = (View) finder.findRequiredView(source, 2131756129, "field 'mRightIv'");
        target.mRightIv = (ImageView) finder.castView(view4, 2131756129, "field 'mRightIv'");
        View view5 = (View) finder.findRequiredView(source, 2131755514, "field 'mVideosRv'");
        target.mVideosRv = (RecyclerView) finder.castView(view5, 2131755514, "field 'mVideosRv'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.mBackIv = null;
        target.mTitleTv = null;
        target.mRightTv = null;
        target.mRightIv = null;
        target.mVideosRv = null;
    }
}
