package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bl */
/* JADX INFO: compiled from: Imprint.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1525bl implements InterfaceC1545ce<C1525bl, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final Map<e, C1557cq> f552d;

    /* JADX INFO: renamed from: e */
    private static final long f553e = 2846460275012375038L;

    /* JADX INFO: renamed from: f */
    private static final C1576di f554f = new C1576di("Imprint");

    /* JADX INFO: renamed from: g */
    private static final C1565cy f555g = new C1565cy("property", (byte) 13, 1);

    /* JADX INFO: renamed from: h */
    private static final C1565cy f556h = new C1565cy("version", (byte) 8, 2);

    /* JADX INFO: renamed from: i */
    private static final C1565cy f557i = new C1565cy("checksum", (byte) 11, 3);

    /* JADX INFO: renamed from: j */
    private static final Map<Class<? extends InterfaceC1579dl>, InterfaceC1580dm> f558j = new HashMap();

    /* JADX INFO: renamed from: k */
    private static final int f559k = 0;

    /* JADX INFO: renamed from: a */
    public Map<String, C1526bm> f560a;

    /* JADX INFO: renamed from: b */
    public int f561b;

    /* JADX INFO: renamed from: c */
    public String f562c;

    /* JADX INFO: renamed from: l */
    private byte f563l;

    static {
        f558j.put(AbstractC1581dn.class, new b(null));
        f558j.put(AbstractC1582do.class, new d(null));
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.PROPERTY, new C1557cq("property", (byte) 1, new C1560ct((byte) 13, new C1558cr((byte) 11), new C1562cv((byte) 12, C1526bm.class))));
        enumMap.put(e.VERSION, new C1557cq("version", (byte) 1, new C1558cr((byte) 8)));
        enumMap.put(e.CHECKSUM, new C1557cq("checksum", (byte) 1, new C1558cr((byte) 11)));
        f552d = Collections.unmodifiableMap(enumMap);
        C1557cq.m922a(C1525bl.class, f552d);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bl$e */
    /* JADX INFO: compiled from: Imprint.java */
    public enum e implements InterfaceC1552cl {
        PROPERTY(1, "property"),
        VERSION(2, "version"),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d */
        private static final Map<String, e> f567d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f569e;

        /* JADX INFO: renamed from: f */
        private final String f570f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f567d.put(eVar.mo423b(), eVar);
            }
        }

        /* JADX INFO: renamed from: a */
        public static e m527a(int i) {
            switch (i) {
                case 1:
                    return PROPERTY;
                case 2:
                    return VERSION;
                case 3:
                    return CHECKSUM;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m529b(int i) {
            e eVarM527a = m527a(i);
            if (eVarM527a == null) {
                throw new IllegalArgumentException("Field " + i + " doesn't exist!");
            }
            return eVarM527a;
        }

        /* JADX INFO: renamed from: a */
        public static e m528a(String str) {
            return f567d.get(str);
        }

        e(short s, String str) {
            this.f569e = s;
            this.f570f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: a */
        public short mo422a() {
            return this.f569e;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: b */
        public String mo423b() {
            return this.f570f;
        }
    }

    public C1525bl() {
        this.f563l = (byte) 0;
    }

    public C1525bl(Map<String, C1526bm> map, int i, String str) {
        this();
        this.f560a = map;
        this.f561b = i;
        m507b(true);
        this.f562c = str;
    }

    public C1525bl(C1525bl c1525bl) {
        this.f563l = (byte) 0;
        this.f563l = c1525bl.f563l;
        if (c1525bl.m513f()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, C1526bm> entry : c1525bl.f560a.entrySet()) {
                map.put(entry.getKey(), new C1526bm(entry.getValue()));
            }
            this.f560a = map;
        }
        this.f561b = c1525bl.f561b;
        if (c1525bl.m519l()) {
            this.f562c = c1525bl.f562c;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1525bl mo409p() {
        return new C1525bl(this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo390b() {
        this.f560a = null;
        m507b(false);
        this.f561b = 0;
        this.f562c = null;
    }

    /* JADX INFO: renamed from: c */
    public int m508c() {
        if (this.f560a == null) {
            return 0;
        }
        return this.f560a.size();
    }

    /* JADX INFO: renamed from: a */
    public void m505a(String str, C1526bm c1526bm) {
        if (this.f560a == null) {
            this.f560a = new HashMap();
        }
        this.f560a.put(str, c1526bm);
    }

    /* JADX INFO: renamed from: d */
    public Map<String, C1526bm> m511d() {
        return this.f560a;
    }

    /* JADX INFO: renamed from: a */
    public C1525bl m504a(Map<String, C1526bm> map) {
        this.f560a = map;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public void m512e() {
        this.f560a = null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m513f() {
        return this.f560a != null;
    }

    /* JADX INFO: renamed from: a */
    public void m506a(boolean z) {
        if (!z) {
            this.f560a = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public int m514g() {
        return this.f561b;
    }

    /* JADX INFO: renamed from: a */
    public C1525bl m502a(int i) {
        this.f561b = i;
        m507b(true);
        return this;
    }

    /* JADX INFO: renamed from: h */
    public void m515h() {
        this.f563l = C1542cb.m840b(this.f563l, 0);
    }

    /* JADX INFO: renamed from: i */
    public boolean m516i() {
        return C1542cb.m836a(this.f563l, 0);
    }

    /* JADX INFO: renamed from: b */
    public void m507b(boolean z) {
        this.f563l = C1542cb.m828a(this.f563l, 0, z);
    }

    /* JADX INFO: renamed from: j */
    public String m517j() {
        return this.f562c;
    }

    /* JADX INFO: renamed from: a */
    public C1525bl m503a(String str) {
        this.f562c = str;
        return this;
    }

    /* JADX INFO: renamed from: k */
    public void m518k() {
        this.f562c = null;
    }

    /* JADX INFO: renamed from: l */
    public boolean m519l() {
        return this.f562c != null;
    }

    /* JADX INFO: renamed from: c */
    public void m510c(boolean z) {
        if (!z) {
            this.f562c = null;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e mo389b(int i) {
        return e.m527a(i);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a */
    public void mo386a(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f558j.get(abstractC1571dd.mo1003D()).mo415b().mo413b(abstractC1571dd, this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo391b(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f558j.get(abstractC1571dd.mo1003D()).mo415b().mo411a(abstractC1571dd, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Imprint(");
        sb.append("property:");
        if (this.f560a == null) {
            sb.append("null");
        } else {
            sb.append(this.f560a);
        }
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f561b);
        sb.append(", ");
        sb.append("checksum:");
        if (this.f562c == null) {
            sb.append("null");
        } else {
            sb.append(this.f562c);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: m */
    public void m520m() throws C1551ck {
        if (this.f560a == null) {
            throw new C1572de("Required field 'property' was not present! Struct: " + toString());
        }
        if (this.f562c == null) {
            throw new C1572de("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m496a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            mo391b(new C1564cx(new C1583dp(objectOutputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m495a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f563l = (byte) 0;
            mo386a(new C1564cx(new C1583dp(objectInputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bl$b */
    /* JADX INFO: compiled from: Imprint.java */
    private static class b implements InterfaceC1580dm {
        private b() {
        }

        /* synthetic */ b(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1580dm
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public a mo415b() {
            return new a(null);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bl$a */
    /* JADX INFO: compiled from: Imprint.java */
    private static class a extends AbstractC1581dn<C1525bl> {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1525bl c1525bl) throws C1551ck {
            abstractC1571dd.mo956j();
            while (true) {
                C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
                if (c1565cyMo958l.f815b != 0) {
                    switch (c1565cyMo958l.f816c) {
                        case 1:
                            if (c1565cyMo958l.f815b == 13) {
                                C1568da c1568daMo960n = abstractC1571dd.mo960n();
                                c1525bl.f560a = new HashMap(c1568daMo960n.f853c * 2);
                                for (int i = 0; i < c1568daMo960n.f853c; i++) {
                                    String strMo972z = abstractC1571dd.mo972z();
                                    C1526bm c1526bm = new C1526bm();
                                    c1526bm.mo386a(abstractC1571dd);
                                    c1525bl.f560a.put(strMo972z, c1526bm);
                                }
                                abstractC1571dd.mo961o();
                                c1525bl.m506a(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 2:
                            if (c1565cyMo958l.f815b == 8) {
                                c1525bl.f561b = abstractC1571dd.mo969w();
                                c1525bl.m507b(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 3:
                            if (c1565cyMo958l.f815b == 11) {
                                c1525bl.f562c = abstractC1571dd.mo972z();
                                c1525bl.m510c(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        default:
                            C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            break;
                    }
                    abstractC1571dd.mo959m();
                } else {
                    abstractC1571dd.mo957k();
                    if (!c1525bl.m516i()) {
                        throw new C1572de("Required field 'version' was not found in serialized data! Struct: " + toString());
                    }
                    c1525bl.m520m();
                    return;
                }
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1525bl c1525bl) throws C1551ck {
            c1525bl.m520m();
            abstractC1571dd.mo940a(C1525bl.f554f);
            if (c1525bl.f560a != null) {
                abstractC1571dd.mo935a(C1525bl.f555g);
                abstractC1571dd.mo937a(new C1568da((byte) 11, (byte) 12, c1525bl.f560a.size()));
                for (Map.Entry<String, C1526bm> entry : c1525bl.f560a.entrySet()) {
                    abstractC1571dd.mo941a(entry.getKey());
                    entry.getValue().mo391b(abstractC1571dd);
                }
                abstractC1571dd.mo951e();
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo935a(C1525bl.f556h);
            abstractC1571dd.mo933a(c1525bl.f561b);
            abstractC1571dd.mo947c();
            if (c1525bl.f562c != null) {
                abstractC1571dd.mo935a(C1525bl.f557i);
                abstractC1571dd.mo941a(c1525bl.f562c);
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo949d();
            abstractC1571dd.mo946b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bl$d */
    /* JADX INFO: compiled from: Imprint.java */
    private static class d implements InterfaceC1580dm {
        private d() {
        }

        /* synthetic */ d(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1580dm
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c mo415b() {
            return new c(null);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bl$c */
    /* JADX INFO: compiled from: Imprint.java */
    private static class c extends AbstractC1582do<C1525bl> {
        private c() {
        }

        /* synthetic */ c(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1525bl c1525bl) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1577dj.mo933a(c1525bl.f560a.size());
            for (Map.Entry<String, C1526bm> entry : c1525bl.f560a.entrySet()) {
                c1577dj.mo941a(entry.getKey());
                entry.getValue().mo391b(c1577dj);
            }
            c1577dj.mo933a(c1525bl.f561b);
            c1577dj.mo941a(c1525bl.f562c);
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1525bl c1525bl) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            C1568da c1568da = new C1568da((byte) 11, (byte) 12, c1577dj.mo969w());
            c1525bl.f560a = new HashMap(c1568da.f853c * 2);
            for (int i = 0; i < c1568da.f853c; i++) {
                String strZ = c1577dj.mo972z();
                C1526bm c1526bm = new C1526bm();
                c1526bm.mo386a(c1577dj);
                c1525bl.f560a.put(strZ, c1526bm);
            }
            c1525bl.m506a(true);
            c1525bl.f561b = c1577dj.mo969w();
            c1525bl.m507b(true);
            c1525bl.f562c = c1577dj.mo972z();
            c1525bl.m510c(true);
        }
    }
}
