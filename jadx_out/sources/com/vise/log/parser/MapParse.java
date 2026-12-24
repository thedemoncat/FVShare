package com.vise.log.parser;

import com.vise.log.common.LogConvert;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class MapParse implements Parser<Map> {
    @Override // com.vise.log.parser.Parser
    public Class<Map> parseClassType() {
        return Map.class;
    }

    @Override // com.vise.log.parser.Parser
    public String parseString(Map map) {
        String msg = map.getClass().getName() + " [" + LINE_SEPARATOR;
        Set keys = map.keySet();
        for (Object key : keys) {
            String itemString = "%s -> %s" + LINE_SEPARATOR;
            Object value = map.get(key);
            if (value != null) {
                if (value instanceof String) {
                    value = "\"" + value + "\"";
                } else if (value instanceof Character) {
                    value = "'" + value + "'";
                }
            }
            msg = msg + String.format(itemString, LogConvert.objectToString(key), LogConvert.objectToString(value));
        }
        return msg + "]";
    }
}
