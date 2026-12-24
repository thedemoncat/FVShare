package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.os.Bundle;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.fragment.ImagePagerFragment;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;

/* JADX INFO: loaded from: classes33.dex */
public class LookAllSceneryPhotoActivity extends AppCompatActivity implements OnDataChangeObserver, View.OnClickListener {

    @Bind({2131755360})
    ImageView act_look_all_scenery_photo_close;
    private Activity activity;
    private ImagePagerFragment pagerFragment;
    private String pathOne;
    private String pathTwo;
    private List<String> paths = new ArrayList();
    private List<String> strings;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.activity = this;
        setContentView(2130968640);
        ButterKnife.bind(this);
        getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
        Util.setFullScreen(this);
        BaseActivityManager.getActivityManager().pushActivity(this);
        CameraUtils.setFullShotIng(false);
        this.act_look_all_scenery_photo_close.setOnClickListener(this);
        DataChangeNotification.getInstance().addObserver(IssueKey.LOOK_PHOTO_TOP_BUTTOM, this);
        int currentItem = getIntent().getIntExtra("class_posion", 0);
        this.strings = getIntent().getStringArrayListExtra("class_json");
        this.pagerFragment = (ImagePagerFragment) getSupportFragmentManager().findFragmentById(2131755127);
        this.pagerFragment.setPhotos(this.strings, currentItem);
        updateActionBarTitle();
        this.pagerFragment.getViewPager().addOnPageChangeListener(new C06321());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.LookAllSceneryPhotoActivity$1 */
    class C06321 extends ViewPager.SimpleOnPageChangeListener {
        C06321() {
        }

        @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            Log.e("LookPhoto:======", position + "");
            LookAllSceneryPhotoActivity.this.updateActionBarTitle();
        }
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        Util.setFullScreen(this);
    }

    public void updateActionBarTitle() {
        this.pathTwo = this.strings.get(this.pagerFragment.getViewPager().getCurrentItem());
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755360:
                finish();
                break;
        }
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        if (issue.equals(IssueKey.LOOK_PHOTO_TOP_BUTTOM)) {
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
    }
}
