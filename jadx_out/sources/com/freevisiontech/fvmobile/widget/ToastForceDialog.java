package com.freevisiontech.fvmobile.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class ToastForceDialog extends Dialog {
    private TextView bodyTv;
    private Context mContext;
    private TextView titleTv;
    private Button yes;
    private onYesOnclickListener yesOnclickListener;
    private String yesStr;

    public interface onYesOnclickListener {
        void onYesClick();
    }

    public ToastForceDialog(Context context) {
        super(context, 2131427652);
        this.mContext = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968829);
        initView();
        initData();
        initEvent();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.ToastForceDialog$1 */
    class ViewOnClickListenerC11681 implements View.OnClickListener {
        ViewOnClickListenerC11681() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (ToastForceDialog.this.yesOnclickListener != null) {
                ToastForceDialog.this.yesOnclickListener.onYesClick();
            }
        }
    }

    private void initEvent() {
        this.yes.setOnClickListener(new ViewOnClickListenerC11681());
    }

    private void initView() {
        this.yes = (Button) findViewById(2131755601);
        this.titleTv = (TextView) findViewById(2131756297);
        this.bodyTv = (TextView) findViewById(2131755600);
    }

    private void initData() {
    }

    public void setTitleAndBodyText(String strTitle, String strBody) {
        this.titleTv.setText(strTitle);
        this.bodyTv.setText(strBody);
    }

    public void setMessageGravity(int gravity) {
        this.bodyTv.setGravity(gravity);
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) this.bodyTv.getLayoutParams();
        params.setMargins(0, 0, 0, 40);
        this.bodyTv.setLayoutParams(params);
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
