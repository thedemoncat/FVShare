package org.xutils.common.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.UnsupportedEncodingException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes51.dex */
public final class MD5 {
    private static final char[] hexDigits = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    private MD5() {
    }

    public static String toHexString(byte[] bytes) {
        if (bytes == null) {
            return "";
        }
        StringBuilder hex = new StringBuilder(bytes.length * 2);
        for (byte b : bytes) {
            hex.append(hexDigits[(b >> 4) & 15]);
            hex.append(hexDigits[b & 15]);
        }
        return hex.toString();
    }

    public static String md5(File file) throws Throwable {
        FileInputStream in = null;
        FileChannel ch = null;
        try {
            try {
                MessageDigest messagedigest = MessageDigest.getInstance("MD5");
                FileInputStream in2 = new FileInputStream(file);
                try {
                    ch = in2.getChannel();
                    MappedByteBuffer byteBuffer = ch.map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                    messagedigest.update(byteBuffer);
                    byte[] encodeBytes = messagedigest.digest();
                    IOUtil.closeQuietly(in2);
                    IOUtil.closeQuietly(ch);
                    return toHexString(encodeBytes);
                } catch (NoSuchAlgorithmException e) {
                    neverHappened = e;
                    in = in2;
                    throw new RuntimeException(neverHappened);
                } catch (Throwable th) {
                    th = th;
                    in = in2;
                    IOUtil.closeQuietly(in);
                    IOUtil.closeQuietly(ch);
                    throw th;
                }
            } catch (NoSuchAlgorithmException e2) {
                neverHappened = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static String md5(String string) {
        try {
            byte[] encodeBytes = MessageDigest.getInstance("MD5").digest(string.getBytes("UTF-8"));
            return toHexString(encodeBytes);
        } catch (UnsupportedEncodingException neverHappened) {
            throw new RuntimeException(neverHappened);
        } catch (NoSuchAlgorithmException neverHappened2) {
            throw new RuntimeException(neverHappened2);
        }
    }
}
