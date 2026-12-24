package org.xutils.http.app;

import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.ProtocolException;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.HashSet;
import org.json.JSONException;
import org.xutils.common.Callback;
import org.xutils.common.util.LogUtil;
import org.xutils.http.HttpMethod;
import org.xutils.http.request.UriRequest;
import org.xutils.p011ex.HttpException;

/* JADX INFO: loaded from: classes51.dex */
public class HttpRetryHandler {
    protected static HashSet<Class<?>> blackList = new HashSet<>();
    protected int maxRetryCount = 2;

    static {
        blackList.add(HttpException.class);
        blackList.add(Callback.CancelledException.class);
        blackList.add(MalformedURLException.class);
        blackList.add(URISyntaxException.class);
        blackList.add(NoRouteToHostException.class);
        blackList.add(PortUnreachableException.class);
        blackList.add(ProtocolException.class);
        blackList.add(NullPointerException.class);
        blackList.add(FileNotFoundException.class);
        blackList.add(JSONException.class);
        blackList.add(UnknownHostException.class);
        blackList.add(IllegalArgumentException.class);
    }

    public void setMaxRetryCount(int maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
    }

    public boolean canRetry(UriRequest request, Throwable ex, int count) {
        LogUtil.m1260w(ex.getMessage(), ex);
        if (count > this.maxRetryCount) {
            LogUtil.m1259w(request.toString());
            LogUtil.m1259w("The Max Retry times has been reached!");
            return false;
        }
        if (!HttpMethod.permitsRetry(request.getParams().getMethod())) {
            LogUtil.m1259w(request.toString());
            LogUtil.m1259w("The Request Method can not be retried.");
            return false;
        }
        if (blackList.contains(ex.getClass())) {
            LogUtil.m1259w(request.toString());
            LogUtil.m1259w("The Exception can not be retried.");
            return false;
        }
        return true;
    }
}
