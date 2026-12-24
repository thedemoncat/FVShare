package org.xutils.image;

/* JADX INFO: loaded from: classes51.dex */
final class MemCacheKey {
    public final ImageOptions options;
    public final String url;

    public MemCacheKey(String url, ImageOptions options) {
        this.url = url;
        this.options = options;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MemCacheKey that = (MemCacheKey) o;
        if (this.url.equals(that.url)) {
            return this.options.equals(that.options);
        }
        return false;
    }

    public int hashCode() {
        int result = this.url.hashCode();
        return (result * 31) + this.options.hashCode();
    }

    public String toString() {
        return this.url + this.options.toString();
    }
}
