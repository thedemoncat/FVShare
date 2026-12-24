package com.umeng.analytics.pro;

import android.content.Context;

/* JADX INFO: renamed from: com.umeng.analytics.pro.aq */
/* JADX INFO: compiled from: CacheService.java */
/* JADX INFO: loaded from: classes10.dex */
public final class C1503aq implements InterfaceC1506at {

    /* JADX INFO: renamed from: c */
    private static C1503aq f387c;

    /* JADX INFO: renamed from: a */
    private InterfaceC1506at f388a;

    /* JADX INFO: renamed from: b */
    private Context f389b;

    private C1503aq(Context context) {
        this.f389b = context;
        this.f388a = new C1502ap(this.f389b);
    }

    /* JADX INFO: renamed from: a */
    public synchronized C1502ap m268a(Context context) {
        return (C1502ap) this.f388a;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C1503aq m267b(Context context) {
        if (f387c == null && context != null) {
            f387c = new C1503aq(context);
        }
        return f387c;
    }

    /* JADX INFO: renamed from: a */
    public void m269a(InterfaceC1506at interfaceC1506at) {
        this.f388a = interfaceC1506at;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.aq$1, reason: invalid class name */
    /* JADX INFO: compiled from: CacheService.java */
    class AnonymousClass1 extends AbstractRunnableC1539bz {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f390a;

        AnonymousClass1(Object obj) {
            this.f390a = obj;
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            C1503aq.this.f388a.mo258a(this.f390a);
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1506at
    /* JADX INFO: renamed from: a */
    public void mo258a(Object obj) {
        C1537bx.m787b(new AnonymousClass1(obj));
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.aq$2, reason: invalid class name */
    /* JADX INFO: compiled from: CacheService.java */
    class AnonymousClass2 extends AbstractRunnableC1539bz {
        AnonymousClass2() {
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            C1503aq.this.f388a.mo255a();
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1506at
    /* JADX INFO: renamed from: a */
    public void mo255a() {
        C1537bx.m787b(new AnonymousClass2());
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.aq$3, reason: invalid class name */
    /* JADX INFO: compiled from: CacheService.java */
    class AnonymousClass3 extends AbstractRunnableC1539bz {
        AnonymousClass3() {
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            C1503aq.this.f388a.mo260b();
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1506at
    /* JADX INFO: renamed from: b */
    public void mo260b() {
        C1537bx.m788c(new AnonymousClass3());
    }
}
