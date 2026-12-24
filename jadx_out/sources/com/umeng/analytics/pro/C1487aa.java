package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.AnalyticsConfig;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.aa */
/* JADX INFO: compiled from: Envelope.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1487aa {

    /* JADX INFO: renamed from: e */
    private String f282e;

    /* JADX INFO: renamed from: j */
    private int f287j;

    /* JADX INFO: renamed from: k */
    private int f288k;

    /* JADX INFO: renamed from: l */
    private byte[] f289l;

    /* JADX INFO: renamed from: m */
    private byte[] f290m;

    /* JADX INFO: renamed from: a */
    private final byte[] f278a = {0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX INFO: renamed from: b */
    private final int f279b = 1;

    /* JADX INFO: renamed from: c */
    private final int f280c = 0;

    /* JADX INFO: renamed from: d */
    private String f281d = "1.0";

    /* JADX INFO: renamed from: f */
    private byte[] f283f = null;

    /* JADX INFO: renamed from: g */
    private byte[] f284g = null;

    /* JADX INFO: renamed from: h */
    private byte[] f285h = null;

    /* JADX INFO: renamed from: i */
    private int f286i = 0;

    /* JADX INFO: renamed from: n */
    private boolean f291n = false;

    private C1487aa(byte[] bArr, String str, byte[] bArr2) throws Exception {
        this.f282e = null;
        this.f287j = 0;
        this.f288k = 0;
        this.f289l = null;
        this.f290m = null;
        if (bArr == null || bArr.length == 0) {
            throw new Exception("entity is null or empty");
        }
        this.f282e = str;
        this.f288k = bArr.length;
        this.f289l = C1532bs.m694a(bArr);
        this.f287j = (int) (System.currentTimeMillis() / 1000);
        this.f290m = bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static String m153a(Context context) {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(context);
        if (sharedPreferencesM303a == null) {
            return null;
        }
        return sharedPreferencesM303a.getString("signature", null);
    }

    /* JADX INFO: renamed from: a */
    public void m160a(String str) {
        this.f283f = C1531br.m685a(str);
    }

    /* JADX INFO: renamed from: a */
    public String m158a() {
        return C1531br.m683a(this.f283f);
    }

    /* JADX INFO: renamed from: a */
    public void m159a(int i) {
        this.f286i = i;
    }

    /* JADX INFO: renamed from: a */
    public void m161a(boolean z) {
        this.f291n = z;
    }

    /* JADX INFO: renamed from: a */
    public static C1487aa m152a(Context context, String str, byte[] bArr) {
        try {
            String strM731q = C1533bt.m731q(context);
            String strM714c = C1533bt.m714c(context);
            SharedPreferences sharedPreferencesM303a = C1512az.m303a(context);
            String string = sharedPreferencesM303a.getString("signature", null);
            int i = sharedPreferencesM303a.getInt("serial", 1);
            C1487aa c1487aa = new C1487aa(bArr, str, (strM714c + strM731q).getBytes());
            c1487aa.m160a(string);
            c1487aa.m159a(i);
            c1487aa.m162b();
            sharedPreferencesM303a.edit().putInt("serial", i + 1).putString("signature", c1487aa.m158a()).commit();
            c1487aa.m163b(context);
            return c1487aa;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static C1487aa m155b(Context context, String str, byte[] bArr) {
        try {
            String strM731q = C1533bt.m731q(context);
            String strM714c = C1533bt.m714c(context);
            SharedPreferences sharedPreferencesM303a = C1512az.m303a(context);
            String string = sharedPreferencesM303a.getString("signature", null);
            int i = sharedPreferencesM303a.getInt("serial", 1);
            C1487aa c1487aa = new C1487aa(bArr, str, (strM714c + strM731q).getBytes());
            c1487aa.m161a(true);
            c1487aa.m160a(string);
            c1487aa.m159a(i);
            c1487aa.m162b();
            sharedPreferencesM303a.edit().putInt("serial", i + 1).putString("signature", c1487aa.m158a()).commit();
            c1487aa.m163b(context);
            return c1487aa;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m162b() {
        if (this.f283f == null) {
            this.f283f = m156d();
        }
        if (this.f291n) {
            byte[] bArr = new byte[16];
            try {
                System.arraycopy(this.f283f, 1, bArr, 0, 16);
                this.f289l = C1531br.m686a(this.f289l, bArr);
            } catch (Exception e) {
            }
        }
        this.f284g = m154a(this.f283f, this.f287j);
        this.f285h = m157e();
    }

    /* JADX INFO: renamed from: a */
    private byte[] m154a(byte[] bArr, int i) {
        byte[] bArrM688b = C1531br.m688b(this.f290m);
        byte[] bArrM688b2 = C1531br.m688b(this.f289l);
        int length = bArrM688b.length;
        byte[] bArr2 = new byte[length * 2];
        for (int i2 = 0; i2 < length; i2++) {
            bArr2[i2 * 2] = bArrM688b2[i2];
            bArr2[(i2 * 2) + 1] = bArrM688b[i2];
        }
        for (int i3 = 0; i3 < 2; i3++) {
            bArr2[i3] = bArr[i3];
            bArr2[(bArr2.length - i3) - 1] = bArr[(bArr.length - i3) - 1];
        }
        byte[] bArr3 = {(byte) (i & 255), (byte) ((i >> 8) & 255), (byte) ((i >> 16) & 255), (byte) (i >>> 24)};
        for (int i4 = 0; i4 < bArr2.length; i4++) {
            bArr2[i4] = (byte) (bArr2[i4] ^ bArr3[i4 % 4]);
        }
        return bArr2;
    }

    /* JADX INFO: renamed from: d */
    private byte[] m156d() {
        return m154a(this.f278a, (int) (System.currentTimeMillis() / 1000));
    }

    /* JADX INFO: renamed from: e */
    private byte[] m157e() {
        return C1531br.m688b((C1531br.m683a(this.f283f) + this.f286i + this.f287j + this.f288k + C1531br.m683a(this.f284g)).getBytes());
    }

    /* JADX INFO: renamed from: c */
    public byte[] m164c() {
        C1528bo c1528bo = new C1528bo();
        c1528bo.m620a(this.f281d);
        c1528bo.m624b(this.f282e);
        c1528bo.m627c(C1531br.m683a(this.f283f));
        c1528bo.m619a(this.f286i);
        c1528bo.m626c(this.f287j);
        c1528bo.m630d(this.f288k);
        c1528bo.m622a(this.f289l);
        c1528bo.m634e(this.f291n ? 1 : 0);
        c1528bo.m631d(C1531br.m683a(this.f284g));
        c1528bo.m635e(C1531br.m683a(this.f285h));
        try {
            return new C1554cn().m892a(c1528bo);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m163b(Context context) {
        String str = this.f282e;
        String strM214g = C1492af.m183a(context).m192b().m214g(null);
        String strM683a = C1531br.m683a(this.f283f);
        byte[] bArr = new byte[16];
        System.arraycopy(this.f283f, 2, bArr, 0, 16);
        String strM683a2 = C1531br.m683a(C1531br.m688b(bArr));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", str);
            if (strM214g != null) {
                jSONObject.put("umid", strM214g);
            }
            jSONObject.put("signature", strM683a);
            jSONObject.put("checksum", strM683a2);
            File file = new File(context.getFilesDir(), ".umeng");
            if (!file.exists()) {
                file.mkdir();
            }
            C1534bu.m745a(new File(file, "exchangeIdentity.json"), jSONObject.toString());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appkey", str);
            jSONObject2.put("channel", AnalyticsConfig.getChannel(context));
            if (strM214g != null) {
                jSONObject2.put("umid", C1534bu.m749b(strM214g));
            }
            C1534bu.m745a(new File(context.getFilesDir(), "exid.dat"), jSONObject2.toString());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("version : %s\n", this.f281d));
        sb.append(String.format("address : %s\n", this.f282e));
        sb.append(String.format("signature : %s\n", C1531br.m683a(this.f283f)));
        sb.append(String.format("serial : %s\n", Integer.valueOf(this.f286i)));
        sb.append(String.format("timestamp : %d\n", Integer.valueOf(this.f287j)));
        sb.append(String.format("length : %d\n", Integer.valueOf(this.f288k)));
        sb.append(String.format("guid : %s\n", C1531br.m683a(this.f284g)));
        sb.append(String.format("checksum : %s ", C1531br.m683a(this.f285h)));
        Object[] objArr = new Object[1];
        objArr[0] = Integer.valueOf(this.f291n ? 1 : 0);
        sb.append(String.format("codex : %d", objArr));
        return sb.toString();
    }
}
