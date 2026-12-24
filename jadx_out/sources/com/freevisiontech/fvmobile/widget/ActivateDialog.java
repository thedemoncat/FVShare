package com.freevisiontech.fvmobile.widget;

import android.app.AlertDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import com.freevisiontech.fvmobile.bean.network.ActivateVerify;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class ActivateDialog extends AlertDialog implements View.OnClickListener {
    public static final String URL_ACTIVATE_STEP_ONE = "http://app.freevisiontech.com:8080/oss/activation/UserActivationQueryJsonForDB.jspx";
    public static final String URL_ACTIVATE_STEP_TWO = "http://app.freevisiontech.com:8080/oss/activation/ActivationDoneQueryJsonForDB.jspx";
    private static final String URL_AGREEMENT = "http://www.freevisiontech.com/fvprivatepolicy.htm";
    private LoadingView activateProgressDialog;
    ActivateVerify activateVerify;
    private Context context;
    private TextView mAgreementTv;

    public ActivateDialog(Context context) {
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
        setContentView(2130968685);
        findViewById(2131755586).setOnClickListener(this);
        findViewById(2131755583).setOnClickListener(this);
        this.mAgreementTv = (TextView) findViewById(2131755584);
        this.mAgreementTv.setOnClickListener(this);
        getWindow().setBackgroundDrawableResource(17170445);
        SpannableString ss = new SpannableString(this.context.getString(2131296287));
        ss.setSpan(new URLSpanNoUnderline("http://www.freevisiontech.com/fvprivatepolicy.htm"), 0, 14, 33);
        this.mAgreementTv.setText(ss);
        this.mAgreementTv.setMovementMethod(LinkMovementMethod.getInstance());
        this.activateProgressDialog = new LoadingView(this.context);
        this.activateProgressDialog.setCancelable(false);
        this.activateProgressDialog.setCanceledOnTouchOutside(false);
        EventBusUtil.register(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755583:
                startActivate();
                break;
            case 2131755586:
                dismiss();
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    private void receiveEvent(Event event) {
        switch (event.getCode()) {
            case 49:
                if (this.activateVerify != null) {
                    Toast.makeText(this.context, this.context.getString(2131296283), 1).show();
                    dismiss();
                    affirmActivate("10");
                }
                break;
            case 50:
            case 53:
                if (this.activateVerify != null) {
                    Toast.makeText(this.context, this.context.getString(2131296281) + "1101)", 1).show();
                    if (this.activateProgressDialog.isShowing()) {
                        this.activateProgressDialog.dismiss();
                    }
                    affirmActivate("30");
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void affirmActivate(String result) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.post("http://app.freevisiontech.com:8080/oss/activation/ActivationDoneQueryJsonForDB.jspx").tag(this.context)).headers("charset", "UTF-8")).params("activation_id", this.activateVerify.getActivationId(), new boolean[0])).params("results", result, new boolean[0])).execute(new C09281());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.ActivateDialog$1 */
    class C09281 extends StringCallback {
        C09281() {
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            if (ActivateDialog.this.activateProgressDialog.isShowing()) {
                BleByteUtil.getPTZSingleParameters((byte) 26);
                ActivateDialog.this.activateProgressDialog.dismiss();
            }
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
            Toast.makeText(ActivateDialog.this.context, ActivateDialog.this.context.getString(2131296280), 1).show();
            if (ActivateDialog.this.activateProgressDialog.isShowing()) {
                ActivateDialog.this.activateProgressDialog.dismiss();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void startActivate() {
        this.activateProgressDialog.show();
        this.activateProgressDialog.setMessage(this.context.getString(2131296288));
        String ptzSnCode = BlePtzParasConstant.GET_PTZ_SN_CODE;
        int activateStatus = BlePtzParasConstant.GET_PTZ_ACTIVATE_STATUS;
        String ptzMac = (String) SPUtils.get(this.context, "current_ptz_mac", "");
        String phoneType = Build.BRAND + "-" + Build.MODEL;
        String type = "";
        if (CameraUtils.getCurrentPageIndex() == 0) {
            type = "VILTA-M";
        } else if (CameraUtils.getCurrentPageIndex() == 1) {
            type = "VILTA-S / SE";
        }
        if (CameraUtils.getCurrentPageIndex() == 2) {
            type = "VILTA-M Pro";
        }
        if (ptzSnCode != null && !ptzSnCode.equals("") && ptzMac != null && ptzMac != "" && phoneType != null && type != null) {
            ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.post("http://app.freevisiontech.com:8080/oss/activation/UserActivationQueryJsonForDB.jspx").tag(this.context)).headers("charset", "UTF-8")).params("sn_code", ptzSnCode, new boolean[0])).params("mac_address", ptzMac.replace(":", ""), new boolean[0])).params("phone_type", phoneType, new boolean[0])).params("type", type, new boolean[0])).params("activation_by", activateStatus, new boolean[0])).execute(new C09292());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.ActivateDialog$2 */
    class C09292 extends StringCallback {
        C09292() {
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JsonParser jsonParser = new JsonParser();
                String jsonStr = jsonParser.parse(response.body()).getAsString();
                Gson gson = new Gson();
                ActivateDialog.this.activateVerify = (ActivateVerify) gson.fromJson(jsonStr, ActivateVerify.class);
                if (!ActivateDialog.this.activateVerify.getCode().equals("1000")) {
                    if (ActivateDialog.this.activateProgressDialog.isShowing()) {
                        ActivateDialog.this.activateProgressDialog.dismiss();
                    }
                    Toast.makeText(ActivateDialog.this.context, ActivateDialog.this.context.getString(2131296281) + ActivateDialog.this.activateVerify.getCode() + ")", 1).show();
                } else if (ActivateDialog.this.activateVerify != null) {
                    byte[] activateCmd = ActivateDialog.this.formatCmd(ActivateDialog.this.activateVerify);
                    BleByteUtil.setPTZParameters((byte) 58, activateCmd);
                }
            } catch (Exception e) {
                e.printStackTrace();
                if (ActivateDialog.this.activateProgressDialog.isShowing()) {
                    ActivateDialog.this.activateProgressDialog.dismiss();
                }
                Toast.makeText(ActivateDialog.this.context, ActivateDialog.this.context.getString(2131296281) + "1098)", 1).show();
            }
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
            Toast.makeText(ActivateDialog.this.context, ActivateDialog.this.context.getString(2131296281) + "1099)", 1).show();
            if (ActivateDialog.this.activateProgressDialog.isShowing()) {
                ActivateDialog.this.activateProgressDialog.dismiss();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] formatCmd(ActivateVerify activateVerify) {
        byte[] activateCmd = new byte[20];
        activateCmd[0] = 1;
        int sum = 0;
        byte[] randomCmdList = HexUtil.StringToBytes(activateVerify.getRandom());
        byte[] encodeCmdList = HexUtil.StringToBytes(activateVerify.getResult());
        for (int i = 0; i < randomCmdList.length; i++) {
            activateCmd[i + 1] = randomCmdList[i];
            sum = i + 2;
        }
        for (int j = 0; j < encodeCmdList.length; j++) {
            activateCmd[sum + j] = encodeCmdList[j];
        }
        return activateCmd;
    }

    public class URLSpanNoUnderline extends URLSpan {
        public URLSpanNoUnderline(String url) {
            super(url);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            super.updateDrawState(ds);
            ds.setUnderlineText(false);
            ds.bgColor = -1;
            ds.setColor(Color.parseColor("#4ba0ff"));
        }
    }

    @Override // android.app.Dialog
    protected void onStop() {
        super.onStop();
        EventBusUtil.unregister(this);
    }
}
