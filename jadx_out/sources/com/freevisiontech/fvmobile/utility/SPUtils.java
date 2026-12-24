package com.freevisiontech.fvmobile.utility;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class SPUtils {
    public static final String FILE_NAME = "share_data";

    public static void put(Context context, String key, Object object) {
        SharedPreferences sp = context.getSharedPreferences("share_data", 0);
        SharedPreferences.Editor editor = sp.edit();
        try {
            if (object instanceof String) {
                editor.putString(key, (String) object);
            } else if (object instanceof Integer) {
                editor.putInt(key, ((Integer) object).intValue());
            } else if (object instanceof Boolean) {
                editor.putBoolean(key, ((Boolean) object).booleanValue());
            } else if (object instanceof Float) {
                editor.putFloat(key, ((Float) object).floatValue());
            } else if (object instanceof Long) {
                editor.putLong(key, ((Long) object).longValue());
            } else {
                editor.putString(key, object.toString());
            }
            SharedPreferencesCompat.apply(editor);
        } catch (Exception e) {
        }
    }

    public static Object get(Context context, String key, Object defaultObject) {
        Object objValueOf = null;
        SharedPreferences sp = context.getSharedPreferences("share_data", 0);
        try {
            if (defaultObject instanceof String) {
                objValueOf = sp.getString(key, (String) defaultObject);
            } else if (defaultObject instanceof Integer) {
                objValueOf = Integer.valueOf(sp.getInt(key, ((Integer) defaultObject).intValue()));
            } else if (defaultObject instanceof Boolean) {
                objValueOf = Boolean.valueOf(sp.getBoolean(key, ((Boolean) defaultObject).booleanValue()));
            } else if (defaultObject instanceof Float) {
                objValueOf = Float.valueOf(sp.getFloat(key, ((Float) defaultObject).floatValue()));
            } else if (defaultObject instanceof Long) {
                objValueOf = Long.valueOf(sp.getLong(key, ((Long) defaultObject).longValue()));
            }
        } catch (Exception e) {
        }
        return objValueOf;
    }

    public static void remove(Context context, String key) {
        SharedPreferences sp = context.getSharedPreferences("share_data", 0);
        SharedPreferences.Editor editor = sp.edit();
        editor.remove(key);
        SharedPreferencesCompat.apply(editor);
    }

    public static void clear(Context context) {
        SharedPreferences sp = context.getSharedPreferences("share_data", 0);
        SharedPreferences.Editor editor = sp.edit();
        editor.clear();
        SharedPreferencesCompat.apply(editor);
    }

    public static boolean contains(Context context, String key) {
        SharedPreferences sp = context.getSharedPreferences("share_data", 0);
        return sp.contains(key);
    }

    public static Map<String, ?> getAll(Context context) {
        SharedPreferences sp = context.getSharedPreferences("share_data", 0);
        return sp.getAll();
    }

    private static class SharedPreferencesCompat {
        private static final Method sApplyMethod = findApplyMethod();

        private SharedPreferencesCompat() {
        }

        private static Method findApplyMethod() {
            try {
                return SharedPreferences.Editor.class.getMethod("apply", new Class[0]);
            } catch (NoSuchMethodException e) {
                return null;
            }
        }

        public static void apply(SharedPreferences.Editor editor) {
            try {
                if (sApplyMethod != null) {
                    sApplyMethod.invoke(editor, new Object[0]);
                    return;
                }
            } catch (IllegalAccessException e) {
            } catch (IllegalArgumentException e2) {
            } catch (InvocationTargetException e3) {
            }
            editor.commit();
        }
    }

    public static <T> void setDataList(Context context, String tag, List<T> datalist) {
        SharedPreferences sp = context.getSharedPreferences("share_data", 0);
        SharedPreferences.Editor editor = sp.edit();
        if (datalist != null && datalist.size() > 0) {
            Gson gson = new Gson();
            String strJson = gson.toJson(datalist);
            editor.clear();
            editor.putString(tag, strJson);
            editor.commit();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: java.lang.Object != java.util.List<T> */
    public static <T> List<T> getDataList(Context context, String tag) {
        SharedPreferences sp = context.getSharedPreferences("share_data", 0);
        List<T> datalist = new ArrayList<>();
        String strJson = sp.getString(tag, null);
        if (strJson == null) {
            return datalist;
        }
        Gson gson = new Gson();
        List<T> datalist2 = (List) gson.fromJson(strJson, new C09041().getType());
        return datalist2;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utility.SPUtils$1 */
    static class C09041<T> extends TypeToken<List<T>> {
        C09041() {
        }
    }
}
