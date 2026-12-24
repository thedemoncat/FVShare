package com.umeng.analytics.pro;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.util.BitSet;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bo */
/* JADX INFO: compiled from: UMEnvelope.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1528bo implements InterfaceC1545ce<C1528bo, e>, Serializable, Cloneable {

    /* JADX INFO: renamed from: A */
    private static final int f611A = 2;

    /* JADX INFO: renamed from: B */
    private static final int f612B = 3;

    /* JADX INFO: renamed from: k */
    public static final Map<e, C1557cq> f613k;

    /* JADX INFO: renamed from: l */
    private static final long f614l = 420342210744516016L;

    /* JADX INFO: renamed from: m */
    private static final C1576di f615m = new C1576di("UMEnvelope");

    /* JADX INFO: renamed from: n */
    private static final C1565cy f616n = new C1565cy("version", (byte) 11, 1);

    /* JADX INFO: renamed from: o */
    private static final C1565cy f617o = new C1565cy("address", (byte) 11, 2);

    /* JADX INFO: renamed from: p */
    private static final C1565cy f618p = new C1565cy("signature", (byte) 11, 3);

    /* JADX INFO: renamed from: q */
    private static final C1565cy f619q = new C1565cy("serial_num", (byte) 8, 4);

    /* JADX INFO: renamed from: r */
    private static final C1565cy f620r = new C1565cy("ts_secs", (byte) 8, 5);

    /* JADX INFO: renamed from: s */
    private static final C1565cy f621s = new C1565cy("length", (byte) 8, 6);

    /* JADX INFO: renamed from: t */
    private static final C1565cy f622t = new C1565cy("entity", (byte) 11, 7);

    /* JADX INFO: renamed from: u */
    private static final C1565cy f623u = new C1565cy("guid", (byte) 11, 8);

    /* JADX INFO: renamed from: v */
    private static final C1565cy f624v = new C1565cy("checksum", (byte) 11, 9);

    /* JADX INFO: renamed from: w */
    private static final C1565cy f625w = new C1565cy("codex", (byte) 8, 10);

    /* JADX INFO: renamed from: x */
    private static final Map<Class<? extends InterfaceC1579dl>, InterfaceC1580dm> f626x = new HashMap();

    /* JADX INFO: renamed from: y */
    private static final int f627y = 0;

    /* JADX INFO: renamed from: z */
    private static final int f628z = 1;

    /* JADX INFO: renamed from: C */
    private byte f629C;

    /* JADX INFO: renamed from: D */
    private e[] f630D;

    /* JADX INFO: renamed from: a */
    public String f631a;

    /* JADX INFO: renamed from: b */
    public String f632b;

    /* JADX INFO: renamed from: c */
    public String f633c;

    /* JADX INFO: renamed from: d */
    public int f634d;

    /* JADX INFO: renamed from: e */
    public int f635e;

    /* JADX INFO: renamed from: f */
    public int f636f;

    /* JADX INFO: renamed from: g */
    public ByteBuffer f637g;

    /* JADX INFO: renamed from: h */
    public String f638h;

    /* JADX INFO: renamed from: i */
    public String f639i;

    /* JADX INFO: renamed from: j */
    public int f640j;

    static {
        f626x.put(AbstractC1581dn.class, new b(null));
        f626x.put(AbstractC1582do.class, new d(null));
        EnumMap enumMap = new EnumMap(e.class);
        enumMap.put(e.VERSION, new C1557cq("version", (byte) 1, new C1558cr((byte) 11)));
        enumMap.put(e.ADDRESS, new C1557cq("address", (byte) 1, new C1558cr((byte) 11)));
        enumMap.put(e.SIGNATURE, new C1557cq("signature", (byte) 1, new C1558cr((byte) 11)));
        enumMap.put(e.SERIAL_NUM, new C1557cq("serial_num", (byte) 1, new C1558cr((byte) 8)));
        enumMap.put(e.TS_SECS, new C1557cq("ts_secs", (byte) 1, new C1558cr((byte) 8)));
        enumMap.put(e.LENGTH, new C1557cq("length", (byte) 1, new C1558cr((byte) 8)));
        enumMap.put(e.ENTITY, new C1557cq("entity", (byte) 1, new C1558cr((byte) 11, true)));
        enumMap.put(e.GUID, new C1557cq("guid", (byte) 1, new C1558cr((byte) 11)));
        enumMap.put(e.CHECKSUM, new C1557cq("checksum", (byte) 1, new C1558cr((byte) 11)));
        enumMap.put(e.CODEX, new C1557cq("codex", (byte) 2, new C1558cr((byte) 8)));
        f613k = Collections.unmodifiableMap(enumMap);
        C1557cq.m922a(C1528bo.class, f613k);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bo$e */
    /* JADX INFO: compiled from: UMEnvelope.java */
    public enum e implements InterfaceC1552cl {
        VERSION(1, "version"),
        ADDRESS(2, "address"),
        SIGNATURE(3, "signature"),
        SERIAL_NUM(4, "serial_num"),
        TS_SECS(5, "ts_secs"),
        LENGTH(6, "length"),
        ENTITY(7, "entity"),
        GUID(8, "guid"),
        CHECKSUM(9, "checksum"),
        CODEX(10, "codex");


        /* JADX INFO: renamed from: k */
        private static final Map<String, e> f651k = new HashMap();

        /* JADX INFO: renamed from: l */
        private final short f653l;

        /* JADX INFO: renamed from: m */
        private final String f654m;

        static {
            for (e eVar : EnumSet.allOf(e.class)) {
                f651k.put(eVar.mo423b(), eVar);
            }
        }

        /* JADX INFO: renamed from: a */
        public static e m670a(int i) {
            switch (i) {
                case 1:
                    return VERSION;
                case 2:
                    return ADDRESS;
                case 3:
                    return SIGNATURE;
                case 4:
                    return SERIAL_NUM;
                case 5:
                    return TS_SECS;
                case 6:
                    return LENGTH;
                case 7:
                    return ENTITY;
                case 8:
                    return GUID;
                case 9:
                    return CHECKSUM;
                case 10:
                    return CODEX;
                default:
                    return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m672b(int i) {
            e eVarM670a = m670a(i);
            if (eVarM670a == null) {
                throw new IllegalArgumentException("Field " + i + " doesn't exist!");
            }
            return eVarM670a;
        }

        /* JADX INFO: renamed from: a */
        public static e m671a(String str) {
            return f651k.get(str);
        }

        e(short s, String str) {
            this.f653l = s;
            this.f654m = str;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: a */
        public short mo422a() {
            return this.f653l;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1552cl
        /* JADX INFO: renamed from: b */
        public String mo423b() {
            return this.f654m;
        }
    }

    public C1528bo() {
        this.f629C = (byte) 0;
        this.f630D = new e[]{e.CODEX};
    }

    public C1528bo(String str, String str2, String str3, int i, int i2, int i3, ByteBuffer byteBuffer, String str4, String str5) {
        this();
        this.f631a = str;
        this.f632b = str2;
        this.f633c = str3;
        this.f634d = i;
        m633d(true);
        this.f635e = i2;
        m636e(true);
        this.f636f = i3;
        m640f(true);
        this.f637g = byteBuffer;
        this.f638h = str4;
        this.f639i = str5;
    }

    public C1528bo(C1528bo c1528bo) {
        this.f629C = (byte) 0;
        this.f630D = new e[]{e.CODEX};
        this.f629C = c1528bo.f629C;
        if (c1528bo.m637e()) {
            this.f631a = c1528bo.f631a;
        }
        if (c1528bo.m644h()) {
            this.f632b = c1528bo.f632b;
        }
        if (c1528bo.m649k()) {
            this.f633c = c1528bo.f633c;
        }
        this.f634d = c1528bo.f634d;
        this.f635e = c1528bo.f635e;
        this.f636f = c1528bo.f636f;
        if (c1528bo.m662y()) {
            this.f637g = C1546cf.m872d(c1528bo.f637g);
        }
        if (c1528bo.m610B()) {
            this.f638h = c1528bo.f638h;
        }
        if (c1528bo.m613E()) {
            this.f639i = c1528bo.f639i;
        }
        this.f640j = c1528bo.f640j;
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C1528bo mo409p() {
        return new C1528bo(this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo390b() {
        this.f631a = null;
        this.f632b = null;
        this.f633c = null;
        m633d(false);
        this.f634d = 0;
        m636e(false);
        this.f635e = 0;
        m640f(false);
        this.f636f = 0;
        this.f637g = null;
        this.f638h = null;
        this.f639i = null;
        m648j(false);
        this.f640j = 0;
    }

    /* JADX INFO: renamed from: c */
    public String m628c() {
        return this.f631a;
    }

    /* JADX INFO: renamed from: a */
    public C1528bo m620a(String str) {
        this.f631a = str;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public void m632d() {
        this.f631a = null;
    }

    /* JADX INFO: renamed from: e */
    public boolean m637e() {
        return this.f631a != null;
    }

    /* JADX INFO: renamed from: a */
    public void m623a(boolean z) {
        if (!z) {
            this.f631a = null;
        }
    }

    /* JADX INFO: renamed from: f */
    public String m639f() {
        return this.f632b;
    }

    /* JADX INFO: renamed from: b */
    public C1528bo m624b(String str) {
        this.f632b = str;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void m641g() {
        this.f632b = null;
    }

    /* JADX INFO: renamed from: h */
    public boolean m644h() {
        return this.f632b != null;
    }

    /* JADX INFO: renamed from: b */
    public void m625b(boolean z) {
        if (!z) {
            this.f632b = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public String m645i() {
        return this.f633c;
    }

    /* JADX INFO: renamed from: c */
    public C1528bo m627c(String str) {
        this.f633c = str;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public void m647j() {
        this.f633c = null;
    }

    /* JADX INFO: renamed from: k */
    public boolean m649k() {
        return this.f633c != null;
    }

    /* JADX INFO: renamed from: c */
    public void m629c(boolean z) {
        if (!z) {
            this.f633c = null;
        }
    }

    /* JADX INFO: renamed from: l */
    public int m650l() {
        return this.f634d;
    }

    /* JADX INFO: renamed from: a */
    public C1528bo m619a(int i) {
        this.f634d = i;
        m633d(true);
        return this;
    }

    /* JADX INFO: renamed from: m */
    public void m651m() {
        this.f629C = C1542cb.m840b(this.f629C, 0);
    }

    /* JADX INFO: renamed from: n */
    public boolean m652n() {
        return C1542cb.m836a(this.f629C, 0);
    }

    /* JADX INFO: renamed from: d */
    public void m633d(boolean z) {
        this.f629C = C1542cb.m828a(this.f629C, 0, z);
    }

    /* JADX INFO: renamed from: o */
    public int m653o() {
        return this.f635e;
    }

    /* JADX INFO: renamed from: c */
    public C1528bo m626c(int i) {
        this.f635e = i;
        m636e(true);
        return this;
    }

    /* JADX INFO: renamed from: q */
    public void m654q() {
        this.f629C = C1542cb.m840b(this.f629C, 1);
    }

    /* JADX INFO: renamed from: r */
    public boolean m655r() {
        return C1542cb.m836a(this.f629C, 1);
    }

    /* JADX INFO: renamed from: e */
    public void m636e(boolean z) {
        this.f629C = C1542cb.m828a(this.f629C, 1, z);
    }

    /* JADX INFO: renamed from: s */
    public int m656s() {
        return this.f636f;
    }

    /* JADX INFO: renamed from: d */
    public C1528bo m630d(int i) {
        this.f636f = i;
        m640f(true);
        return this;
    }

    /* JADX INFO: renamed from: t */
    public void m657t() {
        this.f629C = C1542cb.m840b(this.f629C, 2);
    }

    /* JADX INFO: renamed from: u */
    public boolean m658u() {
        return C1542cb.m836a(this.f629C, 2);
    }

    /* JADX INFO: renamed from: f */
    public void m640f(boolean z) {
        this.f629C = C1542cb.m828a(this.f629C, 2, z);
    }

    /* JADX INFO: renamed from: v */
    public byte[] m659v() {
        m621a(C1546cf.m871c(this.f637g));
        if (this.f637g == null) {
            return null;
        }
        return this.f637g.array();
    }

    /* JADX INFO: renamed from: w */
    public ByteBuffer m660w() {
        return this.f637g;
    }

    /* JADX INFO: renamed from: a */
    public C1528bo m622a(byte[] bArr) {
        m621a(bArr == null ? (ByteBuffer) null : ByteBuffer.wrap(bArr));
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C1528bo m621a(ByteBuffer byteBuffer) {
        this.f637g = byteBuffer;
        return this;
    }

    /* JADX INFO: renamed from: x */
    public void m661x() {
        this.f637g = null;
    }

    /* JADX INFO: renamed from: y */
    public boolean m662y() {
        return this.f637g != null;
    }

    /* JADX INFO: renamed from: g */
    public void m642g(boolean z) {
        if (!z) {
            this.f637g = null;
        }
    }

    /* JADX INFO: renamed from: z */
    public String m663z() {
        return this.f638h;
    }

    /* JADX INFO: renamed from: d */
    public C1528bo m631d(String str) {
        this.f638h = str;
        return this;
    }

    /* JADX INFO: renamed from: A */
    public void m609A() {
        this.f638h = null;
    }

    /* JADX INFO: renamed from: B */
    public boolean m610B() {
        return this.f638h != null;
    }

    /* JADX INFO: renamed from: h */
    public void m643h(boolean z) {
        if (!z) {
            this.f638h = null;
        }
    }

    /* JADX INFO: renamed from: C */
    public String m611C() {
        return this.f639i;
    }

    /* JADX INFO: renamed from: e */
    public C1528bo m635e(String str) {
        this.f639i = str;
        return this;
    }

    /* JADX INFO: renamed from: D */
    public void m612D() {
        this.f639i = null;
    }

    /* JADX INFO: renamed from: E */
    public boolean m613E() {
        return this.f639i != null;
    }

    /* JADX INFO: renamed from: i */
    public void m646i(boolean z) {
        if (!z) {
            this.f639i = null;
        }
    }

    /* JADX INFO: renamed from: F */
    public int m614F() {
        return this.f640j;
    }

    /* JADX INFO: renamed from: e */
    public C1528bo m634e(int i) {
        this.f640j = i;
        m648j(true);
        return this;
    }

    /* JADX INFO: renamed from: G */
    public void m615G() {
        this.f629C = C1542cb.m840b(this.f629C, 3);
    }

    /* JADX INFO: renamed from: H */
    public boolean m616H() {
        return C1542cb.m836a(this.f629C, 3);
    }

    /* JADX INFO: renamed from: j */
    public void m648j(boolean z) {
        this.f629C = C1542cb.m828a(this.f629C, 3, z);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public e mo389b(int i) {
        return e.m670a(i);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: a */
    public void mo386a(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f626x.get(abstractC1571dd.mo1003D()).mo415b().mo413b(abstractC1571dd, this);
    }

    @Override // com.umeng.analytics.pro.InterfaceC1545ce
    /* JADX INFO: renamed from: b */
    public void mo391b(AbstractC1571dd abstractC1571dd) throws C1551ck {
        f626x.get(abstractC1571dd.mo1003D()).mo415b().mo411a(abstractC1571dd, this);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("UMEnvelope(");
        sb.append("version:");
        if (this.f631a == null) {
            sb.append("null");
        } else {
            sb.append(this.f631a);
        }
        sb.append(", ");
        sb.append("address:");
        if (this.f632b == null) {
            sb.append("null");
        } else {
            sb.append(this.f632b);
        }
        sb.append(", ");
        sb.append("signature:");
        if (this.f633c == null) {
            sb.append("null");
        } else {
            sb.append(this.f633c);
        }
        sb.append(", ");
        sb.append("serial_num:");
        sb.append(this.f634d);
        sb.append(", ");
        sb.append("ts_secs:");
        sb.append(this.f635e);
        sb.append(", ");
        sb.append("length:");
        sb.append(this.f636f);
        sb.append(", ");
        sb.append("entity:");
        if (this.f637g == null) {
            sb.append("null");
        } else {
            C1546cf.m867a(this.f637g, sb);
        }
        sb.append(", ");
        sb.append("guid:");
        if (this.f638h == null) {
            sb.append("null");
        } else {
            sb.append(this.f638h);
        }
        sb.append(", ");
        sb.append("checksum:");
        if (this.f639i == null) {
            sb.append("null");
        } else {
            sb.append(this.f639i);
        }
        if (m616H()) {
            sb.append(", ");
            sb.append("codex:");
            sb.append(this.f640j);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: I */
    public void m617I() throws C1551ck {
        if (this.f631a == null) {
            throw new C1572de("Required field 'version' was not present! Struct: " + toString());
        }
        if (this.f632b == null) {
            throw new C1572de("Required field 'address' was not present! Struct: " + toString());
        }
        if (this.f633c == null) {
            throw new C1572de("Required field 'signature' was not present! Struct: " + toString());
        }
        if (this.f637g == null) {
            throw new C1572de("Required field 'entity' was not present! Struct: " + toString());
        }
        if (this.f638h == null) {
            throw new C1572de("Required field 'guid' was not present! Struct: " + toString());
        }
        if (this.f639i == null) {
            throw new C1572de("Required field 'checksum' was not present! Struct: " + toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m608a(ObjectOutputStream objectOutputStream) throws IOException {
        try {
            mo391b(new C1564cx(new C1583dp(objectOutputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m607a(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        try {
            this.f629C = (byte) 0;
            mo386a(new C1564cx(new C1583dp(objectInputStream)));
        } catch (C1551ck e2) {
            throw new IOException(e2.getMessage());
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bo$b */
    /* JADX INFO: compiled from: UMEnvelope.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bo$a */
    /* JADX INFO: compiled from: UMEnvelope.java */
    private static class a extends AbstractC1581dn<C1528bo> {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1528bo c1528bo) throws C1551ck {
            abstractC1571dd.mo956j();
            while (true) {
                C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
                if (c1565cyMo958l.f815b != 0) {
                    switch (c1565cyMo958l.f816c) {
                        case 1:
                            if (c1565cyMo958l.f815b == 11) {
                                c1528bo.f631a = abstractC1571dd.mo972z();
                                c1528bo.m623a(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 2:
                            if (c1565cyMo958l.f815b == 11) {
                                c1528bo.f632b = abstractC1571dd.mo972z();
                                c1528bo.m625b(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 3:
                            if (c1565cyMo958l.f815b == 11) {
                                c1528bo.f633c = abstractC1571dd.mo972z();
                                c1528bo.m629c(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 4:
                            if (c1565cyMo958l.f815b == 8) {
                                c1528bo.f634d = abstractC1571dd.mo969w();
                                c1528bo.m633d(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 5:
                            if (c1565cyMo958l.f815b == 8) {
                                c1528bo.f635e = abstractC1571dd.mo969w();
                                c1528bo.m636e(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 6:
                            if (c1565cyMo958l.f815b == 8) {
                                c1528bo.f636f = abstractC1571dd.mo969w();
                                c1528bo.m640f(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 7:
                            if (c1565cyMo958l.f815b == 11) {
                                c1528bo.f637g = abstractC1571dd.mo929A();
                                c1528bo.m642g(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 8:
                            if (c1565cyMo958l.f815b == 11) {
                                c1528bo.f638h = abstractC1571dd.mo972z();
                                c1528bo.m643h(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 9:
                            if (c1565cyMo958l.f815b == 11) {
                                c1528bo.f639i = abstractC1571dd.mo972z();
                                c1528bo.m646i(true);
                            } else {
                                C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                            }
                            break;
                        case 10:
                            if (c1565cyMo958l.f815b == 8) {
                                c1528bo.f640j = abstractC1571dd.mo969w();
                                c1528bo.m648j(true);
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
                    if (!c1528bo.m652n()) {
                        throw new C1572de("Required field 'serial_num' was not found in serialized data! Struct: " + toString());
                    }
                    if (!c1528bo.m655r()) {
                        throw new C1572de("Required field 'ts_secs' was not found in serialized data! Struct: " + toString());
                    }
                    if (!c1528bo.m658u()) {
                        throw new C1572de("Required field 'length' was not found in serialized data! Struct: " + toString());
                    }
                    c1528bo.m617I();
                    return;
                }
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1528bo c1528bo) throws C1551ck {
            c1528bo.m617I();
            abstractC1571dd.mo940a(C1528bo.f615m);
            if (c1528bo.f631a != null) {
                abstractC1571dd.mo935a(C1528bo.f616n);
                abstractC1571dd.mo941a(c1528bo.f631a);
                abstractC1571dd.mo947c();
            }
            if (c1528bo.f632b != null) {
                abstractC1571dd.mo935a(C1528bo.f617o);
                abstractC1571dd.mo941a(c1528bo.f632b);
                abstractC1571dd.mo947c();
            }
            if (c1528bo.f633c != null) {
                abstractC1571dd.mo935a(C1528bo.f618p);
                abstractC1571dd.mo941a(c1528bo.f633c);
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo935a(C1528bo.f619q);
            abstractC1571dd.mo933a(c1528bo.f634d);
            abstractC1571dd.mo947c();
            abstractC1571dd.mo935a(C1528bo.f620r);
            abstractC1571dd.mo933a(c1528bo.f635e);
            abstractC1571dd.mo947c();
            abstractC1571dd.mo935a(C1528bo.f621s);
            abstractC1571dd.mo933a(c1528bo.f636f);
            abstractC1571dd.mo947c();
            if (c1528bo.f637g != null) {
                abstractC1571dd.mo935a(C1528bo.f622t);
                abstractC1571dd.mo942a(c1528bo.f637g);
                abstractC1571dd.mo947c();
            }
            if (c1528bo.f638h != null) {
                abstractC1571dd.mo935a(C1528bo.f623u);
                abstractC1571dd.mo941a(c1528bo.f638h);
                abstractC1571dd.mo947c();
            }
            if (c1528bo.f639i != null) {
                abstractC1571dd.mo935a(C1528bo.f624v);
                abstractC1571dd.mo941a(c1528bo.f639i);
                abstractC1571dd.mo947c();
            }
            if (c1528bo.m616H()) {
                abstractC1571dd.mo935a(C1528bo.f625w);
                abstractC1571dd.mo933a(c1528bo.f640j);
                abstractC1571dd.mo947c();
            }
            abstractC1571dd.mo949d();
            abstractC1571dd.mo946b();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bo$d */
    /* JADX INFO: compiled from: UMEnvelope.java */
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

    /* JADX INFO: renamed from: com.umeng.analytics.pro.bo$c */
    /* JADX INFO: compiled from: UMEnvelope.java */
    private static class c extends AbstractC1582do<C1528bo> {
        private c() {
        }

        /* synthetic */ c(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo411a(AbstractC1571dd abstractC1571dd, C1528bo c1528bo) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1577dj.mo941a(c1528bo.f631a);
            c1577dj.mo941a(c1528bo.f632b);
            c1577dj.mo941a(c1528bo.f633c);
            c1577dj.mo933a(c1528bo.f634d);
            c1577dj.mo933a(c1528bo.f635e);
            c1577dj.mo933a(c1528bo.f636f);
            c1577dj.mo942a(c1528bo.f637g);
            c1577dj.mo941a(c1528bo.f638h);
            c1577dj.mo941a(c1528bo.f639i);
            BitSet bitSet = new BitSet();
            if (c1528bo.m616H()) {
                bitSet.set(0);
            }
            c1577dj.m1011a(bitSet, 1);
            if (c1528bo.m616H()) {
                c1577dj.mo933a(c1528bo.f640j);
            }
        }

        @Override // com.umeng.analytics.pro.InterfaceC1579dl
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo413b(AbstractC1571dd abstractC1571dd, C1528bo c1528bo) throws C1551ck {
            C1577dj c1577dj = (C1577dj) abstractC1571dd;
            c1528bo.f631a = c1577dj.mo972z();
            c1528bo.m623a(true);
            c1528bo.f632b = c1577dj.mo972z();
            c1528bo.m625b(true);
            c1528bo.f633c = c1577dj.mo972z();
            c1528bo.m629c(true);
            c1528bo.f634d = c1577dj.mo969w();
            c1528bo.m633d(true);
            c1528bo.f635e = c1577dj.mo969w();
            c1528bo.m636e(true);
            c1528bo.f636f = c1577dj.mo969w();
            c1528bo.m640f(true);
            c1528bo.f637g = c1577dj.mo929A();
            c1528bo.m642g(true);
            c1528bo.f638h = c1577dj.mo972z();
            c1528bo.m643h(true);
            c1528bo.f639i = c1577dj.mo972z();
            c1528bo.m646i(true);
            if (c1577dj.m1012b(1).get(0)) {
                c1528bo.f640j = c1577dj.mo969w();
                c1528bo.m648j(true);
            }
        }
    }
}
