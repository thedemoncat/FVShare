package com.freevisiontech.fvmobile.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Process;
import android.support.v4.content.FileProvider;
import android.util.Log;
import android.widget.Toast;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.bean.FVUpgradeBean;
import com.freevisiontech.fvmobile.bean.network.WirelessModelList;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.FileCallback;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.lzy.okgo.request.Request;
import com.vise.log.ViseLog;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes33.dex */
public class BleUpgradeUtil {
    public static final String APKNAME = "fvMobile.apk";
    public static final String CAN_CHARGE_BY_WIRELESS_LIST_URL = "http://app.freevisiontech.com:8080/oss/chargeVersion/ChargeQueryListForApp.jspx";
    public static final String GMUNAME = "gmu.bin";
    public static final String IMUNAME = "imu.bin";
    public static final int TYPE_GMU = 1;
    public static final int TYPE_IMU = 2;
    private static BleUpgradeUtil bleUpgradeUtil;
    public String apk_releasenotes;
    private FVUpgradeBean fvUpgradeBean;
    public int gmu_crc32;
    public int gmu_isforce;
    public String gmu_releasenotes;
    public String gmu_verifycode;
    public String gmu_version;
    public int imu_crc32;
    public int imu_isforce;
    public String imu_releasenotes;
    public String imu_verifycode;
    public String imu_version;
    private Context mContext;
    private DownloadListener mDownloadListener;
    private AppVersionUpgradeListener mListener;
    private String ptzType;

    public interface AppVersionUpgradeListener {
        void isAppNeedDownload(boolean z);

        void isGmuNeedDownoad(boolean z);

        void isImuNeedDownoad(boolean z);
    }

    public interface DownloadListener {
        void onError(String str);

        void onFinish();

        void onProgress(Progress progress);

        void onStart();

        void onSuccess();
    }

    public static BleUpgradeUtil getInstance() {
        if (bleUpgradeUtil == null) {
            synchronized (BleUpgradeUtil.class) {
                if (bleUpgradeUtil == null) {
                    bleUpgradeUtil = new BleUpgradeUtil();
                }
            }
        }
        return bleUpgradeUtil;
    }

    public void init(Context context) {
        this.mContext = context;
    }

    public FVUpgradeBean getUpgradeBean() {
        return this.fvUpgradeBean;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void requestAppInfo(AppVersionUpgradeListener listener) {
        this.mListener = listener;
        this.ptzType = MyApplication.CURRENT_PTZ_TYPE;
        String appInfoUrl = "http://app.freevisiontech.com:8080/oss/software/SoftwareInfosQueryJsonForDB.jspx?type=android_mobile";
        if (this.ptzType.equals("VILTA_MOBILE_FM300")) {
            appInfoUrl = "http://app.freevisiontech.com:8080/oss/software/SoftwareInfosQueryJsonForDB.jspx?type=android_mobile_300";
        } else if (this.ptzType.equals("VILTA_MOBILE_FM210")) {
            appInfoUrl = "http://app.freevisiontech.com:8080/oss/software/SoftwareInfosQueryJsonForDB.jspx?type=android_mobile_210";
        }
        OkHttpClient okHttpClient = new OkHttpClient().newBuilder().readTimeout(1000L, TimeUnit.MILLISECONDS).writeTimeout(1000L, TimeUnit.MILLISECONDS).connectTimeout(1000L, TimeUnit.MILLISECONDS).build();
        ((PostRequest) ((PostRequest) OkGo.post(appInfoUrl).tag(this)).client(okHttpClient)).execute(new C09101());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.BleUpgradeUtil$1 */
    class C09101 extends StringCallback {
        C09101() {
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            if (response == null) {
                if (BleUpgradeUtil.this.mListener != null) {
                    BleUpgradeUtil.this.mListener.isAppNeedDownload(false);
                    BleUpgradeUtil.this.mListener.isGmuNeedDownoad(false);
                    BleUpgradeUtil.this.mListener.isImuNeedDownoad(false);
                    return;
                }
                return;
            }
            ViseLog.m1222e("服务器返回成功");
            Gson gson = new Gson();
            ViseLog.m1222e("response.body(): " + response.body());
            BleUpgradeUtil.this.fvUpgradeBean = (FVUpgradeBean) gson.fromJson(response.body(), FVUpgradeBean.class);
            ViseLog.m1222e("fvUpgradeBean: " + BleUpgradeUtil.this.fvUpgradeBean);
            Log.i("Kbein", "onSuccess: ---> fvUpgradeBean");
            if (BleUpgradeUtil.this.fvUpgradeBean == null) {
                if (BleUpgradeUtil.this.mListener != null) {
                    BleUpgradeUtil.this.mListener.isAppNeedDownload(false);
                    BleUpgradeUtil.this.mListener.isGmuNeedDownoad(false);
                    BleUpgradeUtil.this.mListener.isImuNeedDownoad(false);
                    return;
                }
                return;
            }
            ViseLog.m1222e("fvUpgradeBean.getTotal() > 0 :" + (BleUpgradeUtil.this.fvUpgradeBean.getTotal() > 0));
            if (BleUpgradeUtil.this.fvUpgradeBean.getTotal() <= 0) {
                if (BleUpgradeUtil.this.mListener != null) {
                    BleUpgradeUtil.this.mListener.isAppNeedDownload(false);
                    BleUpgradeUtil.this.mListener.isGmuNeedDownoad(false);
                    BleUpgradeUtil.this.mListener.isImuNeedDownoad(false);
                    return;
                }
                return;
            }
            for (int i = 0; i < BleUpgradeUtil.this.fvUpgradeBean.getRows().size(); i++) {
                if (BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApptype().equals("android_mobile")) {
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, "apkPath", BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApppath());
                    BleUpgradeUtil.this.apk_releasenotes = BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getReleasenotes();
                    String appver = BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getAppver();
                    String apkVersion = BleUpgradeUtil.getAppVersionName(BleUpgradeUtil.this.mContext);
                    Log.i("Kbein", "onSuccess: ------- " + appver + "<----->" + apkVersion);
                    if (!CameraUtils.getApkIsFromNormal()) {
                        if (BleUpgradeUtil.this.mListener != null) {
                            BleUpgradeUtil.this.mListener.isAppNeedDownload(false);
                        }
                    } else if (SPUtil.isEmpty(apkVersion)) {
                        if (BleUpgradeUtil.this.mListener != null) {
                            BleUpgradeUtil.this.mListener.isAppNeedDownload(false);
                        }
                    } else if (appver.compareTo(apkVersion) > 0) {
                        if (BleUpgradeUtil.this.mListener != null) {
                            BleUpgradeUtil.this.mListener.isAppNeedDownload(true);
                        }
                    } else if (BleUpgradeUtil.this.mListener != null) {
                        BleUpgradeUtil.this.mListener.isAppNeedDownload(false);
                    }
                } else if (BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApptype().equals("gmu_mobile") || BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApptype().equals("gmu_fm300") || BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApptype().equals("gmu_fm210")) {
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "gmuPath", BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApppath());
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "gmuIsforce", BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getIsforce());
                    BleUpgradeUtil.this.gmu_releasenotes = BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getReleasenotes();
                    BleUpgradeUtil.this.gmu_version = BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getAppver();
                    BleUpgradeUtil.this.gmu_verifycode = BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getVerifycode();
                    String gmuVersion = SPUtil.getParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "gmuVersion", "").toString();
                    ViseLog.m1222e("gmuVersion.equals(\"\"): " + gmuVersion.equals(""));
                    ViseLog.m1222e("gmuVersion:" + gmuVersion);
                    ViseLog.m1222e("gmu_version:" + BleUpgradeUtil.this.gmu_version);
                    ViseLog.m1222e("gmu_version.compareTo(gmuVersion) > 0'" + (BleUpgradeUtil.this.gmu_version.compareTo(gmuVersion) > 0));
                    if (gmuVersion.equals("")) {
                        SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "gmuVersion", BleUpgradeUtil.this.gmu_version);
                        if (BleUpgradeUtil.this.mListener != null) {
                            BleUpgradeUtil.this.mListener.isGmuNeedDownoad(true);
                        }
                    } else if (!BleUpgradeUtil.this.gmu_version.equals(gmuVersion)) {
                        if (BleUpgradeUtil.this.mListener != null) {
                            BleUpgradeUtil.this.mListener.isGmuNeedDownoad(true);
                        }
                    } else if (BleUpgradeUtil.this.mListener != null) {
                        BleUpgradeUtil.this.mListener.isGmuNeedDownoad(false);
                    }
                } else if (BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApptype().equals("imu_mobile") || BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApptype().equals("imu_fm300") || BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApptype().equals("imu_fm210")) {
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "imuPath", BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getApppath());
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "imuIsforce", BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getIsforce());
                    BleUpgradeUtil.this.imu_releasenotes = BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getReleasenotes();
                    BleUpgradeUtil.this.imu_version = BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getAppver();
                    BleUpgradeUtil.this.imu_verifycode = BleUpgradeUtil.this.fvUpgradeBean.getRows().get(i).getVerifycode();
                    String imuVersion = SPUtil.getParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "imuVersion", "").toString();
                    if (imuVersion.equals("")) {
                        SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "imuVersion", BleUpgradeUtil.this.imu_version);
                        if (BleUpgradeUtil.this.mListener != null) {
                            BleUpgradeUtil.this.mListener.isImuNeedDownoad(true);
                        }
                    } else if (!BleUpgradeUtil.this.imu_version.equals(imuVersion)) {
                        if (BleUpgradeUtil.this.mListener != null) {
                            BleUpgradeUtil.this.mListener.isImuNeedDownoad(true);
                        }
                    } else if (BleUpgradeUtil.this.mListener != null) {
                        BleUpgradeUtil.this.mListener.isImuNeedDownoad(false);
                    }
                }
            }
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            if (BleUpgradeUtil.this.mListener != null) {
                BleUpgradeUtil.this.mListener.isAppNeedDownload(false);
                BleUpgradeUtil.this.mListener.isGmuNeedDownoad(false);
                BleUpgradeUtil.this.mListener.isImuNeedDownoad(false);
            }
        }
    }

    public void checkWhatNeedUpgrade(AppVersionUpgradeListener appVersionUpgradeListener) {
        Log.i("Kbein", "checkWhatNeedUpgrade:  ---------");
        getInstance().requestAppInfo(appVersionUpgradeListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void getCanChargeByWirelessList() {
        OkHttpClient okHttpClient = new OkHttpClient().newBuilder().readTimeout(1000L, TimeUnit.MILLISECONDS).writeTimeout(1000L, TimeUnit.MILLISECONDS).connectTimeout(1000L, TimeUnit.MILLISECONDS).build();
        ((PostRequest) ((PostRequest) OkGo.post("http://app.freevisiontech.com:8080/oss/chargeVersion/ChargeQueryListForApp.jspx").tag(this)).client(okHttpClient)).execute(new C09112());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.BleUpgradeUtil$2 */
    class C09112 extends StringCallback {
        C09112() {
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JsonParser jsonParser = new JsonParser();
                String jsonStr = jsonParser.parse(response.body()).getAsString();
                Gson gson = new Gson();
                WirelessModelList modelList = (WirelessModelList) gson.fromJson(jsonStr, WirelessModelList.class);
                if (modelList != null) {
                    if (modelList.getCode().equals("1000")) {
                        ArrayList<String> localList = (ArrayList) SPUtils.getDataList(BleUpgradeUtil.this.mContext, "ptz_fm300_can_charge_by_wireless_list");
                        List<WirelessModelList.DataBean> netList = modelList.getData();
                        if (netList != null && netList.size() > localList.size()) {
                            localList.clear();
                            for (WirelessModelList.DataBean model : netList) {
                                localList.add(model.getBrand() + "," + model.getModel());
                            }
                            SPUtils.setDataList(BleUpgradeUtil.this.mContext, "ptz_fm300_can_charge_by_wireless_list", localList);
                            return;
                        }
                        return;
                    }
                    if (modelList.getCode().equals("1001")) {
                        Toast.makeText(BleUpgradeUtil.this.mContext, "Get wireless phone list error:" + modelList.getCode(), 1).show();
                    } else if (modelList.getCode().equals("1002")) {
                        Toast.makeText(BleUpgradeUtil.this.mContext, "Get wireless phone list error:" + modelList.getCode(), 1).show();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                ViseLog.m1222e("Charge--e.printStackTrace()");
            }
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
        }
    }

    public void whatDownload(int type, DownloadListener listener) {
        this.mDownloadListener = listener;
        if (this.fvUpgradeBean != null) {
            String apppath = this.fvUpgradeBean.getRows().get(0).getApppath();
            ViseLog.m1222e("apppath: " + apppath);
            String appdownloaddir = getFileDir();
            ViseLog.m1222e("appdownloaddir: " + appdownloaddir);
            String apkLocalPath = appdownloaddir + "fvMobile.apk";
            File file = new File(apkLocalPath);
            ViseLog.m1222e("checkAPKCompleteness(mContext,apkLocalPath): " + checkAPKCompleteness(this.mContext, apkLocalPath));
            if (file.exists()) {
                file.delete();
            }
            if (!checkAPKCompleteness(this.mContext, apkLocalPath)) {
                file.delete();
            }
            if (!appdownloaddir.equals("")) {
                download(type, apppath, appdownloaddir, "fvMobile.apk");
            } else if (this.mDownloadListener != null) {
                this.mDownloadListener.onError("SDcard no exist");
            }
        }
    }

    public boolean checkAPKCompleteness(Context context, String filePath) {
        try {
            PackageManager pm = context.getPackageManager();
            Log.e("archiveFilePath", filePath);
            PackageInfo info = pm.getPackageArchiveInfo(filePath, 1);
            if (info == null) {
                return false;
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void whatDownload(int type) {
        if (this.fvUpgradeBean != null) {
            if (type == 2) {
                if (this.fvUpgradeBean.getRows().size() > 1) {
                    String gmuDownloadUrl = this.fvUpgradeBean.getRows().get(1).getApppath();
                    String gmuDownloadDir = getFirmwareDir();
                    Log.e("------  gmu  ------", "------  gmu  ----" + gmuDownloadDir);
                    if (!gmuDownloadDir.equals("")) {
                        int index = gmuDownloadUrl.indexOf("FM");
                        String fileName = gmuDownloadUrl.substring(index);
                        cleanFirmware();
                        download(type, gmuDownloadUrl, gmuDownloadDir, fileName);
                        return;
                    }
                    return;
                }
                return;
            }
            if (this.fvUpgradeBean.getRows().size() > 2) {
                String imuDownloadUrl = this.fvUpgradeBean.getRows().get(2).getApppath();
                String imuDownloadDir = getFirmwareDir();
                Log.e("------  imu  ------", "------  imu  ----" + imuDownloadDir);
                if (!imuDownloadDir.equals("")) {
                    int index2 = imuDownloadUrl.indexOf("FM");
                    String fileName2 = imuDownloadUrl.substring(index2);
                    cleanFirmware();
                    download(type, imuDownloadUrl, imuDownloadDir, fileName2);
                }
            }
        }
    }

    private void cleanFirmware() {
        File file = new File(getFirmwareDir());
        File[] files = file.listFiles();
        if (files != null) {
            for (File tempFile : files) {
                if (tempFile.getName().contains(".bin")) {
                    tempFile.delete();
                }
            }
        }
    }

    public void cancelRequest() {
        OkGo.getInstance().cancelTag(this.mContext);
    }

    public void download(int type, String downloadpath, String doloadFileDir, String downloadFileName) {
        this.ptzType = MyApplication.CURRENT_PTZ_TYPE;
        ViseLog.m1222e("AdTest--downloadpath--" + downloadpath);
        new Thread(new RunnableC09123(downloadpath, doloadFileDir, downloadFileName, type)).start();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.BleUpgradeUtil$3 */
    class RunnableC09123 implements Runnable {
        final /* synthetic */ String val$doloadFileDir;
        final /* synthetic */ String val$downloadFileName;
        final /* synthetic */ String val$downloadpath;
        final /* synthetic */ int val$type;

        RunnableC09123(String str, String str2, String str3, int i) {
            this.val$downloadpath = str;
            this.val$doloadFileDir = str2;
            this.val$downloadFileName = str3;
            this.val$type = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            ((PostRequest) OkGo.post(this.val$downloadpath).tag(BleUpgradeUtil.this.mContext)).execute(new AnonymousClass1(this.val$doloadFileDir, this.val$downloadFileName));
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.BleUpgradeUtil$3$1, reason: invalid class name */
        class AnonymousClass1 extends FileCallback {
            AnonymousClass1(String x0, String x1) {
                super(x0, x1);
            }

            @Override // com.lzy.okgo.callback.Callback
            public void onSuccess(Response<File> response) {
                ViseLog.m1222e("下载成功");
                ViseLog.m1222e("下载成功 response.body():" + response.body());
                if (RunnableC09123.this.val$type == 1) {
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, "apkDownloadFileDir", RunnableC09123.this.val$doloadFileDir + RunnableC09123.this.val$downloadFileName);
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, "apkReleasenotes", BleUpgradeUtil.this.apk_releasenotes);
                } else if (RunnableC09123.this.val$type == 2) {
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "gmuDownloadFileDir", RunnableC09123.this.val$doloadFileDir + RunnableC09123.this.val$downloadFileName);
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "gmuVersion", BleUpgradeUtil.this.gmu_version);
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "gmuVerifycode", BleUpgradeUtil.this.gmu_verifycode);
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "gmuReleasenotes", BleUpgradeUtil.this.gmu_releasenotes);
                    ViseLog.m1222e("gmuDownloadFileDir" + RunnableC09123.this.val$doloadFileDir + RunnableC09123.this.val$downloadFileName);
                    ViseLog.m1222e("gmu_version" + BleUpgradeUtil.this.gmu_version);
                    ViseLog.m1222e("gmu_verifycode" + BleUpgradeUtil.this.gmu_verifycode);
                } else {
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "imuDownloadFileDir", RunnableC09123.this.val$doloadFileDir + RunnableC09123.this.val$downloadFileName);
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "imuVersion", BleUpgradeUtil.this.imu_version);
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "imuVerifycode", BleUpgradeUtil.this.imu_verifycode);
                    SPUtil.setParam(BleUpgradeUtil.this.mContext, BleUpgradeUtil.this.ptzType + "imuReleasenotes", BleUpgradeUtil.this.imu_releasenotes);
                    ViseLog.m1222e("imuDownloadFileDir" + RunnableC09123.this.val$doloadFileDir + RunnableC09123.this.val$downloadFileName);
                    ViseLog.m1222e("imuVersion" + BleUpgradeUtil.this.imu_version);
                    ViseLog.m1222e("imu_verifycode" + BleUpgradeUtil.this.imu_verifycode);
                }
                if (BleUpgradeUtil.this.mDownloadListener != null) {
                    BleUpgradeUtil.this.mDownloadListener.onSuccess();
                }
            }

            @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
            public void onStart(Request<File, ? extends Request> request) {
                ViseLog.m1222e("下载开始");
                if (BleUpgradeUtil.this.mDownloadListener != null) {
                    BleUpgradeUtil.this.mDownloadListener.onStart();
                }
            }

            @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
            public void downloadProgress(Progress progress) {
                if (BleUpgradeUtil.this.mDownloadListener != null) {
                    BleUpgradeUtil.this.mDownloadListener.onProgress(progress);
                }
            }

            @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
            public void onFinish() {
            }

            @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
            public void onError(Response<File> response) {
                ViseLog.m1222e("下载失败");
                if (response != null && response.getException() != null) {
                    String exception = response.getException().getMessage().toString();
                    if (BleUpgradeUtil.this.mDownloadListener != null) {
                        BleUpgradeUtil.this.mDownloadListener.onError(exception);
                    }
                }
            }
        }
    }

    public boolean isSdCardExist() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public String getFirmwareDir() {
        boolean exist = isSdCardExist();
        String filePath = "";
        String currentPtzType = MyApplication.CURRENT_PTZ_TYPE;
        String ptzTypeDir = "";
        if (currentPtzType.equals("")) {
            ptzTypeDir = "fm200/";
        } else if (currentPtzType.equals("VILTA_MOBILE_FM300")) {
            ptzTypeDir = "fm300/";
        } else if (currentPtzType.equals("VILTA_MOBILE_FM210")) {
            ptzTypeDir = "fm210/";
        }
        if (exist) {
            String sdPath = Environment.getExternalStorageDirectory().getAbsolutePath();
            String tempPath = sdPath + "/FVMobile/download/" + ptzTypeDir;
            File file = new File(tempPath);
            if (!file.exists()) {
                file.mkdirs();
            }
            filePath = tempPath;
        }
        ViseLog.m1222e("filePath: " + filePath);
        return filePath;
    }

    public String getFileDir() {
        boolean exist = isSdCardExist();
        String filePath = "";
        if (exist) {
            String sdPath = Environment.getExternalStorageDirectory().getAbsolutePath();
            String tempPath = sdPath + "/FVMobile/download/";
            File file = new File(tempPath);
            if (!file.exists()) {
                file.mkdirs();
            }
            filePath = tempPath;
        }
        ViseLog.m1222e("filePath: " + filePath);
        return filePath;
    }

    public String getAPKPath(String filename) {
        String fileDir = getFileDir();
        if (fileDir.equals("")) {
            return "";
        }
        String filePath = fileDir + filename;
        return filePath;
    }

    public String getFilePath(String filename) {
        String fileDir = getFileDir();
        if (fileDir.equals("")) {
            return "";
        }
        String filePath = fileDir + filename;
        return filePath;
    }

    public String getFirmwarePath(String filename) {
        String fileDir = getFirmwareDir();
        if (fileDir.equals("")) {
            return "";
        }
        String filePath = fileDir + filename;
        return filePath;
    }

    public void installAPP(String path) {
        if (Build.VERSION.SDK_INT <= 23) {
            Intent installIntent = new Intent("android.intent.action.VIEW");
            installIntent.setFlags(268435456);
            Uri uri = Uri.fromFile(new File(path));
            installIntent.setDataAndType(uri, "application/vnd.android.package-archive");
            this.mContext.startActivity(installIntent);
            Process.killProcess(Process.myPid());
            return;
        }
        File apkFile = new File(path);
        if (apkFile.exists()) {
            Uri uri2 = FileProvider.getUriForFile(this.mContext, this.mContext.getPackageName() + ".fileProvider", apkFile);
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(1);
            intent.setDataAndType(uri2, "application/vnd.android.package-archive");
            this.mContext.startActivity(intent);
        }
    }

    public static String getAppVersionName(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            PackageInfo info = packageManager.getPackageInfo(context.getPackageName(), 0);
            return info.versionName;
        } catch (PackageManager.NameNotFoundException e) {
            return "";
        }
    }

    public byte[] getGMUBinaryFromAssert() {
        byte[] ret = ReadAssertBinaryResource("gmu.bin");
        return ret;
    }

    public byte[] getIMUBinaryFromAssert() {
        byte[] ret = ReadAssertBinaryResource("imu.bin");
        return ret;
    }

    public byte[] ReadAssertBinaryResource(String strAssertFileName) {
        AssetManager assetManager = this.mContext.getAssets();
        byte[] contents = null;
        try {
            byte[] bArr = new byte[1024];
            InputStream ims = assetManager.open(strAssertFileName);
            contents = getBytesFromInputStream(ims);
            ims.close();
            return contents;
        } catch (IOException e) {
            e.printStackTrace();
            return contents;
        }
    }

    public static byte[] getBytesFromInputStream(InputStream is) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        while (true) {
            int len = is.read(buffer);
            if (len != -1) {
                bos.write(buffer, 0, len);
            } else {
                bos.flush();
                byte[] result = bos.toByteArray();
                bos.close();
                return result;
            }
        }
    }

    public byte[] getIMUBinaryFromSDCard() {
        String path = getFirmwarePath(getGmuImuName(2));
        if (!isRightOffset(path) || path.isEmpty()) {
            return null;
        }
        return ReadSDCardBinaryResource(path);
    }

    public byte[] getGMUBinaryFromSDCard() {
        String path = getFirmwarePath(getGmuImuName(1));
        if (path.isEmpty()) {
            return null;
        }
        return ReadSDCardBinaryResource(path);
    }

    public String getGmuImuName(int type) {
        String firmeType;
        String fileName = "";
        String fileType = "";
        this.ptzType = MyApplication.CURRENT_PTZ_TYPE;
        if (this.ptzType.equals("")) {
            fileType = "FM200";
        } else if (this.ptzType.equals("VILTA_MOBILE_FM300")) {
            fileType = "FM300";
        } else if (this.ptzType.equals("VILTA_MOBILE_FM210")) {
            fileType = "FM210";
        }
        if (type == 1) {
            firmeType = "GMU";
        } else {
            firmeType = "IMU";
        }
        File file = new File(getFirmwareDir());
        File[] files = file.listFiles();
        if (files != null) {
            for (File tempFile : files) {
                if (tempFile.getName().contains(firmeType) && tempFile.getName().contains(fileType)) {
                    fileName = tempFile.getName();
                }
            }
        } else {
            ViseLog.m1222e("File---empty dir");
        }
        return fileName;
    }

    private boolean isRightOffset(String path) throws Throwable {
        boolean isRightOffset = false;
        RandomAccessFile randomFile = null;
        try {
            try {
                RandomAccessFile randomFile2 = new RandomAccessFile(path, "r");
                try {
                    randomFile2.seek(3584);
                    byte[] bytes = new byte[5];
                    randomFile2.read(bytes);
                    this.ptzType = MyApplication.CURRENT_PTZ_TYPE;
                    if (this.ptzType.equals("") && readHex(bytes).equals("VILTA")) {
                        isRightOffset = true;
                    } else if (this.ptzType.equals("VILTA_MOBILE_FM300") && readHex(bytes).equals("FM300")) {
                        isRightOffset = true;
                    } else if (this.ptzType.equals("VILTA_MOBILE_FM210") && readHex(bytes).equals("FM210")) {
                        isRightOffset = true;
                    }
                    if (randomFile2 != null) {
                        try {
                            randomFile2.close();
                        } catch (IOException e) {
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    randomFile = randomFile2;
                    e.printStackTrace();
                    if (randomFile != null) {
                        try {
                            randomFile.close();
                        } catch (IOException e3) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    randomFile = randomFile2;
                    if (randomFile != null) {
                        try {
                            randomFile.close();
                        } catch (IOException e4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e5) {
                e = e5;
            }
            return isRightOffset;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private String readHex(byte[] value) {
        if (value.length <= 0) {
            return null;
        }
        char[] snChars = new char[5];
        for (int i = 0; i < 5; i++) {
            snChars[i] = (char) value[i];
        }
        String hesStr = new String(snChars);
        return hesStr;
    }

    public byte[] ReadSDCardBinaryResource(String filepath) throws Throwable {
        byte[] contents = null;
        FileInputStream is = null;
        try {
            try {
                File file = new File(filepath);
                FileInputStream is2 = new FileInputStream(file);
                try {
                    contents = getBytesFromInputStream(is2);
                    if (is2 != null) {
                        try {
                            is2.close();
                            is = is2;
                        } catch (Exception e) {
                            e.printStackTrace();
                            is = is2;
                        }
                    } else {
                        is = is2;
                    }
                } catch (IOException e2) {
                    e = e2;
                    is = is2;
                    e.printStackTrace();
                    if (is != null) {
                        try {
                            is.close();
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    is = is2;
                    if (is != null) {
                        try {
                            is.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
        }
        return contents;
    }
}
