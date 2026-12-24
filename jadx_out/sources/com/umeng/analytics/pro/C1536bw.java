package com.umeng.analytics.pro;

import android.text.TextUtils;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bw */
/* JADX INFO: compiled from: MLog.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1536bw {

    /* JADX INFO: renamed from: c */
    private static final int f674c = 1;

    /* JADX INFO: renamed from: d */
    private static final int f675d = 2;

    /* JADX INFO: renamed from: e */
    private static final int f676e = 3;

    /* JADX INFO: renamed from: f */
    private static final int f677f = 4;

    /* JADX INFO: renamed from: g */
    private static final int f678g = 5;

    /* JADX INFO: renamed from: a */
    public static boolean f672a = false;

    /* JADX INFO: renamed from: b */
    private static String f673b = "MobclickAgent";

    /* JADX INFO: renamed from: h */
    private static int f679h = 2000;

    private C1536bw() {
    }

    /* JADX INFO: renamed from: a */
    public static void m758a(Locale locale, String str, Object... objArr) throws Throwable {
        try {
            m766c(f673b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m764b(Locale locale, String str, Object... objArr) throws Throwable {
        try {
            m760b(f673b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m770c(Locale locale, String str, Object... objArr) throws Throwable {
        try {
            m778e(f673b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m776d(Locale locale, String str, Object... objArr) throws Throwable {
        try {
            m754a(f673b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m782e(Locale locale, String str, Object... objArr) throws Throwable {
        try {
            m772d(f673b, new Formatter(locale).format(str, objArr).toString(), (Throwable) null);
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m756a(String str, Object... objArr) throws Throwable {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m766c(f673b, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m766c(str, str2, (Throwable) null);
            }
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m762b(String str, Object... objArr) throws Throwable {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m760b(f673b, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m760b(str, str2, (Throwable) null);
            }
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m768c(String str, Object... objArr) throws Throwable {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m778e(f673b, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m778e(str, str2, (Throwable) null);
            }
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m774d(String str, Object... objArr) throws Throwable {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m754a(f673b, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m754a(str, str2, (Throwable) null);
            }
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m780e(String str, Object... objArr) throws Throwable {
        try {
            String str2 = "";
            if (str.contains("%")) {
                m772d(f673b, new Formatter().format(str, objArr).toString(), (Throwable) null);
            } else {
                if (objArr != null) {
                    str2 = (String) objArr[0];
                }
                m772d(str, str2, (Throwable) null);
            }
        } catch (Throwable th) {
            m781e(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m757a(Throwable th) throws Throwable {
        m766c(f673b, (String) null, th);
    }

    /* JADX INFO: renamed from: b */
    public static void m763b(Throwable th) throws Throwable {
        m754a(f673b, (String) null, th);
    }

    /* JADX INFO: renamed from: c */
    public static void m769c(Throwable th) throws Throwable {
        m772d(f673b, (String) null, th);
    }

    /* JADX INFO: renamed from: d */
    public static void m775d(Throwable th) throws Throwable {
        m760b(f673b, (String) null, th);
    }

    /* JADX INFO: renamed from: e */
    public static void m781e(Throwable th) throws Throwable {
        m778e(f673b, (String) null, th);
    }

    /* JADX INFO: renamed from: a */
    public static void m755a(String str, Throwable th) throws Throwable {
        m766c(f673b, str, th);
    }

    /* JADX INFO: renamed from: b */
    public static void m761b(String str, Throwable th) throws Throwable {
        m754a(f673b, str, th);
    }

    /* JADX INFO: renamed from: c */
    public static void m767c(String str, Throwable th) throws Throwable {
        m772d(f673b, str, th);
    }

    /* JADX INFO: renamed from: d */
    public static void m773d(String str, Throwable th) throws Throwable {
        m760b(f673b, str, th);
    }

    /* JADX INFO: renamed from: e */
    public static void m779e(String str, Throwable th) throws Throwable {
        m778e(f673b, str, th);
    }

    /* JADX INFO: renamed from: a */
    public static void m753a(String str) throws Throwable {
        m754a(f673b, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: b */
    public static void m759b(String str) throws Throwable {
        m760b(f673b, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: c */
    public static void m765c(String str) throws Throwable {
        m766c(f673b, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: d */
    public static void m771d(String str) throws Throwable {
        m772d(f673b, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: e */
    public static void m777e(String str) throws Throwable {
        m778e(f673b, str, (Throwable) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m754a(String str, String str2, Throwable th) throws Throwable {
        if (f672a) {
            m752a(1, str, str2, th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m760b(String str, String str2, Throwable th) throws Throwable {
        if (f672a) {
            m752a(2, str, str2, th);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m766c(String str, String str2, Throwable th) throws Throwable {
        if (f672a) {
            m752a(3, str, str2, th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m772d(String str, String str2, Throwable th) throws Throwable {
        if (f672a) {
            m752a(4, str, str2, th);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m778e(String str, String str2, Throwable th) throws Throwable {
        if (f672a) {
            m752a(5, str, str2, th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m752a(int i, String str, String str2, Throwable th) throws Throwable {
        int i2 = 0;
        if (!TextUtils.isEmpty(str2)) {
            int length = str2.length();
            int i3 = f679h;
            int i4 = 0;
            while (i2 < 100) {
                if (length > i3) {
                    switch (i) {
                        case 1:
                            Log.v(str, str2.substring(i4, i3));
                            break;
                        case 2:
                            Log.d(str, str2.substring(i4, i3));
                            break;
                        case 3:
                            Log.i(str, str2.substring(i4, i3));
                            break;
                        case 4:
                            Log.w(str, str2.substring(i4, i3));
                            break;
                        case 5:
                            Log.e(str, str2.substring(i4, i3));
                            break;
                    }
                    i2++;
                    i4 = i3;
                    i3 = f679h + i3;
                } else {
                    switch (i) {
                        case 1:
                            Log.v(str, str2.substring(i4, length));
                            break;
                        case 2:
                            Log.d(str, str2.substring(i4, length));
                            break;
                        case 3:
                            Log.i(str, str2.substring(i4, length));
                            break;
                        case 4:
                            Log.w(str, str2.substring(i4, length));
                            break;
                        case 5:
                            Log.e(str, str2.substring(i4, length));
                            break;
                    }
                }
            }
        }
        if (th != null) {
            String strM783f = m783f(th);
            if (!TextUtils.isEmpty(strM783f)) {
                switch (i) {
                    case 1:
                        Log.v(str, strM783f);
                        break;
                    case 2:
                        Log.d(str, strM783f);
                        break;
                    case 3:
                        Log.i(str, strM783f);
                        break;
                    case 4:
                        Log.w(str, strM783f);
                        break;
                    case 5:
                        Log.e(str, strM783f);
                        break;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m783f(Throwable th) throws Throwable {
        PrintWriter printWriter;
        StringWriter stringWriter;
        StringWriter stringWriter2 = null;
        String string = "";
        try {
            stringWriter = new StringWriter();
            try {
                printWriter = new PrintWriter(stringWriter);
                try {
                    th.printStackTrace(printWriter);
                    printWriter.flush();
                    stringWriter.flush();
                    string = stringWriter.toString();
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable th2) {
                        }
                    }
                    if (printWriter != null) {
                        printWriter.close();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (stringWriter != null) {
                        try {
                            stringWriter.close();
                        } catch (Throwable th4) {
                        }
                    }
                    if (printWriter == null) {
                        throw th;
                    }
                    printWriter.close();
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                printWriter = null;
            }
        } catch (Throwable th6) {
            printWriter = null;
        }
        return string;
    }
}
