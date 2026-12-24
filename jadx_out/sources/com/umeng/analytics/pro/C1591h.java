package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.h */
/* JADX INFO: compiled from: UMCCAggregatedListObject.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1591h implements Serializable {

    /* JADX INFO: renamed from: a */
    private static final long f902a = 1;

    /* JADX INFO: renamed from: b */
    private Map<List<String>, C1592i> f903b = new HashMap();

    /* JADX INFO: renamed from: c */
    private long f904c = 0;

    /* JADX INFO: renamed from: a */
    public Map<List<String>, C1592i> m1037a() {
        return this.f903b;
    }

    /* JADX INFO: renamed from: a */
    public void m1043a(Map<List<String>, C1592i> map) {
        if (this.f903b.size() <= 0) {
            this.f903b = map;
        } else {
            m1036b(map);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m1036b(Map<List<String>, C1592i> map) {
        new ArrayList();
        new ArrayList();
        Iterator<Map.Entry<List<String>, C1592i>> it = this.f903b.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<List<String>, C1592i> next = it.next();
            List<String> key = next.getKey();
            Iterator<Map.Entry<List<String>, C1592i>> it2 = this.f903b.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<List<String>, C1592i> next2 = it2.next();
                List<String> key2 = next.getKey();
                if (!key.equals(key2)) {
                    this.f903b.put(key2, next2.getValue());
                } else {
                    C1592i value = next.getValue();
                    C1592i value2 = next2.getValue();
                    m1035a(value, value2);
                    this.f903b.remove(key);
                    this.f903b.put(key, value2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m1035a(C1592i c1592i, C1592i c1592i2) {
        c1592i2.m1060c(c1592i2.m1064g() + c1592i.m1064g());
        c1592i2.m1056b(c1592i2.m1063f() + c1592i.m1063f());
        c1592i2.m1050a(c1592i2.m1062e() + c1592i.m1062e());
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < c1592i.m1061d().size()) {
                c1592i2.m1053a(c1592i.m1061d().get(i2));
                i = i2 + 1;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public long m1046b() {
        return this.f904c;
    }

    /* JADX INFO: renamed from: a */
    public void m1038a(long j) {
        this.f904c = j;
    }

    /* JADX INFO: renamed from: a */
    public void m1040a(C1589f c1589f, C1595l c1595l) {
        C1592i c1592i;
        try {
            if (m1044a(c1595l.m1075a()) && (c1592i = this.f903b.get(c1595l.m1075a())) != null) {
                c1592i.m1051a(new AnonymousClass1(c1589f), c1595l);
            } else {
                m1042a(c1589f, c1595l.m1075a(), c1595l);
            }
        } catch (Exception e) {
            C1536bw.m777e("aggregated faild!");
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.h$1, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedListObject.java */
    class AnonymousClass1 extends C1589f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C1589f f905a;

        AnonymousClass1(C1589f c1589f) {
            this.f905a = c1589f;
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            C1592i c1592i = (C1592i) obj;
            C1591h.this.f903b.remove(c1592i.m1049a());
            C1591h.this.f903b.put(c1592i.m1055b(), c1592i);
            this.f905a.mo288a(this, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1042a(C1589f c1589f, List<String> list, C1595l c1595l) {
        C1592i c1592i = new C1592i();
        c1592i.m1052a(c1595l);
        this.f903b.put(list, c1592i);
        c1589f.mo288a(this, false);
    }

    /* JADX INFO: renamed from: a */
    public boolean m1044a(List<?> list) {
        return this.f903b != null && this.f903b.containsKey(list);
    }

    /* JADX INFO: renamed from: a */
    public void m1039a(C1589f c1589f) {
        for (List<String> list : this.f903b.keySet()) {
            if (!c1589f.m1032a()) {
                c1589f.mo288a(this.f903b.get(list), false);
            } else {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public int m1047c() {
        if (this.f903b != null) {
            return this.f903b.size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: d */
    public void m1048d() {
        this.f903b.clear();
    }

    /* JADX INFO: renamed from: a */
    public boolean m1045a(List<String> list, List<String> list2) {
        if (list == null || list.size() == 0) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size() - 1; i++) {
            arrayList.add(C1567d.m999b(list.get(i)));
        }
        if (list == null || list.size() == 0) {
            return false;
        }
        return arrayList.contains(list2);
    }

    /* JADX INFO: renamed from: a */
    public void m1041a(C1589f c1589f, C1595l c1595l, List<String> list, List<String> list2) {
        while (list.size() >= 1) {
            try {
                if (list.size() == 1) {
                    if (!m1045a(list2, list)) {
                        c1589f.mo288a(false, false);
                        return;
                    } else {
                        m1034a(c1589f, c1595l, list);
                        return;
                    }
                }
                if (m1045a(list2, list)) {
                    m1034a(c1589f, c1595l, list);
                    return;
                }
                list.remove(list.size() - 1);
            } catch (Exception e) {
                C1536bw.m777e("overFlowAggregated faild");
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m1034a(C1589f c1589f, C1595l c1595l, List<String> list) {
        if (m1044a(list)) {
            m1040a(c1589f, c1595l);
        } else {
            m1042a(c1589f, list, c1595l);
        }
    }
}
