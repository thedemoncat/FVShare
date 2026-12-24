package com.google.android.exoplayer.hls;

import java.io.IOException;

/* JADX INFO: loaded from: classes44.dex */
public interface HlsTrackSelector {

    public interface Output {
        void adaptiveTrack(HlsMasterPlaylist hlsMasterPlaylist, Variant[] variantArr);

        void fixedTrack(HlsMasterPlaylist hlsMasterPlaylist, Variant variant);
    }

    void selectTracks(HlsMasterPlaylist hlsMasterPlaylist, Output output) throws IOException;
}
