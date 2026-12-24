package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cq */
/* JADX INFO: compiled from: FieldMetaData.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1557cq implements Serializable {

    /* JADX INFO: renamed from: d */
    private static Map<Class<? extends InterfaceC1545ce>, Map<? extends InterfaceC1552cl, C1557cq>> f753d = new HashMap();

    /* JADX INFO: renamed from: a */
    public final String f754a;

    /* JADX INFO: renamed from: b */
    public final byte f755b;

    /* JADX INFO: renamed from: c */
    public final C1558cr f756c;

    public C1557cq(String str, byte b, C1558cr c1558cr) {
        this.f754a = str;
        this.f755b = b;
        this.f756c = c1558cr;
    }

    /* JADX INFO: renamed from: a */
    public static void m922a(Class<? extends InterfaceC1545ce> cls, Map<? extends InterfaceC1552cl, C1557cq> map) {
        f753d.put(cls, map);
    }

    /* JADX INFO: renamed from: a */
    public static Map<? extends InterfaceC1552cl, C1557cq> m921a(Class<? extends InterfaceC1545ce> cls) {
        if (!f753d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e.getMessage());
            } catch (InstantiationException e2) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e2.getMessage());
            }
        }
        return f753d.get(cls);
    }
}
