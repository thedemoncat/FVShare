package com.tuyenmonkey.mkloader.type;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.tuyenmonkey.mkloader.model.Arc;

/* JADX INFO: loaded from: classes.dex */
public class PhoneWave extends LoaderView {
    private Arc[] arcs;
    private int numberOfArc = 3;

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void initializeObjects() {
        float r = Math.min(this.width, this.height) / 2.0f;
        this.arcs = new Arc[this.numberOfArc];
        for (int i = 0; i < this.numberOfArc; i++) {
            float d = (r / 4.0f) + ((i * r) / 4.0f);
            this.arcs[i] = new Arc();
            this.arcs[i].setColor(this.color);
            this.arcs[i].setAlpha(126);
            this.arcs[i].setOval(new RectF(this.center.x - d, (this.center.y - d) + (r / 3.0f), this.center.x + d, this.center.y + d + (r / 3.0f)));
            this.arcs[i].setStartAngle(225.0f);
            this.arcs[i].setSweepAngle(90.0f);
            this.arcs[i].setStyle(Paint.Style.STROKE);
            this.arcs[i].setWidth(r / 10.0f);
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void setUpAnimation() {
        for (int i = 0; i < this.numberOfArc; i++) {
            int index = i;
            ValueAnimator fadeAnimator = ValueAnimator.ofInt(126, 255, 126);
            fadeAnimator.setRepeatCount(-1);
            fadeAnimator.setDuration(1000L);
            fadeAnimator.setStartDelay(i * 120);
            fadeAnimator.addUpdateListener(new C14681(index));
            fadeAnimator.start();
        }
    }

    /* JADX INFO: renamed from: com.tuyenmonkey.mkloader.type.PhoneWave$1 */
    class C14681 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$index;

        C14681(int i) {
            this.val$index = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            PhoneWave.this.arcs[this.val$index].setAlpha(((Integer) animation.getAnimatedValue()).intValue());
            if (PhoneWave.this.invalidateListener != null) {
                PhoneWave.this.invalidateListener.reDraw();
            }
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void draw(Canvas canvas) {
        for (int i = 0; i < this.numberOfArc; i++) {
            this.arcs[i].draw(canvas);
        }
    }
}
