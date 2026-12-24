package android.support.v4.media;

import android.media.VolumeProvider;
import android.support.annotation.RequiresApi;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(21)
class VolumeProviderCompatApi21 {

    public interface Delegate {
        void onAdjustVolume(int i);

        void onSetVolumeTo(int i);
    }

    VolumeProviderCompatApi21() {
    }

    /* JADX INFO: renamed from: android.support.v4.media.VolumeProviderCompatApi21$1 */
    static class C02001 extends VolumeProvider {
        final /* synthetic */ Delegate val$delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02001(int x0, int x1, int x2, Delegate delegate) {
            super(x0, x1, x2);
            this.val$delegate = delegate;
        }

        @Override // android.media.VolumeProvider
        public void onSetVolumeTo(int volume) {
            this.val$delegate.onSetVolumeTo(volume);
        }

        @Override // android.media.VolumeProvider
        public void onAdjustVolume(int direction) {
            this.val$delegate.onAdjustVolume(direction);
        }
    }

    public static Object createVolumeProvider(int volumeControl, int maxVolume, int currentVolume, Delegate delegate) {
        return new C02001(volumeControl, maxVolume, currentVolume, delegate);
    }

    public static void setCurrentVolume(Object volumeProviderObj, int currentVolume) {
        ((VolumeProvider) volumeProviderObj).setCurrentVolume(currentVolume);
    }
}
