package org.xutils.http.loader;

import java.io.InputStream;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.common.util.IOUtil;
import org.xutils.http.request.UriRequest;

/* JADX INFO: loaded from: classes51.dex */
class ByteArrayLoader extends Loader<byte[]> {
    ByteArrayLoader() {
    }

    @Override // org.xutils.http.loader.Loader
    public Loader<byte[]> newInstance() {
        return new ByteArrayLoader();
    }

    @Override // org.xutils.http.loader.Loader
    public byte[] load(InputStream in) throws Throwable {
        return IOUtil.readBytes(in);
    }

    @Override // org.xutils.http.loader.Loader
    public byte[] load(UriRequest request) throws Throwable {
        request.sendRequest();
        return load(request.getInputStream());
    }

    @Override // org.xutils.http.loader.Loader
    public byte[] loadFromCache(DiskCacheEntity cacheEntity) throws Throwable {
        return null;
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest request) {
    }
}
