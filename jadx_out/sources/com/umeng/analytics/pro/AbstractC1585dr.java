package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.dr */
/* JADX INFO: compiled from: TTransport.java */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC1585dr {
    /* JADX INFO: renamed from: a */
    public abstract int mo1013a(byte[] bArr, int i, int i2) throws C1586ds;

    /* JADX INFO: renamed from: a */
    public abstract boolean mo1014a();

    /* JADX INFO: renamed from: b */
    public abstract void mo1015b() throws C1586ds;

    /* JADX INFO: renamed from: b */
    public abstract void mo1016b(byte[] bArr, int i, int i2) throws C1586ds;

    /* JADX INFO: renamed from: c */
    public abstract void mo1017c();

    /* JADX INFO: renamed from: i */
    public boolean m1028i() {
        return mo1014a();
    }

    /* JADX INFO: renamed from: d */
    public int m1027d(byte[] bArr, int i, int i2) throws C1586ds {
        int i3 = 0;
        while (i3 < i2) {
            int iMo1013a = mo1013a(bArr, i + i3, i2 - i3);
            if (iMo1013a <= 0) {
                throw new C1586ds("Cannot read. Remote side has closed. Tried to read " + i2 + " bytes, but only got " + i3 + " bytes. (This is often indicative of an internal error on the server side. Please check your server logs.)");
            }
            i3 += iMo1013a;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public void m1026b(byte[] bArr) throws C1586ds {
        mo1016b(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public void mo1018d() throws C1586ds {
    }

    /* JADX INFO: renamed from: f */
    public byte[] mo1023f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public int mo1024g() {
        return 0;
    }

    /* JADX INFO: renamed from: h */
    public int mo1025h() {
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public void mo1019a(int i) {
    }
}
