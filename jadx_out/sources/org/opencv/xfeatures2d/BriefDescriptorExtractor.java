package org.opencv.xfeatures2d;

import org.opencv.features2d.Feature2D;

/* JADX INFO: loaded from: classes33.dex */
public class BriefDescriptorExtractor extends Feature2D {
    private static native long create_0(int i, boolean z);

    private static native long create_1();

    private static native void delete(long j);

    protected BriefDescriptorExtractor(long addr) {
        super(addr);
    }

    public static BriefDescriptorExtractor create(int bytes, boolean use_orientation) {
        BriefDescriptorExtractor retVal = new BriefDescriptorExtractor(create_0(bytes, use_orientation));
        return retVal;
    }

    public static BriefDescriptorExtractor create() {
        BriefDescriptorExtractor retVal = new BriefDescriptorExtractor(create_1());
        return retVal;
    }

    @Override // org.opencv.features2d.Feature2D, org.opencv.core.Algorithm
    protected void finalize() throws Throwable {
        delete(this.nativeObj);
    }
}
