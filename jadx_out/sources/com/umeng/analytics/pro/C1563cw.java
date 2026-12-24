package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cw */
/* JADX INFO: compiled from: TBinaryProtocol.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1563cw extends AbstractC1571dd {

    /* JADX INFO: renamed from: a */
    protected static final int f766a = -65536;

    /* JADX INFO: renamed from: b */
    protected static final int f767b = -2147418112;

    /* JADX INFO: renamed from: h */
    private static final C1576di f768h = new C1576di();

    /* JADX INFO: renamed from: c */
    protected boolean f769c;

    /* JADX INFO: renamed from: d */
    protected boolean f770d;

    /* JADX INFO: renamed from: e */
    protected int f771e;

    /* JADX INFO: renamed from: f */
    protected boolean f772f;

    /* JADX INFO: renamed from: i */
    private byte[] f773i;

    /* JADX INFO: renamed from: j */
    private byte[] f774j;

    /* JADX INFO: renamed from: k */
    private byte[] f775k;

    /* JADX INFO: renamed from: l */
    private byte[] f776l;

    /* JADX INFO: renamed from: m */
    private byte[] f777m;

    /* JADX INFO: renamed from: n */
    private byte[] f778n;

    /* JADX INFO: renamed from: o */
    private byte[] f779o;

    /* JADX INFO: renamed from: p */
    private byte[] f780p;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cw$a */
    /* JADX INFO: compiled from: TBinaryProtocol.java */
    public static class a implements InterfaceC1573df {

        /* JADX INFO: renamed from: a */
        protected boolean f781a;

        /* JADX INFO: renamed from: b */
        protected boolean f782b;

        /* JADX INFO: renamed from: c */
        protected int f783c;

        public a() {
            this(false, true);
        }

        public a(boolean z, boolean z2) {
            this(z, z2, 0);
        }

        public a(boolean z, boolean z2, int i) {
            this.f781a = false;
            this.f782b = true;
            this.f781a = z;
            this.f782b = z2;
            this.f783c = i;
        }

        @Override // com.umeng.analytics.pro.InterfaceC1573df
        /* JADX INFO: renamed from: a */
        public AbstractC1571dd mo973a(AbstractC1585dr abstractC1585dr) {
            C1563cw c1563cw = new C1563cw(abstractC1585dr, this.f781a, this.f782b);
            if (this.f783c != 0) {
                c1563cw.m948c(this.f783c);
            }
            return c1563cw;
        }
    }

    public C1563cw(AbstractC1585dr abstractC1585dr) {
        this(abstractC1585dr, false, true);
    }

    public C1563cw(AbstractC1585dr abstractC1585dr, boolean z, boolean z2) {
        super(abstractC1585dr);
        this.f769c = false;
        this.f770d = true;
        this.f772f = false;
        this.f773i = new byte[1];
        this.f774j = new byte[2];
        this.f775k = new byte[4];
        this.f776l = new byte[8];
        this.f777m = new byte[1];
        this.f778n = new byte[2];
        this.f779o = new byte[4];
        this.f780p = new byte[8];
        this.f769c = z;
        this.f770d = z2;
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo938a(C1569db c1569db) throws C1551ck {
        if (this.f770d) {
            mo933a((-2147418112) | c1569db.f855b);
            mo941a(c1569db.f854a);
            mo933a(c1569db.f856c);
        } else {
            mo941a(c1569db.f854a);
            mo931a(c1569db.f855b);
            mo933a(c1569db.f856c);
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo930a() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo940a(C1576di c1576di) {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: b */
    public void mo946b() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo935a(C1565cy c1565cy) throws C1551ck {
        mo931a(c1565cy.f815b);
        mo943a(c1565cy.f816c);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: c */
    public void mo947c() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: d */
    public void mo949d() throws C1551ck {
        mo931a((byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo937a(C1568da c1568da) throws C1551ck {
        mo931a(c1568da.f851a);
        mo931a(c1568da.f852b);
        mo933a(c1568da.f853c);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: e */
    public void mo951e() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo936a(C1566cz c1566cz) throws C1551ck {
        mo931a(c1566cz.f817a);
        mo933a(c1566cz.f818b);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: f */
    public void mo952f() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo939a(C1575dh c1575dh) throws C1551ck {
        mo931a(c1575dh.f871a);
        mo933a(c1575dh.f872b);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: g */
    public void mo953g() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo944a(boolean z) throws C1551ck {
        mo931a(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo931a(byte b) throws C1551ck {
        this.f773i[0] = b;
        this.f861g.mo1016b(this.f773i, 0, 1);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo943a(short s) throws C1551ck {
        this.f774j[0] = (byte) ((s >> 8) & 255);
        this.f774j[1] = (byte) (s & 255);
        this.f861g.mo1016b(this.f774j, 0, 2);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo933a(int i) throws C1551ck {
        this.f775k[0] = (byte) ((i >> 24) & 255);
        this.f775k[1] = (byte) ((i >> 16) & 255);
        this.f775k[2] = (byte) ((i >> 8) & 255);
        this.f775k[3] = (byte) (i & 255);
        this.f861g.mo1016b(this.f775k, 0, 4);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo934a(long j) throws C1551ck {
        this.f776l[0] = (byte) ((j >> 56) & 255);
        this.f776l[1] = (byte) ((j >> 48) & 255);
        this.f776l[2] = (byte) ((j >> 40) & 255);
        this.f776l[3] = (byte) ((j >> 32) & 255);
        this.f776l[4] = (byte) ((j >> 24) & 255);
        this.f776l[5] = (byte) ((j >> 16) & 255);
        this.f776l[6] = (byte) ((j >> 8) & 255);
        this.f776l[7] = (byte) (255 & j);
        this.f861g.mo1016b(this.f776l, 0, 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo932a(double d) throws C1551ck {
        mo934a(Double.doubleToLongBits(d));
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo941a(String str) throws C1551ck {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            mo933a(bytes.length);
            this.f861g.mo1016b(bytes, 0, bytes.length);
        } catch (UnsupportedEncodingException e) {
            throw new C1551ck("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: a */
    public void mo942a(ByteBuffer byteBuffer) throws C1551ck {
        int iLimit = byteBuffer.limit() - byteBuffer.position();
        mo933a(iLimit);
        this.f861g.mo1016b(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), iLimit);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: h */
    public C1569db mo954h() throws C1551ck {
        int iMo969w = mo969w();
        if (iMo969w < 0) {
            if (((-65536) & iMo969w) != -2147418112) {
                throw new C1572de(4, "Bad version in readMessageBegin");
            }
            return new C1569db(mo972z(), (byte) (iMo969w & 255), mo969w());
        }
        if (this.f769c) {
            throw new C1572de(4, "Missing version in readMessageBegin, old client?");
        }
        return new C1569db(m945b(iMo969w), mo967u(), mo969w());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: i */
    public void mo955i() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: j */
    public C1576di mo956j() {
        return f768h;
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: k */
    public void mo957k() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: l */
    public C1565cy mo958l() throws C1551ck {
        byte bMo967u = mo967u();
        return new C1565cy("", bMo967u, bMo967u == 0 ? (short) 0 : mo968v());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: m */
    public void mo959m() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: n */
    public C1568da mo960n() throws C1551ck {
        return new C1568da(mo967u(), mo967u(), mo969w());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: o */
    public void mo961o() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: p */
    public C1566cz mo962p() throws C1551ck {
        return new C1566cz(mo967u(), mo969w());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: q */
    public void mo963q() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: r */
    public C1575dh mo964r() throws C1551ck {
        return new C1575dh(mo967u(), mo969w());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: s */
    public void mo965s() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: t */
    public boolean mo966t() throws C1551ck {
        return mo967u() == 1;
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: u */
    public byte mo967u() throws C1551ck {
        if (this.f861g.mo1025h() >= 1) {
            byte b = this.f861g.mo1023f()[this.f861g.mo1024g()];
            this.f861g.mo1019a(1);
            return b;
        }
        m928a(this.f777m, 0, 1);
        return this.f777m[0];
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: v */
    public short mo968v() throws C1551ck {
        int iMo1024g = 0;
        byte[] bArrMo1023f = this.f778n;
        if (this.f861g.mo1025h() >= 2) {
            bArrMo1023f = this.f861g.mo1023f();
            iMo1024g = this.f861g.mo1024g();
            this.f861g.mo1019a(2);
        } else {
            m928a(this.f778n, 0, 2);
        }
        return (short) ((bArrMo1023f[iMo1024g + 1] & 255) | ((bArrMo1023f[iMo1024g] & 255) << 8));
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: w */
    public int mo969w() throws C1551ck {
        int iMo1024g = 0;
        byte[] bArrMo1023f = this.f779o;
        if (this.f861g.mo1025h() >= 4) {
            bArrMo1023f = this.f861g.mo1023f();
            iMo1024g = this.f861g.mo1024g();
            this.f861g.mo1019a(4);
        } else {
            m928a(this.f779o, 0, 4);
        }
        return (bArrMo1023f[iMo1024g + 3] & 255) | ((bArrMo1023f[iMo1024g] & 255) << 24) | ((bArrMo1023f[iMo1024g + 1] & 255) << 16) | ((bArrMo1023f[iMo1024g + 2] & 255) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: x */
    public long mo970x() throws C1551ck {
        int iMo1024g = 0;
        byte[] bArrMo1023f = this.f780p;
        if (this.f861g.mo1025h() >= 8) {
            bArrMo1023f = this.f861g.mo1023f();
            iMo1024g = this.f861g.mo1024g();
            this.f861g.mo1019a(8);
        } else {
            m928a(this.f780p, 0, 8);
        }
        return ((long) (bArrMo1023f[iMo1024g + 7] & 255)) | (((long) (bArrMo1023f[iMo1024g] & 255)) << 56) | (((long) (bArrMo1023f[iMo1024g + 1] & 255)) << 48) | (((long) (bArrMo1023f[iMo1024g + 2] & 255)) << 40) | (((long) (bArrMo1023f[iMo1024g + 3] & 255)) << 32) | (((long) (bArrMo1023f[iMo1024g + 4] & 255)) << 24) | (((long) (bArrMo1023f[iMo1024g + 5] & 255)) << 16) | (((long) (bArrMo1023f[iMo1024g + 6] & 255)) << 8);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: y */
    public double mo971y() throws C1551ck {
        return Double.longBitsToDouble(mo970x());
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: z */
    public String mo972z() throws C1551ck {
        int iMo969w = mo969w();
        if (this.f861g.mo1025h() >= iMo969w) {
            try {
                String str = new String(this.f861g.mo1023f(), this.f861g.mo1024g(), iMo969w, "UTF-8");
                this.f861g.mo1019a(iMo969w);
                return str;
            } catch (UnsupportedEncodingException e) {
                throw new C1551ck("JVM DOES NOT SUPPORT UTF-8");
            }
        }
        return m945b(iMo969w);
    }

    /* JADX INFO: renamed from: b */
    public String m945b(int i) throws C1551ck {
        try {
            m950d(i);
            byte[] bArr = new byte[i];
            this.f861g.m1027d(bArr, 0, i);
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new C1551ck("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: A */
    public ByteBuffer mo929A() throws C1551ck {
        int iMo969w = mo969w();
        m950d(iMo969w);
        if (this.f861g.mo1025h() >= iMo969w) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(this.f861g.mo1023f(), this.f861g.mo1024g(), iMo969w);
            this.f861g.mo1019a(iMo969w);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo969w];
        this.f861g.m1027d(bArr, 0, iMo969w);
        return ByteBuffer.wrap(bArr);
    }

    /* JADX INFO: renamed from: a */
    private int m928a(byte[] bArr, int i, int i2) throws C1551ck {
        m950d(i2);
        return this.f861g.m1027d(bArr, i, i2);
    }

    /* JADX INFO: renamed from: c */
    public void m948c(int i) {
        this.f771e = i;
        this.f772f = true;
    }

    /* JADX INFO: renamed from: d */
    protected void m950d(int i) throws C1551ck {
        if (i < 0) {
            throw new C1572de("Negative length: " + i);
        }
        if (this.f772f) {
            this.f771e -= i;
            if (this.f771e < 0) {
                throw new C1572de("Message length exceeded: " + i);
            }
        }
    }
}
