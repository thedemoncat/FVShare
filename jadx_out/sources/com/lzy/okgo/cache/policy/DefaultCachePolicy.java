package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.exception.CacheException;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.Request;
import okhttp3.Call;

/* JADX INFO: loaded from: classes12.dex */
public class DefaultCachePolicy<T> extends BaseCachePolicy<T> {
    public DefaultCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.DefaultCachePolicy$1 */
    class RunnableC13761 implements Runnable {
        final /* synthetic */ Response val$success;

        RunnableC13761(Response response) {
            this.val$success = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultCachePolicy.this.mCallback.onSuccess(this.val$success);
            DefaultCachePolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onSuccess(Response<T> success) {
        runOnUiThread(new RunnableC13761(success));
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.DefaultCachePolicy$2 */
    class RunnableC13772 implements Runnable {
        final /* synthetic */ Response val$error;

        RunnableC13772(Response response) {
            this.val$error = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultCachePolicy.this.mCallback.onError(this.val$error);
            DefaultCachePolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onError(Response<T> error) {
        runOnUiThread(new RunnableC13772(error));
    }

    @Override // com.lzy.okgo.cache.policy.BaseCachePolicy, com.lzy.okgo.cache.policy.CachePolicy
    public boolean onAnalysisResponse(Call call, okhttp3.Response response) {
        if (response.code() != 304) {
            return false;
        }
        if (this.cacheEntity == null) {
            Response<T> error = Response.error(true, call, response, CacheException.NON_AND_304(this.request.getCacheKey()));
            runOnUiThread(new RunnableC13783(error));
            return true;
        }
        Response<T> success = Response.success(true, this.cacheEntity.getData(), call, response);
        runOnUiThread(new RunnableC13794(success));
        return true;
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.DefaultCachePolicy$3 */
    class RunnableC13783 implements Runnable {
        final /* synthetic */ Response val$error;

        RunnableC13783(Response response) {
            this.val$error = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultCachePolicy.this.mCallback.onError(this.val$error);
            DefaultCachePolicy.this.mCallback.onFinish();
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.DefaultCachePolicy$4 */
    class RunnableC13794 implements Runnable {
        final /* synthetic */ Response val$success;

        RunnableC13794(Response response) {
            this.val$success = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultCachePolicy.this.mCallback.onCacheSuccess(this.val$success);
            DefaultCachePolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public Response<T> requestSync(CacheEntity<T> cacheEntity) {
        try {
            prepareRawCall();
            Response<T> response = requestNetworkSync();
            if (response.isSuccessful() && response.code() == 304) {
                if (cacheEntity == null) {
                    return Response.error(true, this.rawCall, response.getRawResponse(), CacheException.NON_AND_304(this.request.getCacheKey()));
                }
                return Response.success(true, cacheEntity.getData(), this.rawCall, response.getRawResponse());
            }
            return response;
        } catch (Throwable throwable) {
            return Response.error(false, this.rawCall, null, throwable);
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.DefaultCachePolicy$5 */
    class RunnableC13805 implements Runnable {
        RunnableC13805() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DefaultCachePolicy.this.mCallback.onStart(DefaultCachePolicy.this.request);
            try {
                DefaultCachePolicy.this.prepareRawCall();
                DefaultCachePolicy.this.requestNetworkAsync();
            } catch (Throwable throwable) {
                Response.error(false, DefaultCachePolicy.this.rawCall, null, throwable);
            }
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void requestAsync(CacheEntity<T> cacheEntity, Callback<T> callback) {
        this.mCallback = callback;
        runOnUiThread(new RunnableC13805());
    }
}
