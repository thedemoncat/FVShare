package com.alanapi.switchbutton;

import android.content.res.ColorStateList;

/* JADX INFO: loaded from: classes29.dex */
public class ColorUtils {
    private static final int CHECKED_ATTR = 16842912;
    private static final int ENABLE_ATTR = 16842910;
    private static final int PRESSED_ATTR = 16842919;

    public static ColorStateList generateThumbColorWithTintColor(int tintColor) {
        int[][] states = {new int[]{-16842910, 16842912}, new int[]{-16842910}, new int[]{16842919, -16842912}, new int[]{16842919, 16842912}, new int[]{16842912}, new int[]{-16842912}};
        int[] colors = {tintColor - (-1442840576), -4539718, tintColor - (-1728053248), tintColor - (-1728053248), (-16777216) | tintColor, -1118482};
        return new ColorStateList(states, colors);
    }

    public static ColorStateList generateBackColorWithTintColor(int tintColor) {
        int[][] states = {new int[]{-16842910, 16842912}, new int[]{-16842910}, new int[]{16842912, 16842919}, new int[]{-16842912, 16842919}, new int[]{16842912}, new int[]{-16842912}};
        int[] colors = {tintColor - (-520093696), 268435456, tintColor - (-805306368), 536870912, tintColor - (-805306368), 536870912};
        return new ColorStateList(states, colors);
    }
}
