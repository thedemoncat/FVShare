package com.google.android.exoplayer.metadata.id3;

/* JADX INFO: loaded from: classes44.dex */
public final class ApicFrame extends Id3Frame {

    /* JADX INFO: renamed from: ID */
    public static final String f116ID = "APIC";
    public final String description;
    public final String mimeType;
    public final byte[] pictureData;
    public final int pictureType;

    public ApicFrame(String mimeType, String description, int pictureType, byte[] pictureData) {
        super("APIC");
        this.mimeType = mimeType;
        this.description = description;
        this.pictureType = pictureType;
        this.pictureData = pictureData;
    }
}
