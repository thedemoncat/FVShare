package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C1482c;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ap */
/* JADX INFO: compiled from: CacheImpl.java */
/* JADX INFO: loaded from: classes10.dex */
public final class C1502ap implements InterfaceC1506at, InterfaceC1511ay {

    /* JADX INFO: renamed from: j */
    private static Context f360j = null;

    /* JADX INFO: renamed from: q */
    private static final String f361q = "thtstart";

    /* JADX INFO: renamed from: r */
    private static final String f362r = "gkvc";

    /* JADX INFO: renamed from: s */
    private static final String f363s = "ekvc";

    /* JADX INFO: renamed from: a */
    String f364a;

    /* JADX INFO: renamed from: b */
    private C1541ca f365b;

    /* JADX INFO: renamed from: c */
    private C1516bc f366c;

    /* JADX INFO: renamed from: d */
    private C1519bf f367d;

    /* JADX INFO: renamed from: e */
    private C1518be f368e;

    /* JADX INFO: renamed from: f */
    private C1520bg f369f;

    /* JADX INFO: renamed from: g */
    private a f370g;

    /* JADX INFO: renamed from: h */
    private C1492af.a f371h;

    /* JADX INFO: renamed from: n */
    private int f376n;

    /* JADX INFO: renamed from: o */
    private int f377o;

    /* JADX INFO: renamed from: p */
    private long f378p;

    /* JADX INFO: renamed from: i */
    private long f372i = 0;

    /* JADX INFO: renamed from: k */
    private int f373k = 10;

    /* JADX INFO: renamed from: l */
    private JSONArray f374l = new JSONArray();

    /* JADX INFO: renamed from: m */
    private final int f375m = 5000;

    /* JADX INFO: renamed from: t */
    private final long f379t = 28800000;

    public C1502ap(Context context) {
        this.f365b = null;
        this.f366c = null;
        this.f367d = null;
        this.f368e = null;
        this.f369f = null;
        this.f370g = null;
        this.f371h = null;
        this.f364a = null;
        this.f376n = 0;
        this.f377o = 0;
        this.f378p = 0L;
        f360j = context;
        this.f366c = new C1516bc(context);
        this.f365b = C1541ca.m803a(context);
        this.f371h = C1492af.m183a(context).m192b();
        this.f370g = new a();
        this.f368e = C1518be.m350a(f360j);
        this.f367d = C1519bf.m362a(f360j);
        this.f369f = C1520bg.m369a(f360j, this.f366c);
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f360j);
        this.f378p = sharedPreferencesM303a.getLong("thtstart", 0L);
        this.f376n = sharedPreferencesM303a.getInt("gkvc", 0);
        this.f377o = sharedPreferencesM303a.getInt("ekvc", 0);
        this.f364a = this.f371h.m206b((String) null);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1506at
    /* JADX INFO: renamed from: a */
    public void mo255a() throws Throwable {
        if (C1533bt.m726l(f360j)) {
            m249d();
        } else {
            C1536bw.m759b("network is unavailable");
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1506at
    /* JADX INFO: renamed from: a */
    public void mo258a(Object obj) {
        if (this.f366c.m338f()) {
            this.f372i = this.f366c.m344l();
        }
        boolean z = true;
        if (obj instanceof JSONObject) {
            z = false;
            try {
                m243b((JSONObject) obj);
            } catch (Throwable th) {
            }
        }
        if (m239a(z)) {
            m249d();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m243b(JSONObject jSONObject) {
        try {
            if (2050 == jSONObject.getInt("__t")) {
                if (m247c(this.f376n)) {
                    this.f376n++;
                } else {
                    return;
                }
            } else if (2049 == jSONObject.getInt("__t")) {
                if (m247c(this.f377o)) {
                    this.f377o++;
                } else {
                    return;
                }
            }
            if (this.f374l.length() > this.f373k) {
                C1606w.m1174a(f360j).m1182a(this.f374l);
                this.f374l = new JSONArray();
            }
            if (this.f378p == 0) {
                this.f378p = System.currentTimeMillis();
            }
            this.f374l.put(jSONObject);
        } catch (Throwable th) {
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1506at
    /* JADX INFO: renamed from: b */
    public void mo260b() {
        m246c(m254a(new int[0]));
    }

    /* JADX INFO: renamed from: a */
    private void m236a(int i) {
        m246c(m254a(i, (int) (System.currentTimeMillis() - this.f366c.m345m())));
        C1537bx.m786a(new AnonymousClass1(), i);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ap$1, reason: invalid class name */
    /* JADX INFO: compiled from: CacheImpl.java */
    class AnonymousClass1 extends AbstractRunnableC1539bz {
        AnonymousClass1() {
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() throws Throwable {
            C1502ap.this.mo255a();
        }
    }

    /* JADX INFO: renamed from: c */
    private void m246c(JSONObject jSONObject) {
        C1487aa c1487aaM152a;
        if (jSONObject != null) {
            try {
                C1490ad c1490adM166a = C1490ad.m166a(f360j);
                c1490adM166a.m170a();
                try {
                    String strEncodeToString = Base64.encodeToString(new C1554cn().m892a(c1490adM166a.m173b()), 0);
                    if (!TextUtils.isEmpty(strEncodeToString)) {
                        JSONObject jSONObject2 = jSONObject.getJSONObject("header");
                        jSONObject2.put("id_tracking", strEncodeToString);
                        jSONObject.put("header", jSONObject2);
                    }
                } catch (Exception e) {
                }
                byte[] bytes = String.valueOf(jSONObject).getBytes();
                if (bytes != null && !C1531br.m684a(f360j, bytes)) {
                    if (m252e()) {
                        c1487aaM152a = C1487aa.m155b(f360j, AnalyticsConfig.getAppkey(f360j), bytes);
                    } else {
                        c1487aaM152a = C1487aa.m152a(f360j, AnalyticsConfig.getAppkey(f360j), bytes);
                    }
                    byte[] bArrM164c = c1487aaM152a.m164c();
                    C1541ca c1541caM803a = C1541ca.m803a(f360j);
                    c1541caM803a.m820g();
                    c1541caM803a.m811a(bArrM164c);
                    c1490adM166a.m175d();
                }
            } catch (Exception e2) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x047f A[Catch: Throwable -> 0x049d, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Throwable -> 0x049d, blocks: (B:59:0x01bb, B:61:0x01c3, B:63:0x01d3, B:130:0x047f), top: B:149:0x01bb, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01c3 A[Catch: Throwable -> 0x049d, TryCatch #1 {Throwable -> 0x049d, blocks: (B:59:0x01bb, B:61:0x01c3, B:63:0x01d3, B:130:0x047f), top: B:149:0x01bb, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x01d3 A[Catch: Throwable -> 0x049d, TRY_LEAVE, TryCatch #1 {Throwable -> 0x049d, blocks: (B:59:0x01bb, B:61:0x01c3, B:63:0x01d3, B:130:0x047f), top: B:149:0x01bb, outer: #4 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: a */
    protected JSONObject m254a(int... iArr) throws JSONException {
        JSONObject jSONObject;
        String string;
        try {
            if (TextUtils.isEmpty(AnalyticsConfig.getAppkey(f360j))) {
                C1536bw.m777e("Appkey is missing ,Please check AndroidManifest.xml");
                return new JSONObject();
            }
            m256a(f360j);
            JSONObject jSONObjectM1181a = C1606w.m1174a(f360j).m1181a();
            if (jSONObjectM1181a == null) {
                jSONObjectM1181a = new JSONObject();
            }
            try {
                jSONObject = jSONObjectM1181a.getJSONObject("body");
            } catch (Throwable th) {
                jSONObject = new JSONObject();
            }
            JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
            SharedPreferences sharedPreferencesM303a = C1512az.m303a(f360j);
            if (sharedPreferencesM303a != null) {
                String string2 = sharedPreferencesM303a.getString("userlevel", "");
                if (!TextUtils.isEmpty(string2)) {
                    jSONObject.put("userlevel", string2);
                }
            }
            if (this.f366c.m338f() && this.f372i != 0) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("ts", this.f372i);
                jSONObject.put("activate_msg", jSONObject3);
                jSONObject2.put("activate_msg", jSONObject3);
            }
            JSONObject jSONObject4 = new JSONObject();
            JSONObject jSONObjectM1112b = C1596m.m1083a(f360j).m1112b();
            if (jSONObjectM1112b != null && jSONObjectM1112b.length() > 0) {
                jSONObject4.put("ag", jSONObjectM1112b);
            }
            JSONObject jSONObjectM1114c = C1596m.m1083a(f360j).m1114c();
            if (jSONObjectM1114c != null && jSONObjectM1114c.length() > 0) {
                jSONObject4.put("ve_meta", jSONObjectM1114c);
            }
            if (jSONObject4.length() > 0) {
                jSONObject.put("cc", jSONObject4);
                jSONObject2.put("cc", jSONObject4);
            }
            String[] strArrM102a = C1482c.m102a(f360j);
            if (strArrM102a != null && !TextUtils.isEmpty(strArrM102a[0]) && !TextUtils.isEmpty(strArrM102a[1])) {
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("provider", strArrM102a[0]);
                jSONObject5.put("puid", strArrM102a[1]);
                if (jSONObject5.length() > 0) {
                    jSONObject.put("active_user", jSONObject5);
                    jSONObject2.put("active_user", jSONObject5);
                }
            }
            if (C1518be.m350a(f360j).m356a()) {
                m250d(jSONObject);
            }
            this.f367d.m365a(jSONObject, f360j);
            if (iArr != null && iArr.length == 2) {
                JSONObject jSONObject6 = new JSONObject();
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("interval", iArr[0] / 1000);
                jSONObject7.put("latency", iArr[1]);
                jSONObject6.put("latent", jSONObject7);
                jSONObject.put("control_policy", jSONObject6);
            }
            if (jSONObject.length() > 0) {
                jSONObjectM1181a.put("body", jSONObject);
            } else {
                try {
                    jSONObjectM1181a.remove("body");
                } catch (Throwable th2) {
                }
            }
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("appkey", AnalyticsConfig.getAppkey(f360j));
            jSONObject8.put("channel", AnalyticsConfig.getChannel(f360j));
            String strM743a = C1534bu.m743a(AnalyticsConfig.getSecretKey(f360j));
            if (!TextUtils.isEmpty(strM743a)) {
                jSONObject8.put("secret", strM743a);
            }
            jSONObject8.put("display_name", C1533bt.m737w(f360j));
            jSONObject8.put("package_name", C1533bt.m734t(f360j));
            jSONObject8.put("app_signature", C1533bt.m735u(f360j));
            if (sharedPreferencesM303a == null) {
                try {
                    sharedPreferencesM303a = C1512az.m303a(f360j);
                    if (sharedPreferencesM303a != null) {
                        string = sharedPreferencesM303a.getString("vers_name", "");
                        if (!TextUtils.isEmpty(string)) {
                            jSONObject8.put("app_version", string);
                            jSONObject8.put("version_code", sharedPreferencesM303a.getInt("vers_code", 0));
                        } else {
                            jSONObject8.put("app_version", C1533bt.m711b(f360j));
                            jSONObject8.put("version_code", Integer.parseInt(C1533bt.m704a(f360j)));
                        }
                    }
                } catch (Throwable th3) {
                    jSONObject8.put("app_version", C1533bt.m711b(f360j));
                    jSONObject8.put("version_code", Integer.parseInt(C1533bt.m704a(f360j)));
                }
            } else if (sharedPreferencesM303a != null) {
                string = sharedPreferencesM303a.getString("vers_name", "");
                if (!TextUtils.isEmpty(string)) {
                    jSONObject8.put("app_version", string);
                    jSONObject8.put("version_code", sharedPreferencesM303a.getInt("vers_code", 0));
                } else {
                    jSONObject8.put("app_version", C1533bt.m711b(f360j));
                    jSONObject8.put("version_code", Integer.parseInt(C1533bt.m704a(f360j)));
                }
            }
            if (AnalyticsConfig.mWrapperType != null && AnalyticsConfig.mWrapperVersion != null) {
                jSONObject8.put("wrapper_type", AnalyticsConfig.mWrapperType);
                jSONObject8.put("wrapper_version", AnalyticsConfig.mWrapperVersion);
            }
            jSONObject8.put("sdk_type", "Android");
            jSONObject8.put("sdk_version", AnalyticsConfig.getSDKVersion(f360j));
            jSONObject8.put("vertical_type", AnalyticsConfig.getVerticalType(f360j));
            jSONObject8.put("idmd5", C1533bt.m716d(f360j));
            jSONObject8.put("cpu", C1533bt.m703a());
            jSONObject8.put("os", "Android");
            jSONObject8.put("os_version", Build.VERSION.RELEASE);
            int[] iArrM732r = C1533bt.m732r(f360j);
            if (iArrM732r != null) {
                jSONObject8.put("resolution", iArrM732r[1] + "*" + iArrM732r[0]);
            }
            jSONObject8.put("mc", C1533bt.m731q(f360j));
            jSONObject8.put("device_id", C1533bt.m714c(f360j));
            jSONObject8.put("device_model", Build.MODEL);
            jSONObject8.put("device_board", Build.BOARD);
            jSONObject8.put("device_brand", Build.BRAND);
            jSONObject8.put("device_manutime", Build.TIME);
            jSONObject8.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject8.put("device_manuid", Build.ID);
            jSONObject8.put("device_name", Build.DEVICE);
            String strM738x = C1533bt.m738x(f360j);
            if (!TextUtils.isEmpty(strM738x)) {
                jSONObject8.put("sub_os_name", strM738x);
            }
            String strM739y = C1533bt.m739y(f360j);
            if (!TextUtils.isEmpty(strM739y)) {
                jSONObject8.put("sub_os_version", strM739y);
            }
            Object[] objArrM724j = C1533bt.m724j(f360j);
            if ("Wi-Fi".equals(objArrM724j[0])) {
                jSONObject8.put("access", "wifi");
            } else if ("2G/3G".equals(objArrM724j[0])) {
                jSONObject8.put("access", "2G/3G");
            } else {
                jSONObject8.put("access", "unknow");
            }
            if (!"".equals(objArrM724j[1])) {
                jSONObject8.put("access_subtype", objArrM724j[1]);
            }
            String strM717e = C1533bt.m717e(f360j);
            if (!TextUtils.isEmpty(strM717e)) {
                jSONObject8.put("mccmnc", strM717e);
            } else {
                jSONObject8.put("mccmnc", "");
            }
            Object[] objArrM729o = C1533bt.m729o(f360j);
            jSONObject8.put("country", objArrM729o[0]);
            jSONObject8.put("language", objArrM729o[1]);
            jSONObject8.put("timezone", C1533bt.m727m(f360j));
            jSONObject8.put("carrier", C1533bt.m722h(f360j));
            try {
                jSONObject8.put("successful_requests", sharedPreferencesM303a.getInt("successful_request", 0));
                jSONObject8.put("failed_requests", sharedPreferencesM303a.getInt("failed_requests", 0));
                jSONObject8.put("req_time", sharedPreferencesM303a.getInt("last_request_spent_ms", 0));
            } catch (Exception e) {
            }
            try {
                C1525bl c1525blM188a = C1492af.m183a(f360j).m188a();
                if (c1525blM188a != null) {
                    jSONObject8.put("imprint", Base64.encodeToString(new C1554cn().m892a(c1525blM188a), 0));
                }
            } catch (Exception e2) {
            }
            jSONObjectM1181a.put("header", jSONObject8);
            if (jSONObject8.has("sdk_version")) {
                jSONObject2.put("sdk_version", jSONObject8.getString("sdk_version"));
            }
            if (jSONObject8.has("device_id")) {
                jSONObject2.put("device_id", jSONObject8.getString("device_id"));
            }
            if (jSONObject8.has("device_model")) {
                jSONObject2.put("device_model", jSONObject8.getString("device_model"));
            }
            if (jSONObject8.has("version")) {
                jSONObject2.put("version", jSONObject8.getInt("version_code"));
            }
            if (jSONObject8.has("appkey")) {
                jSONObject2.put("appkey", jSONObject8.getString("appkey"));
            }
            if (jSONObject8.has("channel")) {
                jSONObject2.put("channel", jSONObject8.getString("channel"));
            }
            if (!m259a(jSONObject8)) {
                jSONObjectM1181a = null;
            }
            if (C1536bw.f672a && jSONObject2.length() > 0) {
                C1536bw.m759b(String.valueOf(jSONObject2));
            }
            if (sharedPreferencesM303a != null) {
                try {
                    SharedPreferences.Editor editorEdit = sharedPreferencesM303a.edit();
                    editorEdit.remove("vers_name");
                    editorEdit.remove("vers_code");
                    editorEdit.remove("vers_date");
                    editorEdit.remove("vers_pre_version");
                    editorEdit.commit();
                    return jSONObjectM1181a;
                } catch (Throwable th4) {
                    return jSONObjectM1181a;
                }
            }
            return jSONObjectM1181a;
        } catch (Throwable th5) {
            C1541ca.m803a(f360j).m820g();
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: d */
    private void m250d(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put(C1518be.m350a(f360j).m361f(), C1518be.m350a(f360j).m360e());
        jSONObject.put("group_info", jSONObject2);
    }

    /* JADX INFO: renamed from: a */
    private String[] m240a(SharedPreferences.Editor editor, SharedPreferences sharedPreferences, String str, String str2) {
        String string = sharedPreferences.getString("pre_version", "");
        String string2 = sharedPreferences.getString("pre_date", "");
        String string3 = sharedPreferences.getString("cur_version", "");
        String strM711b = C1533bt.m711b(f360j);
        if (string3.equals(strM711b)) {
            string3 = string;
        } else {
            string2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
            editor.putString("pre_version", string3);
            editor.putString("pre_date", string2);
            editor.putString("cur_version", strM711b);
            editor.commit();
        }
        return new String[]{string3, string2};
    }

    /* JADX INFO: renamed from: a */
    private void m238a(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            str = "0";
        }
        jSONObject.put("$pr_ve", str);
        if (TextUtils.isEmpty(str2)) {
            str2 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
        }
        jSONObject.put("$ud_da", str2);
    }

    /* JADX INFO: renamed from: a */
    public boolean m259a(JSONObject jSONObject) {
        return (TextUtils.isEmpty("device_id") || TextUtils.isEmpty("mc") || TextUtils.isEmpty("resolution") || TextUtils.isEmpty("appkey") || TextUtils.isEmpty("channel") || TextUtils.isEmpty("app_signature") || TextUtils.isEmpty("package_name") || TextUtils.isEmpty("app_version")) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m239a(boolean z) throws Throwable {
        if (!C1533bt.m726l(f360j)) {
            C1536bw.m777e("network is unavailable");
            return false;
        }
        if (this.f366c.m338f()) {
            return true;
        }
        return this.f370g.m265b(z).mo790a(z);
    }

    /* JADX INFO: renamed from: d */
    private void m249d() {
        try {
            if (this.f365b.m821h()) {
                C1514ba c1514ba = new C1514ba(f360j, this.f366c);
                c1514ba.m318a(this);
                if (this.f367d.m368d()) {
                    c1514ba.m321b(true);
                }
                c1514ba.m317a();
                return;
            }
            JSONObject jSONObjectM254a = m254a(new int[0]);
            if (jSONObjectM254a != null && jSONObjectM254a.length() > 0) {
                C1514ba c1514ba2 = new C1514ba(f360j, this.f366c);
                c1514ba2.m318a(this);
                if (this.f367d.m368d()) {
                    c1514ba2.m321b(true);
                }
                c1514ba2.m319a(jSONObjectM254a);
                c1514ba2.m320a(m252e());
                c1514ba2.m317a();
            }
        } catch (Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private boolean m252e() {
        switch (this.f371h.m208c(-1)) {
            case -1:
                return AnalyticsConfig.sEncrypt;
            case 0:
            default:
                return false;
            case 1:
                return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m242b(int i) {
        m236a(i);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1511ay
    /* JADX INFO: renamed from: a */
    public void mo257a(C1492af.a aVar) throws Throwable {
        this.f368e.mo257a(aVar);
        this.f367d.mo257a(aVar);
        this.f369f.mo257a(aVar);
        this.f370g.m263a(aVar);
        this.f364a = C1492af.m183a(f360j).m192b().m206b((String) null);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ap$a */
    /* JADX INFO: compiled from: CacheImpl.java */
    public class a {

        /* JADX INFO: renamed from: b */
        private C1538by.h f382b;

        /* JADX INFO: renamed from: c */
        private int f383c;

        /* JADX INFO: renamed from: d */
        private int f384d;

        /* JADX INFO: renamed from: e */
        private int f385e = -1;

        /* JADX INFO: renamed from: f */
        private int f386f = -1;

        public a() {
            this.f383c = -1;
            this.f384d = -1;
            int[] iArrM204a = C1502ap.this.f371h.m204a(-1, -1);
            this.f383c = iArrM204a[0];
            this.f384d = iArrM204a[1];
        }

        /* JADX INFO: renamed from: a */
        protected void m264a(boolean z) {
            int iM210d = 0;
            if (C1502ap.this.f367d.m368d()) {
                this.f382b = (this.f382b instanceof C1538by.b) && this.f382b.mo791a() ? this.f382b : new C1538by.b(C1502ap.this.f366c, C1502ap.this.f367d);
                return;
            }
            if (!((this.f382b instanceof C1538by.c) && this.f382b.mo791a())) {
                if (z && C1502ap.this.f369f.m370a()) {
                    this.f382b = new C1538by.c((int) C1502ap.this.f369f.m371b());
                    C1502ap.this.m242b((int) C1502ap.this.f369f.m371b());
                    return;
                }
                if (!C1536bw.f672a || !C1502ap.this.f371h.m207b()) {
                    if (C1502ap.this.f368e.m356a() && "RPT".equals(C1502ap.this.f368e.m361f())) {
                        if (C1502ap.this.f368e.m357b() == 6) {
                            if (C1502ap.this.f371h.m203a()) {
                                iM210d = C1502ap.this.f371h.m210d(90000);
                            } else if (this.f384d > 0) {
                                iM210d = this.f384d;
                            } else {
                                iM210d = this.f386f;
                            }
                        }
                        this.f382b = m261b(C1502ap.this.f368e.m357b(), iM210d);
                        return;
                    }
                    int i = this.f385e;
                    int i2 = this.f386f;
                    if (this.f383c != -1) {
                        i = this.f383c;
                        i2 = this.f384d;
                    }
                    this.f382b = m261b(i, i2);
                    return;
                }
                this.f382b = new C1538by.a(C1502ap.this.f366c);
            }
        }

        /* JADX INFO: renamed from: b */
        public C1538by.h m265b(boolean z) {
            m264a(z);
            return this.f382b;
        }

        /* JADX INFO: renamed from: b */
        private C1538by.h m261b(int i, int i2) {
            switch (i) {
                case 0:
                    return this.f382b instanceof C1538by.g ? this.f382b : new C1538by.g();
                case 1:
                    return this.f382b instanceof C1538by.d ? this.f382b : new C1538by.d();
                case 2:
                case 3:
                case 7:
                default:
                    return this.f382b instanceof C1538by.d ? this.f382b : new C1538by.d();
                case 4:
                    return this.f382b instanceof C1538by.f ? this.f382b : new C1538by.f(C1502ap.this.f366c);
                case 5:
                    return this.f382b instanceof C1538by.i ? this.f382b : new C1538by.i(C1502ap.f360j);
                case 6:
                    if (this.f382b instanceof C1538by.e) {
                        C1538by.h hVar = this.f382b;
                        ((C1538by.e) hVar).m793a(i2);
                        return hVar;
                    }
                    return new C1538by.e(C1502ap.this.f366c, i2);
                case 8:
                    return this.f382b instanceof C1538by.j ? this.f382b : new C1538by.j(C1502ap.this.f366c);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m262a(int i, int i2) {
            this.f385e = i;
            this.f386f = i2;
        }

        /* JADX INFO: renamed from: a */
        public void m263a(C1492af.a aVar) {
            int[] iArrM204a = aVar.m204a(-1, -1);
            this.f383c = iArrM204a[0];
            this.f384d = iArrM204a[1];
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m247c(int i) {
        if (this.f378p == 0) {
            return true;
        }
        if (System.currentTimeMillis() - this.f378p <= 28800000) {
            return i <= 5000;
        }
        m253f();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public void m256a(Context context) {
        try {
            if (f360j == null) {
                f360j = context;
            }
            if (this.f374l.length() > 0) {
                C1606w.m1174a(f360j).m1182a(this.f374l);
                this.f374l = new JSONArray();
            }
            C1512az.m303a(f360j).edit().putLong("thtstart", this.f378p).putInt("gkvc", this.f376n).putInt("ekvc", this.f377o).commit();
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: f */
    private void m253f() {
        this.f376n = 0;
        this.f377o = 0;
        this.f378p = System.currentTimeMillis();
    }
}
