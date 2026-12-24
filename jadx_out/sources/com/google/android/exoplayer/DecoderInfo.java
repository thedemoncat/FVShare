package com.google.android.exoplayer;

import android.annotation.TargetApi;
import android.media.MediaCodecInfo;
import com.google.android.exoplayer.util.Util;

/* JADX INFO: loaded from: classes44.dex */
@TargetApi(16)
public final class DecoderInfo {
    public final boolean adaptive;
    public final MediaCodecInfo.CodecCapabilities capabilities;
    public final String name;

    DecoderInfo(String name, MediaCodecInfo.CodecCapabilities capabilities) {
        this.name = name;
        this.capabilities = capabilities;
        this.adaptive = isAdaptive(capabilities);
    }

    private static boolean isAdaptive(MediaCodecInfo.CodecCapabilities capabilities) {
        return capabilities != null && Util.SDK_INT >= 19 && isAdaptiveV19(capabilities);
    }

    @TargetApi(19)
    private static boolean isAdaptiveV19(MediaCodecInfo.CodecCapabilities capabilities) {
        return capabilities.isFeatureSupported("adaptive-playback");
    }
}
