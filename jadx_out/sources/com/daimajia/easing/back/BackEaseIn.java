package com.daimajia.easing.back;

import com.daimajia.easing.BaseEasingMethod;

/* JADX INFO: loaded from: classes37.dex */
public class BackEaseIn extends BaseEasingMethod {

    /* JADX INFO: renamed from: s */
    private float f58s;

    public BackEaseIn(float duration) {
        super(duration);
        this.f58s = 1.70158f;
    }

    public BackEaseIn(float duration, float back) {
        this(duration);
        this.f58s = back;
    }

    @Override // com.daimajia.easing.BaseEasingMethod
    public Float calculate(float t, float b, float c, float d) {
        float t2 = t / d;
        return Float.valueOf((c * t2 * t2 * (((this.f58s + 1.0f) * t2) - this.f58s)) + b);
    }
}
