package com.google.android.exoplayer.dash.mpd;

import com.google.android.exoplayer.drm.DrmInitData;
import com.google.android.exoplayer.util.Assertions;
import com.google.android.exoplayer.util.Util;
import java.util.UUID;

/* JADX INFO: loaded from: classes44.dex */
public class ContentProtection {
    public final DrmInitData.SchemeInitData data;
    public final String schemeUriId;
    public final UUID uuid;

    public ContentProtection(String schemeUriId, UUID uuid, DrmInitData.SchemeInitData data) {
        this.schemeUriId = (String) Assertions.checkNotNull(schemeUriId);
        this.uuid = uuid;
        this.data = data;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ContentProtection)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        ContentProtection other = (ContentProtection) obj;
        return this.schemeUriId.equals(other.schemeUriId) && Util.areEqual(this.uuid, other.uuid) && Util.areEqual(this.data, other.data);
    }

    public int hashCode() {
        int hashCode = this.schemeUriId.hashCode();
        return (((hashCode * 37) + (this.uuid != null ? this.uuid.hashCode() : 0)) * 37) + (this.data != null ? this.data.hashCode() : 0);
    }
}
