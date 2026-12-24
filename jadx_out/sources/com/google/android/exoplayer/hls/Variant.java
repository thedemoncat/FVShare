package com.google.android.exoplayer.hls;

import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.chunk.FormatWrapper;

/* JADX INFO: loaded from: classes44.dex */
public final class Variant implements FormatWrapper {
    public final Format format;
    public final String url;

    public Variant(String url, Format format) {
        this.url = url;
        this.format = format;
    }

    @Override // com.google.android.exoplayer.chunk.FormatWrapper
    public Format getFormat() {
        return this.format;
    }
}
