package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;
import java.io.FileInputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.umeng.analytics.pro.af */
/* JADX INFO: compiled from: ImprintHandler.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1492af {

    /* JADX INFO: renamed from: a */
    private static final String f308a = ".imprint";

    /* JADX INFO: renamed from: b */
    private static final byte[] f309b = "pbl0".getBytes();

    /* JADX INFO: renamed from: f */
    private static C1492af f310f;

    /* JADX INFO: renamed from: c */
    private InterfaceC1511ay f311c;

    /* JADX INFO: renamed from: d */
    private a f312d = new a();

    /* JADX INFO: renamed from: e */
    private C1525bl f313e = null;

    /* JADX INFO: renamed from: g */
    private Context f314g;

    C1492af(Context context) {
        this.f314g = context;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C1492af m183a(Context context) {
        if (f310f == null) {
            f310f = new C1492af(context);
            f310f.m194c();
        }
        return f310f;
    }

    /* JADX INFO: renamed from: a */
    public void m190a(InterfaceC1511ay interfaceC1511ay) {
        this.f311c = interfaceC1511ay;
    }

    /* JADX INFO: renamed from: a */
    public String m189a(C1525bl c1525bl) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : new TreeMap(c1525bl.m511d()).entrySet()) {
            sb.append((String) entry.getKey());
            if (((C1526bm) entry.getValue()).m546e()) {
                sb.append(((C1526bm) entry.getValue()).m543c());
            }
            sb.append(((C1526bm) entry.getValue()).m547f());
            sb.append(((C1526bm) entry.getValue()).m550i());
        }
        sb.append(c1525bl.f561b);
        return C1534bu.m743a(sb.toString()).toLowerCase(Locale.US);
    }

    /* JADX INFO: renamed from: c */
    private boolean m186c(C1525bl c1525bl) {
        if (!c1525bl.m517j().equals(m189a(c1525bl))) {
            return false;
        }
        for (C1526bm c1526bm : c1525bl.m511d().values()) {
            byte[] bArrM685a = C1531br.m685a(c1526bm.m550i());
            byte[] bArrM191a = m191a(c1526bm);
            for (int i = 0; i < 4; i++) {
                if (bArrM685a[i] != bArrM191a[i]) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m191a(C1526bm c1526bm) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(null);
        byteBufferAllocate.putLong(c1526bm.m547f());
        byte[] bArrArray = byteBufferAllocate.array();
        byte[] bArr = f309b;
        byte[] bArr2 = new byte[4];
        for (int i = 0; i < 4; i++) {
            bArr2[i] = (byte) (bArrArray[i] ^ bArr[i]);
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: b */
    public void m193b(C1525bl c1525bl) {
        C1525bl c1525blM184a;
        if (c1525bl != null && m186c(c1525bl)) {
            boolean z = false;
            synchronized (this) {
                C1525bl c1525bl2 = this.f313e;
                String strM517j = c1525bl2 == null ? null : c1525bl2.m517j();
                if (c1525bl2 == null) {
                    c1525blM184a = m187d(c1525bl);
                } else {
                    c1525blM184a = m184a(c1525bl2, c1525bl);
                }
                this.f313e = c1525blM184a;
                if (!m185a(strM517j, c1525blM184a != null ? c1525blM184a.m517j() : null)) {
                    z = true;
                }
            }
            if (this.f313e != null && z) {
                this.f312d.m202a(this.f313e);
                if (this.f311c != null) {
                    this.f311c.mo257a(this.f312d);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m185a(String str, String str2) {
        if (str == null) {
            if (str2 != null) {
                return false;
            }
            return true;
        }
        return str.equals(str2);
    }

    /* JADX INFO: renamed from: a */
    private C1525bl m184a(C1525bl c1525bl, C1525bl c1525bl2) {
        if (c1525bl2 != null) {
            Map<String, C1526bm> mapM511d = c1525bl.m511d();
            for (Map.Entry<String, C1526bm> entry : c1525bl2.m511d().entrySet()) {
                if (entry.getValue().m546e()) {
                    mapM511d.put(entry.getKey(), entry.getValue());
                } else {
                    mapM511d.remove(entry.getKey());
                }
            }
            c1525bl.m502a(c1525bl2.m514g());
            c1525bl.m503a(m189a(c1525bl));
        }
        return c1525bl;
    }

    /* JADX INFO: renamed from: d */
    private C1525bl m187d(C1525bl c1525bl) {
        Map<String, C1526bm> mapM511d = c1525bl.m511d();
        ArrayList arrayList = new ArrayList(mapM511d.size() / 2);
        for (Map.Entry<String, C1526bm> entry : mapM511d.entrySet()) {
            if (!entry.getValue().m546e()) {
                arrayList.add(entry.getKey());
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            mapM511d.remove((String) it.next());
        }
        return c1525bl;
    }

    /* JADX INFO: renamed from: a */
    public synchronized C1525bl m188a() {
        return this.f313e;
    }

    /* JADX INFO: renamed from: b */
    public a m192b() {
        return this.f312d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.InputStream] */
    /* JADX INFO: renamed from: c */
    public void m194c() throws Throwable {
        FileInputStream fileInputStreamOpenFileInput;
        ?? r2 = 0;
        byte[] bArrM750b = null;
        ?? filesDir = this.f314g.getFilesDir();
        try {
            if (new File((File) filesDir, ".imprint").exists()) {
                try {
                    fileInputStreamOpenFileInput = this.f314g.openFileInput(".imprint");
                    try {
                        bArrM750b = C1534bu.m750b(fileInputStreamOpenFileInput);
                        C1534bu.m751c(fileInputStreamOpenFileInput);
                        filesDir = fileInputStreamOpenFileInput;
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        C1534bu.m751c(fileInputStreamOpenFileInput);
                        filesDir = fileInputStreamOpenFileInput;
                    }
                } catch (Exception e2) {
                    e = e2;
                    fileInputStreamOpenFileInput = null;
                } catch (Throwable th) {
                    th = th;
                }
                if (bArrM750b != null) {
                    try {
                        C1525bl c1525bl = new C1525bl();
                        new C1548ch().m880a(c1525bl, bArrM750b);
                        this.f313e = c1525bl;
                        this.f312d.m202a(c1525bl);
                        return;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                return;
            }
            return;
        } catch (Throwable th2) {
            th = th2;
            r2 = filesDir;
        }
        C1534bu.m751c(r2);
        throw th;
    }

    /* JADX INFO: renamed from: d */
    public void m195d() {
        if (this.f313e != null) {
            try {
                C1534bu.m746a(new File(this.f314g.getFilesDir(), ".imprint"), new C1554cn().m892a(this.f313e));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public boolean m196e() {
        return new File(this.f314g.getFilesDir(), ".imprint").delete();
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.af$a */
    /* JADX INFO: compiled from: ImprintHandler.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        private int f315a = -1;

        /* JADX INFO: renamed from: b */
        private int f316b = -1;

        /* JADX INFO: renamed from: c */
        private int f317c = -1;

        /* JADX INFO: renamed from: d */
        private int f318d = -1;

        /* JADX INFO: renamed from: e */
        private int f319e = -1;

        /* JADX INFO: renamed from: f */
        private String f320f = null;

        /* JADX INFO: renamed from: g */
        private int f321g = -1;

        /* JADX INFO: renamed from: h */
        private String f322h = null;

        /* JADX INFO: renamed from: i */
        private int f323i = -1;

        /* JADX INFO: renamed from: j */
        private int f324j = -1;

        /* JADX INFO: renamed from: k */
        private String f325k = null;

        /* JADX INFO: renamed from: l */
        private String f326l = null;

        /* JADX INFO: renamed from: m */
        private String f327m = null;

        /* JADX INFO: renamed from: n */
        private String f328n = null;

        /* JADX INFO: renamed from: o */
        private String f329o = null;

        a() {
        }

        a(C1525bl c1525bl) {
            m202a(c1525bl);
        }

        /* JADX INFO: renamed from: a */
        public void m202a(C1525bl c1525bl) {
            if (c1525bl != null) {
                this.f315a = m197a(c1525bl, "defcon");
                this.f316b = m197a(c1525bl, "latent");
                this.f317c = m197a(c1525bl, "codex");
                this.f318d = m197a(c1525bl, "report_policy");
                this.f319e = m197a(c1525bl, "report_interval");
                this.f320f = m198b(c1525bl, "client_test");
                this.f321g = m197a(c1525bl, "test_report_interval");
                this.f322h = m198b(c1525bl, "umid");
                this.f323i = m197a(c1525bl, "integrated_test");
                this.f324j = m197a(c1525bl, "latent_hours");
                this.f325k = m198b(c1525bl, "country");
                this.f326l = m198b(c1525bl, "domain_p");
                this.f327m = m198b(c1525bl, "domain_s");
                this.f328n = m198b(c1525bl, "initial_view_time");
                this.f329o = m198b(c1525bl, "track_list");
            }
        }

        /* JADX INFO: renamed from: a */
        public String m201a(String str) {
            if (this.f328n != null) {
                return this.f328n;
            }
            return str;
        }

        /* JADX INFO: renamed from: b */
        public String m206b(String str) {
            if (this.f329o != null) {
                return this.f329o;
            }
            return str;
        }

        /* JADX INFO: renamed from: c */
        public String m209c(String str) {
            if (this.f327m != null) {
                return this.f327m;
            }
            return str;
        }

        /* JADX INFO: renamed from: d */
        public String m211d(String str) {
            if (this.f326l != null) {
                return this.f326l;
            }
            return str;
        }

        /* JADX INFO: renamed from: e */
        public String m212e(String str) {
            if (this.f325k != null) {
                return this.f325k;
            }
            return str;
        }

        /* JADX INFO: renamed from: a */
        public int m199a(int i) {
            return (this.f315a != -1 && this.f315a <= 3 && this.f315a >= 0) ? this.f315a : i;
        }

        /* JADX INFO: renamed from: b */
        public int m205b(int i) {
            return (this.f316b != -1 && this.f316b >= 0 && this.f316b <= 1800) ? this.f316b * 1000 : i;
        }

        /* JADX INFO: renamed from: c */
        public int m208c(int i) {
            if (this.f317c == 0 || this.f317c == 1 || this.f317c == -1) {
                return this.f317c;
            }
            return i;
        }

        /* JADX INFO: renamed from: a */
        public int[] m204a(int i, int i2) {
            if (this.f318d == -1 || !C1538by.m789a(this.f318d)) {
                return new int[]{i, i2};
            }
            if (this.f319e == -1 || this.f319e < 90 || this.f319e > 86400) {
                this.f319e = 90;
            }
            return new int[]{this.f318d, this.f319e * 1000};
        }

        /* JADX INFO: renamed from: f */
        public String m213f(String str) {
            return (this.f320f == null || !C1518be.m351a(this.f320f)) ? str : this.f320f;
        }

        /* JADX INFO: renamed from: d */
        public int m210d(int i) {
            return (this.f321g == -1 || this.f321g < 90 || this.f321g > 86400) ? i : this.f321g * 1000;
        }

        /* JADX INFO: renamed from: a */
        public boolean m203a() {
            return this.f321g != -1;
        }

        /* JADX INFO: renamed from: g */
        public String m214g(String str) {
            return this.f322h;
        }

        /* JADX INFO: renamed from: b */
        public boolean m207b() {
            return this.f323i == 1;
        }

        /* JADX INFO: renamed from: a */
        public long m200a(long j) {
            return (this.f324j != -1 && this.f324j >= 48) ? 3600000 * ((long) this.f324j) : j;
        }

        /* JADX INFO: renamed from: a */
        private int m197a(C1525bl c1525bl, String str) {
            if (c1525bl != null) {
                try {
                    if (c1525bl.m513f()) {
                        C1526bm c1526bm = c1525bl.m511d().get(str);
                        if (c1526bm == null || TextUtils.isEmpty(c1526bm.m543c())) {
                            return -1;
                        }
                        try {
                            return Integer.parseInt(c1526bm.m543c().trim());
                        } catch (Exception e) {
                            return -1;
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        private String m198b(C1525bl c1525bl, String str) {
            String strM543c;
            C1526bm c1526bm;
            if (c1525bl == null) {
                return null;
            }
            try {
                if (!c1525bl.m513f() || (c1526bm = c1525bl.m511d().get(str)) == null || TextUtils.isEmpty(c1526bm.m543c())) {
                    return null;
                }
                strM543c = c1526bm.m543c();
            } catch (Exception e) {
                e.printStackTrace();
                strM543c = null;
            }
            return strM543c;
        }
    }
}
