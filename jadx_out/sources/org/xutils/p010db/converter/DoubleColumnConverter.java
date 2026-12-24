package org.xutils.p010db.converter;

import android.database.Cursor;
import org.xutils.p010db.sqlite.ColumnDbType;

/* JADX INFO: loaded from: classes51.dex */
public class DoubleColumnConverter implements ColumnConverter<Double> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.p010db.converter.ColumnConverter
    public Double getFieldValue(Cursor cursor, int index) {
        if (cursor.isNull(index)) {
            return null;
        }
        return Double.valueOf(cursor.getDouble(index));
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public Object fieldValue2DbValue(Double fieldValue) {
        return fieldValue;
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.REAL;
    }
}
