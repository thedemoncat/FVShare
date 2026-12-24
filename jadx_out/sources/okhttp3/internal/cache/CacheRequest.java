package okhttp3.internal.cache;

import java.io.IOException;
import okio.Sink;

/* JADX INFO: loaded from: classes30.dex */
public interface CacheRequest {
    void abort();

    Sink body() throws IOException;
}
