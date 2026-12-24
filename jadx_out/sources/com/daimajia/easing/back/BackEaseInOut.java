package com.daimajia.easing.back;

import com.daimajia.easing.BaseEasingMethod;

/* JADX INFO: loaded from: classes37.dex */
public class BackEaseInOut extends BaseEasingMethod {

    /* JADX INFO: renamed from: s */
    private float f59s;

    public BackEaseInOut(float duration) {
        super(duration);
        this.f59s = 1.70158f;
    }

    public BackEaseInOut(float duration, float back) {
        this(duration);
        this.f59s = back;
    }

    @Override // com.daimajia.easing.BaseEasingMethod
    public Float calculate(float t, float b, float c, float d) {
        float t2 = t / (d / 2.0f);
        if (t2 < 1.0f) {
            float f = (float) (((double) this.f59s) * 1.525d);
            this.f59s = f;
            return Float.valueOf(((c / 2.0f) * t2 * t2 * (((f + 1.0f) * t2) - this.f59s)) + b);
        }
        float t3 = t2 - 2.0f;
        float f2 = (float) (((double) this.f59s) * 1.525d);
        this.f59s = f2;
        return Float.valueOf(((c / 2.0f) * ((t3 * t3 * (((f2 + 1.0f) * t3) + this.f59s)) + 2.0f)) + b);
    }
}
