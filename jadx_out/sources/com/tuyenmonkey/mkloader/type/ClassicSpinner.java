package com.tuyenmonkey.mkloader.type;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import com.tuyenmonkey.mkloader.model.Circle;

/* JADX INFO: loaded from: classes.dex */
public class ClassicSpinner extends LoaderView {
    private Circle[] circles;
    private int circlesSize = 8;

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void initializeObjects() {
        float size = Math.min(this.width, this.height);
        float circleRadius = size / 10.0f;
        this.circles = new Circle[this.circlesSize];
        for (int i = 0; i < this.circlesSize; i++) {
            this.circles[i] = new Circle();
            this.circles[i].setCenter(this.center.x, circleRadius);
            this.circles[i].setColor(this.color);
            this.circles[i].setAlpha(126);
            this.circles[i].setRadius(circleRadius);
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void setUpAnimation() {
        for (int i = 0; i < this.circlesSize; i++) {
            int index = i;
            ValueAnimator fadeAnimator = ValueAnimator.ofInt(126, 255, 126);
            fadeAnimator.setRepeatCount(-1);
            fadeAnimator.setDuration(1000L);
            fadeAnimator.setStartDelay(index * 120);
            fadeAnimator.addUpdateListener(new C14651(index));
            fadeAnimator.start();
        }
    }

    /* JADX INFO: renamed from: com.tuyenmonkey.mkloader.type.ClassicSpinner$1 */
    class C14651 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$index;

        C14651(int i) {
            this.val$index = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            ClassicSpinner.this.circles[this.val$index].setAlpha(((Integer) animation.getAnimatedValue()).intValue());
            if (ClassicSpinner.this.invalidateListener != null) {
                ClassicSpinner.this.invalidateListener.reDraw();
            }
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void draw(Canvas canvas) {
        for (int i = 0; i < this.circlesSize; i++) {
            canvas.save();
            canvas.rotate(i * 45, this.center.x, this.center.y);
            this.circles[i].draw(canvas);
            canvas.restore();
        }
    }
}
