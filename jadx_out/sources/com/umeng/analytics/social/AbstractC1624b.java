package com.umeng.analytics.social;

import android.os.Build;
import android.text.TextUtils;
import com.umeng.analytics.pro.C1536bw;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Random;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;

/* JADX INFO: renamed from: com.umeng.analytics.social.b */
/* JADX INFO: compiled from: UMNetwork.java */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC1624b {
    /* JADX INFO: renamed from: a */
    protected static String m1205a(String str) throws Throwable {
        HttpURLConnection httpURLConnection;
        String str2;
        InputStream inflaterInputStream;
        HttpURLConnection httpURLConnection2 = null;
        int iNextInt = new Random().nextInt(1000);
        try {
            String property = System.getProperty("line.separator");
            if (str.length() <= 1) {
                C1536bw.m777e(iNextInt + ":  Invalid baseUrl.");
                if (0 != 0) {
                    httpURLConnection2.disconnect();
                }
                str2 = null;
            } else {
                httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                try {
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(20000);
                    httpURLConnection.setRequestMethod("GET");
                    if (Integer.parseInt(Build.VERSION.SDK) < 8) {
                        System.setProperty("http.keepAlive", "false");
                    }
                    C1536bw.m765c(iNextInt + ": GET_URL: " + str);
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        String headerField = httpURLConnection.getHeaderField("Content-Encoding");
                        if (!TextUtils.isEmpty(headerField) && headerField.equalsIgnoreCase("gzip")) {
                            C1536bw.m765c(iNextInt + "  Use GZIPInputStream get data....");
                            inflaterInputStream = new GZIPInputStream(inputStream);
                        } else if (TextUtils.isEmpty(headerField) || !headerField.equalsIgnoreCase("deflate")) {
                            inflaterInputStream = inputStream;
                        } else {
                            C1536bw.m765c(iNextInt + "  Use InflaterInputStream get data....");
                            inflaterInputStream = new InflaterInputStream(inputStream);
                        }
                        String strM1204a = m1204a(inflaterInputStream);
                        C1536bw.m765c(iNextInt + ":  response: " + property + strM1204a);
                        if (strM1204a == null) {
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            str2 = null;
                        } else {
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            str2 = strM1204a;
                        }
                    } else {
                        C1536bw.m765c(iNextInt + ":  Failed to get message." + str);
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        str2 = null;
                    }
                } catch (Exception e) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                } catch (Throwable th) {
                    httpURLConnection2 = httpURLConnection;
                    th = th;
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    throw th;
                }
            }
            return str2;
        } catch (Exception e2) {
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m1204a(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 8192);
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line + "\n");
                } else {
                    try {
                        inputStream.close();
                        return sb.toString();
                    } catch (IOException e) {
                        return null;
                    }
                }
            } catch (IOException e2) {
                try {
                    inputStream.close();
                    return null;
                } catch (IOException e3) {
                    return null;
                }
            } catch (Throwable th) {
                try {
                    inputStream.close();
                    throw th;
                } catch (IOException e4) {
                    return null;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    protected static String m1206a(String str, String str2) throws Throwable {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        int iNextInt = new Random().nextInt(1000);
        try {
            String property = System.getProperty("line.separator");
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setReadTimeout(20000);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setDoInput(true);
                httpURLConnection.setUseCaches(false);
                httpURLConnection.setRequestMethod("POST");
                C1536bw.m765c(iNextInt + ": POST_URL: " + str);
                if (Integer.parseInt(Build.VERSION.SDK) < 8) {
                    System.setProperty("http.keepAlive", "false");
                }
                if (!TextUtils.isEmpty(str2)) {
                    C1536bw.m765c(iNextInt + ": POST_BODY: " + str2);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("data=" + str2);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    outputStream.write(URLEncoder.encode(arrayList.toString()).getBytes());
                    outputStream.flush();
                    outputStream.close();
                }
                if (httpURLConnection.getResponseCode() != 200) {
                    C1536bw.m777e(iNextInt + ":  Failed to send message." + str);
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                String headerField = httpURLConnection.getHeaderField("Content-Encoding");
                String strM1204a = m1204a((TextUtils.isEmpty(headerField) || !headerField.equalsIgnoreCase("gzip")) ? inputStream : new InflaterInputStream(inputStream));
                C1536bw.m765c(iNextInt + ":  response: " + property + strM1204a);
                if (strM1204a == null) {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return strM1204a;
            } catch (Exception e) {
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                return null;
            } catch (Throwable th) {
                httpURLConnection2 = httpURLConnection;
                th = th;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        } catch (Exception e2) {
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
