package com.google.android.exoplayer.hls;

import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.chunk.Format;
import com.google.android.exoplayer.upstream.UriLoadable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes44.dex */
public final class HlsPlaylistParser implements UriLoadable.Parser<HlsPlaylist> {
    private static final String AUDIO_TYPE = "AUDIO";
    private static final String BANDWIDTH_ATTR = "BANDWIDTH";
    private static final String BYTERANGE_TAG = "#EXT-X-BYTERANGE";
    private static final String CLOSED_CAPTIONS_TYPE = "CLOSED-CAPTIONS";
    private static final String CODECS_ATTR = "CODECS";
    private static final String DISCONTINUITY_SEQUENCE_TAG = "#EXT-X-DISCONTINUITY-SEQUENCE";
    private static final String DISCONTINUITY_TAG = "#EXT-X-DISCONTINUITY";
    private static final String ENDLIST_TAG = "#EXT-X-ENDLIST";
    private static final String INSTREAM_ID_ATTR = "INSTREAM-ID";
    private static final String IV_ATTR = "IV";
    private static final String KEY_TAG = "#EXT-X-KEY";
    private static final String LANGUAGE_ATTR = "LANGUAGE";
    private static final String MEDIA_DURATION_TAG = "#EXTINF";
    private static final String MEDIA_SEQUENCE_TAG = "#EXT-X-MEDIA-SEQUENCE";
    private static final String MEDIA_TAG = "#EXT-X-MEDIA";
    private static final String METHOD_AES128 = "AES-128";
    private static final String METHOD_ATTR = "METHOD";
    private static final String METHOD_NONE = "NONE";
    private static final String NAME_ATTR = "NAME";
    private static final String RESOLUTION_ATTR = "RESOLUTION";
    private static final String STREAM_INF_TAG = "#EXT-X-STREAM-INF";
    private static final String SUBTITLES_TYPE = "SUBTITLES";
    private static final String TARGET_DURATION_TAG = "#EXT-X-TARGETDURATION";
    private static final String TYPE_ATTR = "TYPE";
    private static final String URI_ATTR = "URI";
    private static final String VERSION_TAG = "#EXT-X-VERSION";
    private static final String VIDEO_TYPE = "VIDEO";
    private static final Pattern BANDWIDTH_ATTR_REGEX = Pattern.compile("BANDWIDTH=(\\d+)\\b");
    private static final Pattern CODECS_ATTR_REGEX = Pattern.compile("CODECS=\"(.+?)\"");
    private static final Pattern RESOLUTION_ATTR_REGEX = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    private static final Pattern MEDIA_DURATION_REGEX = Pattern.compile("#EXTINF:([\\d.]+)\\b");
    private static final Pattern MEDIA_SEQUENCE_REGEX = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    private static final Pattern TARGET_DURATION_REGEX = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    private static final Pattern VERSION_REGEX = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    private static final Pattern BYTERANGE_REGEX = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    private static final Pattern METHOD_ATTR_REGEX = Pattern.compile("METHOD=(NONE|AES-128)");
    private static final Pattern URI_ATTR_REGEX = Pattern.compile("URI=\"(.+?)\"");
    private static final Pattern IV_ATTR_REGEX = Pattern.compile("IV=([^,.*]+)");
    private static final Pattern TYPE_ATTR_REGEX = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    private static final Pattern LANGUAGE_ATTR_REGEX = Pattern.compile("LANGUAGE=\"(.+?)\"");
    private static final Pattern NAME_ATTR_REGEX = Pattern.compile("NAME=\"(.+?)\"");
    private static final Pattern INSTREAM_ID_ATTR_REGEX = Pattern.compile("INSTREAM-ID=\"(.+?)\"");

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.exoplayer.upstream.UriLoadable.Parser
    public HlsPlaylist parse(String connectionUrl, InputStream inputStream) throws IOException {
        HlsPlaylist masterPlaylist;
        BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream));
        Queue<String> extraLines = new LinkedList<>();
        while (true) {
            try {
                String line = reader.readLine();
                if (line != null) {
                    String line2 = line.trim();
                    if (!line2.isEmpty()) {
                        if (line2.startsWith("#EXT-X-STREAM-INF")) {
                            extraLines.add(line2);
                            masterPlaylist = parseMasterPlaylist(new LineIterator(extraLines, reader), connectionUrl);
                            reader.close();
                        } else if (line2.startsWith("#EXT-X-TARGETDURATION") || line2.startsWith("#EXT-X-MEDIA-SEQUENCE") || line2.startsWith("#EXTINF") || line2.startsWith("#EXT-X-KEY") || line2.startsWith("#EXT-X-BYTERANGE") || line2.equals("#EXT-X-DISCONTINUITY") || line2.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || line2.equals("#EXT-X-ENDLIST")) {
                            extraLines.add(line2);
                            masterPlaylist = parseMediaPlaylist(new LineIterator(extraLines, reader), connectionUrl);
                            reader.close();
                        } else {
                            extraLines.add(line2);
                        }
                        return masterPlaylist;
                    }
                } else {
                    reader.close();
                    throw new ParserException("Failed to parse the playlist, could not identify any tags.");
                }
            } catch (Throwable th) {
                reader.close();
                throw th;
            }
        }
    }

    private static HlsMasterPlaylist parseMasterPlaylist(LineIterator iterator, String baseUri) throws IOException {
        ArrayList<Variant> variants = new ArrayList<>();
        ArrayList<Variant> audios = new ArrayList<>();
        ArrayList<Variant> subtitles = new ArrayList<>();
        int bitrate = 0;
        String codecs = null;
        int width = -1;
        int height = -1;
        String muxedAudioLanguage = null;
        String muxedCaptionLanguage = null;
        boolean expectingStreamInfUrl = false;
        String name = null;
        while (iterator.hasNext()) {
            String line = iterator.next();
            if (line.startsWith("#EXT-X-MEDIA")) {
                String type = HlsParserUtil.parseStringAttr(line, TYPE_ATTR_REGEX, "TYPE");
                if ("CLOSED-CAPTIONS".equals(type)) {
                    String instreamId = HlsParserUtil.parseStringAttr(line, INSTREAM_ID_ATTR_REGEX, "INSTREAM-ID");
                    if ("CC1".equals(instreamId)) {
                        muxedCaptionLanguage = HlsParserUtil.parseOptionalStringAttr(line, LANGUAGE_ATTR_REGEX);
                    }
                } else if ("SUBTITLES".equals(type)) {
                    String subtitleName = HlsParserUtil.parseStringAttr(line, NAME_ATTR_REGEX, "NAME");
                    String uri = HlsParserUtil.parseStringAttr(line, URI_ATTR_REGEX, "URI");
                    Format format = new Format(subtitleName, "application/x-mpegURL", -1, -1, -1.0f, -1, -1, -1, HlsParserUtil.parseOptionalStringAttr(line, LANGUAGE_ATTR_REGEX), codecs);
                    subtitles.add(new Variant(uri, format));
                } else if ("AUDIO".equals(type)) {
                    String language = HlsParserUtil.parseOptionalStringAttr(line, LANGUAGE_ATTR_REGEX);
                    String uri2 = HlsParserUtil.parseOptionalStringAttr(line, URI_ATTR_REGEX);
                    if (uri2 != null) {
                        String audioName = HlsParserUtil.parseStringAttr(line, NAME_ATTR_REGEX, "NAME");
                        Format format2 = new Format(audioName, "application/x-mpegURL", -1, -1, -1.0f, -1, -1, -1, language, codecs);
                        audios.add(new Variant(uri2, format2));
                    } else {
                        muxedAudioLanguage = language;
                    }
                }
            } else if (line.startsWith("#EXT-X-STREAM-INF")) {
                bitrate = HlsParserUtil.parseIntAttr(line, BANDWIDTH_ATTR_REGEX, "BANDWIDTH");
                codecs = HlsParserUtil.parseOptionalStringAttr(line, CODECS_ATTR_REGEX);
                String name2 = HlsParserUtil.parseOptionalStringAttr(line, NAME_ATTR_REGEX);
                String resolutionString = HlsParserUtil.parseOptionalStringAttr(line, RESOLUTION_ATTR_REGEX);
                if (resolutionString != null) {
                    String[] widthAndHeight = resolutionString.split("x");
                    width = Integer.parseInt(widthAndHeight[0]);
                    if (width <= 0) {
                        width = -1;
                    }
                    height = Integer.parseInt(widthAndHeight[1]);
                    if (height <= 0) {
                        height = -1;
                    }
                } else {
                    width = -1;
                    height = -1;
                }
                expectingStreamInfUrl = true;
                name = name2;
            } else if (!line.startsWith("#") && expectingStreamInfUrl) {
                Format format3 = new Format(name == null ? Integer.toString(variants.size()) : name, "application/x-mpegURL", width, height, -1.0f, -1, -1, bitrate, null, codecs);
                variants.add(new Variant(line, format3));
                bitrate = 0;
                codecs = null;
                width = -1;
                height = -1;
                expectingStreamInfUrl = false;
                name = null;
            }
        }
        return new HlsMasterPlaylist(baseUri, variants, audios, subtitles, muxedAudioLanguage, muxedCaptionLanguage);
    }

    private static HlsMediaPlaylist parseMediaPlaylist(LineIterator iterator, String baseUri) throws IOException {
        String segmentEncryptionIV;
        int mediaSequence = 0;
        int targetDurationSecs = 0;
        int version = 1;
        boolean live = true;
        List<HlsMediaPlaylist.Segment> segments = new ArrayList<>();
        double segmentDurationSecs = 0.0d;
        int discontinuitySequenceNumber = 0;
        long segmentStartTimeUs = 0;
        long segmentByterangeOffset = 0;
        long segmentByterangeLength = -1;
        int segmentMediaSequence = 0;
        boolean isEncrypted = false;
        String encryptionKeyUri = null;
        String encryptionIV = null;
        while (iterator.hasNext()) {
            String line = iterator.next();
            if (line.startsWith("#EXT-X-TARGETDURATION")) {
                targetDurationSecs = HlsParserUtil.parseIntAttr(line, TARGET_DURATION_REGEX, "#EXT-X-TARGETDURATION");
            } else if (line.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                mediaSequence = HlsParserUtil.parseIntAttr(line, MEDIA_SEQUENCE_REGEX, "#EXT-X-MEDIA-SEQUENCE");
                segmentMediaSequence = mediaSequence;
            } else if (line.startsWith("#EXT-X-VERSION")) {
                version = HlsParserUtil.parseIntAttr(line, VERSION_REGEX, "#EXT-X-VERSION");
            } else if (line.startsWith("#EXTINF")) {
                segmentDurationSecs = HlsParserUtil.parseDoubleAttr(line, MEDIA_DURATION_REGEX, "#EXTINF");
            } else if (line.startsWith("#EXT-X-KEY")) {
                String method = HlsParserUtil.parseStringAttr(line, METHOD_ATTR_REGEX, "METHOD");
                isEncrypted = "AES-128".equals(method);
                if (isEncrypted) {
                    encryptionKeyUri = HlsParserUtil.parseStringAttr(line, URI_ATTR_REGEX, "URI");
                    encryptionIV = HlsParserUtil.parseOptionalStringAttr(line, IV_ATTR_REGEX);
                } else {
                    encryptionKeyUri = null;
                    encryptionIV = null;
                }
            } else if (line.startsWith("#EXT-X-BYTERANGE")) {
                String byteRange = HlsParserUtil.parseStringAttr(line, BYTERANGE_REGEX, "#EXT-X-BYTERANGE");
                String[] splitByteRange = byteRange.split("@");
                segmentByterangeLength = Long.parseLong(splitByteRange[0]);
                if (splitByteRange.length > 1) {
                    segmentByterangeOffset = Long.parseLong(splitByteRange[1]);
                }
            } else if (line.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                discontinuitySequenceNumber = Integer.parseInt(line.substring(line.indexOf(58) + 1));
            } else if (line.equals("#EXT-X-DISCONTINUITY")) {
                discontinuitySequenceNumber++;
            } else if (!line.startsWith("#")) {
                if (!isEncrypted) {
                    segmentEncryptionIV = null;
                } else if (encryptionIV != null) {
                    segmentEncryptionIV = encryptionIV;
                } else {
                    segmentEncryptionIV = Integer.toHexString(segmentMediaSequence);
                }
                segmentMediaSequence++;
                if (segmentByterangeLength == -1) {
                    segmentByterangeOffset = 0;
                }
                segments.add(new HlsMediaPlaylist.Segment(line, segmentDurationSecs, discontinuitySequenceNumber, segmentStartTimeUs, isEncrypted, encryptionKeyUri, segmentEncryptionIV, segmentByterangeOffset, segmentByterangeLength));
                segmentStartTimeUs += (long) (1000000.0d * segmentDurationSecs);
                segmentDurationSecs = 0.0d;
                if (segmentByterangeLength != -1) {
                    segmentByterangeOffset += segmentByterangeLength;
                }
                segmentByterangeLength = -1;
            } else if (line.equals("#EXT-X-ENDLIST")) {
                live = false;
            }
        }
        return new HlsMediaPlaylist(baseUri, mediaSequence, targetDurationSecs, version, live, Collections.unmodifiableList(segments));
    }

    private static class LineIterator {
        private final Queue<String> extraLines;
        private String next;
        private final BufferedReader reader;

        public LineIterator(Queue<String> extraLines, BufferedReader reader) {
            this.extraLines = extraLines;
            this.reader = reader;
        }

        public boolean hasNext() throws IOException {
            if (this.next != null) {
                return true;
            }
            if (!this.extraLines.isEmpty()) {
                this.next = this.extraLines.poll();
                return true;
            }
            do {
                String line = this.reader.readLine();
                this.next = line;
                if (line != null) {
                    this.next = this.next.trim();
                } else {
                    return false;
                }
            } while (this.next.isEmpty());
            return true;
        }

        public String next() throws IOException {
            if (!hasNext()) {
                return null;
            }
            String result = this.next;
            this.next = null;
            return result;
        }
    }
}
