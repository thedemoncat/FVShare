package com.freevisiontech.fvmobile.widget.view;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ScrollView;

/* JADX INFO: loaded from: classes33.dex */
public class MyScrollView extends ScrollView {
    private int downX;
    private int downY;
    private Handler handler;
    private int lastScrollY;
    private int mTouchSlop;
    private OnScrollListener onScrollListener;

    public interface OnScrollListener {
        void onScroll(int i);
    }

    public MyScrollView(Context context) {
        this(context, null);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public MyScrollView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public MyScrollView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.handler = new HandlerC11761();
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.onScrollListener = onScrollListener;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.view.MyScrollView$1 */
    class HandlerC11761 extends Handler {
        HandlerC11761() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            int scrollY = MyScrollView.this.getScrollY();
            if (MyScrollView.this.lastScrollY != scrollY) {
                MyScrollView.this.lastScrollY = scrollY;
                MyScrollView.this.handler.sendMessageDelayed(MyScrollView.this.handler.obtainMessage(), 5L);
            }
            if (MyScrollView.this.onScrollListener != null) {
                MyScrollView.this.onScrollListener.onScroll(scrollY);
            }
        }
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        if (this.onScrollListener != null) {
            OnScrollListener onScrollListener = this.onScrollListener;
            int scrollY = getScrollY();
            this.lastScrollY = scrollY;
            onScrollListener.onScroll(scrollY);
        }
        switch (ev.getAction()) {
            case 1:
                this.handler.sendMessageDelayed(this.handler.obtainMessage(), 5L);
                break;
        }
        return super.onTouchEvent(ev);
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent e) {
        int action = e.getAction();
        switch (action) {
            case 0:
                this.downX = (int) e.getRawX();
                this.downY = (int) e.getRawY();
                break;
            case 2:
                int moveY = (int) e.getRawY();
                if (Math.abs(moveY - this.downY) > this.mTouchSlop) {
                    return true;
                }
                break;
        }
        return super.onInterceptTouchEvent(e);
    }

    @Override // android.widget.ScrollView
    public void fling(int velocityY) {
        super.fling(velocityY / 4);
    }
}
