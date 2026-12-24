package org.opencv.aruco;

import org.opencv.core.Mat;
import org.opencv.core.Size;

/* JADX INFO: loaded from: classes33.dex */
public class GridBoard extends Board {
    private static native long create_0(int i, int i2, float f, float f2, long j, int i3);

    private static native long create_1(int i, int i2, float f, float f2, long j);

    private static native void delete(long j);

    private static native void draw_0(long j, double d, double d2, long j2, int i, int i2);

    private static native void draw_1(long j, double d, double d2, long j2);

    private static native double[] getGridSize_0(long j);

    private static native float getMarkerLength_0(long j);

    private static native float getMarkerSeparation_0(long j);

    protected GridBoard(long addr) {
        super(addr);
    }

    public static GridBoard create(int markersX, int markersY, float markerLength, float markerSeparation, Dictionary dictionary, int firstMarker) {
        GridBoard retVal = new GridBoard(create_0(markersX, markersY, markerLength, markerSeparation, dictionary.nativeObj, firstMarker));
        return retVal;
    }

    public static GridBoard create(int markersX, int markersY, float markerLength, float markerSeparation, Dictionary dictionary) {
        GridBoard retVal = new GridBoard(create_1(markersX, markersY, markerLength, markerSeparation, dictionary.nativeObj));
        return retVal;
    }

    public Size getGridSize() {
        Size retVal = new Size(getGridSize_0(this.nativeObj));
        return retVal;
    }

    public float getMarkerLength() {
        float retVal = getMarkerLength_0(this.nativeObj);
        return retVal;
    }

    public float getMarkerSeparation() {
        float retVal = getMarkerSeparation_0(this.nativeObj);
        return retVal;
    }

    public void draw(Size outSize, Mat img, int marginSize, int borderBits) {
        draw_0(this.nativeObj, outSize.width, outSize.height, img.nativeObj, marginSize, borderBits);
    }

    public void draw(Size outSize, Mat img) {
        draw_1(this.nativeObj, outSize.width, outSize.height, img.nativeObj);
    }

    @Override // org.opencv.aruco.Board
    protected void finalize() throws Throwable {
        delete(this.nativeObj);
    }
}
