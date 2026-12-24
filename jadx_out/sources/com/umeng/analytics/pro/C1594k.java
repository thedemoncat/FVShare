package com.umeng.analytics.pro;

import java.io.Serializable;

/* JADX INFO: renamed from: com.umeng.analytics.pro.k */
/* JADX INFO: compiled from: UMCCSystemBuffer.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1594k implements Serializable {

    /* JADX INFO: renamed from: a */
    private static final long f923a = 1;

    /* JADX INFO: renamed from: b */
    private String f924b;

    /* JADX INFO: renamed from: c */
    private long f925c;

    /* JADX INFO: renamed from: d */
    private long f926d;

    /* JADX INFO: renamed from: e */
    private String f927e;

    private C1594k() {
        this.f924b = null;
        this.f925c = 0L;
        this.f926d = 0L;
        this.f927e = null;
    }

    public C1594k(String str, long j, long j2) {
        this(str, j, j2, null);
    }

    public C1594k(String str, long j, long j2, String str2) {
        this.f924b = null;
        this.f925c = 0L;
        this.f926d = 0L;
        this.f927e = null;
        this.f924b = str;
        this.f925c = j;
        this.f926d = j2;
        this.f927e = str2;
    }

    /* JADX INFO: renamed from: a */
    public C1594k m1066a() {
        this.f926d++;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public String m1069b() {
        return this.f927e;
    }

    /* JADX INFO: renamed from: a */
    public void m1068a(String str) {
        this.f927e = str;
    }

    /* JADX INFO: renamed from: c */
    public String m1071c() {
        return this.f924b;
    }

    /* JADX INFO: renamed from: b */
    public void m1070b(String str) {
        this.f924b = str;
    }

    /* JADX INFO: renamed from: d */
    public long m1072d() {
        return this.f925c;
    }

    /* JADX INFO: renamed from: e */
    public long m1073e() {
        return this.f926d;
    }

    /* JADX INFO: renamed from: a */
    public C1594k m1067a(C1594k c1594k) {
        this.f926d = c1594k.m1073e() + this.f926d;
        this.f925c = c1594k.m1072d();
        return this;
    }
}
