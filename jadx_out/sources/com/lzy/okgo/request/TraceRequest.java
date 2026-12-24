package com.lzy.okgo.request;

import com.lzy.okgo.model.HttpMethod;
import com.lzy.okgo.utils.HttpUtils;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes12.dex */
public class TraceRequest<T> extends Request<T, TraceRequest<T>> {
    public TraceRequest(String url) {
        super(url);
    }

    @Override // com.lzy.okgo.request.Request
    public HttpMethod getMethod() {
        return HttpMethod.TRACE;
    }

    @Override // com.lzy.okgo.request.Request
    protected RequestBody generateRequestBody() {
        return null;
    }

    @Override // com.lzy.okgo.request.Request
    public okhttp3.Request generateRequest(RequestBody requestBody) {
        okhttp3.Request.Builder requestBuilder = HttpUtils.appendHeaders(this.headers);
        this.url = HttpUtils.createUrlFromParams(this.baseUrl, this.params.urlParamsMap);
        return requestBuilder.method("TRACE", requestBody).url(this.url).tag(this.tag).build();
    }
}
