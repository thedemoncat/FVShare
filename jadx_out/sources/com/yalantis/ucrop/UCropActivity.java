package com.yalantis.ucrop;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.ColorInt;
import android.support.annotation.DrawableRes;
import android.support.annotation.IdRes;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.ActionBar;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.yalantis.ucrop.callback.BitmapCropCallback;
import com.yalantis.ucrop.model.AspectRatio;
import com.yalantis.ucrop.util.SelectedStateListDrawable;
import com.yalantis.ucrop.view.GestureCropImageView;
import com.yalantis.ucrop.view.OverlayView;
import com.yalantis.ucrop.view.TransformImageView;
import com.yalantis.ucrop.view.UCropView;
import com.yalantis.ucrop.view.widget.AspectRatioTextView;
import com.yalantis.ucrop.view.widget.HorizontalProgressWheelView;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes38.dex */
public class UCropActivity extends AppCompatActivity {
    public static final int ALL = 3;
    public static final Bitmap.CompressFormat DEFAULT_COMPRESS_FORMAT = Bitmap.CompressFormat.JPEG;
    public static final int DEFAULT_COMPRESS_QUALITY = 90;
    public static final int NONE = 0;
    public static final int ROTATE = 2;
    private static final int ROTATE_WIDGET_SENSITIVITY_COEFFICIENT = 42;
    public static final int SCALE = 1;
    private static final int SCALE_WIDGET_SENSITIVITY_COEFFICIENT = 15000;
    private static final int TABS_COUNT = 3;
    private static final String TAG = "UCropActivity";
    private int mActiveWidgetColor;
    private View mBlockingView;
    private GestureCropImageView mGestureCropImageView;
    private ViewGroup mLayoutAspectRatio;
    private ViewGroup mLayoutRotate;
    private ViewGroup mLayoutScale;
    private int mLogoColor;
    private OverlayView mOverlayView;

    @ColorInt
    private int mRootViewBackgroundColor;
    private boolean mShowBottomControls;
    private ViewGroup mState_rotate_duihao;
    private int mStatusBarColor;
    private TextView mTextViewRotateAngle;
    private TextView mTextViewScalePercent;

    @DrawableRes
    private int mToolbarCancelDrawable;
    private int mToolbarColor;

    @DrawableRes
    private int mToolbarCropDrawable;
    private String mToolbarTitle;
    private int mToolbarWidgetColor;
    private UCropView mUCropView;
    private ViewGroup mWrapperStateAspectRatio;
    private ViewGroup mWrapperStateRotate;
    private ViewGroup mWrapperStateScale;
    private ViewGroup state_rotate_dismiss;
    private AspectRatioTextView state_rotate_textview_imageview00;
    private AspectRatioTextView state_rotate_textview_imageview11;
    private AspectRatioTextView state_rotate_textview_imageview169;
    private AspectRatioTextView state_rotate_textview_imageview34;
    private AspectRatioTextView state_rotate_textview_imageview43;
    private AspectRatioTextView state_rotate_textview_imageview916;
    private boolean mShowLoader = true;
    private List<ViewGroup> mCropAspectRatioViews = new ArrayList();
    private Bitmap.CompressFormat mCompressFormat = DEFAULT_COMPRESS_FORMAT;
    private int mCompressQuality = 90;
    private int[] mAllowedGestures = {1, 2, 3};
    private TransformImageView.TransformImageListener mImageListener = new C163412();
    private final View.OnClickListener mStateClickListener = new ViewOnClickListenerC164119();

    @Retention(RetentionPolicy.SOURCE)
    public @interface GestureTypes {
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C1630R.layout.ucrop_activity_photobox);
        Intent intent = getIntent();
        setupViews(intent);
        setImageData(intent);
        setInitialState();
        addBlockingView();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(C1630R.menu.ucrop_menu_activity, menu);
        MenuItem menuItemLoader = menu.findItem(C1630R.id.menu_loader);
        Drawable menuItemLoaderIcon = menuItemLoader.getIcon();
        if (menuItemLoaderIcon != null) {
            try {
                menuItemLoaderIcon.mutate();
                menuItemLoaderIcon.setColorFilter(this.mToolbarWidgetColor, PorterDuff.Mode.SRC_ATOP);
                menuItemLoader.setIcon(menuItemLoaderIcon);
            } catch (IllegalStateException e) {
                Log.i("UCropActivity", String.format("%s - %s", e.getMessage(), getString(C1630R.string.ucrop_mutate_exception_hint)));
            }
            ((Animatable) menuItemLoader.getIcon()).start();
        }
        MenuItem menuItemCrop = menu.findItem(C1630R.id.menu_crop);
        Drawable menuItemCropIcon = ContextCompat.getDrawable(this, this.mToolbarCropDrawable);
        if (menuItemCropIcon != null) {
            menuItemCropIcon.mutate();
            menuItemCropIcon.setColorFilter(this.mToolbarWidgetColor, PorterDuff.Mode.SRC_ATOP);
            menuItemCrop.setIcon(menuItemCropIcon);
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        menu.findItem(C1630R.id.menu_crop).setVisible(!this.mShowLoader);
        menu.findItem(C1630R.id.menu_loader).setVisible(this.mShowLoader);
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == C1630R.id.menu_crop) {
            cropAndSaveImage();
        } else if (item.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(item);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.mGestureCropImageView != null) {
            this.mGestureCropImageView.cancelAllAnimations();
        }
    }

    private void setImageData(@NonNull Intent intent) {
        Uri inputUri = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.InputUri");
        Uri outputUri = (Uri) intent.getParcelableExtra("com.yalantis.ucrop.OutputUri");
        processOptions(intent);
        if (inputUri != null && outputUri != null) {
            try {
                this.mGestureCropImageView.setImageUri(inputUri, outputUri);
                return;
            } catch (Exception e) {
                setResultError(e);
                finish();
                return;
            }
        }
        setResultError(new NullPointerException(getString(C1630R.string.ucrop_error_input_data_is_absent)));
        finish();
    }

    private void processOptions(@NonNull Intent intent) {
        String compressionFormatName = intent.getStringExtra("com.yalantis.ucrop.CompressionFormatName");
        Bitmap.CompressFormat compressFormat = null;
        if (!TextUtils.isEmpty(compressionFormatName)) {
            compressFormat = Bitmap.CompressFormat.valueOf(compressionFormatName);
        }
        if (compressFormat == null) {
            compressFormat = DEFAULT_COMPRESS_FORMAT;
        }
        this.mCompressFormat = compressFormat;
        this.mCompressQuality = intent.getIntExtra("com.yalantis.ucrop.CompressionQuality", 90);
        int[] allowedGestures = intent.getIntArrayExtra("com.yalantis.ucrop.AllowedGestures");
        if (allowedGestures != null && allowedGestures.length == 3) {
            this.mAllowedGestures = allowedGestures;
        }
        this.mGestureCropImageView.setMaxBitmapSize(intent.getIntExtra("com.yalantis.ucrop.MaxBitmapSize", 0));
        this.mGestureCropImageView.setMaxScaleMultiplier(intent.getFloatExtra("com.yalantis.ucrop.MaxScaleMultiplier", 10.0f));
        this.mGestureCropImageView.setImageToWrapCropBoundsAnimDuration(intent.getIntExtra("com.yalantis.ucrop.ImageToCropBoundsAnimDuration", 500));
        this.mOverlayView.setFreestyleCropEnabled(intent.getBooleanExtra("com.yalantis.ucrop.FreeStyleCrop", false));
        this.mOverlayView.setDimmedColor(intent.getIntExtra("com.yalantis.ucrop.DimmedLayerColor", getResources().getColor(C1630R.color.ucrop_color_default_dimmed)));
        this.mOverlayView.setCircleDimmedLayer(intent.getBooleanExtra("com.yalantis.ucrop.CircleDimmedLayer", false));
        this.mOverlayView.setShowCropFrame(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropFrame", true));
        this.mOverlayView.setCropFrameColor(intent.getIntExtra("com.yalantis.ucrop.CropFrameColor", getResources().getColor(C1630R.color.ucrop_color_default_crop_frame)));
        this.mOverlayView.setCropFrameStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropFrameStrokeWidth", getResources().getDimensionPixelSize(C1630R.dimen.ucrop_default_crop_frame_stoke_width)));
        this.mOverlayView.setShowCropGrid(intent.getBooleanExtra("com.yalantis.ucrop.ShowCropGrid", true));
        this.mOverlayView.setCropGridRowCount(intent.getIntExtra("com.yalantis.ucrop.CropGridRowCount", 2));
        this.mOverlayView.setCropGridColumnCount(intent.getIntExtra("com.yalantis.ucrop.CropGridColumnCount", 2));
        this.mOverlayView.setCropGridColor(intent.getIntExtra("com.yalantis.ucrop.CropGridColor", getResources().getColor(C1630R.color.ucrop_color_default_crop_grid)));
        this.mOverlayView.setCropGridStrokeWidth(intent.getIntExtra("com.yalantis.ucrop.CropGridStrokeWidth", getResources().getDimensionPixelSize(C1630R.dimen.ucrop_default_crop_grid_stoke_width)));
        float aspectRatioX = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioX", 0.0f);
        float aspectRatioY = intent.getFloatExtra("com.yalantis.ucrop.AspectRatioY", 0.0f);
        int aspectRationSelectedByDefault = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList<AspectRatio> aspectRatioList = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (aspectRatioX > 0.0f && aspectRatioY > 0.0f) {
            if (this.mWrapperStateAspectRatio != null) {
                this.mWrapperStateAspectRatio.setVisibility(8);
            }
            this.mGestureCropImageView.setTargetAspectRatio(aspectRatioX / aspectRatioY);
        } else if (aspectRatioList != null && aspectRationSelectedByDefault < aspectRatioList.size()) {
            this.mGestureCropImageView.setTargetAspectRatio(aspectRatioList.get(aspectRationSelectedByDefault).getAspectRatioX() / aspectRatioList.get(aspectRationSelectedByDefault).getAspectRatioY());
        } else {
            this.mGestureCropImageView.setTargetAspectRatio(0.0f);
        }
        int maxSizeX = intent.getIntExtra("com.yalantis.ucrop.MaxSizeX", 0);
        int maxSizeY = intent.getIntExtra("com.yalantis.ucrop.MaxSizeY", 0);
        if (maxSizeX > 0 && maxSizeY > 0) {
            this.mGestureCropImageView.setMaxResultImageSizeX(maxSizeX);
            this.mGestureCropImageView.setMaxResultImageSizeY(maxSizeY);
        }
    }

    private void setupViews(@NonNull Intent intent) {
        this.mStatusBarColor = intent.getIntExtra("com.yalantis.ucrop.StatusBarColor", ContextCompat.getColor(this, C1630R.color.ucrop_color_toolbar_widget));
        this.mToolbarColor = intent.getIntExtra("com.yalantis.ucrop.ToolbarColor", ContextCompat.getColor(this, C1630R.color.ucrop_color_toolbar_widget));
        this.mActiveWidgetColor = intent.getIntExtra("com.yalantis.ucrop.UcropColorWidgetActive", ContextCompat.getColor(this, C1630R.color.ucrop_color_widget_active));
        this.mToolbarWidgetColor = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarWidgetColor", ContextCompat.getColor(this, C1630R.color.ucrop_color_toolbar_widget));
        this.mToolbarCancelDrawable = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCancelDrawable", C1630R.drawable.ucrop_ic_cross);
        this.mToolbarCropDrawable = intent.getIntExtra("com.yalantis.ucrop.UcropToolbarCropDrawable", C1630R.drawable.ucrop_ic_done);
        this.mToolbarTitle = intent.getStringExtra("com.yalantis.ucrop.UcropToolbarTitleText");
        this.mToolbarTitle = this.mToolbarTitle != null ? this.mToolbarTitle : getResources().getString(C1630R.string.ucrop_label_edit_photo);
        this.mLogoColor = intent.getIntExtra("com.yalantis.ucrop.UcropLogoColor", ContextCompat.getColor(this, C1630R.color.ucrop_color_default_logo));
        this.mShowBottomControls = !intent.getBooleanExtra("com.yalantis.ucrop.HideBottomControls", false);
        this.mRootViewBackgroundColor = intent.getIntExtra("com.yalantis.ucrop.UcropRootViewBackgroundColor", ContextCompat.getColor(this, C1630R.color.ucrop_color_crop_background));
        initiateRootViews();
        if (this.mShowBottomControls) {
            ViewGroup photoBox = (ViewGroup) findViewById(C1630R.id.ucrop_photobox);
            View.inflate(this, C1630R.layout.ucrop_controls, photoBox);
            this.mWrapperStateAspectRatio = (ViewGroup) findViewById(C1630R.id.state_aspect_ratio);
            this.mWrapperStateAspectRatio.setOnClickListener(this.mStateClickListener);
            this.mWrapperStateRotate = (ViewGroup) findViewById(C1630R.id.state_rotate);
            this.mWrapperStateRotate.setOnClickListener(this.mStateClickListener);
            this.mWrapperStateScale = (ViewGroup) findViewById(C1630R.id.state_scale);
            this.mWrapperStateScale.setOnClickListener(this.mStateClickListener);
            this.mLayoutAspectRatio = (ViewGroup) findViewById(C1630R.id.layout_aspect_ratio);
            this.mLayoutRotate = (ViewGroup) findViewById(C1630R.id.layout_rotate_wheel);
            this.mLayoutScale = (ViewGroup) findViewById(C1630R.id.layout_scale_wheel);
            setupAspectRatioWidget(intent);
            setupRotateWidget();
            setupScaleWidget();
            setupStatesWrapper();
            this.state_rotate_textview_imageview11 = (AspectRatioTextView) findViewById(C1630R.id.state_rotate_textview_imageview11);
            this.state_rotate_textview_imageview34 = (AspectRatioTextView) findViewById(C1630R.id.state_rotate_textview_imageview34);
            this.state_rotate_textview_imageview00 = (AspectRatioTextView) findViewById(C1630R.id.state_rotate_textview_imageview00);
            this.state_rotate_textview_imageview43 = (AspectRatioTextView) findViewById(C1630R.id.state_rotate_textview_imageview43);
            this.state_rotate_textview_imageview916 = (AspectRatioTextView) findViewById(C1630R.id.state_rotate_textview_imageview916);
            this.state_rotate_textview_imageview169 = (AspectRatioTextView) findViewById(C1630R.id.state_rotate_textview_imageview169);
            setCheckCaiJianBiLi(3);
            this.mState_rotate_duihao = (ViewGroup) findViewById(C1630R.id.state_rotate_duihao);
            this.mState_rotate_duihao.setOnClickListener(new ViewOnClickListenerC16311());
            this.state_rotate_dismiss = (ViewGroup) findViewById(C1630R.id.state_rotate_dismiss);
            this.state_rotate_dismiss.setOnClickListener(new ViewOnClickListenerC16422());
            ViewGroup state_rotate_textview11 = (ViewGroup) findViewById(C1630R.id.state_rotate_textview11);
            state_rotate_textview11.setOnClickListener(new ViewOnClickListenerC16443());
            ViewGroup state_rotate_textview34 = (ViewGroup) findViewById(C1630R.id.state_rotate_textview34);
            state_rotate_textview34.setOnClickListener(new ViewOnClickListenerC16454());
            ViewGroup state_rotate_textview00 = (ViewGroup) findViewById(C1630R.id.state_rotate_textview00);
            state_rotate_textview00.setOnClickListener(new ViewOnClickListenerC16465());
            ViewGroup state_rotate_textview43 = (ViewGroup) findViewById(C1630R.id.state_rotate_textview43);
            state_rotate_textview43.setOnClickListener(new ViewOnClickListenerC16476());
            ViewGroup state_rotate_textview916 = (ViewGroup) findViewById(C1630R.id.state_rotate_textview916);
            state_rotate_textview916.setOnClickListener(new ViewOnClickListenerC16487());
            ViewGroup state_rotate_textview169 = (ViewGroup) findViewById(C1630R.id.state_rotate_textview169);
            state_rotate_textview169.setOnClickListener(new ViewOnClickListenerC16498());
            findViewById(C1630R.id.wrapper_reset_rotate0).setOnClickListener(new ViewOnClickListenerC16509());
            findViewById(C1630R.id.wrapper_rotate_by_angle0).setOnClickListener(new ViewOnClickListenerC163210());
            findViewById(C1630R.id.wrapper_rotate_by_left_angle0).setOnClickListener(new ViewOnClickListenerC163311());
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$1 */
    class ViewOnClickListenerC16311 implements View.OnClickListener {
        ViewOnClickListenerC16311() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.cropAndSaveImage();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$2 */
    class ViewOnClickListenerC16422 implements View.OnClickListener {
        ViewOnClickListenerC16422() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.onBackPressed();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$3 */
    class ViewOnClickListenerC16443 implements View.OnClickListener {
        ViewOnClickListenerC16443() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.setCheckCaiJianBiLi(1);
            UCropActivity.this.mGestureCropImageView.setTargetAspectRatio(1.0f);
            UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$4 */
    class ViewOnClickListenerC16454 implements View.OnClickListener {
        ViewOnClickListenerC16454() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.setCheckCaiJianBiLi(2);
            UCropActivity.this.mGestureCropImageView.setTargetAspectRatio(0.75f);
            UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$5 */
    class ViewOnClickListenerC16465 implements View.OnClickListener {
        ViewOnClickListenerC16465() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.setCheckCaiJianBiLi(3);
            UCropActivity.this.mGestureCropImageView.setTargetAspectRatio(0.0f);
            UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$6 */
    class ViewOnClickListenerC16476 implements View.OnClickListener {
        ViewOnClickListenerC16476() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.setCheckCaiJianBiLi(4);
            UCropActivity.this.mGestureCropImageView.setTargetAspectRatio(1.3333334f);
            UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$7 */
    class ViewOnClickListenerC16487 implements View.OnClickListener {
        ViewOnClickListenerC16487() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.setCheckCaiJianBiLi(5);
            UCropActivity.this.mGestureCropImageView.setTargetAspectRatio(0.5625f);
            UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$8 */
    class ViewOnClickListenerC16498 implements View.OnClickListener {
        ViewOnClickListenerC16498() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.setCheckCaiJianBiLi(6);
            UCropActivity.this.mGestureCropImageView.setTargetAspectRatio(1.7777778f);
            UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$9 */
    class ViewOnClickListenerC16509 implements View.OnClickListener {
        ViewOnClickListenerC16509() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.resetRotation();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$10 */
    class ViewOnClickListenerC163210 implements View.OnClickListener {
        ViewOnClickListenerC163210() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.rotateByAngle(90);
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$11 */
    class ViewOnClickListenerC163311 implements View.OnClickListener {
        ViewOnClickListenerC163311() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.rotateByAngle(-90);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCheckCaiJianBiLi(int i) {
        this.state_rotate_textview_imageview11.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_11_no);
        this.state_rotate_textview_imageview34.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_34_no);
        this.state_rotate_textview_imageview00.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_yuanshi2);
        this.state_rotate_textview_imageview43.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_43_no);
        this.state_rotate_textview_imageview916.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_916_no);
        this.state_rotate_textview_imageview169.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_169_no);
        switch (i) {
            case 1:
                this.state_rotate_textview_imageview11.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_11_check);
                break;
            case 2:
                this.state_rotate_textview_imageview34.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_34_check);
                break;
            case 3:
                this.state_rotate_textview_imageview00.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_yuanshi1);
                break;
            case 4:
                this.state_rotate_textview_imageview43.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_43_check);
                break;
            case 5:
                this.state_rotate_textview_imageview916.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_916_check);
                break;
            case 6:
                this.state_rotate_textview_imageview169.setBackgroundResource(C1630R.mipmap.ic_edit_caijain_169_check);
                break;
        }
    }

    private void setupAppBar() {
        setStatusBarColor(this.mStatusBarColor);
        Toolbar toolbar = (Toolbar) findViewById(C1630R.id.toolbar);
        toolbar.setBackgroundColor(this.mToolbarColor);
        toolbar.setTitleTextColor(this.mToolbarWidgetColor);
        TextView toolbarTitle = (TextView) toolbar.findViewById(C1630R.id.toolbar_title);
        toolbarTitle.setTextColor(this.mToolbarWidgetColor);
        toolbarTitle.setText(this.mToolbarTitle);
        Drawable stateButtonDrawable = ContextCompat.getDrawable(this, this.mToolbarCancelDrawable).mutate();
        stateButtonDrawable.setColorFilter(this.mToolbarWidgetColor, PorterDuff.Mode.SRC_ATOP);
        toolbar.setNavigationIcon(stateButtonDrawable);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setDisplayShowTitleEnabled(false);
        }
    }

    private void initiateRootViews() {
        this.mUCropView = (UCropView) findViewById(C1630R.id.ucrop);
        this.mGestureCropImageView = this.mUCropView.getCropImageView();
        this.mOverlayView = this.mUCropView.getOverlayView();
        this.mGestureCropImageView.setTransformImageListener(this.mImageListener);
        ((ImageView) findViewById(C1630R.id.image_view_logo)).setColorFilter(this.mLogoColor, PorterDuff.Mode.SRC_ATOP);
        findViewById(C1630R.id.ucrop_frame).setBackgroundColor(this.mRootViewBackgroundColor);
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$12 */
    class C163412 implements TransformImageView.TransformImageListener {
        C163412() {
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onRotate(float currentAngle) {
            UCropActivity.this.setAngleText(currentAngle);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onScale(float currentScale) {
            UCropActivity.this.setScaleText(currentScale);
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onLoadComplete() {
            UCropActivity.this.mUCropView.animate().alpha(1.0f).setDuration(300L).setInterpolator(new AccelerateInterpolator());
            UCropActivity.this.mBlockingView.setClickable(false);
            UCropActivity.this.mShowLoader = false;
            UCropActivity.this.supportInvalidateOptionsMenu();
        }

        @Override // com.yalantis.ucrop.view.TransformImageView.TransformImageListener
        public void onLoadFailure(@NonNull Exception e) {
            UCropActivity.this.setResultError(e);
            UCropActivity.this.finish();
        }
    }

    private void setupStatesWrapper() {
        ImageView stateScaleImageView = (ImageView) findViewById(C1630R.id.image_view_state_scale);
        ImageView stateRotateImageView = (ImageView) findViewById(C1630R.id.image_view_state_rotate);
        ImageView stateAspectRatioImageView = (ImageView) findViewById(C1630R.id.image_view_state_aspect_ratio);
        stateScaleImageView.setImageDrawable(new SelectedStateListDrawable(stateScaleImageView.getDrawable(), this.mActiveWidgetColor));
        stateRotateImageView.setImageDrawable(new SelectedStateListDrawable(stateRotateImageView.getDrawable(), this.mActiveWidgetColor));
        stateAspectRatioImageView.setImageDrawable(new SelectedStateListDrawable(stateAspectRatioImageView.getDrawable(), this.mActiveWidgetColor));
    }

    @TargetApi(21)
    private void setStatusBarColor(@ColorInt int color) {
        Window window;
        if (Build.VERSION.SDK_INT >= 21 && (window = getWindow()) != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(color);
        }
    }

    private void setupAspectRatioWidget(@NonNull Intent intent) {
        int aspectRationSelectedByDefault = intent.getIntExtra("com.yalantis.ucrop.AspectRatioSelectedByDefault", 0);
        ArrayList<AspectRatio> aspectRatioList = intent.getParcelableArrayListExtra("com.yalantis.ucrop.AspectRatioOptions");
        if (aspectRatioList == null || aspectRatioList.isEmpty()) {
            aspectRationSelectedByDefault = 2;
            aspectRatioList = new ArrayList<>();
            aspectRatioList.add(new AspectRatio(null, 1.0f, 1.0f));
            aspectRatioList.add(new AspectRatio(null, 3.0f, 4.0f));
            aspectRatioList.add(new AspectRatio(getString(C1630R.string.ucrop_label_original).toUpperCase(), 0.0f, 0.0f));
            aspectRatioList.add(new AspectRatio(null, 4.0f, 3.0f));
            aspectRatioList.add(new AspectRatio(null, 9.0f, 16.0f));
            aspectRatioList.add(new AspectRatio(null, 16.0f, 9.0f));
        }
        LinearLayout wrapperAspectRatioList = (LinearLayout) findViewById(C1630R.id.layout_aspect_ratio);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, -1);
        lp.weight = 1.0f;
        for (AspectRatio aspectRatio : aspectRatioList) {
            FrameLayout wrapperAspectRatio = (FrameLayout) getLayoutInflater().inflate(C1630R.layout.ucrop_aspect_ratio, (ViewGroup) null);
            wrapperAspectRatio.setLayoutParams(lp);
            AspectRatioTextView aspectRatioTextView = (AspectRatioTextView) wrapperAspectRatio.getChildAt(0);
            aspectRatioTextView.setActiveColor(this.mActiveWidgetColor);
            aspectRatioTextView.setAspectRatio(aspectRatio);
            wrapperAspectRatioList.addView(wrapperAspectRatio);
            this.mCropAspectRatioViews.add(wrapperAspectRatio);
        }
        this.mCropAspectRatioViews.get(aspectRationSelectedByDefault).setSelected(true);
        for (ViewGroup cropAspectRatioView : this.mCropAspectRatioViews) {
            cropAspectRatioView.setOnClickListener(new ViewOnClickListenerC163513());
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$13 */
    class ViewOnClickListenerC163513 implements View.OnClickListener {
        ViewOnClickListenerC163513() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!v.isSelected()) {
                UCropActivity.this.mGestureCropImageView.setTargetAspectRatio(((AspectRatioTextView) ((ViewGroup) v).getChildAt(0)).getAspectRatio(v.isSelected()));
                UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
                if (!v.isSelected()) {
                    for (ViewGroup cropAspectRatioView : UCropActivity.this.mCropAspectRatioViews) {
                        cropAspectRatioView.setSelected(cropAspectRatioView == v);
                    }
                }
            }
        }
    }

    private void setupRotateWidget() {
        this.mTextViewRotateAngle = (TextView) findViewById(C1630R.id.text_view_rotate);
        ((HorizontalProgressWheelView) findViewById(C1630R.id.rotate_scroll_wheel)).setScrollingListener(new C163614());
        ((HorizontalProgressWheelView) findViewById(C1630R.id.rotate_scroll_wheel)).setMiddleLineColor(this.mActiveWidgetColor);
        findViewById(C1630R.id.wrapper_reset_rotate).setOnClickListener(new ViewOnClickListenerC163715());
        findViewById(C1630R.id.wrapper_rotate_by_angle).setOnClickListener(new ViewOnClickListenerC163816());
        findViewById(C1630R.id.wrapper_rotate_by_left_angle).setOnClickListener(new ViewOnClickListenerC163917());
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$14 */
    class C163614 implements HorizontalProgressWheelView.ScrollingListener {
        C163614() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
        public void onScroll(float delta, float totalDistance) {
            UCropActivity.this.mGestureCropImageView.postRotate(delta / 42.0f);
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
        public void onScrollEnd() {
            UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
        public void onScrollStart() {
            UCropActivity.this.mGestureCropImageView.cancelAllAnimations();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$15 */
    class ViewOnClickListenerC163715 implements View.OnClickListener {
        ViewOnClickListenerC163715() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.resetRotation();
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$16 */
    class ViewOnClickListenerC163816 implements View.OnClickListener {
        ViewOnClickListenerC163816() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.rotateByAngle(90);
        }
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$17 */
    class ViewOnClickListenerC163917 implements View.OnClickListener {
        ViewOnClickListenerC163917() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            UCropActivity.this.rotateByAngle(-90);
        }
    }

    private void setupScaleWidget() {
        this.mTextViewScalePercent = (TextView) findViewById(C1630R.id.text_view_scale);
        ((HorizontalProgressWheelView) findViewById(C1630R.id.scale_scroll_wheel)).setScrollingListener(new C164018());
        ((HorizontalProgressWheelView) findViewById(C1630R.id.scale_scroll_wheel)).setMiddleLineColor(this.mActiveWidgetColor);
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$18 */
    class C164018 implements HorizontalProgressWheelView.ScrollingListener {
        C164018() {
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
        public void onScroll(float delta, float totalDistance) {
            if (delta > 0.0f) {
                UCropActivity.this.mGestureCropImageView.zoomInImage(UCropActivity.this.mGestureCropImageView.getCurrentScale() + (((UCropActivity.this.mGestureCropImageView.getMaxScale() - UCropActivity.this.mGestureCropImageView.getMinScale()) / 15000.0f) * delta));
            } else {
                UCropActivity.this.mGestureCropImageView.zoomOutImage(UCropActivity.this.mGestureCropImageView.getCurrentScale() + (((UCropActivity.this.mGestureCropImageView.getMaxScale() - UCropActivity.this.mGestureCropImageView.getMinScale()) / 15000.0f) * delta));
            }
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
        public void onScrollEnd() {
            UCropActivity.this.mGestureCropImageView.setImageToWrapCropBounds();
        }

        @Override // com.yalantis.ucrop.view.widget.HorizontalProgressWheelView.ScrollingListener
        public void onScrollStart() {
            UCropActivity.this.mGestureCropImageView.cancelAllAnimations();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAngleText(float angle) {
        if (this.mTextViewRotateAngle != null) {
            this.mTextViewRotateAngle.setText(String.format(Locale.getDefault(), "%.1f°", Float.valueOf(angle)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScaleText(float scale) {
        if (this.mTextViewScalePercent != null) {
            this.mTextViewScalePercent.setText(String.format(Locale.getDefault(), "%d%%", Integer.valueOf((int) (100.0f * scale))));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetRotation() {
        this.mGestureCropImageView.postRotate(-this.mGestureCropImageView.getCurrentAngle());
        this.mGestureCropImageView.setImageToWrapCropBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rotateByAngle(int angle) {
        this.mGestureCropImageView.postRotate(angle);
        this.mGestureCropImageView.setImageToWrapCropBounds();
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$19 */
    class ViewOnClickListenerC164119 implements View.OnClickListener {
        ViewOnClickListenerC164119() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (!v.isSelected()) {
                UCropActivity.this.setWidgetState(v.getId());
            }
        }
    }

    private void setInitialState() {
        if (this.mShowBottomControls) {
            if (this.mWrapperStateAspectRatio.getVisibility() == 0) {
                setWidgetState(C1630R.id.state_aspect_ratio);
                return;
            } else {
                setWidgetState(C1630R.id.state_scale);
                return;
            }
        }
        setAllowedGestures(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setWidgetState(@IdRes int stateViewId) {
        if (this.mShowBottomControls) {
            this.mWrapperStateAspectRatio.setSelected(stateViewId == C1630R.id.state_aspect_ratio);
            this.mWrapperStateRotate.setSelected(stateViewId == C1630R.id.state_rotate);
            this.mWrapperStateScale.setSelected(stateViewId == C1630R.id.state_scale);
            this.mLayoutAspectRatio.setVisibility(stateViewId == C1630R.id.state_aspect_ratio ? 0 : 8);
            this.mLayoutRotate.setVisibility(stateViewId == C1630R.id.state_rotate ? 0 : 8);
            this.mLayoutScale.setVisibility(stateViewId == C1630R.id.state_scale ? 0 : 8);
            TextView image_view_state_aspect_ratio_textview1 = (TextView) findViewById(C1630R.id.image_view_state_aspect_ratio_textview1);
            TextView image_view_state_aspect_ratio_textview2 = (TextView) findViewById(C1630R.id.image_view_state_aspect_ratio_textview2);
            if (stateViewId == C1630R.id.state_scale) {
                setAllowedGestures(0);
                return;
            }
            if (stateViewId == C1630R.id.state_rotate) {
                image_view_state_aspect_ratio_textview1.setTextColor(getResources().getColor(C1630R.color.ucrop_color_c55));
                image_view_state_aspect_ratio_textview2.setTextColor(getResources().getColor(C1630R.color.ucrop_color_black55));
                findViewById(C1630R.id.ucrop_controls_wrapper_reset_rotate).setVisibility(0);
                findViewById(C1630R.id.ucrop_controls_horizontal_scroll_view).setVisibility(8);
                setAllowedGestures(1);
                return;
            }
            image_view_state_aspect_ratio_textview1.setTextColor(getResources().getColor(C1630R.color.ucrop_color_black55));
            image_view_state_aspect_ratio_textview2.setTextColor(getResources().getColor(C1630R.color.ucrop_color_c55));
            findViewById(C1630R.id.ucrop_controls_wrapper_reset_rotate).setVisibility(8);
            findViewById(C1630R.id.ucrop_controls_horizontal_scroll_view).setVisibility(0);
            setAllowedGestures(2);
        }
    }

    private void setAllowedGestures(int tab) {
        this.mGestureCropImageView.setScaleEnabled(this.mAllowedGestures[tab] == 3 || this.mAllowedGestures[tab] == 1);
        this.mGestureCropImageView.setRotateEnabled(this.mAllowedGestures[tab] == 3 || this.mAllowedGestures[tab] == 2);
    }

    private void addBlockingView() {
        if (this.mBlockingView == null) {
            this.mBlockingView = new View(this);
            RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(-1, -1);
            lp.addRule(3, C1630R.id.toolbar);
            this.mBlockingView.setLayoutParams(lp);
            this.mBlockingView.setClickable(true);
        }
        ((RelativeLayout) findViewById(C1630R.id.ucrop_photobox)).addView(this.mBlockingView);
    }

    protected void cropAndSaveImage() {
        this.mBlockingView.setClickable(true);
        this.mShowLoader = true;
        supportInvalidateOptionsMenu();
        this.mGestureCropImageView.cropAndSaveImage(this.mCompressFormat, this.mCompressQuality, new C164320());
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.UCropActivity$20 */
    class C164320 implements BitmapCropCallback {
        C164320() {
        }

        @Override // com.yalantis.ucrop.callback.BitmapCropCallback
        public void onBitmapCropped(@NonNull Uri resultUri, int offsetX, int offsetY, int imageWidth, int imageHeight) {
            UCropActivity.this.setResultUri(resultUri, UCropActivity.this.mGestureCropImageView.getTargetAspectRatio(), offsetX, offsetY, imageWidth, imageHeight);
            UCropActivity.this.finish();
        }

        @Override // com.yalantis.ucrop.callback.BitmapCropCallback
        public void onCropFailure(@NonNull Throwable t) {
            UCropActivity.this.setResultError(t);
            UCropActivity.this.finish();
        }
    }

    protected void setResultUri(Uri uri, float resultAspectRatio, int offsetX, int offsetY, int imageWidth, int imageHeight) {
        setResult(-1, new Intent().putExtra("com.yalantis.ucrop.OutputUri", uri).putExtra("com.yalantis.ucrop.CropAspectRatio", resultAspectRatio).putExtra("com.yalantis.ucrop.ImageWidth", imageWidth).putExtra("com.yalantis.ucrop.ImageHeight", imageHeight).putExtra("com.yalantis.ucrop.OffsetX", offsetX).putExtra("com.yalantis.ucrop.OffsetY", offsetY));
    }

    protected void setResultError(Throwable throwable) {
        setResult(96, new Intent().putExtra("com.yalantis.ucrop.Error", throwable));
    }
}
