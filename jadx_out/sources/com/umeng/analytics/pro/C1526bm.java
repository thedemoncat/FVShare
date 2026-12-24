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

/* JADX INFO: renamed from: com.umeng.analytics.pro.bm */
/* JADX INFO: compiled from: ImprintValue.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1526bm implements InterfaceC1545ce<C1526bm, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final Map<e, C1557cq> f571d;

    /* JADX INFO: renamed from: e */
    private static final long f572e = 7501688097813630241L;

    /* JADX INFO: renamed from: f */
    private static final C1576di f573f = new C1576di("ImprintValue");

    /* JADX INFO: renamed from: g */
    private static final C1565cy f574g = new C1565cy("value", (byte) 11, 1);

    /* JADX INFO: renamed from: h */
    private static final C1565cy f575h = new C1565cy("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i */
    private static final C1565cy f576i = new C1565cy("guid", (byte) 11, 3);

    /* JADX INFO: renamed from: j */
    private static final Map<Class<? extends InterfaceC1579dl>, InterfaceC1580dm> f577j = new HashMap();

    /* JADX INFO: renamed from: k */
    private static final int f578k = 0;

    /* JADX INFO: renamed from: a */
    public String f579a;

    /* JADX INFO: renamed from: b */
    public long f580b;

    /* JADX INFO: renamed from: c */
    public String f581c;

    /* JADX INFO: renamed from: l */
    private byte f582l;

    /* JADX INFO: renamed from: m */
    private e[] f583m;

    static {
        f577j.put(AbstractC1581dn.class, new b(null));
        f577j.put(AbstractC1582do.class, new d(null));
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.VALUE, new C1557cq("value", (byte) 2, new C1558cr((byte) 11)));
        enumMap.put(e.TS, new C1557cq("ts", (byte) 1, new C1558cr((byte) 10)));
        enumMap.put(e.GUID, new C1557cq("guid", (byte) 1, new C1558cr((byte) 11)));
        f571d = Collections.unmodifiableMap(enumMap);
        C1557cq.m922a(C1526bm.class, f571d);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bm$e */
    /* JADX INFO: compiled from: ImprintValue.java */
    public enum e implements InterfaceC1552cl {
        VALUE(1, "value"),
        TS(2, "ts"),
        GUID(3, "guid");


        /* JADX INFO: renamed from: d */
        private static final Map<String, e> f587d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f589e;

        /* JADX INFO: renamed from: f */
        private final String f590f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f587d.put(eVar.mo423b(), eVar);
            }
        }

        /* JADX INFO: renamed from: a */
        public static e m560a(int i) {
            switch (i) {
                case 1:
                    return VALUE;
                case 2:
                    return TS;
                case 3:
                    return GUID;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m562b(int i) {
            e eVarM560a = m560a(i);
            if (eVarM560a == null) {
                throw new IllegalArgumentException("Field " + i + " doesn't exist!");
            }
            return eVarM560a;
        }

        /* JADX INFO: renamed from: a */
        public static e m561a(String str) {
            return f587d.get(str);
        }

        e(short s, String str) {
            this.f589e = s;
            this.f590f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: a */
        public short mo422a() {
            return this.f589e;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: b */
        public String mo423b() {
            return this.f590f;
        }
    }

    public C1526bm() {
        this.f582l = (byte) 0;
        this.f583m = new e[]{e.VALUE};
    }

    public C1526bm(long j, String str) {
        this();
        this.f580b = j;
        m542b(true);
        this.f581c = str;
    }

    public C1526bm(C1526bm c1526bm) {
        this.f582l = (byte) 0;
        this.f583m = new e[]{e.VALUE};
        this.f582l = c1526bm.f582l;
        if (c1526bm.m546e()) {
            this.f579a = c1526bm.f579a;
        }
        this.f580b = c1526bm.f580b;
        if (c1526bm.m552k()) {
            this.f581c = c1526bm.f581c;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1526bm mo409p() {
        return new C1526bm(this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo390b() {
        this.f579a = null;
        m542b(false);
        this.f580b = 0L;
        this.f581c = null;
    }

    /* JADX INFO: renamed from: c */
    public String m543c() {
        return this.f579a;
    }

    /* JADX INFO: renamed from: a */
    public C1526bm m539a(String str) {
        this.f579a = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public void m545d() {
        this.f579a = null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m546e() {
        return this.f579a != null;
    }

    /* JADX INFO: renamed from: a */
    public void m540a(boolean z) {
        if (!z) {
            this.f579a = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public long m547f() {
        return this.f580b;
    }

    /* JADX INFO: renamed from: a */
    public C1526bm m538a(long j) {
        this.f580b = j;
        m542b(true);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m548g() {
        this.f582l = C1542cb.m840b(this.f582l, 0);
    }

    /* JADX INFO: renamed from: h */
    public boolean m549h() {
        return C1542cb.m836a(this.f582l, 0);
    }

    /* JADX INFO: renamed from: b */
    public void m542b(boolean z) {
        this.f582l = C1542cb.m828a(this.f582l, 0, z);
    }

    /* JADX INFO: renamed from: i */
    public String m550i() {
        return this.f581c;
    }

    /* JADX INFO: renamed from: b */
    public C1526bm m541b(String str) {
        this.f581c = str;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public void m551j() {
        this.f581c = null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m552k() {
        return this.f581c != null;
    }

    /* JADX INFO: renamed from: c */
    public void m544c(boolean z) {
        if (!z) {
            this.f581c = null;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e mo389b(int i) {
        return e.m560a(i);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a */
    public void mo386a(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f577j.get(abstractC1571dd.mo1003D()).mo415b().mo413b(abstractC1571dd, this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo391b(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f577j.get(abstractC1571dd.mo1003D()).mo415b().mo411a(abstractC1571dd, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImprintValue(");
        boolean z = true;
        if (m546e()) {
            sb.append("value:");
            if (this.f579a == null) {
                sb.append("null");
            } else {
                sb.append(this.f579a);
            }
            z = false;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("ts:");
        sb.append(this.f580b);
        sb.append(", ");
        sb.append("guid:");
        if (this.f581c == null) {
            sb.append("null");
        } else {
            sb.append(this.f581c);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public void m553l() throws C1551ck {
        if (this.f581c == null) {
            throw new C1572de("Required field 'guid' was not present! Struct: " + toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m531a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            mo391b(new C1564cx(new C1583dp(objectOutputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m530a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f582l = (byte) 0;
            mo386a(new C1564cx(new C1583dp(objectInputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bm$b */
    /* JADX INFO: compiled from: ImprintValue.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bm$a */
    /* JADX INFO: compiled from: ImprintValue.java */
    private static class a extends AbstractC1581dn<C1526bm> {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1526bm c1526bm) throws C1551ck {
            abstractC1571dd.mo956j();
            while (true) {
                C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
                if (c1565cyMo958l.f815b != 0) {
                    switch (c1565cyMo958l.f816c) {
                        case 1:
                            if (c1565cyMo958l.f815b == 11) {
                                c1526bm.f579a = abstractC1571dd.mo972z();
                                c1526bm.m540a(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 2:
                            if (c1565cyMo958l.f815b == 10) {
                                c1526bm.f580b = abstractC1571dd.mo970x();
                                c1526bm.m542b(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 3:
                            if (c1565cyMo958l.f815b == 11) {
                                c1526bm.f581c = abstractC1571dd.mo972z();
                                c1526bm.m544c(true);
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
                    if (!c1526bm.m549h()) {
                        throw new C1572de("Required field 'ts' was not found in serialized data! Struct: " + toString());
                    }
                    c1526bm.m553l();
                    return;
                }
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1526bm c1526bm) throws C1551ck {
            c1526bm.m553l();
            abstractC1571dd.mo940a(C1526bm.f573f);
            if (c1526bm.f579a != null && c1526bm.m546e()) {
                abstractC1571dd.mo935a(C1526bm.f574g);
                abstractC1571dd.mo941a(c1526bm.f579a);
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo935a(C1526bm.f575h);
            abstractC1571dd.mo934a(c1526bm.f580b);
            abstractC1571dd.mo947c();
            if (c1526bm.f581c != null) {
                abstractC1571dd.mo935a(C1526bm.f576i);
                abstractC1571dd.mo941a(c1526bm.f581c);
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo949d();
            abstractC1571dd.mo946b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bm$d */
    /* JADX INFO: compiled from: ImprintValue.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bm$c */
    /* JADX INFO: compiled from: ImprintValue.java */
    private static class c extends AbstractC1582do<C1526bm> {
        private c() {
        }

        /* synthetic */ c(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1526bm c1526bm) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1577dj.mo934a(c1526bm.f580b);
            c1577dj.mo941a(c1526bm.f581c);
            BitSet bitSet = new BitSet();
            if (c1526bm.m546e()) {
                bitSet.set(0);
            }
            c1577dj.m1011a(bitSet, 1);
            if (c1526bm.m546e()) {
                c1577dj.mo941a(c1526bm.f579a);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1526bm c1526bm) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1526bm.f580b = c1577dj.mo970x();
            c1526bm.m542b(true);
            c1526bm.f581c = c1577dj.mo972z();
            c1526bm.m544c(true);
            if (c1577dj.m1012b(1).get(0)) {
                c1526bm.f579a = c1577dj.mo972z();
                c1526bm.m540a(true);
            }
        }
    }
}
