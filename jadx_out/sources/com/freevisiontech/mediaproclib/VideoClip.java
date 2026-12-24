package com.freevisiontech.mediaproclib;

import com.coremedia.iso.boxes.Container;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Track;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.container.mp4.MovieCreator;
import com.googlecode.mp4parser.authoring.tracks.CroppedTrack;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class VideoClip {
    private static final String TAG = "VideoClip";
    private double endTime;
    private String filePath;
    private String outName;
    private double startTime;
    private String workingPath;

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public void setWorkingPath(String workingPath) {
        this.workingPath = workingPath;
    }

    public void setOutName(String outName) {
        this.outName = outName;
    }

    public void setEndTime(double endTime) {
        this.endTime = endTime / 1000.0d;
    }

    public void setStartTime(double startTime) {
        this.startTime = startTime / 1000.0d;
    }

    public static synchronized void clip(String filePath, String workingPath, String outName, double startTime, double endTime) {
        try {
            Movie movie = MovieCreator.build(filePath);
            List<Track> tracks = movie.getTracks();
            movie.setTracks(new LinkedList());
            boolean timeCorrected = false;
            for (Track track : tracks) {
                if (track.getSyncSamples() != null && track.getSyncSamples().length > 0) {
                    if (timeCorrected) {
                        throw new RuntimeException("The startTime has already been corrected by another track with SyncSample. Not Supported.");
                    }
                    startTime = VideoHelper.correctTimeToSyncSample(track, startTime, false);
                    endTime = VideoHelper.correctTimeToSyncSample(track, endTime, true);
                    timeCorrected = true;
                }
            }
            for (Track track2 : tracks) {
                long currentSample = 0;
                double currentTime = 0.0d;
                double lastTime = -1.0d;
                long startSample1 = -1;
                long endSample1 = -1;
                for (int i = 0; i < track2.getSampleDurations().length; i++) {
                    long delta = track2.getSampleDurations()[i];
                    if (currentTime > lastTime && currentTime <= startTime) {
                        startSample1 = currentSample;
                    }
                    if (currentTime > lastTime && currentTime <= endTime) {
                        endSample1 = currentSample;
                    }
                    lastTime = currentTime;
                    currentTime += delta / track2.getTrackMetaData().getTimescale();
                    currentSample++;
                }
                movie.addTrack(new CroppedTrack(track2, startSample1, endSample1));
            }
            Container out = new DefaultMp4Builder().build(movie);
            File storagePath = new File(workingPath);
            storagePath.mkdirs();
            FileOutputStream fos = new FileOutputStream(new File(storagePath, outName));
            FileChannel fco = fos.getChannel();
            out.writeContainer(fco);
            fco.close();
            fos.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
