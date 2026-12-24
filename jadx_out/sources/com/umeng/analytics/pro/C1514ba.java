package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.umeng.analytics.AnalyticsConfig;
import java.io.File;
import java.io.FileInputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ba */
/* JADX INFO: compiled from: Sender.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1514ba {

    /* JADX INFO: renamed from: a */
    private static final int f419a = 1;

    /* JADX INFO: renamed from: b */
    private static final int f420b = 2;

    /* JADX INFO: renamed from: c */
    private static final int f421c = 3;

    /* JADX INFO: renamed from: g */
    private static Context f422g;

    /* JADX INFO: renamed from: d */
    private C1490ad f423d;

    /* JADX INFO: renamed from: e */
    private C1492af f424e;

    /* JADX INFO: renamed from: h */
    private C1516bc f426h;

    /* JADX INFO: renamed from: i */
    private C1508av f427i;

    /* JADX INFO: renamed from: j */
    private JSONObject f428j;

    /* JADX INFO: renamed from: l */
    private boolean f430l;

    /* JADX INFO: renamed from: f */
    private final int f425f = 1;

    /* JADX INFO: renamed from: k */
    private boolean f429k = false;

    public C1514ba(Context context, C1516bc c1516bc) {
        this.f423d = C1490ad.m166a(context);
        this.f424e = C1492af.m183a(context);
        f422g = context;
        this.f426h = c1516bc;
        this.f427i = new C1508av(context);
        this.f427i.m297a(this.f426h);
    }

    /* JADX INFO: renamed from: a */
    public void m319a(JSONObject jSONObject) {
        this.f428j = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m320a(boolean z) {
        this.f429k = z;
    }

    /* JADX INFO: renamed from: b */
    public void m321b(boolean z) {
        this.f430l = z;
    }

    /* JADX INFO: renamed from: a */
    public void m318a(InterfaceC1511ay interfaceC1511ay) {
        this.f424e.m190a(interfaceC1511ay);
    }

    /* JADX INFO: renamed from: a */
    public void m317a() {
        try {
            if (this.f428j != null) {
                m316c();
            } else {
                m313b();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ba$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sender.java */
    class AnonymousClass1 implements C1541ca.b {
        AnonymousClass1() {
        }

        @Override // com.umeng.analytics.pro.C1541ca.b
        /* JADX INFO: renamed from: a */
        public void mo322a(File file) {
        }

        @Override // com.umeng.analytics.pro.C1541ca.b
        /* JADX INFO: renamed from: b */
        public boolean mo323b(File file) throws Throwable {
            FileInputStream fileInputStream;
            try {
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArrM750b = C1534bu.m750b(fileInputStream);
                        C1534bu.m751c(fileInputStream);
                        byte[] bArrM298a = C1514ba.this.f427i.m298a(bArrM750b);
                        return C1514ba.this.f430l || (bArrM298a == null ? 1 : C1514ba.this.m311a(bArrM298a)) != 1;
                    } catch (Throwable th) {
                        th = th;
                        C1534bu.m751c(fileInputStream);
                        throw th;
                    }
                } catch (Exception e) {
                    return false;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        }

        @Override // com.umeng.analytics.pro.C1541ca.b
        /* JADX INFO: renamed from: c */
        public void mo324c(File file) {
            C1514ba.this.f426h.m343k();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m313b() {
        C1541ca.m803a(f422g).m822i().m823a(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: c */
    private void m316c() {
        C1487aa c1487aaM155b;
        int iM311a;
        try {
            this.f423d.m170a();
            try {
                String strEncodeToString = Base64.encodeToString(new C1554cn().m892a(this.f423d.m173b()), 0);
                if (!TextUtils.isEmpty(strEncodeToString)) {
                    JSONObject jSONObject = this.f428j.getJSONObject("header");
                    jSONObject.put("id_tracking", strEncodeToString);
                    this.f428j.put("header", jSONObject);
                }
            } catch (Exception e) {
            }
            byte[] bytes = String.valueOf(this.f428j).getBytes();
            if (bytes != null && !C1531br.m684a(f422g, bytes)) {
                if (!this.f429k) {
                    c1487aaM155b = C1487aa.m152a(f422g, AnalyticsConfig.getAppkey(f422g), bytes);
                } else {
                    c1487aaM155b = C1487aa.m155b(f422g, AnalyticsConfig.getAppkey(f422g), bytes);
                }
                byte[] bArrM164c = c1487aaM155b.m164c();
                C1541ca.m803a(f422g).m820g();
                byte[] bArrM298a = this.f427i.m298a(bArrM164c);
                if (bArrM298a == null) {
                    iM311a = 1;
                } else {
                    iM311a = m311a(bArrM298a);
                }
                switch (iM311a) {
                    case 1:
                        if (!this.f430l) {
                            C1541ca.m803a(f422g).m811a(bArrM164c);
                        }
                        break;
                    case 2:
                        this.f423d.m175d();
                        this.f426h.m343k();
                        break;
                    case 3:
                        this.f426h.m343k();
                        break;
                    default:
                        break;
                }
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public int m311a(byte[] bArr) {
        C1527bn c1527bn = new C1527bn();
        try {
            new C1548ch(new C1563cw.a()).m880a(c1527bn, bArr);
            if (c1527bn.f599a == 1) {
                this.f424e.m193b(c1527bn.m583i());
                this.f424e.m195d();
            }
            C1536bw.m765c("send log:" + c1527bn.m580f());
        } catch (Throwable th) {
        }
        return c1527bn.f599a == 1 ? 2 : 3;
    }
}
