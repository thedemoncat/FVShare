package com.freevisiontech.cameralib;

import android.support.annotation.NonNull;

/* JADX INFO: loaded from: classes33.dex */
public class Size implements Comparable<Size> {
    private final int mHeight;
    private final int mWidth;

    public static Size FromSize(android.util.Size size) {
        Size s = new Size(size.getWidth(), size.getHeight());
        return s;
    }

    public Size(int width, int height) {
        this.mWidth = width;
        this.mHeight = height;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public boolean equals(Object o) {
        if (o == null) {
            return false;
        }
        if (this == o) {
            return true;
        }
        if (!(o instanceof Size)) {
            return false;
        }
        Size size = (Size) o;
        return this.mWidth == size.mWidth && this.mHeight == size.mHeight;
    }

    public String toString() {
        return this.mWidth + "x" + this.mHeight;
    }

    public int hashCode() {
        return this.mHeight ^ ((this.mWidth << 16) | (this.mWidth >>> 16));
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull Size another) {
        return (this.mWidth * this.mHeight) - (another.mWidth * another.mHeight);
    }

    public android.util.Size toSize() {
        return new android.util.Size(this.mWidth, this.mHeight);
    }
}
