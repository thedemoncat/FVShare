package org.opencv.android;

import android.content.Context;
import android.graphics.ImageFormat;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import java.util.List;
import org.opencv.BuildConfig;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.Size;
import org.opencv.imgproc.Imgproc;

/* JADX INFO: loaded from: classes33.dex */
public class JavaCameraView extends CameraBridgeViewBase implements Camera.PreviewCallback {
    private static final int MAGIC_TEXTURE_ID = 10;
    private static final String TAG = "JavaCameraView";
    private byte[] mBuffer;
    protected Camera mCamera;
    protected JavaCameraFrame[] mCameraFrame;
    private boolean mCameraFrameReady;
    private int mChainIdx;
    private Mat[] mFrameChain;
    private boolean mStopThread;
    private SurfaceTexture mSurfaceTexture;
    private Thread mThread;

    public static class JavaCameraSizeAccessor implements CameraBridgeViewBase.ListItemAccessor {
        @Override // org.opencv.android.CameraBridgeViewBase.ListItemAccessor
        public int getWidth(Object obj) {
            Camera.Size size = (Camera.Size) obj;
            return size.width;
        }

        @Override // org.opencv.android.CameraBridgeViewBase.ListItemAccessor
        public int getHeight(Object obj) {
            Camera.Size size = (Camera.Size) obj;
            return size.height;
        }
    }

    public JavaCameraView(Context context, int cameraId) {
        super(context, cameraId);
        this.mChainIdx = 0;
        this.mCameraFrameReady = false;
    }

    public JavaCameraView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mChainIdx = 0;
        this.mCameraFrameReady = false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:107:0x01dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0082 A[Catch: all -> 0x00ae, EDGE_INSN: B:110:0x0082->B:20:0x0082 BREAK  A[LOOP:0: B:14:0x0048->B:32:0x00de], TRY_ENTER, TryCatch #4 {, blocks: (B:5:0x000d, B:7:0x0021, B:8:0x002a, B:9:0x0034, B:11:0x003c, B:14:0x0048, B:16:0x0050, B:17:0x0075, B:32:0x00de, B:31:0x00b2, B:20:0x0082, B:23:0x008c, B:65:0x01dc, B:67:0x01f5, B:69:0x0271, B:71:0x027c, B:72:0x0283, B:74:0x0289, B:76:0x0294, B:77:0x029c, B:79:0x02e3, B:81:0x02f5, B:82:0x0323, B:84:0x032b, B:85:0x0340, B:87:0x0455, B:88:0x0471, B:89:0x0483, B:98:0x0498, B:92:0x048a, B:96:0x0494, B:26:0x008f, B:33:0x00e2, B:35:0x00ec, B:37:0x00fe, B:38:0x010d, B:40:0x0115, B:46:0x0130, B:45:0x0125, B:58:0x0172, B:59:0x017d, B:60:0x01a2, B:63:0x01af, B:47:0x0133, B:49:0x0141, B:50:0x0150, B:52:0x0158, B:55:0x0169), top: B:109:0x000d, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x008a  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f5 A[Catch: all -> 0x00ae, Exception -> 0x0492, TryCatch #3 {Exception -> 0x0492, blocks: (B:65:0x01dc, B:67:0x01f5, B:69:0x0271, B:71:0x027c, B:72:0x0283, B:74:0x0289, B:76:0x0294, B:77:0x029c, B:79:0x02e3, B:81:0x02f5, B:82:0x0323, B:84:0x032b, B:85:0x0340, B:87:0x0455, B:88:0x0471, B:98:0x0498, B:92:0x048a), top: B:107:0x01dc, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0271 A[Catch: all -> 0x00ae, Exception -> 0x0492, TryCatch #3 {Exception -> 0x0492, blocks: (B:65:0x01dc, B:67:0x01f5, B:69:0x0271, B:71:0x027c, B:72:0x0283, B:74:0x0289, B:76:0x0294, B:77:0x029c, B:79:0x02e3, B:81:0x02f5, B:82:0x0323, B:84:0x032b, B:85:0x0340, B:87:0x0455, B:88:0x0471, B:98:0x0498, B:92:0x048a), top: B:107:0x01dc, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0289 A[Catch: all -> 0x00ae, Exception -> 0x0492, TryCatch #3 {Exception -> 0x0492, blocks: (B:65:0x01dc, B:67:0x01f5, B:69:0x0271, B:71:0x027c, B:72:0x0283, B:74:0x0289, B:76:0x0294, B:77:0x029c, B:79:0x02e3, B:81:0x02f5, B:82:0x0323, B:84:0x032b, B:85:0x0340, B:87:0x0455, B:88:0x0471, B:98:0x0498, B:92:0x048a), top: B:107:0x01dc, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x02e3 A[Catch: all -> 0x00ae, Exception -> 0x0492, TryCatch #3 {Exception -> 0x0492, blocks: (B:65:0x01dc, B:67:0x01f5, B:69:0x0271, B:71:0x027c, B:72:0x0283, B:74:0x0289, B:76:0x0294, B:77:0x029c, B:79:0x02e3, B:81:0x02f5, B:82:0x0323, B:84:0x032b, B:85:0x0340, B:87:0x0455, B:88:0x0471, B:98:0x0498, B:92:0x048a), top: B:107:0x01dc, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x032b A[Catch: all -> 0x00ae, Exception -> 0x0492, TryCatch #3 {Exception -> 0x0492, blocks: (B:65:0x01dc, B:67:0x01f5, B:69:0x0271, B:71:0x027c, B:72:0x0283, B:74:0x0289, B:76:0x0294, B:77:0x029c, B:79:0x02e3, B:81:0x02f5, B:82:0x0323, B:84:0x032b, B:85:0x0340, B:87:0x0455, B:88:0x0471, B:98:0x0498, B:92:0x048a), top: B:107:0x01dc, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0455 A[Catch: all -> 0x00ae, Exception -> 0x0492, TryCatch #3 {Exception -> 0x0492, blocks: (B:65:0x01dc, B:67:0x01f5, B:69:0x0271, B:71:0x027c, B:72:0x0283, B:74:0x0289, B:76:0x0294, B:77:0x029c, B:79:0x02e3, B:81:0x02f5, B:82:0x0323, B:84:0x032b, B:85:0x0340, B:87:0x0455, B:88:0x0471, B:98:0x0498, B:92:0x048a), top: B:107:0x01dc, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0488  */
    /* JADX WARN: Code duplicated, block: B:98:0x0498 A[Catch: all -> 0x00ae, Exception -> 0x0492, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x0492, blocks: (B:65:0x01dc, B:67:0x01f5, B:69:0x0271, B:71:0x027c, B:72:0x0283, B:74:0x0289, B:76:0x0294, B:77:0x029c, B:79:0x02e3, B:81:0x02f5, B:82:0x0323, B:84:0x032b, B:85:0x0340, B:87:0x0455, B:88:0x0471, B:98:0x0498, B:92:0x048a), top: B:107:0x01dc, outer: #4 }] */
    protected boolean initializeCamera(int width, int height) {
        Camera.Parameters params;
        List<Camera.Size> sizes;
        List<String> FocusModes;
        Log.d("JavaCameraView", "Initialize java camera");
        boolean result = true;
        synchronized (this) {
            this.mCamera = null;
            if (this.mCameraIndex == -1) {
                Log.d("JavaCameraView", "Trying to open camera with old open()");
                try {
                    this.mCamera = Camera.open();
                } catch (Exception e) {
                    Log.e("JavaCameraView", "Camera is not available (in use or does not exist): " + e.getLocalizedMessage());
                }
                if (this.mCamera == null && Build.VERSION.SDK_INT >= 9) {
                    boolean connected = false;
                    for (int camIdx = 0; camIdx < Camera.getNumberOfCameras(); camIdx++) {
                        Log.d("JavaCameraView", "Trying to open camera with new open(" + Integer.valueOf(camIdx) + ")");
                        try {
                            this.mCamera = Camera.open(camIdx);
                            connected = true;
                        } catch (RuntimeException e2) {
                            Log.e("JavaCameraView", "Camera #" + camIdx + "failed to open: " + e2.getLocalizedMessage());
                        }
                        if (connected) {
                            break;
                        }
                    }
                    if (this.mCamera == null) {
                        return false;
                    }
                    params = this.mCamera.getParameters();
                    Log.d("JavaCameraView", "getSupportedPreviewSizes()");
                    sizes = params.getSupportedPreviewSizes();
                    if (sizes != null) {
                        Size frameSize = calculateCameraFrameSize(sizes, new JavaCameraSizeAccessor(), width, height);
                        params.setPreviewFormat(17);
                        Log.d("JavaCameraView", "Set preview size to " + Integer.valueOf((int) frameSize.width) + "x" + Integer.valueOf((int) frameSize.height));
                        params.setPreviewSize((int) frameSize.width, (int) frameSize.height);
                        if (Build.VERSION.SDK_INT >= 14) {
                            params.setRecordingHint(true);
                        }
                        FocusModes = params.getSupportedFocusModes();
                        if (FocusModes != null) {
                            params.setFocusMode("continuous-video");
                        }
                        this.mCamera.setParameters(params);
                        Camera.Parameters params2 = this.mCamera.getParameters();
                        this.mFrameWidth = params2.getPreviewSize().width;
                        this.mFrameHeight = params2.getPreviewSize().height;
                        if (getLayoutParams().width != -1) {
                            this.mScale = 0.0f;
                        } else {
                            this.mScale = 0.0f;
                        }
                        if (this.mFpsMeter != null) {
                            this.mFpsMeter.setResolution(this.mFrameWidth, this.mFrameHeight);
                        }
                        int size = this.mFrameWidth * this.mFrameHeight;
                        this.mBuffer = new byte[(ImageFormat.getBitsPerPixel(params2.getPreviewFormat()) * size) / 8];
                        this.mCamera.addCallbackBuffer(this.mBuffer);
                        this.mCamera.setPreviewCallbackWithBuffer(this);
                        this.mFrameChain = new Mat[2];
                        this.mFrameChain[0] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                        this.mFrameChain[1] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                        AllocateCache();
                        this.mCameraFrame = new JavaCameraFrame[2];
                        this.mCameraFrame[0] = new JavaCameraFrame(this.mFrameChain[0], this.mFrameWidth, this.mFrameHeight);
                        this.mCameraFrame[1] = new JavaCameraFrame(this.mFrameChain[1], this.mFrameWidth, this.mFrameHeight);
                        if (Build.VERSION.SDK_INT >= 11) {
                            this.mSurfaceTexture = new SurfaceTexture(10);
                            this.mCamera.setPreviewTexture(this.mSurfaceTexture);
                        } else {
                            this.mCamera.setPreviewDisplay(null);
                        }
                        Log.d("JavaCameraView", "startPreview");
                        this.mCamera.startPreview();
                    } else {
                        result = false;
                    }
                    return result;
                }
                if (this.mCamera == null) {
                    return false;
                }
                try {
                    params = this.mCamera.getParameters();
                    Log.d("JavaCameraView", "getSupportedPreviewSizes()");
                    sizes = params.getSupportedPreviewSizes();
                    if (sizes != null) {
                        Size frameSize2 = calculateCameraFrameSize(sizes, new JavaCameraSizeAccessor(), width, height);
                        params.setPreviewFormat(17);
                        Log.d("JavaCameraView", "Set preview size to " + Integer.valueOf((int) frameSize2.width) + "x" + Integer.valueOf((int) frameSize2.height));
                        params.setPreviewSize((int) frameSize2.width, (int) frameSize2.height);
                        if (Build.VERSION.SDK_INT >= 14 && !Build.MODEL.equals("GT-I9100")) {
                            params.setRecordingHint(true);
                        }
                        FocusModes = params.getSupportedFocusModes();
                        if (FocusModes != null && FocusModes.contains("continuous-video")) {
                            params.setFocusMode("continuous-video");
                        }
                        this.mCamera.setParameters(params);
                        Camera.Parameters params3 = this.mCamera.getParameters();
                        this.mFrameWidth = params3.getPreviewSize().width;
                        this.mFrameHeight = params3.getPreviewSize().height;
                        if (getLayoutParams().width != -1 && getLayoutParams().height == -1) {
                            this.mScale = Math.min(height / this.mFrameHeight, width / this.mFrameWidth);
                        } else {
                            this.mScale = 0.0f;
                        }
                        if (this.mFpsMeter != null) {
                            this.mFpsMeter.setResolution(this.mFrameWidth, this.mFrameHeight);
                        }
                        int size2 = this.mFrameWidth * this.mFrameHeight;
                        this.mBuffer = new byte[(ImageFormat.getBitsPerPixel(params3.getPreviewFormat()) * size2) / 8];
                        this.mCamera.addCallbackBuffer(this.mBuffer);
                        this.mCamera.setPreviewCallbackWithBuffer(this);
                        this.mFrameChain = new Mat[2];
                        this.mFrameChain[0] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                        this.mFrameChain[1] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                        AllocateCache();
                        this.mCameraFrame = new JavaCameraFrame[2];
                        this.mCameraFrame[0] = new JavaCameraFrame(this.mFrameChain[0], this.mFrameWidth, this.mFrameHeight);
                        this.mCameraFrame[1] = new JavaCameraFrame(this.mFrameChain[1], this.mFrameWidth, this.mFrameHeight);
                        if (Build.VERSION.SDK_INT >= 11) {
                            this.mSurfaceTexture = new SurfaceTexture(10);
                            this.mCamera.setPreviewTexture(this.mSurfaceTexture);
                        } else {
                            this.mCamera.setPreviewDisplay(null);
                        }
                        Log.d("JavaCameraView", "startPreview");
                        this.mCamera.startPreview();
                    } else {
                        result = false;
                    }
                } catch (Exception e3) {
                    result = false;
                    e3.printStackTrace();
                }
                return result;
            }
            if (Build.VERSION.SDK_INT >= 9) {
                int localCameraIndex = this.mCameraIndex;
                if (this.mCameraIndex == 99) {
                    Log.i("JavaCameraView", "Trying to open back camera");
                    Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
                    for (int camIdx2 = 0; camIdx2 < Camera.getNumberOfCameras(); camIdx2++) {
                        Camera.getCameraInfo(camIdx2, cameraInfo);
                        if (cameraInfo.facing == 0) {
                            localCameraIndex = camIdx2;
                            break;
                        }
                    }
                } else if (this.mCameraIndex == 98) {
                    Log.i("JavaCameraView", "Trying to open front camera");
                    Camera.CameraInfo cameraInfo2 = new Camera.CameraInfo();
                    for (int camIdx3 = 0; camIdx3 < Camera.getNumberOfCameras(); camIdx3++) {
                        Camera.getCameraInfo(camIdx3, cameraInfo2);
                        if (cameraInfo2.facing == 1) {
                            localCameraIndex = camIdx3;
                            break;
                        }
                    }
                }
                if (localCameraIndex == 99) {
                    Log.e("JavaCameraView", "Back camera not found!");
                } else if (localCameraIndex == 98) {
                    Log.e("JavaCameraView", "Front camera not found!");
                } else {
                    Log.d("JavaCameraView", "Trying to open camera with new open(" + Integer.valueOf(localCameraIndex) + ")");
                    try {
                        this.mCamera = Camera.open(localCameraIndex);
                    } catch (RuntimeException e4) {
                        Log.e("JavaCameraView", "Camera #" + localCameraIndex + "failed to open: " + e4.getLocalizedMessage());
                    }
                }
                if (this.mCamera == null) {
                    return false;
                }
                params = this.mCamera.getParameters();
                Log.d("JavaCameraView", "getSupportedPreviewSizes()");
                sizes = params.getSupportedPreviewSizes();
                if (sizes != null) {
                    Size frameSize3 = calculateCameraFrameSize(sizes, new JavaCameraSizeAccessor(), width, height);
                    params.setPreviewFormat(17);
                    Log.d("JavaCameraView", "Set preview size to " + Integer.valueOf((int) frameSize3.width) + "x" + Integer.valueOf((int) frameSize3.height));
                    params.setPreviewSize((int) frameSize3.width, (int) frameSize3.height);
                    if (Build.VERSION.SDK_INT >= 14) {
                        params.setRecordingHint(true);
                    }
                    FocusModes = params.getSupportedFocusModes();
                    if (FocusModes != null) {
                        params.setFocusMode("continuous-video");
                    }
                    this.mCamera.setParameters(params);
                    Camera.Parameters params4 = this.mCamera.getParameters();
                    this.mFrameWidth = params4.getPreviewSize().width;
                    this.mFrameHeight = params4.getPreviewSize().height;
                    if (getLayoutParams().width != -1) {
                        this.mScale = 0.0f;
                    } else {
                        this.mScale = 0.0f;
                    }
                    if (this.mFpsMeter != null) {
                        this.mFpsMeter.setResolution(this.mFrameWidth, this.mFrameHeight);
                    }
                    int size3 = this.mFrameWidth * this.mFrameHeight;
                    this.mBuffer = new byte[(ImageFormat.getBitsPerPixel(params4.getPreviewFormat()) * size3) / 8];
                    this.mCamera.addCallbackBuffer(this.mBuffer);
                    this.mCamera.setPreviewCallbackWithBuffer(this);
                    this.mFrameChain = new Mat[2];
                    this.mFrameChain[0] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                    this.mFrameChain[1] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                    AllocateCache();
                    this.mCameraFrame = new JavaCameraFrame[2];
                    this.mCameraFrame[0] = new JavaCameraFrame(this.mFrameChain[0], this.mFrameWidth, this.mFrameHeight);
                    this.mCameraFrame[1] = new JavaCameraFrame(this.mFrameChain[1], this.mFrameWidth, this.mFrameHeight);
                    if (Build.VERSION.SDK_INT >= 11) {
                        this.mSurfaceTexture = new SurfaceTexture(10);
                        this.mCamera.setPreviewTexture(this.mSurfaceTexture);
                    } else {
                        this.mCamera.setPreviewDisplay(null);
                    }
                    Log.d("JavaCameraView", "startPreview");
                    this.mCamera.startPreview();
                } else {
                    result = false;
                }
                return result;
            }
            if (this.mCamera == null) {
                return false;
            }
            params = this.mCamera.getParameters();
            Log.d("JavaCameraView", "getSupportedPreviewSizes()");
            sizes = params.getSupportedPreviewSizes();
            if (sizes != null) {
                Size frameSize4 = calculateCameraFrameSize(sizes, new JavaCameraSizeAccessor(), width, height);
                params.setPreviewFormat(17);
                Log.d("JavaCameraView", "Set preview size to " + Integer.valueOf((int) frameSize4.width) + "x" + Integer.valueOf((int) frameSize4.height));
                params.setPreviewSize((int) frameSize4.width, (int) frameSize4.height);
                if (Build.VERSION.SDK_INT >= 14) {
                    params.setRecordingHint(true);
                }
                FocusModes = params.getSupportedFocusModes();
                if (FocusModes != null) {
                    params.setFocusMode("continuous-video");
                }
                this.mCamera.setParameters(params);
                Camera.Parameters params5 = this.mCamera.getParameters();
                this.mFrameWidth = params5.getPreviewSize().width;
                this.mFrameHeight = params5.getPreviewSize().height;
                if (getLayoutParams().width != -1) {
                    this.mScale = 0.0f;
                } else {
                    this.mScale = 0.0f;
                }
                if (this.mFpsMeter != null) {
                    this.mFpsMeter.setResolution(this.mFrameWidth, this.mFrameHeight);
                }
                int size4 = this.mFrameWidth * this.mFrameHeight;
                this.mBuffer = new byte[(ImageFormat.getBitsPerPixel(params5.getPreviewFormat()) * size4) / 8];
                this.mCamera.addCallbackBuffer(this.mBuffer);
                this.mCamera.setPreviewCallbackWithBuffer(this);
                this.mFrameChain = new Mat[2];
                this.mFrameChain[0] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                this.mFrameChain[1] = new Mat(this.mFrameHeight + (this.mFrameHeight / 2), this.mFrameWidth, CvType.CV_8UC1);
                AllocateCache();
                this.mCameraFrame = new JavaCameraFrame[2];
                this.mCameraFrame[0] = new JavaCameraFrame(this.mFrameChain[0], this.mFrameWidth, this.mFrameHeight);
                this.mCameraFrame[1] = new JavaCameraFrame(this.mFrameChain[1], this.mFrameWidth, this.mFrameHeight);
                if (Build.VERSION.SDK_INT >= 11) {
                    this.mSurfaceTexture = new SurfaceTexture(10);
                    this.mCamera.setPreviewTexture(this.mSurfaceTexture);
                } else {
                    this.mCamera.setPreviewDisplay(null);
                }
                Log.d("JavaCameraView", "startPreview");
                this.mCamera.startPreview();
            } else {
                result = false;
            }
            return result;
            throw th;
        }
    }

    protected void releaseCamera() {
        synchronized (this) {
            if (this.mCamera != null) {
                this.mCamera.stopPreview();
                this.mCamera.setPreviewCallback(null);
                this.mCamera.release();
            }
            this.mCamera = null;
            if (this.mFrameChain != null) {
                this.mFrameChain[0].release();
                this.mFrameChain[1].release();
            }
            if (this.mCameraFrame != null) {
                this.mCameraFrame[0].release();
                this.mCameraFrame[1].release();
            }
        }
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    protected boolean connectCamera(int width, int height) {
        Log.d("JavaCameraView", "Connecting to camera");
        if (!initializeCamera(width, height)) {
            return false;
        }
        this.mCameraFrameReady = false;
        Log.d("JavaCameraView", "Starting processing thread");
        this.mStopThread = false;
        this.mThread = new Thread(new CameraWorker(this, null));
        this.mThread.start();
        return true;
    }

    @Override // org.opencv.android.CameraBridgeViewBase
    protected void disconnectCamera() {
        Log.d("JavaCameraView", "Disconnecting from camera");
        try {
            try {
                this.mStopThread = true;
                Log.d("JavaCameraView", "Notify thread");
                synchronized (this) {
                    notify();
                }
                Log.d("JavaCameraView", "Wating for thread");
                if (this.mThread != null) {
                    this.mThread.join();
                }
                this.mThread = null;
            } catch (InterruptedException e) {
                e.printStackTrace();
                this.mThread = null;
            }
            releaseCamera();
            this.mCameraFrameReady = false;
        } catch (Throwable th) {
            this.mThread = null;
            throw th;
        }
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] frame, Camera arg1) {
        if (BuildConfig.DEBUG) {
            Log.d("JavaCameraView", "Preview Frame received. Frame size: " + frame.length);
        }
        synchronized (this) {
            this.mFrameChain[this.mChainIdx].put(0, 0, frame);
            this.mCameraFrameReady = true;
            notify();
        }
        if (this.mCamera != null) {
            this.mCamera.addCallbackBuffer(this.mBuffer);
        }
    }

    private class JavaCameraFrame implements CameraBridgeViewBase.CvCameraViewFrame {
        private int mHeight;
        private Mat mRgba = new Mat();
        private int mWidth;
        private Mat mYuvFrameData;

        @Override // org.opencv.android.CameraBridgeViewBase.CvCameraViewFrame
        public Mat gray() {
            return this.mYuvFrameData.submat(0, this.mHeight, 0, this.mWidth);
        }

        @Override // org.opencv.android.CameraBridgeViewBase.CvCameraViewFrame
        public Mat rgba() {
            Imgproc.cvtColor(this.mYuvFrameData, this.mRgba, 96, 4);
            return this.mRgba;
        }

        public JavaCameraFrame(Mat Yuv420sp, int width, int height) {
            this.mWidth = width;
            this.mHeight = height;
            this.mYuvFrameData = Yuv420sp;
        }

        public void release() {
            this.mRgba.release();
        }
    }

    private class CameraWorker implements Runnable {
        private CameraWorker() {
        }

        /* synthetic */ CameraWorker(JavaCameraView x0, C17871 x1) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            do {
                boolean hasFrame = false;
                synchronized (JavaCameraView.this) {
                    while (!JavaCameraView.this.mCameraFrameReady && !JavaCameraView.this.mStopThread) {
                        try {
                            JavaCameraView.this.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                    if (JavaCameraView.this.mCameraFrameReady) {
                        JavaCameraView.this.mChainIdx = 1 - JavaCameraView.this.mChainIdx;
                        JavaCameraView.this.mCameraFrameReady = false;
                        hasFrame = true;
                    }
                }
                if (!JavaCameraView.this.mStopThread && hasFrame && !JavaCameraView.this.mFrameChain[1 - JavaCameraView.this.mChainIdx].empty()) {
                    JavaCameraView.this.deliverAndDrawFrame(JavaCameraView.this.mCameraFrame[1 - JavaCameraView.this.mChainIdx]);
                }
            } while (!JavaCameraView.this.mStopThread);
            Log.d("JavaCameraView", "Finish processing thread");
        }
    }
}
