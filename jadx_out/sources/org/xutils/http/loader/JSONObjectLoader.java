package org.xutils.http.loader;

import android.text.TextUtils;
import java.io.InputStream;
import org.json.JSONObject;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.common.util.IOUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.request.UriRequest;

/* JADX INFO: loaded from: classes51.dex */
class JSONObjectLoader extends Loader<JSONObject> {
    private String charset = "UTF-8";
    private String resultStr = null;

    JSONObjectLoader() {
    }

    @Override // org.xutils.http.loader.Loader
    public Loader<JSONObject> newInstance() {
        return new JSONObjectLoader();
    }

    @Override // org.xutils.http.loader.Loader
    public void setParams(RequestParams params) {
        if (params != null) {
            String charset = params.getCharset();
            if (!TextUtils.isEmpty(charset)) {
                this.charset = charset;
            }
        }
    }

    @Override // org.xutils.http.loader.Loader
    public JSONObject load(InputStream in) throws Throwable {
        this.resultStr = IOUtil.readStr(in, this.charset);
        return new JSONObject(this.resultStr);
    }

    @Override // org.xutils.http.loader.Loader
    public JSONObject load(UriRequest request) throws Throwable {
        request.sendRequest();
        return load(request.getInputStream());
    }

    @Override // org.xutils.http.loader.Loader
    public JSONObject loadFromCache(DiskCacheEntity cacheEntity) throws Throwable {
        if (cacheEntity != null) {
            String text = cacheEntity.getTextContent();
            if (!TextUtils.isEmpty(text)) {
                return new JSONObject(text);
            }
        }
        return null;
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest request) {
        saveStringCache(request, this.resultStr);
    }
}
