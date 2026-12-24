package com.tuyenmonkey.mkloader.type;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import com.tuyenmonkey.mkloader.model.Circle;

/* JADX INFO: loaded from: classes.dex */
public class FishSpinner extends LoaderView {
    private Circle[] circles;
    private int numberOfCircle = 5;
    private float[] rotates = new float[this.numberOfCircle];

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void initializeObjects() {
        float size = Math.min(this.width, this.height);
        float circleRadius = size / 10.0f;
        this.circles = new Circle[this.numberOfCircle];
        for (int i = 0; i < this.numberOfCircle; i++) {
            this.circles[i] = new Circle();
            this.circles[i].setCenter(this.center.x, circleRadius);
            this.circles[i].setColor(this.color);
            this.circles[i].setRadius(circleRadius - ((i * circleRadius) / 6.0f));
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void setUpAnimation() {
        for (int i = 0; i < this.numberOfCircle; i++) {
            int index = i;
            ValueAnimator fadeAnimator = ValueAnimator.ofFloat(0.0f, 360.0f);
            fadeAnimator.setRepeatCount(-1);
            fadeAnimator.setDuration(1700L);
            fadeAnimator.setStartDelay(index * 100);
            fadeAnimator.addUpdateListener(new C14661(index));
            fadeAnimator.start();
        }
    }

    /* JADX INFO: renamed from: com.tuyenmonkey.mkloader.type.FishSpinner$1 */
    class C14661 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$index;

        C14661(int i) {
            this.val$index = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            FishSpinner.this.rotates[this.val$index] = ((Float) animation.getAnimatedValue()).floatValue();
            if (FishSpinner.this.invalidateListener != null) {
                FishSpinner.this.invalidateListener.reDraw();
            }
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void draw(Canvas canvas) {
        for (int i = 0; i < this.numberOfCircle; i++) {
            canvas.save();
            canvas.rotate(this.rotates[i], this.center.x, this.center.y);
            this.circles[i].draw(canvas);
            canvas.restore();
        }
    }
}
