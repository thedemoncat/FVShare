package com.freevisiontech.fvmobile.widget.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.widget.Toast;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;

/* JADX INFO: loaded from: classes33.dex */
public class CustomSurfaceView extends SurfaceView implements SurfaceHolder.Callback {
    private static int state = 0;
    Bitmap bitmap;
    private Bitmap bmm;
    private Canvas canvas;
    private Context context;
    private int height;
    private Path mPath;
    private SurfaceHolder mSurfaceHolder;
    private Paint mpaint;
    private Bitmap newBitmap;
    private int radius;
    private Bitmap saveBitmap;
    private boolean startBooleanDraw;
    private boolean startDraw;
    private boolean startMove;
    int startX;
    int startY;
    int stopX;
    int stopY;
    private int viewHeight;
    private int viewWidth;
    private int width;

    public CustomSurfaceView(Context context) {
        super(context);
        this.mPath = new Path();
        this.mpaint = new Paint();
        this.startBooleanDraw = true;
        this.startMove = false;
        this.context = context;
        try {
            this.saveBitmap = Bitmap.createBitmap(context.getResources().getDisplayMetrics().widthPixels, context.getResources().getDisplayMetrics().heightPixels, Bitmap.Config.ARGB_8888);
        } catch (Exception e) {
        }
        this.startBooleanDraw = true;
        this.startMove = false;
        this.width = context.getResources().getDisplayMetrics().widthPixels;
        this.height = context.getResources().getDisplayMetrics().heightPixels;
        this.canvas = new Canvas(this.saveBitmap);
        this.canvas.setBitmap(this.saveBitmap);
        initView();
    }

    public CustomSurfaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.mPath = new Path();
        this.mpaint = new Paint();
        this.startBooleanDraw = true;
        this.startMove = false;
    }

    private void initView() {
        setMeasuredDimension(720, 1000);
        this.mSurfaceHolder = getHolder();
        this.mSurfaceHolder.addCallback(this);
        setZOrderOnTop(true);
        this.mSurfaceHolder.setFormat(-2);
        setFocusable(true);
        setFocusableInTouchMode(true);
        setKeepScreenOn(true);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder holder) {
        this.startDraw = true;
        this.canvas = this.mSurfaceHolder.lockCanvas();
        this.canvas.setBitmap(this.saveBitmap);
        this.mSurfaceHolder.unlockCanvasAndPost(this.canvas);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.viewWidth = getWidth();
        this.viewHeight = getHeight();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int format, int width, int height) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        this.startDraw = false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        switch (event.getAction()) {
            case 0:
                if (this.startBooleanDraw) {
                    this.mPath = new Path();
                    this.mpaint = new Paint();
                    this.startX = 0;
                    this.startY = 0;
                    this.startX = (int) event.getX();
                    this.startY = (int) event.getY();
                    this.mPath.moveTo(this.startX, this.startY);
                }
                return true;
            case 1:
                if (this.startBooleanDraw) {
                    this.mPath.moveTo(this.startX, this.startY);
                    this.mPath.lineTo(this.startX, this.stopY);
                    this.mPath.lineTo(this.stopX, this.stopY);
                    this.mPath.lineTo(this.stopX, this.startY);
                    this.mPath.lineTo(this.startX, this.startY);
                    this.mPath.close();
                    if (this.startMove) {
                        if (this.stopX != 0 && this.stopY != 0) {
                            if (Math.abs(this.stopX - this.startX) < 150 || Math.abs(this.stopY - this.startY) < 150) {
                                if (Math.abs(this.stopX - this.startX) < 20 && Math.abs(this.stopY - this.startY) < 20) {
                                    SPUtils.put(this.context, "camera_follow", 107502);
                                    Rect rect = new Rect(this.startX, this.startY, this.startX, this.startY);
                                    Util.sendIntEventMessge(106403, rect);
                                    drawsTwo(0, 0, 0, 0);
                                } else {
                                    drawsTwo(0, 0, 0, 0);
                                    Toast.makeText(getContext(), 2131296743, 0).show();
                                }
                            } else {
                                SPUtils.put(this.context, "camera_follow", 107503);
                                Rect rect2 = new Rect(this.startX, this.startY, this.stopX, this.stopY);
                                Util.sendIntEventMessge(106403, rect2);
                            }
                        } else {
                            SPUtils.put(this.context, "camera_follow", 107502);
                            Rect rect3 = new Rect(this.startX, this.startY, this.startX, this.startY);
                            Util.sendIntEventMessge(106403, rect3);
                            drawsTwo(0, 0, 0, 0);
                        }
                        this.startMove = false;
                    } else if (this.startX != 0 && this.startY != 0) {
                        SPUtils.put(this.context, "camera_follow", 107502);
                        Rect rect4 = new Rect(this.startX, this.startY, this.startX, this.startY);
                        Util.sendIntEventMessge(106403, rect4);
                        drawsTwo(0, 0, 0, 0);
                    }
                }
                return true;
            case 2:
                if (this.startBooleanDraw) {
                    this.stopX = (int) event.getX();
                    this.stopY = (int) event.getY();
                    if (Math.abs(this.stopX - this.startX) >= 20 || Math.abs(this.stopY - this.startY) >= 20) {
                        draws();
                    }
                    this.startMove = true;
                }
                return true;
            default:
                return true;
        }
    }

    public void setUpStartDraw() {
        this.startBooleanDraw = false;
    }

    public void setUpStartDrawTwo() {
        this.startBooleanDraw = true;
    }

    public void draws() {
        int x1New;
        int x2New;
        int y1New;
        int y2New;
        if (this.canvas != null) {
            this.canvas.drawColor(16777215);
        }
        this.canvas = this.mSurfaceHolder.lockCanvas();
        this.mpaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        if (this.mpaint != null) {
            this.canvas.drawPaint(this.mpaint);
        }
        this.mpaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        Rect rectF = new Rect(0, 0, getWidth(), getHeight());
        this.canvas.drawBitmap(this.saveBitmap, (Rect) null, rectF, (Paint) null);
        this.mpaint.setAntiAlias(true);
        if (Math.abs(this.startX - this.stopX) < 50 || Math.abs(this.startY - this.stopY) < 50) {
            this.mpaint.setColor(-1);
            this.mpaint.setStyle(Paint.Style.STROKE);
            this.mpaint.setStrokeWidth(dip2px(this.context, 3.0f));
            this.canvas.drawRect(this.startX, this.startY, this.stopX, this.stopY, this.mpaint);
        } else {
            this.mpaint.setColor(getResources().getColor(2131624044));
            this.mpaint.setStyle(Paint.Style.STROKE);
            this.mpaint.setStrokeWidth(dip2px(this.context, 1.0f));
            this.canvas.drawRect(this.startX, this.startY, this.stopX, this.stopY, this.mpaint);
        }
        if (Math.abs(this.startX - this.stopX) > 50 && Math.abs(this.startY - this.stopY) > 50) {
            if (this.startX >= this.stopX) {
                x1New = this.stopX;
                x2New = this.startX;
            } else {
                x1New = this.startX;
                x2New = this.stopX;
            }
            if (this.startY >= this.stopY) {
                y1New = this.stopY;
                y2New = this.startY;
            } else {
                y1New = this.startY;
                y2New = this.stopY;
            }
            this.mpaint.setColor(-1);
            this.mpaint.setStrokeWidth(dip2px(this.context, 3.0f));
            this.canvas.drawLine(x1New, y1New, x1New, y1New + 50, this.mpaint);
            this.canvas.drawLine(x1New, y1New, x1New + 50, y1New, this.mpaint);
            this.canvas.drawLine(x2New - 50, y2New, x2New, y2New, this.mpaint);
            this.canvas.drawLine(x2New, y2New - 50, x2New, y2New, this.mpaint);
            this.canvas.drawLine(x1New, y2New - 50, x1New, y2New, this.mpaint);
            this.canvas.drawLine(x1New, y2New, x1New + 50, y2New, this.mpaint);
            this.canvas.drawLine(x2New - 50, y1New, x2New, y1New, this.mpaint);
            this.canvas.drawLine(x2New, y1New + 50, x2New, y1New, this.mpaint);
            this.mpaint.setStyle(Paint.Style.FILL);
            this.canvas.drawCircle(x1New, y1New, dip2px(this.context, 1.0f), this.mpaint);
            this.canvas.drawCircle(x2New, y2New, dip2px(this.context, 1.0f), this.mpaint);
            this.canvas.drawCircle(x1New, y2New, dip2px(this.context, 1.0f), this.mpaint);
            this.canvas.drawCircle(x2New, y1New, dip2px(this.context, 1.0f), this.mpaint);
        }
        this.mSurfaceHolder.unlockCanvasAndPost(this.canvas);
    }

    public void drawsTwo(int startX, int startY, int stopX, int stopY) {
        int x1New;
        int x2New;
        int y1New;
        int y2New;
        this.canvas = this.mSurfaceHolder.lockCanvas();
        if (this.canvas != null) {
            this.canvas.drawColor(16777215);
        }
        this.mpaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        if (this.mpaint != null && this.canvas != null) {
            this.canvas.drawPaint(this.mpaint);
        }
        this.mpaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        new Rect(0, 0, getWidth(), getHeight());
        this.mpaint.setAntiAlias(true);
        this.mpaint.setColor(getResources().getColor(2131624044));
        this.mpaint.setStyle(Paint.Style.STROKE);
        this.mpaint.setStrokeWidth(dip2px(this.context, 1.0f));
        if (this.canvas != null) {
            this.canvas.drawRect(startX, startY, stopX, stopY, this.mpaint);
        }
        if (Math.abs(startX - stopX) > 50 && Math.abs(startY - stopY) > 50) {
            if (startX >= stopX) {
                x1New = stopX;
                x2New = startX;
            } else {
                x1New = startX;
                x2New = stopX;
            }
            if (startY >= stopY) {
                y1New = stopY;
                y2New = startY;
            } else {
                y1New = startY;
                y2New = stopY;
            }
            this.mpaint.setColor(-1);
            this.mpaint.setStrokeWidth(dip2px(this.context, 3.0f));
            if (this.canvas != null) {
                this.canvas.drawLine(x1New, y1New, x1New, y1New + 50, this.mpaint);
                this.canvas.drawLine(x1New, y1New, x1New + 50, y1New, this.mpaint);
                this.canvas.drawLine(x2New - 50, y2New, x2New, y2New, this.mpaint);
                this.canvas.drawLine(x2New, y2New - 50, x2New, y2New, this.mpaint);
                this.canvas.drawLine(x1New, y2New - 50, x1New, y2New, this.mpaint);
                this.canvas.drawLine(x1New, y2New, x1New + 50, y2New, this.mpaint);
                this.canvas.drawLine(x2New - 50, y1New, x2New, y1New, this.mpaint);
                this.canvas.drawLine(x2New, y1New + 50, x2New, y1New, this.mpaint);
                this.mpaint.setStyle(Paint.Style.FILL);
                this.canvas.drawCircle(x1New, y1New, dip2px(this.context, 1.0f), this.mpaint);
                this.canvas.drawCircle(x2New, y2New, dip2px(this.context, 1.0f), this.mpaint);
                this.canvas.drawCircle(x1New, y2New, dip2px(this.context, 1.0f), this.mpaint);
                this.canvas.drawCircle(x2New, y1New, dip2px(this.context, 1.0f), this.mpaint);
            }
        }
        if (this.canvas != null) {
            this.mSurfaceHolder.unlockCanvasAndPost(this.canvas);
        }
    }

    public static int dip2px(Context context, float dipValue) {
        float scale = context.getResources().getDisplayMetrics().density;
        return (int) ((dipValue * scale) + 0.5f);
    }
}
