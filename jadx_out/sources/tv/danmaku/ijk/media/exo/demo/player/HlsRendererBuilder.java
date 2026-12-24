package tv.danmaku.ijk.media.exo.demo.player;

import android.content.Context;
import android.os.Handler;
import com.google.android.exoplayer.DefaultLoadControl;
import com.google.android.exoplayer.LoadControl;
import com.google.android.exoplayer.MediaCodecAudioTrackRenderer;
import com.google.android.exoplayer.MediaCodecSelector;
import com.google.android.exoplayer.MediaCodecVideoTrackRenderer;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.TrackRenderer;
import com.google.android.exoplayer.audio.AudioCapabilities;
import com.google.android.exoplayer.drm.DrmSessionManager;
import com.google.android.exoplayer.hls.DefaultHlsTrackSelector;
import com.google.android.exoplayer.hls.HlsChunkSource;
import com.google.android.exoplayer.hls.HlsMasterPlaylist;
import com.google.android.exoplayer.hls.HlsPlaylist;
import com.google.android.exoplayer.hls.HlsPlaylistParser;
import com.google.android.exoplayer.hls.HlsSampleSource;
import com.google.android.exoplayer.hls.PtsTimestampAdjusterProvider;
import com.google.android.exoplayer.metadata.MetadataTrackRenderer;
import com.google.android.exoplayer.metadata.id3.Id3Frame;
import com.google.android.exoplayer.metadata.id3.Id3Parser;
import com.google.android.exoplayer.text.SubtitleParser;
import com.google.android.exoplayer.text.TextTrackRenderer;
import com.google.android.exoplayer.text.eia608.Eia608TrackRenderer;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DefaultAllocator;
import com.google.android.exoplayer.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer.upstream.DefaultUriDataSource;
import com.google.android.exoplayer.util.ManifestFetcher;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes48.dex */
public class HlsRendererBuilder implements DemoPlayer.RendererBuilder {
    private static final int AUDIO_BUFFER_SEGMENTS = 54;
    private static final int BUFFER_SEGMENT_SIZE = 65536;
    private static final int MAIN_BUFFER_SEGMENTS = 254;
    private static final int TEXT_BUFFER_SEGMENTS = 2;
    private final Context context;
    private AsyncRendererBuilder currentAsyncBuilder;
    private final String url;
    private final String userAgent;

    public HlsRendererBuilder(Context context, String userAgent, String url) {
        this.context = context;
        this.userAgent = userAgent;
        this.url = url;
    }

    @Override // tv.danmaku.ijk.media.exo.demo.player.DemoPlayer.RendererBuilder
    public void buildRenderers(DemoPlayer player) {
        this.currentAsyncBuilder = new AsyncRendererBuilder(this.context, this.userAgent, this.url, player);
        this.currentAsyncBuilder.init();
    }

    @Override // tv.danmaku.ijk.media.exo.demo.player.DemoPlayer.RendererBuilder
    public void cancel() {
        if (this.currentAsyncBuilder != null) {
            this.currentAsyncBuilder.cancel();
            this.currentAsyncBuilder = null;
        }
    }

    private static final class AsyncRendererBuilder implements ManifestFetcher.ManifestCallback<HlsPlaylist> {
        private boolean canceled;
        private final Context context;
        private final DemoPlayer player;
        private final ManifestFetcher<HlsPlaylist> playlistFetcher;
        private final String userAgent;

        public AsyncRendererBuilder(Context context, String userAgent, String url, DemoPlayer player) {
            this.context = context;
            this.userAgent = userAgent;
            this.player = player;
            HlsPlaylistParser parser = new HlsPlaylistParser();
            this.playlistFetcher = new ManifestFetcher<>(url, new DefaultUriDataSource(context, userAgent), parser);
        }

        public void init() {
            this.playlistFetcher.singleLoad(this.player.getMainHandler().getLooper(), this);
        }

        public void cancel() {
            this.canceled = true;
        }

        @Override // com.google.android.exoplayer.util.ManifestFetcher.ManifestCallback
        public void onSingleManifestError(IOException e) {
            if (!this.canceled) {
                this.player.onRenderersError(e);
            }
        }

        @Override // com.google.android.exoplayer.util.ManifestFetcher.ManifestCallback
        public void onSingleManifest(HlsPlaylist manifest) {
            MediaCodecAudioTrackRenderer audioRenderer;
            TrackRenderer textRenderer;
            if (!this.canceled) {
                Handler mainHandler = this.player.getMainHandler();
                LoadControl loadControl = new DefaultLoadControl(new DefaultAllocator(65536));
                DefaultBandwidthMeter bandwidthMeter = new DefaultBandwidthMeter();
                PtsTimestampAdjusterProvider timestampAdjusterProvider = new PtsTimestampAdjusterProvider();
                boolean haveSubtitles = false;
                boolean haveAudios = false;
                if (manifest instanceof HlsMasterPlaylist) {
                    HlsMasterPlaylist masterPlaylist = (HlsMasterPlaylist) manifest;
                    haveSubtitles = !masterPlaylist.subtitles.isEmpty();
                    haveAudios = !masterPlaylist.audios.isEmpty();
                }
                DataSource dataSource = new DefaultUriDataSource(this.context, bandwidthMeter, this.userAgent);
                HlsChunkSource chunkSource = new HlsChunkSource(true, dataSource, manifest, DefaultHlsTrackSelector.newDefaultInstance(this.context), bandwidthMeter, timestampAdjusterProvider);
                HlsSampleSource sampleSource = new HlsSampleSource(chunkSource, loadControl, 16646144, mainHandler, this.player, 0);
                MediaCodecVideoTrackRenderer videoRenderer = new MediaCodecVideoTrackRenderer(this.context, sampleSource, MediaCodecSelector.DEFAULT, 1, 5000L, mainHandler, this.player, 50);
                MetadataTrackRenderer<List<Id3Frame>> id3Renderer = new MetadataTrackRenderer<>(sampleSource, new Id3Parser(), this.player, mainHandler.getLooper());
                if (haveAudios) {
                    DataSource audioDataSource = new DefaultUriDataSource(this.context, bandwidthMeter, this.userAgent);
                    HlsChunkSource audioChunkSource = new HlsChunkSource(false, audioDataSource, manifest, DefaultHlsTrackSelector.newAudioInstance(), bandwidthMeter, timestampAdjusterProvider);
                    HlsSampleSource audioSampleSource = new HlsSampleSource(audioChunkSource, loadControl, 3538944, mainHandler, this.player, 1);
                    audioRenderer = new MediaCodecAudioTrackRenderer(new SampleSource[]{sampleSource, audioSampleSource}, MediaCodecSelector.DEFAULT, (DrmSessionManager) null, true, this.player.getMainHandler(), (MediaCodecAudioTrackRenderer.EventListener) this.player, AudioCapabilities.getCapabilities(this.context), 3);
                } else {
                    audioRenderer = new MediaCodecAudioTrackRenderer((SampleSource) sampleSource, MediaCodecSelector.DEFAULT, (DrmSessionManager) null, true, this.player.getMainHandler(), (MediaCodecAudioTrackRenderer.EventListener) this.player, AudioCapabilities.getCapabilities(this.context), 3);
                }
                if (haveSubtitles) {
                    DataSource textDataSource = new DefaultUriDataSource(this.context, bandwidthMeter, this.userAgent);
                    HlsChunkSource textChunkSource = new HlsChunkSource(false, textDataSource, manifest, DefaultHlsTrackSelector.newSubtitleInstance(), bandwidthMeter, timestampAdjusterProvider);
                    HlsSampleSource textSampleSource = new HlsSampleSource(textChunkSource, loadControl, 131072, mainHandler, this.player, 2);
                    textRenderer = new TextTrackRenderer(textSampleSource, this.player, mainHandler.getLooper(), new SubtitleParser[0]);
                } else {
                    textRenderer = new Eia608TrackRenderer(sampleSource, this.player, mainHandler.getLooper());
                }
                TrackRenderer[] renderers = {videoRenderer, audioRenderer, textRenderer, id3Renderer};
                this.player.onRenderers(renderers, bandwidthMeter);
            }
        }
    }
}
