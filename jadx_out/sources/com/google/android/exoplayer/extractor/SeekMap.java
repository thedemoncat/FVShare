package com.google.android.exoplayer.extractor;

/* JADX INFO: loaded from: classes44.dex */
public interface SeekMap {
    public static final SeekMap UNSEEKABLE = new C12281();

    long getPosition(long j);

    boolean isSeekable();

    /* JADX INFO: renamed from: com.google.android.exoplayer.extractor.SeekMap$1 */
    static class C12281 implements SeekMap {
        C12281() {
        }

        @Override // com.google.android.exoplayer.extractor.SeekMap
        public boolean isSeekable() {
            return false;
        }

        @Override // com.google.android.exoplayer.extractor.SeekMap
        public long getPosition(long timeUs) {
            return 0L;
        }
    }
}
