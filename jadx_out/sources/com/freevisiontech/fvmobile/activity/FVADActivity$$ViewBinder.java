package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.internal.DebouncingOnClickListener;
import com.freevisiontech.fvmobile.activity.FVADActivity;

/* JADX INFO: loaded from: classes33.dex */
public class FVADActivity$$ViewBinder<T extends FVADActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755249, "field 'imgBack' and method 'onViewClicked'");
        target.imgBack = (ImageView) finder.castView(view, 2131755249, "field 'imgBack'");
        view.setOnClickListener(new C05411(target));
        target.tvCenterTitle = (TextView) finder.castView((View) finder.findRequiredView(source, 2131756127, "field 'tvCenterTitle'"), 2131756127, "field 'tvCenterTitle'");
        target.idWebview = (WebView) finder.castView((View) finder.findRequiredView(source, 2131755560, "field 'idWebview'"), 2131755560, "field 'idWebview'");
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVADActivity$$ViewBinder$1 */
    /* JADX INFO: compiled from: FVADActivity$$ViewBinder.java */
    class C05411 extends DebouncingOnClickListener {
        final /* synthetic */ FVADActivity val$target;

        C05411(FVADActivity fVADActivity) {
            this.val$target = fVADActivity;
        }

        @Override // butterknife.internal.DebouncingOnClickListener
        public void doClick(View p0) {
            this.val$target.onViewClicked();
        }
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.imgBack = null;
        target.tvCenterTitle = null;
        target.idWebview = null;
    }
}
