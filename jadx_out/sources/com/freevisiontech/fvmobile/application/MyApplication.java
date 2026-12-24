package com.freevisiontech.fvmobile.application;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.model.HttpParams;
import com.vise.log.ViseLog;
import com.vise.log.inner.LogcatTree;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import org.opencv.android.LoadOpenCV;
import org.xutils.C1821x;

/* JADX INFO: loaded from: classes33.dex */
public class MyApplication extends Application {
    public static String CURRENT_PTZ_TYPE = "current_ptz_type";
    private static MyApplication instance;
    public static List<String> test;

    public void initTest() {
        test = new ArrayList();
        for (int i = 1; i < 6; i++) {
            test.add("测试" + i);
        }
    }

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context base) {
        super.attachBaseContext(base);
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        instance = this;
        ViseLog.getLogConfig().configAllowLog(true);
        ViseLog.plant(new LogcatTree());
        ViseBluetooth.getInstance().init(getApplicationContext());
        initOkgo();
        initTest();
        C1821x.Ext.init(this);
        LoadOpenCV.LoadOpenCVLib();
        registerActivityLifecycleCallbacks(new C06831());
        initCanChargeByWireless();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.application.MyApplication$1 */
    class C06831 implements Application.ActivityLifecycleCallbacks {
        C06831() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            activity.getWindow().addFlags(128);
            if (ViseBluetooth.getInstance().isConnected()) {
                BleByteUtil.controlDefaultCamSwitch((byte) 87, 0);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (ViseBluetooth.getInstance().isConnected()) {
                BleByteUtil.controlDefaultCamSwitch((byte) 87, 1);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }
    }

    private void initCanChargeByWireless() {
        boolean isFirstLaunch = ((Boolean) SPUtil.getParam(this, "isFirstLaunch", true)).booleanValue();
        if (isFirstLaunch) {
            ArrayList<String> modelList = new ArrayList<>();
            modelList.add("samsung,SM-G9250");
            modelList.add("samsung,SM-G9600");
            modelList.add("samsung,SM-N9500");
            modelList.add("Sony,H8296");
            modelList.add("Xiaomi,MIX 2S");
            SPUtils.setDataList(this, "ptz_fm300_can_charge_by_wireless_list", modelList);
        }
    }

    private void initOkgo() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.readTimeout(60000L, TimeUnit.MILLISECONDS);
        builder.writeTimeout(60000L, TimeUnit.MILLISECONDS);
        builder.connectTimeout(60000L, TimeUnit.MILLISECONDS);
        HttpHeaders headers = new HttpHeaders();
        headers.put("commonHeaderKey1", "commonHeaderValue1");
        headers.put("commonHeaderKey2", "commonHeaderValue2");
        HttpParams params = new HttpParams();
        params.put("commonParamsKey1", "commonParamsValue1", new boolean[0]);
        params.put("commonParamsKey2", "这里支持中文参数", new boolean[0]);
        OkGo.getInstance().init(this).setOkHttpClient(builder.build()).setCacheMode(CacheMode.NO_CACHE).setCacheTime(-1L).setRetryCount(3).addCommonHeaders(headers).addCommonParams(params);
    }

    public static MyApplication getInstance() {
        return instance;
    }
}
