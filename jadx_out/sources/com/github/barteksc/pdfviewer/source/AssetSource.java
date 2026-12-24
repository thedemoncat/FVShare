package com.github.barteksc.pdfviewer.source;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.github.barteksc.pdfviewer.util.FileUtils;
import com.shockwave.pdfium.PdfDocument;
import com.shockwave.pdfium.PdfiumCore;
import java.io.File;

/* JADX INFO: loaded from: classes14.dex */
public class AssetSource implements DocumentSource {
    private final String assetName;

    public AssetSource(String assetName) {
        this.assetName = assetName;
    }

    @Override // com.github.barteksc.pdfviewer.source.DocumentSource
    public PdfDocument createDocument(Context context, PdfiumCore core, String password) throws Throwable {
        File f = FileUtils.fileFromAsset(context, this.assetName);
        ParcelFileDescriptor pfd = ParcelFileDescriptor.open(f, 268435456);
        return core.newDocument(pfd, password);
    }
}
