package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import java.lang.reflect.Method;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bb */
/* JADX INFO: compiled from: SessionTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1515bb {

    /* JADX INFO: renamed from: a */
    private static final String f432a = "session_start_time";

    /* JADX INFO: renamed from: b */
    private static final String f433b = "session_end_time";

    /* JADX INFO: renamed from: c */
    private static final String f434c = "session_id";

    /* JADX INFO: renamed from: f */
    private static String f435f = null;

    /* JADX INFO: renamed from: g */
    private static Context f436g = null;

    /* JADX INFO: renamed from: d */
    private final String f437d = "a_start_time";

    /* JADX INFO: renamed from: e */
    private final String f438e = "a_end_time";

    /* JADX INFO: renamed from: a */
    public boolean m330a(Context context) {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(context);
        String string = sharedPreferencesM303a.getString("session_id", null);
        if (string == null) {
            return false;
        }
        long j = sharedPreferencesM303a.getLong("session_start_time", 0L);
        long j2 = sharedPreferencesM303a.getLong("session_end_time", 0L);
        if (j2 == 0 || Math.abs(j2 - j) > 86400000) {
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", string);
            jSONObject.put("__e", j);
            jSONObject.put("__f", j2);
            double[] location = AnalyticsConfig.getLocation();
            if (location != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("lat", location[0]);
                jSONObject2.put("lng", location[1]);
                jSONObject2.put("ts", System.currentTimeMillis());
                jSONObject.put("__d", jSONObject2);
            }
            Class<?> cls = Class.forName("android.net.TrafficStats");
            Method method = cls.getMethod("getUidRxBytes", Integer.TYPE);
            Method method2 = cls.getMethod("getUidTxBytes", Integer.TYPE);
            int i = context.getApplicationInfo().uid;
            if (i == -1) {
                return false;
            }
            long jLongValue = ((Long) method.invoke(null, Integer.valueOf(i))).longValue();
            long jLongValue2 = ((Long) method2.invoke(null, Integer.valueOf(i))).longValue();
            if (jLongValue > 0 && jLongValue2 > 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("download_traffic", jLongValue);
                jSONObject3.put("upload_traffic", jLongValue2);
                jSONObject.put("__c", jSONObject3);
            }
            C1606w.m1174a(context).m1185a(string, jSONObject, C1606w.a.NEWSESSION);
            C1517bd.m346a(f436g);
            C1501ao.m228a(f436g);
            m327a(sharedPreferencesM303a);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m327a(SharedPreferences sharedPreferences) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.remove("session_start_time");
        editorEdit.remove("session_end_time");
        editorEdit.remove("a_start_time");
        editorEdit.remove("a_end_time");
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: b */
    public String m331b(Context context) {
        String strM714c = C1533bt.m714c(context);
        String appkey = AnalyticsConfig.getAppkey(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (appkey == null) {
            throw new RuntimeException("Appkey is null or empty, Please check AndroidManifest.xml");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(jCurrentTimeMillis).append(appkey).append(strM714c);
        f435f = C1534bu.m743a(sb.toString());
        return f435f;
    }

    /* JADX INFO: renamed from: c */
    public void m332c(Context context) throws Throwable {
        f436g = context;
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(context);
        if (sharedPreferencesM303a != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM303a.edit();
            int i = sharedPreferencesM303a.getInt("versioncode", 0);
            int i2 = Integer.parseInt(C1533bt.m704a(f436g));
            if (i != 0 && i2 != i) {
                try {
                    editorEdit.putInt("vers_code", i);
                    editorEdit.putString("vers_name", sharedPreferencesM303a.getString("versionname", ""));
                    editorEdit.commit();
                } catch (Throwable th) {
                }
                if (m329g(context) == null) {
                    m326a(context, sharedPreferencesM303a);
                }
                m334e(f436g);
                C1503aq.m267b(f436g).mo260b();
                m335f(f436g);
                C1503aq.m267b(f436g).mo255a();
                return;
            }
            if (m328b(sharedPreferencesM303a)) {
                C1536bw.m765c("Start new session: " + m326a(context, sharedPreferencesM303a));
                return;
            }
            String string = sharedPreferencesM303a.getString("session_id", null);
            editorEdit.putLong("a_start_time", System.currentTimeMillis());
            editorEdit.putLong("a_end_time", 0L);
            editorEdit.commit();
            C1536bw.m765c("Extend current session: " + string);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m333d(Context context) throws Throwable {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(context);
        if (sharedPreferencesM303a == null) {
            return;
        }
        if (sharedPreferencesM303a.getLong("a_start_time", 0L) == 0 && AnalyticsConfig.ACTIVITY_DURATION_OPEN) {
            C1536bw.m777e("onPause called before onResume");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = sharedPreferencesM303a.edit();
        editorEdit.putLong("a_start_time", 0L);
        editorEdit.putLong("a_end_time", jCurrentTimeMillis);
        editorEdit.putLong("session_end_time", jCurrentTimeMillis);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: b */
    private boolean m328b(SharedPreferences sharedPreferences) throws Throwable {
        long j = sharedPreferences.getLong("a_start_time", 0L);
        long j2 = sharedPreferences.getLong("a_end_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j != 0 && jCurrentTimeMillis - j < AnalyticsConfig.kContinueSessionMillis) {
            C1536bw.m777e("onResume called before onPause");
            return false;
        }
        if (jCurrentTimeMillis - j2 <= AnalyticsConfig.kContinueSessionMillis) {
            return false;
        }
        String strM325a = m325a();
        if (!TextUtils.isEmpty(strM325a)) {
            long jCurrentTimeMillis2 = sharedPreferences.getLong("session_end_time", 0L);
            if (jCurrentTimeMillis2 == 0) {
                jCurrentTimeMillis2 = System.currentTimeMillis();
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("__f", jCurrentTimeMillis2);
                C1606w.m1174a(f436g).m1185a(strM325a, jSONObject, C1606w.a.END);
            } catch (Throwable th) {
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private String m326a(Context context, SharedPreferences sharedPreferences) {
        C1503aq c1503aqM267b = C1503aq.m267b(context);
        String strM331b = m331b(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__e", jCurrentTimeMillis);
            C1606w.m1174a(f436g).m1185a(strM331b, jSONObject, C1606w.a.BEGIN);
        } catch (Throwable th) {
        }
        m330a(context);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("session_id", strM331b);
        editorEdit.putLong("session_start_time", System.currentTimeMillis());
        editorEdit.putLong("session_end_time", 0L);
        editorEdit.putLong("a_start_time", jCurrentTimeMillis);
        editorEdit.putLong("a_end_time", 0L);
        editorEdit.putInt("versioncode", Integer.parseInt(C1533bt.m704a(context)));
        editorEdit.putString("versionname", C1533bt.m711b(context));
        editorEdit.commit();
        c1503aqM267b.mo258a((Object) true);
        return strM331b;
    }

    /* JADX INFO: renamed from: e */
    public boolean m334e(Context context) {
        boolean z = false;
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(context);
        if (sharedPreferencesM303a != null && sharedPreferencesM303a.getString("session_id", null) != null) {
            long j = sharedPreferencesM303a.getLong("a_start_time", 0L);
            long j2 = sharedPreferencesM303a.getLong("a_end_time", 0L);
            if (j > 0 && j2 == 0) {
                z = true;
                m333d(context);
            }
            long jCurrentTimeMillis = sharedPreferencesM303a.getLong("session_end_time", 0L);
            try {
                JSONObject jSONObject = new JSONObject();
                if (jCurrentTimeMillis == 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                jSONObject.put("__f", jCurrentTimeMillis);
                C1606w.m1174a(f436g).m1185a(m325a(), jSONObject, C1606w.a.END);
            } catch (Throwable th) {
            }
            m330a(context);
        }
        return z;
    }

    /* JADX INFO: renamed from: f */
    public void m335f(Context context) {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(context);
        if (sharedPreferencesM303a != null) {
            String strM331b = m331b(context);
            SharedPreferences.Editor editorEdit = sharedPreferencesM303a.edit();
            long jCurrentTimeMillis = System.currentTimeMillis();
            editorEdit.putString("session_id", strM331b);
            editorEdit.putLong("session_start_time", System.currentTimeMillis());
            editorEdit.putLong("session_end_time", 0L);
            editorEdit.putLong("a_start_time", jCurrentTimeMillis);
            editorEdit.putLong("a_end_time", 0L);
            editorEdit.putInt("versioncode", Integer.parseInt(C1533bt.m704a(context)));
            editorEdit.putString("versionname", C1533bt.m711b(context));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("__e", jCurrentTimeMillis);
                C1606w.m1174a(f436g).m1185a(strM331b, jSONObject, C1606w.a.BEGIN);
            } catch (Throwable th) {
            }
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m329g(Context context) {
        if (f435f == null) {
            f435f = C1512az.m303a(context).getString("session_id", null);
        }
        return f435f;
    }

    /* JADX INFO: renamed from: a */
    public static String m325a() {
        return m329g(f436g);
    }
}
