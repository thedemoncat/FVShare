package com.mp4parser.streaming.rawformats;

import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Sample;
import com.googlecode.mp4parser.authoring.tracks.h264.H264TrackImpl;
import com.mp4parser.streaming.AbstractStreamingTrack;
import com.mp4parser.streaming.MultiTrackFragmentedMp4Writer;
import com.mp4parser.streaming.SampleExtension;
import com.mp4parser.streaming.StreamingSample;
import com.mp4parser.streaming.StreamingTrack;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

/* JADX INFO: loaded from: classes16.dex */
public class H264TrackAdapter extends AbstractStreamingTrack {
    H264TrackImpl h264Track;

    public H264TrackAdapter(H264TrackImpl h264Track) throws InterruptedException {
        this.h264Track = h264Track;
        this.samples = new ArrayBlockingQueue(100, true);
        new C14111().start();
        this.stsd = h264Track.getSampleDescriptionBox();
    }

    /* JADX INFO: renamed from: com.mp4parser.streaming.rawformats.H264TrackAdapter$1 */
    class C14111 extends Thread {
        C14111() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                H264TrackAdapter.this.parse();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public void parse() throws InterruptedException {
        List<Sample> oldsamples = this.h264Track.getSamples();
        for (int i = 0; i < oldsamples.size(); i++) {
            System.err.println("Jo! " + i + " of " + oldsamples.size());
            long duration = this.h264Track.getSampleDurations()[i];
            Sample sample = oldsamples.get(i);
            this.samples.put(new C14122(sample, duration));
        }
        System.err.println("Jo!");
    }

    /* JADX INFO: renamed from: com.mp4parser.streaming.rawformats.H264TrackAdapter$2 */
    class C14122 implements StreamingSample {
        private final /* synthetic */ long val$duration;
        private final /* synthetic */ Sample val$sample;

        C14122(Sample sample, long j) {
            this.val$sample = sample;
            this.val$duration = j;
        }

        @Override // com.mp4parser.streaming.StreamingSample
        public ByteBuffer getContent() {
            return this.val$sample.asByteBuffer().duplicate();
        }

        @Override // com.mp4parser.streaming.StreamingSample
        public long getDuration() {
            return this.val$duration;
        }

        @Override // com.mp4parser.streaming.StreamingSample
        public SampleExtension[] getExtensions() {
            return new SampleExtension[0];
        }
    }

    @Override // com.mp4parser.streaming.StreamingTrack
    public long getTimescale() {
        return this.h264Track.getTrackMetaData().getTimescale();
    }

    @Override // com.mp4parser.streaming.StreamingTrack
    public String getHandler() {
        return this.h264Track.getHandler();
    }

    @Override // com.mp4parser.streaming.StreamingTrack
    public String getLanguage() {
        return this.h264Track.getTrackMetaData().getLanguage();
    }

    public static void main(String[] args) throws InterruptedException, IOException {
        H264TrackImpl h264Track = new H264TrackImpl(new FileDataSourceImpl("c:\\content\\big_buck_bunny_1080p_h264-2min.h264"));
        StreamingTrack streamingTrack = new H264TrackAdapter(h264Track);
        MultiTrackFragmentedMp4Writer mp4Writer = new MultiTrackFragmentedMp4Writer(new StreamingTrack[]{streamingTrack}, new FileOutputStream("output.mp4"));
        mp4Writer.write();
    }
}
