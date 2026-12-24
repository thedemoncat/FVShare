package com.freevisiontech.cameralib.utils;

import android.util.Log;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes33.dex */
public class LogFile {
    private static Boolean MYLOG_SWITCH = true;
    private static Boolean MYLOG_WRITE_TO_FILE = true;
    private static char MYLOG_TYPE = 'v';
    private static String MYLOG_PATH_SDCARD_DIR = "/sdcard/";
    private static int SDCARD_LOG_FILE_SAVE_DAYS = 0;
    private static String MYLOGFILEName = "Log.txt";
    private static SimpleDateFormat myLogSdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static SimpleDateFormat logfile = new SimpleDateFormat("yyyy-MM-dd");

    /* JADX INFO: renamed from: w */
    public static void m21w(String tag, Object msg) {
        log(tag, msg.toString(), 'w');
    }

    /* JADX INFO: renamed from: e */
    public static void m15e(String tag, Object msg) {
        log(tag, msg.toString(), 'e');
    }

    /* JADX INFO: renamed from: d */
    public static void m13d(String tag, Object msg) {
        log(tag, msg.toString(), 'd');
    }

    /* JADX INFO: renamed from: i */
    public static void m17i(String tag, Object msg) {
        log(tag, msg.toString(), 'i');
    }

    /* JADX INFO: renamed from: v */
    public static void m19v(String tag, Object msg) {
        log(tag, msg.toString(), 'v');
    }

    /* JADX INFO: renamed from: w */
    public static void m22w(String tag, String text) {
        log(tag, text, 'w');
    }

    /* JADX INFO: renamed from: e */
    public static void m16e(String tag, String text) {
        log(tag, text, 'e');
    }

    /* JADX INFO: renamed from: d */
    public static void m14d(String tag, String text) {
        log(tag, text, 'd');
    }

    /* JADX INFO: renamed from: i */
    public static void m18i(String tag, String text) {
        log(tag, text, 'i');
    }

    /* JADX INFO: renamed from: v */
    public static void m20v(String tag, String text) {
        log(tag, text, 'v');
    }

    private static void log(String tag, String msg, char level) {
        if (MYLOG_SWITCH.booleanValue()) {
            if ('e' == level && ('e' == MYLOG_TYPE || 'v' == MYLOG_TYPE)) {
                Log.e(tag, msg);
            } else if ('w' == level && ('w' == MYLOG_TYPE || 'v' == MYLOG_TYPE)) {
                Log.w(tag, msg);
            } else if ('d' == level && ('d' == MYLOG_TYPE || 'v' == MYLOG_TYPE)) {
                Log.d(tag, msg);
            } else if ('i' == level && ('d' == MYLOG_TYPE || 'v' == MYLOG_TYPE)) {
                Log.i(tag, msg);
            } else {
                Log.v(tag, msg);
            }
            if (MYLOG_WRITE_TO_FILE.booleanValue()) {
                writeLogtoFile(String.valueOf(level), tag, msg);
            }
        }
    }

    private static void writeLogtoFile(String mylogtype, String tag, String text) {
        Date nowtime = new Date();
        String needWriteFiel = logfile.format(nowtime);
        String needWriteMessage = myLogSdf.format(nowtime) + "    " + mylogtype + "    " + tag + "    " + text;
        File file = new File(MYLOG_PATH_SDCARD_DIR, needWriteFiel + MYLOGFILEName);
        try {
            FileWriter filerWriter = new FileWriter(file, true);
            BufferedWriter bufWriter = new BufferedWriter(filerWriter);
            bufWriter.write(needWriteMessage);
            bufWriter.newLine();
            bufWriter.close();
            filerWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void delFile() {
        String needDelFiel = logfile.format(getDateBefore());
        File file = new File(MYLOG_PATH_SDCARD_DIR, needDelFiel + MYLOGFILEName);
        if (file.exists()) {
            file.delete();
        }
    }

    private static Date getDateBefore() {
        Date nowtime = new Date();
        Calendar now = Calendar.getInstance();
        now.setTime(nowtime);
        now.set(5, now.get(5) - SDCARD_LOG_FILE_SAVE_DAYS);
        return now.getTime();
    }
}
