package com.umeng.analytics.pro;

import android.content.Context;
import android.content.ContextWrapper;
import android.database.sqlite.SQLiteDatabase;
import java.io.File;

/* JADX INFO: renamed from: com.umeng.analytics.pro.e */
/* JADX INFO: compiled from: UMCCPathDatabaseContext.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1588e extends ContextWrapper {

    /* JADX INFO: renamed from: a */
    private String f900a;

    public C1588e(Context context, String str) {
        super(context);
        this.f900a = str;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public SQLiteDatabase openOrCreateDatabase(String str, int i, SQLiteDatabase.CursorFactory cursorFactory) {
        return SQLiteDatabase.openOrCreateDatabase(getDatabasePath(str).getAbsolutePath(), cursorFactory);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public File getDatabasePath(String str) {
        File file = new File(this.f900a + str);
        if (!file.getParentFile().exists() && !file.getParentFile().isDirectory()) {
            file.getParentFile().mkdirs();
        }
        return file;
    }
}
