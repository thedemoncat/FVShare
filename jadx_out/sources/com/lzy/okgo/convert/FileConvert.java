package com.lzy.okgo.convert;

import android.os.Environment;
import android.text.TextUtils;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.utils.HttpUtils;
import com.lzy.okgo.utils.IOUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* JADX INFO: loaded from: classes12.dex */
public class FileConvert implements Converter<File> {
    public static final String DM_TARGET_FOLDER = File.separator + "download" + File.separator;
    private Callback<File> callback;
    private String fileName;
    private String folder;

    public FileConvert() {
        this(null);
    }

    public FileConvert(String fileName) {
        this(Environment.getExternalStorageDirectory() + DM_TARGET_FOLDER, fileName);
    }

    public FileConvert(String folder, String fileName) {
        this.folder = folder;
        this.fileName = fileName;
    }

    public void setCallback(Callback<File> callback) {
        this.callback = callback;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.lzy.okgo.convert.Converter
    public File convertResponse(Response response) throws Throwable {
        String url = response.request().url().toString();
        if (TextUtils.isEmpty(this.folder)) {
            this.folder = Environment.getExternalStorageDirectory() + DM_TARGET_FOLDER;
        }
        if (TextUtils.isEmpty(this.fileName)) {
            this.fileName = HttpUtils.getNetFileName(response, url);
        }
        File dir = new File(this.folder);
        IOUtils.createFolder(dir);
        File file = new File(dir, this.fileName);
        IOUtils.delFileOrFolder(file);
        InputStream bodyStream = null;
        byte[] buffer = new byte[8192];
        FileOutputStream fileOutputStream = null;
        try {
            ResponseBody body = response.body();
            if (body == null) {
                IOUtils.closeQuietly(null);
                IOUtils.closeQuietly(null);
                return null;
            }
            bodyStream = body.byteStream();
            Progress progress = new Progress();
            progress.totalSize = body.contentLength();
            progress.fileName = this.fileName;
            progress.filePath = file.getAbsolutePath();
            progress.status = 2;
            progress.url = url;
            progress.tag = url;
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            while (true) {
                try {
                    int len = bodyStream.read(buffer);
                    if (len == -1) {
                        fileOutputStream2.flush();
                        IOUtils.closeQuietly(bodyStream);
                        IOUtils.closeQuietly(fileOutputStream2);
                        return file;
                    }
                    fileOutputStream2.write(buffer, 0, len);
                    if (this.callback != null) {
                        Progress.changeProgress(progress, len, new C13941());
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        IOUtils.closeQuietly(bodyStream);
        IOUtils.closeQuietly(fileOutputStream);
        throw th;
    }

    /* JADX INFO: renamed from: com.lzy.okgo.convert.FileConvert$1 */
    class C13941 implements Progress.Action {
        C13941() {
        }

        @Override // com.lzy.okgo.model.Progress.Action
        public void call(Progress progress) {
            FileConvert.this.onProgress(progress);
        }
    }

    /* JADX INFO: renamed from: com.lzy.okgo.convert.FileConvert$2 */
    class RunnableC13952 implements Runnable {
        final /* synthetic */ Progress val$progress;

        RunnableC13952(Progress progress) {
            this.val$progress = progress;
        }

        @Override // java.lang.Runnable
        public void run() {
            FileConvert.this.callback.downloadProgress(this.val$progress);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onProgress(Progress progress) {
        HttpUtils.runOnUiThread(new RunnableC13952(progress));
    }
}
