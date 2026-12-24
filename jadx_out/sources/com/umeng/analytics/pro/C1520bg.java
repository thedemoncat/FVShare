package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bg */
/* JADX INFO: compiled from: ImLatent.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1520bg implements InterfaceC1511ay {

    /* JADX INFO: renamed from: l */
    private static C1520bg f474l = null;

    /* JADX INFO: renamed from: e */
    private C1541ca f479e;

    /* JADX INFO: renamed from: f */
    private C1516bc f480f;

    /* JADX INFO: renamed from: k */
    private Context f485k;

    /* JADX INFO: renamed from: a */
    private final long f475a = 1296000000;

    /* JADX INFO: renamed from: b */
    private final long f476b = 129600000;

    /* JADX INFO: renamed from: c */
    private final int f477c = 1800000;

    /* JADX INFO: renamed from: d */
    private final int f478d = 10000;

    /* JADX INFO: renamed from: g */
    private long f481g = 1296000000;

    /* JADX INFO: renamed from: h */
    private int f482h = 10000;

    /* JADX INFO: renamed from: i */
    private long f483i = 0;

    /* JADX INFO: renamed from: j */
    private long f484j = 0;

    /* JADX INFO: renamed from: a */
    public static synchronized C1520bg m369a(Context context, C1516bc c1516bc) {
        if (f474l == null) {
            f474l = new C1520bg(context, c1516bc);
            f474l.mo257a(C1492af.m183a(context).m192b());
        }
        return f474l;
    }

    private C1520bg(Context context, C1516bc c1516bc) {
        this.f485k = context;
        this.f479e = C1541ca.m803a(context);
        this.f480f = c1516bc;
    }

    /* JADX INFO: renamed from: a */
    public boolean m370a() {
        if (this.f479e.m821h() || this.f480f.m338f()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f480f.m345m();
        if (jCurrentTimeMillis > this.f481g) {
            this.f483i = C1531br.m681a(this.f482h, C1487aa.m153a(this.f485k));
            this.f484j = jCurrentTimeMillis;
            return true;
        }
        if (jCurrentTimeMillis <= 129600000) {
            return false;
        }
        this.f483i = 0L;
        this.f484j = jCurrentTimeMillis;
        return true;
    }

    /* JADX INFO: renamed from: b */
    public long m371b() {
        return this.f483i;
    }

    /* JADX INFO: renamed from: c */
    public long m372c() {
        return this.f484j;
    }

    @Override // com.umeng.analytics.pro.InterfaceC1511ay
    /* JADX INFO: renamed from: a */
    public void mo257a(C1492af.a aVar) {
        this.f481g = aVar.m200a(1296000000L);
        int iM205b = aVar.m205b(0);
        if (iM205b == 0) {
            if (AnalyticsConfig.sLatentWindow <= 0 || AnalyticsConfig.sLatentWindow > 1800000) {
                this.f482h = 10000;
                return;
            } else {
                this.f482h = AnalyticsConfig.sLatentWindow;
                return;
            }
        }
        this.f482h = iM205b;
    }
}
