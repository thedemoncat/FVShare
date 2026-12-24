package org.opencv.core;

/* JADX INFO: loaded from: classes33.dex */
public class Rect {
    public int height;
    public int width;

    /* JADX INFO: renamed from: x */
    public int f1204x;

    /* JADX INFO: renamed from: y */
    public int f1205y;

    public Rect(int x, int y, int width, int height) {
        this.f1204x = x;
        this.f1205y = y;
        this.width = width;
        this.height = height;
    }

    public Rect() {
        this(0, 0, 0, 0);
    }

    public Rect(Point p1, Point p2) {
        this.f1204x = (int) (p1.f1199x < p2.f1199x ? p1.f1199x : p2.f1199x);
        this.f1205y = (int) (p1.f1200y < p2.f1200y ? p1.f1200y : p2.f1200y);
        this.width = ((int) (p1.f1199x > p2.f1199x ? p1.f1199x : p2.f1199x)) - this.f1204x;
        this.height = ((int) (p1.f1200y > p2.f1200y ? p1.f1200y : p2.f1200y)) - this.f1205y;
    }

    public Rect(Point p, Size s) {
        this((int) p.f1199x, (int) p.f1200y, (int) s.width, (int) s.height);
    }

    public Rect(double[] vals) {
        set(vals);
    }

    public void set(double[] vals) {
        if (vals != null) {
            this.f1204x = vals.length > 0 ? (int) vals[0] : 0;
            this.f1205y = vals.length > 1 ? (int) vals[1] : 0;
            this.width = vals.length > 2 ? (int) vals[2] : 0;
            this.height = vals.length > 3 ? (int) vals[3] : 0;
            return;
        }
        this.f1204x = 0;
        this.f1205y = 0;
        this.width = 0;
        this.height = 0;
    }

    public Rect clone() {
        return new Rect(this.f1204x, this.f1205y, this.width, this.height);
    }

    /* JADX INFO: renamed from: tl */
    public Point m1250tl() {
        return new Point(this.f1204x, this.f1205y);
    }

    /* JADX INFO: renamed from: br */
    public Point m1249br() {
        return new Point(this.f1204x + this.width, this.f1205y + this.height);
    }

    public Size size() {
        return new Size(this.width, this.height);
    }

    public double area() {
        return this.width * this.height;
    }

    public boolean contains(Point p) {
        return ((double) this.f1204x) <= p.f1199x && p.f1199x < ((double) (this.f1204x + this.width)) && ((double) this.f1205y) <= p.f1200y && p.f1200y < ((double) (this.f1205y + this.height));
    }

    public int hashCode() {
        long temp = Double.doubleToLongBits(this.height);
        int result = ((int) ((temp >>> 32) ^ temp)) + 31;
        long temp2 = Double.doubleToLongBits(this.width);
        int result2 = (result * 31) + ((int) ((temp2 >>> 32) ^ temp2));
        long temp3 = Double.doubleToLongBits(this.f1204x);
        int result3 = (result2 * 31) + ((int) ((temp3 >>> 32) ^ temp3));
        long temp4 = Double.doubleToLongBits(this.f1205y);
        return (result3 * 31) + ((int) ((temp4 >>> 32) ^ temp4));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rect)) {
            return false;
        }
        Rect it = (Rect) obj;
        return this.f1204x == it.f1204x && this.f1205y == it.f1205y && this.width == it.width && this.height == it.height;
    }

    public String toString() {
        return "{" + this.f1204x + ", " + this.f1205y + ", " + this.width + "x" + this.height + "}";
    }
}
