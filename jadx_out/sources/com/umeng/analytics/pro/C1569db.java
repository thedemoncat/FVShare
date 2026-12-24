package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.db */
/* JADX INFO: compiled from: TMessage.java */
/* JADX INFO: loaded from: classes10.dex */
public final class C1569db {

    /* JADX INFO: renamed from: a */
    public final String f854a;

    /* JADX INFO: renamed from: b */
    public final byte f855b;

    /* JADX INFO: renamed from: c */
    public final int f856c;

    public C1569db() {
        this("", (byte) 0, 0);
    }

    public C1569db(String str, byte b, int i) {
        this.f854a = str;
        this.f855b = b;
        this.f856c = i;
    }

    public String toString() {
        return "<TMessage name:'" + this.f854a + "' type: " + ((int) this.f855b) + " seqid:" + this.f856c + ">";
    }

    public boolean equals(Object obj) {
        if (obj instanceof C1569db) {
            return m1001a((C1569db) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m1001a(C1569db c1569db) {
        return this.f854a.equals(c1569db.f854a) && this.f855b == c1569db.f855b && this.f856c == c1569db.f856c;
    }
}
