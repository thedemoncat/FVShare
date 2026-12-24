package com.freevisiontech.fvmobile.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class JsonUtiCls {
    public static Map<String, String> Json2StringMap(String jsonStr) {
        Map<String, JsonElement> map1 = Json2ElementsMap(jsonStr);
        if (map1 == null) {
            return null;
        }
        Map<String, String> map2 = new HashMap<>();
        try {
            for (Map.Entry<String, JsonElement> entry : map1.entrySet()) {
                map2.put(entry.getKey(), entry.getValue().getAsString());
            }
            return map2;
        } catch (Exception e) {
            return null;
        }
    }

    public static Map<String, JsonElement> Json2ElementsMap(String jsonStr) {
        GsonBuilder gb = new GsonBuilder();
        Gson g = gb.create();
        try {
            Map<String, JsonElement> map = (Map) g.fromJson(jsonStr, new C09161().getType());
            return map;
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.JsonUtiCls$1 */
    static class C09161 extends TypeToken<Map<String, JsonElement>> {
        C09161() {
        }
    }

    public static String toJson(Object obj) {
        Gson gson = new GsonBuilder().create();
        return gson.toJson(obj);
    }

    public static <T> T fromJson(String str, Type type) {
        return (T) new GsonBuilder().create().fromJson(str, type);
    }

    public static <T> T fromJson(String str, Class<T> cls) {
        return (T) new GsonBuilder().create().fromJson(str, (Class) cls);
    }
}
