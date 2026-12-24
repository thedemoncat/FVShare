package com.freevisiontech.fvmobile.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.annotation.NonNull;
import android.support.v4.content.ContextCompat;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.drawable.GlideDrawable;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.GlideDrawableImageViewTarget;
import com.bumptech.glide.request.target.SimpleTarget;
import com.freevisiontech.fvmobile.bean.network.Advertisement;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.FileUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleUpgradeUtil;
import com.freevisiontech.fvmobile.utils.LocalResourceManager;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.github.kayvannj.permission_utils.Func;
import com.github.kayvannj.permission_utils.PermissionUtil;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.umeng.analytics.MobclickAgent;
import java.io.File;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes33.dex */
public class FVSplashActivity extends AppCompatActivity {
    public static final String AD_URL = "http://www.freevisiontech.com/oss//appManagerTool/queryAdvistorByType.jspx";
    public static final String TAG = "FVSplashActivity";

    @Bind({2131755511})
    ImageView adIv;
    private String mAdPath;
    private String mAdTitle;
    private String mAdUrl;
    private Context mContext;
    private PermissionUtil.PermissionRequestObject requestObject;

    @Bind({2131755512})
    TextView skipAdTv;
    private boolean mAdClickable = false;
    private CountDownTimer welcomeDownTimer = new CountDownTimerC06285(1000, 500);
    private CountDownTimer AdDownTimer = new CountDownTimerC06296(4000, 1000);

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968661);
        CameraUtils.setApkIsFromGoogle(true);
        this.mContext = this;
        Util.setPrimaryDarkColor(this);
        MobclickAgent.setCatchUncaughtExceptions(true);
        ButterKnife.bind(this);
        checkPermission();
        BleUpgradeUtil.getInstance().init(this);
        Util.hideBottomUIMenu(this);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$2 */
    class C06252 extends Func {
        C06252() {
        }

        @Override // com.github.kayvannj.permission_utils.Func
        protected void call() {
            FVSplashActivity.this.showdownLoadImg();
            FVSplashActivity.this.downLoadImg();
        }
    }

    private void checkPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            this.requestObject = PermissionUtil.with(this).request("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.CAMERA", "android.permission.RECORD_AUDIO").onAllGranted(new C06252()).onAnyDenied(new C06241()).ask(0);
        } else {
            showdownLoadImg();
            downLoadImg();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$1 */
    class C06241 extends Func {
        C06241() {
        }

        @Override // com.github.kayvannj.permission_utils.Func
        protected void call() {
            AlertDialog.Builder builder = new AlertDialog.Builder(FVSplashActivity.this.mContext);
            builder.setMessage(2131296675).setPositiveButton(2131296632, new AnonymousClass1()).show();
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$1$1, reason: invalid class name */
        class AnonymousClass1 implements DialogInterface.OnClickListener {
            AnonymousClass1() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                System.exit(0);
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (permissions.length > 0) {
            this.requestObject.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    private boolean hasPermission() {
        if (Build.VERSION.SDK_INT >= 23 && ContextCompat.checkSelfPermission(this, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void downLoadImg() {
        OkHttpClient okHttpClient = new OkHttpClient().newBuilder().readTimeout(1000L, TimeUnit.MILLISECONDS).writeTimeout(1000L, TimeUnit.MILLISECONDS).connectTimeout(1000L, TimeUnit.MILLISECONDS).build();
        ((PostRequest) ((PostRequest) ((PostRequest) OkGo.post("http://www.freevisiontech.com/oss//appManagerTool/queryAdvistorByType.jspx").tag(this)).params("advistorType", "8001", new boolean[0])).client(okHttpClient)).execute(new C06263());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$3 */
    class C06263 extends StringCallback {
        C06263() {
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JsonParser jsonParser = new JsonParser();
                String jsonStr = jsonParser.parse(response.body()).getAsString();
                Gson gson = new Gson();
                Advertisement ad = (Advertisement) gson.fromJson(jsonStr, Advertisement.class);
                if (!ad.getCode().equals("1000")) {
                    FVSplashActivity.this.cleanAd();
                    return;
                }
                SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                Date curDate = new Date(System.currentTimeMillis());
                String currentTime = formatter.format(curDate);
                String adVersion = (String) SPUtil.getParam(FVSplashActivity.this.mContext, "advertisement_version", "");
                if (adVersion.compareTo(ad.getVersion()) < 0) {
                    SPUtil.setParam(FVSplashActivity.this.mContext, "advertisement_version", ad.getVersion());
                    File adFile = new File(FVSplashActivity.this.mAdPath);
                    if (adFile.exists()) {
                        adFile.delete();
                    }
                }
                if (currentTime.compareTo(ad.getEndTime()) < 0 || currentTime.compareTo(ad.getStartTime()) > 0) {
                    Glide.with(FVSplashActivity.this.mContext).load(URLDecoder.decode(ad.getUrl(), "UTF-8")).asBitmap().toBytes().into(new AnonymousClass1(ad));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$3$1, reason: invalid class name */
        class AnonymousClass1 extends SimpleTarget<byte[]> {
            final /* synthetic */ Advertisement val$ad;

            AnonymousClass1(Advertisement advertisement) {
                this.val$ad = advertisement;
            }

            @Override // com.bumptech.glide.request.target.Target
            public /* bridge */ /* synthetic */ void onResourceReady(Object obj, GlideAnimation glideAnimation) {
                onResourceReady((byte[]) obj, (GlideAnimation<? super byte[]>) glideAnimation);
            }

            public void onResourceReady(byte[] resource, GlideAnimation<? super byte[]> glideAnimation) {
                String adPath = new BleUpgradeUtil().getFileDir() + "ad/";
                File file = new File(adPath);
                if (!file.exists()) {
                    file.mkdirs();
                }
                String fileName = adPath + "ad.jpg";
                FileUtils.copy(fileName, resource);
                if (this.val$ad.getImageUrl() == null) {
                    SPUtil.setParam(FVSplashActivity.this.mContext, "advertisement_click_image_url", "none");
                    SPUtil.setParam(FVSplashActivity.this.mContext, "advertisement_click_image_title", "none");
                } else {
                    SPUtil.setParam(FVSplashActivity.this.mContext, "advertisement_click_image_url", this.val$ad.getImageUrl());
                    SPUtil.setParam(FVSplashActivity.this.mContext, "advertisement_click_image_title", this.val$ad.getTitle());
                }
            }

            @Override // com.bumptech.glide.request.target.BaseTarget, com.bumptech.glide.request.target.Target
            public void onLoadFailed(Exception e, Drawable errorDrawable) {
            }
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showdownLoadImg() {
        this.mAdUrl = (String) SPUtil.getParam(this.mContext, "advertisement_click_image_url", "");
        this.mAdTitle = (String) SPUtil.getParam(this.mContext, "advertisement_click_image_title", "");
        this.mAdPath = new BleUpgradeUtil().getFileDir() + "ad/ad.jpg";
        File file = new File(this.mAdPath);
        if (file.exists()) {
            Glide.with(this.mContext).load(this.mAdPath).placeholder(2130903384).error(2130903384).diskCacheStrategy(DiskCacheStrategy.NONE).into(new C06274(this.adIv));
        } else {
            this.skipAdTv.setVisibility(4);
            this.welcomeDownTimer.start();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$4 */
    class C06274 extends GlideDrawableImageViewTarget {
        C06274(ImageView x0) {
            super(x0);
        }

        @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget, com.bumptech.glide.request.target.ImageViewTarget, com.bumptech.glide.request.target.Target
        public /* bridge */ /* synthetic */ void onResourceReady(Object obj, GlideAnimation glideAnimation) {
            onResourceReady((GlideDrawable) obj, (GlideAnimation<? super GlideDrawable>) glideAnimation);
        }

        @Override // com.bumptech.glide.request.target.GlideDrawableImageViewTarget
        public void onResourceReady(GlideDrawable resource, GlideAnimation<? super GlideDrawable> animation) {
            super.onResourceReady(resource, animation);
            FVSplashActivity.this.skipAdTv.setVisibility(0);
            FVSplashActivity.this.AdDownTimer.start();
            FVSplashActivity.this.mAdClickable = true;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$5 */
    class CountDownTimerC06285 extends CountDownTimer {
        CountDownTimerC06285(long x0, long x1) {
            super(x0, x1);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            FVSplashActivity.this.enterNextActivity();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVSplashActivity$6 */
    class CountDownTimerC06296 extends CountDownTimer {
        CountDownTimerC06296(long x0, long x1) {
            super(x0, x1);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            if (FVSplashActivity.this.skipAdTv != null) {
                String time = (millisUntilFinished / 1000) + " " + FVSplashActivity.this.getString(2131296289);
                FVSplashActivity.this.skipAdTv.setText(time);
            }
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            FVSplashActivity.this.enterNextActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanAd() {
        String adPath = new BleUpgradeUtil().getFileDir() + "ad/ad.jpg";
        File adFile = new File(adPath);
        if (adFile.exists()) {
            adFile.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enterNextActivity() {
        if (LocalResourceManager.expansionFilesDelivered(this)) {
            Intent intent1 = new Intent(this, (Class<?>) FVHomeActivity.class);
            startActivity(intent1);
        } else {
            Intent intent2 = new Intent(this, (Class<?>) FVDownloadExpansionActivity.class);
            startActivity(intent2);
        }
        finish();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
    }

    @OnClick({2131755511, 2131755512})
    public void onViewClicked(View view) {
        switch (view.getId()) {
            case 2131755511:
                toAdInfo();
                break;
            case 2131755512:
                this.AdDownTimer.cancel();
                enterNextActivity();
                break;
        }
    }

    private void toAdInfo() {
        if (!this.mAdUrl.equals("none") && this.mAdClickable) {
            this.AdDownTimer.cancel();
            Intent intent = new Intent(this.mContext, (Class<?>) FVADActivity.class);
            intent.putExtra("adUrl", this.mAdUrl);
            intent.putExtra("adTitle", this.mAdTitle);
            startActivity(intent);
            finish();
        }
    }
}
