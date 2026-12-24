package me.iwf.photopicker.widget;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.OverScroller;
import android.widget.Scroller;
import me.iwf.photopicker.utils.PpEvent;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes50.dex */
public class TouchImageView extends AppCompatImageView {
    private static final String DEBUG = "DEBUG";
    private static final float SUPER_MAX_MULTIPLIER = 1.25f;
    private static final float SUPER_MIN_MULTIPLIER = 0.75f;
    private Context context;
    private ZoomVariables delayedZoomVariables;
    private float delta;
    private GestureDetector.OnDoubleTapListener doubleTapListener;
    private Fling fling;
    private boolean imageRenderedAtLeastOnce;

    /* JADX INFO: renamed from: m */
    private float[] f1190m;
    private GestureDetector mGestureDetector;
    private ScaleGestureDetector mScaleDetector;
    private ImageView.ScaleType mScaleType;
    private float matchViewHeight;
    private float matchViewWidth;
    private Matrix matrix;
    private float maxScale;
    private float minScale;
    private float normalizedScale;
    private boolean onDrawReady;
    private float prevMatchViewHeight;
    private float prevMatchViewWidth;
    private Matrix prevMatrix;
    private int prevViewHeight;
    private int prevViewWidth;
    private State state;
    private float superMaxScale;
    private float superMinScale;
    private OnTouchImageViewListener touchImageViewListener;
    private View.OnTouchListener userTouchListener;
    private int viewHeight;
    private int viewWidth;

    public interface OnTouchImageViewListener {
        void onMove();
    }

    private enum State {
        NONE,
        DRAG,
        ZOOM,
        FLING,
        ANIMATE_ZOOM
    }

    public TouchImageView(Context context) {
        super(context);
        this.doubleTapListener = null;
        this.userTouchListener = null;
        this.touchImageViewListener = null;
        this.delta = 1.0f;
        sharedConstructing(context);
    }

    public TouchImageView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.doubleTapListener = null;
        this.userTouchListener = null;
        this.touchImageViewListener = null;
        this.delta = 1.0f;
        sharedConstructing(context);
    }

    public TouchImageView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.doubleTapListener = null;
        this.userTouchListener = null;
        this.touchImageViewListener = null;
        this.delta = 1.0f;
        sharedConstructing(context);
    }

    private void sharedConstructing(Context context) {
        super.setClickable(true);
        this.context = context;
        this.mScaleDetector = new ScaleGestureDetector(context, new ScaleListener(this, null));
        this.mGestureDetector = new GestureDetector(context, new GestureListener(this, null));
        this.matrix = new Matrix();
        this.prevMatrix = new Matrix();
        this.f1190m = new float[9];
        this.normalizedScale = 1.0f;
        if (this.mScaleType == null) {
            this.mScaleType = ImageView.ScaleType.FIT_CENTER;
        }
        this.minScale = 1.0f;
        this.maxScale = 3.0f;
        this.superMinScale = 0.75f * this.minScale;
        this.superMaxScale = 1.25f * this.maxScale;
        setImageMatrix(this.matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
        setState(State.NONE);
        this.onDrawReady = false;
        EventBus.getDefault().register(this);
        super.setOnTouchListener(new PrivateOnTouchListener(this, null));
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener l) {
        this.userTouchListener = l;
    }

    public void setOnTouchImageViewListener(OnTouchImageViewListener l) {
        this.touchImageViewListener = l;
    }

    public void setOnDoubleTapListener(GestureDetector.OnDoubleTapListener l) {
        this.doubleTapListener = l;
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int resId) {
        super.setImageResource(resId);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bm) {
        super.setImageBitmap(bm);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        savePreviousImageValues();
        fitImageToView();
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType type) {
        if (type == ImageView.ScaleType.FIT_START || type == ImageView.ScaleType.FIT_END) {
            throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
        }
        if (type == ImageView.ScaleType.MATRIX) {
            super.setScaleType(ImageView.ScaleType.MATRIX);
            return;
        }
        this.mScaleType = type;
        if (this.onDrawReady) {
            setZoom(this);
        }
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return this.mScaleType;
    }

    public boolean isZoomed() {
        return this.normalizedScale != 1.0f;
    }

    public RectF getZoomedRect() {
        if (this.mScaleType == ImageView.ScaleType.FIT_XY) {
            throw new UnsupportedOperationException("getZoomedRect() not supported with FIT_XY");
        }
        PointF topLeft = transformCoordTouchToBitmap(0.0f, 0.0f, true);
        PointF bottomRight = transformCoordTouchToBitmap(this.viewWidth, this.viewHeight, true);
        float w = getDrawable().getIntrinsicWidth();
        float h = getDrawable().getIntrinsicHeight();
        return new RectF(topLeft.x / w, topLeft.y / h, bottomRight.x / w, bottomRight.y / h);
    }

    private void savePreviousImageValues() {
        if (this.matrix != null && this.viewHeight != 0 && this.viewWidth != 0) {
            this.matrix.getValues(this.f1190m);
            this.prevMatrix.setValues(this.f1190m);
            this.prevMatchViewHeight = this.matchViewHeight;
            this.prevMatchViewWidth = this.matchViewWidth;
            this.prevViewHeight = this.viewHeight;
            this.prevViewWidth = this.viewWidth;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        bundle.putFloat("saveScale", this.normalizedScale);
        bundle.putFloat("matchViewHeight", this.matchViewHeight);
        bundle.putFloat("matchViewWidth", this.matchViewWidth);
        bundle.putInt("viewWidth", this.viewWidth);
        bundle.putInt("viewHeight", this.viewHeight);
        this.matrix.getValues(this.f1190m);
        bundle.putFloatArray("matrix", this.f1190m);
        bundle.putBoolean("imageRendered", this.imageRenderedAtLeastOnce);
        return bundle;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable state) {
        if (state instanceof Bundle) {
            Bundle bundle = (Bundle) state;
            this.normalizedScale = bundle.getFloat("saveScale");
            this.f1190m = bundle.getFloatArray("matrix");
            this.prevMatrix.setValues(this.f1190m);
            this.prevMatchViewHeight = bundle.getFloat("matchViewHeight");
            this.prevMatchViewWidth = bundle.getFloat("matchViewWidth");
            this.prevViewHeight = bundle.getInt("viewHeight");
            this.prevViewWidth = bundle.getInt("viewWidth");
            this.imageRenderedAtLeastOnce = bundle.getBoolean("imageRendered");
            super.onRestoreInstanceState(bundle.getParcelable("instanceState"));
            return;
        }
        super.onRestoreInstanceState(state);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        this.onDrawReady = true;
        this.imageRenderedAtLeastOnce = true;
        if (this.delayedZoomVariables != null) {
            setZoom(this.delayedZoomVariables.scale, this.delayedZoomVariables.focusX, this.delayedZoomVariables.focusY, this.delayedZoomVariables.scaleType);
            this.delayedZoomVariables = null;
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        savePreviousImageValues();
    }

    public float getMaxZoom() {
        return this.maxScale;
    }

    public void setMaxZoom(float max) {
        this.maxScale = max;
        this.superMaxScale = 1.25f * this.maxScale;
    }

    public float getMinZoom() {
        return this.minScale;
    }

    public float getCurrentZoom() {
        return this.normalizedScale;
    }

    public void setMinZoom(float min) {
        this.minScale = min;
        this.superMinScale = 0.75f * this.minScale;
    }

    public void resetZoom() {
        this.normalizedScale = 1.0f;
        fitImageToView();
    }

    public void setZoom(float scale) {
        setZoom(scale, 0.5f, 0.5f);
    }

    public void setZoom(float scale, float focusX, float focusY) {
        setZoom(scale, focusX, focusY, this.mScaleType);
    }

    public void setZoom(float scale, float focusX, float focusY, ImageView.ScaleType scaleType) {
        if (!this.onDrawReady) {
            this.delayedZoomVariables = new ZoomVariables(scale, focusX, focusY, scaleType);
            return;
        }
        if (scaleType != this.mScaleType) {
            setScaleType(scaleType);
        }
        resetZoom();
        scaleImage(scale, this.viewWidth / 2, this.viewHeight / 2, true);
        this.matrix.getValues(this.f1190m);
        this.f1190m[2] = -((getImageWidth() * focusX) - (this.viewWidth * 0.5f));
        this.f1190m[5] = -((getImageHeight() * focusY) - (this.viewHeight * 0.5f));
        this.matrix.setValues(this.f1190m);
        fixTrans();
        setImageMatrix(this.matrix);
    }

    public void setZoom(TouchImageView img) {
        PointF center = img.getScrollPosition();
        setZoom(img.getCurrentZoom(), center.x, center.y, img.getScaleType());
    }

    public PointF getScrollPosition() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        int drawableWidth = drawable.getIntrinsicWidth();
        int drawableHeight = drawable.getIntrinsicHeight();
        PointF point = transformCoordTouchToBitmap(this.viewWidth / 2, this.viewHeight / 2, true);
        point.x /= drawableWidth;
        point.y /= drawableHeight;
        return point;
    }

    public void setScrollPosition(float focusX, float focusY) {
        setZoom(this.normalizedScale, focusX, focusY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fixTrans() {
        this.matrix.getValues(this.f1190m);
        float transX = this.f1190m[2];
        float transY = this.f1190m[5];
        float fixTransX = getFixTrans(transX, this.viewWidth, getImageWidth());
        float fixTransY = getFixTrans(transY, this.viewHeight, getImageHeight());
        if (fixTransX != 0.0f || fixTransY != 0.0f) {
            this.matrix.postTranslate(fixTransX, fixTransY);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fixScaleTrans() {
        fixTrans();
        this.matrix.getValues(this.f1190m);
        if (getImageWidth() < this.viewWidth) {
            this.f1190m[2] = (this.viewWidth - getImageWidth()) / 2.0f;
        }
        if (getImageHeight() < this.viewHeight) {
            this.f1190m[5] = (this.viewHeight - getImageHeight()) / 2.0f;
        }
        this.matrix.setValues(this.f1190m);
    }

    private float getFixTrans(float trans, float viewSize, float contentSize) {
        float minTrans;
        float maxTrans;
        if (contentSize <= viewSize) {
            minTrans = 0.0f;
            maxTrans = viewSize - contentSize;
        } else {
            minTrans = viewSize - contentSize;
            maxTrans = 0.0f;
        }
        if (trans < minTrans) {
            return (-trans) + minTrans;
        }
        if (trans > maxTrans) {
            return (-trans) + maxTrans;
        }
        return 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getFixDragTrans(float delta, float viewSize, float contentSize) {
        if (contentSize <= viewSize) {
            return 0.0f;
        }
        return delta;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageWidth() {
        return this.matchViewWidth * this.normalizedScale;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getImageHeight() {
        return this.matchViewHeight * this.normalizedScale;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        Drawable drawable = getDrawable();
        if (drawable == null || drawable.getIntrinsicWidth() == 0 || drawable.getIntrinsicHeight() == 0) {
            setMeasuredDimension(0, 0);
            return;
        }
        int drawableWidth = drawable.getIntrinsicWidth();
        int drawableHeight = drawable.getIntrinsicHeight();
        int widthSize = View.MeasureSpec.getSize(widthMeasureSpec);
        int widthMode = View.MeasureSpec.getMode(widthMeasureSpec);
        int heightSize = View.MeasureSpec.getSize(heightMeasureSpec);
        int heightMode = View.MeasureSpec.getMode(heightMeasureSpec);
        this.viewWidth = setViewSize(widthMode, widthSize, drawableWidth);
        this.viewHeight = setViewSize(heightMode, heightSize, drawableHeight);
        setMeasuredDimension(this.viewWidth, this.viewHeight);
        fitImageToView();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0087  */
    /* JADX WARN: Code duplicated, block: B:27:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:29:0x00de  */
    /* JADX WARN: Code duplicated, block: B:31:0x00e7  */
    private void fitImageToView() {
        Drawable drawable = getDrawable();
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0 && this.matrix != null && this.prevMatrix != null) {
            int drawableWidth = drawable.getIntrinsicWidth();
            int drawableHeight = drawable.getIntrinsicHeight();
            float scaleX = this.viewWidth / drawableWidth;
            float scaleY = this.viewHeight / drawableHeight;
            switch (C17101.$SwitchMap$android$widget$ImageView$ScaleType[this.mScaleType.ordinal()]) {
                case 1:
                    scaleY = 1.0f;
                    scaleX = 1.0f;
                    float redundantXSpace = this.viewWidth - (drawableWidth * scaleX);
                    float redundantYSpace = this.viewHeight - (drawableHeight * scaleY);
                    this.matchViewWidth = this.viewWidth - redundantXSpace;
                    this.matchViewHeight = this.viewHeight - redundantYSpace;
                    if (isZoomed() && !this.imageRenderedAtLeastOnce) {
                        this.matrix.setScale(scaleX, scaleY);
                        this.matrix.postTranslate(redundantXSpace / 2.0f, redundantYSpace / 2.0f);
                        this.normalizedScale = 1.0f;
                    } else {
                        if (this.prevMatchViewWidth != 0.0f || this.prevMatchViewHeight == 0.0f) {
                            savePreviousImageValues();
                        }
                        this.prevMatrix.getValues(this.f1190m);
                        this.f1190m[0] = (this.matchViewWidth / drawableWidth) * this.normalizedScale;
                        this.f1190m[4] = (this.matchViewHeight / drawableHeight) * this.normalizedScale;
                        float transX = this.f1190m[2];
                        float transY = this.f1190m[5];
                        float prevActualWidth = this.prevMatchViewWidth * this.normalizedScale;
                        float actualWidth = getImageWidth();
                        translateMatrixAfterRotate(2, transX, prevActualWidth, actualWidth, this.prevViewWidth, this.viewWidth, drawableWidth);
                        float prevActualHeight = this.prevMatchViewHeight * this.normalizedScale;
                        float actualHeight = getImageHeight();
                        translateMatrixAfterRotate(5, transY, prevActualHeight, actualHeight, this.prevViewHeight, this.viewHeight, drawableHeight);
                        this.matrix.setValues(this.f1190m);
                    }
                    fixTrans();
                    setImageMatrix(this.matrix);
                    return;
                case 2:
                    scaleY = Math.max(scaleX, scaleY);
                    scaleX = scaleY;
                    float redundantXSpace2 = this.viewWidth - (drawableWidth * scaleX);
                    float redundantYSpace2 = this.viewHeight - (drawableHeight * scaleY);
                    this.matchViewWidth = this.viewWidth - redundantXSpace2;
                    this.matchViewHeight = this.viewHeight - redundantYSpace2;
                    if (isZoomed()) {
                        if (this.prevMatchViewWidth != 0.0f) {
                            savePreviousImageValues();
                        } else {
                            savePreviousImageValues();
                        }
                        this.prevMatrix.getValues(this.f1190m);
                        this.f1190m[0] = (this.matchViewWidth / drawableWidth) * this.normalizedScale;
                        this.f1190m[4] = (this.matchViewHeight / drawableHeight) * this.normalizedScale;
                        float transX2 = this.f1190m[2];
                        float transY2 = this.f1190m[5];
                        float prevActualWidth2 = this.prevMatchViewWidth * this.normalizedScale;
                        float actualWidth2 = getImageWidth();
                        translateMatrixAfterRotate(2, transX2, prevActualWidth2, actualWidth2, this.prevViewWidth, this.viewWidth, drawableWidth);
                        float prevActualHeight2 = this.prevMatchViewHeight * this.normalizedScale;
                        float actualHeight2 = getImageHeight();
                        translateMatrixAfterRotate(5, transY2, prevActualHeight2, actualHeight2, this.prevViewHeight, this.viewHeight, drawableHeight);
                        this.matrix.setValues(this.f1190m);
                    } else {
                        if (this.prevMatchViewWidth != 0.0f) {
                            savePreviousImageValues();
                        } else {
                            savePreviousImageValues();
                        }
                        this.prevMatrix.getValues(this.f1190m);
                        this.f1190m[0] = (this.matchViewWidth / drawableWidth) * this.normalizedScale;
                        this.f1190m[4] = (this.matchViewHeight / drawableHeight) * this.normalizedScale;
                        float transX3 = this.f1190m[2];
                        float transY3 = this.f1190m[5];
                        float prevActualWidth3 = this.prevMatchViewWidth * this.normalizedScale;
                        float actualWidth3 = getImageWidth();
                        translateMatrixAfterRotate(2, transX3, prevActualWidth3, actualWidth3, this.prevViewWidth, this.viewWidth, drawableWidth);
                        float prevActualHeight3 = this.prevMatchViewHeight * this.normalizedScale;
                        float actualHeight3 = getImageHeight();
                        translateMatrixAfterRotate(5, transY3, prevActualHeight3, actualHeight3, this.prevViewHeight, this.viewHeight, drawableHeight);
                        this.matrix.setValues(this.f1190m);
                    }
                    fixTrans();
                    setImageMatrix(this.matrix);
                    return;
                case 3:
                    scaleY = Math.min(1.0f, Math.min(scaleX, scaleY));
                    scaleX = scaleY;
                    scaleY = Math.min(scaleX, scaleY);
                    scaleX = scaleY;
                    float redundantXSpace3 = this.viewWidth - (drawableWidth * scaleX);
                    float redundantYSpace3 = this.viewHeight - (drawableHeight * scaleY);
                    this.matchViewWidth = this.viewWidth - redundantXSpace3;
                    this.matchViewHeight = this.viewHeight - redundantYSpace3;
                    if (isZoomed()) {
                        if (this.prevMatchViewWidth != 0.0f) {
                            savePreviousImageValues();
                        } else {
                            savePreviousImageValues();
                        }
                        this.prevMatrix.getValues(this.f1190m);
                        this.f1190m[0] = (this.matchViewWidth / drawableWidth) * this.normalizedScale;
                        this.f1190m[4] = (this.matchViewHeight / drawableHeight) * this.normalizedScale;
                        float transX4 = this.f1190m[2];
                        float transY4 = this.f1190m[5];
                        float prevActualWidth4 = this.prevMatchViewWidth * this.normalizedScale;
                        float actualWidth4 = getImageWidth();
                        translateMatrixAfterRotate(2, transX4, prevActualWidth4, actualWidth4, this.prevViewWidth, this.viewWidth, drawableWidth);
                        float prevActualHeight4 = this.prevMatchViewHeight * this.normalizedScale;
                        float actualHeight4 = getImageHeight();
                        translateMatrixAfterRotate(5, transY4, prevActualHeight4, actualHeight4, this.prevViewHeight, this.viewHeight, drawableHeight);
                        this.matrix.setValues(this.f1190m);
                    } else {
                        if (this.prevMatchViewWidth != 0.0f) {
                            savePreviousImageValues();
                        } else {
                            savePreviousImageValues();
                        }
                        this.prevMatrix.getValues(this.f1190m);
                        this.f1190m[0] = (this.matchViewWidth / drawableWidth) * this.normalizedScale;
                        this.f1190m[4] = (this.matchViewHeight / drawableHeight) * this.normalizedScale;
                        float transX5 = this.f1190m[2];
                        float transY5 = this.f1190m[5];
                        float prevActualWidth5 = this.prevMatchViewWidth * this.normalizedScale;
                        float actualWidth5 = getImageWidth();
                        translateMatrixAfterRotate(2, transX5, prevActualWidth5, actualWidth5, this.prevViewWidth, this.viewWidth, drawableWidth);
                        float prevActualHeight5 = this.prevMatchViewHeight * this.normalizedScale;
                        float actualHeight5 = getImageHeight();
                        translateMatrixAfterRotate(5, transY5, prevActualHeight5, actualHeight5, this.prevViewHeight, this.viewHeight, drawableHeight);
                        this.matrix.setValues(this.f1190m);
                    }
                    fixTrans();
                    setImageMatrix(this.matrix);
                    return;
                case 4:
                    scaleY = Math.min(scaleX, scaleY);
                    scaleX = scaleY;
                    float redundantXSpace4 = this.viewWidth - (drawableWidth * scaleX);
                    float redundantYSpace4 = this.viewHeight - (drawableHeight * scaleY);
                    this.matchViewWidth = this.viewWidth - redundantXSpace4;
                    this.matchViewHeight = this.viewHeight - redundantYSpace4;
                    if (isZoomed()) {
                        if (this.prevMatchViewWidth != 0.0f) {
                            savePreviousImageValues();
                        } else {
                            savePreviousImageValues();
                        }
                        this.prevMatrix.getValues(this.f1190m);
                        this.f1190m[0] = (this.matchViewWidth / drawableWidth) * this.normalizedScale;
                        this.f1190m[4] = (this.matchViewHeight / drawableHeight) * this.normalizedScale;
                        float transX6 = this.f1190m[2];
                        float transY6 = this.f1190m[5];
                        float prevActualWidth6 = this.prevMatchViewWidth * this.normalizedScale;
                        float actualWidth6 = getImageWidth();
                        translateMatrixAfterRotate(2, transX6, prevActualWidth6, actualWidth6, this.prevViewWidth, this.viewWidth, drawableWidth);
                        float prevActualHeight6 = this.prevMatchViewHeight * this.normalizedScale;
                        float actualHeight6 = getImageHeight();
                        translateMatrixAfterRotate(5, transY6, prevActualHeight6, actualHeight6, this.prevViewHeight, this.viewHeight, drawableHeight);
                        this.matrix.setValues(this.f1190m);
                    } else {
                        if (this.prevMatchViewWidth != 0.0f) {
                            savePreviousImageValues();
                        } else {
                            savePreviousImageValues();
                        }
                        this.prevMatrix.getValues(this.f1190m);
                        this.f1190m[0] = (this.matchViewWidth / drawableWidth) * this.normalizedScale;
                        this.f1190m[4] = (this.matchViewHeight / drawableHeight) * this.normalizedScale;
                        float transX7 = this.f1190m[2];
                        float transY7 = this.f1190m[5];
                        float prevActualWidth7 = this.prevMatchViewWidth * this.normalizedScale;
                        float actualWidth7 = getImageWidth();
                        translateMatrixAfterRotate(2, transX7, prevActualWidth7, actualWidth7, this.prevViewWidth, this.viewWidth, drawableWidth);
                        float prevActualHeight7 = this.prevMatchViewHeight * this.normalizedScale;
                        float actualHeight7 = getImageHeight();
                        translateMatrixAfterRotate(5, transY7, prevActualHeight7, actualHeight7, this.prevViewHeight, this.viewHeight, drawableHeight);
                        this.matrix.setValues(this.f1190m);
                    }
                    fixTrans();
                    setImageMatrix(this.matrix);
                    return;
                case 5:
                    float redundantXSpace5 = this.viewWidth - (drawableWidth * scaleX);
                    float redundantYSpace5 = this.viewHeight - (drawableHeight * scaleY);
                    this.matchViewWidth = this.viewWidth - redundantXSpace5;
                    this.matchViewHeight = this.viewHeight - redundantYSpace5;
                    if (isZoomed()) {
                        if (this.prevMatchViewWidth != 0.0f) {
                            savePreviousImageValues();
                        } else {
                            savePreviousImageValues();
                        }
                        this.prevMatrix.getValues(this.f1190m);
                        this.f1190m[0] = (this.matchViewWidth / drawableWidth) * this.normalizedScale;
                        this.f1190m[4] = (this.matchViewHeight / drawableHeight) * this.normalizedScale;
                        float transX8 = this.f1190m[2];
                        float transY8 = this.f1190m[5];
                        float prevActualWidth8 = this.prevMatchViewWidth * this.normalizedScale;
                        float actualWidth8 = getImageWidth();
                        translateMatrixAfterRotate(2, transX8, prevActualWidth8, actualWidth8, this.prevViewWidth, this.viewWidth, drawableWidth);
                        float prevActualHeight8 = this.prevMatchViewHeight * this.normalizedScale;
                        float actualHeight8 = getImageHeight();
                        translateMatrixAfterRotate(5, transY8, prevActualHeight8, actualHeight8, this.prevViewHeight, this.viewHeight, drawableHeight);
                        this.matrix.setValues(this.f1190m);
                    } else {
                        if (this.prevMatchViewWidth != 0.0f) {
                            savePreviousImageValues();
                        } else {
                            savePreviousImageValues();
                        }
                        this.prevMatrix.getValues(this.f1190m);
                        this.f1190m[0] = (this.matchViewWidth / drawableWidth) * this.normalizedScale;
                        this.f1190m[4] = (this.matchViewHeight / drawableHeight) * this.normalizedScale;
                        float transX9 = this.f1190m[2];
                        float transY9 = this.f1190m[5];
                        float prevActualWidth9 = this.prevMatchViewWidth * this.normalizedScale;
                        float actualWidth9 = getImageWidth();
                        translateMatrixAfterRotate(2, transX9, prevActualWidth9, actualWidth9, this.prevViewWidth, this.viewWidth, drawableWidth);
                        float prevActualHeight9 = this.prevMatchViewHeight * this.normalizedScale;
                        float actualHeight9 = getImageHeight();
                        translateMatrixAfterRotate(5, transY9, prevActualHeight9, actualHeight9, this.prevViewHeight, this.viewHeight, drawableHeight);
                        this.matrix.setValues(this.f1190m);
                    }
                    fixTrans();
                    setImageMatrix(this.matrix);
                    return;
                default:
                    throw new UnsupportedOperationException("TouchImageView does not support FIT_START or FIT_END");
            }
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.widget.TouchImageView$1 */
    static /* synthetic */ class C17101 {
        static final /* synthetic */ int[] $SwitchMap$android$widget$ImageView$ScaleType = new int[ImageView.ScaleType.values().length];

        static {
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$android$widget$ImageView$ScaleType[ImageView.ScaleType.FIT_XY.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
            }
        }
    }

    private int setViewSize(int mode, int size, int drawableWidth) {
        switch (mode) {
            case Integer.MIN_VALUE:
                int viewSize = Math.min(drawableWidth, size);
                return viewSize;
            case 0:
                return drawableWidth;
            case 1073741824:
                return size;
            default:
                return size;
        }
    }

    private void translateMatrixAfterRotate(int axis, float trans, float prevImageSize, float imageSize, int prevViewSize, int viewSize, int drawableSize) {
        if (imageSize < viewSize) {
            this.f1190m[axis] = (viewSize - (drawableSize * this.f1190m[0])) * 0.5f;
        } else if (trans > 0.0f) {
            this.f1190m[axis] = -((imageSize - viewSize) * 0.5f);
        } else {
            float percentage = (Math.abs(trans) + (prevViewSize * 0.5f)) / prevImageSize;
            this.f1190m[axis] = -((percentage * imageSize) - (viewSize * 0.5f));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setState(State state) {
        this.state = state;
    }

    public boolean canScrollHorizontallyFroyo(int direction) {
        return canScrollHorizontally(direction);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int direction) {
        this.matrix.getValues(this.f1190m);
        float x = this.f1190m[2];
        if (getImageWidth() < this.viewWidth) {
            return false;
        }
        if (x < -1.0f || direction >= 0) {
            return (Math.abs(x) + ((float) this.viewWidth)) + 1.0f < getImageWidth() || direction <= 0;
        }
        return false;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(PpEvent event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    protected void receiveEvent(PpEvent event) {
        switch (event.getCode()) {
            case 546:
                this.delta = 1.0f;
                setZoom(1.0f);
                break;
            case 819:
                if (this.delta > 3.7d) {
                    this.delta = 3.7f;
                } else {
                    this.delta = (float) (((double) this.delta) + 0.1d);
                }
                setZoom(this.delta);
                break;
            case 1092:
                if (this.delta < 0.7d) {
                    this.delta = 0.7f;
                } else {
                    this.delta = (float) (((double) this.delta) - 0.1d);
                }
                setZoom(this.delta);
                break;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        EventBus.getDefault().unregister(this);
    }

    private class GestureListener extends GestureDetector.SimpleOnGestureListener {
        private GestureListener() {
        }

        /* synthetic */ GestureListener(TouchImageView x0, C17101 x1) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onSingleTapConfirmed(MotionEvent e) {
            return TouchImageView.this.doubleTapListener != null ? TouchImageView.this.doubleTapListener.onSingleTapConfirmed(e) : TouchImageView.this.performClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent e) {
            TouchImageView.this.performLongClick();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            if (TouchImageView.this.fling != null) {
                TouchImageView.this.fling.cancelFling();
            }
            TouchImageView.this.fling = TouchImageView.this.new Fling((int) velocityX, (int) velocityY);
            TouchImageView.this.compatPostOnAnimation(TouchImageView.this.fling);
            return super.onFling(e1, e2, velocityX, velocityY);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e) {
            boolean consumed = false;
            if (TouchImageView.this.doubleTapListener != null) {
                consumed = TouchImageView.this.doubleTapListener.onDoubleTap(e);
            }
            if (TouchImageView.this.state == State.NONE) {
                float targetZoom = TouchImageView.this.normalizedScale == TouchImageView.this.minScale ? TouchImageView.this.maxScale : TouchImageView.this.minScale;
                DoubleTapZoom doubleTap = TouchImageView.this.new DoubleTapZoom(targetZoom, e.getX(), e.getY(), false);
                TouchImageView.this.compatPostOnAnimation(doubleTap);
                return true;
            }
            return consumed;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTapEvent(MotionEvent e) {
            if (TouchImageView.this.doubleTapListener != null) {
                return TouchImageView.this.doubleTapListener.onDoubleTapEvent(e);
            }
            return false;
        }
    }

    private class PrivateOnTouchListener implements View.OnTouchListener {
        private PointF last;

        private PrivateOnTouchListener() {
            this.last = new PointF();
        }

        /* synthetic */ PrivateOnTouchListener(TouchImageView x0, C17101 x1) {
            this();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            TouchImageView.this.mScaleDetector.onTouchEvent(event);
            TouchImageView.this.mGestureDetector.onTouchEvent(event);
            PointF curr = new PointF(event.getX(), event.getY());
            if (TouchImageView.this.state == State.NONE || TouchImageView.this.state == State.DRAG || TouchImageView.this.state == State.FLING) {
                switch (event.getAction()) {
                    case 0:
                        this.last.set(curr);
                        if (TouchImageView.this.fling != null) {
                            TouchImageView.this.fling.cancelFling();
                        }
                        TouchImageView.this.setState(State.DRAG);
                        break;
                    case 1:
                    case 6:
                        TouchImageView.this.setState(State.NONE);
                        break;
                    case 2:
                        if (TouchImageView.this.state == State.DRAG) {
                            float deltaX = curr.x - this.last.x;
                            float deltaY = curr.y - this.last.y;
                            float fixTransX = TouchImageView.this.getFixDragTrans(deltaX, TouchImageView.this.viewWidth, TouchImageView.this.getImageWidth());
                            float fixTransY = TouchImageView.this.getFixDragTrans(deltaY, TouchImageView.this.viewHeight, TouchImageView.this.getImageHeight());
                            TouchImageView.this.matrix.postTranslate(fixTransX, fixTransY);
                            TouchImageView.this.fixTrans();
                            this.last.set(curr.x, curr.y);
                        }
                        break;
                }
            }
            TouchImageView.this.setImageMatrix(TouchImageView.this.matrix);
            if (TouchImageView.this.userTouchListener != null) {
                TouchImageView.this.userTouchListener.onTouch(v, event);
            }
            if (TouchImageView.this.touchImageViewListener != null) {
                TouchImageView.this.touchImageViewListener.onMove();
                return true;
            }
            return true;
        }
    }

    private class ScaleListener extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        private ScaleListener() {
        }

        /* synthetic */ ScaleListener(TouchImageView x0, C17101 x1) {
            this();
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScaleBegin(ScaleGestureDetector detector) {
            TouchImageView.this.setState(State.ZOOM);
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector detector) {
            TouchImageView.this.scaleImage(detector.getScaleFactor(), detector.getFocusX(), detector.getFocusY(), true);
            if (TouchImageView.this.touchImageViewListener != null) {
                TouchImageView.this.touchImageViewListener.onMove();
            }
            return true;
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public void onScaleEnd(ScaleGestureDetector detector) {
            super.onScaleEnd(detector);
            TouchImageView.this.setState(State.NONE);
            boolean animateToZoomBoundary = false;
            float targetZoom = TouchImageView.this.normalizedScale;
            if (TouchImageView.this.normalizedScale > TouchImageView.this.maxScale) {
                targetZoom = TouchImageView.this.maxScale;
                animateToZoomBoundary = true;
            } else if (TouchImageView.this.normalizedScale < TouchImageView.this.minScale) {
                targetZoom = TouchImageView.this.minScale;
                animateToZoomBoundary = true;
            }
            if (animateToZoomBoundary) {
                DoubleTapZoom doubleTap = TouchImageView.this.new DoubleTapZoom(targetZoom, TouchImageView.this.viewWidth / 2, TouchImageView.this.viewHeight / 2, true);
                TouchImageView.this.compatPostOnAnimation(doubleTap);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scaleImage(double deltaScale, float focusX, float focusY, boolean stretchImageToSuper) {
        float lowerScale;
        float upperScale;
        if (stretchImageToSuper) {
            lowerScale = this.superMinScale;
            upperScale = this.superMaxScale;
        } else {
            lowerScale = this.minScale;
            upperScale = this.maxScale;
        }
        float origScale = this.normalizedScale;
        this.normalizedScale = (float) (((double) this.normalizedScale) * deltaScale);
        if (this.normalizedScale > upperScale) {
            this.normalizedScale = upperScale;
            deltaScale = upperScale / origScale;
        } else if (this.normalizedScale < lowerScale) {
            this.normalizedScale = lowerScale;
            deltaScale = lowerScale / origScale;
        }
        this.matrix.postScale((float) deltaScale, (float) deltaScale, focusX, focusY);
        fixScaleTrans();
    }

    private class DoubleTapZoom implements Runnable {
        private static final float ZOOM_TIME = 500.0f;
        private float bitmapX;
        private float bitmapY;
        private PointF endTouch;
        private AccelerateDecelerateInterpolator interpolator = new AccelerateDecelerateInterpolator();
        private long startTime;
        private PointF startTouch;
        private float startZoom;
        private boolean stretchImageToSuper;
        private float targetZoom;

        DoubleTapZoom(float targetZoom, float focusX, float focusY, boolean stretchImageToSuper) {
            TouchImageView.this.setState(State.ANIMATE_ZOOM);
            this.startTime = System.currentTimeMillis();
            this.startZoom = TouchImageView.this.normalizedScale;
            this.targetZoom = targetZoom;
            this.stretchImageToSuper = stretchImageToSuper;
            PointF bitmapPoint = TouchImageView.this.transformCoordTouchToBitmap(focusX, focusY, false);
            this.bitmapX = bitmapPoint.x;
            this.bitmapY = bitmapPoint.y;
            this.startTouch = TouchImageView.this.transformCoordBitmapToTouch(this.bitmapX, this.bitmapY);
            this.endTouch = new PointF(TouchImageView.this.viewWidth / 2, TouchImageView.this.viewHeight / 2);
        }

        @Override // java.lang.Runnable
        public void run() {
            float t = interpolate();
            double deltaScale = calculateDeltaScale(t);
            TouchImageView.this.scaleImage(deltaScale, this.bitmapX, this.bitmapY, this.stretchImageToSuper);
            translateImageToCenterTouchPosition(t);
            TouchImageView.this.fixScaleTrans();
            TouchImageView.this.setImageMatrix(TouchImageView.this.matrix);
            if (TouchImageView.this.touchImageViewListener != null) {
                TouchImageView.this.touchImageViewListener.onMove();
            }
            if (t < 1.0f) {
                TouchImageView.this.compatPostOnAnimation(this);
            } else {
                TouchImageView.this.setState(State.NONE);
            }
        }

        private void translateImageToCenterTouchPosition(float t) {
            float targetX = this.startTouch.x + ((this.endTouch.x - this.startTouch.x) * t);
            float targetY = this.startTouch.y + ((this.endTouch.y - this.startTouch.y) * t);
            PointF curr = TouchImageView.this.transformCoordBitmapToTouch(this.bitmapX, this.bitmapY);
            TouchImageView.this.matrix.postTranslate(targetX - curr.x, targetY - curr.y);
        }

        private float interpolate() {
            long currTime = System.currentTimeMillis();
            float elapsed = (currTime - this.startTime) / 500.0f;
            return this.interpolator.getInterpolation(Math.min(1.0f, elapsed));
        }

        private double calculateDeltaScale(float t) {
            double zoom = this.startZoom + ((this.targetZoom - this.startZoom) * t);
            return zoom / ((double) TouchImageView.this.normalizedScale);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF transformCoordTouchToBitmap(float x, float y, boolean clipToBitmap) {
        this.matrix.getValues(this.f1190m);
        float origW = getDrawable().getIntrinsicWidth();
        float origH = getDrawable().getIntrinsicHeight();
        float transX = this.f1190m[2];
        float transY = this.f1190m[5];
        float finalX = ((x - transX) * origW) / getImageWidth();
        float finalY = ((y - transY) * origH) / getImageHeight();
        if (clipToBitmap) {
            finalX = Math.min(Math.max(finalX, 0.0f), origW);
            finalY = Math.min(Math.max(finalY, 0.0f), origH);
        }
        return new PointF(finalX, finalY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public PointF transformCoordBitmapToTouch(float bx, float by) {
        this.matrix.getValues(this.f1190m);
        float origW = getDrawable().getIntrinsicWidth();
        float origH = getDrawable().getIntrinsicHeight();
        float px = bx / origW;
        float py = by / origH;
        float finalX = this.f1190m[2] + (getImageWidth() * px);
        float finalY = this.f1190m[5] + (getImageHeight() * py);
        return new PointF(finalX, finalY);
    }

    private class Fling implements Runnable {
        int currX;
        int currY;
        CompatScroller scroller;

        Fling(int velocityX, int velocityY) {
            int maxX;
            int minX;
            int maxY;
            int minY;
            TouchImageView.this.setState(State.FLING);
            this.scroller = TouchImageView.this.new CompatScroller(TouchImageView.this.context);
            TouchImageView.this.matrix.getValues(TouchImageView.this.f1190m);
            int startX = (int) TouchImageView.this.f1190m[2];
            int startY = (int) TouchImageView.this.f1190m[5];
            if (TouchImageView.this.getImageWidth() > TouchImageView.this.viewWidth) {
                minX = TouchImageView.this.viewWidth - ((int) TouchImageView.this.getImageWidth());
                maxX = 0;
            } else {
                maxX = startX;
                minX = startX;
            }
            if (TouchImageView.this.getImageHeight() > TouchImageView.this.viewHeight) {
                minY = TouchImageView.this.viewHeight - ((int) TouchImageView.this.getImageHeight());
                maxY = 0;
            } else {
                maxY = startY;
                minY = startY;
            }
            this.scroller.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
            this.currX = startX;
            this.currY = startY;
        }

        public void cancelFling() {
            if (this.scroller != null) {
                TouchImageView.this.setState(State.NONE);
                this.scroller.forceFinished(true);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (TouchImageView.this.touchImageViewListener != null) {
                TouchImageView.this.touchImageViewListener.onMove();
            }
            if (this.scroller.isFinished()) {
                this.scroller = null;
                return;
            }
            if (this.scroller.computeScrollOffset()) {
                int newX = this.scroller.getCurrX();
                int newY = this.scroller.getCurrY();
                int transX = newX - this.currX;
                int transY = newY - this.currY;
                this.currX = newX;
                this.currY = newY;
                TouchImageView.this.matrix.postTranslate(transX, transY);
                TouchImageView.this.fixTrans();
                TouchImageView.this.setImageMatrix(TouchImageView.this.matrix);
                TouchImageView.this.compatPostOnAnimation(this);
            }
        }
    }

    @TargetApi(9)
    private class CompatScroller {
        boolean isPreGingerbread;
        OverScroller overScroller;
        Scroller scroller;

        public CompatScroller(Context context) {
            if (Build.VERSION.SDK_INT < 9) {
                this.isPreGingerbread = true;
                this.scroller = new Scroller(context);
            } else {
                this.isPreGingerbread = false;
                this.overScroller = new OverScroller(context);
            }
        }

        public void fling(int startX, int startY, int velocityX, int velocityY, int minX, int maxX, int minY, int maxY) {
            if (this.isPreGingerbread) {
                this.scroller.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
            } else {
                this.overScroller.fling(startX, startY, velocityX, velocityY, minX, maxX, minY, maxY);
            }
        }

        public void forceFinished(boolean finished) {
            if (this.isPreGingerbread) {
                this.scroller.forceFinished(finished);
            } else {
                this.overScroller.forceFinished(finished);
            }
        }

        public boolean isFinished() {
            return this.isPreGingerbread ? this.scroller.isFinished() : this.overScroller.isFinished();
        }

        public boolean computeScrollOffset() {
            if (this.isPreGingerbread) {
                return this.scroller.computeScrollOffset();
            }
            this.overScroller.computeScrollOffset();
            return this.overScroller.computeScrollOffset();
        }

        public int getCurrX() {
            return this.isPreGingerbread ? this.scroller.getCurrX() : this.overScroller.getCurrX();
        }

        public int getCurrY() {
            return this.isPreGingerbread ? this.scroller.getCurrY() : this.overScroller.getCurrY();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(16)
    public void compatPostOnAnimation(Runnable runnable) {
        if (Build.VERSION.SDK_INT >= 16) {
            postOnAnimation(runnable);
        } else {
            postDelayed(runnable, 16L);
        }
    }

    private class ZoomVariables {
        public float focusX;
        public float focusY;
        public float scale;
        public ImageView.ScaleType scaleType;

        public ZoomVariables(float scale, float focusX, float focusY, ImageView.ScaleType scaleType) {
            this.scale = scale;
            this.focusX = focusX;
            this.focusY = focusY;
            this.scaleType = scaleType;
        }
    }

    private void printMatrixInfo() {
        float[] n = new float[9];
        this.matrix.getValues(n);
        Log.d("DEBUG", "Scale: " + n[0] + " TransX: " + n[2] + " TransY: " + n[5]);
    }
}
