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
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.filterlib.FVFilterManager;
import com.freevisiontech.filterlib.FilterType;
import com.freevisiontech.filterlib.myfilter.GPUImageBeautyFilter;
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
public class PhotoEditTwoActivity extends Activity implements View.OnClickListener {

    @Bind({2131755466})
    ImageView act_edit_buttom_meiyan_dismiss;

    @Bind({2131755465})
    LinearLayout act_edit_buttom_meiyan_layout;

    @Bind({2131755467})
    ImageView act_edit_buttom_meiyan_ok;

    @Bind({2131755378})
    GPUImageView act_photo_edit_imageview;

    @Bind({2131755485})
    LinearLayout act_photo_edit_imageview_linear;

    @Bind({2131755384})
    TextView act_photo_edit_jiazai;
    private Activity activity;
    private Bitmap bitmap;
    private int currentItem;

    @Bind({2131755498})
    SeekBar edit_meiyan_seekbar;

    @Bind({2131755499})
    TextView edit_meiyan_seekbar_bili;
    private int height;
    private GPUImageFilter mFilter;
    private GPUImageFilterTools.FilterAdjuster mFilterAdjuster;
    private LoadingView mProgressDialog;
    private int okProgress;
    private String photo_edit_path;
    private List<String> strings;
    private int width;
    private List<String> paths = new ArrayList();
    Handler myHandler = new HandlerC06602();

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968657);
        ButterKnife.bind(this);
        this.activity = this;
        this.act_edit_buttom_meiyan_layout.setVisibility(0);
        this.photo_edit_path = getIntent().getStringExtra("photo_edit_path");
        this.okProgress = 50;
        this.edit_meiyan_seekbar_bili.setText("50%");
        this.edit_meiyan_seekbar.setProgress(this.okProgress);
        this.bitmap = BitmapFactory.decodeFile(this.photo_edit_path);
        this.act_photo_edit_imageview.setImage(this.bitmap);
        this.mFilter = new GPUImageBeautyFilter(this);
        this.act_photo_edit_imageview.setFilter(this.mFilter);
        this.mFilter = FVFilterManager.adjustGPUImageFilter(this.mFilter, 50);
        setSeekBar();
        initview();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.photo_edit_path, options);
        int drawableWidth = options.outWidth;
        int drawableHeight = options.outHeight;
        ViewTreeObserver vto1 = this.act_photo_edit_imageview_linear.getViewTreeObserver();
        vto1.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC06591(drawableWidth, drawableHeight));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditTwoActivity$1 */
    class ViewTreeObserverOnGlobalLayoutListenerC06591 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int val$drawableHeight;
        final /* synthetic */ int val$drawableWidth;

        ViewTreeObserverOnGlobalLayoutListenerC06591(int i, int i2) {
            this.val$drawableWidth = i;
            this.val$drawableHeight = i2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PhotoEditTwoActivity.this.act_photo_edit_imageview_linear.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            PhotoEditTwoActivity.this.width = PhotoEditTwoActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
            PhotoEditTwoActivity.this.height = PhotoEditTwoActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
            if (this.val$drawableWidth > this.val$drawableHeight) {
                PhotoEditTwoActivity.this.width = PhotoEditTwoActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
                PhotoEditTwoActivity.this.height = (PhotoEditTwoActivity.this.width * this.val$drawableHeight) / this.val$drawableWidth;
                PhotoEditTwoActivity.this.sendToHandler(11);
                return;
            }
            PhotoEditTwoActivity.this.width = (PhotoEditTwoActivity.this.height * this.val$drawableWidth) / this.val$drawableHeight;
            PhotoEditTwoActivity.this.height = PhotoEditTwoActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
            PhotoEditTwoActivity.this.sendToHandler(11);
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditTwoActivity$2 */
    class HandlerC06602 extends Handler {
        HandlerC06602() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 11:
                    RelativeLayout.LayoutParams linearParams2 = (RelativeLayout.LayoutParams) PhotoEditTwoActivity.this.act_photo_edit_imageview_linear.getLayoutParams();
                    linearParams2.width = PhotoEditTwoActivity.this.width;
                    linearParams2.height = PhotoEditTwoActivity.this.height;
                    PhotoEditTwoActivity.this.act_photo_edit_imageview_linear.setLayoutParams(linearParams2);
                    break;
            }
        }
    }

    private void initview() {
        this.act_edit_buttom_meiyan_dismiss.setOnClickListener(this);
        this.act_edit_buttom_meiyan_ok.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditTwoActivity$3 */
    class C06613 implements SeekBar.OnSeekBarChangeListener {
        C06613() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            PhotoEditTwoActivity.this.okProgress = progress;
            if (PhotoEditTwoActivity.this.mFilter != null) {
                PhotoEditTwoActivity.this.mFilter = FVFilterManager.adjustGPUImageFilter(PhotoEditTwoActivity.this.mFilter, progress);
                PhotoEditTwoActivity.this.edit_meiyan_seekbar_bili.setText(progress + "%");
            }
            PhotoEditTwoActivity.this.act_photo_edit_imageview.requestRender();
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    private void setSeekBar() {
        this.edit_meiyan_seekbar.setMax(100);
        this.edit_meiyan_seekbar.setOnSeekBarChangeListener(new C06613());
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
            case 2131755466:
                finish();
                break;
            case 2131755467:
                showProgress(getString(2131296589));
                Bitmap bitmapNew = FVImageProcessor.applyGPUFilter(this.bitmap, this.activity, FilterType.BEAUTY, this.okProgress);
                String pathOne = PhotoEditUtils.saveBitmapToDrawable(bitmapNew);
                Intent intent = new Intent();
                intent.putExtra("paint_path", pathOne);
                setResult(-1, intent);
                finish();
                break;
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
