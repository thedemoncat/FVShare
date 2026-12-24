package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.m */
/* JADX INFO: compiled from: UMCCAggregatedManager.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1596m {

    /* JADX INFO: renamed from: i */
    private static final int f934i = 48;

    /* JADX INFO: renamed from: j */
    private static final int f935j = 49;

    /* JADX INFO: renamed from: k */
    private static Context f936k;

    /* JADX INFO: renamed from: a */
    private C1591h f937a;

    /* JADX INFO: renamed from: b */
    private C1598o f938b;

    /* JADX INFO: renamed from: c */
    private C1599p f939c;

    /* JADX INFO: renamed from: d */
    private boolean f940d;

    /* JADX INFO: renamed from: e */
    private boolean f941e;

    /* JADX INFO: renamed from: f */
    private long f942f;

    /* JADX INFO: renamed from: g */
    private final String f943g;

    /* JADX INFO: renamed from: h */
    private final String f944h;

    /* JADX INFO: renamed from: l */
    private List<String> f945l;

    /* JADX INFO: renamed from: m */
    private a f946m;

    /* JADX INFO: renamed from: n */
    private final Thread f947n;

    /* synthetic */ C1596m(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$b */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    private static class b {

        /* JADX INFO: renamed from: a */
        private static final C1596m f965a = new C1596m(null);

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$1, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass1 implements Runnable {
        AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Looper.prepare();
            if (C1596m.this.f946m == null) {
                C1596m.this.f946m = new a(C1596m.this);
            }
            C1596m.this.m1094h();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$a */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    private static class a extends Handler {

        /* JADX INFO: renamed from: a */
        private final WeakReference<C1596m> f964a;

        public a(C1596m c1596m) {
            this.f964a = new WeakReference<>(c1596m);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) throws Throwable {
            if (this.f964a != null) {
                switch (message.what) {
                    case 48:
                        sendEmptyMessageDelayed(48, C1600q.m1154c(System.currentTimeMillis()));
                        C1596m.m1083a(C1596m.f936k).m1106p();
                        break;
                    case 49:
                        sendEmptyMessageDelayed(49, C1600q.m1155d(System.currentTimeMillis()));
                        C1596m.m1083a(C1596m.f936k).m1105o();
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m1111a() {
        return this.f940d;
    }

    private C1596m() {
        this.f937a = null;
        this.f938b = null;
        this.f939c = null;
        this.f940d = false;
        this.f941e = false;
        this.f942f = 0L;
        this.f943g = "main_fest_mode";
        this.f944h = "main_fest_timestamp";
        this.f945l = new ArrayList();
        this.f946m = null;
        this.f947n = new Thread(new AnonymousClass1());
        if (f936k != null) {
            if (this.f937a == null) {
                this.f937a = new C1591h();
            }
            if (this.f938b == null) {
                this.f938b = C1598o.m1129a(f936k);
            }
            if (this.f939c == null) {
                this.f939c = new C1599p();
            }
        }
        this.f947n.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public void m1094h() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f946m.sendEmptyMessageDelayed(48, C1600q.m1154c(jCurrentTimeMillis));
        this.f946m.sendEmptyMessageDelayed(49, C1600q.m1155d(jCurrentTimeMillis));
    }

    /* JADX INFO: renamed from: a */
    public static final C1596m m1083a(Context context) {
        f936k = context;
        return b.f965a;
    }

    /* JADX INFO: renamed from: a */
    public void m1109a(C1589f c1589f) {
        if (!this.f940d) {
            C1537bx.m787b(new AnonymousClass6(c1589f));
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$6, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass6 extends AbstractRunnableC1539bz {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C1589f f957a;

        AnonymousClass6(C1589f c1589f) {
            this.f957a = c1589f;
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.m$6$1, reason: invalid class name */
        /* JADX INFO: compiled from: UMCCAggregatedManager.java */
        class AnonymousClass1 extends C1589f {
            AnonymousClass1() {
            }

            @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
            /* JADX INFO: renamed from: a */
            public void mo288a(Object obj, boolean z) {
                if (obj instanceof Map) {
                    C1596m.this.f937a.m1043a((Map<List<String>, C1592i>) obj);
                } else if ((obj instanceof String) || (obj instanceof Boolean)) {
                }
                C1596m.this.f940d = true;
            }
        }

        @Override // com.umeng.analytics.pro.AbstractRunnableC1539bz
        /* JADX INFO: renamed from: a */
        public void mo99a() {
            try {
                C1596m.this.f938b.m1131a(new AnonymousClass1());
                C1596m.this.m1102l();
                C1596m.this.m1107q();
                this.f957a.mo288a("success", false);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1110a(C1589f c1589f, Map<List<String>, C1595l> map) {
        C1595l c1595l = (C1595l) map.values().toArray()[0];
        List<String> listM1075a = c1595l.m1075a();
        if (this.f945l.size() > 0 && this.f945l.contains(C1567d.m997a(listM1075a))) {
            this.f937a.m1040a(new AnonymousClass7(c1589f), c1595l);
            return;
        }
        if (this.f941e) {
            m1085a(c1595l, listM1075a);
            return;
        }
        if (m1097i()) {
            String strM997a = C1567d.m997a(listM1075a);
            if (!this.f945l.contains(strM997a)) {
                this.f945l.add(strM997a);
            }
            this.f937a.m1042a(new AnonymousClass8(), listM1075a, c1595l);
            return;
        }
        m1085a(c1595l, listM1075a);
        m1099j();
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$7, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass7 extends C1589f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C1589f f960a;

        AnonymousClass7(C1589f c1589f) {
            this.f960a = c1589f;
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            if (obj instanceof C1591h) {
                C1596m.this.f937a = (C1591h) obj;
            }
            this.f960a.mo288a("success", false);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$8, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass8 extends C1589f {
        AnonymousClass8() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            C1596m.this.f937a = (C1591h) obj;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$9, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass9 extends C1589f {
        AnonymousClass9() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            if (obj instanceof C1591h) {
                C1596m.this.f937a = (C1591h) obj;
            } else if (obj instanceof Boolean) {
                C1596m.this.m1104n();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m1085a(C1595l c1595l, List<String> list) {
        this.f937a.m1041a(new AnonymousClass9(), c1595l, list, this.f945l);
    }

    /* JADX INFO: renamed from: i */
    private boolean m1097i() {
        return this.f945l.size() < C1597n.m1119a().m1127d();
    }

    /* JADX INFO: renamed from: j */
    private void m1099j() {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f936k);
        if (!sharedPreferencesM303a.getBoolean("main_fest_mode", false)) {
            this.f941e = true;
            SharedPreferences.Editor editorEdit = sharedPreferencesM303a.edit();
            editorEdit.putBoolean("main_fest_mode", true);
            editorEdit.putLong("main_fest_timestamp", System.currentTimeMillis());
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m1100k() {
        SharedPreferences.Editor editorEdit = C1512az.m303a(f936k).edit();
        editorEdit.putBoolean("main_fest_mode", false);
        editorEdit.putLong("main_fest_timestamp", 0L);
        editorEdit.commit();
        this.f941e = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m1102l() {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f936k);
        this.f941e = sharedPreferencesM303a.getBoolean("main_fest_mode", false);
        this.f942f = sharedPreferencesM303a.getLong("main_fest_timestamp", 0L);
    }

    /* JADX INFO: renamed from: b */
    public JSONObject m1112b() {
        JSONObject jSONObjectM1130a = this.f938b.m1130a();
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectM1130a == null || jSONObjectM1130a.length() <= 0) {
            return null;
        }
        for (String str : this.f945l) {
            if (jSONObjectM1130a.has(str)) {
                try {
                    jSONObject.put(str, jSONObjectM1130a.opt(str));
                } catch (Exception e) {
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$10, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass10 extends C1589f {
        AnonymousClass10() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            if (obj instanceof String) {
                C1596m.this.f939c.m1149b();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public JSONObject m1114c() {
        if (this.f939c.m1144a().size() > 0) {
            this.f938b.m1138b(new AnonymousClass10(), this.f939c.m1144a());
        }
        return this.f938b.m1137b(new C1589f());
    }

    /* JADX INFO: renamed from: b */
    public void m1113b(C1589f c1589f) {
        boolean zM1152a = false;
        if (this.f941e) {
            if (this.f942f == 0) {
                m1102l();
            }
            zM1152a = C1600q.m1152a(System.currentTimeMillis(), this.f942f);
        }
        if (!zM1152a) {
            m1100k();
            this.f945l.clear();
        }
        this.f939c.m1149b();
        this.f938b.m1135a(new AnonymousClass11(), zM1152a);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$11, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass11 extends C1589f {
        AnonymousClass11() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            if (obj.equals("success")) {
                C1596m.this.m1103m();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m1103m() {
        Iterator<Map.Entry<List<String>, C1592i>> it = this.f937a.m1037a().entrySet().iterator();
        while (it.hasNext()) {
            List<String> key = it.next().getKey();
            if (!this.f945l.contains(key)) {
                this.f945l.add(C1567d.m997a(key));
            }
        }
        if (this.f945l.size() > 0) {
            this.f938b.m1133a(new C1589f(), this.f945l);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$12, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass12 extends C1589f {
        AnonymousClass12() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            C1596m.this.f939c = (C1599p) obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public void m1104n() {
        this.f939c.m1145a(new AnonymousClass12(), "__ag_of");
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$13, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass13 extends C1589f {
        AnonymousClass13() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            if (obj.equals("success")) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m1108a(long j, long j2, String str) {
        this.f938b.m1132a(new AnonymousClass13(), str, j, j2);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$2, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass2 extends C1589f {
        AnonymousClass2() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            if (obj instanceof String) {
                C1596m.this.f937a.m1048d();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public void m1105o() throws Throwable {
        try {
            if (this.f937a.m1037a().size() > 0) {
                this.f938b.m1139c(new AnonymousClass2(), this.f937a.m1037a());
            }
            if (this.f939c.m1144a().size() > 0) {
                this.f938b.m1138b(new AnonymousClass3(), this.f939c.m1144a());
            }
            if (this.f945l.size() > 0) {
                this.f938b.m1133a(new C1589f(), this.f945l);
            }
        } catch (Throwable th) {
            C1536bw.m759b("converyMemoryToDataTable happen error: " + th.toString());
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$3, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass3 extends C1589f {
        AnonymousClass3() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            if (obj instanceof String) {
                C1596m.this.f939c.m1149b();
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$4, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass4 extends C1589f {
        AnonymousClass4() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public void m1106p() throws Throwable {
        try {
            if (this.f937a.m1037a().size() > 0) {
                this.f938b.m1134a(new AnonymousClass4(), this.f937a.m1037a());
            }
            if (this.f939c.m1144a().size() > 0) {
                this.f938b.m1138b(new AnonymousClass5(), this.f939c.m1144a());
            }
            if (this.f945l.size() > 0) {
                this.f938b.m1133a(new C1589f(), this.f945l);
            }
        } catch (Throwable th) {
            C1536bw.m759b("convertMemoryToCacheTable happen error: " + th.toString());
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.m$5, reason: invalid class name */
    /* JADX INFO: compiled from: UMCCAggregatedManager.java */
    class AnonymousClass5 extends C1589f {
        AnonymousClass5() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            if (obj instanceof String) {
                C1596m.this.f939c.m1149b();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m1107q() {
        List<String> listM1136b = this.f938b.m1136b();
        if (listM1136b != null) {
            this.f945l = listM1136b;
        }
    }

    /* JADX INFO: renamed from: d */
    public void m1115d() throws Throwable {
        m1106p();
    }

    /* JADX INFO: renamed from: e */
    public void m1116e() throws Throwable {
        m1106p();
    }

    /* JADX INFO: renamed from: f */
    public void m1117f() throws Throwable {
        m1106p();
    }
}
