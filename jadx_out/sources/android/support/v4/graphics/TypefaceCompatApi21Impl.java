package android.support.v4.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.support.annotation.NonNull;
import android.support.annotation.RequiresApi;
import android.support.annotation.RestrictTo;
import android.support.v4.provider.FontsContractCompat;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes36.dex */
@RequiresApi(21)
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
class TypefaceCompatApi21Impl extends TypefaceCompatBaseImpl {
    private static final String TAG = "TypefaceCompatApi21Impl";

    TypefaceCompatApi21Impl() {
    }

    private File getFile(ParcelFileDescriptor fd) {
        try {
            String path = Os.readlink("/proc/self/fd/" + fd.getFd());
            if (OsConstants.S_ISREG(Os.stat(path).st_mode)) {
                return new File(path);
            }
            return null;
        } catch (ErrnoException e) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x009a A[Catch: IOException -> 0x0048, TRY_LEAVE, TryCatch #4 {IOException -> 0x0048, blocks: (B:7:0x000e, B:58:0x0085, B:62:0x0090, B:61:0x008b, B:21:0x003f, B:43:0x0065, B:24:0x0044, B:37:0x005a, B:65:0x009a, B:64:0x0096, B:38:0x005d), top: B:74:0x000e, inners: #1, #6, #7 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:? A[Catch: IOException -> 0x0048, SYNTHETIC, TRY_ENTER, TRY_LEAVE, TryCatch #4 {IOException -> 0x0048, blocks: (B:7:0x000e, B:58:0x0085, B:62:0x0090, B:61:0x008b, B:21:0x003f, B:43:0x0065, B:24:0x0044, B:37:0x005a, B:65:0x009a, B:64:0x0096, B:38:0x005d), top: B:74:0x000e, inners: #1, #6, #7 }] */
    @Override // android.support.v4.graphics.TypefaceCompatBaseImpl, android.support.v4.graphics.TypefaceCompat.TypefaceCompatImpl
    public Typeface createFromFontInfo(Context context, CancellationSignal cancellationSignal, @NonNull FontsContractCompat.FontInfo[] fonts, int style) throws Throwable {
        Throwable th;
        Throwable th2;
        if (fonts.length < 1) {
            return null;
        }
        FontsContractCompat.FontInfo bestFont = findBestInfo(fonts, style);
        ContentResolver resolver = context.getContentResolver();
        try {
            ParcelFileDescriptor pfd = resolver.openFileDescriptor(bestFont.getUri(), "r", cancellationSignal);
            Throwable th3 = null;
            try {
                try {
                    File file = getFile(pfd);
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        if (pfd == null) {
                            return typefaceCreateFromFile;
                        }
                        if (0 == 0) {
                            pfd.close();
                            return typefaceCreateFromFile;
                        }
                        try {
                            pfd.close();
                            return typefaceCreateFromFile;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            return typefaceCreateFromFile;
                        }
                    }
                    FileInputStream fis = new FileInputStream(pfd.getFileDescriptor());
                    Throwable th5 = null;
                    try {
                        Typeface typefaceCreateFromInputStream = super.createFromInputStream(context, fis);
                        if (fis != null) {
                            if (0 != 0) {
                                try {
                                    fis.close();
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                }
                            } else {
                                fis.close();
                            }
                        }
                        if (pfd == null) {
                            return typefaceCreateFromInputStream;
                        }
                        if (0 == 0) {
                            pfd.close();
                            return typefaceCreateFromInputStream;
                        }
                        try {
                            pfd.close();
                            return typefaceCreateFromInputStream;
                        } catch (Throwable th7) {
                            th3.addSuppressed(th7);
                            return typefaceCreateFromInputStream;
                        }
                    } catch (Throwable th8) {
                        if (fis != null) {
                            if (0 != 0) {
                                try {
                                    fis.close();
                                } catch (Throwable th9) {
                                    th5.addSuppressed(th9);
                                }
                            } else {
                                fis.close();
                            }
                        }
                        throw th8;
                    }
                } catch (Throwable th10) {
                    th2 = th10;
                    th = null;
                    if (pfd != null) {
                        throw th2;
                    }
                    if (th == null) {
                        pfd.close();
                        throw th2;
                    }
                    try {
                        pfd.close();
                        throw th2;
                    } catch (Throwable th11) {
                        th.addSuppressed(th11);
                        throw th2;
                    }
                }
            } catch (Throwable th12) {
                try {
                    throw th12;
                } catch (Throwable th13) {
                    th = th12;
                    th2 = th13;
                    if (pfd != null) {
                        throw th2;
                    }
                    if (th == null) {
                        pfd.close();
                        throw th2;
                    }
                    pfd.close();
                    throw th2;
                }
            }
        } catch (IOException e) {
            return null;
        }
        return null;
    }
}
