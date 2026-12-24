package com.umeng.analytics.pro;

import java.util.BitSet;

/* JADX INFO: renamed from: com.umeng.analytics.pro.dj */
/* JADX INFO: compiled from: TTupleProtocol.java */
/* JADX INFO: loaded from: classes10.dex */
public final class C1577dj extends C1564cx {

    /* JADX INFO: renamed from: com.umeng.analytics.pro.dj$a */
    /* JADX INFO: compiled from: TTupleProtocol.java */
    public static class a implements InterfaceC1573df {
        @Override // com.umeng.analytics.pro.InterfaceC1573df
        /* JADX INFO: renamed from: a */
        public AbstractC1571dd mo973a(AbstractC1585dr abstractC1585dr) {
            return new C1577dj(abstractC1585dr);
        }
    }

    public C1577dj(AbstractC1585dr abstractC1585dr) {
        super(abstractC1585dr);
    }

    @Override // com.umeng.analytics.pro.AbstractC1571dd
    /* JADX INFO: renamed from: D */
    public Class<? extends InterfaceC1579dl> mo1003D() {
        return AbstractC1582do.class;
    }

    /* JADX INFO: renamed from: a */
    public void m1011a(BitSet bitSet, int i) throws C1551ck {
        for (byte b : m1010b(bitSet, i)) {
            mo931a(b);
        }
    }

    /* JADX INFO: renamed from: b */
    public BitSet m1012b(int i) throws C1551ck {
        int iCeil = (int) Math.ceil(((double) i) / 8.0d);
        byte[] bArr = new byte[iCeil];
        for (int i2 = 0; i2 < iCeil; i2++) {
            bArr[i2] = mo967u();
        }
        return m1009a(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static BitSet m1009a(byte[] bArr) {
        BitSet bitSet = new BitSet();
        for (int i = 0; i < bArr.length * 8; i++) {
            if ((bArr[(bArr.length - (i / 8)) - 1] & (1 << (i % 8))) > 0) {
                bitSet.set(i);
            }
        }
        return bitSet;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m1010b(BitSet bitSet, int i) {
        byte[] bArr = new byte[(int) Math.ceil(((double) i) / 8.0d)];
        for (int i2 = 0; i2 < bitSet.length(); i2++) {
            if (bitSet.get(i2)) {
                int length = (bArr.length - (i2 / 8)) - 1;
                bArr[length] = (byte) (bArr[length] | (1 << (i2 % 8)));
            }
        }
        return bArr;
    }
}
