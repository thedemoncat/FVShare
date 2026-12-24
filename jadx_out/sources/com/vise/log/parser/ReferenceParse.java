package com.vise.log.parser;

import com.vise.log.common.LogConvert;
import java.lang.ref.Reference;

/* JADX INFO: loaded from: classes3.dex */
public class ReferenceParse implements Parser<Reference> {
    @Override // com.vise.log.parser.Parser
    public Class<Reference> parseClassType() {
        return Reference.class;
    }

    @Override // com.vise.log.parser.Parser
    public String parseString(Reference reference) {
        Object actual = reference.get();
        StringBuilder builder = new StringBuilder(reference.getClass().getSimpleName() + "<" + actual.getClass().getSimpleName() + "> {");
        builder.append("→").append(LogConvert.objectToString(actual));
        return builder.toString() + "}";
    }
}
