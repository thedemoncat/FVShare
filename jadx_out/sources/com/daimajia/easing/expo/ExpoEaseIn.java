package com.daimajia.easing.expo;

import com.daimajia.easing.BaseEasingMethod;

/* JADX INFO: loaded from: classes37.dex */
public class ExpoEaseIn extends BaseEasingMethod {
    public ExpoEaseIn(float duration) {
        super(duration);
    }

    @Override // com.daimajia.easing.BaseEasingMethod
    public Float calculate(float t, float b, float c, float d) {
        if (t != 0.0f) {
            b += ((float) Math.pow(2.0d, 10.0f * ((t / d) - 1.0f))) * c;
        }
        return Float.valueOf(b);
    }
}
