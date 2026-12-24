package com.umeng.analytics.pro;

import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: renamed from: com.umeng.analytics.pro.c */
/* JADX INFO: compiled from: UMCCDBHelper.java */
/* JADX INFO: loaded from: classes10.dex */
class C1540c extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b */
    private static Context f707b;

    /* JADX INFO: renamed from: a */
    private String f708a;

    /* synthetic */ C1540c(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i, AnonymousClass1 anonymousClass1) {
        this(context, str, str2, cursorFactory, i);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.c$a */
    /* JADX INFO: compiled from: UMCCDBHelper.java */
    private static class a {

        /* JADX INFO: renamed from: a */
        private static final C1540c f709a = new C1540c(C1540c.f707b, C1567d.m996a(C1540c.f707b), "cc.db", null, 1, null);

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C1540c m796a(Context context) {
        f707b = context;
        return a.f709a;
    }

    private C1540c(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(new C1588e(context, str), str2, cursorFactory, i);
    }

    private C1540c(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, (str == null || str.equals("")) ? "cc.db" : str, cursorFactory, i);
        m798b();
    }

    /* JADX INFO: renamed from: b */
    private void m798b() {
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (!m801a("aggregated", writableDatabase) || !m801a("aggregated_cache", writableDatabase)) {
                m800c(writableDatabase);
            }
            if (!m801a("system", writableDatabase)) {
                m799b(writableDatabase);
            }
            if (!m801a("limitedck", writableDatabase)) {
                m797a(writableDatabase);
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m801a(String str, SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery = null;
        boolean z = false;
        if (str != null) {
            try {
                cursorRawQuery = sQLiteDatabase.rawQuery("select count(*) as c from sqlite_master where type ='table' and name ='" + str.trim() + "' ", null);
                if (cursorRawQuery.moveToNext() && cursorRawQuery.getInt(0) > 0) {
                    z = true;
                }
            } catch (Exception e) {
            } finally {
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            }
        }
        return z;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.beginTransaction();
            m800c(sQLiteDatabase);
            m799b(sQLiteDatabase);
            m797a(sQLiteDatabase);
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m797a(SQLiteDatabase sQLiteDatabase) throws Throwable {
        try {
            this.f708a = "create table if not exists limitedck(Id INTEGER primary key autoincrement, ck TEXT unique)";
            sQLiteDatabase.execSQL(this.f708a);
            return true;
        } catch (SQLException e) {
            C1536bw.m777e("create reference table error!");
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m799b(SQLiteDatabase sQLiteDatabase) throws Throwable {
        try {
            this.f708a = "create table if not exists system(Id INTEGER primary key autoincrement, key TEXT, timeStamp INTEGER, count INTEGER)";
            sQLiteDatabase.execSQL(this.f708a);
            return true;
        } catch (SQLException e) {
            C1536bw.m777e("create system table error!");
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m800c(SQLiteDatabase sQLiteDatabase) throws Throwable {
        try {
            this.f708a = "create table if not exists aggregated_cache(Id INTEGER primary key autoincrement, key TEXT, totalTimestamp TEXT, value INTEGER, count INTEGER, label TEXT, timeWindowNum TEXT)";
            sQLiteDatabase.execSQL(this.f708a);
            this.f708a = "create table if not exists aggregated(Id INTEGER primary key autoincrement, key TEXT, totalTimestamp TEXT, value INTEGER, count INTEGER, label TEXT, timeWindowNum TEXT)";
            sQLiteDatabase.execSQL(this.f708a);
            return true;
        } catch (SQLException e) {
            C1536bw.m777e("create aggregated table error!");
            return false;
        }
    }
}
