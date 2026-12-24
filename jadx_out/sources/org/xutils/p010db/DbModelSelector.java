package org.xutils.p010db;

import android.database.Cursor;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.xutils.common.util.IOUtil;
import org.xutils.p010db.sqlite.WhereBuilder;
import org.xutils.p010db.table.DbModel;
import org.xutils.p010db.table.TableEntity;
import org.xutils.p011ex.DbException;

/* JADX INFO: loaded from: classes51.dex */
public final class DbModelSelector {
    private String[] columnExpressions;
    private String groupByColumnName;
    private WhereBuilder having;
    private Selector<?> selector;

    private DbModelSelector(TableEntity<?> table) {
        this.selector = Selector.from(table);
    }

    protected DbModelSelector(Selector<?> selector, String groupByColumnName) {
        this.selector = selector;
        this.groupByColumnName = groupByColumnName;
    }

    protected DbModelSelector(Selector<?> selector, String[] columnExpressions) {
        this.selector = selector;
        this.columnExpressions = columnExpressions;
    }

    static DbModelSelector from(TableEntity<?> table) {
        return new DbModelSelector(table);
    }

    public DbModelSelector where(WhereBuilder whereBuilder) {
        this.selector.where(whereBuilder);
        return this;
    }

    public DbModelSelector where(String columnName, String op, Object value) {
        this.selector.where(columnName, op, value);
        return this;
    }

    public DbModelSelector and(String columnName, String op, Object value) {
        this.selector.and(columnName, op, value);
        return this;
    }

    public DbModelSelector and(WhereBuilder where) {
        this.selector.and(where);
        return this;
    }

    /* JADX INFO: renamed from: or */
    public DbModelSelector m1262or(String columnName, String op, Object value) {
        this.selector.m1264or(columnName, op, value);
        return this;
    }

    /* JADX INFO: renamed from: or */
    public DbModelSelector m1263or(WhereBuilder where) {
        this.selector.m1265or(where);
        return this;
    }

    public DbModelSelector expr(String expr) {
        this.selector.expr(expr);
        return this;
    }

    public DbModelSelector groupBy(String columnName) {
        this.groupByColumnName = columnName;
        return this;
    }

    public DbModelSelector having(WhereBuilder whereBuilder) {
        this.having = whereBuilder;
        return this;
    }

    public DbModelSelector select(String... columnExpressions) {
        this.columnExpressions = columnExpressions;
        return this;
    }

    public DbModelSelector orderBy(String columnName) {
        this.selector.orderBy(columnName);
        return this;
    }

    public DbModelSelector orderBy(String columnName, boolean desc) {
        this.selector.orderBy(columnName, desc);
        return this;
    }

    public DbModelSelector limit(int limit) {
        this.selector.limit(limit);
        return this;
    }

    public DbModelSelector offset(int offset) {
        this.selector.offset(offset);
        return this;
    }

    public TableEntity<?> getTable() {
        return this.selector.getTable();
    }

    public DbModel findFirst() throws DbException {
        DbModel dbModel = null;
        TableEntity<?> table = this.selector.getTable();
        if (table.tableIsExist()) {
            limit(1);
            Cursor cursor = table.getDb().execQuery(toString());
            try {
                if (cursor != null) {
                    try {
                        if (cursor.moveToNext()) {
                            dbModel = CursorUtils.getDbModel(cursor);
                            IOUtil.closeQuietly(cursor);
                        } else {
                            IOUtil.closeQuietly(cursor);
                        }
                    } catch (Throwable e) {
                        throw new DbException(e);
                    }
                }
            } catch (Throwable th) {
                IOUtil.closeQuietly(cursor);
                throw th;
            }
        }
        return dbModel;
    }

    public List<DbModel> findAll() throws Throwable {
        TableEntity<?> table = this.selector.getTable();
        if (!table.tableIsExist()) {
            return null;
        }
        Cursor cursor = table.getDb().execQuery(toString());
        try {
            if (cursor == null) {
                return null;
            }
            try {
                List<DbModel> result = new ArrayList<>();
                while (cursor.moveToNext()) {
                    try {
                        DbModel entity = CursorUtils.getDbModel(cursor);
                        result.add(entity);
                    } catch (Throwable th) {
                        e = th;
                        throw new DbException(e);
                    }
                }
                IOUtil.closeQuietly(cursor);
                return result;
            } catch (Throwable th2) {
                e = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("SELECT ");
        if (this.columnExpressions != null && this.columnExpressions.length > 0) {
            for (String columnExpression : this.columnExpressions) {
                result.append(columnExpression);
                result.append(",");
            }
            result.deleteCharAt(result.length() - 1);
        } else if (!TextUtils.isEmpty(this.groupByColumnName)) {
            result.append(this.groupByColumnName);
        } else {
            result.append("*");
        }
        result.append(" FROM ").append("\"").append(this.selector.getTable().getName()).append("\"");
        WhereBuilder whereBuilder = this.selector.getWhereBuilder();
        if (whereBuilder != null && whereBuilder.getWhereItemSize() > 0) {
            result.append(" WHERE ").append(whereBuilder.toString());
        }
        if (!TextUtils.isEmpty(this.groupByColumnName)) {
            result.append(" GROUP BY ").append("\"").append(this.groupByColumnName).append("\"");
            if (this.having != null && this.having.getWhereItemSize() > 0) {
                result.append(" HAVING ").append(this.having.toString());
            }
        }
        List<Selector.OrderBy> orderByList = this.selector.getOrderByList();
        if (orderByList != null && orderByList.size() > 0) {
            for (int i = 0; i < orderByList.size(); i++) {
                result.append(" ORDER BY ").append(orderByList.get(i).toString()).append(',');
            }
            result.deleteCharAt(result.length() - 1);
        }
        if (this.selector.getLimit() > 0) {
            result.append(" LIMIT ").append(this.selector.getLimit());
            result.append(" OFFSET ").append(this.selector.getOffset());
        }
        return result.toString();
    }
}
