package org.xutils.http.body;

import android.text.TextUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: loaded from: classes51.dex */
public class StringBody implements RequestBody {
    private String charset;
    private byte[] content;
    private String contentType;

    public StringBody(String str, String charset) throws UnsupportedEncodingException {
        this.charset = "UTF-8";
        if (!TextUtils.isEmpty(charset)) {
            this.charset = charset;
        }
        this.content = str.getBytes(this.charset);
    }

    @Override // org.xutils.http.body.RequestBody
    public long getContentLength() {
        return this.content.length;
    }

    @Override // org.xutils.http.body.RequestBody
    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    @Override // org.xutils.http.body.RequestBody
    public String getContentType() {
        return TextUtils.isEmpty(this.contentType) ? "application/json;charset=" + this.charset : this.contentType;
    }

    @Override // org.xutils.http.body.RequestBody
    public void writeTo(OutputStream out) throws IOException {
        out.write(this.content);
        out.flush();
    }
}
