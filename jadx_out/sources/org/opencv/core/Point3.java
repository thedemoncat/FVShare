package org.opencv.core;

/* JADX INFO: loaded from: classes33.dex */
public class Point3 {

    /* JADX INFO: renamed from: x */
    public double f1201x;

    /* JADX INFO: renamed from: y */
    public double f1202y;

    /* JADX INFO: renamed from: z */
    public double f1203z;

    public Point3(double x, double y, double z) {
        this.f1201x = x;
        this.f1202y = y;
        this.f1203z = z;
    }

    public Point3() {
        this(0.0d, 0.0d, 0.0d);
    }

    public Point3(Point p) {
        this.f1201x = p.f1199x;
        this.f1202y = p.f1200y;
        this.f1203z = 0.0d;
    }

    public Point3(double[] vals) {
        this();
        set(vals);
    }

    public void set(double[] vals) {
        if (vals != null) {
            this.f1201x = vals.length > 0 ? vals[0] : 0.0d;
            this.f1202y = vals.length > 1 ? vals[1] : 0.0d;
            this.f1203z = vals.length > 2 ? vals[2] : 0.0d;
        } else {
            this.f1201x = 0.0d;
            this.f1202y = 0.0d;
            this.f1203z = 0.0d;
        }
    }

    public Point3 clone() {
        return new Point3(this.f1201x, this.f1202y, this.f1203z);
    }

    public double dot(Point3 p) {
        return (this.f1201x * p.f1201x) + (this.f1202y * p.f1202y) + (this.f1203z * p.f1203z);
    }

    public Point3 cross(Point3 p) {
        return new Point3((this.f1202y * p.f1203z) - (this.f1203z * p.f1202y), (this.f1203z * p.f1201x) - (this.f1201x * p.f1203z), (this.f1201x * p.f1202y) - (this.f1202y * p.f1201x));
    }

    public int hashCode() {
        long temp = Double.doubleToLongBits(this.f1201x);
        int result = ((int) ((temp >>> 32) ^ temp)) + 31;
        long temp2 = Double.doubleToLongBits(this.f1202y);
        int result2 = (result * 31) + ((int) ((temp2 >>> 32) ^ temp2));
        long temp3 = Double.doubleToLongBits(this.f1203z);
        return (result2 * 31) + ((int) ((temp3 >>> 32) ^ temp3));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Point3)) {
            return false;
        }
        Point3 it = (Point3) obj;
        return this.f1201x == it.f1201x && this.f1202y == it.f1202y && this.f1203z == it.f1203z;
    }

    public String toString() {
        return "{" + this.f1201x + ", " + this.f1202y + ", " + this.f1203z + "}";
    }
}
