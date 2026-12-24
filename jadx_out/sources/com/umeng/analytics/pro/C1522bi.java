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

/* JADX INFO: renamed from: com.umeng.analytics.pro.bi */
/* JADX INFO: compiled from: IdJournal.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1522bi implements InterfaceC1545ce<C1522bi, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: e */
    public static final Map<e, C1557cq> f491e;

    /* JADX INFO: renamed from: f */
    private static final long f492f = 9132678615281394583L;

    /* JADX INFO: renamed from: g */
    private static final C1576di f493g = new C1576di("IdJournal");

    /* JADX INFO: renamed from: h */
    private static final C1565cy f494h = new C1565cy("domain", (byte) 11, 1);

    /* JADX INFO: renamed from: i */
    private static final C1565cy f495i = new C1565cy("old_id", (byte) 11, 2);

    /* JADX INFO: renamed from: j */
    private static final C1565cy f496j = new C1565cy("new_id", (byte) 11, 3);

    /* JADX INFO: renamed from: k */
    private static final C1565cy f497k = new C1565cy("ts", (byte) 10, 4);

    /* JADX INFO: renamed from: l */
    private static final Map<Class<? extends InterfaceC1579dl>, InterfaceC1580dm> f498l = new HashMap();

    /* JADX INFO: renamed from: m */
    private static final int f499m = 0;

    /* JADX INFO: renamed from: a */
    public String f500a;

    /* JADX INFO: renamed from: b */
    public String f501b;

    /* JADX INFO: renamed from: c */
    public String f502c;

    /* JADX INFO: renamed from: d */
    public long f503d;

    /* JADX INFO: renamed from: n */
    private byte f504n;

    /* JADX INFO: renamed from: o */
    private e[] f505o;

    static {
        f498l.put(AbstractC1581dn.class, new b(null));
        f498l.put(AbstractC1582do.class, new d(null));
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.DOMAIN, new C1557cq("domain", (byte) 1, new C1558cr((byte) 11)));
        enumMap.put(e.OLD_ID, new C1557cq("old_id", (byte) 2, new C1558cr((byte) 11)));
        enumMap.put(e.NEW_ID, new C1557cq("new_id", (byte) 1, new C1558cr((byte) 11)));
        enumMap.put(e.TS, new C1557cq("ts", (byte) 1, new C1558cr((byte) 10)));
        f491e = Collections.unmodifiableMap(enumMap);
        C1557cq.m922a(C1522bi.class, f491e);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bi$e */
    /* JADX INFO: compiled from: IdJournal.java */
    public enum e implements InterfaceC1552cl {
        DOMAIN(1, "domain"),
        OLD_ID(2, "old_id"),
        NEW_ID(3, "new_id"),
        TS(4, "ts");


        /* JADX INFO: renamed from: e */
        private static final Map<String, e> f510e = new HashMap();

        /* JADX INFO: renamed from: f */
        private final short f512f;

        /* JADX INFO: renamed from: g */
        private final String f513g;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f510e.put(eVar.mo423b(), eVar);
            }
        }

        /* JADX INFO: renamed from: a */
        public static e m419a(int i) {
            switch (i) {
                case 1:
                    return DOMAIN;
                case 2:
                    return OLD_ID;
                case 3:
                    return NEW_ID;
                case 4:
                    return TS;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m421b(int i) {
            e eVarM419a = m419a(i);
            if (eVarM419a == null) {
                throw new IllegalArgumentException("Field " + i + " doesn't exist!");
            }
            return eVarM419a;
        }

        /* JADX INFO: renamed from: a */
        public static e m420a(String str) {
            return f510e.get(str);
        }

        e(short s, String str) {
            this.f512f = s;
            this.f513g = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: a */
        public short mo422a() {
            return this.f512f;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: b */
        public String mo423b() {
            return this.f513g;
        }
    }

    public C1522bi() {
        this.f504n = (byte) 0;
        this.f505o = new e[]{e.OLD_ID};
    }

    public C1522bi(String str, String str2, long j) {
        this();
        this.f500a = str;
        this.f502c = str2;
        this.f503d = j;
        m397d(true);
    }

    public C1522bi(C1522bi c1522bi) {
        this.f504n = (byte) 0;
        this.f505o = new e[]{e.OLD_ID};
        this.f504n = c1522bi.f504n;
        if (c1522bi.m398e()) {
            this.f500a = c1522bi.f500a;
        }
        if (c1522bi.m401h()) {
            this.f501b = c1522bi.f501b;
        }
        if (c1522bi.m404k()) {
            this.f502c = c1522bi.f502c;
        }
        this.f503d = c1522bi.f503d;
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1522bi mo409p() {
        return new C1522bi(this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo390b() {
        this.f500a = null;
        this.f501b = null;
        this.f502c = null;
        m397d(false);
        this.f503d = 0L;
    }

    /* JADX INFO: renamed from: c */
    public String m394c() {
        return this.f500a;
    }

    /* JADX INFO: renamed from: a */
    public C1522bi m385a(String str) {
        this.f500a = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public void m396d() {
        this.f500a = null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m398e() {
        return this.f500a != null;
    }

    /* JADX INFO: renamed from: a */
    public void m387a(boolean z) {
        if (!z) {
            this.f500a = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public String m399f() {
        return this.f501b;
    }

    /* JADX INFO: renamed from: b */
    public C1522bi m388b(String str) {
        this.f501b = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m400g() {
        this.f501b = null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m401h() {
        return this.f501b != null;
    }

    /* JADX INFO: renamed from: b */
    public void m392b(boolean z) {
        if (!z) {
            this.f501b = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public String m402i() {
        return this.f502c;
    }

    /* JADX INFO: renamed from: c */
    public C1522bi m393c(String str) {
        this.f502c = str;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public void m403j() {
        this.f502c = null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m404k() {
        return this.f502c != null;
    }

    /* JADX INFO: renamed from: c */
    public void m395c(boolean z) {
        if (!z) {
            this.f502c = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public long m405l() {
        return this.f503d;
    }

    /* JADX INFO: renamed from: a */
    public C1522bi m384a(long j) {
        this.f503d = j;
        m397d(true);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public void m406m() {
        this.f504n = C1542cb.m840b(this.f504n, 0);
    }

    /* JADX INFO: renamed from: n */
    public boolean m407n() {
        return C1542cb.m836a(this.f504n, 0);
    }

    /* JADX INFO: renamed from: d */
    public void m397d(boolean z) {
        this.f504n = C1542cb.m828a(this.f504n, 0, z);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e mo389b(int i) {
        return e.m419a(i);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a */
    public void mo386a(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f498l.get(abstractC1571dd.mo1003D()).mo415b().mo413b(abstractC1571dd, this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo391b(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f498l.get(abstractC1571dd.mo1003D()).mo415b().mo411a(abstractC1571dd, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdJournal(");
        sb.append("domain:");
        if (this.f500a == null) {
            sb.append("null");
        } else {
            sb.append(this.f500a);
        }
        if (m401h()) {
            sb.append(", ");
            sb.append("old_id:");
            if (this.f501b == null) {
                sb.append("null");
            } else {
                sb.append(this.f501b);
            }
        }
        sb.append(", ");
        sb.append("new_id:");
        if (this.f502c == null) {
            sb.append("null");
        } else {
            sb.append(this.f502c);
        }
        sb.append(", ");
        sb.append("ts:");
        sb.append(this.f503d);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: o */
    public void m408o() throws C1551ck {
        if (this.f500a == null) {
            throw new C1572de("Required field 'domain' was not present! Struct: " + toString());
        }
        if (this.f502c == null) {
            throw new C1572de("Required field 'new_id' was not present! Struct: " + toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m376a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            mo391b(new C1564cx(new C1583dp(objectOutputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m375a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f504n = (byte) 0;
            mo386a(new C1564cx(new C1583dp(objectInputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bi$b */
    /* JADX INFO: compiled from: IdJournal.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bi$a */
    /* JADX INFO: compiled from: IdJournal.java */
    private static class a extends AbstractC1581dn<C1522bi> {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1522bi c1522bi) throws C1551ck {
            abstractC1571dd.mo956j();
            while (true) {
                C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
                if (c1565cyMo958l.f815b != 0) {
                    switch (c1565cyMo958l.f816c) {
                        case 1:
                            if (c1565cyMo958l.f815b == 11) {
                                c1522bi.f500a = abstractC1571dd.mo972z();
                                c1522bi.m387a(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 2:
                            if (c1565cyMo958l.f815b == 11) {
                                c1522bi.f501b = abstractC1571dd.mo972z();
                                c1522bi.m392b(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 3:
                            if (c1565cyMo958l.f815b == 11) {
                                c1522bi.f502c = abstractC1571dd.mo972z();
                                c1522bi.m395c(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 4:
                            if (c1565cyMo958l.f815b == 10) {
                                c1522bi.f503d = abstractC1571dd.mo970x();
                                c1522bi.m397d(true);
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
                    if (!c1522bi.m407n()) {
                        throw new C1572de("Required field 'ts' was not found in serialized data! Struct: " + toString());
                    }
                    c1522bi.m408o();
                    return;
                }
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1522bi c1522bi) throws C1551ck {
            c1522bi.m408o();
            abstractC1571dd.mo940a(C1522bi.f493g);
            if (c1522bi.f500a != null) {
                abstractC1571dd.mo935a(C1522bi.f494h);
                abstractC1571dd.mo941a(c1522bi.f500a);
                abstractC1571dd.mo947c();
            }
            if (c1522bi.f501b != null && c1522bi.m401h()) {
                abstractC1571dd.mo935a(C1522bi.f495i);
                abstractC1571dd.mo941a(c1522bi.f501b);
                abstractC1571dd.mo947c();
            }
            if (c1522bi.f502c != null) {
                abstractC1571dd.mo935a(C1522bi.f496j);
                abstractC1571dd.mo941a(c1522bi.f502c);
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo935a(C1522bi.f497k);
            abstractC1571dd.mo934a(c1522bi.f503d);
            abstractC1571dd.mo947c();
            abstractC1571dd.mo949d();
            abstractC1571dd.mo946b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bi$d */
    /* JADX INFO: compiled from: IdJournal.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bi$c */
    /* JADX INFO: compiled from: IdJournal.java */
    private static class c extends AbstractC1582do<C1522bi> {
        private c() {
        }

        /* synthetic */ c(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1522bi c1522bi) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1577dj.mo941a(c1522bi.f500a);
            c1577dj.mo941a(c1522bi.f502c);
            c1577dj.mo934a(c1522bi.f503d);
            BitSet bitSet = new BitSet();
            if (c1522bi.m401h()) {
                bitSet.set(0);
            }
            c1577dj.m1011a(bitSet, 1);
            if (c1522bi.m401h()) {
                c1577dj.mo941a(c1522bi.f501b);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1522bi c1522bi) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1522bi.f500a = c1577dj.mo972z();
            c1522bi.m387a(true);
            c1522bi.f502c = c1577dj.mo972z();
            c1522bi.m395c(true);
            c1522bi.f503d = c1577dj.mo970x();
            c1522bi.m397d(true);
            if (c1577dj.m1012b(1).get(0)) {
                c1522bi.f501b = c1577dj.mo972z();
                c1522bi.m392b(true);
            }
        }
    }
}
