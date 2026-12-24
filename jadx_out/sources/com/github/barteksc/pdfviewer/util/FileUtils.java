package com.github.barteksc.pdfviewer.util;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes14.dex */
public class FileUtils {
    private FileUtils() {
    }

    public static File fileFromAsset(Context context, String assetName) throws Throwable {
        File outFile = new File(context.getCacheDir(), assetName + "-pdfview.pdf");
        if (assetName.contains("/")) {
            outFile.getParentFile().mkdirs();
        }
        copy(context.getAssets().open(assetName), outFile);
        return outFile;
    }

    public static void copy(InputStream inputStream, File output) throws Throwable {
        OutputStream outputStream = null;
        try {
            OutputStream outputStream2 = new FileOutputStream(output);
            try {
                byte[] bytes = new byte[1024];
                while (true) {
                    int read = inputStream.read(bytes);
                    if (read == -1) {
                        break;
                    } else {
                        outputStream2.write(bytes, 0, read);
                    }
                }
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } finally {
                        if (outputStream2 != null) {
                            outputStream2.close();
                        }
                    }
                }
            } catch (Throwable th) {
                th = th;
                outputStream = outputStream2;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } finally {
                        if (outputStream != null) {
                            outputStream.close();
                        }
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
