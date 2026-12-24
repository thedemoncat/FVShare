package org.opencv.xfeatures2d;

import org.opencv.features2d.Feature2D;

/* JADX INFO: loaded from: classes33.dex */
public class StarDetector extends Feature2D {
    private static native long create_0(int i, int i2, int i3, int i4, int i5);

    private static native long create_1();

    private static native void delete(long j);

    protected StarDetector(long addr) {
        super(addr);
    }

    public static StarDetector create(int maxSize, int responseThreshold, int lineThresholdProjected, int lineThresholdBinarized, int suppressNonmaxSize) {
        StarDetector retVal = new StarDetector(create_0(maxSize, responseThreshold, lineThresholdProjected, lineThresholdBinarized, suppressNonmaxSize));
        return retVal;
    }

    public static StarDetector create() {
        StarDetector retVal = new StarDetector(create_1());
        return retVal;
    }

    @Override // org.opencv.features2d.Feature2D, org.opencv.core.Algorithm
    protected void finalize() throws Throwable {
        delete(this.nativeObj);
    }
}
