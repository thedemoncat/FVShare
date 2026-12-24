package com.tuyenmonkey.mkloader;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import com.tuyenmonkey.mkloader.callback.InvalidateListener;
import com.tuyenmonkey.mkloader.type.LoaderView;
import com.tuyenmonkey.mkloader.util.LoaderGenerator;

/* JADX INFO: loaded from: classes.dex */
public class MKLoader extends View implements InvalidateListener {
    private LoaderView loaderView;

    public MKLoader(Context context) {
        super(context);
        initialize(context, null, 0);
    }

    public MKLoader(Context context, AttributeSet attrs) {
        super(context, attrs);
        initialize(context, attrs, 0);
    }

    public MKLoader(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        initialize(context, attrs, defStyleAttr);
    }

    private void initialize(Context context, AttributeSet attrs, int defStyleAttr) {
        TypedArray typedArray = context.obtainStyledAttributes(attrs, C1464R.styleable.MKLoader);
        int loaderType = typedArray.getInt(C1464R.styleable.MKLoader_mk_type, -1);
        this.loaderView = LoaderGenerator.generateLoaderView(loaderType);
        this.loaderView.setColor(typedArray.getColor(C1464R.styleable.MKLoader_mk_color, Color.parseColor("#ffffff")));
        typedArray.recycle();
    }

    @Override // android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int measuredWidth = resolveSize(this.loaderView.getDesiredWidth(), widthMeasureSpec);
        int measuredHeight = resolveSize(this.loaderView.getDesiredHeight(), heightMeasureSpec);
        setMeasuredDimension(measuredWidth, measuredHeight);
    }

    @Override // android.view.View
    protected void onLayout(boolean changed, int left, int top, int right, int bottom) {
        super.onLayout(changed, left, top, right, bottom);
        this.loaderView.setSize(getWidth(), getHeight());
        this.loaderView.initializeObjects();
        this.loaderView.setUpAnimation();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.loaderView.draw(canvas);
    }

    @Override // com.tuyenmonkey.mkloader.callback.InvalidateListener
    public void reDraw() {
        invalidate();
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.loaderView != null && this.loaderView.isDetached()) {
            this.loaderView.setInvalidateListener(this);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.loaderView != null) {
            this.loaderView.onDetach();
        }
    }
}
