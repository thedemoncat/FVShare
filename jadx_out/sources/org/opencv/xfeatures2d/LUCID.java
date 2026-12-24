package org.opencv.xfeatures2d;

import org.opencv.features2d.Feature2D;

/* JADX INFO: loaded from: classes33.dex */
public class LUCID extends Feature2D {
    private static native long create_0(int i, int i2);

    private static native long create_1();

    private static native void delete(long j);

    protected LUCID(long addr) {
        super(addr);
    }

    public static LUCID create(int lucid_kernel, int blur_kernel) {
        LUCID retVal = new LUCID(create_0(lucid_kernel, blur_kernel));
        return retVal;
    }

    public static LUCID create() {
        LUCID retVal = new LUCID(create_1());
        return retVal;
    }

    @Override // org.opencv.features2d.Feature2D, org.opencv.core.Algorithm
    protected void finalize() throws Throwable {
        delete(this.nativeObj);
    }
}
