package jp.p006co.cyberagent.android.gpuimage;

import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.nio.IntBuffer;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes7.dex */
public class GPUImageView extends FrameLayout {
    private GPUImageFilter mFilter;
    public Size mForceSize;
    private GLSurfaceView mGLSurfaceView;
    private GPUImage mGPUImage;
    private float mRatio;
    private SurfaceView mSurfaceView;

    public interface OnPictureSavedListener {
        void onPictureSaved(Uri uri);
    }

    public GPUImageView(Context context) {
        super(context);
        this.mForceSize = null;
        this.mRatio = 0.0f;
        init(context, null);
    }

    public GPUImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mForceSize = null;
        this.mRatio = 0.0f;
        init(context, attrs);
    }

    private void init(Context context, AttributeSet attrs) {
        this.mGLSurfaceView = new GPUImageGLSurfaceView(context, attrs);
        addView(this.mGLSurfaceView);
        this.mGPUImage = new GPUImage(getContext());
        this.mGPUImage.setGLSurfaceView(this.mGLSurfaceView);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int newHeight;
        int newWidth;
        if (this.mRatio != 0.0f) {
            int width = View.MeasureSpec.getSize(widthMeasureSpec);
            int height = View.MeasureSpec.getSize(heightMeasureSpec);
            if (width / this.mRatio < height) {
                newWidth = width;
                newHeight = Math.round(width / this.mRatio);
            } else {
                newHeight = height;
                newWidth = Math.round(height * this.mRatio);
            }
            int newWidthSpec = View.MeasureSpec.makeMeasureSpec(newWidth, 1073741824);
            int newHeightSpec = View.MeasureSpec.makeMeasureSpec(newHeight, 1073741824);
            super.onMeasure(newWidthSpec, newHeightSpec);
            return;
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public GPUImage getGPUImage() {
        return this.mGPUImage;
    }

    public void setBackgroundColor(float red, float green, float blue) {
        this.mGPUImage.setBackgroundColor(red, green, blue);
    }

    public void setRatio(float ratio) {
        this.mRatio = ratio;
        this.mGLSurfaceView.requestLayout();
        this.mGPUImage.deleteImage();
    }

    public void setScaleType(GPUImage.ScaleType scaleType) {
        this.mGPUImage.setScaleType(scaleType);
    }

    public void setRotation(Rotation rotation) {
        this.mGPUImage.setRotation(rotation);
        requestRender();
    }

    public void setFilter(GPUImageFilter filter) {
        this.mFilter = filter;
        this.mGPUImage.setFilter(filter);
        requestRender();
    }

    public GLSurfaceView getGLSurfaceView() {
        return this.mGLSurfaceView;
    }

    public GPUImageFilter getFilter() {
        return this.mFilter;
    }

    public void setImage(Bitmap bitmap) {
        this.mGPUImage.setImage(bitmap);
    }

    public void setImage(Uri uri) {
        this.mGPUImage.setImage(uri);
    }

    public void setImage(File file) {
        this.mGPUImage.setImage(file);
    }

    public void requestRender() {
        this.mGLSurfaceView.requestRender();
    }

    public void saveToPictures(String folderName, String fileName, OnPictureSavedListener listener) {
        new SaveTask(this, folderName, fileName, listener).execute(new Void[0]);
    }

    public void saveToPictures(String folderName, String fileName, int width, int height, OnPictureSavedListener listener) {
        new SaveTask(folderName, fileName, width, height, listener).execute(new Void[0]);
    }

    public Bitmap capture(int width, int height) throws InterruptedException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Do not call this method from the UI thread!");
        }
        this.mForceSize = new Size(width, height);
        Semaphore waiter = new Semaphore(0);
        getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC16771(waiter));
        post(new RunnableC16782());
        waiter.acquire();
        this.mGPUImage.runOnGLThread(new RunnableC16793(waiter));
        requestRender();
        waiter.acquire();
        Bitmap bitmap = capture();
        this.mForceSize = null;
        post(new RunnableC16804());
        requestRender();
        postDelayed(new RunnableC16815(), 300L);
        return bitmap;
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageView$1 */
    class ViewTreeObserverOnGlobalLayoutListenerC16771 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ Semaphore val$waiter;

        ViewTreeObserverOnGlobalLayoutListenerC16771(Semaphore semaphore) {
            this.val$waiter = semaphore;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (Build.VERSION.SDK_INT < 16) {
                GPUImageView.this.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            } else {
                GPUImageView.this.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
            this.val$waiter.release();
        }
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageView$2 */
    class RunnableC16782 implements Runnable {
        RunnableC16782() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GPUImageView.this.addView(GPUImageView.this.new LoadingView(GPUImageView.this.getContext()));
            GPUImageView.this.mGLSurfaceView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageView$3 */
    class RunnableC16793 implements Runnable {
        final /* synthetic */ Semaphore val$waiter;

        RunnableC16793(Semaphore semaphore) {
            this.val$waiter = semaphore;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$waiter.release();
        }
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageView$4 */
    class RunnableC16804 implements Runnable {
        RunnableC16804() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GPUImageView.this.mGLSurfaceView.requestLayout();
        }
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageView$5 */
    class RunnableC16815 implements Runnable {
        RunnableC16815() {
        }

        @Override // java.lang.Runnable
        public void run() {
            GPUImageView.this.removeViewAt(1);
        }
    }

    public Bitmap capture() throws InterruptedException {
        Semaphore waiter = new Semaphore(0);
        int width = this.mGLSurfaceView.getMeasuredWidth();
        int height = this.mGLSurfaceView.getMeasuredHeight();
        int[] pixelMirroredArray = new int[width * height];
        this.mGPUImage.runOnGLThread(new RunnableC16826(width, height, pixelMirroredArray, waiter));
        requestRender();
        waiter.acquire();
        Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        bitmap.copyPixelsFromBuffer(IntBuffer.wrap(pixelMirroredArray));
        return bitmap;
    }

    /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageView$6 */
    class RunnableC16826 implements Runnable {
        final /* synthetic */ int val$height;
        final /* synthetic */ int[] val$pixelMirroredArray;
        final /* synthetic */ Semaphore val$waiter;
        final /* synthetic */ int val$width;

        RunnableC16826(int i, int i2, int[] iArr, Semaphore semaphore) {
            this.val$width = i;
            this.val$height = i2;
            this.val$pixelMirroredArray = iArr;
            this.val$waiter = semaphore;
        }

        @Override // java.lang.Runnable
        public void run() {
            IntBuffer pixelBuffer = IntBuffer.allocate(this.val$width * this.val$height);
            GLES20.glReadPixels(0, 0, this.val$width, this.val$height, 6408, 5121, pixelBuffer);
            int[] pixelArray = pixelBuffer.array();
            for (int i = 0; i < this.val$height; i++) {
                for (int j = 0; j < this.val$width; j++) {
                    this.val$pixelMirroredArray[(((this.val$height - i) - 1) * this.val$width) + j] = pixelArray[(this.val$width * i) + j];
                }
            }
            this.val$waiter.release();
        }
    }

    public void onPause() {
        this.mGLSurfaceView.onPause();
    }

    public void onResume() {
        this.mGLSurfaceView.onResume();
    }

    public static class Size {
        int height;
        int width;

        public Size(int width, int height) {
            this.width = width;
            this.height = height;
        }
    }

    private class GPUImageGLSurfaceView extends GLSurfaceView {
        public GPUImageGLSurfaceView(Context context) {
            super(context);
        }

        public GPUImageGLSurfaceView(Context context, AttributeSet attrs) {
            super(context, attrs);
        }

        @Override // android.view.SurfaceView, android.view.View
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            if (GPUImageView.this.mForceSize != null) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(GPUImageView.this.mForceSize.width, 1073741824), View.MeasureSpec.makeMeasureSpec(GPUImageView.this.mForceSize.height, 1073741824));
            } else {
                super.onMeasure(widthMeasureSpec, heightMeasureSpec);
            }
        }
    }

    private class LoadingView extends FrameLayout {
        public LoadingView(Context context) {
            super(context);
            init();
        }

        public LoadingView(Context context, AttributeSet attrs) {
            super(context, attrs);
            init();
        }

        public LoadingView(Context context, AttributeSet attrs, int defStyle) {
            super(context, attrs, defStyle);
            init();
        }

        private void init() {
            ProgressBar view = new ProgressBar(getContext());
            view.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
            addView(view);
            setBackgroundColor(-16777216);
        }
    }

    private class SaveTask extends AsyncTask<Void, Void, Void> {
        private final String mFileName;
        private final String mFolderName;
        private final Handler mHandler;
        private final int mHeight;
        private final OnPictureSavedListener mListener;
        private final int mWidth;

        public SaveTask(GPUImageView gPUImageView, String folderName, String fileName, OnPictureSavedListener listener) {
            this(folderName, fileName, 0, 0, listener);
        }

        public SaveTask(String folderName, String fileName, int width, int height, OnPictureSavedListener listener) {
            this.mFolderName = folderName;
            this.mFileName = fileName;
            this.mWidth = width;
            this.mHeight = height;
            this.mListener = listener;
            this.mHandler = new Handler();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public Void doInBackground(Void... params) {
            try {
                Bitmap result = this.mWidth != 0 ? GPUImageView.this.capture(this.mWidth, this.mHeight) : GPUImageView.this.capture();
                saveImage(this.mFolderName, this.mFileName, result);
                return null;
            } catch (InterruptedException e) {
                e.printStackTrace();
                return null;
            }
        }

        private void saveImage(String folderName, String fileName, Bitmap image) {
            File path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
            File file = new File(path, folderName + "/" + fileName);
            try {
                file.getParentFile().mkdirs();
                image.compress(Bitmap.CompressFormat.JPEG, 80, new FileOutputStream(file));
                MediaScannerConnection.scanFile(GPUImageView.this.getContext(), new String[]{file.toString()}, null, new C16831());
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageView$SaveTask$1 */
        class C16831 implements MediaScannerConnection.OnScanCompletedListener {
            C16831() {
            }

            /* JADX INFO: renamed from: jp.co.cyberagent.android.gpuimage.GPUImageView$SaveTask$1$1, reason: invalid class name */
            class AnonymousClass1 implements Runnable {
                final /* synthetic */ Uri val$uri;

                AnonymousClass1(Uri uri) {
                    this.val$uri = uri;
                }

                @Override // java.lang.Runnable
                public void run() {
                    SaveTask.this.mListener.onPictureSaved(this.val$uri);
                }
            }

            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public void onScanCompleted(String path, Uri uri) {
                if (SaveTask.this.mListener != null) {
                    SaveTask.this.mHandler.post(new AnonymousClass1(uri));
                }
            }
        }
    }
}
