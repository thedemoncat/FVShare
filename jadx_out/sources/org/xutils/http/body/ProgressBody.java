package org.xutils.http.body;

import org.xutils.http.ProgressHandler;

/* JADX INFO: loaded from: classes51.dex */
public interface ProgressBody extends RequestBody {
    void setProgressHandler(ProgressHandler progressHandler);
}
