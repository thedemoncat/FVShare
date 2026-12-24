package com.freevisiontech.fvmobile.activity;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.ButterKnife;
import butterknife.internal.DebouncingOnClickListener;
import com.freevisiontech.fvmobile.activity.FVSplashActivity;

/* JADX INFO: loaded from: classes33.dex */
public class FVSplashActivity$$ViewBinder<T extends FVSplashActivity> implements ButterKnife.ViewBinder<T> {
    @Override // butterknife.ButterKnife.ViewBinder
    public void bind(ButterKnife.Finder finder, T target, Object source) {
        View view = (View) finder.findRequiredView(source, 2131755511, "field 'adIv' and method 'onViewClicked'");
        target.adIv = (ImageView) finder.castView(view, 2131755511, "field 'adIv'");
        view.setOnClickListener(new C06221(target));
        View view2 = (View) finder.findRequiredView(source, 2131755512, "field 'skipAdTv' and method 'onViewClicked'");
        target.skipAdTv = (TextView) finder.castView(view2, 2131755512, "field 'skipAdTv'");
        view2.setOnClickListener(new C06232(target));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$$ViewBinder$1 */
    /* JADX INFO: compiled from: FVSplashActivity$$ViewBinder.java */
    class C06221 extends DebouncingOnClickListener {
        final /* synthetic */ FVSplashActivity val$target;

        C06221(FVSplashActivity fVSplashActivity) {
            this.val$target = fVSplashActivity;
        }

        @Override // butterknife.internal.DebouncingOnClickListener
        public void doClick(View p0) {
            this.val$target.onViewClicked(p0);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$$ViewBinder$2 */
    /* JADX INFO: compiled from: FVSplashActivity$$ViewBinder.java */
    class C06232 extends DebouncingOnClickListener {
        final /* synthetic */ FVSplashActivity val$target;

        C06232(FVSplashActivity fVSplashActivity) {
            this.val$target = fVSplashActivity;
        }

        @Override // butterknife.internal.DebouncingOnClickListener
        public void doClick(View p0) {
            this.val$target.onViewClicked(p0);
        }
    }

    @Override // butterknife.ButterKnife.ViewBinder
    public void unbind(T target) {
        target.adIv = null;
        target.skipAdTv = null;
    }
}
