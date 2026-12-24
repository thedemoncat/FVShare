package org.xutils.http;

import android.text.TextUtils;
import java.io.Closeable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.xutils.C1821x;
import org.xutils.common.Callback;
import org.xutils.common.task.AbsTask;
import org.xutils.common.task.Priority;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.common.util.ParameterizedTypeUtil;
import org.xutils.http.app.HttpRetryHandler;
import org.xutils.http.app.RedirectHandler;
import org.xutils.http.app.RequestInterceptListener;
import org.xutils.http.app.RequestTracker;
import org.xutils.http.request.UriRequest;
import org.xutils.http.request.UriRequestFactory;
import org.xutils.p011ex.HttpException;
import org.xutils.p011ex.HttpRedirectException;

/* JADX INFO: loaded from: classes51.dex */
public class HttpTask<ResultType> extends AbsTask<ResultType> implements ProgressHandler {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final PriorityExecutor CACHE_EXECUTOR;
    private static final HashMap<String, WeakReference<HttpTask<?>>> DOWNLOAD_TASK;
    private static final int FLAG_CACHE = 2;
    private static final int FLAG_PROGRESS = 3;
    private static final int FLAG_REQUEST_CREATED = 1;
    private static final PriorityExecutor HTTP_EXECUTOR;
    private static final int MAX_FILE_LOAD_WORKER = 3;
    private static final AtomicInteger sCurrFileLoadCount;
    private Callback.CacheCallback<ResultType> cacheCallback;
    private final Object cacheLock;
    private final Callback.CommonCallback<ResultType> callback;
    private final Executor executor;
    private volatile boolean hasException;
    private long lastUpdateTime;
    private Type loadType;
    private long loadingUpdateMaxTimeSpan;
    private RequestParams params;
    private Callback.PrepareCallback prepareCallback;
    private Callback.ProgressCallback progressCallback;
    private Object rawResult;
    private UriRequest request;
    private RequestInterceptListener requestInterceptListener;
    private HttpTask<ResultType>.RequestWorker requestWorker;
    private RequestTracker tracker;
    private volatile Boolean trustCache;

    static {
        $assertionsDisabled = !HttpTask.class.desiredAssertionStatus();
        sCurrFileLoadCount = new AtomicInteger(0);
        DOWNLOAD_TASK = new HashMap<>(1);
        HTTP_EXECUTOR = new PriorityExecutor(5, true);
        CACHE_EXECUTOR = new PriorityExecutor(5, true);
    }

    public HttpTask(RequestParams params, Callback.Cancelable cancelHandler, Callback.CommonCallback<ResultType> callback) {
        super(cancelHandler);
        this.hasException = false;
        this.rawResult = null;
        this.trustCache = null;
        this.cacheLock = new Object();
        this.loadingUpdateMaxTimeSpan = 300L;
        if (!$assertionsDisabled && params == null) {
            throw new AssertionError();
        }
        if (!$assertionsDisabled && callback == null) {
            throw new AssertionError();
        }
        this.params = params;
        this.callback = callback;
        if (callback instanceof Callback.CacheCallback) {
            this.cacheCallback = (Callback.CacheCallback) callback;
        }
        if (callback instanceof Callback.PrepareCallback) {
            this.prepareCallback = (Callback.PrepareCallback) callback;
        }
        if (callback instanceof Callback.ProgressCallback) {
            this.progressCallback = (Callback.ProgressCallback) callback;
        }
        if (callback instanceof RequestInterceptListener) {
            this.requestInterceptListener = (RequestInterceptListener) callback;
        }
        RequestTracker customTracker = params.getRequestTracker();
        if (customTracker == null) {
            if (callback instanceof RequestTracker) {
                customTracker = (RequestTracker) callback;
            } else {
                customTracker = UriRequestFactory.getDefaultTracker();
            }
        }
        if (customTracker != null) {
            this.tracker = new RequestTrackerWrapper(customTracker);
        }
        if (params.getExecutor() != null) {
            this.executor = params.getExecutor();
        } else if (this.cacheCallback != null) {
            this.executor = CACHE_EXECUTOR;
        } else {
            this.executor = HTTP_EXECUTOR;
        }
    }

    private void resolveLoadType() {
        Class<?> callBackType = this.callback.getClass();
        if (this.callback instanceof Callback.TypedCallback) {
            this.loadType = ((Callback.TypedCallback) this.callback).getLoadType();
        } else if (this.callback instanceof Callback.PrepareCallback) {
            this.loadType = ParameterizedTypeUtil.getParameterizedType(callBackType, Callback.PrepareCallback.class, 0);
        } else {
            this.loadType = ParameterizedTypeUtil.getParameterizedType(callBackType, Callback.CommonCallback.class, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public UriRequest createNewRequest() throws Throwable {
        this.params.init();
        UriRequest result = UriRequestFactory.getUriRequest(this.params, this.loadType);
        result.setCallingClassLoader(this.callback.getClass().getClassLoader());
        result.setProgressHandler(this);
        this.loadingUpdateMaxTimeSpan = this.params.getLoadingUpdateMaxTimeSpan();
        update(1, result);
        return result;
    }

    private void checkDownloadTask() {
        if (File.class == this.loadType) {
            synchronized (DOWNLOAD_TASK) {
                String downloadTaskKey = this.params.getSaveFilePath();
                if (!TextUtils.isEmpty(downloadTaskKey)) {
                    WeakReference<HttpTask<?>> taskRef = DOWNLOAD_TASK.get(downloadTaskKey);
                    if (taskRef != null) {
                        HttpTask<?> task = taskRef.get();
                        if (task != null) {
                            task.cancel();
                            task.closeRequestSync();
                        }
                        DOWNLOAD_TASK.remove(downloadTaskKey);
                    }
                    DOWNLOAD_TASK.put(downloadTaskKey, new WeakReference<>(this));
                }
                if (DOWNLOAD_TASK.size() > 3) {
                    Iterator<Map.Entry<String, WeakReference<HttpTask<?>>>> entryItr = DOWNLOAD_TASK.entrySet().iterator();
                    while (entryItr.hasNext()) {
                        Map.Entry<String, WeakReference<HttpTask<?>>> next = entryItr.next();
                        WeakReference<HttpTask<?>> value = next.getValue();
                        if (value == null || value.get() == null) {
                            entryItr.remove();
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00e8 */
    @Override // org.xutils.common.task.AbsTask
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected ResultType doBackground() throws Throwable {
        Object objPrepare;
        if (isCancelled()) {
            throw new Callback.CancelledException("cancelled before request");
        }
        resolveLoadType();
        this.request = createNewRequest();
        checkDownloadTask();
        int i = 0;
        Throwable cancelledException = null;
        HttpRetryHandler httpRetryHandler = this.params.getHttpRetryHandler();
        if (httpRetryHandler == null) {
            httpRetryHandler = new HttpRetryHandler();
        }
        httpRetryHandler.setMaxRetryCount(this.params.getMaxRetryCount());
        if (isCancelled()) {
            throw new Callback.CancelledException("cancelled before request");
        }
        Object objPrepare2 = null;
        if (this.cacheCallback != null && HttpMethod.permitsCache(this.params.getMethod())) {
            try {
                clearRawResult();
                LogUtil.m1251d("load cache: " + this.request.getRequestUri());
                this.rawResult = this.request.loadResultFromCache();
            } catch (Throwable th) {
                LogUtil.m1260w("load disk cache error", th);
            }
            if (isCancelled()) {
                clearRawResult();
                throw new Callback.CancelledException("cancelled before request");
            }
            if (this.rawResult != null) {
                if (this.prepareCallback != null) {
                    try {
                        try {
                            objPrepare2 = this.prepareCallback.prepare(this.rawResult);
                            clearRawResult();
                        } catch (Throwable th2) {
                            objPrepare2 = null;
                            LogUtil.m1260w("prepare disk cache error", th2);
                            clearRawResult();
                        }
                    } catch (Throwable th3) {
                        clearRawResult();
                        throw th3;
                    }
                } else {
                    objPrepare2 = this.rawResult;
                }
                if (isCancelled()) {
                    throw new Callback.CancelledException("cancelled before request");
                }
                if (objPrepare2 != null) {
                    update(2, objPrepare2);
                    while (this.trustCache == null) {
                        synchronized (this.cacheLock) {
                            try {
                                this.cacheLock.wait();
                            } catch (InterruptedException e) {
                                throw new Callback.CancelledException("cancelled before request");
                            } catch (Throwable th4) {
                            }
                        }
                    }
                    if (this.trustCache.booleanValue()) {
                        return null;
                    }
                }
            }
        }
        if (this.trustCache == null) {
            this.trustCache = false;
        }
        if (objPrepare2 == null) {
            this.request.clearCacheHeader();
        }
        if ((this.callback instanceof Callback.ProxyCacheCallback) && ((Callback.ProxyCacheCallback) this.callback).onlyCache()) {
            return null;
        }
        boolean zCanRetry = true;
        ResultType resulttype = (ResultType) null;
        while (zCanRetry) {
            zCanRetry = false;
            try {
                try {
                    if (isCancelled()) {
                        throw new Callback.CancelledException("cancelled before request");
                    }
                    this.request.close();
                    try {
                        clearRawResult();
                        LogUtil.m1251d("load: " + this.request.getRequestUri());
                        this.requestWorker = new RequestWorker(this, null);
                        this.requestWorker.request();
                        if (this.requestWorker.f1215ex != null) {
                            throw this.requestWorker.f1215ex;
                        }
                        this.rawResult = this.requestWorker.result;
                        if (this.prepareCallback != null) {
                            if (isCancelled()) {
                                throw new Callback.CancelledException("cancelled before request");
                            }
                            try {
                                objPrepare = this.prepareCallback.prepare(this.rawResult);
                                try {
                                    clearRawResult();
                                } catch (HttpRedirectException e2) {
                                    resulttype = (ResultType) objPrepare;
                                    zCanRetry = true;
                                    LogUtil.m1259w("Http Redirect:" + this.params.getUri());
                                } catch (Throwable th5) {
                                    th = th5;
                                    resulttype = (ResultType) objPrepare;
                                    switch (this.request.getResponseCode()) {
                                        case 204:
                                        case 205:
                                        case 304:
                                            return null;
                                        default:
                                            cancelledException = th;
                                            if (isCancelled() && !(cancelledException instanceof Callback.CancelledException)) {
                                                cancelledException = new Callback.CancelledException("canceled by user");
                                            }
                                            i++;
                                            zCanRetry = httpRetryHandler.canRetry(this.request, cancelledException, i);
                                            break;
                                    }
                                }
                            } catch (Throwable th6) {
                                clearRawResult();
                                throw th6;
                            }
                        } else {
                            objPrepare = this.rawResult;
                        }
                        if (this.cacheCallback != null && HttpMethod.permitsCache(this.params.getMethod())) {
                            this.request.save2Cache();
                        }
                        if (isCancelled()) {
                            throw new Callback.CancelledException("cancelled after request");
                        }
                        resulttype = (ResultType) objPrepare;
                    } catch (Throwable th7) {
                        clearRawResult();
                        if (isCancelled()) {
                            throw new Callback.CancelledException("cancelled during request");
                        }
                        throw th7;
                    }
                } catch (HttpRedirectException e3) {
                }
            } catch (Throwable th8) {
                th = th8;
            }
        }
        if (cancelledException == null || resulttype != null || this.trustCache.booleanValue()) {
            return resulttype;
        }
        this.hasException = true;
        throw cancelledException;
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onUpdate(int i, Object... objArr) {
        switch (i) {
            case 1:
                if (this.tracker != null) {
                    this.tracker.onRequestCreated((UriRequest) objArr[0]);
                    return;
                }
                return;
            case 2:
                synchronized (this.cacheLock) {
                    try {
                        try {
                            Object obj = objArr[0];
                            if (this.tracker != null) {
                                this.tracker.onCache(this.request, obj);
                            }
                            this.trustCache = Boolean.valueOf(this.cacheCallback.onCache((ResultType) obj));
                            this.cacheLock.notifyAll();
                        } catch (Throwable th) {
                            this.trustCache = false;
                            this.callback.onError(th, true);
                            this.cacheLock.notifyAll();
                        }
                    } catch (Throwable th2) {
                        this.cacheLock.notifyAll();
                        throw th2;
                    }
                }
                return;
            case 3:
                if (this.progressCallback != null && objArr.length == 3) {
                    try {
                        this.progressCallback.onLoading(((Number) objArr[0]).longValue(), ((Number) objArr[1]).longValue(), ((Boolean) objArr[2]).booleanValue());
                        return;
                    } catch (Throwable th3) {
                        this.callback.onError(th3, true);
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onWaiting() {
        if (this.tracker != null) {
            this.tracker.onWaiting(this.params);
        }
        if (this.progressCallback != null) {
            this.progressCallback.onWaiting();
        }
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onStarted() {
        if (this.tracker != null) {
            this.tracker.onStart(this.params);
        }
        if (this.progressCallback != null) {
            this.progressCallback.onStarted();
        }
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onSuccess(ResultType result) {
        if (!this.hasException) {
            if (this.tracker != null) {
                this.tracker.onSuccess(this.request, result);
            }
            this.callback.onSuccess(result);
        }
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onError(Throwable ex, boolean isCallbackError) {
        if (this.tracker != null) {
            this.tracker.onError(this.request, ex, isCallbackError);
        }
        this.callback.onError(ex, isCallbackError);
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onCancelled(Callback.CancelledException cex) {
        if (this.tracker != null) {
            this.tracker.onCancelled(this.request);
        }
        this.callback.onCancelled(cex);
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onFinished() {
        if (this.tracker != null) {
            this.tracker.onFinished(this.request);
        }
        C1821x.task().run(new RunnableC18061());
        this.callback.onFinished();
    }

    /* JADX INFO: renamed from: org.xutils.http.HttpTask$1 */
    class RunnableC18061 implements Runnable {
        RunnableC18061() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpTask.this.closeRequestSync();
        }
    }

    private void clearRawResult() {
        if (this.rawResult instanceof Closeable) {
            IOUtil.closeQuietly((Closeable) this.rawResult);
        }
        this.rawResult = null;
    }

    /* JADX INFO: renamed from: org.xutils.http.HttpTask$2 */
    class RunnableC18072 implements Runnable {
        RunnableC18072() {
        }

        @Override // java.lang.Runnable
        public void run() {
            HttpTask.this.closeRequestSync();
        }
    }

    @Override // org.xutils.common.task.AbsTask
    protected void cancelWorks() {
        C1821x.task().run(new RunnableC18072());
    }

    @Override // org.xutils.common.task.AbsTask
    protected boolean isCancelFast() {
        return this.params.isCancelFast();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeRequestSync() {
        clearRawResult();
        IOUtil.closeQuietly(this.request);
    }

    @Override // org.xutils.common.task.AbsTask
    public Executor getExecutor() {
        return this.executor;
    }

    @Override // org.xutils.common.task.AbsTask
    public Priority getPriority() {
        return this.params.getPriority();
    }

    @Override // org.xutils.http.ProgressHandler
    public boolean updateProgress(long total, long current, boolean forceUpdateUI) {
        if (isCancelled() || isFinished()) {
            return false;
        }
        if (this.progressCallback != null && this.request != null && total > 0) {
            if (total < current) {
                total = current;
            }
            if (forceUpdateUI) {
                this.lastUpdateTime = System.currentTimeMillis();
                update(3, Long.valueOf(total), Long.valueOf(current), Boolean.valueOf(this.request.isLoading()));
            } else {
                long currTime = System.currentTimeMillis();
                if (currTime - this.lastUpdateTime >= this.loadingUpdateMaxTimeSpan) {
                    this.lastUpdateTime = currTime;
                    update(3, Long.valueOf(total), Long.valueOf(current), Boolean.valueOf(this.request.isLoading()));
                }
            }
        }
        return (isCancelled() || isFinished()) ? false : true;
    }

    public String toString() {
        return this.params.toString();
    }

    private final class RequestWorker {

        /* JADX INFO: renamed from: ex */
        Throwable f1215ex;
        Object result;

        /* synthetic */ RequestWorker(HttpTask x0, RunnableC18061 x1) {
            this();
        }

        private RequestWorker() {
        }

        /* JADX WARN: Code duplicated, block: B:48:0x00d5  */
        /* JADX WARN: Code duplicated, block: B:59:0x0104  */
        public void request() {
            HttpException httpEx;
            int errorCode;
            RedirectHandler redirectHandler;
            String str;
            boolean interrupted = false;
            try {
                try {
                    if (File.class == HttpTask.this.loadType) {
                        while (HttpTask.sCurrFileLoadCount.get() >= 3 && !HttpTask.this.isCancelled()) {
                            synchronized (HttpTask.sCurrFileLoadCount) {
                                try {
                                    HttpTask.sCurrFileLoadCount.wait(10L);
                                } catch (InterruptedException e) {
                                    interrupted = true;
                                    HttpTask.sCurrFileLoadCount.incrementAndGet();
                                    if (interrupted) {
                                    }
                                    StringBuilder sbAppend = new StringBuilder().append("cancelled before request");
                                    if (interrupted) {
                                        str = "(interrupted)";
                                    } else {
                                        str = "";
                                    }
                                    throw new Callback.CancelledException(sbAppend.append(str).toString());
                                } catch (Throwable th) {
                                }
                            }
                        }
                        HttpTask.sCurrFileLoadCount.incrementAndGet();
                    }
                    if (!interrupted || HttpTask.this.isCancelled()) {
                        StringBuilder sbAppend2 = new StringBuilder().append("cancelled before request");
                        if (interrupted) {
                            str = "(interrupted)";
                        } else {
                            str = "";
                        }
                        throw new Callback.CancelledException(sbAppend2.append(str).toString());
                    }
                    try {
                        HttpTask.this.request.setRequestInterceptListener(HttpTask.this.requestInterceptListener);
                        this.result = HttpTask.this.request.loadResult();
                    } catch (Throwable ex) {
                        this.f1215ex = ex;
                    }
                    if (this.f1215ex != null) {
                        throw this.f1215ex;
                    }
                    if (File.class == HttpTask.this.loadType) {
                        synchronized (HttpTask.sCurrFileLoadCount) {
                            HttpTask.sCurrFileLoadCount.decrementAndGet();
                            HttpTask.sCurrFileLoadCount.notifyAll();
                        }
                    }
                } catch (Throwable ex2) {
                    this.f1215ex = ex2;
                    if ((ex2 instanceof HttpException) && (((errorCode = (httpEx = (HttpException) ex2).getCode()) == 301 || errorCode == 302) && (redirectHandler = HttpTask.this.params.getRedirectHandler()) != null)) {
                        try {
                            RequestParams redirectParams = redirectHandler.getRedirectParams(HttpTask.this.request);
                            if (redirectParams != null) {
                                if (redirectParams.getMethod() == null) {
                                    redirectParams.setMethod(HttpTask.this.params.getMethod());
                                }
                                HttpTask.this.params = redirectParams;
                                HttpTask.this.request = HttpTask.this.createNewRequest();
                                this.f1215ex = new HttpRedirectException(errorCode, httpEx.getMessage(), httpEx.getResult());
                            }
                        } catch (Throwable th2) {
                            this.f1215ex = ex2;
                        }
                    }
                    if (File.class == HttpTask.this.loadType) {
                        synchronized (HttpTask.sCurrFileLoadCount) {
                            HttpTask.sCurrFileLoadCount.decrementAndGet();
                            HttpTask.sCurrFileLoadCount.notifyAll();
                        }
                    }
                }
            } catch (Throwable th3) {
                if (File.class == HttpTask.this.loadType) {
                    synchronized (HttpTask.sCurrFileLoadCount) {
                        HttpTask.sCurrFileLoadCount.decrementAndGet();
                        HttpTask.sCurrFileLoadCount.notifyAll();
                    }
                }
                throw th3;
            }
        }
    }
}
