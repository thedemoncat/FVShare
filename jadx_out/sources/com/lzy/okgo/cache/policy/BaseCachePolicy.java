package com.lzy.okgo.cache.policy;

import android.graphics.Bitmap;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.exception.HttpException;
import com.lzy.okgo.p003db.CacheManager;
import com.lzy.okgo.request.Request;
import com.lzy.okgo.utils.HeaderParser;
import com.lzy.okgo.utils.HttpUtils;
import java.io.IOException;
import java.net.SocketTimeoutException;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.Response;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BaseCachePolicy<T> implements CachePolicy<T> {
    protected CacheEntity<T> cacheEntity;
    protected volatile boolean canceled;
    protected volatile int currentRetryCount = 0;
    protected boolean executed;
    protected Callback<T> mCallback;
    protected Call rawCall;
    protected Request<T, ? extends Request> request;

    public BaseCachePolicy(Request<T, ? extends Request> request) {
        this.request = request;
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public boolean onAnalysisResponse(Call call, Response response) {
        return false;
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public CacheEntity<T> prepareCache() {
        if (this.request.getCacheKey() == null) {
            this.request.cacheKey(HttpUtils.createUrlFromParams(this.request.getBaseUrl(), this.request.getParams().urlParamsMap));
        }
        if (this.request.getCacheMode() == null) {
            this.request.cacheMode(CacheMode.NO_CACHE);
        }
        CacheMode cacheMode = this.request.getCacheMode();
        if (cacheMode != CacheMode.NO_CACHE) {
            this.cacheEntity = (CacheEntity<T>) CacheManager.getInstance().get(this.request.getCacheKey());
            HeaderParser.addCacheHeaders(this.request, this.cacheEntity, cacheMode);
            if (this.cacheEntity != null && this.cacheEntity.checkExpire(cacheMode, this.request.getCacheTime(), System.currentTimeMillis())) {
                this.cacheEntity.setExpire(true);
            }
        }
        if (this.cacheEntity == null || this.cacheEntity.isExpire() || this.cacheEntity.getData() == null || this.cacheEntity.getResponseHeaders() == null) {
            this.cacheEntity = null;
        }
        return this.cacheEntity;
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public synchronized Call prepareRawCall() throws Throwable {
        if (this.executed) {
            throw HttpException.COMMON("Already executed!");
        }
        this.executed = true;
        this.rawCall = this.request.getRawCall();
        if (this.canceled) {
            this.rawCall.cancel();
        }
        return this.rawCall;
    }

    protected com.lzy.okgo.model.Response<T> requestNetworkSync() {
        com.lzy.okgo.model.Response<T> responseError;
        try {
            Response response = this.rawCall.execute();
            int responseCode = response.code();
            if (responseCode == 404 || responseCode >= 500) {
                responseError = com.lzy.okgo.model.Response.error(false, this.rawCall, response, HttpException.NET_ERROR());
            } else {
                T body = this.request.getConverter().convertResponse(response);
                saveCache(response.headers(), body);
                responseError = com.lzy.okgo.model.Response.success(false, body, this.rawCall, response);
            }
            return responseError;
        } catch (Throwable throwable) {
            if ((throwable instanceof SocketTimeoutException) && this.currentRetryCount < this.request.getRetryCount()) {
                this.currentRetryCount++;
                this.rawCall = this.request.getRawCall();
                if (this.canceled) {
                    this.rawCall.cancel();
                } else {
                    requestNetworkSync();
                }
            }
            return com.lzy.okgo.model.Response.error(false, this.rawCall, null, throwable);
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.BaseCachePolicy$1 */
    class C13751 implements okhttp3.Callback {
        C13751() {
        }

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException e) {
            if ((e instanceof SocketTimeoutException) && BaseCachePolicy.this.currentRetryCount < BaseCachePolicy.this.request.getRetryCount()) {
                BaseCachePolicy.this.currentRetryCount++;
                BaseCachePolicy.this.rawCall = BaseCachePolicy.this.request.getRawCall();
                if (BaseCachePolicy.this.canceled) {
                    BaseCachePolicy.this.rawCall.cancel();
                    return;
                } else {
                    BaseCachePolicy.this.rawCall.enqueue(this);
                    return;
                }
            }
            if (!call.isCanceled()) {
                com.lzy.okgo.model.Response<T> error = com.lzy.okgo.model.Response.error(false, call, null, e);
                BaseCachePolicy.this.onError(error);
            }
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws IOException {
            int responseCode = response.code();
            if (responseCode == 404 || responseCode >= 500) {
                com.lzy.okgo.model.Response<T> error = com.lzy.okgo.model.Response.error(false, call, response, HttpException.NET_ERROR());
                BaseCachePolicy.this.onError(error);
            } else if (!BaseCachePolicy.this.onAnalysisResponse(call, response)) {
                try {
                    T body = BaseCachePolicy.this.request.getConverter().convertResponse(response);
                    BaseCachePolicy.this.saveCache(response.headers(), body);
                    com.lzy.okgo.model.Response<T> success = com.lzy.okgo.model.Response.success(false, body, call, response);
                    BaseCachePolicy.this.onSuccess(success);
                } catch (Throwable throwable) {
                    com.lzy.okgo.model.Response<T> error2 = com.lzy.okgo.model.Response.error(false, call, response, throwable);
                    BaseCachePolicy.this.onError(error2);
                }
            }
        }
    }

    protected void requestNetworkAsync() {
        this.rawCall.enqueue(new C13751());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveCache(Headers headers, T data) {
        if (this.request.getCacheMode() != CacheMode.NO_CACHE && !(data instanceof Bitmap)) {
            CacheEntity<T> cache = HeaderParser.createCacheEntity(headers, data, this.request.getCacheMode(), this.request.getCacheKey());
            if (cache == null) {
                CacheManager.getInstance().remove(this.request.getCacheKey());
            } else {
                CacheManager.getInstance().replace(this.request.getCacheKey(), cache);
            }
        }
    }

    protected void runOnUiThread(Runnable run) {
        OkGo.getInstance().getDelivery().post(run);
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public boolean isExecuted() {
        return this.executed;
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void cancel() {
        this.canceled = true;
        if (this.rawCall != null) {
            this.rawCall.cancel();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public boolean isCanceled() {
        boolean z = true;
        if (!this.canceled) {
            synchronized (this) {
                z = this.rawCall != null && this.rawCall.isCanceled();
            }
        }
        return z;
    }
}
