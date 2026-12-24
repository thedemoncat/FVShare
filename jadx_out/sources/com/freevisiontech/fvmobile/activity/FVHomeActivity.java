package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.fragment.FVFileFragment2;
import com.freevisiontech.fvmobile.fragment.FVPTZFragment;
import com.freevisiontech.fvmobile.fragment.FVPTZListFragment;
import com.freevisiontech.fvmobile.fragment.FVSettingFragment;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleUtil;
import com.freevisiontech.fvmobile.utils.BlueToothHistoryUtil;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.OpenBleOrGpsDialog;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.github.kayvannj.permission_utils.Func;
import com.github.kayvannj.permission_utils.PermissionUtil;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;
import pl.droidsonroids.gif.GifDrawable;

/* JADX INFO: loaded from: classes33.dex */
public class FVHomeActivity extends AppCompatActivity implements View.OnClickListener, OnDataChangeObserver {
    private static final int MY_PERMISSIONS_REQUEST_ACCESS_COARSE_LOCATION = 100;
    public static final String TAG = "FVHomeActivity";
    private Activity activity;
    private LinearLayout activity_title_main_button;
    private Context context;
    private Fragment fragment1;
    private Fragment fragment2;
    private Fragment fragment3;
    private Fragment fragment4;
    private List<Fragment> fragmentList;
    private FragmentManager fragmentManager;
    private GifDrawable gifDrawable;
    private ImageView image1;
    private ImageView image2;
    private ImageView image3;
    private ImageView iv_gif_image_view_close;
    private ImageView iv_left_right_sliding_effect;
    private RelativeLayout layout1;
    private RelativeLayout layout2;
    private RelativeLayout layout3;
    private RelativeLayout main_share_delete;
    private LoadingView progressDialog;
    private PermissionUtil.PermissionRequestObject requestObject;
    private RelativeLayout rl_gif_image_view;
    private TextView text1;
    private TextView text2;
    private TextView text3;
    private int textColorCli;
    private int textColorNor;
    private ImageView text_main_baocun;
    private ImageView text_main_delete;
    private ImageView text_main_share;
    private FragmentTransaction transaction;
    private int[] bottomImgNor = {2130903444, 2130903429, 2130903379};
    private int[] bottomImgCli = {2130903443, 2130903428, 2130903378};
    private List<ImageView> images = new ArrayList();
    private List<TextView> textViews = new ArrayList();
    private int currentItem = 0;
    public PtzMenuSwitcher ptzMenuSwitcher = new C05781();
    private long exitTime = 0;

    public interface PtzMenuSwitcher {
        void checkAutoConnect(String str);

        void hideAutoConnectHint();

        boolean isGpsOpen();

        void onAutoConnectTimeout();

        void showAutoConnectHint(String str);

        void showOpenHint();

        void showPtzList();

        void showPtzSelect();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVHomeActivity$1 */
    class C05781 implements PtzMenuSwitcher {
        C05781() {
        }

        @Override // com.freevisiontech.fvmobile.activity.FVHomeActivity.PtzMenuSwitcher
        public void showPtzList() {
            if (isGpsOpen() && BleUtil.isBleEnable(FVHomeActivity.this)) {
                FVHomeActivity.this.hideFragment(3);
                FVHomeActivity.this.currentItem = 3;
            } else {
                showOpenHint();
            }
        }

        @Override // com.freevisiontech.fvmobile.activity.FVHomeActivity.PtzMenuSwitcher
        public void showPtzSelect() {
            FVHomeActivity.this.transaction = FVHomeActivity.this.fragmentManager.beginTransaction();
            FVHomeActivity.this.transaction.hide(FVHomeActivity.this.fragment4);
            FVHomeActivity.this.transaction.show(FVHomeActivity.this.fragment1);
            FVHomeActivity.this.transaction.commitAllowingStateLoss();
            FVHomeActivity.this.currentItem = 0;
        }

        @Override // com.freevisiontech.fvmobile.activity.FVHomeActivity.PtzMenuSwitcher
        public void showOpenHint() {
            OpenBleOrGpsDialog OpenBleOrGpsDialog = new OpenBleOrGpsDialog(FVHomeActivity.this);
            OpenBleOrGpsDialog.show();
            WindowManager manager = FVHomeActivity.this.getWindowManager();
            Display d = manager.getDefaultDisplay();
            Window window = OpenBleOrGpsDialog.getWindow();
            WindowManager.LayoutParams params = window.getAttributes();
            params.width = (int) (((double) d.getWidth()) * 0.6d);
            params.height = (int) (((double) d.getHeight()) * 0.25d);
            params.gravity = 1;
            params.gravity = 16;
            OpenBleOrGpsDialog.getWindow().setAttributes(params);
        }

        @Override // com.freevisiontech.fvmobile.activity.FVHomeActivity.PtzMenuSwitcher
        public void checkAutoConnect(String ptzTypeName) {
            if (isGpsOpen() && BleUtil.isBleEnable(FVHomeActivity.this)) {
                showAutoConnectHint("");
                ((FVPTZFragment) FVHomeActivity.this.fragment4).setCurrentPTZType(ptzTypeName);
                ((FVPTZFragment) FVHomeActivity.this.fragment4).connectDevice();
                return;
            }
            showOpenHint();
        }

        @Override // com.freevisiontech.fvmobile.activity.FVHomeActivity.PtzMenuSwitcher
        public void showAutoConnectHint(String deviceName) {
            String currentPtzType = MyApplication.CURRENT_PTZ_TYPE;
            Log.i("KBein", "FVHomeActivity.showAutoConnectHint():--currentPtzType--" + currentPtzType);
            if (!BlueToothHistoryUtil.isEmpty(FVHomeActivity.this, currentPtzType)) {
                String connectHint = FVHomeActivity.this.getResources().getString(2131296303) + " " + deviceName;
                FVHomeActivity.this.progressDialog.setMessage(connectHint);
                FVHomeActivity.this.progressDialog.show();
                return;
            }
            showPtzList();
        }

        @Override // com.freevisiontech.fvmobile.activity.FVHomeActivity.PtzMenuSwitcher
        public void onAutoConnectTimeout() {
            hideAutoConnectHint();
            showPtzList();
        }

        @Override // com.freevisiontech.fvmobile.activity.FVHomeActivity.PtzMenuSwitcher
        public void hideAutoConnectHint() {
            if (FVHomeActivity.this.progressDialog != null) {
                FVHomeActivity.this.progressDialog.dismiss();
            }
        }

        @Override // com.freevisiontech.fvmobile.activity.FVHomeActivity.PtzMenuSwitcher
        public boolean isGpsOpen() {
            LocationManager lManager = (LocationManager) FVHomeActivity.this.getSystemService("location");
            return lManager.isProviderEnabled("gps") || lManager.isProviderEnabled("network");
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968643);
        this.activity = this;
        this.context = this;
        int leftRightGif = ((Integer) SPUtil.getParam(this.context, "left_right_gif", 107764)).intValue();
        if (leftRightGif == 107764) {
            this.rl_gif_image_view = (RelativeLayout) findViewById(2131755375);
            this.iv_left_right_sliding_effect = (ImageView) findViewById(2131755376);
            this.iv_gif_image_view_close = (ImageView) findViewById(2131755377);
            this.rl_gif_image_view.setVisibility(0);
            if (Util.isZh(this)) {
                this.iv_left_right_sliding_effect.setImageResource(2130903260);
                this.iv_gif_image_view_close.setImageResource(2130903249);
            } else {
                this.iv_left_right_sliding_effect.setImageResource(2130903261);
                this.iv_gif_image_view_close.setImageResource(2130903250);
            }
            this.iv_gif_image_view_close.setOnClickListener(new ViewOnClickListenerC05792());
        }
        this.textColorNor = getResources().getColor(2131623999);
        this.textColorCli = getResources().getColor(2131624000);
        initView();
        DataChangeNotification.getInstance().addObserver(IssueKey.PHOTO_VIDEO_DEIETE, this);
        BaseActivityManager.getActivityManager().pushActivity(this);
        checkPermission();
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE, this);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVHomeActivity$2 */
    class ViewOnClickListenerC05792 implements View.OnClickListener {
        ViewOnClickListenerC05792() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            SPUtil.setParam(FVHomeActivity.this.context, "left_right_gif", 107763);
            FVHomeActivity.this.rl_gif_image_view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVHomeActivity$4 */
    class C05814 extends Func {
        C05814() {
        }

        @Override // com.github.kayvannj.permission_utils.Func
        protected void call() {
            Log.e("FVHomeActivity", "call: 权限通过");
            FVHomeActivity.this.scanBluetooth();
        }
    }

    private void checkPermission() {
        if (Build.VERSION.SDK_INT >= 23) {
            this.requestObject = PermissionUtil.with(this).request("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.ACCESS_COARSE_LOCATION", "android.permission.CAMERA", "android.permission.RECORD_AUDIO").onAllGranted(new C05814()).onAnyDenied(new C05803()).ask(0);
        } else {
            scanBluetooth();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVHomeActivity$3 */
    class C05803 extends Func {
        C05803() {
        }

        @Override // com.github.kayvannj.permission_utils.Func
        protected void call() {
            Log.e("FVHomeActivity", "call: 权限被拒");
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity, android.support.v4.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (permissions.length > 0) {
            this.requestObject.onRequestPermissionsResult(requestCode, permissions, grantResults);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void scanBluetooth() {
        if (!BleUtil.isBleEnable(this)) {
            BleUtil.enableBluetooth(this, 1);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        getResources().getConfiguration();
        if (i == 1) {
            ViseLog.m1222e("HomeActivity--------------------------竖屏----");
            setRequestedOrientation(1);
            return;
        }
        int i2 = newConfig.orientation;
        getResources().getConfiguration();
        if (i2 == 2) {
            ViseLog.m1222e("HomeActivity---------------------------横屏-------");
            setRequestedOrientation(1);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        ViseBluetooth.getInstance().clear();
        super.onDestroy();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
    }

    private void initView() {
        this.main_share_delete = (RelativeLayout) findViewById(2131755242);
        this.activity_title_main_button = (LinearLayout) findViewById(2131755364);
        this.text_main_share = (ImageView) findViewById(2131755243);
        this.text_main_baocun = (ImageView) findViewById(2131755244);
        this.text_main_delete = (ImageView) findViewById(2131755374);
        this.progressDialog = new LoadingView(this);
        this.text_main_share.setOnClickListener(this);
        this.text_main_baocun.setOnClickListener(this);
        this.text_main_delete.setOnClickListener(this);
        this.text_main_delete.setBackgroundResource(2130837662);
        this.text_main_share.setBackgroundResource(2130837666);
        this.text_main_share.setVisibility(8);
        this.image1 = (ImageView) findViewById(2131755366);
        this.image2 = (ImageView) findViewById(2131755369);
        this.image3 = (ImageView) findViewById(2131755372);
        this.images.add(this.image1);
        this.images.add(this.image2);
        this.images.add(this.image3);
        this.text1 = (TextView) findViewById(2131755367);
        this.text2 = (TextView) findViewById(2131755370);
        this.text3 = (TextView) findViewById(2131755373);
        this.textViews.add(this.text1);
        this.textViews.add(this.text2);
        this.textViews.add(this.text3);
        this.layout1 = (RelativeLayout) findViewById(2131755365);
        this.layout2 = (RelativeLayout) findViewById(2131755368);
        this.layout3 = (RelativeLayout) findViewById(2131755371);
        this.layout1.setOnClickListener(this);
        this.layout2.setOnClickListener(this);
        this.layout3.setOnClickListener(this);
        this.fragmentList = new ArrayList();
        this.fragment1 = new FVPTZListFragment();
        this.fragment2 = new FVFileFragment2();
        this.fragment3 = new FVSettingFragment();
        this.fragment4 = new FVPTZFragment();
        this.fragmentList.add(this.fragment1);
        this.fragmentList.add(this.fragment2);
        this.fragmentList.add(this.fragment3);
        this.fragmentList.add(this.fragment4);
        this.fragmentManager = getSupportFragmentManager();
        this.transaction = this.fragmentManager.beginTransaction();
        this.transaction.add(2131755363, this.fragment1);
        this.transaction.add(2131755363, this.fragment2);
        this.transaction.add(2131755363, this.fragment3);
        this.transaction.add(2131755363, this.fragment4);
        this.transaction.hide(this.fragment2);
        this.transaction.hide(this.fragment3);
        this.transaction.hide(this.fragment4);
        this.transaction.commitAllowingStateLoss();
        hideFragment(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideFragment(int index) {
        this.fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = this.fragmentManager.beginTransaction();
        int showIndex = index % 3;
        for (int i = 0; i < this.fragmentList.size(); i++) {
            int current = i % 3;
            transaction.hide(this.fragmentList.get(i));
            this.textViews.get(current).setTextColor(this.textColorNor);
            this.images.get(current).setImageResource(this.bottomImgNor[current]);
        }
        transaction.show(this.fragmentList.get(index));
        this.textViews.get(showIndex).setTextColor(this.textColorCli);
        this.images.get(showIndex).setImageResource(this.bottomImgCli[showIndex]);
        transaction.commitAllowingStateLoss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755243:
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_CHECK);
                break;
            case 2131755244:
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_CHECK);
                break;
            case 2131755365:
                hideFragment(this.currentItem);
                break;
            case 2131755368:
                hideFragment(1);
                if (CameraUtils.getHasTakePhotoOrVideo()) {
                    DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_VIDEO_DEIETE);
                    CameraUtils.setHasTakePhotoOrVideo(false);
                }
                break;
            case 2131755371:
                hideFragment(2);
                break;
            case 2131755374:
                int aaa = CameraUtils.getPhotoSelectNums() + CameraUtils.getVideoSelectNums();
                if (aaa != 0) {
                    deleteDialog();
                }
                break;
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
        builder.setPositiveButton(2131296632, new DialogInterfaceOnClickListenerC05825());
        builder.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVHomeActivity$5 */
    class DialogInterfaceOnClickListenerC05825 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC05825() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_VIDEO_DEIETE);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4 && event.getAction() == 0) {
            if (System.currentTimeMillis() - this.exitTime > 2000) {
                Toast.makeText(getApplicationContext(), 2131296359, 0).show();
                this.exitTime = System.currentTimeMillis();
            } else {
                Util.deleteCatchPictrue();
                System.exit(0);
            }
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        Log.e("FVHomeActivity", "onActivityResult: " + requestCode);
        Log.e("FVHomeActivity", "onActivityResult: " + resultCode);
        if (resultCode == -1) {
            if (requestCode == 1) {
            }
            if (requestCode == 2) {
            }
            return;
        }
        if (resultCode == 0) {
            if (requestCode == 1) {
                Intent intentcamera = new Intent(this, (Class<?>) FVMainActivity.class);
                startActivity(intentcamera);
                finish();
            }
            if (requestCode == 2) {
                Intent intentcamera2 = new Intent(this, (Class<?>) FVMainActivity.class);
                startActivity(intentcamera2);
                finish();
                return;
            }
            return;
        }
        if (resultCode == 2) {
            this.ptzMenuSwitcher.showPtzList();
        }
    }

    public void dateSelectChange() {
        this.activity_title_main_button.setVisibility(8);
        this.main_share_delete.setVisibility(0);
    }

    public void dateCancelChange() {
        this.activity_title_main_button.setVisibility(0);
        this.main_share_delete.setVisibility(8);
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        if (issue.equals(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE)) {
            if (CameraUtils.getPhotoSelectNums() == 0 && CameraUtils.getVideoSelectNums() == 0) {
                this.text_main_delete.setBackgroundResource(2130837662);
                this.text_main_share.setBackgroundResource(2130837666);
                return;
            }
            return;
        }
        if (issue.equals(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA)) {
            if (CameraUtils.getPhotoSelectNums() != 0 || CameraUtils.getVideoSelectNums() != 0) {
                this.text_main_delete.setBackgroundResource(2130837661);
                this.text_main_share.setBackgroundResource(2130837665);
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
        getWindow().addFlags(128);
        Log.e("--------------", "-------- 666 ---- onResume ---");
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Log.e("--------------", "-------- 666 ---- onPause ---");
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        Log.e("--------------", "-------- 666 ---- onStop ---");
    }
}
