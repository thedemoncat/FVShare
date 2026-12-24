package com.freevisiontech.fvmobile.bean.network;

/* JADX INFO: loaded from: classes33.dex */
public class ActivateVerify {
    private String activationId;
    private String code;
    private String random;
    private String result;

    public String getResult() {
        return this.result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getRandom() {
        return this.random;
    }

    public void setRandom(String random) {
        this.random = random;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getActivationId() {
        return this.activationId;
    }

    public void setActivationId(String activationId) {
        this.activationId = activationId;
    }
}
