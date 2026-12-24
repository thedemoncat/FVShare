package com.bumptech.glide.load.model;

import android.util.Log;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.util.ByteArrayPool;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes43.dex */
public class StreamEncoder implements Encoder<InputStream> {
    private static final String TAG = "StreamEncoder";

    @Override // com.bumptech.glide.load.Encoder
    public boolean encode(InputStream data, OutputStream os) {
        byte[] buffer = ByteArrayPool.get().getBytes();
        while (true) {
            try {
                try {
                    int read = data.read(buffer);
                    if (read != -1) {
                        os.write(buffer, 0, read);
                    } else {
                        ByteArrayPool.get().releaseBytes(buffer);
                        return true;
                    }
                } catch (IOException e) {
                    if (Log.isLoggable("StreamEncoder", 3)) {
                        Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                    }
                    ByteArrayPool.get().releaseBytes(buffer);
                    return false;
                }
            } catch (Throwable th) {
                ByteArrayPool.get().releaseBytes(buffer);
                throw th;
            }
            ByteArrayPool.get().releaseBytes(buffer);
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.Encoder
    public String getId() {
        return "";
    }
}
