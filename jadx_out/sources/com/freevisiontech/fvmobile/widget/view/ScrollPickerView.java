package com.freevisiontech.fvmobile.widget.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.Scroller;
import com.freevisiontech.fvmobile.C0524R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public abstract class ScrollPickerView<T> extends View {
    private static final SlotInterpolator sAutoScrollInterpolator = new SlotInterpolator(null);
    private ValueAnimator mAutoScrollAnimator;
    private boolean mCanTap;
    private Drawable mCenterItemBackground;
    private int mCenterPoint;
    private int mCenterPosition;
    private int mCenterX;
    private int mCenterY;
    private List<T> mData;
    private boolean mDisallowInterceptTouch;
    private boolean mDisallowTouch;
    private boolean mDrawAllItem;
    private GestureDetector mGestureDetector;
    private boolean mIsAutoScrolling;
    private boolean mIsCirculation;
    private boolean mIsFling;
    private boolean mIsHorizontal;
    private boolean mIsInertiaScroll;
    private boolean mIsMovingCenter;
    private int mItemHeight;
    private int mItemSize;
    private int mItemWidth;
    private float mLastMoveX;
    private float mLastMoveY;
    private int mLastScrollX;
    private int mLastScrollY;
    private OnSelectedListener mListener;
    private float mMoveLength;
    private Paint mPaint;
    private Scroller mScroller;
    private int mSelected;
    private int mVisibleItemCount;

    public interface OnSelectedListener {
        void onSelected(ScrollPickerView scrollPickerView, int i);
    }

    public abstract void drawItem(Canvas canvas, List<T> list, int i, int i2, float f, float f2);

    public ScrollPickerView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public ScrollPickerView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.mVisibleItemCount = 3;
        this.mIsInertiaScroll = true;
        this.mIsCirculation = true;
        this.mDisallowInterceptTouch = false;
        this.mItemHeight = 0;
        this.mItemWidth = 0;
        this.mCenterPosition = -1;
        this.mMoveLength = 0.0f;
        this.mLastScrollY = 0;
        this.mLastScrollX = 0;
        this.mDisallowTouch = false;
        this.mCenterItemBackground = null;
        this.mCanTap = true;
        this.mIsHorizontal = false;
        this.mDrawAllItem = false;
        this.mIsAutoScrolling = false;
        this.mGestureDetector = new GestureDetector(getContext(), new FlingOnGestureListener(this, null));
        this.mScroller = new Scroller(getContext());
        this.mAutoScrollAnimator = ValueAnimator.ofInt(0, 0);
        this.mPaint = new Paint(1);
        this.mPaint.setStyle(Paint.Style.FILL);
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        if (attrs != null) {
            TypedArray typedArray = getContext().obtainStyledAttributes(attrs, C0524R.styleable.ScrollPickerView);
            if (typedArray.hasValue(0)) {
                setCenterItemBackground(typedArray.getDrawable(0));
            }
            setVisibleItemCount(typedArray.getInt(1, getVisibleItemCount()));
            setCenterPosition(typedArray.getInt(2, getCenterPosition()));
            setIsCirculation(typedArray.getBoolean(3, isIsCirculation()));
            setDisallowInterceptTouch(typedArray.getBoolean(4, isDisallowInterceptTouch()));
            setHorizontal(typedArray.getInt(5, this.mIsHorizontal ? 1 : 2) == 1);
            typedArray.recycle();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mData != null && this.mData.size() > 0) {
            if (this.mCenterItemBackground != null) {
                this.mCenterItemBackground.draw(canvas);
            }
            int length = Math.max(this.mCenterPosition + 1, this.mVisibleItemCount - this.mCenterPosition);
            int start = Math.min(length, this.mData.size());
            if (this.mDrawAllItem) {
                start = this.mData.size();
            }
            int i = start;
            while (i >= 1) {
                if (this.mDrawAllItem || i <= this.mCenterPosition + 1) {
                    int position = this.mSelected - i < 0 ? (this.mData.size() + this.mSelected) - i : this.mSelected - i;
                    if (this.mIsCirculation || this.mSelected - i >= 0) {
                        drawItem(canvas, this.mData, position, -i, this.mMoveLength, (this.mCenterPoint + this.mMoveLength) - (this.mItemSize * i));
                    }
                }
                if (this.mDrawAllItem || i <= this.mVisibleItemCount - this.mCenterPosition) {
                    int position2 = this.mSelected + i >= this.mData.size() ? (this.mSelected + i) - this.mData.size() : this.mSelected + i;
                    if (this.mIsCirculation) {
                        drawItem(canvas, this.mData, position2, i, this.mMoveLength, this.mCenterPoint + this.mMoveLength + (this.mItemSize * i));
                    } else if (this.mSelected + i < this.mData.size()) {
                        drawItem(canvas, this.mData, position2, i, this.mMoveLength, this.mCenterPoint + this.mMoveLength + (this.mItemSize * i));
                    }
                }
                i--;
            }
            drawItem(canvas, this.mData, this.mSelected, 0, this.mMoveLength, this.mCenterPoint + this.mMoveLength);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        reset();
    }

    private void reset() {
        if (this.mCenterPosition < 0) {
            this.mCenterPosition = this.mVisibleItemCount / 2;
        }
        if (this.mIsHorizontal) {
            this.mItemHeight = getMeasuredHeight();
            this.mItemWidth = getMeasuredWidth() / this.mVisibleItemCount;
            this.mCenterY = 0;
            this.mCenterX = this.mCenterPosition * this.mItemWidth;
            this.mItemSize = this.mItemWidth;
            this.mCenterPoint = this.mCenterX;
        } else {
            this.mItemHeight = getMeasuredHeight() / this.mVisibleItemCount;
            this.mItemWidth = getMeasuredWidth();
            this.mCenterY = this.mCenterPosition * this.mItemHeight;
            this.mCenterX = 0;
            this.mItemSize = this.mItemHeight;
            this.mCenterPoint = this.mCenterY;
        }
        if (this.mCenterItemBackground != null) {
            this.mCenterItemBackground.setBounds(this.mCenterX, this.mCenterY, this.mCenterX + this.mItemWidth, this.mCenterY + this.mItemHeight);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        if (!this.mDisallowTouch && !this.mGestureDetector.onTouchEvent(event)) {
            switch (event.getActionMasked()) {
                case 1:
                    this.mLastMoveY = event.getY();
                    this.mLastMoveX = event.getX();
                    moveToCenter();
                    break;
                case 2:
                    if (!this.mIsHorizontal) {
                        if (Math.abs(event.getY() - this.mLastMoveY) >= 0.1f) {
                            this.mMoveLength += event.getY() - this.mLastMoveY;
                            this.mLastMoveY = event.getY();
                            this.mLastMoveX = event.getX();
                            checkCirculation();
                            invalidate();
                        }
                    } else if (Math.abs(event.getX() - this.mLastMoveX) >= 0.1f) {
                        this.mMoveLength += event.getX() - this.mLastMoveX;
                        this.mLastMoveY = event.getY();
                        this.mLastMoveX = event.getX();
                        checkCirculation();
                        invalidate();
                    }
                    break;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void computeScroll(int curr, int end, float rate) {
        if (rate < 1.0f) {
            if (this.mIsHorizontal) {
                this.mMoveLength = (this.mMoveLength + curr) - this.mLastScrollX;
                this.mLastScrollX = curr;
            } else {
                this.mMoveLength = (this.mMoveLength + curr) - this.mLastScrollY;
                this.mLastScrollY = curr;
            }
            checkCirculation();
            invalidate();
            return;
        }
        this.mIsMovingCenter = false;
        this.mLastScrollY = 0;
        this.mLastScrollX = 0;
        if (this.mMoveLength > 0.0f) {
            if (this.mMoveLength < this.mItemSize / 2) {
                this.mMoveLength = 0.0f;
            } else {
                this.mMoveLength = this.mItemSize;
            }
        } else if ((-this.mMoveLength) < this.mItemSize / 2) {
            this.mMoveLength = 0.0f;
        } else {
            this.mMoveLength = -this.mItemSize;
        }
        checkCirculation();
        this.mMoveLength = 0.0f;
        this.mLastScrollY = 0;
        this.mLastScrollX = 0;
        notifySelected();
        invalidate();
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            if (this.mIsHorizontal) {
                this.mMoveLength = (this.mMoveLength + this.mScroller.getCurrX()) - this.mLastScrollX;
            } else {
                this.mMoveLength = (this.mMoveLength + this.mScroller.getCurrY()) - this.mLastScrollY;
            }
            this.mLastScrollY = this.mScroller.getCurrY();
            this.mLastScrollX = this.mScroller.getCurrX();
            checkCirculation();
            invalidate();
            return;
        }
        if (this.mIsFling) {
            this.mIsFling = false;
            moveToCenter();
        } else if (this.mIsMovingCenter) {
            this.mMoveLength = 0.0f;
            this.mIsMovingCenter = false;
            this.mLastScrollY = 0;
            this.mLastScrollX = 0;
            notifySelected();
        }
    }

    public void cancelScroll() {
        this.mLastScrollY = 0;
        this.mLastScrollX = 0;
        this.mIsMovingCenter = false;
        this.mIsFling = false;
        this.mScroller.abortAnimation();
        stopAutoScroll();
    }

    private void checkCirculation() {
        if (this.mMoveLength >= this.mItemSize) {
            int span = (int) (this.mMoveLength / this.mItemSize);
            this.mSelected -= span;
            if (this.mSelected < 0) {
                if (this.mIsCirculation) {
                    do {
                        this.mSelected = this.mData.size() + this.mSelected;
                    } while (this.mSelected < 0);
                    this.mMoveLength = (this.mMoveLength - this.mItemSize) % this.mItemSize;
                    return;
                }
                this.mSelected = 0;
                this.mMoveLength = this.mItemSize;
                if (this.mIsFling) {
                    this.mScroller.forceFinished(true);
                }
                if (this.mIsMovingCenter) {
                    scroll(this.mMoveLength, 0);
                    return;
                }
                return;
            }
            this.mMoveLength = (this.mMoveLength - this.mItemSize) % this.mItemSize;
            return;
        }
        if (this.mMoveLength <= (-this.mItemSize)) {
            int span2 = (int) ((-this.mMoveLength) / this.mItemSize);
            this.mSelected += span2;
            if (this.mSelected >= this.mData.size()) {
                if (this.mIsCirculation) {
                    do {
                        this.mSelected -= this.mData.size();
                    } while (this.mSelected >= this.mData.size());
                    this.mMoveLength = (this.mMoveLength + this.mItemSize) % this.mItemSize;
                    return;
                }
                this.mSelected = this.mData.size() - 1;
                this.mMoveLength = -this.mItemSize;
                if (this.mIsFling) {
                    this.mScroller.forceFinished(true);
                }
                if (this.mIsMovingCenter) {
                    scroll(this.mMoveLength, 0);
                    return;
                }
                return;
            }
            this.mMoveLength = (this.mMoveLength + this.mItemSize) % this.mItemSize;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void moveToCenter() {
        if (this.mScroller.isFinished() && !this.mIsFling && this.mMoveLength != 0.0f) {
            cancelScroll();
            if (this.mMoveLength > 0.0f) {
                if (this.mIsHorizontal) {
                    if (this.mMoveLength < this.mItemWidth / 2) {
                        scroll(this.mMoveLength, 0);
                        return;
                    } else {
                        scroll(this.mMoveLength, this.mItemWidth);
                        return;
                    }
                }
                if (this.mMoveLength < this.mItemHeight / 2) {
                    scroll(this.mMoveLength, 0);
                    return;
                } else {
                    scroll(this.mMoveLength, this.mItemHeight);
                    return;
                }
            }
            if (this.mIsHorizontal) {
                if ((-this.mMoveLength) < this.mItemWidth / 2) {
                    scroll(this.mMoveLength, 0);
                    return;
                } else {
                    scroll(this.mMoveLength, -this.mItemWidth);
                    return;
                }
            }
            if ((-this.mMoveLength) < this.mItemHeight / 2) {
                scroll(this.mMoveLength, 0);
            } else {
                scroll(this.mMoveLength, -this.mItemHeight);
            }
        }
    }

    private void scroll(float from, int to) {
        if (this.mIsHorizontal) {
            this.mLastScrollX = (int) from;
            this.mIsMovingCenter = true;
            this.mScroller.startScroll((int) from, 0, 0, 0);
            this.mScroller.setFinalX(to);
        } else {
            this.mLastScrollY = (int) from;
            this.mIsMovingCenter = true;
            this.mScroller.startScroll(0, (int) from, 0, 0);
            this.mScroller.setFinalY(to);
        }
        invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fling(float from, float vel) {
        if (this.mIsHorizontal) {
            this.mLastScrollX = (int) from;
            this.mIsFling = true;
            this.mScroller.fling((int) from, 0, (int) vel, 0, this.mItemWidth * (-10), this.mItemWidth * 10, 0, 0);
        } else {
            this.mLastScrollY = (int) from;
            this.mIsFling = true;
            this.mScroller.fling(0, (int) from, 0, (int) vel, 0, 0, this.mItemHeight * (-10), this.mItemHeight * 10);
        }
        invalidate();
    }

    private void notifySelected() {
        if (this.mListener != null) {
            post(new RunnableC11771());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.view.ScrollPickerView$1 */
    class RunnableC11771 implements Runnable {
        RunnableC11771() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollPickerView.this.mListener.onSelected(ScrollPickerView.this, ScrollPickerView.this.mSelected);
        }
    }

    public void autoScrollFast(int position, long duration, float speed, Interpolator interpolator) {
        if (!this.mIsAutoScrolling && this.mIsCirculation) {
            cancelScroll();
            this.mIsAutoScrolling = true;
            int length = (int) (duration * speed);
            int circle = (int) (((length * 1.0f) / (this.mData.size() * this.mItemSize)) + 0.5f);
            if (circle <= 0) {
                circle = 1;
            }
            int aPlan = (this.mData.size() * circle * this.mItemSize) + ((this.mSelected - position) * this.mItemSize);
            int bPlan = aPlan + (this.mData.size() * this.mItemSize);
            int end = Math.abs(length - aPlan) < Math.abs(length - bPlan) ? aPlan : bPlan;
            this.mAutoScrollAnimator.cancel();
            this.mAutoScrollAnimator.setIntValues(0, end);
            this.mAutoScrollAnimator.setInterpolator(interpolator);
            this.mAutoScrollAnimator.setDuration(duration);
            this.mAutoScrollAnimator.removeAllUpdateListeners();
            if (end != 0) {
                this.mAutoScrollAnimator.addUpdateListener(new C11782(end));
                this.mAutoScrollAnimator.removeAllListeners();
                this.mAutoScrollAnimator.addListener(new C11793());
                this.mAutoScrollAnimator.start();
                return;
            }
            computeScroll(end, end, 1.0f);
            this.mIsAutoScrolling = false;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.view.ScrollPickerView$2 */
    class C11782 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$end;

        C11782(int i) {
            this.val$end = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            float rate = (animation.getCurrentPlayTime() * 1.0f) / animation.getDuration();
            ScrollPickerView.this.computeScroll(((Integer) animation.getAnimatedValue()).intValue(), this.val$end, rate);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.view.ScrollPickerView$3 */
    class C11793 extends AnimatorListenerAdapter {
        C11793() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            ScrollPickerView.this.mIsAutoScrolling = false;
        }
    }

    public void autoScrollFast(int position, long duration) {
        float speed = dip2px(0.6f);
        autoScrollFast(position, duration, speed, sAutoScrollInterpolator);
    }

    public void autoScrollFast(int position, long duration, float speed) {
        autoScrollFast(position, duration, speed, sAutoScrollInterpolator);
    }

    public void autoScrollToPosition(int toPosition, long duration, Interpolator interpolator) {
        int endY = (this.mSelected - (toPosition % this.mData.size())) * this.mItemHeight;
        autoScrollTo(endY, duration, interpolator, false);
    }

    public void autoScrollTo(int endY, long duration, Interpolator interpolator, boolean canIntercept) {
        if (!this.mIsAutoScrolling) {
            boolean temp = this.mDisallowTouch;
            this.mDisallowTouch = !canIntercept;
            this.mIsAutoScrolling = true;
            this.mAutoScrollAnimator.cancel();
            this.mAutoScrollAnimator.setIntValues(0, endY);
            this.mAutoScrollAnimator.setInterpolator(interpolator);
            this.mAutoScrollAnimator.setDuration(duration);
            this.mAutoScrollAnimator.removeAllUpdateListeners();
            this.mAutoScrollAnimator.addUpdateListener(new C11804(endY));
            this.mAutoScrollAnimator.removeAllListeners();
            this.mAutoScrollAnimator.addListener(new C11815(temp));
            this.mAutoScrollAnimator.start();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.view.ScrollPickerView$4 */
    class C11804 implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ int val$endY;

        C11804(int i) {
            this.val$endY = i;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator animation) {
            float rate = (animation.getCurrentPlayTime() * 1.0f) / animation.getDuration();
            ScrollPickerView.this.computeScroll(((Integer) animation.getAnimatedValue()).intValue(), this.val$endY, rate);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.view.ScrollPickerView$5 */
    class C11815 extends AnimatorListenerAdapter {
        final /* synthetic */ boolean val$temp;

        C11815(boolean z) {
            this.val$temp = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            ScrollPickerView.this.mIsAutoScrolling = false;
            ScrollPickerView.this.mDisallowTouch = this.val$temp;
        }
    }

    public void stopAutoScroll() {
        this.mIsAutoScrolling = false;
        this.mAutoScrollAnimator.cancel();
    }

    private static class SlotInterpolator implements Interpolator {
        private SlotInterpolator() {
        }

        /* synthetic */ SlotInterpolator(RunnableC11771 x0) {
            this();
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float input) {
            return ((float) (Math.cos(((double) (1.0f + input)) * 3.141592653589793d) / 2.0d)) + 0.5f;
        }
    }

    private class FlingOnGestureListener extends GestureDetector.SimpleOnGestureListener {
        private boolean mIsScrollingLastTime;

        private FlingOnGestureListener() {
            this.mIsScrollingLastTime = false;
        }

        /* synthetic */ FlingOnGestureListener(ScrollPickerView x0, RunnableC11771 x1) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent e) {
            ViewParent parent;
            if (ScrollPickerView.this.mDisallowInterceptTouch && (parent = ScrollPickerView.this.getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            this.mIsScrollingLastTime = ScrollPickerView.this.isScrolling();
            ScrollPickerView.this.cancelScroll();
            ScrollPickerView.this.mLastMoveY = e.getY();
            ScrollPickerView.this.mLastMoveX = e.getX();
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
            if (ScrollPickerView.this.mIsInertiaScroll) {
                ScrollPickerView.this.cancelScroll();
                if (ScrollPickerView.this.mIsHorizontal) {
                    ScrollPickerView.this.fling(ScrollPickerView.this.mMoveLength, velocityX);
                    return true;
                }
                ScrollPickerView.this.fling(ScrollPickerView.this.mMoveLength, velocityY);
                return true;
            }
            return true;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent e) {
            float lastMove;
            ScrollPickerView.this.mLastMoveY = e.getY();
            ScrollPickerView.this.mLastMoveX = e.getX();
            if (ScrollPickerView.this.isHorizontal()) {
                ScrollPickerView.this.mCenterPoint = ScrollPickerView.this.mCenterX;
                lastMove = ScrollPickerView.this.mLastMoveX;
            } else {
                ScrollPickerView.this.mCenterPoint = ScrollPickerView.this.mCenterY;
                lastMove = ScrollPickerView.this.mLastMoveY;
            }
            if (!ScrollPickerView.this.mCanTap || ScrollPickerView.this.isScrolling() || this.mIsScrollingLastTime) {
                ScrollPickerView.this.moveToCenter();
                return true;
            }
            if (lastMove >= ScrollPickerView.this.mCenterPoint && lastMove <= ScrollPickerView.this.mCenterPoint + ScrollPickerView.this.mItemSize) {
                ScrollPickerView.this.performClick();
                return true;
            }
            if (lastMove < ScrollPickerView.this.mCenterPoint) {
                int move = ScrollPickerView.this.mItemSize;
                ScrollPickerView.this.autoScrollTo(move, 150L, ScrollPickerView.sAutoScrollInterpolator, false);
                return true;
            }
            if (lastMove > ScrollPickerView.this.mCenterPoint + ScrollPickerView.this.mItemSize) {
                int move2 = -ScrollPickerView.this.mItemSize;
                ScrollPickerView.this.autoScrollTo(move2, 150L, ScrollPickerView.sAutoScrollInterpolator, false);
                return true;
            }
            ScrollPickerView.this.moveToCenter();
            return true;
        }
    }

    public List<T> getData() {
        return this.mData;
    }

    public void setData(List<T> data) {
        if (data == null) {
            this.mData = new ArrayList();
        } else {
            this.mData = data;
        }
        this.mSelected = 0;
        invalidate();
    }

    public T getSelectedItem() {
        return this.mData.get(this.mSelected);
    }

    public int getSelectedPosition() {
        return this.mSelected;
    }

    public void setSelectedPosition(int position) {
        if (position >= 0 && position <= this.mData.size() - 1 && position != this.mSelected) {
            this.mSelected = position;
            invalidate();
            if (this.mListener != null) {
                notifySelected();
            }
        }
    }

    public void setOnSelectedListener(OnSelectedListener listener) {
        this.mListener = listener;
    }

    public OnSelectedListener getListener() {
        return this.mListener;
    }

    public boolean isInertiaScroll() {
        return this.mIsInertiaScroll;
    }

    public void setInertiaScroll(boolean inertiaScroll) {
        this.mIsInertiaScroll = inertiaScroll;
    }

    public boolean isIsCirculation() {
        return this.mIsCirculation;
    }

    public void setIsCirculation(boolean isCirculation) {
        this.mIsCirculation = isCirculation;
    }

    public boolean isDisallowInterceptTouch() {
        return this.mDisallowInterceptTouch;
    }

    public int getVisibleItemCount() {
        return this.mVisibleItemCount;
    }

    public void setVisibleItemCount(int visibleItemCount) {
        this.mVisibleItemCount = visibleItemCount;
        reset();
        invalidate();
    }

    public void setDisallowInterceptTouch(boolean disallowInterceptTouch) {
        this.mDisallowInterceptTouch = disallowInterceptTouch;
    }

    public int getItemHeight() {
        return this.mItemHeight;
    }

    public int getItemWidth() {
        return this.mItemWidth;
    }

    public int getItemSize() {
        return this.mItemSize;
    }

    public int getCenterX() {
        return this.mCenterX;
    }

    public int getCenterY() {
        return this.mCenterY;
    }

    public int getCenterPoint() {
        return this.mCenterPoint;
    }

    public boolean isDisallowTouch() {
        return this.mDisallowTouch;
    }

    public void setDisallowTouch(boolean disallowTouch) {
        this.mDisallowTouch = disallowTouch;
    }

    public void setCenterPosition(int centerPosition) {
        if (centerPosition < 0) {
            this.mCenterPosition = 0;
        } else if (centerPosition >= this.mVisibleItemCount) {
            this.mCenterPosition = this.mVisibleItemCount - 1;
        } else {
            this.mCenterPosition = centerPosition;
        }
        this.mCenterY = this.mCenterPosition * this.mItemHeight;
        invalidate();
    }

    public int getCenterPosition() {
        return this.mCenterPosition;
    }

    public void setCenterItemBackground(Drawable centerItemBackground) {
        this.mCenterItemBackground = centerItemBackground;
        this.mCenterItemBackground.setBounds(this.mCenterX, this.mCenterY, this.mCenterX + this.mItemWidth, this.mCenterY + this.mItemHeight);
        invalidate();
    }

    public void setCenterItemBackground(int centerItemBackgroundColor) {
        this.mCenterItemBackground = new ColorDrawable(centerItemBackgroundColor);
        this.mCenterItemBackground.setBounds(this.mCenterX, this.mCenterY, this.mCenterX + this.mItemWidth, this.mCenterY + this.mItemHeight);
        invalidate();
    }

    public Drawable getCenterItemBackground() {
        return this.mCenterItemBackground;
    }

    public boolean isScrolling() {
        return this.mIsFling || this.mIsMovingCenter || this.mIsAutoScrolling;
    }

    public boolean isFling() {
        return this.mIsFling;
    }

    public boolean isMovingCenter() {
        return this.mIsMovingCenter;
    }

    public boolean isAutoScrolling() {
        return this.mIsAutoScrolling;
    }

    public boolean isCanTap() {
        return this.mCanTap;
    }

    public void setCanTap(boolean canTap) {
        this.mCanTap = canTap;
    }

    public boolean isHorizontal() {
        return this.mIsHorizontal;
    }

    public boolean isVertical() {
        return !this.mIsHorizontal;
    }

    public void setHorizontal(boolean horizontal) {
        if (this.mIsHorizontal != horizontal) {
            this.mIsHorizontal = horizontal;
            reset();
            if (this.mIsHorizontal) {
                this.mItemSize = this.mItemWidth;
            } else {
                this.mItemSize = this.mItemHeight;
            }
            invalidate();
        }
    }

    public void setVertical(boolean vertical) {
        if (this.mIsHorizontal != (!vertical)) {
            this.mIsHorizontal = vertical ? false : true;
            reset();
            if (this.mIsHorizontal) {
                this.mItemSize = this.mItemWidth;
            } else {
                this.mItemSize = this.mItemHeight;
            }
            invalidate();
        }
    }

    public boolean isDrawAllItem() {
        return this.mDrawAllItem;
    }

    public void setDrawAllItem(boolean drawAllItem) {
        this.mDrawAllItem = drawAllItem;
    }

    public int dip2px(float dipVlue) {
        DisplayMetrics metrics = getContext().getResources().getDisplayMetrics();
        float sDensity = metrics.density;
        return (int) ((dipVlue * sDensity) + 0.5f);
    }

    @Override // android.view.View
    public void setVisibility(int visibility) {
        super.setVisibility(visibility);
        if (visibility == 0) {
            moveToCenter();
        }
    }
}
