package org.opencv.xfeatures2d;

import java.util.List;
import org.opencv.core.Algorithm;
import org.opencv.core.Mat;
import org.opencv.core.MatOfFloat;
import org.opencv.utils.Converters;

/* JADX INFO: loaded from: classes33.dex */
public class PCTSignaturesSQFD extends Algorithm {
    private static native float computeQuadraticFormDistance_0(long j, long j2, long j3);

    private static native void computeQuadraticFormDistances_0(long j, long j2, long j3, long j4);

    private static native long create_0(int i, int i2, float f);

    private static native long create_1();

    private static native void delete(long j);

    protected PCTSignaturesSQFD(long addr) {
        super(addr);
    }

    public static PCTSignaturesSQFD create(int distanceFunction, int similarityFunction, float similarityParameter) {
        PCTSignaturesSQFD retVal = new PCTSignaturesSQFD(create_0(distanceFunction, similarityFunction, similarityParameter));
        return retVal;
    }

    public static PCTSignaturesSQFD create() {
        PCTSignaturesSQFD retVal = new PCTSignaturesSQFD(create_1());
        return retVal;
    }

    public float computeQuadraticFormDistance(Mat _signature0, Mat _signature1) {
        float retVal = computeQuadraticFormDistance_0(this.nativeObj, _signature0.nativeObj, _signature1.nativeObj);
        return retVal;
    }

    public void computeQuadraticFormDistances(Mat sourceSignature, List<Mat> imageSignatures, MatOfFloat distances) {
        Mat imageSignatures_mat = Converters.vector_Mat_to_Mat(imageSignatures);
        computeQuadraticFormDistances_0(this.nativeObj, sourceSignature.nativeObj, imageSignatures_mat.nativeObj, distances.nativeObj);
    }

    @Override // org.opencv.core.Algorithm
    protected void finalize() throws Throwable {
        delete(this.nativeObj);
    }
}
