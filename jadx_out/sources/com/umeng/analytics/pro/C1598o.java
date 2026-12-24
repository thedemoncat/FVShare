package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.o */
/* JADX INFO: compiled from: UMCCStorageManager.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1598o {

    /* JADX INFO: renamed from: a */
    private static Context f967a;

    /* synthetic */ C1598o(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.o$a */
    /* JADX INFO: compiled from: UMCCStorageManager.java */
    private static final class a {

        /* JADX INFO: renamed from: a */
        private static final C1598o f968a = new C1598o(null);

        private a() {
        }
    }

    private C1598o() {
        if (f967a != null) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1598o m1129a(Context context) {
        f967a = context;
        return a.f968a;
    }

    /* JADX INFO: renamed from: a */
    public void m1131a(C1589f c1589f) {
        try {
            SQLiteDatabase sQLiteDatabaseM307a = C1513b.m305a(f967a).m307a();
            String strM136a = C1486a.m136a(sQLiteDatabaseM307a);
            String strM1151a = C1600q.m1151a(System.currentTimeMillis());
            if (strM136a.equals("0")) {
                c1589f.mo288a("faild", false);
                return;
            }
            if (!strM136a.equals(strM1151a)) {
                C1486a.m142a(sQLiteDatabaseM307a, c1589f);
            } else {
                C1486a.m147b(sQLiteDatabaseM307a, c1589f);
            }
        } catch (Exception e) {
            c1589f.mo288a(false, false);
            C1536bw.m777e("load agg data error");
        } finally {
            C1513b.m305a(f967a).m309c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1134a(C1589f c1589f, Map<List<String>, C1592i> map) {
        try {
            C1486a.m144a(C1513b.m305a(f967a).m308b(), map.values());
            c1589f.mo288a("success", false);
        } catch (Exception e) {
            C1536bw.m777e("save agg data error");
        } finally {
            C1513b.m305a(f967a).m309c();
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m1130a() {
        try {
            return C1486a.m146b(C1513b.m305a(f967a).m307a());
        } catch (Exception e) {
            C1536bw.m777e("upload agg date error");
            return null;
        } finally {
            C1513b.m305a(f967a).m309c();
        }
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m1137b(C1589f c1589f) {
        JSONObject jSONObjectM137a;
        try {
            try {
                jSONObjectM137a = C1486a.m137a(c1589f, C1513b.m305a(f967a).m307a());
                C1513b.m305a(f967a).m309c();
            } catch (Exception e) {
                e.printStackTrace();
                C1513b.m305a(f967a).m309c();
                jSONObjectM137a = null;
            }
            return jSONObjectM137a;
        } catch (Throwable th) {
            C1513b.m305a(f967a).m309c();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1135a(C1589f c1589f, boolean z) {
        try {
            C1486a.m140a(C1513b.m305a(f967a).m308b(), z, c1589f);
        } catch (Exception e) {
            C1536bw.m777e("notifyUploadSuccess error");
        } finally {
            C1513b.m305a(f967a).m309c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1132a(C1589f c1589f, String str, long j, long j2) {
        try {
            C1486a.m138a(C1513b.m305a(f967a).m308b(), str, j, j2);
            c1589f.mo288a("success", false);
        } catch (Exception e) {
            C1536bw.m777e("package size to big or envelopeOverflowPackageCount exception");
        } finally {
            C1513b.m305a(f967a).m309c();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1133a(C1589f c1589f, List<String> list) {
        try {
            C1486a.m141a(c1589f, C1513b.m305a(f967a).m308b(), list);
        } catch (Exception e) {
            C1536bw.m777e("saveToLimitCKTable exception");
        } finally {
            C1513b.m305a(f967a).m309c();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m1138b(C1589f c1589f, Map<String, C1594k> map) {
        try {
            C1486a.m139a(C1513b.m305a(f967a).m308b(), map, c1589f);
        } catch (Exception e) {
            C1536bw.m777e("arrgetated system buffer exception");
        } finally {
            C1513b.m305a(f967a).m309c();
        }
    }

    /* JADX INFO: renamed from: b */
    public List<String> m1136b() {
        try {
            return C1486a.m150c(C1513b.m305a(f967a).m307a());
        } catch (Exception e) {
            C1536bw.m777e("loadCKToMemory exception");
            return null;
        } finally {
            C1513b.m305a(f967a).m309c();
        }
    }

    /* JADX INFO: renamed from: c */
    public void m1139c(C1589f c1589f, Map<List<String>, C1592i> map) {
        try {
            C1486a.m145a(c1589f, C1513b.m305a(f967a).m308b(), map.values());
        } catch (Exception e) {
            C1536bw.m777e("cacheToData error");
        } finally {
            C1513b.m305a(f967a).m309c();
        }
    }
}
