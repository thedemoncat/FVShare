package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVHelpActivity;
import com.github.barteksc.pdfviewer.PDFView;

/* JADX INFO: loaded from: classes33.dex */
public class FVHelpActivity$$ViewBinder<T extends FVHelpActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'imgBack'");
        target.imgBack = (ImageView) finder.castView(view, 2131755249, "field 'imgBack'");
        View view2 = (View) finder.findRequiredView(source, 2131756127, "field 'tvCenterTitle'");
        target.tvCenterTitle = (TextView) finder.castView(view2, 2131756127, "field 'tvCenterTitle'");
        View view3 = (View) finder.findRequiredView(source, 2131756128, "field 'tvRight'");
        target.tvRight = (TextView) finder.castView(view3, 2131756128, "field 'tvRight'");
        View view4 = (View) finder.findRequiredView(source, 2131756129, "field 'imgRight'");
        target.imgRight = (ImageView) finder.castView(view4, 2131756129, "field 'imgRight'");
        View view5 = (View) finder.findRequiredView(source, 2131755279, "field 'pdfView'");
        target.pdfView = (PDFView) finder.castView(view5, 2131755279, "field 'pdfView'");
        View view6 = (View) finder.findRequiredView(source, 2131755280, "field 'tvPage'");
        target.tvPage = (TextView) finder.castView(view6, 2131755280, "field 'tvPage'");
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.imgBack = null;
        target.tvCenterTitle = null;
        target.tvRight = null;
        target.imgRight = null;
        target.pdfView = null;
        target.tvPage = null;
    }
}
