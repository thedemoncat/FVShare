package com.freevisiontech.fvmobile.utility;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Range;
import android.view.Display;
import android.view.KeyCharacterMap;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.Toast;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import com.freevisiontech.utils.ScreenOrientationUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.greenrobot.eventbus.EventBus;

/* JADX INFO: loaded from: classes33.dex */
public class Util {
    public static int preOritation = 0;
    public static int mStartAngle = 0;
    public static int mEndAngle = 0;

    public static int dip2px(Context context, float dpValue) {
        float scale = context.getResources().getDisplayMetrics().density;
        return (int) ((dpValue * scale) + 0.5f);
    }

    public static float px2dp(Context context, float pxVal) {
        float scale = context.getResources().getDisplayMetrics().density;
        return pxVal / scale;
    }

    public static int px2sp(float pxValue, float fontScale) {
        return (int) ((pxValue / fontScale) + 0.5f);
    }

    public static Point getDeviceSize(Context context) {
        WindowManager wm = (WindowManager) context.getSystemService("window");
        Display display = wm.getDefaultDisplay();
        Point deviceSize = new Point();
        display.getSize(deviceSize);
        return deviceSize;
    }

    public static Point getDisplaySize(Activity context) {
        DisplayMetrics dm = new DisplayMetrics();
        context.getWindowManager().getDefaultDisplay().getRealMetrics(dm);
        Point deviceSize = new Point();
        deviceSize.x = dm.widthPixels;
        deviceSize.y = dm.heightPixels;
        return deviceSize;
    }

    public static DisplayMetrics getDisplayMetrics(Activity context) {
        DisplayMetrics dm = new DisplayMetrics();
        context.getWindowManager().getDefaultDisplay().getRealMetrics(dm);
        return dm;
    }

    public static boolean getMobileOrientation(Context context) {
        return context.getResources().getConfiguration().orientation == 1;
    }

    public static boolean getPhoneVirtualKey(Context context) {
        boolean hasBackKey = KeyCharacterMap.deviceHasKey(4);
        boolean hasHomeKey = KeyCharacterMap.deviceHasKey(3);
        return (hasBackKey && hasHomeKey) ? false : true;
    }

    public static void hideBottomUIMenu(Activity context) {
        if (Build.VERSION.SDK_INT < 19) {
            View v = context.getWindow().getDecorView();
            v.setSystemUiVisibility(8);
        } else if (Build.VERSION.SDK_INT >= 19) {
            View decorView = context.getWindow().getDecorView();
            decorView.setSystemUiVisibility(4102);
        }
    }

    public static void setFullScreen(Activity context) {
        WindowManager.LayoutParams lp = context.getWindow().getAttributes();
        lp.flags |= 1024;
        context.getWindow().setAttributes(lp);
        context.getWindow().addFlags(512);
        hideBottomUIMenu(context);
    }

    public static void fullScreenImmersive(View view) {
        if (Build.VERSION.SDK_INT >= 19) {
            view.setSystemUiVisibility(5894);
        }
    }

    public static void setPrimaryDarkColor(Activity activity) {
        if (Build.VERSION.SDK_INT >= 21) {
            Window window = activity.getWindow();
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(activity.getResources().getColor(2131623986));
        }
    }

    public static boolean isZh(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        return language.endsWith("zh");
    }

    public static boolean isZhFanTi(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.toString();
        return (language.indexOf("zh_tw") == -1 && language.indexOf("zh_hk") == -1 && language.indexOf("zh_mo") == -1 && language.indexOf("zh_TW") == -1 && language.indexOf("zh_HK") == -1 && language.indexOf("zh_MO") == -1) ? false : true;
    }

    public static boolean isDe(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        return language.endsWith("de");
    }

    public static boolean isHan(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        return language.endsWith("ko");
    }

    public static boolean isCs(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        return language.endsWith("cs");
    }

    public static boolean isDa(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        return language.endsWith("da");
    }

    public static boolean isFi(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        return language.endsWith("fi");
    }

    public static boolean isNo(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        return language.endsWith("nb");
    }

    public static boolean isFr(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        return language.endsWith("fr");
    }

    public static boolean isSv(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        String language = locale.getLanguage();
        return language.endsWith("sv");
    }

    public static boolean isPovTracking(Context context) {
        if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE != 3) {
            return false;
        }
        Toast.makeText(context, 2131296765, 0).show();
        return true;
    }

    public static boolean isPovReverPano(Context context) {
        if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE != 3) {
            return true;
        }
        Toast.makeText(context, 2131296763, 0).show();
        return false;
    }

    public static boolean isPovReverTime(Context context) {
        if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE != 3) {
            return true;
        }
        Toast.makeText(context, 2131296764, 0).show();
        return false;
    }

    public static boolean isPovReverLapse(Context context) {
        if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE != 3) {
            return true;
        }
        Toast.makeText(context, 2131296762, 0).show();
        return false;
    }

    public static boolean isPovReverTimeLapse(Context context) {
        return MoveTimelapseUtil.getMotionLapseTimeYesOrNo() ? isPovReverTime(context) : isPovReverLapse(context);
    }

    public static String zhToEnglishMonth(int month, Context mContext) {
        String yue = mContext.getString(2131296368);
        switch (month) {
            case 1:
                if (isDe(mContext)) {
                    String yue2 = mContext.getString(2131296368);
                    return yue2;
                }
                String yue3 = mContext.getString(2131296368);
                return yue3;
            case 2:
                if (isDe(mContext)) {
                    String yue4 = mContext.getString(2131296367);
                    return yue4;
                }
                String yue5 = mContext.getString(2131296367);
                return yue5;
            case 3:
                if (isDe(mContext)) {
                    String yue6 = mContext.getString(2131296371);
                    return yue6;
                }
                String yue7 = mContext.getString(2131296371);
                return yue7;
            case 4:
                if (isDe(mContext)) {
                    String yue8 = mContext.getString(2131296364);
                    return yue8;
                }
                String yue9 = mContext.getString(2131296364);
                return yue9;
            case 5:
                if (isDe(mContext)) {
                    String yue10 = mContext.getString(2131296372);
                    return yue10;
                }
                String yue11 = mContext.getString(2131296372);
                return yue11;
            case 6:
                if (isDe(mContext)) {
                    String yue12 = mContext.getString(2131296370);
                    return yue12;
                }
                String yue13 = mContext.getString(2131296370);
                return yue13;
            case 7:
                if (isDe(mContext)) {
                    String yue14 = mContext.getString(2131296369);
                    return yue14;
                }
                String yue15 = mContext.getString(2131296369);
                return yue15;
            case 8:
                if (isDe(mContext)) {
                    String yue16 = mContext.getString(2131296365);
                    return yue16;
                }
                String yue17 = mContext.getString(2131296365);
                return yue17;
            case 9:
                if (isDe(mContext)) {
                    String yue18 = mContext.getString(2131296375);
                    return yue18;
                }
                String yue19 = mContext.getString(2131296375);
                return yue19;
            case 10:
                if (isDe(mContext)) {
                    String yue20 = mContext.getString(2131296374);
                    return yue20;
                }
                String yue21 = mContext.getString(2131296374);
                return yue21;
            case 11:
                if (isDe(mContext)) {
                    String yue22 = mContext.getString(2131296373);
                    return yue22;
                }
                String yue23 = mContext.getString(2131296373);
                return yue23;
            case 12:
                if (isDe(mContext)) {
                    String yue24 = mContext.getString(2131296366);
                    return yue24;
                }
                String yue25 = mContext.getString(2131296366);
                return yue25;
            default:
                return yue;
        }
    }

    public static void sendIntEventMessge(int message) {
        FVModeSelectEvent fvMode = new FVModeSelectEvent();
        fvMode.setMode(message);
        EventBus.getDefault().post(fvMode);
    }

    public static void sendIntEventMessge(int command, Bitmap bitmap) {
        FVModeSelectEvent fvMode = new FVModeSelectEvent();
        fvMode.setMode(command);
        fvMode.setMessage(bitmap);
        EventBus.getDefault().post(fvMode);
    }

    public static void sendIntEventMessge(int command, MotionEvent motionEvent) {
        FVModeSelectEvent fvMode = new FVModeSelectEvent();
        fvMode.setMode(command);
        fvMode.setMessage(motionEvent);
        EventBus.getDefault().post(fvMode);
    }

    public static void sendIntEventMessge(int command, List list) {
        FVModeSelectEvent fvMode = new FVModeSelectEvent();
        fvMode.setMode(command);
        fvMode.setList(list);
        EventBus.getDefault().post(fvMode);
    }

    public static void sendIntEventMessge(int command, String path) {
        FVModeSelectEvent fvMode = new FVModeSelectEvent();
        fvMode.setMode(command);
        fvMode.setMessage(path);
        EventBus.getDefault().post(fvMode);
    }

    public static void sendIntEventMessge(int command, Rect rect) {
        FVModeSelectEvent fvMode = new FVModeSelectEvent();
        fvMode.setMode(command);
        fvMode.setRect(rect);
        EventBus.getDefault().post(fvMode);
    }

    public static boolean isEmpty(String string) {
        return string == null || string.equals("") || string.equals("null");
    }

    public static long timeToSec(String timeStr) {
        int hh;
        int mi;
        int ss;
        if (isEmpty(timeStr)) {
            return -1L;
        }
        Pattern p = Pattern.compile("[^0-9]");
        Matcher m = p.matcher(timeStr);
        String timeStrNew = m.replaceAll("").trim();
        if (timeStrNew.length() > 4) {
            hh = Integer.parseInt(timeStrNew.substring(0, timeStrNew.length() - 4));
        } else {
            hh = 0;
        }
        if (timeStrNew.length() > 2) {
            mi = Integer.parseInt(timeStrNew.substring(timeStrNew.length() - 4, timeStrNew.length() - 2));
        } else {
            mi = 0;
        }
        if (timeStrNew.length() > 0) {
            ss = Integer.parseInt(timeStrNew.substring(timeStrNew.length() - 2, timeStrNew.length()));
        } else {
            ss = 0;
        }
        return (hh * 60 * 60) + (mi * 60) + ss;
    }

    public static String secToTime(int time) {
        if (time <= 0) {
            return "00:00:00";
        }
        int minute = time / 60;
        if (minute < 60) {
            int second = time % 60;
            return unitFormat(0) + ":" + unitFormat(minute) + ":" + unitFormat(second);
        }
        int hour = minute / 60;
        if (hour > 99) {
            return "99:59:59";
        }
        int minute2 = minute % 60;
        int second2 = (time - (hour * 3600)) - (minute2 * 60);
        return unitFormat(hour) + ":" + unitFormat(minute2) + ":" + unitFormat(second2);
    }

    public static String unitFormat(int i) {
        if (i >= 0 && i < 10) {
            String retStr = "0" + Integer.toString(i);
            return retStr;
        }
        String retStr2 = "" + i;
        return retStr2;
    }

    public static String getSystemModel() {
        return Build.MODEL;
    }

    public static void updateGallery(Context context, String filepath, String mimeType) {
        if (!isEmpty(filepath)) {
            try {
                File file = new File(filepath);
                MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, new String[]{mimeType}, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void updateGalleryForVideo(Context context, String filepath) {
        try {
            if (!isEmpty(filepath)) {
                File file = new File(filepath);
                long size = file.length();
                String name = filepath.substring(filepath.lastIndexOf(47) + 1, filepath.length());
                ContentValues localContentValues = new ContentValues();
                localContentValues.put("_data", filepath);
                localContentValues.put("title", name);
                localContentValues.put("mime_type", "video/mp4");
                localContentValues.put("_size", Long.valueOf(size));
                localContentValues.put("_display_name", name);
                ContentResolver localContentResolver = context.getContentResolver();
                Uri localUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                localContentResolver.insert(localUri, localContentValues);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static File getOutputMediaFile(int type, int catchType, Context context) {
        File mediaStorageDir;
        if (catchType == 1) {
            mediaStorageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
        } else {
            mediaStorageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile/Catch");
        }
        if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
            Log.d("MyCameraApp", "failed to create directory");
            return null;
        }
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        String parentPath = getParentPath(context);
        if (type == 1) {
            if (getSDCardPath() == null) {
                return new File(mediaStorageDir.getPath() + File.separator + "IMG" + timeStamp + ".jpg");
            }
            return new File(parentPath + File.separator + "IMG" + timeStamp + ".jpg");
        }
        if (type != 3) {
            return null;
        }
        if (getSDCardPath() == null) {
            return new File(mediaStorageDir.getPath() + File.separator + "VID" + timeStamp + ".mp4");
        }
        return new File(parentPath + File.separator + "VID" + timeStamp + ".mp4");
    }

    public static File getOutputMoveTimeLapseMediaFile(int type, Context context) {
        File mediaStorageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
        if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
            Log.d("MyCameraApp", "failed to create directory");
            return null;
        }
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        String parentPath = getParentPath(context);
        if (type == 1) {
            if (getSDCardPath() == null) {
                return new File(mediaStorageDir.getPath() + File.separator + "IMG" + timeStamp + ".jpg");
            }
            return new File(parentPath + File.separator + "IMG" + timeStamp + ".jpg");
        }
        if (type != 3) {
            return null;
        }
        if (getSDCardPath() == null) {
            return new File(mediaStorageDir.getPath() + File.separator + "VID" + timeStamp + "TimeLapse.mp4");
        }
        return new File(parentPath + File.separator + "VID" + timeStamp + "TimeLapse.mp4");
    }

    public static File getOutputMoveLapseMediaFile(int type, Context context) {
        File mediaStorageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
        if (!mediaStorageDir.exists() && !mediaStorageDir.mkdirs()) {
            Log.d("MyCameraApp", "failed to create directory");
            return null;
        }
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        String parentPath = getParentPath(context);
        if (type == 1) {
            if (getSDCardPath() == null) {
                return new File(mediaStorageDir.getPath() + File.separator + "IMG" + timeStamp + ".jpg");
            }
            return new File(parentPath + File.separator + "IMG" + timeStamp + ".jpg");
        }
        if (type != 3) {
            return null;
        }
        if (getSDCardPath() == null) {
            return new File(mediaStorageDir.getPath() + File.separator + "VID" + timeStamp + ".mp4");
        }
        return new File(parentPath + File.separator + "VID" + timeStamp + ".mp4");
    }

    public static String getOutputMediaFile(Context context) {
        String filePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/fvmobile/";
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        if (getSDCardPath() == null) {
            return filePath + "IMG" + timeStamp + ".jpg";
        }
        String parentPath = getParentPath(context);
        String filePath2 = parentPath + "IMG" + timeStamp + ".jpg";
        return filePath2;
    }

    public static String getOutputPhotoFile(Context context) {
        String filePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/fvmobile/";
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        if (getSDCardPath() == null) {
            return filePath + "IMG" + timeStamp + "Edit.jpg";
        }
        String parentPath = getParentPath(context);
        String filePath2 = parentPath + "IMG" + timeStamp + "Edit.jpg";
        return filePath2;
    }

    public static String getOutputPhotoFileCatch(Context context) {
        String filePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/fvmobile/Catch/";
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        if (getSDCardPath() == null) {
            return filePath + "IMG" + timeStamp + "Edit.jpg";
        }
        String parentPath = getParentPath(context);
        if (!parentPath.contains("Catch")) {
            parentPath = parentPath + "Catch/";
            File file = new File(parentPath);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        String filePath2 = parentPath + "IMG" + timeStamp + "Edit.jpg";
        return filePath2;
    }

    public static String getOutputPhotoMosaicFile(Context context) {
        String filePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/fvmobile/";
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        if (getSDCardPath() == null) {
            return filePath + "IMG" + timeStamp + "mosaic.jpg";
        }
        String parentPath = getParentPath(context);
        String filePath2 = parentPath + "IMG" + timeStamp + "mosaic.jpg";
        return filePath2;
    }

    public static String getOutputPhotoMosaicFileCatch(Context context) {
        String filePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/fvmobile/Catch/";
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        if (getSDCardPath() == null) {
            return filePath + "IMG" + timeStamp + "mosaic.jpg";
        }
        String parentPath = getParentPath(context);
        String filePath2 = parentPath + "IMG" + timeStamp + "mosaic.jpg";
        return filePath2;
    }

    public static Bitmap rotateBitmapJudgment(Context context, Bitmap bitmap) {
        int orientation = ScreenOrientationUtil.getInstance().getOrientation();
        int lensMode = ((Integer) SPUtils.get(context, "camera_lens_mode", 10102)).intValue();
        if (lensMode == 10102) {
            if (orientation != 0) {
                if (orientation == 90) {
                    return rotateBitmap(bitmap, 90);
                }
                if (orientation == 180) {
                    return rotateBitmap(bitmap, 180);
                }
                return rotateBitmap(bitmap, -90);
            }
            return bitmap;
        }
        int longExposure = ((Integer) SPUtils.get(context, "long_exposure_mode", 106205)).intValue();
        int beautyMode = ((Integer) SPUtils.get(context, "beauty_mode", 10401)).intValue();
        int filterMode = ((Integer) SPUtils.get(context, "filter_mode", 10300)).intValue();
        if (longExposure != 106205 || beautyMode == 10400 || filterMode != 10300) {
            if (orientation != 0) {
                if (orientation == 90) {
                    return rotateBitmap(bitmap, 90);
                }
                if (orientation == 180) {
                    return rotateBitmap(bitmap, 180);
                }
                return rotateBitmap(bitmap, -90);
            }
            return bitmap;
        }
        if (orientation != 0) {
            if (orientation == 90) {
                return rotateBitmap(bitmap, -90);
            }
            if (orientation == 180) {
                return rotateBitmap(bitmap, 180);
            }
            return rotateBitmap(bitmap, 90);
        }
        return bitmap;
    }

    public static Bitmap rotateBitmap(Bitmap bitmap, int degrees) {
        if (degrees == 0 || bitmap == null) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.setRotate(degrees, bitmap.getWidth() / 2, bitmap.getHeight() / 2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        if (bitmap != null) {
            bitmap.recycle();
            return bitmapCreateBitmap;
        }
        return bitmapCreateBitmap;
    }

    public static void dealAngle(int orientation, View... views) {
        switch (preOritation) {
            case 0:
                switch (orientation) {
                    case 90:
                        viewRotation(-90, views);
                        break;
                    case 180:
                        viewRotation(-180, views);
                        break;
                    case 270:
                        viewRotation(90, views);
                        break;
                }
                break;
            case 90:
                switch (orientation) {
                    case 0:
                        viewRotation(90, views);
                        break;
                    case 180:
                        viewRotation(-90, views);
                        break;
                    case 270:
                        viewRotation(-180, views);
                        break;
                }
                break;
            case 180:
                switch (orientation) {
                    case 0:
                        viewRotation(-180, views);
                        break;
                    case 90:
                        viewRotation(90, views);
                        break;
                    case 270:
                        viewRotation(-90, views);
                        break;
                }
                break;
            case 270:
                switch (orientation) {
                    case 0:
                        viewRotation(-90, views);
                        break;
                    case 90:
                        viewRotation(-180, views);
                        break;
                    case 180:
                        viewRotation(90, views);
                        break;
                }
                break;
        }
        preOritation = orientation;
    }

    private static void viewRotation(int angle, View... views) {
        for (View view : views) {
            startRotation(view, angle);
        }
    }

    private static void startRotation(View view, int angle) {
        mEndAngle = mStartAngle + angle;
        ObjectAnimator animator = ObjectAnimator.ofFloat(view, "rotation", mStartAngle, mEndAngle);
        animator.setDuration(300L);
        animator.setInterpolator(new LinearInterpolator());
        animator.start();
        animator.addListener(new C09051());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utility.Util$1 */
    static class C09051 extends AnimatorListenerAdapter {
        C09051() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            super.onAnimationEnd(animation);
            Util.mStartAngle = Util.mEndAngle;
        }
    }

    public static void deleteCatchPictrue() {
        File[] files;
        File catchPictrueDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "/fvmobile/Catch/");
        if (catchPictrueDir.exists() && (files = catchPictrueDir.listFiles()) != null && files.length > 0) {
            for (File file : files) {
                file.delete();
            }
        }
    }

    public static String saveBitmapToDrawablePath() {
        String filePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM) + "/fvmobile/Catch/";
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
        return filePath + "IMG" + timeStamp + ".jpg";
    }

    public static List getScaleShutter(Range<Long> range) {
        return null;
    }

    public static int getDrawScalePaint(int k2) {
        List<String> list = new ArrayList<>(Arrays.asList("2", "3", "4", "5", "6", "8", "10", "11", "13", "15", "20", "23", "24", "25", "30", "40", "45", "48", "50", "60", "72", "80", "90", "100", "120", "125", "150", "160", "180", "200", "240", "250", "300", "320", "350", "360", "400", "480", "500", "600", "640", "720", "750", "800", "1000", "1200", "1250", "1500", "1600", "2000", "2400", "2500", "3000", "3200", "3600", "4000", "4800", "5000", "6000", "7000", "7200", "8000"));
        int title = Integer.parseInt(list.get((k2 / 10) - 1));
        return title;
    }

    public static int getDrawScaleISOPaint(int k2) {
        List<String> list = CameraUtils.getScaleIsoList();
        int title = Integer.parseInt(list.get((k2 / 10) - 1));
        return title;
    }

    public static int getDrawScaleShutterNumNear(int k3) {
        int min;
        int nearNum = k3;
        List<String> list = new ArrayList<>(Arrays.asList("2", "3", "4", "5", "6", "8", "10", "11", "13", "15", "20", "23", "24", "25", "30", "40", "45", "48", "50", "60", "72", "80", "90", "100", "120", "125", "150", "160", "180", "200", "240", "250", "300", "320", "350", "360", "400", "480", "500", "600", "640", "720", "750", "800", "1000", "1200", "1250", "1500", "1600", "2000", "2400", "2500", "3000", "3200", "3600", "4000", "4800", "5000", "6000", "7000", "7200", "8000"));
        if (k3 <= 20) {
            nearNum = 20;
        } else if (k3 >= 8000) {
            nearNum = 8000;
        } else {
            for (int i = 0; i < list.size(); i++) {
                int getNearMax = Integer.valueOf(list.get(i)).intValue();
                if (k3 < getNearMax) {
                    int max = Integer.valueOf(list.get(i)).intValue();
                    int cen = Integer.valueOf(list.get(i - 1)).intValue();
                    if (i >= 2) {
                        min = Integer.valueOf(list.get(i - 2)).intValue();
                    } else {
                        min = 0;
                    }
                    int maxMinFour = (max - min) / 4;
                    if (k3 - cen > maxMinFour) {
                        nearNum = max;
                    } else {
                        nearNum = cen;
                    }
                    if (k3 == cen) {
                        nearNum = cen;
                        break;
                    }
                    if (k3 != max) {
                        break;
                    }
                    nearNum = max;
                    break;
                }
            }
        }
        int nearI = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (Integer.valueOf(list.get(i2)).intValue() == nearNum) {
                nearI = i2;
                break;
            }
        }
        return nearI + 1;
    }

    public static int getDrawScaleISONumNear(int k3) {
        int min;
        int nearNum = k3;
        new ArrayList(Arrays.asList("29", "40", "50", "64", "80", "100", "125", "160", "200", "250", "320", "400", "500", "640", "800", "1000", "1250", "1600", "1856", "2000", "2200", "2300"));
        List<String> list = CameraUtils.getScaleIsoList();
        if (list.size() == 0 || list == null || list.isEmpty()) {
            list = new ArrayList<>(Arrays.asList("29", "40", "50", "64", "80", "100", "125", "160", "200", "250", "320", "400", "500", "640", "800", "1000", "1250", "1600", "1856", "2000", "2200", "2300"));
        }
        if (list != null && !list.isEmpty() && list != null && list.get(0) != null) {
            int firstNum = Integer.valueOf(list.get(0)).intValue();
            if (k3 <= firstNum) {
                nearNum = firstNum;
            } else if (k3 >= 2300) {
                nearNum = 2300;
            } else {
                for (int i = 0; i < list.size(); i++) {
                    int getNearMax = Integer.valueOf(list.get(i)).intValue();
                    if (k3 < getNearMax) {
                        int max = Integer.valueOf(list.get(i)).intValue();
                        int cen = Integer.valueOf(list.get(i - 1)).intValue();
                        if (i >= 2) {
                            min = Integer.valueOf(list.get(i - 2)).intValue();
                        } else {
                            min = 0;
                        }
                        int maxMinFour = (max - min) / 4;
                        if (k3 - cen > maxMinFour) {
                            nearNum = max;
                        } else {
                            nearNum = cen;
                        }
                        if (k3 == cen) {
                            nearNum = cen;
                            break;
                        }
                        if (k3 != max) {
                            break;
                        }
                        nearNum = max;
                        break;
                    }
                }
            }
        }
        int nearI = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (Integer.valueOf(list.get(i2)).intValue() == nearNum) {
                nearI = i2;
                break;
            }
        }
        return nearI + 1;
    }

    public static int getDrawScaleEVPaint(int k2) {
        List<String> list = new ArrayList<>(Arrays.asList("-8", "-7", "-6", "-5", "-4", "-3", "-2", "-1", "0", "1", "2", "3", "4", "5", "6", "7", "8"));
        int title = Integer.parseInt(list.get(k2 / 10));
        return title;
    }

    public static int getDrawScaleWBPaint(int k2) {
        List<String> list = new ArrayList<>(Arrays.asList("2000", "3000", "4000", "5000", "6000", "7000", "8000"));
        int title = Integer.parseInt(list.get((k2 / 10) - 1));
        return title;
    }

    public static int getDrawScaleMFMax() {
        double mfMax = CameraUtils.getScaleScrollViewMFMaxNums();
        int mf = (int) (10.0d * mfMax);
        int m = (mf / 10) * 10;
        return m;
    }

    public static int getDrawScaleWBMax() {
        double mfMax = CameraUtils.getScaleScrollViewWBMaxNums();
        int mf = (int) (100.0d * mfMax);
        int m = (mf / 10) * 10;
        return m;
    }

    public static int getDrawScaleEVMax() {
        double mfMax = CameraUtils.getScaleScrollViewEVMaxNums() * 2.0d;
        int mf = (int) (10.0d * mfMax);
        int m = (mf / 10) * 10;
        return m;
    }

    public static int getDrawScaleWTMax() {
        double mfMax = CameraUtils.getScaleScrollViewWTMaxNums();
        int mf = (int) (10.0d * mfMax);
        int i = (mf / 10) * 10;
        return mf;
    }

    public static double setDrawScaleMFGrid(float focusMax, int sca) {
        double focus = focusMax;
        double re = (((double) sca) * focus) / 100.0d;
        return re;
    }

    public static boolean versionRelease() {
        String ver = Build.VERSION.RELEASE;
        String release = filterNumber(ver);
        int re = Integer.valueOf(release).intValue();
        if (re < 10) {
            re *= 1000;
        } else if (re < 100) {
            re *= 100;
        } else if (re < 1000) {
            re *= 10;
        }
        if (re < 8000) {
            return false;
        }
        return true;
    }

    public static String filterNumber(String number) {
        return number.replaceAll("[^(0-9)]", "");
    }

    public static String getSDCardPath() {
        String path = null;
        try {
            File file = new File("storage");
            if (!file.exists()) {
                return null;
            }
            String[] list = file.list();
            if (list == null) {
                return "";
            }
            for (int i = 0; i < list.length; i++) {
                if (list[i].indexOf("-") > 0) {
                    path = "/storage/" + list[i];
                    return path;
                }
                if (!"emulated".equals(list[i]) && !"self".equals(list[i])) {
                    path = "/storage/" + list[i];
                }
            }
            return path;
        } catch (Exception e) {
            e.printStackTrace();
            return path;
        }
    }

    public static String getParentPath(Context context) {
        if (getSDCardPath() != null) {
            String filePath = Environment.getExternalStorageDirectory().toString() + File.separator + "DCIM/fvmobile/";
            String parentPath = (String) SPUtils.get(context, "save_storage_sd_card_path", filePath);
            return parentPath;
        }
        String parentPath2 = IntentKey.FILE_PATH;
        return parentPath2;
    }

    public static void updataMediaStore(Context context, File file) {
        if (Build.VERSION.SDK_INT >= 19) {
            String[] paths = {Environment.getExternalStorageDirectory().toString()};
            MediaScannerConnection.scanFile(context, paths, null, null);
            MediaScannerConnection.scanFile(context, new String[]{file.getAbsolutePath()}, null, new C09062());
            return;
        }
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_MOUNTED", Uri.parse("file://" + Environment.getExternalStorageDirectory())));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utility.Util$2 */
    static class C09062 implements MediaScannerConnection.OnScanCompletedListener {
        C09062() {
        }

        @Override // android.media.MediaScannerConnection.OnScanCompletedListener
        public void onScanCompleted(String path, Uri uri) {
        }
    }

    public static boolean isPhoneCanCharge(Context context) {
        boolean canCharge = false;
        ArrayList<String> tempGetList = (ArrayList) SPUtils.getDataList(context, "ptz_fm300_can_charge_by_wireless_list");
        String brand = Build.BRAND;
        String model = Build.MODEL;
        if (brand != null && model != null && tempGetList != null) {
            for (String tempModel : tempGetList) {
                String[] canChargeModelInfo = tempModel.split(",");
                if (brand.equals(canChargeModelInfo[0]) && model.equals(canChargeModelInfo[1])) {
                    canCharge = true;
                }
            }
        }
        return canCharge;
    }

    public static boolean isSupportWirelessCharge(Context context) {
        int upportWirelessChargeState = ((Integer) SPUtil.getParam(context, "save_storage_path", 0)).intValue();
        return upportWirelessChargeState == 1;
    }
}
