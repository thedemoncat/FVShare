package com.lzy.okgo.request;

import android.text.TextUtils;
import com.lzy.okgo.model.HttpParams;
import com.lzy.okgo.request.BodyRequest;
import com.lzy.okgo.utils.HttpUtils;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes12.dex */
public abstract class BodyRequest<T, R extends BodyRequest> extends Request<T, R> implements HasBody<R> {
    private static final long serialVersionUID = -6459175248476927501L;

    /* JADX INFO: renamed from: bs */
    protected byte[] f151bs;
    protected String content;
    protected transient File file;
    protected boolean isMultipart;
    protected boolean isSpliceUrl;
    protected transient MediaType mediaType;
    protected RequestBody requestBody;

    @Override // com.lzy.okgo.request.HasBody
    public /* bridge */ /* synthetic */ Object addFileParams(String str, List list) {
        return addFileParams(str, (List<File>) list);
    }

    @Override // com.lzy.okgo.request.HasBody
    public /* bridge */ /* synthetic */ Object addFileWrapperParams(String str, List list) {
        return addFileWrapperParams(str, (List<HttpParams.FileWrapper>) list);
    }

    public BodyRequest(String url) {
        super(url);
        this.isMultipart = false;
        this.isSpliceUrl = false;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R isMultipart(boolean isMultipart) {
        this.isMultipart = isMultipart;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R isSpliceUrl(boolean isSpliceUrl) {
        this.isSpliceUrl = isSpliceUrl;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R params(String key, File file) {
        this.params.put(key, file);
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R addFileParams(String key, List<File> files) {
        this.params.putFileParams(key, files);
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R addFileWrapperParams(String key, List<HttpParams.FileWrapper> fileWrappers) {
        this.params.putFileWrapperParams(key, fileWrappers);
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R params(String key, File file, String fileName) {
        this.params.put(key, file, fileName);
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R params(String key, File file, String fileName, MediaType contentType) {
        this.params.put(key, file, fileName, contentType);
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upRequestBody(RequestBody requestBody) {
        this.requestBody = requestBody;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upString(String string) {
        this.content = string;
        this.mediaType = HttpParams.MEDIA_TYPE_PLAIN;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upString(String string, MediaType mediaType) {
        this.content = string;
        this.mediaType = mediaType;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upJson(String json) {
        this.content = json;
        this.mediaType = HttpParams.MEDIA_TYPE_JSON;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upJson(JSONObject jsonObject) {
        this.content = jsonObject.toString();
        this.mediaType = HttpParams.MEDIA_TYPE_JSON;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upJson(JSONArray jsonArray) {
        this.content = jsonArray.toString();
        this.mediaType = HttpParams.MEDIA_TYPE_JSON;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upBytes(byte[] bs) {
        this.f151bs = bs;
        this.mediaType = HttpParams.MEDIA_TYPE_STREAM;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upBytes(byte[] bs, MediaType mediaType) {
        this.f151bs = bs;
        this.mediaType = mediaType;
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upFile(File file) {
        this.file = file;
        this.mediaType = HttpUtils.guessMimeType(file.getName());
        return this;
    }

    @Override // com.lzy.okgo.request.HasBody
    public R upFile(File file, MediaType mediaType) {
        this.file = file;
        this.mediaType = mediaType;
        return this;
    }

    @Override // com.lzy.okgo.request.Request
    public RequestBody generateRequestBody() {
        if (this.requestBody != null) {
            return this.requestBody;
        }
        if (this.content != null && this.mediaType != null) {
            return RequestBody.create(this.mediaType, this.content);
        }
        if (this.f151bs == null || this.mediaType == null) {
            return (this.file == null || this.mediaType == null) ? HttpUtils.generateMultipartRequestBody(this.params, this.isMultipart) : RequestBody.create(this.mediaType, this.file);
        }
        return RequestBody.create(this.mediaType, this.f151bs);
    }

    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
        out.writeObject(this.mediaType == null ? "" : this.mediaType.toString());
    }

    private void readObject(ObjectInputStream in) throws ClassNotFoundException, IOException {
        in.defaultReadObject();
        String mediaTypeString = (String) in.readObject();
        if (!TextUtils.isEmpty(mediaTypeString)) {
            this.mediaType = MediaType.parse(mediaTypeString);
        }
    }
}
