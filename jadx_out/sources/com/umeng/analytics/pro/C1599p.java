package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.p */
/* JADX INFO: compiled from: UMCCSystemBufferManager.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1599p implements Serializable {

    /* JADX INFO: renamed from: a */
    private static final long f969a = 1;

    /* JADX INFO: renamed from: b */
    private Map<String, C1594k> f970b = new HashMap();

    /* JADX INFO: renamed from: a */
    public void m1145a(C1589f c1589f, String str) {
        if (this.f970b.containsKey(str)) {
            m1143c(str);
        } else {
            m1142b(str);
        }
        c1589f.mo288a(this, false);
    }

    /* JADX INFO: renamed from: a */
    public Map<String, C1594k> m1144a() {
        return this.f970b;
    }

    /* JADX INFO: renamed from: b */
    public void m1149b() {
        this.f970b.clear();
    }

    /* JADX INFO: renamed from: a */
    public void m1147a(Map<String, C1594k> map) {
        this.f970b = map;
    }

    /* JADX INFO: renamed from: a */
    public boolean m1148a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<Map.Entry<String, C1594k>> it = this.f970b.entrySet().iterator();
        while (it.hasNext()) {
            if (it.next().getKey().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private void m1142b(String str) {
        this.f970b.put(str, new C1594k(str, System.currentTimeMillis(), 1L));
    }

    /* JADX INFO: renamed from: c */
    private void m1143c(String str) {
        this.f970b.put(str, this.f970b.get(str).m1066a());
    }

    /* JADX INFO: renamed from: a */
    public void m1146a(C1594k c1594k) {
        if (m1148a(c1594k.m1071c())) {
            m1141b(c1594k);
        } else {
            this.f970b.put(c1594k.m1071c(), c1594k);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m1141b(C1594k c1594k) {
        this.f970b.put(c1594k.m1071c(), this.f970b.get(c1594k.m1071c()).m1067a(c1594k));
    }
}
