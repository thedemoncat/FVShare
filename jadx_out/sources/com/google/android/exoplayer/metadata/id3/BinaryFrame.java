package com.google.android.exoplayer.metadata.id3;

/* JADX INFO: loaded from: classes44.dex */
public final class BinaryFrame extends Id3Frame {
    public final byte[] data;

    public BinaryFrame(String type, byte[] data) {
        super(type);
        this.data = data;
    }
}
