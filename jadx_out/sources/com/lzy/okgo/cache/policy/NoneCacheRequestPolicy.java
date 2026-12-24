package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.Request;

/* JADX INFO: loaded from: classes12.dex */
public class NoneCacheRequestPolicy<T> extends BaseCachePolicy<T> {
    public NoneCacheRequestPolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.NoneCacheRequestPolicy$1 */
    class RunnableC13871 implements Runnable {
        final /* synthetic */ Response val$success;

        RunnableC13871(Response response) {
            this.val$success = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            NoneCacheRequestPolicy.this.mCallback.onSuccess(this.val$success);
            NoneCacheRequestPolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onSuccess(Response<T> success) {
        runOnUiThread(new RunnableC13871(success));
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.NoneCacheRequestPolicy$2 */
    class RunnableC13882 implements Runnable {
        final /* synthetic */ Response val$error;

        RunnableC13882(Response response) {
            this.val$error = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            NoneCacheRequestPolicy.this.mCallback.onError(this.val$error);
            NoneCacheRequestPolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onError(Response<T> error) {
        runOnUiThread(new RunnableC13882(error));
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public Response<T> requestSync(CacheEntity<T> cacheEntity) {
        try {
            prepareRawCall();
            Response<T> response = null;
            if (cacheEntity != null) {
                response = Response.success(true, cacheEntity.getData(), this.rawCall, null);
            }
            if (response == null) {
                Response<T> response2 = requestNetworkSync();
                return response2;
            }
            return response;
        } catch (Throwable throwable) {
            Response<T> response3 = Response.error(false, this.rawCall, null, throwable);
            return response3;
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.NoneCacheRequestPolicy$3 */
    class RunnableC13893 implements Runnable {
        final /* synthetic */ CacheEntity val$cacheEntity;

        RunnableC13893(CacheEntity cacheEntity) {
            this.val$cacheEntity = cacheEntity;
        }

        @Override // java.lang.Runnable
        public void run() {
            NoneCacheRequestPolicy.this.mCallback.onStart(NoneCacheRequestPolicy.this.request);
            try {
                NoneCacheRequestPolicy.this.prepareRawCall();
                if (this.val$cacheEntity != null) {
                    Response<T> success = Response.success(true, this.val$cacheEntity.getData(), NoneCacheRequestPolicy.this.rawCall, null);
                    NoneCacheRequestPolicy.this.mCallback.onCacheSuccess(success);
                    NoneCacheRequestPolicy.this.mCallback.onFinish();
                    return;
                }
                NoneCacheRequestPolicy.this.requestNetworkAsync();
            } catch (Throwable throwable) {
                Response.error(false, NoneCacheRequestPolicy.this.rawCall, null, throwable);
            }
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void requestAsync(CacheEntity<T> cacheEntity, Callback<T> callback) {
        this.mCallback = callback;
        runOnUiThread(new RunnableC13893(cacheEntity));
    }
}
