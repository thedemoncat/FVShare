package com.daimajia.easing.expo;

import com.daimajia.easing.BaseEasingMethod;

/* JADX INFO: loaded from: classes37.dex */
public class ExpoEaseInOut extends BaseEasingMethod {
    public ExpoEaseInOut(float duration) {
        super(duration);
    }

    @Override // com.daimajia.easing.BaseEasingMethod
    public Float calculate(float t, float b, float c, float d) {
        if (t == 0.0f) {
            return Float.valueOf(b);
        }
        if (t == d) {
            return Float.valueOf(b + c);
        }
        float t2 = t / (d / 2.0f);
        return t2 < 1.0f ? Float.valueOf(((c / 2.0f) * ((float) Math.pow(2.0d, 10.0f * (t2 - 1.0f)))) + b) : Float.valueOf(((c / 2.0f) * ((-((float) Math.pow(2.0d, (-10.0f) * (t2 - 1.0f)))) + 2.0f)) + b);
    }
}
