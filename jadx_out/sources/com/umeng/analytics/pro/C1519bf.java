package com.umeng.analytics.pro;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bf */
/* JADX INFO: compiled from: Defcon.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1519bf implements InterfaceC1511ay {

    /* JADX INFO: renamed from: a */
    private static final int f464a = 0;

    /* JADX INFO: renamed from: b */
    private static final int f465b = 1;

    /* JADX INFO: renamed from: c */
    private static final int f466c = 2;

    /* JADX INFO: renamed from: d */
    private static final int f467d = 3;

    /* JADX INFO: renamed from: e */
    private static final long f468e = 14400000;

    /* JADX INFO: renamed from: f */
    private static final long f469f = 28800000;

    /* JADX INFO: renamed from: g */
    private static final long f470g = 86400000;

    /* JADX INFO: renamed from: j */
    private static C1519bf f471j = null;

    /* JADX INFO: renamed from: h */
    private int f472h = 0;

    /* JADX INFO: renamed from: i */
    private final long f473i = 60000;

    /* JADX INFO: renamed from: a */
    public static synchronized C1519bf m362a(Context context) {
        if (f471j == null) {
            f471j = new C1519bf();
            f471j.m364a(C1492af.m183a(context).m192b().m199a(0));
        }
        return f471j;
    }

    private C1519bf() {
    }

    /* JADX INFO: renamed from: a */
    public void m365a(JSONObject jSONObject, Context context) {
        if (this.f472h == 1) {
            jSONObject.remove("error");
            jSONObject.remove("ekv");
            jSONObject.remove("gkv");
            jSONObject.remove("cc");
            C1606w.m1174a(context).m1183a(false, true);
            C1596m.m1083a(context).m1113b(new C1589f());
            return;
        }
        if (this.f472h == 2) {
            jSONObject.remove("sessions");
            try {
                jSONObject.put("sessions", m363a());
            } catch (Exception e) {
            }
            jSONObject.remove("error");
            jSONObject.remove("ekv");
            jSONObject.remove("gkv");
            jSONObject.remove("cc");
            C1606w.m1174a(context).m1183a(false, true);
            C1596m.m1083a(context).m1113b(new C1589f());
            return;
        }
        if (this.f472h == 3) {
            jSONObject.remove("sessions");
            jSONObject.remove("error");
            jSONObject.remove("ekv");
            jSONObject.remove("gkv");
            jSONObject.remove("cc");
            C1606w.m1174a(context).m1183a(false, true);
            C1596m.m1083a(context).m1113b(new C1589f());
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m363a() {
        JSONObject jSONObject = new JSONObject();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put("id", C1515bb.m325a());
            jSONObject.put("start_time", jCurrentTimeMillis);
            jSONObject.put("end_time", jCurrentTimeMillis + 60000);
            jSONObject.put("duration", 60000L);
        } catch (Throwable th) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public long m366b() {
        switch (this.f472h) {
            case 1:
                return 14400000L;
            case 2:
                return 28800000L;
            case 3:
                return 86400000L;
            default:
                return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public long m367c() {
        return this.f472h == 0 ? 0L : 300000L;
    }

    /* JADX INFO: renamed from: a */
    public void m364a(int i) {
        if (i >= 0 && i <= 3) {
            this.f472h = i;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m368d() {
        return this.f472h != 0;
    }

    @Override // com.umeng.analytics.pro.InterfaceC1511ay
    /* JADX INFO: renamed from: a */
    public void mo257a(C1492af.a aVar) {
        m364a(aVar.m199a(0));
    }
}
