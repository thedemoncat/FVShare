package com.freevisiontech.tracking;

import android.os.Handler;
import android.os.Looper;
import com.freevisiontech.cameralib.FVCamera2Manager;
import com.freevisiontech.cameralib.Size;
import com.freevisiontech.cameralib.utils.CameraUtils;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import org.opencv.core.CvType;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.xmisc.XMiscing;

/* JADX INFO: loaded from: classes33.dex */
public class FVTrackManagerEx implements Runnable {
    private static final String TAG = "FVTrackManagerEx";
    private static XMiscing xmisc = null;
    private Point center;
    private Size dimensions;
    private FVTrackObserver listener;
    private FVCamera2Manager manager;
    private Thread trackthread;
    private Mat yuvatfromcamera;
    private Rect startboundingBox = new Rect();
    private Point startboundingPt = null;
    private int tracktype = 0;
    private boolean istrack = false;
    private ObjTracking objTracking = new ObjTracking(1);

    /* JADX INFO: renamed from: YK */
    private int f106YK = 0;
    private boolean islosted = false;

    public FVTrackManagerEx(FVCamera2Manager parent, FVTrackObserver observer, int cameraPreviewWidth, int cameraPreviewHeight) {
        this.manager = null;
        this.listener = null;
        this.yuvatfromcamera = null;
        this.manager = parent;
        this.listener = observer;
        this.yuvatfromcamera = new Mat((cameraPreviewHeight / 2) + cameraPreviewHeight, cameraPreviewWidth, CvType.CV_8UC1);
        if (xmisc == null) {
            xmisc = XMiscing.getInstance();
        }
    }

    public boolean initTrack() {
        this.startboundingBox = new Rect();
        this.startboundingPt = null;
        this.tracktype = 0;
        return this.objTracking.initObjTrack();
    }

    public void startTracking(Rect rect) {
        this.tracktype = 2;
        this.startboundingBox = rect;
        this.startboundingPt = null;
        this.istrack = true;
    }

    public void startTracking(Point pnt) {
        this.tracktype = 1;
        this.startboundingPt = pnt;
        this.startboundingBox = new Rect();
        this.istrack = true;
    }

    public void stopTrack() {
        this.istrack = false;
        this.startboundingBox = new Rect();
        this.startboundingPt = null;
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC11831(), 500L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.tracking.FVTrackManagerEx$1 */
    class RunnableC11831 implements Runnable {
        RunnableC11831() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVTrackManagerEx.this.yuvatfromcamera.release();
            FVTrackManagerEx.this.objTracking.clear();
        }
    }

    public boolean update(byte[] frame) {
        boolean result;
        if (this.istrack && this.tracktype != 0) {
            byte2Mat(frame);
            if (this.tracktype == 1 && this.startboundingPt != null) {
                boolean rs = xmisc.cutDetect(this.yuvatfromcamera, this.startboundingPt, this.startboundingBox, true);
                CameraUtils.LogV("HTrack-XMiscing", "XMiscing 进入了  update  初次  初次  初次  初次 22222  startboundingBox:" + this.startboundingBox.toString());
                this.startboundingPt = null;
                if (!rs) {
                    return false;
                }
            } else if (this.tracktype == 2 && !this.objTracking.isTrackPreinited()) {
                CameraUtils.LogV("HTrack-XMiscing", "XMiscing 进入了  图像分割  图像分割  图像分割 ");
                boolean result2 = this.objTracking.preinit(this.yuvatfromcamera, this.startboundingBox);
                if (!result2) {
                    return false;
                }
            }
            if (!this.objTracking.isTrackInited()) {
                result = this.objTracking.init(this.yuvatfromcamera, this.startboundingBox);
                if (result) {
                    if (this.listener != null) {
                        this.listener.trackStarted();
                    }
                    startTrackingThread();
                } else {
                    if (this.listener != null) {
                        this.listener.initTrackFailed();
                        return result;
                    }
                    return result;
                }
            } else {
                System.currentTimeMillis();
                result = this.objTracking.update(this.yuvatfromcamera);
            }
            if (result) {
                if (this.listener != null) {
                    long t2 = System.currentTimeMillis();
                    this.listener.trackRect(videoRect2UIRect(this.objTracking.getmTrackRect()));
                    CameraUtils.LogV("HTrack-Rect", "-- 画框---" + (System.currentTimeMillis() - t2));
                    return result;
                }
                return result;
            }
            if (this.listener != null) {
                this.listener.trackLost();
                return result;
            }
            return result;
        }
        return false;
    }

    private void byte2Mat(byte[] frame) {
        if (frame != null) {
            this.yuvatfromcamera.put(0, 0, frame);
        }
    }

    public boolean isIstrack() {
        return this.istrack;
    }

    private void sendPoint2Gimbal() {
        int lensMode = ((Integer) SPUtils.get(MyApplication.getInstance().getApplicationContext(), "camera_lens_mode", 10102)).intValue();
        if (lensMode == 10101) {
            if (((int) this.center.f1199x) == 0 && ((int) this.center.f1200y) == 0) {
                if (!this.islosted) {
                    BleByteUtil.setPTZParameters((byte) 21, (byte) 0, (byte) 1);
                    this.islosted = true;
                    CameraUtils.LogV("FVTrackManagerEx", "****Losted****");
                    return;
                }
                return;
            }
            if (this.islosted) {
                BleByteUtil.setPTZParameters((byte) 21, (byte) 1, (byte) 1);
                this.islosted = false;
                CameraUtils.LogV("FVTrackManagerEx", "****Resumed****");
                return;
            }
            int sendX = (int) ((this.center.f1199x - ((double) (this.dimensions.getWidth() / 2))) * ((double) this.f106YK));
            int sendY = (int) ((this.center.f1200y - ((double) (this.dimensions.getHeight() / 2))) * ((double) this.f106YK));
            if (com.freevisiontech.fvmobile.utility.CameraUtils.getCurrentPageIndex() == 0) {
                BleByteUtil.sendPtzFollowData(sendX, -sendY);
            } else if (com.freevisiontech.fvmobile.utility.CameraUtils.getPhoneAngle() == 90 || com.freevisiontech.fvmobile.utility.CameraUtils.getPhoneAngle() == 270) {
                BleByteUtil.sendPtzFollowData(sendY, sendX);
            } else {
                BleByteUtil.sendPtzFollowData(sendX, -sendY);
            }
            CameraUtils.LogV("SendPoint2Gimbal", "send:" + sendX + ";" + sendY);
            return;
        }
        if (((int) this.center.f1199x) == 0 && ((int) this.center.f1200y) == 0) {
            if (!this.islosted) {
                BleByteUtil.setPTZParameters((byte) 21, (byte) 0, (byte) 1);
                this.islosted = true;
                CameraUtils.LogV("FVTrackManagerEx", "****Losted****");
                return;
            }
            return;
        }
        if (this.islosted) {
            BleByteUtil.setPTZParameters((byte) 21, (byte) 1, (byte) 1);
            this.islosted = false;
            CameraUtils.LogV("FVTrackManagerEx", "****Resumed****");
            return;
        }
        int sendX2 = (int) ((this.center.f1199x - ((double) (this.dimensions.getWidth() / 2))) * ((double) this.f106YK));
        int sendY2 = (int) ((this.center.f1200y - ((double) (this.dimensions.getHeight() / 2))) * ((double) this.f106YK));
        if (com.freevisiontech.fvmobile.utility.CameraUtils.getCurrentPageIndex() == 0) {
            BleByteUtil.sendPtzFollowData(sendX2, sendY2);
        } else if (com.freevisiontech.fvmobile.utility.CameraUtils.getPhoneAngle() == 90 || com.freevisiontech.fvmobile.utility.CameraUtils.getPhoneAngle() == 270) {
            BleByteUtil.sendPtzFollowData(-sendY2, sendX2);
        } else {
            BleByteUtil.sendPtzFollowData(sendX2, sendY2);
        }
        CameraUtils.LogV("SendPoint2Gimbal", "send:" + sendX2 + ";" + sendY2);
    }

    private void sendTrackEndTag2Gimbal() {
        BleByteUtil.setPTZParameters((byte) 21, (byte) 0);
    }

    private void startTrackingThread() {
        if (this.istrack) {
            if (this.trackthread != null && this.trackthread.isAlive()) {
                this.trackthread.stop();
            }
            this.trackthread = new Thread(this);
            this.trackthread.start();
        }
    }

    private Rect videoRect2UIRect(Rect rect) {
        return rect;
    }

    private Rect uiRect2VideoRect(Rect rect) {
        return rect;
    }

    private Point adjustPoint4Gimabal(Point pt) {
        return pt;
    }

    @Override // java.lang.Runnable
    public void run() {
        getPictrueSizeAndPercent();
        this.islosted = false;
        while (this.istrack) {
            sendPoint2Gimbal();
            if (this.istrack) {
                try {
                    Thread.sleep(30L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        if (this.listener != null) {
            this.listener.trackStopped();
        }
    }

    private void getPictrueSizeAndPercent() {
        this.center = adjustPoint4Gimabal(this.objTracking.getTrackPt());
        Size size = this.manager.getPreviewFrameSize();
        this.dimensions = size;
        this.f106YK = (int) (((double) (65535 / size.getWidth())) * 0.5d);
    }

    public static android.graphics.Rect OpenCVRect2GraphicRect(Rect opencvrect) {
        return new android.graphics.Rect(opencvrect.f1204x, opencvrect.f1205y, opencvrect.f1204x + opencvrect.width, opencvrect.f1205y + opencvrect.height);
    }

    public static Rect GraphicRect2OpenCVRect(android.graphics.Rect rect) {
        return new Rect(rect.left, rect.top, rect.right - rect.left, rect.bottom - rect.top);
    }

    public static Point GraphicPoint2OpenCVPoint(android.graphics.Point pnt) {
        return new Point(pnt.x, pnt.y);
    }

    public static android.graphics.Point OpenCVPoint2GraphicPoint(Point opencvpnt) {
        return new android.graphics.Point((int) opencvpnt.f1199x, (int) opencvpnt.f1200y);
    }
}
