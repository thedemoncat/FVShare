package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.app.ProgressDialog;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoEditFiveActivity extends Activity implements View.OnClickListener {

    @Bind({2131755421})
    TextView act_edit_buttom_caijian_btCai;

    @Bind({2131755422})
    TextView act_edit_buttom_caijian_btXuan;

    @Bind({2131755420})
    ImageView act_edit_buttom_caijian_dismiss;

    @Bind({2131755410})
    LinearLayout act_edit_buttom_caijian_layout;

    @Bind({2131755411})
    LinearLayout act_edit_buttom_caijian_layout_caijian;

    @Bind({2131755419})
    LinearLayout act_edit_buttom_xuanzhuan_layout;

    @Bind({2131755378})
    ImageView act_photo_edit_imageview;

    @Bind({2131755384})
    TextView act_photo_edit_jiazai;
    private Activity activity;
    private int currentItem;
    private ProgressDialog mProgressDialog;
    private List<String> paths = new ArrayList();
    private String photo_edit_path;
    private List<String> strings;

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968652);
        ButterKnife.bind(this);
        this.activity = this;
        this.act_edit_buttom_caijian_layout.setVisibility(0);
        this.photo_edit_path = getIntent().getStringExtra("photo_edit_path");
        getGlideImage(this.photo_edit_path);
        initview();
    }

    private void getGlideImage(String photo_edit_path) {
        Glide.with(getApplicationContext()).load(photo_edit_path).crossFade().diskCacheStrategy(DiskCacheStrategy.SOURCE).into(new C06401(this.act_photo_edit_imageview));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditFiveActivity$1 */
    class C06401 extends GlideDrawableImageViewTarget {
        C06401(ImageView x0) {
            super(x0);
        }

        @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget, com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.Target
        public void onResourceReady(GlideDrawable resource, GlideAnimation animation) {
            super.onResourceReady(resource, (GlideAnimation<? super GlideDrawable>) animation);
            PhotoEditFiveActivity.this.act_photo_edit_jiazai.setVisibility(8);
        }
    }

    private void initview() {
        this.act_edit_buttom_caijian_dismiss.setOnClickListener(this);
        this.act_edit_buttom_caijian_btXuan.setOnClickListener(this);
        this.act_edit_buttom_caijian_btCai.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755420:
                finish();
                break;
            case 2131755421:
                this.act_edit_buttom_caijian_layout_caijian.setVisibility(0);
                this.act_edit_buttom_xuanzhuan_layout.setVisibility(8);
                break;
            case 2131755422:
                this.act_edit_buttom_xuanzhuan_layout.setVisibility(0);
                this.act_edit_buttom_caijian_layout_caijian.setVisibility(8);
                break;
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
    }

    public void showProgress(String msg) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new ProgressDialog(this.activity);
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
