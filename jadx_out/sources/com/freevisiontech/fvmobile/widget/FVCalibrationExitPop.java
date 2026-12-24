package com.freevisiontech.fvmobile.widget;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.vise.log.ViseLog;

/* JADX INFO: loaded from: classes33.dex */
public class FVCalibrationExitPop implements TransparentPop.InvokeListener {
    private Button btnSure;
    private Activity content;
    private final TransparentPop mPop;
    private RelativeLayout rlClose;
    private final View view;

    public FVCalibrationExitPop(Activity content) {
        this.content = content;
        this.view = LayoutInflater.from(content).inflate(2130968741, (ViewGroup) new RelativeLayout(content), false);
        this.rlClose = (RelativeLayout) this.view.findViewById(2131755607);
        this.btnSure = (Button) this.view.findViewById(2131756071);
        this.mPop = new TransparentPop(content, this);
        initListener();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCalibrationExitPop$1 */
    class ViewOnClickListenerC09341 implements View.OnClickListener {
        ViewOnClickListenerC09341() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationExitPop.this.ptzConnectedSendMessageOrClose();
        }
    }

    private void initListener() {
        this.btnSure.setOnClickListener(new ViewOnClickListenerC09341());
        this.mPop.setOnDismissListener(new C09352());
        this.rlClose.setOnClickListener(new ViewOnClickListenerC09363());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCalibrationExitPop$2 */
    class C09352 implements PopupWindow.OnDismissListener {
        C09352() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            WindowManager.LayoutParams lp = FVCalibrationExitPop.this.content.getWindow().getAttributes();
            lp.alpha = 1.0f;
            FVCalibrationExitPop.this.content.getWindow().setAttributes(lp);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCalibrationExitPop$3 */
    class ViewOnClickListenerC09363 implements View.OnClickListener {
        ViewOnClickListenerC09363() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCalibrationExitPop.this.dismiss();
        }
    }

    private void sendMessage() {
        BleByteUtil.setPTZParameters((byte) 23, (byte) 6);
        ViseLog.m1222e("发送退出校准");
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ptzConnectedSendMessageOrClose() {
        boolean isConnected = ViseBluetooth.getInstance().isConnected();
        if (isConnected) {
            sendMessage();
        } else if (this.content != null) {
            dismiss();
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
