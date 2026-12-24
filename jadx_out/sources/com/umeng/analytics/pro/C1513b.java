package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.umeng.analytics.pro.b */
/* JADX INFO: compiled from: DatabaseManager.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1513b {

    /* JADX INFO: renamed from: c */
    private static C1513b f414c;

    /* JADX INFO: renamed from: d */
    private static SQLiteOpenHelper f415d;

    /* JADX INFO: renamed from: a */
    private AtomicInteger f416a = new AtomicInteger();

    /* JADX INFO: renamed from: b */
    private AtomicInteger f417b = new AtomicInteger();

    /* JADX INFO: renamed from: e */
    private SQLiteDatabase f418e;

    /* JADX INFO: renamed from: b */
    private static synchronized void m306b(Context context) {
        if (f414c == null) {
            f414c = new C1513b();
            f415d = C1540c.m796a(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C1513b m305a(Context context) {
        if (f414c == null) {
            m306b(context);
        }
        return f414c;
    }

    /* JADX INFO: renamed from: a */
    public synchronized SQLiteDatabase m307a() {
        if (this.f416a.incrementAndGet() == 1) {
            this.f418e = f415d.getReadableDatabase();
        }
        return this.f418e;
    }

    /* JADX INFO: renamed from: b */
    public synchronized SQLiteDatabase m308b() {
        if (this.f416a.incrementAndGet() == 1) {
            this.f418e = f415d.getWritableDatabase();
        }
        return this.f418e;
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m309c() {
        if (this.f416a.decrementAndGet() == 0) {
            this.f418e.close();
        }
        if (this.f417b.decrementAndGet() == 0) {
            this.f418e.close();
        }
    }
}
