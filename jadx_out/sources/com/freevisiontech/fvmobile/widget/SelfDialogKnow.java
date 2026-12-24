package com.freevisiontech.fvmobile.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

/* JADX INFO: loaded from: classes33.dex */
public class SelfDialogKnow extends Dialog {
    private CheckButtonOnclick buttonListener;
    private Button finish;

    public interface CheckButtonOnclick {
        void onClick(View view);
    }

    public SelfDialogKnow(Context context) {
        super(context, 2131427652);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968842);
        initView();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialogKnow$1 */
    class ViewOnClickListenerC11651 implements View.OnClickListener {
        ViewOnClickListenerC11651() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            SelfDialogKnow.this.buttonListener.onClick(v);
        }
    }

    private void initView() {
        this.finish = (Button) findViewById(2131756361);
        this.finish.setOnClickListener(new ViewOnClickListenerC11651());
    }

    public void setButtonOnClick(CheckButtonOnclick buttonListener) {
        this.buttonListener = buttonListener;
    }
}
