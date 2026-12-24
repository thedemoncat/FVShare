package com.google.android.exoplayer.metadata.id3;

/* JADX INFO: loaded from: classes44.dex */
public final class PrivFrame extends Id3Frame {

    /* JADX INFO: renamed from: ID */
    public static final String f119ID = "PRIV";
    public final String owner;
    public final byte[] privateData;

    public PrivFrame(String owner, byte[] privateData) {
        super("PRIV");
        this.owner = owner;
        this.privateData = privateData;
    }
}
