package com.freevisiontech.fvmobile.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Environment;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.freevisiontech.fvmobile.utility.Util;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoPaintView extends View {
    private static final float TOUCH_TOLERANCE = 4.0f;
    private static List<DrawPath> savePath;
    private Context context;

    /* JADX INFO: renamed from: dp */
    private DrawPath f91dp;
    private Bitmap mBitmap;
    private Paint mBitmapPaint;
    private Canvas mCanvas;
    private Paint mPaint;
    private Path mPath;

    /* JADX INFO: renamed from: mX */
    private float f92mX;

    /* JADX INFO: renamed from: mY */
    private float f93mY;
    private int screenHeight;
    private int screenWidth;

    private class DrawPath {
        public Paint paint;
        public Path path;

        private DrawPath() {
        }

        /* synthetic */ DrawPath(PhotoPaintView x0, C09271 x1) {
            this();
        }
    }

    public PhotoPaintView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.context = context;
    }

    public PhotoPaintView(Context context, int w, int h) {
        super(context);
        this.mBitmap = Bitmap.createBitmap(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels, Bitmap.Config.ARGB_8888);
        this.mCanvas = new Canvas(this.mBitmap);
        this.mCanvas.setBitmap(this.mBitmap);
        this.mBitmapPaint = new Paint(4);
        this.mPaint = new Paint();
        this.mPaint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeJoin(Paint.Join.ROUND);
        this.mPaint.setStrokeCap(Paint.Cap.SQUARE);
        this.mPaint.setStrokeWidth(12.0f);
        this.mPaint.setColor(-14596609);
        savePath = new ArrayList();
    }

    public void setWidthHight(Context context, int width, int hight) {
        this.context = context;
        this.screenWidth = width;
        this.screenHeight = hight;
        this.mBitmap = Bitmap.createBitmap(this.screenWidth, this.screenHeight, Bitmap.Config.ARGB_8888);
        this.mCanvas = new Canvas(this.mBitmap);
        this.mCanvas.setBitmap(this.mBitmap);
        this.mBitmapPaint = new Paint(4);
        this.mPaint = new Paint();
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeJoin(Paint.Join.ROUND);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setDither(true);
        this.mPaint.setStrokeWidth(12.0f);
        this.mPaint.setColor(-43230);
        savePath = new ArrayList();
    }

    public void setPaintColorSize(Context context, int color, int size) {
        this.context = context;
        this.mBitmapPaint = new Paint(4);
        this.mPaint = new Paint();
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeJoin(Paint.Join.ROUND);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setDither(true);
        this.mPaint.setStrokeWidth(size);
        this.mPaint.setColor(color);
    }

    public void setPaintColorSizeCha(Context context, int size) {
        this.context = context;
        this.mBitmapPaint = new Paint(4);
        this.mPaint = new Paint();
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeJoin(Paint.Join.ROUND);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setDither(true);
        this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        this.mPaint.setColor(0);
        this.mPaint.setStrokeWidth(size);
        setLayerType(1, null);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.drawColor(16777215);
        canvas.drawBitmap(this.mBitmap, 0.0f, 0.0f, this.mBitmapPaint);
        canvas.drawBitmap(this.mBitmap, 0.0f, 0.0f, (Paint) null);
        if (this.mPath != null) {
            canvas.drawPath(this.mPath, this.mPaint);
        }
    }

    private void touch_start(float x, float y) {
        this.mPath.moveTo(x, y);
        this.f92mX = x;
        this.f93mY = y;
    }

    private void touch_move(float x, float y) {
        float dx = Math.abs(x - this.f92mX);
        float dy = Math.abs(this.f93mY - y);
        if (dx >= 4.0f || dy >= 4.0f) {
            this.mPath.quadTo(this.f92mX, this.f93mY, (this.f92mX + x) / 2.0f, (this.f93mY + y) / 2.0f);
            this.f92mX = x;
            this.f93mY = y;
        }
    }

    private void touch_up() {
        this.mPath.lineTo(this.f92mX, this.f93mY);
        this.mCanvas.drawPath(this.mPath, this.mPaint);
        savePath.add(this.f91dp);
        this.mPath = null;
    }

    public void photoEditPaintReturn(Context context) {
        this.context = context;
        this.mBitmap = Bitmap.createBitmap(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels, Bitmap.Config.ARGB_8888);
        this.mCanvas = new Canvas(this.mBitmap);
        this.mCanvas.setBitmap(this.mBitmap);
        if (savePath != null && savePath.size() > 0) {
            savePath.remove(savePath.size() - 1);
            for (DrawPath drawPath : savePath) {
                this.mCanvas.drawPath(drawPath.path, drawPath.paint);
            }
            invalidate();
            String fileUrl = Environment.getExternalStorageDirectory().toString() + "/android/data/test.png";
            Log.e("---------------", "-----------fileUrl--" + fileUrl);
            try {
                FileOutputStream fos = new FileOutputStream(new File(fileUrl));
                this.mBitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
                fos.flush();
                fos.close();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    public String saveMyBitmap(Bitmap bmp) {
        System.currentTimeMillis();
        String paintPath = Util.getOutputPhotoFile(this.context);
        File f = new File(paintPath);
        FileOutputStream fOut = null;
        try {
            FileOutputStream fOut2 = new FileOutputStream(f);
            fOut = fOut2;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        mergeBitmap(bmp, this.mBitmap).compress(Bitmap.CompressFormat.JPEG, 100, fOut);
        try {
            fOut.flush();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            fOut.close();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        return paintPath;
    }

    public static Bitmap mergeBitmap(Bitmap backBitmap, Bitmap frontBitmap) {
        if (backBitmap == null || backBitmap.isRecycled() || frontBitmap == null || frontBitmap.isRecycled()) {
            return null;
        }
        Bitmap bitmap = backBitmap.copy(Bitmap.Config.ARGB_8888, true);
        Canvas canvas = new Canvas(bitmap);
        Rect baseRect = new Rect(0, 0, backBitmap.getWidth(), backBitmap.getHeight());
        Rect frontRect = new Rect(0, 0, frontBitmap.getWidth() - 100, frontBitmap.getHeight());
        Log.e("---------------", "--------------width1--" + backBitmap.getWidth() + "----height1---" + backBitmap.getHeight() + "---------width2----" + frontBitmap.getWidth() + "--------height2---" + frontBitmap.getHeight());
        canvas.drawBitmap(frontBitmap, frontRect, baseRect, (Paint) null);
        return bitmap;
    }

    public void redo() {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        float x = event.getX();
        float y = event.getY();
        switch (event.getAction()) {
            case 0:
                this.mPath = new Path();
                this.f91dp = new DrawPath(this, null);
                this.f91dp.path = this.mPath;
                this.f91dp.paint = this.mPaint;
                touch_start(x, y);
                invalidate();
                break;
            case 1:
                touch_up();
                invalidate();
                break;
            case 2:
                touch_move(x, y);
                invalidate();
                break;
        }
        return true;
    }
}
