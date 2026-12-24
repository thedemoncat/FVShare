package com.umeng.analytics.pro;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: renamed from: com.umeng.analytics.pro.q */
/* JADX INFO: compiled from: UMCCTimeRange.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1600q {

    /* JADX INFO: renamed from: a */
    public static final int f971a = 1;

    /* JADX INFO: renamed from: b */
    private static final int f972b = 1000;

    /* JADX INFO: renamed from: c */
    private static final int f973c = 1001;

    /* JADX INFO: renamed from: d */
    private static final int f974d = 1002;

    /* JADX INFO: renamed from: a */
    public static String m1151a(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return String.valueOf(((long) ((((calendar.get(12) / 6) + 1) + (calendar.get(11) * 10)) - 1)) + (m1153b(j) * 240));
    }

    /* JADX INFO: renamed from: b */
    public static long m1153b(long j) {
        try {
            long time = new SimpleDateFormat("yyyy", Locale.getDefault()).parse("1970").getTime();
            return ((j - time) % 86400000 > 0 ? 1L : 0L) + ((j - time) / 86400000);
        } catch (Throwable th) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: c */
    public static long m1154c(long j) {
        return m1150a(j, 1001);
    }

    /* JADX INFO: renamed from: d */
    public static long m1155d(long j) {
        return m1150a(j, 1002);
    }

    /* JADX INFO: renamed from: a */
    private static long m1150a(long j, int i) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i2 = (calendar.get(12) / 6) + 1 + (calendar.get(11) * 10);
        int i3 = calendar.get(13);
        int i4 = 0;
        if (i == 1002) {
            i4 = 360 - (((calendar.get(12) % 6) * 60) + i3);
        } else if (i == 1001) {
            i4 = 60 - (i3 % 60);
            if (i2 % 6 == 0) {
                i4 += 60;
            }
        }
        return i4 * 1000;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m1152a(long j, long j2) {
        return m1156e(j) == m1156e(j2);
    }

    /* JADX INFO: renamed from: e */
    private static int m1156e(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        return calendar.get(5);
    }
}
