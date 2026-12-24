package com.tuyenmonkey.mkloader.type;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.PointF;
import com.tuyenmonkey.mkloader.model.Line;

/* JADX INFO: loaded from: classes.dex */
public class Radar extends LoaderView {
    private float degree;
    private Line line;

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void initializeObjects() {
        float size = Math.min(this.width, this.height);
        this.line = new Line();
        this.line.setPoint1(this.center);
        this.line.setPoint2(new PointF(0.0f, size / 2.0f));
        this.line.setColor(this.color);
        this.line.setWidth(5.0f);
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void setUpAnimation() {
        ValueAnimator animator = ValueAnimator.ofFloat(0.0f, 359.0f);
        animator.setDuration(1000L);
        animator.setRepeatCount(-1);
        animator.addUpdateListener(new C14701());
        animator.start();
    }

    /* JADX INFO: renamed from: com.tuyenmonkey.mkloader.type.Radar$1 */
    class C14701 implements ValueAnimator.AnimatorUpdateListener {
        C14701() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            Radar.this.degree = ((Float) animation.getAnimatedValue()).floatValue();
            if (Radar.this.invalidateListener != null) {
                Radar.this.invalidateListener.reDraw();
            }
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void draw(Canvas canvas) {
        canvas.save();
        canvas.rotate(this.degree, this.center.x, this.center.y);
        this.line.draw(canvas);
        canvas.restore();
    }
}
