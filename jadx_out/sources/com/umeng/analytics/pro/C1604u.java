package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.umeng.analytics.pro.u */
/* JADX INFO: compiled from: UMDBManager.java */
/* JADX INFO: loaded from: classes10.dex */
class C1604u {

    /* JADX INFO: renamed from: c */
    private static C1604u f1018c;

    /* JADX INFO: renamed from: d */
    private static SQLiteOpenHelper f1019d;

    /* JADX INFO: renamed from: a */
    private AtomicInteger f1020a = new AtomicInteger();

    /* JADX INFO: renamed from: b */
    private AtomicInteger f1021b = new AtomicInteger();

    /* JADX INFO: renamed from: e */
    private SQLiteDatabase f1022e;

    C1604u() {
    }

    /* JADX INFO: renamed from: b */
    private static synchronized void m1165b(Context context) {
        if (f1018c == null) {
            f1018c = new C1604u();
            f1019d = C1603t.m1157a(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C1604u m1164a(Context context) {
        if (f1018c == null) {
            m1165b(context);
        }
        return f1018c;
    }

    /* JADX INFO: renamed from: a */
    public synchronized SQLiteDatabase m1166a() {
        if (this.f1020a.incrementAndGet() == 1) {
            this.f1022e = f1019d.getWritableDatabase();
        }
        return this.f1022e;
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m1167b() {
        try {
            if (this.f1020a.decrementAndGet() == 0) {
                this.f1022e.close();
            }
            if (this.f1021b.decrementAndGet() == 0) {
                this.f1022e.close();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
