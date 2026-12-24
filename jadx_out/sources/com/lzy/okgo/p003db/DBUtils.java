package com.lzy.okgo.p003db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.lzy.okgo.utils.OkLogger;

/* JADX INFO: loaded from: classes12.dex */
public class DBUtils {
    public static boolean isNeedUpgradeTable(SQLiteDatabase db, TableEntity table) {
        if (!isTableExists(db, table.tableName)) {
            return true;
        }
        Cursor cursor = db.rawQuery("select * from " + table.tableName, null);
        if (cursor == null) {
            return false;
        }
        try {
            int columnCount = table.getColumnCount();
            if (columnCount != cursor.getColumnCount()) {
                return true;
            }
            for (int i = 0; i < columnCount; i++) {
                if (table.getColumnIndex(cursor.getColumnName(i)) == -1) {
                    return true;
                }
            }
            return false;
        } finally {
            cursor.close();
        }
    }

    public static boolean isTableExists(SQLiteDatabase db, String tableName) {
        if (tableName == null || db == null || !db.isOpen()) {
            return false;
        }
        Cursor cursor = null;
        int count = 0;
        try {
            try {
                cursor = db.rawQuery("SELECT COUNT(*) FROM sqlite_master WHERE type = ? AND name = ?", new String[]{"table", tableName});
                if (cursor.moveToFirst()) {
                    count = cursor.getInt(0);
                    if (cursor != null) {
                        cursor.close();
                    }
                } else {
                    if (cursor == null) {
                        return false;
                    }
                    cursor.close();
                    return false;
                }
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
                if (cursor != null) {
                    cursor.close();
                }
            }
            return count > 0;
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public static boolean isFieldExists(SQLiteDatabase db, String tableName, String fieldName) {
        boolean z = false;
        if (tableName != null && db != null && fieldName != null && db.isOpen()) {
            Cursor cursor = null;
            try {
                try {
                    cursor = db.rawQuery("SELECT * FROM " + tableName + " LIMIT 0", null);
                    if (cursor != null && cursor.getColumnIndex(fieldName) != -1) {
                        z = true;
                    }
                } catch (Exception e) {
                    OkLogger.printStackTrace(e);
                }
            } finally {
                if (cursor != null) {
                    cursor.close();
                }
            }
        }
        return z;
    }
}
