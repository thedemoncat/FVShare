package com.googlecode.mp4parser.authoring.tracks;

import com.coremedia.iso.IsoFile;
import com.coremedia.iso.IsoTypeWriterVariable;
import com.coremedia.iso.boxes.SampleDescriptionBox;
import com.coremedia.iso.boxes.sampleentry.VisualSampleEntry;
import com.googlecode.mp4parser.AbstractContainerBox;
import com.googlecode.mp4parser.MemoryDataSourceImpl;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.WrappingTrack;
import com.googlecode.mp4parser.util.CastUtils;
import com.googlecode.mp4parser.util.Path;
import com.mp4parser.iso14496.part15.AvcConfigurationBox;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.WritableByteChannel;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes16.dex */
public class Avc1ToAvc3TrackImpl extends WrappingTrack {
    AvcConfigurationBox avcC;
    List<Sample> samples;
    SampleDescriptionBox stsd;

    public Avc1ToAvc3TrackImpl(Track parent) throws IOException {
        super(parent);
        if (!"avc1".equals(parent.getSampleDescriptionBox().getSampleEntry().getType())) {
            throw new RuntimeException("Only avc1 tracks can be converted to avc3 tracks");
        }
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        parent.getSampleDescriptionBox().getBox(Channels.newChannel(baos));
        IsoFile isoFile = new IsoFile(new MemoryDataSourceImpl(baos.toByteArray()));
        this.stsd = (SampleDescriptionBox) Path.getPath(isoFile, "stsd");
        ((VisualSampleEntry) this.stsd.getSampleEntry()).setType("avc3");
        this.avcC = (AvcConfigurationBox) Path.getPath((AbstractContainerBox) this.stsd, "avc./avcC");
        this.samples = new ReplaceSyncSamplesList(parent.getSamples());
    }

    @Override // com.googlecode.mp4parser.authoring.WrappingTrack, com.googlecode.mp4parser.authoring.Track
    public SampleDescriptionBox getSampleDescriptionBox() {
        return this.stsd;
    }

    @Override // com.googlecode.mp4parser.authoring.WrappingTrack, com.googlecode.mp4parser.authoring.Track
    public List<Sample> getSamples() {
        return this.samples;
    }

    private class ReplaceSyncSamplesList extends AbstractList<Sample> {
        List<Sample> parentSamples;

        public ReplaceSyncSamplesList(List<Sample> parentSamples) {
            this.parentSamples = parentSamples;
        }

        @Override // java.util.AbstractList, java.util.List
        public Sample get(int index) {
            if (Arrays.binarySearch(Avc1ToAvc3TrackImpl.this.getSyncSamples(), index + 1) < 0) {
                return this.parentSamples.get(index);
            }
            int len = Avc1ToAvc3TrackImpl.this.avcC.getLengthSizeMinusOne() + 1;
            ByteBuffer buf = ByteBuffer.allocate(len);
            Sample orignalSample = this.parentSamples.get(index);
            return new C13561(buf, len, orignalSample);
        }

        /* JADX INFO: renamed from: com.googlecode.mp4parser.authoring.tracks.Avc1ToAvc3TrackImpl$ReplaceSyncSamplesList$1 */
        class C13561 implements Sample {
            private final /* synthetic */ ByteBuffer val$buf;
            private final /* synthetic */ int val$len;
            private final /* synthetic */ Sample val$orignalSample;

            C13561(ByteBuffer byteBuffer, int i, Sample sample) {
                this.val$buf = byteBuffer;
                this.val$len = i;
                this.val$orignalSample = sample;
            }

            @Override // com.googlecode.mp4parser.authoring.Sample
            public void writeTo(WritableByteChannel channel) throws IOException {
                for (byte[] bytes : Avc1ToAvc3TrackImpl.this.avcC.getSequenceParameterSets()) {
                    IsoTypeWriterVariable.write(bytes.length, (ByteBuffer) this.val$buf.rewind(), this.val$len);
                    channel.write((ByteBuffer) this.val$buf.rewind());
                    channel.write(ByteBuffer.wrap(bytes));
                }
                for (byte[] bytes2 : Avc1ToAvc3TrackImpl.this.avcC.getSequenceParameterSetExts()) {
                    IsoTypeWriterVariable.write(bytes2.length, (ByteBuffer) this.val$buf.rewind(), this.val$len);
                    channel.write((ByteBuffer) this.val$buf.rewind());
                    channel.write(ByteBuffer.wrap(bytes2));
                }
                for (byte[] bytes3 : Avc1ToAvc3TrackImpl.this.avcC.getPictureParameterSets()) {
                    IsoTypeWriterVariable.write(bytes3.length, (ByteBuffer) this.val$buf.rewind(), this.val$len);
                    channel.write((ByteBuffer) this.val$buf.rewind());
                    channel.write(ByteBuffer.wrap(bytes3));
                }
                this.val$orignalSample.writeTo(channel);
            }

            @Override // com.googlecode.mp4parser.authoring.Sample
            public long getSize() {
                int spsPpsSize = 0;
                for (byte[] bytes : Avc1ToAvc3TrackImpl.this.avcC.getSequenceParameterSets()) {
                    spsPpsSize += this.val$len + bytes.length;
                }
                for (byte[] bytes2 : Avc1ToAvc3TrackImpl.this.avcC.getSequenceParameterSetExts()) {
                    spsPpsSize += this.val$len + bytes2.length;
                }
                for (byte[] bytes3 : Avc1ToAvc3TrackImpl.this.avcC.getPictureParameterSets()) {
                    spsPpsSize += this.val$len + bytes3.length;
                }
                return this.val$orignalSample.getSize() + ((long) spsPpsSize);
            }

            @Override // com.googlecode.mp4parser.authoring.Sample
            public ByteBuffer asByteBuffer() {
                int spsPpsSize = 0;
                Iterator<byte[]> it = Avc1ToAvc3TrackImpl.this.avcC.getSequenceParameterSets().iterator();
                while (it.hasNext()) {
                    spsPpsSize += this.val$len + it.next().length;
                }
                Iterator<byte[]> it2 = Avc1ToAvc3TrackImpl.this.avcC.getSequenceParameterSetExts().iterator();
                while (it2.hasNext()) {
                    spsPpsSize += this.val$len + it2.next().length;
                }
                Iterator<byte[]> it3 = Avc1ToAvc3TrackImpl.this.avcC.getPictureParameterSets().iterator();
                while (it3.hasNext()) {
                    spsPpsSize += this.val$len + it3.next().length;
                }
                ByteBuffer data = ByteBuffer.allocate(CastUtils.l2i(this.val$orignalSample.getSize()) + spsPpsSize);
                for (byte[] bytes : Avc1ToAvc3TrackImpl.this.avcC.getSequenceParameterSets()) {
                    IsoTypeWriterVariable.write(bytes.length, data, this.val$len);
                    data.put(bytes);
                }
                for (byte[] bytes2 : Avc1ToAvc3TrackImpl.this.avcC.getSequenceParameterSetExts()) {
                    IsoTypeWriterVariable.write(bytes2.length, data, this.val$len);
                    data.put(bytes2);
                }
                for (byte[] bytes3 : Avc1ToAvc3TrackImpl.this.avcC.getPictureParameterSets()) {
                    IsoTypeWriterVariable.write(bytes3.length, data, this.val$len);
                    data.put(bytes3);
                }
                data.put(this.val$orignalSample.asByteBuffer());
                return (ByteBuffer) data.rewind();
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.parentSamples.size();
        }
    }
}
