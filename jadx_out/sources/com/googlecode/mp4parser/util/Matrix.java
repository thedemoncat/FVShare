package com.googlecode.mp4parser.util;

import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes16.dex */
public class Matrix {

    /* JADX INFO: renamed from: a */
    double f141a;

    /* JADX INFO: renamed from: b */
    double f142b;

    /* JADX INFO: renamed from: c */
    double f143c;

    /* JADX INFO: renamed from: d */
    double f144d;

    /* JADX INFO: renamed from: tx */
    double f145tx;

    /* JADX INFO: renamed from: ty */
    double f146ty;

    /* JADX INFO: renamed from: u */
    double f147u;

    /* JADX INFO: renamed from: v */
    double f148v;

    /* JADX INFO: renamed from: w */
    double f149w;
    public static final Matrix ROTATE_0 = new Matrix(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_90 = new Matrix(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_180 = new Matrix(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    public static final Matrix ROTATE_270 = new Matrix(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);

    public Matrix(double a, double b, double c, double d, double u, double v, double w, double tx, double ty) {
        this.f147u = u;
        this.f148v = v;
        this.f149w = w;
        this.f141a = a;
        this.f142b = b;
        this.f143c = c;
        this.f144d = d;
        this.f145tx = tx;
        this.f146ty = ty;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Matrix matrix = (Matrix) o;
        return Double.compare(matrix.f141a, this.f141a) == 0 && Double.compare(matrix.f142b, this.f142b) == 0 && Double.compare(matrix.f143c, this.f143c) == 0 && Double.compare(matrix.f144d, this.f144d) == 0 && Double.compare(matrix.f145tx, this.f145tx) == 0 && Double.compare(matrix.f146ty, this.f146ty) == 0 && Double.compare(matrix.f147u, this.f147u) == 0 && Double.compare(matrix.f148v, this.f148v) == 0 && Double.compare(matrix.f149w, this.f149w) == 0;
    }

    public int hashCode() {
        long temp = Double.doubleToLongBits(this.f147u);
        int result = (int) ((temp >>> 32) ^ temp);
        long temp2 = Double.doubleToLongBits(this.f148v);
        int result2 = (result * 31) + ((int) ((temp2 >>> 32) ^ temp2));
        long temp3 = Double.doubleToLongBits(this.f149w);
        int result3 = (result2 * 31) + ((int) ((temp3 >>> 32) ^ temp3));
        long temp4 = Double.doubleToLongBits(this.f141a);
        int result4 = (result3 * 31) + ((int) ((temp4 >>> 32) ^ temp4));
        long temp5 = Double.doubleToLongBits(this.f142b);
        int result5 = (result4 * 31) + ((int) ((temp5 >>> 32) ^ temp5));
        long temp6 = Double.doubleToLongBits(this.f143c);
        int result6 = (result5 * 31) + ((int) ((temp6 >>> 32) ^ temp6));
        long temp7 = Double.doubleToLongBits(this.f144d);
        int result7 = (result6 * 31) + ((int) ((temp7 >>> 32) ^ temp7));
        long temp8 = Double.doubleToLongBits(this.f145tx);
        int result8 = (result7 * 31) + ((int) ((temp8 >>> 32) ^ temp8));
        long temp9 = Double.doubleToLongBits(this.f146ty);
        return (result8 * 31) + ((int) ((temp9 >>> 32) ^ temp9));
    }

    public String toString() {
        if (equals(ROTATE_0)) {
            return "Rotate 0°";
        }
        if (equals(ROTATE_90)) {
            return "Rotate 90°";
        }
        if (equals(ROTATE_180)) {
            return "Rotate 180°";
        }
        if (equals(ROTATE_270)) {
            return "Rotate 270°";
        }
        return "Matrix{u=" + this.f147u + ", v=" + this.f148v + ", w=" + this.f149w + ", a=" + this.f141a + ", b=" + this.f142b + ", c=" + this.f143c + ", d=" + this.f144d + ", tx=" + this.f145tx + ", ty=" + this.f146ty + '}';
    }

    public static Matrix fromFileOrder(double a, double b, double u, double c, double d, double v, double tx, double ty, double w) {
        return new Matrix(a, b, c, d, u, v, w, tx, ty);
    }

    public static Matrix fromByteBuffer(ByteBuffer byteBuffer) {
        return fromFileOrder(IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint1616(byteBuffer), IsoTypeReader.readFixedPoint0230(byteBuffer));
    }

    public void getContent(ByteBuffer byteBuffer) {
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f141a);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f142b);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f147u);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f143c);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f144d);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f148v);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f145tx);
        IsoTypeWriter.writeFixedPoint1616(byteBuffer, this.f146ty);
        IsoTypeWriter.writeFixedPoint0230(byteBuffer, this.f149w);
    }
}
