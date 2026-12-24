package cn.jzvd;

import android.media.MediaPlayer;
import android.view.Surface;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: loaded from: classes22.dex */
public class JZMediaSystem extends JZMediaInterface implements MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnVideoSizeChangedListener {
    public MediaPlayer mediaPlayer;

    @Override // cn.jzvd.JZMediaInterface
    public void start() {
        this.mediaPlayer.start();
    }

    @Override // cn.jzvd.JZMediaInterface
    public void prepare() {
        try {
            this.mediaPlayer = new MediaPlayer();
            this.mediaPlayer.setAudioStreamType(3);
            if (this.dataSourceObjects.length > 1) {
                this.mediaPlayer.setLooping(((Boolean) this.dataSourceObjects[1]).booleanValue());
            }
            this.mediaPlayer.setOnPreparedListener(this);
            this.mediaPlayer.setOnCompletionListener(this);
            this.mediaPlayer.setOnBufferingUpdateListener(this);
            this.mediaPlayer.setScreenOnWhilePlaying(true);
            this.mediaPlayer.setOnSeekCompleteListener(this);
            this.mediaPlayer.setOnErrorListener(this);
            this.mediaPlayer.setOnInfoListener(this);
            this.mediaPlayer.setOnVideoSizeChangedListener(this);
            Method method = MediaPlayer.class.getDeclaredMethod("setDataSource", String.class, Map.class);
            if (this.dataSourceObjects.length > 2) {
                method.invoke(this.mediaPlayer, this.currentDataSource.toString(), this.dataSourceObjects[2]);
            } else {
                method.invoke(this.mediaPlayer, this.currentDataSource.toString(), null);
            }
            this.mediaPlayer.prepareAsync();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // cn.jzvd.JZMediaInterface
    public void pause() {
        this.mediaPlayer.pause();
    }

    @Override // cn.jzvd.JZMediaInterface
    public boolean isPlaying() {
        return this.mediaPlayer.isPlaying();
    }

    @Override // cn.jzvd.JZMediaInterface
    public void seekTo(long time) {
        try {
            this.mediaPlayer.seekTo((int) time);
        } catch (IllegalStateException e) {
            e.printStackTrace();
        }
    }

    @Override // cn.jzvd.JZMediaInterface
    public void release() {
        if (this.mediaPlayer != null) {
            this.mediaPlayer.release();
        }
    }

    @Override // cn.jzvd.JZMediaInterface
    public long getCurrentPosition() {
        if (this.mediaPlayer != null) {
            return this.mediaPlayer.getCurrentPosition();
        }
        return 0L;
    }

    @Override // cn.jzvd.JZMediaInterface
    public long getDuration() {
        if (this.mediaPlayer != null) {
            return this.mediaPlayer.getDuration();
        }
        return 0L;
    }

    @Override // cn.jzvd.JZMediaInterface
    public void setSurface(Surface surface) {
        this.mediaPlayer.setSurface(surface);
    }

    @Override // cn.jzvd.JZMediaInterface
    public void setVolume(float leftVolume, float rightVolume) {
        this.mediaPlayer.setVolume(leftVolume, rightVolume);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        mediaPlayer.start();
        if (this.currentDataSource.toString().toLowerCase().contains("mp3") || this.currentDataSource.toString().toLowerCase().contains("wav")) {
            JZMediaManager.instance().mainThreadHandler.post(new RunnableC04031());
        }
    }

    /* JADX INFO: renamed from: cn.jzvd.JZMediaSystem$1 */
    class RunnableC04031 implements Runnable {
        RunnableC04031() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JZVideoPlayerManager.getCurrentJzvd() != null) {
                JZVideoPlayerManager.getCurrentJzvd().onPrepared();
            }
        }
    }

    /* JADX INFO: renamed from: cn.jzvd.JZMediaSystem$2 */
    class RunnableC04042 implements Runnable {
        RunnableC04042() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JZVideoPlayerManager.getCurrentJzvd() != null) {
                JZVideoPlayerManager.getCurrentJzvd().onAutoCompletion();
            }
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        JZMediaManager.instance().mainThreadHandler.post(new RunnableC04042());
    }

    /* JADX INFO: renamed from: cn.jzvd.JZMediaSystem$3 */
    class RunnableC04053 implements Runnable {
        final /* synthetic */ int val$percent;

        RunnableC04053(int i) {
            this.val$percent = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JZVideoPlayerManager.getCurrentJzvd() != null) {
                JZVideoPlayerManager.getCurrentJzvd().setBufferProgress(this.val$percent);
            }
        }
    }

    @Override // android.media.MediaPlayer.OnBufferingUpdateListener
    public void onBufferingUpdate(MediaPlayer mediaPlayer, int percent) {
        JZMediaManager.instance().mainThreadHandler.post(new RunnableC04053(percent));
    }

    /* JADX INFO: renamed from: cn.jzvd.JZMediaSystem$4 */
    class RunnableC04064 implements Runnable {
        RunnableC04064() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JZVideoPlayerManager.getCurrentJzvd() != null) {
                JZVideoPlayerManager.getCurrentJzvd().onSeekComplete();
            }
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public void onSeekComplete(MediaPlayer mediaPlayer) {
        JZMediaManager.instance().mainThreadHandler.post(new RunnableC04064());
    }

    /* JADX INFO: renamed from: cn.jzvd.JZMediaSystem$5 */
    class RunnableC04075 implements Runnable {
        final /* synthetic */ int val$extra;
        final /* synthetic */ int val$what;

        RunnableC04075(int i, int i2) {
            this.val$what = i;
            this.val$extra = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JZVideoPlayerManager.getCurrentJzvd() != null) {
                JZVideoPlayerManager.getCurrentJzvd().onError(this.val$what, this.val$extra);
            }
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int what, int extra) {
        JZMediaManager.instance().mainThreadHandler.post(new RunnableC04075(what, extra));
        return true;
    }

    /* JADX INFO: renamed from: cn.jzvd.JZMediaSystem$6 */
    class RunnableC04086 implements Runnable {
        final /* synthetic */ int val$extra;
        final /* synthetic */ int val$what;

        RunnableC04086(int i, int i2) {
            this.val$what = i;
            this.val$extra = i2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JZVideoPlayerManager.getCurrentJzvd() != null) {
                if (this.val$what == 3) {
                    if (JZVideoPlayerManager.getCurrentJzvd().currentState == 1 || JZVideoPlayerManager.getCurrentJzvd().currentState == 2) {
                        JZVideoPlayerManager.getCurrentJzvd().onPrepared();
                        return;
                    }
                    return;
                }
                JZVideoPlayerManager.getCurrentJzvd().onInfo(this.val$what, this.val$extra);
            }
        }
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public boolean onInfo(MediaPlayer mediaPlayer, int what, int extra) {
        JZMediaManager.instance().mainThreadHandler.post(new RunnableC04086(what, extra));
        return false;
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public void onVideoSizeChanged(MediaPlayer mediaPlayer, int width, int height) {
        JZMediaManager.instance().currentVideoWidth = width;
        JZMediaManager.instance().currentVideoHeight = height;
        JZMediaManager.instance().mainThreadHandler.post(new RunnableC04097());
    }

    /* JADX INFO: renamed from: cn.jzvd.JZMediaSystem$7 */
    class RunnableC04097 implements Runnable {
        RunnableC04097() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (JZVideoPlayerManager.getCurrentJzvd() != null) {
                JZVideoPlayerManager.getCurrentJzvd().onVideoSizeChanged();
            }
        }
    }
}
