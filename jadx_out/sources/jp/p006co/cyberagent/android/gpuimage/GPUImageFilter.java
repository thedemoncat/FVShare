package jp.p006co.cyberagent.android.gpuimage;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.PointF;
import android.opengl.GLES20;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.LinkedList;
import java.util.Scanner;

/* JADX INFO: loaded from: classes7.dex */
public class GPUImageFilter {
    public static final String NO_FILTER_FRAGMENT_SHADER = "varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}";
    public static final String NO_FILTER_VERTEX_SHADER = "attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}";
    private final String mFragmentShader;
    protected int mGLAttribPosition;
    protected int mGLAttribTextureCoordinate;
    protected int mGLProgId;
    protected int mGLUniformTexture;
    private boolean mIsInitialized;
    protected int mOutputHeight;
    protected int mOutputWidth;
    private final LinkedList<Runnable> mRunOnDraw;
    private final String mVertexShader;

    public GPUImageFilter() {
        this("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\n \nvarying vec2 textureCoordinate;\n \nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = inputTextureCoordinate.xy;\n}", "varying highp vec2 textureCoordinate;\n \nuniform sampler2D inputImageTexture;\n \nvoid main()\n{\n     gl_FragColor = texture2D(inputImageTexture, textureCoordinate);\n}");
    }

    public GPUImageFilter(String vertexShader, String fragmentShader) {
        this.mRunOnDraw = new LinkedList<>();
        this.mVertexShader = vertexShader;
        this.mFragmentShader = fragmentShader;
    }

    public final void init() {
        onInit();
        this.mIsInitialized = true;
        onInitialized();
    }

    public void onInit() {
        this.mGLProgId = OpenGlUtils.loadProgram(this.mVertexShader, this.mFragmentShader);
        this.mGLAttribPosition = GLES20.glGetAttribLocation(this.mGLProgId, "position");
        this.mGLUniformTexture = GLES20.glGetUniformLocation(this.mGLProgId, "inputImageTexture");
        this.mGLAttribTextureCoordinate = GLES20.glGetAttribLocation(this.mGLProgId, "inputTextureCoordinate");
        this.mIsInitialized = true;
    }

    public void onInitialized() {
    }

    public final void destroy() {
        this.mIsInitialized = false;
        GLES20.glDeleteProgram(this.mGLProgId);
        onDestroy();
    }

    public void onDestroy() {
    }

    public void onOutputSizeChanged(int width, int height) {
        this.mOutputWidth = width;
        this.mOutputHeight = height;
    }

    public void onDraw(int textureId, FloatBuffer cubeBuffer, FloatBuffer textureBuffer) {
        GLES20.glUseProgram(this.mGLProgId);
        runPendingOnDrawTasks();
        if (this.mIsInitialized) {
            cubeBuffer.position(0);
            GLES20.glVertexAttribPointer(this.mGLAttribPosition, 2, 5126, false, 0, (Buffer) cubeBuffer);
            GLES20.glEnableVertexAttribArray(this.mGLAttribPosition);
            textureBuffer.position(0);
            GLES20.glVertexAttribPointer(this.mGLAttribTextureCoordinate, 2, 5126, false, 0, (Buffer) textureBuffer);
            GLES20.glEnableVertexAttribArray(this.mGLAttribTextureCoordinate);
            if (textureId != -1) {
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(3553, textureId);
                GLES20.glUniform1i(this.mGLUniformTexture, 0);
            }
            onDrawArraysPre();
            GLES20.glDrawArrays(5, 0, 4);
            GLES20.glDisableVertexAttribArray(this.mGLAttribPosition);
            GLES20.glDisableVertexAttribArray(this.mGLAttribTextureCoordinate);
            GLES20.glBindTexture(3553, 0);
        }
    }

    protected void onDrawArraysPre() {
    }

    protected void runPendingOnDrawTasks() {
        while (!this.mRunOnDraw.isEmpty()) {
            this.mRunOnDraw.removeFirst().run();
        }
    }

    public boolean isInitialized() {
        return this.mIsInitialized;
    }

    public int getOutputWidth() {
        return this.mOutputWidth;
    }

    public int getOutputHeight() {
        return this.mOutputHeight;
    }

    public int getProgram() {
        return this.mGLProgId;
    }

    public int getAttribPosition() {
        return this.mGLAttribPosition;
    }

    public int getAttribTextureCoordinate() {
        return this.mGLAttribTextureCoordinate;
    }

    public int getUniformTexture() {
        return this.mGLUniformTexture;
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageFilter$1 */
    class RunnableC16591 implements Runnable {
        final /* synthetic */ int val$intValue;
        final /* synthetic */ int val$location;

        RunnableC16591(int i, int i2) {
            this.val$location = i;
            this.val$intValue = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glUniform1i(this.val$location, this.val$intValue);
        }
    }

    protected void setInteger(int location, int intValue) {
        runOnDraw(new RunnableC16591(location, intValue));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageFilter$2 */
    class RunnableC16602 implements Runnable {
        final /* synthetic */ float val$floatValue;
        final /* synthetic */ int val$location;

        RunnableC16602(int i, float f) {
            this.val$location = i;
            this.val$floatValue = f;
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glUniform1f(this.val$location, this.val$floatValue);
        }
    }

    protected void setFloat(int location, float floatValue) {
        runOnDraw(new RunnableC16602(location, floatValue));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageFilter$3 */
    class RunnableC16613 implements Runnable {
        final /* synthetic */ float[] val$arrayValue;
        final /* synthetic */ int val$location;

        RunnableC16613(int i, float[] fArr) {
            this.val$location = i;
            this.val$arrayValue = fArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glUniform2fv(this.val$location, 1, FloatBuffer.wrap(this.val$arrayValue));
        }
    }

    protected void setFloatVec2(int location, float[] arrayValue) {
        runOnDraw(new RunnableC16613(location, arrayValue));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageFilter$4 */
    class RunnableC16624 implements Runnable {
        final /* synthetic */ float[] val$arrayValue;
        final /* synthetic */ int val$location;

        RunnableC16624(int i, float[] fArr) {
            this.val$location = i;
            this.val$arrayValue = fArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glUniform3fv(this.val$location, 1, FloatBuffer.wrap(this.val$arrayValue));
        }
    }

    protected void setFloatVec3(int location, float[] arrayValue) {
        runOnDraw(new RunnableC16624(location, arrayValue));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageFilter$5 */
    class RunnableC16635 implements Runnable {
        final /* synthetic */ float[] val$arrayValue;
        final /* synthetic */ int val$location;

        RunnableC16635(int i, float[] fArr) {
            this.val$location = i;
            this.val$arrayValue = fArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glUniform4fv(this.val$location, 1, FloatBuffer.wrap(this.val$arrayValue));
        }
    }

    protected void setFloatVec4(int location, float[] arrayValue) {
        runOnDraw(new RunnableC16635(location, arrayValue));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageFilter$6 */
    class RunnableC16646 implements Runnable {
        final /* synthetic */ float[] val$arrayValue;
        final /* synthetic */ int val$location;

        RunnableC16646(int i, float[] fArr) {
            this.val$location = i;
            this.val$arrayValue = fArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glUniform1fv(this.val$location, this.val$arrayValue.length, FloatBuffer.wrap(this.val$arrayValue));
        }
    }

    protected void setFloatArray(int location, float[] arrayValue) {
        runOnDraw(new RunnableC16646(location, arrayValue));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageFilter$7 */
    class RunnableC16657 implements Runnable {
        final /* synthetic */ int val$location;
        final /* synthetic */ PointF val$point;

        RunnableC16657(PointF pointF, int i) {
            this.val$point = pointF;
            this.val$location = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            float[] vec2 = {this.val$point.x, this.val$point.y};
            GLES20.glUniform2fv(this.val$location, 1, vec2, 0);
        }
    }

    protected void setPoint(int location, PointF point) {
        runOnDraw(new RunnableC16657(point, location));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageFilter$8 */
    class RunnableC16668 implements Runnable {
        final /* synthetic */ int val$location;
        final /* synthetic */ float[] val$matrix;

        RunnableC16668(int i, float[] fArr) {
            this.val$location = i;
            this.val$matrix = fArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glUniformMatrix3fv(this.val$location, 1, false, this.val$matrix, 0);
        }
    }

    protected void setUniformMatrix3f(int location, float[] matrix) {
        runOnDraw(new RunnableC16668(location, matrix));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageFilter$9 */
    class RunnableC16679 implements Runnable {
        final /* synthetic */ int val$location;
        final /* synthetic */ float[] val$matrix;

        RunnableC16679(int i, float[] fArr) {
            this.val$location = i;
            this.val$matrix = fArr;
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glUniformMatrix4fv(this.val$location, 1, false, this.val$matrix, 0);
        }
    }

    protected void setUniformMatrix4f(int location, float[] matrix) {
        runOnDraw(new RunnableC16679(location, matrix));
    }

    protected void runOnDraw(Runnable runnable) {
        synchronized (this.mRunOnDraw) {
            this.mRunOnDraw.addLast(runnable);
        }
    }

    public static String loadShader(String file, Context context) {
        try {
            AssetManager assetManager = context.getAssets();
            InputStream ims = assetManager.open(file);
            String re = convertStreamToString(ims);
            ims.close();
            return re;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String convertStreamToString(InputStream is) {
        Scanner s = new Scanner(is).useDelimiter("\\A");
        return s.hasNext() ? s.next() : "";
    }
}
