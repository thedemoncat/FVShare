package com.yalantis.ucrop;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.annotation.ColorInt;
import android.support.annotation.DrawableRes;
import android.support.annotation.FloatRange;
import android.support.annotation.IntRange;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes38.dex */
public class UCrop {
    public static final String EXTRA_ASPECT_RATIO_X = "com.yalantis.ucrop.AspectRatioX";
    public static final String EXTRA_ASPECT_RATIO_Y = "com.yalantis.ucrop.AspectRatioY";
    public static final String EXTRA_ERROR = "com.yalantis.ucrop.Error";
    public static final String EXTRA_INPUT_URI = "com.yalantis.ucrop.InputUri";
    public static final String EXTRA_MAX_SIZE_X = "com.yalantis.ucrop.MaxSizeX";
    public static final String EXTRA_MAX_SIZE_Y = "com.yalantis.ucrop.MaxSizeY";
    public static final String EXTRA_OUTPUT_CROP_ASPECT_RATIO = "com.yalantis.ucrop.CropAspectRatio";
    public static final String EXTRA_OUTPUT_IMAGE_HEIGHT = "com.yalantis.ucrop.ImageHeight";
    public static final String EXTRA_OUTPUT_IMAGE_WIDTH = "com.yalantis.ucrop.ImageWidth";
    public static final String EXTRA_OUTPUT_OFFSET_X = "com.yalantis.ucrop.OffsetX";
    public static final String EXTRA_OUTPUT_OFFSET_Y = "com.yalantis.ucrop.OffsetY";
    public static final String EXTRA_OUTPUT_URI = "com.yalantis.ucrop.OutputUri";
    private static final String EXTRA_PREFIX = "com.yalantis.ucrop";
    public static final int REQUEST_CROP = 69;
    public static final int RESULT_ERROR = 96;
    private Intent mCropIntent = new Intent();
    private Bundle mCropOptionsBundle = new Bundle();

    /* JADX INFO: renamed from: of */
    public static UCrop m1240of(@NonNull Uri source, @NonNull Uri destination) {
        return new UCrop(source, destination);
    }

    private UCrop(@NonNull Uri source, @NonNull Uri destination) {
        this.mCropOptionsBundle.putParcelable("com.yalantis.ucrop.InputUri", source);
        this.mCropOptionsBundle.putParcelable("com.yalantis.ucrop.OutputUri", destination);
    }

    public UCrop withAspectRatio(float x, float y) {
        this.mCropOptionsBundle.putFloat("com.yalantis.ucrop.AspectRatioX", x);
        this.mCropOptionsBundle.putFloat("com.yalantis.ucrop.AspectRatioY", y);
        return this;
    }

    public UCrop useSourceImageAspectRatio() {
        this.mCropOptionsBundle.putFloat("com.yalantis.ucrop.AspectRatioX", 0.0f);
        this.mCropOptionsBundle.putFloat("com.yalantis.ucrop.AspectRatioY", 0.0f);
        return this;
    }

    public UCrop withMaxResultSize(@IntRange(from = 100) int width, @IntRange(from = 100) int height) {
        this.mCropOptionsBundle.putInt("com.yalantis.ucrop.MaxSizeX", width);
        this.mCropOptionsBundle.putInt("com.yalantis.ucrop.MaxSizeY", height);
        return this;
    }

    public UCrop withOptions(@NonNull Options options) {
        this.mCropOptionsBundle.putAll(options.getOptionBundle());
        return this;
    }

    public void start(@NonNull Activity activity) {
        start(activity, 69);
    }

    public void start(@NonNull Activity activity, int requestCode) {
        activity.startActivityForResult(getIntent(activity), requestCode);
    }

    public void start(@NonNull Context context, @NonNull Fragment fragment) {
        start(context, fragment, 69);
    }

    public void start(@NonNull Context context, @NonNull android.support.v4.app.Fragment fragment) {
        start(context, fragment, 69);
    }

    @TargetApi(11)
    public void start(@NonNull Context context, @NonNull Fragment fragment, int requestCode) {
        fragment.startActivityForResult(getIntent(context), requestCode);
    }

    public void start(@NonNull Context context, @NonNull android.support.v4.app.Fragment fragment, int requestCode) {
        fragment.startActivityForResult(getIntent(context), requestCode);
    }

    public Intent getIntent(@NonNull Context context) {
        this.mCropIntent.setClass(context, UCropActivity.class);
        this.mCropIntent.putExtras(this.mCropOptionsBundle);
        return this.mCropIntent;
    }

    @Nullable
    public static Uri getOutput(@NonNull Intent intent) {
        return (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
    }

    public static int getOutputImageWidth(@NonNull Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.ImageWidth", -1);
    }

    public static int getOutputImageHeight(@NonNull Intent intent) {
        return intent.getIntExtra("com.yalantis.ucrop.ImageHeight", -1);
    }

    public static float getOutputCropAspectRatio(@NonNull Intent intent) {
        return ((Float) intent.getParcelableExtra("com.yalantis.ucrop.CropAspectRatio")).floatValue();
    }

    @Nullable
    public static Throwable getError(@NonNull Intent result) {
        return (Throwable) result.getSerializableExtra("com.yalantis.ucrop.Error");
    }

    public static class Options {
        public static final String EXTRA_ALLOWED_GESTURES = "com.yalantis.ucrop.AllowedGestures";
        public static final String EXTRA_ASPECT_RATIO_OPTIONS = "com.yalantis.ucrop.AspectRatioOptions";
        public static final String EXTRA_ASPECT_RATIO_SELECTED_BY_DEFAULT = "com.yalantis.ucrop.AspectRatioSelectedByDefault";
        public static final String EXTRA_CIRCLE_DIMMED_LAYER = "com.yalantis.ucrop.CircleDimmedLayer";
        public static final String EXTRA_COMPRESSION_FORMAT_NAME = "com.yalantis.ucrop.CompressionFormatName";
        public static final String EXTRA_COMPRESSION_QUALITY = "com.yalantis.ucrop.CompressionQuality";
        public static final String EXTRA_CROP_FRAME_COLOR = "com.yalantis.ucrop.CropFrameColor";
        public static final String EXTRA_CROP_FRAME_STROKE_WIDTH = "com.yalantis.ucrop.CropFrameStrokeWidth";
        public static final String EXTRA_CROP_GRID_COLOR = "com.yalantis.ucrop.CropGridColor";
        public static final String EXTRA_CROP_GRID_COLUMN_COUNT = "com.yalantis.ucrop.CropGridColumnCount";
        public static final String EXTRA_CROP_GRID_ROW_COUNT = "com.yalantis.ucrop.CropGridRowCount";
        public static final String EXTRA_CROP_GRID_STROKE_WIDTH = "com.yalantis.ucrop.CropGridStrokeWidth";
        public static final String EXTRA_DIMMED_LAYER_COLOR = "com.yalantis.ucrop.DimmedLayerColor";
        public static final String EXTRA_FREE_STYLE_CROP = "com.yalantis.ucrop.FreeStyleCrop";
        public static final String EXTRA_HIDE_BOTTOM_CONTROLS = "com.yalantis.ucrop.HideBottomControls";
        public static final String EXTRA_IMAGE_TO_CROP_BOUNDS_ANIM_DURATION = "com.yalantis.ucrop.ImageToCropBoundsAnimDuration";
        public static final String EXTRA_MAX_BITMAP_SIZE = "com.yalantis.ucrop.MaxBitmapSize";
        public static final String EXTRA_MAX_SCALE_MULTIPLIER = "com.yalantis.ucrop.MaxScaleMultiplier";
        public static final String EXTRA_SHOW_CROP_FRAME = "com.yalantis.ucrop.ShowCropFrame";
        public static final String EXTRA_SHOW_CROP_GRID = "com.yalantis.ucrop.ShowCropGrid";
        public static final String EXTRA_STATUS_BAR_COLOR = "com.yalantis.ucrop.StatusBarColor";
        public static final String EXTRA_TOOL_BAR_COLOR = "com.yalantis.ucrop.ToolbarColor";
        public static final String EXTRA_UCROP_COLOR_WIDGET_ACTIVE = "com.yalantis.ucrop.UcropColorWidgetActive";
        public static final String EXTRA_UCROP_LOGO_COLOR = "com.yalantis.ucrop.UcropLogoColor";
        public static final String EXTRA_UCROP_ROOT_VIEW_BACKGROUND_COLOR = "com.yalantis.ucrop.UcropRootViewBackgroundColor";
        public static final String EXTRA_UCROP_TITLE_TEXT_TOOLBAR = "com.yalantis.ucrop.UcropToolbarTitleText";
        public static final String EXTRA_UCROP_WIDGET_CANCEL_DRAWABLE = "com.yalantis.ucrop.UcropToolbarCancelDrawable";
        public static final String EXTRA_UCROP_WIDGET_COLOR_TOOLBAR = "com.yalantis.ucrop.UcropToolbarWidgetColor";
        public static final String EXTRA_UCROP_WIDGET_CROP_DRAWABLE = "com.yalantis.ucrop.UcropToolbarCropDrawable";
        private final Bundle mOptionBundle = new Bundle();

        @NonNull
        public Bundle getOptionBundle() {
            return this.mOptionBundle;
        }

        public void setCompressionFormat(@NonNull Bitmap.CompressFormat format) {
            this.mOptionBundle.putString("com.yalantis.ucrop.CompressionFormatName", format.name());
        }

        public void setCompressionQuality(@IntRange(from = 0) int compressQuality) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.CompressionQuality", compressQuality);
        }

        public void setAllowedGestures(int tabScale, int tabRotate, int tabAspectRatio) {
            this.mOptionBundle.putIntArray("com.yalantis.ucrop.AllowedGestures", new int[]{tabScale, tabRotate, tabAspectRatio});
        }

        public void setMaxScaleMultiplier(@FloatRange(from = 1.0d, fromInclusive = false) float maxScaleMultiplier) {
            this.mOptionBundle.putFloat("com.yalantis.ucrop.MaxScaleMultiplier", maxScaleMultiplier);
        }

        public void setImageToCropBoundsAnimDuration(@IntRange(from = 100) int durationMillis) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", durationMillis);
        }

        public void setMaxBitmapSize(@IntRange(from = 100) int maxBitmapSize) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.MaxBitmapSize", maxBitmapSize);
        }

        public void setDimmedLayerColor(@ColorInt int color) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.DimmedLayerColor", color);
        }

        public void setCircleDimmedLayer(boolean isCircle) {
            this.mOptionBundle.putBoolean("com.yalantis.ucrop.CircleDimmedLayer", isCircle);
        }

        public void setShowCropFrame(boolean show) {
            this.mOptionBundle.putBoolean("com.yalantis.ucrop.ShowCropFrame", show);
        }

        public void setCropFrameColor(@ColorInt int color) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.CropFrameColor", color);
        }

        public void setCropFrameStrokeWidth(@IntRange(from = 0) int width) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.CropFrameStrokeWidth", width);
        }

        public void setShowCropGrid(boolean show) {
            this.mOptionBundle.putBoolean("com.yalantis.ucrop.ShowCropGrid", show);
        }

        public void setCropGridRowCount(@IntRange(from = 0) int count) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.CropGridRowCount", count);
        }

        public void setCropGridColumnCount(@IntRange(from = 0) int count) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.CropGridColumnCount", count);
        }

        public void setCropGridColor(@ColorInt int color) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.CropGridColor", color);
        }

        public void setCropGridStrokeWidth(@IntRange(from = 0) int width) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.CropGridStrokeWidth", width);
        }

        public void setToolbarColor(@ColorInt int color) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.ToolbarColor", color);
        }

        public void setStatusBarColor(@ColorInt int color) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.StatusBarColor", color);
        }

        public void setActiveWidgetColor(@ColorInt int color) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.UcropColorWidgetActive", color);
        }

        public void setToolbarWidgetColor(@ColorInt int color) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.UcropToolbarWidgetColor", color);
        }

        public void setToolbarTitle(@Nullable String text) {
            this.mOptionBundle.putString("com.yalantis.ucrop.UcropToolbarTitleText", text);
        }

        public void setToolbarCancelDrawable(@DrawableRes int drawable) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.UcropToolbarCancelDrawable", drawable);
        }

        public void setToolbarCropDrawable(@DrawableRes int drawable) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.UcropToolbarCropDrawable", drawable);
        }

        public void setLogoColor(@ColorInt int color) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.UcropLogoColor", color);
        }

        public void setHideBottomControls(boolean hide) {
            this.mOptionBundle.putBoolean("com.yalantis.ucrop.HideBottomControls", hide);
        }

        public void setFreeStyleCropEnabled(boolean enabled) {
            this.mOptionBundle.putBoolean("com.yalantis.ucrop.FreeStyleCrop", enabled);
        }

        public void setAspectRatioOptions(int selectedByDefault, AspectRatio... aspectRatio) {
            if (selectedByDefault > aspectRatio.length) {
                throw new IllegalArgumentException(String.format(Locale.US, "Index [selectedByDefault = %d] cannot be higher than aspect ratio options count [count = %d].", Integer.valueOf(selectedByDefault), Integer.valueOf(aspectRatio.length)));
            }
            this.mOptionBundle.putInt("com.yalantis.ucrop.AspectRatioSelectedByDefault", selectedByDefault);
            this.mOptionBundle.putParcelableArrayList("com.yalantis.ucrop.AspectRatioOptions", new ArrayList<>(Arrays.asList(aspectRatio)));
        }

        public void setRootViewBackgroundColor(@ColorInt int color) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.UcropRootViewBackgroundColor", color);
        }

        public void withAspectRatio(float x, float y) {
            this.mOptionBundle.putFloat("com.yalantis.ucrop.AspectRatioX", x);
            this.mOptionBundle.putFloat("com.yalantis.ucrop.AspectRatioY", y);
        }

        public void useSourceImageAspectRatio() {
            this.mOptionBundle.putFloat("com.yalantis.ucrop.AspectRatioX", 0.0f);
            this.mOptionBundle.putFloat("com.yalantis.ucrop.AspectRatioY", 0.0f);
        }

        public void withMaxResultSize(@IntRange(from = 100) int width, @IntRange(from = 100) int height) {
            this.mOptionBundle.putInt("com.yalantis.ucrop.MaxSizeX", width);
            this.mOptionBundle.putInt("com.yalantis.ucrop.MaxSizeY", height);
        }
    }
}
