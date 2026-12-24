package com.freevisiontech.tracking;

import com.freevisiontech.cameralib.utils.CameraUtils;
import org.opencv.core.Mat;
import org.opencv.core.Point;
import org.opencv.core.Rect;
import org.opencv.xtracking.XTracker;

/* JADX INFO: loaded from: classes33.dex */
public class ObjTracking {
    private static String TAG = "ObjTracking";
    private int mImgtype;
    private XTracker mTracker;
    private boolean mTrackingInited = false;
    private boolean mTrackingPreinited = false;
    private Point mTrackPt = null;
    private Point mTrackPtTwo = null;
    private Rect mTrackRect = null;
    private Mat mRgb = new Mat();
    private int Retfaile = 1;
    private int isBeforeret = 0;

    public ObjTracking(int imgtype) {
        this.mImgtype = 0;
        this.mImgtype = imgtype;
    }

    public boolean initObjTrack() {
        this.mTracker = XTracker.create("HogKCF");
        return this.mTracker != null;
    }

    public void clear() {
        this.mTrackingInited = false;
        this.mTrackingPreinited = false;
        this.mRgb.release();
        this.mTrackRect = null;
        this.mTrackPt = null;
        this.mTrackPtTwo = null;
    }

    public boolean preinit(Mat yuvImageMat, Rect boundingBox) {
        if (this.mTracker == null) {
            return false;
        }
        this.mTracker.setParam(0, 0, 1);
        Mat flow = new Mat();
        if (!this.mTracker.preInit(yuvImageMat, boundingBox, flow)) {
            return false;
        }
        this.mTrackingPreinited = true;
        return true;
    }

    public boolean init(Mat yuvImageMat, Rect boundingBox) {
        this.mTrackRect = boundingBox.clone();
        if (this.mTracker == null) {
            return false;
        }
        this.mTracker.setParam(0, 0, 1);
        if (!this.mTracker.init(yuvImageMat, this.mTrackRect)) {
            return false;
        }
        this.mTrackingInited = true;
        makeTrackPointFromTrackRect();
        return true;
    }

    public boolean update(Mat yuvImageMat) {
        if (this.mTracker == null) {
            CameraUtils.LogV(TAG, "Tracker is NULL!");
            return false;
        }
        if (!this.mTrackingInited) {
            CameraUtils.LogV(TAG, "Tracker is not inited!");
            return false;
        }
        long t2 = System.currentTimeMillis();
        boolean update = this.mTracker.update(yuvImageMat, this.mTrackRect);
        CameraUtils.LogV("HTrack_tkupdate", "TrackDuration_tkupdate duration =" + (System.currentTimeMillis() - t2));
        if (update) {
            makeTrackPointFromTrackRect();
            return update;
        }
        makeTrackPointFromTrackRect(0, 0);
        return update;
    }

    private void makeTrackPointFromTrackRect() {
        if (this.mTrackPt == null) {
            this.mTrackPt = new Point();
        }
        if (this.mTrackPtTwo == null) {
            this.mTrackPtTwo = new Point();
        }
        if (this.mTrackRect == null) {
            this.mTrackRect = new Rect(0, 0, 0, 0);
        }
        this.mTrackPt.f1199x = this.mTrackRect.f1204x + (this.mTrackRect.width / 2);
        this.mTrackPt.f1200y = this.mTrackRect.f1205y + (this.mTrackRect.height / 2);
    }

    private void makeTrackPointFromTrackRect(int pointX, int pointY) {
        if (this.mTrackPt == null) {
            this.mTrackPt = new Point();
        }
        this.mTrackPt.f1199x = pointX;
        this.mTrackPt.f1200y = pointY;
    }

    public Point getTrackPt() {
        if (this.mTrackPtTwo == null) {
            this.mTrackPtTwo = new Point();
        }
        this.mTrackPtTwo = this.mTrackPt;
        makeTrackPointFromTrackRect(0, 0);
        return this.mTrackPtTwo;
    }

    public Rect getmTrackRect() {
        if (this.mTrackRect == null) {
            this.mTrackRect = new Rect(0, 0, 0, 0);
        }
        return this.mTrackRect;
    }

    public boolean isTrackInited() {
        return this.mTrackingInited;
    }

    public boolean isTrackPreinited() {
        return this.mTrackingPreinited;
    }
}
