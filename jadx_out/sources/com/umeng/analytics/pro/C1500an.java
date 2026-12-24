package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;

/* JADX INFO: renamed from: com.umeng.analytics.pro.an */
/* JADX INFO: compiled from: UUIDTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1500an extends AbstractC1608y {

    /* JADX INFO: renamed from: a */
    private static final String f347a = "uuid";

    /* JADX INFO: renamed from: e */
    private static final String f348e = "yosuid";

    /* JADX INFO: renamed from: f */
    private static final String f349f = "23346339";

    /* JADX INFO: renamed from: b */
    private Context f350b;

    /* JADX INFO: renamed from: c */
    private String f351c;

    /* JADX INFO: renamed from: d */
    private String f352d;

    public C1500an(Context context) {
        super("uuid");
        this.f350b = null;
        this.f351c = null;
        this.f352d = null;
        this.f350b = context;
        this.f351c = null;
        this.f352d = null;
    }

    @Override // com.umeng.analytics.pro.AbstractC1608y
    /* JADX INFO: renamed from: f */
    public String mo165f() {
        SharedPreferences sharedPreferencesM303a;
        SharedPreferences.Editor editorEdit;
        try {
            if (!TextUtils.isEmpty(m225a("ro.yunos.version", "")) && this.f350b != null && (sharedPreferencesM303a = C1512az.m303a(this.f350b)) != null) {
                String string = sharedPreferencesM303a.getString("yosuid", "");
                if (TextUtils.isEmpty(string)) {
                    this.f352d = m226b("23346339");
                    if (!TextUtils.isEmpty(this.f352d) && this.f350b != null && sharedPreferencesM303a != null && (editorEdit = sharedPreferencesM303a.edit()) != null) {
                        editorEdit.putString("yosuid", this.f352d).commit();
                    }
                    return this.f352d;
                }
                return string;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0153 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0158  */
    /* JADX INFO: renamed from: b */
    private String m226b(String str) throws Throwable {
        DataOutputStream dataOutputStream;
        InputStream inputStream;
        HttpsURLConnection httpsURLConnection;
        DataOutputStream dataOutputStream2;
        InputStream inputStream2;
        HttpsURLConnection httpsURLConnection2;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        inputStream = null;
        bufferedReader2 = null;
        InputStream inputStream3 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        bufferedReader2 = null;
        this.f352d = m225a("ro.yunos.openuuid", "");
        if (!TextUtils.isEmpty(this.f352d)) {
            return this.f352d;
        }
        this.f351c = m225a("ro.aliyun.clouduuid", "");
        if (TextUtils.isEmpty(this.f351c)) {
            this.f351c = m225a("ro.sys.aliyun.clouduuid", "");
        }
        if (!TextUtils.isEmpty(this.f351c)) {
            try {
                HttpsURLConnection httpsURLConnection3 = (HttpsURLConnection) new URL("https://cmnsguider.yunos.com:443/genDeviceToken").openConnection();
                try {
                    httpsURLConnection3.setConnectTimeout(30000);
                    httpsURLConnection3.setReadTimeout(30000);
                    httpsURLConnection3.setRequestMethod("POST");
                    httpsURLConnection3.setDoInput(true);
                    httpsURLConnection3.setDoOutput(true);
                    httpsURLConnection3.setUseCaches(false);
                    httpsURLConnection3.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    httpsURLConnection3.setHostnameVerifier(new AnonymousClass1());
                    String str2 = "appKey=" + URLEncoder.encode("23338940", "UTF-8") + "&uuid=" + URLEncoder.encode("FC1FE84794417B1BEF276234F6FB4E63", "UTF-8");
                    dataOutputStream = new DataOutputStream(httpsURLConnection3.getOutputStream());
                    try {
                        try {
                            dataOutputStream.writeBytes(str2);
                            dataOutputStream.flush();
                            if (httpsURLConnection3.getResponseCode() == 200) {
                                try {
                                    inputStream = httpsURLConnection3.getInputStream();
                                    try {
                                        bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                                        try {
                                            StringBuffer stringBuffer = new StringBuffer();
                                            while (true) {
                                                String line = bufferedReader.readLine();
                                                if (line == null) {
                                                    break;
                                                }
                                                stringBuffer.append(line);
                                            }
                                            if (stringBuffer != null) {
                                                this.f352d = stringBuffer.toString();
                                            }
                                            inputStream3 = inputStream;
                                        } catch (Exception e) {
                                            e = e;
                                            inputStream3 = inputStream;
                                            try {
                                                e.printStackTrace();
                                            } catch (Exception e2) {
                                                httpsURLConnection2 = httpsURLConnection3;
                                                e = e2;
                                                dataOutputStream2 = dataOutputStream;
                                                InputStream inputStream4 = inputStream3;
                                                bufferedReader2 = bufferedReader;
                                                inputStream2 = inputStream4;
                                                try {
                                                    e.printStackTrace();
                                                    if (dataOutputStream2 != null) {
                                                        try {
                                                            dataOutputStream2.close();
                                                        } catch (Exception e3) {
                                                            e3.printStackTrace();
                                                        }
                                                    }
                                                    if (bufferedReader2 != null) {
                                                        try {
                                                            bufferedReader2.close();
                                                        } catch (Exception e4) {
                                                            e4.printStackTrace();
                                                        }
                                                    }
                                                    if (inputStream2 != null) {
                                                        try {
                                                            inputStream2.close();
                                                        } catch (Exception e5) {
                                                            e5.printStackTrace();
                                                        }
                                                    }
                                                    if (httpsURLConnection2 != null) {
                                                        httpsURLConnection2.disconnect();
                                                    }
                                                } catch (Throwable th) {
                                                    th = th;
                                                    dataOutputStream = dataOutputStream2;
                                                    httpsURLConnection = httpsURLConnection2;
                                                    inputStream = inputStream2;
                                                    if (dataOutputStream != null) {
                                                        try {
                                                            dataOutputStream.close();
                                                        } catch (Exception e6) {
                                                            e6.printStackTrace();
                                                        }
                                                    }
                                                    if (bufferedReader2 != null) {
                                                        try {
                                                            bufferedReader2.close();
                                                        } catch (Exception e7) {
                                                            e7.printStackTrace();
                                                        }
                                                    }
                                                    if (inputStream != null) {
                                                        try {
                                                            inputStream.close();
                                                        } catch (Exception e8) {
                                                            e8.printStackTrace();
                                                        }
                                                    }
                                                    if (httpsURLConnection == null) {
                                                        throw th;
                                                    }
                                                    httpsURLConnection.disconnect();
                                                    throw th;
                                                }
                                            } catch (Throwable th2) {
                                                inputStream = inputStream3;
                                                bufferedReader2 = bufferedReader;
                                                httpsURLConnection = httpsURLConnection3;
                                                th = th2;
                                                if (dataOutputStream != null) {
                                                    dataOutputStream.close();
                                                }
                                                if (bufferedReader2 != null) {
                                                    bufferedReader2.close();
                                                }
                                                if (inputStream != null) {
                                                    inputStream.close();
                                                }
                                                if (httpsURLConnection == null) {
                                                    throw th;
                                                }
                                                httpsURLConnection.disconnect();
                                                throw th;
                                            }
                                        } catch (Throwable th3) {
                                            bufferedReader2 = bufferedReader;
                                            httpsURLConnection = httpsURLConnection3;
                                            th = th3;
                                            if (dataOutputStream != null) {
                                                dataOutputStream.close();
                                            }
                                            if (bufferedReader2 != null) {
                                                bufferedReader2.close();
                                            }
                                            if (inputStream != null) {
                                                inputStream.close();
                                            }
                                            if (httpsURLConnection == null) {
                                                throw th;
                                            }
                                            httpsURLConnection.disconnect();
                                            throw th;
                                        }
                                    } catch (Exception e9) {
                                        e = e9;
                                        bufferedReader = null;
                                        inputStream3 = inputStream;
                                    } catch (Throwable th4) {
                                        httpsURLConnection = httpsURLConnection3;
                                        th = th4;
                                    }
                                } catch (Exception e10) {
                                    e = e10;
                                    bufferedReader = null;
                                }
                            } else {
                                bufferedReader = null;
                            }
                            if (dataOutputStream != null) {
                                try {
                                    dataOutputStream.close();
                                } catch (Exception e11) {
                                    e11.printStackTrace();
                                }
                            }
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Exception e12) {
                                    e12.printStackTrace();
                                }
                            }
                            if (inputStream3 != null) {
                                try {
                                    inputStream3.close();
                                } catch (Exception e13) {
                                    e13.printStackTrace();
                                }
                            }
                            if (httpsURLConnection3 != null) {
                                httpsURLConnection3.disconnect();
                            }
                        } catch (Exception e14) {
                            inputStream2 = null;
                            httpsURLConnection2 = httpsURLConnection3;
                            e = e14;
                            dataOutputStream2 = dataOutputStream;
                        }
                    } catch (Throwable th5) {
                        inputStream = null;
                        httpsURLConnection = httpsURLConnection3;
                        th = th5;
                    }
                } catch (Exception e15) {
                    inputStream2 = null;
                    httpsURLConnection2 = httpsURLConnection3;
                    e = e15;
                    dataOutputStream2 = null;
                } catch (Throwable th6) {
                    dataOutputStream = null;
                    inputStream = null;
                    httpsURLConnection = httpsURLConnection3;
                    th = th6;
                }
            } catch (Exception e16) {
                e = e16;
                dataOutputStream2 = null;
                inputStream2 = null;
                httpsURLConnection2 = null;
            } catch (Throwable th7) {
                th = th7;
                dataOutputStream = null;
                inputStream = null;
                httpsURLConnection = null;
            }
        }
        return this.f352d;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.an$1, reason: invalid class name */
    /* JADX INFO: compiled from: UUIDTracker.java */
    class AnonymousClass1 implements HostnameVerifier {
        AnonymousClass1() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return new BrowserCompatHostnameVerifier().verify("cmnsguider.yunos.com", sSLSession);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m225a(String str, String str2) {
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Exception e) {
            e.printStackTrace();
            return str2;
        }
    }
}
