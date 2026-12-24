package com.umeng.analytics.pro;

import android.content.Context;

/* JADX INFO: renamed from: com.umeng.analytics.pro.by */
/* JADX INFO: compiled from: ReportPolicy.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1538by {

    /* JADX INFO: renamed from: a */
    public static final int f684a = 0;

    /* JADX INFO: renamed from: b */
    public static final int f685b = 1;

    /* JADX INFO: renamed from: c */
    static final int f686c = 2;

    /* JADX INFO: renamed from: d */
    static final int f687d = 3;

    /* JADX INFO: renamed from: e */
    public static final int f688e = 4;

    /* JADX INFO: renamed from: f */
    public static final int f689f = 5;

    /* JADX INFO: renamed from: g */
    public static final int f690g = 6;

    /* JADX INFO: renamed from: h */
    public static final int f691h = 8;

    /* JADX INFO: renamed from: a */
    public static boolean m789a(int i2) {
        switch (i2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
                return true;
            case 7:
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$h */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class h {
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return true;
        }

        /* JADX INFO: renamed from: a */
        public boolean mo791a() {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$g */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class g extends h {
        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$d */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class d extends h {
        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return z;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$e */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class e extends h {

        /* JADX INFO: renamed from: a */
        private static long f698a = 90000;

        /* JADX INFO: renamed from: b */
        private static long f699b = 86400000;

        /* JADX INFO: renamed from: c */
        private long f700c;

        /* JADX INFO: renamed from: d */
        private C1516bc f701d;

        public e(C1516bc c1516bc, long j) {
            this.f701d = c1516bc;
            m793a(j);
        }

        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return System.currentTimeMillis() - this.f701d.f447c >= this.f700c;
        }

        /* JADX INFO: renamed from: a */
        public void m793a(long j) {
            if (j >= f698a && j <= f699b) {
                this.f700c = j;
            } else {
                this.f700c = f698a;
            }
        }

        /* JADX INFO: renamed from: b */
        public long m794b() {
            return this.f700c;
        }

        /* JADX INFO: renamed from: a */
        public static boolean m792a(int i) {
            return ((long) i) >= f698a;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$f */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class f extends h {

        /* JADX INFO: renamed from: a */
        private long f702a = 86400000;

        /* JADX INFO: renamed from: b */
        private C1516bc f703b;

        public f(C1516bc c1516bc) {
            this.f703b = c1516bc;
        }

        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return System.currentTimeMillis() - this.f703b.f447c >= this.f702a;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$i */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class i extends h {

        /* JADX INFO: renamed from: a */
        private Context f704a;

        public i(Context context) {
            this.f704a = null;
            this.f704a = context;
        }

        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return C1533bt.m725k(this.f704a);
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$b */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class b extends h {

        /* JADX INFO: renamed from: a */
        private C1519bf f694a;

        /* JADX INFO: renamed from: b */
        private C1516bc f695b;

        public b(C1516bc c1516bc, C1519bf c1519bf) {
            this.f695b = c1516bc;
            this.f694a = c1519bf;
        }

        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return System.currentTimeMillis() - this.f695b.f447c >= this.f694a.m366b();
        }

        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo791a() {
            return this.f694a.m368d();
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$c */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class c extends h {

        /* JADX INFO: renamed from: a */
        private long f696a;

        /* JADX INFO: renamed from: b */
        private long f697b;

        public c(int i) {
            this.f697b = 0L;
            this.f696a = i;
            this.f697b = System.currentTimeMillis();
        }

        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return System.currentTimeMillis() - this.f697b >= this.f696a;
        }

        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo791a() {
            return System.currentTimeMillis() - this.f697b < this.f696a;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$j */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class j extends h {

        /* JADX INFO: renamed from: a */
        private final long f705a = 10800000;

        /* JADX INFO: renamed from: b */
        private C1516bc f706b;

        public j(C1516bc c1516bc) {
            this.f706b = c1516bc;
        }

        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return System.currentTimeMillis() - this.f706b.f447c >= 10800000;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.by$a */
    /* JADX INFO: compiled from: ReportPolicy.java */
    public static class a extends h {

        /* JADX INFO: renamed from: a */
        private final long f692a = 15000;

        /* JADX INFO: renamed from: b */
        private C1516bc f693b;

        public a(C1516bc c1516bc) {
            this.f693b = c1516bc;
        }

        @Override // com.umeng.analytics.pro.C1538by.h
        /* JADX INFO: renamed from: a */
        public boolean mo790a(boolean z) {
            return System.currentTimeMillis() - this.f693b.f447c >= 15000;
        }
    }
}
