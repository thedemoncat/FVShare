package com.tuyenmonkey.mkloader.type;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import com.tuyenmonkey.mkloader.model.Arc;

/* JADX INFO: loaded from: classes.dex */
public class Whirlpool extends LoaderView {
    private Arc[] arcs;
    private int numberOfArc = 3;
    private float[] rotates;

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void initializeObjects() {
        float r = Math.min(this.width, this.height) / 2.0f;
        this.arcs = new Arc[this.numberOfArc];
        this.rotates = new float[this.numberOfArc];
        for (int i = 0; i < this.numberOfArc; i++) {
            float d = (r / 4.0f) + ((i * r) / 4.0f);
            this.arcs[i] = new Arc();
            this.arcs[i].setColor(this.color);
            this.arcs[i].setOval(new RectF(this.center.x - d, this.center.y - d, this.center.x + d, this.center.y + d));
            this.arcs[i].setStartAngle(i * 45);
            this.arcs[i].setSweepAngle((i * 45) + 90);
            this.arcs[i].setStyle(Paint.Style.STROKE);
            this.arcs[i].setWidth(r / 10.0f);
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void setUpAnimation() {
        for (int i = this.numberOfArc - 1; i >= 0; i--) {
            int index = i;
            float[] fArr = new float[2];
            fArr[0] = this.arcs[i].getStartAngle();
            fArr[1] = ((i % 2 == 0 ? -1 : 1) * 360) + this.arcs[i].getStartAngle();
            ValueAnimator fadeAnimator = ValueAnimator.ofFloat(fArr);
            fadeAnimator.setRepeatCount(-1);
            fadeAnimator.setDuration((i + 1) * 500);
            fadeAnimator.addUpdateListener(new C14741(index));
            fadeAnimator.start();
        }
    }

    /* JADX INFO: renamed from: com.tuyenmonkey.mkloader.type.Whirlpool$1 */
    class C14741 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$index;

        C14741(int i) {
            this.val$index = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            Whirlpool.this.rotates[this.val$index] = ((Float) animation.getAnimatedValue()).floatValue();
            if (Whirlpool.this.invalidateListener != null) {
                Whirlpool.this.invalidateListener.reDraw();
            }
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void draw(Canvas canvas) {
        for (int i = 0; i < this.numberOfArc; i++) {
            canvas.save();
            canvas.rotate(this.rotates[i], this.center.x, this.center.y);
            this.arcs[i].draw(canvas);
            canvas.restore();
        }
    }
}
