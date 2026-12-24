package com.umeng.analytics.pro;

import android.content.Context;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: renamed from: com.umeng.analytics.pro.t */
/* JADX INFO: compiled from: UMDBCreater.java */
/* JADX INFO: loaded from: classes10.dex */
class C1603t extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b */
    private static Context f1015b = null;

    /* JADX INFO: renamed from: a */
    private String f1016a;

    /* synthetic */ C1603t(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i, AnonymousClass1 anonymousClass1) {
        this(context, str, str2, cursorFactory, i);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.t$a */
    /* JADX INFO: compiled from: UMDBCreater.java */
    private static class a {

        /* JADX INFO: renamed from: a */
        private static final C1603t f1017a = new C1603t(C1603t.f1015b, C1605v.m1168a(C1603t.f1015b), "ua.db", null, 1, null);

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C1603t m1157a(Context context) {
        f1015b = context;
        return a.f1017a;
    }

    private C1603t(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(new C1601r(context, str), str2, cursorFactory, i);
    }

    private C1603t(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, (str == null || str.equals("")) ? "ua.db" : str, cursorFactory, i);
        this.f1016a = null;
        m1162a();
    }

    /* JADX INFO: renamed from: a */
    public void m1162a() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!C1605v.m1171a("__sd", writableDatabase)) {
                m1161c(writableDatabase);
            }
            if (!C1605v.m1171a("__et", writableDatabase)) {
                m1160b(writableDatabase);
            }
            if (!C1605v.m1171a("__er", writableDatabase)) {
                m1158a(writableDatabase);
            }
        } catch (Exception e) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.beginTransaction();
            m1161c(sQLiteDatabase);
            m1160b(sQLiteDatabase);
            m1158a(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
        } catch (SQLiteDatabaseCorruptException e) {
            C1605v.m1173b(f1015b);
        } catch (Throwable th) {
        } finally {
            if (sQLiteDatabase != null) {
                try {
                    sQLiteDatabase.endTransaction();
                } catch (Throwable th2) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m1158a(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f1016a = "create table if not exists __er(id INTEGER primary key autoincrement, __i TEXT, __a TEXT, __t INTEGER)";
            sQLiteDatabase.execSQL(this.f1016a);
        } catch (SQLException e) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m1160b(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f1016a = "create table if not exists __et(id INTEGER primary key autoincrement, __i TEXT, __e TEXT, __s TEXT, __t INTEGER)";
            sQLiteDatabase.execSQL(this.f1016a);
        } catch (SQLException e) {
        }
    }

    /* JADX INFO: renamed from: c */
    private void m1161c(SQLiteDatabase sQLiteDatabase) {
        try {
            this.f1016a = "create table if not exists __sd(id INTEGER primary key autoincrement, __ii TEXT unique, __a TEXT, __b TEXT, __c TEXT, __d TEXT, __e TEXT, __f TEXT, __g TEXT)";
            sQLiteDatabase.execSQL(this.f1016a);
        } catch (SQLException e) {
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
