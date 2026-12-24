package com.freevisiontech.fvmobile.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class ToastDialog extends Dialog {
    private int imageView;
    private Context mContext;
    private String messageStr;
    private TextView messageTv;
    private ImageView pictrueIv;
    private Button yes;
    private onYesOnclickListener yesOnclickListener;
    private String yesStr;

    public interface onYesOnclickListener {
        void onYesClick();
    }

    public ToastDialog(Context context) {
        super(context, 2131427652);
        this.mContext = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968828);
        initView();
        initData();
        initEvent();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.ToastDialog$1 */
    class ViewOnClickListenerC11671 implements View.OnClickListener {
        ViewOnClickListenerC11671() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (ToastDialog.this.yesOnclickListener != null) {
                ToastDialog.this.yesOnclickListener.onYesClick();
            }
        }
    }

    private void initEvent() {
        this.yes.setOnClickListener(new ViewOnClickListenerC11671());
    }

    private void initView() {
        this.yes = (Button) findViewById(2131755601);
        this.messageTv = (TextView) findViewById(2131755784);
        this.pictrueIv = (ImageView) findViewById(2131755222);
    }

    private void initData() {
        if (this.messageStr != null) {
            this.messageTv.setText(this.messageStr);
        }
        if (this.yesStr != null) {
            this.yes.setText(this.yesStr);
        } else {
            this.yes.setVisibility(8);
        }
        if (this.imageView != 0) {
            this.pictrueIv.setImageResource(this.imageView);
        }
    }

    public void setMessage(String message) {
        this.messageStr = message;
    }

    public void setImage(int image) {
        this.imageView = image;
    }

    public void setDialogCancleable(boolean cancleable) {
        setCancelable(cancleable);
    }

    public void setDialogOutsideCancleable(boolean outsideCancleable) {
        setCanceledOnTouchOutside(outsideCancleable);
    }

    public void setYesOnclickListener(String str, onYesOnclickListener onYesOnclickListener2) {
        if (str != null) {
            this.yesStr = str;
        }
        this.yesOnclickListener = onYesOnclickListener2;
    }
}
