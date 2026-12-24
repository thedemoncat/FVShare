package com.freevisiontech.fvmobile.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.SPUtil;

/* JADX INFO: loaded from: classes33.dex */
public class WirelessChargeSupportDialog extends AlertDialog implements View.OnClickListener {
    private Context context;
    private TextView mMsgTv;
    private Button mNoBtn;
    private int mStep;
    private Button mYesBtn;

    public WirelessChargeSupportDialog(Context context) {
        super(context);
        this.mStep = 0;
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
        setContentView(2130968699);
        getWindow().setBackgroundDrawableResource(17170445);
        this.mMsgTv = (TextView) findViewById(2131755626);
        this.mYesBtn = (Button) findViewById(2131755628);
        this.mNoBtn = (Button) findViewById(2131755627);
        this.mYesBtn.setOnClickListener(this);
        this.mNoBtn.setOnClickListener(this);
    }

    private void confirmClick() {
        if (this.mStep == 0) {
            SPUtil.setParam(this.context, "save_storage_path", 1);
            this.mMsgTv.setText(this.context.getString(2131296434));
            this.mStep++;
        } else if (this.mStep == 1) {
            BleByteUtil.setPTZParameters((byte) 24, (byte) 1);
            dismiss();
        }
    }

    private void cancelClick() {
        if (this.mStep == 0) {
            SPUtil.setParam(this.context, "save_storage_path", 2);
            BleByteUtil.setPTZParameters((byte) 24, (byte) 0);
        } else if (this.mStep == 1) {
            BleByteUtil.setPTZParameters((byte) 24, (byte) 0);
        }
        dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755627:
                cancelClick();
                break;
            case 2131755628:
                confirmClick();
                break;
        }
    }
}
