package tv.danmaku.ijk.media.player;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;
import tv.danmaku.ijk.media.player.misc.IMediaDataSource;
import tv.danmaku.ijk.media.player.misc.ITrackInfo;

/* JADX INFO: loaded from: classes45.dex */
public class MediaPlayerProxy implements IMediaPlayer {
    protected final IMediaPlayer mBackEndMediaPlayer;

    public MediaPlayerProxy(IMediaPlayer backEndMediaPlayer) {
        this.mBackEndMediaPlayer = backEndMediaPlayer;
    }

    public IMediaPlayer getInternalMediaPlayer() {
        return this.mBackEndMediaPlayer;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDisplay(SurfaceHolder sh) {
        this.mBackEndMediaPlayer.setDisplay(sh);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    public void setSurface(Surface surface) {
        this.mBackEndMediaPlayer.setSurface(surface);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(Context context, Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.mBackEndMediaPlayer.setDataSource(context, uri);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    @TargetApi(14)
    public void setDataSource(Context context, Uri uri, Map<String, String> headers) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.mBackEndMediaPlayer.setDataSource(context, uri, headers);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(FileDescriptor fd) throws IllegalStateException, IOException, IllegalArgumentException {
        this.mBackEndMediaPlayer.setDataSource(fd);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(String path) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.mBackEndMediaPlayer.setDataSource(path);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setDataSource(IMediaDataSource mediaDataSource) {
        this.mBackEndMediaPlayer.setDataSource(mediaDataSource);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public String getDataSource() {
        return this.mBackEndMediaPlayer.getDataSource();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void prepareAsync() throws IllegalStateException {
        this.mBackEndMediaPlayer.prepareAsync();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void start() throws IllegalStateException {
        this.mBackEndMediaPlayer.start();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void stop() throws IllegalStateException {
        this.mBackEndMediaPlayer.stop();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void pause() throws IllegalStateException {
        this.mBackEndMediaPlayer.pause();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setScreenOnWhilePlaying(boolean screenOn) {
        this.mBackEndMediaPlayer.setScreenOnWhilePlaying(screenOn);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoWidth() {
        return this.mBackEndMediaPlayer.getVideoWidth();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoHeight() {
        return this.mBackEndMediaPlayer.getVideoHeight();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlaying() {
        return this.mBackEndMediaPlayer.isPlaying();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void seekTo(long msec) throws IllegalStateException {
        this.mBackEndMediaPlayer.seekTo(msec);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getCurrentPosition() {
        return this.mBackEndMediaPlayer.getCurrentPosition();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public long getDuration() {
        return this.mBackEndMediaPlayer.getDuration();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void release() {
        this.mBackEndMediaPlayer.release();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void reset() {
        this.mBackEndMediaPlayer.reset();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setVolume(float leftVolume, float rightVolume) {
        this.mBackEndMediaPlayer.setVolume(leftVolume, rightVolume);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getAudioSessionId() {
        return this.mBackEndMediaPlayer.getAudioSessionId();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public MediaInfo getMediaInfo() {
        return this.mBackEndMediaPlayer.getMediaInfo();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLogEnabled(boolean enable) {
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isPlayable() {
        return false;
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setOnPreparedListener(IMediaPlayer.OnPreparedListener listener) {
        if (listener != null) {
            this.mBackEndMediaPlayer.setOnPreparedListener(new C18361(listener));
        } else {
            this.mBackEndMediaPlayer.setOnPreparedListener(null);
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.MediaPlayerProxy$1 */
    class C18361 implements IMediaPlayer.OnPreparedListener {
        final /* synthetic */ IMediaPlayer.OnPreparedListener val$finalListener;

        C18361(IMediaPlayer.OnPreparedListener onPreparedListener) {
            this.val$finalListener = onPreparedListener;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnPreparedListener
        public void onPrepared(IMediaPlayer mp) {
            this.val$finalListener.onPrepared(MediaPlayerProxy.this);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setOnCompletionListener(IMediaPlayer.OnCompletionListener listener) {
        if (listener != null) {
            this.mBackEndMediaPlayer.setOnCompletionListener(new C18372(listener));
        } else {
            this.mBackEndMediaPlayer.setOnCompletionListener(null);
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.MediaPlayerProxy$2 */
    class C18372 implements IMediaPlayer.OnCompletionListener {
        final /* synthetic */ IMediaPlayer.OnCompletionListener val$finalListener;

        C18372(IMediaPlayer.OnCompletionListener onCompletionListener) {
            this.val$finalListener = onCompletionListener;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnCompletionListener
        public void onCompletion(IMediaPlayer mp) {
            this.val$finalListener.onCompletion(MediaPlayerProxy.this);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setOnBufferingUpdateListener(IMediaPlayer.OnBufferingUpdateListener listener) {
        if (listener != null) {
            this.mBackEndMediaPlayer.setOnBufferingUpdateListener(new C18383(listener));
        } else {
            this.mBackEndMediaPlayer.setOnBufferingUpdateListener(null);
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.MediaPlayerProxy$3 */
    class C18383 implements IMediaPlayer.OnBufferingUpdateListener {
        final /* synthetic */ IMediaPlayer.OnBufferingUpdateListener val$finalListener;

        C18383(IMediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
            this.val$finalListener = onBufferingUpdateListener;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(IMediaPlayer mp, int percent) {
            this.val$finalListener.onBufferingUpdate(MediaPlayerProxy.this, percent);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setOnSeekCompleteListener(IMediaPlayer.OnSeekCompleteListener listener) {
        if (listener != null) {
            this.mBackEndMediaPlayer.setOnSeekCompleteListener(new C18394(listener));
        } else {
            this.mBackEndMediaPlayer.setOnSeekCompleteListener(null);
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.MediaPlayerProxy$4 */
    class C18394 implements IMediaPlayer.OnSeekCompleteListener {
        final /* synthetic */ IMediaPlayer.OnSeekCompleteListener val$finalListener;

        C18394(IMediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
            this.val$finalListener = onSeekCompleteListener;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(IMediaPlayer mp) {
            this.val$finalListener.onSeekComplete(MediaPlayerProxy.this);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setOnVideoSizeChangedListener(IMediaPlayer.OnVideoSizeChangedListener listener) {
        if (listener != null) {
            this.mBackEndMediaPlayer.setOnVideoSizeChangedListener(new C18405(listener));
        } else {
            this.mBackEndMediaPlayer.setOnVideoSizeChangedListener(null);
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.MediaPlayerProxy$5 */
    class C18405 implements IMediaPlayer.OnVideoSizeChangedListener {
        final /* synthetic */ IMediaPlayer.OnVideoSizeChangedListener val$finalListener;

        C18405(IMediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
            this.val$finalListener = onVideoSizeChangedListener;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(IMediaPlayer mp, int width, int height, int sar_num, int sar_den) {
            this.val$finalListener.onVideoSizeChanged(MediaPlayerProxy.this, width, height, sar_num, sar_den);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setOnErrorListener(IMediaPlayer.OnErrorListener listener) {
        if (listener != null) {
            this.mBackEndMediaPlayer.setOnErrorListener(new C18416(listener));
        } else {
            this.mBackEndMediaPlayer.setOnErrorListener(null);
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.MediaPlayerProxy$6 */
    class C18416 implements IMediaPlayer.OnErrorListener {
        final /* synthetic */ IMediaPlayer.OnErrorListener val$finalListener;

        C18416(IMediaPlayer.OnErrorListener onErrorListener) {
            this.val$finalListener = onErrorListener;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnErrorListener
        public boolean onError(IMediaPlayer mp, int what, int extra) {
            return this.val$finalListener.onError(MediaPlayerProxy.this, what, extra);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setOnInfoListener(IMediaPlayer.OnInfoListener listener) {
        if (listener != null) {
            this.mBackEndMediaPlayer.setOnInfoListener(new C18427(listener));
        } else {
            this.mBackEndMediaPlayer.setOnInfoListener(null);
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.MediaPlayerProxy$7 */
    class C18427 implements IMediaPlayer.OnInfoListener {
        final /* synthetic */ IMediaPlayer.OnInfoListener val$finalListener;

        C18427(IMediaPlayer.OnInfoListener onInfoListener) {
            this.val$finalListener = onInfoListener;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnInfoListener
        public boolean onInfo(IMediaPlayer mp, int what, int extra) {
            return this.val$finalListener.onInfo(MediaPlayerProxy.this, what, extra);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setOnTimedTextListener(IMediaPlayer.OnTimedTextListener listener) {
        if (listener != null) {
            this.mBackEndMediaPlayer.setOnTimedTextListener(new C18438(listener));
        } else {
            this.mBackEndMediaPlayer.setOnTimedTextListener(null);
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.MediaPlayerProxy$8 */
    class C18438 implements IMediaPlayer.OnTimedTextListener {
        final /* synthetic */ IMediaPlayer.OnTimedTextListener val$finalListener;

        C18438(IMediaPlayer.OnTimedTextListener onTimedTextListener) {
            this.val$finalListener = onTimedTextListener;
        }

        @Override // tv.danmaku.ijk.media.player.IMediaPlayer.OnTimedTextListener
        public void onTimedText(IMediaPlayer mp, IjkTimedText text) {
            this.val$finalListener.onTimedText(MediaPlayerProxy.this, text);
        }
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setAudioStreamType(int streamtype) {
        this.mBackEndMediaPlayer.setAudioStreamType(streamtype);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setKeepInBackground(boolean keepInBackground) {
        this.mBackEndMediaPlayer.setKeepInBackground(keepInBackground);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarNum() {
        return this.mBackEndMediaPlayer.getVideoSarNum();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public int getVideoSarDen() {
        return this.mBackEndMediaPlayer.getVideoSarDen();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setWakeMode(Context context, int mode) {
        this.mBackEndMediaPlayer.setWakeMode(context, mode);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public ITrackInfo[] getTrackInfo() {
        return this.mBackEndMediaPlayer.getTrackInfo();
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public void setLooping(boolean looping) {
        this.mBackEndMediaPlayer.setLooping(looping);
    }

    @Override // tv.danmaku.ijk.media.player.IMediaPlayer
    public boolean isLooping() {
        return this.mBackEndMediaPlayer.isLooping();
    }
}
