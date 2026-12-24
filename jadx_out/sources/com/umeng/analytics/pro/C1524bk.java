package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bk */
/* JADX INFO: compiled from: IdTracking.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1524bk implements InterfaceC1545ce<C1524bk, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: d */
    public static final Map<e, C1557cq> f534d;

    /* JADX INFO: renamed from: e */
    private static final long f535e = -5764118265293965743L;

    /* JADX INFO: renamed from: f */
    private static final C1576di f536f = new C1576di("IdTracking");

    /* JADX INFO: renamed from: g */
    private static final C1565cy f537g = new C1565cy("snapshots", (byte) 13, 1);

    /* JADX INFO: renamed from: h */
    private static final C1565cy f538h = new C1565cy("journals", (byte) 15, 2);

    /* JADX INFO: renamed from: i */
    private static final C1565cy f539i = new C1565cy("checksum", (byte) 11, 3);

    /* JADX INFO: renamed from: j */
    private static final Map<Class<? extends InterfaceC1579dl>, InterfaceC1580dm> f540j = new HashMap();

    /* JADX INFO: renamed from: a */
    public Map<String, C1523bj> f541a;

    /* JADX INFO: renamed from: b */
    public List<C1522bi> f542b;

    /* JADX INFO: renamed from: c */
    public String f543c;

    /* JADX INFO: renamed from: k */
    private e[] f544k;

    static {
        f540j.put(AbstractC1581dn.class, new b(null));
        f540j.put(AbstractC1582do.class, new d(null));
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.SNAPSHOTS, new C1557cq("snapshots", (byte) 1, new C1560ct((byte) 13, new C1558cr((byte) 11), new C1562cv((byte) 12, C1523bj.class))));
        enumMap.put(e.JOURNALS, new C1557cq("journals", (byte) 2, new C1559cs((byte) 15, new C1562cv((byte) 12, C1522bi.class))));
        enumMap.put(e.CHECKSUM, new C1557cq("checksum", (byte) 2, new C1558cr((byte) 11)));
        f534d = Collections.unmodifiableMap(enumMap);
        C1557cq.m922a(C1524bk.class, f534d);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bk$e */
    /* JADX INFO: compiled from: IdTracking.java */
    public enum e implements InterfaceC1552cl {
        SNAPSHOTS(1, "snapshots"),
        JOURNALS(2, "journals"),
        CHECKSUM(3, "checksum");


        /* JADX INFO: renamed from: d */
        private static final Map<String, e> f548d = new HashMap();

        /* JADX INFO: renamed from: e */
        private final short f550e;

        /* JADX INFO: renamed from: f */
        private final String f551f;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f548d.put(eVar.mo423b(), eVar);
            }
        }

        /* JADX INFO: renamed from: a */
        public static e m492a(int i) {
            switch (i) {
                case 1:
                    return SNAPSHOTS;
                case 2:
                    return JOURNALS;
                case 3:
                    return CHECKSUM;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m494b(int i) {
            e eVarM492a = m492a(i);
            if (eVarM492a == null) {
                throw new IllegalArgumentException("Field " + i + " doesn't exist!");
            }
            return eVarM492a;
        }

        /* JADX INFO: renamed from: a */
        public static e m493a(String str) {
            return f548d.get(str);
        }

        e(short s, String str) {
            this.f550e = s;
            this.f551f = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: a */
        public short mo422a() {
            return this.f550e;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: b */
        public String mo423b() {
            return this.f551f;
        }
    }

    public C1524bk() {
        this.f544k = new e[]{e.JOURNALS, e.CHECKSUM};
    }

    public C1524bk(Map<String, C1523bj> map) {
        this();
        this.f541a = map;
    }

    public C1524bk(C1524bk c1524bk) {
        this.f544k = new e[]{e.JOURNALS, e.CHECKSUM};
        if (c1524bk.m476f()) {
            HashMap map = new HashMap();
            for (Map.Entry<String, C1523bj> entry : c1524bk.f541a.entrySet()) {
                map.put(entry.getKey(), new C1523bj(entry.getValue()));
            }
            this.f541a = map;
        }
        if (c1524bk.m481k()) {
            ArrayList arrayList = new ArrayList();
            Iterator<C1522bi> it = c1524bk.f542b.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1522bi(it.next()));
            }
            this.f542b = arrayList;
        }
        if (c1524bk.m484n()) {
            this.f543c = c1524bk.f543c;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1524bk mo409p() {
        return new C1524bk(this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo390b() {
        this.f541a = null;
        this.f542b = null;
        this.f543c = null;
    }

    /* JADX INFO: renamed from: c */
    public int m472c() {
        if (this.f541a == null) {
            return 0;
        }
        return this.f541a.size();
    }

    /* JADX INFO: renamed from: a */
    public void m469a(String str, C1523bj c1523bj) {
        if (this.f541a == null) {
            this.f541a = new HashMap();
        }
        this.f541a.put(str, c1523bj);
    }

    /* JADX INFO: renamed from: d */
    public Map<String, C1523bj> m474d() {
        return this.f541a;
    }

    /* JADX INFO: renamed from: a */
    public C1524bk m467a(Map<String, C1523bj> map) {
        this.f541a = map;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public void m475e() {
        this.f541a = null;
    }

    /* JADX INFO: renamed from: f */
    public boolean m476f() {
        return this.f541a != null;
    }

    /* JADX INFO: renamed from: a */
    public void m470a(boolean z) {
        if (!z) {
            this.f541a = null;
        }
    }

    /* JADX INFO: renamed from: g */
    public int m477g() {
        if (this.f542b == null) {
            return 0;
        }
        return this.f542b.size();
    }

    /* JADX INFO: renamed from: h */
    public Iterator<C1522bi> m478h() {
        if (this.f542b == null) {
            return null;
        }
        return this.f542b.iterator();
    }

    /* JADX INFO: renamed from: a */
    public void m468a(C1522bi c1522bi) {
        if (this.f542b == null) {
            this.f542b = new ArrayList();
        }
        this.f542b.add(c1522bi);
    }

    /* JADX INFO: renamed from: i */
    public List<C1522bi> m479i() {
        return this.f542b;
    }

    /* JADX INFO: renamed from: a */
    public C1524bk m466a(List<C1522bi> list) {
        this.f542b = list;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public void m480j() {
        this.f542b = null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m481k() {
        return this.f542b != null;
    }

    /* JADX INFO: renamed from: b */
    public void m471b(boolean z) {
        if (!z) {
            this.f542b = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public String m482l() {
        return this.f543c;
    }

    /* JADX INFO: renamed from: a */
    public C1524bk m465a(String str) {
        this.f543c = str;
        return this;
    }

    /* JADX INFO: renamed from: m */
    public void m483m() {
        this.f543c = null;
    }

    /* JADX INFO: renamed from: n */
    public boolean m484n() {
        return this.f543c != null;
    }

    /* JADX INFO: renamed from: c */
    public void m473c(boolean z) {
        if (!z) {
            this.f543c = null;
        }
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e mo389b(int i) {
        return e.m492a(i);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a */
    public void mo386a(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f540j.get(abstractC1571dd.mo1003D()).mo415b().mo413b(abstractC1571dd, this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo391b(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f540j.get(abstractC1571dd.mo1003D()).mo415b().mo411a(abstractC1571dd, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IdTracking(");
        sb.append("snapshots:");
        if (this.f541a == null) {
            sb.append("null");
        } else {
            sb.append(this.f541a);
        }
        if (m481k()) {
            sb.append(", ");
            sb.append("journals:");
            if (this.f542b == null) {
                sb.append("null");
            } else {
                sb.append(this.f542b);
            }
        }
        if (m484n()) {
            sb.append(", ");
            sb.append("checksum:");
            if (this.f543c == null) {
                sb.append("null");
            } else {
                sb.append(this.f543c);
            }
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: o */
    public void m485o() throws C1551ck {
        if (this.f541a == null) {
            throw new C1572de("Required field 'snapshots' was not present! Struct: " + toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m458a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            mo391b(new C1564cx(new C1583dp(objectOutputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m457a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            mo386a(new C1564cx(new C1583dp(objectInputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bk$b */
    /* JADX INFO: compiled from: IdTracking.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bk$a */
    /* JADX INFO: compiled from: IdTracking.java */
    private static class a extends AbstractC1581dn<C1524bk> {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1524bk c1524bk) throws C1551ck {
            abstractC1571dd.mo956j();
            while (true) {
                C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
                if (c1565cyMo958l.f815b != 0) {
                    switch (c1565cyMo958l.f816c) {
                        case 1:
                            if (c1565cyMo958l.f815b == 13) {
                                C1568da c1568daMo960n = abstractC1571dd.mo960n();
                                c1524bk.f541a = new HashMap(c1568daMo960n.f853c * 2);
                                for (int i = 0; i < c1568daMo960n.f853c; i++) {
                                    String strMo972z = abstractC1571dd.mo972z();
                                    C1523bj c1523bj = new C1523bj();
                                    c1523bj.mo386a(abstractC1571dd);
                                    c1524bk.f541a.put(strMo972z, c1523bj);
                                }
                                abstractC1571dd.mo961o();
                                c1524bk.m470a(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 2:
                            if (c1565cyMo958l.f815b == 15) {
                                C1566cz c1566czMo962p = abstractC1571dd.mo962p();
                                c1524bk.f542b = new ArrayList(c1566czMo962p.f818b);
                                for (int i2 = 0; i2 < c1566czMo962p.f818b; i2++) {
                                    C1522bi c1522bi = new C1522bi();
                                    c1522bi.mo386a(abstractC1571dd);
                                    c1524bk.f542b.add(c1522bi);
                                }
                                abstractC1571dd.mo963q();
                                c1524bk.m471b(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 3:
                            if (c1565cyMo958l.f815b == 11) {
                                c1524bk.f543c = abstractC1571dd.mo972z();
                                c1524bk.m473c(true);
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
                    c1524bk.m485o();
                    return;
                }
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1524bk c1524bk) throws C1551ck {
            c1524bk.m485o();
            abstractC1571dd.mo940a(C1524bk.f536f);
            if (c1524bk.f541a != null) {
                abstractC1571dd.mo935a(C1524bk.f537g);
                abstractC1571dd.mo937a(new C1568da((byte) 11, (byte) 12, c1524bk.f541a.size()));
                for (Map.Entry<String, C1523bj> entry : c1524bk.f541a.entrySet()) {
                    abstractC1571dd.mo941a(entry.getKey());
                    entry.getValue().mo391b(abstractC1571dd);
                }
                abstractC1571dd.mo951e();
                abstractC1571dd.mo947c();
            }
            if (c1524bk.f542b != null && c1524bk.m481k()) {
                abstractC1571dd.mo935a(C1524bk.f538h);
                abstractC1571dd.mo936a(new C1566cz((byte) 12, c1524bk.f542b.size()));
                Iterator<C1522bi> it = c1524bk.f542b.iterator();
                while (it.hasNext()) {
                    it.next().mo391b(abstractC1571dd);
                }
                abstractC1571dd.mo952f();
                abstractC1571dd.mo947c();
            }
            if (c1524bk.f543c != null && c1524bk.m484n()) {
                abstractC1571dd.mo935a(C1524bk.f539i);
                abstractC1571dd.mo941a(c1524bk.f543c);
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo949d();
            abstractC1571dd.mo946b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bk$d */
    /* JADX INFO: compiled from: IdTracking.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bk$c */
    /* JADX INFO: compiled from: IdTracking.java */
    private static class c extends AbstractC1582do<C1524bk> {
        private c() {
        }

        /* synthetic */ c(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1524bk c1524bk) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1577dj.mo933a(c1524bk.f541a.size());
            for (Map.Entry<String, C1523bj> entry : c1524bk.f541a.entrySet()) {
                c1577dj.mo941a(entry.getKey());
                entry.getValue().mo391b(c1577dj);
            }
            BitSet bitSet = new BitSet();
            if (c1524bk.m481k()) {
                bitSet.set(0);
            }
            if (c1524bk.m484n()) {
                bitSet.set(1);
            }
            c1577dj.m1011a(bitSet, 2);
            if (c1524bk.m481k()) {
                c1577dj.mo933a(c1524bk.f542b.size());
                Iterator<C1522bi> it = c1524bk.f542b.iterator();
                while (it.hasNext()) {
                    it.next().mo391b(c1577dj);
                }
            }
            if (c1524bk.m484n()) {
                c1577dj.mo941a(c1524bk.f543c);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1524bk c1524bk) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            C1568da c1568da = new C1568da((byte) 11, (byte) 12, c1577dj.mo969w());
            c1524bk.f541a = new HashMap(c1568da.f853c * 2);
            for (int i = 0; i < c1568da.f853c; i++) {
                String strZ = c1577dj.mo972z();
                C1523bj c1523bj = new C1523bj();
                c1523bj.mo386a(c1577dj);
                c1524bk.f541a.put(strZ, c1523bj);
            }
            c1524bk.m470a(true);
            BitSet bitSetM1012b = c1577dj.m1012b(2);
            if (bitSetM1012b.get(0)) {
                C1566cz c1566cz = new C1566cz((byte) 12, c1577dj.mo969w());
                c1524bk.f542b = new ArrayList(c1566cz.f818b);
                for (int i2 = 0; i2 < c1566cz.f818b; i2++) {
                    C1522bi c1522bi = new C1522bi();
                    c1522bi.mo386a(c1577dj);
                    c1524bk.f542b.add(c1522bi);
                }
                c1524bk.m471b(true);
            }
            if (bitSetM1012b.get(1)) {
                c1524bk.f543c = c1577dj.mo972z();
                c1524bk.m473c(true);
            }
        }
    }
}
