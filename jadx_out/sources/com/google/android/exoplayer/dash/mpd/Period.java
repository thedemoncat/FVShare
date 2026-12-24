package com.google.android.exoplayer.dash.mpd;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes44.dex */
public class Period {
    public final List<AdaptationSet> adaptationSets;

    /* JADX INFO: renamed from: id */
    public final String f111id;
    public final long startMs;

    public Period(String id, long start, List<AdaptationSet> adaptationSets) {
        this.f111id = id;
        this.startMs = start;
        this.adaptationSets = Collections.unmodifiableList(adaptationSets);
    }

    public int getAdaptationSetIndex(int type) {
        int adaptationCount = this.adaptationSets.size();
        for (int i = 0; i < adaptationCount; i++) {
            if (this.adaptationSets.get(i).type == type) {
                return i;
            }
        }
        return -1;
    }
}
