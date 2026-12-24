package com.google.android.exoplayer.util;

import com.google.android.exoplayer.extractor.SeekMap;

/* JADX INFO: loaded from: classes44.dex */
public final class FlacSeekTable {
    private static final int METADATA_LENGTH_OFFSET = 1;
    private static final int SEEK_POINT_SIZE = 18;
    private final long[] offsets;
    private final long[] sampleNumbers;

    public static FlacSeekTable parseSeekTable(ParsableByteArray data) {
        data.skipBytes(1);
        int length = data.readUnsignedInt24();
        int numberOfSeekPoints = length / 18;
        long[] sampleNumbers = new long[numberOfSeekPoints];
        long[] offsets = new long[numberOfSeekPoints];
        for (int i = 0; i < numberOfSeekPoints; i++) {
            sampleNumbers[i] = data.readLong();
            offsets[i] = data.readLong();
            data.skipBytes(2);
        }
        return new FlacSeekTable(sampleNumbers, offsets);
    }

    private FlacSeekTable(long[] sampleNumbers, long[] offsets) {
        this.sampleNumbers = sampleNumbers;
        this.offsets = offsets;
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer.util.FlacSeekTable$1 */
    class C12441 implements SeekMap {
        final /* synthetic */ long val$firstFrameOffset;
        final /* synthetic */ long val$sampleRate;

        C12441(long j, long j2) {
            this.val$sampleRate = j;
            this.val$firstFrameOffset = j2;
        }

        @Override // com.google.android.exoplayer.extractor.SeekMap
        public boolean isSeekable() {
            return true;
        }

        @Override // com.google.android.exoplayer.extractor.SeekMap
        public long getPosition(long timeUs) {
            long sample = (this.val$sampleRate * timeUs) / 1000000;
            int index = Util.binarySearchFloor(FlacSeekTable.this.sampleNumbers, sample, true, true);
            return this.val$firstFrameOffset + FlacSeekTable.this.offsets[index];
        }
    }

    public SeekMap createSeekMap(long firstFrameOffset, long sampleRate) {
        return new C12441(sampleRate, firstFrameOffset);
    }
}
