package com.freevisiontech.mediaproclib;

import android.media.MediaRecorder;
import android.util.Log;
import java.io.File;

/* JADX INFO: loaded from: classes33.dex */
public class MediaRecorderUtil {
    private static final String UPDATE_TAG = "update_tag";
    private MediaRecorder mediarecorder = null;
    private String recordFilePath = null;
    private RecorderThread recorderThread = null;

    public void recorderStart(String savepath) {
        this.recordFilePath = savepath;
        this.recorderThread = new RecorderThread();
        this.recorderThread.start();
    }

    public void recorderSave() {
        if (this.mediarecorder != null) {
            this.mediarecorder.stop();
            this.mediarecorder.release();
            this.mediarecorder = null;
            if (this.recorderThread != null) {
                this.recorderThread = null;
            }
            Log.e("update_tag", "Thread stop voice and save...");
        }
    }

    class RecorderThread extends Thread {
        RecorderThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            try {
                File file = new File(MediaRecorderUtil.this.recordFilePath);
                if (MediaRecorderUtil.this.mediarecorder == null) {
                    MediaRecorderUtil.this.mediarecorder = new MediaRecorder();
                }
                MediaRecorderUtil.this.mediarecorder.setAudioSource(1);
                MediaRecorderUtil.this.mediarecorder.setOutputFormat(6);
                MediaRecorderUtil.this.mediarecorder.setAudioEncoder(3);
                MediaRecorderUtil.this.mediarecorder.setOutputFile(file.getAbsolutePath());
                MediaRecorderUtil.this.mediarecorder.prepare();
                MediaRecorderUtil.this.mediarecorder.start();
                Log.e("update_tag", "Thread start voice...");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
