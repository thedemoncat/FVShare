package com.freevisiontech.fvmobile.bean;

import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class VideoEditingRangSeekBar {
    private float max;
    private float min;
    private int position;
    private List rangSeekList;

    public int getPosition() {
        return this.position;
    }

    public void setPosition(int position) {
        this.position = position;
    }

    public float getMin() {
        return this.min;
    }

    public void setMin(float min) {
        this.min = min;
    }

    public float getMax() {
        return this.max;
    }

    public void setMax(float max) {
        this.max = max;
    }

    public List getRangSeekList() {
        return this.rangSeekList;
    }

    public void setRangSeekList(List rangSeekList) {
        this.rangSeekList = rangSeekList;
    }

    public String toString() {
        return "VideoEditingRangSeekBar{position=" + this.position + ", min=" + this.min + ", max=" + this.max + ", rangSeekList=" + this.rangSeekList + '}';
    }
}
