package com.freevisiontech.fvmobile.widget;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.freevisiontech.fvmobile.utility.Util;

/* JADX INFO: loaded from: classes33.dex */
public class FVPhotoVideoDeleteDialog extends Dialog {
    private CheckButtonOnclick buttonListener;
    private CheckButtonSureOnclick buttonSureListener;
    private Context context;

    public interface CheckButtonOnclick {
        void onClick(View view);
    }

    public interface CheckButtonSureOnclick {
        void onClick(View view);
    }

    public FVPhotoVideoDeleteDialog(Context context) {
        super(context);
        this.context = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        setContentView(2130968687);
        TextView dialog_fvkcf_free_reset = (TextView) findViewById(2131755593);
        TextView dialog_fvkcf_free_sure = (TextView) findViewById(2131755594);
        getWindow().setBackgroundDrawableResource(17170445);
        dialog_fvkcf_free_reset.setOnClickListener(new ViewOnClickListenerC11121());
        dialog_fvkcf_free_sure.setOnClickListener(new ViewOnClickListenerC11132());
        setOnDismissListener(new DialogInterfaceOnDismissListenerC11143());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPhotoVideoDeleteDialog$1 */
    class ViewOnClickListenerC11121 implements View.OnClickListener {
        ViewOnClickListenerC11121() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVPhotoVideoDeleteDialog.this.buttonListener.onClick(v);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPhotoVideoDeleteDialog$2 */
    class ViewOnClickListenerC11132 implements View.OnClickListener {
        ViewOnClickListenerC11132() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVPhotoVideoDeleteDialog.this.buttonSureListener.onClick(v);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPhotoVideoDeleteDialog$3 */
    class DialogInterfaceOnDismissListenerC11143 implements DialogInterface.OnDismissListener {
        DialogInterfaceOnDismissListenerC11143() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            Util.hideBottomUIMenu((Activity) FVPhotoVideoDeleteDialog.this.context);
        }
    }

    public void setButtonOnClick(CheckButtonOnclick buttonListener) {
        this.buttonListener = buttonListener;
    }

    public void setButtonSureOnClick(CheckButtonSureOnclick buttonSureListener) {
        this.buttonSureListener = buttonSureListener;
    }

    public void finish() {
        dismiss();
    }
}
