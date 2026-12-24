package org.xutils.p010db.converter;

import android.database.Cursor;
import java.sql.Date;
import org.xutils.p010db.sqlite.ColumnDbType;

/* JADX INFO: loaded from: classes51.dex */
public class SqlDateColumnConverter implements ColumnConverter<Date> {
    @Override // org.xutils.p010db.converter.ColumnConverter
    public Date getFieldValue(Cursor cursor, int index) {
        if (cursor.isNull(index)) {
            return null;
        }
        return new Date(cursor.getLong(index));
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public Object fieldValue2DbValue(Date fieldValue) {
        if (fieldValue == null) {
            return null;
        }
        return Long.valueOf(fieldValue.getTime());
    }

    @Override // org.xutils.p010db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
