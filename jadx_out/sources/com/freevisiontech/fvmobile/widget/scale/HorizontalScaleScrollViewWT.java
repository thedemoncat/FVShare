package com.freevisiontech.fvmobile.widget.scale;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class HorizontalScaleScrollViewWT extends BaseScaleViewWT {
    private int mEndColor;
    private int mStartColor;
    private int mStartTransColor;
    private List<Long> queueTime;

    public HorizontalScaleScrollViewWT(Context context) {
        super(context);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
        this.mStartTransColor = getResources().getColor(2131624115);
    }

    public HorizontalScaleScrollViewWT(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
        this.mStartTransColor = getResources().getColor(2131624115);
    }

    public HorizontalScaleScrollViewWT(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
        this.mStartTransColor = getResources().getColor(2131624115);
    }

    public HorizontalScaleScrollViewWT(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
        this.mStartTransColor = getResources().getColor(2131624115);
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWT
    protected void initVar() {
        this.mRectWidth = (this.mMax - this.mMin) * this.mScaleMargin;
        this.mRectHeight = this.mScaleHeight * 8;
        this.mScaleMaxHeight = this.mScaleHeight * 2;
        Log.e("-----------", "------------  mRectWidth: " + this.mRectWidth + "  ------ mRectHeight: " + this.mRectHeight);
        ViewGroup.MarginLayoutParams lp = new ViewGroup.MarginLayoutParams(this.mRectWidth, this.mRectHeight);
        setLayoutParams(lp);
        setQueueTime();
        CameraUtils.setScaleMargin(this.mScaleMargin);
        CameraUtils.setMidCountScale(this.mMidCountScale);
        CameraUtils.setRectHeight(this.mRectHeight);
        CameraUtils.setScaleMaxHeight(this.mScaleMaxHeight);
        CameraUtils.setScaleHeight(this.mScaleHeight);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int height = View.MeasureSpec.makeMeasureSpec(this.mRectHeight, Integer.MIN_VALUE);
        super.onMeasure(widthMeasureSpec, height);
        this.mScaleScrollViewRange = getMeasuredWidth();
        this.mTempScale = ((this.mScaleScrollViewRange / this.mScaleMargin) / 2) + this.mMin;
        this.mMidCountScale = ((this.mScaleScrollViewRange / this.mScaleMargin) / 2) + this.mMin;
        CameraUtils.setScaleMargin(this.mScaleMargin);
        CameraUtils.setMidCountScale(this.mMidCountScale);
        CameraUtils.setRectHeight(this.mRectHeight);
        CameraUtils.setScaleMaxHeight(this.mScaleMaxHeight);
        CameraUtils.setScaleHeight(this.mScaleHeight);
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWT
    protected void onDrawLine(Canvas canvas, Paint paint) {
        canvas.drawLine(0.0f, this.mRectHeight, this.mRectWidth, this.mRectHeight, paint);
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWT
    protected void onDrawScale(Canvas canvas, Paint paint) {
        paint.setStrokeWidth(2.0f);
        String systemModel = Util.getSystemModel();
        if ("SM-N9500".equals(systemModel)) {
            paint.setTextSize(((this.mRectHeight / 4) * 3) / 4);
        } else {
            paint.setTextSize(this.mRectHeight / 4);
        }
        paint.setStyle(Paint.Style.FILL);
        int finalX = this.mScroller.getFinalX();
        int countScale = (this.mScaleScrollViewRange / this.mScaleMargin) / 2;
        int tmpCountScale = (int) Math.rint(((double) finalX) / ((double) this.mScaleMargin));
        int k = this.mMin;
        for (int i = 0; i <= this.mMax - this.mMin; i++) {
            if (i % 10 == 0) {
                paint.setStrokeWidth(2.0f);
                paint.setColor(this.mEndColor);
                canvas.drawLine(this.mScaleMargin * i, this.mRectHeight - 20, this.mScaleMargin * i, (this.mRectHeight - this.mScaleMaxHeight) - 20, paint);
                paint.setStrokeWidth(0.0f);
                float k2 = k;
                if ("0.0".equals(String.valueOf(k2 / 10.0f))) {
                    if (tmpCountScale + countScale == i) {
                        paint.setColor(this.mStartColor);
                    } else {
                        paint.setColor(this.mEndColor);
                    }
                    canvas.drawText(String.valueOf((10.0f + k2) / 10.0f), this.mScaleMargin * i, ((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20, paint);
                } else if ("1.0".equals(String.valueOf(k2 / 10.0f))) {
                    if (tmpCountScale + countScale == i) {
                        paint.setColor(this.mStartColor);
                    } else {
                        paint.setColor(this.mEndColor);
                    }
                    canvas.drawText(String.valueOf((10.0f + k2) / 10.0f), this.mScaleMargin * i, ((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20, paint);
                } else {
                    if (tmpCountScale + countScale == i) {
                        paint.setColor(this.mStartColor);
                    } else {
                        paint.setColor(this.mEndColor);
                    }
                    canvas.drawText(String.valueOf((10.0f + k2) / 10.0f), this.mScaleMargin * i, ((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20, paint);
                }
                k += 10;
            } else {
                paint.setStrokeWidth(2.0f);
                paint.setColor(this.mEndColor);
                canvas.drawLine(this.mScaleMargin * i, ((this.mRectHeight - 10) - 20) - 10, this.mScaleMargin * i, ((this.mRectHeight - this.mScaleHeight) - 10) - 20, paint);
            }
        }
    }

    public void setColor(int startColor, int endColor) {
        this.mStartColor = startColor;
        this.mEndColor = endColor;
        invalidate();
    }

    public void setColor(int startColor, int endColor, int endTransColor) {
        this.mStartColor = startColor;
        this.mEndColor = endColor;
        this.mStartTransColor = endTransColor;
        invalidate();
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWT
    protected void onDrawPointer(Canvas canvas, Paint paint) {
        paint.setColor(this.mStartColor);
        paint.setStrokeWidth(2.0f);
        int countScale = (this.mScaleScrollViewRange / this.mScaleMargin) / 2;
        int finalX = this.mScroller.getFinalX();
        int tmpCountScale = (int) Math.rint(((double) finalX) / ((double) this.mScaleMargin));
        this.mCountScale = tmpCountScale + countScale + this.mMin;
        if (this.mScrollListener != null) {
            this.mScrollListener.onScaleScroll(this.mCountScale);
            float k2 = this.mCountScale;
            if (this.mCountScale % 10 == 0) {
                paint.setStrokeWidth(0.0f);
                paint.setColor(this.mStartColor);
                if (!"0.0".equals(String.valueOf(k2 / 10.0f)) && "1.0".equals(String.valueOf(k2 / 10.0f))) {
                    canvas.drawText(String.valueOf((k2 + 10.0f) / 10.0f), this.mCountScale * this.mScaleMargin, ((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20, paint);
                } else {
                    canvas.drawText(String.valueOf((k2 + 10.0f) / 10.0f), this.mCountScale * this.mScaleMargin, ((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20, paint);
                }
            }
        }
        invalidate();
    }

    private void setQueueTime() {
        this.queueTime = new ArrayList();
        this.queueTime.clear();
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWT
    public void scrollToScale(int val) {
        int dx;
        if (val >= this.mMin && val <= this.mMax && (dx = (val - this.mCountScale) * this.mScaleMargin) != 0) {
            if (CameraUtils.getCurrentPageIndex() == 0) {
                this.queueTime.add(0, Long.valueOf(System.currentTimeMillis()));
                if (this.queueTime.size() <= 1) {
                    smoothScrollBy(dx, 0);
                    return;
                }
                if (this.queueTime.get(0).longValue() - this.queueTime.get(1).longValue() > 1000) {
                    this.queueTime.clear();
                    smoothScrollBy(dx, 0);
                    return;
                } else {
                    int timeSpace = (int) (this.queueTime.get(0).longValue() - this.queueTime.get(1).longValue());
                    int timeNums = timeSpace / 4;
                    new Handler().postDelayed(new RunnableC11741(dx), timeNums - 3);
                    return;
                }
            }
            smoothScrollBy(dx, 0);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.scale.HorizontalScaleScrollViewWT$1 */
    class RunnableC11741 implements Runnable {
        final /* synthetic */ int val$dx;

        RunnableC11741(int i) {
            this.val$dx = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            HorizontalScaleScrollViewWT.this.smoothScrollBy(this.val$dx / 4, 0);
        }
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWT
    public void scrollToScaleFirst(int val) {
        int dx = (val - this.mCountScale) * this.mScaleMargin;
        smoothScrollBy(dx, 0);
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWT
    public void scrollToScaleFirstNew(int val) {
        int dx = (val - this.mCountScale) * this.mScaleMargin;
        smoothScrollBy(dx, 0);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int x = (int) event.getX();
        switch (event.getAction()) {
            case 0:
                if (this.mScroller != null && !this.mScroller.isFinished()) {
                    this.mScroller.abortAnimation();
                }
                CameraUtils.setScaleScrollTouchStateWT(true);
                this.mScrollLastX = x;
                return true;
            case 1:
                CameraUtils.setScaleScrollTouchStateWT(true);
                if (this.mCountScale < this.mMin) {
                    this.mCountScale = this.mMin;
                }
                if (this.mCountScale > this.mMax) {
                    this.mCountScale = this.mMax;
                }
                int max = (Util.getDrawScaleWTMax() / 10) * 10;
                if (this.mCountScale < 0) {
                    this.mCountScale = 0;
                } else if (this.mCountScale > max) {
                    this.mCountScale = max;
                }
                int finalX = (this.mCountScale - this.mMidCountScale) * this.mScaleMargin;
                Log.e("------------", "-------- mMidCountScale  mMidCountScale  mMidCountScale  6666 -----" + this.mMidCountScale);
                Log.e("-----------", "---------  指针位置   ------ " + finalX + "  " + (this.mCountScale - this.mMidCountScale) + "     中心位置:" + this.mMidCountScale + "   现在的位置:" + this.mCountScale);
                this.mScroller.setFinalX(finalX);
                postInvalidate();
                return true;
            case 2:
                CameraUtils.setScaleScrollTouchStateWT(false);
                int dataX = this.mScrollLastX - x;
                if (this.mCountScale - this.mTempScale < 0) {
                    if (this.mCountScale <= this.mMin && dataX <= 0) {
                        return super.onTouchEvent(event);
                    }
                } else if (this.mCountScale - this.mTempScale > 0 && this.mCountScale >= this.mMax && dataX >= 0) {
                    return super.onTouchEvent(event);
                }
                smoothScrollBy(dataX, 0);
                this.mScrollLastX = x;
                postInvalidate();
                this.mTempScale = this.mCountScale;
                return true;
            default:
                return super.onTouchEvent(event);
        }
    }
}
