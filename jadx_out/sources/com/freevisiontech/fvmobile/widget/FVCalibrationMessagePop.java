package com.freevisiontech.fvmobile.widget;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.freevisiontech.fvmobile.activity.FVCalibrationActivity4;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationMessagePop implements TransparentPop.InvokeListener {
    private RelativeLayout btnClose;
    private Button btnSure;
    private Activity content;
    private boolean exit;
    private ImageView iconGuide;
    private final TransparentPop mPop;
    private ProgressBar progress;
    private TextView tvDescription;
    private final View view;

    public FVCalibrationMessagePop(Activity content, boolean exit) {
        this.content = content;
        this.exit = exit;
        this.view = LayoutInflater.from(content).inflate(2130968742, (ViewGroup) new RelativeLayout(content), false);
        this.btnClose = (RelativeLayout) this.view.findViewById(2131755607);
        this.iconGuide = (ImageView) this.view.findViewById(2131755269);
        this.progress = (ProgressBar) this.view.findViewById(2131755272);
        this.tvDescription = (TextView) this.view.findViewById(2131755271);
        this.btnSure = (Button) this.view.findViewById(2131756071);
        this.mPop = new TransparentPop(content, this);
        initView();
        initListener();
    }

    private void initView() {
        if (this.exit) {
            this.iconGuide.setVisibility(0);
            this.tvDescription.setText(2131296602);
            this.btnSure.setVisibility(0);
        } else {
            this.progress.setVisibility(0);
            this.tvDescription.setText(2131296597);
            this.btnClose.setVisibility(0);
        }
    }

    private void initListener() {
        this.mPop.setOutsideTouchable(false);
        this.btnClose.setOnClickListener(new ViewOnClickListenerC09371());
        this.btnSure.setOnClickListener(new ViewOnClickListenerC09382());
        this.mPop.setOnDismissListener(new C09393());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCalibrationMessagePop$1 */
    class ViewOnClickListenerC09371 implements View.OnClickListener {
        ViewOnClickListenerC09371() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationMessagePop.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCalibrationMessagePop$2 */
    class ViewOnClickListenerC09382 implements View.OnClickListener {
        ViewOnClickListenerC09382() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationMessagePop.this.gotoActivity();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCalibrationMessagePop$3 */
    class C09393 implements PopupWindow.OnDismissListener {
        C09393() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            WindowManager.LayoutParams lp = FVCalibrationMessagePop.this.content.getWindow().getAttributes();
            lp.alpha = 1.0f;
            FVCalibrationMessagePop.this.content.getWindow().setAttributes(lp);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gotoActivity() {
        if (this.content != null) {
            Intent intent = new Intent(this.content, (Class<?>) FVCalibrationActivity4.class);
            intent.putExtra("success", false);
            this.content.startActivity(intent);
            this.content.overridePendingTransition(2131034150, 2131034151);
            this.content.finish();
        }
    }

    public void dismiss() {
        if (this.mPop != null) {
            this.mPop.dismiss(true);
        }
    }

    public void show(View parent) {
        WindowManager.LayoutParams lp = this.content.getWindow().getAttributes();
        lp.alpha = 0.5f;
        this.content.getWindow().setAttributes(lp);
        if (this.mPop != null) {
            this.mPop.show(parent);
        }
    }

    @Override // com.freevisiontech.fvmobile.widget.TransparentPop.InvokeListener
    public void invokeView(LinearLayout v) {
        v.setGravity(17);
        v.addView(this.view);
    }
}
