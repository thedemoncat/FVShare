package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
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
public class PhotoEditThreeActivity extends Activity implements View.OnClickListener {

    @Bind({2131755483})
    ImageView act_edit_buttom_tiaojie_dismiss;

    @Bind({2131755479})
    LinearLayout act_edit_buttom_tiaojie_layout;

    @Bind({2131755484})
    ImageView act_edit_buttom_tiaojie_ok;

    @Bind({2131755378})
    GPUImageView act_photo_edit_imageview;

    @Bind({2131755485})
    LinearLayout act_photo_edit_imageview_linear;

    @Bind({2131755384})
    TextView act_photo_edit_jiazai;
    private Activity activity;
    private Bitmap bitmap;
    private int currentItem;

    @Bind({2131755495})
    SeekBar edit_tiaojie_seekbar;

    @Bind({2131755496})
    TextView edit_tiaojie_seekbar_bili;
    private GPUImageFilter filter;
    private int height;

    @Bind({2131755482})
    RadioButton id_edit_buttom_tiaojie_bao;

    @Bind({2131755480})
    RadioButton id_edit_buttom_tiaojie_duibi;

    @Bind({2131755481})
    RadioButton id_edit_buttom_tiaojie_liang;
    private GPUImageFilter mFilter;
    private GPUImageFilterTools.FilterAdjuster mFilterAdjuster;
    private LoadingView mProgressDialog;
    private int okProgress;
    private String photo_edit_path;
    private List<String> strings;
    private int width;
    private List<String> paths = new ArrayList();
    private int selectPosition = 1;
    private int pro1 = 0;
    private int pro2 = 0;
    private int pro3 = 0;
    Handler myHandler = new HandlerC06572();

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968656);
        ButterKnife.bind(this);
        this.activity = this;
        this.act_edit_buttom_tiaojie_layout.setVisibility(0);
        this.photo_edit_path = getIntent().getStringExtra("photo_edit_path");
        this.edit_tiaojie_seekbar_bili.setText("0%");
        this.bitmap = BitmapFactory.decodeFile(this.photo_edit_path);
        this.act_photo_edit_imageview.setImage(this.bitmap);
        GPUImageFilter filter1 = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.CONTRAST);
        switchFilterTo(filter1);
        setSeekBar();
        initview();
        this.edit_tiaojie_seekbar.setProgress(50);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.photo_edit_path, options);
        int drawableWidth = options.outWidth;
        int drawableHeight = options.outHeight;
        ViewTreeObserver vto1 = this.act_photo_edit_imageview_linear.getViewTreeObserver();
        vto1.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC06561(drawableWidth, drawableHeight));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditThreeActivity$1 */
    class ViewTreeObserverOnGlobalLayoutListenerC06561 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int val$drawableHeight;
        final /* synthetic */ int val$drawableWidth;

        ViewTreeObserverOnGlobalLayoutListenerC06561(int i, int i2) {
            this.val$drawableWidth = i;
            this.val$drawableHeight = i2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PhotoEditThreeActivity.this.act_photo_edit_imageview_linear.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            PhotoEditThreeActivity.this.width = PhotoEditThreeActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
            PhotoEditThreeActivity.this.height = PhotoEditThreeActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
            if (this.val$drawableWidth > this.val$drawableHeight) {
                PhotoEditThreeActivity.this.width = PhotoEditThreeActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
                PhotoEditThreeActivity.this.height = (PhotoEditThreeActivity.this.width * this.val$drawableHeight) / this.val$drawableWidth;
                PhotoEditThreeActivity.this.sendToHandler(11);
                return;
            }
            PhotoEditThreeActivity.this.width = (PhotoEditThreeActivity.this.height * this.val$drawableWidth) / this.val$drawableHeight;
            PhotoEditThreeActivity.this.height = PhotoEditThreeActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
            PhotoEditThreeActivity.this.sendToHandler(11);
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditThreeActivity$2 */
    class HandlerC06572 extends Handler {
        HandlerC06572() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 11:
                    RelativeLayout.LayoutParams linearParams2 = (RelativeLayout.LayoutParams) PhotoEditThreeActivity.this.act_photo_edit_imageview_linear.getLayoutParams();
                    linearParams2.width = PhotoEditThreeActivity.this.width;
                    linearParams2.height = PhotoEditThreeActivity.this.height;
                    PhotoEditThreeActivity.this.act_photo_edit_imageview_linear.setLayoutParams(linearParams2);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditThreeActivity$3 */
    class C06583 implements SeekBar.OnSeekBarChangeListener {
        C06583() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            PhotoEditThreeActivity.this.okProgress = progress;
            if (PhotoEditThreeActivity.this.selectPosition == 1) {
                PhotoEditThreeActivity.this.pro1 = progress;
            } else if (PhotoEditThreeActivity.this.selectPosition == 2) {
                PhotoEditThreeActivity.this.pro2 = progress;
            } else if (PhotoEditThreeActivity.this.selectPosition == 3) {
                PhotoEditThreeActivity.this.pro3 = progress;
            }
            if (PhotoEditThreeActivity.this.mFilterAdjuster != null) {
                PhotoEditThreeActivity.this.mFilterAdjuster.adjust(progress);
                PhotoEditThreeActivity.this.edit_tiaojie_seekbar_bili.setText(progress + "%");
            }
            PhotoEditThreeActivity.this.act_photo_edit_imageview.requestRender();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    private void setSeekBar() {
        this.edit_tiaojie_seekbar.setMax(100);
        this.edit_tiaojie_seekbar.setOnSeekBarChangeListener(new C06583());
    }

    private void initview() {
        this.act_edit_buttom_tiaojie_dismiss.setOnClickListener(this);
        this.id_edit_buttom_tiaojie_duibi.setOnClickListener(this);
        this.id_edit_buttom_tiaojie_liang.setOnClickListener(this);
        this.id_edit_buttom_tiaojie_bao.setOnClickListener(this);
        this.act_edit_buttom_tiaojie_ok.setOnClickListener(this);
    }

    private void switchFilterTo(GPUImageFilter filter) {
        if (this.mFilter == null || (filter != null && !this.mFilter.getClass().equals(filter.getClass()))) {
            this.mFilter = filter;
            this.act_photo_edit_imageview.setFilter(this.mFilter);
            this.mFilterAdjuster = new GPUImageFilterTools.FilterAdjuster(this.mFilter);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755480:
                this.selectPosition = 1;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.CONTRAST);
                switchFilterTo(this.filter);
                if (this.pro1 == 0) {
                    this.edit_tiaojie_seekbar.setProgress(50);
                } else {
                    this.edit_tiaojie_seekbar.setProgress(this.pro1);
                }
                break;
            case 2131755481:
                this.selectPosition = 2;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.EXPOSURE);
                switchFilterTo(this.filter);
                if (this.pro2 == 0) {
                    this.edit_tiaojie_seekbar.setProgress(50);
                } else {
                    this.edit_tiaojie_seekbar.setProgress(this.pro2);
                }
                break;
            case 2131755482:
                this.selectPosition = 3;
                this.filter = FVFilterManager.createGPUImageFilterForType(this.activity, FilterType.SATURATION);
                switchFilterTo(this.filter);
                if (this.pro3 == 0) {
                    this.edit_tiaojie_seekbar.setProgress(50);
                } else {
                    this.edit_tiaojie_seekbar.setProgress(this.pro3);
                }
                break;
            case 2131755483:
                finish();
                break;
            case 2131755484:
                showProgress(getString(2131296589));
                Bitmap bitmapNew = getSelectFilterBitmap(this.selectPosition);
                String pathOne = PhotoEditUtils.saveBitmapToDrawable(bitmapNew);
                Intent intent = new Intent();
                intent.putExtra("paint_path", pathOne);
                setResult(-1, intent);
                finish();
                break;
        }
    }

    private Bitmap getSelectFilterBitmap(int selectPosition) {
        Bitmap bitmapNew = this.bitmap;
        switch (selectPosition) {
            case 1:
                Bitmap bitmapNew2 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.CONTRAST, this.okProgress);
                return bitmapNew2;
            case 2:
                Bitmap bitmapNew3 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.EXPOSURE, this.okProgress);
                return bitmapNew3;
            case 3:
                Bitmap bitmapNew4 = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.SATURATION, this.okProgress);
                return bitmapNew4;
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
