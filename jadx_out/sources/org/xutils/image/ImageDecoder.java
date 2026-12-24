package org.xutils.image;

import android.backport.webp.WebPFactory;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.xutils.C1821x;
import org.xutils.cache.DiskCacheEntity;
import org.xutils.cache.DiskCacheFile;
import org.xutils.cache.LruDiskCache;
import org.xutils.common.Callback;
import org.xutils.common.task.PriorityExecutor;
import org.xutils.common.util.IOUtil;
import org.xutils.common.util.LogUtil;

/* JADX INFO: loaded from: classes51.dex */
public final class ImageDecoder {
    private static final int BITMAP_DECODE_MAX_WORKER;
    private static final AtomicInteger bitmapDecodeWorker = new AtomicInteger(0);
    private static final Object bitmapDecodeLock = new Object();
    private static final Object gifDecodeLock = new Object();
    private static final byte[] GIF_HEADER = {71, 73, 70};
    private static final byte[] WEBP_HEADER = {87, 69, 66, 80};
    private static final Executor THUMB_CACHE_EXECUTOR = new PriorityExecutor(1, true);
    private static final LruDiskCache THUMB_CACHE = LruDiskCache.getDiskCache("xUtils_img_thumb");

    static {
        int cpuCount = Runtime.getRuntime().availableProcessors();
        BITMAP_DECODE_MAX_WORKER = cpuCount > 4 ? 2 : 1;
    }

    private ImageDecoder() {
    }

    static void clearCacheFiles() {
        THUMB_CACHE.clearCacheFiles();
    }

    static Drawable decodeFileWithLock(File file, ImageOptions options, Callback.Cancelable cancelable) throws IOException {
        Movie movie;
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        if (cancelable != null && cancelable.isCancelled()) {
            throw new Callback.CancelledException("cancelled during decode image");
        }
        if (!options.isIgnoreGif() && isGif(file)) {
            synchronized (gifDecodeLock) {
                movie = decodeGif(file, options, cancelable);
            }
            if (movie == null) {
                return null;
            }
            return new GifDrawable(movie, (int) file.length());
        }
        Bitmap bitmap = null;
        while (bitmapDecodeWorker.get() >= BITMAP_DECODE_MAX_WORKER && (cancelable == null || !cancelable.isCancelled())) {
            try {
                synchronized (bitmapDecodeLock) {
                    try {
                        bitmapDecodeLock.wait();
                    } catch (InterruptedException e) {
                        throw new Callback.CancelledException("cancelled during decode image");
                    } catch (Throwable th) {
                    }
                }
            } catch (Throwable th2) {
                bitmapDecodeWorker.decrementAndGet();
                synchronized (bitmapDecodeLock) {
                    bitmapDecodeLock.notifyAll();
                    throw th2;
                }
            }
        }
        if (cancelable != null && cancelable.isCancelled()) {
            throw new Callback.CancelledException("cancelled during decode image");
        }
        bitmapDecodeWorker.incrementAndGet();
        if (options.isCompress()) {
            bitmap = getThumbCache(file, options);
        }
        if (bitmap == null && (bitmap = decodeBitmap(file, options, cancelable)) != null && options.isCompress()) {
            THUMB_CACHE_EXECUTOR.execute(new RunnableC18131(file, options, bitmap));
        }
        bitmapDecodeWorker.decrementAndGet();
        synchronized (bitmapDecodeLock) {
            bitmapDecodeLock.notifyAll();
        }
        if (bitmap == null) {
            return null;
        }
        return new ReusableBitmapDrawable(C1821x.app().getResources(), bitmap);
    }

    /* JADX INFO: renamed from: org.xutils.image.ImageDecoder$1 */
    static class RunnableC18131 implements Runnable {
        final /* synthetic */ File val$file;
        final /* synthetic */ Bitmap val$finalBitmap;
        final /* synthetic */ ImageOptions val$options;

        RunnableC18131(File file, ImageOptions imageOptions, Bitmap bitmap) {
            this.val$file = file;
            this.val$options = imageOptions;
            this.val$finalBitmap = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            ImageDecoder.saveThumbCache(this.val$file, this.val$options, this.val$finalBitmap);
        }
    }

    public static boolean isGif(File file) throws Throwable {
        boolean zEquals;
        FileInputStream in = null;
        try {
            try {
                FileInputStream in2 = new FileInputStream(file);
                try {
                    byte[] header = IOUtil.readBytes(in2, 0L, 3);
                    zEquals = Arrays.equals(GIF_HEADER, header);
                    IOUtil.closeQuietly(in2);
                    in = in2;
                } catch (Throwable th) {
                    th = th;
                    in = in2;
                    IOUtil.closeQuietly(in);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            ex = th3;
        }
        return zEquals;
    }

    public static boolean isWebP(File file) throws Throwable {
        boolean zEquals;
        FileInputStream in = null;
        try {
            try {
                FileInputStream in2 = new FileInputStream(file);
                try {
                    byte[] header = IOUtil.readBytes(in2, 8L, 4);
                    zEquals = Arrays.equals(WEBP_HEADER, header);
                    IOUtil.closeQuietly(in2);
                    in = in2;
                } catch (Throwable th) {
                    th = th;
                    in = in2;
                    IOUtil.closeQuietly(in);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            ex = th3;
        }
        return zEquals;
    }

    public static Bitmap decodeBitmap(File file, ImageOptions options, Callback.Cancelable cancelable) throws IOException {
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        if (options == null) {
            options = ImageOptions.DEFAULT;
        }
        if (options.getMaxWidth() <= 0 || options.getMaxHeight() <= 0) {
            options.optimizeMaxSize(null);
        }
        if (cancelable != null) {
            try {
                if (cancelable.isCancelled()) {
                    throw new Callback.CancelledException("cancelled during decode image");
                }
            } catch (IOException ex) {
                throw ex;
            } catch (Throwable ex2) {
                LogUtil.m1254e(ex2.getMessage(), ex2);
                return null;
            }
        }
        BitmapFactory.Options bitmapOps = new BitmapFactory.Options();
        bitmapOps.inJustDecodeBounds = true;
        bitmapOps.inPurgeable = true;
        bitmapOps.inInputShareable = true;
        BitmapFactory.decodeFile(file.getAbsolutePath(), bitmapOps);
        bitmapOps.inJustDecodeBounds = false;
        bitmapOps.inPreferredConfig = options.getConfig();
        int rotateAngle = 0;
        int rawWidth = bitmapOps.outWidth;
        int rawHeight = bitmapOps.outHeight;
        int optionWith = options.getWidth();
        int optionHeight = options.getHeight();
        if (options.isAutoRotate()) {
            rotateAngle = getRotateAngle(file.getAbsolutePath());
            if ((rotateAngle / 90) % 2 == 1) {
                rawWidth = bitmapOps.outHeight;
                rawHeight = bitmapOps.outWidth;
            }
        }
        if (!options.isCrop() && optionWith > 0 && optionHeight > 0) {
            if ((rotateAngle / 90) % 2 == 1) {
                bitmapOps.outWidth = optionHeight;
                bitmapOps.outHeight = optionWith;
            } else {
                bitmapOps.outWidth = optionWith;
                bitmapOps.outHeight = optionHeight;
            }
        }
        bitmapOps.inSampleSize = calculateSampleSize(rawWidth, rawHeight, options.getMaxWidth(), options.getMaxHeight());
        if (cancelable != null && cancelable.isCancelled()) {
            throw new Callback.CancelledException("cancelled during decode image");
        }
        Bitmap bitmap = null;
        if (isWebP(file)) {
            bitmap = WebPFactory.decodeFile(file.getAbsolutePath(), bitmapOps);
        }
        if (bitmap == null) {
            bitmap = BitmapFactory.decodeFile(file.getAbsolutePath(), bitmapOps);
        }
        if (bitmap == null) {
            throw new IOException("decode image error");
        }
        if (cancelable != null && cancelable.isCancelled()) {
            throw new Callback.CancelledException("cancelled during decode image");
        }
        if (rotateAngle != 0) {
            bitmap = rotate(bitmap, rotateAngle, true);
        }
        if (cancelable != null && cancelable.isCancelled()) {
            throw new Callback.CancelledException("cancelled during decode image");
        }
        if (options.isCrop() && optionWith > 0 && optionHeight > 0) {
            bitmap = cut2ScaleSize(bitmap, optionWith, optionHeight, true);
        }
        if (bitmap == null) {
            throw new IOException("decode image error");
        }
        if (cancelable != null && cancelable.isCancelled()) {
            throw new Callback.CancelledException("cancelled during decode image");
        }
        if (options.isCircular()) {
            bitmap = cut2Circular(bitmap, true);
        } else if (options.getRadius() > 0) {
            bitmap = cut2RoundCorner(bitmap, options.getRadius(), options.isSquare(), true);
        } else if (options.isSquare()) {
            bitmap = cut2Square(bitmap, true);
        }
        if (bitmap == null) {
            throw new IOException("decode image error");
        }
        Bitmap result = bitmap;
        return result;
    }

    public static Movie decodeGif(File file, ImageOptions options, Callback.Cancelable cancelable) throws Throwable {
        if (file == null || !file.exists() || file.length() < 1) {
            return null;
        }
        InputStream in = null;
        try {
            if (cancelable != null) {
                try {
                    if (cancelable.isCancelled()) {
                        throw new Callback.CancelledException("cancelled during decode image");
                    }
                } catch (IOException ex) {
                    throw ex;
                } catch (Throwable th) {
                    ex = th;
                    LogUtil.m1254e(ex.getMessage(), ex);
                    IOUtil.closeQuietly(in);
                    return null;
                }
            }
            InputStream in2 = new BufferedInputStream(new FileInputStream(file), 16384);
            try {
                in2.mark(16384);
                Movie movie = Movie.decodeStream(in2);
                if (movie == null) {
                    throw new IOException("decode image error");
                }
                IOUtil.closeQuietly(in2);
                return movie;
            } catch (IOException ex2) {
                throw ex2;
            } catch (Throwable th2) {
                ex = th2;
                in = in2;
                LogUtil.m1254e(ex.getMessage(), ex);
                IOUtil.closeQuietly(in);
                return null;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static int calculateSampleSize(int rawWidth, int rawHeight, int maxWidth, int maxHeight) {
        int sampleSize = 1;
        if (rawWidth > maxWidth || rawHeight > maxHeight) {
            if (rawWidth > rawHeight) {
                sampleSize = Math.round(rawHeight / maxHeight);
            } else {
                sampleSize = Math.round(rawWidth / maxWidth);
            }
            if (sampleSize < 1) {
                sampleSize = 1;
            }
            float totalPixels = rawWidth * rawHeight;
            float maxTotalPixels = maxWidth * maxHeight * 2;
            while (totalPixels / (sampleSize * sampleSize) > maxTotalPixels) {
                sampleSize++;
            }
        }
        return sampleSize;
    }

    public static Bitmap cut2Square(Bitmap source, boolean recycleSource) {
        int width = source.getWidth();
        int height = source.getHeight();
        if (width != height) {
            int squareWith = Math.min(width, height);
            Bitmap result = Bitmap.createBitmap(source, (width - squareWith) / 2, (height - squareWith) / 2, squareWith, squareWith);
            if (result != null) {
                if (recycleSource && result != source) {
                    source.recycle();
                }
            } else {
                result = source;
            }
            return result;
        }
        return source;
    }

    public static Bitmap cut2Circular(Bitmap source, boolean recycleSource) {
        int width = source.getWidth();
        int height = source.getHeight();
        int diameter = Math.min(width, height);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Bitmap result = Bitmap.createBitmap(diameter, diameter, Bitmap.Config.ARGB_8888);
        if (result != null) {
            Canvas canvas = new Canvas(result);
            canvas.drawCircle(diameter / 2, diameter / 2, diameter / 2, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(source, (diameter - width) / 2, (diameter - height) / 2, paint);
            if (recycleSource) {
                source.recycle();
                return result;
            }
            return result;
        }
        return source;
    }

    public static Bitmap cut2RoundCorner(Bitmap source, int radius, boolean isSquare, boolean recycleSource) {
        if (radius > 0) {
            int sourceWidth = source.getWidth();
            int sourceHeight = source.getHeight();
            int targetWidth = sourceWidth;
            int targetHeight = sourceHeight;
            if (isSquare) {
                targetHeight = Math.min(sourceWidth, sourceHeight);
                targetWidth = targetHeight;
            }
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            Bitmap result = Bitmap.createBitmap(targetWidth, targetHeight, Bitmap.Config.ARGB_8888);
            if (result != null) {
                Canvas canvas = new Canvas(result);
                RectF rect = new RectF(0.0f, 0.0f, targetWidth, targetHeight);
                canvas.drawRoundRect(rect, radius, radius, paint);
                paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                canvas.drawBitmap(source, (targetWidth - sourceWidth) / 2, (targetHeight - sourceHeight) / 2, paint);
                if (recycleSource) {
                    source.recycle();
                }
            } else {
                result = source;
            }
            return result;
        }
        return source;
    }

    public static Bitmap cut2ScaleSize(Bitmap source, int dstWidth, int dstHeight, boolean recycleSource) {
        int l;
        int r;
        int t;
        int b;
        int width = source.getWidth();
        int height = source.getHeight();
        if (width != dstWidth || height != dstHeight) {
            Matrix m = new Matrix();
            float sx = dstWidth / width;
            float sy = dstHeight / height;
            if (sx > sy) {
                sy = sx;
                l = 0;
                r = width;
                t = (int) ((height - (dstHeight / sx)) / 2.0f);
                b = (int) ((height + (dstHeight / sx)) / 2.0f);
            } else {
                sx = sy;
                l = (int) ((width - (dstWidth / sx)) / 2.0f);
                r = (int) ((width + (dstWidth / sx)) / 2.0f);
                t = 0;
                b = height;
            }
            m.setScale(sx, sy);
            Bitmap result = Bitmap.createBitmap(source, l, t, r - l, b - t, m, true);
            if (result != null) {
                if (recycleSource && result != source) {
                    source.recycle();
                }
            } else {
                result = source;
            }
            return result;
        }
        return source;
    }

    public static Bitmap rotate(Bitmap source, int angle, boolean recycleSource) {
        Bitmap result = null;
        if (angle != 0) {
            Matrix m = new Matrix();
            m.setRotate(angle);
            try {
                result = Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), m, true);
            } catch (Throwable ex) {
                LogUtil.m1254e(ex.getMessage(), ex);
            }
        }
        if (result != null) {
            if (recycleSource && result != source) {
                source.recycle();
                return result;
            }
            return result;
        }
        return source;
    }

    public static int getRotateAngle(String filePath) {
        try {
            ExifInterface exif = new ExifInterface(filePath);
            int orientation = exif.getAttributeInt("Orientation", 0);
            switch (orientation) {
                case 3:
                    return 180;
                case 4:
                case 5:
                case 7:
                default:
                    return 0;
                case 6:
                    return 90;
                case 8:
                    return 270;
            }
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
            return 0;
        }
    }

    public static void compress(Bitmap bitmap, Bitmap.CompressFormat format, int quality, OutputStream out) throws IOException {
        if (format == Bitmap.CompressFormat.WEBP) {
            byte[] data = WebPFactory.encodeBitmap(bitmap, quality);
            out.write(data);
        } else {
            bitmap.compress(format, quality, out);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void saveThumbCache(File file, ImageOptions options, Bitmap thumbBitmap) throws Throwable {
        if (!WebPFactory.available()) {
            return;
        }
        DiskCacheEntity entity = new DiskCacheEntity();
        entity.setKey(file.getAbsolutePath() + "@" + file.lastModified() + options.toString());
        DiskCacheFile cacheFile = null;
        OutputStream out = null;
        try {
            try {
                cacheFile = THUMB_CACHE.createDiskCacheFile(entity);
                if (cacheFile != null) {
                    OutputStream out2 = new FileOutputStream(cacheFile);
                    try {
                        byte[] encoded = WebPFactory.encodeBitmap(thumbBitmap, 80);
                        out2.write(encoded);
                        out2.flush();
                        cacheFile = cacheFile.commit();
                        out = out2;
                    } catch (Throwable th) {
                        th = th;
                        out = out2;
                        IOUtil.closeQuietly(cacheFile);
                        IOUtil.closeQuietly(out);
                        throw th;
                    }
                }
                IOUtil.closeQuietly(cacheFile);
                IOUtil.closeQuietly(out);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            ex = th3;
        }
    }

    private static Bitmap getThumbCache(File file, ImageOptions options) {
        Bitmap bitmapDecodeFile = null;
        if (WebPFactory.available()) {
            DiskCacheFile cacheFile = null;
            try {
                cacheFile = THUMB_CACHE.getDiskCacheFile(file.getAbsolutePath() + "@" + file.lastModified() + options.toString());
                if (cacheFile != null && cacheFile.exists()) {
                    BitmapFactory.Options bitmapOps = new BitmapFactory.Options();
                    bitmapOps.inJustDecodeBounds = false;
                    bitmapOps.inPurgeable = true;
                    bitmapOps.inInputShareable = true;
                    bitmapOps.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    bitmapDecodeFile = WebPFactory.decodeFile(cacheFile.getAbsolutePath(), bitmapOps);
                }
            } catch (Throwable ex) {
                LogUtil.m1260w(ex.getMessage(), ex);
            } finally {
                IOUtil.closeQuietly(cacheFile);
            }
        }
        return bitmapDecodeFile;
    }
}
