package com.umeng.analytics.pro;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.analytics.C1480a;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLEncoder;

/* JADX INFO: renamed from: com.umeng.analytics.pro.av */
/* JADX INFO: compiled from: NetworkHelper.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1508av {

    /* JADX INFO: renamed from: a */
    private String f408a;

    /* JADX INFO: renamed from: b */
    private String f409b = "10.0.0.172";

    /* JADX INFO: renamed from: c */
    private int f410c = 80;

    /* JADX INFO: renamed from: d */
    private Context f411d;

    /* JADX INFO: renamed from: e */
    private InterfaceC1507au f412e;

    public C1508av(Context context) {
        this.f411d = context;
        this.f408a = m293a(context);
    }

    /* JADX INFO: renamed from: a */
    public void m297a(InterfaceC1507au interfaceC1507au) {
        this.f412e = interfaceC1507au;
    }

    /* JADX INFO: renamed from: a */
    private void m294a() {
        String strM211d = C1492af.m183a(this.f411d).m192b().m211d("");
        String strM209c = C1492af.m183a(this.f411d).m192b().m209c("");
        if (!TextUtils.isEmpty(strM211d)) {
            C1480a.f182f = C1531br.m687b(strM211d);
        }
        if (!TextUtils.isEmpty(strM209c)) {
            C1480a.f183g = C1531br.m687b(strM209c);
        }
        C1480a.f184h = new String[]{C1480a.f182f, C1480a.f183g};
        int iM357b = C1518be.m350a(this.f411d).m357b();
        if (iM357b != -1) {
            if (iM357b == 0) {
                C1480a.f184h = new String[]{C1480a.f182f, C1480a.f183g};
            } else if (iM357b == 1) {
                C1480a.f184h = new String[]{C1480a.f183g, C1480a.f182f};
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public byte[] m298a(byte[] bArr) {
        byte[] bArrM295a = null;
        m294a();
        for (int i = 0; i < C1480a.f184h.length; i++) {
            bArrM295a = m295a(bArr, C1480a.f184h[i]);
            if (bArrM295a != null) {
                if (this.f412e == null) {
                    break;
                }
                this.f412e.mo291c();
                break;
            }
            if (this.f412e != null) {
                this.f412e.mo292d();
            }
        }
        return bArrM295a;
    }

    /* JADX INFO: renamed from: b */
    private boolean m296b() {
        String extraInfo;
        if (this.f411d.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f411d.getPackageName()) != 0) {
            return false;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f411d.getSystemService("connectivity");
        if (!C1533bt.m708a(this.f411d, "android.permission.ACCESS_NETWORK_STATE")) {
            return false;
        }
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.getType() != 1 && (extraInfo = activeNetworkInfo.getExtraInfo()) != null && (extraInfo.equals("cmwap") || extraInfo.equals("3gwap") || extraInfo.equals("uniwap"))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x010c  */
    /* JADX INFO: renamed from: a */
    private byte[] m295a(byte[] bArr, String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            try {
                if (this.f412e != null) {
                    this.f412e.mo289a();
                }
                if (m296b()) {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(this.f409b, this.f410c)));
                } else {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                }
                try {
                    httpURLConnection.setRequestProperty("X-Umeng-UTC", String.valueOf(System.currentTimeMillis()));
                    httpURLConnection.setRequestProperty("X-Umeng-Sdk", this.f408a);
                    httpURLConnection.setRequestProperty("Msg-Type", "envelope/json");
                    httpURLConnection.setRequestProperty("Content-Type", "envelope/json");
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(30000);
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setUseCaches(false);
                    if (Build.VERSION.SDK_INT < 8) {
                        System.setProperty("http.keepAlive", "false");
                    }
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(bArr);
                    outputStream.flush();
                    outputStream.close();
                    if (this.f412e != null) {
                        this.f412e.mo290b();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    String headerField = httpURLConnection.getHeaderField("Content-Type");
                    boolean z = !TextUtils.isEmpty(headerField) && headerField.equalsIgnoreCase("application/thrift");
                    if (responseCode != 200 || !z) {
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        return null;
                    }
                    C1536bw.m765c("Send message to " + str);
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        byte[] bArrM750b = C1534bu.m750b(inputStream);
                        C1534bu.m751c(inputStream);
                        if (httpURLConnection == null) {
                            return bArrM750b;
                        }
                        httpURLConnection.disconnect();
                        return bArrM750b;
                    } catch (Throwable th) {
                        C1534bu.m751c(inputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C1536bw.m779e("IOException,Failed to send message.", th);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private String m293a(Context context) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Android");
        stringBuffer.append("/");
        stringBuffer.append("6.1.4");
        stringBuffer.append(" ");
        try {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(C1533bt.m736v(context));
            stringBuffer2.append("/");
            stringBuffer2.append(C1533bt.m711b(context));
            stringBuffer2.append(" ");
            stringBuffer2.append(Build.MODEL);
            stringBuffer2.append("/");
            stringBuffer2.append(Build.VERSION.RELEASE);
            stringBuffer2.append(" ");
            stringBuffer2.append(C1534bu.m743a(AnalyticsConfig.getAppkey(context)));
            stringBuffer.append(URLEncoder.encode(stringBuffer2.toString(), "UTF-8"));
        } catch (Throwable th) {
        }
        return stringBuffer.toString();
    }
}
