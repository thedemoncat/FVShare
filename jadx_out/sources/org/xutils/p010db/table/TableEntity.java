package org.xutils.p010db.table;

import android.database.Cursor;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import org.xutils.DbManager;
import org.xutils.common.util.IOUtil;
import org.xutils.p010db.annotation.Table;
import org.xutils.p011ex.DbException;

/* JADX INFO: loaded from: classes51.dex */
public final class TableEntity<T> {
    private volatile boolean checkedDatabase;
    private final LinkedHashMap<String, ColumnEntity> columnMap;
    private Constructor<T> constructor;

    /* JADX INFO: renamed from: db */
    private final DbManager f1213db;
    private Class<T> entityType;

    /* JADX INFO: renamed from: id */
    private ColumnEntity f1214id;
    private final String name;
    private final String onCreated;

    TableEntity(DbManager db, Class<T> entityType) throws Throwable {
        this.f1213db = db;
        this.entityType = entityType;
        this.constructor = entityType.getConstructor(new Class[0]);
        this.constructor.setAccessible(true);
        Table table = (Table) entityType.getAnnotation(Table.class);
        this.name = table.name();
        this.onCreated = table.onCreated();
        this.columnMap = TableUtils.findColumnMap(entityType);
        for (ColumnEntity column : this.columnMap.values()) {
            if (column.isId()) {
                this.f1214id = column;
                return;
            }
        }
    }

    public T createEntity() throws Throwable {
        return this.constructor.newInstance(new Object[0]);
    }

    public boolean tableIsExist() throws DbException {
        if (isCheckedDatabase()) {
            return true;
        }
        Cursor cursor = this.f1213db.execQuery("SELECT COUNT(*) AS c FROM sqlite_master WHERE type='table' AND name='" + this.name + "'");
        try {
            if (cursor != null) {
                try {
                    if (cursor.moveToNext()) {
                        int count = cursor.getInt(0);
                        if (count > 0) {
                            setCheckedDatabase(true);
                            IOUtil.closeQuietly(cursor);
                            return true;
                        }
                    }
                    IOUtil.closeQuietly(cursor);
                } catch (Throwable e) {
                    throw new DbException(e);
                }
            }
            return false;
        } catch (Throwable th) {
            IOUtil.closeQuietly(cursor);
            throw th;
        }
    }

    public DbManager getDb() {
        return this.f1213db;
    }

    public String getName() {
        return this.name;
    }

    public Class<T> getEntityType() {
        return this.entityType;
    }

    public String getOnCreated() {
        return this.onCreated;
    }

    public ColumnEntity getId() {
        return this.f1214id;
    }

    public LinkedHashMap<String, ColumnEntity> getColumnMap() {
        return this.columnMap;
    }

    boolean isCheckedDatabase() {
        return this.checkedDatabase;
    }

    void setCheckedDatabase(boolean checkedDatabase) {
        this.checkedDatabase = checkedDatabase;
    }

    public String toString() {
        return this.name;
    }
}
