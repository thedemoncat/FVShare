package com.p004ny.ijk.upplayer.media;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import android.view.View;
import android.widget.TableLayout;
import com.p004ny.ijk.upplayer.C1437R;
import java.util.Locale;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import tv.danmaku.ijk.media.player.MediaPlayerProxy;

/* JADX INFO: loaded from: classes39.dex */
public class InfoHudViewHolder {
    private static final int MSG_UPDATE_HUD = 1;
    private IMediaPlayer mMediaPlayer;
    private TableLayoutBinder mTableLayoutBinder;
    private SparseArray<View> mRowMap = new SparseArray<>();
    private long mLoadCost = 0;
    private long mSeekCost = 0;
    private Handler mHandler = new HandlerC14471();

    public InfoHudViewHolder(Context context, TableLayout tableLayout) {
        this.mTableLayoutBinder = new TableLayoutBinder(context, tableLayout);
    }

    private void appendSection(int nameId) {
        this.mTableLayoutBinder.appendSection(nameId);
    }

    private void appendRow(int nameId) {
        View rowView = this.mTableLayoutBinder.appendRow2(nameId, (String) null);
        this.mRowMap.put(nameId, rowView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRowValue(int id, String value) {
        View rowView = this.mRowMap.get(id);
        if (rowView == null) {
            this.mRowMap.put(id, this.mTableLayoutBinder.appendRow2(id, value));
        } else {
            this.mTableLayoutBinder.setValueText(rowView, value);
        }
    }

    public void setMediaPlayer(IMediaPlayer mp) {
        this.mMediaPlayer = mp;
        if (this.mMediaPlayer != null) {
            this.mHandler.sendEmptyMessageDelayed(1, 500L);
        } else {
            this.mHandler.removeMessages(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatedDurationMilli(long duration) {
        return duration >= 1000 ? String.format(Locale.US, "%.2f sec", Float.valueOf(duration / 1000.0f)) : String.format(Locale.US, "%d msec", Long.valueOf(duration));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatedSpeed(long bytes, long elapsed_milli) {
        if (elapsed_milli <= 0 || bytes <= 0) {
            return "0 B/s";
        }
        float bytes_per_sec = (bytes * 1000.0f) / elapsed_milli;
        if (bytes_per_sec >= 1000000.0f) {
            return String.format(Locale.US, "%.2f MB/s", Float.valueOf((bytes_per_sec / 1000.0f) / 1000.0f));
        }
        return bytes_per_sec >= 1000.0f ? String.format(Locale.US, "%.1f KB/s", Float.valueOf(bytes_per_sec / 1000.0f)) : String.format(Locale.US, "%d B/s", Long.valueOf((long) bytes_per_sec));
    }

    public void updateLoadCost(long time) {
        this.mLoadCost = time;
    }

    public void updateSeekCost(long time) {
        this.mSeekCost = time;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String formatedSize(long bytes) {
        if (bytes >= 100000) {
            return String.format(Locale.US, "%.2f MB", Float.valueOf((bytes / 1000.0f) / 1000.0f));
        }
        return bytes >= 100 ? String.format(Locale.US, "%.1f KB", Float.valueOf(bytes / 1000.0f)) : String.format(Locale.US, "%d B", Long.valueOf(bytes));
    }

    /* JADX INFO: renamed from: com.ny.ijk.upplayer.media.InfoHudViewHolder$1 */
    class HandlerC14471 extends Handler {
        HandlerC14471() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    InfoHudViewHolder infoHudViewHolder = InfoHudViewHolder.this;
                    IjkMediaPlayer mp = null;
                    if (InfoHudViewHolder.this.mMediaPlayer != null) {
                        if (InfoHudViewHolder.this.mMediaPlayer instanceof IjkMediaPlayer) {
                            mp = (IjkMediaPlayer) InfoHudViewHolder.this.mMediaPlayer;
                        } else if (InfoHudViewHolder.this.mMediaPlayer instanceof MediaPlayerProxy) {
                            MediaPlayerProxy proxy = (MediaPlayerProxy) InfoHudViewHolder.this.mMediaPlayer;
                            IMediaPlayer internal = proxy.getInternalMediaPlayer();
                            if (internal != null && (internal instanceof IjkMediaPlayer)) {
                                mp = (IjkMediaPlayer) internal;
                            }
                        }
                        if (mp != null) {
                            int vdec = mp.getVideoDecoder();
                            switch (vdec) {
                                case 1:
                                    InfoHudViewHolder.this.setRowValue(C1437R.string.vdec, "avcodec");
                                    break;
                                case 2:
                                    InfoHudViewHolder.this.setRowValue(C1437R.string.vdec, "MediaCodec");
                                    break;
                                default:
                                    InfoHudViewHolder.this.setRowValue(C1437R.string.vdec, "");
                                    break;
                            }
                            float fpsOutput = mp.getVideoOutputFramesPerSecond();
                            float fpsDecode = mp.getVideoDecodeFramesPerSecond();
                            InfoHudViewHolder.this.setRowValue(C1437R.string.fps, String.format(Locale.US, "%.2f / %.2f", Float.valueOf(fpsDecode), Float.valueOf(fpsOutput)));
                            long videoCachedDuration = mp.getVideoCachedDuration();
                            long audioCachedDuration = mp.getAudioCachedDuration();
                            long videoCachedBytes = mp.getVideoCachedBytes();
                            long audioCachedBytes = mp.getAudioCachedBytes();
                            long tcpSpeed = mp.getTcpSpeed();
                            long bitRate = mp.getBitRate();
                            long seekLoadDuration = mp.getSeekLoadDuration();
                            InfoHudViewHolder.this.setRowValue(C1437R.string.v_cache, String.format(Locale.US, "%s, %s", InfoHudViewHolder.formatedDurationMilli(videoCachedDuration), InfoHudViewHolder.formatedSize(videoCachedBytes)));
                            InfoHudViewHolder.this.setRowValue(C1437R.string.a_cache, String.format(Locale.US, "%s, %s", InfoHudViewHolder.formatedDurationMilli(audioCachedDuration), InfoHudViewHolder.formatedSize(audioCachedBytes)));
                            InfoHudViewHolder.this.setRowValue(C1437R.string.load_cost, String.format(Locale.US, "%d ms", Long.valueOf(InfoHudViewHolder.this.mLoadCost)));
                            InfoHudViewHolder.this.setRowValue(C1437R.string.seek_cost, String.format(Locale.US, "%d ms", Long.valueOf(InfoHudViewHolder.this.mSeekCost)));
                            InfoHudViewHolder.this.setRowValue(C1437R.string.seek_load_cost, String.format(Locale.US, "%d ms", Long.valueOf(seekLoadDuration)));
                            InfoHudViewHolder.this.setRowValue(C1437R.string.tcp_speed, String.format(Locale.US, "%s", InfoHudViewHolder.formatedSpeed(tcpSpeed, 1000L)));
                            InfoHudViewHolder.this.setRowValue(C1437R.string.bit_rate, String.format(Locale.US, "%.2f kbs", Float.valueOf(bitRate / 1000.0f)));
                            InfoHudViewHolder.this.mHandler.removeMessages(1);
                            InfoHudViewHolder.this.mHandler.sendEmptyMessageDelayed(1, 500L);
                        }
                    }
                    break;
            }
        }
    }
}
