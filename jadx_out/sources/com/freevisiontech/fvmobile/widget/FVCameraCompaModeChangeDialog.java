package com.freevisiontech.fvmobile.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class FVCameraCompaModeChangeDialog extends Dialog {
    private CheckButtonOnclick buttonListener;
    private CheckButtonSureOnclick buttonSureListener;
    private Context context;
    private RelativeLayout mLayout;

    public interface CheckButtonOnclick {
        void onClick(View view);
    }

    public interface CheckButtonSureOnclick {
        void onClick(View view);
    }

    public FVCameraCompaModeChangeDialog(Context context) {
        super(context, 2131427652);
        this.context = context;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968688);
        TextView dialog_fvkcf_free_reset = (TextView) findViewById(2131755593);
        TextView dialog_fvkcf_free_sure = (TextView) findViewById(2131755594);
        dialog_fvkcf_free_reset.setOnClickListener(new ViewOnClickListenerC09401());
        dialog_fvkcf_free_sure.setOnClickListener(new ViewOnClickListenerC09412());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraCompaModeChangeDialog$1 */
    class ViewOnClickListenerC09401 implements View.OnClickListener {
        ViewOnClickListenerC09401() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCameraCompaModeChangeDialog.this.buttonListener.onClick(v);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraCompaModeChangeDialog$2 */
    class ViewOnClickListenerC09412 implements View.OnClickListener {
        ViewOnClickListenerC09412() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVCameraCompaModeChangeDialog.this.buttonSureListener.onClick(v);
        }
    }

    public void setButtonOnClick(CheckButtonOnclick buttonListener) {
        this.buttonListener = buttonListener;
    }

    public void setButtonSureOnClick(CheckButtonSureOnclick buttonSureListener) {
        this.buttonSureListener = buttonSureListener;
    }

    public void setDialogCancleable(boolean cancleable) {
        setCancelable(cancleable);
    }

    public void setDialogOutsideCancleable(boolean outsideCancleable) {
        setCanceledOnTouchOutside(outsideCancleable);
    }
}
