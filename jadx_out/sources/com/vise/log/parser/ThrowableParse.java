package com.vise.log.parser;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public class ThrowableParse implements Parser<Throwable> {
    @Override // com.vise.log.parser.Parser
    public Class<Throwable> parseClassType() {
        return Throwable.class;
    }

    @Override // com.vise.log.parser.Parser
    public String parseString(Throwable throwable) {
        return getStackTraceString(throwable);
    }

    private String getStackTraceString(Throwable t) {
        StringWriter sw = new StringWriter(256);
        PrintWriter pw = new PrintWriter((Writer) sw, false);
        t.printStackTrace(pw);
        pw.flush();
        return sw.toString();
    }
}
