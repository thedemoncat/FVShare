package com.vise.log.parser;

import android.annotation.SuppressLint;
import com.vise.log.common.LogConvert;
import java.util.Collection;

/* JADX INFO: loaded from: classes3.dex */
public class CollectionParse implements Parser<Collection> {
    @Override // com.vise.log.parser.Parser
    public Class<Collection> parseClassType() {
        return Collection.class;
    }

    @Override // com.vise.log.parser.Parser
    @SuppressLint({"DefaultLocale"})
    public String parseString(Collection collection) {
        String simpleName = collection.getClass().getName();
        String msg = String.format("%s size = %d [" + LINE_SEPARATOR, simpleName, Integer.valueOf(collection.size()));
        if (!collection.isEmpty()) {
            int flag = 0;
            for (Object item : collection) {
                StringBuilder sbAppend = new StringBuilder().append(msg);
                Object[] objArr = new Object[3];
                objArr[0] = Integer.valueOf(flag);
                objArr[1] = LogConvert.objectToString(item);
                int flag2 = flag + 1;
                objArr[2] = flag < collection.size() + (-1) ? "," + LINE_SEPARATOR : LINE_SEPARATOR;
                msg = sbAppend.append(String.format("[%d]:%s%s", objArr)).toString();
                flag = flag2;
            }
        }
        return msg + "]";
    }
}
