package com.freevisiontech.fvmobile.widget.mosaic;

/* JADX INFO: loaded from: classes33.dex */
public class Point {

    /* JADX INFO: renamed from: x */
    public float f100x;

    /* JADX INFO: renamed from: y */
    public float f101y;

    public Point(float x, float y) {
        this.f100x = x;
        this.f101y = y;
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Point m1289clone() {
        return new Point(this.f100x, this.f101y);
    }
}
