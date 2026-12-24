package com.bumptech.glide.request;

import com.bumptech.glide.load.engine.Resource;

/* JADX INFO: loaded from: classes43.dex */
public interface ResourceCallback {
    void onException(Exception exc);

    void onResourceReady(Resource<?> resource);
}
