package org.xutils.p010db.converter;

import android.database.Cursor;
import org.xutils.p010db.sqlite.ColumnDbType;

/* JADX INFO: loaded from: classes51.dex */
public class BooleanColumnConverter implements ColumnConverter<Boolean> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.p010db.converter.ColumnConverter
    public Boolean getFieldValue(Cursor cursor, int index) {
        if (cursor.isNull(index)) {
            return null;
        }
        return Boolean.valueOf(cursor.getInt(index) == 1);
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public Object fieldValue2DbValue(Boolean fieldValue) {
        if (fieldValue == null) {
            return null;
        }
        return Integer.valueOf(fieldValue.booleanValue() ? 1 : 0);
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
