package com.freevisiontech.imgproclib.impl;

import android.content.Context;
import android.graphics.Bitmap;
import com.freevisiontech.filterlib.FVFilterManager;
import com.freevisiontech.filterlib.FilterType;
import jp.p006co.cyberagent.android.gpuimage.GPUImage;
import jp.p006co.cyberagent.android.gpuimage.GPUImageFilter;

/* JADX INFO: loaded from: classes33.dex */
public class FVGPUImageProcessor {
    public static Bitmap applyGPUFilter(Bitmap image, Context ctx, GPUImageFilter filter) {
        GPUImage gpuImage = new GPUImage(ctx);
        gpuImage.setImage(image);
        gpuImage.setFilter(filter);
        return gpuImage.getBitmapWithFilterApplied();
    }

    public static Bitmap applyGPUFilter(Bitmap image, Context ctx, FilterType filtertype, int percent) {
        GPUImageFilter filter = FVFilterManager.createGPUImageFilterForType(ctx, filtertype, percent);
        GPUImage gpuImage = new GPUImage(ctx);
        gpuImage.setImage(image);
        gpuImage.setFilter(filter);
        return gpuImage.getBitmapWithFilterApplied();
    }
}
