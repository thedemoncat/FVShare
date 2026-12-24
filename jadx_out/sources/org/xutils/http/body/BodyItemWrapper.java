package org.xutils.http.body;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes51.dex */
public final class BodyItemWrapper {
    private final String contentType;
    private final String fileName;
    private final Object value;

    public BodyItemWrapper(Object value, String contentType) {
        this(value, contentType, null);
    }

    public BodyItemWrapper(Object value, String contentType, String fileName) {
        this.value = value;
        if (TextUtils.isEmpty(contentType)) {
            this.contentType = "application/octet-stream";
        } else {
            this.contentType = contentType;
        }
        this.fileName = fileName;
    }

    public Object getValue() {
        return this.value;
    }

    public String getFileName() {
        return this.fileName;
    }

    public String getContentType() {
        return this.contentType;
    }
}
