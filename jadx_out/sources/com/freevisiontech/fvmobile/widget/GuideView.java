package com.freevisiontech.fvmobile.widget;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.vise.log.ViseLog;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class GuideView extends View {
    private String TAG;
    private int borderSize;
    private boolean drawNew;
    private Bitmap hintLeft;
    private Bitmap hintRight;
    private float hintRightXOffset;
    private RelativeLayout leftContainer;
    private float leftHighLightZoneLength;
    private int leftHintPosition;
    private Context mContext;
    private int mHeight;
    private int mWidth;
    private LinearLayout rightContainer;
    private float rightHighLightZoneLength;
    private int rightHintPosition;
    private float yOffset;

    public int getLeftHintPosition() {
        return this.leftHintPosition;
    }

    public void setLeftHintPosition(int leftHintPosition) {
        this.leftHintPosition = leftHintPosition;
    }

    public int getRightHintPosition() {
        return this.rightHintPosition;
    }

    public void setRightHintPosition(int rightHintPosition) {
        this.rightHintPosition = rightHintPosition;
    }

    public boolean isDrawNew() {
        return this.drawNew;
    }

    public void setDrawNew(boolean drawNew) {
        this.drawNew = drawNew;
    }

    public GuideView(Context context) {
        super(context);
        this.TAG = "GuideView";
        this.borderSize = 0;
        this.leftHighLightZoneLength = 0.0f;
        this.rightHighLightZoneLength = 0.0f;
        this.hintRightXOffset = 0.0f;
        this.yOffset = 0.0f;
        this.leftHintPosition = 2;
        this.rightHintPosition = 0;
        this.drawNew = true;
        this.mContext = context;
    }

    public GuideView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        this.TAG = "GuideView";
        this.borderSize = 0;
        this.leftHighLightZoneLength = 0.0f;
        this.rightHighLightZoneLength = 0.0f;
        this.hintRightXOffset = 0.0f;
        this.yOffset = 0.0f;
        this.leftHintPosition = 2;
        this.rightHintPosition = 0;
        this.drawNew = true;
        this.mContext = context;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float lLeft;
        float rLeft;
        super.onDraw(canvas);
        ViseLog.m1222e("onDraw");
        if (this.drawNew) {
            DisplayMetrics metrics = new DisplayMetrics();
            ((Activity) this.mContext).getWindowManager().getDefaultDisplay().getRealMetrics(metrics);
            this.mWidth = metrics.widthPixels;
            this.mHeight = metrics.heightPixels;
            Paint paint = new Paint();
            int guideLayerNum = canvas.saveLayer(0.0f, 0.0f, this.mWidth, this.mHeight, null, 31);
            paint.setARGB(204, 0, 0, 0);
            canvas.drawRect(0.0f, 0.0f, this.mWidth, this.mHeight, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            this.yOffset = (this.leftContainer.getHeight() / 4) * this.leftHintPosition;
            int[] lLocation = new int[2];
            this.leftContainer.getLocationOnScreen(lLocation);
            this.leftHighLightZoneLength = this.leftContainer.getWidth();
            ViseLog.m1222e(this.TAG + " left yOffSet: " + this.yOffset);
            Resources resources = this.mContext.getResources();
            int resourceId = resources.getIdentifier("status_bar_height", "dimen", "android");
            int statusBarHeight2 = resources.getDimensionPixelSize(resourceId);
            if (lLocation[0] < 40) {
                statusBarHeight2 = 0;
            }
            if (CameraUtils.hasNotchScreen((Activity) this.mContext)) {
                lLeft = (lLocation[0] - statusBarHeight2) + Util.dip2px(this.mContext, 12.0f);
            } else {
                lLeft = lLocation[0] - statusBarHeight2;
            }
            float lTop = lLocation[1] + this.yOffset + (((this.leftContainer.getHeight() / 4) - this.leftHighLightZoneLength) / 2.0f);
            float lRight = lLeft + this.leftHighLightZoneLength;
            float lBottom = (this.leftHighLightZoneLength + lTop) - 0;
            RectF rectF = new RectF(lLeft, lTop, lRight, lBottom);
            canvas.drawRoundRect(rectF, 20.0f, 20.0f, paint);
            this.yOffset = (this.rightContainer.getHeight() / 5) * this.rightHintPosition;
            int[] rLocation = new int[2];
            this.rightContainer.getLocationOnScreen(rLocation);
            this.rightHighLightZoneLength = this.rightContainer.getWidth();
            if (CameraUtils.hasNotchScreen((Activity) this.mContext)) {
                rLeft = (rLocation[0] - statusBarHeight2) + Util.dip2px(this.mContext, 12.0f);
            } else {
                rLeft = rLocation[0] - statusBarHeight2;
            }
            float rTop = rLocation[1] + this.yOffset + (((this.rightContainer.getHeight() / 5) - this.rightHighLightZoneLength) / 2.0f);
            float rRight = rLeft + this.rightHighLightZoneLength;
            float rBottom = (this.rightHighLightZoneLength + rTop) - 0;
            RectF rectF_ = new RectF(rLeft, rTop, rRight, rBottom);
            canvas.drawRoundRect(rectF_, 20.0f, 20.0f, paint);
            ViseLog.m1222e(this.TAG + " right yOffSet: " + this.yOffset);
            paint.setXfermode(null);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            float leftHintX = lRight + 20.0f;
            float leftHintY = lTop + (this.leftHighLightZoneLength / 2.0f);
            canvas.drawBitmap(this.hintLeft, leftHintX, leftHintY, paint);
            float rightHintX = (rLeft - this.hintRightXOffset) - 20.0f;
            float rightHintY = rTop + (this.rightHighLightZoneLength / 2.0f);
            canvas.drawBitmap(this.hintRight, rightHintX, rightHintY, paint);
            paint.setStyle(Paint.Style.STROKE);
            paint.setColor(-1);
            paint.setStrokeWidth(10.0f);
            RectF lRectF = new RectF(5.0f + lLeft, 5.0f + lTop, lRight - 5.0f, lBottom - 5.0f);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
            canvas.drawRoundRect(lRectF, 20.0f, 20.0f, paint);
            RectF rRectF = new RectF(5.0f + rLeft, 5.0f + rTop, rRight - 5.0f, rBottom - 5.0f);
            canvas.drawRoundRect(rRectF, 20.0f, 20.0f, paint);
            canvas.restoreToCount(guideLayerNum);
            ViseLog.m1222e(this.TAG + "   lLeft:" + lLeft + "    lTop:" + lTop + " lRight:" + lRight + " lBottom:" + lBottom);
        }
        this.drawNew = false;
    }

    public void setLeftHint(int resourceId) {
        Resources res = getResources();
        this.hintLeft = BitmapFactory.decodeResource(res, resourceId);
    }

    private int getNavigationBarHeight() {
        int navigationHeight = 0;
        DisplayMetrics metrics = new DisplayMetrics();
        ((Activity) this.mContext).getWindowManager().getDefaultDisplay().getRealMetrics(metrics);
        int widthReal = metrics.widthPixels;
        int heightReal = metrics.heightPixels;
        ((Activity) this.mContext).getWindowManager().getDefaultDisplay().getMetrics(metrics);
        int width = metrics.widthPixels;
        int height = metrics.heightPixels;
        if (widthReal != width || heightReal != height) {
            Resources resources = this.mContext.getResources();
            int resourceId = resources.getIdentifier("navigation_bar_height", "dimen", "android");
            navigationHeight = resources.getDimensionPixelSize(resourceId);
        }
        ViseLog.m1222e(this.TAG + " Navi height:" + navigationHeight);
        return navigationHeight;
    }

    public void setRightHint(int resourceId) {
        Resources res = getResources();
        this.hintRight = BitmapFactory.decodeResource(res, resourceId);
        this.hintRightXOffset = this.hintRight.getWidth();
    }

    public boolean isForeground(String className) {
        if (this.mContext == null || TextUtils.isEmpty(className)) {
            return false;
        }
        ActivityManager am = (ActivityManager) this.mContext.getSystemService("activity");
        List<ActivityManager.RunningTaskInfo> list = am.getRunningTasks(1);
        if (list != null && list.size() > 0) {
            ComponentName cpn = list.get(0).topActivity;
            ViseLog.m1222e("FVMainActivity className: " + cpn.getClassName());
            if (className.equals(cpn.getClassName())) {
                ViseLog.m1222e("FVMainActivity className: " + cpn.getClassName());
                return true;
            }
        }
        return false;
    }

    public void setLeftContainer(RelativeLayout ll) {
        this.leftContainer = ll;
    }

    public void setRightContainer(LinearLayout ll) {
        this.rightContainer = ll;
    }
}
