package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bs */
/* JADX INFO: compiled from: DeflaterHelper.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1532bs {

    /* JADX INFO: renamed from: a */
    public static int f663a;

    /* JADX INFO: renamed from: a */
    public static byte[] m693a(String str, String str2) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m694a(str.getBytes(str2));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m694a(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        Deflater deflater = new Deflater();
        deflater.setInput(bArr);
        deflater.finish();
        byte[] bArr2 = new byte[8192];
        f663a = 0;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            while (!deflater.finished()) {
                try {
                    int iDeflate = deflater.deflate(bArr2);
                    f663a += iDeflate;
                    byteArrayOutputStream.write(bArr2, 0, iDeflate);
                } catch (Throwable th2) {
                    th = th2;
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    throw th;
                }
            }
            deflater.end();
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th3) {
            byteArrayOutputStream = null;
            th = th3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m692a(byte[] bArr, String str) throws DataFormatException, UnsupportedEncodingException {
        byte[] bArrM695b = m695b(bArr);
        if (bArrM695b != null) {
            return new String(bArrM695b, str);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m695b(byte[] bArr) throws DataFormatException, UnsupportedEncodingException {
        int i = 0;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        Inflater inflater = new Inflater();
        inflater.setInput(bArr, 0, bArr.length);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr2 = new byte[1024];
        while (!inflater.needsInput()) {
            int iInflate = inflater.inflate(bArr2);
            byteArrayOutputStream.write(bArr2, i, iInflate);
            i += iInflate;
        }
        inflater.end();
        return byteArrayOutputStream.toByteArray();
    }
}
