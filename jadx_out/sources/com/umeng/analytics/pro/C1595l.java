package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.umeng.analytics.pro.l */
/* JADX INFO: compiled from: UMCCVerbatimObject.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1595l implements Serializable {

    /* JADX INFO: renamed from: a */
    private static final long f928a = 1;

    /* JADX INFO: renamed from: b */
    private List<String> f929b;

    /* JADX INFO: renamed from: c */
    private String f930c;

    /* JADX INFO: renamed from: d */
    private long f931d;

    /* JADX INFO: renamed from: e */
    private long f932e;

    /* JADX INFO: renamed from: f */
    private String f933f;

    public C1595l(List<String> list, long j, String str, long j2) {
        this.f929b = new ArrayList();
        this.f929b = list;
        this.f931d = j;
        this.f930c = str;
        this.f932e = j2;
        m1074f();
    }

    /* JADX INFO: renamed from: f */
    private void m1074f() {
        this.f933f = C1600q.m1151a(this.f932e);
    }

    /* JADX INFO: renamed from: a */
    public List<String> m1075a() {
        return this.f929b;
    }

    /* JADX INFO: renamed from: b */
    public String m1076b() {
        return this.f930c;
    }

    /* JADX INFO: renamed from: c */
    public long m1077c() {
        return this.f931d;
    }

    /* JADX INFO: renamed from: d */
    public long m1078d() {
        return this.f932e;
    }

    /* JADX INFO: renamed from: e */
    public String m1079e() {
        return this.f933f;
    }
}
