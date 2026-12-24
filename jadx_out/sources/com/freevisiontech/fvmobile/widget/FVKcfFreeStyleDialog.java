package com.freevisiontech.fvmobile.widget;

import android.content.Context;
import android.os.Build;
import android.support.v7.app.AlertDialog;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class FVKcfFreeStyleDialog extends BaseDialog {
    private CheckButtonOnclick buttonListener;
    private CheckButtonSureOnclick buttonSureListener;
    private Context context;
    private Context mContext;
    private AlertDialog mDialog;

    public interface CheckButtonOnclick {
        void onClick(View view);
    }

    public interface CheckButtonSureOnclick {
        void onClick(View view);
    }

    public FVKcfFreeStyleDialog(Context context) {
        super(context, 2130968689);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC10501());
        this.mContext = context;
        getWindow().setLayout(-1, -1);
        setDialogAttributes(context);
        TextView dialog_fvkcf_free_reset = (TextView) findViewById(2131755593);
        TextView dialog_fvkcf_free_sure = (TextView) findViewById(2131755594);
        dialog_fvkcf_free_reset.setOnClickListener(new ViewOnClickListenerC10512());
        dialog_fvkcf_free_sure.setOnClickListener(new ViewOnClickListenerC10523());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVKcfFreeStyleDialog$1 */
    class ViewOnSystemUiVisibilityChangeListenerC10501 implements View.OnSystemUiVisibilityChangeListener {
        ViewOnSystemUiVisibilityChangeListenerC10501() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int visibility) {
            int uiOptions;
            if (Build.VERSION.SDK_INT >= 19) {
                uiOptions = 1798 | 4096;
            } else {
                uiOptions = 1798 | 1;
            }
            FVKcfFreeStyleDialog.this.getWindow().getDecorView().setSystemUiVisibility(uiOptions);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVKcfFreeStyleDialog$2 */
    class ViewOnClickListenerC10512 implements View.OnClickListener {
        ViewOnClickListenerC10512() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVKcfFreeStyleDialog.this.buttonListener.onClick(v);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVKcfFreeStyleDialog$3 */
    class ViewOnClickListenerC10523 implements View.OnClickListener {
        ViewOnClickListenerC10523() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVKcfFreeStyleDialog.this.buttonSureListener.onClick(v);
        }
    }

    private void setDialogAttributes(Context context) {
        Window dialogWindow = getWindow();
        WindowManager.LayoutParams lp = dialogWindow.getAttributes();
        lp.width = -1;
        lp.height = -1;
        dialogWindow.setGravity(80);
        dialogWindow.setAttributes(lp);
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
