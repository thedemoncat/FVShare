package com.tuyenmonkey.mkloader.type;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.PointF;
import com.tuyenmonkey.mkloader.exception.InvalidNumberOfPulseException;
import com.tuyenmonkey.mkloader.model.Line;

/* JADX INFO: loaded from: classes.dex */
public class Pulse extends LoaderView {
    private float lineDistance;
    private float lineWidth;
    private Line[] lines;
    private int numberOfLines;
    private float[] scaleY;

    public Pulse(int numberOfLines) throws InvalidNumberOfPulseException {
        if (numberOfLines < 3 || numberOfLines > 5) {
            throw new InvalidNumberOfPulseException();
        }
        this.numberOfLines = numberOfLines;
        this.lines = new Line[numberOfLines];
        this.scaleY = new float[numberOfLines];
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void initializeObjects() {
        this.lineWidth = this.width / (this.numberOfLines * 2);
        this.lineDistance = this.lineWidth / 4.0f;
        float firstX = ((this.width - ((this.lineWidth * this.numberOfLines) + (this.lineDistance * (this.numberOfLines - 1)))) / 2.0f) + (this.lineWidth / 2.0f);
        for (int i = 0; i < this.numberOfLines; i++) {
            this.lines[i] = new Line();
            this.lines[i].setColor(this.color);
            this.lines[i].setWidth(this.lineWidth);
            this.lines[i].setPoint1(new PointF(firstX, this.center.y - (this.height / 4.0f)));
            this.lines[i].setPoint2(new PointF(firstX, this.center.y + (this.height / 4.0f)));
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void setUpAnimation() {
        for (int i = 0; i < this.numberOfLines; i++) {
            int index = i;
            ValueAnimator scaleAnimator = ValueAnimator.ofFloat(1.0f, 1.5f, 1.0f);
            scaleAnimator.setDuration(1000L);
            scaleAnimator.setStartDelay(i * 120);
            scaleAnimator.setRepeatCount(-1);
            scaleAnimator.addUpdateListener(new C14691(index));
            scaleAnimator.start();
        }
    }

    /* JADX INFO: renamed from: com.tuyenmonkey.mkloader.type.Pulse$1 */
    class C14691 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$index;

        C14691(int i) {
            this.val$index = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            Pulse.this.scaleY[this.val$index] = ((Float) animation.getAnimatedValue()).floatValue();
            if (Pulse.this.invalidateListener != null) {
                Pulse.this.invalidateListener.reDraw();
            }
        }
    }

    @Override // com.tuyenmonkey.mkloader.type.LoaderView
    public void draw(Canvas canvas) {
        for (int i = 0; i < this.numberOfLines; i++) {
            canvas.save();
            canvas.translate(i * (this.lineWidth + this.lineDistance), 0.0f);
            canvas.scale(1.0f, this.scaleY[i], this.lines[i].getPoint1().x, this.center.y);
            this.lines[i].draw(canvas);
            canvas.restore();
        }
    }
}
