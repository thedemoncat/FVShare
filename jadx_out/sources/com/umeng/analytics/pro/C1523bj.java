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

/* JADX INFO: renamed from: com.umeng.analytics.pro.bj */
/* JADX INFO: compiled from: IdSnapshot.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1523bj implements InterfaceC1545ce<C1523bj, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final Map<e, C1557cq> f514d;

    /* JADX INFO: renamed from: e */
    private static final long f515e = -6496538196005191531L;

    /* JADX INFO: renamed from: f */
    private static final C1576di f516f = new C1576di("IdSnapshot");

    /* JADX INFO: renamed from: g */
    private static final C1565cy f517g = new C1565cy("identity", (byte) 11, 1);

    /* JADX INFO: renamed from: h */
    private static final C1565cy f518h = new C1565cy("ts", (byte) 10, 2);

    /* JADX INFO: renamed from: i */
    private static final C1565cy f519i = new C1565cy("version", (byte) 8, 3);

    /* JADX INFO: renamed from: j */
    private static final Map<Class<? extends InterfaceC1579dl>, InterfaceC1580dm> f520j = new HashMap();

    /* JADX INFO: renamed from: k */
    private static final int f521k = 0;

    /* JADX INFO: renamed from: l */
    private static final int f522l = 1;

    /* JADX INFO: renamed from: a */
    public String f523a;

    /* JADX INFO: renamed from: b */
    public long f524b;

    /* JADX INFO: renamed from: c */
    public int f525c;

    /* JADX INFO: renamed from: m */
    private byte f526m;

    static {
        f520j.put(AbstractC1581dn.class, new b(null));
        f520j.put(AbstractC1582do.class, new d(null));
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.IDENTITY, new C1557cq("identity", (byte) 1, new C1558cr((byte) 11)));
        enumMap.put(e.TS, new C1557cq("ts", (byte) 1, new C1558cr((byte) 10)));
        enumMap.put(e.VERSION, new C1557cq("version", (byte) 1, new C1558cr((byte) 8)));
        f514d = Collections.unmodifiableMap(enumMap);
        C1557cq.m922a(C1523bj.class, f514d);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bj$e */
    /* JADX INFO: compiled from: IdSnapshot.java */
    public enum e implements InterfaceC1552cl {
        IDENTITY(1, "identity"),
        TS(2, "ts"),
        VERSION(3, "version");


        /* JADX INFO: renamed from: d */
        private static final Map<String, e> f530d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f532e;

        /* JADX INFO: renamed from: f */
        private final String f533f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f530d.put(eVar.mo423b(), eVar);
            }
        }

        /* JADX INFO: renamed from: a */
        public static e m454a(int i) {
            switch (i) {
                case 1:
                    return IDENTITY;
                case 2:
                    return TS;
                case 3:
                    return VERSION;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m456b(int i) {
            e eVarM454a = m454a(i);
            if (eVarM454a == null) {
                throw new IllegalArgumentException("Field " + i + " doesn't exist!");
            }
            return eVarM454a;
        }

        /* JADX INFO: renamed from: a */
        public static e m455a(String str) {
            return f530d.get(str);
        }

        e(short s, String str) {
            this.f532e = s;
            this.f533f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: a */
        public short mo422a() {
            return this.f532e;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: b */
        public String mo423b() {
            return this.f533f;
        }
    }

    public C1523bj() {
        this.f526m = (byte) 0;
    }

    public C1523bj(String str, long j, int i) {
        this();
        this.f523a = str;
        this.f524b = j;
        m435b(true);
        this.f525c = i;
        m438c(true);
    }

    public C1523bj(C1523bj c1523bj) {
        this.f526m = (byte) 0;
        this.f526m = c1523bj.f526m;
        if (c1523bj.m440e()) {
            this.f523a = c1523bj.f523a;
        }
        this.f524b = c1523bj.f524b;
        this.f525c = c1523bj.f525c;
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1523bj mo409p() {
        return new C1523bj(this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo390b() {
        this.f523a = null;
        m435b(false);
        this.f524b = 0L;
        m438c(false);
        this.f525c = 0;
    }

    /* JADX INFO: renamed from: c */
    public String m437c() {
        return this.f523a;
    }

    /* JADX INFO: renamed from: a */
    public C1523bj m433a(String str) {
        this.f523a = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public void m439d() {
        this.f523a = null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m440e() {
        return this.f523a != null;
    }

    /* JADX INFO: renamed from: a */
    public void m434a(boolean z) {
        if (!z) {
            this.f523a = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public long m441f() {
        return this.f524b;
    }

    /* JADX INFO: renamed from: a */
    public C1523bj m432a(long j) {
        this.f524b = j;
        m435b(true);
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m442g() {
        this.f526m = C1542cb.m840b(this.f526m, 0);
    }

    /* JADX INFO: renamed from: h */
    public boolean m443h() {
        return C1542cb.m836a(this.f526m, 0);
    }

    /* JADX INFO: renamed from: b */
    public void m435b(boolean z) {
        this.f526m = C1542cb.m828a(this.f526m, 0, z);
    }

    /* JADX INFO: renamed from: i */
    public int m444i() {
        return this.f525c;
    }

    /* JADX INFO: renamed from: a */
    public C1523bj m431a(int i) {
        this.f525c = i;
        m438c(true);
        return this;
    }

    /* JADX INFO: renamed from: j */
    public void m445j() {
        this.f526m = C1542cb.m840b(this.f526m, 1);
    }

    /* JADX INFO: renamed from: k */
    public boolean m446k() {
        return C1542cb.m836a(this.f526m, 1);
    }

    /* JADX INFO: renamed from: c */
    public void m438c(boolean z) {
        this.f526m = C1542cb.m828a(this.f526m, 1, z);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public e mo389b(int i) {
        return e.m454a(i);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a */
    public void mo386a(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f520j.get(abstractC1571dd.mo1003D()).mo415b().mo413b(abstractC1571dd, this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo391b(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f520j.get(abstractC1571dd.mo1003D()).mo415b().mo411a(abstractC1571dd, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdSnapshot(");
        sb.append("identity:");
        if (this.f523a == null) {
            sb.append("null");
        } else {
            sb.append(this.f523a);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f524b);
        sb.append(", ");
        sb.append("version:");
        sb.append(this.f525c);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: l */
    public void m447l() throws C1551ck {
        if (this.f523a == null) {
            throw new C1572de("Required field 'identity' was not present! Struct: " + toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m425a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            mo391b(new C1564cx(new C1583dp(objectOutputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m424a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f526m = (byte) 0;
            mo386a(new C1564cx(new C1583dp(objectInputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bj$b */
    /* JADX INFO: compiled from: IdSnapshot.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bj$a */
    /* JADX INFO: compiled from: IdSnapshot.java */
    private static class a extends AbstractC1581dn<C1523bj> {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1523bj c1523bj) throws C1551ck {
            abstractC1571dd.mo956j();
            while (true) {
                C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
                if (c1565cyMo958l.f815b != 0) {
                    switch (c1565cyMo958l.f816c) {
                        case 1:
                            if (c1565cyMo958l.f815b == 11) {
                                c1523bj.f523a = abstractC1571dd.mo972z();
                                c1523bj.m434a(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 2:
                            if (c1565cyMo958l.f815b == 10) {
                                c1523bj.f524b = abstractC1571dd.mo970x();
                                c1523bj.m435b(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 3:
                            if (c1565cyMo958l.f815b == 8) {
                                c1523bj.f525c = abstractC1571dd.mo969w();
                                c1523bj.m438c(true);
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
                    if (!c1523bj.m443h()) {
                        throw new C1572de("Required field 'ts' was not found in serialized data! Struct: " + toString());
                    }
                    if (!c1523bj.m446k()) {
                        throw new C1572de("Required field 'version' was not found in serialized data! Struct: " + toString());
                    }
                    c1523bj.m447l();
                    return;
                }
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1523bj c1523bj) throws C1551ck {
            c1523bj.m447l();
            abstractC1571dd.mo940a(C1523bj.f516f);
            if (c1523bj.f523a != null) {
                abstractC1571dd.mo935a(C1523bj.f517g);
                abstractC1571dd.mo941a(c1523bj.f523a);
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo935a(C1523bj.f518h);
            abstractC1571dd.mo934a(c1523bj.f524b);
            abstractC1571dd.mo947c();
            abstractC1571dd.mo935a(C1523bj.f519i);
            abstractC1571dd.mo933a(c1523bj.f525c);
            abstractC1571dd.mo947c();
            abstractC1571dd.mo949d();
            abstractC1571dd.mo946b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bj$d */
    /* JADX INFO: compiled from: IdSnapshot.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bj$c */
    /* JADX INFO: compiled from: IdSnapshot.java */
    private static class c extends AbstractC1582do<C1523bj> {
        private c() {
        }

        /* synthetic */ c(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1523bj c1523bj) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1577dj.mo941a(c1523bj.f523a);
            c1577dj.mo934a(c1523bj.f524b);
            c1577dj.mo933a(c1523bj.f525c);
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1523bj c1523bj) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1523bj.f523a = c1577dj.mo972z();
            c1523bj.m434a(true);
            c1523bj.f524b = c1577dj.mo970x();
            c1523bj.m435b(true);
            c1523bj.f525c = c1577dj.mo969w();
            c1523bj.m438c(true);
        }
    }
}
