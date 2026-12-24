package org.xutils.p010db;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import org.xutils.common.util.IOUtil;
import org.xutils.p010db.sqlite.WhereBuilder;
import org.xutils.p010db.table.DbModel;
import org.xutils.p010db.table.TableEntity;
import org.xutils.p011ex.DbException;

/* JADX INFO: loaded from: classes51.dex */
public final class Selector<T> {
    private int limit = 0;
    private int offset = 0;
    private List<OrderBy> orderByList;
    private final TableEntity<T> table;
    private WhereBuilder whereBuilder;

    private Selector(TableEntity<T> table) {
        this.table = table;
    }

    static <T> Selector<T> from(TableEntity<T> table) {
        return new Selector<>(table);
    }

    public Selector<T> where(WhereBuilder whereBuilder) {
        this.whereBuilder = whereBuilder;
        return this;
    }

    public Selector<T> where(String columnName, String op, Object value) {
        this.whereBuilder = WhereBuilder.m1267b(columnName, op, value);
        return this;
    }

    public Selector<T> and(String columnName, String op, Object value) {
        this.whereBuilder.and(columnName, op, value);
        return this;
    }

    public Selector<T> and(WhereBuilder where) {
        this.whereBuilder.and(where);
        return this;
    }

    /* JADX INFO: renamed from: or */
    public Selector<T> m1264or(String columnName, String op, Object value) {
        this.whereBuilder.m1268or(columnName, op, value);
        return this;
    }

    /* JADX INFO: renamed from: or */
    public Selector m1265or(WhereBuilder where) {
        this.whereBuilder.m1269or(where);
        return this;
    }

    public Selector<T> expr(String expr) {
        if (this.whereBuilder == null) {
            this.whereBuilder = WhereBuilder.m1266b();
        }
        this.whereBuilder.expr(expr);
        return this;
    }

    public DbModelSelector groupBy(String columnName) {
        return new DbModelSelector((Selector<?>) this, columnName);
    }

    public DbModelSelector select(String... columnExpressions) {
        return new DbModelSelector((Selector<?>) this, columnExpressions);
    }

    public Selector<T> orderBy(String columnName) {
        if (this.orderByList == null) {
            this.orderByList = new ArrayList(5);
        }
        this.orderByList.add(new OrderBy(columnName));
        return this;
    }

    public Selector<T> orderBy(String columnName, boolean desc) {
        if (this.orderByList == null) {
            this.orderByList = new ArrayList(5);
        }
        this.orderByList.add(new OrderBy(columnName, desc));
        return this;
    }

    public Selector<T> limit(int limit) {
        this.limit = limit;
        return this;
    }

    public Selector<T> offset(int offset) {
        this.offset = offset;
        return this;
    }

    public TableEntity<T> getTable() {
        return this.table;
    }

    public WhereBuilder getWhereBuilder() {
        return this.whereBuilder;
    }

    public List<OrderBy> getOrderByList() {
        return this.orderByList;
    }

    public int getLimit() {
        return this.limit;
    }

    public int getOffset() {
        return this.offset;
    }

    public T findFirst() throws DbException {
        T t = null;
        if (this.table.tableIsExist()) {
            limit(1);
            Cursor cursorExecQuery = this.table.getDb().execQuery(toString());
            try {
                if (cursorExecQuery != null) {
                    try {
                        if (cursorExecQuery.moveToNext()) {
                            t = (T) CursorUtils.getEntity(this.table, cursorExecQuery);
                            IOUtil.closeQuietly(cursorExecQuery);
                        } else {
                            IOUtil.closeQuietly(cursorExecQuery);
                        }
                    } catch (Throwable th) {
                        throw new DbException(th);
                    }
                }
            } catch (Throwable th2) {
                IOUtil.closeQuietly(cursorExecQuery);
                throw th2;
            }
        }
        return t;
    }

    public List<T> findAll() throws Throwable {
        if (!this.table.tableIsExist()) {
            return null;
        }
        Cursor cursor = this.table.getDb().execQuery(toString());
        try {
            if (cursor == null) {
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                while (cursor.moveToNext()) {
                    try {
                        arrayList.add(CursorUtils.getEntity(this.table, cursor));
                    } catch (Throwable th) {
                        e = th;
                        throw new DbException(e);
                    }
                }
                IOUtil.closeQuietly(cursor);
                return arrayList;
            } catch (Throwable th2) {
                e = th2;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public long count() throws DbException {
        if (!this.table.tableIsExist()) {
            return 0L;
        }
        DbModelSelector dmSelector = select("count(\"" + this.table.getId().getName() + "\") as count");
        DbModel firstModel = dmSelector.findFirst();
        if (firstModel != null) {
            return firstModel.getLong("count");
        }
        return 0L;
    }

    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("SELECT ");
        result.append("*");
        result.append(" FROM ").append("\"").append(this.table.getName()).append("\"");
        if (this.whereBuilder != null && this.whereBuilder.getWhereItemSize() > 0) {
            result.append(" WHERE ").append(this.whereBuilder.toString());
        }
        if (this.orderByList != null && this.orderByList.size() > 0) {
            result.append(" ORDER BY ");
            for (OrderBy orderBy : this.orderByList) {
                result.append(orderBy.toString()).append(',');
            }
            result.deleteCharAt(result.length() - 1);
        }
        if (this.limit > 0) {
            result.append(" LIMIT ").append(this.limit);
            result.append(" OFFSET ").append(this.offset);
        }
        return result.toString();
    }

    public static class OrderBy {
        private String columnName;
        private boolean desc;

        public OrderBy(String columnName) {
            this.columnName = columnName;
        }

        public OrderBy(String columnName, boolean desc) {
            this.columnName = columnName;
            this.desc = desc;
        }

        public String toString() {
            return "\"" + this.columnName + "\"" + (this.desc ? " DESC" : " ASC");
        }
    }
}
