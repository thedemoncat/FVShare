package com.googlecode.mp4parser.h264.model;

/* JADX INFO: loaded from: classes16.dex */
public class ChromaFormat {
    public static ChromaFormat MONOCHROME = new ChromaFormat(0, 0, 0);
    public static ChromaFormat YUV_420 = new ChromaFormat(1, 2, 2);
    public static ChromaFormat YUV_422 = new ChromaFormat(2, 2, 1);
    public static ChromaFormat YUV_444 = new ChromaFormat(3, 1, 1);

    /* JADX INFO: renamed from: id */
    private int f138id;
    private int subHeight;
    private int subWidth;

    public ChromaFormat(int id, int subWidth, int subHeight) {
        this.f138id = id;
        this.subWidth = subWidth;
        this.subHeight = subHeight;
    }

    public static ChromaFormat fromId(int id) {
        if (id == MONOCHROME.f138id) {
            return MONOCHROME;
        }
        if (id == YUV_420.f138id) {
            return YUV_420;
        }
        if (id == YUV_422.f138id) {
            return YUV_422;
        }
        if (id == YUV_444.f138id) {
            return YUV_444;
        }
        return null;
    }

    public int getId() {
        return this.f138id;
    }

    public int getSubWidth() {
        return this.subWidth;
    }

    public int getSubHeight() {
        return this.subHeight;
    }

    public String toString() {
        return "ChromaFormat{\nid=" + this.f138id + ",\n subWidth=" + this.subWidth + ",\n subHeight=" + this.subHeight + '}';
    }
}
