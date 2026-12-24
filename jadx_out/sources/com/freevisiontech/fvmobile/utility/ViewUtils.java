package com.freevisiontech.fvmobile.utility;

import android.view.View;

/* JADX INFO: loaded from: classes33.dex */
public class ViewUtils {
    public static int getViewMeasuredHeight(View view) {
        calculateViewMeasure(view);
        return view.getMeasuredHeight();
    }

    public static int getViewMeasuredWidth(View view) {
        calculateViewMeasure(view);
        return view.getMeasuredWidth();
    }

    public static void calculateViewMeasure(View view) {
        int w = View.MeasureSpec.makeMeasureSpec(0, 0);
        int h = View.MeasureSpec.makeMeasureSpec(0, 0);
        view.measure(w, h);
    }
}
