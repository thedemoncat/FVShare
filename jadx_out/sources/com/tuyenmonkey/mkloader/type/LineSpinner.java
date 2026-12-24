package com.tuyenmonkey.mkloader.type;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.PointF;
import com.tuyenmonkey.mkloader.model.Line;

/* JADX INFO: loaded from: classes.dex */
public class LineSpinner extends LoaderView {
    private Line[] lines;
    private int numberOfLine = 8;

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void initializeObjects() {
        int size = Math.min(this.width, this.height);
        float lineWidth = size / 10.0f;
        this.lines = new Line[this.numberOfLine];
        for (int i = 0; i < this.numberOfLine; i++) {
            this.lines[i] = new Line();
            this.lines[i].setColor(this.color);
            this.lines[i].setAlpha(126);
            this.lines[i].setWidth(lineWidth);
            this.lines[i].setPoint1(new PointF(this.center.x, (this.center.y - (size / 2.0f)) + lineWidth));
            this.lines[i].setPoint2(new PointF(this.center.x, this.lines[i].getPoint1().y + (2.0f * lineWidth)));
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void setUpAnimation() {
        for (int i = 0; i < this.numberOfLine; i++) {
            int index = i;
            ValueAnimator fadeAnimator = ValueAnimator.ofInt(126, 255, 126);
            fadeAnimator.setRepeatCount(-1);
            fadeAnimator.setDuration(1000L);
            fadeAnimator.setStartDelay(index * 120);
            fadeAnimator.addUpdateListener(new C14671(index));
            fadeAnimator.start();
        }
    }

    /* JADX INFO: renamed from: com.tuyenmonkey.mkloader.type.LineSpinner$1 */
    class C14671 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$index;

        C14671(int i) {
            this.val$index = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            LineSpinner.this.lines[this.val$index].setAlpha(((Integer) animation.getAnimatedValue()).intValue());
            if (LineSpinner.this.invalidateListener != null) {
                LineSpinner.this.invalidateListener.reDraw();
            }
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void draw(Canvas canvas) {
        for (int i = 0; i < this.numberOfLine; i++) {
            canvas.save();
            canvas.rotate(i * 45, this.center.x, this.center.y);
            this.lines[i].draw(canvas);
            canvas.restore();
        }
    }
}
