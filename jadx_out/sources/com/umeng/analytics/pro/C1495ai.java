package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ai */
/* JADX INFO: compiled from: OldUMIDTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1495ai extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f334a = "oldumid";

    /* JADX INFO: renamed from: b */
    private Context f335b;

    /* JADX INFO: renamed from: c */
    private String f336c;

    /* JADX INFO: renamed from: d */
    private String f337d;

    public C1495ai(Context context) {
        super("oldumid");
        this.f336c = null;
        this.f337d = null;
        this.f335b = context;
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        return this.f336c;
    }

    /* JADX INFO: renamed from: g */
    public boolean m219g() {
        return m220h();
    }

    /* JADX INFO: renamed from: h */
    public boolean m220h() throws Throwable {
        this.f337d = C1492af.m183a(this.f335b).m192b().m214g(null);
        if (!TextUtils.isEmpty(this.f337d)) {
            this.f337d = C1531br.m690c(this.f337d);
            String strM748b = C1534bu.m748b(new File("/sdcard/Android/data/.um/sysid.dat"));
            String strM748b2 = C1534bu.m748b(new File("/sdcard/Android/obj/.um/sysid.dat"));
            String strM748b3 = C1534bu.m748b(new File("/data/local/tmp/.um/sysid.dat"));
            if (TextUtils.isEmpty(strM748b)) {
                m218l();
            } else if (!this.f337d.equals(strM748b)) {
                this.f336c = strM748b;
                return true;
            }
            if (TextUtils.isEmpty(strM748b2)) {
                m217k();
            } else if (!this.f337d.equals(strM748b2)) {
                this.f336c = strM748b2;
                return true;
            }
            if (TextUtils.isEmpty(strM748b3)) {
                m216j();
            } else if (!this.f337d.equals(strM748b3)) {
                this.f336c = strM748b3;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public void m221i() {
        try {
            m218l();
            m217k();
            m216j();
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: j */
    private void m216j() {
        try {
            m215b("/data/local/tmp/.um");
            C1534bu.m745a(new File("/data/local/tmp/.um/sysid.dat"), this.f337d);
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: k */
    private void m217k() {
        try {
            m215b("/sdcard/Android/obj/.um");
            C1534bu.m745a(new File("/sdcard/Android/obj/.um/sysid.dat"), this.f337d);
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: l */
    private void m218l() {
        try {
            m215b("/sdcard/Android/data/.um");
            C1534bu.m745a(new File("/sdcard/Android/data/.um/sysid.dat"), this.f337d);
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: b */
    private void m215b(String str) {
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
    }
}
