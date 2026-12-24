package org.opencv.core;

/* JADX INFO: loaded from: classes33.dex */
public class Point {

    /* JADX INFO: renamed from: x */
    public double f1199x;

    /* JADX INFO: renamed from: y */
    public double f1200y;

    public Point(double x, double y) {
        this.f1199x = x;
        this.f1200y = y;
    }

    public Point() {
        this(0.0d, 0.0d);
    }

    public Point(double[] vals) {
        this();
        set(vals);
    }

    public void set(double[] vals) {
        if (vals != null) {
            this.f1199x = vals.length > 0 ? vals[0] : 0.0d;
            this.f1200y = vals.length > 1 ? vals[1] : 0.0d;
        } else {
            this.f1199x = 0.0d;
            this.f1200y = 0.0d;
        }
    }

    public Point clone() {
        return new Point(this.f1199x, this.f1200y);
    }

    public double dot(Point p) {
        return (this.f1199x * p.f1199x) + (this.f1200y * p.f1200y);
    }

    public int hashCode() {
        long temp = Double.doubleToLongBits(this.f1199x);
        int result = ((int) ((temp >>> 32) ^ temp)) + 31;
        long temp2 = Double.doubleToLongBits(this.f1200y);
        return (result * 31) + ((int) ((temp2 >>> 32) ^ temp2));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point it = (Point) obj;
        return this.f1199x == it.f1199x && this.f1200y == it.f1200y;
    }

    public boolean inside(Rect r) {
        return r.contains(this);
    }

    public String toString() {
        return "{" + this.f1199x + ", " + this.f1200y + "}";
    }
}
