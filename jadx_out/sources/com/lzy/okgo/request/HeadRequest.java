package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.utils.HttpUtils;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes12.dex */
public class HeadRequest<T> extends Request<T, HeadRequest<T>> {
    public HeadRequest(String url) {
        super(url);
    }

    @Override // com.lzy.okgo.request.Request
    public HttpMethod getMethod() {
        return HttpMethod.HEAD;
    }

    @Override // com.lzy.okgo.request.Request
    public RequestBody generateRequestBody() {
        return null;
    }

    @Override // com.lzy.okgo.request.Request
    public okhttp3.Request generateRequest(RequestBody requestBody) {
        okhttp3.Request.Builder requestBuilder = HttpUtils.appendHeaders(this.headers);
        this.url = HttpUtils.createUrlFromParams(this.baseUrl, this.params.urlParamsMap);
        return requestBuilder.head().url(this.url).tag(this.tag).build();
    }
}
