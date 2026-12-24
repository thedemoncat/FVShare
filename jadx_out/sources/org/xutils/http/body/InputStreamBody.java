package org.xutils.http.body;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.xutils.common.Callback;
import org.xutils.common.util.IOUtil;
import org.xutils.http.ProgressHandler;

/* JADX INFO: loaded from: classes51.dex */
public class InputStreamBody implements ProgressBody {
    private ProgressHandler callBackHandler;
    private InputStream content;
    private String contentType;
    private long current;
    private final long total;

    public InputStreamBody(InputStream inputStream) {
        this(inputStream, null);
    }

    public InputStreamBody(InputStream inputStream, String contentType) {
        this.current = 0L;
        this.content = inputStream;
        this.contentType = contentType;
        this.total = getInputStreamLength(inputStream);
    }

    @Override // org.xutils.http.body.ProgressBody
    public void setProgressHandler(ProgressHandler progressHandler) {
        this.callBackHandler = progressHandler;
    }

    @Override // org.xutils.http.body.RequestBody
    public long getContentLength() {
        return this.total;
    }

    @Override // org.xutils.http.body.RequestBody
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    @Override // org.xutils.http.body.RequestBody
    public String getContentType() {
        return TextUtils.isEmpty(this.contentType) ? "application/octet-stream" : this.contentType;
    }

    @Override // org.xutils.http.body.RequestBody
    public void writeTo(OutputStream out) throws IOException {
        if (this.callBackHandler != null && !this.callBackHandler.updateProgress(this.total, this.current, true)) {
            throw new Callback.CancelledException("upload stopped!");
        }
        byte[] buffer = new byte[1024];
        while (true) {
            try {
                int len = this.content.read(buffer);
                if (len != -1) {
                    out.write(buffer, 0, len);
                    this.current += (long) len;
                    if (this.callBackHandler != null && !this.callBackHandler.updateProgress(this.total, this.current, false)) {
                        throw new Callback.CancelledException("upload stopped!");
                    }
                } else {
                    out.flush();
                    if (this.callBackHandler != null) {
                        this.callBackHandler.updateProgress(this.total, this.total, true);
                    }
                    IOUtil.closeQuietly(this.content);
                    return;
                }
            } catch (Throwable th) {
                IOUtil.closeQuietly(this.content);
                throw th;
            }
        }
    }

    public static long getInputStreamLength(InputStream inputStream) {
        try {
            if ((inputStream instanceof FileInputStream) || (inputStream instanceof ByteArrayInputStream)) {
                return inputStream.available();
            }
        } catch (Throwable th) {
        }
        return -1L;
    }
}
