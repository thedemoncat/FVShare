package com.umeng.analytics;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C1536bw;
import com.umeng.analytics.social.AbstractC1626d;
import com.umeng.analytics.social.UMPlatformData;
import com.umeng.analytics.social.UMSocialService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: loaded from: classes10.dex */
public class MobclickAgent {

    /* JADX INFO: renamed from: a */
    private static final String f170a = "input map is null";

    public static void startWithConfigure(UMAnalyticsConfig uMAnalyticsConfig) {
        if (uMAnalyticsConfig != null) {
            C1481b.m53a().m76a(uMAnalyticsConfig);
        }
    }

    public static void setLocation(double d, double d2) {
        C1481b.m53a().m62a(d, d2);
    }

    public static void setLatencyWindow(long j) {
        C1481b.m53a().m63a(j);
    }

    public static void enableEncrypt(boolean z) {
        C1481b.m53a().m97e(z);
    }

    public static void setCatchUncaughtExceptions(boolean z) {
        C1481b.m53a().m82a(z);
    }

    public static void setSecret(Context context, String str) {
        C1481b.m53a().m86b(context, str);
    }

    public static void setScenarioType(Context context, EScenarioType eScenarioType) {
        C1481b.m53a().m66a(context, eScenarioType);
    }

    public static void setSessionContinueMillis(long j) {
        C1481b.m53a().m84b(j);
    }

    public static C1481b getAgent() {
        return C1481b.m53a();
    }

    public static void setCheckDevice(boolean z) {
        C1481b.m53a().m92c(z);
    }

    public static void setOpenGLContext(GL10 gl10) {
        C1481b.m53a().m81a(gl10);
    }

    public static void openActivityDurationTrack(boolean z) {
        C1481b.m53a().m88b(z);
    }

    public static void onPageStart(String str) throws Throwable {
        if (!TextUtils.isEmpty(str)) {
            C1481b.m53a().m78a(str);
        } else {
            C1536bw.m777e("pageName is null or empty");
        }
    }

    public static void onPageEnd(String str) throws Throwable {
        if (!TextUtils.isEmpty(str)) {
            C1481b.m53a().m87b(str);
        } else {
            C1536bw.m777e("pageName is null or empty");
        }
    }

    public static void setDebugMode(boolean z) {
        C1481b.m53a().m95d(z);
    }

    public static void onPause(Context context) {
        C1481b.m53a().m85b(context);
    }

    public static void onResume(Context context) throws Throwable {
        if (context == null) {
            C1536bw.m777e("unexpected null context in onResume");
        } else {
            C1481b.m53a().m64a(context);
        }
    }

    public static void reportError(Context context, String str) {
        C1481b.m53a().m67a(context, str);
    }

    public static void reportError(Context context, Throwable th) {
        C1481b.m53a().m73a(context, th);
    }

    public static void onEvent(Context context, List<String> list, int i, String str) {
    }

    public static void onEvent(Context context, String str) {
        C1481b.m53a().m69a(context, str, null, -1L, 1);
    }

    public static void onEvent(Context context, String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str2)) {
            C1536bw.m765c("label is null or empty");
        } else {
            C1481b.m53a().m69a(context, str, str2, -1L, 1);
        }
    }

    public static void onEvent(Context context, String str, Map<String, String> map) throws Throwable {
        if (map == null) {
            C1536bw.m777e("input map is null");
        } else {
            C1481b.m53a().m72a(context, str, new HashMap(map), -1L);
        }
    }

    public static void onEventValue(Context context, String str, Map<String, String> map, int i) {
        HashMap map2;
        if (map == null) {
            map2 = new HashMap();
        } else {
            map2 = new HashMap(map);
        }
        map2.put("__ct__", Integer.valueOf(i));
        C1481b.m53a().m72a(context, str, map2, -1L);
    }

    public static void onSocialEvent(Context context, String str, UMPlatformData... uMPlatformDataArr) throws Throwable {
        if (context == null) {
            C1536bw.m777e("context is null in onShareEvent");
        } else {
            AbstractC1626d.f1161d = "3";
            UMSocialService.share(context, str, uMPlatformDataArr);
        }
    }

    public static void onSocialEvent(Context context, UMPlatformData... uMPlatformDataArr) throws Throwable {
        if (context == null) {
            C1536bw.m777e("context is null in onShareEvent");
        } else {
            AbstractC1626d.f1161d = "3";
            UMSocialService.share(context, uMPlatformDataArr);
        }
    }

    public static void onKillProcess(Context context) {
        C1481b.m53a().m94d(context);
    }

    public static void onProfileSignIn(String str) throws Throwable {
        onProfileSignIn("_adhoc", str);
    }

    public static void onProfileSignIn(String str, String str2) throws Throwable {
        if (TextUtils.isEmpty(str2)) {
            C1536bw.m771d("uid is null");
            return;
        }
        if (str2.length() > 64) {
            C1536bw.m771d("uid is Illegal(length bigger then  legitimate length).");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C1481b.m53a().m79a("_adhoc", str2);
        } else if (str.length() > 32) {
            C1536bw.m771d("provider is Illegal(length bigger then  legitimate length).");
        } else {
            C1481b.m53a().m79a(str, str2);
        }
    }

    public static void onProfileSignOff() {
        C1481b.m53a().m89c();
    }

    public enum EScenarioType {
        E_UM_NORMAL(0),
        E_UM_GAME(1),
        E_UM_ANALYTICS_OEM(224),
        E_UM_GAME_OEM(225);


        /* JADX INFO: renamed from: a */
        private int f172a;

        EScenarioType(int i) {
            this.f172a = i;
        }

        public int toValue() {
            return this.f172a;
        }
    }

    public static class UMAnalyticsConfig {
        public String mAppkey;
        public String mChannelId;
        public Context mContext;
        public boolean mIsCrashEnable;
        public EScenarioType mType;

        private UMAnalyticsConfig() {
            this.mAppkey = null;
            this.mChannelId = null;
            this.mIsCrashEnable = true;
            this.mType = EScenarioType.E_UM_NORMAL;
            this.mContext = null;
        }

        public UMAnalyticsConfig(Context context, String str, String str2) {
            this(context, str, str2, null, true);
        }

        public UMAnalyticsConfig(Context context, String str, String str2, EScenarioType eScenarioType) {
            this(context, str, str2, eScenarioType, true);
        }

        public UMAnalyticsConfig(Context context, String str, String str2, EScenarioType eScenarioType, boolean z) {
            this.mAppkey = null;
            this.mChannelId = null;
            this.mIsCrashEnable = true;
            this.mType = EScenarioType.E_UM_NORMAL;
            this.mContext = null;
            this.mContext = context;
            this.mAppkey = str;
            this.mChannelId = str2;
            this.mIsCrashEnable = z;
            if (eScenarioType != null) {
                this.mType = eScenarioType;
            }
            switch (AnalyticsConfig.getVerticalType(context)) {
                case 0:
                    this.mType = EScenarioType.E_UM_NORMAL;
                    break;
                case 1:
                    this.mType = EScenarioType.E_UM_GAME;
                    break;
                case 224:
                    this.mType = EScenarioType.E_UM_ANALYTICS_OEM;
                    break;
                case 225:
                    this.mType = EScenarioType.E_UM_GAME_OEM;
                    break;
            }
        }
    }
}
