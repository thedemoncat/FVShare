package com.google.android.exoplayer.smoothstreaming;

import java.io.IOException;

/* JADX INFO: loaded from: classes44.dex */
public interface SmoothStreamingTrackSelector {

    public interface Output {
        void adaptiveTrack(SmoothStreamingManifest smoothStreamingManifest, int i, int[] iArr);

        void fixedTrack(SmoothStreamingManifest smoothStreamingManifest, int i, int i2);
    }

    void selectTracks(SmoothStreamingManifest smoothStreamingManifest, Output output) throws IOException;
}
