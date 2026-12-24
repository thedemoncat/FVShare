package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.dg */
/* JADX INFO: compiled from: TProtocolUtil.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1574dg {

    /* JADX INFO: renamed from: a */
    private static int f870a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: a */
    public static void m1006a(int i) {
        f870a = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m1007a(AbstractC1571dd abstractC1571dd, byte b) throws C1551ck {
        m1008a(abstractC1571dd, b, f870a);
    }

    /* JADX INFO: renamed from: a */
    public static void m1008a(AbstractC1571dd abstractC1571dd, byte b, int i) throws C1551ck {
        int i2 = 0;
        if (i <= 0) {
            throw new C1551ck("Maximum skip depth exceeded");
        }
        switch (b) {
            case 2:
                abstractC1571dd.mo966t();
                return;
            case 3:
                abstractC1571dd.mo967u();
                return;
            case 4:
                abstractC1571dd.mo971y();
                return;
            case 5:
            case 7:
            case 9:
            default:
                return;
            case 6:
                abstractC1571dd.mo968v();
                return;
            case 8:
                abstractC1571dd.mo969w();
                return;
            case 10:
                abstractC1571dd.mo970x();
                return;
            case 11:
                abstractC1571dd.mo929A();
                return;
            case 12:
                abstractC1571dd.mo956j();
                while (true) {
                    C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
                    if (c1565cyMo958l.f815b != 0) {
                        m1008a(abstractC1571dd, c1565cyMo958l.f815b, i - 1);
                        abstractC1571dd.mo959m();
                    } else {
                        abstractC1571dd.mo957k();
                        return;
                    }
                }
                break;
            case 13:
                C1568da c1568daMo960n = abstractC1571dd.mo960n();
                while (i2 < c1568daMo960n.f853c) {
                    m1008a(abstractC1571dd, c1568daMo960n.f851a, i - 1);
                    m1008a(abstractC1571dd, c1568daMo960n.f852b, i - 1);
                    i2++;
                }
                abstractC1571dd.mo961o();
                return;
            case 14:
                C1575dh c1575dhMo964r = abstractC1571dd.mo964r();
                while (i2 < c1575dhMo964r.f872b) {
                    m1008a(abstractC1571dd, c1575dhMo964r.f871a, i - 1);
                    i2++;
                }
                abstractC1571dd.mo965s();
                return;
            case 15:
                C1566cz c1566czMo962p = abstractC1571dd.mo962p();
                while (i2 < c1566czMo962p.f818b) {
                    m1008a(abstractC1571dd, c1566czMo962p.f817a, i - 1);
                    i2++;
                }
                abstractC1571dd.mo963q();
                return;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InterfaceC1573df m1005a(byte[] bArr, InterfaceC1573df interfaceC1573df) {
        if (bArr[0] > 16) {
            return new C1564cx.a();
        }
        if (bArr.length > 1 && (bArr[1] & 128) != 0) {
            return new C1564cx.a();
        }
        return interfaceC1573df;
    }
}
