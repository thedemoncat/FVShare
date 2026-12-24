package com.daimajia.easing.bounce;

import com.daimajia.easing.BaseEasingMethod;

/* JADX INFO: loaded from: classes37.dex */
public class BounceEaseInOut extends BaseEasingMethod {
    private BounceEaseIn mBounceEaseIn;
    private BounceEaseOut mBounceEaseOut;

    public BounceEaseInOut(float duration) {
        super(duration);
        this.mBounceEaseIn = new BounceEaseIn(duration);
        this.mBounceEaseOut = new BounceEaseOut(duration);
    }

    @Override // com.daimajia.easing.BaseEasingMethod
    public Float calculate(float t, float b, float c, float d) {
        return t < d / 2.0f ? Float.valueOf((this.mBounceEaseIn.calculate(2.0f * t, 0.0f, c, d).floatValue() * 0.5f) + b) : Float.valueOf((this.mBounceEaseOut.calculate((2.0f * t) - d, 0.0f, c, d).floatValue() * 0.5f) + (c * 0.5f) + b);
    }
}
