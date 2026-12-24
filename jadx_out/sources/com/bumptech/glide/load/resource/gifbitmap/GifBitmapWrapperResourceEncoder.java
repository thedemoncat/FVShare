package com.bumptech.glide.load.resource.gifbitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes43.dex */
public class GifBitmapWrapperResourceEncoder implements ResourceEncoder<GifBitmapWrapper> {
    private final ResourceEncoder<Bitmap> bitmapEncoder;
    private final ResourceEncoder<GifDrawable> gifEncoder;

    /* JADX INFO: renamed from: id */
    private String f53id;

    public GifBitmapWrapperResourceEncoder(ResourceEncoder<Bitmap> bitmapEncoder, ResourceEncoder<GifDrawable> gifEncoder) {
        this.bitmapEncoder = bitmapEncoder;
        this.gifEncoder = gifEncoder;
    }

    @Override // com.bumptech.glide.load.Encoder
    public boolean encode(Resource<GifBitmapWrapper> resource, OutputStream os) {
        GifBitmapWrapper gifBitmap = resource.get();
        Resource<Bitmap> bitmapResource = gifBitmap.getBitmapResource();
        return bitmapResource != null ? this.bitmapEncoder.encode(bitmapResource, os) : this.gifEncoder.encode(gifBitmap.getGifResource(), os);
    }

    @Override // com.bumptech.glide.load.Encoder
    public String getId() {
        if (this.f53id == null) {
            this.f53id = this.bitmapEncoder.getId() + this.gifEncoder.getId();
        }
        return this.f53id;
    }
}
