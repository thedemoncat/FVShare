package com.google.android.exoplayer.text.ttml;

import android.text.Layout;
import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer.ParserException;
import com.google.android.exoplayer.text.SubtitleParser;
import com.google.android.exoplayer.util.ParserUtil;
import com.google.android.exoplayer.util.Util;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes44.dex */
public final class TtmlParser implements SubtitleParser {
    private static final String ATTR_BEGIN = "begin";
    private static final String ATTR_DURATION = "dur";
    private static final String ATTR_END = "end";
    private static final String ATTR_REGION = "region";
    private static final String ATTR_STYLE = "style";
    private static final int DEFAULT_FRAME_RATE = 30;
    private static final String TAG = "TtmlParser";
    private static final String TTP = "http://www.w3.org/ns/ttml#parameter";
    private final XmlPullParserFactory xmlParserFactory;
    private static final Pattern CLOCK_TIME = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern OFFSET_TIME = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern FONT_SIZE = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    private static final Pattern PERCENTAGE_COORDINATES = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
    private static final FrameAndTickRate DEFAULT_FRAME_AND_TICK_RATE = new FrameAndTickRate(30.0f, 1, 1);

    public TtmlParser() {
        try {
            this.xmlParserFactory = XmlPullParserFactory.newInstance();
            this.xmlParserFactory.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }

    @Override // com.google.android.exoplayer.text.SubtitleParser
    public boolean canParse(String mimeType) {
        return "application/ttml+xml".equals(mimeType);
    }

    @Override // com.google.android.exoplayer.text.SubtitleParser
    public TtmlSubtitle parse(byte[] bytes, int offset, int length) throws ParserException {
        try {
            XmlPullParser xmlParser = this.xmlParserFactory.newPullParser();
            Map<String, TtmlStyle> globalStyles = new HashMap<>();
            Map<String, TtmlRegion> regionMap = new HashMap<>();
            regionMap.put("", new TtmlRegion());
            ByteArrayInputStream inputStream = new ByteArrayInputStream(bytes, offset, length);
            xmlParser.setInput(inputStream, null);
            TtmlSubtitle ttmlSubtitle = null;
            LinkedList<TtmlNode> nodeStack = new LinkedList<>();
            int unsupportedNodeDepth = 0;
            FrameAndTickRate frameAndTickRate = DEFAULT_FRAME_AND_TICK_RATE;
            for (int eventType = xmlParser.getEventType(); eventType != 1; eventType = xmlParser.getEventType()) {
                TtmlNode parent = nodeStack.peekLast();
                if (unsupportedNodeDepth == 0) {
                    String name = xmlParser.getName();
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            frameAndTickRate = parseFrameAndTickRates(xmlParser);
                        }
                        if (!isSupportedTag(name)) {
                            Log.i("TtmlParser", "Ignoring unsupported tag: " + xmlParser.getName());
                            unsupportedNodeDepth++;
                        } else if ("head".equals(name)) {
                            parseHeader(xmlParser, globalStyles, regionMap);
                        } else {
                            try {
                                TtmlNode node = parseNode(xmlParser, parent, regionMap, frameAndTickRate);
                                nodeStack.addLast(node);
                                if (parent != null) {
                                    parent.addChild(node);
                                }
                            } catch (ParserException e) {
                                Log.w("TtmlParser", "Suppressing parser error", e);
                                unsupportedNodeDepth++;
                            }
                        }
                    } else if (eventType == 4) {
                        parent.addChild(TtmlNode.buildTextNode(xmlParser.getText()));
                    } else if (eventType == 3) {
                        if (xmlParser.getName().equals("tt")) {
                            ttmlSubtitle = new TtmlSubtitle(nodeStack.getLast(), globalStyles, regionMap);
                        }
                        nodeStack.removeLast();
                    }
                } else if (eventType == 2) {
                    unsupportedNodeDepth++;
                } else if (eventType == 3) {
                    unsupportedNodeDepth--;
                }
                xmlParser.next();
            }
            return ttmlSubtitle;
        } catch (IOException e2) {
            throw new IllegalStateException("Unexpected error when reading input.", e2);
        } catch (XmlPullParserException xppe) {
            throw new ParserException("Unable to parse source", xppe);
        }
    }

    private FrameAndTickRate parseFrameAndTickRates(XmlPullParser xmlParser) throws ParserException {
        int frameRate = 30;
        String frameRateStr = xmlParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
        if (frameRateStr != null) {
            frameRate = Integer.parseInt(frameRateStr);
        }
        float frameRateMultiplier = 1.0f;
        String frameRateMultiplierStr = xmlParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
        if (frameRateMultiplierStr != null) {
            String[] parts = frameRateMultiplierStr.split(" ");
            if (parts.length != 2) {
                throw new ParserException("frameRateMultiplier doesn't have 2 parts");
            }
            float numerator = Integer.parseInt(parts[0]);
            float denominator = Integer.parseInt(parts[1]);
            frameRateMultiplier = numerator / denominator;
        }
        int subFrameRate = DEFAULT_FRAME_AND_TICK_RATE.subFrameRate;
        String subFrameRateStr = xmlParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
        if (subFrameRateStr != null) {
            subFrameRate = Integer.parseInt(subFrameRateStr);
        }
        int tickRate = DEFAULT_FRAME_AND_TICK_RATE.tickRate;
        String tickRateStr = xmlParser.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
        if (tickRateStr != null) {
            tickRate = Integer.parseInt(tickRateStr);
        }
        return new FrameAndTickRate(frameRate * frameRateMultiplier, subFrameRate, tickRate);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Map<String, TtmlStyle> parseHeader(XmlPullParser xmlParser, Map<String, TtmlStyle> globalStyles, Map<String, TtmlRegion> map) throws XmlPullParserException, IOException {
        Pair<String, TtmlRegion> ttmlRegionInfo;
        do {
            xmlParser.next();
            if (ParserUtil.isStartTag(xmlParser, "style")) {
                String parentStyleId = ParserUtil.getAttributeValue(xmlParser, "style");
                TtmlStyle style = parseStyleAttributes(xmlParser, new TtmlStyle());
                if (parentStyleId != null) {
                    String[] ids = parseStyleIds(parentStyleId);
                    for (String str : ids) {
                        style.chain(globalStyles.get(str));
                    }
                }
                if (style.getId() != null) {
                    globalStyles.put(style.getId(), style);
                }
            } else if (ParserUtil.isStartTag(xmlParser, "region") && (ttmlRegionInfo = parseRegionAttributes(xmlParser)) != null) {
                map.put(ttmlRegionInfo.first, ttmlRegionInfo.second);
            }
        } while (!ParserUtil.isEndTag(xmlParser, "head"));
        return globalStyles;
    }

    private Pair<String, TtmlRegion> parseRegionAttributes(XmlPullParser xmlParser) {
        String regionId = ParserUtil.getAttributeValue(xmlParser, "id");
        String regionOrigin = ParserUtil.getAttributeValue(xmlParser, "origin");
        String regionExtent = ParserUtil.getAttributeValue(xmlParser, "extent");
        if (regionOrigin == null || regionId == null) {
            return null;
        }
        float position = Float.MIN_VALUE;
        float line = Float.MIN_VALUE;
        Matcher originMatcher = PERCENTAGE_COORDINATES.matcher(regionOrigin);
        if (originMatcher.matches()) {
            try {
                position = Float.parseFloat(originMatcher.group(1)) / 100.0f;
                line = Float.parseFloat(originMatcher.group(2)) / 100.0f;
            } catch (NumberFormatException e) {
                Log.w("TtmlParser", "Ignoring region with malformed origin: '" + regionOrigin + "'", e);
                position = Float.MIN_VALUE;
            }
        }
        float width = Float.MIN_VALUE;
        if (regionExtent != null) {
            Matcher extentMatcher = PERCENTAGE_COORDINATES.matcher(regionExtent);
            if (extentMatcher.matches()) {
                try {
                    width = Float.parseFloat(extentMatcher.group(1)) / 100.0f;
                } catch (NumberFormatException e2) {
                    Log.w("TtmlParser", "Ignoring malformed region extent: '" + regionExtent + "'", e2);
                }
            }
        }
        if (position != Float.MIN_VALUE) {
            return new Pair<>(regionId, new TtmlRegion(position, line, 0, width));
        }
        return null;
    }

    private String[] parseStyleIds(String parentStyleIds) {
        return parentStyleIds.split("\\s+");
    }

    private TtmlStyle parseStyleAttributes(XmlPullParser parser, TtmlStyle style) {
        int attributeCount = parser.getAttributeCount();
        for (int i = 0; i < attributeCount; i++) {
            String attributeValue = parser.getAttributeValue(i);
            switch (parser.getAttributeName(i)) {
                case "id":
                    if ("style".equals(parser.getName())) {
                        style = createIfNull(style).setId(attributeValue);
                        break;
                    } else {
                        break;
                    }
                    break;
                case "backgroundColor":
                    style = createIfNull(style);
                    try {
                        style.setBackgroundColor(TtmlColorParser.parseColor(attributeValue));
                        break;
                    } catch (IllegalArgumentException e) {
                        Log.w("TtmlParser", "failed parsing background value: '" + attributeValue + "'");
                        break;
                    }
                    break;
                case "color":
                    style = createIfNull(style);
                    try {
                        style.setFontColor(TtmlColorParser.parseColor(attributeValue));
                        break;
                    } catch (IllegalArgumentException e2) {
                        Log.w("TtmlParser", "failed parsing color value: '" + attributeValue + "'");
                        break;
                    }
                    break;
                case "fontFamily":
                    style = createIfNull(style).setFontFamily(attributeValue);
                    break;
                case "fontSize":
                    try {
                        style = createIfNull(style);
                        parseFontSize(attributeValue, style);
                        break;
                    } catch (ParserException e3) {
                        Log.w("TtmlParser", "failed parsing fontSize value: '" + attributeValue + "'");
                        break;
                    }
                    break;
                case "fontWeight":
                    style = createIfNull(style).setBold("bold".equalsIgnoreCase(attributeValue));
                    break;
                case "fontStyle":
                    style = createIfNull(style).setItalic("italic".equalsIgnoreCase(attributeValue));
                    break;
                case "textAlign":
                    switch (Util.toLowerInvariant(attributeValue)) {
                        case "left":
                            style = createIfNull(style).setTextAlign(Layout.Alignment.ALIGN_NORMAL);
                            break;
                        case "start":
                            style = createIfNull(style).setTextAlign(Layout.Alignment.ALIGN_NORMAL);
                            break;
                        case "right":
                            style = createIfNull(style).setTextAlign(Layout.Alignment.ALIGN_OPPOSITE);
                            break;
                        case "end":
                            style = createIfNull(style).setTextAlign(Layout.Alignment.ALIGN_OPPOSITE);
                            break;
                        case "center":
                            style = createIfNull(style).setTextAlign(Layout.Alignment.ALIGN_CENTER);
                            break;
                    }
                    break;
                case "textDecoration":
                    switch (Util.toLowerInvariant(attributeValue)) {
                        case "linethrough":
                            style = createIfNull(style).setLinethrough(true);
                            break;
                        case "nolinethrough":
                            style = createIfNull(style).setLinethrough(false);
                            break;
                        case "underline":
                            style = createIfNull(style).setUnderline(true);
                            break;
                        case "nounderline":
                            style = createIfNull(style).setUnderline(false);
                            break;
                    }
                    break;
            }
        }
        return style;
    }

    private TtmlStyle createIfNull(TtmlStyle style) {
        return style == null ? new TtmlStyle() : style;
    }

    private TtmlNode parseNode(XmlPullParser parser, TtmlNode parent, Map<String, TtmlRegion> regionMap, FrameAndTickRate frameAndTickRate) throws ParserException {
        long duration = 0;
        long startTime = -1;
        long endTime = -1;
        String regionId = "";
        String[] styleIds = null;
        int attributeCount = parser.getAttributeCount();
        TtmlStyle style = parseStyleAttributes(parser, null);
        for (int i = 0; i < attributeCount; i++) {
            String attr = parser.getAttributeName(i);
            String value = parser.getAttributeValue(i);
            if ("begin".equals(attr)) {
                startTime = parseTimeExpression(value, frameAndTickRate);
            } else if ("end".equals(attr)) {
                endTime = parseTimeExpression(value, frameAndTickRate);
            } else if ("dur".equals(attr)) {
                duration = parseTimeExpression(value, frameAndTickRate);
            } else if ("style".equals(attr)) {
                String[] ids = parseStyleIds(value);
                if (ids.length > 0) {
                    styleIds = ids;
                }
            } else if ("region".equals(attr) && regionMap.containsKey(value)) {
                regionId = value;
            }
        }
        if (parent != null && parent.startTimeUs != -1) {
            if (startTime != -1) {
                startTime += parent.startTimeUs;
            }
            if (endTime != -1) {
                endTime += parent.startTimeUs;
            }
        }
        if (endTime == -1) {
            if (duration > 0) {
                endTime = startTime + duration;
            } else if (parent != null && parent.endTimeUs != -1) {
                endTime = parent.endTimeUs;
            }
        }
        return TtmlNode.buildNode(parser.getName(), startTime, endTime, style, styleIds, regionId);
    }

    private static boolean isSupportedTag(String tag) {
        return tag.equals("tt") || tag.equals("head") || tag.equals("body") || tag.equals("div") || tag.equals("p") || tag.equals("span") || tag.equals("br") || tag.equals("style") || tag.equals("styling") || tag.equals("layout") || tag.equals("region") || tag.equals("metadata") || tag.equals("smpte:image") || tag.equals("smpte:data") || tag.equals("smpte:information");
    }

    private static void parseFontSize(String expression, TtmlStyle out) throws ParserException {
        Matcher matcher;
        String[] expressions = expression.split("\\s+");
        if (expressions.length == 1) {
            matcher = FONT_SIZE.matcher(expression);
        } else if (expressions.length == 2) {
            matcher = FONT_SIZE.matcher(expressions[1]);
            Log.w("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
        } else {
            throw new ParserException("Invalid number of entries for fontSize: " + expressions.length + ".");
        }
        if (matcher.matches()) {
            String unit = matcher.group(3);
            switch (unit) {
                case "px":
                    out.setFontSizeUnit(1);
                    break;
                case "em":
                    out.setFontSizeUnit(2);
                    break;
                case "%":
                    out.setFontSizeUnit(3);
                    break;
                default:
                    throw new ParserException("Invalid unit for fontSize: '" + unit + "'.");
            }
            out.setFontSize(Float.valueOf(matcher.group(1)).floatValue());
            return;
        }
        throw new ParserException("Invalid expression for fontSize: '" + expression + "'.");
    }

    private static long parseTimeExpression(String time, FrameAndTickRate frameAndTickRate) throws ParserException {
        Matcher matcher = CLOCK_TIME.matcher(time);
        if (matcher.matches()) {
            String hours = matcher.group(1);
            double durationSeconds = Long.parseLong(hours) * 3600;
            String minutes = matcher.group(2);
            double durationSeconds2 = durationSeconds + (Long.parseLong(minutes) * 60);
            String seconds = matcher.group(3);
            double durationSeconds3 = durationSeconds2 + Long.parseLong(seconds);
            String fraction = matcher.group(4);
            double durationSeconds4 = durationSeconds3 + (fraction != null ? Double.parseDouble(fraction) : 0.0d);
            String frames = matcher.group(5);
            double durationSeconds5 = durationSeconds4 + (frames != null ? Long.parseLong(frames) / frameAndTickRate.effectiveFrameRate : 0.0d);
            String subframes = matcher.group(6);
            return (long) (1000000.0d * (durationSeconds5 + (subframes != null ? (Long.parseLong(subframes) / ((double) frameAndTickRate.subFrameRate)) / ((double) frameAndTickRate.effectiveFrameRate) : 0.0d)));
        }
        Matcher matcher2 = OFFSET_TIME.matcher(time);
        if (matcher2.matches()) {
            String timeValue = matcher2.group(1);
            double offsetSeconds = Double.parseDouble(timeValue);
            String unit = matcher2.group(2);
            if (unit.equals("h")) {
                offsetSeconds *= 3600.0d;
            } else if (unit.equals("m")) {
                offsetSeconds *= 60.0d;
            } else if (!unit.equals("s")) {
                if (unit.equals("ms")) {
                    offsetSeconds /= 1000.0d;
                } else if (unit.equals("f")) {
                    offsetSeconds /= (double) frameAndTickRate.effectiveFrameRate;
                } else if (unit.equals("t")) {
                    offsetSeconds /= (double) frameAndTickRate.tickRate;
                }
            }
            return (long) (1000000.0d * offsetSeconds);
        }
        throw new ParserException("Malformed time expression: " + time);
    }

    private static final class FrameAndTickRate {
        final float effectiveFrameRate;
        final int subFrameRate;
        final int tickRate;

        FrameAndTickRate(float effectiveFrameRate, int subFrameRate, int tickRate) {
            this.effectiveFrameRate = effectiveFrameRate;
            this.subFrameRate = subFrameRate;
            this.tickRate = tickRate;
        }
    }
}
