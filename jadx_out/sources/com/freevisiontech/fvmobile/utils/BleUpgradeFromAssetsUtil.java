package com.freevisiontech.fvmobile.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Environment;
import com.freevisiontech.fvmobile.application.MyApplication;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes33.dex */
public class BleUpgradeFromAssetsUtil {
    private static final String GMUNAME = "gmu.bin";
    private static final String GMUNAME_FM210 = "gmu_fm210.bin";
    private static final String GMUNAME_FM300 = "gmu_fm300.bin";
    private static final String IMUNAME = "imu.bin";
    private static final String IMUNAME_FM210 = "imu_fm210.bin";
    private static final String IMUNAME_FM300 = "imu_fm300.bin";
    public static final String UPDATEINFONAME = "updateinfo.json";
    public static final String UPDATEINFONAME_FM210 = "updateinfo_fm210.json";
    public static final String UPDATEINFONAME_FM300 = "updateinfo_fm300.json";
    private Context ctx;
    private String mPtztype;

    public BleUpgradeFromAssetsUtil(Context context) {
        this.mPtztype = "";
        this.ctx = context;
        this.mPtztype = MyApplication.CURRENT_PTZ_TYPE;
    }

    public byte[] getGMUBinaryFromAssert() {
        String gmuName = "gmu.bin";
        if (this.mPtztype.equals("")) {
            gmuName = "gmu.bin";
        } else if (this.mPtztype.equals("VILTA_MOBILE_FM300")) {
            gmuName = "gmu_fm300.bin";
        } else if (this.mPtztype.equals("VILTA_MOBILE_FM210")) {
            gmuName = "gmu_fm210.bin";
        }
        byte[] ret = ReadAssertBinaryResource(gmuName);
        return ret;
    }

    public byte[] getIMUBinaryFromAssert() {
        String imuName = "imu.bin";
        if (this.mPtztype.equals("")) {
            imuName = "imu.bin";
        } else if (this.mPtztype.equals("VILTA_MOBILE_FM300")) {
            imuName = "imu_fm300.bin";
        } else if (this.mPtztype.equals("VILTA_MOBILE_FM210")) {
            imuName = "imu_fm210.bin";
        }
        byte[] ret = ReadAssertBinaryResource(imuName);
        return ret;
    }

    public byte[] ReadAssertBinaryResource(String strAssertFileName) {
        AssetManager assetManager = this.ctx.getAssets();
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
        String path = getFilePath("imu.bin");
        if (path.isEmpty()) {
            return null;
        }
        return ReadSDCardBinaryResource(path);
    }

    public byte[] getGMUBinaryFromSDCard() {
        String path = getFilePath("gmu.bin");
        if (path.isEmpty()) {
            return null;
        }
        return ReadSDCardBinaryResource(path);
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

    public String ReadAssertResource(String strAssertFileName) throws Throwable {
        AssetManager assetManager = this.ctx.getAssets();
        try {
            InputStream ims = assetManager.open(strAssertFileName);
            String strResponse = GetStringFromInputStream(ims);
            return strResponse;
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    public String GetStringFromInputStream(InputStream a_is) throws Throwable {
        BufferedReader br = null;
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader br2 = new BufferedReader(new InputStreamReader(a_is));
            while (true) {
                try {
                    String line = br2.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                } catch (IOException e) {
                    br = br2;
                    if (br != null) {
                        try {
                            br.close();
                        } catch (IOException e2) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    br = br2;
                    if (br != null) {
                        try {
                            br.close();
                        } catch (IOException e3) {
                        }
                    }
                    throw th;
                }
            }
            if (br2 != null) {
                try {
                    br2.close();
                } catch (IOException e4) {
                }
            }
        } catch (IOException e5) {
        } catch (Throwable th2) {
            th = th2;
        }
        return sb.toString();
    }

    public boolean isSdCardExist() {
        return Environment.getExternalStorageState().equals("mounted");
    }

    public String getFileDir() {
        boolean exist = isSdCardExist();
        if (!exist) {
            return "";
        }
        String sdpath = Environment.getExternalStorageDirectory().getAbsolutePath();
        String tempPath = sdpath + "/FVMobile/download/";
        File file = new File(tempPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return tempPath;
    }

    public String getFilePath(String filename) {
        String fileDir = getFileDir();
        if (fileDir.equals("")) {
            return "";
        }
        String filePath = fileDir + filename;
        return filePath;
    }
}
