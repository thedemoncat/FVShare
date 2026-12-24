package org.opencv.phase_unwrapping;

import org.opencv.core.Mat;

/* JADX INFO: loaded from: classes33.dex */
public class HistogramPhaseUnwrapping extends PhaseUnwrapping {
    private static native void delete(long j);

    private static native void getInverseReliabilityMap_0(long j, long j2);

    protected HistogramPhaseUnwrapping(long addr) {
        super(addr);
    }

    public void getInverseReliabilityMap(Mat reliabilityMap) {
        getInverseReliabilityMap_0(this.nativeObj, reliabilityMap.nativeObj);
    }

    @Override // org.opencv.phase_unwrapping.PhaseUnwrapping, org.opencv.core.Algorithm
    protected void finalize() throws Throwable {
        delete(this.nativeObj);
    }
}
