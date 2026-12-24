package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes43.dex */
class OriginalKey implements Key {

    /* JADX INFO: renamed from: id */
    private final String f46id;
    private final Key signature;

    public OriginalKey(String id, Key signature) {
        this.f46id = id;
        this.signature = signature;
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        OriginalKey that = (OriginalKey) o;
        return this.f46id.equals(that.f46id) && this.signature.equals(that.signature);
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        int result = this.f46id.hashCode();
        return (result * 31) + this.signature.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(MessageDigest messageDigest) throws UnsupportedEncodingException {
        messageDigest.update(this.f46id.getBytes("UTF-8"));
        this.signature.updateDiskCacheKey(messageDigest);
    }
}
