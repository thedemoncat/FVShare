package com.freevisiontech.fvmobile.widget.scale;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.annotation.StyleableRes;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.Scroller;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;

/* JADX INFO: loaded from: classes33.dex */
public abstract class BaseScaleViewMf extends View {
    public static final int[] ATTR = {2130771974, 2130771973, 2130771972, 2130771971};

    @StyleableRes
    public static final int LF_SCALE_CURRENT = 4;

    @StyleableRes
    public static final int LF_SCALE_HEIGHT = 3;

    @StyleableRes
    public static final int LF_SCALE_MARGIN = 2;

    @StyleableRes
    public static final int LF_SCALE_MAX = 1;

    @StyleableRes
    public static final int LF_SCALE_MIN = 0;
    protected int mCountScale;
    protected int mMax;
    protected int mMidCountScale;
    protected int mMin;
    protected int mRectHeight;
    protected int mRectWidth;
    protected int mScaleHeight;
    protected int mScaleMargin;
    protected int mScaleMaxHeight;
    protected int mScaleScrollViewRange;
    protected int mScrollLastX;
    protected OnScrollListener mScrollListener;
    protected Scroller mScroller;
    protected int mTempScale;

    public interface OnScrollListener {
        void onScaleScroll(int i);
    }

    protected abstract void initVar();

    protected abstract void onDrawLine(Canvas canvas, Paint paint);

    protected abstract void onDrawPointer(Canvas canvas, Paint paint);

    protected abstract void onDrawScale(Canvas canvas, Paint paint);

    public abstract void scrollToScale(int i);

    public abstract void scrollToScaleFirst(int i);

    public abstract void scrollToScaleFirstNew(int i);

    public BaseScaleViewMf(Context context) {
        super(context);
        init(null);
    }

    public BaseScaleViewMf(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(attrs);
    }

    public BaseScaleViewMf(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(attrs);
    }

    @TargetApi(21)
    public BaseScaleViewMf(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init(attrs);
    }

    protected void init(AttributeSet attrs) {
        TypedArray ta = getContext().obtainStyledAttributes(attrs, ATTR);
        this.mMin = ta.getInteger(0, 0);
        int lensMode = ((Integer) SPUtils.get(getContext(), "camera_lens_mode", 10102)).intValue();
        if (lensMode == 10101) {
            this.mMax = ta.getInteger(1, 1);
        } else {
            this.mMax = ta.getInteger(1, Util.getDrawScaleMFMax());
        }
        this.mScaleMargin = ta.getDimensionPixelOffset(2, 20);
        this.mScaleHeight = ta.getDimensionPixelOffset(3, 20);
        ta.recycle();
        this.mScroller = new Scroller(getContext());
        initVar();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setDither(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setTextAlign(Paint.Align.CENTER);
        onDrawScale(canvas, paint);
        onDrawPointer(canvas, paint);
        super.onDraw(canvas);
    }

    public void setCurScale(int val) {
        if (val >= this.mMin && val <= this.mMax) {
            scrollToScale(val);
            postInvalidate();
        }
    }

    public void setCurScaleFirst(int val) {
        Log.e("------------", "-------- mMidCountScale  mMidCountScale  mMidCountScale -----" + this.mMidCountScale);
        scrollToScaleFirst(val);
        postInvalidate();
    }

    public void setCurScaleFirstNew() {
        Log.e("------------", "-------- mMidCountScale  mMidCountScale  mMidCountScale  FirstNew -----  " + this.mMidCountScale);
        scrollToScaleFirstNew(this.mMidCountScale * (-1));
        postInvalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mScroller.computeScrollOffset()) {
            scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
            invalidate();
        }
    }

    public void smoothScrollBy(int dx, int dy) {
        this.mScroller.startScroll(this.mScroller.getFinalX(), this.mScroller.getFinalY(), dx, dy);
    }

    public void smoothScrollTo(int fx, int fy) {
        int dx = fx - this.mScroller.getFinalX();
        int dy = fy - this.mScroller.getFinalY();
        smoothScrollBy(dx, dy);
    }

    public void setOnScrollListener(OnScrollListener listener) {
        this.mScrollListener = listener;
    }
}
