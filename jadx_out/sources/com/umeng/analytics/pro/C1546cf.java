package com.umeng.analytics.pro;

import java.nio.ByteBuffer;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cf */
/* JADX INFO: compiled from: TBaseHelper.java */
/* JADX INFO: loaded from: classes10.dex */
public final class C1546cf {

    /* JADX INFO: renamed from: a */
    private static final Comparator f739a = new a(null);

    private C1546cf() {
    }

    /* JADX INFO: renamed from: a */
    public static int m857a(Object obj, Object obj2) {
        if (obj instanceof Comparable) {
            return m856a((Comparable) obj, (Comparable) obj2);
        }
        if (obj instanceof List) {
            return m860a((List) obj, (List) obj2);
        }
        if (obj instanceof Set) {
            return m862a((Set) obj, (Set) obj2);
        }
        if (obj instanceof Map) {
            return m861a((Map) obj, (Map) obj2);
        }
        if (obj instanceof byte[]) {
            return m865a((byte[]) obj, (byte[]) obj2);
        }
        throw new IllegalArgumentException("Cannot compare objects of type " + obj.getClass());
    }

    /* JADX INFO: renamed from: a */
    public static int m864a(boolean z, boolean z2) {
        return Boolean.valueOf(z).compareTo(Boolean.valueOf(z2));
    }

    /* JADX INFO: renamed from: a */
    public static int m852a(byte b, byte b2) {
        if (b < b2) {
            return -1;
        }
        if (b2 < b) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m863a(short s, short s2) {
        if (s < s2) {
            return -1;
        }
        if (s2 < s) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m854a(int i, int i2) {
        if (i < i2) {
            return -1;
        }
        if (i2 < i) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m855a(long j, long j2) {
        if (j < j2) {
            return -1;
        }
        if (j2 < j) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m853a(double d, double d2) {
        if (d < d2) {
            return -1;
        }
        if (d2 < d) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m858a(String str, String str2) {
        return str.compareTo(str2);
    }

    /* JADX INFO: renamed from: a */
    public static int m865a(byte[] bArr, byte[] bArr2) {
        int iM854a = m854a(bArr.length, bArr2.length);
        if (iM854a != 0) {
            return iM854a;
        }
        for (int i = 0; i < bArr.length; i++) {
            int iM852a = m852a(bArr[i], bArr2[i]);
            if (iM852a != 0) {
                return iM852a;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m856a(Comparable comparable, Comparable comparable2) {
        return comparable.compareTo(comparable2);
    }

    /* JADX INFO: renamed from: a */
    public static int m860a(List list, List list2) {
        int iM854a = m854a(list.size(), list2.size());
        if (iM854a != 0) {
            return iM854a;
        }
        for (int i = 0; i < list.size(); i++) {
            int iCompare = f739a.compare(list.get(i), list2.get(i));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m862a(Set set, Set set2) {
        int iM854a = m854a(set.size(), set2.size());
        if (iM854a == 0) {
            TreeSet treeSet = new TreeSet(f739a);
            treeSet.addAll(set);
            TreeSet treeSet2 = new TreeSet(f739a);
            treeSet2.addAll(set2);
            Iterator it = treeSet.iterator();
            Iterator it2 = treeSet2.iterator();
            while (it.hasNext() && it2.hasNext()) {
                int iCompare = f739a.compare(it.next(), it2.next());
                if (iCompare != 0) {
                    return iCompare;
                }
            }
            return 0;
        }
        return iM854a;
    }

    /* JADX INFO: renamed from: a */
    public static int m861a(Map map, Map map2) {
        int iM854a = m854a(map.size(), map2.size());
        if (iM854a == 0) {
            TreeMap treeMap = new TreeMap(f739a);
            treeMap.putAll(map);
            Iterator it = treeMap.entrySet().iterator();
            TreeMap treeMap2 = new TreeMap(f739a);
            treeMap2.putAll(map2);
            Iterator it2 = treeMap2.entrySet().iterator();
            while (it.hasNext() && it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Map.Entry entry2 = (Map.Entry) it2.next();
                int iCompare = f739a.compare(entry.getKey(), entry2.getKey());
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = f739a.compare(entry.getValue(), entry2.getValue());
                if (iCompare2 != 0) {
                    return iCompare2;
                }
            }
            return 0;
        }
        return iM854a;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.cf$a */
    /* JADX INFO: compiled from: TBaseHelper.java */
    private static class a implements Comparator {
        private a() {
        }

        /* synthetic */ a(AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj == null && obj2 == null) {
                return 0;
            }
            if (obj == null) {
                return -1;
            }
            if (obj2 == null) {
                return 1;
            }
            if (obj instanceof List) {
                return C1546cf.m860a((List) obj, (List) obj2);
            }
            if (obj instanceof Set) {
                return C1546cf.m862a((Set) obj, (Set) obj2);
            }
            if (obj instanceof Map) {
                return C1546cf.m861a((Map) obj, (Map) obj2);
            }
            if (obj instanceof byte[]) {
                return C1546cf.m865a((byte[]) obj, (byte[]) obj2);
            }
            return C1546cf.m856a((Comparable) obj, (Comparable) obj2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m867a(ByteBuffer byteBuffer, StringBuilder sb) {
        byte[] bArrArray = byteBuffer.array();
        int iArrayOffset = byteBuffer.arrayOffset();
        int iPosition = iArrayOffset + byteBuffer.position();
        int iLimit = byteBuffer.limit() + iArrayOffset;
        int i = iLimit - iPosition > 128 ? iPosition + 128 : iLimit;
        for (int i2 = iPosition; i2 < i; i2++) {
            if (i2 > iPosition) {
                sb.append(" ");
            }
            sb.append(m866a(bArrArray[i2]));
        }
        if (iLimit != i) {
            sb.append("...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m866a(byte b) {
        return Integer.toHexString((b | 256) & 511).toUpperCase().substring(1);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m868a(ByteBuffer byteBuffer) {
        if (m870b(byteBuffer)) {
            return byteBuffer.array();
        }
        byte[] bArr = new byte[byteBuffer.remaining()];
        m859a(byteBuffer, bArr, 0);
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m870b(ByteBuffer byteBuffer) {
        return byteBuffer.hasArray() && byteBuffer.position() == 0 && byteBuffer.arrayOffset() == 0 && byteBuffer.remaining() == byteBuffer.capacity();
    }

    /* JADX INFO: renamed from: a */
    public static int m859a(ByteBuffer byteBuffer, byte[] bArr, int i) {
        int iRemaining = byteBuffer.remaining();
        System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), bArr, i, iRemaining);
        return iRemaining;
    }

    /* JADX INFO: renamed from: c */
    public static ByteBuffer m871c(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        return !m870b(byteBuffer) ? ByteBuffer.wrap(m868a(byteBuffer)) : byteBuffer;
    }

    /* JADX INFO: renamed from: d */
    public static ByteBuffer m872d(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[byteBuffer.remaining()]);
        if (byteBuffer.hasArray()) {
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBufferWrap.array(), 0, byteBuffer.remaining());
            return byteBufferWrap;
        }
        byteBuffer.slice().get(byteBufferWrap.array());
        return byteBufferWrap;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m869a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }
}
