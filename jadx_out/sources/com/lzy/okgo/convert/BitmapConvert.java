package com.lzy.okgo.convert;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes12.dex */
public class BitmapConvert implements Converter<Bitmap> {
    private Bitmap.Config decodeConfig;
    private int maxHeight;
    private int maxWidth;
    private ImageView.ScaleType scaleType;

    public BitmapConvert() {
        this(1000, 1000, Bitmap.Config.ARGB_8888, ImageView.ScaleType.CENTER_INSIDE);
    }

    public BitmapConvert(int maxWidth, int maxHeight) {
        this(maxWidth, maxHeight, Bitmap.Config.ARGB_8888, ImageView.ScaleType.CENTER_INSIDE);
    }

    public BitmapConvert(int maxWidth, int maxHeight, Bitmap.Config decodeConfig, ImageView.ScaleType scaleType) {
        this.maxWidth = maxWidth;
        this.maxHeight = maxHeight;
        this.decodeConfig = decodeConfig;
        this.scaleType = scaleType;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.lzy.okgo.convert.Converter
    public Bitmap convertResponse(Response response) throws Throwable {
        ResponseBody body = response.body();
        if (body == null) {
            return null;
        }
        return parse(body.bytes());
    }

    private Bitmap parse(byte[] byteArray) throws OutOfMemoryError {
        BitmapFactory.Options decodeOptions = new BitmapFactory.Options();
        if (this.maxWidth == 0 && this.maxHeight == 0) {
            decodeOptions.inPreferredConfig = this.decodeConfig;
            Bitmap bitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, decodeOptions);
            return bitmap;
        }
        decodeOptions.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, decodeOptions);
        int actualWidth = decodeOptions.outWidth;
        int actualHeight = decodeOptions.outHeight;
        int desiredWidth = getResizedDimension(this.maxWidth, this.maxHeight, actualWidth, actualHeight, this.scaleType);
        int desiredHeight = getResizedDimension(this.maxHeight, this.maxWidth, actualHeight, actualWidth, this.scaleType);
        decodeOptions.inJustDecodeBounds = false;
        decodeOptions.inSampleSize = findBestSampleSize(actualWidth, actualHeight, desiredWidth, desiredHeight);
        Bitmap tempBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length, decodeOptions);
        if (tempBitmap != null && (tempBitmap.getWidth() > desiredWidth || tempBitmap.getHeight() > desiredHeight)) {
            Bitmap bitmap2 = Bitmap.createScaledBitmap(tempBitmap, desiredWidth, desiredHeight, true);
            tempBitmap.recycle();
            return bitmap2;
        }
        return tempBitmap;
    }

    private static int getResizedDimension(int maxPrimary, int maxSecondary, int actualPrimary, int actualSecondary, ImageView.ScaleType scaleType) {
        if (maxPrimary != 0 || maxSecondary != 0) {
            if (scaleType == ImageView.ScaleType.FIT_XY) {
                return maxPrimary != 0 ? maxPrimary : actualPrimary;
            }
            if (maxPrimary == 0) {
                return (int) (((double) actualPrimary) * (((double) maxSecondary) / ((double) actualSecondary)));
            }
            if (maxSecondary == 0) {
                return maxPrimary;
            }
            double ratio = ((double) actualSecondary) / ((double) actualPrimary);
            int resized = maxPrimary;
            if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                if (((double) resized) * ratio < maxSecondary) {
                    resized = (int) (((double) maxSecondary) / ratio);
                }
                return resized;
            }
            if (((double) resized) * ratio > maxSecondary) {
                resized = (int) (((double) maxSecondary) / ratio);
            }
            return resized;
        }
        return actualPrimary;
    }

    private static int findBestSampleSize(int actualWidth, int actualHeight, int desiredWidth, int desiredHeight) {
        double wr = ((double) actualWidth) / ((double) desiredWidth);
        double hr = ((double) actualHeight) / ((double) desiredHeight);
        double ratio = Math.min(wr, hr);
        float n = 1.0f;
        while (2.0f * n <= ratio) {
            n *= 2.0f;
        }
        return (int) n;
    }
}
