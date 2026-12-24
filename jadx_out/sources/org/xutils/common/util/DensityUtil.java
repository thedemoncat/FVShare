package org.xutils.common.util;

import org.xutils.C1821x;

/* JADX INFO: loaded from: classes51.dex */
public final class DensityUtil {
    private static float density = -1.0f;
    private static int widthPixels = -1;
    private static int heightPixels = -1;

    private DensityUtil() {
    }

    public static float getDensity() {
        if (density <= 0.0f) {
            density = C1821x.app().getResources().getDisplayMetrics().density;
        }
        return density;
    }

    public static int dip2px(float dpValue) {
        return (int) ((getDensity() * dpValue) + 0.5f);
    }

    public static int px2dip(float pxValue) {
        return (int) ((pxValue / getDensity()) + 0.5f);
    }

    public static int getScreenWidth() {
        if (widthPixels <= 0) {
            widthPixels = C1821x.app().getResources().getDisplayMetrics().widthPixels;
        }
        return widthPixels;
    }

    public static int getScreenHeight() {
        if (heightPixels <= 0) {
            heightPixels = C1821x.app().getResources().getDisplayMetrics().heightPixels;
        }
        return heightPixels;
    }
}
