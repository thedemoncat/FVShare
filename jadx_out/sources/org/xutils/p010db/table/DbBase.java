package org.xutils.p010db.table;

import android.database.Cursor;
import android.text.TextUtils;
import java.util.HashMap;
import org.xutils.DbManager;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.p010db.sqlite.SqlInfo;
import org.xutils.p010db.sqlite.SqlInfoBuilder;
import org.xutils.p011ex.DbException;

/* JADX INFO: loaded from: classes51.dex */
public abstract class DbBase implements DbManager {
    private final HashMap<Class<?>, TableEntity<?>> tableMap = new HashMap<>();

    @Override // org.xutils.DbManager
    public <T> TableEntity<T> getTable(Class<T> entityType) throws DbException {
        TableEntity<T> table;
        synchronized (this.tableMap) {
            table = (TableEntity) this.tableMap.get(entityType);
            if (table == null) {
                try {
                    table = new TableEntity<>(this, entityType);
                    this.tableMap.put(entityType, table);
                } catch (Throwable ex) {
                    throw new DbException(ex);
                }
            }
        }
        return table;
    }

    @Override // org.xutils.DbManager
    public void dropTable(Class<?> entityType) throws DbException {
        TableEntity<?> table = getTable(entityType);
        if (table.tableIsExist()) {
            execNonQuery("DROP TABLE \"" + table.getName() + "\"");
            table.setCheckedDatabase(false);
            removeTable(entityType);
        }
    }

    @Override // org.xutils.DbManager
    public void dropDb() throws DbException {
        Cursor cursor = execQuery("SELECT name FROM sqlite_master WHERE type='table' AND name<>'sqlite_sequence'");
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    try {
                        try {
                            String tableName = cursor.getString(0);
                            execNonQuery("DROP TABLE " + tableName);
                        } catch (Throwable e) {
                            LogUtil.m1254e(e.getMessage(), e);
                        }
                    } catch (Throwable e2) {
                        throw new DbException(e2);
                    }
                } catch (Throwable th) {
                    IOUtil.closeQuietly(cursor);
                    throw th;
                }
            }
            synchronized (this.tableMap) {
                try {
                    for (TableEntity<?> table : this.tableMap.values()) {
                        table.setCheckedDatabase(false);
                    }
                    this.tableMap.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            IOUtil.closeQuietly(cursor);
        }
    }

    @Override // org.xutils.DbManager
    public void addColumn(Class<?> entityType, String column) throws DbException {
        TableEntity<?> table = getTable(entityType);
        ColumnEntity col = table.getColumnMap().get(column);
        if (col != null) {
            StringBuilder builder = new StringBuilder();
            builder.append("ALTER TABLE ").append("\"").append(table.getName()).append("\"").append(" ADD COLUMN ").append("\"").append(col.getName()).append("\"").append(" ").append(col.getColumnDbType()).append(" ").append(col.getProperty());
            execNonQuery(builder.toString());
        }
    }

    protected void createTableIfNotExist(TableEntity<?> table) throws DbException {
        if (!table.tableIsExist()) {
            synchronized (table.getClass()) {
                if (!table.tableIsExist()) {
                    SqlInfo sqlInfo = SqlInfoBuilder.buildCreateTableSqlInfo(table);
                    execNonQuery(sqlInfo);
                    String execAfterTableCreated = table.getOnCreated();
                    if (!TextUtils.isEmpty(execAfterTableCreated)) {
                        execNonQuery(execAfterTableCreated);
                    }
                    table.setCheckedDatabase(true);
                    DbManager.TableCreateListener listener = getDaoConfig().getTableCreateListener();
                    if (listener != null) {
                        listener.onTableCreated(this, table);
                    }
                }
            }
        }
    }

    protected void removeTable(Class<?> entityType) {
        synchronized (this.tableMap) {
            this.tableMap.remove(entityType);
        }
    }
}
