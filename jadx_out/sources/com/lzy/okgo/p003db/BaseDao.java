package com.lzy.okgo.p003db;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Pair;
import com.lzy.okgo.utils.OkLogger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BaseDao<T> {
    protected static String TAG;
    protected SQLiteDatabase database;
    protected SQLiteOpenHelper helper;
    protected ReentrantLock lock;

    public interface Action {
        void call(SQLiteDatabase sQLiteDatabase);
    }

    public abstract ContentValues getContentValues(T t);

    public abstract String getTableName();

    public abstract T parseCursorToBean(Cursor cursor);

    public abstract void unInit();

    public BaseDao(SQLiteOpenHelper helper) {
        TAG = getClass().getSimpleName();
        this.lock = new ReentrantLock();
        this.helper = helper;
        this.database = openWriter();
    }

    public SQLiteDatabase openReader() {
        return this.helper.getReadableDatabase();
    }

    public SQLiteDatabase openWriter() {
        return this.helper.getWritableDatabase();
    }

    protected final void closeDatabase(SQLiteDatabase database, Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
        if (database == null || !database.isOpen()) {
            return;
        }
        database.close();
    }

    public boolean insert(T t) {
        boolean z = false;
        if (t != null) {
            long start = System.currentTimeMillis();
            this.lock.lock();
            try {
                try {
                    this.database.beginTransaction();
                    this.database.insert(getTableName(), null, getContentValues(t));
                    this.database.setTransactionSuccessful();
                    z = true;
                    this.database.endTransaction();
                    this.lock.unlock();
                } catch (Exception e) {
                    OkLogger.printStackTrace(e);
                    this.database.endTransaction();
                    this.lock.unlock();
                    OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " insertT");
                }
            } catch (Throwable th) {
                this.database.endTransaction();
                this.lock.unlock();
                throw th;
            }
        }
        return z;
    }

    public long insert(SQLiteDatabase database, T t) {
        return database.insert(getTableName(), null, getContentValues(t));
    }

    public boolean insert(List<T> ts) {
        if (ts == null) {
            return false;
        }
        long start = System.currentTimeMillis();
        this.lock.lock();
        try {
            try {
                this.database.beginTransaction();
                for (T t : ts) {
                    this.database.insert(getTableName(), null, getContentValues(t));
                }
                this.database.setTransactionSuccessful();
                this.database.endTransaction();
                this.lock.unlock();
                return true;
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
                this.database.endTransaction();
                this.lock.unlock();
                OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " insertList");
                return false;
            }
        } catch (Throwable th) {
            this.database.endTransaction();
            this.lock.unlock();
            throw th;
        }
    }

    public boolean insert(SQLiteDatabase database, List<T> ts) {
        try {
            for (T t : ts) {
                database.insert(getTableName(), null, getContentValues(t));
            }
            return true;
        } catch (Exception e) {
            OkLogger.printStackTrace(e);
            return false;
        }
    }

    public boolean deleteAll() {
        return delete(null, null);
    }

    public long deleteAll(SQLiteDatabase database) {
        return delete(database, null, null);
    }

    public boolean delete(String whereClause, String[] whereArgs) {
        boolean z;
        long start = System.currentTimeMillis();
        this.lock.lock();
        try {
            try {
                this.database.beginTransaction();
                this.database.delete(getTableName(), whereClause, whereArgs);
                this.database.setTransactionSuccessful();
                z = true;
                this.database.endTransaction();
                this.lock.unlock();
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
                this.database.endTransaction();
                this.lock.unlock();
                OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " delete");
                z = false;
            }
            return z;
        } catch (Throwable th) {
            this.database.endTransaction();
            this.lock.unlock();
            throw th;
        }
    }

    public long delete(SQLiteDatabase database, String whereClause, String[] whereArgs) {
        return database.delete(getTableName(), whereClause, whereArgs);
    }

    public boolean deleteList(List<Pair<String, String[]>> where) {
        long start = System.currentTimeMillis();
        this.lock.lock();
        try {
            try {
                this.database.beginTransaction();
                for (Pair<String, String[]> pair : where) {
                    this.database.delete(getTableName(), (String) pair.first, (String[]) pair.second);
                }
                this.database.setTransactionSuccessful();
                this.database.endTransaction();
                this.lock.unlock();
                return true;
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
                this.database.endTransaction();
                this.lock.unlock();
                OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " deleteList");
                return false;
            }
        } catch (Throwable th) {
            this.database.endTransaction();
            this.lock.unlock();
            throw th;
        }
    }

    public boolean replace(T t) {
        boolean z = false;
        if (t != null) {
            long start = System.currentTimeMillis();
            this.lock.lock();
            try {
                try {
                    this.database.beginTransaction();
                    this.database.replace(getTableName(), null, getContentValues(t));
                    this.database.setTransactionSuccessful();
                    z = true;
                    this.database.endTransaction();
                    this.lock.unlock();
                } catch (Exception e) {
                    OkLogger.printStackTrace(e);
                    this.database.endTransaction();
                    this.lock.unlock();
                    OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " replaceT");
                }
            } catch (Throwable th) {
                this.database.endTransaction();
                this.lock.unlock();
                throw th;
            }
        }
        return z;
    }

    public long replace(SQLiteDatabase database, T t) {
        return database.replace(getTableName(), null, getContentValues(t));
    }

    public boolean replace(ContentValues contentValues) {
        boolean z;
        long start = System.currentTimeMillis();
        this.lock.lock();
        try {
            try {
                this.database.beginTransaction();
                this.database.replace(getTableName(), null, contentValues);
                this.database.setTransactionSuccessful();
                z = true;
                this.database.endTransaction();
                this.lock.unlock();
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
                this.database.endTransaction();
                this.lock.unlock();
                OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " replaceContentValues");
                z = false;
            }
            return z;
        } catch (Throwable th) {
            this.database.endTransaction();
            this.lock.unlock();
            throw th;
        }
    }

    public long replace(SQLiteDatabase database, ContentValues contentValues) {
        return database.replace(getTableName(), null, contentValues);
    }

    public boolean replace(List<T> ts) {
        if (ts == null) {
            return false;
        }
        long start = System.currentTimeMillis();
        this.lock.lock();
        try {
            try {
                this.database.beginTransaction();
                for (T t : ts) {
                    this.database.replace(getTableName(), null, getContentValues(t));
                }
                this.database.setTransactionSuccessful();
                this.database.endTransaction();
                this.lock.unlock();
                return true;
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
                this.database.endTransaction();
                this.lock.unlock();
                OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " replaceList");
                return false;
            }
        } catch (Throwable th) {
            this.database.endTransaction();
            this.lock.unlock();
            throw th;
        }
    }

    public boolean replace(SQLiteDatabase database, List<T> ts) {
        try {
            for (T t : ts) {
                database.replace(getTableName(), null, getContentValues(t));
            }
            return true;
        } catch (Exception e) {
            OkLogger.printStackTrace(e);
            return false;
        }
    }

    public boolean update(T t, String whereClause, String[] whereArgs) {
        if (t == null) {
            return false;
        }
        long start = System.currentTimeMillis();
        this.lock.lock();
        try {
            try {
                this.database.beginTransaction();
                this.database.update(getTableName(), getContentValues(t), whereClause, whereArgs);
                this.database.setTransactionSuccessful();
                this.database.endTransaction();
                this.lock.unlock();
                return true;
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
                this.database.endTransaction();
                this.lock.unlock();
                OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " updateT");
                return false;
            }
        } catch (Throwable th) {
            this.database.endTransaction();
            this.lock.unlock();
            throw th;
        }
    }

    public long update(SQLiteDatabase database, T t, String whereClause, String[] whereArgs) {
        return database.update(getTableName(), getContentValues(t), whereClause, whereArgs);
    }

    public boolean update(ContentValues contentValues, String whereClause, String[] whereArgs) {
        boolean z;
        long start = System.currentTimeMillis();
        this.lock.lock();
        try {
            try {
                this.database.beginTransaction();
                this.database.update(getTableName(), contentValues, whereClause, whereArgs);
                this.database.setTransactionSuccessful();
                z = true;
                this.database.endTransaction();
                this.lock.unlock();
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
                this.database.endTransaction();
                this.lock.unlock();
                OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " updateContentValues");
                z = false;
            }
            return z;
        } catch (Throwable th) {
            this.database.endTransaction();
            this.lock.unlock();
            throw th;
        }
    }

    public long update(SQLiteDatabase database, ContentValues contentValues, String whereClause, String[] whereArgs) {
        return database.update(getTableName(), contentValues, whereClause, whereArgs);
    }

    public List<T> queryAll(SQLiteDatabase database) {
        return query(database, null, null);
    }

    public List<T> query(SQLiteDatabase database, String selection, String[] selectionArgs) {
        return query(database, null, selection, selectionArgs, null, null, null, null);
    }

    public T queryOne(SQLiteDatabase database, String selection, String[] selectionArgs) {
        List<T> query = query(database, null, selection, selectionArgs, null, null, null, "1");
        if (query.size() > 0) {
            return query.get(0);
        }
        return null;
    }

    public List<T> query(SQLiteDatabase database, String[] columns, String selection, String[] selectionArgs, String groupBy, String having, String orderBy, String limit) {
        List<T> list = new ArrayList<>();
        Cursor cursor = null;
        try {
            cursor = database.query(getTableName(), columns, selection, selectionArgs, groupBy, having, orderBy, limit);
            while (!cursor.isClosed() && cursor.moveToNext()) {
                list.add(parseCursorToBean(cursor));
            }
        } catch (Exception e) {
            OkLogger.printStackTrace(e);
        } finally {
            closeDatabase(null, cursor);
        }
        return list;
    }

    public List<T> queryAll() {
        return query(null, null);
    }

    public List<T> query(String selection, String[] selectionArgs) {
        return query(null, selection, selectionArgs, null, null, null, null);
    }

    public T queryOne(String selection, String[] selectionArgs) {
        long start = System.currentTimeMillis();
        List<T> query = query(null, selection, selectionArgs, null, null, null, "1");
        OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " queryOne");
        if (query.size() > 0) {
            return query.get(0);
        }
        return null;
    }

    public List<T> query(String[] columns, String selection, String[] selectionArgs, String groupBy, String having, String orderBy, String limit) {
        long start = System.currentTimeMillis();
        this.lock.lock();
        List<T> list = new ArrayList<>();
        Cursor cursor = null;
        try {
            try {
                this.database.beginTransaction();
                cursor = this.database.query(getTableName(), columns, selection, selectionArgs, groupBy, having, orderBy, limit);
                while (!cursor.isClosed() && cursor.moveToNext()) {
                    list.add(parseCursorToBean(cursor));
                }
                this.database.setTransactionSuccessful();
                closeDatabase(null, cursor);
                this.database.endTransaction();
                this.lock.unlock();
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
                closeDatabase(null, cursor);
                this.database.endTransaction();
                this.lock.unlock();
            }
            OkLogger.m40v(TAG, (System.currentTimeMillis() - start) + " query");
            return list;
        } catch (Throwable th) {
            closeDatabase(null, cursor);
            this.database.endTransaction();
            this.lock.unlock();
            throw th;
        }
    }

    public void startTransaction(Action action) {
        this.lock.lock();
        try {
            this.database.beginTransaction();
            action.call(this.database);
            this.database.setTransactionSuccessful();
        } catch (Exception e) {
            OkLogger.printStackTrace(e);
        } finally {
            this.database.endTransaction();
            this.lock.unlock();
        }
    }
}
