package com.freevisiontech.fvmobile.utils;

import android.support.v4.view.ViewPager;
import android.view.View;

/* JADX INFO: loaded from: classes33.dex */
public class NonPageTransformer implements ViewPager.PageTransformer {
    public static final ViewPager.PageTransformer INSTANCE = new NonPageTransformer();

    @Override // android.support.v4.view.ViewPager.PageTransformer
    public void transformPage(View page, float position) {
        page.setScaleX(0.999f);
    }
}
