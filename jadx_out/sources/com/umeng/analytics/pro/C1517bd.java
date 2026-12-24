package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bd */
/* JADX INFO: compiled from: ViewPageTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1517bd {

    /* JADX INFO: renamed from: b */
    private static JSONObject f453b = new JSONObject();

    /* JADX INFO: renamed from: a */
    private final Map<String, Long> f454a = new HashMap();

    /* JADX INFO: renamed from: a */
    public void m348a(String str) {
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.f454a) {
                this.f454a.put(str, Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m349b(String str) {
        Long lRemove;
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.f454a) {
                lRemove = this.f454a.remove(str);
            }
            if (lRemove != null) {
                long jCurrentTimeMillis = System.currentTimeMillis() - lRemove.longValue();
                synchronized (f453b) {
                    try {
                        f453b = new JSONObject();
                        f453b.put("page_name", str);
                        f453b.put("duration", jCurrentTimeMillis);
                    } catch (Throwable th) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m347a() {
        long j;
        String key;
        String str = null;
        long j2 = 0;
        synchronized (this.f454a) {
            for (Map.Entry<String, Long> entry : this.f454a.entrySet()) {
                if (entry.getValue().longValue() > j2) {
                    long jLongValue = entry.getValue().longValue();
                    key = entry.getKey();
                    j = jLongValue;
                } else {
                    j = j2;
                    key = str;
                }
                str = key;
                j2 = j;
            }
        }
        if (str != null) {
            m349b(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m346a(Context context) throws Throwable {
        JSONObject jSONObject = null;
        try {
            synchronized (f453b) {
                if (f453b.length() > 0) {
                    jSONObject = new JSONObject(f453b.toString());
                    f453b = new JSONObject();
                }
            }
            if (jSONObject != null && jSONObject.length() > 0) {
                C1606w.m1174a(context).m1185a(C1515bb.m325a(), jSONObject, C1606w.a.PAGE);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
