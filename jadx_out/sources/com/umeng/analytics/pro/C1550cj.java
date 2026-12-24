package com.umeng.analytics.pro;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cj */
/* JADX INFO: compiled from: TEnumHelper.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1550cj {
    /* JADX INFO: renamed from: a */
    public static InterfaceC1549ci m890a(Class<? extends InterfaceC1549ci> cls, int i) {
        try {
            return (InterfaceC1549ci) cls.getMethod("findByValue", Integer.TYPE).invoke(null, Integer.valueOf(i));
        } catch (IllegalAccessException e) {
            return null;
        } catch (NoSuchMethodException e2) {
            return null;
        } catch (InvocationTargetException e3) {
            return null;
        }
    }
}
