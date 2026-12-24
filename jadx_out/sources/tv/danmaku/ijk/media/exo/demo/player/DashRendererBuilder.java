package tv.danmaku.ijk.media.exo.demo.player;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.google.android.exoplayer.DefaultLoadControl;
import com.google.android.exoplayer.LoadControl;
import com.google.android.exoplayer.MediaCodecAudioTrackRenderer;
import com.google.android.exoplayer.MediaCodecSelector;
import com.google.android.exoplayer.MediaCodecVideoTrackRenderer;
import com.google.android.exoplayer.SampleSource;
import com.google.android.exoplayer.TrackRenderer;
import com.google.android.exoplayer.audio.AudioCapabilities;
import com.google.android.exoplayer.chunk.ChunkSampleSource;
import com.google.android.exoplayer.chunk.ChunkSource;
import com.google.android.exoplayer.chunk.FormatEvaluator;
import com.google.android.exoplayer.dash.DashChunkSource;
import com.google.android.exoplayer.dash.DefaultDashTrackSelector;
import com.google.android.exoplayer.dash.mpd.AdaptationSet;
import com.google.android.exoplayer.dash.mpd.MediaPresentationDescription;
import com.google.android.exoplayer.dash.mpd.MediaPresentationDescriptionParser;
import com.google.android.exoplayer.dash.mpd.Period;
import com.google.android.exoplayer.dash.mpd.UtcTimingElement;
import com.google.android.exoplayer.dash.mpd.UtcTimingElementResolver;
import com.google.android.exoplayer.drm.DrmSessionManager;
import com.google.android.exoplayer.drm.FrameworkMediaCrypto;
import com.google.android.exoplayer.drm.MediaDrmCallback;
import com.google.android.exoplayer.drm.StreamingDrmSessionManager;
import com.google.android.exoplayer.drm.UnsupportedDrmException;
import com.google.android.exoplayer.text.SubtitleParser;
import com.google.android.exoplayer.text.TextTrackRenderer;
import com.google.android.exoplayer.upstream.DataSource;
import com.google.android.exoplayer.upstream.DefaultAllocator;
import com.google.android.exoplayer.upstream.DefaultBandwidthMeter;
import com.google.android.exoplayer.upstream.DefaultUriDataSource;
import com.google.android.exoplayer.upstream.UriDataSource;
import com.google.android.exoplayer.util.ManifestFetcher;
import com.google.android.exoplayer.util.Util;
import java.io.IOException;

/* JADX INFO: loaded from: classes48.dex */
public class DashRendererBuilder implements DemoPlayer.RendererBuilder {
    private static final int AUDIO_BUFFER_SEGMENTS = 54;
    private static final int BUFFER_SEGMENT_SIZE = 65536;
    private static final int LIVE_EDGE_LATENCY_MS = 30000;
    private static final int SECURITY_LEVEL_1 = 1;
    private static final int SECURITY_LEVEL_3 = 3;
    private static final int SECURITY_LEVEL_UNKNOWN = -1;
    private static final String TAG = "DashRendererBuilder";
    private static final int TEXT_BUFFER_SEGMENTS = 2;
    private static final int VIDEO_BUFFER_SEGMENTS = 200;
    private final Context context;
    private AsyncRendererBuilder currentAsyncBuilder;
    private final MediaDrmCallback drmCallback;
    private final String url;
    private final String userAgent;

    public DashRendererBuilder(Context context, String userAgent, String url, MediaDrmCallback drmCallback) {
        this.context = context;
        this.userAgent = userAgent;
        this.url = url;
        this.drmCallback = drmCallback;
    }

    @Override // tv.danmaku.ijk.media.exo.demo.player.DemoPlayer.RendererBuilder
    public void buildRenderers(DemoPlayer player) {
        this.currentAsyncBuilder = new AsyncRendererBuilder(this.context, this.userAgent, this.url, this.drmCallback, player);
        this.currentAsyncBuilder.init();
    }

    @Override // tv.danmaku.ijk.media.exo.demo.player.DemoPlayer.RendererBuilder
    public void cancel() {
        if (this.currentAsyncBuilder != null) {
            this.currentAsyncBuilder.cancel();
            this.currentAsyncBuilder = null;
        }
    }

    private static final class AsyncRendererBuilder implements ManifestFetcher.ManifestCallback<MediaPresentationDescription>, UtcTimingElementResolver.UtcTimingCallback {
        private boolean canceled;
        private final Context context;
        private final MediaDrmCallback drmCallback;
        private long elapsedRealtimeOffset;
        private MediaPresentationDescription manifest;
        private final UriDataSource manifestDataSource;
        private final ManifestFetcher<MediaPresentationDescription> manifestFetcher;
        private final DemoPlayer player;
        private final String userAgent;

        public AsyncRendererBuilder(Context context, String userAgent, String url, MediaDrmCallback drmCallback, DemoPlayer player) {
            this.context = context;
            this.userAgent = userAgent;
            this.drmCallback = drmCallback;
            this.player = player;
            MediaPresentationDescriptionParser parser = new MediaPresentationDescriptionParser();
            this.manifestDataSource = new DefaultUriDataSource(context, userAgent);
            this.manifestFetcher = new ManifestFetcher<>(url, this.manifestDataSource, parser);
        }

        public void init() {
            this.manifestFetcher.singleLoad(this.player.getMainHandler().getLooper(), this);
        }

        public void cancel() {
            this.canceled = true;
        }

        @Override // com.google.android.exoplayer.util.ManifestFetcher.ManifestCallback
        public void onSingleManifest(MediaPresentationDescription manifest) {
            if (!this.canceled) {
                this.manifest = manifest;
                if (manifest.dynamic && manifest.utcTiming != null) {
                    UtcTimingElementResolver.resolveTimingElement(this.manifestDataSource, manifest.utcTiming, this.manifestFetcher.getManifestLoadCompleteTimestamp(), this);
                } else {
                    buildRenderers();
                }
            }
        }

        @Override // com.google.android.exoplayer.util.ManifestFetcher.ManifestCallback
        public void onSingleManifestError(IOException e) {
            if (!this.canceled) {
                this.player.onRenderersError(e);
            }
        }

        @Override // com.google.android.exoplayer.dash.mpd.UtcTimingElementResolver.UtcTimingCallback
        public void onTimestampResolved(UtcTimingElement utcTiming, long elapsedRealtimeOffset) {
            if (!this.canceled) {
                this.elapsedRealtimeOffset = elapsedRealtimeOffset;
                buildRenderers();
            }
        }

        @Override // com.google.android.exoplayer.dash.mpd.UtcTimingElementResolver.UtcTimingCallback
        public void onTimestampError(UtcTimingElement utcTiming, IOException e) {
            if (!this.canceled) {
                Log.e("DashRendererBuilder", "Failed to resolve UtcTiming element [" + utcTiming + "]", e);
                buildRenderers();
            }
        }

        private void buildRenderers() {
            Period period = this.manifest.getPeriod(0);
            Handler mainHandler = this.player.getMainHandler();
            LoadControl loadControl = new DefaultLoadControl(new DefaultAllocator(65536));
            DefaultBandwidthMeter bandwidthMeter = new DefaultBandwidthMeter(mainHandler, this.player);
            boolean hasContentProtection = false;
            for (int i = 0; i < period.adaptationSets.size(); i++) {
                AdaptationSet adaptationSet = period.adaptationSets.get(i);
                if (adaptationSet.type != -1) {
                    hasContentProtection |= adaptationSet.hasContentProtection();
                }
            }
            boolean filterHdContent = false;
            StreamingDrmSessionManager<FrameworkMediaCrypto> drmSessionManager = null;
            if (hasContentProtection) {
                if (Util.SDK_INT < 18) {
                    this.player.onRenderersError(new UnsupportedDrmException(1));
                    return;
                }
                try {
                    drmSessionManager = StreamingDrmSessionManager.newWidevineInstance(this.player.getPlaybackLooper(), this.drmCallback, null, this.player.getMainHandler(), this.player);
                    filterHdContent = getWidevineSecurityLevel(drmSessionManager) != 1;
                } catch (UnsupportedDrmException e) {
                    this.player.onRenderersError(e);
                    return;
                }
            }
            DataSource videoDataSource = new DefaultUriDataSource(this.context, bandwidthMeter, this.userAgent);
            ChunkSource videoChunkSource = new DashChunkSource(this.manifestFetcher, DefaultDashTrackSelector.newVideoInstance(this.context, true, filterHdContent), videoDataSource, new FormatEvaluator.AdaptiveEvaluator(bandwidthMeter), 30000L, this.elapsedRealtimeOffset, mainHandler, this.player, 0);
            ChunkSampleSource videoSampleSource = new ChunkSampleSource(videoChunkSource, loadControl, 13107200, mainHandler, this.player, 0);
            TrackRenderer videoRenderer = new MediaCodecVideoTrackRenderer(this.context, videoSampleSource, MediaCodecSelector.DEFAULT, 1, 5000L, drmSessionManager, true, mainHandler, this.player, 50);
            DataSource audioDataSource = new DefaultUriDataSource(this.context, bandwidthMeter, this.userAgent);
            ChunkSource audioChunkSource = new DashChunkSource(this.manifestFetcher, DefaultDashTrackSelector.newAudioInstance(), audioDataSource, null, 30000L, this.elapsedRealtimeOffset, mainHandler, this.player, 1);
            ChunkSampleSource audioSampleSource = new ChunkSampleSource(audioChunkSource, loadControl, 3538944, mainHandler, this.player, 1);
            TrackRenderer audioRenderer = new MediaCodecAudioTrackRenderer((SampleSource) audioSampleSource, MediaCodecSelector.DEFAULT, (DrmSessionManager) drmSessionManager, true, mainHandler, (MediaCodecAudioTrackRenderer.EventListener) this.player, AudioCapabilities.getCapabilities(this.context), 3);
            DataSource textDataSource = new DefaultUriDataSource(this.context, bandwidthMeter, this.userAgent);
            ChunkSource textChunkSource = new DashChunkSource(this.manifestFetcher, DefaultDashTrackSelector.newTextInstance(), textDataSource, null, 30000L, this.elapsedRealtimeOffset, mainHandler, this.player, 2);
            ChunkSampleSource textSampleSource = new ChunkSampleSource(textChunkSource, loadControl, 131072, mainHandler, this.player, 2);
            TrackRenderer textRenderer = new TextTrackRenderer(textSampleSource, this.player, mainHandler.getLooper(), new SubtitleParser[0]);
            TrackRenderer[] renderers = new TrackRenderer[4];
            renderers[0] = videoRenderer;
            renderers[1] = audioRenderer;
            renderers[2] = textRenderer;
            this.player.onRenderers(renderers, bandwidthMeter);
        }

        private static int getWidevineSecurityLevel(StreamingDrmSessionManager sessionManager) {
            String securityLevelProperty = sessionManager.getPropertyString("securityLevel");
            if (securityLevelProperty.equals("L1")) {
                return 1;
            }
            return securityLevelProperty.equals("L3") ? 3 : -1;
        }
    }
}
