package com.umeng.analytics.pro;

import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ar */
/* JADX INFO: compiled from: CrashHandler.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1504ar implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private Thread.UncaughtExceptionHandler f394a;

    /* JADX INFO: renamed from: b */
    private InterfaceC1510ax f395b;

    public C1504ar() {
        if (Thread.getDefaultUncaughtExceptionHandler() != this) {
            this.f394a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m271a(InterfaceC1510ax interfaceC1510ax) {
        this.f395b = interfaceC1510ax;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        m270a(th);
        if (this.f394a != null && this.f394a != Thread.getDefaultUncaughtExceptionHandler()) {
            this.f394a.uncaughtException(thread, th);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m270a(Throwable th) {
        if (AnalyticsConfig.CATCH_EXCEPTION) {
            this.f395b.mo80a(th);
        } else {
            this.f395b.mo80a(null);
        }
    }
}
