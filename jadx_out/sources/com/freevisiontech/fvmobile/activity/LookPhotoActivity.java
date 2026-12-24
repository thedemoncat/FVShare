package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.provider.MediaStore;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.freevisiontech.fvmobile.widget.FVLookPhotoMessageDialog;
import com.freevisiontech.fvmobile.widget.FVPhotoVideoDeleteDialog;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.fragment.ImagePagerFragment;
import me.iwf.photopicker.utils.PpEvent;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class LookPhotoActivity extends AppCompatActivity implements OnDataChangeObserver, View.OnClickListener {

    @Bind({2131756083})
    LinearLayout act_layout_file_buttom;

    @Bind({2131756126})
    RelativeLayout act_look_photo_title;
    private Activity activity;
    private FVLookPhotoMessageDialog fVLookPhotoMessageDialog;
    private FVPhotoVideoDeleteDialog fVPhotoVideoDeleteDialog;

    @Bind({2131755249})
    ImageView img_back;

    @Bind({2131756129})
    ImageView img_right;
    private Boolean lookYesOrNo;
    private MyCountDownTimer mMyCountDownTimer;
    private TextView mPhotoSave;
    private ImagePagerFragment pagerFragment;
    private String pathOne;
    private String pathTwo;
    private List<String> paths = new ArrayList();
    private int position;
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

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.activity = this;
        setContentView(2130968641);
        ButterKnife.bind(this);
        Util.setFullScreen(this);
        BaseActivityManager.getActivityManager().pushActivity(this);
        this.shareUtil = new ShareUtil(this);
        this.lookYesOrNo = true;
        CameraUtils.setHasTakePhotoOrVideo(false);
        this.img_back.setVisibility(0);
        this.img_right.setVisibility(0);
        this.img_back.setOnClickListener(this);
        this.img_right.setImageResource(2130903043);
        this.img_right.setOnClickListener(this);
        this.textView = (TextView) findViewById(2131755361);
        this.mPhotoSave = (TextView) findViewById(2131755362);
        this.mPhotoSave.setOnClickListener(this);
        this.text_main_delete.setOnClickListener(this);
        this.text_main_chuangzuo.setOnClickListener(this);
        DataChangeNotification.getInstance().addObserver(IssueKey.LOOK_PHOTO_TOP_BUTTOM, this);
        int currentItem = getIntent().getIntExtra("class_posion", 0);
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
        this.pagerFragment.setPhotos(this.paths, currentItem);
        updateActionBarTitle();
        this.pagerFragment.getViewPager().addOnPageChangeListener(new C06331());
        this.text_main_share.setOnClickListener(new ViewOnClickListenerC06342());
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
        this.fVLookPhotoMessageDialog = new FVLookPhotoMessageDialog(this, this.pathTwo);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.LookPhotoActivity$1 */
    class C06331 extends ViewPager.SimpleOnPageChangeListener {
        C06331() {
        }

        @Override // android.support.v4.view.ViewPager.SimpleOnPageChangeListener, android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            Log.e("LookPhoto:======", position + "");
            LookPhotoActivity.this.updateActionBarTitle();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.LookPhotoActivity$2 */
    class ViewOnClickListenerC06342 implements View.OnClickListener {
        ViewOnClickListenerC06342() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            String basePath;
            String parentPath = (String) SPUtils.get(LookPhotoActivity.this.activity, "save_storage_sd_card_path", IntentKey.FILE_PATH);
            if (parentPath.contains("-")) {
                basePath = Util.getParentPath(LookPhotoActivity.this.activity);
            } else {
                basePath = IntentKey.FILE_PATH;
            }
            File fileImage = new File(basePath + LookPhotoActivity.this.pathTwo);
            LookPhotoActivity.this.shareUtil.shareImg(null, null, fileImage);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() throws Throwable {
        super.onResume();
        Util.setFullScreen(this);
        MobclickAgent.onResume(this);
        BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        Util.setFullScreen(this);
    }

    public void updateActionBarTitle() {
        this.position = this.pagerFragment.getViewPager().getCurrentItem();
        this.pathOne = this.paths.get(this.pagerFragment.getViewPager().getCurrentItem());
        this.pathTwo = this.strings.get(this.pagerFragment.getViewPager().getCurrentItem());
        this.textView.setText((this.pagerFragment.getViewPager().getCurrentItem() + 1) + "/" + this.pagerFragment.getPaths().size());
        this.tv_center_title.setText((this.pagerFragment.getViewPager().getCurrentItem() + 1) + "/" + this.pagerFragment.getPaths().size());
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
            this.mMyCountDownTimer = new MyCountDownTimer(3000L, 1000L);
            this.mMyCountDownTimer.start();
        } else {
            this.mMyCountDownTimer = new MyCountDownTimer(3000L, 1000L);
            this.mMyCountDownTimer.start();
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
        BleByteUtil.setPTZParameters((byte) 71, (byte) 0);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        String basePath;
        switch (v.getId()) {
            case 2131755249:
                finish();
                break;
            case 2131755374:
                this.fVPhotoVideoDeleteDialog = new FVPhotoVideoDeleteDialog(this);
                this.fVPhotoVideoDeleteDialog.show();
                this.fVPhotoVideoDeleteDialog.setButtonOnClick(new C06353());
                this.fVPhotoVideoDeleteDialog.setButtonSureOnClick(new C06364());
                break;
            case 2131756084:
                Intent intent = new Intent(this.activity, (Class<?>) PhotoEditActivity.class);
                String parentPath = (String) SPUtils.get(this.activity, "save_storage_sd_card_path", IntentKey.FILE_PATH);
                if (!parentPath.contains("-")) {
                    basePath = IntentKey.FILE_PATH;
                } else {
                    basePath = Util.getParentPath(this.activity);
                }
                intent.putExtra("photo_edit_path", basePath + this.pathTwo);
                startActivity(intent);
                break;
            case 2131756129:
                this.fVLookPhotoMessageDialog.updatePath(this.pathTwo);
                this.fVLookPhotoMessageDialog.show();
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.LookPhotoActivity$3 */
    class C06353 implements FVPhotoVideoDeleteDialog.CheckButtonOnclick {
        C06353() {
        }

        @Override // com.freevisiontech.fvmobile.widget.FVPhotoVideoDeleteDialog.CheckButtonOnclick
        public void onClick(View view) {
            LookPhotoActivity.this.fVPhotoVideoDeleteDialog.finish();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.LookPhotoActivity$4 */
    class C06364 implements FVPhotoVideoDeleteDialog.CheckButtonSureOnclick {
        C06364() {
        }

        @Override // com.freevisiontech.fvmobile.widget.FVPhotoVideoDeleteDialog.CheckButtonSureOnclick
        public void onClick(View view) {
            File file = new File(LookPhotoActivity.this.pathOne);
            file.delete();
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            ContentResolver mContentResolver = LookPhotoActivity.this.activity.getContentResolver();
            String where = "_data='" + LookPhotoActivity.this.pathOne + "'";
            mContentResolver.delete(uri, where, null);
            CameraUtils.setHasTakePhotoOrVideo(true);
            LookPhotoActivity.this.fVPhotoVideoDeleteDialog.finish();
            if (LookPhotoActivity.this.paths.size() > 0) {
                LookPhotoActivity.this.paths.remove(LookPhotoActivity.this.position);
                LookPhotoActivity.this.strings.remove(LookPhotoActivity.this.position);
            }
            if (LookPhotoActivity.this.paths.size() > 0) {
                LookPhotoActivity.this.pagerFragment.setPhotos(LookPhotoActivity.this.paths, LookPhotoActivity.this.position);
                LookPhotoActivity.this.updateActionBarTitle();
            } else {
                LookPhotoActivity.this.finish();
            }
        }
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        if (issue.equals(IssueKey.LOOK_PHOTO_TOP_BUTTOM)) {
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
        String look = this.activity.getSharedPreferences("user", 0).getString("camera", "");
        if (look.equals("0")) {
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

    class MyCountDownTimer extends CountDownTimer {
        public MyCountDownTimer(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            RelativeLayout act_look_photo_title = (RelativeLayout) LookPhotoActivity.this.findViewById(2131756126);
            LinearLayout act_layout_file_buttom = (LinearLayout) LookPhotoActivity.this.findViewById(2131756083);
            act_look_photo_title.setVisibility(8);
            act_layout_file_buttom.setVisibility(8);
            LookPhotoActivity.this.lookYesOrNo = false;
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
        }
        ButterKnife.unbind(this);
        if (CameraUtils.getHasTakePhotoOrVideo()) {
            DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_VIDEO_DEIETE);
            CameraUtils.setHasTakePhotoOrVideo(false);
        }
        DataChangeNotification.getInstance().removeObserver(this);
        EventBus.getDefault().unregister(this);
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
                ViseLog.m1222e("ViltaX--0x46--data--" + HexUtil.encodeHexStr(value));
                switch (value[2] & 255) {
                    case 1:
                        ViseLog.m1222e("ViltaX" + getLocalClassName() + "1：菜单键单击：菜单/返回");
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 1);
                        if (this.fVLookPhotoMessageDialog.isShowing()) {
                            this.fVLookPhotoMessageDialog.dismiss();
                        } else {
                            finish();
                        }
                        break;
                    case 2:
                        ViseLog.m1222e("ViltaX2：菜单键长按：回到拍照界面");
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 2);
                        startActivity(new Intent(this, (Class<?>) FVMainActivity.class));
                        finish();
                        break;
                    case 3:
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                        if (this.fVLookPhotoMessageDialog.isShowing()) {
                            this.fVLookPhotoMessageDialog.dismiss();
                        } else {
                            this.img_right.performClick();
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
                if (delta < 0) {
                    EventBus.getDefault().post(new PpEvent(819));
                } else {
                    EventBus.getDefault().post(new PpEvent(1092));
                }
            }
        }
    }
}
