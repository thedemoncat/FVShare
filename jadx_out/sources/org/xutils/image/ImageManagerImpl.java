package org.xutils.image;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import java.io.File;
import org.xutils.C1821x;
import org.xutils.ImageManager;
import org.xutils.common.Callback;

/* JADX INFO: loaded from: classes51.dex */
public final class ImageManagerImpl implements ImageManager {
    private static volatile ImageManagerImpl instance;
    private static final Object lock = new Object();

    private ImageManagerImpl() {
    }

    public static void registerInstance() {
        if (instance == null) {
            synchronized (lock) {
                if (instance == null) {
                    instance = new ImageManagerImpl();
                }
            }
        }
        C1821x.Ext.setImageManager(instance);
    }

    /* JADX INFO: renamed from: org.xutils.image.ImageManagerImpl$1 */
    class RunnableC18171 implements Runnable {
        final /* synthetic */ String val$url;
        final /* synthetic */ ImageView val$view;

        RunnableC18171(ImageView imageView, String str) {
            this.val$view = imageView;
            this.val$url = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageLoader.doBind(this.val$view, this.val$url, null, null);
        }
    }

    @Override // org.xutils.ImageManager
    public void bind(ImageView view, String url) {
        C1821x.task().autoPost(new RunnableC18171(view, url));
    }

    /* JADX INFO: renamed from: org.xutils.image.ImageManagerImpl$2 */
    class RunnableC18182 implements Runnable {
        final /* synthetic */ ImageOptions val$options;
        final /* synthetic */ String val$url;
        final /* synthetic */ ImageView val$view;

        RunnableC18182(ImageView imageView, String str, ImageOptions imageOptions) {
            this.val$view = imageView;
            this.val$url = str;
            this.val$options = imageOptions;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageLoader.doBind(this.val$view, this.val$url, this.val$options, null);
        }
    }

    @Override // org.xutils.ImageManager
    public void bind(ImageView view, String url, ImageOptions options) {
        C1821x.task().autoPost(new RunnableC18182(view, url, options));
    }

    /* JADX INFO: renamed from: org.xutils.image.ImageManagerImpl$3 */
    class RunnableC18193 implements Runnable {
        final /* synthetic */ Callback.CommonCallback val$callback;
        final /* synthetic */ String val$url;
        final /* synthetic */ ImageView val$view;

        RunnableC18193(ImageView imageView, String str, Callback.CommonCallback commonCallback) {
            this.val$view = imageView;
            this.val$url = str;
            this.val$callback = commonCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageLoader.doBind(this.val$view, this.val$url, null, this.val$callback);
        }
    }

    @Override // org.xutils.ImageManager
    public void bind(ImageView view, String url, Callback.CommonCallback<Drawable> callback) {
        C1821x.task().autoPost(new RunnableC18193(view, url, callback));
    }

    /* JADX INFO: renamed from: org.xutils.image.ImageManagerImpl$4 */
    class RunnableC18204 implements Runnable {
        final /* synthetic */ Callback.CommonCallback val$callback;
        final /* synthetic */ ImageOptions val$options;
        final /* synthetic */ String val$url;
        final /* synthetic */ ImageView val$view;

        RunnableC18204(ImageView imageView, String str, ImageOptions imageOptions, Callback.CommonCallback commonCallback) {
            this.val$view = imageView;
            this.val$url = str;
            this.val$options = imageOptions;
            this.val$callback = commonCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageLoader.doBind(this.val$view, this.val$url, this.val$options, this.val$callback);
        }
    }

    @Override // org.xutils.ImageManager
    public void bind(ImageView view, String url, ImageOptions options, Callback.CommonCallback<Drawable> callback) {
        C1821x.task().autoPost(new RunnableC18204(view, url, options, callback));
    }

    @Override // org.xutils.ImageManager
    public Callback.Cancelable loadDrawable(String url, ImageOptions options, Callback.CommonCallback<Drawable> callback) {
        return ImageLoader.doLoadDrawable(url, options, callback);
    }

    @Override // org.xutils.ImageManager
    public Callback.Cancelable loadFile(String url, ImageOptions options, Callback.CacheCallback<File> callback) {
        return ImageLoader.doLoadFile(url, options, callback);
    }

    @Override // org.xutils.ImageManager
    public void clearMemCache() {
        ImageLoader.clearMemCache();
    }

    @Override // org.xutils.ImageManager
    public void clearCacheFiles() {
        ImageLoader.clearCacheFiles();
        ImageDecoder.clearCacheFiles();
    }
}
