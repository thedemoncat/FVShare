package com.freevisiontech.fvmobile.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.freevisiontech.fvmobile.utils.ShareUtil;
import com.freevisiontech.fvmobile.widget.FVLookVideoMessageDialog;
import com.freevisiontech.fvmobile.widget.FVPhotoVideoDeleteDialog;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import com.p004ny.ijk.upplayer.utils.UpEvent;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.fragment.ImagePagerFragment;
import me.iwf.photopicker.utils.PpEvent;
import me.iwf.photopicker.utils.PpEventConstant;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class PlayVideoActivity extends AppCompatActivity implements View.OnClickListener, OnDataChangeObserver {

    @Bind({2131756083})
    LinearLayout act_layout_file_buttom;

    @Bind({2131756126})
    RelativeLayout act_look_photo_title;
    private int currentItem;
    private FVLookVideoMessageDialog fVLookVideoMessageDialog;
    private FVPhotoVideoDeleteDialog fVPhotoVideoDeleteDialog;

    @Bind({2131755249})
    ImageView img_back;

    @Bind({2131756129})
    ImageView img_right;
    private Boolean lookYesOrNo;
    private Context mContext;
    private MyCountDownTimer mMyCountDownTimer;
    private TextView mPhotoSave;
    private ImagePagerFragment pagerFragment;
    private String pathTwo;
    private int position;
    private int positionItem;
    private ShareUtil shareUtil;
    private List<String> strings;
    private TextView textView;

    @Bind({2131756084})
    ImageButton text_main_chuangzuo;

    @Bind({2131755374})
    ImageButton text_main_delete;

    @Bind({2131755243})
    ImageButton text_main_share;

    @Bind({2131756127})
    TextView tv_center_title;
    private List<String> paths = new ArrayList();
    private boolean mIsPlaying = false;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968658);
        ButterKnife.bind(this);
        this.img_back.setVisibility(0);
        this.img_back.setOnClickListener(this);
        this.shareUtil = new ShareUtil(this);
        this.lookYesOrNo = true;
        this.mContext = this;
        Util.setFullScreen(this);
        BaseActivityManager.getActivityManager().pushActivity(this);
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_PLAY, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.LOOK_VIDEO_TOP_BUTTOM, this);
        CameraUtils.setHasTakePhotoOrVideo(false);
        this.textView = (TextView) findViewById(2131755361);
        this.mPhotoSave = (TextView) findViewById(2131755362);
        this.mPhotoSave.setOnClickListener(this);
        this.text_main_chuangzuo.setOnClickListener(this);
        this.img_right.setVisibility(0);
        this.img_right.setImageResource(2130903043);
        this.img_right.setOnClickListener(this);
        this.currentItem = getIntent().getIntExtra("class_posion", 0);
        this.strings = getIntent().getStringArrayListExtra("class_json");
        boolean showTextView = getIntent().getBooleanExtra("show_textview", true);
        if (showTextView) {
            this.textView.setVisibility(0);
        } else {
            this.textView.setVisibility(8);
        }
        this.textView.setVisibility(8);
        this.paths.clear();
        for (String str : this.strings) {
            if (str != null && str.length() > 0) {
                String parentPath = (String) SPUtils.get(this, "save_storage_sd_card_path", IntentKey.FILE_PATH);
                if (!parentPath.contains("-")) {
                    this.paths.add(IntentKey.FILE_PATH + str);
                } else {
                    this.paths.add(Util.getParentPath(this) + str);
                }
            }
        }
        this.pagerFragment = (ImagePagerFragment) getSupportFragmentManager().findFragmentById(2131755127);
        this.pagerFragment.setPhotos(this.paths, this.currentItem);
        Log.e("ViltaX", "LookPhoto:======pagerFragment.setPhotos(paths, currentItem):" + this.paths.size() + this.paths.get(0));
        PpEventConstant.FM210_VIDEO_POSITION = this.currentItem;
        updateActionBarTitle();
        this.pagerFragment.getViewPager().addOnPageChangeListener(new C06621());
        this.text_main_share.setOnClickListener(new ViewOnClickListenerC06632());
        this.text_main_delete.setOnClickListener(new ViewOnClickListenerC06643());
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
            this.mMyCountDownTimer = new MyCountDownTimer(3000L, 1000L);
            this.mMyCountDownTimer.start();
        } else {
            this.mMyCountDownTimer = new MyCountDownTimer(3000L, 1000L);
            this.mMyCountDownTimer.start();
        }
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.fVLookVideoMessageDialog = new FVLookVideoMessageDialog(this, this.pathTwo);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PlayVideoActivity$1 */
    class C06621 extends ViewPager.SimpleOnPageChangeListener {
        C06621() {
        }

        @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            PlayVideoActivity.this.updateActionBarTitle();
        }

        @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            super.onPageScrollStateChanged(state);
        }

        @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            super.onPageSelected(position);
            Log.e("ViltaX", "LookPhoto:======onPageSelected position:  " + position);
            PpEventConstant.FM210_VIDEO_POSITION = position;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PlayVideoActivity$2 */
    class ViewOnClickListenerC06632 implements View.OnClickListener {
        ViewOnClickListenerC06632() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            String basePath;
            String parentPath = (String) SPUtils.get(PlayVideoActivity.this.mContext, "save_storage_sd_card_path", IntentKey.FILE_PATH);
            if (parentPath.contains("-")) {
                basePath = Util.getParentPath(PlayVideoActivity.this.mContext);
            } else {
                basePath = IntentKey.FILE_PATH;
            }
            File fileVideo = new File(basePath + PlayVideoActivity.this.pathTwo);
            PlayVideoActivity.this.shareUtil.shareVideo(null, null, fileVideo);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PlayVideoActivity$3 */
    class ViewOnClickListenerC06643 implements View.OnClickListener {
        ViewOnClickListenerC06643() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            PlayVideoActivity.this.fVPhotoVideoDeleteDialog = new FVPhotoVideoDeleteDialog(PlayVideoActivity.this);
            PlayVideoActivity.this.fVPhotoVideoDeleteDialog.show();
            PlayVideoActivity.this.fVPhotoVideoDeleteDialog.setButtonOnClick(new AnonymousClass1());
            PlayVideoActivity.this.fVPhotoVideoDeleteDialog.setButtonSureOnClick(new AnonymousClass2());
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PlayVideoActivity$3$1, reason: invalid class name */
        class AnonymousClass1 implements FVPhotoVideoDeleteDialog.CheckButtonOnclick {
            AnonymousClass1() {
            }

            @Override // com.freevisiontech.fvmobile.widget.FVPhotoVideoDeleteDialog.CheckButtonOnclick
            public void onClick(View view) {
                PlayVideoActivity.this.fVPhotoVideoDeleteDialog.finish();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PlayVideoActivity$3$2, reason: invalid class name */
        class AnonymousClass2 implements FVPhotoVideoDeleteDialog.CheckButtonSureOnclick {
            AnonymousClass2() {
            }

            @Override // com.freevisiontech.fvmobile.widget.FVPhotoVideoDeleteDialog.CheckButtonSureOnclick
            public void onClick(View view) {
                String basePath;
                String parentPath = (String) SPUtils.get(PlayVideoActivity.this.mContext, "save_storage_sd_card_path", IntentKey.FILE_PATH);
                if (parentPath.contains("-")) {
                    basePath = Util.getParentPath(PlayVideoActivity.this.mContext);
                } else {
                    basePath = IntentKey.FILE_PATH;
                }
                File fileVideo = new File(basePath + PlayVideoActivity.this.pathTwo);
                if (fileVideo != null) {
                    fileVideo.delete();
                    PlayVideoActivity.this.fVPhotoVideoDeleteDialog.finish();
                    CameraUtils.setHasTakePhotoOrVideo(true);
                    Util.updataMediaStore(PlayVideoActivity.this.mContext, fileVideo);
                    PlayVideoActivity.this.fVPhotoVideoDeleteDialog.finish();
                    if (PlayVideoActivity.this.paths.size() > 0) {
                        PlayVideoActivity.this.paths.remove(PlayVideoActivity.this.position);
                        PlayVideoActivity.this.strings.remove(PlayVideoActivity.this.position);
                    }
                    if (PlayVideoActivity.this.paths.size() > 0) {
                        PlayVideoActivity.this.pagerFragment.setPhotos(PlayVideoActivity.this.paths, PlayVideoActivity.this.position);
                        PlayVideoActivity.this.updateActionBarTitle();
                    } else {
                        PlayVideoActivity.this.finish();
                    }
                }
            }
        }
    }

    public void updateActionBarTitle() {
        this.position = this.pagerFragment.getViewPager().getCurrentItem();
        this.positionItem = this.pagerFragment.getViewPager().getCurrentItem();
        this.pathTwo = this.strings.get(this.positionItem);
        this.textView.setText((this.positionItem + 1) + "/" + this.pagerFragment.getPaths().size());
        this.tv_center_title.setText((this.positionItem + 1) + "/" + this.pagerFragment.getPaths().size());
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
            this.mMyCountDownTimer = new MyCountDownTimer(3000L, 1000L);
            this.mMyCountDownTimer.start();
        } else {
            this.mMyCountDownTimer = new MyCountDownTimer(3000L, 1000L);
            this.mMyCountDownTimer.start();
        }
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        if (IssueKey.VIDEO_PLAY.equals(issue)) {
            this.paths.get(this.positionItem);
            startActivity(ControllerActivity.createIntent(this, this.paths, String.valueOf(this.positionItem)));
        } else if (issue.equals(IssueKey.LOOK_VIDEO_TOP_BUTTOM)) {
            if (this.lookYesOrNo.booleanValue()) {
                this.lookYesOrNo = false;
                setTopButtomGoneAndVisible(this.lookYesOrNo);
            } else {
                this.lookYesOrNo = true;
                setTopButtomGoneAndVisible(this.lookYesOrNo);
            }
        }
    }

    private void setTopButtomGoneAndVisible(Boolean display) {
        Util.setFullScreen(this);
        String look = getSharedPreferences("user", 0).getString("camera", "");
        if (look.equals("1")) {
            if (display.booleanValue()) {
                RelativeLayout act_look_photo_title = (RelativeLayout) findViewById(2131756126);
                LinearLayout act_layout_file_buttom = (LinearLayout) findViewById(2131756083);
                act_look_photo_title.setVisibility(0);
                act_layout_file_buttom.setVisibility(0);
                if (this.mMyCountDownTimer != null) {
                    this.mMyCountDownTimer.cancel();
                    this.mMyCountDownTimer = new MyCountDownTimer(3000L, 1000L);
                    this.mMyCountDownTimer.start();
                    return;
                } else {
                    this.mMyCountDownTimer = new MyCountDownTimer(3000L, 1000L);
                    this.mMyCountDownTimer.start();
                    return;
                }
            }
            RelativeLayout act_look_photo_title2 = (RelativeLayout) findViewById(2131756126);
            LinearLayout act_layout_file_buttom2 = (LinearLayout) findViewById(2131756083);
            act_look_photo_title2.setVisibility(8);
            act_layout_file_buttom2.setVisibility(8);
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() throws Throwable {
        super.onResume();
        Util.setFullScreen(this);
        MobclickAgent.onResume(this);
        this.mIsPlaying = false;
        BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
        this.mIsPlaying = true;
        BleByteUtil.setPTZParameters((byte) 71, (byte) 0);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        Util.setFullScreen(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        String basePath;
        switch (v.getId()) {
            case 2131755249:
                finish();
                break;
            case 2131756084:
                if (this.pathTwo.substring(this.pathTwo.length() - 10, this.pathTwo.length() - 4).equals("yidong") || this.pathTwo.substring(this.pathTwo.length() - 13, this.pathTwo.length() - 4).equals("TimeLapse")) {
                    Toast.makeText(this, 2131296355, 0).show();
                } else {
                    List list = new ArrayList();
                    String parentPath = (String) SPUtils.get(this, "save_storage_sd_card_path", IntentKey.FILE_PATH);
                    if (!parentPath.contains("-")) {
                        basePath = IntentKey.FILE_PATH;
                    } else {
                        basePath = Util.getParentPath(this);
                    }
                    list.add(basePath + this.pathTwo);
                    startActivity(VideoEditingActivity.createIntent(this, list));
                }
                break;
            case 2131756129:
                this.fVLookVideoMessageDialog.updatePath(this.pathTwo);
                this.fVLookVideoMessageDialog.show();
                break;
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
        }
        ButterKnife.unbind(this);
        BaseActivityManager.getActivityManager().popActivityOne(PlayVideoActivity.class);
        if (CameraUtils.getHasTakePhotoOrVideo()) {
            DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_VIDEO_DEIETE);
            CameraUtils.setHasTakePhotoOrVideo(false);
        }
        DataChangeNotification.getInstance().removeObserver(this);
        EventBus.getDefault().unregister(this);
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
            RelativeLayout act_look_photo_title = (RelativeLayout) PlayVideoActivity.this.findViewById(2131756126);
            LinearLayout act_layout_file_buttom = (LinearLayout) PlayVideoActivity.this.findViewById(2131756083);
            act_look_photo_title.setVisibility(8);
            act_layout_file_buttom.setVisibility(8);
            PlayVideoActivity.this.lookYesOrNo = false;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    protected void receiveEvent(Event event) {
        switch (event.getCode()) {
            case 119:
                byte[] value = (byte[]) event.getData();
                if ((value[0] & 255) == 90) {
                    processDataForX(value);
                }
                break;
        }
    }

    private void processDataForX(byte[] value) {
        if ((value[0] & 255) == 90) {
            if ((value[1] & 255) == 70) {
                ViseLog.m1222e("ViltaX--0x46--data--" + getLocalClassName() + HexUtil.encodeHexStr(value));
                switch (value[2] & 255) {
                    case 1:
                        ViseLog.m1222e("ViltaX" + getLocalClassName() + "1：菜单键单击：菜单/返回--mIsPlaying--" + this.mIsPlaying);
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 1);
                        if (!this.mIsPlaying) {
                            finish();
                        } else {
                            EventBus.getDefault().post(new UpEvent(2457));
                        }
                        break;
                    case 2:
                        ViseLog.m1222e("ViltaX2：菜单键长按：回到拍照界面");
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 2);
                        startActivity(new Intent(this, (Class<?>) FVMainActivity.class));
                        finish();
                        break;
                    case 3:
                        ViseLog.m1222e("ViltaX" + getLocalClassName() + "3：确认键单击：确认/DISP--mIsPlaying--" + this.mIsPlaying);
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                        if (!this.mIsPlaying) {
                            EventBus.getDefault().post(new PpEvent(2184));
                        } else {
                            EventBus.getDefault().post(new UpEvent(1638));
                        }
                        break;
                }
            }
            if ((value[1] & 255) == 72) {
                switch (value[2] & 255) {
                    case 1:
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 1);
                        if (this.pagerFragment.getViewPager().getCurrentItem() < this.pagerFragment.getViewPager().getAdapter().getCount() - 1) {
                            int nextIndex = this.pagerFragment.getViewPager().getCurrentItem() + 1;
                            this.pagerFragment.getViewPager().setCurrentItem(nextIndex);
                        }
                        break;
                    case 2:
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 2);
                        if (this.pagerFragment.getViewPager().getCurrentItem() > 0) {
                            int lastIndex = this.pagerFragment.getViewPager().getCurrentItem() - 1;
                            this.pagerFragment.getViewPager().setCurrentItem(lastIndex);
                        }
                        break;
                }
            }
            if ((value[1] & 255) == 53) {
                int delta = ((value[2] << 0) & 255) + ((value[3] << 8) & 65280);
                if (delta > 32768) {
                    delta -= 65536;
                }
                if (this.mIsPlaying) {
                    if (delta < 0) {
                        EventBus.getDefault().post(new UpEvent(1911));
                    } else {
                        EventBus.getDefault().post(new UpEvent(1365));
                    }
                }
            }
        }
    }
}
