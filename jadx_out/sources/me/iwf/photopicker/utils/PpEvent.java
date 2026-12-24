package me.iwf.photopicker.utils;

/* JADX INFO: loaded from: classes50.dex */
public class PpEvent<T> {
    private int code;
    private T data;

    public PpEvent(int code) {
        this.code = code;
    }

    public PpEvent(int code, T data) {
        this.code = code;
        this.data = data;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
