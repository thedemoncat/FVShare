package com.vise.log.parser;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.text.TextUtils;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class IntentParse implements Parser<Intent> {

    @SuppressLint({"UseSparseArrays"})
    private static Map<Integer, String> flagMap = new HashMap();

    static {
        Field[] fields = Intent.class.getDeclaredFields();
        for (Field field : fields) {
            field.setAccessible(true);
            if (field.getName().startsWith("FLAG_")) {
                int value = 0;
                try {
                    Object object = field.get(Intent.class);
                    if ((object instanceof Integer) || object.getClass().getSimpleName().equals("int")) {
                        value = ((Integer) object).intValue();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (flagMap.get(Integer.valueOf(value)) == null) {
                    flagMap.put(Integer.valueOf(value), field.getName());
                }
            }
        }
    }

    @Override // com.vise.log.parser.Parser
    public Class<Intent> parseClassType() {
        return Intent.class;
    }

    @Override // com.vise.log.parser.Parser
    public String parseString(Intent intent) {
        return ((parseClassType().getSimpleName() + " [" + LINE_SEPARATOR) + String.format("%s = %s" + LINE_SEPARATOR, "Scheme", intent.getScheme()) + String.format("%s = %s" + LINE_SEPARATOR, "Action", intent.getAction()) + String.format("%s = %s" + LINE_SEPARATOR, "DataString", intent.getDataString()) + String.format("%s = %s" + LINE_SEPARATOR, "Type", intent.getType()) + String.format("%s = %s" + LINE_SEPARATOR, "Package", intent.getPackage()) + String.format("%s = %s" + LINE_SEPARATOR, "ComponentInfo", intent.getComponent()) + String.format("%s = %s" + LINE_SEPARATOR, "Flags", getFlags(intent.getFlags())) + String.format("%s = %s" + LINE_SEPARATOR, "Categories", intent.getCategories()) + String.format("%s = %s" + LINE_SEPARATOR, "Extras", new BundleParse().parseString(intent.getExtras()))) + "]";
    }

    private String getFlags(int flags) {
        StringBuilder builder = new StringBuilder();
        Iterator<Integer> it = flagMap.keySet().iterator();
        while (it.hasNext()) {
            int flagKey = it.next().intValue();
            if ((flagKey & flags) == flagKey) {
                builder.append(flagMap.get(Integer.valueOf(flagKey)));
                builder.append(" | ");
            }
        }
        if (TextUtils.isEmpty(builder.toString())) {
            builder.append(flags);
        } else if (builder.indexOf("|") != -1) {
            builder.delete(builder.length() - 2, builder.length());
        }
        return builder.toString();
    }
}
