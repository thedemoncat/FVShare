package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.Toast;
import android.widget.VideoView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.utility.Util;
import com.umeng.analytics.MobclickAgent;
import java.io.File;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class ControllerActivity extends Activity implements View.OnClickListener {

    @Bind({2131755249})
    ImageView img_back;
    private MediaController mController;
    private MyCountDownTimer mMyCountDownTimer;
    private List<String> paths;
    private String photoPosition;
    private int pos;
    private int position;
    private VideoView vv_video;

    public static Intent createIntent(Context context, List<String> paths, String photoPosition) {
        Intent intent = new Intent(context, (Class<?>) ControllerActivity.class);
        intent.putStringArrayListExtra("paths", (ArrayList) paths);
        intent.putExtra("photoPosition", photoPosition);
        return intent;
    }

    private void parseIntent() {
        Intent intent = getIntent();
        this.paths = intent.getStringArrayListExtra("paths");
        this.photoPosition = intent.getStringExtra("photoPosition");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968621);
        ButterKnife.bind(this);
        parseIntent();
        this.position = Integer.valueOf(this.photoPosition).intValue();
        this.vv_video = (VideoView) findViewById(2131755248);
        playControllerVideo(this.position);
        this.img_back.setVisibility(0);
        this.img_back.setOnClickListener(this);
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().addFlags(1024);
        }
        hideBottomUIMenu();
    }

    protected void hideBottomUIMenu() {
        if (Build.VERSION.SDK_INT > 11 && Build.VERSION.SDK_INT < 19) {
            View v = getWindow().getDecorView();
            v.setSystemUiVisibility(8);
        } else if (Build.VERSION.SDK_INT >= 19) {
            View decorView = getWindow().getDecorView();
            decorView.setSystemUiVisibility(3846);
            getWindow().addFlags(134217728);
        }
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        playControllerVideo(this.position);
    }

    public static int getBottomStatusHeight(Context context) {
        int totalHeight = getDpi(context);
        int contentHeight = getScreenHeight(context);
        return totalHeight - contentHeight;
    }

    public static int getDpi(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        Display display = windowManager.getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            Method method = Class.forName("android.view.Display").getMethod("getRealMetrics", DisplayMetrics.class);
            method.invoke(display, displayMetrics);
            int dpi = displayMetrics.heightPixels;
            return dpi;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int getScreenHeight(Context context) {
        WindowManager wm = (WindowManager) context.getSystemService("window");
        DisplayMetrics outMetrics = new DisplayMetrics();
        wm.getDefaultDisplay().getMetrics(outMetrics);
        return outMetrics.heightPixels;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playControllerVideo(int position) {
        String videoPath = this.paths.get(position).toString();
        this.mController = new MediaController(this);
        File file = new File(videoPath);
        if (file.exists()) {
            this.vv_video.setVideoPath(file.getAbsolutePath());
            this.vv_video.setMediaController(this.mController);
            if (Util.getPhoneVirtualKey(this)) {
                int buttom = getBottomStatusHeight(this);
                this.mController.setPadding(0, 0, 0, buttom);
            }
            this.mController.setMediaPlayer(this.vv_video);
            this.vv_video.start();
            this.vv_video.seekTo(0);
            this.vv_video.setOnCompletionListener(new C05381());
            this.mController.setPrevNextListeners(new ViewOnClickListenerC05392(position), new ViewOnClickListenerC05403(position));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.ControllerActivity$1 */
    class C05381 implements MediaPlayer.OnCompletionListener {
        C05381() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            ControllerActivity.this.vv_video.seekTo(ControllerActivity.this.vv_video.getDuration());
            if (ControllerActivity.this.mMyCountDownTimer != null) {
                ControllerActivity.this.mMyCountDownTimer.cancel();
                ControllerActivity.this.mMyCountDownTimer = ControllerActivity.this.new MyCountDownTimer(1000L, 1000L);
                ControllerActivity.this.mMyCountDownTimer.start();
                return;
            }
            ControllerActivity.this.mMyCountDownTimer = ControllerActivity.this.new MyCountDownTimer(1000L, 1000L);
            ControllerActivity.this.mMyCountDownTimer.start();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.ControllerActivity$2 */
    class ViewOnClickListenerC05392 implements View.OnClickListener {
        final /* synthetic */ int val$position;

        ViewOnClickListenerC05392(int i) {
            this.val$position = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (this.val$position == ControllerActivity.this.paths.size() - 1) {
                Toast.makeText(ControllerActivity.this, 2131296387, 0).show();
                return;
            }
            if (this.val$position >= 0 && this.val$position < ControllerActivity.this.paths.size()) {
                ControllerActivity.this.pos = this.val$position + 1;
                ControllerActivity.this.vv_video.stopPlayback();
                ControllerActivity.this.playControllerVideo(ControllerActivity.this.pos);
            }
            Toast.makeText(ControllerActivity.this, 2131296389, 0).show();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.ControllerActivity$3 */
    class ViewOnClickListenerC05403 implements View.OnClickListener {
        final /* synthetic */ int val$position;

        ViewOnClickListenerC05403(int i) {
            this.val$position = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (this.val$position == 0) {
                Toast.makeText(ControllerActivity.this, 2131296388, 0).show();
                return;
            }
            if (this.val$position >= 0 && this.val$position < ControllerActivity.this.paths.size()) {
                ControllerActivity.this.pos = this.val$position - 1;
                ControllerActivity.this.vv_video.stopPlayback();
                ControllerActivity.this.playControllerVideo(ControllerActivity.this.pos);
            }
            Toast.makeText(ControllerActivity.this, 2131296390, 0).show();
        }
    }

    public int getStatusBarHeight() {
        int resourceId = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (resourceId <= 0) {
            return 0;
        }
        int result = getResources().getDimensionPixelSize(resourceId);
        return result;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755249:
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
        }
        this.vv_video.stopPlayback();
        this.vv_video = null;
        ButterKnife.unbind(this);
    }

    class MyCountDownTimer extends CountDownTimer {
        public MyCountDownTimer(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            ControllerActivity.this.finish();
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
