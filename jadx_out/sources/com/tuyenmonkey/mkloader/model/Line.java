package com.tuyenmonkey.mkloader.model;

import android.graphics.Canvas;
import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public class Line extends GraphicObject {
    private PointF point1;
    private PointF point2;

    public void setPoint1(PointF point1) {
        this.point1 = point1;
    }

    public void setPoint2(PointF point2) {
        this.point2 = point2;
    }

    public PointF getPoint1() {
        return this.point1;
    }

    public PointF getPoint2() {
        return this.point2;
    }

    @Override // com.tuyenmonkey.mkloader.model.GraphicObject
    public void draw(Canvas canvas) {
        canvas.drawLine(this.point1.x, this.point1.y, this.point2.x, this.point2.y, this.paint);
    }
}
