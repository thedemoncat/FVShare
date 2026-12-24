package com.freevisiontech.fvmobile.widget;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.os.CountDownTimer;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class FVHitchCockCountTimer extends CountDownTimer {
    private TextView textView;

    public FVHitchCockCountTimer(long millisInFuture, long countDownInterval, TextView textView) {
        super(millisInFuture, countDownInterval);
        this.textView = textView;
    }

    @Override // android.os.CountDownTimer
    public void onTick(long millisUntilFinished) {
        if (this.textView != null) {
            this.textView.setText((millisUntilFinished / 1000) + "");
            ObjectAnimator animator = ObjectAnimator.ofFloat(this.textView, "alpha", 0.3f, 0.8f, 1.0f);
            ObjectAnimator animator2 = ObjectAnimator.ofFloat(this.textView, "scaleX", 0.5f, 2.0f, 1.0f);
            ObjectAnimator animator3 = ObjectAnimator.ofFloat(this.textView, "scaleY", 0.5f, 2.0f, 1.0f);
            AnimatorSet set = new AnimatorSet();
            set.setDuration(1000L);
            set.playTogether(animator, animator2, animator3);
            set.start();
        }
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        if (this.textView != null) {
            this.textView.setText("");
        }
    }
}
