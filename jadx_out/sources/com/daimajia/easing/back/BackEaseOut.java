package com.daimajia.easing.back;

import com.daimajia.easing.BaseEasingMethod;

/* JADX INFO: loaded from: classes37.dex */
public class BackEaseOut extends BaseEasingMethod {

    /* JADX INFO: renamed from: s */
    private float f60s;

    public BackEaseOut(float duration) {
        super(duration);
        this.f60s = 1.70158f;
    }

    public BackEaseOut(float duration, float back) {
        this(duration);
        this.f60s = back;
    }

    @Override // com.daimajia.easing.BaseEasingMethod
    public Float calculate(float t, float b, float c, float d) {
        float t2 = (t / d) - 1.0f;
        return Float.valueOf((((t2 * t2 * (((this.f60s + 1.0f) * t2) + this.f60s)) + 1.0f) * c) + b);
    }
}
