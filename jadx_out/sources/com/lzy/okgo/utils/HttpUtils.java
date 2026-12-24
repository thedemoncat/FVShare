package com.lzy.okgo.utils;

import android.text.TextUtils;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.FileNameMap;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.List;
import java.util.Map;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: loaded from: classes12.dex */
public class HttpUtils {
    public static String createUrlFromParams(String url, Map<String, List<String>> params) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(url);
            if (url.indexOf(38) > 0 || url.indexOf(63) > 0) {
                sb.append("&");
            } else {
                sb.append("?");
            }
            for (Map.Entry<String, List<String>> urlParams : params.entrySet()) {
                List<String> urlValues = urlParams.getValue();
                for (String value : urlValues) {
                    String urlValue = URLEncoder.encode(value, "UTF-8");
                    sb.append(urlParams.getKey()).append("=").append(urlValue).append("&");
                }
            }
            sb.deleteCharAt(sb.length() - 1);
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            OkLogger.printStackTrace(e);
            return url;
        }
    }

    public static Request.Builder appendHeaders(HttpHeaders headers) {
        Request.Builder requestBuilder = new Request.Builder();
        if (!headers.headersMap.isEmpty()) {
            Headers.Builder headerBuilder = new Headers.Builder();
            try {
                for (Map.Entry<String, String> entry : headers.headersMap.entrySet()) {
                    headerBuilder.add(entry.getKey(), entry.getValue());
                }
            } catch (Exception e) {
                OkLogger.printStackTrace(e);
            }
            requestBuilder.headers(headerBuilder.build());
        }
        return requestBuilder;
    }

    public static RequestBody generateMultipartRequestBody(HttpParams params, boolean isMultipart) {
        if (params.fileParamsMap.isEmpty() && !isMultipart) {
            FormBody.Builder bodyBuilder = new FormBody.Builder();
            for (String key : params.urlParamsMap.keySet()) {
                List<String> urlValues = params.urlParamsMap.get(key);
                for (String value : urlValues) {
                    bodyBuilder.add(key, value);
                }
            }
            return bodyBuilder.build();
        }
        MultipartBody.Builder multipartBodybuilder = new MultipartBody.Builder().setType(MultipartBody.FORM);
        if (!params.urlParamsMap.isEmpty()) {
            for (Map.Entry<String, List<String>> entry : params.urlParamsMap.entrySet()) {
                List<String> urlValues2 = entry.getValue();
                for (String value2 : urlValues2) {
                    multipartBodybuilder.addFormDataPart(entry.getKey(), value2);
                }
            }
        }
        for (Map.Entry<String, List<HttpParams.FileWrapper>> entry2 : params.fileParamsMap.entrySet()) {
            List<HttpParams.FileWrapper> fileValues = entry2.getValue();
            for (HttpParams.FileWrapper fileWrapper : fileValues) {
                RequestBody fileBody = RequestBody.create(fileWrapper.contentType, fileWrapper.file);
                multipartBodybuilder.addFormDataPart(entry2.getKey(), fileWrapper.fileName, fileBody);
            }
        }
        return multipartBodybuilder.build();
    }

    public static String getNetFileName(Response response, String url) {
        String fileName = getHeaderFileName(response);
        if (TextUtils.isEmpty(fileName)) {
            fileName = getUrlFileName(url);
        }
        return TextUtils.isEmpty(fileName) ? "unknownfile_" + System.currentTimeMillis() : fileName;
    }

    private static String getHeaderFileName(Response response) {
        String dispositionHeader = response.header("Content-Disposition");
        if (dispositionHeader != null) {
            String dispositionHeader2 = dispositionHeader.replaceAll("\"", "");
            int indexOf = dispositionHeader2.indexOf("filename=");
            if (indexOf != -1) {
                return dispositionHeader2.substring("filename=".length() + indexOf, dispositionHeader2.length());
            }
            int indexOf2 = dispositionHeader2.indexOf("filename*=");
            if (indexOf2 != -1) {
                String fileName = dispositionHeader2.substring("filename*=".length() + indexOf2, dispositionHeader2.length());
                if (fileName.startsWith("UTF-8''")) {
                    return fileName.substring("UTF-8''".length(), fileName.length());
                }
                return fileName;
            }
        }
        return null;
    }

    private static String getUrlFileName(String url) {
        int endIndex;
        String filename = null;
        String[] strings = url.split("/");
        for (String string : strings) {
            if (string.contains("?") && (endIndex = string.indexOf("?")) != -1) {
                String filename2 = string.substring(0, endIndex);
                return filename2;
            }
        }
        if (strings.length > 0) {
            filename = strings[strings.length - 1];
        }
        return filename;
    }

    public static boolean deleteFile(String path) {
        if (TextUtils.isEmpty(path)) {
            return true;
        }
        File file = new File(path);
        if (!file.exists()) {
            return true;
        }
        if (file.isFile()) {
            boolean delete = file.delete();
            OkLogger.m35e("deleteFile:" + delete + " path:" + path);
            return delete;
        }
        return false;
    }

    public static MediaType guessMimeType(String fileName) {
        FileNameMap fileNameMap = URLConnection.getFileNameMap();
        String contentType = fileNameMap.getContentTypeFor(fileName.replace("#", ""));
        if (contentType == null) {
            contentType = "application/octet-stream";
        }
        return MediaType.parse(contentType);
    }

    public static <T> T checkNotNull(T object, String message) {
        if (object == null) {
            throw new NullPointerException(message);
        }
        return object;
    }

    public static void runOnUiThread(Runnable runnable) {
        OkGo.getInstance().getDelivery().post(runnable);
    }
}
