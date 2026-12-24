package tv.danmaku.ijk.media.player.misc;

import android.annotation.TargetApi;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes45.dex */
public class IjkMediaFormat implements IMediaFormat {
    public static final String CODEC_NAME_H264 = "h264";
    public static final String KEY_IJK_BIT_RATE_UI = "ijk-bit-rate-ui";
    public static final String KEY_IJK_CHANNEL_UI = "ijk-channel-ui";
    public static final String KEY_IJK_CODEC_LONG_NAME_UI = "ijk-codec-long-name-ui";
    public static final String KEY_IJK_CODEC_NAME_UI = "ijk-codec-name-ui";
    public static final String KEY_IJK_CODEC_PIXEL_FORMAT_UI = "ijk-pixel-format-ui";
    public static final String KEY_IJK_CODEC_PROFILE_LEVEL_UI = "ijk-profile-level-ui";
    public static final String KEY_IJK_FRAME_RATE_UI = "ijk-frame-rate-ui";
    public static final String KEY_IJK_RESOLUTION_UI = "ijk-resolution-ui";
    public static final String KEY_IJK_SAMPLE_RATE_UI = "ijk-sample-rate-ui";
    private static final Map<String, Formatter> sFormatterMap = new HashMap();
    public final IjkMediaMeta.IjkStreamMeta mMediaFormat;

    public IjkMediaFormat(IjkMediaMeta.IjkStreamMeta streamMeta) {
        sFormatterMap.put("ijk-codec-long-name-ui", new C18451());
        sFormatterMap.put("ijk-codec-name-ui", new C18462());
        sFormatterMap.put("ijk-bit-rate-ui", new C18473());
        sFormatterMap.put("ijk-profile-level-ui", new C18484());
        sFormatterMap.put("ijk-pixel-format-ui", new C18495());
        sFormatterMap.put("ijk-resolution-ui", new C18506());
        sFormatterMap.put("ijk-frame-rate-ui", new C18517());
        sFormatterMap.put("ijk-sample-rate-ui", new C18528());
        sFormatterMap.put("ijk-channel-ui", new C18539());
        this.mMediaFormat = streamMeta;
    }

    @Override // tv.danmaku.ijk.media.player.misc.IMediaFormat
    @TargetApi(16)
    public int getInteger(String name) {
        if (this.mMediaFormat == null) {
            return 0;
        }
        return this.mMediaFormat.getInt(name);
    }

    @Override // tv.danmaku.ijk.media.player.misc.IMediaFormat
    public String getString(String name) {
        if (this.mMediaFormat == null) {
            return null;
        }
        if (sFormatterMap.containsKey(name)) {
            Formatter formatter = sFormatterMap.get(name);
            return formatter.format(this);
        }
        return this.mMediaFormat.getString(name);
    }

    private static abstract class Formatter {
        protected abstract String doFormat(IjkMediaFormat ijkMediaFormat);

        private Formatter() {
        }

        /* synthetic */ Formatter(C18451 x0) {
            this();
        }

        public String format(IjkMediaFormat mediaFormat) {
            String value = doFormat(mediaFormat);
            if (TextUtils.isEmpty(value)) {
                return getDefaultString();
            }
            return value;
        }

        protected String getDefaultString() {
            return "N/A";
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.misc.IjkMediaFormat$1 */
    class C18451 extends Formatter {
        C18451() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.misc.IjkMediaFormat.Formatter
        public String doFormat(IjkMediaFormat mediaFormat) {
            return IjkMediaFormat.this.mMediaFormat.getString("codec_long_name");
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.misc.IjkMediaFormat$2 */
    class C18462 extends Formatter {
        C18462() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.misc.IjkMediaFormat.Formatter
        public String doFormat(IjkMediaFormat mediaFormat) {
            return IjkMediaFormat.this.mMediaFormat.getString("codec_name");
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.misc.IjkMediaFormat$3 */
    class C18473 extends Formatter {
        C18473() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.misc.IjkMediaFormat.Formatter
        protected String doFormat(IjkMediaFormat mediaFormat) {
            int bitRate = mediaFormat.getInteger("bitrate");
            if (bitRate <= 0) {
                return null;
            }
            return bitRate < 1000 ? String.format(Locale.US, "%d bit/s", Integer.valueOf(bitRate)) : String.format(Locale.US, "%d kb/s", Integer.valueOf(bitRate / 1000));
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.misc.IjkMediaFormat$4 */
    class C18484 extends Formatter {
        C18484() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.misc.IjkMediaFormat.Formatter
        protected String doFormat(IjkMediaFormat mediaFormat) {
            String profile;
            int profileIndex = mediaFormat.getInteger("codec_profile_id");
            switch (profileIndex) {
                case 44:
                    profile = "CAVLC 4:4:4";
                    break;
                case 66:
                    profile = "Baseline";
                    break;
                case 77:
                    profile = "Main";
                    break;
                case 88:
                    profile = "Extended";
                    break;
                case 100:
                    profile = "High";
                    break;
                case 110:
                    profile = "High 10";
                    break;
                case 122:
                    profile = "High 4:2:2";
                    break;
                case 144:
                    profile = "High 4:4:4";
                    break;
                case 244:
                    profile = "High 4:4:4 Predictive";
                    break;
                case 578:
                    profile = "Constrained Baseline";
                    break;
                case 2158:
                    profile = "High 10 Intra";
                    break;
                case 2170:
                    profile = "High 4:2:2 Intra";
                    break;
                case 2292:
                    profile = "High 4:4:4 Intra";
                    break;
                default:
                    return null;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(profile);
            String codecName = mediaFormat.getString("codec_name");
            if (!TextUtils.isEmpty(codecName) && codecName.equalsIgnoreCase("h264")) {
                int level = mediaFormat.getInteger("codec_level");
                if (level < 10) {
                    return sb.toString();
                }
                sb.append(" Profile Level ");
                sb.append((level / 10) % 10);
                if (level % 10 != 0) {
                    sb.append(".");
                    sb.append(level % 10);
                }
            }
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.misc.IjkMediaFormat$5 */
    class C18495 extends Formatter {
        C18495() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.misc.IjkMediaFormat.Formatter
        protected String doFormat(IjkMediaFormat mediaFormat) {
            return mediaFormat.getString("codec_pixel_format");
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.misc.IjkMediaFormat$6 */
    class C18506 extends Formatter {
        C18506() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.misc.IjkMediaFormat.Formatter
        protected String doFormat(IjkMediaFormat mediaFormat) {
            int width = mediaFormat.getInteger("width");
            int height = mediaFormat.getInteger("height");
            int sarNum = mediaFormat.getInteger("sar_num");
            int sarDen = mediaFormat.getInteger("sar_den");
            if (width <= 0 || height <= 0) {
                return null;
            }
            return (sarNum <= 0 || sarDen <= 0) ? String.format(Locale.US, "%d x %d", Integer.valueOf(width), Integer.valueOf(height)) : String.format(Locale.US, "%d x %d [SAR %d:%d]", Integer.valueOf(width), Integer.valueOf(height), Integer.valueOf(sarNum), Integer.valueOf(sarDen));
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.misc.IjkMediaFormat$7 */
    class C18517 extends Formatter {
        C18517() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.misc.IjkMediaFormat.Formatter
        protected String doFormat(IjkMediaFormat mediaFormat) {
            int fpsNum = mediaFormat.getInteger("fps_num");
            int fpsDen = mediaFormat.getInteger("fps_den");
            if (fpsNum <= 0 || fpsDen <= 0) {
                return null;
            }
            return String.valueOf(fpsNum / fpsDen);
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.misc.IjkMediaFormat$8 */
    class C18528 extends Formatter {
        C18528() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.misc.IjkMediaFormat.Formatter
        protected String doFormat(IjkMediaFormat mediaFormat) {
            int sampleRate = mediaFormat.getInteger("sample_rate");
            if (sampleRate <= 0) {
                return null;
            }
            return String.format(Locale.US, "%d Hz", Integer.valueOf(sampleRate));
        }
    }

    /* JADX INFO: renamed from: tv.danmaku.ijk.media.player.misc.IjkMediaFormat$9 */
    class C18539 extends Formatter {
        C18539() {
            super(null);
        }

        @Override // tv.danmaku.ijk.media.player.misc.IjkMediaFormat.Formatter
        protected String doFormat(IjkMediaFormat mediaFormat) {
            int channelLayout = mediaFormat.getInteger("channel_layout");
            if (channelLayout <= 0) {
                return null;
            }
            if (channelLayout == 4) {
                return "mono";
            }
            return ((long) channelLayout) == 3 ? "stereo" : String.format(Locale.US, "%x", Integer.valueOf(channelLayout));
        }
    }
}
