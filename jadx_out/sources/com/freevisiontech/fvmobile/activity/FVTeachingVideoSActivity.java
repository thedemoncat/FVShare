package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.utility.Util;

/* JADX INFO: loaded from: classes33.dex */
public class FVTeachingVideoSActivity extends Activity {

    @Bind({2131755249})
    ImageView imgBack;

    @Bind({2131756129})
    ImageView imgRight;
    boolean loadError = false;
    private WebView mWebView;

    @Bind({2131756127})
    TextView tvCenterTitle;

    @Bind({2131756128})
    TextView tvRight;
    private String type;

    public static Intent creatIntent(Context context, String i) {
        Intent intent = new Intent(context, (Class<?>) FVTeachingVideoSActivity.class);
        intent.putExtra("type", i);
        return intent;
    }

    private void parseIntent() {
        Intent intent = getIntent();
        this.type = intent.getStringExtra("type");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968668);
        ButterKnife.bind(this);
        parseIntent();
        initTitle();
        this.mWebView = (WebView) findViewById(2131755560);
        WebSettings webSettings = this.mWebView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setAllowFileAccess(true);
        webSettings.setDisplayZoomControls(false);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setPluginState(WebSettings.PluginState.ON);
        if (Build.VERSION.SDK_INT >= 21) {
            webSettings.setMixedContentMode(0);
        }
        if (Util.isZh(this)) {
            if (Util.isZhFanTi(this)) {
                this.mWebView.loadUrl("http://www.freevisiontech.com/oss/help/SelectModelFanti.html");
            } else {
                this.mWebView.loadUrl("http://www.freevisiontech.com/oss/help/SelectModel.html");
            }
        } else {
            this.mWebView.loadUrl("http://www.freevisiontech.com/oss/help/SelectModelEnglish.html");
        }
        this.tvCenterTitle.setText("VILTA_MOBILE\u3000" + getResources().getString(2131296753));
        this.mWebView.setWebViewClient(new WebClient());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVTeachingVideoSActivity$1 */
    class ViewOnClickListenerC06301 implements View.OnClickListener {
        ViewOnClickListenerC06301() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVTeachingVideoSActivity.this.finish();
        }
    }

    private void initTitle() {
        this.imgBack.setVisibility(0);
        this.imgBack.setOnClickListener(new ViewOnClickListenerC06301());
        this.tvCenterTitle.setVisibility(0);
        this.tvRight.setVisibility(8);
        this.imgRight.setVisibility(8);
    }

    public class WebClient extends WebViewClient {
        public WebClient() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            if (FVTeachingVideoSActivity.this.loadError) {
                FVTeachingVideoSActivity.this.mWebView.loadUrl("http://www.freevisiontech.com/oss/help/error.html");
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int errorCode, String description, String failingUrl) {
            super.onReceivedError(view, errorCode, description, failingUrl);
            FVTeachingVideoSActivity.this.loadError = true;
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
    }
}
