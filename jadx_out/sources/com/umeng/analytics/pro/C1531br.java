package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.analytics.C1480a;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.umeng.analytics.pro.br */
/* JADX INFO: compiled from: DataHelper.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1531br {

    /* JADX INFO: renamed from: a */
    private static final byte[] f662a = {10, 1, 11, 5, 4, 15, 7, 9, 23, 3, 1, 6, 8, 12, 13, 91};

    /* JADX INFO: renamed from: a */
    public static byte[] m685a(String str) {
        byte[] bArr = null;
        if (str != null) {
            int length = str.length();
            if (length % 2 == 0) {
                bArr = new byte[length / 2];
                for (int i = 0; i < length; i += 2) {
                    bArr[i / 2] = (byte) Integer.valueOf(str.substring(i, i + 2), 16).intValue();
                }
            }
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m684a(Context context, byte[] bArr) {
        long length = bArr.length;
        if (length <= C1480a.f201y) {
            return false;
        }
        C1541ca.m803a(context).m820g();
        C1596m.m1083a(context).m1108a(length, System.currentTimeMillis(), "__data_size_of");
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static String m683a(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(String.format("%02X", Byte.valueOf(b)));
        }
        return stringBuffer.toString().toLowerCase(Locale.US);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m688b(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.reset();
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m686a(byte[] bArr, byte[] bArr2) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(1, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(f662a));
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m689b(byte[] bArr, byte[] bArr2) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
        cipher.init(2, new SecretKeySpec(bArr2, "AES"), new IvParameterSpec(f662a));
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static int m681a(int i, String str) throws Throwable {
        int i2 = 0;
        if (new Random().nextFloat() < 0.001d) {
            if (str == null) {
                C1536bw.m768c("--->", "null signature..");
            }
            try {
                i2 = Integer.parseInt(str.substring(9, 11), 16);
            } catch (Exception e) {
            }
            return (i2 | 128) * 1000;
        }
        int iNextInt = new Random().nextInt(i);
        if (iNextInt <= 255000 && iNextInt >= 128000) {
            return 127000;
        }
        return iNextInt;
    }

    /* JADX INFO: renamed from: a */
    public static String m682a(Throwable th) {
        String string = null;
        if (th == null) {
            return null;
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            th.printStackTrace(printWriter);
            for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                cause.printStackTrace(printWriter);
            }
            string = stringWriter.toString();
            printWriter.close();
            stringWriter.close();
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            return string;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m687b(String str) {
        return "http://" + str + ".umeng.com/app_logs";
    }

    /* JADX INFO: renamed from: c */
    public static String m690c(String str) {
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            messageDigest.update(bytes);
            return m691c(messageDigest.digest());
        } catch (Exception e) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    static String m691c(byte[] bArr) {
        String str = "";
        int i = 0;
        while (i < bArr.length) {
            String hexString = Integer.toHexString(bArr[i] & 255);
            if (hexString.length() == 1) {
                str = str + "0";
            }
            i++;
            str = str + hexString;
        }
        return str;
    }
}
