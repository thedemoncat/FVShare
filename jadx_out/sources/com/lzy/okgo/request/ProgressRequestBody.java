package com.lzy.okgo.request;

import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.utils.HttpUtils;
import com.lzy.okgo.utils.OkLogger;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import okio.ForwardingSink;
import okio.Okio;
import okio.Sink;

/* JADX INFO: loaded from: classes12.dex */
public class ProgressRequestBody<T> extends RequestBody {
    private Callback<T> callback;
    private UploadInterceptor interceptor;
    private RequestBody requestBody;

    public interface UploadInterceptor {
        void uploadProgress(Progress progress);
    }

    ProgressRequestBody(RequestBody requestBody, Callback<T> callback) {
        this.requestBody = requestBody;
        this.callback = callback;
    }

    @Override // okhttp3.RequestBody
    public MediaType contentType() {
        return this.requestBody.contentType();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        try {
            return this.requestBody.contentLength();
        } catch (IOException e) {
            OkLogger.printStackTrace(e);
            return -1L;
        }
    }

    @Override // okhttp3.RequestBody
    public void writeTo(BufferedSink sink) throws IOException {
        ProgressRequestBody<T>.CountingSink countingSink = new CountingSink(sink);
        BufferedSink bufferedSink = Okio.buffer(countingSink);
        this.requestBody.writeTo(bufferedSink);
        bufferedSink.flush();
    }

    private final class CountingSink extends ForwardingSink {
        private Progress progress;

        CountingSink(Sink delegate) {
            super(delegate);
            this.progress = new Progress();
            this.progress.totalSize = ProgressRequestBody.this.contentLength();
        }

        @Override // okio.ForwardingSink, okio.Sink
        public void write(Buffer source, long byteCount) throws IOException {
            super.write(source, byteCount);
            Progress.changeProgress(this.progress, byteCount, new C14031());
        }

        /* JADX INFO: renamed from: com.lzy.okgo.request.ProgressRequestBody$CountingSink$1 */
        class C14031 implements Progress.Action {
            C14031() {
            }

            @Override // com.lzy.okgo.model.Progress.Action
            public void call(Progress progress) {
                if (ProgressRequestBody.this.interceptor != null) {
                    ProgressRequestBody.this.interceptor.uploadProgress(progress);
                } else {
                    ProgressRequestBody.this.onProgress(progress);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.request.ProgressRequestBody$1 */
    class RunnableC14021 implements Runnable {
        final /* synthetic */ Progress val$progress;

        RunnableC14021(Progress progress) {
            this.val$progress = progress;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ProgressRequestBody.this.callback != null) {
                ProgressRequestBody.this.callback.uploadProgress(this.val$progress);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgress(Progress progress) {
        HttpUtils.runOnUiThread(new RunnableC14021(progress));
    }

    public void setInterceptor(UploadInterceptor interceptor) {
        this.interceptor = interceptor;
    }
}
