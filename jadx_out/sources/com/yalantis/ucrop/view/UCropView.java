package com.yalantis.ucrop.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.support.annotation.NonNull;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yalantis.ucrop.C1630R;
import com.yalantis.ucrop.callback.CropBoundsChangeListener;
import com.yalantis.ucrop.callback.OverlayViewChangeListener;

/* JADX INFO: loaded from: classes38.dex */
public class UCropView extends FrameLayout {
    private GestureCropImageView mGestureCropImageView;
    private final OverlayView mViewOverlay;

    public UCropView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public UCropView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        LayoutInflater.from(context).inflate(C1630R.layout.ucrop_view, (ViewGroup) this, true);
        this.mGestureCropImageView = (GestureCropImageView) findViewById(C1630R.id.image_view_crop);
        this.mViewOverlay = (OverlayView) findViewById(C1630R.id.view_overlay);
        TypedArray a = context.obtainStyledAttributes(attrs, C1630R.styleable.ucrop_UCropView);
        this.mViewOverlay.processStyledAttributes(a);
        this.mGestureCropImageView.processStyledAttributes(a);
        a.recycle();
        setListenersToViews();
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.UCropView$1 */
    class C16541 implements CropBoundsChangeListener {
        C16541() {
        }

        @Override // com.yalantis.ucrop.callback.CropBoundsChangeListener
        public void onCropAspectRatioChanged(float cropRatio) {
            UCropView.this.mViewOverlay.setTargetAspectRatio(cropRatio);
        }
    }

    private void setListenersToViews() {
        this.mGestureCropImageView.setCropBoundsChangeListener(new C16541());
        this.mViewOverlay.setOverlayViewChangeListener(new C16552());
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.view.UCropView$2 */
    class C16552 implements OverlayViewChangeListener {
        C16552() {
        }

        @Override // com.yalantis.ucrop.callback.OverlayViewChangeListener
        public void onCropRectUpdated(RectF cropRect) {
            UCropView.this.mGestureCropImageView.setCropRect(cropRect);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @NonNull
    public GestureCropImageView getCropImageView() {
        return this.mGestureCropImageView;
    }

    @NonNull
    public OverlayView getOverlayView() {
        return this.mViewOverlay;
    }

    public void resetCropImageView() {
        removeView(this.mGestureCropImageView);
        this.mGestureCropImageView = new GestureCropImageView(getContext());
        setListenersToViews();
        this.mGestureCropImageView.setCropRect(getOverlayView().getCropViewRect());
        addView(this.mGestureCropImageView, 0);
    }
}
