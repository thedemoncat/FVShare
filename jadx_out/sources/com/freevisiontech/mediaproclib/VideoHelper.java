package com.freevisiontech.mediaproclib;

import com.googlecode.mp4parser.authoring.Track;
import java.util.Arrays;

/* JADX INFO: loaded from: classes33.dex */
public class VideoHelper {
    public static double correctTimeToSyncSample(Track track, double cutHere, boolean next) {
        double[] timeOfSyncSamples = new double[track.getSyncSamples().length];
        long currentSample = 0;
        double currentTime = 0.0d;
        for (int i = 0; i < track.getSampleDurations().length; i++) {
            long delta = track.getSampleDurations()[i];
            if (Arrays.binarySearch(track.getSyncSamples(), 1 + currentSample) >= 0) {
                timeOfSyncSamples[Arrays.binarySearch(track.getSyncSamples(), 1 + currentSample)] = currentTime;
            }
            currentTime += delta / track.getTrackMetaData().getTimescale();
            currentSample++;
        }
        double previous = 0.0d;
        for (double timeOfSyncSample : timeOfSyncSamples) {
            if (timeOfSyncSample > cutHere) {
                if (next) {
                    return timeOfSyncSample;
                }
                return previous;
            }
            previous = timeOfSyncSample;
        }
        return timeOfSyncSamples[timeOfSyncSamples.length - 1];
    }
}
