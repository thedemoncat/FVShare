package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.Toast;
import android.widget.VideoView;
import com.umeng.analytics.MobclickAgent;
import java.io.File;

/* JADX INFO: loaded from: classes33.dex */
public class VideoViewActivity extends Activity {
    private Button btn_pause;
    private Button btn_play;
    private Button btn_replay;
    private Button btn_stop;
    private boolean isPlaying;
    private SeekBar seekBar;
    private String video_path;
    private VideoView vv_video;
    private final String TAG = "main";
    private SeekBar.OnSeekBarChangeListener change = new C06781();
    private View.OnClickListener click = new ViewOnClickListenerC06792();

    public static Intent createIntent(Context context, String video_path) {
        Intent intent = new Intent(context, (Class<?>) VideoViewActivity.class);
        intent.putExtra("video_path", video_path);
        return intent;
    }

    private void parseIntent() {
        Intent intent = getIntent();
        this.video_path = intent.getStringExtra("video_path");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968667);
        parseIntent();
        this.seekBar = (SeekBar) findViewById(2131755555);
        this.vv_video = (VideoView) findViewById(2131755554);
        this.btn_play = (Button) findViewById(2131755556);
        this.btn_pause = (Button) findViewById(2131755557);
        this.btn_replay = (Button) findViewById(2131755558);
        this.btn_stop = (Button) findViewById(2131755559);
        this.btn_play.setOnClickListener(this.click);
        this.btn_pause.setOnClickListener(this.click);
        this.btn_replay.setOnClickListener(this.click);
        this.btn_stop.setOnClickListener(this.click);
        this.seekBar.setOnSeekBarChangeListener(this.change);
        play(0);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoViewActivity$1 */
    class C06781 implements SeekBar.OnSeekBarChangeListener {
        C06781() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            seekBar.getProgress();
            if (VideoViewActivity.this.vv_video != null && VideoViewActivity.this.vv_video.isPlaying()) {
                VideoViewActivity.this.vv_video.seekTo(10000);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoViewActivity$2 */
    class ViewOnClickListenerC06792 implements View.OnClickListener {
        ViewOnClickListenerC06792() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            switch (v.getId()) {
                case 2131755556:
                    VideoViewActivity.this.play(0);
                    break;
                case 2131755557:
                    VideoViewActivity.this.pause();
                    break;
                case 2131755558:
                    VideoViewActivity.this.replay();
                    break;
                case 2131755559:
                    VideoViewActivity.this.stop();
                    break;
            }
        }
    }

    protected void play(int msec) {
        Log.i("main", " 获取视频文件地址");
        String path = this.video_path;
        File file = new File(path);
        if (!file.exists()) {
            Toast.makeText(this, "视频文件路径错误", 0).show();
            return;
        }
        Log.i("main", "指定视频源路径");
        this.vv_video.setVideoPath(file.getAbsolutePath());
        Log.i("main", "开始播放");
        this.vv_video.start();
        this.vv_video.seekTo(msec);
        this.seekBar.setMax(this.vv_video.getDuration());
        new C06803().start();
        this.btn_play.setEnabled(false);
        this.vv_video.setOnCompletionListener(new C06814());
        this.vv_video.setOnErrorListener(new C06825());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoViewActivity$3 */
    class C06803 extends Thread {
        C06803() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                VideoViewActivity.this.isPlaying = true;
                while (VideoViewActivity.this.isPlaying) {
                    int current = VideoViewActivity.this.vv_video.getCurrentPosition();
                    Log.e("-----------------", "----------current-----" + current);
                    VideoViewActivity.this.seekBar.setProgress(current / 1000);
                    sleep(500L);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoViewActivity$4 */
    class C06814 implements MediaPlayer.OnCompletionListener {
        C06814() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            VideoViewActivity.this.btn_play.setEnabled(true);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoViewActivity$5 */
    class C06825 implements MediaPlayer.OnErrorListener {
        C06825() {
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mp, int what, int extra) {
            VideoViewActivity.this.play(0);
            VideoViewActivity.this.isPlaying = false;
            return false;
        }
    }

    protected void replay() {
        if (this.vv_video != null && this.vv_video.isPlaying()) {
            this.vv_video.seekTo(0);
            Toast.makeText(this, "重新播放", 0).show();
            this.btn_pause.setText("暂停");
        } else {
            this.isPlaying = false;
            play(0);
        }
    }

    protected void pause() {
        if (this.btn_pause.getText().toString().trim().equals("继续")) {
            this.btn_pause.setText("暂停");
            this.vv_video.start();
            Toast.makeText(this, "继续播放", 0).show();
        } else if (this.vv_video != null && this.vv_video.isPlaying()) {
            this.vv_video.pause();
            this.btn_pause.setText("继续");
            Toast.makeText(this, "暂停播放", 0).show();
        }
    }

    protected void stop() {
        if (this.vv_video != null && this.vv_video.isPlaying()) {
            this.vv_video.stopPlayback();
            this.btn_play.setEnabled(true);
            this.isPlaying = false;
        }
    }

    @Override // android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }
}
