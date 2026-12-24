package com.freevisiontech.fvmobile.widget.scale;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class HorizontalScaleScrollViewEV extends BaseScaleViewEV {
    private int mEndColor;
    private int mStartColor;
    boolean touchScale;
    int touchScaleMoveNums;

    public HorizontalScaleScrollViewEV(Context context) {
        super(context);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
        this.touchScale = true;
        this.touchScaleMoveNums = 0;
    }

    public HorizontalScaleScrollViewEV(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
        this.touchScale = true;
        this.touchScaleMoveNums = 0;
    }

    public HorizontalScaleScrollViewEV(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
        this.touchScale = true;
        this.touchScaleMoveNums = 0;
    }

    public HorizontalScaleScrollViewEV(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
        this.touchScale = true;
        this.touchScaleMoveNums = 0;
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewEV
    protected void initVar() {
        this.mRectWidth = (this.mMax - this.mMin) * this.mScaleMargin;
        this.mRectHeight = this.mScaleHeight * 8;
        this.mScaleMaxHeight = this.mScaleHeight * 2;
        Log.e("-----------", "------------  mRectWidth: " + this.mRectWidth + "  ------ mRectHeight: " + this.mRectHeight);
        ViewGroup.MarginLayoutParams lp = new ViewGroup.MarginLayoutParams(this.mRectWidth, this.mRectHeight);
        setLayoutParams(lp);
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int height = View.MeasureSpec.makeMeasureSpec(this.mRectHeight, Integer.MIN_VALUE);
        super.onMeasure(widthMeasureSpec, height);
        this.mScaleScrollViewRange = getMeasuredWidth();
        this.mTempScale = ((this.mScaleScrollViewRange / this.mScaleMargin) / 2) + this.mMin;
        this.mMidCountScale = ((this.mScaleScrollViewRange / this.mScaleMargin) / 2) + this.mMin;
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewEV
    protected void onDrawLine(Canvas canvas, Paint paint) {
        canvas.drawLine(0.0f, this.mRectHeight, this.mRectWidth, this.mRectHeight, paint);
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewEV
    protected void onDrawScale(Canvas canvas, Paint paint) {
        String systemModel = Util.getSystemModel();
        if ("SM-N9500".equals(systemModel)) {
            paint.setTextSize(((this.mRectHeight / 4) * 3) / 4);
        } else {
            paint.setTextSize(this.mRectHeight / 4);
        }
        paint.setStyle(Paint.Style.FILL);
        int k = this.mMin;
        for (int i = 0; i <= this.mMax - this.mMin; i++) {
            if (i % 10 == 0) {
                float k2 = k;
                if ("0.0".equals(String.valueOf(k2 / 10.0f))) {
                    paint.setColor(this.mEndColor);
                    canvas.drawText(String.valueOf(((double) ((int) (k2 / 10.0f))) - CameraUtils.getScaleScrollViewEVMaxNums()), this.mScaleMargin * i, (this.mRectHeight - this.mScaleMaxHeight) - 20, paint);
                } else {
                    paint.setColor(this.mEndColor);
                    canvas.drawText(String.valueOf(((double) ((int) (k2 / 10.0f))) - CameraUtils.getScaleScrollViewEVMaxNums()), this.mScaleMargin * i, (this.mRectHeight - this.mScaleMaxHeight) - 20, paint);
                }
                k += 10;
            }
        }
    }

    public static int getDrawScaleISOPaint(int k2) {
        List<String> list = new ArrayList<>(Arrays.asList("29", "40", "50", "64", "80", "100", "125", "160", "200", "250", "320", "400", "500", "640", "800", "1000", "1250", "1600", "1856", "2000", "2200", "2300"));
        int title = Integer.parseInt(list.get((k2 / 10) - 1));
        return title;
    }

    public static int getDrawScaleEVPaint(int k2) {
        List<String> list = new ArrayList<>(Arrays.asList("-8", "-7", "-6", "-5", "-4", "-3", "-2", "-1", "0", "1", "2", "3", "4", "5", "6", "7", "8"));
        int title = Integer.parseInt(list.get(k2 / 10));
        return title;
    }

    public void setColor(int startColor, int endColor) {
        this.mStartColor = startColor;
        this.mEndColor = endColor;
        invalidate();
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewEV
    protected void onDrawPointer(Canvas canvas, Paint paint) {
        paint.setColor(this.mEndColor);
        int countScale = (this.mScaleScrollViewRange / this.mScaleMargin) / 2;
        int finalX = this.mScroller.getFinalX();
        int tmpCountScale = (int) Math.rint(((double) finalX) / ((double) this.mScaleMargin));
        this.mCountScale = tmpCountScale + countScale + this.mMin;
        if (this.mScrollListener != null) {
            if (this.mCountScale % 10 == 0) {
                Log.e("---------------", "--------  mCountScale 111 ------ 当是整数 ");
                this.mScrollListener.onScaleScroll(this.mCountScale);
            }
            float k2 = this.mCountScale;
            if (this.mCountScale % 10 == 0) {
                paint.setColor(this.mStartColor);
                if ("0.0".equals(String.valueOf(k2 / 10.0f))) {
                    canvas.drawText(String.valueOf(((double) ((int) (k2 / 10.0f))) - CameraUtils.getScaleScrollViewEVMaxNums()), this.mCountScale * this.mScaleMargin, (this.mRectHeight - this.mScaleMaxHeight) - 20, paint);
                } else {
                    canvas.drawText(String.valueOf(((double) ((int) (k2 / 10.0f))) - CameraUtils.getScaleScrollViewEVMaxNums()), this.mCountScale * this.mScaleMargin, (this.mRectHeight - this.mScaleMaxHeight) - 20, paint);
                }
                paint.setStyle(Paint.Style.FILL);
                canvas.drawCircle((this.mScaleMargin * countScale) + finalX, this.mRectHeight - 20, 4.0f, paint);
            }
        }
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewEV
    public void scrollToScale(int val) {
        if (val >= this.mMin && val <= this.mMax) {
            int dx = (val - this.mCountScale) * this.mScaleMargin;
            smoothScrollBy(dx, 0);
        }
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewEV
    public void scrollToScaleFirst(int val) {
        Log.e("-----------", "--------  8888  mMidCountScale ISO ----  : " + this.mMidCountScale);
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
                this.mScrollLastX = x;
                Log.e("------------", "------- x x x   x x x  ----- " + x);
                CameraUtils.setScaleScrollTouchStateEV(true);
                int dataX2 = this.mScrollLastX - x;
                if (this.mCountScale - this.mTempScale < 0) {
                    if (this.mCountScale <= this.mMin && dataX2 <= 0) {
                        this.touchScale = false;
                        this.touchScaleMoveNums = 1;
                        Log.e("------------", "--------   ------");
                    } else {
                        this.touchScale = true;
                        this.touchScaleMoveNums = 0;
                    }
                } else if (this.mCountScale - this.mTempScale > 0) {
                    if (this.mCountScale >= this.mMax && dataX2 >= 0) {
                        this.touchScale = false;
                        this.touchScaleMoveNums = 1;
                    } else {
                        this.touchScale = true;
                        this.touchScaleMoveNums = 0;
                    }
                }
                Log.e("-------------", "---------3 down -----" + this.touchScaleMoveNums);
                return true;
            case 1:
                CameraUtils.setScaleScrollTouchStateEV(true);
                if (this.mCountScale < this.mMin) {
                    this.mCountScale = this.mMin;
                }
                if (this.mCountScale > this.mMax) {
                    this.mCountScale = this.mMax;
                }
                int max = Util.getDrawScaleEVMax();
                if (this.mCountScale < 0) {
                    this.mCountScale = 0;
                } else if (this.mCountScale > max) {
                    this.mCountScale = max;
                }
                int finalX = (this.mCountScale - this.mMidCountScale) * this.mScaleMargin;
                Log.e("-----------", "---------  指针位置   ------ " + finalX + "  " + (this.mCountScale - this.mMidCountScale) + "     中心位置:" + this.mMidCountScale + "   现在的位置:" + this.mCountScale);
                if (this.mCountScale % 10 < 5) {
                    this.mCountScale -= this.mCountScale % 10;
                } else {
                    this.mCountScale += 10 - (this.mCountScale % 10);
                }
                int finalX2 = (this.mCountScale - this.mMidCountScale) * this.mScaleMargin;
                this.mScroller.setFinalX(finalX2);
                postInvalidate();
                Log.e("-------------", "---------3 up -----" + this.touchScaleMoveNums);
                this.touchScale = true;
                this.touchScaleMoveNums = 0;
                return true;
            case 2:
                CameraUtils.setScaleScrollTouchStateEV(false);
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
                this.touchScale = false;
                this.touchScaleMoveNums++;
                Log.e("-------------", "---------3 move -----" + this.touchScaleMoveNums);
                return true;
            default:
                return super.onTouchEvent(event);
        }
    }
}
