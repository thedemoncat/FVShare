package com.google.android.exoplayer.metadata.id3;

/* JADX INFO: loaded from: classes44.dex */
public final class TxxxFrame extends Id3Frame {

    /* JADX INFO: renamed from: ID */
    public static final String f120ID = "TXXX";
    public final String description;
    public final String value;

    public TxxxFrame(String description, String value) {
        super("TXXX");
        this.description = description;
        this.value = value;
    }
}
