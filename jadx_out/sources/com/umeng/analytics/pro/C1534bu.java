package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.StringWriter;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bu */
/* JADX INFO: compiled from: HelperUtils.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1534bu {

    /* JADX INFO: renamed from: a */
    public static final String f670a = System.getProperty("line.separator");

    /* JADX INFO: renamed from: b */
    private static final String f671b = "helper";

    /* JADX INFO: renamed from: a */
    public static String m744a(String str, int i) throws Throwable {
        String str2 = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                String strSubstring = str.substring(0, str.length() < i ? str.length() : i);
                try {
                    int i2 = i;
                    int length = strSubstring.getBytes("UTF-8").length;
                    str2 = strSubstring;
                    while (length > i) {
                        i2--;
                        strSubstring = str.substring(0, i2 > str.length() ? str.length() : i2);
                        str2 = strSubstring;
                        length = strSubstring.getBytes("UTF-8").length;
                    }
                } catch (Exception e) {
                    str2 = strSubstring;
                    e = e;
                    C1536bw.m781e(e);
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public static String m743a(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                stringBuffer.append(String.format("%02X", Byte.valueOf(b)));
            }
            return stringBuffer.toString();
        } catch (Exception e) {
            return str.replaceAll("[^[a-z][A-Z][0-9][.][_]]", "");
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m749b(String str) throws Throwable {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b : bArrDigest) {
                stringBuffer.append(Integer.toHexString(b & 255));
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e) {
            C1536bw.m766c("helper", "getMD5 error", e);
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m741a(File file) {
        byte[] bArr = new byte[1024];
        try {
            if (!file.isFile()) {
                return "";
            }
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int i = fileInputStream.read(bArr, 0, 1024);
                if (i != -1) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    return String.format("%1$032x", new BigInteger(1, messageDigest.digest()));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m742a(InputStream inputStream) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
        char[] cArr = new char[1024];
        StringWriter stringWriter = new StringWriter();
        while (true) {
            int i = inputStreamReader.read(cArr);
            if (-1 != i) {
                stringWriter.write(cArr, 0, i);
            } else {
                return stringWriter.toString();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m750b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 != i) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m746a(File file, byte[] bArr) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.flush();
        } finally {
            m747a(fileOutputStream);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m745a(File file, String str) throws IOException {
        m746a(file, str.getBytes());
    }

    /* JADX INFO: renamed from: b */
    public static String m748b(File file) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        FileInputStream fileInputStream2;
        try {
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    byte[] bArr = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr);
                    String str = new String(bArr);
                    m751c(fileInputStream);
                    return str;
                } catch (Throwable th2) {
                    fileInputStream2 = fileInputStream;
                }
            } else {
                m751c(null);
                return null;
            }
        } catch (Throwable th3) {
            fileInputStream = null;
            th = th3;
        }
        m751c(fileInputStream2);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static void m751c(InputStream inputStream) {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception e) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m747a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception e) {
            }
        }
    }
}
