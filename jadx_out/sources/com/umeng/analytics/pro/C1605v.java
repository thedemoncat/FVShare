package com.umeng.analytics.pro;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.umeng.analytics.pro.v */
/* JADX INFO: compiled from: UMDBUtils.java */
/* JADX INFO: loaded from: classes10.dex */
class C1605v {
    C1605v() {
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1171a(String str, SQLiteDatabase sQLiteDatabase) {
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

    /* JADX INFO: renamed from: a */
    public static String m1168a(Context context) {
        return "/data/data/" + context.getPackageName() + "/databases/";
    }

    /* JADX INFO: renamed from: a */
    public static String m1169a(List<String> list) {
        return TextUtils.join("!", list);
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m1170a(String str) {
        return new ArrayList(Arrays.asList(str.split("!")));
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m1172b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : list) {
                if (Collections.frequency(arrayList, str) < 1) {
                    arrayList.add(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static void m1173b(Context context) {
        if (context != null) {
            try {
                File file = new File("/data/data/" + context.getPackageName() + "/databases/ua.db");
                if (file != null && file.exists()) {
                    file.delete();
                }
                C1603t.m1157a(context).m1162a();
            } catch (Throwable th) {
            }
        }
    }
}
