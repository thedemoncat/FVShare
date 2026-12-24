package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.Extractor;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.ExtractorOutput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.TrackOutput;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: loaded from: classes44.dex */
public class OggExtractor implements Extractor {
    private StreamReader streamReader;

    @Override // com.google.android.exoplayer.extractor.Extractor
    public boolean sniff(ExtractorInput input) throws InterruptedException, IOException {
        try {
            ParsableByteArray scratch = new ParsableByteArray(new byte[27], 0);
            OggUtil.PageHeader header = new OggUtil.PageHeader();
            if (!OggUtil.populatePageHeader(input, header, scratch, true) || (header.type & 2) != 2 || header.bodySize < 7) {
                return false;
            }
            scratch.reset();
            input.peekFully(scratch.data, 0, 7);
            if (FlacReader.verifyBitstreamType(scratch)) {
                this.streamReader = new FlacReader();
            } else {
                scratch.reset();
                if (!VorbisReader.verifyBitstreamType(scratch)) {
                    return false;
                }
                this.streamReader = new VorbisReader();
            }
            return true;
        } catch (ParserException e) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer.extractor.Extractor
    public void init(ExtractorOutput output) {
        TrackOutput trackOutput = output.track(0);
        output.endTracks();
        this.streamReader.init(output, trackOutput);
    }

    @Override // com.google.android.exoplayer.extractor.Extractor
    public void seek() {
        this.streamReader.seek();
    }

    @Override // com.google.android.exoplayer.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer.extractor.Extractor
    public int read(ExtractorInput input, PositionHolder seekPosition) throws InterruptedException, IOException {
        return this.streamReader.read(input, seekPosition);
    }
}
