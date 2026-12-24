package org.xutils.p010db.table;

import android.database.Cursor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.xutils.common.util.LogUtil;
import org.xutils.p010db.annotation.Column;
import org.xutils.p010db.converter.ColumnConverter;
import org.xutils.p010db.converter.ColumnConverterFactory;
import org.xutils.p010db.sqlite.ColumnDbType;

/* JADX INFO: loaded from: classes51.dex */
public final class ColumnEntity {
    protected final ColumnConverter columnConverter;
    protected final Field columnField;
    protected final Method getMethod;
    private final boolean isAutoId;
    private final boolean isId;
    protected final String name;
    private final String property;
    protected final Method setMethod;

    ColumnEntity(Class<?> entityType, Field field, Column column) {
        field.setAccessible(true);
        this.columnField = field;
        this.name = column.name();
        this.property = column.property();
        this.isId = column.isId();
        Class<?> fieldType = field.getType();
        this.isAutoId = this.isId && column.autoGen() && ColumnUtils.isAutoIdType(fieldType);
        this.columnConverter = ColumnConverterFactory.getColumnConverter(fieldType);
        this.getMethod = ColumnUtils.findGetMethod(entityType, field);
        if (this.getMethod != null && !this.getMethod.isAccessible()) {
            this.getMethod.setAccessible(true);
        }
        this.setMethod = ColumnUtils.findSetMethod(entityType, field);
        if (this.setMethod != null && !this.setMethod.isAccessible()) {
            this.setMethod.setAccessible(true);
        }
    }

    public void setValueFromCursor(Object entity, Cursor cursor, int index) {
        Object value = this.columnConverter.getFieldValue(cursor, index);
        if (value != null) {
            if (this.setMethod != null) {
                try {
                    this.setMethod.invoke(entity, value);
                    return;
                } catch (Throwable e) {
                    LogUtil.m1254e(e.getMessage(), e);
                    return;
                }
            }
            try {
                this.columnField.set(entity, value);
            } catch (Throwable e2) {
                LogUtil.m1254e(e2.getMessage(), e2);
            }
        }
    }

    public Object getColumnValue(Object entity) {
        Object fieldValue = getFieldValue(entity);
        if (this.isAutoId && (fieldValue.equals(0L) || fieldValue.equals(0))) {
            return null;
        }
        return this.columnConverter.fieldValue2DbValue(fieldValue);
    }

    public void setAutoIdValue(Object entity, long value) {
        Object objValueOf = Long.valueOf(value);
        if (ColumnUtils.isInteger(this.columnField.getType())) {
            objValueOf = Integer.valueOf((int) value);
        }
        if (this.setMethod != null) {
            try {
                this.setMethod.invoke(entity, objValueOf);
                return;
            } catch (Throwable e) {
                LogUtil.m1254e(e.getMessage(), e);
                return;
            }
        }
        try {
            this.columnField.set(entity, objValueOf);
        } catch (Throwable e2) {
            LogUtil.m1254e(e2.getMessage(), e2);
        }
    }

    public Object getFieldValue(Object entity) {
        if (entity == null) {
            return null;
        }
        if (this.getMethod != null) {
            try {
                Object fieldValue = this.getMethod.invoke(entity, new Object[0]);
                return fieldValue;
            } catch (Throwable e) {
                LogUtil.m1254e(e.getMessage(), e);
                return null;
            }
        }
        try {
            Object fieldValue2 = this.columnField.get(entity);
            return fieldValue2;
        } catch (Throwable e2) {
            LogUtil.m1254e(e2.getMessage(), e2);
            return null;
        }
    }

    public String getName() {
        return this.name;
    }

    public String getProperty() {
        return this.property;
    }

    public boolean isId() {
        return this.isId;
    }

    public boolean isAutoId() {
        return this.isAutoId;
    }

    public Field getColumnField() {
        return this.columnField;
    }

    public ColumnConverter getColumnConverter() {
        return this.columnConverter;
    }

    public ColumnDbType getColumnDbType() {
        return this.columnConverter.getColumnDbType();
    }

    public String toString() {
        return this.name;
    }
}
