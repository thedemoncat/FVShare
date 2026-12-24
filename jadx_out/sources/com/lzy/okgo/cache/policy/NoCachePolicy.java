package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.Request;

/* JADX INFO: loaded from: classes12.dex */
public class NoCachePolicy<T> extends BaseCachePolicy<T> {
    public NoCachePolicy(Request<T, ? extends Request> request) {
        super(request);
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.NoCachePolicy$1 */
    class RunnableC13841 implements Runnable {
        final /* synthetic */ Response val$success;

        RunnableC13841(Response response) {
            this.val$success = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            NoCachePolicy.this.mCallback.onSuccess(this.val$success);
            NoCachePolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onSuccess(Response<T> success) {
        runOnUiThread(new RunnableC13841(success));
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.NoCachePolicy$2 */
    class RunnableC13852 implements Runnable {
        final /* synthetic */ Response val$error;

        RunnableC13852(Response response) {
            this.val$error = response;
        }

        @Override // java.lang.Runnable
        public void run() {
            NoCachePolicy.this.mCallback.onError(this.val$error);
            NoCachePolicy.this.mCallback.onFinish();
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void onError(Response<T> error) {
        runOnUiThread(new RunnableC13852(error));
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public Response<T> requestSync(CacheEntity<T> cacheEntity) {
        try {
            prepareRawCall();
            return requestNetworkSync();
        } catch (Throwable throwable) {
            return Response.error(false, this.rawCall, null, throwable);
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.cache.policy.NoCachePolicy$3 */
    class RunnableC13863 implements Runnable {
        RunnableC13863() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NoCachePolicy.this.mCallback.onStart(NoCachePolicy.this.request);
            try {
                NoCachePolicy.this.prepareRawCall();
                NoCachePolicy.this.requestNetworkAsync();
            } catch (Throwable throwable) {
                Response.error(false, NoCachePolicy.this.rawCall, null, throwable);
            }
        }
    }

    @Override // com.lzy.okgo.cache.policy.CachePolicy
    public void requestAsync(CacheEntity<T> cacheEntity, Callback<T> callback) {
        this.mCallback = callback;
        runOnUiThread(new RunnableC13863());
    }
}
