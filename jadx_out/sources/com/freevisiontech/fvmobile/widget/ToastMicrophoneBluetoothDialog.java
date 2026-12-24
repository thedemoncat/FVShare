package com.freevisiontech.fvmobile.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class ToastMicrophoneBluetoothDialog extends Dialog {
    private TextView bodyTv;
    private Context mContext;
    private Button yes;
    private onYesOnclickListener yesOnclickListener;
    private String yesStr;

    public interface onYesOnclickListener {
        void onYesClick();
    }

    public ToastMicrophoneBluetoothDialog(Context context) {
        super(context, 2131427652);
        this.mContext = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968692);
        initView();
        initData();
        initEvent();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.ToastMicrophoneBluetoothDialog$1 */
    class ViewOnClickListenerC11691 implements View.OnClickListener {
        ViewOnClickListenerC11691() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (ToastMicrophoneBluetoothDialog.this.yesOnclickListener != null) {
                ToastMicrophoneBluetoothDialog.this.yesOnclickListener.onYesClick();
            }
        }
    }

    private void initEvent() {
        this.yes.setOnClickListener(new ViewOnClickListenerC11691());
    }

    private void initView() {
        this.yes = (Button) findViewById(2131755601);
        this.bodyTv = (TextView) findViewById(2131755600);
    }

    private void initData() {
    }

    public void setTitleAndBodyText(String strTitle, String strBody) {
        this.bodyTv.setText(strBody);
    }

    public void setDialogCancleable(boolean cancleable) {
        setCancelable(cancleable);
    }

    public void setDialogOutsideCancleable(boolean outsideCancleable) {
        setCanceledOnTouchOutside(outsideCancleable);
    }

    public void setYesOnclickListener(onYesOnclickListener onYesOnclickListener2) {
        this.yesOnclickListener = onYesOnclickListener2;
    }
}
