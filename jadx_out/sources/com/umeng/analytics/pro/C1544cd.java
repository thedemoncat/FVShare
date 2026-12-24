package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cd */
/* JADX INFO: compiled from: TApplicationException.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1544cd extends C1551ck {

    /* JADX INFO: renamed from: a */
    public static final int f726a = 0;

    /* JADX INFO: renamed from: b */
    public static final int f727b = 1;

    /* JADX INFO: renamed from: c */
    public static final int f728c = 2;

    /* JADX INFO: renamed from: d */
    public static final int f729d = 3;

    /* JADX INFO: renamed from: e */
    public static final int f730e = 4;

    /* JADX INFO: renamed from: f */
    public static final int f731f = 5;

    /* JADX INFO: renamed from: g */
    public static final int f732g = 6;

    /* JADX INFO: renamed from: h */
    public static final int f733h = 7;

    /* JADX INFO: renamed from: j */
    private static final C1576di f734j = new C1576di("TApplicationException");

    /* JADX INFO: renamed from: k */
    private static final C1565cy f735k = new C1565cy("message", (byte) 11, 1);

    /* JADX INFO: renamed from: l */
    private static final C1565cy f736l = new C1565cy("type", (byte) 8, 2);

    /* JADX INFO: renamed from: m */
    private static final long f737m = 1;

    /* JADX INFO: renamed from: i */
    protected int f738i;

    public C1544cd() {
        this.f738i = 0;
    }

    public C1544cd(int i) {
        this.f738i = 0;
        this.f738i = i;
    }

    public C1544cd(int i, String str) {
        super(str);
        this.f738i = 0;
        this.f738i = i;
    }

    public C1544cd(String str) {
        super(str);
        this.f738i = 0;
    }

    /* JADX INFO: renamed from: a */
    public int m850a() {
        return this.f738i;
    }

    /* JADX INFO: renamed from: a */
    public static C1544cd m849a(AbstractC1571dd abstractC1571dd) throws C1551ck {
        abstractC1571dd.mo956j();
        String strMo972z = null;
        int iMo969w = 0;
        while (true) {
            C1565cy c1565cyMo958l = abstractC1571dd.mo958l();
            if (c1565cyMo958l.f815b != 0) {
                switch (c1565cyMo958l.f816c) {
                    case 1:
                        if (c1565cyMo958l.f815b == 11) {
                            strMo972z = abstractC1571dd.mo972z();
                        } else {
                            C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                        }
                        break;
                    case 2:
                        if (c1565cyMo958l.f815b == 8) {
                            iMo969w = abstractC1571dd.mo969w();
                        } else {
                            C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                        }
                        break;
                    default:
                        C1574dg.m1007a(abstractC1571dd, c1565cyMo958l.f815b);
                        break;
                }
                abstractC1571dd.mo959m();
            } else {
                abstractC1571dd.mo957k();
                return new C1544cd(iMo969w, strMo972z);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m851b(AbstractC1571dd abstractC1571dd) throws C1551ck {
        abstractC1571dd.mo940a(f734j);
        if (getMessage() != null) {
            abstractC1571dd.mo935a(f735k);
            abstractC1571dd.mo941a(getMessage());
            abstractC1571dd.mo947c();
        }
        abstractC1571dd.mo935a(f736l);
        abstractC1571dd.mo933a(this.f738i);
        abstractC1571dd.mo947c();
        abstractC1571dd.mo949d();
        abstractC1571dd.mo946b();
    }
}
