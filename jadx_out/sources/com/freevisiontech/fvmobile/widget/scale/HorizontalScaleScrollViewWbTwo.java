package com.freevisiontech.fvmobile.widget.scale;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;

/* JADX INFO: loaded from: classes33.dex */
public class HorizontalScaleScrollViewWbTwo extends BaseScaleViewWbTwo {
    private int mEndColor;
    private int mStartColor;

    public HorizontalScaleScrollViewWbTwo(Context context) {
        super(context);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
    }

    public HorizontalScaleScrollViewWbTwo(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
    }

    public HorizontalScaleScrollViewWbTwo(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
    }

    public HorizontalScaleScrollViewWbTwo(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.mStartColor = getResources().getColor(2131624010);
        this.mEndColor = getResources().getColor(2131624133);
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWbTwo
    protected void initVar() {
        this.mRectWidth = (this.mMax - this.mMin) * this.mScaleMargin;
        this.mRectHeight = this.mScaleHeight * 8;
        this.mScaleMaxHeight = this.mScaleHeight * 2;
        Log.e("-----------", "------------  mRectWidth: " + this.mRectWidth + "  ------ mRectHeight: " + this.mRectHeight);
        ViewGroup.MarginLayoutParams lp = new ViewGroup.MarginLayoutParams(this.mRectWidth, this.mRectHeight);
        setLayoutParams(lp);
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

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWbTwo
    protected void onDrawLine(Canvas canvas, Paint paint) {
        canvas.drawLine(0.0f, this.mRectHeight, this.mRectWidth, this.mRectHeight, paint);
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWbTwo
    protected void onDrawScale(Canvas canvas, Paint paint) {
        paint.setStrokeWidth(2.0f);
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
                paint.setStrokeWidth(2.0f);
                canvas.drawLine(this.mScaleMargin * i, this.mRectHeight - 20, this.mScaleMargin * i, (this.mRectHeight - this.mScaleMaxHeight) - 20, paint);
                paint.setStrokeWidth(0.0f);
                float k2 = k;
                if ("0.0".equals(String.valueOf(k2 / 10.0f))) {
                    paint.setColor(this.mEndColor);
                    Bitmap bit = BitmapFactory.decodeResource(getResources(), 2130903298);
                    canvas.drawBitmap(bit, (this.mScaleMargin * i) - 20, (((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20) - 35, paint);
                } else if ("1.0".equals(String.valueOf(k2 / 10.0f))) {
                    paint.setColor(this.mEndColor);
                    Bitmap bit2 = BitmapFactory.decodeResource(getResources(), 2130903306);
                    canvas.drawBitmap(bit2, (this.mScaleMargin * i) - 20, (((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20) - 35, paint);
                } else if ("2.0".equals(String.valueOf(k2 / 10.0f))) {
                    paint.setColor(this.mEndColor);
                    Bitmap bit3 = BitmapFactory.decodeResource(getResources(), 2130903309);
                    canvas.drawBitmap(bit3, (this.mScaleMargin * i) - 20, (((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20) - 35, paint);
                } else if ("3.0".equals(String.valueOf(k2 / 10.0f))) {
                    paint.setColor(this.mEndColor);
                    Bitmap bit4 = BitmapFactory.decodeResource(getResources(), 2130903302);
                    canvas.drawBitmap(bit4, (this.mScaleMargin * i) - 20, (((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20) - 35, paint);
                } else if ("4.0".equals(String.valueOf(k2 / 10.0f))) {
                    paint.setColor(this.mEndColor);
                    canvas.drawText("AUTO", this.mScaleMargin * i, ((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20, paint);
                } else {
                    paint.setColor(this.mEndColor);
                    canvas.drawText(String.valueOf((int) (k2 - 40.0f)), this.mScaleMargin * i, ((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20, paint);
                }
                k += 10;
            } else if (i > 40) {
                paint.setStrokeWidth(2.0f);
                paint.setColor(this.mEndColor);
                canvas.drawLine(this.mScaleMargin * i, ((this.mRectHeight - 10) - 20) - 10, this.mScaleMargin * i, ((this.mRectHeight - this.mScaleHeight) - 10) - 20, paint);
            } else if (i % 2 == 0) {
                paint.setColor(this.mEndColor);
                paint.setStyle(Paint.Style.FILL);
                canvas.drawCircle(this.mScaleMargin * i, (((this.mRectHeight - 10) - 20) - 10) - 3, 3.0f, paint);
            }
        }
    }

    public void setColor(int startColor, int endColor) {
        this.mStartColor = startColor;
        this.mEndColor = endColor;
        invalidate();
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWbTwo
    protected void onDrawPointer(Canvas canvas, Paint paint) {
        Bitmap bit;
        Bitmap bit2;
        Bitmap bit3;
        Bitmap bit4;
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
                if ("0.0".equals(String.valueOf(k2 / 10.0f))) {
                    if (this.mStartColor == getResources().getColor(2131624133)) {
                        bit4 = BitmapFactory.decodeResource(getResources(), 2130903298);
                    } else if (this.mStartColor == getResources().getColor(2131624055)) {
                        bit4 = BitmapFactory.decodeResource(getResources(), 2130903296);
                    } else {
                        bit4 = BitmapFactory.decodeResource(getResources(), 2130903297);
                    }
                    canvas.drawBitmap(bit4, (this.mCountScale * this.mScaleMargin) - 20, (((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20) - 35, paint);
                    return;
                }
                if ("1.0".equals(String.valueOf(k2 / 10.0f))) {
                    if (this.mStartColor == getResources().getColor(2131624133)) {
                        bit3 = BitmapFactory.decodeResource(getResources(), 2130903306);
                    } else if (this.mStartColor == getResources().getColor(2131624055)) {
                        bit3 = BitmapFactory.decodeResource(getResources(), 2130903304);
                    } else {
                        bit3 = BitmapFactory.decodeResource(getResources(), 2130903305);
                    }
                    canvas.drawBitmap(bit3, (this.mCountScale * this.mScaleMargin) - 20, (((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20) - 35, paint);
                    return;
                }
                if ("2.0".equals(String.valueOf(k2 / 10.0f))) {
                    if (this.mStartColor == getResources().getColor(2131624133)) {
                        bit2 = BitmapFactory.decodeResource(getResources(), 2130903309);
                    } else if (this.mStartColor == getResources().getColor(2131624055)) {
                        bit2 = BitmapFactory.decodeResource(getResources(), 2130903307);
                    } else {
                        bit2 = BitmapFactory.decodeResource(getResources(), 2130903308);
                    }
                    canvas.drawBitmap(bit2, (this.mCountScale * this.mScaleMargin) - 20, (((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20) - 35, paint);
                    return;
                }
                if ("3.0".equals(String.valueOf(k2 / 10.0f))) {
                    if (this.mStartColor == getResources().getColor(2131624133)) {
                        bit = BitmapFactory.decodeResource(getResources(), 2130903302);
                    } else if (this.mStartColor == getResources().getColor(2131624055)) {
                        bit = BitmapFactory.decodeResource(getResources(), 2130903300);
                    } else {
                        bit = BitmapFactory.decodeResource(getResources(), 2130903301);
                    }
                    canvas.drawBitmap(bit, (this.mCountScale * this.mScaleMargin) - 20, (((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20) - 35, paint);
                    return;
                }
                if ("4.0".equals(String.valueOf(k2 / 10.0f))) {
                    canvas.drawText("AUTO", this.mCountScale * this.mScaleMargin, ((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20, paint);
                } else {
                    canvas.drawText(String.valueOf((int) (k2 - 40.0f)), this.mCountScale * this.mScaleMargin, ((this.mRectHeight - this.mScaleMaxHeight) - 20) - 20, paint);
                }
            }
        }
    }

    @Override // com.freevisiontech.fvmobile.widget.scale.BaseScaleViewWbTwo
    public void scrollToScale(int val) {
        if (val >= this.mMin && val <= this.mMax) {
            int dx = (val - this.mCountScale) * this.mScaleMargin;
            smoothScrollBy(dx, 0);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        int x = (int) event.getX();
        switch (event.getAction()) {
            case 0:
                if (this.mScroller != null && !this.mScroller.isFinished()) {
                    this.mScroller.abortAnimation();
                }
                CameraUtils.setScaleScrollTouchStateWB(true);
                this.mScrollLastX = x;
                return true;
            case 1:
                CameraUtils.setScaleScrollTouchStateWB(true);
                if (this.mCountScale < this.mMin) {
                    this.mCountScale = this.mMin;
                }
                if (this.mCountScale > this.mMax) {
                    this.mCountScale = this.mMax;
                }
                int finalX = (this.mCountScale - this.mMidCountScale) * this.mScaleMargin;
                Log.e("-----------", "---------  指针位置   ------ " + finalX + "  " + (this.mCountScale - this.mMidCountScale) + "     中心位置:" + this.mMidCountScale + "   现在的位置:" + this.mCountScale);
                if (this.mCountScale < 40) {
                    if (this.mCountScale % 10 < 5) {
                        this.mCountScale -= this.mCountScale % 10;
                    } else {
                        this.mCountScale += 10 - (this.mCountScale % 10);
                    }
                    this.mScroller.setFinalX((this.mCountScale - this.mMidCountScale) * this.mScaleMargin);
                    postInvalidate();
                    return true;
                }
                this.mScroller.setFinalX(finalX);
                postInvalidate();
                return true;
            case 2:
                CameraUtils.setScaleScrollTouchStateWB(false);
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
