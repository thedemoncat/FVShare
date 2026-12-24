package com.freevisiontech.fvmobile.utils;

/* JADX INFO: loaded from: classes33.dex */
public class BleDeviceBean {
    private String bleName;
    private String ptzType;
    private long time;

    public String getPtzType() {
        return this.ptzType;
    }

    public void setPtzType(String ptzType) {
        this.ptzType = ptzType;
    }

    public long getTime() {
        return this.time;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public String getBleName() {
        return this.bleName;
    }

    public void setBleName(String bleName) {
        this.bleName = bleName;
    }

    public String toString() {
        return "DateBean{time=" + this.time + ", bleName='" + this.bleName + "', ptzTypeName=:" + this.ptzType + "'}";
    }
}
