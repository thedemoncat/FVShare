package com.tuyenmonkey.mkloader.type;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import com.tuyenmonkey.mkloader.model.Circle;

/* JADX INFO: loaded from: classes.dex */
public class Worm extends LoaderView {
    private Circle[] circles;
    private float radius;
    private int circlesSize = 5;
    private int[] transformations = {-2, -1, 0, 1, 2};

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void initializeObjects() {
        this.circles = new Circle[this.circlesSize];
        this.radius = (this.width / 10.0f) - (this.width / 100.0f);
        for (int i = 0; i < this.circlesSize; i++) {
            this.circles[i] = new Circle();
            this.circles[i].setColor(this.color);
            this.circles[i].setRadius(this.radius);
            this.circles[i].setCenter(this.center.x, this.center.y);
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void setUpAnimation() {
        for (int i = 0; i < this.circlesSize; i++) {
            int index = i;
            ValueAnimator translateAnimator = ValueAnimator.ofFloat(this.center.y, this.height / 4.0f, (this.height * 3) / 4.0f, this.center.y);
            translateAnimator.setDuration(1000L);
            translateAnimator.setStartDelay(index * 120);
            translateAnimator.setRepeatCount(-1);
            translateAnimator.addUpdateListener(new C14751(index));
            translateAnimator.start();
        }
    }

    /* JADX INFO: renamed from: com.tuyenmonkey.mkloader.type.Worm$1 */
    class C14751 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$index;

        C14751(int i) {
            this.val$index = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            Worm.this.circles[this.val$index].setCenter(Worm.this.center.x, ((Float) animation.getAnimatedValue()).floatValue());
            if (Worm.this.invalidateListener != null) {
                Worm.this.invalidateListener.reDraw();
            }
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void draw(Canvas canvas) {
        for (int i = 0; i < this.circlesSize; i++) {
            canvas.save();
            canvas.translate(2.0f * this.radius * this.transformations[i], 0.0f);
            this.circles[i].draw(canvas);
            canvas.restore();
        }
    }
}
