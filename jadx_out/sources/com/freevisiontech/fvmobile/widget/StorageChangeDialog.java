package com.freevisiontech.fvmobile.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class StorageChangeDialog extends AlertDialog implements View.OnClickListener {
    private Context context;
    private Button mKnownBtn;
    private TextView mMessageTv;

    public StorageChangeDialog(Context context) {
        super(context);
        this.context = context;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        init();
    }

    private void init() {
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setContentView(2130968697);
        getWindow().setBackgroundDrawableResource(17170445);
        this.mMessageTv = (TextView) findViewById(2131755617);
        this.mKnownBtn = (Button) findViewById(2131755618);
        this.mKnownBtn.setOnClickListener(this);
    }

    public void setMessage(String msg) {
        this.mMessageTv.setText(msg);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
        dismiss();
    }
}
