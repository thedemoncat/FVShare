package com.yalantis.ucrop.util;

import android.support.annotation.NonNull;
import android.view.MotionEvent;

/* JADX INFO: loaded from: classes38.dex */
public class RotationGestureDetector {
    private static final int INVALID_POINTER_INDEX = -1;

    /* JADX INFO: renamed from: fX */
    private float f1183fX;

    /* JADX INFO: renamed from: fY */
    private float f1184fY;
    private float mAngle;
    private boolean mIsFirstTouch;
    private OnRotationGestureListener mListener;
    private int mPointerIndex1 = -1;
    private int mPointerIndex2 = -1;

    /* JADX INFO: renamed from: sX */
    private float f1185sX;

    /* JADX INFO: renamed from: sY */
    private float f1186sY;

    public interface OnRotationGestureListener {
        boolean onRotation(RotationGestureDetector rotationGestureDetector);
    }

    public RotationGestureDetector(OnRotationGestureListener listener) {
        this.mListener = listener;
    }

    public float getAngle() {
        return this.mAngle;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public boolean onTouchEvent(@NonNull MotionEvent event) {
        switch (event.getActionMasked()) {
            case 0:
                this.f1185sX = event.getX();
                this.f1186sY = event.getY();
                this.mPointerIndex1 = event.findPointerIndex(event.getPointerId(0));
                this.mAngle = 0.0f;
                this.mIsFirstTouch = true;
                return true;
            case 1:
                this.mPointerIndex1 = -1;
                return true;
            case 2:
                if (this.mPointerIndex1 != -1 && this.mPointerIndex2 != -1 && event.getPointerCount() > this.mPointerIndex2) {
                    float nsX = event.getX(this.mPointerIndex1);
                    float nsY = event.getY(this.mPointerIndex1);
                    float nfX = event.getX(this.mPointerIndex2);
                    float nfY = event.getY(this.mPointerIndex2);
                    if (this.mIsFirstTouch) {
                        this.mAngle = 0.0f;
                        this.mIsFirstTouch = false;
                    } else {
                        calculateAngleBetweenLines(this.f1183fX, this.f1184fY, this.f1185sX, this.f1186sY, nfX, nfY, nsX, nsY);
                    }
                    if (this.mListener != null) {
                        this.mListener.onRotation(this);
                    }
                    this.f1183fX = nfX;
                    this.f1184fY = nfY;
                    this.f1185sX = nsX;
                    this.f1186sY = nsY;
                }
                return true;
            case 3:
            case 4:
            default:
                return true;
            case 5:
                this.f1183fX = event.getX();
                this.f1184fY = event.getY();
                this.mPointerIndex2 = event.findPointerIndex(event.getPointerId(event.getActionIndex()));
                this.mAngle = 0.0f;
                this.mIsFirstTouch = true;
                return true;
            case 6:
                this.mPointerIndex2 = -1;
                return true;
        }
    }

    private float calculateAngleBetweenLines(float fx1, float fy1, float fx2, float fy2, float sx1, float sy1, float sx2, float sy2) {
        return calculateAngleDelta((float) Math.toDegrees((float) Math.atan2(fy1 - fy2, fx1 - fx2)), (float) Math.toDegrees((float) Math.atan2(sy1 - sy2, sx1 - sx2)));
    }

    private float calculateAngleDelta(float angleFrom, float angleTo) {
        this.mAngle = (angleTo % 360.0f) - (angleFrom % 360.0f);
        if (this.mAngle < -180.0f) {
            this.mAngle += 360.0f;
        } else if (this.mAngle > 180.0f) {
            this.mAngle -= 360.0f;
        }
        return this.mAngle;
    }

    public static class SimpleOnRotationGestureListener implements OnRotationGestureListener {
        @Override // com.yalantis.ucrop.util.RotationGestureDetector.OnRotationGestureListener
        public boolean onRotation(RotationGestureDetector rotationDetector) {
            return false;
        }
    }
}
