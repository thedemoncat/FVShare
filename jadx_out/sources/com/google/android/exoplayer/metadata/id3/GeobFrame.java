package com.google.android.exoplayer.metadata.id3;

/* JADX INFO: loaded from: classes44.dex */
public final class GeobFrame extends Id3Frame {

    /* JADX INFO: renamed from: ID */
    public static final String f117ID = "GEOB";
    public final byte[] data;
    public final String description;
    public final String filename;
    public final String mimeType;

    public GeobFrame(String mimeType, String filename, String description, byte[] data) {
        super("GEOB");
        this.mimeType = mimeType;
        this.filename = filename;
        this.description = description;
        this.data = data;
    }
}
