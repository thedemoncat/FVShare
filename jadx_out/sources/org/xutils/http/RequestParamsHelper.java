package org.xutils.http;

import android.os.Parcelable;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.common.util.LogUtil;

/* JADX INFO: loaded from: classes51.dex */
final class RequestParamsHelper {
    private static final ClassLoader BOOT_CL = String.class.getClassLoader();

    interface ParseKVListener {
        void onParseKV(String str, Object obj);
    }

    private RequestParamsHelper() {
    }

    static void parseKV(Object entity, Class<?> type, ParseKVListener listener) {
        ClassLoader cl;
        if (entity != null && type != null && type != RequestParams.class && type != Object.class && (cl = type.getClassLoader()) != null && cl != BOOT_CL) {
            Field[] fields = type.getDeclaredFields();
            if (fields != null && fields.length > 0) {
                for (Field field : fields) {
                    if (!Modifier.isTransient(field.getModifiers()) && field.getType() != Parcelable.Creator.class) {
                        field.setAccessible(true);
                        try {
                            String name = field.getName();
                            Object value = field.get(entity);
                            if (value != null) {
                                listener.onParseKV(name, value);
                            }
                        } catch (IllegalAccessException ex) {
                            LogUtil.m1254e(ex.getMessage(), ex);
                        }
                    }
                }
            }
            parseKV(entity, type.getSuperclass(), listener);
        }
    }

    static Object parseJSONObject(Object value) throws JSONException {
        if (value == null) {
            return null;
        }
        Class<?> cls = value.getClass();
        if (cls.isArray()) {
            JSONArray array = new JSONArray();
            int len = Array.getLength(value);
            for (int i = 0; i < len; i++) {
                array.put(parseJSONObject(Array.get(value, i)));
            }
            return array;
        }
        if (value instanceof List) {
            JSONArray array2 = new JSONArray();
            List<?> list = (List) value;
            for (Object item : list) {
                array2.put(parseJSONObject(item));
            }
            return array2;
        }
        if (value instanceof Map) {
            JSONObject jo = new JSONObject();
            Map<?, ?> map = (Map) value;
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                Object k = entry.getKey();
                Object v = entry.getValue();
                if (k != null && v != null) {
                    jo.put(String.valueOf(k), parseJSONObject(v));
                }
            }
            return jo;
        }
        ClassLoader cl = cls.getClassLoader();
        if (cl == null || cl == BOOT_CL) {
            return value;
        }
        JSONObject jo2 = new JSONObject();
        parseKV(value, cls, new C18091(jo2));
        return jo2;
    }

    /* JADX INFO: renamed from: org.xutils.http.RequestParamsHelper$1 */
    static class C18091 implements ParseKVListener {
        final /* synthetic */ JSONObject val$jo;

        C18091(JSONObject jSONObject) {
            this.val$jo = jSONObject;
        }

        @Override // org.xutils.http.RequestParamsHelper.ParseKVListener
        public void onParseKV(String name, Object value) {
            try {
                this.val$jo.put(name, RequestParamsHelper.parseJSONObject(value));
            } catch (JSONException ex) {
                throw new IllegalArgumentException("parse RequestParams to json failed", ex);
            }
        }
    }
}
