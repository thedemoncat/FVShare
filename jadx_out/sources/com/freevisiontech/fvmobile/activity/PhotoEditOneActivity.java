package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.filterlib.FVFilterManager;
import com.freevisiontech.filterlib.FilterType;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.PhotoEditUtils;
import com.freevisiontech.imgproclib.FVImageProcessor;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;
import jp.p006co.cyberagent.android.gpuimage.GPUImageFilter;
import jp.p006co.cyberagent.android.gpuimage.GPUImageView;
import jp.p006co.cyberagent.android.gpuimage.sample.GPUImageFilterTools;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoEditOneActivity extends Activity implements View.OnClickListener {

    @Bind({2131755445})
    ImageView act_edit_buttom_lvjing_dismiss;

    @Bind({2131755423})
    LinearLayout act_edit_buttom_lvjing_layout;

    @Bind({2131755446})
    ImageView act_edit_buttom_lvjing_ok;

    @Bind({2131755485})
    LinearLayout act_photo_edit_imageview_linear;

    @Bind({2131755384})
    TextView act_photo_edit_jiazai;

    @Bind({2131755487})
    GPUImageView act_photo_edit_one_imageview;
    private Activity activity;
    private Bitmap bitmap;
    private int currentItem;

    @Bind({2131755490})
    SeekBar edit_lvjing_seekbar;

    @Bind({2131755491})
    TextView edit_lvjing_seekbar_bili;

    @Bind({2131755488})
    RelativeLayout edit_lvjing_seekbar_rl_layout;
    private GPUImageFilter filter;
    private int height;
    private GPUImageFilter mFilter;
    private GPUImageFilterTools.FilterAdjuster mFilterAdjuster;
    private LoadingView mProgressDialog;
    private int okProgress;
    private String photo_edit_path;

    @Bind({2131755425})
    GPUImageView recycle_item_photo_edit_one_image0;

    @Bind({2131755428})
    GPUImageView recycle_item_photo_edit_one_image1;

    @Bind({2131755431})
    GPUImageView recycle_item_photo_edit_one_image2;

    @Bind({2131755434})
    GPUImageView recycle_item_photo_edit_one_image3;

    @Bind({2131755437})
    GPUImageView recycle_item_photo_edit_one_image4;

    @Bind({2131755440})
    GPUImageView recycle_item_photo_edit_one_image5;

    @Bind({2131755443})
    GPUImageView recycle_item_photo_edit_one_image6;

    @Bind({2131755424})
    ImageView recycle_item_photo_edit_one_kuang0;

    @Bind({2131755427})
    ImageView recycle_item_photo_edit_one_kuang1;

    @Bind({2131755430})
    ImageView recycle_item_photo_edit_one_kuang2;

    @Bind({2131755433})
    ImageView recycle_item_photo_edit_one_kuang3;

    @Bind({2131755436})
    ImageView recycle_item_photo_edit_one_kuang4;

    @Bind({2131755439})
    ImageView recycle_item_photo_edit_one_kuang5;

    @Bind({2131755442})
    ImageView recycle_item_photo_edit_one_kuang6;
    private List<String> strings;
    private int width;
    private List<String> paths = new ArrayList();
    private int selectPosition = 0;
    private int pro0 = 0;
    private int pro1 = 0;
    private int pro2 = 0;
    private int pro3 = 0;
    private int pro4 = 0;
    private int pro5 = 0;
    private int pro6 = 0;
    private int pro7 = 0;
    private int pro8 = 0;
    Handler myHandler = new HandlerC06492();

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968654);
        ButterKnife.bind(this);
        this.activity = this;
        this.act_edit_buttom_lvjing_layout.setVisibility(0);
        this.photo_edit_path = getIntent().getStringExtra("photo_edit_path");
        this.edit_lvjing_seekbar_bili.setText("0%");
        this.bitmap = BitmapFactory.decodeFile(this.photo_edit_path);
        this.act_photo_edit_one_imageview.setImage(this.bitmap);
        this.recycle_item_photo_edit_one_image0.setImage(this.bitmap);
        this.recycle_item_photo_edit_one_image1.setImage(this.bitmap);
        this.recycle_item_photo_edit_one_image2.setImage(this.bitmap);
        this.recycle_item_photo_edit_one_image3.setImage(this.bitmap);
        this.recycle_item_photo_edit_one_image4.setImage(this.bitmap);
        this.recycle_item_photo_edit_one_image5.setImage(this.bitmap);
        this.recycle_item_photo_edit_one_image6.setImage(this.bitmap);
        this.recycle_item_photo_edit_one_image0.setFilter(FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.NOFILTER));
        this.recycle_item_photo_edit_one_image1.setFilter(FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.SEPIA));
        this.recycle_item_photo_edit_one_image2.setFilter(FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.GRAYSCALE));
        this.recycle_item_photo_edit_one_image3.setFilter(FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.SKETCH));
        this.recycle_item_photo_edit_one_image4.setFilter(FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.LOOKUP_AMATORKA));
        this.recycle_item_photo_edit_one_image5.setFilter(FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.TONE_CURVE));
        this.recycle_item_photo_edit_one_image6.setFilter(FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.EMBOSS));
        setSeekBar();
        initview();
        setLvJingKuang(0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.photo_edit_path, options);
        int drawableWidth = options.outWidth;
        int drawableHeight = options.outHeight;
        ViewTreeObserver vto1 = this.act_photo_edit_imageview_linear.getViewTreeObserver();
        vto1.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC06481(drawableWidth, drawableHeight));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditOneActivity$1 */
    class ViewTreeObserverOnGlobalLayoutListenerC06481 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int val$drawableHeight;
        final /* synthetic */ int val$drawableWidth;

        ViewTreeObserverOnGlobalLayoutListenerC06481(int i, int i2) {
            this.val$drawableWidth = i;
            this.val$drawableHeight = i2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PhotoEditOneActivity.this.act_photo_edit_imageview_linear.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            PhotoEditOneActivity.this.width = PhotoEditOneActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
            PhotoEditOneActivity.this.height = PhotoEditOneActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
            if (this.val$drawableWidth > this.val$drawableHeight) {
                PhotoEditOneActivity.this.width = PhotoEditOneActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
                PhotoEditOneActivity.this.height = (PhotoEditOneActivity.this.width * this.val$drawableHeight) / this.val$drawableWidth;
                PhotoEditOneActivity.this.sendToHandler(11);
                return;
            }
            PhotoEditOneActivity.this.width = (PhotoEditOneActivity.this.height * this.val$drawableWidth) / this.val$drawableHeight;
            PhotoEditOneActivity.this.height = PhotoEditOneActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
            PhotoEditOneActivity.this.sendToHandler(11);
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditOneActivity$2 */
    class HandlerC06492 extends Handler {
        HandlerC06492() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 11:
                    RelativeLayout.LayoutParams linearParams2 = (RelativeLayout.LayoutParams) PhotoEditOneActivity.this.act_photo_edit_imageview_linear.getLayoutParams();
                    linearParams2.width = PhotoEditOneActivity.this.width;
                    linearParams2.height = PhotoEditOneActivity.this.height;
                    PhotoEditOneActivity.this.act_photo_edit_imageview_linear.setLayoutParams(linearParams2);
                    break;
            }
        }
    }

    private void setLvJingKuang(int i) {
        this.recycle_item_photo_edit_one_kuang0.setVisibility(8);
        this.recycle_item_photo_edit_one_kuang1.setVisibility(8);
        this.recycle_item_photo_edit_one_kuang2.setVisibility(8);
        this.recycle_item_photo_edit_one_kuang3.setVisibility(8);
        this.recycle_item_photo_edit_one_kuang4.setVisibility(8);
        this.recycle_item_photo_edit_one_kuang5.setVisibility(8);
        this.recycle_item_photo_edit_one_kuang6.setVisibility(8);
        switch (i) {
            case 0:
                this.recycle_item_photo_edit_one_kuang0.setVisibility(0);
                this.edit_lvjing_seekbar_rl_layout.setVisibility(8);
                break;
            case 1:
                this.recycle_item_photo_edit_one_kuang1.setVisibility(0);
                this.edit_lvjing_seekbar_rl_layout.setVisibility(0);
                break;
            case 2:
                this.recycle_item_photo_edit_one_kuang2.setVisibility(0);
                this.edit_lvjing_seekbar_rl_layout.setVisibility(8);
                break;
            case 3:
                this.recycle_item_photo_edit_one_kuang3.setVisibility(0);
                this.edit_lvjing_seekbar_rl_layout.setVisibility(8);
                break;
            case 4:
                this.recycle_item_photo_edit_one_kuang4.setVisibility(0);
                this.edit_lvjing_seekbar_rl_layout.setVisibility(8);
                break;
            case 5:
                this.recycle_item_photo_edit_one_kuang5.setVisibility(0);
                this.edit_lvjing_seekbar_rl_layout.setVisibility(8);
                break;
            case 6:
                this.recycle_item_photo_edit_one_kuang6.setVisibility(0);
                this.edit_lvjing_seekbar_rl_layout.setVisibility(0);
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditOneActivity$3 */
    class C06503 implements SeekBar.OnSeekBarChangeListener {
        C06503() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            PhotoEditOneActivity.this.okProgress = progress;
            if (PhotoEditOneActivity.this.selectPosition == 0) {
                PhotoEditOneActivity.this.pro0 = progress;
            } else if (PhotoEditOneActivity.this.selectPosition == 1) {
                PhotoEditOneActivity.this.pro1 = progress;
            } else if (PhotoEditOneActivity.this.selectPosition == 2) {
                PhotoEditOneActivity.this.pro2 = progress;
            } else if (PhotoEditOneActivity.this.selectPosition == 3) {
                PhotoEditOneActivity.this.pro3 = progress;
            } else if (PhotoEditOneActivity.this.selectPosition == 4) {
                PhotoEditOneActivity.this.pro4 = progress;
            } else if (PhotoEditOneActivity.this.selectPosition == 5) {
                PhotoEditOneActivity.this.pro5 = progress;
            } else if (PhotoEditOneActivity.this.selectPosition == 6) {
                PhotoEditOneActivity.this.pro6 = progress;
            } else if (PhotoEditOneActivity.this.selectPosition == 7) {
                PhotoEditOneActivity.this.pro7 = progress;
            } else if (PhotoEditOneActivity.this.selectPosition == 8) {
                PhotoEditOneActivity.this.pro8 = progress;
            }
            if (PhotoEditOneActivity.this.mFilterAdjuster != null) {
                PhotoEditOneActivity.this.mFilterAdjuster.adjust(progress);
                Log.e("-------------", "------------progress----" + progress);
                PhotoEditOneActivity.this.edit_lvjing_seekbar_bili.setText(progress + "%");
            }
            PhotoEditOneActivity.this.act_photo_edit_one_imageview.requestRender();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    private void setSeekBar() {
        this.edit_lvjing_seekbar.setMax(100);
        this.edit_lvjing_seekbar.setOnSeekBarChangeListener(new C06503());
    }

    private void switchFilterTo(GPUImageFilter filter) {
        if (this.mFilter == null || (filter != null && !this.mFilter.getClass().equals(filter.getClass()))) {
            this.mFilter = filter;
            this.act_photo_edit_one_imageview.setFilter(this.mFilter);
            this.mFilterAdjuster = new GPUImageFilterTools.FilterAdjuster(this.mFilter);
        }
    }

    private void initview() {
        this.act_edit_buttom_lvjing_dismiss.setOnClickListener(this);
        this.recycle_item_photo_edit_one_image0.setOnClickListener(this);
        this.recycle_item_photo_edit_one_image1.setOnClickListener(this);
        this.recycle_item_photo_edit_one_image2.setOnClickListener(this);
        this.recycle_item_photo_edit_one_image3.setOnClickListener(this);
        this.recycle_item_photo_edit_one_image4.setOnClickListener(this);
        this.recycle_item_photo_edit_one_image5.setOnClickListener(this);
        this.recycle_item_photo_edit_one_image6.setOnClickListener(this);
        this.act_edit_buttom_lvjing_ok.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755425:
                this.selectPosition = 0;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.NOFILTER);
                switchFilterTo(this.filter);
                if (this.pro0 == 0) {
                    this.edit_lvjing_seekbar.setProgress(50);
                } else {
                    this.edit_lvjing_seekbar.setProgress(this.pro0);
                }
                setLvJingKuang(0);
                break;
            case 2131755428:
                this.selectPosition = 1;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.SEPIA);
                switchFilterTo(this.filter);
                if (this.pro1 == 0) {
                    this.edit_lvjing_seekbar.setProgress(50);
                } else {
                    this.edit_lvjing_seekbar.setProgress(this.pro1);
                }
                setLvJingKuang(1);
                break;
            case 2131755431:
                this.selectPosition = 2;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.GRAYSCALE);
                switchFilterTo(this.filter);
                if (this.pro2 == 0) {
                    this.edit_lvjing_seekbar.setProgress(50);
                } else {
                    this.edit_lvjing_seekbar.setProgress(this.pro2);
                }
                setLvJingKuang(2);
                break;
            case 2131755434:
                this.selectPosition = 3;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.SKETCH);
                switchFilterTo(this.filter);
                if (this.pro3 == 0) {
                    this.edit_lvjing_seekbar.setProgress(50);
                } else {
                    this.edit_lvjing_seekbar.setProgress(this.pro3);
                }
                setLvJingKuang(3);
                break;
            case 2131755437:
                this.selectPosition = 4;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.LOOKUP_AMATORKA);
                switchFilterTo(this.filter);
                if (this.pro4 == 0) {
                    this.edit_lvjing_seekbar.setProgress(50);
                } else {
                    this.edit_lvjing_seekbar.setProgress(this.pro4);
                }
                setLvJingKuang(4);
                break;
            case 2131755440:
                this.selectPosition = 5;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.TONE_CURVE);
                switchFilterTo(this.filter);
                if (this.pro5 == 0) {
                    this.edit_lvjing_seekbar.setProgress(50);
                } else {
                    this.edit_lvjing_seekbar.setProgress(this.pro5);
                }
                setLvJingKuang(5);
                break;
            case 2131755443:
                this.selectPosition = 6;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.EMBOSS);
                switchFilterTo(this.filter);
                if (this.pro6 == 0) {
                    this.edit_lvjing_seekbar.setProgress(50);
                } else {
                    this.edit_lvjing_seekbar.setProgress(this.pro6);
                }
                setLvJingKuang(6);
                break;
            case 2131755445:
                finish();
                break;
            case 2131755446:
                showProgress(getString(2131296589));
                if (this.selectPosition == 0) {
                    finish();
                } else {
                    Bitmap bitmapNew = getSelectFilterBitmap(this.selectPosition);
                    String pathOne = PhotoEditUtils.saveBitmapToDrawable(bitmapNew);
                    Intent intent = new Intent();
                    intent.putExtra("paint_path", pathOne);
                    setResult(-1, intent);
                    finish();
                }
                break;
        }
    }

    private void setPositionZero() {
        this.selectPosition = 0;
        this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.NOFILTER);
        switchFilterTo(this.filter);
        if (this.pro0 == 0) {
        }
    }

    private void setPositionOne() {
        this.selectPosition = 1;
        this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.SEPIA);
        switchFilterTo(this.filter);
        if (this.pro1 == 0) {
            this.edit_lvjing_seekbar.setProgress(50);
        } else {
            this.edit_lvjing_seekbar.setProgress(this.pro1);
        }
    }

    private void setPositionTwo() {
        this.selectPosition = 2;
        this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.GRAYSCALE);
        switchFilterTo(this.filter);
        if (this.pro2 == 0) {
            this.edit_lvjing_seekbar.setProgress(50);
        } else {
            this.edit_lvjing_seekbar.setProgress(this.pro2);
        }
    }

    private Bitmap getSelectFilterBitmap(int selectPosition) {
        Bitmap bitmapNew = this.bitmap;
        switch (selectPosition) {
            case 0:
                Bitmap bitmapNew2 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.NOFILTER);
                return bitmapNew2;
            case 1:
                Bitmap bitmapNew3 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.SEPIA, this.okProgress);
                return bitmapNew3;
            case 2:
                Bitmap bitmapNew4 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.GRAYSCALE);
                return bitmapNew4;
            case 3:
                Bitmap bitmapNew5 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.SKETCH);
                return bitmapNew5;
            case 4:
                Bitmap bitmapNew6 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.LOOKUP_AMATORKA);
                return bitmapNew6;
            case 5:
                Bitmap bitmapNew7 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.TONE_CURVE);
                return bitmapNew7;
            case 6:
                Bitmap bitmapNew8 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.EMBOSS, this.okProgress);
                return bitmapNew8;
            default:
                return bitmapNew;
        }
    }

    public void showProgress(String msg) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new LoadingView(this.activity);
            this.mProgressDialog.setCancelable(true);
            this.mProgressDialog.setCanceledOnTouchOutside(false);
        }
        this.mProgressDialog.setMessage(msg);
        this.mProgressDialog.show();
    }

    public void hideProgress() {
        if (this.mProgressDialog != null) {
            this.mProgressDialog.dismiss();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
        this.myHandler.removeCallbacksAndMessages(null);
        hideProgress();
    }

    @Override // android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }
}
