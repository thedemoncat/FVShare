package com.freevisiontech.fvmobile.utils;

import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes33.dex */
public class LongClickUtils {
    private static final String TAG = "LongClickUtils";

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.LongClickUtils$1 */
    static class ViewOnTouchListenerC09171 implements View.OnTouchListener {
        private int mLastMotionX;
        private int mLastMotionY;
        final /* synthetic */ long val$delayMillis;
        final /* synthetic */ Handler val$handlerLong;
        final /* synthetic */ View.OnLongClickListener val$longClickListener;
        final /* synthetic */ View val$longClickView;
        private int TOUCH_MAX = 50;

        /* JADX INFO: renamed from: r */
        private Runnable f90r = new AnonymousClass1();

        ViewOnTouchListenerC09171(Handler handler, long j, View.OnLongClickListener onLongClickListener, View view) {
            this.val$handlerLong = handler;
            this.val$delayMillis = j;
            this.val$longClickListener = onLongClickListener;
            this.val$longClickView = view;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            int x = (int) event.getX();
            int y = (int) event.getY();
            switch (event.getAction()) {
                case 0:
                    this.val$handlerLong.removeCallbacks(this.f90r);
                    this.mLastMotionX = x;
                    this.mLastMotionY = y;
                    this.val$handlerLong.postDelayed(this.f90r, this.val$delayMillis);
                    break;
                case 1:
                    this.val$handlerLong.removeCallbacks(this.f90r);
                    break;
                case 2:
                    if (Math.abs(this.mLastMotionX - x) > this.TOUCH_MAX || Math.abs(this.mLastMotionY - y) > this.TOUCH_MAX) {
                        this.val$handlerLong.removeCallbacks(this.f90r);
                    }
                    break;
            }
            return true;
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.LongClickUtils$1$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (ViewOnTouchListenerC09171.this.val$longClickListener != null) {
                    ViewOnTouchListenerC09171.this.val$longClickListener.onLongClick(ViewOnTouchListenerC09171.this.val$longClickView);
                }
            }
        }
    }

    public static void setLongClick(Handler handlerLong, View longClickView, long delayMillis, View.OnLongClickListener longClickListener) {
        longClickView.setOnTouchListener(new ViewOnTouchListenerC09171(handlerLong, delayMillis, longClickListener, longClickView));
    }
}
