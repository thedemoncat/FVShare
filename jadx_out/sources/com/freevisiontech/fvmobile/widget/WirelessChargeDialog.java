package com.freevisiontech.fvmobile.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;

/* JADX INFO: loaded from: classes33.dex */
public class WirelessChargeDialog extends AlertDialog implements View.OnClickListener {
    private CompoundButton.OnCheckedChangeListener checkedChangeListener;
    private Context context;
    private Button mNoBtn;
    private CheckBox mNotDisplayAgainCb;
    private Button mYesBtn;

    public WirelessChargeDialog(Context context) {
        super(context);
        this.checkedChangeListener = new C11731();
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
        setContentView(2130968698);
        getWindow().setBackgroundDrawableResource(17170445);
        this.mYesBtn = (Button) findViewById(2131755621);
        this.mNoBtn = (Button) findViewById(2131755622);
        this.mYesBtn.setOnClickListener(this);
        this.mNoBtn.setOnClickListener(this);
        this.mNotDisplayAgainCb = (CheckBox) findViewById(2131755620);
        this.mNotDisplayAgainCb.setOnCheckedChangeListener(this.checkedChangeListener);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.WirelessChargeDialog$1 */
    class C11731 implements CompoundButton.OnCheckedChangeListener {
        C11731() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            SPUtils.put(WirelessChargeDialog.this.context, "wireless_charge_dialog_display_again", Boolean.valueOf(isChecked));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755621:
                EventBusUtil.sendEvent(new Event(54));
                break;
            case 2131755622:
                EventBusUtil.sendEvent(new Event(55));
                break;
        }
        dismiss();
    }
}
