package com.umeng.analytics.pro;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C1480a;
import com.umeng.analytics.MobclickAgent;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.NetworkInterface;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Calendar;
import java.util.Enumeration;
import java.util.Locale;
import java.util.Properties;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bt */
/* JADX INFO: compiled from: DeviceConfig.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1533bt {

    /* JADX INFO: renamed from: a */
    protected static final String f664a = C1533bt.class.getName();

    /* JADX INFO: renamed from: b */
    public static final String f665b = "";

    /* JADX INFO: renamed from: c */
    public static final String f666c = "2G/3G";

    /* JADX INFO: renamed from: d */
    public static final String f667d = "Wi-Fi";

    /* JADX INFO: renamed from: e */
    public static final int f668e = 8;

    /* JADX INFO: renamed from: f */
    private static final String f669f = "ro.miui.ui.version.name";

    /* JADX INFO: renamed from: a */
    public static String m704a(Context context) {
        try {
            return String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode);
        } catch (PackageManager.NameNotFoundException e) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m711b(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m708a(Context context, String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        }
        try {
            return ((Integer) Class.forName("android.content.Context").getMethod("checkSelfPermission", String.class).invoke(context, str)).intValue() == 0;
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String[] m709a(GL10 gl10) {
        try {
            return new String[]{gl10.glGetString(7936), gl10.glGetString(7937)};
        } catch (Throwable th) {
            return new String[0];
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m710b() {
        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface networkInterfaceNextElement = networkInterfaces.nextElement();
            if ("wlan0".equals(networkInterfaceNextElement.getName()) || "eth0".equals(networkInterfaceNextElement.getName())) {
                byte[] hardwareAddress = networkInterfaceNextElement.getHardwareAddress();
                if (hardwareAddress == null || hardwareAddress.length == 0) {
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                for (byte b : hardwareAddress) {
                    sb.append(String.format("%02X:", Byte.valueOf(b)));
                }
                if (sb.length() > 0) {
                    sb.deleteCharAt(sb.length() - 1);
                }
                return sb.toString().toLowerCase(Locale.getDefault());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private static String m713c() {
        int i = 0;
        try {
            String[] strArr = {"/sys/class/net/wlan0/address", "/sys/class/net/eth0/address", "/sys/devices/virtual/net/wlan0/address"};
            while (true) {
                int i2 = i;
                if (i2 >= strArr.length) {
                    break;
                }
                try {
                    String strM705a = m705a(strArr[i2]);
                    if (strM705a == null) {
                        i = i2 + 1;
                    } else {
                        return strM705a;
                    }
                } catch (Throwable th) {
                }
            }
        } catch (Throwable th2) {
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static String m705a(String str) {
        BufferedReader bufferedReader;
        String line = null;
        try {
            FileReader fileReader = new FileReader(str);
            if (fileReader != null) {
                try {
                    bufferedReader = new BufferedReader(fileReader, 1024);
                    try {
                        line = bufferedReader.readLine();
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (Throwable th) {
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th2) {
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (Throwable th4) {
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                throw th;
                            } catch (Throwable th5) {
                                throw th;
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    bufferedReader = null;
                }
            }
        } catch (Throwable th7) {
        }
        return line;
    }

    /* JADX INFO: renamed from: a */
    public static String m703a() throws Throwable {
        String str;
        FileNotFoundException fileNotFoundException;
        String line = null;
        try {
            FileReader fileReader = new FileReader("/proc/cpuinfo");
            if (fileReader != null) {
                try {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(fileReader, 1024);
                        line = bufferedReader.readLine();
                        bufferedReader.close();
                        fileReader.close();
                    } catch (Throwable th) {
                        C1536bw.m778e(f664a, "Could not read from file /proc/cpuinfo", th);
                    }
                } catch (FileNotFoundException e) {
                    str = line;
                    fileNotFoundException = e;
                    C1536bw.m778e(f664a, "Could not open file /proc/cpuinfo", fileNotFoundException);
                    line = str;
                }
            }
        } catch (FileNotFoundException e2) {
            str = null;
            fileNotFoundException = e2;
        }
        if (line != null) {
            return line.substring(line.indexOf(58) + 1).trim();
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    public static String m714c(Context context) {
        return (MobclickAgent.EScenarioType.E_UM_ANALYTICS_OEM.toValue() == AnalyticsConfig.getVerticalType(context) || MobclickAgent.EScenarioType.E_UM_GAME_OEM.toValue() == AnalyticsConfig.getVerticalType(context)) ? m700E(context) : m699D(context);
    }

    /* JADX INFO: renamed from: d */
    public static String m716d(Context context) {
        return C1534bu.m749b(m714c(context));
    }

    /* JADX INFO: renamed from: e */
    public static String m717e(Context context) {
        if (m719f(context) == null) {
            return null;
        }
        int i = context.getResources().getConfiguration().mcc;
        int i2 = context.getResources().getConfiguration().mnc;
        if (i == 0) {
            return null;
        }
        String strValueOf = String.valueOf(i2);
        if (i2 < 10) {
            strValueOf = String.format("%02d", Integer.valueOf(i2));
        }
        return new StringBuffer().append(String.valueOf(i)).append(strValueOf).toString();
    }

    /* JADX INFO: renamed from: f */
    public static String m719f(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (!m708a(context, "android.permission.READ_PHONE_STATE")) {
            return null;
        }
        return telephonyManager.getSubscriberId();
    }

    /* JADX INFO: renamed from: g */
    public static String m721g(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (!m708a(context, "android.permission.READ_PHONE_STATE")) {
            return null;
        }
        return telephonyManager.getNetworkOperator();
    }

    /* JADX INFO: renamed from: h */
    public static String m722h(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (m708a(context, "android.permission.READ_PHONE_STATE") && telephonyManager != null) {
                return telephonyManager.getNetworkOperatorName();
            }
        } catch (Throwable th) {
        }
        return "";
    }

    /* JADX INFO: renamed from: i */
    public static String m723i(Context context) {
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            return String.valueOf(displayMetrics.heightPixels) + "*" + String.valueOf(displayMetrics.widthPixels);
        } catch (Throwable th) {
            return "";
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0069 -> B:23:0x001f). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: j */
    public static String[] m724j(Context context) {
        ConnectivityManager connectivityManager;
        String[] strArr = {"", ""};
        try {
            if (!m708a(context, "android.permission.ACCESS_NETWORK_STATE") || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
                strArr[0] = "";
            } else {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
                if (networkInfo != null && networkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    strArr[0] = "Wi-Fi";
                } else {
                    NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
                    if (networkInfo2 != null && networkInfo2.getState() == NetworkInfo.State.CONNECTED) {
                        strArr[0] = "2G/3G";
                        strArr[1] = networkInfo2.getSubtypeName();
                    }
                }
            }
        } catch (Throwable th) {
        }
        return strArr;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m725k(Context context) {
        return "Wi-Fi".equals(m724j(context)[0]);
    }

    /* JADX INFO: renamed from: l */
    public static boolean m726l(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        try {
            if (m708a(context, "android.permission.ACCESS_NETWORK_STATE") && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                return activeNetworkInfo.isConnectedOrConnecting();
            }
        } catch (Throwable th) {
        }
        return false;
    }

    /* JADX INFO: renamed from: m */
    public static int m727m(Context context) throws Throwable {
        try {
            Calendar calendar = Calendar.getInstance(m697B(context));
            if (calendar != null) {
                return calendar.getTimeZone().getRawOffset() / 3600000;
            }
        } catch (Throwable th) {
            C1536bw.m766c(f664a, "error in getTimeZone", th);
        }
        return 8;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m728n(Context context) {
        String strM212e = C1492af.m183a(context).m192b().m212e("");
        if (!TextUtils.isEmpty(strM212e)) {
            return strM212e.equals("cn");
        }
        if (m719f(context) == null) {
            String str = m729o(context)[0];
            if (!TextUtils.isEmpty(str) && str.equalsIgnoreCase("cn")) {
                return true;
            }
        } else {
            int i = context.getResources().getConfiguration().mcc;
            if (i == 460 || i == 461) {
                return true;
            }
            if (i == 0) {
                String str2 = m729o(context)[0];
                if (!TextUtils.isEmpty(str2) && str2.equalsIgnoreCase("cn")) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o */
    public static String[] m729o(Context context) throws Throwable {
        String[] strArr = new String[2];
        try {
            Locale localeM697B = m697B(context);
            if (localeM697B != null) {
                strArr[0] = localeM697B.getCountry();
                strArr[1] = localeM697B.getLanguage();
            }
            if (TextUtils.isEmpty(strArr[0])) {
                strArr[0] = "Unknown";
            }
            if (TextUtils.isEmpty(strArr[1])) {
                strArr[1] = "Unknown";
            }
        } catch (Throwable th) {
            C1536bw.m778e(f664a, "error in getLocaleInfo", th);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: B */
    private static Locale m697B(Context context) throws Throwable {
        Locale locale = null;
        try {
            Configuration configuration = new Configuration();
            configuration.setToDefaults();
            Settings.System.getConfiguration(context.getContentResolver(), configuration);
            if (configuration != null) {
                locale = configuration.locale;
            }
        } catch (Throwable th) {
            C1536bw.m768c(f664a, "fail to read user config locale");
        }
        if (locale == null) {
            return Locale.getDefault();
        }
        return locale;
    }

    /* JADX INFO: renamed from: p */
    public static String m730p(Context context) throws Throwable {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo != null) {
                String string = applicationInfo.metaData.getString("UMENG_APPKEY");
                if (string != null) {
                    return string.trim();
                }
                C1536bw.m768c(f664a, "getAppkey failed. the applicationinfo is null!");
            }
        } catch (Throwable th) {
            C1536bw.m778e(f664a, "Could not read UMENG_APPKEY meta-data from AndroidManifest.xml.", th);
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static String m731q(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            return m698C(context);
        }
        if (Build.VERSION.SDK_INT == 23) {
            String strM710b = m710b();
            if (TextUtils.isEmpty(strM710b)) {
                if (C1480a.f180d) {
                    return m713c();
                }
                return m698C(context);
            }
            return strM710b;
        }
        String strM710b2 = m710b();
        return TextUtils.isEmpty(strM710b2) ? m698C(context) : strM710b2;
    }

    /* JADX INFO: renamed from: C */
    private static String m698C(Context context) {
        try {
            WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
            if (m708a(context, "android.permission.ACCESS_WIFI_STATE")) {
                return wifiManager.getConnectionInfo().getMacAddress();
            }
            return "";
        } catch (Throwable th) {
            return "";
        }
    }

    /* JADX INFO: renamed from: r */
    public static int[] m732r(Context context) {
        int iM702a;
        int iM702a2;
        int i;
        int i2;
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            if ((context.getApplicationInfo().flags & 8192) == 0) {
                iM702a2 = m702a(displayMetrics, "noncompatWidthPixels");
                iM702a = m702a(displayMetrics, "noncompatHeightPixels");
            } else {
                iM702a = -1;
                iM702a2 = -1;
            }
            if (iM702a2 == -1 || iM702a == -1) {
                i = displayMetrics.widthPixels;
                i2 = displayMetrics.heightPixels;
            } else {
                i = iM702a2;
                i2 = iM702a;
            }
            int[] iArr = new int[2];
            if (i > i2) {
                iArr[0] = i2;
                iArr[1] = i;
                return iArr;
            }
            iArr[0] = i;
            iArr[1] = i2;
            return iArr;
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m702a(Object obj, String str) {
        try {
            Field declaredField = DisplayMetrics.class.getDeclaredField(str);
            declaredField.setAccessible(true);
            return declaredField.getInt(obj);
        } catch (Throwable th) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: s */
    public static String m733s(Context context) {
        Object obj;
        String string;
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            if (applicationInfo == null || applicationInfo.metaData == null || (obj = applicationInfo.metaData.get("UMENG_CHANNEL")) == null || (string = obj.toString()) == null) {
                return "Unknown";
            }
            return string;
        } catch (Throwable th) {
            return "Unknown";
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m734t(Context context) {
        return context.getPackageName();
    }

    /* JADX INFO: renamed from: u */
    public static String m735u(Context context) {
        try {
            return m707a(MessageDigest.getInstance("MD5").digest(((X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(context.getPackageManager().getPackageInfo(m734t(context), 64).signatures[0].toByteArray()))).getEncoded()));
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m707a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i]);
            int length = hexString.length();
            if (length == 1) {
                hexString = "0" + hexString;
            }
            if (length > 2) {
                hexString = hexString.substring(length - 2, length);
            }
            sb.append(hexString.toUpperCase(Locale.getDefault()));
            if (i < bArr.length - 1) {
                sb.append(':');
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: v */
    public static String m736v(Context context) {
        return context.getPackageManager().getApplicationLabel(context.getApplicationInfo()).toString();
    }

    /* JADX INFO: renamed from: w */
    public static String m737w(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.loadLabel(context.getPackageManager()).toString();
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: renamed from: D */
    private static String m699D(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            String strM701F = m701F(context);
            if (TextUtils.isEmpty(strM701F)) {
                String strM698C = m698C(context);
                if (TextUtils.isEmpty(strM698C)) {
                    String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                    if (TextUtils.isEmpty(string)) {
                        return m715d();
                    }
                    return string;
                }
                return strM698C;
            }
            return strM701F;
        }
        if (Build.VERSION.SDK_INT == 23) {
            String strM701F2 = m701F(context);
            if (TextUtils.isEmpty(strM701F2)) {
                String strM710b = m710b();
                if (TextUtils.isEmpty(strM710b)) {
                    if (C1480a.f180d) {
                        strM710b = m713c();
                    } else {
                        strM710b = m698C(context);
                    }
                }
                if (TextUtils.isEmpty(strM710b)) {
                    String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                    if (TextUtils.isEmpty(string2)) {
                        return m715d();
                    }
                    return string2;
                }
                return strM710b;
            }
            return strM701F2;
        }
        String strM701F3 = m701F(context);
        if (TextUtils.isEmpty(strM701F3)) {
            String strM715d = m715d();
            if (TextUtils.isEmpty(strM715d)) {
                String string3 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                if (TextUtils.isEmpty(string3)) {
                    String strM710b2 = m710b();
                    if (TextUtils.isEmpty(strM710b2)) {
                        return m698C(context);
                    }
                    return strM710b2;
                }
                return string3;
            }
            return strM715d;
        }
        return strM701F3;
    }

    /* JADX INFO: renamed from: E */
    private static String m700E(Context context) {
        if (Build.VERSION.SDK_INT < 23) {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (TextUtils.isEmpty(string)) {
                String strM698C = m698C(context);
                if (TextUtils.isEmpty(strM698C)) {
                    String strM715d = m715d();
                    if (TextUtils.isEmpty(strM715d)) {
                        return m701F(context);
                    }
                    return strM715d;
                }
                return strM698C;
            }
            return string;
        }
        if (Build.VERSION.SDK_INT == 23) {
            String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (TextUtils.isEmpty(string2)) {
                String strM710b = m710b();
                if (TextUtils.isEmpty(strM710b)) {
                    if (C1480a.f180d) {
                        strM710b = m713c();
                    } else {
                        strM710b = m698C(context);
                    }
                }
                if (TextUtils.isEmpty(strM710b)) {
                    String strM715d2 = m715d();
                    if (TextUtils.isEmpty(strM715d2)) {
                        return m701F(context);
                    }
                    return strM715d2;
                }
                return strM710b;
            }
            return string2;
        }
        String string3 = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (TextUtils.isEmpty(string3)) {
            String strM715d3 = m715d();
            if (TextUtils.isEmpty(strM715d3)) {
                String strM701F = m701F(context);
                if (TextUtils.isEmpty(strM701F)) {
                    String strM710b2 = m710b();
                    if (TextUtils.isEmpty(strM710b2)) {
                        return m698C(context);
                    }
                    return strM710b2;
                }
                return strM701F;
            }
            return strM715d3;
        }
        return string3;
    }

    /* JADX INFO: renamed from: F */
    private static String m701F(Context context) {
        String deviceId = "";
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            if (m708a(context, "android.permission.READ_PHONE_STATE")) {
                if (Build.VERSION.SDK_INT > 26) {
                    Class<?> cls = Class.forName("android.telephony.TelephonyManager");
                    Method method = cls.getMethod("getImei", Integer.class);
                    deviceId = (String) method.invoke(telephonyManager, method, 0);
                    if (TextUtils.isEmpty(deviceId)) {
                        Method method2 = cls.getMethod("getMeid", Integer.class);
                        deviceId = (String) method2.invoke(telephonyManager, method2, 0);
                        if (TextUtils.isEmpty(deviceId)) {
                            deviceId = telephonyManager.getDeviceId();
                        }
                    }
                } else {
                    deviceId = telephonyManager.getDeviceId();
                }
            }
            return deviceId;
        } catch (Throwable th) {
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m715d() {
        if (Build.VERSION.SDK_INT >= 9 && Build.VERSION.SDK_INT < 26) {
            return Build.SERIAL;
        }
        if (Build.VERSION.SDK_INT < 26) {
            return "";
        }
        try {
            Class<?> cls = Class.forName("android.os.Build");
            return (String) cls.getMethod("getSerial", new Class[0]).invoke(cls, new Object[0]);
        } catch (Throwable th) {
            return "";
        }
    }

    /* JADX INFO: renamed from: x */
    public static String m738x(Context context) throws Throwable {
        Properties propertiesM718e = m718e();
        try {
            String property = propertiesM718e.getProperty("ro.miui.ui.version.name");
            if (TextUtils.isEmpty(property)) {
                if (m720f()) {
                    return "Flyme";
                }
                if (!TextUtils.isEmpty(m706a(propertiesM718e))) {
                    return "YunOS";
                }
                return property;
            }
            return "MIUI";
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: renamed from: y */
    public static String m739y(Context context) throws Throwable {
        Properties propertiesM718e = m718e();
        try {
            String property = propertiesM718e.getProperty("ro.miui.ui.version.name");
            if (TextUtils.isEmpty(property)) {
                if (m720f()) {
                    try {
                        return m712b(propertiesM718e);
                    } catch (Throwable th) {
                        return property;
                    }
                }
                try {
                    return m706a(propertiesM718e);
                } catch (Throwable th2) {
                    return property;
                }
            }
            return property;
        } catch (Throwable th3) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m706a(Properties properties) {
        String property = properties.getProperty("ro.yunos.version");
        if (TextUtils.isEmpty(property)) {
            return null;
        }
        return property;
    }

    /* JADX INFO: renamed from: b */
    private static String m712b(Properties properties) {
        try {
            String lowerCase = properties.getProperty("ro.build.display.id").toLowerCase(Locale.getDefault());
            if (lowerCase.contains("flyme os")) {
                return lowerCase.split(" ")[2];
            }
        } catch (Throwable th) {
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static Properties m718e() throws Throwable {
        FileInputStream fileInputStream;
        Properties properties = new Properties();
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(new File(Environment.getRootDirectory(), "build.prop"));
            try {
                properties.load(fileInputStream);
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th) {
                    }
                }
            } catch (Throwable th2) {
                fileInputStream2 = fileInputStream;
                th = th2;
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th3) {
                    }
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        return properties;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m720f() {
        try {
            Build.class.getMethod("hasSmartBar", new Class[0]);
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX INFO: renamed from: z */
    public static String m740z(Context context) {
        if (context == null) {
            return "Phone";
        }
        if ((context.getResources().getConfiguration().screenLayout & 15) >= 3) {
            return "Tablet";
        }
        return "Phone";
    }

    /* JADX INFO: renamed from: A */
    public static String m696A(Context context) {
        String deviceId;
        if (context == null) {
            return null;
        }
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null || !m708a(context, "android.permission.READ_PHONE_STATE")) {
                deviceId = null;
            } else {
                deviceId = telephonyManager.getDeviceId();
            }
            try {
                if (TextUtils.isEmpty(deviceId)) {
                    String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
                    if (TextUtils.isEmpty(string) && Build.VERSION.SDK_INT >= 9) {
                        return Build.SERIAL;
                    }
                    return string;
                }
                return deviceId;
            } catch (Throwable th) {
                return deviceId;
            }
        } catch (Throwable th2) {
            return null;
        }
    }
}
