package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bc */
/* JADX INFO: compiled from: StatTracer.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1516bc implements InterfaceC1507au {

    /* JADX INFO: renamed from: h */
    private static final String f439h = "successful_request";

    /* JADX INFO: renamed from: i */
    private static final String f440i = "failed_requests ";

    /* JADX INFO: renamed from: j */
    private static final String f441j = "last_request_spent_ms";

    /* JADX INFO: renamed from: k */
    private static final String f442k = "last_request_time";

    /* JADX INFO: renamed from: l */
    private static final String f443l = "first_activate_time";

    /* JADX INFO: renamed from: m */
    private static final String f444m = "last_req";

    /* JADX INFO: renamed from: a */
    public int f445a;

    /* JADX INFO: renamed from: b */
    public int f446b;

    /* JADX INFO: renamed from: c */
    public long f447c;

    /* JADX INFO: renamed from: e */
    private int f449e;

    /* JADX INFO: renamed from: n */
    private Context f452n;

    /* JADX INFO: renamed from: d */
    private final int f448d = 3600000;

    /* JADX INFO: renamed from: f */
    private long f450f = 0;

    /* JADX INFO: renamed from: g */
    private long f451g = 0;

    public C1516bc(Context context) {
        m336a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m336a(Context context) {
        this.f452n = context.getApplicationContext();
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(context);
        this.f445a = sharedPreferencesM303a.getInt("successful_request", 0);
        this.f446b = sharedPreferencesM303a.getInt("failed_requests ", 0);
        this.f449e = sharedPreferencesM303a.getInt("last_request_spent_ms", 0);
        this.f447c = sharedPreferencesM303a.getLong("last_request_time", 0L);
        this.f450f = sharedPreferencesM303a.getLong("last_req", 0L);
    }

    /* JADX INFO: renamed from: e */
    public int m337e() {
        if (this.f449e > 3600000) {
            return 3600000;
        }
        return this.f449e;
    }

    /* JADX INFO: renamed from: f */
    public boolean m338f() {
        return ((this.f447c > 0L ? 1 : (this.f447c == 0L ? 0 : -1)) == 0) && (!C1541ca.m803a(this.f452n).m821h());
    }

    /* JADX INFO: renamed from: g */
    public void m339g() {
        this.f445a++;
        this.f447c = this.f450f;
    }

    /* JADX INFO: renamed from: h */
    public void m340h() {
        this.f446b++;
    }

    /* JADX INFO: renamed from: i */
    public void m341i() {
        this.f450f = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: j */
    public void m342j() {
        this.f449e = (int) (System.currentTimeMillis() - this.f450f);
    }

    /* JADX INFO: renamed from: k */
    public void m343k() {
        C1512az.m303a(this.f452n).edit().putInt("successful_request", this.f445a).putInt("failed_requests ", this.f446b).putInt("last_request_spent_ms", this.f449e).putLong("last_request_time", this.f447c).putLong("last_req", this.f450f).commit();
    }

    /* JADX INFO: renamed from: l */
    public long m344l() {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(this.f452n);
        this.f451g = C1512az.m303a(this.f452n).getLong("first_activate_time", 0L);
        if (this.f451g == 0) {
            this.f451g = System.currentTimeMillis();
            sharedPreferencesM303a.edit().putLong("first_activate_time", this.f451g).commit();
        }
        return this.f451g;
    }

    /* JADX INFO: renamed from: m */
    public long m345m() {
        return this.f450f;
    }

    @Override // com.umeng.analytics.pro.InterfaceC1507au
    /* JADX INFO: renamed from: a */
    public void mo289a() {
        m341i();
    }

    @Override // com.umeng.analytics.pro.InterfaceC1507au
    /* JADX INFO: renamed from: b */
    public void mo290b() {
        m342j();
    }

    @Override // com.umeng.analytics.pro.InterfaceC1507au
    /* JADX INFO: renamed from: c */
    public void mo291c() {
        m339g();
    }

    @Override // com.umeng.analytics.pro.InterfaceC1507au
    /* JADX INFO: renamed from: d */
    public void mo292d() {
        m340h();
    }
}
