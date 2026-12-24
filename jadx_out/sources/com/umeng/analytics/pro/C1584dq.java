package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.dq */
/* JADX INFO: compiled from: TMemoryInputTransport.java */
/* JADX INFO: loaded from: classes10.dex */
public final class C1584dq extends AbstractC1585dr {

    /* JADX INFO: renamed from: a */
    private byte[] f890a;

    /* JADX INFO: renamed from: b */
    private int f891b;

    /* JADX INFO: renamed from: c */
    private int f892c;

    public C1584dq() {
    }

    public C1584dq(byte[] bArr) {
        m1020a(bArr);
    }

    public C1584dq(byte[] bArr, int i, int i2) {
        m1021c(bArr, i, i2);
    }

    /* JADX INFO: renamed from: a */
    public void m1020a(byte[] bArr) {
        m1021c(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: c */
    public void m1021c(byte[] bArr, int i, int i2) {
        this.f890a = bArr;
        this.f891b = i;
        this.f892c = i + i2;
    }

    /* JADX INFO: renamed from: e */
    public void m1022e() {
        this.f890a = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: c */
    public void mo1017c() {
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: a */
    public boolean mo1014a() {
        return true;
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: b */
    public void mo1015b() throws C1586ds {
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: a */
    public int mo1013a(byte[] bArr, int i, int i2) throws C1586ds {
        int iMo1025h = mo1025h();
        if (i2 > iMo1025h) {
            i2 = iMo1025h;
        }
        if (i2 > 0) {
            System.arraycopy(this.f890a, this.f891b, bArr, i, i2);
            mo1019a(i2);
        }
        return i2;
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: b */
    public void mo1016b(byte[] bArr, int i, int i2) throws C1586ds {
        throw new UnsupportedOperationException("No writing allowed!");
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: f */
    public byte[] mo1023f() {
        return this.f890a;
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: g */
    public int mo1024g() {
        return this.f891b;
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: h */
    public int mo1025h() {
        return this.f892c - this.f891b;
    }

    @Override // com.umeng.analytics.pro.AbstractC1585dr
    /* JADX INFO: renamed from: a */
    public void mo1019a(int i) {
        this.f891b += i;
    }
}
