package com.daimajia.easing.expo;

import com.daimajia.easing.BaseEasingMethod;

/* JADX INFO: loaded from: classes37.dex */
public class ExpoEaseOut extends BaseEasingMethod {
    public ExpoEaseOut(float duration) {
        super(duration);
    }

    @Override // com.daimajia.easing.BaseEasingMethod
    public Float calculate(float t, float b, float c, float d) {
        return Float.valueOf(t == d ? b + c : (((-((float) Math.pow(2.0d, ((-10.0f) * t) / d))) + 1.0f) * c) + b);
    }
}
