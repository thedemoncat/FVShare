package org.xutils.http.loader;

import android.text.TextUtils;
import java.io.InputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.List;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.ParameterizedTypeUtil;
import org.xutils.http.RequestParams;
import org.xutils.http.annotation.HttpResponse;
import org.xutils.http.app.InputStreamResponseParser;
import org.xutils.http.app.ResponseParser;
import org.xutils.http.request.UriRequest;

/* JADX INFO: loaded from: classes51.dex */
class ObjectLoader extends Loader<Object> {
    private final Class<?> objectClass;
    private final Type objectType;
    private final ResponseParser parser;
    private String charset = "UTF-8";
    private String resultStr = null;

    public ObjectLoader(Type objectType) {
        Class<?> itemClass;
        this.objectType = objectType;
        if (objectType instanceof ParameterizedType) {
            this.objectClass = (Class) ((ParameterizedType) objectType).getRawType();
        } else {
            if (objectType instanceof TypeVariable) {
                throw new IllegalArgumentException("not support callback type " + objectType.toString());
            }
            this.objectClass = (Class) objectType;
        }
        if (List.class.equals(this.objectClass)) {
            Type itemType = ParameterizedTypeUtil.getParameterizedType(this.objectType, List.class, 0);
            if (itemType instanceof ParameterizedType) {
                itemClass = (Class) ((ParameterizedType) itemType).getRawType();
            } else {
                if (itemType instanceof TypeVariable) {
                    throw new IllegalArgumentException("not support callback type " + itemType.toString());
                }
                itemClass = (Class) itemType;
            }
            HttpResponse response = (HttpResponse) itemClass.getAnnotation(HttpResponse.class);
            if (response != null) {
                try {
                    this.parser = response.parser().newInstance();
                    return;
                } catch (Throwable ex) {
                    throw new RuntimeException("create parser error", ex);
                }
            }
            throw new IllegalArgumentException("not found @HttpResponse from " + itemType);
        }
        HttpResponse response2 = (HttpResponse) this.objectClass.getAnnotation(HttpResponse.class);
        if (response2 != null) {
            try {
                this.parser = response2.parser().newInstance();
                return;
            } catch (Throwable ex2) {
                throw new RuntimeException("create parser error", ex2);
            }
        }
        throw new IllegalArgumentException("not found @HttpResponse from " + this.objectType);
    }

    @Override // org.xutils.http.loader.Loader
    public Loader<Object> newInstance() {
        throw new IllegalAccessError("use constructor create ObjectLoader.");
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
    public Object load(InputStream in) throws Throwable {
        if (this.parser instanceof InputStreamResponseParser) {
            Object result = ((InputStreamResponseParser) this.parser).parse(this.objectType, this.objectClass, in);
            return result;
        }
        this.resultStr = IOUtil.readStr(in, this.charset);
        Object result2 = this.parser.parse(this.objectType, this.objectClass, this.resultStr);
        return result2;
    }

    @Override // org.xutils.http.loader.Loader
    public Object load(UriRequest request) throws Throwable {
        try {
            request.sendRequest();
            return load(request.getInputStream());
        } finally {
            this.parser.checkResponse(request);
        }
    }

    @Override // org.xutils.http.loader.Loader
    public Object loadFromCache(DiskCacheEntity cacheEntity) throws Throwable {
        if (cacheEntity != null) {
            String text = cacheEntity.getTextContent();
            if (!TextUtils.isEmpty(text)) {
                return this.parser.parse(this.objectType, this.objectClass, text);
            }
        }
        return null;
    }

    @Override // org.xutils.http.loader.Loader
    public void save2Cache(UriRequest request) {
        saveStringCache(request, this.resultStr);
    }
}
