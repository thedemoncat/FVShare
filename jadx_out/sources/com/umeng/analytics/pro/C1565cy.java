package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cy */
/* JADX INFO: compiled from: TField.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1565cy {

    /* JADX INFO: renamed from: a */
    public final String f814a;

    /* JADX INFO: renamed from: b */
    public final byte f815b;

    /* JADX INFO: renamed from: c */
    public final short f816c;

    public C1565cy() {
        this("", (byte) 0, (short) 0);
    }

    public C1565cy(String str, byte b, short s) {
        this.f814a = str;
        this.f815b = b;
        this.f816c = s;
    }

    public String toString() {
        return "<TField name:'" + this.f814a + "' type:" + ((int) this.f815b) + " field-id:" + ((int) this.f816c) + ">";
    }

    /* JADX INFO: renamed from: a */
    public boolean m995a(C1565cy c1565cy) {
        return this.f815b == c1565cy.f815b && this.f816c == c1565cy.f816c;
    }
}
