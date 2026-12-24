package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.umeng.analytics.pro.be */
/* JADX INFO: compiled from: ABTest.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1518be implements InterfaceC1511ay {

    /* JADX INFO: renamed from: i */
    private static C1518be f455i = null;

    /* JADX INFO: renamed from: a */
    private boolean f456a = false;

    /* JADX INFO: renamed from: b */
    private int f457b = -1;

    /* JADX INFO: renamed from: c */
    private int f458c = -1;

    /* JADX INFO: renamed from: d */
    private int f459d = -1;

    /* JADX INFO: renamed from: e */
    private float f460e = 0.0f;

    /* JADX INFO: renamed from: f */
    private float f461f = 0.0f;

    /* JADX INFO: renamed from: g */
    private String f462g = null;

    /* JADX INFO: renamed from: h */
    private Context f463h;

    /* JADX INFO: renamed from: a */
    public static synchronized C1518be m350a(Context context) {
        if (f455i == null) {
            C1492af.a aVarM192b = C1492af.m183a(context).m192b();
            f455i = new C1518be(context, aVarM192b.m213f(null), aVarM192b.m210d(0));
        }
        return f455i;
    }

    private C1518be(Context context, String str, int i) throws Throwable {
        this.f463h = null;
        this.f463h = context;
        m355a(str, i);
    }

    /* JADX INFO: renamed from: b */
    private float m352b(String str, int i) {
        int i2 = i * 2;
        if (str == null) {
            return 0.0f;
        }
        return Integer.valueOf(str.substring(i2, i2 + 5), 16).intValue() / 1048576.0f;
    }

    /* JADX INFO: renamed from: a */
    public void m355a(String str, int i) throws Throwable {
        this.f458c = i;
        String strM153a = C1487aa.m153a(this.f463h);
        if (TextUtils.isEmpty(strM153a) || TextUtils.isEmpty(str)) {
            this.f456a = false;
            return;
        }
        try {
            this.f460e = m352b(strM153a, 12);
            this.f461f = m352b(strM153a, 6);
            if (str.startsWith("SIG7")) {
                m353b(str);
            } else if (str.startsWith("FIXED")) {
                m354c(str);
            }
        } catch (Exception e) {
            this.f456a = false;
            C1536bw.m779e("v:" + str, e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m351a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit.length != 6) {
            return false;
        }
        if (strArrSplit[0].startsWith("SIG7") && strArrSplit[1].split(",").length == strArrSplit[5].split(",").length) {
            return true;
        }
        if (!strArrSplit[0].startsWith("FIXED")) {
            return false;
        }
        int length = strArrSplit[5].split(",").length;
        int i = Integer.parseInt(strArrSplit[1]);
        return length >= i && i >= 1;
    }

    /* JADX INFO: renamed from: b */
    private void m353b(String str) {
        if (str != null) {
            String[] strArrSplit = str.split("\\|");
            if (this.f460e > (strArrSplit[2].equals("SIG13") ? Float.valueOf(strArrSplit[3]).floatValue() : 0.0f)) {
                this.f456a = false;
                return;
            }
            float[] fArr = null;
            if (strArrSplit[0].equals("SIG7")) {
                String[] strArrSplit2 = strArrSplit[1].split(",");
                float[] fArr2 = new float[strArrSplit2.length];
                for (int i = 0; i < strArrSplit2.length; i++) {
                    fArr2[i] = Float.valueOf(strArrSplit2[i]).floatValue();
                }
                fArr = fArr2;
            }
            int[] iArr = null;
            if (strArrSplit[4].equals("RPT")) {
                this.f462g = "RPT";
                String[] strArrSplit3 = strArrSplit[5].split(",");
                int[] iArr2 = new int[strArrSplit3.length];
                for (int i2 = 0; i2 < strArrSplit3.length; i2++) {
                    iArr2[i2] = Integer.valueOf(strArrSplit3[i2]).intValue();
                }
                iArr = iArr2;
            } else if (strArrSplit[4].equals("DOM")) {
                this.f456a = true;
                this.f462g = "DOM";
                try {
                    String[] strArrSplit4 = strArrSplit[5].split(",");
                    iArr = new int[strArrSplit4.length];
                    for (int i3 = 0; i3 < strArrSplit4.length; i3++) {
                        iArr[i3] = Integer.valueOf(strArrSplit4[i3]).intValue();
                    }
                } catch (Exception e) {
                }
            }
            float f = 0.0f;
            int i4 = 0;
            while (true) {
                if (i4 >= fArr.length) {
                    i4 = -1;
                    break;
                }
                f += fArr[i4];
                if (this.f461f < f) {
                    break;
                } else {
                    i4++;
                }
            }
            if (i4 != -1) {
                this.f456a = true;
                this.f459d = i4 + 1;
                if (iArr != null) {
                    this.f457b = iArr[i4];
                    return;
                }
                return;
            }
            this.f456a = false;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m354c(String str) {
        if (str != null) {
            String[] strArrSplit = str.split("\\|");
            float fFloatValue = 0.0f;
            if (strArrSplit[2].equals("SIG13")) {
                fFloatValue = Float.valueOf(strArrSplit[3]).floatValue();
            }
            if (this.f460e > fFloatValue) {
                this.f456a = false;
                return;
            }
            int iIntValue = strArrSplit[0].equals("FIXED") ? Integer.valueOf(strArrSplit[1]).intValue() : -1;
            int[] iArr = null;
            if (strArrSplit[4].equals("RPT")) {
                this.f462g = "RPT";
                String[] strArrSplit2 = strArrSplit[5].split(",");
                int[] iArr2 = new int[strArrSplit2.length];
                for (int i = 0; i < strArrSplit2.length; i++) {
                    iArr2[i] = Integer.valueOf(strArrSplit2[i]).intValue();
                }
                iArr = iArr2;
            } else if (strArrSplit[4].equals("DOM")) {
                this.f462g = "DOM";
                this.f456a = true;
                try {
                    String[] strArrSplit3 = strArrSplit[5].split(",");
                    iArr = new int[strArrSplit3.length];
                    for (int i2 = 0; i2 < strArrSplit3.length; i2++) {
                        iArr[i2] = Integer.valueOf(strArrSplit3[i2]).intValue();
                    }
                } catch (Exception e) {
                }
            }
            if (iIntValue != -1) {
                this.f456a = true;
                this.f459d = iIntValue;
                if (iArr != null) {
                    this.f457b = iArr[iIntValue - 1];
                    return;
                }
                return;
            }
            this.f456a = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m356a() {
        return this.f456a;
    }

    /* JADX INFO: renamed from: b */
    public int m357b() {
        return this.f457b;
    }

    /* JADX INFO: renamed from: c */
    public int m358c() {
        return this.f458c;
    }

    /* JADX INFO: renamed from: d */
    public int m359d() {
        return this.f459d;
    }

    /* JADX INFO: renamed from: e */
    public String m360e() {
        return !this.f456a ? "error" : String.valueOf(this.f459d);
    }

    /* JADX INFO: renamed from: f */
    public String m361f() {
        return this.f462g;
    }

    @Override // com.umeng.analytics.pro.InterfaceC1511ay
    /* JADX INFO: renamed from: a */
    public void mo257a(C1492af.a aVar) throws Throwable {
        m355a(aVar.m213f(null), aVar.m210d(0));
    }

    public String toString() {
        return " p13:" + this.f460e + " p07:" + this.f461f + " policy:" + this.f457b + " interval:" + this.f458c;
    }
}
