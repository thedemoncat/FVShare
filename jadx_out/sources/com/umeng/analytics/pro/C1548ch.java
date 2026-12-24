package com.umeng.analytics.pro;

import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ch */
/* JADX INFO: compiled from: TDeserializer.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1548ch {

    /* JADX INFO: renamed from: a */
    private final AbstractC1571dd f740a;

    /* JADX INFO: renamed from: b */
    private final C1584dq f741b;

    public C1548ch() {
        this(new C1564cx.a());
    }

    public C1548ch(InterfaceC1573df interfaceC1573df) {
        this.f741b = new C1584dq();
        this.f740a = interfaceC1573df.mo973a(this.f741b);
    }

    /* JADX INFO: renamed from: a */
    public void m880a(InterfaceC1545ce interfaceC1545ce, byte[] bArr) throws C1551ck {
        try {
            this.f741b.m1020a(bArr);
            interfaceC1545ce.mo386a(this.f740a);
        } finally {
            this.f741b.m1022e();
            this.f740a.mo993B();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m879a(InterfaceC1545ce interfaceC1545ce, String str, String str2) throws C1551ck {
        try {
            try {
                m880a(interfaceC1545ce, str.getBytes(str2));
                this.f740a.mo993B();
            } catch (UnsupportedEncodingException e) {
                throw new C1551ck("JVM DOES NOT SUPPORT ENCODING: " + str2);
            }
        } catch (Throwable th) {
            this.f740a.mo993B();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m881a(InterfaceC1545ce interfaceC1545ce, byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        try {
            try {
                if (m876j(bArr, interfaceC1552cl, interfaceC1552clArr) != null) {
                    interfaceC1545ce.mo386a(this.f740a);
                }
                this.f741b.m1022e();
                this.f740a.mo993B();
            } catch (Exception e) {
                throw new C1551ck(e);
            }
        } catch (Throwable th) {
            this.f741b.m1022e();
            this.f740a.mo993B();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public Boolean m877a(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        return (Boolean) m875a((byte) 2, bArr, interfaceC1552cl, interfaceC1552clArr);
    }

    /* JADX INFO: renamed from: b */
    public Byte m882b(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        return (Byte) m875a((byte) 3, bArr, interfaceC1552cl, interfaceC1552clArr);
    }

    /* JADX INFO: renamed from: c */
    public Double m883c(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        return (Double) m875a((byte) 4, bArr, interfaceC1552cl, interfaceC1552clArr);
    }

    /* JADX INFO: renamed from: d */
    public Short m884d(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        return (Short) m875a((byte) 6, bArr, interfaceC1552cl, interfaceC1552clArr);
    }

    /* JADX INFO: renamed from: e */
    public Integer m885e(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        return (Integer) m875a((byte) 8, bArr, interfaceC1552cl, interfaceC1552clArr);
    }

    /* JADX INFO: renamed from: f */
    public Long m886f(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        return (Long) m875a((byte) 10, bArr, interfaceC1552cl, interfaceC1552clArr);
    }

    /* JADX INFO: renamed from: g */
    public String m887g(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        return (String) m875a((byte) 11, bArr, interfaceC1552cl, interfaceC1552clArr);
    }

    /* JADX INFO: renamed from: h */
    public ByteBuffer m888h(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        return (ByteBuffer) m875a((byte) 100, bArr, interfaceC1552cl, interfaceC1552clArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0035 */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Short m889i(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        try {
            if (m876j(bArr, interfaceC1552cl, interfaceC1552clArr) != null) {
                this.f740a.mo956j();
                Short shValueOf = Short.valueOf(this.f740a.mo958l().f816c);
                this.f741b.m1022e();
                this.f740a.mo993B();
                return shValueOf;
            }
            this.f741b.m1022e();
            this.f740a.mo993B();
            return null;
        } catch (Exception e) {
            throw new C1551ck(e);
        }
        this.f741b.m1022e();
        this.f740a.mo993B();
        throw th;
    }

    /* JADX INFO: renamed from: a */
    private Object m875a(byte b, byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        try {
            try {
                C1565cy c1565cyM876j = m876j(bArr, interfaceC1552cl, interfaceC1552clArr);
                if (c1565cyM876j != null) {
                    switch (b) {
                        case 2:
                            if (c1565cyM876j.f815b == 2) {
                                Boolean boolValueOf = Boolean.valueOf(this.f740a.mo966t());
                                this.f741b.m1022e();
                                this.f740a.mo993B();
                                return boolValueOf;
                            }
                            break;
                        case 3:
                            if (c1565cyM876j.f815b == 3) {
                                Byte bValueOf = Byte.valueOf(this.f740a.mo967u());
                                this.f741b.m1022e();
                                this.f740a.mo993B();
                                return bValueOf;
                            }
                            break;
                        case 4:
                            if (c1565cyM876j.f815b == 4) {
                                Double dValueOf = Double.valueOf(this.f740a.mo971y());
                                this.f741b.m1022e();
                                this.f740a.mo993B();
                                return dValueOf;
                            }
                            break;
                        case 6:
                            if (c1565cyM876j.f815b == 6) {
                                Short shValueOf = Short.valueOf(this.f740a.mo968v());
                                this.f741b.m1022e();
                                this.f740a.mo993B();
                                return shValueOf;
                            }
                            break;
                        case 8:
                            if (c1565cyM876j.f815b == 8) {
                                Integer numValueOf = Integer.valueOf(this.f740a.mo969w());
                                this.f741b.m1022e();
                                this.f740a.mo993B();
                                return numValueOf;
                            }
                            break;
                        case 10:
                            if (c1565cyM876j.f815b == 10) {
                                Long lValueOf = Long.valueOf(this.f740a.mo970x());
                                this.f741b.m1022e();
                                this.f740a.mo993B();
                                return lValueOf;
                            }
                            break;
                        case 11:
                            if (c1565cyM876j.f815b == 11) {
                                String strMo972z = this.f740a.mo972z();
                                this.f741b.m1022e();
                                this.f740a.mo993B();
                                return strMo972z;
                            }
                            break;
                        case 100:
                            if (c1565cyM876j.f815b == 11) {
                                ByteBuffer byteBufferMo929A = this.f740a.mo929A();
                                this.f741b.m1022e();
                                this.f740a.mo993B();
                                return byteBufferMo929A;
                            }
                            break;
                    }
                }
                this.f741b.m1022e();
                this.f740a.mo993B();
                return null;
            } catch (Exception e) {
                throw new C1551ck(e);
            }
        } catch (Throwable th) {
            this.f741b.m1022e();
            this.f740a.mo993B();
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private C1565cy m876j(byte[] bArr, InterfaceC1552cl interfaceC1552cl, InterfaceC1552cl... interfaceC1552clArr) throws C1551ck {
        int i = 0;
        this.f741b.m1020a(bArr);
        InterfaceC1552cl[] interfaceC1552clArr2 = new InterfaceC1552cl[interfaceC1552clArr.length + 1];
        interfaceC1552clArr2[0] = interfaceC1552cl;
        for (int i2 = 0; i2 < interfaceC1552clArr.length; i2++) {
            interfaceC1552clArr2[i2 + 1] = interfaceC1552clArr[i2];
        }
        this.f740a.mo956j();
        C1565cy c1565cyMo958l = null;
        while (i < interfaceC1552clArr2.length) {
            c1565cyMo958l = this.f740a.mo958l();
            if (c1565cyMo958l.f815b == 0 || c1565cyMo958l.f816c > interfaceC1552clArr2[i].mo422a()) {
                return null;
            }
            if (c1565cyMo958l.f816c != interfaceC1552clArr2[i].mo422a()) {
                C1574dg.m1007a(this.f740a, c1565cyMo958l.f815b);
                this.f740a.mo959m();
            } else {
                i++;
                if (i < interfaceC1552clArr2.length) {
                    this.f740a.mo956j();
                }
            }
        }
        return c1565cyMo958l;
    }

    /* JADX INFO: renamed from: a */
    public void m878a(InterfaceC1545ce interfaceC1545ce, String str) throws C1551ck {
        m880a(interfaceC1545ce, str.getBytes());
    }
}
