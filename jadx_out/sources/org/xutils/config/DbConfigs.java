package org.xutils.config;

import org.xutils.DbManager;
import org.xutils.common.util.LogUtil;
import org.xutils.p011ex.DbException;

/* JADX INFO: loaded from: classes51.dex */
public enum DbConfigs {
    HTTP(new DbManager.DaoConfig().setDbName("xUtils_http_cache.db").setDbVersion(1).setDbOpenListener(new C18022()).setDbUpgradeListener(new C18011())),
    COOKIE(new DbManager.DaoConfig().setDbName("xUtils_http_cookie.db").setDbVersion(1).setDbOpenListener(new C18044()).setDbUpgradeListener(new C18033()));

    private DbManager.DaoConfig config;

    /* JADX INFO: renamed from: org.xutils.config.DbConfigs$2 */
    static class C18022 implements DbManager.DbOpenListener {
        C18022() {
        }

        @Override // org.xutils.DbManager.DbOpenListener
        public void onDbOpened(DbManager db) {
            db.getDatabase().enableWriteAheadLogging();
        }
    }

    /* JADX INFO: renamed from: org.xutils.config.DbConfigs$1 */
    static class C18011 implements DbManager.DbUpgradeListener {
        C18011() {
        }

        @Override // org.xutils.DbManager.DbUpgradeListener
        public void onUpgrade(DbManager db, int oldVersion, int newVersion) {
            try {
                db.dropDb();
            } catch (DbException ex) {
                LogUtil.m1254e(ex.getMessage(), ex);
            }
        }
    }

    /* JADX INFO: renamed from: org.xutils.config.DbConfigs$4 */
    static class C18044 implements DbManager.DbOpenListener {
        C18044() {
        }

        @Override // org.xutils.DbManager.DbOpenListener
        public void onDbOpened(DbManager db) {
            db.getDatabase().enableWriteAheadLogging();
        }
    }

    /* JADX INFO: renamed from: org.xutils.config.DbConfigs$3 */
    static class C18033 implements DbManager.DbUpgradeListener {
        C18033() {
        }

        @Override // org.xutils.DbManager.DbUpgradeListener
        public void onUpgrade(DbManager db, int oldVersion, int newVersion) {
            try {
                db.dropDb();
            } catch (DbException ex) {
                LogUtil.m1254e(ex.getMessage(), ex);
            }
        }
    }

    DbConfigs(DbManager.DaoConfig config) {
        this.config = config;
    }

    public DbManager.DaoConfig getConfig() {
        return this.config;
    }
}
