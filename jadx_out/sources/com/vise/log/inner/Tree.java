package com.vise.log.inner;

import android.text.TextUtils;
import com.vise.log.ViseLog;
import com.vise.log.common.LogConstant;
import com.vise.log.common.LogConvert;
import com.vise.log.config.LogDefaultConfig;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.MissingFormatArgumentException;
import javax.xml.transform.Source;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Tree implements ITree {
    private final ThreadLocal<String> localTags = new ThreadLocal<>();
    private LogDefaultConfig mLogConfig = LogDefaultConfig.getInstance();

    protected abstract void log(int i, String str, String str2);

    protected Tree() {
        this.mLogConfig.addParserClass(LogConstant.DEFAULT_PARSE_CLASS);
    }

    public ITree setTag(String tag) {
        if (!TextUtils.isEmpty(tag) && this.mLogConfig.isEnable()) {
            this.localTags.set(tag);
        }
        return this;
    }

    @Override // com.vise.log.inner.ITree
    public void wtf(String message, Object... args) {
        logString(7, message, args);
    }

    @Override // com.vise.log.inner.ITree
    public void wtf(Object object) {
        logObject(7, object);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: e */
    public void mo1233e(String message, Object... args) {
        logString(6, message, args);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: e */
    public void mo1232e(Object object) {
        logObject(6, object);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: w */
    public void mo1239w(String message, Object... args) {
        logString(5, message, args);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: w */
    public void mo1238w(Object object) {
        logObject(5, object);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: d */
    public void mo1231d(String message, Object... args) {
        logString(3, message, args);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: d */
    public void mo1230d(Object object) {
        logObject(3, object);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: i */
    public void mo1235i(String message, Object... args) {
        logString(4, message, args);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: i */
    public void mo1234i(Object object) {
        logObject(4, object);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: v */
    public void mo1237v(String message, Object... args) {
        logString(2, message, args);
    }

    @Override // com.vise.log.inner.ITree
    /* JADX INFO: renamed from: v */
    public void mo1236v(Object object) {
        logObject(2, object);
    }

    @Override // com.vise.log.inner.ITree
    public void json(String json) {
        if (TextUtils.isEmpty(json)) {
            mo1230d("JSON{json is empty}");
            return;
        }
        try {
            if (json.startsWith("{")) {
                JSONObject jsonObject = new JSONObject(json);
                String msg = jsonObject.toString(4);
                mo1230d(msg);
            } else if (json.startsWith("[")) {
                JSONArray jsonArray = new JSONArray(json);
                String msg2 = jsonArray.toString(4);
                mo1230d(msg2);
            }
        } catch (JSONException e) {
            mo1232e(e.toString() + "\n\njson = " + json);
        }
    }

    @Override // com.vise.log.inner.ITree
    public void xml(String xml) {
        if (TextUtils.isEmpty(xml)) {
            mo1230d("XML{xml is empty}");
            return;
        }
        try {
            Source xmlInput = new StreamSource(new StringReader(xml));
            StreamResult xmlOutput = new StreamResult(new StringWriter());
            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty("indent", "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");
            transformer.transform(xmlInput, xmlOutput);
            mo1230d(xmlOutput.getWriter().toString().replaceFirst(">", ">\n"));
        } catch (TransformerException e) {
            mo1232e(e.toString() + "\n\nxml = " + xml);
        }
    }

    private void logObject(int type, Object object) {
        logString(type, LogConvert.objectToString(object), new Object[0]);
    }

    private synchronized void logString(int type, String msg, Object... args) {
        logString(type, msg, false, args);
    }

    private void logString(int type, String msg, boolean isPart, Object... args) {
        int i = 0;
        if (this.mLogConfig.isEnable() && type >= this.mLogConfig.getLogLevel()) {
            String tag = generateTag();
            if (msg.length() > 3072) {
                if (this.mLogConfig.isShowBorder()) {
                    printLog(type, tag, LogConvert.printDividingLine(1));
                    printLog(type, tag, LogConvert.printDividingLine(3) + getTopStackInfo());
                    printLog(type, tag, LogConvert.printDividingLine(4));
                }
                for (String subMsg : LogConvert.largeStringToList(msg)) {
                    logString(type, subMsg, true, args);
                }
                if (this.mLogConfig.isShowBorder()) {
                    printLog(type, tag, LogConvert.printDividingLine(2));
                    return;
                }
                return;
            }
            if (args.length > 0) {
                try {
                    msg = String.format(msg, args);
                } catch (MissingFormatArgumentException e) {
                    e.printStackTrace();
                }
            }
            if (this.mLogConfig.isShowBorder()) {
                if (isPart) {
                    String[] strArrSplit = msg.split(LogConstant.f1180BR);
                    int length = strArrSplit.length;
                    while (i < length) {
                        String sub = strArrSplit[i];
                        printLog(type, tag, LogConvert.printDividingLine(3) + sub);
                        i++;
                    }
                    return;
                }
                printLog(type, tag, LogConvert.printDividingLine(1));
                printLog(type, tag, LogConvert.printDividingLine(3) + getTopStackInfo());
                printLog(type, tag, LogConvert.printDividingLine(4));
                String[] strArrSplit2 = msg.split(LogConstant.f1180BR);
                int length2 = strArrSplit2.length;
                while (i < length2) {
                    String sub2 = strArrSplit2[i];
                    printLog(type, tag, LogConvert.printDividingLine(3) + sub2);
                    i++;
                }
                printLog(type, tag, LogConvert.printDividingLine(2));
                return;
            }
            printLog(type, tag, msg);
        }
    }

    private String generateTag() {
        String tempTag = this.localTags.get();
        if (TextUtils.isEmpty(tempTag)) {
            return this.mLogConfig.getTagPrefix();
        }
        this.localTags.remove();
        return tempTag;
    }

    private StackTraceElement getCurrentStackTrace() {
        StackTraceElement[] trace = Thread.currentThread().getStackTrace();
        int stackOffset = getStackOffset(trace, ViseLog.class);
        if (stackOffset == -1) {
            return null;
        }
        return trace[stackOffset];
    }

    private String getTopStackInfo() {
        String customTag = this.mLogConfig.getFormatTag(getCurrentStackTrace());
        if (customTag == null) {
            StackTraceElement caller = getCurrentStackTrace();
            if (caller == null) {
                return "";
            }
            String stackTrace = caller.toString();
            String stackTrace2 = stackTrace.substring(stackTrace.lastIndexOf(40), stackTrace.length());
            String callerClazzName = caller.getClassName();
            String tag = String.format("%s.%s%s", callerClazzName.substring(callerClazzName.lastIndexOf(".") + 1), caller.getMethodName(), stackTrace2);
            return tag;
        }
        return customTag;
    }

    private int getStackOffset(StackTraceElement[] trace, Class cla) {
        for (int i = 5; i < trace.length; i++) {
            StackTraceElement e = trace[i];
            String name = e.getClassName();
            if ((!cla.equals(ViseLog.class) || i >= trace.length - 1 || !trace[i + 1].getClassName().equals(ViseLog.class.getName())) && name.equals(cla.getName())) {
                return i + 1;
            }
        }
        return -1;
    }

    private void printLog(int type, String tag, String msg) {
        if (!this.mLogConfig.isShowBorder()) {
            msg = getTopStackInfo() + ": " + msg;
        }
        log(type, tag, msg);
    }
}
