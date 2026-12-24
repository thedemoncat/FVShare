package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.as */
/* JADX INFO: compiled from: EventTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1505as {

    /* JADX INFO: renamed from: a */
    private static final String f396a = "fs_lc_tl";

    /* JADX INFO: renamed from: e */
    private Context f400e;

    /* JADX INFO: renamed from: f */
    private C1503aq f401f;

    /* JADX INFO: renamed from: g */
    private C1502ap f402g;

    /* JADX INFO: renamed from: i */
    private C1503aq f404i;

    /* JADX INFO: renamed from: b */
    private final int f397b = 128;

    /* JADX INFO: renamed from: c */
    private final int f398c = 256;

    /* JADX INFO: renamed from: d */
    private final int f399d = 10;

    /* JADX INFO: renamed from: h */
    private JSONObject f403h = null;

    public C1505as(Context context) throws Throwable {
        this.f401f = null;
        this.f402g = null;
        if (context == null) {
            try {
                C1536bw.m777e("Context is null, can't track event");
            } catch (Exception e) {
                e.printStackTrace();
                return;
            }
        }
        this.f404i = C1503aq.m267b(context);
        this.f400e = context;
        this.f401f = C1503aq.m267b(this.f400e);
        this.f402g = this.f401f.m268a(this.f400e);
        if (this.f403h == null) {
            m275a(this.f400e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m285a(String str, Map<String, Object> map, long j) {
        try {
            if (m278a(str) && m281b(map)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", System.currentTimeMillis());
                if (j > 0) {
                    jSONObject.put("du", j);
                }
                jSONObject.put("__t", 2049);
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                for (int i = 0; i < 10 && it.hasNext(); i++) {
                    Map.Entry<String, Object> next = it.next();
                    if (!"$st_fl".equals(next.getKey()) && !"dplus_st".equals(next.getKey()) && !"du".equals(next.getKey()) && !"id".equals(next.getKey()) && !"ts".equals(next.getKey())) {
                        Object value = next.getValue();
                        if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long)) {
                            jSONObject.put(next.getKey(), value);
                        }
                    }
                }
                jSONObject.put("_umpname", C1501ao.f354a);
                if (!TextUtils.isEmpty(C1515bb.m329g(this.f400e))) {
                    jSONObject.put("__i", C1515bb.m329g(this.f400e));
                }
                this.f404i.mo258a(jSONObject);
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m283a(String str, String str2, long j, int i) {
        try {
            if (m278a(str) && m280b(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", System.currentTimeMillis());
                if (j > 0) {
                    jSONObject.put("du", j);
                }
                jSONObject.put("__t", 2049);
                if (str2 == null) {
                    str2 = "";
                }
                jSONObject.put(str, str2);
                if (!TextUtils.isEmpty(C1515bb.m329g(this.f400e))) {
                    jSONObject.put("__i", C1515bb.m329g(this.f400e));
                }
                jSONObject.put("_umpname", C1501ao.f354a);
                this.f404i.mo258a(jSONObject);
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m284a(String str, Map<String, Object> map) {
    }

    /* JADX INFO: renamed from: b */
    public void m287b(String str, Map<String, Object> map) {
        try {
            if (m278a(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", str);
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put("du", 0);
                jSONObject.put("__t", 2050);
                Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
                for (int i = 0; i < 10 && it.hasNext(); i++) {
                    Map.Entry<String, Object> next = it.next();
                    if (!"$st_fl".equals(next.getKey()) && !"dplus_st".equals(next.getKey()) && !"du".equals(next.getKey()) && !"id".equals(next.getKey()) && !"ts".equals(next.getKey())) {
                        Object value = next.getValue();
                        if ((value instanceof String) || (value instanceof Integer) || (value instanceof Long)) {
                            jSONObject.put(next.getKey(), value);
                        }
                    }
                }
                if (!TextUtils.isEmpty(C1515bb.m329g(this.f400e))) {
                    jSONObject.put("__i", C1515bb.m329g(this.f400e));
                }
                this.f404i.mo258a(jSONObject);
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m286a(List<String> list, int i, String str) throws Throwable {
        String str2;
        try {
            C1597n c1597nM1119a = C1597n.m1119a();
            if (list == null) {
                C1536bw.m777e("cklist is null!");
            } else {
                if (list.size() <= 0) {
                    C1536bw.m777e("the KeyList is null!");
                    return false;
                }
                ArrayList arrayList = new ArrayList(list);
                if (!c1597nM1119a.m1124b(arrayList.get(0))) {
                    C1536bw.m777e("Primary key Invalid!");
                    return false;
                }
                if (arrayList.size() > 8) {
                    String str3 = arrayList.get(0);
                    arrayList.clear();
                    arrayList.add(str3);
                    arrayList.add("__cc");
                    arrayList.add("illegal");
                } else if (!c1597nM1119a.m1122a(arrayList)) {
                    String str4 = arrayList.get(0);
                    arrayList.clear();
                    arrayList.add(str4);
                    arrayList.add("__cc");
                    arrayList.add("illegal");
                } else if (!c1597nM1119a.m1125b(arrayList)) {
                    String str5 = arrayList.get(0);
                    arrayList.clear();
                    arrayList.add(str5);
                    arrayList.add("__cc");
                    arrayList.add("illegal");
                } else {
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        String str6 = arrayList.get(i2);
                        if (str6.length() > 16) {
                            arrayList.remove(i2);
                            arrayList.add(i2, str6.substring(0, 16));
                        }
                    }
                }
                if (c1597nM1119a.m1121a(str)) {
                    str2 = str;
                } else {
                    C1536bw.m777e("label  Invalid!");
                    str2 = "__illegal";
                }
                HashMap map = new HashMap();
                map.put(arrayList, new C1595l(arrayList, i, str2, System.currentTimeMillis()));
                C1537bx.m787b(new AnonymousClass1(map));
            }
        } catch (Exception e) {
        }
        return true;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.as$1, reason: invalid class name */
    /* JADX INFO: compiled from: EventTracker.java */
    class AnonymousClass1 extends AbstractRunnableC1539bz {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Map f405a;

        AnonymousClass1(Map map) {
            this.f405a = map;
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.as$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: EventTracker.java */
        class C18681 extends C1589f {
            C18681() {
            }

            @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
            /* JADX INFO: renamed from: a */
            public void mo288a(Object obj, boolean z) {
                if (obj.equals("success")) {
                }
            }
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            C1596m.m1083a(C1505as.this.f400e).m1110a(new C18681(), this.f405a);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m275a(Context context) throws Throwable {
        try {
            String string = C1512az.m303a(context).getString("fs_lc_tl", null);
            if (!TextUtils.isEmpty(string)) {
                this.f403h = new JSONObject(string);
            }
            m274a();
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m274a() throws Throwable {
        int i = 0;
        try {
            if (!TextUtils.isEmpty(this.f402g.f364a)) {
                String[] strArrSplit = this.f402g.f364a.split("!");
                JSONObject jSONObject = new JSONObject();
                if (this.f403h != null) {
                    for (String str : strArrSplit) {
                        String strM744a = C1534bu.m744a(str, 128);
                        if (this.f403h.has(strM744a)) {
                            jSONObject.put(strM744a, this.f403h.get(strM744a));
                        }
                    }
                }
                this.f403h = new JSONObject();
                if (strArrSplit.length >= 10) {
                    while (i < 10) {
                        m276a(strArrSplit[i], jSONObject);
                        i++;
                    }
                } else {
                    while (i < strArrSplit.length) {
                        m276a(strArrSplit[i], jSONObject);
                        i++;
                    }
                }
                m279b(this.f400e);
                this.f402g.f364a = null;
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m276a(String str, JSONObject jSONObject) throws Throwable {
        String strM744a = C1534bu.m744a(str, 128);
        if (jSONObject.has(strM744a)) {
            m277a(strM744a, ((Boolean) jSONObject.get(strM744a)).booleanValue());
        } else {
            m277a(strM744a, false);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m277a(String str, boolean z) {
        try {
            if (!"$st_fl".equals(str) && !"dplus_st".equals(str) && !"du".equals(str) && !"id".equals(str) && !"ts".equals(str) && !this.f403h.has(str)) {
                this.f403h.put(str, z);
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m279b(Context context) {
        try {
            if (this.f403h != null) {
                C1512az.m303a(this.f400e).edit().putString("fs_lc_tl", this.f403h.toString()).commit();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m282a(Context context, List<String> list) {
        try {
            if (this.f400e == null && context != null) {
                this.f400e = context;
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: a */
    private JSONObject m273a(Map<String, Object> map) throws Throwable {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                try {
                    String key = entry.getKey();
                    if (key != null) {
                        String strM744a = C1534bu.m744a(key, 128);
                        Object value = entry.getValue();
                        if (value != null) {
                            if (value.getClass().isArray()) {
                                if (value instanceof int[]) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i : (int[]) value) {
                                        arrayList.add(Integer.valueOf(i));
                                    }
                                    jSONObject.put(strM744a, arrayList);
                                } else if (value instanceof double[]) {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (double d : (double[]) value) {
                                        arrayList2.add(Double.valueOf(d));
                                    }
                                    jSONObject.put(strM744a, arrayList2);
                                } else if (value instanceof long[]) {
                                    ArrayList arrayList3 = new ArrayList();
                                    for (long j : (long[]) value) {
                                        arrayList3.add(Long.valueOf(j));
                                    }
                                    jSONObject.put(strM744a, arrayList3);
                                } else if (value instanceof float[]) {
                                    ArrayList arrayList4 = new ArrayList();
                                    for (float f : (float[]) value) {
                                        arrayList4.add(Float.valueOf(f));
                                    }
                                    jSONObject.put(strM744a, arrayList4);
                                } else if (value instanceof boolean[]) {
                                    ArrayList arrayList5 = new ArrayList();
                                    for (boolean z : (boolean[]) value) {
                                        arrayList5.add(Boolean.valueOf(z));
                                    }
                                    jSONObject.put(strM744a, arrayList5);
                                } else if (value instanceof byte[]) {
                                    ArrayList arrayList6 = new ArrayList();
                                    for (byte b : (byte[]) value) {
                                        arrayList6.add(Byte.valueOf(b));
                                    }
                                    jSONObject.put(strM744a, arrayList6);
                                } else if (value instanceof short[]) {
                                    ArrayList arrayList7 = new ArrayList();
                                    for (short s : (short[]) value) {
                                        arrayList7.add(Short.valueOf(s));
                                    }
                                    jSONObject.put(strM744a, arrayList7);
                                } else if (value instanceof char[]) {
                                    ArrayList arrayList8 = new ArrayList();
                                    for (char c : (char[]) value) {
                                        arrayList8.add(Character.valueOf(c));
                                    }
                                    jSONObject.put(strM744a, arrayList8);
                                } else {
                                    jSONObject.put(strM744a, new ArrayList(Arrays.asList((Object[]) value)));
                                }
                            } else if (value instanceof String) {
                                jSONObject.put(strM744a, C1534bu.m744a(value.toString(), 256));
                            } else {
                                jSONObject.put(strM744a, value);
                            }
                        }
                    }
                } catch (Exception e) {
                    C1536bw.m781e(e);
                }
            }
        } catch (Exception e2) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private boolean m278a(String str) throws Throwable {
        if (str != null) {
            try {
                int length = str.trim().getBytes().length;
                if (length > 0 && length <= 128) {
                    return true;
                }
            } catch (Exception e) {
            }
        }
        C1536bw.m777e("Event id is empty or too long in tracking Event");
        return false;
    }

    /* JADX INFO: renamed from: b */
    private boolean m280b(String str) throws Throwable {
        if (str == null) {
            return true;
        }
        try {
            if (str.trim().getBytes().length <= 256) {
                return true;
            }
            C1536bw.m777e("Event label or value is empty or too long in tracking Event");
        } catch (Exception e) {
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[Catch: Exception -> 0x0053, TryCatch #0 {Exception -> 0x0053, blocks: (B:4:0x0003, B:8:0x0011, B:9:0x0019, B:11:0x001f, B:14:0x0033, B:17:0x003b, B:19:0x0043, B:6:0x0009), top: B:25:0x0003 }] */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0010, code lost:
    
        r0 = true;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m281b(Map<String, Object> map) throws Throwable {
        boolean z;
        if (map == null) {
            C1536bw.m777e("map is null or empty in onEvent");
            z = false;
        } else {
            try {
                if (map.isEmpty()) {
                    C1536bw.m777e("map is null or empty in onEvent");
                    z = false;
                } else {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        if (!m278a(entry.getKey())) {
                            z = false;
                        } else if (entry.getValue() == null) {
                            z = false;
                        } else if ((entry.getValue() instanceof String) && !m280b(entry.getValue().toString())) {
                            z = false;
                        }
                    }
                    z = true;
                }
            } catch (Exception e) {
                z = true;
            }
        }
        return z;
    }
}
