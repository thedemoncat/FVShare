package com.freevisiontech.fvmobile.utils;

import android.annotation.TargetApi;
import android.support.v4.view.ViewPager;
import android.view.View;
import com.vise.log.ViseLog;

/* JADX INFO: loaded from: classes33.dex */
public class ScaleInTransformer extends BasePageTransformer {
    private static final float DEFAULT_MIN_SCALE = 0.8f;
    private float mMinScale;

    public ScaleInTransformer() {
        this.mMinScale = 0.8f;
    }

    public ScaleInTransformer(float minScale) {
        this(minScale, NonPageTransformer.INSTANCE);
    }

    public ScaleInTransformer(ViewPager.PageTransformer pageTransformer) {
        this(0.8f, pageTransformer);
    }

    public ScaleInTransformer(float minScale, ViewPager.PageTransformer pageTransformer) {
        this.mMinScale = 0.8f;
        this.mMinScale = minScale;
        this.mPageTransformer = pageTransformer;
    }

    @Override // com.freevisiontech.fvmobile.utils.BasePageTransformer
    @TargetApi(11)
    public void pageTransform(View view, float position) {
        int pageWidth = view.getWidth();
        int pageHeight = view.getHeight();
        view.setPivotY(pageHeight / 2);
        view.setPivotX(pageWidth / 2);
        if (position < -1.0f) {
            view.setScaleX(this.mMinScale);
            view.setScaleY(this.mMinScale);
            view.setPivotX(pageWidth);
            return;
        }
        if (position > 1.0f) {
            ViseLog.m1222e("pageTransform position > 1 position:" + position);
            view.setPivotX(0.0f);
            view.setScaleX(this.mMinScale);
            view.setScaleY(this.mMinScale);
            return;
        }
        if (position < 0.0f) {
            float scaleFactor = ((1.0f + position) * (1.0f - this.mMinScale)) + this.mMinScale;
            view.setScaleX(scaleFactor);
            view.setScaleY(scaleFactor);
            view.setPivotX(pageWidth * (((-position) * 0.5f) + 0.5f));
            ViseLog.m1222e("pageTransform position < 0 position: " + position);
            ViseLog.m1222e("pageTransform position < 0 scaleFactor: " + scaleFactor);
            ViseLog.m1222e("pageTransform position < 0 PivotX : " + (pageWidth * (((-position) * 0.5f) + 0.5f)));
            return;
        }
        float scaleFactor2 = ((1.0f - position) * (1.0f - this.mMinScale)) + this.mMinScale;
        view.setScaleX(scaleFactor2);
        view.setScaleY(scaleFactor2);
        view.setPivotX(pageWidth * (1.0f - position) * 0.5f);
        ViseLog.m1222e("pageTransform position > 0 position: " + position);
        ViseLog.m1222e("pageTransform position > 0 scaleFactor: " + (((1.0f - position) * (1.0f - this.mMinScale)) + this.mMinScale));
        ViseLog.m1222e("pageTransform position > 0 PivotX : " + (pageWidth * (1.0f - position) * 0.5f));
    }
}
