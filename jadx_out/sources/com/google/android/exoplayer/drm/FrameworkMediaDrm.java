package com.google.android.exoplayer.drm;

import android.annotation.TargetApi;
import android.media.DeniedByServerException;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaDrm;
import android.media.NotProvisionedException;
import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import com.google.android.exoplayer.util.Assertions;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes44.dex */
@TargetApi(18)
public final class FrameworkMediaDrm implements ExoMediaDrm<FrameworkMediaCrypto> {
    private final MediaDrm mediaDrm;

    public FrameworkMediaDrm(UUID uuid) throws UnsupportedSchemeException {
        this.mediaDrm = new MediaDrm((UUID) Assertions.checkNotNull(uuid));
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer.drm.FrameworkMediaDrm$1 */
    class C12201 implements MediaDrm.OnEventListener {
        final /* synthetic */ ExoMediaDrm.OnEventListener val$listener;

        C12201(ExoMediaDrm.OnEventListener onEventListener) {
            this.val$listener = onEventListener;
        }

        @Override // android.media.MediaDrm.OnEventListener
        public void onEvent(MediaDrm md, byte[] sessionId, int event, int extra, byte[] data) {
            this.val$listener.onEvent(FrameworkMediaDrm.this, sessionId, event, extra, data);
        }
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public void setOnEventListener(ExoMediaDrm.OnEventListener<? super FrameworkMediaCrypto> listener) {
        this.mediaDrm.setOnEventListener(listener == null ? null : new C12201(listener));
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public byte[] openSession() throws ResourceBusyException, NotProvisionedException {
        return this.mediaDrm.openSession();
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public void closeSession(byte[] sessionId) {
        this.mediaDrm.closeSession(sessionId);
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public ExoMediaDrm.KeyRequest getKeyRequest(byte[] scope, byte[] init, String mimeType, int keyType, HashMap<String, String> optionalParameters) throws NotProvisionedException {
        MediaDrm.KeyRequest request = this.mediaDrm.getKeyRequest(scope, init, mimeType, keyType, optionalParameters);
        return new C12212(request);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer.drm.FrameworkMediaDrm$2 */
    class C12212 implements ExoMediaDrm.KeyRequest {
        final /* synthetic */ MediaDrm.KeyRequest val$request;

        C12212(MediaDrm.KeyRequest keyRequest) {
            this.val$request = keyRequest;
        }

        @Override // com.google.android.exoplayer.drm.ExoMediaDrm.KeyRequest
        public byte[] getData() {
            return this.val$request.getData();
        }

        @Override // com.google.android.exoplayer.drm.ExoMediaDrm.KeyRequest
        public String getDefaultUrl() {
            return this.val$request.getDefaultUrl();
        }
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public byte[] provideKeyResponse(byte[] scope, byte[] response) throws DeniedByServerException, NotProvisionedException {
        return this.mediaDrm.provideKeyResponse(scope, response);
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer.drm.FrameworkMediaDrm$3 */
    class C12223 implements ExoMediaDrm.ProvisionRequest {
        final /* synthetic */ MediaDrm.ProvisionRequest val$provisionRequest;

        C12223(MediaDrm.ProvisionRequest provisionRequest) {
            this.val$provisionRequest = provisionRequest;
        }

        @Override // com.google.android.exoplayer.drm.ExoMediaDrm.ProvisionRequest
        public byte[] getData() {
            return this.val$provisionRequest.getData();
        }

        @Override // com.google.android.exoplayer.drm.ExoMediaDrm.ProvisionRequest
        public String getDefaultUrl() {
            return this.val$provisionRequest.getDefaultUrl();
        }
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public ExoMediaDrm.ProvisionRequest getProvisionRequest() {
        MediaDrm.ProvisionRequest provisionRequest = this.mediaDrm.getProvisionRequest();
        return new C12223(provisionRequest);
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public void provideProvisionResponse(byte[] response) throws DeniedByServerException {
        this.mediaDrm.provideProvisionResponse(response);
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public Map<String, String> queryKeyStatus(byte[] sessionId) {
        return this.mediaDrm.queryKeyStatus(sessionId);
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public void release() {
        this.mediaDrm.release();
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public void restoreKeys(byte[] sessionId, byte[] keySetId) {
        this.mediaDrm.restoreKeys(sessionId, keySetId);
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public String getPropertyString(String propertyName) {
        return this.mediaDrm.getPropertyString(propertyName);
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public byte[] getPropertyByteArray(String propertyName) {
        return this.mediaDrm.getPropertyByteArray(propertyName);
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public void setPropertyString(String propertyName, String value) {
        this.mediaDrm.setPropertyString(propertyName, value);
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public void setPropertyByteArray(String propertyName, byte[] value) {
        this.mediaDrm.setPropertyByteArray(propertyName, value);
    }

    @Override // com.google.android.exoplayer.drm.ExoMediaDrm
    public FrameworkMediaCrypto createMediaCrypto(UUID uuid, byte[] initData) throws MediaCryptoException {
        return new FrameworkMediaCrypto(new MediaCrypto(uuid, initData));
    }
}
