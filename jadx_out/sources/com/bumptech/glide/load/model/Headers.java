package com.bumptech.glide.load.model;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes43.dex */
public interface Headers {

    @Deprecated
    public static final Headers NONE = new C04481();
    public static final Headers DEFAULT = new LazyHeaders.Builder().build();

    Map<String, String> getHeaders();

    /* JADX INFO: renamed from: com.bumptech.glide.load.model.Headers$1 */
    static class C04481 implements Headers {
        C04481() {
        }

        @Override // com.bumptech.glide.load.model.Headers
        public Map<String, String> getHeaders() {
            return Collections.emptyMap();
        }
    }
}
