package com.p004ny.ijk.upplayer.utils;

/* JADX INFO: loaded from: classes39.dex */
public class UpEvent<T> {
    private int code;
    private T data;

    public UpEvent(int code) {
        this.code = code;
    }

    public UpEvent(int code, T data) {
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
