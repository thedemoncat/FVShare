package com.vise.log.parser;

import android.os.Bundle;
import com.vise.log.common.LogConvert;

/* JADX INFO: loaded from: classes3.dex */
public class BundleParse implements Parser<Bundle> {
    @Override // com.vise.log.parser.Parser
    public Class<Bundle> parseClassType() {
        return Bundle.class;
    }

    @Override // com.vise.log.parser.Parser
    public String parseString(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        StringBuilder builder = new StringBuilder(bundle.getClass().getName() + " [" + LINE_SEPARATOR);
        for (String key : bundle.keySet()) {
            builder.append(String.format("'%s' => %s " + LINE_SEPARATOR, key, LogConvert.objectToString(bundle.get(key))));
        }
        builder.append("]");
        return builder.toString();
    }
}
