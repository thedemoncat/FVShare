package jp.p006co.cyberagent.android.gpuimage;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.LinkedList;
import java.util.Queue;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;
import jp.p006co.cyberagent.android.gpuimage.util.TextureRotationUtil;

/* JADX INFO: loaded from: classes7.dex */
@TargetApi(11)
public class GPUImageRenderer implements GLSurfaceView.Renderer, Camera.PreviewCallback {
    static final float[] CUBE = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public static final int NO_IMAGE = -1;
    private int mAddedPadding;
    private GPUImageFilter mFilter;
    private boolean mFlipHorizontal;
    private boolean mFlipVertical;
    private IntBuffer mGLRgbBuffer;
    private final FloatBuffer mGLTextureBuffer;
    private int mImageHeight;
    private int mImageWidth;
    private int mOutputHeight;
    private int mOutputWidth;
    private Rotation mRotation;
    public final Object mSurfaceChangedWaiter = new Object();
    private int mGLTextureId = -1;
    public SurfaceTexture mSurfaceTexture = null;
    private GPUImage.ScaleType mScaleType = GPUImage.ScaleType.CENTER_CROP;
    private float mBackgroundRed = 0.0f;
    private float mBackgroundGreen = 0.0f;
    private float mBackgroundBlue = 0.0f;
    private final Queue<Runnable> mRunOnDraw = new LinkedList();
    private final Queue<Runnable> mRunOnDrawEnd = new LinkedList();
    private final FloatBuffer mGLCubeBuffer = ByteBuffer.allocateDirect(CUBE.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();

    public GPUImageRenderer(GPUImageFilter filter) {
        this.mFilter = filter;
        this.mGLCubeBuffer.put(CUBE).position(0);
        this.mGLTextureBuffer = ByteBuffer.allocateDirect(TextureRotationUtil.TEXTURE_NO_ROTATION.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        setRotation(Rotation.NORMAL, false, false);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 unused, EGLConfig config) {
        GLES20.glClearColor(this.mBackgroundRed, this.mBackgroundGreen, this.mBackgroundBlue, 1.0f);
        GLES20.glDisable(2929);
        this.mFilter.init();
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl, int width, int height) {
        this.mOutputWidth = width;
        this.mOutputHeight = height;
        GLES20.glViewport(0, 0, width, height);
        GLES20.glUseProgram(this.mFilter.getProgram());
        this.mFilter.onOutputSizeChanged(width, height);
        adjustImageScaling();
        synchronized (this.mSurfaceChangedWaiter) {
            this.mSurfaceChangedWaiter.notifyAll();
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl) {
        Log.v("Huang", "onDrawFrame");
        GLES20.glClear(16640);
        runAll(this.mRunOnDraw);
        this.mFilter.onDraw(this.mGLTextureId, this.mGLCubeBuffer, this.mGLTextureBuffer);
        runAll(this.mRunOnDrawEnd);
        if (this.mSurfaceTexture != null) {
            this.mSurfaceTexture.updateTexImage();
        }
    }

    public void setBackgroundColor(float red, float green, float blue) {
        this.mBackgroundRed = red;
        this.mBackgroundGreen = green;
        this.mBackgroundBlue = blue;
    }

    private void runAll(Queue<Runnable> queue) {
        synchronized (queue) {
            while (!queue.isEmpty()) {
                queue.poll().run();
            }
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] data, Camera camera) {
        try {
            Camera.Size previewSize = camera.getParameters().getPreviewSize();
            Log.v("Huang", "onPreviewFrame:width=" + previewSize.width + ":height=" + previewSize.height);
            if (this.mGLRgbBuffer == null) {
                this.mGLRgbBuffer = IntBuffer.allocate(previewSize.width * previewSize.height);
            }
            if (this.mRunOnDraw.isEmpty()) {
                runOnDraw(new RunnableC16691(data, previewSize, camera));
            }
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageRenderer$1 */
    class RunnableC16691 implements Runnable {
        final /* synthetic */ Camera val$camera;
        final /* synthetic */ byte[] val$data;
        final /* synthetic */ Camera.Size val$previewSize;

        RunnableC16691(byte[] bArr, Camera.Size size, Camera camera) {
            this.val$data = bArr;
            this.val$previewSize = size;
            this.val$camera = camera;
        }

        @Override // java.lang.Runnable
        public void run() {
            GPUImageNativeLibrary.YUVtoRBGA(this.val$data, this.val$previewSize.width, this.val$previewSize.height, GPUImageRenderer.this.mGLRgbBuffer.array());
            GPUImageRenderer.this.mGLTextureId = OpenGlUtils.loadTexture(GPUImageRenderer.this.mGLRgbBuffer, this.val$previewSize, GPUImageRenderer.this.mGLTextureId);
            this.val$camera.addCallbackBuffer(this.val$data);
            if (GPUImageRenderer.this.mImageWidth != this.val$previewSize.width) {
                GPUImageRenderer.this.mImageWidth = this.val$previewSize.width;
                GPUImageRenderer.this.mImageHeight = this.val$previewSize.height;
                GPUImageRenderer.this.adjustImageScaling();
            }
        }
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageRenderer$2 */
    class RunnableC16702 implements Runnable {
        final /* synthetic */ Camera val$camera;

        RunnableC16702(Camera camera) {
            this.val$camera = camera;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.v("Huang", "setUpSurfaceTexture");
            int[] textures = new int[1];
            GLES20.glGenTextures(1, textures, 0);
            GPUImageRenderer.this.mSurfaceTexture = new SurfaceTexture(textures[0]);
            try {
                this.val$camera.setPreviewTexture(GPUImageRenderer.this.mSurfaceTexture);
                this.val$camera.setPreviewCallback(GPUImageRenderer.this);
                this.val$camera.startPreview();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void setUpSurfaceTexture(Camera camera) {
        runOnDraw(new RunnableC16702(camera));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageRenderer$3 */
    class RunnableC16713 implements Runnable {
        final /* synthetic */ GPUImageFilter val$filter;

        RunnableC16713(GPUImageFilter gPUImageFilter) {
            this.val$filter = gPUImageFilter;
        }

        @Override // java.lang.Runnable
        public void run() {
            GPUImageFilter oldFilter = GPUImageRenderer.this.mFilter;
            GPUImageRenderer.this.mFilter = this.val$filter;
            if (oldFilter != null) {
                oldFilter.destroy();
            }
            GPUImageRenderer.this.mFilter.init();
            GLES20.glUseProgram(GPUImageRenderer.this.mFilter.getProgram());
            GPUImageRenderer.this.mFilter.onOutputSizeChanged(GPUImageRenderer.this.mOutputWidth, GPUImageRenderer.this.mOutputHeight);
        }
    }

    public void setFilter(GPUImageFilter filter) {
        runOnDraw(new RunnableC16713(filter));
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageRenderer$4 */
    class RunnableC16724 implements Runnable {
        RunnableC16724() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GLES20.glDeleteTextures(1, new int[]{GPUImageRenderer.this.mGLTextureId}, 0);
            GPUImageRenderer.this.mGLTextureId = -1;
        }
    }

    public void deleteImage() {
        runOnDraw(new RunnableC16724());
    }

    public void setImageBitmap(Bitmap bitmap) {
        setImageBitmap(bitmap, true);
    }

    public void setImageBitmap(Bitmap bitmap, boolean recycle) {
        if (bitmap != null) {
            runOnDraw(new RunnableC16735(bitmap, recycle));
        }
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageRenderer$5 */
    class RunnableC16735 implements Runnable {
        final /* synthetic */ Bitmap val$bitmap;
        final /* synthetic */ boolean val$recycle;

        RunnableC16735(Bitmap bitmap, boolean z) {
            this.val$bitmap = bitmap;
            this.val$recycle = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap resizedBitmap = null;
            if (this.val$bitmap.getWidth() % 2 != 1) {
                GPUImageRenderer.this.mAddedPadding = 0;
            } else {
                resizedBitmap = Bitmap.createBitmap(this.val$bitmap.getWidth() + 1, this.val$bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas can = new Canvas(resizedBitmap);
                can.drawARGB(0, 0, 0, 0);
                can.drawBitmap(this.val$bitmap, 0.0f, 0.0f, (Paint) null);
                GPUImageRenderer.this.mAddedPadding = 1;
            }
            GPUImageRenderer.this.mGLTextureId = OpenGlUtils.loadTexture(resizedBitmap != null ? resizedBitmap : this.val$bitmap, GPUImageRenderer.this.mGLTextureId, this.val$recycle);
            if (resizedBitmap != null) {
                resizedBitmap.recycle();
            }
            GPUImageRenderer.this.mImageWidth = this.val$bitmap.getWidth();
            GPUImageRenderer.this.mImageHeight = this.val$bitmap.getHeight();
            GPUImageRenderer.this.adjustImageScaling();
        }
    }

    public void setScaleType(GPUImage.ScaleType scaleType) {
        this.mScaleType = scaleType;
    }

    protected int getFrameWidth() {
        return this.mOutputWidth;
    }

    protected int getFrameHeight() {
        return this.mOutputHeight;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustImageScaling() {
        float outputWidth = this.mOutputWidth;
        float outputHeight = this.mOutputHeight;
        if (this.mRotation == Rotation.ROTATION_270 || this.mRotation == Rotation.ROTATION_90) {
            outputWidth = this.mOutputHeight;
            outputHeight = this.mOutputWidth;
        }
        float ratio1 = outputWidth / this.mImageWidth;
        float ratio2 = outputHeight / this.mImageHeight;
        float ratioMax = Math.max(ratio1, ratio2);
        int imageWidthNew = Math.round(this.mImageWidth * ratioMax);
        int imageHeightNew = Math.round(this.mImageHeight * ratioMax);
        float ratioWidth = imageWidthNew / outputWidth;
        float ratioHeight = imageHeightNew / outputHeight;
        float[] cube = CUBE;
        float[] textureCords = TextureRotationUtil.getRotation(this.mRotation, this.mFlipHorizontal, this.mFlipVertical);
        if (this.mScaleType == GPUImage.ScaleType.CENTER_CROP) {
            float distHorizontal = (1.0f - (1.0f / ratioWidth)) / 2.0f;
            float distVertical = (1.0f - (1.0f / ratioHeight)) / 2.0f;
            textureCords = new float[]{addDistance(textureCords[0], distHorizontal), addDistance(textureCords[1], distVertical), addDistance(textureCords[2], distHorizontal), addDistance(textureCords[3], distVertical), addDistance(textureCords[4], distHorizontal), addDistance(textureCords[5], distVertical), addDistance(textureCords[6], distHorizontal), addDistance(textureCords[7], distVertical)};
        } else {
            cube = new float[]{CUBE[0] / ratioHeight, CUBE[1] / ratioWidth, CUBE[2] / ratioHeight, CUBE[3] / ratioWidth, CUBE[4] / ratioHeight, CUBE[5] / ratioWidth, CUBE[6] / ratioHeight, CUBE[7] / ratioWidth};
        }
        this.mGLCubeBuffer.clear();
        this.mGLCubeBuffer.put(cube).position(0);
        this.mGLTextureBuffer.clear();
        this.mGLTextureBuffer.put(textureCords).position(0);
    }

    private float addDistance(float coordinate, float distance) {
        return coordinate == 0.0f ? distance : 1.0f - distance;
    }

    public void setRotationCamera(Rotation rotation, boolean flipHorizontal, boolean flipVertical) {
        setRotation(rotation, flipVertical, flipHorizontal);
    }

    public void setRotation(Rotation rotation) {
        this.mRotation = rotation;
        adjustImageScaling();
    }

    public void setRotation(Rotation rotation, boolean flipHorizontal, boolean flipVertical) {
        this.mFlipHorizontal = flipHorizontal;
        this.mFlipVertical = flipVertical;
        setRotation(rotation);
    }

    public Rotation getRotation() {
        return this.mRotation;
    }

    public boolean isFlippedHorizontally() {
        return this.mFlipHorizontal;
    }

    public boolean isFlippedVertically() {
        return this.mFlipVertical;
    }

    protected void runOnDraw(Runnable runnable) {
        synchronized (this.mRunOnDraw) {
            this.mRunOnDraw.add(runnable);
        }
    }

    protected void runOnDrawEnd(Runnable runnable) {
        synchronized (this.mRunOnDrawEnd) {
            this.mRunOnDrawEnd.add(runnable);
        }
    }
}
