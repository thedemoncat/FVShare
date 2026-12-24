package com.freevisiontech.cameralib;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.NonNull;
import android.support.v4.util.SparseArrayCompat;

/* JADX INFO: loaded from: classes33.dex */
public class AspectRatio implements Comparable<AspectRatio>, Parcelable {

    /* JADX INFO: renamed from: mX */
    private final int f61mX;

    /* JADX INFO: renamed from: mY */
    private final int f62mY;
    private static final SparseArrayCompat<SparseArrayCompat<AspectRatio>> sCache = new SparseArrayCompat<>(16);
    public static final Parcelable.Creator<AspectRatio> CREATOR = new C04691();

    /* JADX INFO: renamed from: of */
    public static AspectRatio m12of(int x, int y) {
        int gcd = gcd(x, y);
        int x2 = x / gcd;
        int y2 = y / gcd;
        SparseArrayCompat<AspectRatio> arrayX = sCache.get(x2);
        if (arrayX == null) {
            AspectRatio ratio = new AspectRatio(x2, y2);
            SparseArrayCompat<AspectRatio> arrayX2 = new SparseArrayCompat<>();
            arrayX2.put(y2, ratio);
            sCache.put(x2, arrayX2);
            return ratio;
        }
        AspectRatio ratio2 = arrayX.get(y2);
        if (ratio2 == null) {
            ratio2 = new AspectRatio(x2, y2);
            arrayX.put(y2, ratio2);
        }
        return ratio2;
    }

    public static AspectRatio parse(String s) {
        int position = s.indexOf(58);
        if (position == -1) {
            throw new IllegalArgumentException("Malformed aspect ratio: " + s);
        }
        try {
            int x = Integer.parseInt(s.substring(0, position));
            int y = Integer.parseInt(s.substring(position + 1));
            return m12of(x, y);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed aspect ratio: " + s, e);
        }
    }

    private AspectRatio(int x, int y) {
        this.f61mX = x;
        this.f62mY = y;
    }

    public int getX() {
        return this.f61mX;
    }

    public int getY() {
        return this.f62mY;
    }

    public boolean matches(Size size) {
        int gcd = gcd(size.getWidth(), size.getHeight());
        int x = size.getWidth() / gcd;
        int y = size.getHeight() / gcd;
        return this.f61mX == x && this.f62mY == y;
    }

    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (this == o) {
            return true;
        }
        if (!(o instanceof AspectRatio)) {
            return false;
        }
        AspectRatio ratio = (AspectRatio) o;
        return this.f61mX == ratio.f61mX && this.f62mY == ratio.f62mY;
    }

    public String toString() {
        return this.f61mX + ":" + this.f62mY;
    }

    public float toFloat() {
        return this.f61mX / this.f62mY;
    }

    public int hashCode() {
        return this.f62mY ^ ((this.f61mX << 16) | (this.f61mX >>> 16));
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull AspectRatio another) {
        if (equals(another)) {
            return 0;
        }
        if (toFloat() - another.toFloat() > 0.0f) {
            return 1;
        }
        return -1;
    }

    public AspectRatio inverse() {
        return m12of(this.f62mY, this.f61mX);
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int c = b;
            b = a % b;
            a = c;
        }
        return a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f61mX);
        dest.writeInt(this.f62mY);
    }

    /* JADX INFO: renamed from: com.freevisiontech.cameralib.AspectRatio$1 */
    static class C04691 implements Parcelable.Creator<AspectRatio> {
        C04691() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AspectRatio createFromParcel(Parcel source) {
            int x = source.readInt();
            int y = source.readInt();
            return AspectRatio.m12of(x, y);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AspectRatio[] newArray(int size) {
            return new AspectRatio[size];
        }
    }
}
