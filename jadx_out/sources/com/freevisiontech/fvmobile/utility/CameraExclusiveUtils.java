package com.freevisiontech.fvmobile.utility;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import android.widget.Toast;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.filterlib.FilterType;

/* JADX INFO: loaded from: classes33.dex */
public class CameraExclusiveUtils {
    public static void setFilterExclusive(Context context, FVCameraManager cameraManager, int position) {
        if (position == 0) {
            cameraManager.changeCameraManagerMode(1);
            return;
        }
        int fullShot = ((Integer) SPUtils.get(context, "full_shot", 10024)).intValue();
        if (fullShot != 10024) {
            Toast.makeText(context, 2131296480, 0).show();
            Util.sendIntEventMessge(10024);
            Util.sendIntEventMessge(10056);
            SPUtils.put(context, "full_shot", 10024);
        }
        int longExposure = ((Integer) SPUtils.get(context, "long_exposure_mode", 106205)).intValue();
        if (longExposure != 106205) {
            Toast.makeText(context, 2131296482, 0).show();
            Util.sendIntEventMessge(100011);
            Util.sendIntEventMessge(106202);
            SPUtils.put(context, "long_exposure_mode", 106205);
        }
        int beautyMode = ((Integer) SPUtils.get(context, "beauty_mode", 10400)).intValue();
        if (beautyMode == 10400) {
            Toast.makeText(context, 2131296477, 0).show();
            Util.sendIntEventMessge(10401);
            SPUtils.put(context, "beauty_mode", 10401);
            SPUtils.put(context, "beauty_value", 50);
        }
        int hdrMode = ((Integer) SPUtils.get(context, "hdr_mode", 106100)).intValue();
        if (hdrMode == 106101) {
            Toast.makeText(context, 2131296481, 0).show();
            SPUtils.put(context, "hdr_mode", 106100);
            boolean supportHdrMode = cameraManager.isSupportHdrMode();
            if (supportHdrMode) {
                cameraManager.setHdrMode(false);
            }
        }
        boolean followIng = CameraUtils.isFollowIng();
        if (followIng) {
            Util.sendIntEventMessge(106404);
        }
        cameraManager.changeCameraManagerMode(0);
    }

    public static void setLapsePhotoExclusive(Context context, FVCameraManager cameraManager, int position) {
        if (position != 0) {
            int fullShot = ((Integer) SPUtils.get(context, "full_shot", 10024)).intValue();
            if (fullShot != 10024) {
                Toast.makeText(context, 2131296480, 0).show();
                Util.sendIntEventMessge(10024);
                Util.sendIntEventMessge(10056);
                SPUtils.put(context, "full_shot", 10024);
            }
            int longExposureMode = ((Integer) SPUtils.get(context, "long_exposure_mode", 106205)).intValue();
            if (longExposureMode != 106205) {
                Toast.makeText(context, 2131296482, 0).show();
                Util.sendIntEventMessge(100011);
                Util.sendIntEventMessge(106202);
                cameraManager.changeCameraManagerMode(1);
                SPUtils.put(context, "long_exposure_mode", 106205);
            }
            int hdrMode = ((Integer) SPUtils.get(context, "hdr_mode", 106100)).intValue();
            if (hdrMode == 106101) {
                Toast.makeText(context, 2131296481, 0).show();
                SPUtils.put(context, "hdr_mode", 106100);
                boolean supportHdrMode = cameraManager.isSupportHdrMode();
                if (supportHdrMode) {
                    cameraManager.setHdrMode(false);
                }
            }
        }
    }

    public static void setFullShotExclusive(Context context, FVCameraManager cameraManager, int position) {
        if (position != 0) {
            int longExposureMode = ((Integer) SPUtils.get(context, "long_exposure_mode", 106205)).intValue();
            if (longExposureMode != 106205) {
                Toast.makeText(context, 2131296482, 0).show();
                Util.sendIntEventMessge(100011);
                Util.sendIntEventMessge(106202);
                cameraManager.changeCameraManagerMode(1);
                SPUtils.put(context, "long_exposure_mode", 106205);
            }
            int beautyMode = ((Integer) SPUtils.get(context, "beauty_mode", 10400)).intValue();
            if (beautyMode == 10400) {
                Toast.makeText(context, 2131296477, 0).show();
                cameraManager.changeCameraManagerMode(1);
                Util.sendIntEventMessge(10401);
                SPUtils.put(context, "beauty_mode", 10401);
                SPUtils.put(context, "beauty_value", 50);
            }
            int filterMode = ((Integer) SPUtils.get(context, "filter_mode", 10300)).intValue();
            if (filterMode != 10300) {
                Toast.makeText(context, 2131296479, 0).show();
                cameraManager.changeCameraManagerMode(1);
                SPUtils.put(context, "filter_mode", 10300);
            }
            int hdrMode = ((Integer) SPUtils.get(context, "hdr_mode", 106100)).intValue();
            if (hdrMode == 106101) {
                Toast.makeText(context, 2131296481, 0).show();
                SPUtils.put(context, "hdr_mode", 106100);
                boolean supportHdrMode = cameraManager.isSupportHdrMode();
                if (supportHdrMode) {
                    cameraManager.setHdrMode(false);
                }
            }
            int lapsePhotoMode = ((Integer) SPUtils.get(context, "delay_take_photo_mode", 100011)).intValue();
            if (lapsePhotoMode != 100011) {
                Toast.makeText(context, 2131296478, 0).show();
                Util.sendIntEventMessge(100011);
                Util.sendIntEventMessge(10031);
                SPUtils.put(context, "delay_take_photo_mode", 100011);
            }
            boolean followIng = CameraUtils.isFollowIng();
            if (followIng) {
                Util.sendIntEventMessge(106404);
            }
        }
    }

    public static void setLongExposureExclusive(Context context, FVCameraManager cameraManager, int position) {
        if (position == 0) {
            cameraManager.changeCameraManagerMode(1);
            return;
        }
        int fullShot = ((Integer) SPUtils.get(context, "full_shot", 10024)).intValue();
        if (fullShot != 10024) {
            Toast.makeText(context, 2131296480, 0).show();
            Util.sendIntEventMessge(10024);
            Util.sendIntEventMessge(10056);
            SPUtils.put(context, "full_shot", 10024);
        }
        int beautyMode = ((Integer) SPUtils.get(context, "beauty_mode", 10400)).intValue();
        if (beautyMode == 10400) {
            Toast.makeText(context, 2131296477, 0).show();
            Util.sendIntEventMessge(10401);
            SPUtils.put(context, "beauty_mode", 10401);
            SPUtils.put(context, "beauty_value", 50);
        }
        int filterMode = ((Integer) SPUtils.get(context, "filter_mode", 10300)).intValue();
        if (filterMode != 10300) {
            Toast.makeText(context, 2131296479, 0).show();
            SPUtils.put(context, "filter_mode", 10300);
        }
        int hdrMode = ((Integer) SPUtils.get(context, "hdr_mode", 106100)).intValue();
        if (hdrMode == 106101) {
            Toast.makeText(context, 2131296481, 0).show();
            SPUtils.put(context, "hdr_mode", 106100);
            boolean supportHdrMode = cameraManager.isSupportHdrMode();
            if (supportHdrMode) {
                cameraManager.setHdrMode(false);
            }
        }
        int lapsePhotoMode = ((Integer) SPUtils.get(context, "delay_take_photo_mode", 100011)).intValue();
        if (lapsePhotoMode != 100011) {
            Toast.makeText(context, 2131296478, 0).show();
            Util.sendIntEventMessge(100011);
            Util.sendIntEventMessge(10031);
            SPUtils.put(context, "delay_take_photo_mode", 100011);
        }
        boolean followIng = CameraUtils.isFollowIng();
        if (followIng) {
            Util.sendIntEventMessge(106404);
        }
        cameraManager.changeCameraManagerMode(0);
        cameraManager.setFilter(FilterType.NOFILTER);
        if (position == 1 || position == 2) {
        }
    }

    public static void setBeautyExclusive(Context context, FVCameraManager cameraManager, boolean checked) {
        if (!checked) {
            cameraManager.changeCameraManagerMode(1);
            Util.sendIntEventMessge(10401);
            SPUtils.put(context, "beauty_mode", 10401);
            SPUtils.put(context, "beauty_value", 0);
            return;
        }
        int fullShot = ((Integer) SPUtils.get(context, "full_shot", 10024)).intValue();
        if (fullShot != 10024) {
            Toast.makeText(context, 2131296480, 0).show();
            Util.sendIntEventMessge(10024);
            Util.sendIntEventMessge(10056);
            SPUtils.put(context, "full_shot", 10024);
        }
        int filterMode = ((Integer) SPUtils.get(context, "filter_mode", 10300)).intValue();
        if (filterMode != 10300) {
            Toast.makeText(context, 2131296479, 0).show();
            SPUtils.put(context, "filter_mode", 10300);
        }
        int longExposureMode = ((Integer) SPUtils.get(context, "long_exposure_mode", 106205)).intValue();
        if (longExposureMode != 106205) {
            Toast.makeText(context, 2131296482, 0).show();
            Util.sendIntEventMessge(100011);
            Util.sendIntEventMessge(106202);
            SPUtils.put(context, "long_exposure_mode", 106205);
        }
        int hdrMode = ((Integer) SPUtils.get(context, "hdr_mode", 106100)).intValue();
        if (hdrMode == 106101) {
            Toast.makeText(context, 2131296481, 0).show();
            SPUtils.put(context, "hdr_mode", 106100);
            boolean supportHdrMode = cameraManager.isSupportHdrMode();
            if (supportHdrMode) {
                cameraManager.setHdrMode(false);
            }
        }
        boolean followIng = CameraUtils.isFollowIng();
        if (followIng) {
            Util.sendIntEventMessge(106404);
        }
        Util.sendIntEventMessge(10400);
        SPUtils.put(context, "beauty_mode", 10400);
        SPUtils.put(context, "beauty_value", 50);
        new Handler().postDelayed(new RunnableC09021(cameraManager), 500L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utility.CameraExclusiveUtils$1 */
    static class RunnableC09021 implements Runnable {
        final /* synthetic */ FVCameraManager val$cameraManager;

        RunnableC09021(FVCameraManager fVCameraManager) {
            this.val$cameraManager = fVCameraManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.val$cameraManager.changeCameraManagerMode(0);
            this.val$cameraManager.setFilter(FilterType.BEAUTY);
            this.val$cameraManager.changeFilterIntensity(50);
        }
    }

    public static void setHDRExclusive(Context context, FVCameraManager cameraManager, boolean checked) {
        if (!checked) {
            boolean supportHdrMode = cameraManager.isSupportHdrMode();
            if (supportHdrMode) {
                cameraManager.setHdrMode(false);
                SPUtils.put(context, "hdr_mode", 106100);
                return;
            } else {
                SPUtils.put(context, "hdr_mode", 106100);
                return;
            }
        }
        int fullShot = ((Integer) SPUtils.get(context, "full_shot", 10024)).intValue();
        if (fullShot != 10024) {
            Toast.makeText(context, 2131296480, 0).show();
            Util.sendIntEventMessge(10024);
            Util.sendIntEventMessge(10056);
            SPUtils.put(context, "full_shot", 10024);
        }
        int longExposureMode = ((Integer) SPUtils.get(context, "long_exposure_mode", 106205)).intValue();
        if (longExposureMode != 106205) {
            Toast.makeText(context, 2131296482, 0).show();
            Util.sendIntEventMessge(100011);
            Util.sendIntEventMessge(106202);
            cameraManager.changeCameraManagerMode(1);
            SPUtils.put(context, "long_exposure_mode", 106205);
        }
        int lapsePhotoMode = ((Integer) SPUtils.get(context, "delay_take_photo_mode", 100011)).intValue();
        if (lapsePhotoMode != 100011) {
            Toast.makeText(context, 2131296478, 0).show();
            Util.sendIntEventMessge(100011);
            Util.sendIntEventMessge(10031);
            SPUtils.put(context, "delay_take_photo_mode", 100011);
        }
        int filterMode = ((Integer) SPUtils.get(context, "filter_mode", 10300)).intValue();
        if (filterMode != 10300) {
            Toast.makeText(context, 2131296479, 0).show();
            cameraManager.changeCameraManagerMode(1);
            SPUtils.put(context, "filter_mode", 10300);
        }
        int beautyMode = ((Integer) SPUtils.get(context, "beauty_mode", 10400)).intValue();
        if (beautyMode == 10400) {
            Toast.makeText(context, 2131296477, 0).show();
            cameraManager.changeCameraManagerMode(1);
            Util.sendIntEventMessge(10401);
            SPUtils.put(context, "beauty_mode", 10401);
            SPUtils.put(context, "beauty_value", 50);
        }
        SPUtils.put(context, "hdr_mode", 106101);
        new Handler().postDelayed(new RunnableC09032(cameraManager, context), 500L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utility.CameraExclusiveUtils$2 */
    static class RunnableC09032 implements Runnable {
        final /* synthetic */ FVCameraManager val$cameraManager;
        final /* synthetic */ Context val$context;

        RunnableC09032(FVCameraManager fVCameraManager, Context context) {
            this.val$cameraManager = fVCameraManager;
            this.val$context = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.val$cameraManager != null) {
                boolean supportHdrMode = this.val$cameraManager.isSupportHdrMode();
                if (supportHdrMode) {
                    this.val$cameraManager.setHdrMode(true);
                    SPUtils.put(this.val$context, "hdr_mode", 106101);
                }
            }
        }
    }

    public static void setCamHandModelExclusive(Context context, FVCameraManager cameraManager, boolean checked) {
        if (!checked) {
            Log.e("-----------", "------- 555 -- Checked No 22222 ------");
            SPUtils.put(context, "label_camera_hand_model", 107212);
            Util.sendIntEventMessge(107212);
        } else {
            Log.e("-----------", "------- 555 -- Checked Yes 22222 ------");
            SPUtils.put(context, "label_camera_hand_model", 107211);
            Util.sendIntEventMessge(107211);
        }
    }

    public static boolean openFollowExclusive(Context context) {
        boolean exclusive = false;
        int fullShot = ((Integer) SPUtils.get(context, "full_shot", 10024)).intValue();
        int longExposure = ((Integer) SPUtils.get(context, "long_exposure_mode", 106205)).intValue();
        int filter = ((Integer) SPUtils.get(context, "filter_mode", 10300)).intValue();
        int beauty = ((Integer) SPUtils.get(context, "beauty_mode", 10401)).intValue();
        if (fullShot != 10024) {
            exclusive = true;
            Toast.makeText(context, 2131296526, 0).show();
        }
        if (longExposure != 106205) {
            exclusive = true;
            Toast.makeText(context, 2131296551, 0).show();
        }
        if (filter != 10300) {
            exclusive = true;
            Toast.makeText(context, 2131296502, 0).show();
        }
        if (beauty != 10401) {
            Toast.makeText(context, 2131296446, 0).show();
            return true;
        }
        return exclusive;
    }

    public static boolean openStretchLensExclusive(Context context) {
        boolean fullShotIng = CameraUtils.isFullShotIng();
        boolean followIng = CameraUtils.isFollowIng();
        boolean longExposureIng = CameraUtils.isLongExposureIng();
        return fullShotIng || followIng || longExposureIng;
    }
}
