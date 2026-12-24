package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Intent;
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
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.widget.mosaic.MosaicView;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoEditFourActivity extends Activity implements View.OnClickListener {

    @Bind({2131755463})
    ImageView act_edit_buttom_masaike_dismiss;

    @Bind({2131755447})
    LinearLayout act_edit_buttom_masaike_layout;

    @Bind({2131755464})
    ImageView act_edit_buttom_masaike_ok;

    @Bind({2131755485})
    LinearLayout act_photo_edit_imageview_linear;

    @Bind({2131755384})
    TextView act_photo_edit_jiazai;
    private Activity activity;
    private int currentItem;
    private int height;
    private int height1;

    @Bind({2131755455})
    LinearLayout id_edit_buttom_masaike_linear_mosaic1;

    @Bind({2131755457})
    LinearLayout id_edit_buttom_masaike_linear_mosaic2;

    @Bind({2131755459})
    LinearLayout id_edit_buttom_masaike_linear_mosaic3;

    @Bind({2131755461})
    LinearLayout id_edit_buttom_masaike_linear_mosaic4;

    @Bind({2131755456})
    ImageView id_edit_buttom_masaike_mosaic1;

    @Bind({2131755458})
    ImageView id_edit_buttom_masaike_mosaic2;

    @Bind({2131755460})
    ImageView id_edit_buttom_masaike_mosaic3;

    @Bind({2131755462})
    ImageView id_edit_buttom_masaike_mosaic4;
    private LoadingView mProgressDialog;
    private MosaicView mosaicView;
    private String photo_edit_path;
    private List<String> strings;
    private int width;
    private List<String> paths = new ArrayList();
    Handler myHandler = new HandlerC06433();

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968653);
        ButterKnife.bind(this);
        this.activity = this;
        this.act_edit_buttom_masaike_layout.setVisibility(0);
        this.photo_edit_path = getIntent().getStringExtra("photo_edit_path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.photo_edit_path, options);
        int drawableWidth = options.outWidth;
        int drawableHeight = options.outHeight;
        this.mosaicView = (MosaicView) findViewById(2131755486);
        initview();
        ViewTreeObserver vto2 = this.mosaicView.getViewTreeObserver();
        vto2.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC06411());
        ViewTreeObserver vto1 = this.act_photo_edit_imageview_linear.getViewTreeObserver();
        vto1.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC06422(drawableWidth, drawableHeight));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditFourActivity$1 */
    class ViewTreeObserverOnGlobalLayoutListenerC06411 implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC06411() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PhotoEditFourActivity.this.mosaicView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            PhotoEditFourActivity.this.mosaicView.init(1080, 1080, PhotoEditFourActivity.this.photo_edit_path);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditFourActivity$2 */
    class ViewTreeObserverOnGlobalLayoutListenerC06422 implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ int val$drawableHeight;
        final /* synthetic */ int val$drawableWidth;

        ViewTreeObserverOnGlobalLayoutListenerC06422(int i, int i2) {
            this.val$drawableWidth = i;
            this.val$drawableHeight = i2;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PhotoEditFourActivity.this.act_photo_edit_imageview_linear.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            PhotoEditFourActivity.this.width = PhotoEditFourActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
            PhotoEditFourActivity.this.height = PhotoEditFourActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
            if (this.val$drawableWidth > this.val$drawableHeight) {
                PhotoEditFourActivity.this.width = PhotoEditFourActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
                PhotoEditFourActivity.this.height = (PhotoEditFourActivity.this.width * this.val$drawableHeight) / this.val$drawableWidth;
                PhotoEditFourActivity.this.sendToHandler(11);
                return;
            }
            PhotoEditFourActivity.this.width = (PhotoEditFourActivity.this.height * this.val$drawableWidth) / this.val$drawableHeight;
            PhotoEditFourActivity.this.height = PhotoEditFourActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
            PhotoEditFourActivity.this.sendToHandler(11);
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditFourActivity$3 */
    class HandlerC06433 extends Handler {
        HandlerC06433() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 11:
                    ViewTreeObserver vto2 = PhotoEditFourActivity.this.mosaicView.getViewTreeObserver();
                    vto2.addOnGlobalLayoutListener(new AnonymousClass1());
                    RelativeLayout.LayoutParams linearParams2 = (RelativeLayout.LayoutParams) PhotoEditFourActivity.this.act_photo_edit_imageview_linear.getLayoutParams();
                    linearParams2.width = PhotoEditFourActivity.this.width;
                    linearParams2.height = PhotoEditFourActivity.this.height;
                    PhotoEditFourActivity.this.act_photo_edit_imageview_linear.setLayoutParams(linearParams2);
                    break;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditFourActivity$3$1, reason: invalid class name */
        class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
            AnonymousClass1() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                PhotoEditFourActivity.this.mosaicView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                PhotoEditFourActivity.this.mosaicView.init(PhotoEditFourActivity.this.width, PhotoEditFourActivity.this.height, PhotoEditFourActivity.this.photo_edit_path);
            }
        }
    }

    private void initview() {
        this.act_edit_buttom_masaike_dismiss.setOnClickListener(this);
        this.id_edit_buttom_masaike_linear_mosaic1.setOnClickListener(this);
        this.id_edit_buttom_masaike_linear_mosaic2.setOnClickListener(this);
        this.id_edit_buttom_masaike_linear_mosaic3.setOnClickListener(this);
        this.id_edit_buttom_masaike_linear_mosaic4.setOnClickListener(this);
        this.act_edit_buttom_masaike_ok.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755455:
                showProgress(getString(2131296382));
                new Handler().postDelayed(new RunnableC06444(), 100L);
                break;
            case 2131755457:
                showProgress(getString(2131296382));
                new Handler().postDelayed(new RunnableC06455(), 100L);
                break;
            case 2131755459:
                showProgress(getString(2131296382));
                new Handler().postDelayed(new RunnableC06466(), 100L);
                break;
            case 2131755461:
                showProgress(getString(2131296382));
                new Handler().postDelayed(new RunnableC06477(), 100L);
                break;
            case 2131755463:
                finish();
                break;
            case 2131755464:
                showProgress(getString(2131296589));
                String path = this.mosaicView.setMosaicBitmapPath();
                Intent intent = new Intent();
                intent.putExtra("paint_path", path);
                setResult(-1, intent);
                finish();
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditFourActivity$4 */
    class RunnableC06444 implements Runnable {
        RunnableC06444() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PhotoEditFourActivity.this.mosaicView.mosaicSize(30);
            PhotoEditFourActivity.this.setAllBackgroundColor();
            PhotoEditFourActivity.this.id_edit_buttom_masaike_mosaic1.setBackgroundResource(2130837642);
            PhotoEditFourActivity.this.hideProgress();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditFourActivity$5 */
    class RunnableC06455 implements Runnable {
        RunnableC06455() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PhotoEditFourActivity.this.mosaicView.mosaicSize(50);
            PhotoEditFourActivity.this.setAllBackgroundColor();
            PhotoEditFourActivity.this.id_edit_buttom_masaike_mosaic2.setBackgroundResource(2130837642);
            PhotoEditFourActivity.this.hideProgress();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditFourActivity$6 */
    class RunnableC06466 implements Runnable {
        RunnableC06466() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PhotoEditFourActivity.this.mosaicView.mosaicSize(70);
            PhotoEditFourActivity.this.setAllBackgroundColor();
            PhotoEditFourActivity.this.id_edit_buttom_masaike_mosaic3.setBackgroundResource(2130837642);
            PhotoEditFourActivity.this.hideProgress();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditFourActivity$7 */
    class RunnableC06477 implements Runnable {
        RunnableC06477() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PhotoEditFourActivity.this.mosaicView.mosaicSize(100);
            PhotoEditFourActivity.this.setAllBackgroundColor();
            PhotoEditFourActivity.this.id_edit_buttom_masaike_mosaic4.setBackgroundResource(2130837642);
            PhotoEditFourActivity.this.hideProgress();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllBackgroundColor() {
        this.id_edit_buttom_masaike_mosaic1.setBackgroundResource(2130837643);
        this.id_edit_buttom_masaike_mosaic2.setBackgroundResource(2130837643);
        this.id_edit_buttom_masaike_mosaic3.setBackgroundResource(2130837643);
        this.id_edit_buttom_masaike_mosaic4.setBackgroundResource(2130837643);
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
