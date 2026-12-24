package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bh */
/* JADX INFO: compiled from: Gender.java */
/* JADX INFO: loaded from: classes10.dex */
public enum EnumC1521bh implements InterfaceC1549ci {
    MALE(0),
    FEMALE(1),
    UNKNOWN(2);


    /* JADX INFO: renamed from: d */
    private final int f490d;

    EnumC1521bh(int i) {
        this.f490d = i;
    }

    @Override // com.umeng.analytics.pro.InterfaceC1549ci
    /* JADX INFO: renamed from: a */
    public int mo374a() {
        return this.f490d;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC1521bh m373a(int i) {
        switch (i) {
            case 0:
                return MALE;
            case 1:
                return FEMALE;
            case 2:
                return UNKNOWN;
            default:
                return null;
        }
    }
}
