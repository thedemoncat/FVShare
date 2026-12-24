package com.google.android.exoplayer.text.ttml;

import android.text.TextUtils;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.Util;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes44.dex */
final class TtmlColorParser {
    static final int AQUA = 16777215;
    static final int BLACK = -16777216;
    static final int BLUE = -16776961;
    static final int CYAN = -16711681;
    static final int FUCHSIA = -65281;
    static final int GRAY = -8355712;
    static final int GREEN = -16744448;
    static final int LIME = -16711936;
    static final int MAGENTA = -65281;
    static final int MAROON = -8388608;
    static final int NAVY = -16777088;
    static final int OLIVE = -8355840;
    static final int PURPLE = -8388480;
    static final int RED = -65536;
    private static final String RGB = "rgb";
    private static final String RGBA = "rgba";
    static final int SILVER = -4144960;
    static final int TEAL = -16744320;
    static final int TRANSPARENT = 0;
    static final int WHITE = -1;
    static final int YELLOW = -256;
    private static final Pattern RGB_PATTERN = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGBA_PATTERN = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Map<String, Integer> COLOR_NAME_MAP = new HashMap();

    TtmlColorParser() {
    }

    static {
        COLOR_NAME_MAP.put("transparent", 0);
        COLOR_NAME_MAP.put("black", -16777216);
        COLOR_NAME_MAP.put("silver", -4144960);
        COLOR_NAME_MAP.put("gray", -8355712);
        COLOR_NAME_MAP.put("white", -1);
        COLOR_NAME_MAP.put("maroon", -8388608);
        COLOR_NAME_MAP.put("red", -65536);
        COLOR_NAME_MAP.put("purple", -8388480);
        COLOR_NAME_MAP.put("fuchsia", -65281);
        COLOR_NAME_MAP.put("magenta", -65281);
        COLOR_NAME_MAP.put("green", -16744448);
        COLOR_NAME_MAP.put("lime", -16711936);
        COLOR_NAME_MAP.put("olive", -8355840);
        COLOR_NAME_MAP.put("yellow", -256);
        COLOR_NAME_MAP.put("navy", -16777088);
        COLOR_NAME_MAP.put("blue", -16776961);
        COLOR_NAME_MAP.put("teal", -16744320);
        COLOR_NAME_MAP.put("aqua", 16777215);
        COLOR_NAME_MAP.put("cyan", -16711681);
    }

    public static int parseColor(String colorExpression) {
        Assertions.checkArgument(!TextUtils.isEmpty(colorExpression));
        String colorExpression2 = colorExpression.replace(" ", "");
        if (colorExpression2.charAt(0) == '#') {
            int color = (int) Long.parseLong(colorExpression2.substring(1), 16);
            if (colorExpression2.length() == 7) {
                return color | (-16777216);
            }
            if (colorExpression2.length() == 9) {
                return ((color & 255) << 24) | (color >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (colorExpression2.startsWith("rgba")) {
            Matcher matcher = RGBA_PATTERN.matcher(colorExpression2);
            if (matcher.matches()) {
                return argb(255 - Integer.parseInt(matcher.group(4), 10), Integer.parseInt(matcher.group(1), 10), Integer.parseInt(matcher.group(2), 10), Integer.parseInt(matcher.group(3), 10));
            }
        } else if (colorExpression2.startsWith("rgb")) {
            Matcher matcher2 = RGB_PATTERN.matcher(colorExpression2);
            if (matcher2.matches()) {
                return rgb(Integer.parseInt(matcher2.group(1), 10), Integer.parseInt(matcher2.group(2), 10), Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer color2 = COLOR_NAME_MAP.get(Util.toLowerInvariant(colorExpression2));
            if (color2 != null) {
                return color2.intValue();
            }
        }
        throw new IllegalArgumentException();
    }

    private static int argb(int alpha, int red, int green, int blue) {
        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }

    private static int rgb(int red, int green, int blue) {
        return argb(255, red, green, blue);
    }
}
