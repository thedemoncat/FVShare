package org.xutils.p010db.converter;

import android.database.Cursor;
import org.xutils.p010db.sqlite.ColumnDbType;

/* JADX INFO: loaded from: classes51.dex */
public class StringColumnConverter implements ColumnConverter<String> {
    @Override // org.xutils.p010db.converter.ColumnConverter
    public String getFieldValue(Cursor cursor, int index) {
        if (cursor.isNull(index)) {
            return null;
        }
        return cursor.getString(index);
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public Object fieldValue2DbValue(String fieldValue) {
        return fieldValue;
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.TEXT;
    }
}
