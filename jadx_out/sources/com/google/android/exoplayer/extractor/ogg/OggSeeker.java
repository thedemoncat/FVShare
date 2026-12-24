package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes44.dex */
final class OggSeeker {
    private static final int MATCH_RANGE = 72000;
    private long totalSamples;
    private final OggUtil.PageHeader pageHeader = new OggUtil.PageHeader();
    private final ParsableByteArray headerArray = new ParsableByteArray(282);
    private long audioDataLength = -1;

    OggSeeker() {
    }

    public void setup(long audioDataLength, long totalSamples) {
        Assertions.checkArgument(audioDataLength > 0 && totalSamples > 0);
        this.audioDataLength = audioDataLength;
        this.totalSamples = totalSamples;
    }

    public long getNextSeekPosition(long targetGranule, ExtractorInput input) throws InterruptedException, IOException {
        Assertions.checkState((this.audioDataLength == -1 || this.totalSamples == 0) ? false : true);
        OggUtil.populatePageHeader(input, this.pageHeader, this.headerArray, false);
        long granuleDistance = targetGranule - this.pageHeader.granulePosition;
        if (granuleDistance <= 0 || granuleDistance > 72000) {
            long offset = (granuleDistance <= 0 ? 2 : 1) * (this.pageHeader.headerSize + this.pageHeader.bodySize);
            return (input.getPosition() - offset) + ((this.audioDataLength * granuleDistance) / this.totalSamples);
        }
        input.resetPeekPosition();
        return -1L;
    }
}
