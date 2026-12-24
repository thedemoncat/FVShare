package com.freevisiontech.fvmobile.utils;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class LoadingView extends AlertDialog {
    private Animation animation;
    private ImageView iv_loading;
    private TextView tv_load_dialog;

    public LoadingView(Context context) {
        super(context);
    }

    public LoadingView(Context context, int theme) {
        super(context, theme);
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        init(getContext());
    }

    private void init(Context context) {
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        setContentView(2130968790);
        getWindow().setBackgroundDrawableResource(17170445);
        this.iv_loading = (ImageView) findViewById(2131756218);
        this.tv_load_dialog = (TextView) findViewById(2131756219);
        this.animation = AnimationUtils.loadAnimation(getContext(), 2131034134);
        this.animation.setFillAfter(true);
    }

    @Override // android.app.AlertDialog
    public void setMessage(CharSequence message) {
        if (this.tv_load_dialog != null) {
            this.tv_load_dialog.setText(message);
        }
    }

    @Override // android.app.Dialog
    protected void onStart() {
        super.onStart();
        if (this.animation != null) {
            this.iv_loading.startAnimation(this.animation);
        }
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        this.iv_loading.clearAnimation();
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }
}
