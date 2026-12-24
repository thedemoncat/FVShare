package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.a */
/* JADX INFO: compiled from: CCSQLManager.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1486a {
    /* JADX INFO: renamed from: a */
    public static boolean m143a(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
        try {
            sQLiteDatabase.execSQL("drop table if exists " + str);
            return true;
        } catch (SQLException e) {
            C1536bw.m777e("delete table faild!");
            e.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m148b(SQLiteDatabase sQLiteDatabase, String str) throws Throwable {
        try {
            if (m149c(sQLiteDatabase, str) >= 0) {
                sQLiteDatabase.execSQL("delete from " + str);
            }
            return true;
        } catch (SQLException e) {
            C1536bw.m777e("cleanTableData faild!" + e.toString());
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m149c(SQLiteDatabase sQLiteDatabase, String str) {
        Cursor cursorRawQuery = null;
        int count = 0;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select * from " + str, null);
            count = cursorRawQuery.getCount();
        } catch (Exception e) {
            C1536bw.m777e("count error " + e.toString());
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
        return count;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m144a(SQLiteDatabase sQLiteDatabase, Collection<C1592i> collection) {
        try {
            sQLiteDatabase.beginTransaction();
            if (m149c(sQLiteDatabase, "aggregated_cache") > 0) {
                m148b(sQLiteDatabase, "aggregated_cache");
            }
            Iterator<C1592i> it = collection.iterator();
            while (it.hasNext()) {
                sQLiteDatabase.insert("aggregated_cache", null, m135a(it.next()));
            }
            sQLiteDatabase.setTransactionSuccessful();
            return true;
        } catch (SQLException e) {
            C1536bw.m777e("insert to Aggregated cache table faild!");
            return false;
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m145a(C1589f c1589f, SQLiteDatabase sQLiteDatabase, Collection<C1592i> collection) {
        try {
            sQLiteDatabase.beginTransaction();
            Iterator<C1592i> it = collection.iterator();
            while (it.hasNext()) {
                sQLiteDatabase.insert("aggregated", null, m135a(it.next()));
            }
            sQLiteDatabase.setTransactionSuccessful();
            m148b(sQLiteDatabase, "aggregated_cache");
            c1589f.mo288a("success", false);
            return true;
        } catch (SQLException e) {
            C1536bw.m777e("insert to Aggregated cache table faild!");
            return false;
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m142a(SQLiteDatabase sQLiteDatabase, C1589f c1589f) {
        boolean z = false;
        try {
            try {
                sQLiteDatabase.beginTransaction();
                if (m149c(sQLiteDatabase, "aggregated_cache") <= 0) {
                    c1589f.mo288a("faild", false);
                    sQLiteDatabase.endTransaction();
                } else {
                    sQLiteDatabase.execSQL("insert into aggregated(key, count, value, totalTimestamp, timeWindowNum, label) select key, count, value, totalTimestamp, timeWindowNum, label from aggregated_cache");
                    sQLiteDatabase.setTransactionSuccessful();
                    m148b(sQLiteDatabase, "aggregated_cache");
                    c1589f.mo288a("success", false);
                    sQLiteDatabase.endTransaction();
                    z = true;
                }
            } catch (SQLException e) {
                c1589f.mo288a(false, false);
                C1536bw.m777e("cacheToAggregatedTable happen " + e.toString());
                sQLiteDatabase.endTransaction();
            }
            return z;
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private static ContentValues m135a(C1592i c1592i) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("key", c1592i.m1049a());
        contentValues.put("label", c1592i.m1059c());
        contentValues.put("count", Long.valueOf(c1592i.m1064g()));
        contentValues.put("value", Long.valueOf(c1592i.m1063f()));
        contentValues.put("totalTimestamp", Long.valueOf(c1592i.m1062e()));
        contentValues.put("timeWindowNum", c1592i.m1065h());
        return contentValues;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m147b(SQLiteDatabase sQLiteDatabase, C1589f c1589f) {
        Cursor cursor = null;
        try {
            try {
                HashMap map = new HashMap();
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("select * from aggregated_cache", null);
                while (cursorRawQuery.moveToNext()) {
                    C1592i c1592i = new C1592i();
                    c1592i.m1054a(C1567d.m999b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("key"))));
                    c1592i.m1058b(C1567d.m999b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("label"))));
                    c1592i.m1060c(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("count")));
                    c1592i.m1056b(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("value")));
                    c1592i.m1057b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("timeWindowNum")));
                    c1592i.m1050a(Long.parseLong(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("totalTimestamp"))));
                    map.put(C1567d.m999b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("key"))), c1592i);
                }
                if (map.size() > 0) {
                    c1589f.mo288a(map, false);
                } else {
                    c1589f.mo288a("faild", false);
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
            } catch (SQLException e) {
                c1589f.mo288a(false, false);
                C1536bw.m777e("cacheToMemory happen " + e.toString());
                if (0 != 0) {
                    cursor.close();
                }
            }
            return false;
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m140a(SQLiteDatabase sQLiteDatabase, boolean z, C1589f c1589f) throws Throwable {
        m148b(sQLiteDatabase, "system");
        m148b(sQLiteDatabase, "aggregated");
        if (!z) {
            m148b(sQLiteDatabase, "limitedck");
            c1589f.mo288a("success", false);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m138a(SQLiteDatabase sQLiteDatabase, String str, long j, long j2) {
        try {
            int iM149c = m149c(sQLiteDatabase, "system");
            int iM1126c = C1597n.m1119a().m1126c();
            if (iM149c < iM1126c) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("key", str);
                contentValues.put("timeStamp", Long.valueOf(j2));
                contentValues.put("count", Long.valueOf(j));
                sQLiteDatabase.insert("system", null, contentValues);
            } else if (iM149c == iM1126c) {
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("key", "__meta_ve_of");
                contentValues2.put("timeStamp", Long.valueOf(System.currentTimeMillis()));
                contentValues2.put("count", (Integer) 1);
                sQLiteDatabase.insert("system", null, contentValues2);
            } else {
                m151d(sQLiteDatabase, "__meta_ve_of");
            }
        } catch (SQLException e) {
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m151d(SQLiteDatabase sQLiteDatabase, String str) {
        try {
            sQLiteDatabase.beginTransaction();
            sQLiteDatabase.execSQL("update system set count=count+1 where key like '" + str + "'");
            sQLiteDatabase.setTransactionSuccessful();
        } catch (SQLException e) {
        } finally {
            if (sQLiteDatabase != null) {
                sQLiteDatabase.endTransaction();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m141a(C1589f c1589f, SQLiteDatabase sQLiteDatabase, List<String> list) {
        try {
            sQLiteDatabase.beginTransaction();
            if (m149c(sQLiteDatabase, "limitedck") > 0) {
                m148b(sQLiteDatabase, "limitedck");
            }
            for (String str : list) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("ck", str);
                sQLiteDatabase.insert("limitedck", null, contentValues);
            }
            sQLiteDatabase.setTransactionSuccessful();
            c1589f.mo288a("success", false);
        } catch (SQLException e) {
            C1536bw.m777e("insertToLimitCKTable error " + e.toString());
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m139a(SQLiteDatabase sQLiteDatabase, Map<String, C1594k> map, C1589f c1589f) {
        int i = 0;
        Cursor cursorRawQuery = null;
        try {
            C1594k c1594k = map.get("__ag_of");
            if (c1594k == null) {
                if (cursorRawQuery != null) {
                    return;
                } else {
                    return;
                }
            }
            cursorRawQuery = sQLiteDatabase.rawQuery("select * from system where key=\"__ag_of\"", null);
            cursorRawQuery.moveToFirst();
            long jM1072d = 0;
            while (!cursorRawQuery.isAfterLast()) {
                if (cursorRawQuery.getCount() > 0) {
                    i = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("count"));
                    jM1072d = cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("timeStamp"));
                    sQLiteDatabase.execSQL("delete from system where key=\"__ag_of\"");
                }
                cursorRawQuery.moveToNext();
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("key", c1594k.m1071c());
            contentValues.put("count", Long.valueOf(i == 0 ? c1594k.m1073e() : ((long) i) + c1594k.m1073e()));
            if (jM1072d == 0) {
                jM1072d = c1594k.m1072d();
            }
            contentValues.put("timeStamp", Long.valueOf(jM1072d));
            sQLiteDatabase.insert("system", null, contentValues);
            c1589f.mo288a("success", false);
        } catch (SQLException e) {
            C1536bw.m777e("save to system table error " + e.toString());
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m136a(SQLiteDatabase sQLiteDatabase) throws Throwable {
        Cursor cursorRawQuery;
        String string;
        SQLException e;
        Cursor cursor = null;
        try {
            sQLiteDatabase.beginTransaction();
            if (m149c(sQLiteDatabase, "aggregated_cache") <= 0) {
                string = String.valueOf(0);
                if (0 != 0) {
                    cursor.close();
                }
                sQLiteDatabase.endTransaction();
            } else {
                cursorRawQuery = sQLiteDatabase.rawQuery("select * from aggregated_cache", null);
                try {
                    try {
                        string = cursorRawQuery.moveToLast() ? cursorRawQuery.getString(cursorRawQuery.getColumnIndex("timeWindowNum")) : null;
                        try {
                            sQLiteDatabase.setTransactionSuccessful();
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            sQLiteDatabase.endTransaction();
                        } catch (SQLException e2) {
                            e = e2;
                            C1536bw.m777e("queryLastTimeWindowNumFromCache error " + e.toString());
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (SQLException e3) {
                        string = null;
                        e = e3;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    sQLiteDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (SQLException e4) {
            cursorRawQuery = null;
            string = null;
            e = e4;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
        }
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00db  */
    /* JADX INFO: renamed from: b */
    public static JSONObject m146b(SQLiteDatabase sQLiteDatabase) throws Throwable {
        Cursor cursorRawQuery;
        JSONArray jSONArray;
        Cursor cursor = null;
        try {
            if (m149c(sQLiteDatabase, "aggregated") <= 0) {
                if (0 != 0) {
                    cursor.close();
                }
                return null;
            }
            cursorRawQuery = sQLiteDatabase.rawQuery("select * from aggregated", null);
            try {
                try {
                    JSONObject jSONObject = new JSONObject();
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("key"));
                            if (jSONObject.has(string)) {
                                jSONArray = jSONObject.getJSONArray(string);
                                jSONObject.remove(string);
                            } else {
                                jSONArray = new JSONArray();
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("v_sum", cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("value")));
                            jSONObject2.put("ts_sum", cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("totalTimestamp")));
                            jSONObject2.put("tw_num", Integer.parseInt(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("timeWindowNum"))));
                            jSONObject2.put("count", cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("count")));
                            jSONObject2.put("labels", C1567d.m998a(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("label"))));
                            jSONArray.put(jSONObject2);
                            jSONObject.put(string, jSONArray);
                        } catch (Exception e) {
                        }
                    }
                    if (cursorRawQuery == null) {
                        return jSONObject;
                    }
                    cursorRawQuery.close();
                    return jSONObject;
                } catch (SQLException e2) {
                    e = e2;
                    C1536bw.m777e("readAllAggregatedDataForUpload error " + e.toString());
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (SQLException e3) {
            e = e3;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            cursorRawQuery = null;
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        C1536bw.m777e("readAllAggregatedDataForUpload error " + e.toString());
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a3  */
    /* JADX INFO: renamed from: a */
    public static JSONObject m137a(C1589f c1589f, SQLiteDatabase sQLiteDatabase) throws Throwable {
        Cursor cursor;
        Cursor cursorRawQuery;
        JSONArray jSONArray;
        try {
            JSONObject jSONObject = new JSONObject();
            if (m149c(sQLiteDatabase, "system") > 0) {
                cursorRawQuery = sQLiteDatabase.rawQuery("select * from system", null);
                while (cursorRawQuery.moveToNext()) {
                    try {
                        try {
                            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("key"));
                            if (jSONObject.has(string)) {
                                jSONArray = jSONObject.getJSONArray(string);
                                jSONObject.remove(string);
                            } else {
                                jSONArray = new JSONArray();
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("value", cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("count")));
                            jSONObject2.put("ts", cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("timeStamp")));
                            jSONArray.put(jSONObject2);
                            jSONObject.put(string, jSONArray);
                        } catch (Exception e) {
                        }
                    } catch (SQLException e2) {
                        cursor = cursorRawQuery;
                        e = e2;
                        try {
                            c1589f.mo288a("faild", false);
                            C1536bw.m777e("readAllSystemDataForUpload error " + e.toString());
                            if (cursor == null) {
                                return null;
                            }
                            cursor.close();
                            return null;
                        } catch (Throwable th) {
                            th = th;
                            if (cursor != null) {
                                cursor.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        cursor = cursorRawQuery;
                        th = th2;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
            } else {
                cursorRawQuery = null;
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return jSONObject;
        } catch (SQLException e3) {
            e = e3;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
            cursor = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX INFO: renamed from: c */
    public static List<String> m150c(SQLiteDatabase sQLiteDatabase) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor = null;
        try {
            try {
                if (m149c(sQLiteDatabase, "limitedck") <= 0) {
                    if (0 != 0) {
                        cursor.close();
                    }
                    return null;
                }
                cursorRawQuery = sQLiteDatabase.rawQuery("select * from limitedck", null);
                try {
                    ArrayList arrayList = new ArrayList();
                    while (cursorRawQuery.moveToNext()) {
                        arrayList.add(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("ck")));
                    }
                    if (cursorRawQuery == null) {
                        return arrayList;
                    }
                    cursorRawQuery.close();
                    return arrayList;
                } catch (SQLException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                if (0 != 0) {
                    cursor.close();
                }
                throw th;
            }
        } catch (SQLException e2) {
            e = e2;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
        C1536bw.m777e("loadLimitCKFromDB error " + e.toString());
        if (cursorRawQuery != null) {
            cursorRawQuery.close();
        }
        return null;
    }
}
