package com.daimajia.androidanimations.library.attention;

import android.animation.ObjectAnimator;
import android.view.View;
import com.daimajia.androidanimations.library.BaseViewAnimator;

/* JADX INFO: loaded from: classes46.dex */
public class WobbleAnimator extends BaseViewAnimator {
    @Override // com.daimajia.androidanimations.library.BaseViewAnimator
    public void prepare(View target) {
        float width = target.getWidth();
        float one = (float) (((double) width) / 100.0d);
        getAnimatorAgent().playTogether(ObjectAnimator.ofFloat(target, "translationX", 0.0f * one, (-25.0f) * one, 20.0f * one, (-15.0f) * one, 10.0f * one, (-5.0f) * one, 0.0f * one, 0.0f), ObjectAnimator.ofFloat(target, "rotation", 0.0f, -5.0f, 3.0f, -3.0f, 2.0f, -1.0f, 0.0f));
    }
}
