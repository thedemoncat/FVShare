package com.p004ny.ijk.upplayer.p005ui;

import android.content.res.Configuration;
import android.os.Bundle;
import android.support.v7.app.AppCompatActivity;
import android.view.MotionEvent;
import com.p004ny.ijk.upplayer.C1437R;
import com.p004ny.ijk.upplayer.media.IjkVideoView;
import com.p004ny.ijk.upplayer.media.PlayerManager;
import java.util.List;

/* JADX INFO: loaded from: classes39.dex */
public class PlayActivity extends AppCompatActivity {
    private PlayerManager mPlayerManager;
    private int mPosition;
    private IjkVideoView mVideoView;
    List<String> urls = null;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C1437R.layout.player_content);
        this.urls = getIntent().getStringArrayListExtra("urls");
        this.mPosition = getIntent().getIntExtra("position", 0);
        initVideo();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        if (this.mPlayerManager.gestureDetector.onTouchEvent(event)) {
            return true;
        }
        return super.onTouchEvent(event);
    }

    private void initVideo() {
        if (this.urls != null && this.urls.size() > 0) {
            this.mPlayerManager = new PlayerManager(this);
            this.mPlayerManager.live(false);
            this.mPlayerManager.setScaleType("fitparent");
            this.mPlayerManager.play(this.urls, this.mPosition);
        }
    }

    private void initView() {
        this.mVideoView = (IjkVideoView) findViewById(C1437R.id.up_player_view);
        this.mVideoView.setAspectRatio(0);
        this.mVideoView.start();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mPlayerManager.pause();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        this.mPlayerManager.onResume();
        super.onResume();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mPlayerManager.onDestroy();
    }
}
