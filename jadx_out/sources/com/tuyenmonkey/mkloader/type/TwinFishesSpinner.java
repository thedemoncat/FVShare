package com.tuyenmonkey.mkloader.type;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import com.tuyenmonkey.mkloader.model.Circle;

/* JADX INFO: loaded from: classes.dex */
public class TwinFishesSpinner extends LoaderView {
    private Circle[] circles;
    private int numberOfCircle = 10;
    private float[] rotates = new float[this.numberOfCircle];

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void initializeObjects() {
        float size = Math.min(this.width, this.height);
        float circleRadius = size / 10.0f;
        this.circles = new Circle[this.numberOfCircle];
        for (int i = 0; i < this.numberOfCircle / 2; i++) {
            this.circles[i] = new Circle();
            this.circles[i].setCenter(this.center.x, circleRadius);
            this.circles[i].setColor(this.color);
            this.circles[i].setRadius(circleRadius - ((i * circleRadius) / 6.0f));
        }
        for (int i2 = this.numberOfCircle / 2; i2 < this.numberOfCircle; i2++) {
            this.circles[i2] = new Circle();
            this.circles[i2].setCenter(this.center.x, size - circleRadius);
            this.circles[i2].setColor(this.color);
            this.circles[i2].setRadius(circleRadius - (((i2 - 5) * circleRadius) / 6.0f));
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void setUpAnimation() {
        for (int i = 0; i < this.numberOfCircle; i++) {
            int index = i;
            ValueAnimator fadeAnimator = ValueAnimator.ofFloat(0.0f, 360.0f);
            fadeAnimator.setRepeatCount(-1);
            fadeAnimator.setDuration(1700L);
            fadeAnimator.setStartDelay((index >= 5 ? index - 5 : index) * 100);
            fadeAnimator.addUpdateListener(new C14731(index));
            fadeAnimator.start();
        }
    }

    /* JADX INFO: renamed from: com.tuyenmonkey.mkloader.type.TwinFishesSpinner$1 */
    class C14731 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$index;

        C14731(int i) {
            this.val$index = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            TwinFishesSpinner.this.rotates[this.val$index] = ((Float) animation.getAnimatedValue()).floatValue();
            if (TwinFishesSpinner.this.invalidateListener != null) {
                TwinFishesSpinner.this.invalidateListener.reDraw();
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
