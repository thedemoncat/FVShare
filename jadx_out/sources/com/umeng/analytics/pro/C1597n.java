package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.umeng.analytics.pro.n */
/* JADX INFO: compiled from: UMCCAggregatedRestrictionManager.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1597n {
    /* synthetic */ C1597n(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.n$a */
    /* JADX INFO: compiled from: UMCCAggregatedRestrictionManager.java */
    private static class a {

        /* JADX INFO: renamed from: a */
        private static final C1597n f966a = new C1597n(null);

        private a() {
        }
    }

    private C1597n() {
    }

    /* JADX INFO: renamed from: a */
    public static C1597n m1119a() {
        return a.f966a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m1121a(String str) {
        if ("".equals(str)) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.getBytes().length < 160 && m1120a(str, 48);
    }

    /* JADX INFO: renamed from: b */
    public boolean m1124b(String str) {
        return !TextUtils.isEmpty(str) && str.length() < 16 && m1120a(str, 48);
    }

    /* JADX INFO: renamed from: a */
    public boolean m1122a(List<String> list) {
        int i;
        if (list == null) {
            return false;
        }
        if (list.size() <= 1) {
            return true;
        }
        for (1; i < list.size(); i + 1) {
            i = (!TextUtils.isEmpty(list.get(i)) && m1120a(list.get(i), 48)) ? i + 1 : 1;
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m1120a(String str, int i) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) < i) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public int m1123b() {
        return 8;
    }

    /* JADX INFO: renamed from: c */
    public int m1126c() {
        return 128;
    }

    /* JADX INFO: renamed from: d */
    public int m1127d() {
        return 512;
    }

    /* JADX INFO: renamed from: b */
    public boolean m1125b(List<String> list) {
        if (list == null || list.size() <= 0) {
            return false;
        }
        Iterator<String> it = list.iterator();
        int length = 0;
        while (it.hasNext()) {
            length = it.next().getBytes().length + length;
        }
        return length < 256;
    }
}
