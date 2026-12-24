package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.PhotoPaintView;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoEditSixActivity extends Activity implements View.OnClickListener {

    @Bind({2131755477})
    ImageView act_edit_buttom_paint_dismiss;

    @Bind({2131755468})
    LinearLayout act_edit_buttom_paint_layout;

    @Bind({2131755478})
    ImageView act_edit_buttom_paint_ok;

    @Bind({2131755476})
    RecyclerView act_edit_buttom_paint_recycler;

    @Bind({2131755378})
    ImageView act_photo_edit_imageview;

    @Bind({2131755485})
    LinearLayout act_photo_edit_imageview_linear;

    @Bind({2131755384})
    TextView act_photo_edit_jiazai;
    private Activity activity;
    private BaseRVAdapter adapterPaint;
    private Context context;
    private int currentItem;

    /* JADX INFO: renamed from: dm */
    private DisplayMetrics f81dm;
    private int height;
    private List listPaint;
    private LoadingView mProgressDialog;

    @Bind({2131755492})
    LinearLayout photo_edit_paint_view_linear;
    private String photo_edit_path;
    private PhotoPaintView photo_view;
    private List<String> strings;
    private int width;
    private List<String> paths = new ArrayList();
    Handler myHandler = new HandlerC06533();
    int pos = 1;

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968655);
        ButterKnife.bind(this);
        this.activity = this;
        this.context = this;
        this.act_edit_buttom_paint_layout.setVisibility(0);
        this.photo_edit_path = getIntent().getStringExtra("photo_edit_path");
        initview();
        this.photo_view = (PhotoPaintView) findViewById(2131755493);
        getRecyclerView();
        Glide.with(this.activity).load(this.photo_edit_path).into(new C06511(this.act_photo_edit_imageview));
        ViewTreeObserver vto2 = this.photo_view.getViewTreeObserver();
        vto2.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC06522());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditSixActivity$1 */
    class C06511 extends GlideDrawableImageViewTarget {
        C06511(ImageView x0) {
            super(x0);
        }

        @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget, com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.Target
        public void onResourceReady(GlideDrawable resource, GlideAnimation animation) {
            super.onResourceReady(resource, (GlideAnimation<? super GlideDrawable>) animation);
            ViewTreeObserver vto1 = PhotoEditSixActivity.this.act_photo_edit_imageview_linear.getViewTreeObserver();
            vto1.addOnGlobalLayoutListener(new AnonymousClass1());
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditSixActivity$1$1, reason: invalid class name */
        class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
            AnonymousClass1() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                PhotoEditSixActivity.this.act_photo_edit_imageview_linear.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                PhotoEditSixActivity.this.width = PhotoEditSixActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
                PhotoEditSixActivity.this.height = PhotoEditSixActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
                Log.e("----------", "-------------kongJianWidth: " + PhotoEditSixActivity.this.width + " kongJianHeight: " + PhotoEditSixActivity.this.height);
                int drawableWidth = PhotoEditSixActivity.this.act_photo_edit_imageview.getDrawable().getBounds().width();
                int drawableHeight = PhotoEditSixActivity.this.act_photo_edit_imageview.getDrawable().getBounds().height();
                Log.e("-------------", "---------------- drawableWidth: " + drawableWidth + " drawableHeight: " + drawableHeight);
                if (drawableWidth > drawableHeight) {
                    PhotoEditSixActivity.this.width = PhotoEditSixActivity.this.act_photo_edit_imageview_linear.getMeasuredWidth();
                    PhotoEditSixActivity.this.height = (PhotoEditSixActivity.this.width * drawableHeight) / drawableWidth;
                    Log.e("--------------", "------------------ widthNew: " + PhotoEditSixActivity.this.width + " heightNew: " + PhotoEditSixActivity.this.height);
                    PhotoEditSixActivity.this.sendToHandler(11);
                    return;
                }
                PhotoEditSixActivity.this.height = PhotoEditSixActivity.this.act_photo_edit_imageview_linear.getMeasuredHeight();
                PhotoEditSixActivity.this.width = (PhotoEditSixActivity.this.height * drawableWidth) / drawableHeight;
                Log.e("--------------", "------------------ widthNew: " + PhotoEditSixActivity.this.width + " heightNew: " + PhotoEditSixActivity.this.height);
                PhotoEditSixActivity.this.sendToHandler(11);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditSixActivity$2 */
    class ViewTreeObserverOnGlobalLayoutListenerC06522 implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC06522() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            PhotoEditSixActivity.this.photo_view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            PhotoEditSixActivity.this.photo_view.setWidthHight(PhotoEditSixActivity.this, 100, 100);
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditSixActivity$3 */
    class HandlerC06533 extends Handler {
        HandlerC06533() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 11:
                    ViewTreeObserver vto2 = PhotoEditSixActivity.this.photo_view.getViewTreeObserver();
                    vto2.addOnGlobalLayoutListener(new AnonymousClass1());
                    RelativeLayout.LayoutParams linearParams2 = (RelativeLayout.LayoutParams) PhotoEditSixActivity.this.photo_edit_paint_view_linear.getLayoutParams();
                    linearParams2.width = PhotoEditSixActivity.this.width;
                    linearParams2.height = PhotoEditSixActivity.this.height;
                    PhotoEditSixActivity.this.photo_edit_paint_view_linear.setLayoutParams(linearParams2);
                    break;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditSixActivity$3$1, reason: invalid class name */
        class AnonymousClass1 implements ViewTreeObserver.OnGlobalLayoutListener {
            AnonymousClass1() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                PhotoEditSixActivity.this.photo_view.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                PhotoEditSixActivity.this.photo_view.setWidthHight(PhotoEditSixActivity.this, PhotoEditSixActivity.this.width + 100, PhotoEditSixActivity.this.height);
            }
        }
    }

    private void getRecyclerView() {
        this.listPaint = new ArrayList();
        this.listPaint.add(-43230);
        this.listPaint.add(-43230);
        this.listPaint.add(-6381922);
        this.listPaint.add(-10011977);
        this.listPaint.add(-11110404);
        this.listPaint.add(-33280);
        this.listPaint.add(-5317);
        this.listPaint.add(-14312668);
        List<String> test = new ArrayList<>();
        for (int i = 1; i < 9; i++) {
            test.add("测试" + i);
        }
        this.act_edit_buttom_paint_recycler.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
        this.adapterPaint = new C06544(this.activity, test);
        this.act_edit_buttom_paint_recycler.setAdapter(this.adapterPaint);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditSixActivity$4 */
    class C06544 extends BaseRVAdapter {
        C06544(Context context, List list) {
            super(context, list);
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968816;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            ImageView paint_color20 = (ImageView) holder.getView(2131756279);
            ImageView paint_color14 = (ImageView) holder.getView(2131756278);
            RelativeLayout paint_color_all = (RelativeLayout) holder.getView(2131756277);
            ImageView paint_xiangpi = (ImageView) holder.getView(2131756276);
            PhotoEditSixActivity.this.setColorBack(paint_color20, position);
            PhotoEditSixActivity.this.setColorBack(paint_color14, position);
            ImageView photo_paint_xiangxia = (ImageView) holder.getView(2131756280);
            photo_paint_xiangxia.setVisibility(8);
            paint_xiangpi.setBackgroundResource(2130903195);
            paint_color20.setVisibility(8);
            if (PhotoEditSixActivity.this.pos == position) {
                paint_color20.setVisibility(0);
                photo_paint_xiangxia.setVisibility(0);
                if (PhotoEditSixActivity.this.pos == 0) {
                    paint_xiangpi.setBackgroundResource(2130903196);
                }
            }
            if (position == 0) {
                paint_xiangpi.setVisibility(0);
                paint_color_all.setVisibility(8);
            } else {
                paint_xiangpi.setVisibility(8);
                paint_color_all.setVisibility(0);
            }
            paint_color14.setOnClickListener(new AnonymousClass1(paint_color20, photo_paint_xiangxia, position));
            paint_xiangpi.setOnClickListener(new AnonymousClass2(paint_xiangpi, position));
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditSixActivity$4$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ ImageView val$paint_color20;
            final /* synthetic */ ImageView val$photo_paint_xiangxia;
            final /* synthetic */ int val$position;

            AnonymousClass1(ImageView imageView, ImageView imageView2, int i) {
                this.val$paint_color20 = imageView;
                this.val$photo_paint_xiangxia = imageView2;
                this.val$position = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.val$paint_color20.setVisibility(0);
                this.val$photo_paint_xiangxia.setVisibility(0);
                PhotoEditSixActivity.this.pos = this.val$position;
                PhotoEditSixActivity.this.photo_view.setPaintColorSize(PhotoEditSixActivity.this.activity, ((Integer) PhotoEditSixActivity.this.listPaint.get(this.val$position)).intValue(), 12);
                PhotoEditSixActivity.this.adapterPaint.notifyDataSetChanged();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditSixActivity$4$2, reason: invalid class name */
        class AnonymousClass2 implements View.OnClickListener {
            final /* synthetic */ ImageView val$paint_xiangpi;
            final /* synthetic */ int val$position;

            AnonymousClass2(ImageView imageView, int i) {
                this.val$paint_xiangpi = imageView;
                this.val$position = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                this.val$paint_xiangpi.setBackgroundResource(2130903196);
                PhotoEditSixActivity.this.pos = this.val$position;
                PhotoEditSixActivity.this.photo_view.setPaintColorSizeCha(PhotoEditSixActivity.this.activity, 30);
                PhotoEditSixActivity.this.adapterPaint.notifyDataSetChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setColorBack(ImageView paint_color20, int position) {
        switch (position) {
            case 0:
                paint_color20.setBackgroundResource(2130837653);
                break;
            case 1:
                paint_color20.setBackgroundResource(2130837653);
                break;
            case 2:
                paint_color20.setBackgroundResource(2130837645);
                break;
            case 3:
                paint_color20.setBackgroundResource(2130837647);
                break;
            case 4:
                paint_color20.setBackgroundResource(2130837649);
                break;
            case 5:
                paint_color20.setBackgroundResource(2130837651);
                break;
            case 6:
                paint_color20.setBackgroundResource(2130837655);
                break;
            case 7:
                paint_color20.setBackgroundResource(2130837657);
                break;
        }
    }

    private void getGlideImage(int currentItem) {
        Glide.with(getApplicationContext()).load(this.paths.get(currentItem)).crossFade().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(new C06555(this.act_photo_edit_imageview));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditSixActivity$5 */
    class C06555 extends GlideDrawableImageViewTarget {
        C06555(ImageView x0) {
            super(x0);
        }

        @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget, com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.Target
        public void onResourceReady(GlideDrawable resource, GlideAnimation animation) {
            super.onResourceReady(resource, (GlideAnimation<? super GlideDrawable>) animation);
            PhotoEditSixActivity.this.act_photo_edit_jiazai.setVisibility(8);
        }
    }

    private void initview() {
        this.act_edit_buttom_paint_dismiss.setOnClickListener(this);
        this.act_edit_buttom_paint_ok.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755477:
                finish();
                break;
            case 2131755478:
                showProgress(getString(2131296379));
                Bitmap bitmap = BitmapFactory.decodeFile(this.photo_edit_path);
                String path = this.photo_view.saveMyBitmap(bitmap);
                Intent intent = new Intent();
                intent.putExtra("paint_path", path);
                setResult(-1, intent);
                finish();
                break;
        }
    }

    public void showProgress(String msg) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new LoadingView(this);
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
