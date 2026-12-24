package com.umeng.analytics.game;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.C1481b;
import com.umeng.analytics.MobclickAgent;
import com.umeng.analytics.pro.AbstractRunnableC1539bz;
import com.umeng.analytics.pro.C1512az;
import com.umeng.analytics.pro.C1536bw;
import com.umeng.analytics.pro.C1537bx;
import com.umeng.analytics.pro.InterfaceC1535bv;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: renamed from: com.umeng.analytics.game.c */
/* JADX INFO: compiled from: InternalGameAgent.java */
/* JADX INFO: loaded from: classes10.dex */
class C1485c implements InterfaceC1535bv {

    /* JADX INFO: renamed from: a */
    private C1481b f247a = MobclickAgent.getAgent();

    /* JADX INFO: renamed from: b */
    private C1484b f248b = null;

    /* JADX INFO: renamed from: c */
    private final int f249c = 100;

    /* JADX INFO: renamed from: d */
    private final int f250d = 1;

    /* JADX INFO: renamed from: e */
    private final int f251e = 0;

    /* JADX INFO: renamed from: f */
    private final int f252f = -1;

    /* JADX INFO: renamed from: g */
    private final int f253g = 1;

    /* JADX INFO: renamed from: h */
    private final String f254h = "level";

    /* JADX INFO: renamed from: i */
    private final String f255i = "pay";

    /* JADX INFO: renamed from: j */
    private final String f256j = "buy";

    /* JADX INFO: renamed from: k */
    private final String f257k = "use";

    /* JADX INFO: renamed from: l */
    private final String f258l = "bonus";

    /* JADX INFO: renamed from: m */
    private final String f259m = "item";

    /* JADX INFO: renamed from: n */
    private final String f260n = "cash";

    /* JADX INFO: renamed from: o */
    private final String f261o = "coin";

    /* JADX INFO: renamed from: p */
    private final String f262p = "source";

    /* JADX INFO: renamed from: q */
    private final String f263q = "amount";

    /* JADX INFO: renamed from: r */
    private final String f264r = "user_level";

    /* JADX INFO: renamed from: s */
    private final String f265s = "bonus_source";

    /* JADX INFO: renamed from: t */
    private final String f266t = "level";

    /* JADX INFO: renamed from: u */
    private final String f267u = "status";

    /* JADX INFO: renamed from: v */
    private final String f268v = "duration";

    /* JADX INFO: renamed from: w */
    private final String f269w = "curtype";

    /* JADX INFO: renamed from: x */
    private final String f270x = "orderid";

    /* JADX INFO: renamed from: y */
    private final String f271y = "UMGameAgent.init(Context) should be called before any game api";

    /* JADX INFO: renamed from: z */
    private Context f272z;

    public C1485c() {
        C1483a.f234a = true;
    }

    /* JADX INFO: renamed from: a */
    void m125a(Context context) throws Throwable {
        if (context == null) {
            C1536bw.m777e("Context is null, can't init GameAgent");
            return;
        }
        this.f272z = context.getApplicationContext();
        this.f247a.m77a(this);
        this.f248b = new C1484b(this.f272z);
        this.f247a.m65a(context, 1);
    }

    /* JADX INFO: renamed from: a */
    void m129a(boolean z) throws Throwable {
        C1536bw.m759b(String.format("Trace sleep time : %b", Boolean.valueOf(z)));
        C1483a.f234a = z;
    }

    /* JADX INFO: renamed from: a */
    void m126a(String str) {
        this.f248b.f236b = str;
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(this.f272z);
        if (sharedPreferencesM303a != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesM303a.edit();
            editorEdit.putString("userlevel", str);
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: b */
    void m131b(String str) throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
        } else {
            this.f248b.f235a = str;
            C1537bx.m785a(new AnonymousClass1(str));
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.game.c$1, reason: invalid class name */
    /* JADX INFO: compiled from: InternalGameAgent.java */
    class AnonymousClass1 extends AbstractRunnableC1539bz {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f273a;

        AnonymousClass1(String str) {
            this.f273a = str;
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() throws Throwable {
            C1485c.this.f248b.m105a(this.f273a);
            HashMap<String, Object> map = new HashMap<>();
            map.put("level", this.f273a);
            map.put("status", 0);
            if (C1485c.this.f248b.f236b != null) {
                map.put("user_level", C1485c.this.f248b.f236b);
            }
            C1485c.this.f247a.m70a(C1485c.this.f272z, "level", map);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m117a(String str, int i) throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
        } else {
            C1537bx.m785a(new AnonymousClass2(str, i));
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.game.c$2, reason: invalid class name */
    /* JADX INFO: compiled from: InternalGameAgent.java */
    class AnonymousClass2 extends AbstractRunnableC1539bz {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f275a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f276b;

        AnonymousClass2(String str, int i) {
            this.f275a = str;
            this.f276b = i;
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() throws Throwable {
            C1484b.a aVarM107b = C1485c.this.f248b.m107b(this.f275a);
            if (aVarM107b != null) {
                long jM114e = aVarM107b.m114e();
                if (jM114e <= 0) {
                    C1536bw.m759b("level duration is 0");
                    return;
                }
                HashMap<String, Object> map = new HashMap<>();
                map.put("level", this.f275a);
                map.put("status", Integer.valueOf(this.f276b));
                map.put("duration", Long.valueOf(jM114e));
                if (C1485c.this.f248b.f236b != null) {
                    map.put("user_level", C1485c.this.f248b.f236b);
                }
                C1485c.this.f247a.m70a(C1485c.this.f272z, "level", map);
                return;
            }
            C1536bw.m771d(String.format("finishLevel(or failLevel) called before startLevel", new Object[0]));
        }
    }

    /* JADX INFO: renamed from: c */
    void m133c(String str) throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
        } else {
            m117a(str, 1);
        }
    }

    /* JADX INFO: renamed from: d */
    void m134d(String str) throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
        } else {
            m117a(str, -1);
        }
    }

    /* JADX INFO: renamed from: a */
    void m121a(double d, double d2, int i) throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("cash", Long.valueOf((long) (d * 100.0d)));
        map.put("coin", Long.valueOf((long) (d2 * 100.0d)));
        map.put("source", Integer.valueOf(i));
        if (this.f248b.f236b != null) {
            map.put("user_level", this.f248b.f236b);
        }
        if (this.f248b.f235a != null) {
            map.put("level", this.f248b.f235a);
        }
        this.f247a.m70a(this.f272z, "pay", map);
    }

    /* JADX INFO: renamed from: a */
    void m124a(double d, String str, int i, double d2, int i2) throws Throwable {
        m121a(d, d2 * ((double) i), i2);
        m127a(str, i, d2);
    }

    /* JADX INFO: renamed from: a */
    void m127a(String str, int i, double d) throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("item", str);
        map.put("amount", Integer.valueOf(i));
        map.put("coin", Long.valueOf((long) (((double) i) * d * 100.0d)));
        if (this.f248b.f236b != null) {
            map.put("user_level", this.f248b.f236b);
        }
        if (this.f248b.f235a != null) {
            map.put("level", this.f248b.f235a);
        }
        this.f247a.m70a(this.f272z, "buy", map);
    }

    /* JADX INFO: renamed from: b */
    void m132b(String str, int i, double d) throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("item", str);
        map.put("amount", Integer.valueOf(i));
        map.put("coin", Long.valueOf((long) (((double) i) * d * 100.0d)));
        if (this.f248b.f236b != null) {
            map.put("user_level", this.f248b.f236b);
        }
        if (this.f248b.f235a != null) {
            map.put("level", this.f248b.f235a);
        }
        this.f247a.m70a(this.f272z, "use", map);
    }

    /* JADX INFO: renamed from: a */
    void m122a(double d, int i) throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("coin", Long.valueOf((long) (100.0d * d)));
        map.put("bonus_source", Integer.valueOf(i));
        if (this.f248b.f236b != null) {
            map.put("user_level", this.f248b.f236b);
        }
        if (this.f248b.f235a != null) {
            map.put("level", this.f248b.f235a);
        }
        this.f247a.m70a(this.f272z, "bonus", map);
    }

    /* JADX INFO: renamed from: a */
    void m128a(String str, int i, double d, int i2) throws Throwable {
        m122a(((double) i) * d, i2);
        m127a(str, i, d);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1535bv
    /* JADX INFO: renamed from: a */
    public void mo120a() throws Throwable {
        C1536bw.m759b("App resume from background");
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
        } else if (C1483a.f234a) {
            this.f248b.m108b();
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1535bv
    /* JADX INFO: renamed from: b */
    public void mo130b() throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
        } else if (C1483a.f234a) {
            this.f248b.m106a();
        }
    }

    /* JADX INFO: renamed from: a */
    void m123a(double d, String str, double d2, int i, String str2) throws Throwable {
        if (this.f272z == null) {
            C1536bw.m777e("UMGameAgent.init(Context) should be called before any game api");
            return;
        }
        if (d >= 0.0d && d2 >= 0.0d) {
            HashMap<String, Object> map = new HashMap<>();
            if (!TextUtils.isEmpty(str) && str.length() > 0 && str.length() <= 3) {
                map.put("curtype", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                try {
                    int length = str2.getBytes("UTF-8").length;
                    if (length > 0 && length <= 1024) {
                        map.put("orderid", str2);
                    }
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
            map.put("cash", Long.valueOf((long) (d * 100.0d)));
            map.put("coin", Long.valueOf((long) (d2 * 100.0d)));
            map.put("source", Integer.valueOf(i));
            if (this.f248b.f236b != null) {
                map.put("user_level", this.f248b.f236b);
            }
            if (this.f248b.f235a != null) {
                map.put("level", this.f248b.f235a);
            }
            this.f247a.m70a(this.f272z, "pay", map);
        }
    }
}
