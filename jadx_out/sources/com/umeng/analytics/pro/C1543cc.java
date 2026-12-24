package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cc */
/* JADX INFO: compiled from: ShortStack.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1543cc {

    /* JADX INFO: renamed from: a */
    private short[] f724a;

    /* JADX INFO: renamed from: b */
    private int f725b = -1;

    public C1543cc(int i) {
        this.f724a = new short[i];
    }

    /* JADX INFO: renamed from: a */
    public short m845a() {
        short[] sArr = this.f724a;
        int i = this.f725b;
        this.f725b = i - 1;
        return sArr[i];
    }

    /* JADX INFO: renamed from: a */
    public void m846a(short s) {
        if (this.f724a.length == this.f725b + 1) {
            m844d();
        }
        short[] sArr = this.f724a;
        int i = this.f725b + 1;
        this.f725b = i;
        sArr[i] = s;
    }

    /* JADX INFO: renamed from: d */
    private void m844d() {
        short[] sArr = new short[this.f724a.length * 2];
        System.arraycopy(this.f724a, 0, sArr, 0, this.f724a.length);
        this.f724a = sArr;
    }

    /* JADX INFO: renamed from: b */
    public short m847b() {
        return this.f724a[this.f725b];
    }

    /* JADX INFO: renamed from: c */
    public void m848c() {
        this.f725b = -1;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("<ShortStack vector:[");
        for (int i = 0; i < this.f724a.length; i++) {
            if (i != 0) {
                sb.append(" ");
            }
            if (i == this.f725b) {
                sb.append(">>");
            }
            sb.append((int) this.f724a[i]);
            if (i == this.f725b) {
                sb.append("<<");
            }
        }
        sb.append("]>");
        return sb.toString();
    }
}
