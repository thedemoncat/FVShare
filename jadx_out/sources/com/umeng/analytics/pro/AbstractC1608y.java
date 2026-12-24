package com.umeng.analytics.pro;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.umeng.analytics.pro.y */
/* JADX INFO: compiled from: AbstractIdTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private final int f1133a = 10;

    /* JADX INFO: renamed from: b */
    private final int f1134b = 20;

    /* JADX INFO: renamed from: c */
    private final String f1135c;

    /* JADX INFO: renamed from: d */
    private List<C1522bi> f1136d;

    /* JADX INFO: renamed from: e */
    private C1523bj f1137e;

    /* JADX INFO: renamed from: f */
    public abstract String mo165f();

    public AbstractC1608y(String str) {
        this.f1135c = str;
    }

    /* JADX INFO: renamed from: a */
    public boolean m1193a() {
        return m1188g();
    }

    /* JADX INFO: renamed from: b */
    public String m1194b() {
        return this.f1135c;
    }

    /* JADX INFO: renamed from: c */
    public boolean m1195c() {
        return this.f1137e == null || this.f1137e.m444i() <= 20;
    }

    /* JADX INFO: renamed from: g */
    private boolean m1188g() {
        C1523bj c1523bj = this.f1137e;
        String strM437c = c1523bj == null ? null : c1523bj.m437c();
        int iM444i = c1523bj == null ? 0 : c1523bj.m444i();
        String strM1189a = m1189a(mo165f());
        if (strM1189a == null || strM1189a.equals(strM437c)) {
            return false;
        }
        if (c1523bj == null) {
            c1523bj = new C1523bj();
        }
        c1523bj.m433a(strM1189a);
        c1523bj.m432a(System.currentTimeMillis());
        c1523bj.m431a(iM444i + 1);
        C1522bi c1522bi = new C1522bi();
        c1522bi.m385a(this.f1135c);
        c1522bi.m393c(strM1189a);
        c1522bi.m388b(strM437c);
        c1522bi.m384a(c1523bj.m441f());
        if (this.f1136d == null) {
            this.f1136d = new ArrayList(2);
        }
        this.f1136d.add(c1522bi);
        if (this.f1136d.size() > 10) {
            this.f1136d.remove(0);
        }
        this.f1137e = c1523bj;
        return true;
    }

    /* JADX INFO: renamed from: d */
    public C1523bj m1196d() {
        return this.f1137e;
    }

    /* JADX INFO: renamed from: a */
    public void m1190a(C1523bj c1523bj) {
        this.f1137e = c1523bj;
    }

    /* JADX INFO: renamed from: e */
    public List<C1522bi> m1197e() {
        return this.f1136d;
    }

    /* JADX INFO: renamed from: a */
    public void m1192a(List<C1522bi> list) {
        this.f1136d = list;
    }

    /* JADX INFO: renamed from: a */
    public String m1189a(String str) {
        if (str == null) {
            return null;
        }
        String strTrim = str.trim();
        if (strTrim.length() == 0 || "0".equals(strTrim) || "unknown".equals(strTrim.toLowerCase(Locale.US))) {
            return null;
        }
        return strTrim;
    }

    /* JADX INFO: renamed from: a */
    public void m1191a(C1524bk c1524bk) {
        this.f1137e = c1524bk.m474d().get(this.f1135c);
        List<C1522bi> listM479i = c1524bk.m479i();
        if (listM479i != null && listM479i.size() > 0) {
            if (this.f1136d == null) {
                this.f1136d = new ArrayList();
            }
            for (C1522bi c1522bi : listM479i) {
                if (this.f1135c.equals(c1522bi.f500a)) {
                    this.f1136d.add(c1522bi);
                }
            }
        }
    }
}
