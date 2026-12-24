package com.lzy.okgo.p003db;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.cache.CacheEntity;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class CacheManager extends BaseDao<CacheEntity<Object>> {
    /* synthetic */ CacheManager(C13961 x0) {
        this();
    }

    public static CacheManager getInstance() {
        return CacheManagerHolder.instance;
    }

    private static class CacheManagerHolder {
        private static final CacheManager instance = new CacheManager(null);

        private CacheManagerHolder() {
        }
    }

    private CacheManager() {
        super(new DBHelper());
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.lzy.okgo.p003db.BaseDao
    public CacheEntity<Object> parseCursorToBean(Cursor cursor) {
        return CacheEntity.parseCursorToBean(cursor);
    }

    @Override // com.lzy.okgo.p003db.BaseDao
    public ContentValues getContentValues(CacheEntity<Object> cacheEntity) {
        return CacheEntity.getContentValues(cacheEntity);
    }

    @Override // com.lzy.okgo.p003db.BaseDao
    public String getTableName() {
        return "cache";
    }

    @Override // com.lzy.okgo.p003db.BaseDao
    public void unInit() {
    }

    public CacheEntity<Object> get(String key) {
        if (key == null) {
            return null;
        }
        List<CacheEntity<Object>> cacheEntities = query("key=?", new String[]{key});
        if (cacheEntities.size() > 0) {
            return cacheEntities.get(0);
        }
        return null;
    }

    public boolean remove(String key) {
        if (key == null) {
            return false;
        }
        return delete("key=?", new String[]{key});
    }

    public <T> CacheEntity<T> get(String str, Class<T> cls) {
        return (CacheEntity<T>) get(str);
    }

    public List<CacheEntity<Object>> getAll() {
        return queryAll();
    }

    public <T> CacheEntity<T> replace(String key, CacheEntity<T> entity) {
        entity.setKey(key);
        replace(entity);
        return entity;
    }

    public boolean clear() {
        return deleteAll();
    }
}
