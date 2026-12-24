package com.freevisiontech.tracking;

import org.opencv.core.Rect;

/* JADX INFO: loaded from: classes33.dex */
public interface FVTrackObserver {
    void initTrackFailed();

    void trackLost();

    void trackRect(Rect rect);

    void trackStarted();

    void trackStopped();
}
