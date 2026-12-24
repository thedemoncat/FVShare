package com.freevisiontech.fvmobile.utils;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.support.annotation.StyleRes;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class PermissionSystemSettingDialog extends AlertDialog {
    private Button btn_dismiss;
    private Button btn_to_open;
    private Context mContext;
    private TextView text_permission_system_setting;

    public PermissionSystemSettingDialog(Context context) {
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

    public PermissionSystemSettingDialog(Context context, boolean cancelable, DialogInterface.OnCancelListener cancelListener) {
        super(context, cancelable, cancelListener);
        this.mContext = context;
    }

    public PermissionSystemSettingDialog(Context context, @StyleRes int themeResId) {
        super(context, themeResId);
        this.mContext = context;
    }

    private void init() {
        setCancelable(true);
        setCanceledOnTouchOutside(false);
        setContentView(2130968694);
        getWindow().setBackgroundDrawableResource(17170445);
        this.text_permission_system_setting = (TextView) findViewById(2131755605);
        this.text_permission_system_setting.setText(2131296581);
        this.btn_dismiss = (Button) findViewById(2131755606);
        this.btn_to_open = (Button) findViewById(2131755603);
        this.btn_dismiss.setOnClickListener(new ViewOnClickListenerC09251());
        this.btn_to_open.setOnClickListener(new ViewOnClickListenerC09262());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.PermissionSystemSettingDialog$1 */
    class ViewOnClickListenerC09251 implements View.OnClickListener {
        ViewOnClickListenerC09251() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            SPUtil.setParam(PermissionSystemSettingDialog.this.mContext, "permission_system_setting", 107769);
            PermissionSystemSettingDialog.this.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.PermissionSystemSettingDialog$2 */
    class ViewOnClickListenerC09262 implements View.OnClickListener {
        ViewOnClickListenerC09262() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            SPUtil.setParam(PermissionSystemSettingDialog.this.mContext, "permission_system_setting", 107768);
            PermissionSystemSettingDialog.this.dismiss();
            PermissionSystemSettingDialog.this.checkPermissionWrite((Activity) PermissionSystemSettingDialog.this.mContext);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPermissionWrite(Activity activity) {
        if (Build.VERSION.SDK_INT >= 23 && !Settings.System.canWrite(activity)) {
            Uri selfPackageUri = Uri.parse("package:" + activity.getPackageName());
            Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS", selfPackageUri);
            activity.startActivity(intent);
        }
    }
}
