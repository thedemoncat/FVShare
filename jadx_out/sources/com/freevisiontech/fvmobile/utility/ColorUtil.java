package com.freevisiontech.fvmobile.utility;

import android.graphics.Color;

/* JADX INFO: loaded from: classes33.dex */
public class ColorUtil {
    public static int computeGradientColor(int startColor, int endColor, float rate) {
        if (rate < 0.0f) {
            rate = 0.0f;
        }
        if (rate > 1.0f) {
            rate = 1.0f;
        }
        int alpha = Color.alpha(endColor) - Color.alpha(startColor);
        int red = Color.red(endColor) - Color.red(startColor);
        int green = Color.green(endColor) - Color.green(startColor);
        int blue = Color.blue(endColor) - Color.blue(startColor);
        return Color.argb(Math.round(Color.alpha(startColor) + (alpha * rate)), Math.round(Color.red(startColor) + (red * rate)), Math.round(Color.green(startColor) + (green * rate)), Math.round(Color.blue(startColor) + (blue * rate)));
    }
}
