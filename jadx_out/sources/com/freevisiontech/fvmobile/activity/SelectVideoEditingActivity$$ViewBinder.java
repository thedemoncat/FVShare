package com.freevisiontech.fvmobile.activity;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.SelectVideoEditingActivity;

/* JADX INFO: loaded from: classes33.dex */
public class SelectVideoEditingActivity$$ViewBinder<T extends SelectVideoEditingActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131756085, "field 'img_file_back'");
        target.img_file_back = (ImageView) finder.castView(view, 2131756085, "field 'img_file_back'");
        View view2 = (View) finder.findRequiredView(source, 2131756086, "field 'tv_file_center_title'");
        target.tv_file_center_title = (TextView) finder.castView(view2, 2131756086, "field 'tv_file_center_title'");
        View view3 = (View) finder.findRequiredView(source, 2131756088, "field 'tv_all_right'");
        target.tv_all_right = (TextView) finder.castView(view3, 2131756088, "field 'tv_all_right'");
        View view4 = (View) finder.findRequiredView(source, 2131756089, "field 'tv_file_right_cancel'");
        target.tv_file_right_cancel = (TextView) finder.castView(view4, 2131756089, "field 'tv_file_right_cancel'");
        View view5 = (View) finder.findRequiredView(source, 2131756090, "field 'tv_file_right_select'");
        target.tv_file_right_select = (TextView) finder.castView(view5, 2131756090, "field 'tv_file_right_select'");
        View view6 = (View) finder.findRequiredView(source, 2131755509, "field 'fragment_file_shiping_create'");
        target.fragment_file_shiping_create = (LinearLayout) finder.castView(view6, 2131755509, "field 'fragment_file_shiping_create'");
        View view7 = (View) finder.findRequiredView(source, 2131755508, "field 'fragment_recycler_shiping'");
        target.fragment_recycler_shiping = (RecyclerView) finder.castView(view7, 2131755508, "field 'fragment_recycler_shiping'");
        View view8 = (View) finder.findRequiredView(source, 2131755510, "field 'tv_confirm'");
        target.tv_confirm = (TextView) finder.castView(view8, 2131755510, "field 'tv_confirm'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.img_file_back = null;
        target.tv_file_center_title = null;
        target.tv_all_right = null;
        target.tv_file_right_cancel = null;
        target.tv_file_right_select = null;
        target.fragment_file_shiping_create = null;
        target.fragment_recycler_shiping = null;
        target.tv_confirm = null;
    }
}
