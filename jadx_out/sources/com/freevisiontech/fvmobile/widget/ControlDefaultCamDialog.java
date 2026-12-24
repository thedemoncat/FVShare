package com.freevisiontech.fvmobile.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.utils.BleByteUtil;

/* JADX INFO: loaded from: classes33.dex */
public class ControlDefaultCamDialog extends AlertDialog implements View.OnClickListener {
    private Context context;
    private Button mCancelBtn;
    private Button mSettringBtn;

    public ControlDefaultCamDialog(Context context) {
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
        setContentView(2130968686);
        getWindow().setBackgroundDrawableResource(17170445);
        this.mCancelBtn = (Button) findViewById(2131755590);
        this.mSettringBtn = (Button) findViewById(2131755591);
        this.mCancelBtn.setOnClickListener(this);
        this.mSettringBtn.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755591:
                if (ViseBluetooth.getInstance().isConnected()) {
                    BleByteUtil.controlDefaultCamSwitch((byte) 87, 1);
                }
                ViseBluetooth.getInstance().disconnect();
                this.context.startActivity(new Intent("android.settings.BLUETOOTH_SETTINGS"));
                break;
        }
        dismiss();
    }
}
