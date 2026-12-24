package com.umeng.analytics.pro;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.w */
/* JADX INFO: compiled from: UMStoreManager.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1606w {

    /* JADX INFO: renamed from: a */
    public static final int f1023a = 2049;

    /* JADX INFO: renamed from: b */
    public static final int f1024b = 2050;

    /* JADX INFO: renamed from: c */
    private static Context f1025c = null;

    /* JADX INFO: renamed from: d */
    private static String f1026d = null;

    /* JADX INFO: renamed from: e */
    private static final String f1027e = "umeng+";

    /* JADX INFO: renamed from: f */
    private static final String f1028f = "ek__id";

    /* JADX INFO: renamed from: g */
    private static final String f1029g = "ek_key";

    /* JADX INFO: renamed from: h */
    private List<String> f1030h;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.w$a */
    /* JADX INFO: compiled from: UMStoreManager.java */
    public enum a {
        AUTOPAGE,
        PAGE,
        BEGIN,
        END,
        NEWSESSION
    }

    /* synthetic */ C1606w(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.w$b */
    /* JADX INFO: compiled from: UMStoreManager.java */
    private static class b {

        /* JADX INFO: renamed from: a */
        private static final C1606w f1037a = new C1606w(null);

        private b() {
        }
    }

    private C1606w() {
        this.f1030h = new ArrayList();
        if (f1025c != null) {
            m1177b();
            this.f1030h.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C1606w m1174a(Context context) {
        f1025c = context;
        return b.f1037a;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public void m1182a(JSONArray jSONArray) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        SQLiteDatabase sQLiteDatabaseM1166a = null;
        try {
            try {
                try {
                    sQLiteDatabaseM1166a = C1604u.m1164a(f1025c).m1166a();
                    sQLiteDatabaseM1166a.beginTransaction();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            ContentValues contentValues = new ContentValues();
                            String strOptString = jSONObject.optString("__i");
                            if (TextUtils.isEmpty(strOptString)) {
                                strOptString = C1515bb.m329g(f1025c);
                                if (TextUtils.isEmpty(strOptString)) {
                                    strOptString = "";
                                }
                            }
                            contentValues.put("__i", strOptString);
                            contentValues.put("__e", jSONObject.optString("id"));
                            contentValues.put("__t", Integer.valueOf(jSONObject.optInt("__t")));
                            jSONObject.remove("__i");
                            jSONObject.remove("__t");
                            contentValues.put("__s", m1180a(jSONObject.toString()));
                            sQLiteDatabaseM1166a.insert("__et", null, contentValues);
                        } catch (Exception e) {
                        }
                    }
                    sQLiteDatabaseM1166a.setTransactionSuccessful();
                    if (sQLiteDatabaseM1166a != null) {
                        try {
                            sQLiteDatabaseM1166a.endTransaction();
                        } catch (Throwable th2) {
                        }
                    }
                    C1604u.m1164a(f1025c).m1167b();
                } catch (Throwable th3) {
                    sQLiteDatabase = sQLiteDatabaseM1166a;
                    th = th3;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable th4) {
                        }
                    }
                    C1604u.m1164a(f1025c).m1167b();
                    throw th;
                }
            } catch (Throwable th5) {
                sQLiteDatabase = null;
                th = th5;
                if (sQLiteDatabase != null) {
                    sQLiteDatabase.endTransaction();
                }
                C1604u.m1164a(f1025c).m1167b();
                throw th;
            }
        } catch (SQLiteDatabaseCorruptException e2) {
            C1605v.m1173b(f1025c);
            if (0 != 0) {
                try {
                    sQLiteDatabaseM1166a.endTransaction();
                } catch (Throwable th6) {
                }
            }
            C1604u.m1164a(f1025c).m1167b();
        } catch (Throwable th7) {
            if (0 != 0) {
                try {
                    sQLiteDatabaseM1166a.endTransaction();
                } catch (Throwable th8) {
                }
            }
            C1604u.m1164a(f1025c).m1167b();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m1184a(String str, String str2, int i) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        SQLiteDatabase sQLiteDatabaseM1166a = null;
        try {
            try {
                try {
                    sQLiteDatabaseM1166a = C1604u.m1164a(f1025c).m1166a();
                    sQLiteDatabaseM1166a.beginTransaction();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("__i", str);
                    String strM1180a = m1180a(str2);
                    if (!TextUtils.isEmpty(strM1180a)) {
                        contentValues.put("__a", strM1180a);
                        contentValues.put("__t", Integer.valueOf(i));
                        sQLiteDatabaseM1166a.insert("__er", null, contentValues);
                    }
                    sQLiteDatabaseM1166a.setTransactionSuccessful();
                    if (sQLiteDatabaseM1166a != null) {
                        try {
                            sQLiteDatabaseM1166a.endTransaction();
                        } catch (Throwable th2) {
                        }
                    }
                    C1604u.m1164a(f1025c).m1167b();
                    return false;
                } catch (Throwable th3) {
                    sQLiteDatabase = null;
                    th = th3;
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable th4) {
                        }
                    }
                    C1604u.m1164a(f1025c).m1167b();
                    throw th;
                }
            } catch (SQLiteDatabaseCorruptException e) {
                C1605v.m1173b(f1025c);
                if (0 != 0) {
                    try {
                        sQLiteDatabaseM1166a.endTransaction();
                    } catch (Throwable th5) {
                    }
                }
                C1604u.m1164a(f1025c).m1167b();
                return false;
            } catch (Throwable th6) {
                if (0 != 0) {
                    try {
                        sQLiteDatabaseM1166a.endTransaction();
                    } catch (Throwable th7) {
                    }
                }
                C1604u.m1164a(f1025c).m1167b();
                return false;
            }
        } catch (Throwable th8) {
            sQLiteDatabase = sQLiteDatabaseM1166a;
            th = th8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x022f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x022a  */
    /* JADX INFO: renamed from: a */
    public boolean m1185a(String str, JSONObject jSONObject, a aVar) throws Throwable {
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabaseM1166a;
        JSONObject jSONObject2;
        String str2;
        Cursor cursor = null;
        String strM1186b = null;
        cursor = null;
        SQLiteDatabase sQLiteDatabase = null;
        if (jSONObject != null) {
            try {
                sQLiteDatabaseM1166a = C1604u.m1164a(f1025c).m1166a();
                try {
                    sQLiteDatabaseM1166a.beginTransaction();
                    if (aVar == a.BEGIN) {
                        long jLongValue = ((Long) jSONObject.get("__e")).longValue();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("__ii", str);
                        contentValues.put("__e", String.valueOf(jLongValue));
                        sQLiteDatabaseM1166a.insert("__sd", null, contentValues);
                        cursorRawQuery = null;
                    } else if (aVar == a.END) {
                        sQLiteDatabaseM1166a.execSQL("update __sd set __f=\"" + ((Long) jSONObject.get("__f")).longValue() + "\" where __ii=\"" + str + "\"");
                        cursorRawQuery = null;
                    } else if (aVar == a.PAGE) {
                        m1175a(str, jSONObject, sQLiteDatabaseM1166a, "__a");
                        cursorRawQuery = null;
                    } else if (aVar == a.AUTOPAGE) {
                        m1175a(str, jSONObject, sQLiteDatabaseM1166a, "__b");
                        cursorRawQuery = null;
                    } else if (aVar == a.NEWSESSION) {
                        try {
                            jSONObject2 = jSONObject.getJSONObject("__d");
                        } catch (Exception e) {
                            jSONObject2 = null;
                        }
                        if (jSONObject2 != null) {
                            cursorRawQuery = sQLiteDatabaseM1166a.rawQuery("select __d from __sd where __ii=\"" + str + "\"", null);
                            if (cursorRawQuery != null) {
                                while (cursorRawQuery.moveToNext()) {
                                    try {
                                        strM1186b = m1186b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__d")));
                                    } catch (SQLiteDatabaseCorruptException e2) {
                                        sQLiteDatabase = sQLiteDatabaseM1166a;
                                        try {
                                            C1605v.m1173b(f1025c);
                                            if (cursorRawQuery != null) {
                                                cursorRawQuery.close();
                                            }
                                            if (sQLiteDatabase != null) {
                                                try {
                                                    sQLiteDatabase.endTransaction();
                                                } catch (Throwable th) {
                                                }
                                            }
                                            C1604u.m1164a(f1025c).m1167b();
                                        } catch (Throwable th2) {
                                            sQLiteDatabaseM1166a = sQLiteDatabase;
                                            cursor = cursorRawQuery;
                                            th = th2;
                                            if (cursor != null) {
                                                cursor.close();
                                            }
                                            if (sQLiteDatabaseM1166a != null) {
                                                try {
                                                    sQLiteDatabaseM1166a.endTransaction();
                                                } catch (Throwable th3) {
                                                }
                                            }
                                            C1604u.m1164a(f1025c).m1167b();
                                            throw th;
                                        }
                                    } catch (Throwable th4) {
                                        cursor = cursorRawQuery;
                                        th = th4;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabaseM1166a != null) {
                                            sQLiteDatabaseM1166a.endTransaction();
                                        }
                                        C1604u.m1164a(f1025c).m1167b();
                                        throw th;
                                    }
                                }
                                str2 = strM1186b;
                            } else {
                                str2 = null;
                            }
                        } else {
                            str2 = null;
                            cursorRawQuery = null;
                        }
                        if (jSONObject2 != null) {
                            try {
                                JSONArray jSONArray = new JSONArray();
                                if (!TextUtils.isEmpty(str2)) {
                                    jSONArray = new JSONArray(str2);
                                }
                                jSONArray.put(jSONObject2);
                                String strM1180a = m1180a(jSONArray.toString());
                                if (!TextUtils.isEmpty(strM1180a)) {
                                    sQLiteDatabaseM1166a.execSQL("update  __sd set __d=\"" + strM1180a + "\" where __ii=\"" + str + "\"");
                                }
                            } catch (Exception e3) {
                            }
                        }
                        try {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("__c");
                            if (jSONObject3 != null) {
                                String strM1180a2 = m1180a(jSONObject3.toString());
                                if (!TextUtils.isEmpty(strM1180a2)) {
                                    sQLiteDatabaseM1166a.execSQL("update  __sd set __c=\"" + strM1180a2 + "\" where __ii=\"" + str + "\"");
                                }
                            }
                        } catch (Exception e4) {
                        }
                        try {
                            sQLiteDatabaseM1166a.execSQL("update  __sd set __f=\"" + String.valueOf(jSONObject.getLong("__f")) + "\" where __ii=\"" + str + "\"");
                        } catch (Exception e5) {
                        }
                    } else {
                        cursorRawQuery = null;
                    }
                    sQLiteDatabaseM1166a.setTransactionSuccessful();
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    if (sQLiteDatabaseM1166a != null) {
                        try {
                            sQLiteDatabaseM1166a.endTransaction();
                        } catch (Throwable th5) {
                        }
                    }
                    C1604u.m1164a(f1025c).m1167b();
                } catch (SQLiteDatabaseCorruptException e6) {
                    cursorRawQuery = null;
                    sQLiteDatabase = sQLiteDatabaseM1166a;
                } catch (Throwable th6) {
                    th = th6;
                }
            } catch (SQLiteDatabaseCorruptException e7) {
                cursorRawQuery = null;
            } catch (Throwable th7) {
                cursorRawQuery = null;
                sQLiteDatabaseM1166a = null;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m1175a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase, String str2) throws Throwable {
        Cursor cursorRawQuery;
        String str3;
        Cursor cursor = null;
        String strM1186b = null;
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery("select " + str2 + " from __sd where __ii=\"" + str + "\"", null);
            if (cursorRawQuery != null) {
                while (cursorRawQuery.moveToNext()) {
                    try {
                        strM1186b = m1186b(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(str2)));
                    } catch (Throwable th) {
                        cursor = cursorRawQuery;
                        th = th;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                str3 = strM1186b;
            } else {
                str3 = null;
            }
            JSONArray jSONArray = new JSONArray();
            if (!TextUtils.isEmpty(str3)) {
                jSONArray = new JSONArray(str3);
            }
            jSONArray.put(jSONObject);
            String strM1180a = m1180a(jSONArray.toString());
            if (!TextUtils.isEmpty(strM1180a)) {
                sQLiteDatabase.execSQL("update __sd set " + str2 + "=\"" + strM1180a + "\" where __ii=\"" + str + "\"");
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public JSONObject m1181a() throws Throwable {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        m1179c(jSONObject2);
        m1178b(jSONObject2);
        m1176a(jSONObject2);
        try {
            if (jSONObject2.length() > 0) {
                jSONObject.put("body", jSONObject2);
            }
        } catch (Throwable th) {
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x00da A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d5  */
    /* JADX INFO: renamed from: a */
    private void m1176a(JSONObject jSONObject) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM1166a;
        Throwable th;
        Cursor cursorRawQuery;
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor = null;
        try {
            sQLiteDatabaseM1166a = C1604u.m1164a(f1025c).m1166a();
            try {
                sQLiteDatabaseM1166a.beginTransaction();
                cursorRawQuery = sQLiteDatabaseM1166a.rawQuery("select *  from __et", null);
                if (cursorRawQuery != null) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        while (cursorRawQuery.moveToNext()) {
                            int i = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("__t"));
                            String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__i"));
                            String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__s"));
                            if ("".equals(string)) {
                                string = C1515bb.m325a();
                            }
                            switch (i) {
                                case 2049:
                                    if (!TextUtils.isEmpty(string2)) {
                                        JSONObject jSONObject4 = new JSONObject(m1186b(string2));
                                        JSONArray jSONArrayOptJSONArray = jSONObject2.has(string) ? jSONObject2.optJSONArray(string) : new JSONArray();
                                        jSONArrayOptJSONArray.put(jSONObject4);
                                        jSONObject2.put(string, jSONArrayOptJSONArray);
                                    }
                                    break;
                                case 2050:
                                    if (!TextUtils.isEmpty(string2)) {
                                        JSONObject jSONObject5 = new JSONObject(m1186b(string2));
                                        JSONArray jSONArrayOptJSONArray2 = jSONObject3.has(string) ? jSONObject3.optJSONArray(string) : new JSONArray();
                                        jSONArrayOptJSONArray2.put(jSONObject5);
                                        jSONObject3.put(string, jSONArrayOptJSONArray2);
                                    }
                                    break;
                            }
                        }
                        if (jSONObject2.length() > 0) {
                            JSONArray jSONArray = new JSONArray();
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                JSONObject jSONObject6 = new JSONObject();
                                String next = itKeys.next();
                                jSONObject6.put(next, new JSONArray(jSONObject2.optString(next)));
                                if (jSONObject6.length() > 0) {
                                    jSONArray.put(jSONObject6);
                                }
                            }
                            if (jSONArray.length() > 0) {
                                jSONObject.put("ekv", jSONArray);
                            }
                        }
                        if (jSONObject3.length() > 0) {
                            JSONArray jSONArray2 = new JSONArray();
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                JSONObject jSONObject7 = new JSONObject();
                                String next2 = itKeys2.next();
                                jSONObject7.put(next2, new JSONArray(jSONObject3.optString(next2)));
                                if (jSONObject7.length() > 0) {
                                    jSONArray2.put(jSONObject7);
                                }
                            }
                            if (jSONArray2.length() > 0) {
                                jSONObject.put("gkv", jSONArray2);
                            }
                        }
                    } catch (SQLiteDatabaseCorruptException e) {
                        cursor = cursorRawQuery;
                        sQLiteDatabase = sQLiteDatabaseM1166a;
                        try {
                            C1605v.m1173b(f1025c);
                            if (cursor != null) {
                                cursor.close();
                            }
                            if (sQLiteDatabase != null) {
                                try {
                                    sQLiteDatabase.endTransaction();
                                } catch (Throwable th2) {
                                }
                            }
                            C1604u.m1164a(f1025c).m1167b();
                            return;
                        } catch (Throwable th3) {
                            sQLiteDatabaseM1166a = sQLiteDatabase;
                            cursorRawQuery = cursor;
                            th = th3;
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            if (sQLiteDatabaseM1166a != null) {
                                try {
                                    sQLiteDatabaseM1166a.endTransaction();
                                } catch (Throwable th4) {
                                }
                            }
                            C1604u.m1164a(f1025c).m1167b();
                            throw th;
                        }
                    } catch (Throwable th5) {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        if (sQLiteDatabaseM1166a != null) {
                            try {
                                sQLiteDatabaseM1166a.endTransaction();
                            } catch (Throwable th6) {
                            }
                        }
                        C1604u.m1164a(f1025c).m1167b();
                        return;
                    }
                }
                sQLiteDatabaseM1166a.setTransactionSuccessful();
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                if (sQLiteDatabaseM1166a != null) {
                    try {
                        sQLiteDatabaseM1166a.endTransaction();
                    } catch (Throwable th7) {
                    }
                }
                C1604u.m1164a(f1025c).m1167b();
            } catch (SQLiteDatabaseCorruptException e2) {
                sQLiteDatabase = sQLiteDatabaseM1166a;
            } catch (Throwable th8) {
                cursorRawQuery = null;
            }
        } catch (SQLiteDatabaseCorruptException e3) {
            sQLiteDatabase = null;
        } catch (Throwable th9) {
            sQLiteDatabaseM1166a = null;
            th = th9;
            cursorRawQuery = null;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00bd: MOVE (r2 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:56:0x00bc */
    /* JADX INFO: renamed from: b */
    private void m1178b(JSONObject jSONObject) throws Throwable {
        SQLiteDatabase sQLiteDatabaseM1166a;
        SQLiteDatabase sQLiteDatabase;
        Throwable th;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursor2 = null;
        try {
            try {
                sQLiteDatabaseM1166a = C1604u.m1164a(f1025c).m1166a();
                try {
                    try {
                        sQLiteDatabaseM1166a.beginTransaction();
                        Cursor cursorRawQuery = sQLiteDatabaseM1166a.rawQuery("select *  from __er", null);
                        if (cursorRawQuery != null) {
                            JSONArray jSONArray = new JSONArray();
                            while (cursorRawQuery.moveToNext()) {
                                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__a"));
                                if (!TextUtils.isEmpty(string)) {
                                    jSONArray.put(new JSONObject(m1186b(string)));
                                }
                            }
                            if (jSONArray.length() > 0) {
                                jSONObject.put("error", jSONArray);
                            }
                        }
                        sQLiteDatabaseM1166a.setTransactionSuccessful();
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        if (sQLiteDatabaseM1166a != null) {
                            try {
                                sQLiteDatabaseM1166a.endTransaction();
                            } catch (Throwable th2) {
                            }
                        }
                        C1604u.m1164a(f1025c).m1167b();
                    } catch (Throwable th3) {
                        sQLiteDatabase = sQLiteDatabaseM1166a;
                        cursor = null;
                        th = th3;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Throwable th4) {
                            }
                        }
                        C1604u.m1164a(f1025c).m1167b();
                        throw th;
                    }
                } catch (SQLiteDatabaseCorruptException e) {
                    C1605v.m1173b(f1025c);
                    if (0 != 0) {
                        cursor2.close();
                    }
                    if (sQLiteDatabaseM1166a != null) {
                        try {
                            sQLiteDatabaseM1166a.endTransaction();
                        } catch (Throwable th5) {
                        }
                    }
                    C1604u.m1164a(f1025c).m1167b();
                } catch (Throwable th6) {
                    if (0 != 0) {
                        cursor2.close();
                    }
                    if (sQLiteDatabaseM1166a != null) {
                        try {
                            sQLiteDatabaseM1166a.endTransaction();
                        } catch (Throwable th7) {
                        }
                    }
                    C1604u.m1164a(f1025c).m1167b();
                }
            } catch (Throwable th8) {
                sQLiteDatabase = sQLiteDatabase2;
                cursor = null;
                th = th8;
            }
        } catch (SQLiteDatabaseCorruptException e2) {
            sQLiteDatabaseM1166a = null;
        } catch (Throwable th9) {
            sQLiteDatabaseM1166a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m1179c(JSONObject jSONObject) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        Cursor cursor;
        Throwable th;
        SQLiteDatabase sQLiteDatabaseM1166a = null;
        Cursor cursorRawQuery = null;
        try {
            try {
                try {
                    sQLiteDatabaseM1166a = C1604u.m1164a(f1025c).m1166a();
                    try {
                        sQLiteDatabaseM1166a.beginTransaction();
                        cursorRawQuery = sQLiteDatabaseM1166a.rawQuery("select *  from __sd", null);
                        if (cursorRawQuery != null) {
                            JSONArray jSONArray = new JSONArray();
                            this.f1030h.clear();
                            while (cursorRawQuery.moveToNext()) {
                                JSONObject jSONObject2 = new JSONObject();
                                String string = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__f"));
                                String string2 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__e"));
                                if (!TextUtils.isEmpty(string) && !TextUtils.isEmpty(string2) && Long.parseLong(string) - Long.parseLong(string2) > 0) {
                                    String string3 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__a"));
                                    String string4 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__b"));
                                    String string5 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__c"));
                                    String string6 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__d"));
                                    String string7 = cursorRawQuery.getString(cursorRawQuery.getColumnIndex("__ii"));
                                    this.f1030h.add(string7);
                                    jSONObject2.put("id", string7);
                                    jSONObject2.put("start_time", string2);
                                    jSONObject2.put("end_time", string);
                                    jSONObject2.put("duration", Long.parseLong(string) - Long.parseLong(string2));
                                    if (!TextUtils.isEmpty(string3)) {
                                        jSONObject2.put("pages", new JSONArray(m1186b(string3)));
                                    }
                                    if (!TextUtils.isEmpty(string4)) {
                                        jSONObject2.put("autopages", new JSONArray(m1186b(string4)));
                                    }
                                    if (!TextUtils.isEmpty(string5)) {
                                        jSONObject2.put("traffic", new JSONObject(m1186b(string5)));
                                    }
                                    if (!TextUtils.isEmpty(string6)) {
                                        jSONObject2.put("locations", new JSONArray(m1186b(string6)));
                                    }
                                    if (jSONObject2.length() > 0) {
                                        jSONArray.put(jSONObject2);
                                    }
                                }
                            }
                            if (jSONArray.length() > 0) {
                                jSONObject.put("sessions", jSONArray);
                            }
                        }
                        sQLiteDatabaseM1166a.setTransactionSuccessful();
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        if (sQLiteDatabaseM1166a != null) {
                            try {
                                sQLiteDatabaseM1166a.endTransaction();
                            } catch (Throwable th2) {
                            }
                        }
                        C1604u.m1164a(f1025c).m1167b();
                    } catch (Throwable th3) {
                        sQLiteDatabase = sQLiteDatabaseM1166a;
                        cursor = null;
                        th = th3;
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (sQLiteDatabase != null) {
                            try {
                                sQLiteDatabase.endTransaction();
                            } catch (Throwable th4) {
                            }
                        }
                        C1604u.m1164a(f1025c).m1167b();
                        throw th;
                    }
                } catch (Throwable th5) {
                    sQLiteDatabase = sQLiteDatabaseM1166a;
                    cursor = cursorRawQuery;
                    th = th5;
                }
            } catch (Throwable th6) {
                sQLiteDatabase = null;
                cursor = null;
                th = th6;
            }
        } catch (SQLiteDatabaseCorruptException e) {
            C1605v.m1173b(f1025c);
            if (0 != 0) {
                cursorRawQuery.close();
            }
            if (0 != 0) {
                try {
                    sQLiteDatabaseM1166a.endTransaction();
                } catch (Throwable th7) {
                }
            }
            C1604u.m1164a(f1025c).m1167b();
        } catch (Throwable th8) {
            if (0 != 0) {
                cursorRawQuery.close();
            }
            if (0 != 0) {
                try {
                    sQLiteDatabaseM1166a.endTransaction();
                } catch (Throwable th9) {
                }
            }
            C1604u.m1164a(f1025c).m1167b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public void m1183a(boolean z, boolean z2) {
        SQLiteDatabase sQLiteDatabaseM1166a;
        Throwable th;
        SQLiteDatabase sQLiteDatabase = null;
        try {
            sQLiteDatabaseM1166a = C1604u.m1164a(f1025c).m1166a();
            try {
                sQLiteDatabaseM1166a.beginTransaction();
                sQLiteDatabaseM1166a.execSQL("delete from __er");
                sQLiteDatabaseM1166a.execSQL("delete from __et");
                if (!z2) {
                    if (this.f1030h.size() > 0) {
                        for (int i = 0; i < this.f1030h.size(); i++) {
                            sQLiteDatabaseM1166a.execSQL("delete from __sd where __ii=\"" + this.f1030h.get(i) + "\"");
                        }
                    }
                    this.f1030h.clear();
                } else if (z) {
                    sQLiteDatabaseM1166a.execSQL("delete from __sd");
                }
                sQLiteDatabaseM1166a.setTransactionSuccessful();
                if (sQLiteDatabaseM1166a != null) {
                    try {
                        sQLiteDatabaseM1166a.endTransaction();
                    } catch (Throwable th2) {
                    }
                }
                C1604u.m1164a(f1025c).m1167b();
            } catch (SQLiteDatabaseCorruptException e) {
                sQLiteDatabase = sQLiteDatabaseM1166a;
                try {
                    C1605v.m1173b(f1025c);
                    if (sQLiteDatabase != null) {
                        try {
                            sQLiteDatabase.endTransaction();
                        } catch (Throwable th3) {
                        }
                    }
                    C1604u.m1164a(f1025c).m1167b();
                } catch (Throwable th4) {
                    sQLiteDatabaseM1166a = sQLiteDatabase;
                    th = th4;
                    if (sQLiteDatabaseM1166a != null) {
                        try {
                            sQLiteDatabaseM1166a.endTransaction();
                        } catch (Throwable th5) {
                        }
                    }
                    C1604u.m1164a(f1025c).m1167b();
                    throw th;
                }
            } catch (Throwable th6) {
                if (sQLiteDatabaseM1166a != null) {
                    try {
                        sQLiteDatabaseM1166a.endTransaction();
                    } catch (Throwable th7) {
                    }
                }
                C1604u.m1164a(f1025c).m1167b();
            }
        } catch (SQLiteDatabaseCorruptException e2) {
        } catch (Throwable th8) {
            sQLiteDatabaseM1166a = null;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m1177b() {
        try {
            if (TextUtils.isEmpty(f1026d)) {
                SharedPreferences sharedPreferencesM303a = C1512az.m303a(f1025c);
                String string = sharedPreferencesM303a.getString("ek__id", null);
                if (TextUtils.isEmpty(string)) {
                    string = C1533bt.m696A(f1025c);
                    if (!TextUtils.isEmpty(string)) {
                        sharedPreferencesM303a.edit().putString("ek__id", string).commit();
                    }
                }
                if (!TextUtils.isEmpty(string)) {
                    String strSubstring = string.substring(1, 9);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < strSubstring.length(); i++) {
                        char cCharAt = strSubstring.charAt(i);
                        if (Character.isDigit(cCharAt)) {
                            if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                                sb.append(0);
                            } else {
                                sb.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                            }
                        } else {
                            sb.append(cCharAt);
                        }
                    }
                    f1026d = sb.toString();
                }
                if (!TextUtils.isEmpty(f1026d)) {
                    f1026d += new StringBuilder(f1026d).reverse().toString();
                    String string2 = sharedPreferencesM303a.getString("ek_key", null);
                    if (TextUtils.isEmpty(string2)) {
                        sharedPreferencesM303a.edit().putString("ek_key", m1180a("umeng+")).commit();
                    } else if (!"umeng+".equals(m1186b(string2))) {
                        m1183a(true, false);
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: a */
    public String m1180a(String str) {
        try {
            if (!TextUtils.isEmpty(f1026d)) {
                return Base64.encodeToString(C1531br.m686a(str.getBytes(), f1026d.getBytes()), 0);
            }
            return str;
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m1186b(String str) {
        try {
            if (!TextUtils.isEmpty(f1026d)) {
                return new String(C1531br.m689b(Base64.decode(str.getBytes(), 0), f1026d.getBytes()));
            }
            return str;
        } catch (Exception e) {
            return null;
        }
    }
}
