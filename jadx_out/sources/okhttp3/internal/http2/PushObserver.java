package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes30.dex */
public interface PushObserver {
    public static final PushObserver CANCEL = new C17501();

    boolean onData(int i, BufferedSource bufferedSource, int i2, boolean z) throws IOException;

    boolean onHeaders(int i, List<Header> list, boolean z);

    boolean onRequest(int i, List<Header> list);

    void onReset(int i, ErrorCode errorCode);

    /* JADX INFO: renamed from: okhttp3.internal.http2.PushObserver$1 */
    final class C17501 implements PushObserver {
        C17501() {
        }

        @Override // okhttp3.internal.http2.PushObserver
        public boolean onRequest(int streamId, List<Header> requestHeaders) {
            return true;
        }

        @Override // okhttp3.internal.http2.PushObserver
        public boolean onHeaders(int streamId, List<Header> responseHeaders, boolean last) {
            return true;
        }

        @Override // okhttp3.internal.http2.PushObserver
        public boolean onData(int streamId, BufferedSource source, int byteCount, boolean last) throws IOException {
            source.skip(byteCount);
            return true;
        }

        @Override // okhttp3.internal.http2.PushObserver
        public void onReset(int streamId, ErrorCode errorCode) {
        }
    }
}
