package pl.droidsonroids.gif;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes27.dex */
class ReLinker {
    private static final int COPY_BUFFER_SIZE = 8192;
    private static final String LIB_DIR = "lib";
    private static final String MAPPED_BASE_LIB_NAME = System.mapLibraryName("pl_droidsonroids_gif");
    private static final int MAX_TRIES = 5;

    private ReLinker() {
    }

    @SuppressLint({"UnsafeDynamicallyLoadedCode"})
    static void loadLibrary(Context context) {
        synchronized (ReLinker.class) {
            File workaroundFile = unpackLibrary(context);
            System.load(workaroundFile.getAbsolutePath());
        }
    }

    private static File unpackLibrary(Context context) {
        InputStream inputStream;
        FileOutputStream fileOut;
        String outputFileName = MAPPED_BASE_LIB_NAME + "1.2.5-SNAPSHOT";
        File outputFile = new File(context.getDir("lib", 0), outputFileName);
        if (outputFile.isFile()) {
            return outputFile;
        }
        File cachedLibraryFile = new File(context.getCacheDir(), outputFileName);
        if (cachedLibraryFile.isFile()) {
            return cachedLibraryFile;
        }
        String mappedSurfaceLibraryName = System.mapLibraryName("pl_droidsonroids_gif_surface");
        FilenameFilter filter = new C18321(mappedSurfaceLibraryName);
        clearOldLibraryFiles(outputFile, filter);
        clearOldLibraryFiles(cachedLibraryFile, filter);
        ApplicationInfo appInfo = context.getApplicationInfo();
        File apkFile = new File(appInfo.sourceDir);
        ZipFile zipFile = null;
        try {
            ZipFile zipFile2 = openZipFile(apkFile);
            int tries = 0;
            while (true) {
                int tries2 = tries + 1;
                if (tries >= 5) {
                    break;
                }
                ZipEntry libraryEntry = findLibraryEntry(zipFile2);
                if (libraryEntry == null) {
                    throw new IllegalStateException("Library " + MAPPED_BASE_LIB_NAME + " for supported ABIs not found in APK file");
                }
                inputStream = null;
                fileOut = null;
                try {
                    inputStream = zipFile2.getInputStream(libraryEntry);
                    FileOutputStream fileOut2 = new FileOutputStream(outputFile);
                    try {
                        copy(inputStream, fileOut2);
                        closeSilently(inputStream);
                        closeSilently(fileOut2);
                        setFilePermissions(outputFile);
                        break;
                    } catch (IOException e) {
                        fileOut = fileOut2;
                        if (tries2 > 2) {
                            outputFile = cachedLibraryFile;
                        }
                        closeSilently(inputStream);
                        closeSilently(fileOut);
                        tries = tries2;
                    } catch (Throwable th) {
                        th = th;
                        fileOut = fileOut2;
                        closeSilently(inputStream);
                        closeSilently(fileOut);
                        throw th;
                    }
                } catch (IOException e2) {
                } catch (Throwable th2) {
                    th = th2;
                }
                closeSilently(inputStream);
                closeSilently(fileOut);
                tries = tries2;
            }
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException e3) {
                }
            }
            return outputFile;
        } catch (Throwable th3) {
            if (0 != 0) {
                try {
                    zipFile.close();
                } catch (IOException e4) {
                }
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: pl.droidsonroids.gif.ReLinker$1 */
    static class C18321 implements FilenameFilter {
        final /* synthetic */ String val$mappedSurfaceLibraryName;

        C18321(String str) {
            this.val$mappedSurfaceLibraryName = str;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File dir, String filename) {
            return filename.startsWith(ReLinker.MAPPED_BASE_LIB_NAME) || filename.startsWith(this.val$mappedSurfaceLibraryName);
        }
    }

    private static ZipEntry findLibraryEntry(ZipFile zipFile) {
        for (String abi : getSupportedABIs()) {
            ZipEntry libraryEntry = getEntry(zipFile, abi);
            if (libraryEntry != null) {
                return libraryEntry;
            }
        }
        return null;
    }

    private static String[] getSupportedABIs() {
        return Build.VERSION.SDK_INT >= 21 ? Build.SUPPORTED_ABIS : new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }

    private static ZipEntry getEntry(ZipFile zipFile, String abi) {
        return zipFile.getEntry("lib/" + abi + "/" + MAPPED_BASE_LIB_NAME);
    }

    private static ZipFile openZipFile(File apkFile) {
        int tries = 0;
        ZipFile zipFile = null;
        while (true) {
            int tries2 = tries;
            tries = tries2 + 1;
            if (tries2 >= 5) {
                break;
            }
            try {
                ZipFile zipFile2 = new ZipFile(apkFile, 1);
                zipFile = zipFile2;
                break;
            } catch (IOException e) {
            }
        }
        if (zipFile == null) {
            throw new IllegalStateException("Could not open APK file: " + apkFile.getAbsolutePath());
        }
        return zipFile;
    }

    private static void clearOldLibraryFiles(File outputFile, FilenameFilter filter) {
        File[] fileList = outputFile.getParentFile().listFiles(filter);
        if (fileList != null) {
            for (File file : fileList) {
                file.delete();
            }
        }
    }

    @SuppressLint({"SetWorldReadable"})
    private static void setFilePermissions(File outputFile) {
        outputFile.setReadable(true, false);
        outputFile.setExecutable(true, false);
        outputFile.setWritable(true);
    }

    private static void copy(InputStream in, OutputStream out) throws IOException {
        byte[] buf = new byte[8192];
        while (true) {
            int bytesRead = in.read(buf);
            if (bytesRead != -1) {
                out.write(buf, 0, bytesRead);
            } else {
                return;
            }
        }
    }

    private static void closeSilently(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
            }
        }
    }
}
