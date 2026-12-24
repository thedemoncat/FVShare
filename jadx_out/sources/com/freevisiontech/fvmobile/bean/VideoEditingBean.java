package com.freevisiontech.fvmobile.bean;

/* JADX INFO: loaded from: classes33.dex */
public class VideoEditingBean {
    private double endTime;
    private double startTime;
    private String videoEndPath;
    private String videoStartPath;

    public double getStartTime() {
        return this.startTime;
    }

    public void setStartTime(double startTime) {
        this.startTime = startTime;
    }

    public double getEndTime() {
        return this.endTime;
    }

    public void setEndTime(double endTime) {
        this.endTime = endTime;
    }

    public String getVideoStartPath() {
        return this.videoStartPath;
    }

    public void setVideoStartPath(String videoStartPath) {
        this.videoStartPath = videoStartPath;
    }

    public String getVideoEndPath() {
        return this.videoEndPath;
    }

    public void setVideoEndPath(String videoEndPath) {
        this.videoEndPath = videoEndPath;
    }

    public String toString() {
        return "VideoEditingBean{startTime=" + this.startTime + ", endTime=" + this.endTime + ", videoStartPath='" + this.videoStartPath + "', videoEndPath='" + this.videoEndPath + "'}";
    }
}
