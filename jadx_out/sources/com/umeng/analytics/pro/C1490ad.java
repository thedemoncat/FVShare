package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ad */
/* JADX INFO: compiled from: IdTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1490ad {

    /* JADX INFO: renamed from: a */
    public static C1490ad f296a;

    /* JADX INFO: renamed from: c */
    private File f298c;

    /* JADX INFO: renamed from: e */
    private long f300e;

    /* JADX INFO: renamed from: h */
    private a f303h;

    /* JADX INFO: renamed from: b */
    private final String f297b = "umeng_it.cache";

    /* JADX INFO: renamed from: d */
    private C1524bk f299d = null;

    /* JADX INFO: renamed from: g */
    private Set<AbstractC1608y> f302g = new HashSet();

    /* JADX INFO: renamed from: f */
    private long f301f = 86400000;

    C1490ad(Context context) {
        this.f303h = null;
        this.f298c = new File(context.getFilesDir(), "umeng_it.cache");
        this.f303h = new a(context);
        this.f303h.m180b();
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C1490ad m166a(Context context) {
        if (f296a == null) {
            f296a = new C1490ad(context);
            f296a.m172a(new C1491ae(context));
            f296a.m172a(new C1609z(context));
            f296a.m172a(new C1499am(context));
            f296a.m172a(new C1489ac(context));
            f296a.m172a(new C1488ab(context));
            f296a.m172a(new C1493ag(context));
            f296a.m172a(new C1496aj());
            f296a.m172a(new C1500an(context));
            C1495ai c1495ai = new C1495ai(context);
            if (c1495ai.m219g()) {
                f296a.m172a(c1495ai);
                f296a.m172a(new C1494ah(context));
                c1495ai.m221i();
            }
            f296a.m176e();
        }
        return f296a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m172a(AbstractC1608y abstractC1608y) {
        if (this.f303h.m179a(abstractC1608y.m1194b())) {
            return this.f302g.add(abstractC1608y);
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m171a(long j) {
        this.f301f = j;
    }

    /* JADX INFO: renamed from: a */
    public void m170a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f300e >= this.f301f) {
            boolean z = false;
            for (AbstractC1608y abstractC1608y : this.f302g) {
                if (abstractC1608y.m1195c()) {
                    if (abstractC1608y.m1193a()) {
                        z = true;
                        if (!abstractC1608y.m1195c()) {
                            this.f303h.m181b(abstractC1608y.m1194b());
                        }
                    }
                    z = z;
                }
            }
            if (z) {
                m168g();
                this.f303h.m178a();
                m177f();
            }
            this.f300e = jCurrentTimeMillis;
        }
    }

    /* JADX INFO: renamed from: b */
    public C1524bk m173b() {
        return this.f299d;
    }

    /* JADX INFO: renamed from: g */
    private void m168g() {
        C1524bk c1524bk = new C1524bk();
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (AbstractC1608y abstractC1608y : this.f302g) {
            if (abstractC1608y.m1195c()) {
                if (abstractC1608y.m1196d() != null) {
                    map.put(abstractC1608y.m1194b(), abstractC1608y.m1196d());
                }
                if (abstractC1608y.m1197e() != null && !abstractC1608y.m1197e().isEmpty()) {
                    arrayList.addAll(abstractC1608y.m1197e());
                }
            }
        }
        c1524bk.m466a(arrayList);
        c1524bk.m467a(map);
        synchronized (this) {
            this.f299d = c1524bk;
        }
    }

    /* JADX INFO: renamed from: c */
    public String m174c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public void m175d() {
        boolean z = false;
        for (AbstractC1608y abstractC1608y : this.f302g) {
            if (abstractC1608y.m1195c()) {
                if (abstractC1608y.m1197e() != null && !abstractC1608y.m1197e().isEmpty()) {
                    abstractC1608y.m1192a((List<C1522bi>) null);
                    z = true;
                }
                z = z;
            }
        }
        if (z) {
            this.f299d.m471b(false);
            m177f();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m176e() throws Throwable {
        C1524bk c1524bkM169h = m169h();
        if (c1524bkM169h != null) {
            ArrayList arrayList = new ArrayList(this.f302g.size());
            synchronized (this) {
                this.f299d = c1524bkM169h;
                for (AbstractC1608y abstractC1608y : this.f302g) {
                    abstractC1608y.m1191a(this.f299d);
                    if (!abstractC1608y.m1195c()) {
                        arrayList.add(abstractC1608y);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    this.f302g.remove((AbstractC1608y) it.next());
                }
            }
            m168g();
        }
    }

    /* JADX INFO: renamed from: f */
    public void m177f() {
        if (this.f299d != null) {
            m167a(this.f299d);
        }
    }

    /* JADX INFO: renamed from: h */
    private C1524bk m169h() throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        if (!this.f298c.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(this.f298c);
            try {
                try {
                    byte[] bArrM750b = C1534bu.m750b(fileInputStream);
                    C1524bk c1524bk = new C1524bk();
                    new C1548ch().m880a(c1524bk, bArrM750b);
                    C1534bu.m751c(fileInputStream);
                    return c1524bk;
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    C1534bu.m751c(fileInputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                C1534bu.m751c(fileInputStream);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
            C1534bu.m751c(fileInputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m167a(C1524bk c1524bk) {
        byte[] bArrM892a;
        if (c1524bk != null) {
            try {
                synchronized (this) {
                    bArrM892a = new C1554cn().m892a(c1524bk);
                }
                if (bArrM892a != null) {
                    C1534bu.m746a(this.f298c, bArrM892a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ad$a */
    /* JADX INFO: compiled from: IdTracker.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        private Context f304a;

        /* JADX INFO: renamed from: b */
        private Set<String> f305b = new HashSet();

        public a(Context context) {
            this.f304a = context;
        }

        /* JADX INFO: renamed from: a */
        public boolean m179a(String str) {
            return !this.f305b.contains(str);
        }

        /* JADX INFO: renamed from: b */
        public void m181b(String str) {
            this.f305b.add(str);
        }

        /* JADX INFO: renamed from: c */
        public void m182c(String str) {
            this.f305b.remove(str);
        }

        /* JADX INFO: renamed from: a */
        public void m178a() {
            if (!this.f305b.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = this.f305b.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(',');
                }
                sb.deleteCharAt(sb.length() - 1);
                C1512az.m303a(this.f304a).edit().putString("invld_id", sb.toString()).commit();
            }
        }

        /* JADX INFO: renamed from: b */
        public void m180b() {
            String[] strArrSplit;
            String string = C1512az.m303a(this.f304a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(",")) != null) {
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f305b.add(str);
                    }
                }
            }
        }
    }
}
