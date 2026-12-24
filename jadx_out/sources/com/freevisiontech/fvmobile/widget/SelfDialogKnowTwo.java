package com.freevisiontech.fvmobile.widget;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

/* JADX INFO: loaded from: classes33.dex */
public class SelfDialogKnowTwo extends Dialog {
    private CheckButtonOnclick buttonListener;
    private Button finish;

    public interface CheckButtonOnclick {
        void onClick(View view);
    }

    public SelfDialogKnowTwo(Context context) {
        super(context, 2131427652);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968843);
        initView();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialogKnowTwo$1 */
    class ViewOnClickListenerC11661 implements View.OnClickListener {
        ViewOnClickListenerC11661() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            SelfDialogKnowTwo.this.buttonListener.onClick(v);
        }
    }

    private void initView() {
        this.finish = (Button) findViewById(2131756361);
        this.finish.setOnClickListener(new ViewOnClickListenerC11661());
    }

    public void setButtonOnClick(CheckButtonOnclick buttonListener) {
        this.buttonListener = buttonListener;
    }
}
