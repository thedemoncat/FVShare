package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.LocalResourceManager;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes33.dex */
public class FVWebActivity extends Activity {

    @Bind({2131755249})
    ImageView imgBack;

    @Bind({2131756129})
    ImageView imgRight;
    private WebView mWebView;

    @Bind({2131756127})
    TextView tvCenterTitle;

    @Bind({2131756128})
    TextView tvRight;
    private String type;

    public static Intent creatIntent(Context context, String i) {
        Intent intent = new Intent(context, (Class<?>) FVWebActivity.class);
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
        this.mWebView.getSettings().setDefaultTextEncodingName("UTF-8");
        new File(Environment.getExternalStorageDirectory().toString() + File.separator + "FollowSpeed.html");
        InputStream is = LocalResourceManager.getLocalResourceStream(getApplicationContext(), getHtmlPath());
        String data = null;
        try {
            data = getStringFromInputStream(is);
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (data != null) {
            this.mWebView.loadData(data, "text/html;charset=UTF-8", "utf-8");
        } else {
            this.mWebView.loadData("", "text/html;charset=UTF-8", "utf-8");
        }
        this.mWebView.setWebViewClient(new WebClient());
    }

    private String getHtmlPath() {
        String path;
        if ("1".equals(this.type)) {
            if (Util.isZh(this)) {
                if (Util.isZhFanTi(this)) {
                    path = "DeadZoneFang.html";
                } else {
                    path = "DeadZone.html";
                }
            } else if (Util.isCs(this)) {
                path = "DeadZoneCs.html";
            } else if (Util.isDa(this)) {
                path = "DeadZoneDa.html";
            } else if (Util.isDe(this)) {
                path = "DeadZoneDe.html";
            } else if (Util.isFi(this)) {
                path = "DeadZoneFi.html";
            } else if (Util.isFr(this)) {
                path = "DeadZoneFr.html";
            } else if (Util.isHan(this)) {
                path = "DeadZoneHan.html";
            } else if (Util.isNo(this)) {
                path = "DeadZoneNo.html";
            } else if (Util.isSv(this)) {
                path = "DeadZoneSv.html";
            } else {
                path = "DeadZoneEng.html";
            }
            this.tvCenterTitle.setText(getString(2131296329));
        } else {
            if (Util.isZh(this)) {
                if (Util.isZhFanTi(this)) {
                    path = "FollowSpeedFang.html";
                } else {
                    path = "FollowSpeed.html";
                }
            } else if (Util.isCs(this)) {
                path = "FollowSpeedCs.html";
            } else if (Util.isDa(this)) {
                path = "FollowSpeedDa.html";
            } else if (Util.isDe(this)) {
                path = "FollowSpeedDe.html";
            } else if (Util.isFi(this)) {
                path = "FollowSpeedFi.html";
            } else if (Util.isFr(this)) {
                path = "FollowSpeedFr.html";
            } else if (Util.isHan(this)) {
                path = "FollowSpeedHan.html";
            } else if (Util.isNo(this)) {
                path = "FollowSpeedNo.html";
            } else if (Util.isSv(this)) {
                path = "FollowSpeedSv.html";
            } else {
                path = "FollowSpeedEng.html";
            }
            this.tvCenterTitle.setText(getString(2131296406));
        }
        return path;
    }

    private String getStringFromInputStream(InputStream is) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (true) {
            int len = is.read(buffer);
            if (len == -1) {
                break;
            }
            baos.write(buffer, 0, len);
        }
        is.close();
        String html = baos.toString();
        String charset = "utf-8";
        if (html.contains("gbk") || html.contains("gb2312") || html.contains("GBK") || html.contains("GB2312")) {
            charset = "gbk";
        }
        String html2 = new String(baos.toByteArray(), charset);
        baos.close();
        return html2;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVWebActivity$1 */
    class ViewOnClickListenerC06311 implements View.OnClickListener {
        ViewOnClickListenerC06311() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVWebActivity.this.finish();
        }
    }

    private void initTitle() {
        this.imgBack.setVisibility(0);
        this.imgBack.setOnClickListener(new ViewOnClickListenerC06311());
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
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
    }
}
