package jp.p006co.cyberagent.android.gpuimage;

import android.graphics.Point;
import android.graphics.PointF;
import android.opengl.GLES20;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class GPUImageToneCurveFilter extends GPUImageFilter {
    public static final String TONE_CURVE_FRAGMENT_SHADER = " varying highp vec2 textureCoordinate;\n uniform sampler2D inputImageTexture;\n uniform sampler2D toneCurveTexture;\n\n void main()\n {\n     lowp vec4 textureColor = texture2D(inputImageTexture, textureCoordinate);\n     lowp float redCurveValue = texture2D(toneCurveTexture, vec2(textureColor.r, 0.0)).r;\n     lowp float greenCurveValue = texture2D(toneCurveTexture, vec2(textureColor.g, 0.0)).g;\n     lowp float blueCurveValue = texture2D(toneCurveTexture, vec2(textureColor.b, 0.0)).b;\n\n     gl_FragColor = vec4(redCurveValue, greenCurveValue, blueCurveValue, textureColor.a);\n }";
    private PointF[] mBlueControlPoints;
    private ArrayList<Float> mBlueCurve;
    private PointF[] mGreenControlPoints;
    private ArrayList<Float> mGreenCurve;
    private PointF[] mRedControlPoints;
    private ArrayList<Float> mRedCurve;
    private PointF[] mRgbCompositeControlPoints;
    private ArrayList<Float> mRgbCompositeCurve;
    private int[] mToneCurveTexture;
    private int mToneCurveTextureUniformLocation;

    public GPUImageToneCurveFilter() {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", " varying highp vec2 textureCoordinate;\n uniform sampler2D inputImageTexture;\n uniform sampler2D toneCurveTexture;\n\n void main()\n {\n     lowp vec4 textureColor = texture2D(inputImageTexture, textureCoordinate);\n     lowp float redCurveValue = texture2D(toneCurveTexture, vec2(textureColor.r, 0.0)).r;\n     lowp float greenCurveValue = texture2D(toneCurveTexture, vec2(textureColor.g, 0.0)).g;\n     lowp float blueCurveValue = texture2D(toneCurveTexture, vec2(textureColor.b, 0.0)).b;\n\n     gl_FragColor = vec4(redCurveValue, greenCurveValue, blueCurveValue, textureColor.a);\n }");
        this.mToneCurveTexture = new int[]{-1};
        PointF[] defaultCurvePoints = {new PointF(0.0f, 0.0f), new PointF(0.5f, 0.5f), new PointF(1.0f, 1.0f)};
        this.mRgbCompositeControlPoints = defaultCurvePoints;
        this.mRedControlPoints = defaultCurvePoints;
        this.mGreenControlPoints = defaultCurvePoints;
        this.mBlueControlPoints = defaultCurvePoints;
    }

    @Override // jp.p006co.cyberagent.android.gpuimage.GPUImageFilter
    public void onInit() {
        super.onInit();
        this.mToneCurveTextureUniformLocation = GLES20.glGetUniformLocation(getProgram(), "toneCurveTexture");
        GLES20.glActiveTexture(33987);
        GLES20.glGenTextures(1, this.mToneCurveTexture, 0);
        GLES20.glBindTexture(3553, this.mToneCurveTexture[0]);
        GLES20.glTexParameteri(3553, 10241, 9729);
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10242, 33071);
        GLES20.glTexParameteri(3553, 10243, 33071);
    }

    @Override // jp.p006co.cyberagent.android.gpuimage.GPUImageFilter
    public void onInitialized() {
        super.onInitialized();
        setRgbCompositeControlPoints(this.mRgbCompositeControlPoints);
        setRedControlPoints(this.mRedControlPoints);
        setGreenControlPoints(this.mGreenControlPoints);
        setBlueControlPoints(this.mBlueControlPoints);
    }

    @Override // jp.p006co.cyberagent.android.gpuimage.GPUImageFilter
    protected void onDrawArraysPre() {
        if (this.mToneCurveTexture[0] != -1) {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, this.mToneCurveTexture[0]);
            GLES20.glUniform1i(this.mToneCurveTextureUniformLocation, 3);
        }
    }

    public void setFromCurveFileInputStream(InputStream input) {
        try {
            readShort(input);
            int totalCurves = readShort(input);
            ArrayList<PointF[]> curves = new ArrayList<>(totalCurves);
            for (int i = 0; i < totalCurves; i++) {
                int i2 = readShort(input);
                PointF[] points = new PointF[i2];
                for (int j = 0; j < i2; j++) {
                    short y = readShort(input);
                    short x = readShort(input);
                    points[j] = new PointF(x * 0.003921569f, y * 0.003921569f);
                }
                curves.add(points);
            }
            input.close();
            this.mRgbCompositeControlPoints = curves.get(0);
            this.mRedControlPoints = curves.get(1);
            this.mGreenControlPoints = curves.get(2);
            this.mBlueControlPoints = curves.get(3);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private short readShort(InputStream input) throws IOException {
        return (short) ((input.read() << 8) | input.read());
    }

    public void setRgbCompositeControlPoints(PointF[] points) {
        this.mRgbCompositeControlPoints = points;
        this.mRgbCompositeCurve = createSplineCurve(this.mRgbCompositeControlPoints);
        updateToneCurveTexture();
    }

    public void setRedControlPoints(PointF[] points) {
        this.mRedControlPoints = points;
        this.mRedCurve = createSplineCurve(this.mRedControlPoints);
        updateToneCurveTexture();
    }

    public void setGreenControlPoints(PointF[] points) {
        this.mGreenControlPoints = points;
        this.mGreenCurve = createSplineCurve(this.mGreenControlPoints);
        updateToneCurveTexture();
    }

    public void setBlueControlPoints(PointF[] points) {
        this.mBlueControlPoints = points;
        this.mBlueCurve = createSplineCurve(this.mBlueControlPoints);
        updateToneCurveTexture();
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageToneCurveFilter$1 */
    class RunnableC16741 implements Runnable {
        RunnableC16741() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glActiveTexture(33987);
            GLES20.glBindTexture(3553, GPUImageToneCurveFilter.this.mToneCurveTexture[0]);
            if (GPUImageToneCurveFilter.this.mRedCurve.size() >= 256 && GPUImageToneCurveFilter.this.mGreenCurve.size() >= 256 && GPUImageToneCurveFilter.this.mBlueCurve.size() >= 256 && GPUImageToneCurveFilter.this.mRgbCompositeCurve.size() >= 256) {
                byte[] toneCurveByteArray = new byte[1024];
                for (int currentCurveIndex = 0; currentCurveIndex < 256; currentCurveIndex++) {
                    toneCurveByteArray[(currentCurveIndex * 4) + 2] = (byte) (((int) Math.min(Math.max(((Float) GPUImageToneCurveFilter.this.mRgbCompositeCurve.get(currentCurveIndex)).floatValue() + currentCurveIndex + ((Float) GPUImageToneCurveFilter.this.mBlueCurve.get(currentCurveIndex)).floatValue(), 0.0f), 255.0f)) & 255);
                    toneCurveByteArray[(currentCurveIndex * 4) + 1] = (byte) (((int) Math.min(Math.max(((Float) GPUImageToneCurveFilter.this.mRgbCompositeCurve.get(currentCurveIndex)).floatValue() + currentCurveIndex + ((Float) GPUImageToneCurveFilter.this.mGreenCurve.get(currentCurveIndex)).floatValue(), 0.0f), 255.0f)) & 255);
                    toneCurveByteArray[currentCurveIndex * 4] = (byte) (((int) Math.min(Math.max(((Float) GPUImageToneCurveFilter.this.mRgbCompositeCurve.get(currentCurveIndex)).floatValue() + currentCurveIndex + ((Float) GPUImageToneCurveFilter.this.mRedCurve.get(currentCurveIndex)).floatValue(), 0.0f), 255.0f)) & 255);
                    toneCurveByteArray[(currentCurveIndex * 4) + 3] = -1;
                }
                GLES20.glTexImage2D(3553, 0, 6408, 256, 1, 0, 6408, 5121, ByteBuffer.wrap(toneCurveByteArray));
            }
        }
    }

    private void updateToneCurveTexture() {
        runOnDraw(new RunnableC16741());
    }

    private ArrayList<Float> createSplineCurve(PointF[] points) {
        if (points == null || points.length <= 0) {
            return null;
        }
        PointF[] pointsSorted = (PointF[]) points.clone();
        Arrays.sort(pointsSorted, new C16752());
        Point[] convertedPoints = new Point[pointsSorted.length];
        for (int i = 0; i < points.length; i++) {
            PointF point = pointsSorted[i];
            convertedPoints[i] = new Point((int) (point.x * 255.0f), (int) (point.y * 255.0f));
        }
        ArrayList<Point> splinePoints = createSplineCurve2(convertedPoints);
        Point firstSplinePoint = splinePoints.get(0);
        if (firstSplinePoint.x > 0) {
            for (int i2 = firstSplinePoint.x; i2 >= 0; i2--) {
                splinePoints.add(0, new Point(i2, 0));
            }
        }
        Point lastSplinePoint = splinePoints.get(splinePoints.size() - 1);
        if (lastSplinePoint.x < 255) {
            for (int i3 = lastSplinePoint.x + 1; i3 <= 255; i3++) {
                splinePoints.add(new Point(i3, 255));
            }
        }
        ArrayList<Float> preparedSplinePoints = new ArrayList<>(splinePoints.size());
        for (Point newPoint : splinePoints) {
            Point origPoint = new Point(newPoint.x, newPoint.x);
            float distance = (float) Math.sqrt(Math.pow(origPoint.x - newPoint.x, 2.0d) + Math.pow(origPoint.y - newPoint.y, 2.0d));
            if (origPoint.y > newPoint.y) {
                distance = -distance;
            }
            preparedSplinePoints.add(Float.valueOf(distance));
        }
        return preparedSplinePoints;
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageToneCurveFilter$2 */
    class C16752 implements Comparator<PointF> {
        C16752() {
        }

        @Override // java.util.Comparator
        public int compare(PointF point1, PointF point2) {
            if (point1.x < point2.x) {
                return -1;
            }
            if (point1.x > point2.x) {
                return 1;
            }
            return 0;
        }
    }

    private ArrayList<Point> createSplineCurve2(Point[] points) {
        ArrayList<Double> sdA = createSecondDerivative(points);
        int n = sdA.size();
        if (n < 1) {
            return null;
        }
        double[] sd = new double[n];
        for (int i = 0; i < n; i++) {
            sd[i] = sdA.get(i).doubleValue();
        }
        ArrayList<Point> output = new ArrayList<>(n + 1);
        for (int i2 = 0; i2 < n - 1; i2++) {
            Point cur = points[i2];
            Point next = points[i2 + 1];
            for (int x = cur.x; x < next.x; x++) {
                double t = ((double) (x - cur.x)) / ((double) (next.x - cur.x));
                double a = 1.0d - t;
                double h = next.x - cur.x;
                double y = (((double) cur.y) * a) + (((double) next.y) * t) + (((h * h) / 6.0d) * (((((a * a) * a) - a) * sd[i2]) + ((((t * t) * t) - t) * sd[i2 + 1])));
                if (y > 255.0d) {
                    y = 255.0d;
                } else if (y < 0.0d) {
                    y = 0.0d;
                }
                output.add(new Point(x, (int) Math.round(y)));
            }
        }
        if (output.size() == 255) {
            output.add(points[points.length - 1]);
            return output;
        }
        return output;
    }

    private ArrayList<Double> createSecondDerivative(Point[] points) {
        int n = points.length;
        if (n <= 1) {
            return null;
        }
        double[][] matrix = (double[][]) Array.newInstance((Class<?>) Double.TYPE, n, 3);
        double[] result = new double[n];
        matrix[0][1] = 1.0d;
        matrix[0][0] = 0.0d;
        matrix[0][2] = 0.0d;
        for (int i = 1; i < n - 1; i++) {
            Point P1 = points[i - 1];
            Point P2 = points[i];
            Point P3 = points[i + 1];
            matrix[i][0] = ((double) (P2.x - P1.x)) / 6.0d;
            matrix[i][1] = ((double) (P3.x - P1.x)) / 3.0d;
            matrix[i][2] = ((double) (P3.x - P2.x)) / 6.0d;
            result[i] = (((double) (P3.y - P2.y)) / ((double) (P3.x - P2.x))) - (((double) (P2.y - P1.y)) / ((double) (P2.x - P1.x)));
        }
        result[0] = 0.0d;
        result[n - 1] = 0.0d;
        matrix[n - 1][1] = 1.0d;
        matrix[n - 1][0] = 0.0d;
        matrix[n - 1][2] = 0.0d;
        for (int i2 = 1; i2 < n; i2++) {
            double k = matrix[i2][0] / matrix[i2 - 1][1];
            double[] dArr = matrix[i2];
            dArr[1] = dArr[1] - (matrix[i2 - 1][2] * k);
            matrix[i2][0] = 0.0d;
            result[i2] = result[i2] - (result[i2 - 1] * k);
        }
        for (int i3 = n - 2; i3 >= 0; i3--) {
            double k2 = matrix[i3][2] / matrix[i3 + 1][1];
            double[] dArr2 = matrix[i3];
            dArr2[1] = dArr2[1] - (matrix[i3 + 1][0] * k2);
            matrix[i3][2] = 0.0d;
            result[i3] = result[i3] - (result[i3 + 1] * k2);
        }
        ArrayList<Double> output = new ArrayList<>(n);
        for (int i4 = 0; i4 < n; i4++) {
            output.add(Double.valueOf(result[i4] / matrix[i4][1]));
        }
        return output;
    }
}
