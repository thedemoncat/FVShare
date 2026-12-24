package com.umeng.analytics.social;

/* JADX INFO: renamed from: com.umeng.analytics.social.c */
/* JADX INFO: compiled from: UMResult.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1625c {

    /* JADX INFO: renamed from: a */
    private int f1154a;

    /* JADX INFO: renamed from: b */
    private String f1155b;

    /* JADX INFO: renamed from: c */
    private String f1156c;

    /* JADX INFO: renamed from: d */
    private Exception f1157d;

    public C1625c(int i) {
        this.f1154a = -1;
        this.f1155b = "";
        this.f1156c = "";
        this.f1157d = null;
        this.f1154a = i;
    }

    public C1625c(int i, Exception exc) {
        this.f1154a = -1;
        this.f1155b = "";
        this.f1156c = "";
        this.f1157d = null;
        this.f1154a = i;
        this.f1157d = exc;
    }

    /* JADX INFO: renamed from: a */
    public Exception m1207a() {
        return this.f1157d;
    }

    /* JADX INFO: renamed from: b */
    public int m1210b() {
        return this.f1154a;
    }

    /* JADX INFO: renamed from: a */
    public void m1208a(int i) {
        this.f1154a = i;
    }

    /* JADX INFO: renamed from: c */
    public String m1212c() {
        return this.f1155b;
    }

    /* JADX INFO: renamed from: a */
    public void m1209a(String str) {
        this.f1155b = str;
    }

    /* JADX INFO: renamed from: d */
    public String m1213d() {
        return this.f1156c;
    }

    /* JADX INFO: renamed from: b */
    public void m1211b(String str) {
        this.f1156c = str;
    }

    public String toString() {
        return "status=" + this.f1154a + "\r\nmsg:  " + this.f1155b + "\r\ndata:  " + this.f1156c;
    }
}
