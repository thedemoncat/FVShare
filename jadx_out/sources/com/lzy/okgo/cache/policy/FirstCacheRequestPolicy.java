package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.Request;

/* JADX INFO: loaded from: classes12.dex */
public class FirstCacheRequestPolicy<T> extends BaseCachePolicy<T> {
    public FirstCacheRequestPolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.FirstCacheRequestPolicy$1 */
    class RunnableC13811 implements Runnable {
        final /* synthetic */ Response val$success;

        RunnableC13811(Response response) {
            this.val$success = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            FirstCacheRequestPolicy.this.mCallback.onSuccess(this.val$success);
            FirstCacheRequestPolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onSuccess(Response<T> success) {
        runOnUiThread(new RunnableC13811(success));
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.FirstCacheRequestPolicy$2 */
    class RunnableC13822 implements Runnable {
        final /* synthetic */ Response val$error;

        RunnableC13822(Response response) {
            this.val$error = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            FirstCacheRequestPolicy.this.mCallback.onError(this.val$error);
            FirstCacheRequestPolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onError(Response<T> error) {
        runOnUiThread(new RunnableC13822(error));
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public Response<T> requestSync(CacheEntity<T> cacheEntity) {
        try {
            prepareRawCall();
            if (cacheEntity != null) {
                Response.success(true, cacheEntity.getData(), this.rawCall, null);
            }
            Response<T> response = requestNetworkSync();
            if (!response.isSuccessful() && cacheEntity != null) {
                return Response.success(true, cacheEntity.getData(), this.rawCall, response.getRawResponse());
            }
            return response;
        } catch (Throwable throwable) {
            return Response.error(false, this.rawCall, null, throwable);
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.FirstCacheRequestPolicy$3 */
    class RunnableC13833 implements Runnable {
        final /* synthetic */ CacheEntity val$cacheEntity;

        RunnableC13833(CacheEntity cacheEntity) {
            this.val$cacheEntity = cacheEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            FirstCacheRequestPolicy.this.mCallback.onStart(FirstCacheRequestPolicy.this.request);
            try {
                FirstCacheRequestPolicy.this.prepareRawCall();
                if (this.val$cacheEntity != null) {
                    Response<T> success = Response.success(true, this.val$cacheEntity.getData(), FirstCacheRequestPolicy.this.rawCall, null);
                    FirstCacheRequestPolicy.this.mCallback.onCacheSuccess(success);
                }
                FirstCacheRequestPolicy.this.requestNetworkAsync();
            } catch (Throwable throwable) {
                Response.error(false, FirstCacheRequestPolicy.this.rawCall, null, throwable);
            }
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void requestAsync(CacheEntity<T> cacheEntity, Callback<T> callback) {
        this.mCallback = callback;
        runOnUiThread(new RunnableC13833(cacheEntity));
    }
}
