package org.opencv.xfeatures2d;

import org.opencv.features2d.Feature2D;

/* JADX INFO: loaded from: classes33.dex */
public class BoostDesc extends Feature2D {
    private static native long create_0(int i, boolean z, float f);

    private static native long create_1();

    private static native void delete(long j);

    protected BoostDesc(long addr) {
        super(addr);
    }

    public static BoostDesc create(int desc, boolean use_scale_orientation, float scale_factor) {
        BoostDesc retVal = new BoostDesc(create_0(desc, use_scale_orientation, scale_factor));
        return retVal;
    }

    public static BoostDesc create() {
        BoostDesc retVal = new BoostDesc(create_1());
        return retVal;
    }

    @Override // org.opencv.features2d.Feature2D, org.opencv.core.Algorithm
    protected void finalize() throws Throwable {
        delete(this.nativeObj);
    }
}
