package com.freevisiontech.fvmobile.activity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v7.app.AppCompatActivity;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.LogUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.LocalResourceManager;
import com.github.barteksc.pdfviewer.PDFView;
import com.github.barteksc.pdfviewer.listener.OnPageChangeListener;
import com.umeng.analytics.MobclickAgent;
import java.io.InputStream;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVHelpActivity extends AppCompatActivity implements View.OnClickListener, OnPageChangeListener {

    @Bind({2131755249})
    ImageView imgBack;

    @Bind({2131756129})
    ImageView imgRight;

    @Bind({2131755279})
    PDFView pdfView;

    @Bind({2131756127})
    TextView tvCenterTitle;

    @Bind({2131755280})
    TextView tvPage;

    @Bind({2131756128})
    TextView tvRight;
    private String mCurrentPtzType = "";
    private Handler handler = new HandlerC05771();

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVHelpActivity$1 */
    class HandlerC05771 extends Handler {
        HandlerC05771() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    FVHelpActivity.this.tvPage.setVisibility(8);
                    break;
            }
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968629);
        ButterKnife.bind(this);
        initTitle();
        initData();
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            CameraUtils.setFrameLayerNumber(27);
            if (!EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().register(this);
            }
        }
    }

    private void initData() {
        String name;
        if (CameraUtils.getCurrentPageIndex() == 0) {
            if (Util.isZh(this)) {
                if (Util.isZhFanTi(this)) {
                    name = "help_fan.pdf";
                } else {
                    name = "help_zh.pdf";
                }
            } else if (Util.isDe(this)) {
                name = "help_de.pdf";
            } else {
                name = "help_en.pdf";
            }
        } else if (CameraUtils.getCurrentPageIndex() == 2) {
            if (Util.isZh(this)) {
                name = "help_zh210.pdf";
            } else {
                name = "help_en210.pdf";
            }
        } else if (Util.isZh(this)) {
            if (Util.isZhFanTi(this)) {
                name = "help_fan300.pdf";
            } else {
                name = "help_zh300.pdf";
            }
        } else if (Util.isHan(this)) {
            name = "help_han300.pdf";
        } else {
            name = "help_en300.pdf";
        }
        InputStream is = LocalResourceManager.getLocalResourceStream(getApplicationContext(), name);
        this.pdfView.fromStream(is).defaultPage(0).enableSwipe(true).onPageChange(this).load();
    }

    private void initTitle() {
        this.imgBack.setVisibility(0);
        this.imgBack.setOnClickListener(this);
        this.tvCenterTitle.setVisibility(0);
        this.tvCenterTitle.setText(getResources().getString(2131296416));
        this.tvRight.setVisibility(8);
        this.imgRight.setVisibility(8);
        this.mCurrentPtzType = getIntent().getStringExtra("help_ptz_type");
        if (CameraUtils.getCurrentPageIndex() == 1) {
            this.tvCenterTitle.setText("VILTA-S / SE\u3000" + getResources().getString(2131296417));
            return;
        }
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (Util.isZh(this)) {
                this.tvCenterTitle.setText("VILTA-M Pro\u3000" + getResources().getString(2131296417));
                return;
            } else {
                this.tvCenterTitle.setText("M Pro\u3000" + getResources().getString(2131296417));
                return;
            }
        }
        this.tvCenterTitle.setText("VILTA-M\u3000" + getResources().getString(2131296417));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() == this.imgBack.getId()) {
            finish();
        }
    }

    @Override // com.github.barteksc.pdfviewer.listener.OnPageChangeListener
    public void onPageChanged(int page, int pageCount) {
        LogUtils.m30v("pdf", "page:" + page + "...pageCount:" + pageCount);
        this.tvPage.setText(page + "/" + (pageCount - 1));
        this.tvPage.setVisibility(0);
        if (this.handler != null) {
            this.handler.removeMessages(1);
            this.handler.sendEmptyMessageDelayed(1, 2000L);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107708:
                if (CameraUtils.getFrameLayerNumber() == 27) {
                }
                break;
            case 107709:
                if (CameraUtils.getFrameLayerNumber() == 27) {
                    finish();
                }
                break;
            case 107710:
                if (CameraUtils.getFrameLayerNumber() == 27) {
                }
                break;
            case 107711:
                if (CameraUtils.getFrameLayerNumber() == 27) {
                }
                break;
            case 107718:
                if (CameraUtils.getFrameLayerNumber() == 27) {
                    finish();
                    CameraUtils.setFrameLayerNumber(0);
                }
                break;
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.handler != null) {
            this.handler.removeCallbacksAndMessages(null);
        }
        ButterKnife.unbind(this);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().unregister(this);
            }
            CameraUtils.setFrameLayerNumber(22);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }
}
