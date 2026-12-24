package org.xutils.p010db.converter;

import android.database.Cursor;
import org.xutils.p010db.sqlite.ColumnDbType;

/* JADX INFO: loaded from: classes51.dex */
public class IntegerColumnConverter implements ColumnConverter<Integer> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.p010db.converter.ColumnConverter
    public Integer getFieldValue(Cursor cursor, int index) {
        if (cursor.isNull(index)) {
            return null;
        }
        return Integer.valueOf(cursor.getInt(index));
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public Object fieldValue2DbValue(Integer fieldValue) {
        return fieldValue;
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
