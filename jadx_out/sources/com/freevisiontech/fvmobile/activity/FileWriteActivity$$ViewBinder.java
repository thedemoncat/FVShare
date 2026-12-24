package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FileWriteActivity;

/* JADX INFO: loaded from: classes33.dex */
public class FileWriteActivity$$ViewBinder<T extends FileWriteActivity> implements ButterKnife.ViewBinder<T> {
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
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.img_file_back = null;
        target.tv_file_center_title = null;
        target.tv_all_right = null;
        target.tv_file_right_cancel = null;
        target.tv_file_right_select = null;
    }
}
