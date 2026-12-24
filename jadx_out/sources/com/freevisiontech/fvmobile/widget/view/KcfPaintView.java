package com.freevisiontech.fvmobile.widget.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.freevisiontech.fvmobile.bean.MoveTimeLapsePaintBean;
import com.freevisiontech.fvmobile.bean.MoveTimeScalePaintBean;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class KcfPaintView extends View {
    private static final float TOUCH_TOLERANCE = 4.0f;
    private static List<DrawPath> savePath;
    BufferedReader bufferedReader;
    BufferedWriter bufferedWriter;
    private Context context;
    private Float dXNewEnd;
    private Float dYNewEnd;

    /* JADX INFO: renamed from: dp */
    private DrawPath f102dp;
    private List listA;
    private List listB;
    private Bitmap mBitmap;
    private Paint mBitmapPaint;
    private Canvas mCanvas;
    private Paint mPaint;
    private Path mPath;

    /* JADX INFO: renamed from: mX */
    private float f103mX;

    /* JADX INFO: renamed from: mY */
    private float f104mY;
    private boolean okStart;
    private MoveTimeLapsePaintBean paintBean;
    private MoveTimeScalePaintBean paintScaleBean;
    private List pointList;
    private List pointScaleList;
    InputStreamReader reader;
    private int screenHeight;
    private int screenWidth;

    private class DrawPath {
        public Paint paint;
        public Path path;

        private DrawPath() {
        }

        /* synthetic */ DrawPath(KcfPaintView x0, RunnableC11751 x1) {
            this();
        }
    }

    public KcfPaintView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.context = context;
    }

    public void setWidthHight(Context context, int width, int hight) {
        this.context = context;
        this.screenWidth = width;
        this.screenHeight = hight;
        this.mBitmap = Bitmap.createBitmap(this.screenWidth, this.screenHeight, Bitmap.Config.ARGB_8888);
        this.mCanvas = new Canvas(this.mBitmap);
        this.mCanvas.setBitmap(this.mBitmap);
        this.okStart = true;
        this.mBitmapPaint = new Paint(4);
        this.mPaint = new Paint();
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeJoin(Paint.Join.ROUND);
        this.mPaint.setStrokeCap(Paint.Cap.ROUND);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setDither(true);
        this.mPaint.setStrokeWidth(5.0f);
        this.mPaint.setColor(-7099154);
        savePath = new ArrayList();
        this.pointList = new ArrayList();
        this.pointScaleList = new ArrayList();
        this.listA = new ArrayList();
        this.listB = new ArrayList();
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

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        float x = event.getX();
        float y = event.getY();
        switch (event.getAction()) {
            case 0:
                if (this.okStart) {
                    this.listA.clear();
                    this.pointList.clear();
                    this.pointScaleList.clear();
                    this.mPath = new Path();
                    this.f102dp = new DrawPath(this, null);
                    this.f102dp.path = this.mPath;
                    this.f102dp.paint = this.mPaint;
                    touch_start(x, y);
                }
                break;
            case 1:
                if (this.okStart) {
                    if (this.pointList.size() > 100) {
                        this.okStart = false;
                        Util.sendIntEventMessge(106304, this.pointList);
                    } else {
                        this.okStart = false;
                        clear();
                        new Handler().postDelayed(new RunnableC11751(), 500L);
                    }
                }
                break;
            case 2:
                if (this.okStart) {
                    if (this.pointList.size() < 5000) {
                        touch_move(x, y);
                    }
                    if (this.pointScaleList.size() < 5000) {
                        this.paintScaleBean = new MoveTimeScalePaintBean();
                        this.paintScaleBean.setXPhonePoint(x);
                        this.paintScaleBean.setYPhonePoint(y);
                        if (this.pointScaleList.size() < 1) {
                            this.pointScaleList.add(this.paintScaleBean);
                            break;
                        } else {
                            MoveTimeScalePaintBean moveTimeLapsePaintBeanS0 = (MoveTimeScalePaintBean) this.pointScaleList.get(this.pointScaleList.size() - 1);
                            float P00 = moveTimeLapsePaintBeanS0.getXPhonePoint();
                            float PY00 = moveTimeLapsePaintBeanS0.getYPhonePoint();
                            float dXSpaceOne0 = Math.abs(x - P00);
                            float dYSpaceOne0 = Math.abs(y - PY00);
                            float Xk0 = 0.021972656f * CameraUtils.getkXPerScale();
                            float Yk0 = 0.0038146973f * CameraUtils.getkYPerScale();
                            float dXYSpaceNew0 = (float) Math.sqrt((dXSpaceOne0 * dXSpaceOne0 * Xk0 * Xk0) + (dYSpaceOne0 * dYSpaceOne0 * Yk0 * Yk0));
                            if (dXYSpaceNew0 > 0.2f && dXYSpaceNew0 > 0.2f) {
                                this.pointScaleList.add(this.paintScaleBean);
                                if (this.pointScaleList.size() >= 3) {
                                    if (this.pointScaleList.size() == 3) {
                                        int size = this.pointScaleList.size() - 1;
                                        MoveTimeScalePaintBean moveTimeLapsePaintBeanSSS = (MoveTimeScalePaintBean) this.pointScaleList.get(this.pointScaleList.size() - 1);
                                        float P2 = moveTimeLapsePaintBeanSSS.getXPhonePoint();
                                        float PY2 = moveTimeLapsePaintBeanSSS.getYPhonePoint();
                                        int size2 = this.pointScaleList.size() - 2;
                                        MoveTimeScalePaintBean moveTimeLapsePaintBeanSS = (MoveTimeScalePaintBean) this.pointScaleList.get(this.pointScaleList.size() - 2);
                                        float P1 = moveTimeLapsePaintBeanSS.getXPhonePoint();
                                        float PY1 = moveTimeLapsePaintBeanSS.getYPhonePoint();
                                        int size3 = this.pointScaleList.size() - 3;
                                        MoveTimeScalePaintBean moveTimeLapsePaintBeanS = (MoveTimeScalePaintBean) this.pointScaleList.get(this.pointScaleList.size() - 3);
                                        float P0 = moveTimeLapsePaintBeanS.getXPhonePoint();
                                        float PY0 = moveTimeLapsePaintBeanS.getYPhonePoint();
                                        float dXSpaceOne = Math.abs(P1 - P0);
                                        float dYSpaceOne = Math.abs(PY1 - PY0);
                                        float dXSpaceTwo = Math.abs(P2 - P1);
                                        float dYSpaceTwo = Math.abs(PY2 - PY1);
                                        float Xk = 0.021972656f * CameraUtils.getkXPerScale();
                                        float Yk = 0.0038146973f * CameraUtils.getkYPerScale();
                                        float dXYSpaceNew = (float) Math.sqrt((dXSpaceOne * dXSpaceOne * Xk * Xk) + (dYSpaceOne * dYSpaceOne * Yk * Yk));
                                        float dXYSpaceNewTwo = (float) Math.sqrt((dXSpaceTwo * dXSpaceTwo * Xk * Xk) + (dYSpaceTwo * dYSpaceTwo * Yk * Yk));
                                        float ddd = dXYSpaceNew / 0.2f;
                                        float fff = dXYSpaceNewTwo / 0.2f;
                                        if (ddd > 1.0f) {
                                            int allNums = ((int) ddd) + ((int) fff) + 2;
                                            for (int e = 0; e < allNums; e++) {
                                                if (e < 1.0f + ddd) {
                                                    Float dXNew = Float.valueOf(shengChengBeiSai(P0, P1, P2, e, allNums));
                                                    Float dYNew = Float.valueOf(shengChengBeiSai(PY0, PY1, PY2, e, allNums));
                                                    if (this.pointList.size() < 5000) {
                                                        if (this.pointList.size() > 0) {
                                                            MoveTimeLapsePaintBean moveTimeLapsePaintBean = (MoveTimeLapsePaintBean) this.pointList.get(this.pointList.size() - 1);
                                                            float xxx = moveTimeLapsePaintBean.getXPhonePoint();
                                                            float yyy = moveTimeLapsePaintBean.getYPhonePoint();
                                                            Float xNew = Float.valueOf((0.1f * dXNew.floatValue()) + (0.9f * xxx));
                                                            Float yNew = Float.valueOf((0.1f * dYNew.floatValue()) + (0.9f * yyy));
                                                            this.paintBean = new MoveTimeLapsePaintBean();
                                                            this.paintBean.setXPhonePoint(xNew.floatValue());
                                                            this.paintBean.setYPhonePoint(yNew.floatValue());
                                                            this.pointList.add(this.paintBean);
                                                            if (this.pointList.size() > 2) {
                                                                this.mCanvas.drawPoint(xNew.floatValue(), yNew.floatValue(), this.mPaint);
                                                                invalidate();
                                                            }
                                                        } else {
                                                            this.paintBean = new MoveTimeLapsePaintBean();
                                                            this.paintBean.setXPhonePoint(dXNew.floatValue());
                                                            this.paintBean.setYPhonePoint(dYNew.floatValue());
                                                            this.pointList.add(this.paintBean);
                                                        }
                                                    }
                                                }
                                            }
                                            this.dXNewEnd = Float.valueOf(shengChengBeiSai(P0, P1, P2, ddd, allNums));
                                            this.dYNewEnd = Float.valueOf(shengChengBeiSai(PY0, PY1, PY2, ddd, allNums));
                                        }
                                    } else {
                                        int size4 = this.pointScaleList.size() - 1;
                                        MoveTimeScalePaintBean moveTimeLapsePaintBeanSSS2 = (MoveTimeScalePaintBean) this.pointScaleList.get(this.pointScaleList.size() - 1);
                                        float P3 = moveTimeLapsePaintBeanSSS2.getXPhonePoint();
                                        float PY3 = moveTimeLapsePaintBeanSSS2.getYPhonePoint();
                                        int size5 = this.pointScaleList.size() - 2;
                                        MoveTimeScalePaintBean moveTimeLapsePaintBeanSS2 = (MoveTimeScalePaintBean) this.pointScaleList.get(this.pointScaleList.size() - 2);
                                        float P4 = moveTimeLapsePaintBeanSS2.getXPhonePoint();
                                        float PY4 = moveTimeLapsePaintBeanSS2.getYPhonePoint();
                                        float P5 = this.dXNewEnd.floatValue();
                                        float PY5 = this.dYNewEnd.floatValue();
                                        float dXSpaceOne2 = Math.abs(P4 - P5);
                                        float dYSpaceOne2 = Math.abs(PY4 - PY5);
                                        float dXSpaceTwo2 = Math.abs(P3 - P4);
                                        float dYSpaceTwo2 = Math.abs(PY3 - PY4);
                                        float Xk2 = 0.021972656f * CameraUtils.getkXPerScale();
                                        float Yk2 = 0.0038146973f * CameraUtils.getkYPerScale();
                                        float dXYSpaceNew2 = (float) Math.sqrt((dXSpaceOne2 * dXSpaceOne2 * Xk2 * Xk2) + (dYSpaceOne2 * dYSpaceOne2 * Yk2 * Yk2));
                                        float dXYSpaceNewTwo2 = (float) Math.sqrt((dXSpaceTwo2 * dXSpaceTwo2 * Xk2 * Xk2) + (dYSpaceTwo2 * dYSpaceTwo2 * Yk2 * Yk2));
                                        float ddd2 = dXYSpaceNew2 / 0.2f;
                                        float fff2 = dXYSpaceNewTwo2 / 0.2f;
                                        if (ddd2 > 1.0f) {
                                            int allNums2 = ((int) ddd2) + ((int) fff2) + 2;
                                            for (int e2 = 0; e2 < allNums2; e2++) {
                                                if (e2 < 1.0f + ddd2) {
                                                    Float dXNew2 = Float.valueOf(shengChengBeiSai(P5, P4, P3, e2, allNums2));
                                                    Float dYNew2 = Float.valueOf(shengChengBeiSai(PY5, PY4, PY3, e2, allNums2));
                                                    MoveTimeLapsePaintBean moveTimeLapsePaintBean2 = (MoveTimeLapsePaintBean) this.pointList.get(this.pointList.size() - 1);
                                                    float xxx2 = moveTimeLapsePaintBean2.getXPhonePoint();
                                                    float yyy2 = moveTimeLapsePaintBean2.getYPhonePoint();
                                                    Float xNew2 = Float.valueOf((0.1f * dXNew2.floatValue()) + (0.9f * xxx2));
                                                    Float yNew2 = Float.valueOf((0.1f * dYNew2.floatValue()) + (0.9f * yyy2));
                                                    if (this.pointList.size() < 5000) {
                                                        this.paintBean = new MoveTimeLapsePaintBean();
                                                        this.paintBean.setXPhonePoint(xNew2.floatValue());
                                                        this.paintBean.setYPhonePoint(yNew2.floatValue());
                                                        this.pointList.add(this.paintBean);
                                                        if (this.pointList.size() > 2) {
                                                            this.mCanvas.drawPoint(xNew2.floatValue(), yNew2.floatValue(), this.mPaint);
                                                            invalidate();
                                                        }
                                                    }
                                                }
                                            }
                                            this.dXNewEnd = Float.valueOf(shengChengBeiSai(P5, P4, P3, ddd2, allNums2));
                                            this.dYNewEnd = Float.valueOf(shengChengBeiSai(PY5, PY4, PY3, ddd2, allNums2));
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
                break;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.view.KcfPaintView$1 */
    class RunnableC11751 implements Runnable {
        RunnableC11751() {
        }

        @Override // java.lang.Runnable
        public void run() {
            KcfPaintView.this.okStart = true;
        }
    }

    public boolean string2File(String content, String filePath) {
        try {
            File file = new File(filePath);
            if (!file.exists()) {
                file.createNewFile();
            }
            this.bufferedReader = new BufferedReader(new StringReader(content));
            this.bufferedWriter = new BufferedWriter(new FileWriter(file));
            char[] buffer = new char[1024];
            while (true) {
                int len = this.bufferedReader.read(buffer);
                if (len == -1) {
                    break;
                }
                this.bufferedWriter.write(buffer, 0, len);
            }
            this.bufferedWriter.flush();
            this.bufferedReader.close();
            this.bufferedWriter.close();
            return true;
        } catch (IOException e) {
            return false;
        } finally {
            if (this.bufferedReader != null) {
                try {
                    this.bufferedReader.close();
                } catch (IOException e2) {
                }
            }
        }
    }

    private float shengChengBeiSai(float p0, float p1, float p2, float tt, int all) {
        float t = tt / all;
        float returnFloat = ((1.0f - t) * (1.0f - t) * p0) + (2.0f * t * (1.0f - t) * p1) + (t * t * p2);
        return returnFloat;
    }

    private float shengChengBeiSaiOne(float p0, float p1, float tt, int all) {
        float t = tt / all;
        float returnFloat = ((1.0f - t) * p0) + (t * p1);
        return returnFloat;
    }

    private void touch_start(float x, float y) {
        this.f103mX = x;
        this.f104mY = y;
    }

    public void ok_start() {
        this.okStart = true;
    }

    private void touch_move(float x, float y) {
        float dx = Math.abs(x - this.f103mX);
        float dy = Math.abs(this.f104mY - y);
        if (dx >= 4.0f || dy >= 4.0f) {
            this.f103mX = x;
            this.f104mY = y;
        }
    }

    private void touch_up() {
        this.mPath.lineTo(this.f103mX, this.f104mY);
        this.mCanvas.drawPath(this.mPath, this.mPaint);
        savePath.add(this.f102dp);
        this.mPath = null;
    }

    public void touch_anew_start(float x, float y) {
        this.mPath = new Path();
        this.f102dp = new DrawPath(this, null);
        this.f102dp.path = this.mPath;
        this.f102dp.paint = this.mPaint;
        this.mPath.moveTo(x, y);
        this.f103mX = x;
        this.f104mY = y;
    }

    public void touch_anew_move(float x, float y) {
        float dx = Math.abs(x - this.f103mX);
        float dy = Math.abs(this.f104mY - y);
        if (dx >= 4.0f || dy >= 4.0f) {
            this.mPath.quadTo(this.f103mX, this.f104mY, (this.f103mX + x) / 2.0f, (this.f104mY + y) / 2.0f);
            this.f103mX = x;
            this.f104mY = y;
        }
        invalidate();
    }

    public void touch_anew_move_two(float x, float y) {
        float dx = Math.abs(x - this.f103mX);
        float dy = Math.abs(this.f104mY - y);
        if (dx >= 4.0f || dy >= 4.0f) {
            this.mPath.quadTo(this.f103mX, this.f104mY, this.f103mX, this.f104mY);
            this.f103mX = x;
            this.f104mY = y;
        }
        invalidate();
    }

    public void clear() {
        this.mPath = new Path();
        this.f102dp = new DrawPath(this, null);
        this.f102dp.path = this.mPath;
        this.f102dp.paint = this.mPaint;
        this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.mCanvas.drawPaint(this.mPaint);
        touch_start(0.0f, 0.0f);
        invalidate();
        this.mPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        invalidate();
    }
}
