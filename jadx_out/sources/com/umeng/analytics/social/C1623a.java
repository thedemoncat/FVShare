package com.umeng.analytics.social;

/* JADX INFO: renamed from: com.umeng.analytics.social.a */
/* JADX INFO: compiled from: UMException.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1623a extends RuntimeException {

    /* JADX INFO: renamed from: b */
    private static final long f1151b = -4656673116019167471L;

    /* JADX INFO: renamed from: a */
    protected int f1152a;

    /* JADX INFO: renamed from: c */
    private String f1153c;

    /* JADX INFO: renamed from: a */
    public int m1203a() {
        return this.f1152a;
    }

    public C1623a(int i, String str) {
        super(str);
        this.f1152a = 5000;
        this.f1153c = "";
        this.f1152a = i;
        this.f1153c = str;
    }

    public C1623a(String str, Throwable th) {
        super(str, th);
        this.f1152a = 5000;
        this.f1153c = "";
        this.f1153c = str;
    }

    public C1623a(String str) {
        super(str);
        this.f1152a = 5000;
        this.f1153c = "";
        this.f1153c = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.f1153c;
    }
}
