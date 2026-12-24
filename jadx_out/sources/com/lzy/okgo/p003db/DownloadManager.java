package com.lzy.okgo.p003db;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.model.Progress;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class DownloadManager extends BaseDao<Progress> {
    /* synthetic */ DownloadManager(C13971 x0) {
        this();
    }

    private DownloadManager() {
        super(new DBHelper());
    }

    public static DownloadManager getInstance() {
        return DownloadManagerHolder.instance;
    }

    private static class DownloadManagerHolder {
        private static final DownloadManager instance = new DownloadManager(null);

        private DownloadManagerHolder() {
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.lzy.okgo.p003db.BaseDao
    public Progress parseCursorToBean(Cursor cursor) {
        return Progress.parseCursorToBean(cursor);
    }

    @Override // com.lzy.okgo.p003db.BaseDao
    public ContentValues getContentValues(Progress progress) {
        return Progress.buildContentValues(progress);
    }

    @Override // com.lzy.okgo.p003db.BaseDao
    public String getTableName() {
        return "download";
    }

    @Override // com.lzy.okgo.p003db.BaseDao
    public void unInit() {
    }

    public Progress get(String tag) {
        return queryOne("tag=?", new String[]{tag});
    }

    public void delete(String taskKey) {
        delete("tag=?", new String[]{taskKey});
    }

    public boolean update(Progress progress) {
        return update(progress, "tag=?", new String[]{progress.tag});
    }

    public boolean update(ContentValues contentValues, String tag) {
        return update(contentValues, "tag=?", new String[]{tag});
    }

    public List<Progress> getAll() {
        return query(null, null, null, null, null, "date ASC", null);
    }

    public List<Progress> getFinished() {
        return query(null, "status=?", new String[]{"5"}, null, null, "date ASC", null);
    }

    public List<Progress> getDownloading() {
        return query(null, "status not in(?)", new String[]{"5"}, null, null, "date ASC", null);
    }

    public boolean clear() {
        return deleteAll();
    }
}
