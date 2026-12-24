package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cx */
/* JADX INFO: compiled from: TCompactProtocol.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1564cx extends AbstractC1571dd {

    /* JADX INFO: renamed from: d */
    private static final C1576di f784d = new C1576di("");

    /* JADX INFO: renamed from: e */
    private static final C1565cy f785e = new C1565cy("", (byte) 0, 0);

    /* JADX INFO: renamed from: f */
    private static final byte[] f786f = new byte[16];

    /* JADX INFO: renamed from: h */
    private static final byte f787h = -126;

    /* JADX INFO: renamed from: i */
    private static final byte f788i = 1;

    /* JADX INFO: renamed from: j */
    private static final byte f789j = 31;

    /* JADX INFO: renamed from: k */
    private static final byte f790k = -32;

    /* JADX INFO: renamed from: l */
    private static final int f791l = 5;

    /* JADX INFO: renamed from: a */
    byte[] f792a;

    /* JADX INFO: renamed from: b */
    byte[] f793b;

    /* JADX INFO: renamed from: c */
    byte[] f794c;

    /* JADX INFO: renamed from: m */
    private C1543cc f795m;

    /* JADX INFO: renamed from: n */
    private short f796n;

    /* JADX INFO: renamed from: o */
    private C1565cy f797o;

    /* JADX INFO: renamed from: p */
    private Boolean f798p;

    /* JADX INFO: renamed from: q */
    private final long f799q;

    /* JADX INFO: renamed from: r */
    private byte[] f800r;

    static {
        f786f[0] = 0;
        f786f[2] = 1;
        f786f[3] = 3;
        f786f[6] = 4;
        f786f[8] = 5;
        f786f[10] = 6;
        f786f[4] = 7;
        f786f[11] = 8;
        f786f[15] = 9;
        f786f[14] = 10;
        f786f[13] = 11;
        f786f[12] = 12;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cx$a */
    /* JADX INFO: compiled from: TCompactProtocol.java */
    public static class a implements InterfaceC1573df {

        /* JADX INFO: renamed from: a */
        private final long f801a;

        public a() {
            this.f801a = -1L;
        }

        public a(int i) {
            this.f801a = i;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1573df
        /* JADX INFO: renamed from: a */
        public AbstractC1571dd mo973a(AbstractC1585dr abstractC1585dr) {
            return new C1564cx(abstractC1585dr, this.f801a);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cx$b */
    /* JADX INFO: compiled from: TCompactProtocol.java */
    private static class b {

        /* JADX INFO: renamed from: a */
        public static final byte f802a = 1;

        /* JADX INFO: renamed from: b */
        public static final byte f803b = 2;

        /* JADX INFO: renamed from: c */
        public static final byte f804c = 3;

        /* JADX INFO: renamed from: d */
        public static final byte f805d = 4;

        /* JADX INFO: renamed from: e */
        public static final byte f806e = 5;

        /* JADX INFO: renamed from: f */
        public static final byte f807f = 6;

        /* JADX INFO: renamed from: g */
        public static final byte f808g = 7;

        /* JADX INFO: renamed from: h */
        public static final byte f809h = 8;

        /* JADX INFO: renamed from: i */
        public static final byte f810i = 9;

        /* JADX INFO: renamed from: j */
        public static final byte f811j = 10;

        /* JADX INFO: renamed from: k */
        public static final byte f812k = 11;

        /* JADX INFO: renamed from: l */
        public static final byte f813l = 12;

        private b() {
        }
    }

    public C1564cx(AbstractC1585dr abstractC1585dr, long j) {
        super(abstractC1585dr);
        this.f795m = new C1543cc(15);
        this.f796n = (short) 0;
        this.f797o = null;
        this.f798p = null;
        this.f792a = new byte[5];
        this.f793b = new byte[10];
        this.f800r = new byte[1];
        this.f794c = new byte[1];
        this.f799q = j;
    }

    public C1564cx(AbstractC1585dr abstractC1585dr) {
        this(abstractC1585dr, -1L);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: B */
    public void mo993B() {
        this.f795m.m848c();
        this.f796n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo938a(C1569db c1569db) throws C1551ck {
        m980b((byte) -126);
        m988d(((c1569db.f855b << 5) & (-32)) | 1);
        m981b(c1569db.f856c);
        mo941a(c1569db.f854a);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo940a(C1576di c1576di) throws C1551ck {
        this.f795m.m846a(this.f796n);
        this.f796n = (short) 0;
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: b */
    public void mo946b() throws C1551ck {
        this.f796n = this.f795m.m845a();
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo935a(C1565cy c1565cy) throws C1551ck {
        if (c1565cy.f815b == 2) {
            this.f797o = c1565cy;
        } else {
            m978a(c1565cy, (byte) -1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m978a(C1565cy c1565cy, byte b2) throws C1551ck {
        if (b2 == -1) {
            b2 = m989e(c1565cy.f815b);
        }
        if (c1565cy.f816c > this.f796n && c1565cy.f816c - this.f796n <= 15) {
            m988d(((c1565cy.f816c - this.f796n) << 4) | b2);
        } else {
            m980b(b2);
            mo943a(c1565cy.f816c);
        }
        this.f796n = c1565cy.f816c;
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: d */
    public void mo949d() throws C1551ck {
        m980b((byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo937a(C1568da c1568da) throws C1551ck {
        if (c1568da.f853c == 0) {
            m988d(0);
        } else {
            m981b(c1568da.f853c);
            m988d((m989e(c1568da.f851a) << 4) | m989e(c1568da.f852b));
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo936a(C1566cz c1566cz) throws C1551ck {
        m994a(c1566cz.f817a, c1566cz.f818b);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo939a(C1575dh c1575dh) throws C1551ck {
        m994a(c1575dh.f871a, c1575dh.f872b);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo944a(boolean z) throws C1551ck {
        if (this.f797o != null) {
            m978a(this.f797o, z ? (byte) 1 : (byte) 2);
            this.f797o = null;
        } else {
            m980b(z ? (byte) 1 : (byte) 2);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo931a(byte b2) throws C1551ck {
        m980b(b2);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo943a(short s) throws C1551ck {
        m981b(m983c((int) s));
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo933a(int i) throws C1551ck {
        m981b(m983c(i));
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo934a(long j) throws C1551ck {
        m982b(m984c(j));
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo932a(double d) throws C1551ck {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0};
        m977a(Double.doubleToLongBits(d), bArr, 0);
        this.f861g.m1026b(bArr);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo941a(String str) throws C1551ck {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            m979a(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException e) {
            throw new C1551ck("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo942a(ByteBuffer byteBuffer) throws C1551ck {
        m979a(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.limit() - byteBuffer.position());
    }

    /* JADX INFO: renamed from: a */
    private void m979a(byte[] bArr, int i, int i2) throws C1551ck {
        m981b(i2);
        this.f861g.mo1016b(bArr, i, i2);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo930a() throws C1551ck {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: e */
    public void mo951e() throws C1551ck {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: f */
    public void mo952f() throws C1551ck {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: g */
    public void mo953g() throws C1551ck {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: c */
    public void mo947c() throws C1551ck {
    }

    /* JADX INFO: renamed from: a */
    protected void m994a(byte b2, int i) throws C1551ck {
        if (i <= 14) {
            m988d((i << 4) | m989e(b2));
        } else {
            m988d(m989e(b2) | 240);
            m981b(i);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m981b(int i) throws C1551ck {
        int i2 = 0;
        while ((i & (-128)) != 0) {
            this.f792a[i2] = (byte) ((i & 127) | 128);
            i >>>= 7;
            i2++;
        }
        this.f792a[i2] = (byte) i;
        this.f861g.mo1016b(this.f792a, 0, i2 + 1);
    }

    /* JADX INFO: renamed from: b */
    private void m982b(long j) throws C1551ck {
        int i = 0;
        while (((-128) & j) != 0) {
            this.f793b[i] = (byte) ((127 & j) | 128);
            j >>>= 7;
            i++;
        }
        this.f793b[i] = (byte) j;
        this.f861g.mo1016b(this.f793b, 0, i + 1);
    }

    /* JADX INFO: renamed from: c */
    private long m984c(long j) {
        return (j << 1) ^ (j >> 63);
    }

    /* JADX INFO: renamed from: c */
    private int m983c(int i) {
        return (i << 1) ^ (i >> 31);
    }

    /* JADX INFO: renamed from: a */
    private void m977a(long j, byte[] bArr, int i) {
        bArr[i + 0] = (byte) (j & 255);
        bArr[i + 1] = (byte) ((j >> 8) & 255);
        bArr[i + 2] = (byte) ((j >> 16) & 255);
        bArr[i + 3] = (byte) ((j >> 24) & 255);
        bArr[i + 4] = (byte) ((j >> 32) & 255);
        bArr[i + 5] = (byte) ((j >> 40) & 255);
        bArr[i + 6] = (byte) ((j >> 48) & 255);
        bArr[i + 7] = (byte) ((j >> 56) & 255);
    }

    /* JADX INFO: renamed from: b */
    private void m980b(byte b2) throws C1551ck {
        this.f800r[0] = b2;
        this.f861g.m1026b(this.f800r);
    }

    /* JADX INFO: renamed from: d */
    private void m988d(int i) throws C1551ck {
        m980b((byte) i);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: h */
    public C1569db mo954h() throws C1551ck {
        byte bMo967u = mo967u();
        if (bMo967u != -126) {
            throw new C1572de("Expected protocol id " + Integer.toHexString(-126) + " but got " + Integer.toHexString(bMo967u));
        }
        byte bMo967u2 = mo967u();
        byte b2 = (byte) (bMo967u2 & 31);
        if (b2 != 1) {
            throw new C1572de("Expected version 1 but got " + ((int) b2));
        }
        return new C1569db(mo972z(), (byte) ((bMo967u2 >> 5) & 3), m974E());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: j */
    public C1576di mo956j() throws C1551ck {
        this.f795m.m846a(this.f796n);
        this.f796n = (short) 0;
        return f784d;
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: k */
    public void mo957k() throws C1551ck {
        this.f796n = this.f795m.m845a();
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: l */
    public C1565cy mo958l() throws C1551ck {
        short sMo968v;
        byte bMo967u = mo967u();
        if (bMo967u == 0) {
            return f785e;
        }
        short s = (short) ((bMo967u & 240) >> 4);
        if (s == 0) {
            sMo968v = mo968v();
        } else {
            sMo968v = (short) (s + this.f796n);
        }
        C1565cy c1565cy = new C1565cy("", m986d((byte) (bMo967u & 15)), sMo968v);
        if (m985c(bMo967u)) {
            this.f798p = ((byte) (bMo967u & 15)) == 1 ? Boolean.TRUE : Boolean.FALSE;
        }
        this.f796n = c1565cy.f816c;
        return c1565cy;
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: n */
    public C1568da mo960n() throws C1551ck {
        int iM974E = m974E();
        byte bMo967u = iM974E == 0 ? (byte) 0 : mo967u();
        return new C1568da(m986d((byte) (bMo967u >> 4)), m986d((byte) (bMo967u & 15)), iM974E);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: p */
    public C1566cz mo962p() throws C1551ck {
        byte bMo967u = mo967u();
        int iM974E = (bMo967u >> 4) & 15;
        if (iM974E == 15) {
            iM974E = m974E();
        }
        return new C1566cz(m986d(bMo967u), iM974E);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: r */
    public C1575dh mo964r() throws C1551ck {
        return new C1575dh(mo962p());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: t */
    public boolean mo966t() throws C1551ck {
        if (this.f798p == null) {
            return mo967u() == 1;
        }
        boolean zBooleanValue = this.f798p.booleanValue();
        this.f798p = null;
        return zBooleanValue;
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: u */
    public byte mo967u() throws C1551ck {
        if (this.f861g.mo1025h() > 0) {
            byte b2 = this.f861g.mo1023f()[this.f861g.mo1024g()];
            this.f861g.mo1019a(1);
            return b2;
        }
        this.f861g.m1027d(this.f794c, 0, 1);
        return this.f794c[0];
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: v */
    public short mo968v() throws C1551ck {
        return (short) m992g(m974E());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: w */
    public int mo969w() throws C1551ck {
        return m992g(m974E());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: x */
    public long mo970x() throws C1551ck {
        return m987d(m975F());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: y */
    public double mo971y() throws C1551ck {
        byte[] bArr = new byte[8];
        this.f861g.m1027d(bArr, 0, 8);
        return Double.longBitsToDouble(m976a(bArr));
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: z */
    public String mo972z() throws C1551ck {
        String str;
        int iM974E = m974E();
        m991f(iM974E);
        if (iM974E == 0) {
            return "";
        }
        try {
            if (this.f861g.mo1025h() >= iM974E) {
                str = new String(this.f861g.mo1023f(), this.f861g.mo1024g(), iM974E, "UTF-8");
                this.f861g.mo1019a(iM974E);
            } else {
                str = new String(m990e(iM974E), "UTF-8");
            }
            return str;
        } catch (UnsupportedEncodingException e) {
            throw new C1551ck("UTF-8 not supported!");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: A */
    public ByteBuffer mo929A() throws C1551ck {
        int iM974E = m974E();
        m991f(iM974E);
        if (iM974E == 0) {
            return ByteBuffer.wrap(new byte[0]);
        }
        byte[] bArr = new byte[iM974E];
        this.f861g.m1027d(bArr, 0, iM974E);
        return ByteBuffer.wrap(bArr);
    }

    /* JADX INFO: renamed from: e */
    private byte[] m990e(int i) throws C1551ck {
        if (i == 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        this.f861g.m1027d(bArr, 0, i);
        return bArr;
    }

    /* JADX INFO: renamed from: f */
    private void m991f(int i) throws C1572de {
        if (i < 0) {
            throw new C1572de("Negative length: " + i);
        }
        if (this.f799q != -1 && i > this.f799q) {
            throw new C1572de("Length exceeded max allowed: " + i);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: i */
    public void mo955i() throws C1551ck {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: m */
    public void mo959m() throws C1551ck {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: o */
    public void mo961o() throws C1551ck {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: q */
    public void mo963q() throws C1551ck {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: s */
    public void mo965s() throws C1551ck {
    }

    /* JADX INFO: renamed from: E */
    private int m974E() throws C1551ck {
        int i = 0;
        if (this.f861g.mo1025h() >= 5) {
            byte[] bArrMo1023f = this.f861g.mo1023f();
            int iMo1024g = this.f861g.mo1024g();
            int i2 = 0;
            int i3 = 0;
            while (true) {
                byte b2 = bArrMo1023f[iMo1024g + i];
                i3 |= (b2 & 127) << i2;
                if ((b2 & 128) == 128) {
                    i2 += 7;
                    i++;
                } else {
                    this.f861g.mo1019a(i + 1);
                    return i3;
                }
            }
        } else {
            int i4 = 0;
            while (true) {
                byte bMo967u = mo967u();
                i4 |= (bMo967u & 127) << i;
                if ((bMo967u & 128) != 128) {
                    return i4;
                }
                i += 7;
            }
        }
    }

    /* JADX INFO: renamed from: F */
    private long m975F() throws C1551ck {
        int i = 0;
        long j = 0;
        if (this.f861g.mo1025h() >= 10) {
            byte[] bArrMo1023f = this.f861g.mo1023f();
            int iMo1024g = this.f861g.mo1024g();
            int i2 = 0;
            while (true) {
                byte b2 = bArrMo1023f[iMo1024g + i];
                j |= ((long) (b2 & 127)) << i2;
                if ((b2 & 128) != 128) {
                    break;
                }
                i2 += 7;
                i++;
            }
            this.f861g.mo1019a(i + 1);
        } else {
            while (true) {
                byte bMo967u = mo967u();
                j |= ((long) (bMo967u & 127)) << i;
                if ((bMo967u & 128) != 128) {
                    break;
                }
                i += 7;
            }
        }
        return j;
    }

    /* JADX INFO: renamed from: g */
    private int m992g(int i) {
        return (i >>> 1) ^ (-(i & 1));
    }

    /* JADX INFO: renamed from: d */
    private long m987d(long j) {
        return (j >>> 1) ^ (-(1 & j));
    }

    /* JADX INFO: renamed from: a */
    private long m976a(byte[] bArr) {
        return ((((long) bArr[7]) & 255) << 56) | ((((long) bArr[6]) & 255) << 48) | ((((long) bArr[5]) & 255) << 40) | ((((long) bArr[4]) & 255) << 32) | ((((long) bArr[3]) & 255) << 24) | ((((long) bArr[2]) & 255) << 16) | ((((long) bArr[1]) & 255) << 8) | (((long) bArr[0]) & 255);
    }

    /* JADX INFO: renamed from: c */
    private boolean m985c(byte b2) {
        int i = b2 & 15;
        return i == 1 || i == 2;
    }

    /* JADX INFO: renamed from: d */
    private byte m986d(byte b2) throws C1572de {
        switch ((byte) (b2 & 15)) {
            case 0:
                return (byte) 0;
            case 1:
            case 2:
                return (byte) 2;
            case 3:
                return (byte) 3;
            case 4:
                return (byte) 6;
            case 5:
                return (byte) 8;
            case 6:
                return (byte) 10;
            case 7:
                return (byte) 4;
            case 8:
                return (byte) 11;
            case 9:
                return (byte) 15;
            case 10:
                return (byte) 14;
            case 11:
                return (byte) 13;
            case 12:
                return (byte) 12;
            default:
                throw new C1572de("don't know what type: " + ((int) ((byte) (b2 & 15))));
        }
    }

    /* JADX INFO: renamed from: e */
    private byte m989e(byte b2) {
        return f786f[b2];
    }
}
