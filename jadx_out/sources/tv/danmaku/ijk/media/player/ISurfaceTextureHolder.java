package tv.danmaku.ijk.media.player;

import android.graphics.SurfaceTexture;

/* JADX INFO: loaded from: classes45.dex */
public interface ISurfaceTextureHolder {
    SurfaceTexture getSurfaceTexture();

    void setSurfaceTexture(SurfaceTexture surfaceTexture);

    void setSurfaceTextureHost(ISurfaceTextureHost iSurfaceTextureHost);
}
