package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ca */
/* JADX INFO: compiled from: StoreHelper.java */
/* JADX INFO: loaded from: classes10.dex */
public final class C1541ca {

    /* JADX INFO: renamed from: a */
    private static C1541ca f710a = null;

    /* JADX INFO: renamed from: b */
    private static Context f711b = null;

    /* JADX INFO: renamed from: c */
    private static String f712c = null;

    /* JADX INFO: renamed from: e */
    private static final String f713e = "mobclick_agent_user_";

    /* JADX INFO: renamed from: f */
    private static final String f714f = "mobclick_agent_header_";

    /* JADX INFO: renamed from: g */
    private static final String f715g = "mobclick_agent_cached_";

    /* JADX INFO: renamed from: d */
    private a f716d;

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ca$b */
    /* JADX INFO: compiled from: StoreHelper.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo322a(File file);

        /* JADX INFO: renamed from: b */
        boolean mo323b(File file);

        /* JADX INFO: renamed from: c */
        void mo324c(File file);
    }

    public C1541ca(Context context) {
        this.f716d = new a(context);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C1541ca m803a(Context context) {
        f711b = context.getApplicationContext();
        f712c = context.getPackageName();
        if (f710a == null) {
            f710a = new C1541ca(context);
        }
        return f710a;
    }

    /* JADX INFO: renamed from: a */
    public void m810a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            SharedPreferences.Editor editorEdit = m805k().edit();
            editorEdit.putString("au_p", str);
            editorEdit.putString("au_u", str2);
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: a */
    public String[] m812a() {
        SharedPreferences sharedPreferencesM805k = m805k();
        String string = sharedPreferencesM805k.getString("au_p", null);
        String string2 = sharedPreferencesM805k.getString("au_u", null);
        if (string == null || string2 == null) {
            return null;
        }
        return new String[]{string, string2};
    }

    /* JADX INFO: renamed from: b */
    public void m813b() {
        m805k().edit().remove("au_p").remove("au_u").commit();
    }

    /* JADX INFO: renamed from: c */
    public String m815c() {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f711b);
        if (sharedPreferencesM303a != null) {
            return sharedPreferencesM303a.getString("appkey", null);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m809a(String str) {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f711b);
        if (sharedPreferencesM303a != null) {
            sharedPreferencesM303a.edit().putString("appkey", str).commit();
        }
    }

    /* JADX INFO: renamed from: d */
    public String m817d() {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f711b);
        if (sharedPreferencesM303a != null) {
            return sharedPreferencesM303a.getString("channel", null);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public void m814b(String str) {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f711b);
        if (sharedPreferencesM303a != null) {
            sharedPreferencesM303a.edit().putString("channel", str).commit();
        }
    }

    /* JADX INFO: renamed from: e */
    public String m818e() {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f711b);
        if (sharedPreferencesM303a != null) {
            return sharedPreferencesM303a.getString("st", null);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m816c(String str) {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f711b);
        if (sharedPreferencesM303a != null) {
            sharedPreferencesM303a.edit().putString("st", str).commit();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m808a(int i) {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f711b);
        if (sharedPreferencesM303a != null) {
            sharedPreferencesM303a.edit().putInt("vt", i).commit();
        }
    }

    /* JADX INFO: renamed from: f */
    public int m819f() {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f711b);
        if (sharedPreferencesM303a != null) {
            return sharedPreferencesM303a.getInt("vt", 0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public void m820g() {
        f711b.deleteFile(m806l());
        f711b.deleteFile(m807m());
        C1606w.m1174a(f711b).m1183a(true, false);
        C1596m.m1083a(f711b).m1113b(new AnonymousClass1());
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ca$1, reason: invalid class name */
    /* JADX INFO: compiled from: StoreHelper.java */
    class AnonymousClass1 extends C1589f {
        AnonymousClass1() {
        }

        @Override // com.umeng.analytics.pro.C1589f, com.umeng.analytics.pro.InterfaceC1590g
        /* JADX INFO: renamed from: a */
        public void mo288a(Object obj, boolean z) {
            if (obj.equals("success")) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m811a(byte[] bArr) {
        this.f716d.m824a(bArr);
    }

    /* JADX INFO: renamed from: h */
    public boolean m821h() {
        return this.f716d.m825a();
    }

    /* JADX INFO: renamed from: i */
    public a m822i() {
        return this.f716d;
    }

    /* JADX INFO: renamed from: k */
    private SharedPreferences m805k() {
        return f711b.getSharedPreferences("mobclick_agent_user_" + f712c, 0);
    }

    /* JADX INFO: renamed from: l */
    private String m806l() {
        return "mobclick_agent_header_" + f712c;
    }

    /* JADX INFO: renamed from: m */
    private String m807m() {
        SharedPreferences sharedPreferencesM303a = C1512az.m303a(f711b);
        if (sharedPreferencesM303a != null) {
            int i = sharedPreferencesM303a.getInt("versioncode", 0);
            int i2 = Integer.parseInt(C1533bt.m704a(f711b));
            if (i != 0 && i2 != i) {
                return "mobclick_agent_cached_" + f712c + i;
            }
            return "mobclick_agent_cached_" + f712c + C1533bt.m704a(f711b);
        }
        return "mobclick_agent_cached_" + f712c + C1533bt.m704a(f711b);
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ca$a */
    /* JADX INFO: compiled from: StoreHelper.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        private final int f718a;

        /* JADX INFO: renamed from: b */
        private File f719b;

        /* JADX INFO: renamed from: c */
        private FilenameFilter f720c;

        public a(Context context) {
            this(context, ".um");
        }

        public a(Context context, String str) {
            this.f718a = 10;
            this.f720c = new AnonymousClass2();
            this.f719b = new File(context.getFilesDir(), str);
            if (!this.f719b.exists() || !this.f719b.isDirectory()) {
                this.f719b.mkdir();
            }
        }

        /* JADX INFO: renamed from: a */
        public boolean m825a() {
            File[] fileArrListFiles = this.f719b.listFiles();
            return fileArrListFiles != null && fileArrListFiles.length > 0;
        }

        /* JADX INFO: renamed from: a */
        public void m823a(b bVar) {
            File[] fileArrListFiles = this.f719b.listFiles(this.f720c);
            if (fileArrListFiles != null && fileArrListFiles.length >= 10) {
                Arrays.sort(fileArrListFiles);
                int length = fileArrListFiles.length - 10;
                C1537bx.m787b(new AnonymousClass1(length));
                for (int i = 0; i < length; i++) {
                    fileArrListFiles[i].delete();
                }
            }
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                bVar.mo322a(this.f719b);
                int length2 = fileArrListFiles.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    try {
                        if (bVar.mo323b(fileArrListFiles[i2])) {
                            fileArrListFiles[i2].delete();
                        }
                    } catch (Throwable th) {
                        fileArrListFiles[i2].delete();
                    }
                }
                bVar.mo324c(this.f719b);
            }
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.ca$a$1, reason: invalid class name */
        /* JADX INFO: compiled from: StoreHelper.java */
        class AnonymousClass1 implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f721a;

            AnonymousClass1(int i) {
                this.f721a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.f721a > 0) {
                    C1596m.m1083a(C1541ca.f711b).m1108a(this.f721a, System.currentTimeMillis(), "__evp_file_of");
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m824a(byte[] bArr) {
            if (bArr != null && bArr.length != 0) {
                try {
                    C1534bu.m746a(new File(this.f719b, String.format(Locale.US, "um_cache_%d.env", Long.valueOf(System.currentTimeMillis()))), bArr);
                } catch (Exception e) {
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m826b() {
            File[] fileArrListFiles = this.f719b.listFiles(this.f720c);
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public int m827c() {
            File[] fileArrListFiles = this.f719b.listFiles(this.f720c);
            if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
                return 0;
            }
            return fileArrListFiles.length;
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.ca$a$2, reason: invalid class name */
        /* JADX INFO: compiled from: StoreHelper.java */
        class AnonymousClass2 implements FilenameFilter {
            AnonymousClass2() {
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith("um");
            }
        }
    }
}
