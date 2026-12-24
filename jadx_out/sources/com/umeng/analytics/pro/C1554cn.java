package com.umeng.analytics.pro;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: com.umeng.analytics.pro.cn */
/* JADX INFO: compiled from: TSerializer.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1554cn {

    /* JADX INFO: renamed from: a */
    private final ByteArrayOutputStream f746a;

    /* JADX INFO: renamed from: b */
    private final C1583dp f747b;

    /* JADX INFO: renamed from: c */
    private AbstractC1571dd f748c;

    public C1554cn() {
        this(new C1564cx.a());
    }

    public C1554cn(InterfaceC1573df interfaceC1573df) {
        this.f746a = new ByteArrayOutputStream();
        this.f747b = new C1583dp(this.f746a);
        this.f748c = interfaceC1573df.mo973a(this.f747b);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m892a(InterfaceC1545ce interfaceC1545ce) throws C1551ck {
        this.f746a.reset();
        interfaceC1545ce.mo391b(this.f748c);
        return this.f746a.toByteArray();
    }

    /* JADX INFO: renamed from: a */
    public String m891a(InterfaceC1545ce interfaceC1545ce, String str) throws C1551ck {
        try {
            return new String(m892a(interfaceC1545ce), str);
        } catch (UnsupportedEncodingException e) {
            throw new C1551ck("JVM DOES NOT SUPPORT ENCODING: " + str);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m893b(InterfaceC1545ce interfaceC1545ce) throws C1551ck {
        return new String(m892a(interfaceC1545ce));
    }
}
