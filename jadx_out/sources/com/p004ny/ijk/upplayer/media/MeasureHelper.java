package com.p004ny.ijk.upplayer.media;

import android.content.Context;
import android.support.annotation.NonNull;
import android.view.View;
import com.p004ny.ijk.upplayer.C1437R;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes39.dex */
public final class MeasureHelper {
    private int mCurrentAspectRatio = 0;
    private int mMeasuredHeight;
    private int mMeasuredWidth;
    private int mVideoHeight;
    private int mVideoRotationDegree;
    private int mVideoSarDen;
    private int mVideoSarNum;
    private int mVideoWidth;
    private WeakReference<View> mWeakView;

    public MeasureHelper(View view) {
        this.mWeakView = new WeakReference<>(view);
    }

    public View getView() {
        if (this.mWeakView == null) {
            return null;
        }
        return this.mWeakView.get();
    }

    public void setVideoSize(int videoWidth, int videoHeight) {
        this.mVideoWidth = videoWidth;
        this.mVideoHeight = videoHeight;
    }

    public void setVideoSampleAspectRatio(int videoSarNum, int videoSarDen) {
        this.mVideoSarNum = videoSarNum;
        this.mVideoSarDen = videoSarDen;
    }

    public void setVideoRotation(int videoRotationDegree) {
        this.mVideoRotationDegree = videoRotationDegree;
    }

    public void doMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float displayAspectRatio;
        if (this.mVideoRotationDegree == 90 || this.mVideoRotationDegree == 270) {
            widthMeasureSpec = heightMeasureSpec;
            heightMeasureSpec = widthMeasureSpec;
        }
        int width = View.getDefaultSize(this.mVideoWidth, widthMeasureSpec);
        int height = View.getDefaultSize(this.mVideoHeight, heightMeasureSpec);
        if (this.mCurrentAspectRatio == 3) {
            width = widthMeasureSpec;
            height = heightMeasureSpec;
        } else if (this.mVideoWidth > 0 && this.mVideoHeight > 0) {
            int widthSpecMode = View.MeasureSpec.getMode(widthMeasureSpec);
            int widthSpecSize = View.MeasureSpec.getSize(widthMeasureSpec);
            int heightSpecMode = View.MeasureSpec.getMode(heightMeasureSpec);
            int heightSpecSize = View.MeasureSpec.getSize(heightMeasureSpec);
            if (widthSpecMode == Integer.MIN_VALUE && heightSpecMode == Integer.MIN_VALUE) {
                float specAspectRatio = widthSpecSize / heightSpecSize;
                switch (this.mCurrentAspectRatio) {
                    case 4:
                        displayAspectRatio = 1.7777778f;
                        if (this.mVideoRotationDegree == 90 || this.mVideoRotationDegree == 270) {
                            displayAspectRatio = 1.0f / 1.7777778f;
                        }
                        break;
                    case 5:
                        displayAspectRatio = 1.3333334f;
                        if (this.mVideoRotationDegree == 90 || this.mVideoRotationDegree == 270) {
                            displayAspectRatio = 1.0f / 1.3333334f;
                        }
                        break;
                    default:
                        displayAspectRatio = this.mVideoWidth / this.mVideoHeight;
                        if (this.mVideoSarNum > 0 && this.mVideoSarDen > 0) {
                            displayAspectRatio = (this.mVideoSarNum * displayAspectRatio) / this.mVideoSarDen;
                        }
                        break;
                }
                boolean shouldBeWider = displayAspectRatio > specAspectRatio;
                switch (this.mCurrentAspectRatio) {
                    case 0:
                    case 4:
                    case 5:
                        if (shouldBeWider) {
                            width = widthSpecSize;
                            height = (int) (width / displayAspectRatio);
                        } else {
                            height = heightSpecSize;
                            width = (int) (height * displayAspectRatio);
                        }
                        break;
                    case 1:
                        if (shouldBeWider) {
                            height = heightSpecSize;
                            width = (int) (height * displayAspectRatio);
                        } else {
                            width = widthSpecSize;
                            height = (int) (width / displayAspectRatio);
                        }
                        break;
                    case 2:
                    case 3:
                    default:
                        if (shouldBeWider) {
                            width = Math.min(this.mVideoWidth, widthSpecSize);
                            height = (int) (width / displayAspectRatio);
                        } else {
                            height = Math.min(this.mVideoHeight, heightSpecSize);
                            width = (int) (height * displayAspectRatio);
                        }
                        break;
                }
            } else if (widthSpecMode == 1073741824 && heightSpecMode == 1073741824) {
                width = widthSpecSize;
                height = heightSpecSize;
                if (this.mVideoWidth * height < this.mVideoHeight * width) {
                    width = (this.mVideoWidth * height) / this.mVideoHeight;
                } else if (this.mVideoWidth * height > this.mVideoHeight * width) {
                    height = (this.mVideoHeight * width) / this.mVideoWidth;
                }
            } else if (widthSpecMode == 1073741824) {
                width = widthSpecSize;
                height = (this.mVideoHeight * width) / this.mVideoWidth;
                if (heightSpecMode == Integer.MIN_VALUE && height > heightSpecSize) {
                    height = heightSpecSize;
                }
            } else if (heightSpecMode == 1073741824) {
                height = heightSpecSize;
                width = (this.mVideoWidth * height) / this.mVideoHeight;
                if (widthSpecMode == Integer.MIN_VALUE && width > widthSpecSize) {
                    width = widthSpecSize;
                }
            } else {
                width = this.mVideoWidth;
                height = this.mVideoHeight;
                if (heightSpecMode == Integer.MIN_VALUE && height > heightSpecSize) {
                    height = heightSpecSize;
                    width = (this.mVideoWidth * height) / this.mVideoHeight;
                }
                if (widthSpecMode == Integer.MIN_VALUE && width > widthSpecSize) {
                    width = widthSpecSize;
                    height = (this.mVideoHeight * width) / this.mVideoWidth;
                }
            }
        }
        this.mMeasuredWidth = width;
        this.mMeasuredHeight = height;
    }

    public int getMeasuredWidth() {
        return this.mMeasuredWidth;
    }

    public int getMeasuredHeight() {
        return this.mMeasuredHeight;
    }

    public void setAspectRatio(int aspectRatio) {
        this.mCurrentAspectRatio = aspectRatio;
    }

    @NonNull
    public static String getAspectRatioText(Context context, int aspectRatio) {
        switch (aspectRatio) {
            case 0:
                String text = context.getString(C1437R.string.VideoView_ar_aspect_fit_parent);
                return text;
            case 1:
                String text2 = context.getString(C1437R.string.VideoView_ar_aspect_fill_parent);
                return text2;
            case 2:
                String text3 = context.getString(C1437R.string.VideoView_ar_aspect_wrap_content);
                return text3;
            case 3:
                String text4 = context.getString(C1437R.string.VideoView_ar_match_parent);
                return text4;
            case 4:
                String text5 = context.getString(C1437R.string.VideoView_ar_16_9_fit_parent);
                return text5;
            case 5:
                String text6 = context.getString(C1437R.string.VideoView_ar_4_3_fit_parent);
                return text6;
            default:
                String text7 = context.getString(C1437R.string.N_A);
                return text7;
        }
    }
}
