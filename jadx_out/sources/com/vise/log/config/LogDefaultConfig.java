package com.vise.log.config;

import android.text.TextUtils;
import com.vise.log.common.LogPattern;
import com.vise.log.parser.Parser;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LogDefaultConfig implements LogConfig {
    private static LogDefaultConfig singleton;
    private String formatTag;
    private String tagPrefix;
    private boolean enable = true;
    private boolean showBorder = true;
    private int logLevel = 2;
    private List<Parser> parseList = new ArrayList();

    private LogDefaultConfig() {
    }

    public static LogDefaultConfig getInstance() {
        if (singleton == null) {
            synchronized (LogDefaultConfig.class) {
                if (singleton == null) {
                    singleton = new LogDefaultConfig();
                }
            }
        }
        return singleton;
    }

    @Override // com.vise.log.config.LogConfig
    public LogConfig configAllowLog(boolean allowLog) {
        this.enable = allowLog;
        return this;
    }

    @Override // com.vise.log.config.LogConfig
    public LogConfig configTagPrefix(String prefix) {
        this.tagPrefix = prefix;
        return this;
    }

    @Override // com.vise.log.config.LogConfig
    public LogConfig configFormatTag(String formatTag) {
        this.formatTag = formatTag;
        return this;
    }

    public String getFormatTag(StackTraceElement caller) {
        LogPattern logPattern;
        if (TextUtils.isEmpty(this.formatTag) || caller == null || (logPattern = LogPattern.compile(this.formatTag)) == null) {
            return null;
        }
        return logPattern.apply(caller);
    }

    @Override // com.vise.log.config.LogConfig
    public LogConfig configShowBorders(boolean showBorder) {
        this.showBorder = showBorder;
        return this;
    }

    @Override // com.vise.log.config.LogConfig
    public LogConfig configLevel(int logLevel) {
        this.logLevel = logLevel;
        return this;
    }

    @Override // com.vise.log.config.LogConfig
    public LogConfig addParserClass(Class<? extends Parser>... classes) {
        for (Class<? extends Parser> cla : classes) {
            try {
                this.parseList.add(0, cla.newInstance());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this;
    }

    public boolean isEnable() {
        return this.enable;
    }

    public String getTagPrefix() {
        return TextUtils.isEmpty(this.tagPrefix) ? "ViseLog" : this.tagPrefix;
    }

    public boolean isShowBorder() {
        return this.showBorder;
    }

    public int getLogLevel() {
        return this.logLevel;
    }

    public List<Parser> getParseList() {
        return this.parseList;
    }
}
