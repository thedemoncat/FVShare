package com.google.android.exoplayer.extractor.ogg;

import com.google.android.exoplayer.MediaFormat;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.extractor.ExtractorInput;
import com.google.android.exoplayer.extractor.PositionHolder;
import com.google.android.exoplayer.extractor.SeekMap;
import com.google.android.exoplayer.util.ParsableByteArray;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes44.dex */
final class VorbisReader extends StreamReader implements SeekMap {
    private static final long LARGEST_EXPECTED_PAGE_SIZE = 8000;
    private long audioStartPosition;
    private VorbisUtil.CommentHeader commentHeader;
    private long duration;
    private long elapsedSamples;
    private long inputLength;
    private int previousPacketBlockSize;
    private boolean seenFirstAudioPacket;
    private long totalSamples;
    private VorbisUtil.VorbisIdHeader vorbisIdHeader;
    private VorbisSetup vorbisSetup;
    private final OggSeeker oggSeeker = new OggSeeker();
    private long targetGranule = -1;

    VorbisReader() {
    }

    static boolean verifyBitstreamType(ParsableByteArray data) {
        try {
            return VorbisUtil.verifyVorbisHeaderCapturePattern(1, data, true);
        } catch (ParserException e) {
            return false;
        }
    }

    @Override // com.google.android.exoplayer.extractor.ogg.StreamReader
    public void seek() {
        super.seek();
        this.previousPacketBlockSize = 0;
        this.elapsedSamples = 0L;
        this.seenFirstAudioPacket = false;
    }

    @Override // com.google.android.exoplayer.extractor.ogg.StreamReader
    public int read(ExtractorInput input, PositionHolder seekPosition) throws InterruptedException, IOException {
        if (this.totalSamples == 0) {
            if (this.vorbisSetup == null) {
                this.inputLength = input.getLength();
                this.vorbisSetup = readSetupHeaders(input, this.scratch);
                this.audioStartPosition = input.getPosition();
                this.extractorOutput.seekMap(this);
                if (this.inputLength != -1) {
                    seekPosition.position = Math.max(0L, input.getLength() - 8000);
                    return 1;
                }
            }
            this.totalSamples = this.inputLength == -1 ? -1L : this.oggParser.readGranuleOfLastPage(input);
            ArrayList<byte[]> codecInitialisationData = new ArrayList<>();
            codecInitialisationData.add(this.vorbisSetup.idHeader.data);
            codecInitialisationData.add(this.vorbisSetup.setupHeaderData);
            this.duration = this.inputLength == -1 ? -1L : (this.totalSamples * 1000000) / this.vorbisSetup.idHeader.sampleRate;
            this.trackOutput.format(MediaFormat.createAudioFormat(null, "audio/vorbis", this.vorbisSetup.idHeader.bitrateNominal, 65025, this.duration, this.vorbisSetup.idHeader.channels, (int) this.vorbisSetup.idHeader.sampleRate, codecInitialisationData, null));
            if (this.inputLength != -1) {
                this.oggSeeker.setup(this.inputLength - this.audioStartPosition, this.totalSamples);
                seekPosition.position = this.audioStartPosition;
                return 1;
            }
        }
        if (!this.seenFirstAudioPacket && this.targetGranule > -1) {
            OggUtil.skipToNextPage(input);
            long position = this.oggSeeker.getNextSeekPosition(this.targetGranule, input);
            if (position != -1) {
                seekPosition.position = position;
                return 1;
            }
            this.elapsedSamples = this.oggParser.skipToPageOfGranule(input, this.targetGranule);
            this.previousPacketBlockSize = this.vorbisIdHeader.blockSize0;
            this.seenFirstAudioPacket = true;
        }
        if (this.oggParser.readPacket(input, this.scratch)) {
            if ((this.scratch.data[0] & 1) != 1) {
                int packetBlockSize = decodeBlockSize(this.scratch.data[0], this.vorbisSetup);
                int samplesInPacket = this.seenFirstAudioPacket ? (this.previousPacketBlockSize + packetBlockSize) / 4 : 0;
                if (this.elapsedSamples + ((long) samplesInPacket) >= this.targetGranule) {
                    appendNumberOfSamples(this.scratch, samplesInPacket);
                    long timeUs = (this.elapsedSamples * 1000000) / this.vorbisSetup.idHeader.sampleRate;
                    this.trackOutput.sampleData(this.scratch, this.scratch.limit());
                    this.trackOutput.sampleMetadata(timeUs, 1, this.scratch.limit(), 0, null);
                    this.targetGranule = -1L;
                }
                this.seenFirstAudioPacket = true;
                this.elapsedSamples += (long) samplesInPacket;
                this.previousPacketBlockSize = packetBlockSize;
            }
            this.scratch.reset();
            return 0;
        }
        return -1;
    }

    VorbisSetup readSetupHeaders(ExtractorInput input, ParsableByteArray scratch) throws InterruptedException, IOException {
        if (this.vorbisIdHeader == null) {
            this.oggParser.readPacket(input, scratch);
            this.vorbisIdHeader = VorbisUtil.readVorbisIdentificationHeader(scratch);
            scratch.reset();
        }
        if (this.commentHeader == null) {
            this.oggParser.readPacket(input, scratch);
            this.commentHeader = VorbisUtil.readVorbisCommentHeader(scratch);
            scratch.reset();
        }
        this.oggParser.readPacket(input, scratch);
        byte[] setupHeaderData = new byte[scratch.limit()];
        System.arraycopy(scratch.data, 0, setupHeaderData, 0, scratch.limit());
        VorbisUtil.Mode[] modes = VorbisUtil.readVorbisModes(scratch, this.vorbisIdHeader.channels);
        int iLogModes = VorbisUtil.iLog(modes.length - 1);
        scratch.reset();
        return new VorbisSetup(this.vorbisIdHeader, this.commentHeader, setupHeaderData, modes, iLogModes);
    }

    static void appendNumberOfSamples(ParsableByteArray buffer, long packetSampleCount) {
        buffer.setLimit(buffer.limit() + 4);
        buffer.data[buffer.limit() - 4] = (byte) (packetSampleCount & 255);
        buffer.data[buffer.limit() - 3] = (byte) ((packetSampleCount >>> 8) & 255);
        buffer.data[buffer.limit() - 2] = (byte) ((packetSampleCount >>> 16) & 255);
        buffer.data[buffer.limit() - 1] = (byte) ((packetSampleCount >>> 24) & 255);
    }

    private static int decodeBlockSize(byte firstByteOfAudioPacket, VorbisSetup vorbisSetup) {
        int modeNumber = OggUtil.readBits(firstByteOfAudioPacket, vorbisSetup.iLogModes, 1);
        if (!vorbisSetup.modes[modeNumber].blockFlag) {
            int currentBlockSize = vorbisSetup.idHeader.blockSize0;
            return currentBlockSize;
        }
        int currentBlockSize2 = vorbisSetup.idHeader.blockSize1;
        return currentBlockSize2;
    }

    @Override // com.google.android.exoplayer.extractor.SeekMap
    public boolean isSeekable() {
        return (this.vorbisSetup == null || this.inputLength == -1) ? false : true;
    }

    @Override // com.google.android.exoplayer.extractor.SeekMap
    public long getPosition(long timeUs) {
        if (timeUs == 0) {
            this.targetGranule = -1L;
            return this.audioStartPosition;
        }
        this.targetGranule = (this.vorbisSetup.idHeader.sampleRate * timeUs) / 1000000;
        return Math.max(this.audioStartPosition, (((this.inputLength - this.audioStartPosition) * timeUs) / this.duration) - 4000);
    }

    static final class VorbisSetup {
        public final VorbisUtil.CommentHeader commentHeader;
        public final int iLogModes;
        public final VorbisUtil.VorbisIdHeader idHeader;
        public final VorbisUtil.Mode[] modes;
        public final byte[] setupHeaderData;

        public VorbisSetup(VorbisUtil.VorbisIdHeader idHeader, VorbisUtil.CommentHeader commentHeader, byte[] setupHeaderData, VorbisUtil.Mode[] modes, int iLogModes) {
            this.idHeader = idHeader;
            this.commentHeader = commentHeader;
            this.setupHeaderData = setupHeaderData;
            this.modes = modes;
            this.iLogModes = iLogModes;
        }
    }
}
