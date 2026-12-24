package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cb */
/* JADX INFO: compiled from: EncodingUtils.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1542cb {
    /* JADX INFO: renamed from: a */
    public static final void m834a(int i, byte[] bArr) {
        m835a(i, bArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public static final void m835a(int i, byte[] bArr, int i2) {
        bArr[i2] = (byte) ((i >> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
    }

    /* JADX INFO: renamed from: a */
    public static final int m830a(byte[] bArr) {
        return m831a(bArr, 0);
    }

    /* JADX INFO: renamed from: a */
    public static final int m831a(byte[] bArr, int i) {
        return ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8) | (bArr[i + 3] & 255);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m836a(byte b, int i) {
        return m837a((int) b, i);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m839a(short s, int i) {
        return m837a((int) s, i);
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m837a(int i, int i2) {
        return ((1 << i2) & i) != 0;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m838a(long j, int i) {
        return ((1 << i) & j) != 0;
    }

    /* JADX INFO: renamed from: b */
    public static final byte m840b(byte b, int i) {
        return (byte) m841b((int) b, i);
    }

    /* JADX INFO: renamed from: b */
    public static final short m843b(short s, int i) {
        return (short) m841b((int) s, i);
    }

    /* JADX INFO: renamed from: b */
    public static final int m841b(int i, int i2) {
        return ((1 << i2) ^ (-1)) & i;
    }

    /* JADX INFO: renamed from: b */
    public static final long m842b(long j, int i) {
        return ((1 << i) ^ (-1)) & j;
    }

    /* JADX INFO: renamed from: a */
    public static final byte m828a(byte b, int i, boolean z) {
        return (byte) m829a((int) b, i, z);
    }

    /* JADX INFO: renamed from: a */
    public static final short m833a(short s, int i, boolean z) {
        return (short) m829a((int) s, i, z);
    }

    /* JADX INFO: renamed from: a */
    public static final int m829a(int i, int i2, boolean z) {
        return z ? (1 << i2) | i : m841b(i, i2);
    }

    /* JADX INFO: renamed from: a */
    public static final long m832a(long j, int i, boolean z) {
        return z ? (1 << i) | j : m842b(j, i);
    }
}
