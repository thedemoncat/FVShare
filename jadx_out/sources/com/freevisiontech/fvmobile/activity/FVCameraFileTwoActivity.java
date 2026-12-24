package com.freevisiontech.fvmobile.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.FragmentActivity;
import android.support.v4.view.ViewPager;
import android.support.v7.app.AlertDialog;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.freevisiontech.fvmobile.adapter.FragmentFileAdapter;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVCameraFileTwoActivity extends FragmentActivity implements View.OnClickListener, ViewPager.OnPageChangeListener, OnDataChangeObserver {
    public static final int SHIPING = 1;
    public static final int ZHAOPIAN = 0;
    private Activity activity;
    private ViewPager fileViewPager;
    private ImageView img_file_back;
    private RelativeLayout main_share_delete;
    private TextView right_cancel;
    private TextView right_select;
    private int textColorCli;
    private int textColorNor;
    private ImageView text_main_delete;
    private ImageView text_main_share;
    private TextView title_photo;
    private TextView title_video;
    private TextView tv_all_right;
    private RelativeLayout tv_all_right_cancel_select;
    private TextView tv_center_title;
    private View view;
    private List<TextView> textViews = new ArrayList();
    private boolean mIsImageTabSelected = true;
    private boolean mIsFM210ButtonsEnable = true;

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968620);
        getWindow().setFlags(1024, 1024);
        Util.hideBottomUIMenu(this);
        this.activity = this;
        BaseActivityManager.getActivityManager().pushActivity(this);
        this.text_main_share = (ImageView) findViewById(2131755243);
        this.text_main_delete = (ImageView) findViewById(2131755247);
        this.main_share_delete = (RelativeLayout) findViewById(2131755242);
        this.tv_all_right_cancel_select = (RelativeLayout) findViewById(2131756087);
        this.text_main_delete.setBackgroundResource(2130837662);
        this.text_main_delete.setOnClickListener(this);
        initTitle();
        ininview();
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_PHOTO_HAVE_OR_NONE, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_END, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE, this);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
    }

    private void initTitle() {
        this.img_file_back = (ImageView) findViewById(2131756085);
        this.tv_center_title = (TextView) findViewById(2131756086);
        this.tv_all_right = (TextView) findViewById(2131756088);
        this.right_cancel = (TextView) findViewById(2131756089);
        this.right_select = (TextView) findViewById(2131756090);
        this.tv_center_title.setText(2131296425);
        this.img_file_back.setVisibility(0);
        this.title_photo = (TextView) findViewById(2131756091);
        this.title_video = (TextView) findViewById(2131756092);
        this.textViews.add(this.title_photo);
        this.textViews.add(this.title_video);
        this.textColorNor = getResources().getColor(2131623999);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            this.textColorCli = getResources().getColor(2131624011);
        } else {
            this.textColorCli = getResources().getColor(2131623986);
        }
        this.tv_all_right.setOnClickListener(this);
        this.right_cancel.setOnClickListener(this);
        this.right_select.setOnClickListener(this);
        this.img_file_back.setOnClickListener(this);
        this.title_photo.setOnClickListener(this);
        this.title_video.setOnClickListener(this);
        getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
    }

    private void ininview() {
        this.fileViewPager = (ViewPager) findViewById(2131755246);
        FragmentFileAdapter adapter = new FragmentFileAdapter(getSupportFragmentManager());
        this.fileViewPager.setAdapter(adapter);
        this.fileViewPager.addOnPageChangeListener(this);
        boolean isImageSelected = ((Boolean) SPUtils.get(this, "last_tab_image_selected", false)).booleanValue();
        if (isImageSelected) {
            this.fileViewPager.setCurrentItem(0);
            this.title_photo.setTextColor(this.textColorCli);
            this.title_video.setTextColor(this.textColorNor);
        } else {
            this.fileViewPager.setCurrentItem(1);
            this.title_photo.setTextColor(this.textColorNor);
            this.title_video.setTextColor(this.textColorCli);
        }
        adapter.notifyDataSetChanged();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755247:
                int aaa = CameraUtils.getPhotoSelectNums() + CameraUtils.getVideoSelectNums();
                if (aaa != 0) {
                    deleteDialog();
                }
                break;
            case 2131756085:
                finish();
                break;
            case 2131756088:
                String camera = getSharedPreferences("user", 0).getString("camera", "");
                if (camera.equals("0")) {
                    DataChangeNotification.getInstance().notifyDataChanged(IssueKey.CAMERA_CHECK_ALL);
                } else if (camera.equals("1")) {
                    DataChangeNotification.getInstance().notifyDataChanged(IssueKey.CAMERA_VIDEO_CHECK_ALL);
                }
                break;
            case 2131756089:
                this.tv_all_right.setVisibility(8);
                this.right_cancel.setVisibility(8);
                this.right_select.setVisibility(0);
                this.main_share_delete.setVisibility(8);
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.CAMERA_CHECK_LOOK);
                break;
            case 2131756090:
                this.tv_all_right.setVisibility(0);
                this.right_cancel.setVisibility(0);
                this.right_select.setVisibility(8);
                this.main_share_delete.setVisibility(0);
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.CAMERA_CHECK_OK);
                CameraUtils.setPhotoSelectNums(0);
                CameraUtils.setVideoSelectNums(0);
                break;
            case 2131756091:
                this.fileViewPager.setCurrentItem(0);
                getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
                SPUtils.put(this, "last_tab_image_selected", true);
                break;
            case 2131756092:
                this.fileViewPager.setCurrentItem(1);
                getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
                SPUtils.put(this, "last_tab_image_selected", false);
                break;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null) {
            ViseLog.m1222e("ViltaX--mIsFM210ButtonsEnable--" + this.mIsFM210ButtonsEnable);
            if (this.mIsFM210ButtonsEnable) {
                receiveEvent(event);
            }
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
            if ((value[1] & 255) == 72) {
                ViseLog.m1222e("ViltaX--0x48--data--" + HexUtil.encodeHexStr(value));
                Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():--0x48--data--" + HexUtil.encodeHexStr(value));
                switch (value[2] & 255) {
                    case 1:
                        Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():----→");
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 1);
                        if (this.mIsImageTabSelected) {
                            EventBusUtil.sendEvent(new Event(67));
                        } else {
                            EventBusUtil.sendEvent(new Event(71));
                        }
                        break;
                    case 2:
                        Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():----←");
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 2);
                        if (this.mIsImageTabSelected) {
                            EventBusUtil.sendEvent(new Event(66));
                        } else {
                            EventBusUtil.sendEvent(new Event(70));
                        }
                        break;
                    case 3:
                        Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():----↑");
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 3);
                        if (this.mIsImageTabSelected) {
                            EventBusUtil.sendEvent(new Event(64));
                        } else {
                            EventBusUtil.sendEvent(new Event(68));
                        }
                        break;
                    case 4:
                        Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():----↓");
                        BleByteUtil.ackPTZPanorama((byte) 72, (byte) 4);
                        if (this.mIsImageTabSelected) {
                            EventBusUtil.sendEvent(new Event(65));
                        } else {
                            EventBusUtil.sendEvent(new Event(69));
                        }
                        break;
                }
            }
            if ((value[1] & 255) == 70) {
                ViseLog.m1222e("ViltaX--0x46--data--" + HexUtil.encodeHexStr(value));
                Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():--0x46--data--" + HexUtil.encodeHexStr(value));
                switch (value[2] & 255) {
                    case 1:
                        ViseLog.m1222e("ViltaX" + getLocalClassName() + "1：菜单键单击：菜单/返回");
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 1);
                        finish();
                        break;
                    case 2:
                        ViseLog.m1222e("ViltaX2：菜单键长按：回到拍照界面");
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 2);
                        startActivity(new Intent(this, (Class<?>) FVMainActivity.class));
                        finish();
                        break;
                    case 3:
                        BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                        if (this.mIsImageTabSelected) {
                            EventBusUtil.sendEvent(new Event(80));
                        } else {
                            EventBusUtil.sendEvent(new Event(81));
                        }
                        break;
                }
            }
            if ((value[1] & 255) == 53) {
                ViseLog.m1222e("ViltaX--0x35--data--" + HexUtil.encodeHexStr(value));
                Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():--0x35--data--" + HexUtil.encodeHexStr(value));
                Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():--ptzType11--" + ((String) SPUtils.get(this, "current_ptz_type", "")));
                String ptzType = MyApplication.CURRENT_PTZ_TYPE;
                Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():--ptzType22--" + ptzType);
                if (ptzType.equals("VILTA_MOBILE_FM210")) {
                    int delta = ((value[2] << 0) & 255) + ((value[3] << 8) & 65280);
                    if (delta > 32768) {
                        delta -= 65536;
                    }
                    ViseLog.m1222e("ViltaX--0x35--delta: " + delta);
                    Log.i("KBein", "FVCameraFileTwoActivity.processDataForX():--0x35--delta: " + delta);
                    if (delta < 0) {
                        this.title_video.performClick();
                        this.mIsImageTabSelected = false;
                        SPUtils.put(this, "last_tab_image_selected", false);
                    } else {
                        this.title_photo.performClick();
                        this.mIsImageTabSelected = true;
                        SPUtils.put(this, "last_tab_image_selected", true);
                    }
                }
            }
        }
    }

    private void deleteDialog() {
        String aaa = null;
        if (CameraUtils.getPhotoSelectNums() != 0 && CameraUtils.getVideoSelectNums() != 0) {
            if (Util.isZh(this.activity)) {
                aaa = getString(2131296377) + CameraUtils.getPhotoSelectNums() + getString(2131296859) + CameraUtils.getVideoSelectNums() + getString(2131296861) + "";
            } else {
                aaa = getString(2131296376) + " " + getString(2131296584) + " " + CameraUtils.getPhotoSelectNums() + " " + getString(2131296640) + " " + CameraUtils.getVideoSelectNums() + "?";
            }
        } else if (CameraUtils.getPhotoSelectNums() == 0) {
            if (Util.isZh(this.activity)) {
                aaa = getString(2131296377) + CameraUtils.getVideoSelectNums() + getString(2131296861) + "";
            } else {
                aaa = getString(2131296376) + " " + getString(2131296640) + " " + CameraUtils.getVideoSelectNums() + "?";
            }
        } else if (CameraUtils.getVideoSelectNums() == 0) {
            if (Util.isZh(this.activity)) {
                aaa = getString(2131296377) + CameraUtils.getPhotoSelectNums() + getString(2131296860) + "";
            } else {
                aaa = getString(2131296376) + " " + getString(2131296584) + " " + CameraUtils.getPhotoSelectNums() + "?";
            }
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this.activity);
        builder.setMessage(aaa);
        builder.setNegativeButton(2131296474, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(2131296632, new DialogInterfaceOnClickListenerC05701());
        builder.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVCameraFileTwoActivity$1 */
    class DialogInterfaceOnClickListenerC05701 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC05701() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_VIDEO_DEIETE);
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        switch (position) {
            case 0:
                this.title_photo.setTextColor(this.textColorCli);
                this.title_video.setTextColor(this.textColorNor);
                getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
                this.mIsImageTabSelected = true;
                SPUtils.put(this, "last_tab_image_selected", true);
                break;
            case 1:
                this.title_photo.setTextColor(this.textColorNor);
                this.title_video.setTextColor(this.textColorCli);
                getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
                this.mIsImageTabSelected = false;
                SPUtils.put(this, "last_tab_image_selected", false);
                break;
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    @SuppressLint({"MissingSuperCall"})
    protected void onSaveInstanceState(Bundle outState) {
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        if (issue.equals(IssueKey.VIDEO_PHOTO_HAVE_OR_NONE)) {
            if (CameraUtils.getPhotoNums() == 0 && CameraUtils.getVideoNums() == 0) {
                this.main_share_delete.setVisibility(8);
                this.tv_all_right_cancel_select.setVisibility(8);
                return;
            } else {
                this.tv_all_right_cancel_select.setVisibility(0);
                return;
            }
        }
        if (issue.equals(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_END)) {
            if (CameraUtils.getPhotoSelectNums() == 0 && CameraUtils.getVideoSelectNums() == 0) {
                this.tv_all_right.setVisibility(8);
                this.right_cancel.setVisibility(8);
                this.right_select.setVisibility(0);
                this.main_share_delete.setVisibility(8);
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.CAMERA_CHECK_LOOK);
                return;
            }
            return;
        }
        if (issue.equals(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE)) {
            if (CameraUtils.getPhotoSelectNums() == 0 && CameraUtils.getVideoSelectNums() == 0) {
                this.text_main_delete.setBackgroundResource(2130837662);
                return;
            }
            return;
        }
        if (issue.equals(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA)) {
            if (CameraUtils.getPhotoSelectNums() != 0 || CameraUtils.getVideoSelectNums() != 0) {
                this.text_main_delete.setBackgroundResource(2130837661);
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Util.hideBottomUIMenu(this);
        MobclickAgent.onPause(this);
        BleByteUtil.setPTZParameters((byte) 71, (byte) 0);
        this.mIsFM210ButtonsEnable = false;
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        Util.hideBottomUIMenu(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Util.sendIntEventMessge(107741);
        BaseActivityManager.getActivityManager().popActivityOne(FVCameraFileTwoActivity.class);
        DataChangeNotification.getInstance().removeObserver(this);
        EventBus.getDefault().unregister(this);
        BleByteUtil.setPTZParameters((byte) 71, (byte) 0);
        CameraUtils.setLabelTopBarSelect(-1);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
        BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
        this.mIsFM210ButtonsEnable = true;
    }
}
