package com.freevisiontech.fvmobile.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.StyleRes;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class OpenBleOrGpsDialog extends AlertDialog {
    private Button btn_ok;
    private Button btn_to_open;
    private Context mContext;
    private TextView open_ble_or_gps_hint;

    public OpenBleOrGpsDialog(Context context) {
        super(context);
        this.mContext = context;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        init();
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    public OpenBleOrGpsDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.mContext = context;
    }

    public OpenBleOrGpsDialog(Context context, @StyleRes int themeResId) {
        super(context, themeResId);
        this.mContext = context;
    }

    private void init() {
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        setContentView(2130968693);
        getWindow().setBackgroundDrawableResource(17170445);
        this.open_ble_or_gps_hint = (TextView) findViewById(2131755602);
        this.open_ble_or_gps_hint.setText(2131296578);
        this.btn_to_open = (Button) findViewById(2131755603);
        this.btn_ok = (Button) findViewById(2131755604);
        this.btn_to_open.setOnClickListener(new ViewOnClickListenerC09231());
        this.btn_ok.setOnClickListener(new ViewOnClickListenerC09242());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.OpenBleOrGpsDialog$1 */
    class ViewOnClickListenerC09231 implements View.OnClickListener {
        ViewOnClickListenerC09231() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            OpenBleOrGpsDialog.this.dismiss();
            Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
            ((Activity) OpenBleOrGpsDialog.this.mContext).startActivityForResult(intent, 0);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.OpenBleOrGpsDialog$2 */
    class ViewOnClickListenerC09242 implements View.OnClickListener {
        ViewOnClickListenerC09242() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            OpenBleOrGpsDialog.this.dismiss();
        }
    }
}
