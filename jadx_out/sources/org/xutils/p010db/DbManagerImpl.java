package org.xutils.p010db;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Build;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.xutils.C1821x;
import org.xutils.DbManager;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.KeyValue;
import org.xutils.common.util.LogUtil;
import org.xutils.p010db.sqlite.SqlInfo;
import org.xutils.p010db.sqlite.SqlInfoBuilder;
import org.xutils.p010db.sqlite.WhereBuilder;
import org.xutils.p010db.table.ColumnEntity;
import org.xutils.p010db.table.DbBase;
import org.xutils.p010db.table.DbModel;
import org.xutils.p010db.table.TableEntity;
import org.xutils.p011ex.DbException;

/* JADX INFO: loaded from: classes51.dex */
public final class DbManagerImpl extends DbBase {
    private static final HashMap<DbManager.DaoConfig, DbManagerImpl> DAO_MAP = new HashMap<>();
    private boolean allowTransaction;
    private DbManager.DaoConfig daoConfig;
    private SQLiteDatabase database;

    private DbManagerImpl(DbManager.DaoConfig config) {
        if (config == null) {
            throw new IllegalArgumentException("daoConfig may not be null");
        }
        this.daoConfig = config;
        this.allowTransaction = config.isAllowTransaction();
        this.database = openOrCreateDatabase(config);
        DbManager.DbOpenListener dbOpenListener = config.getDbOpenListener();
        if (dbOpenListener != null) {
            dbOpenListener.onDbOpened(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002a  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c A[Catch: all -> 0x003d, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0014, B:9:0x001e, B:12:0x002c, B:14:0x0032, B:23:0x0040, B:26:0x0045, B:15:0x0035, B:18:0x003a), top: B:30:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:14:0x0032 A[Catch: all -> 0x003d, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0014, B:9:0x001e, B:12:0x002c, B:14:0x0032, B:23:0x0040, B:26:0x0045, B:15:0x0035, B:18:0x003a), top: B:30:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x003a A[Catch: all -> 0x003d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0014, B:9:0x001e, B:12:0x002c, B:14:0x0032, B:23:0x0040, B:26:0x0045, B:15:0x0035, B:18:0x003a), top: B:30:0x0005, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014 A[Catch: all -> 0x003d, TryCatch #1 {, blocks: (B:5:0x0005, B:6:0x000a, B:8:0x0014, B:9:0x001e, B:12:0x002c, B:14:0x0032, B:23:0x0040, B:26:0x0045, B:15:0x0035, B:18:0x003a), top: B:30:0x0005, inners: #0 }] */
    public static synchronized DbManager getInstance(DbManager.DaoConfig daoConfig) {
        DbManagerImpl dao;
        SQLiteDatabase database;
        int oldVersion;
        int newVersion;
        DbManager.DbUpgradeListener upgradeListener;
        if (daoConfig == null) {
            daoConfig = new DbManager.DaoConfig();
            dao = DAO_MAP.get(daoConfig);
            if (dao == null) {
                dao = new DbManagerImpl(daoConfig);
                DAO_MAP.put(daoConfig, dao);
            } else {
                dao.daoConfig = daoConfig;
            }
            database = dao.database;
            oldVersion = database.getVersion();
            newVersion = daoConfig.getDbVersion();
            if (oldVersion != newVersion) {
                if (oldVersion != 0) {
                    upgradeListener = daoConfig.getDbUpgradeListener();
                    if (upgradeListener != null) {
                        upgradeListener.onUpgrade(dao, oldVersion, newVersion);
                    } else {
                        try {
                            dao.dropDb();
                        } catch (DbException e) {
                            LogUtil.m1254e(e.getMessage(), e);
                        }
                    }
                }
                database.setVersion(newVersion);
            }
        } else {
            dao = DAO_MAP.get(daoConfig);
            if (dao == null) {
                dao = new DbManagerImpl(daoConfig);
                DAO_MAP.put(daoConfig, dao);
            } else {
                dao.daoConfig = daoConfig;
            }
            database = dao.database;
            oldVersion = database.getVersion();
            newVersion = daoConfig.getDbVersion();
            if (oldVersion != newVersion) {
                if (oldVersion != 0) {
                    upgradeListener = daoConfig.getDbUpgradeListener();
                    if (upgradeListener != null) {
                        upgradeListener.onUpgrade(dao, oldVersion, newVersion);
                    } else {
                        dao.dropDb();
                    }
                }
                database.setVersion(newVersion);
            }
        }
        throw th;
        return dao;
    }

    @Override // org.xutils.DbManager
    public SQLiteDatabase getDatabase() {
        return this.database;
    }

    @Override // org.xutils.DbManager
    public DbManager.DaoConfig getDaoConfig() {
        return this.daoConfig;
    }

    @Override // org.xutils.DbManager
    public void saveOrUpdate(Object entity) throws DbException {
        try {
            beginTransaction();
            if (entity instanceof List) {
                List<?> entities = (List) entity;
                if (!entities.isEmpty()) {
                    TableEntity<?> table = getTable(entities.get(0).getClass());
                    createTableIfNotExist(table);
                    for (Object item : entities) {
                        saveOrUpdateWithoutTransaction(table, item);
                    }
                } else {
                    return;
                }
            } else {
                TableEntity<?> table2 = getTable(entity.getClass());
                createTableIfNotExist(table2);
                saveOrUpdateWithoutTransaction(table2, entity);
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @Override // org.xutils.DbManager
    public void replace(Object entity) throws DbException {
        try {
            beginTransaction();
            if (entity instanceof List) {
                List<?> entities = (List) entity;
                if (!entities.isEmpty()) {
                    TableEntity<?> table = getTable(entities.get(0).getClass());
                    createTableIfNotExist(table);
                    for (Object item : entities) {
                        execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(table, item));
                    }
                } else {
                    return;
                }
            } else {
                TableEntity<?> table2 = getTable(entity.getClass());
                createTableIfNotExist(table2);
                execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(table2, entity));
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @Override // org.xutils.DbManager
    public void save(Object entity) throws DbException {
        try {
            beginTransaction();
            if (entity instanceof List) {
                List<?> entities = (List) entity;
                if (!entities.isEmpty()) {
                    TableEntity<?> table = getTable(entities.get(0).getClass());
                    createTableIfNotExist(table);
                    for (Object item : entities) {
                        execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table, item));
                    }
                } else {
                    return;
                }
            } else {
                TableEntity<?> table2 = getTable(entity.getClass());
                createTableIfNotExist(table2);
                execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table2, entity));
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @Override // org.xutils.DbManager
    public boolean saveBindingId(Object entity) throws DbException {
        boolean result = false;
        try {
            beginTransaction();
            if (entity instanceof List) {
                List<?> entities = (List) entity;
                if (!entities.isEmpty()) {
                    TableEntity<?> table = getTable(entities.get(0).getClass());
                    createTableIfNotExist(table);
                    for (Object item : entities) {
                        if (!saveBindingIdWithoutTransaction(table, item)) {
                            throw new DbException("saveBindingId error, transaction will not commit!");
                        }
                    }
                } else {
                    endTransaction();
                    return false;
                }
            } else {
                TableEntity<?> table2 = getTable(entity.getClass());
                createTableIfNotExist(table2);
                result = saveBindingIdWithoutTransaction(table2, entity);
            }
            setTransactionSuccessful();
            endTransaction();
            return result;
        } catch (Throwable th) {
            endTransaction();
            throw th;
        }
    }

    @Override // org.xutils.DbManager
    public void deleteById(Class<?> entityType, Object idValue) throws DbException {
        TableEntity<?> table = getTable(entityType);
        if (table.tableIsExist()) {
            try {
                beginTransaction();
                execNonQuery(SqlInfoBuilder.buildDeleteSqlInfoById(table, idValue));
                setTransactionSuccessful();
            } finally {
                endTransaction();
            }
        }
    }

    @Override // org.xutils.DbManager
    public void delete(Object entity) throws DbException {
        try {
            beginTransaction();
            if (entity instanceof List) {
                List<?> entities = (List) entity;
                if (entities.isEmpty()) {
                    return;
                }
                TableEntity<?> table = getTable(entities.get(0).getClass());
                if (!table.tableIsExist()) {
                    return;
                }
                for (Object item : entities) {
                    execNonQuery(SqlInfoBuilder.buildDeleteSqlInfo(table, item));
                }
            } else {
                TableEntity<?> table2 = getTable(entity.getClass());
                if (!table2.tableIsExist()) {
                    return;
                } else {
                    execNonQuery(SqlInfoBuilder.buildDeleteSqlInfo(table2, entity));
                }
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @Override // org.xutils.DbManager
    public void delete(Class<?> entityType) throws DbException {
        delete(entityType, null);
    }

    @Override // org.xutils.DbManager
    public int delete(Class<?> entityType, WhereBuilder whereBuilder) throws DbException {
        TableEntity<?> table = getTable(entityType);
        if (!table.tableIsExist()) {
            return 0;
        }
        try {
            beginTransaction();
            int result = executeUpdateDelete(SqlInfoBuilder.buildDeleteSqlInfo(table, whereBuilder));
            setTransactionSuccessful();
            return result;
        } finally {
            endTransaction();
        }
    }

    @Override // org.xutils.DbManager
    public void update(Object entity, String... updateColumnNames) throws DbException {
        try {
            beginTransaction();
            if (entity instanceof List) {
                List<?> entities = (List) entity;
                if (entities.isEmpty()) {
                    return;
                }
                TableEntity<?> table = getTable(entities.get(0).getClass());
                if (!table.tableIsExist()) {
                    return;
                }
                for (Object item : entities) {
                    execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(table, item, updateColumnNames));
                }
            } else {
                TableEntity<?> table2 = getTable(entity.getClass());
                if (!table2.tableIsExist()) {
                    return;
                } else {
                    execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(table2, entity, updateColumnNames));
                }
            }
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }

    @Override // org.xutils.DbManager
    public int update(Class<?> entityType, WhereBuilder whereBuilder, KeyValue... nameValuePairs) throws DbException {
        TableEntity<?> table = getTable(entityType);
        if (!table.tableIsExist()) {
            return 0;
        }
        try {
            beginTransaction();
            int result = executeUpdateDelete(SqlInfoBuilder.buildUpdateSqlInfo(table, whereBuilder, nameValuePairs));
            setTransactionSuccessful();
            return result;
        } finally {
            endTransaction();
        }
    }

    @Override // org.xutils.DbManager
    public <T> T findById(Class<T> cls, Object obj) throws DbException {
        T t = null;
        TableEntity<T> table = getTable(cls);
        if (table.tableIsExist()) {
            Cursor cursorExecQuery = execQuery(Selector.from(table).where(table.getId().getName(), "=", obj).limit(1).toString());
            try {
                if (cursorExecQuery != null) {
                    try {
                        if (cursorExecQuery.moveToNext()) {
                            t = (T) CursorUtils.getEntity(table, cursorExecQuery);
                            IOUtil.closeQuietly(cursorExecQuery);
                        } else {
                            IOUtil.closeQuietly(cursorExecQuery);
                        }
                    } catch (Throwable th) {
                        throw new DbException(th);
                    }
                }
            } catch (Throwable th2) {
                IOUtil.closeQuietly(cursorExecQuery);
                throw th2;
            }
        }
        return t;
    }

    @Override // org.xutils.DbManager
    public <T> T findFirst(Class<T> entityType) throws DbException {
        return selector(entityType).findFirst();
    }

    @Override // org.xutils.DbManager
    public <T> List<T> findAll(Class<T> entityType) throws DbException {
        return selector(entityType).findAll();
    }

    @Override // org.xutils.DbManager
    public <T> Selector<T> selector(Class<T> entityType) throws DbException {
        return Selector.from(getTable(entityType));
    }

    @Override // org.xutils.DbManager
    public DbModel findDbModelFirst(SqlInfo sqlInfo) throws DbException {
        Cursor cursor = execQuery(sqlInfo);
        try {
            if (cursor != null) {
                try {
                    if (cursor.moveToNext()) {
                        DbModel dbModel = CursorUtils.getDbModel(cursor);
                        IOUtil.closeQuietly(cursor);
                        return dbModel;
                    }
                    IOUtil.closeQuietly(cursor);
                } catch (Throwable e) {
                    throw new DbException(e);
                }
            }
            return null;
        } catch (Throwable th) {
            IOUtil.closeQuietly(cursor);
            throw th;
        }
    }

    @Override // org.xutils.DbManager
    public List<DbModel> findDbModelAll(SqlInfo sqlInfo) throws DbException {
        List<DbModel> dbModelList = new ArrayList<>();
        Cursor cursor = execQuery(sqlInfo);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                try {
                    try {
                        dbModelList.add(CursorUtils.getDbModel(cursor));
                    } catch (Throwable e) {
                        throw new DbException(e);
                    }
                } catch (Throwable th) {
                    IOUtil.closeQuietly(cursor);
                    throw th;
                }
            }
            IOUtil.closeQuietly(cursor);
        }
        return dbModelList;
    }

    private SQLiteDatabase openOrCreateDatabase(DbManager.DaoConfig config) {
        File dbDir = config.getDbDir();
        if (dbDir != null && (dbDir.exists() || dbDir.mkdirs())) {
            File dbFile = new File(dbDir, config.getDbName());
            SQLiteDatabase result = SQLiteDatabase.openOrCreateDatabase(dbFile, (SQLiteDatabase.CursorFactory) null);
            return result;
        }
        SQLiteDatabase result2 = C1821x.app().openOrCreateDatabase(config.getDbName(), 0, null);
        return result2;
    }

    private void saveOrUpdateWithoutTransaction(TableEntity<?> table, Object entity) throws DbException {
        ColumnEntity id = table.getId();
        if (id.isAutoId()) {
            if (id.getColumnValue(entity) != null) {
                execNonQuery(SqlInfoBuilder.buildUpdateSqlInfo(table, entity, new String[0]));
                return;
            } else {
                saveBindingIdWithoutTransaction(table, entity);
                return;
            }
        }
        execNonQuery(SqlInfoBuilder.buildReplaceSqlInfo(table, entity));
    }

    private boolean saveBindingIdWithoutTransaction(TableEntity<?> table, Object entity) throws DbException {
        ColumnEntity id = table.getId();
        if (id.isAutoId()) {
            execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table, entity));
            long idValue = getLastAutoIncrementId(table.getName());
            if (idValue == -1) {
                return false;
            }
            id.setAutoIdValue(entity, idValue);
            return true;
        }
        execNonQuery(SqlInfoBuilder.buildInsertSqlInfo(table, entity));
        return true;
    }

    private long getLastAutoIncrementId(String tableName) throws DbException {
        long id = -1;
        Cursor cursor = execQuery("SELECT seq FROM sqlite_sequence WHERE name='" + tableName + "' LIMIT 1");
        try {
            if (cursor != null) {
                try {
                    if (cursor.moveToNext()) {
                        id = cursor.getLong(0);
                    }
                    IOUtil.closeQuietly(cursor);
                } catch (Throwable e) {
                    throw new DbException(e);
                }
            }
            return id;
        } catch (Throwable th) {
            IOUtil.closeQuietly(cursor);
            throw th;
        }
    }

    @Override // org.xutils.DbManager, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (DAO_MAP.containsKey(this.daoConfig)) {
            DAO_MAP.remove(this.daoConfig);
            this.database.close();
        }
    }

    private void beginTransaction() {
        if (this.allowTransaction) {
            if (Build.VERSION.SDK_INT >= 16 && this.database.isWriteAheadLoggingEnabled()) {
                this.database.beginTransactionNonExclusive();
            } else {
                this.database.beginTransaction();
            }
        }
    }

    private void setTransactionSuccessful() {
        if (this.allowTransaction) {
            this.database.setTransactionSuccessful();
        }
    }

    private void endTransaction() {
        if (this.allowTransaction) {
            this.database.endTransaction();
        }
    }

    @Override // org.xutils.DbManager
    public int executeUpdateDelete(SqlInfo sqlInfo) throws DbException {
        SQLiteStatement statement = null;
        try {
            try {
                statement = sqlInfo.buildStatement(this.database);
                int iExecuteUpdateDelete = statement.executeUpdateDelete();
                if (statement != null) {
                    try {
                        statement.releaseReference();
                    } catch (Throwable ex) {
                        LogUtil.m1254e(ex.getMessage(), ex);
                    }
                }
                return iExecuteUpdateDelete;
            } catch (Throwable e) {
                throw new DbException(e);
            }
        } catch (Throwable th) {
            if (statement != null) {
                try {
                    statement.releaseReference();
                } catch (Throwable ex2) {
                    LogUtil.m1254e(ex2.getMessage(), ex2);
                }
            }
            throw th;
        }
    }

    @Override // org.xutils.DbManager
    public int executeUpdateDelete(String sql) throws DbException {
        SQLiteStatement statement = null;
        try {
            try {
                statement = this.database.compileStatement(sql);
                int iExecuteUpdateDelete = statement.executeUpdateDelete();
                if (statement != null) {
                    try {
                        statement.releaseReference();
                    } catch (Throwable ex) {
                        LogUtil.m1254e(ex.getMessage(), ex);
                    }
                }
                return iExecuteUpdateDelete;
            } catch (Throwable e) {
                throw new DbException(e);
            }
        } catch (Throwable th) {
            if (statement != null) {
                try {
                    statement.releaseReference();
                } catch (Throwable ex2) {
                    LogUtil.m1254e(ex2.getMessage(), ex2);
                }
            }
            throw th;
        }
    }

    @Override // org.xutils.DbManager
    public void execNonQuery(SqlInfo sqlInfo) throws DbException {
        SQLiteStatement statement = null;
        try {
            try {
                statement = sqlInfo.buildStatement(this.database);
                statement.execute();
                if (statement != null) {
                    try {
                        statement.releaseReference();
                    } catch (Throwable ex) {
                        LogUtil.m1254e(ex.getMessage(), ex);
                    }
                }
            } catch (Throwable th) {
                if (statement != null) {
                    try {
                        statement.releaseReference();
                    } catch (Throwable ex2) {
                        LogUtil.m1254e(ex2.getMessage(), ex2);
                    }
                }
                throw th;
            }
        } catch (Throwable e) {
            throw new DbException(e);
        }
    }

    @Override // org.xutils.DbManager
    public void execNonQuery(String sql) throws DbException {
        try {
            this.database.execSQL(sql);
        } catch (Throwable e) {
            throw new DbException(e);
        }
    }

    @Override // org.xutils.DbManager
    public Cursor execQuery(SqlInfo sqlInfo) throws DbException {
        try {
            return this.database.rawQuery(sqlInfo.getSql(), sqlInfo.getBindArgsAsStrArray());
        } catch (Throwable e) {
            throw new DbException(e);
        }
    }

    @Override // org.xutils.DbManager
    public Cursor execQuery(String sql) throws DbException {
        try {
            return this.database.rawQuery(sql, null);
        } catch (Throwable e) {
            throw new DbException(e);
        }
    }
}
