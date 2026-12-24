package org.xutils.p011ex;

import java.io.IOException;

/* JADX INFO: loaded from: classes51.dex */
public class BaseException extends IOException {
    private static final long serialVersionUID = 1;

    public BaseException() {
    }

    public BaseException(String detailMessage) {
        super(detailMessage);
    }

    public BaseException(String detailMessage, Throwable throwable) {
        super(detailMessage);
        initCause(throwable);
    }

    public BaseException(Throwable throwable) {
        super(throwable.getMessage());
        initCause(throwable);
    }
}
