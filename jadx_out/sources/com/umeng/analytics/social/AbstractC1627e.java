package com.umeng.analytics.social;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.pro.C1533bt;
import com.umeng.analytics.pro.C1536bw;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.social.e */
/* JADX INFO: compiled from: UMUtils.java */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC1627e {

    /* JADX INFO: renamed from: a */
    private static Map<String, String> f1179a;

    /* JADX INFO: renamed from: a */
    protected static String[] m1217a(Context context, String str, UMPlatformData... uMPlatformDataArr) throws Throwable {
        if (uMPlatformDataArr == null || uMPlatformDataArr.length == 0) {
            throw new C1623a("platform data is null");
        }
        String appkey = AnalyticsConfig.getAppkey(context);
        if (TextUtils.isEmpty(appkey)) {
            throw new C1623a("can`t get appkey.");
        }
        ArrayList arrayList = new ArrayList();
        String str2 = "http://log.umsns.com/share/api/" + appkey + "/";
        if (f1179a == null || f1179a.isEmpty()) {
            f1179a = m1219b(context);
        }
        if (f1179a != null && !f1179a.isEmpty()) {
            for (Map.Entry<String, String> entry : f1179a.entrySet()) {
                arrayList.add(entry.getKey() + "=" + entry.getValue());
            }
        }
        arrayList.add("date=" + String.valueOf(System.currentTimeMillis()));
        arrayList.add("channel=" + AbstractC1626d.f1161d);
        if (!TextUtils.isEmpty(str)) {
            arrayList.add("topic=" + str);
        }
        arrayList.addAll(m1215a(uMPlatformDataArr));
        String strM1218b = m1218b(uMPlatformDataArr);
        if (strM1218b == null) {
            strM1218b = "null";
        }
        String strReplace = str2 + "?" + m1214a(arrayList);
        while (strReplace.contains("%2C+")) {
            strReplace = strReplace.replace("%2C+", "&");
        }
        while (strReplace.contains("%3D")) {
            strReplace = strReplace.replace("%3D", "=");
        }
        while (strReplace.contains("%5B")) {
            strReplace = strReplace.replace("%5B", "");
        }
        while (strReplace.contains("%5D")) {
            strReplace = strReplace.replace("%5D", "");
        }
        C1536bw.m759b("url:" + strReplace + "\nBody:" + strM1218b);
        return new String[]{strReplace, strM1218b};
    }

    /* JADX INFO: renamed from: a */
    private static String m1214a(List<String> list) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(URLEncoder.encode(list.toString()).getBytes());
            return byteArrayOutputStream.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m1215a(UMPlatformData... uMPlatformDataArr) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (UMPlatformData uMPlatformData : uMPlatformDataArr) {
            sb.append(uMPlatformData.getMeida().toString());
            sb.append(',');
            sb2.append(uMPlatformData.getUsid());
            sb2.append(',');
            sb3.append(uMPlatformData.getWeiboId());
            sb3.append(',');
        }
        if (uMPlatformDataArr.length > 0) {
            sb.deleteCharAt(sb.length() - 1);
            sb2.deleteCharAt(sb2.length() - 1);
            sb3.deleteCharAt(sb3.length() - 1);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("platform=" + sb.toString());
        arrayList.add("usid=" + sb2.toString());
        if (sb3.length() > 0) {
            arrayList.add("weiboid=" + sb3.toString());
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:16:0x0046 A[Catch: Exception -> 0x0052, TryCatch #0 {Exception -> 0x0052, blocks: (B:6:0x0016, B:15:0x0042, B:8:0x001c, B:11:0x0029, B:14:0x0034, B:17:0x004d, B:16:0x0046), top: B:27:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x004d A[Catch: Exception -> 0x0052, TRY_LEAVE, TryCatch #0 {Exception -> 0x0052, blocks: (B:6:0x0016, B:15:0x0042, B:8:0x001c, B:11:0x0029, B:14:0x0034, B:17:0x004d, B:16:0x0046), top: B:27:0x0016 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c A[Catch: Exception -> 0x0052, TryCatch #0 {Exception -> 0x0052, blocks: (B:6:0x0016, B:15:0x0042, B:8:0x001c, B:11:0x0029, B:14:0x0034, B:17:0x004d, B:16:0x0046), top: B:27:0x0016 }] */
    /* JADX INFO: renamed from: b */
    private static String m1218b(UMPlatformData... uMPlatformDataArr) {
        String strValueOf;
        String strValueOf2;
        JSONObject jSONObject = new JSONObject();
        for (UMPlatformData uMPlatformData : uMPlatformDataArr) {
            UMPlatformData.GENDER gender = uMPlatformData.getGender();
            String name = uMPlatformData.getName();
            if (gender != null) {
                JSONObject jSONObject2 = new JSONObject();
                if (gender == null) {
                    strValueOf = "";
                } else {
                    strValueOf = String.valueOf(gender.value);
                }
                jSONObject2.put("gender", strValueOf);
                if (name == null) {
                    strValueOf2 = "";
                } else {
                    strValueOf2 = String.valueOf(name);
                }
                jSONObject2.put("name", strValueOf2);
                jSONObject.put(uMPlatformData.getMeida().toString(), jSONObject2);
            } else {
                try {
                    if (!TextUtils.isEmpty(name)) {
                        JSONObject jSONObject3 = new JSONObject();
                        if (gender == null) {
                            strValueOf = "";
                        } else {
                            strValueOf = String.valueOf(gender.value);
                        }
                        jSONObject3.put("gender", strValueOf);
                        if (name == null) {
                            strValueOf2 = "";
                        } else {
                            strValueOf2 = String.valueOf(name);
                        }
                        jSONObject3.put("name", strValueOf2);
                        jSONObject.put(uMPlatformData.getMeida().toString(), jSONObject3);
                    }
                } catch (Exception e) {
                    throw new C1623a("build body exception", e);
                }
            }
        }
        if (jSONObject.length() == 0) {
            return null;
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: b */
    private static Map<String, String> m1219b(Context context) throws Throwable {
        HashMap map = new HashMap();
        Map<String, String> mapM1216a = m1216a(context);
        if (mapM1216a != null && !mapM1216a.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            for (Map.Entry<String, String> entry : mapM1216a.entrySet()) {
                if (!TextUtils.isEmpty(entry.getValue())) {
                    sb2.append(entry.getKey()).append(",");
                    sb.append(entry.getValue()).append(",");
                }
            }
            if (sb.length() > 0) {
                sb.deleteCharAt(sb.length() - 1);
                map.put("deviceid", sb.toString());
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
                map.put("idtype", sb2.toString());
            }
            return map;
        }
        throw new C1623a("can`t get device id.");
    }

    /* JADX INFO: renamed from: a */
    public static Map<String, String> m1216a(Context context) throws Throwable {
        String deviceId;
        HashMap map = new HashMap();
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            C1536bw.m759b("No IMEI.");
        }
        try {
            if (!C1533bt.m708a(context, "android.permission.READ_PHONE_STATE")) {
                deviceId = null;
            } else {
                deviceId = telephonyManager.getDeviceId();
            }
        } catch (Exception e) {
            C1536bw.m781e(e);
        }
        String strM731q = C1533bt.m731q(context);
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (!TextUtils.isEmpty(strM731q)) {
            map.put("mac", strM731q);
        }
        if (!TextUtils.isEmpty(deviceId)) {
            map.put("imei", deviceId);
        }
        if (!TextUtils.isEmpty(string)) {
            map.put("android_id", string);
        }
        return map;
    }
}
