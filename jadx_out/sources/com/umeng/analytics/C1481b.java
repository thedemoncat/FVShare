package com.umeng.analytics;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.pro.AbstractRunnableC1539bz;
import com.umeng.analytics.pro.C1501ao;
import com.umeng.analytics.pro.C1503aq;
import com.umeng.analytics.pro.C1504ar;
import com.umeng.analytics.pro.C1505as;
import com.umeng.analytics.pro.C1512az;
import com.umeng.analytics.pro.C1515bb;
import com.umeng.analytics.pro.C1517bd;
import com.umeng.analytics.pro.C1531br;
import com.umeng.analytics.pro.C1533bt;
import com.umeng.analytics.pro.C1536bw;
import com.umeng.analytics.pro.C1537bx;
import com.umeng.analytics.pro.C1606w;
import com.umeng.analytics.pro.InterfaceC1510ax;
import com.umeng.analytics.pro.InterfaceC1535bv;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.microedition.khronos.opengles.GL10;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.b */
/* JADX INFO: compiled from: InternalAgent.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1481b implements InterfaceC1510ax {

    /* JADX INFO: renamed from: j */
    private static final String f203j = "sp";

    /* JADX INFO: renamed from: a */
    private Context f204a;

    /* JADX INFO: renamed from: b */
    private InterfaceC1535bv f205b;

    /* JADX INFO: renamed from: c */
    private C1504ar f206c;

    /* JADX INFO: renamed from: d */
    private C1517bd f207d;

    /* JADX INFO: renamed from: e */
    private C1515bb f208e;

    /* JADX INFO: renamed from: f */
    private C1505as f209f;

    /* JADX INFO: renamed from: g */
    private Object f210g;

    /* JADX INFO: renamed from: h */
    private C1503aq f211h;

    /* JADX INFO: renamed from: i */
    private C1501ao f212i;

    /* JADX INFO: renamed from: k */
    private boolean f213k;

    /* JADX INFO: renamed from: l */
    private JSONObject f214l;

    /* JADX INFO: renamed from: m */
    private boolean f215m;

    /* synthetic */ C1481b(AnonymousClass1 anonymousClass1) {
        this();
    }

    private C1481b() {
        this.f204a = null;
        this.f206c = new C1504ar();
        this.f207d = new C1517bd();
        this.f208e = new C1515bb();
        this.f209f = null;
        this.f210g = new Object();
        this.f211h = null;
        this.f212i = null;
        this.f213k = false;
        this.f214l = null;
        this.f215m = false;
        this.f206c.m271a(this);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.b$a */
    /* JADX INFO: compiled from: InternalAgent.java */
    private static class a {

        /* JADX INFO: renamed from: a */
        private static final C1481b f226a = new C1481b(null);

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C1481b m53a() {
        return a.f226a;
    }

    /* JADX INFO: renamed from: g */
    private synchronized void m58g(Context context) {
        if (context != null) {
            try {
                if (Build.VERSION.SDK_INT > 13 && !this.f215m) {
                    this.f215m = true;
                    C1537bx.m787b(new AnonymousClass1(context));
                }
                if (!this.f213k) {
                    this.f204a = context.getApplicationContext();
                    this.f213k = true;
                    if (this.f209f == null) {
                        synchronized (this.f210g) {
                            this.f209f = new C1505as(this.f204a);
                        }
                    }
                    this.f211h = C1503aq.m267b(this.f204a);
                }
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.b$1, reason: invalid class name */
    /* JADX INFO: compiled from: InternalAgent.java */
    class AnonymousClass1 extends AbstractRunnableC1539bz {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f216a;

        AnonymousClass1(Context context) {
            this.f216a = context;
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            if (this.f216a instanceof Activity) {
                C1481b.this.f212i = new C1501ao((Activity) this.f216a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m78a(String str) {
        if (!AnalyticsConfig.ACTIVITY_DURATION_OPEN) {
            try {
                if (this.f207d != null) {
                    this.f207d.m348a(str);
                }
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    void m87b(String str) {
        if (!AnalyticsConfig.ACTIVITY_DURATION_OPEN) {
            try {
                if (this.f207d != null) {
                    this.f207d.m349b(str);
                }
            } catch (Throwable th) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m77a(InterfaceC1535bv interfaceC1535bv) {
        this.f205b = interfaceC1535bv;
    }

    /* JADX INFO: renamed from: a */
    public void m65a(Context context, int i) {
        AnalyticsConfig.m47a(context, i);
    }

    /* JADX INFO: renamed from: a */
    void m64a(Context context) {
        try {
            if (context == null) {
                C1536bw.m777e("unexpected null context in onResume");
                return;
            }
            if (AnalyticsConfig.ACTIVITY_DURATION_OPEN && this.f207d != null) {
                this.f207d.m348a(context.getClass().getName());
            }
            if (!this.f213k || !this.f215m) {
                m58g(context);
            }
            C1537bx.m785a(new AnonymousClass2(context));
        } catch (Throwable th) {
            C1536bw.m779e("Exception occurred in Mobclick.onResume(). ", th);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.b$2, reason: invalid class name */
    /* JADX INFO: compiled from: InternalAgent.java */
    class AnonymousClass2 extends AbstractRunnableC1539bz {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f218a;

        AnonymousClass2(Context context) {
            this.f218a = context;
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            C1481b.this.m59h(this.f218a.getApplicationContext());
        }
    }

    /* JADX INFO: renamed from: b */
    void m85b(Context context) {
        try {
            if (context == null) {
                C1536bw.m777e("unexpected null context in onPause");
                return;
            }
            if (AnalyticsConfig.ACTIVITY_DURATION_OPEN && this.f207d != null) {
                this.f207d.m349b(context.getClass().getName());
            }
            if (!this.f213k || !this.f215m) {
                m58g(context);
            }
            C1537bx.m785a(new AnonymousClass3(context));
        } catch (Throwable th) {
            if (C1536bw.f672a) {
                C1536bw.m779e("Exception occurred in Mobclick.onRause(). ", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.b$3, reason: invalid class name */
    /* JADX INFO: compiled from: InternalAgent.java */
    class AnonymousClass3 extends AbstractRunnableC1539bz {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f220a;

        AnonymousClass3(Context context) {
            this.f220a = context;
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            C1481b.this.m60i(this.f220a.getApplicationContext());
        }
    }

    /* JADX INFO: renamed from: b */
    public C1515bb m83b() {
        return this.f208e;
    }

    /* JADX INFO: renamed from: a */
    public void m70a(Context context, String str, HashMap<String, Object> map) throws Throwable {
        try {
            if (!this.f213k || !this.f215m) {
                m58g(context);
            }
            if (this.f209f != null) {
                this.f209f.m287b(str, map);
            }
        } catch (Throwable th) {
            if (C1536bw.f672a) {
                C1536bw.m781e(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m67a(Context context, String str) {
        if (!TextUtils.isEmpty(str)) {
            if (context == null) {
                C1536bw.m777e("unexpected null context in reportError");
                return;
            }
            try {
                if (!this.f213k || !this.f215m) {
                    m58g(context);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ts", System.currentTimeMillis());
                jSONObject.put("error_source", 2);
                jSONObject.put("context", str);
                C1606w.m1174a(this.f204a).m1184a(C1515bb.m325a(), jSONObject.toString(), 2);
            } catch (Throwable th) {
                if (C1536bw.f672a) {
                    C1536bw.m781e(th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m73a(Context context, Throwable th) {
        if (context != null && th != null) {
            try {
                m67a(this.f204a, C1531br.m682a(th));
            } catch (Throwable th2) {
                if (C1536bw.f672a) {
                    C1536bw.m781e(th2);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m59h(Context context) {
        try {
            if (this.f204a == null && context != null) {
                this.f204a = context.getApplicationContext();
            }
            if (this.f208e != null) {
                this.f208e.m332c(this.f204a == null ? context.getApplicationContext() : this.f204a);
            }
            if (this.f205b != null) {
                this.f205b.mo120a();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m60i(Context context) {
        try {
            if (this.f204a == null && context != null) {
                this.f204a = context.getApplicationContext();
            }
            if (this.f204a != null) {
                if (this.f208e != null) {
                    this.f208e.m333d(this.f204a);
                }
                C1517bd.m346a(this.f204a);
                C1501ao.m228a(this.f204a);
                if (this.f211h != null) {
                    this.f211h.m268a(this.f204a).m256a(this.f204a);
                }
            }
            if (this.f205b != null) {
                this.f205b.mo130b();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: c */
    void m90c(Context context) {
        try {
            if (!this.f213k || !this.f215m) {
                m58g(context);
            }
            if (this.f211h != null) {
                this.f211h.mo255a();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75a(Context context, List<String> list, int i, String str) {
    }

    /* JADX INFO: renamed from: a */
    public void m69a(Context context, String str, String str2, long j, int i) {
        try {
            if (!this.f213k || !this.f215m) {
                m58g(context);
            }
            synchronized (this.f210g) {
                if (this.f209f != null) {
                    this.f209f.m283a(str, str2, j, i);
                }
            }
        } catch (Throwable th) {
            if (C1536bw.f672a) {
                C1536bw.m781e(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m72a(Context context, String str, Map<String, Object> map, long j) {
        try {
            if (!this.f213k || !this.f215m) {
                m58g(context);
            }
            if (this.f209f != null) {
                this.f209f.m285a(str, map, j);
            }
        } catch (Throwable th) {
            if (C1536bw.f672a) {
                C1536bw.m781e(th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m71a(Context context, String str, Map<String, Object> map) {
    }

    /* JADX INFO: renamed from: d */
    void m94d(Context context) {
        try {
            if (this.f212i != null) {
                this.f212i.m234b();
            }
            if (this.f207d != null) {
                this.f207d.m347a();
            }
            if (context != null) {
                m60i(context);
                C1512az.m303a(context).edit().commit();
            } else if (this.f204a != null) {
                m60i(this.f204a);
                C1512az.m303a(this.f204a).edit().commit();
            }
            C1537bx.m784a();
        } catch (Throwable th) {
            if (C1536bw.f672a) {
                th.printStackTrace();
            }
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1510ax
    /* JADX INFO: renamed from: a */
    public void mo80a(Throwable th) throws Throwable {
        try {
            if (this.f207d != null) {
                this.f207d.m347a();
            }
            if (this.f212i != null) {
                this.f212i.m234b();
            }
            if (this.f204a != null) {
                if (th != null && this.f211h != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put("error_source", 1);
                    jSONObject.put("context", C1531br.m682a(th));
                    C1606w.m1174a(this.f204a).m1184a(C1515bb.m325a(), jSONObject.toString(), 1);
                }
                m60i(this.f204a);
                C1512az.m303a(this.f204a).edit().commit();
            }
            C1537bx.m784a();
        } catch (Throwable th2) {
            if (C1536bw.f672a) {
                C1536bw.m779e("Exception in onAppCrash", th2);
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.b$4, reason: invalid class name */
    /* JADX INFO: compiled from: InternalAgent.java */
    class AnonymousClass4 extends AbstractRunnableC1539bz {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f222a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f223b;

        AnonymousClass4(String str, String str2) {
            this.f222a = str;
            this.f223b = str2;
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            String[] strArrM102a = C1482c.m102a(C1481b.this.f204a);
            if (strArrM102a == null || !this.f222a.equals(strArrM102a[0]) || !this.f223b.equals(strArrM102a[1])) {
                if (C1481b.this.f211h != null) {
                    C1481b.this.f211h.m268a(C1481b.this.f204a).m256a(C1481b.this.f204a);
                }
                boolean zM334e = C1481b.this.m83b().m334e(C1481b.this.f204a);
                C1503aq.m267b(C1481b.this.f204a).mo260b();
                if (zM334e) {
                    C1481b.this.m83b().m335f(C1481b.this.f204a);
                }
                C1482c.m101a(C1481b.this.f204a, this.f222a, this.f223b);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m79a(String str, String str2) {
        try {
            C1537bx.m785a(new AnonymousClass4(str, str2));
        } catch (Throwable th) {
            if (C1536bw.f672a) {
                C1536bw.m779e(" Excepthon  in  onProfileSignIn", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.b$5, reason: invalid class name */
    /* JADX INFO: compiled from: InternalAgent.java */
    class AnonymousClass5 extends AbstractRunnableC1539bz {
        AnonymousClass5() {
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            String[] strArrM102a = C1482c.m102a(C1481b.this.f204a);
            if (strArrM102a != null && !TextUtils.isEmpty(strArrM102a[0]) && !TextUtils.isEmpty(strArrM102a[1])) {
                if (C1481b.this.f211h != null) {
                    C1481b.this.f211h.m268a(C1481b.this.f204a).m256a(C1481b.this.f204a);
                }
                boolean zM334e = C1481b.this.m83b().m334e(C1481b.this.f204a);
                C1503aq.m267b(C1481b.this.f204a).mo260b();
                if (zM334e) {
                    C1481b.this.m83b().m335f(C1481b.this.f204a);
                }
                C1482c.m103b(C1481b.this.f204a);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    void m89c() {
        try {
            C1537bx.m785a(new AnonymousClass5());
        } catch (Throwable th) {
            if (C1536bw.f672a) {
                C1536bw.m779e(" Excepthon  in  onProfileSignOff", th);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m82a(boolean z) {
        AnalyticsConfig.CATCH_EXCEPTION = z;
    }

    /* JADX INFO: renamed from: a */
    void m81a(GL10 gl10) {
        String[] strArrM709a = C1533bt.m709a(gl10);
        if (strArrM709a.length == 2) {
            AnalyticsConfig.GPU_VENDER = strArrM709a[0];
            AnalyticsConfig.GPU_RENDERER = strArrM709a[1];
        }
    }

    /* JADX INFO: renamed from: b */
    void m88b(boolean z) {
        AnalyticsConfig.ACTIVITY_DURATION_OPEN = z;
    }

    /* JADX INFO: renamed from: c */
    void m92c(boolean z) {
        C1480a.f180d = z;
    }

    /* JADX INFO: renamed from: d */
    void m95d(boolean z) {
        C1536bw.f672a = z;
    }

    /* JADX INFO: renamed from: e */
    void m97e(boolean z) {
        AnalyticsConfig.m50a(z);
    }

    /* JADX INFO: renamed from: a */
    void m62a(double d, double d2) {
        if (AnalyticsConfig.f163a == null) {
            AnalyticsConfig.f163a = new double[2];
        }
        AnalyticsConfig.f163a[0] = d;
        AnalyticsConfig.f163a[1] = d2;
    }

    /* JADX INFO: renamed from: a */
    void m63a(long j) {
        AnalyticsConfig.sLatentWindow = ((int) j) * 1000;
    }

    /* JADX INFO: renamed from: a */
    void m66a(Context context, MobclickAgent.EScenarioType eScenarioType) {
        if (context != null) {
            this.f204a = context.getApplicationContext();
        }
        if (eScenarioType != null) {
            m65a(this.f204a, eScenarioType.toValue());
        }
    }

    /* JADX INFO: renamed from: b */
    void m86b(Context context, String str) {
        if (context != null) {
            this.f204a = context.getApplicationContext();
        }
        AnalyticsConfig.m51b(this.f204a, str);
    }

    /* JADX INFO: renamed from: a */
    void m76a(MobclickAgent.UMAnalyticsConfig uMAnalyticsConfig) {
        if (uMAnalyticsConfig.mContext != null) {
            this.f204a = uMAnalyticsConfig.mContext.getApplicationContext();
        }
        if (!TextUtils.isEmpty(uMAnalyticsConfig.mAppkey)) {
            AnalyticsConfig.m48a(uMAnalyticsConfig.mContext, uMAnalyticsConfig.mAppkey);
            if (!TextUtils.isEmpty(uMAnalyticsConfig.mChannelId)) {
                AnalyticsConfig.m49a(uMAnalyticsConfig.mChannelId);
            }
            AnalyticsConfig.CATCH_EXCEPTION = uMAnalyticsConfig.mIsCrashEnable;
            m66a(this.f204a, uMAnalyticsConfig.mType);
            return;
        }
        C1536bw.m777e("the appkey is null!");
    }

    /* JADX INFO: renamed from: b */
    void m84b(long j) {
        AnalyticsConfig.kContinueSessionMillis = j;
    }

    /* JADX INFO: renamed from: a */
    public void m68a(Context context, String str, Object obj) {
    }

    /* JADX INFO: renamed from: c */
    public void m91c(Context context, String str) {
    }

    /* JADX INFO: renamed from: d */
    public Object m93d(Context context, String str) {
        if (this.f204a == null && context != null) {
            this.f204a = context.getApplicationContext();
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public String m96e(Context context) {
        if (this.f204a == null && context != null) {
            this.f204a = context.getApplicationContext();
            return null;
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private JSONObject m61j(Context context) {
        if (this.f204a == null && context != null) {
            this.f204a = context.getApplicationContext();
        }
        try {
            String string = C1512az.m303a(this.f204a).getString("sp", null);
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(string);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public void m98f(Context context) {
        if (this.f204a == null && context != null) {
            this.f204a = context.getApplicationContext();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m74a(Context context, List<String> list) throws Throwable {
        try {
            if (!this.f213k || !this.f215m) {
                m58g(context);
            }
            if (this.f209f != null) {
                this.f209f.m282a(context, list);
            }
        } catch (Throwable th) {
            C1536bw.m781e(th);
        }
    }
}
