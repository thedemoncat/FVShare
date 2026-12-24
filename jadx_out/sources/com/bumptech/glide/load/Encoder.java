package com.bumptech.glide.load;

import java.io.OutputStream;

/* JADX INFO: loaded from: classes43.dex */
public interface Encoder<T> {
    boolean encode(T t, OutputStream outputStream);

    String getId();
}
