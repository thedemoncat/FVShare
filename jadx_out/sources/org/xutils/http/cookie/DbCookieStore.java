package org.xutils.http.cookie;

import android.text.TextUtils;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import org.xutils.C1821x;
import org.xutils.DbManager;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.LogUtil;
import org.xutils.config.DbConfigs;
import org.xutils.p010db.Selector;
import org.xutils.p010db.sqlite.WhereBuilder;
import org.xutils.p010db.table.DbModel;

/* JADX INFO: loaded from: classes51.dex */
public enum DbCookieStore implements CookieStore {
    INSTANCE;

    private static final int LIMIT_COUNT = 5000;
    private static final long TRIM_TIME_SPAN = 1000;
    private final Executor trimExecutor = new PriorityExecutor(1, true);
    private long lastTrimTime = 0;

    /* JADX INFO: renamed from: db */
    private final DbManager f1217db = C1821x.getDb(DbConfigs.COOKIE.getConfig());

    DbCookieStore() {
        try {
            this.f1217db.delete(CookieEntity.class, WhereBuilder.m1267b("expiry", "=", -1L));
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
        }
    }

    @Override // java.net.CookieStore
    public void add(URI uri, HttpCookie cookie) {
        if (cookie != null) {
            try {
                this.f1217db.replace(new CookieEntity(getEffectiveURI(uri), cookie));
            } catch (Throwable ex) {
                LogUtil.m1254e(ex.getMessage(), ex);
            }
            trimSize();
        }
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> get(URI uri) {
        if (uri == null) {
            throw new NullPointerException("uri is null");
        }
        URI uri2 = getEffectiveURI(uri);
        List<HttpCookie> rt = new ArrayList<>();
        try {
            Selector<CookieEntity> selector = this.f1217db.selector(CookieEntity.class);
            WhereBuilder where = WhereBuilder.m1266b();
            String host = uri2.getHost();
            if (!TextUtils.isEmpty(host)) {
                WhereBuilder subWhere = WhereBuilder.m1267b("domain", "=", host).m1268or("domain", "=", "." + host);
                int firstDot = host.indexOf(".");
                int lastDot = host.lastIndexOf(".");
                if (firstDot > 0 && lastDot > firstDot) {
                    String domain = host.substring(firstDot, host.length());
                    if (!TextUtils.isEmpty(domain)) {
                        subWhere.m1268or("domain", "=", domain);
                    }
                }
                where.and(subWhere);
            }
            String path = uri2.getPath();
            if (!TextUtils.isEmpty(path)) {
                WhereBuilder subWhere2 = WhereBuilder.m1267b("path", "=", path).m1268or("path", "=", "/").m1268or("path", "=", null);
                int lastSplit = path.lastIndexOf("/");
                while (lastSplit > 0) {
                    path = path.substring(0, lastSplit);
                    subWhere2.m1268or("path", "=", path);
                    lastSplit = path.lastIndexOf("/");
                }
                where.and(subWhere2);
            }
            where.m1268or("uri", "=", uri2.toString());
            List<CookieEntity> cookieEntityList = selector.where(where).findAll();
            if (cookieEntityList != null) {
                for (CookieEntity cookieEntity : cookieEntityList) {
                    if (!cookieEntity.isExpired()) {
                        rt.add(cookieEntity.toHttpCookie());
                    }
                }
            }
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
        }
        return rt;
    }

    @Override // java.net.CookieStore
    public List<HttpCookie> getCookies() {
        List<HttpCookie> rt = new ArrayList<>();
        try {
            List<CookieEntity> cookieEntityList = this.f1217db.findAll(CookieEntity.class);
            if (cookieEntityList != null) {
                for (CookieEntity cookieEntity : cookieEntityList) {
                    if (!cookieEntity.isExpired()) {
                        rt.add(cookieEntity.toHttpCookie());
                    }
                }
            }
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
        }
        return rt;
    }

    @Override // java.net.CookieStore
    public List<URI> getURIs() {
        List<URI> uris = new ArrayList<>();
        try {
            List<DbModel> uriList = this.f1217db.selector(CookieEntity.class).select("uri").findAll();
            if (uriList != null) {
                for (DbModel model : uriList) {
                    String uri = model.getString("uri");
                    if (!TextUtils.isEmpty(uri)) {
                        try {
                            uris.add(new URI(uri));
                        } catch (Throwable ex) {
                            LogUtil.m1254e(ex.getMessage(), ex);
                            try {
                                this.f1217db.delete(CookieEntity.class, WhereBuilder.m1267b("uri", "=", uri));
                            } catch (Throwable ignored) {
                                LogUtil.m1254e(ignored.getMessage(), ignored);
                            }
                        }
                    }
                }
            }
        } catch (Throwable ex2) {
            LogUtil.m1254e(ex2.getMessage(), ex2);
        }
        return uris;
    }

    @Override // java.net.CookieStore
    public boolean remove(URI uri, HttpCookie cookie) {
        if (cookie == null) {
            return true;
        }
        try {
            WhereBuilder where = WhereBuilder.m1267b("name", "=", cookie.getName());
            String domain = cookie.getDomain();
            if (!TextUtils.isEmpty(domain)) {
                where.and("domain", "=", domain);
            }
            String path = cookie.getPath();
            if (!TextUtils.isEmpty(path)) {
                if (path.length() > 1 && path.endsWith("/")) {
                    path = path.substring(0, path.length() - 1);
                }
                where.and("path", "=", path);
            }
            this.f1217db.delete(CookieEntity.class, where);
            return true;
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
            return false;
        }
    }

    @Override // java.net.CookieStore
    public boolean removeAll() {
        try {
            this.f1217db.delete(CookieEntity.class);
            return true;
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
            return true;
        }
    }

    /* JADX INFO: renamed from: org.xutils.http.cookie.DbCookieStore$1 */
    class RunnableC18111 implements Runnable {
        RunnableC18111() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List<CookieEntity> rmList;
            long current = System.currentTimeMillis();
            if (current - DbCookieStore.this.lastTrimTime >= 1000) {
                DbCookieStore.this.lastTrimTime = current;
                try {
                    DbCookieStore.this.f1217db.delete(CookieEntity.class, WhereBuilder.m1267b("expiry", "<", Long.valueOf(System.currentTimeMillis())).and("expiry", "!=", -1L));
                } catch (Throwable ex) {
                    LogUtil.m1254e(ex.getMessage(), ex);
                }
                try {
                    int count = (int) DbCookieStore.this.f1217db.selector(CookieEntity.class).count();
                    if (count > 5010 && (rmList = DbCookieStore.this.f1217db.selector(CookieEntity.class).where("expiry", "!=", -1L).orderBy("expiry", false).limit(count - 5000).findAll()) != null) {
                        DbCookieStore.this.f1217db.delete(rmList);
                    }
                } catch (Throwable ex2) {
                    LogUtil.m1254e(ex2.getMessage(), ex2);
                }
            }
        }
    }

    private void trimSize() {
        this.trimExecutor.execute(new RunnableC18111());
    }

    private URI getEffectiveURI(URI uri) {
        try {
            URI effectiveURI = new URI("http", uri.getHost(), uri.getPath(), null, null);
            return effectiveURI;
        } catch (Throwable th) {
            return uri;
        }
    }
}
