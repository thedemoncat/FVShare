package com.mp4parser.streaming;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes16.dex */
public interface StreamingSample {
    ByteBuffer getContent();

    long getDuration();

    SampleExtension[] getExtensions();
}
