package com.freevisiontech.fvmobile.activity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import butterknife.OnClick;
import com.freevisiontech.fvmobile.utility.Util;
import com.vise.log.ViseLog;

/* JADX INFO: loaded from: classes33.dex */
public class FVADActivity extends AppCompatActivity {

    @Bind({2131755560})
    WebView idWebview;

    @Bind({2131755249})
    ImageView imgBack;
    private String mAdUrl;
    private String mTitle;

    @Bind({2131756127})
    TextView tvCenterTitle;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968668);
        getWindow().setFlags(1024, 1024);
        Util.hideBottomUIMenu(this);
        ButterKnife.bind(this);
        this.mTitle = getIntent().getStringExtra("adTitle");
        this.mAdUrl = getIntent().getStringExtra("adUrl");
        initView();
    }

    private void initView() {
        this.imgBack.setVisibility(0);
        this.tvCenterTitle.setVisibility(0);
        this.tvCenterTitle.setText(this.mTitle);
        this.idWebview.loadUrl(this.mAdUrl);
        ViseLog.m1222e("AdTest--mAdUrl--" + this.mAdUrl + "--mTitle--" + this.mTitle);
        WebSettings webSettings = this.idWebview.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDisplayZoomControls(false);
        this.idWebview.setWebViewClient(new WebClient());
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
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
    }

    @OnClick({2131755249})
    public void onViewClicked() {
        Intent intent = new Intent(this, (Class<?>) FVHomeActivity.class);
        startActivity(intent);
        finish();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(this, (Class<?>) FVHomeActivity.class);
        startActivity(intent);
        finish();
    }
}
