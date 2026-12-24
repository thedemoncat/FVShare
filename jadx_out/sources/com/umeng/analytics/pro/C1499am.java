package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import java.io.FileInputStream;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.umeng.analytics.pro.am */
/* JADX INFO: compiled from: UTDIdTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1499am extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f343a = "utdid";

    /* JADX INFO: renamed from: b */
    private static final String f344b = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* JADX INFO: renamed from: c */
    private static final Pattern f345c = Pattern.compile("UTDID\">([^<]+)");

    /* JADX INFO: renamed from: d */
    private Context f346d;

    public C1499am(Context context) {
        super("utdid");
        this.f346d = context;
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        try {
            return (String) Class.forName("com.ut.device.UTDevice").getMethod("getUtdid", Context.class).invoke(null, this.f346d);
        } catch (Exception e) {
            return m223g();
        }
    }

    /* JADX INFO: renamed from: g */
    private String m223g() {
        File fileM224h = m224h();
        if (fileM224h == null || !fileM224h.exists()) {
            return null;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(fileM224h);
            try {
                return m222b(C1534bu.m742a(fileInputStream));
            } finally {
                C1534bu.m751c(fileInputStream);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private String m222b(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = f345c.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private File m224h() {
        if (!C1533bt.m708a(this.f346d, "android.permission.WRITE_EXTERNAL_STORAGE") || !Environment.getExternalStorageState().equals("mounted")) {
            return null;
        }
        try {
            return new File(Environment.getExternalStorageDirectory().getCanonicalPath(), ".UTSystemConfig/Global/Alvin2.xml");
        } catch (Exception e) {
            return null;
        }
    }
}
