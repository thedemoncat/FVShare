package com.google.android.exoplayer;

/* JADX INFO: loaded from: classes44.dex */
public interface MediaCodecSelector {
    public static final MediaCodecSelector DEFAULT = new C11971();

    DecoderInfo getDecoderInfo(String str, boolean z) throws MediaCodecUtil.DecoderQueryException;

    DecoderInfo getPassthroughDecoderInfo() throws MediaCodecUtil.DecoderQueryException;

    /* JADX INFO: renamed from: com.google.android.exoplayer.MediaCodecSelector$1 */
    static class C11971 implements MediaCodecSelector {
        C11971() {
        }

        @Override // com.google.android.exoplayer.MediaCodecSelector
        public DecoderInfo getDecoderInfo(String mimeType, boolean requiresSecureDecoder) throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.getDecoderInfo(mimeType, requiresSecureDecoder);
        }

        @Override // com.google.android.exoplayer.MediaCodecSelector
        public DecoderInfo getPassthroughDecoderInfo() throws MediaCodecUtil.DecoderQueryException {
            return MediaCodecUtil.getPassthroughDecoderInfo();
        }
    }
}
