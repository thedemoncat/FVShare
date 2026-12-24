package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.Request;

/* JADX INFO: loaded from: classes12.dex */
public class RequestFailedCachePolicy<T> extends BaseCachePolicy<T> {
    public RequestFailedCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.RequestFailedCachePolicy$1 */
    class RunnableC13901 implements Runnable {
        final /* synthetic */ Response val$success;

        RunnableC13901(Response response) {
            this.val$success = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestFailedCachePolicy.this.mCallback.onSuccess(this.val$success);
            RequestFailedCachePolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onSuccess(Response<T> success) {
        runOnUiThread(new RunnableC13901(success));
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onError(Response<T> error) {
        if (this.cacheEntity != null) {
            Response<T> cacheSuccess = Response.success(true, this.cacheEntity.getData(), error.getRawCall(), error.getRawResponse());
            runOnUiThread(new RunnableC13912(cacheSuccess));
        } else {
            runOnUiThread(new RunnableC13923(error));
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.RequestFailedCachePolicy$2 */
    class RunnableC13912 implements Runnable {
        final /* synthetic */ Response val$cacheSuccess;

        RunnableC13912(Response response) {
            this.val$cacheSuccess = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestFailedCachePolicy.this.mCallback.onCacheSuccess(this.val$cacheSuccess);
            RequestFailedCachePolicy.this.mCallback.onFinish();
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.RequestFailedCachePolicy$3 */
    class RunnableC13923 implements Runnable {
        final /* synthetic */ Response val$error;

        RunnableC13923(Response response) {
            this.val$error = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestFailedCachePolicy.this.mCallback.onError(this.val$error);
            RequestFailedCachePolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public Response<T> requestSync(CacheEntity<T> cacheEntity) {
        try {
            prepareRawCall();
            Response<T> response = requestNetworkSync();
            if (!response.isSuccessful() && cacheEntity != null) {
                return Response.success(true, cacheEntity.getData(), this.rawCall, response.getRawResponse());
            }
            return response;
        } catch (Throwable throwable) {
            return Response.error(false, this.rawCall, null, throwable);
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.RequestFailedCachePolicy$4 */
    class RunnableC13934 implements Runnable {
        RunnableC13934() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RequestFailedCachePolicy.this.mCallback.onStart(RequestFailedCachePolicy.this.request);
            try {
                RequestFailedCachePolicy.this.prepareRawCall();
                RequestFailedCachePolicy.this.requestNetworkAsync();
            } catch (Throwable throwable) {
                Response.error(false, RequestFailedCachePolicy.this.rawCall, null, throwable);
            }
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void requestAsync(CacheEntity<T> cacheEntity, Callback<T> callback) {
        this.mCallback = callback;
        runOnUiThread(new RunnableC13934());
    }
}
