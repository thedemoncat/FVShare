package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bn */
/* JADX INFO: compiled from: Response.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1527bn implements InterfaceC1545ce<C1527bn, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final Map<e, C1557cq> f591d;

    /* JADX INFO: renamed from: e */
    private static final long f592e = -4549277923241195391L;

    /* JADX INFO: renamed from: f */
    private static final C1576di f593f = new C1576di("Response");

    /* JADX INFO: renamed from: g */
    private static final C1565cy f594g = new C1565cy("resp_code", (byte) 8, 1);

    /* JADX INFO: renamed from: h */
    private static final C1565cy f595h = new C1565cy("msg", (byte) 11, 2);

    /* JADX INFO: renamed from: i */
    private static final C1565cy f596i = new C1565cy("imprint", (byte) 12, 3);

    /* JADX INFO: renamed from: j */
    private static final Map<Class<? extends InterfaceC1579dl>, InterfaceC1580dm> f597j = new HashMap();

    /* JADX INFO: renamed from: k */
    private static final int f598k = 0;

    /* JADX INFO: renamed from: a */
    public int f599a;

    /* JADX INFO: renamed from: b */
    public String f600b;

    /* JADX INFO: renamed from: c */
    public C1525bl f601c;

    /* JADX INFO: renamed from: l */
    private byte f602l;

    /* JADX INFO: renamed from: m */
    private e[] f603m;

    static {
        f597j.put(AbstractC1581dn.class, new b(null));
        f597j.put(AbstractC1582do.class, new d(null));
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.RESP_CODE, new C1557cq("resp_code", (byte) 1, new C1558cr((byte) 8)));
        enumMap.put(e.MSG, new C1557cq("msg", (byte) 2, new C1558cr((byte) 11)));
        enumMap.put(e.IMPRINT, new C1557cq("imprint", (byte) 2, new C1562cv((byte) 12, C1525bl.class)));
        f591d = Collections.unmodifiableMap(enumMap);
        C1557cq.m922a(C1527bn.class, f591d);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bn$e */
    /* JADX INFO: compiled from: Response.java */
    public enum e implements InterfaceC1552cl {
        RESP_CODE(1, "resp_code"),
        MSG(2, "msg"),
        IMPRINT(3, "imprint");


        /* JADX INFO: renamed from: d */
        private static final Map<String, e> f607d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f609e;

        /* JADX INFO: renamed from: f */
        private final String f610f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f607d.put(eVar.mo423b(), eVar);
            }
        }

        /* JADX INFO: renamed from: a */
        public static e m593a(int i) {
            switch (i) {
                case 1:
                    return RESP_CODE;
                case 2:
                    return MSG;
                case 3:
                    return IMPRINT;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m595b(int i) {
            e eVarM593a = m593a(i);
            if (eVarM593a == null) {
                throw new IllegalArgumentException("Field " + i + " doesn't exist!");
            }
            return eVarM593a;
        }

        /* JADX INFO: renamed from: a */
        public static e m594a(String str) {
            return f607d.get(str);
        }

        e(short s, String str) {
            this.f609e = s;
            this.f610f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: a */
        public short mo422a() {
            return this.f609e;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: b */
        public String mo423b() {
            return this.f610f;
        }
    }

    public C1527bn() {
        this.f602l = (byte) 0;
        this.f603m = new e[]{e.MSG, e.IMPRINT};
    }

    public C1527bn(int i) {
        this();
        this.f599a = i;
        m573a(true);
    }

    public C1527bn(C1527bn c1527bn) {
        this.f602l = (byte) 0;
        this.f603m = new e[]{e.MSG, e.IMPRINT};
        this.f602l = c1527bn.f602l;
        this.f599a = c1527bn.f599a;
        if (c1527bn.m582h()) {
            this.f600b = c1527bn.f600b;
        }
        if (c1527bn.m585k()) {
            this.f601c = new C1525bl(c1527bn.f601c);
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1527bn mo409p() {
        return new C1527bn(this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo390b() {
        m573a(false);
        this.f599a = 0;
        this.f600b = null;
        this.f601c = null;
    }

    /* JADX INFO: renamed from: c */
    public int m575c() {
        return this.f599a;
    }

    /* JADX INFO: renamed from: a */
    public C1527bn m570a(int i) {
        this.f599a = i;
        m573a(true);
        return this;
    }

    /* JADX INFO: renamed from: d */
    public void m578d() {
        this.f602l = C1542cb.m840b(this.f602l, 0);
    }

    /* JADX INFO: renamed from: e */
    public boolean m579e() {
        return C1542cb.m836a(this.f602l, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m573a(boolean z) {
        this.f602l = C1542cb.m828a(this.f602l, 0, z);
    }

    /* JADX INFO: renamed from: f */
    public String m580f() {
        return this.f600b;
    }

    /* JADX INFO: renamed from: a */
    public C1527bn m572a(String str) {
        this.f600b = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m581g() {
        this.f600b = null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m582h() {
        return this.f600b != null;
    }

    /* JADX INFO: renamed from: b */
    public void m574b(boolean z) {
        if (!z) {
            this.f600b = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public C1525bl m583i() {
        return this.f601c;
    }

    /* JADX INFO: renamed from: a */
    public C1527bn m571a(C1525bl c1525bl) {
        this.f601c = c1525bl;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public void m584j() {
        this.f601c = null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m585k() {
        return this.f601c != null;
    }

    /* JADX INFO: renamed from: c */
    public void m577c(boolean z) {
        if (!z) {
            this.f601c = null;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e mo389b(int i) {
        return e.m593a(i);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a */
    public void mo386a(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f597j.get(abstractC1571dd.mo1003D()).mo415b().mo413b(abstractC1571dd, this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo391b(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f597j.get(abstractC1571dd.mo1003D()).mo415b().mo411a(abstractC1571dd, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Response(");
        sb.append("resp_code:");
        sb.append(this.f599a);
        if (m582h()) {
            sb.append(", ");
            sb.append("msg:");
            if (this.f600b == null) {
                sb.append("null");
            } else {
                sb.append(this.f600b);
            }
        }
        if (m585k()) {
            sb.append(", ");
            sb.append("imprint:");
            if (this.f601c == null) {
                sb.append("null");
            } else {
                sb.append(this.f601c);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public void m586l() throws C1551ck {
        if (this.f601c != null) {
            this.f601c.m520m();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m564a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            mo391b(new C1564cx(new C1583dp(objectOutputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m563a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f602l = (byte) 0;
            mo386a(new C1564cx(new C1583dp(objectInputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bn$b */
    /* JADX INFO: compiled from: Response.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bn$a */
    /* JADX INFO: compiled from: Response.java */
    private static class a extends AbstractC1581dn<C1527bn> {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1527bn c1527bn) throws C1551ck {
            abstractC1571dd.mo956j();
            while (true) {
                C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
                if (c1565cyMo958l.f815b != 0) {
                    switch (c1565cyMo958l.f816c) {
                        case 1:
                            if (c1565cyMo958l.f815b == 8) {
                                c1527bn.f599a = abstractC1571dd.mo969w();
                                c1527bn.m573a(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 2:
                            if (c1565cyMo958l.f815b == 11) {
                                c1527bn.f600b = abstractC1571dd.mo972z();
                                c1527bn.m574b(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 3:
                            if (c1565cyMo958l.f815b == 12) {
                                c1527bn.f601c = new C1525bl();
                                c1527bn.f601c.mo386a(abstractC1571dd);
                                c1527bn.m577c(true);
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
                    if (!c1527bn.m579e()) {
                        throw new C1572de("Required field 'resp_code' was not found in serialized data! Struct: " + toString());
                    }
                    c1527bn.m586l();
                    return;
                }
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1527bn c1527bn) throws C1551ck {
            c1527bn.m586l();
            abstractC1571dd.mo940a(C1527bn.f593f);
            abstractC1571dd.mo935a(C1527bn.f594g);
            abstractC1571dd.mo933a(c1527bn.f599a);
            abstractC1571dd.mo947c();
            if (c1527bn.f600b != null && c1527bn.m582h()) {
                abstractC1571dd.mo935a(C1527bn.f595h);
                abstractC1571dd.mo941a(c1527bn.f600b);
                abstractC1571dd.mo947c();
            }
            if (c1527bn.f601c != null && c1527bn.m585k()) {
                abstractC1571dd.mo935a(C1527bn.f596i);
                c1527bn.f601c.mo391b(abstractC1571dd);
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo949d();
            abstractC1571dd.mo946b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bn$d */
    /* JADX INFO: compiled from: Response.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bn$c */
    /* JADX INFO: compiled from: Response.java */
    private static class c extends AbstractC1582do<C1527bn> {
        private c() {
        }

        /* synthetic */ c(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1527bn c1527bn) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1577dj.mo933a(c1527bn.f599a);
            BitSet bitSet = new BitSet();
            if (c1527bn.m582h()) {
                bitSet.set(0);
            }
            if (c1527bn.m585k()) {
                bitSet.set(1);
            }
            c1577dj.m1011a(bitSet, 2);
            if (c1527bn.m582h()) {
                c1577dj.mo941a(c1527bn.f600b);
            }
            if (c1527bn.m585k()) {
                c1527bn.f601c.mo391b(c1577dj);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1527bn c1527bn) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1527bn.f599a = c1577dj.mo969w();
            c1527bn.m573a(true);
            BitSet bitSetM1012b = c1577dj.m1012b(2);
            if (bitSetM1012b.get(0)) {
                c1527bn.f600b = c1577dj.mo972z();
                c1527bn.m574b(true);
            }
            if (bitSetM1012b.get(1)) {
                c1527bn.f601c = new C1525bl();
                c1527bn.f601c.mo386a(c1577dj);
                c1527bn.m577c(true);
            }
        }
    }
}
