package org.xutils.image;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.widget.ImageView;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicLong;
import org.xutils.C1821x;
import org.xutils.cache.LruCache;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.Callback;
import org.xutils.common.task.Priority;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;
import org.xutils.http.RequestParams;
import org.xutils.p011ex.FileLockedException;

/* JADX INFO: loaded from: classes51.dex */
final class ImageLoader implements Callback.PrepareCallback<File, Drawable>, Callback.CacheCallback<Drawable>, Callback.ProgressCallback<Drawable>, Callback.TypedCallback<Drawable>, Callback.Cancelable {
    private static final String DISK_CACHE_DIR_NAME = "xUtils_img";
    private static final HashMap<String, FakeImageView> FAKE_IMG_MAP;
    private static final int MEM_CACHE_MIN_SIZE = 4194304;
    private static final Type loadType;
    private Callback.CacheCallback<Drawable> cacheCallback;
    private Callback.CommonCallback<Drawable> callback;
    private Callback.Cancelable cancelable;
    private MemCacheKey key;
    private ImageOptions options;
    private Callback.PrepareCallback<File, Drawable> prepareCallback;
    private Callback.ProgressCallback<Drawable> progressCallback;
    private WeakReference<ImageView> viewRef;
    private static final AtomicLong SEQ_SEEK = new AtomicLong(0);
    private static final Executor EXECUTOR = new PriorityExecutor(10, false);
    private static final LruCache<MemCacheKey, Drawable> MEM_CACHE = new C18141(4194304);
    private final long seq = SEQ_SEEK.incrementAndGet();
    private volatile boolean stopped = false;
    private volatile boolean cancelled = false;
    private boolean hasCache = false;

    static {
        int memClass = ((ActivityManager) C1821x.app().getSystemService("activity")).getMemoryClass();
        int cacheSize = (1048576 * memClass) / 8;
        if (cacheSize < 4194304) {
            cacheSize = 4194304;
        }
        MEM_CACHE.resize(cacheSize);
        FAKE_IMG_MAP = new HashMap<>();
        loadType = File.class;
    }

    /* JADX INFO: renamed from: org.xutils.image.ImageLoader$1 */
    static class C18141 extends LruCache<MemCacheKey, Drawable> {
        private boolean deepClear;

        C18141(int maxSize) {
            super(maxSize);
            this.deepClear = false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.xutils.cache.LruCache
        public int sizeOf(MemCacheKey key, Drawable value) {
            if (value instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) value).getBitmap();
                if (bitmap == null) {
                    return 0;
                }
                return bitmap.getByteCount();
            }
            if (value instanceof GifDrawable) {
                return ((GifDrawable) value).getByteCount();
            }
            return super.sizeOf(key, value);
        }

        @Override // org.xutils.cache.LruCache
        public void trimToSize(int maxSize) {
            if (maxSize < 0) {
                this.deepClear = true;
            }
            super.trimToSize(maxSize);
            this.deepClear = false;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.xutils.cache.LruCache
        public void entryRemoved(boolean evicted, MemCacheKey key, Drawable drawable, Drawable newValue) {
            super.entryRemoved(evicted, key, drawable, newValue);
            if (evicted && this.deepClear && (drawable instanceof ReusableDrawable)) {
                ((ReusableDrawable) drawable).setMemCacheKey(null);
            }
        }
    }

    private ImageLoader() {
    }

    static void clearMemCache() {
        MEM_CACHE.evictAll();
    }

    static void clearCacheFiles() {
        LruDiskCache.getDiskCache("xUtils_img").clearCacheFiles();
    }

    static Callback.Cancelable doLoadDrawable(String url, ImageOptions options, Callback.CommonCallback<Drawable> callback) {
        FakeImageView fakeImageView;
        if (TextUtils.isEmpty(url)) {
            postArgsException(null, options, "url is null", callback);
            return null;
        }
        synchronized (FAKE_IMG_MAP) {
            fakeImageView = FAKE_IMG_MAP.get(url);
            if (fakeImageView == null) {
                fakeImageView = new FakeImageView();
            }
        }
        return doBind(fakeImageView, url, options, callback);
    }

    static Callback.Cancelable doLoadFile(String url, ImageOptions options, Callback.CacheCallback<File> callback) {
        if (TextUtils.isEmpty(url)) {
            postArgsException(null, options, "url is null", callback);
            return null;
        }
        RequestParams params = createRequestParams(url, options);
        return C1821x.http().get(params, callback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static Callback.Cancelable doBind(ImageView view, String url, ImageOptions options, Callback.CommonCallback<Drawable> callback) {
        MemCacheKey oldKey;
        Bitmap bitmap;
        ImageOptions localOptions = options;
        if (view == null) {
            postArgsException(null, localOptions, "view is null", callback);
            return null;
        }
        if (TextUtils.isEmpty(url)) {
            postArgsException(view, localOptions, "url is null", callback);
            return null;
        }
        if (localOptions == null) {
            localOptions = ImageOptions.DEFAULT;
        }
        localOptions.optimizeMaxSize(view);
        MemCacheKey key = new MemCacheKey(url, localOptions);
        Object drawable = view.getDrawable();
        if (drawable instanceof AsyncDrawable) {
            ImageLoader loader = ((AsyncDrawable) drawable).getImageLoader();
            if (loader != null && !loader.stopped) {
                if (key.equals(loader.key)) {
                    return null;
                }
                loader.cancel();
            }
        } else if ((drawable instanceof ReusableDrawable) && (oldKey = ((ReusableDrawable) drawable).getMemCacheKey()) != null && oldKey.equals(key)) {
            MEM_CACHE.put(key, drawable);
        }
        Drawable memDrawable = null;
        if (localOptions.isUseMemCache()) {
            Drawable memDrawable2 = MEM_CACHE.get(key);
            memDrawable = memDrawable2;
            if ((memDrawable instanceof BitmapDrawable) && ((bitmap = ((BitmapDrawable) memDrawable).getBitmap()) == null || bitmap.isRecycled())) {
                memDrawable = null;
            }
        }
        if (memDrawable == null) {
            return new ImageLoader().doLoad(view, url, localOptions, callback);
        }
        boolean trustMemCache = false;
        try {
            if (callback instanceof Callback.ProgressCallback) {
                ((Callback.ProgressCallback) callback).onWaiting();
            }
            view.setScaleType(localOptions.getImageScaleType());
            view.setImageDrawable(memDrawable);
            boolean trustMemCache2 = true;
            if (callback instanceof Callback.CacheCallback) {
                trustMemCache = ((Callback.CacheCallback) callback).onCache(memDrawable);
                if (!trustMemCache) {
                    Callback.Cancelable cancelableDoLoad = new ImageLoader().doLoad(view, url, localOptions, callback);
                    if (!trustMemCache || callback == null) {
                        return cancelableDoLoad;
                    }
                    try {
                        return cancelableDoLoad;
                    } catch (Throwable ignored) {
                        return cancelableDoLoad;
                    }
                }
            } else if (callback != null) {
                callback.onSuccess(memDrawable);
            }
            return null;
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
            trustMemCache = false;
            Callback.Cancelable cancelableDoLoad2 = new ImageLoader().doLoad(view, url, localOptions, callback);
            if (!trustMemCache || callback == null) {
                return cancelableDoLoad2;
            }
            try {
                return cancelableDoLoad2;
            } catch (Throwable ignored2) {
                return cancelableDoLoad2;
            }
        } finally {
            if (trustMemCache && callback != null) {
                try {
                    callback.onFinished();
                } catch (Throwable ignored3) {
                    LogUtil.m1254e(ignored3.getMessage(), ignored3);
                }
            }
        }
    }

    private Callback.Cancelable doLoad(ImageView view, String url, ImageOptions options, Callback.CommonCallback<Drawable> callback) {
        this.viewRef = new WeakReference<>(view);
        this.options = options;
        this.key = new MemCacheKey(url, options);
        this.callback = callback;
        if (callback instanceof Callback.ProgressCallback) {
            this.progressCallback = (Callback.ProgressCallback) callback;
        }
        if (callback instanceof Callback.PrepareCallback) {
            this.prepareCallback = (Callback.PrepareCallback) callback;
        }
        if (callback instanceof Callback.CacheCallback) {
            this.cacheCallback = (Callback.CacheCallback) callback;
        }
        if (options.isForceLoadingDrawable()) {
            Drawable loadingDrawable = options.getLoadingDrawable(view);
            view.setScaleType(options.getPlaceholderScaleType());
            view.setImageDrawable(new AsyncDrawable(this, loadingDrawable));
        } else {
            Drawable loadingDrawable2 = view.getDrawable();
            view.setImageDrawable(new AsyncDrawable(this, loadingDrawable2));
        }
        RequestParams params = createRequestParams(url, options);
        if (view instanceof FakeImageView) {
            synchronized (FAKE_IMG_MAP) {
                FAKE_IMG_MAP.put(url, (FakeImageView) view);
            }
        }
        Callback.Cancelable cancelable = C1821x.http().get(params, this);
        this.cancelable = cancelable;
        return cancelable;
    }

    @Override // org.xutils.common.Callback.Cancelable
    public void cancel() {
        this.stopped = true;
        this.cancelled = true;
        if (this.cancelable != null) {
            this.cancelable.cancel();
        }
    }

    @Override // org.xutils.common.Callback.Cancelable
    public boolean isCancelled() {
        return this.cancelled || !validView4Callback(false);
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onWaiting() {
        if (this.progressCallback != null) {
            this.progressCallback.onWaiting();
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onStarted() {
        if (validView4Callback(true) && this.progressCallback != null) {
            this.progressCallback.onStarted();
        }
    }

    @Override // org.xutils.common.Callback.ProgressCallback
    public void onLoading(long total, long current, boolean isDownloading) {
        if (validView4Callback(true) && this.progressCallback != null) {
            this.progressCallback.onLoading(total, current, isDownloading);
        }
    }

    @Override // org.xutils.common.Callback.TypedCallback
    public Type getLoadType() {
        return loadType;
    }

    @Override // org.xutils.common.Callback.PrepareCallback
    public Drawable prepare(File rawData) {
        if (!validView4Callback(true)) {
            return null;
        }
        Drawable result = null;
        try {
            if (this.prepareCallback != null) {
                result = this.prepareCallback.prepare(rawData);
            }
            if (result == null) {
                result = ImageDecoder.decodeFileWithLock(rawData, this.options, this);
            }
            if (result != null && (result instanceof ReusableDrawable)) {
                ((ReusableDrawable) result).setMemCacheKey(this.key);
                MEM_CACHE.put(this.key, result);
                return result;
            }
            return result;
        } catch (IOException ex) {
            IOUtil.deleteFileOrDir(rawData);
            LogUtil.m1260w(ex.getMessage(), ex);
            return null;
        }
    }

    @Override // org.xutils.common.Callback.CacheCallback
    public boolean onCache(Drawable result) {
        if (!validView4Callback(true) || result == null) {
            return false;
        }
        this.hasCache = true;
        setSuccessDrawable4Callback(result);
        if (this.cacheCallback != null) {
            return this.cacheCallback.onCache(result);
        }
        if (this.callback == null) {
            return true;
        }
        this.callback.onSuccess(result);
        return true;
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onSuccess(Drawable result) {
        if (validView4Callback(!this.hasCache) && result != null) {
            setSuccessDrawable4Callback(result);
            if (this.callback != null) {
                this.callback.onSuccess(result);
            }
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onError(Throwable ex, boolean isOnCallback) {
        this.stopped = true;
        if (validView4Callback(false)) {
            if (ex instanceof FileLockedException) {
                LogUtil.m1251d("ImageFileLocked: " + this.key.url);
                C1821x.task().postDelayed(new RunnableC18152(), 10L);
                return;
            }
            LogUtil.m1254e(this.key.url, ex);
            setErrorDrawable4Callback();
            if (this.callback != null) {
                this.callback.onError(ex, isOnCallback);
            }
        }
    }

    /* JADX INFO: renamed from: org.xutils.image.ImageLoader$2 */
    class RunnableC18152 implements Runnable {
        RunnableC18152() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageLoader.doBind((ImageView) ImageLoader.this.viewRef.get(), ImageLoader.this.key.url, ImageLoader.this.options, ImageLoader.this.callback);
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onCancelled(Callback.CancelledException cex) {
        this.stopped = true;
        if (validView4Callback(false) && this.callback != null) {
            this.callback.onCancelled(cex);
        }
    }

    @Override // org.xutils.common.Callback.CommonCallback
    public void onFinished() {
        this.stopped = true;
        ImageView view = this.viewRef.get();
        if (view instanceof FakeImageView) {
            synchronized (FAKE_IMG_MAP) {
                FAKE_IMG_MAP.remove(this.key.url);
            }
        }
        if (validView4Callback(false) && this.callback != null) {
            this.callback.onFinished();
        }
    }

    private static RequestParams createRequestParams(String url, ImageOptions options) {
        ImageOptions.ParamsBuilder paramsBuilder;
        RequestParams params = new RequestParams(url);
        params.setCacheDirName("xUtils_img");
        params.setConnectTimeout(8000);
        params.setPriority(Priority.BG_LOW);
        params.setExecutor(EXECUTOR);
        params.setCancelFast(true);
        params.setUseCookie(false);
        if (options != null && (paramsBuilder = options.getParamsBuilder()) != null) {
            return paramsBuilder.buildParams(params, options);
        }
        return params;
    }

    private boolean validView4Callback(boolean forceValidAsyncDrawable) {
        ImageView view = this.viewRef.get();
        if (view == null) {
            return false;
        }
        Drawable otherDrawable = view.getDrawable();
        if (otherDrawable instanceof AsyncDrawable) {
            ImageLoader otherLoader = ((AsyncDrawable) otherDrawable).getImageLoader();
            if (otherLoader != null) {
                if (otherLoader == this) {
                    if (view.getVisibility() == 0) {
                        return true;
                    }
                    otherLoader.cancel();
                    return false;
                }
                if (this.seq > otherLoader.seq) {
                    otherLoader.cancel();
                    return true;
                }
                cancel();
                return false;
            }
        } else if (forceValidAsyncDrawable) {
            cancel();
            return false;
        }
        return true;
    }

    private void setSuccessDrawable4Callback(Drawable drawable) {
        ImageView view = this.viewRef.get();
        if (view != null) {
            view.setScaleType(this.options.getImageScaleType());
            if (drawable instanceof GifDrawable) {
                if (view.getScaleType() == ImageView.ScaleType.CENTER) {
                    view.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                }
                view.setLayerType(1, null);
            }
            if (this.options.getAnimation() != null) {
                ImageAnimationHelper.animationDisplay(view, drawable, this.options.getAnimation());
            } else if (this.options.isFadeIn()) {
                ImageAnimationHelper.fadeInDisplay(view, drawable);
            } else {
                view.setImageDrawable(drawable);
            }
        }
    }

    private void setErrorDrawable4Callback() {
        ImageView view = this.viewRef.get();
        if (view != null) {
            Drawable drawable = this.options.getFailureDrawable(view);
            view.setScaleType(this.options.getPlaceholderScaleType());
            view.setImageDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: org.xutils.image.ImageLoader$3 */
    static class RunnableC18163 implements Runnable {
        final /* synthetic */ Callback.CommonCallback val$callback;
        final /* synthetic */ String val$exMsg;
        final /* synthetic */ ImageOptions val$options;
        final /* synthetic */ ImageView val$view;

        RunnableC18163(Callback.CommonCallback commonCallback, ImageView imageView, ImageOptions imageOptions, String str) {
            this.val$callback = commonCallback;
            this.val$view = imageView;
            this.val$options = imageOptions;
            this.val$exMsg = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Callback.CommonCallback commonCallback;
            try {
                if (this.val$callback instanceof Callback.ProgressCallback) {
                    ((Callback.ProgressCallback) this.val$callback).onWaiting();
                }
                if (this.val$view != null && this.val$options != null) {
                    this.val$view.setScaleType(this.val$options.getPlaceholderScaleType());
                    this.val$view.setImageDrawable(this.val$options.getFailureDrawable(this.val$view));
                }
                if (this.val$callback != null) {
                    this.val$callback.onError(new IllegalArgumentException(this.val$exMsg), false);
                }
                if (commonCallback != null) {
                    try {
                        return;
                    } catch (Throwable ignored) {
                        return;
                    }
                }
                return;
            } catch (Throwable ex) {
                if (this.val$callback != null) {
                    this.val$callback.onError(ex, true);
                }
            } finally {
                if (this.val$callback != null) {
                    try {
                        this.val$callback.onFinished();
                    } catch (Throwable ignored2) {
                        LogUtil.m1254e(ignored2.getMessage(), ignored2);
                    }
                }
            }
        }
    }

    private static void postArgsException(ImageView view, ImageOptions options, String exMsg, Callback.CommonCallback<?> callback) {
        C1821x.task().autoPost(new RunnableC18163(callback, view, options, exMsg));
    }

    @SuppressLint({"ViewConstructor"})
    private static final class FakeImageView extends ImageView {
        private Drawable drawable;

        public FakeImageView() {
            super(C1821x.app());
        }

        @Override // android.widget.ImageView
        public void setImageDrawable(Drawable drawable) {
            this.drawable = drawable;
        }

        @Override // android.widget.ImageView
        public Drawable getDrawable() {
            return this.drawable;
        }

        @Override // android.view.View
        public void setLayerType(int layerType, Paint paint) {
        }

        @Override // android.widget.ImageView
        public void setScaleType(ImageView.ScaleType scaleType) {
        }

        @Override // android.view.View
        public void startAnimation(Animation animation) {
        }
    }
}
