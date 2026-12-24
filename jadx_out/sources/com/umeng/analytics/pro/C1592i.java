package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.umeng.analytics.pro.i */
/* JADX INFO: compiled from: UMCCAggregatedObject.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1592i implements Serializable {

    /* JADX INFO: renamed from: a */
    private static final long f907a = 1;

    /* JADX INFO: renamed from: b */
    private List<String> f908b;

    /* JADX INFO: renamed from: c */
    private List<String> f909c;

    /* JADX INFO: renamed from: d */
    private long f910d;

    /* JADX INFO: renamed from: e */
    private long f911e;

    /* JADX INFO: renamed from: f */
    private long f912f;

    /* JADX INFO: renamed from: g */
    private String f913g;

    public C1592i() {
        this.f908b = new ArrayList();
        this.f909c = new ArrayList();
        this.f910d = 0L;
        this.f911e = 0L;
        this.f912f = 0L;
        this.f913g = null;
    }

    public C1592i(List<String> list, long j, long j2, long j3, List<String> list2, String str) {
        this.f908b = new ArrayList();
        this.f909c = new ArrayList();
        this.f910d = 0L;
        this.f911e = 0L;
        this.f912f = 0L;
        this.f913g = null;
        this.f908b = list;
        this.f909c = list2;
        this.f910d = j;
        this.f911e = j2;
        this.f912f = j3;
        this.f913g = str;
    }

    /* JADX INFO: renamed from: a */
    public void m1053a(String str) {
        try {
            if (this.f909c.size() < C1597n.m1119a().m1123b()) {
                this.f909c.add(str);
            } else {
                this.f909c.remove(this.f909c.get(0));
                this.f909c.add(str);
            }
            if (this.f909c.size() > C1597n.m1119a().m1123b()) {
                for (int i = 0; i < this.f909c.size() - C1597n.m1119a().m1123b(); i++) {
                    this.f909c.remove(this.f909c.get(0));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1051a(C1589f c1589f, C1595l c1595l) {
        m1053a(c1595l.m1076b());
        this.f912f++;
        this.f911e += c1595l.m1077c();
        this.f910d += c1595l.m1078d();
        c1589f.mo288a(this, false);
    }

    /* JADX INFO: renamed from: a */
    public void m1052a(C1595l c1595l) {
        this.f912f = 1L;
        this.f908b = c1595l.m1075a();
        m1053a(c1595l.m1076b());
        this.f911e = c1595l.m1077c();
        this.f910d = System.currentTimeMillis();
        this.f913g = C1600q.m1151a(System.currentTimeMillis());
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[key: ").append(this.f908b).append("] [label: ").append(this.f909c).append("][ totalTimeStamp").append(this.f913g).append("][ value").append(this.f911e).append("][ count").append(this.f912f).append("][ timeWindowNum").append(this.f913g).append("]");
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public String m1049a() {
        return C1567d.m997a(this.f908b);
    }

    /* JADX INFO: renamed from: b */
    public List<String> m1055b() {
        return this.f908b;
    }

    /* JADX INFO: renamed from: c */
    public String m1059c() {
        return C1567d.m997a(this.f909c);
    }

    /* JADX INFO: renamed from: d */
    public List<String> m1061d() {
        return this.f909c;
    }

    /* JADX INFO: renamed from: e */
    public long m1062e() {
        return this.f910d;
    }

    /* JADX INFO: renamed from: f */
    public long m1063f() {
        return this.f911e;
    }

    /* JADX INFO: renamed from: g */
    public long m1064g() {
        return this.f912f;
    }

    /* JADX INFO: renamed from: h */
    public String m1065h() {
        return this.f913g;
    }

    /* JADX INFO: renamed from: a */
    public void m1054a(List<String> list) {
        this.f908b = list;
    }

    /* JADX INFO: renamed from: b */
    public void m1058b(List<String> list) {
        this.f909c = list;
    }

    /* JADX INFO: renamed from: a */
    public void m1050a(long j) {
        this.f910d = j;
    }

    /* JADX INFO: renamed from: b */
    public void m1056b(long j) {
        this.f911e = j;
    }

    /* JADX INFO: renamed from: c */
    public void m1060c(long j) {
        this.f912f = j;
    }

    /* JADX INFO: renamed from: b */
    public void m1057b(String str) {
        this.f913g = str;
    }
}
