package com.freevisiontech.fvmobile.bean;

/* JADX INFO: loaded from: classes33.dex */
public class TeachingVideo {
    private String videoContent;
    private String videoTitle;

    public TeachingVideo(String videoTitle, String videoContent) {
        this.videoTitle = videoTitle;
        this.videoContent = videoContent;
    }

    public String getVideoTitle() {
        return this.videoTitle;
    }

    public void setVideoTitle(String videoTitle) {
        this.videoTitle = videoTitle;
    }

    public String getVideoContent() {
        return this.videoContent;
    }

    public void setVideoContent(String videoContent) {
        this.videoContent = videoContent;
    }
}
