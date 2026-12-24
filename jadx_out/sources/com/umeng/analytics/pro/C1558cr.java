package com.umeng.analytics.pro;

import java.io.Serializable;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cr */
/* JADX INFO: compiled from: FieldValueMetaData.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1558cr implements Serializable {

    /* JADX INFO: renamed from: a */
    private final boolean f757a;

    /* JADX INFO: renamed from: b */
    public final byte f758b;

    /* JADX INFO: renamed from: c */
    private final String f759c;

    /* JADX INFO: renamed from: d */
    private final boolean f760d;

    public C1558cr(byte b, boolean z) {
        this.f758b = b;
        this.f757a = false;
        this.f759c = null;
        this.f760d = z;
    }

    public C1558cr(byte b) {
        this(b, false);
    }

    public C1558cr(byte b, String str) {
        this.f758b = b;
        this.f757a = true;
        this.f759c = str;
        this.f760d = false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m923a() {
        return this.f757a;
    }

    /* JADX INFO: renamed from: b */
    public String m924b() {
        return this.f759c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m925c() {
        return this.f758b == 12;
    }

    /* JADX INFO: renamed from: d */
    public boolean m926d() {
        return this.f758b == 15 || this.f758b == 13 || this.f758b == 14;
    }

    /* JADX INFO: renamed from: e */
    public boolean m927e() {
        return this.f760d;
    }
}
