package com.freevisiontech.fvmobile.bean;

import android.graphics.Rect;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class FVModeSelectEvent<T> {
    private List list;
    private T message;
    private int mode;
    private Rect rect;

    public int getMode() {
        return this.mode;
    }

    public void setMode(int mode) {
        this.mode = mode;
    }

    public T getMessage() {
        return this.message;
    }

    public void setMessage(T message) {
        this.message = message;
    }

    public Rect getRect() {
        return this.rect;
    }

    public void setRect(Rect rect) {
        this.rect = rect;
    }

    public List getList() {
        return this.list;
    }

    public void setList(List list) {
        this.list = list;
    }
}
