package org.xutils.cache;

import java.util.Date;
import org.xutils.p010db.annotation.Column;
import org.xutils.p010db.annotation.Table;

/* JADX INFO: loaded from: classes51.dex */
@Table(name = "disk_cache")
public final class DiskCacheEntity {

    @Column(name = "etag")
    private String etag;

    @Column(name = "expires")
    private long expires = Long.MAX_VALUE;

    @Column(name = "hits")
    private long hits;

    /* JADX INFO: renamed from: id */
    @Column(isId = true, name = "id")
    private long f1212id;

    @Column(name = "key", property = "UNIQUE")
    private String key;

    @Column(name = "lastAccess")
    private long lastAccess;

    @Column(name = "lastModify")
    private Date lastModify;

    @Column(name = "path")
    private String path;

    @Column(name = "textContent")
    private String textContent;

    public long getId() {
        return this.f1212id;
    }

    public void setId(long id) {
        this.f1212id = id;
    }

    public String getKey() {
        return this.key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    String getPath() {
        return this.path;
    }

    void setPath(String path) {
        this.path = path;
    }

    public String getTextContent() {
        return this.textContent;
    }

    public void setTextContent(String textContent) {
        this.textContent = textContent;
    }

    public long getExpires() {
        return this.expires;
    }

    public void setExpires(long expires) {
        this.expires = expires;
    }

    public String getEtag() {
        return this.etag;
    }

    public void setEtag(String etag) {
        this.etag = etag;
    }

    public long getHits() {
        return this.hits;
    }

    public void setHits(long hits) {
        this.hits = hits;
    }

    public Date getLastModify() {
        return this.lastModify;
    }

    public void setLastModify(Date lastModify) {
        this.lastModify = lastModify;
    }

    public long getLastAccess() {
        return this.lastAccess == 0 ? System.currentTimeMillis() : this.lastAccess;
    }

    public void setLastAccess(long lastAccess) {
        this.lastAccess = lastAccess;
    }
}
