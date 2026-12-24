package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import android.view.Display;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Toast;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.bean.UpgradeFromAssetsBean;
import com.freevisiontech.fvmobile.bean.network.ActivateVerify;
import com.freevisiontech.fvmobile.fragment.FVMainFragment;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BleNotifyDataUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.BleUpgradeFromAssetsUtil;
import com.freevisiontech.fvmobile.utils.BleUpgradeUtil;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.freevisiontech.fvmobile.utils.JsonUtiCls;
import com.freevisiontech.fvmobile.utils.MoveTimelapseUtil;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.freevisiontech.fvmobile.widget.ActivateDialog;
import com.freevisiontech.fvmobile.widget.CustomToast;
import com.freevisiontech.fvmobile.widget.GuideView;
import com.freevisiontech.fvmobile.widget.SelfDialog;
import com.freevisiontech.fvmobile.widget.ToastDialog;
import com.freevisiontech.fvmobile.widget.ToastForceDialog;
import com.freevisiontech.fvmobile.widget.WirelessChargeSupportDialog;
import com.google.gson.Gson;
import com.google.gson.JsonParser;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.PostRequest;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;
import java.io.File;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes33.dex */
public class FVMainActivity extends BaseActivity {
    private static final int COMPARE_TO_GMU_AND_IMU_VERSION = 10002;
    private static final int GET_PTZ_GMU_AND_IMU_VERSION = 10001;
    private static final int REQUEST_AUDIO_PERMISSION = 11;
    private static final int REQUEST_CAMERA_PERMISSION = 10;
    public static final String TAG = "FVMainActivity";
    private ActivateVerify activateVerify;
    private Activity activity;
    private Button btn_next_page;
    private TreeSet<Byte> changeSet;
    private TreeSet<Byte> constantSet;
    private CustomToast customToast;
    private GuideView guideView;
    private GestureDetector mDetector;
    private MyGestureListener mgListener;
    private ToastDialog myDialogToast;
    float rangeDown;
    float rangeLeft;
    float rangeRight;
    float rangeTop;
    private TreeSet<Byte> requreSet;
    private int screenBrightness;
    private SelfDialog selfDialog;
    private SelfDialog selfDialogKnow;
    private ToastForceDialog toastForceDialog;
    private Queue<Byte> dataInfoQueue = new LinkedList();
    private boolean connected = false;
    private int mUpgradeType = 1;
    private String gmuServerVersion = "";
    private String imuServerVersion = "";
    private String imuAssetsVersion = "";
    private String gmuAssetsVersion = "";
    private String mImuFirmwareVersion = "";
    private boolean firstLaunch = true;
    private int guideStep = 0;
    private int notifyCount = 0;
    private Handler mHandler = new HandlerC05981();
    private final int TOAST_SLEEP_DIALOG_S = 101;
    private final int TOAST_STRESS_ANOMALY_DIALOG_S = 102;
    private final int TOAST_SLEEP_DIALOG_M = 103;
    private final int TOAST_STRESS_ANOMALY_DIALOG_MPRO = 104;
    private final int TOAST_SLEEP_DIALOG_MPRO = 105;
    private final int SCREEN_BRIGHTNESS_30S_TO_DARK = 106;
    private Handler mHandlerDialog = new HandlerC06092();
    private Runnable runnable = new RunnableC06123();
    private boolean mIsLeftDisplayed = false;
    private boolean mIsRightDisplayed = false;
    boolean boTop = false;
    boolean boDown = false;
    boolean boLeft = false;
    boolean boRight = false;

    static /* synthetic */ int access$2408(FVMainActivity x0) {
        int i = x0.guideStep;
        x0.guideStep = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$1 */
    class HandlerC05981 extends Handler {
        HandlerC05981() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 100:
                    if (FVMainActivity.this.changeSet.size() != FVMainActivity.this.constantSet.size()) {
                        for (Byte index : FVMainActivity.this.constantSet) {
                            if (!FVMainActivity.this.changeSet.contains(index)) {
                                FVMainActivity.this.requreSet.add(index);
                            }
                        }
                        FVMainActivity.this.changeSet.clear();
                        FVMainActivity.this.constantSet.clear();
                        FVMainActivity.this.changeSet = null;
                        FVMainActivity.this.constantSet = null;
                        if (FVMainActivity.this.requreSet.size() > 0) {
                            for (Byte index2 : FVMainActivity.this.requreSet) {
                                BleByteUtil.getPTZSingleParameters(index2.byteValue());
                                ViseLog.m1222e("需要重新请求的参数1===" + index2);
                                SystemClock.sleep(10L);
                            }
                            FVMainActivity.this.requreSet.clear();
                        } else {
                            ViseLog.m1222e("所有参数全部正确1");
                        }
                    } else if (FVMainActivity.this.requreSet.size() > 0) {
                        for (Byte index3 : FVMainActivity.this.requreSet) {
                            BleByteUtil.getPTZSingleParameters(index3.byteValue());
                            ViseLog.m1222e("需要重新请求的参数2===" + index3);
                            SystemClock.sleep(10L);
                        }
                        FVMainActivity.this.requreSet.clear();
                    } else {
                        ViseLog.m1222e("所有参数全部正确2");
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$2 */
    class HandlerC06092 extends Handler {
        HandlerC06092() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 101:
                    FVMainActivity.this.showToastForceDialog(FVMainActivity.this.getString(2131296616), FVMainActivity.this.getString(2131296615));
                    break;
                case 102:
                    FVMainActivity.this.showToastForceDialog(FVMainActivity.this.getString(2131296616), FVMainActivity.this.getString(2131296611));
                    break;
                case 103:
                    FVMainActivity.this.showToastForceDialog(FVMainActivity.this.getString(2131296616), FVMainActivity.this.getString(2131296613));
                    break;
                case 104:
                    FVMainActivity.this.showToastForceDialog(FVMainActivity.this.getString(2131296616), FVMainActivity.this.getString(2131296610));
                    break;
                case 105:
                    FVMainActivity.this.showToastForceDialog(FVMainActivity.this.getString(2131296616), FVMainActivity.this.getString(2131296614));
                    break;
                case 106:
                    FVMainActivity.this.screenBrightness = FVMainActivity.this.getScreenBrightness();
                    int permSystemSetting = ((Integer) SPUtil.getParam(FVMainActivity.this.activity, "permission_system_setting", 107768)).intValue();
                    int timeLapseLongLight = ((Integer) SPUtil.getParam(FVMainActivity.this.activity, "time_lapse_recording_long_light", 107770)).intValue();
                    if (permSystemSetting == 107768 && timeLapseLongLight == 107770 && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 0) {
                        FVMainActivity.this.saveScreenBrightnessMin();
                        break;
                    }
                    break;
            }
        }
    }

    public void setScrennManualMode() {
        ContentResolver contentResolver = this.activity.getContentResolver();
        try {
            int mode = Settings.System.getInt(contentResolver, "screen_brightness_mode");
            if (mode == 1) {
                Settings.System.putInt(contentResolver, "screen_brightness_mode", 0);
            }
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
        }
    }

    public void setScrennAutomaticMode() {
        ContentResolver contentResolver = this.activity.getContentResolver();
        try {
            int mode = Settings.System.getInt(contentResolver, "screen_brightness_mode");
            if (mode == 0) {
                Settings.System.putInt(contentResolver, "screen_brightness_mode", 1);
            }
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getScreenBrightness() {
        ContentResolver contentResolver = this.activity.getContentResolver();
        return Settings.System.getInt(contentResolver, "screen_brightness", 125);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveScreenBrightnessMin() {
        setScrennManualMode();
        ContentResolver contentResolver = this.activity.getContentResolver();
        Settings.System.putInt(contentResolver, "screen_brightness", 0);
    }

    private void saveScreenBrightnessNum(int value) {
        setScrennManualMode();
        ContentResolver contentResolver = this.activity.getContentResolver();
        Settings.System.putInt(contentResolver, "screen_brightness", value);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$3 */
    class RunnableC06123 implements Runnable {
        RunnableC06123() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            FVMainActivity.this.send();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void send() throws Throwable {
        if (this.dataInfoQueue != null) {
            if (this.dataInfoQueue.peek() != null) {
                Byte poll = this.dataInfoQueue.poll();
                BleByteUtil.getPTZSingleParameters(poll.byteValue());
                ViseLog.m1222e("send:" + poll);
                this.mHandler.postDelayed(this.runnable, 50L);
                return;
            }
            ViseLog.m1222e("send over");
            this.connected = ViseBluetooth.getInstance().isConnected();
            if (this.connected) {
                BleByteUtil.controlDefaultCamSwitch((byte) 87, 0);
                checkVersion(1);
            }
            checkActivateState(BlePtzParasConstant.GET_PTZ_ACTIVATE_STATUS);
            this.dataInfoQueue = null;
            this.mHandler.sendEmptyMessageDelayed(100, 300L);
        }
    }

    public Queue<Byte> splitQueue(TreeSet<Byte> data) {
        Queue<Byte> dataInfoQueue = new LinkedList<>();
        if (data != null) {
            for (Byte index : data) {
                dataInfoQueue.offer(index);
            }
        }
        return dataInfoQueue;
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968642);
        ViseLog.m1223e("FVMainActivity", "onCreate");
        Util.setFullScreen(this);
        getWindow().addFlags(128);
        initView();
        this.activity = this;
        new Handler().postDelayed(new RunnableC06134(), 200L);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC06145());
        CameraUtils.setBosIsResume(true);
        BaseActivityManager.getActivityManager().pushActivity(this);
        this.mgListener = new MyGestureListener(this, null);
        this.mDetector = new GestureDetector(this, this.mgListener);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            CameraUtils.setFrameLayerNumber(0);
        }
        this.screenBrightness = getScreenBrightness();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$4 */
    class RunnableC06134 implements Runnable {
        RunnableC06134() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVMainActivity.this.initData();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$5 */
    class ViewOnSystemUiVisibilityChangeListenerC06145 implements View.OnSystemUiVisibilityChangeListener {
        ViewOnSystemUiVisibilityChangeListenerC06145() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int visibility) {
            Util.setFullScreen(FVMainActivity.this);
        }
    }

    private void checkActivateState(int activateStatus) {
        String ptzType = MyApplication.CURRENT_PTZ_TYPE;
        if (ptzType.equals("VILTA_MOBILE_FM300") || ptzType.equals("VILTA_MOBILE_FM210")) {
            if (activateStatus == 2) {
                showActivateDialog();
                return;
            } else {
                if (activateStatus == 3) {
                    hideActivate();
                    return;
                }
                return;
            }
        }
        if (ptzType.equals("") && activateStatus == 3) {
            hideActivate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void hideActivate() {
        String ptzSnCode = BlePtzParasConstant.GET_PTZ_SN_CODE;
        String ptzMac = (String) SPUtils.get(this, "current_ptz_mac", "");
        if (ptzSnCode != null && !ptzSnCode.equals("") && ptzMac != null && ptzMac != "") {
            ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.post("http://app.freevisiontech.com:8080/oss/activation/UserActivationQueryJsonForDB.jspx").tag(this)).headers("charset", "UTF-8")).params("sn_code", ptzSnCode, new boolean[0])).params("mac_address", ptzMac.replace(":", ""), new boolean[0])).execute(new C06156());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$6 */
    class C06156 extends StringCallback {
        C06156() {
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
            try {
                JsonParser jsonParser = new JsonParser();
                String jsonStr = jsonParser.parse(response.body()).getAsString();
                Gson gson = new Gson();
                FVMainActivity.this.activateVerify = (ActivateVerify) gson.fromJson(jsonStr, ActivateVerify.class);
                if (FVMainActivity.this.activateVerify.getCode().equals("1000") && FVMainActivity.this.activateVerify != null) {
                    byte[] activateCmd = FVMainActivity.this.formatCmd(FVMainActivity.this.activateVerify);
                    BleByteUtil.setPTZParameters((byte) 58, activateCmd);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void affirmActivate(String result) {
        ((PostRequest) ((PostRequest) ((PostRequest) ((PostRequest) OkGo.post("http://app.freevisiontech.com:8080/oss/activation/ActivationDoneQueryJsonForDB.jspx").tag(this)).headers("charset", "UTF-8")).params("activation_id", this.activateVerify.getActivationId(), new boolean[0])).params("results", result, new boolean[0])).execute(new C06167());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$7 */
    class C06167 extends StringCallback {
        C06167() {
        }

        @Override // com.lzy.okgo.callback.Callback
        public void onSuccess(Response<String> response) {
        }

        @Override // com.lzy.okgo.callback.AbsCallback, com.lzy.okgo.callback.Callback
        public void onError(Response<String> response) {
            super.onError(response);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] formatCmd(ActivateVerify activateVerify) {
        byte[] activateCmd = new byte[20];
        activateCmd[0] = 1;
        int sum = 0;
        byte[] randomCmdList = HexUtil.StringToBytes(activateVerify.getRandom());
        byte[] encodeCmdList = HexUtil.StringToBytes(activateVerify.getResult());
        for (int i = 0; i < randomCmdList.length; i++) {
            activateCmd[i + 1] = randomCmdList[i];
            sum = i + 2;
        }
        for (int j = 0; j < encodeCmdList.length; j++) {
            activateCmd[sum + j] = encodeCmdList[j];
        }
        return activateCmd;
    }

    private void showActivateDialog() {
        ActivateDialog activateDialog = new ActivateDialog(this.activity);
        activateDialog.show();
        WindowManager manager = this.activity.getWindowManager();
        Display d = manager.getDefaultDisplay();
        Window window = activateDialog.getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) (((double) d.getHeight()) * 0.6d);
        params.height = (int) (((double) d.getWidth()) * 0.5d);
        params.gravity = 1;
        params.gravity = 16;
        activateDialog.getWindow().setAttributes(params);
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent event) {
        return this.mDetector.onTouchEvent(event);
    }

    private class MyGestureListener extends GestureDetector.SimpleOnGestureListener {
        float lastDistance;

        private MyGestureListener() {
            this.lastDistance = -1.0f;
        }

        /* synthetic */ MyGestureListener(FVMainActivity x0, HandlerC05981 x1) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            this.lastDistance = -1.0f;
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (!CameraUtils.getCameraHandModel()) {
                Util.sendIntEventMessge(107401, motionEvent);
                Point point = new Point();
                point.set((int) motionEvent.getX(), (int) motionEvent.getY());
                CameraUtils.setOnDownOneFingerMotionEvent(point);
                CameraUtils.setOnDownMotionEvent(motionEvent);
                return false;
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent e1, MotionEvent e2, float v, float v1) {
            if (!CameraUtils.getCameraHandModel() && e2 != null) {
                int pointCount = e2.getPointerCount();
                if (pointCount == 2) {
                    float deltaX = e2.getX(1) - e2.getX(0);
                    float deltaY = e2.getY(1) - e2.getY(0);
                    float distance = (float) Math.sqrt((deltaX * deltaX) + (deltaY * deltaY));
                    if (this.lastDistance < 0.0f) {
                        this.lastDistance = distance;
                        return false;
                    }
                    if (distance - this.lastDistance > 10.0f) {
                        Log.d("FVMainActivity", "放大   放大   放大   放大   放大");
                        Util.sendIntEventMessge(107403, e2);
                        return false;
                    }
                    if (distance - this.lastDistance < 10.0f) {
                        Log.d("FVMainActivity", "缩小   缩小   缩小   缩小   缩小");
                        Util.sendIntEventMessge(107403, e2);
                        return false;
                    }
                    return false;
                }
                if (pointCount == 1) {
                    CameraUtils.setGestureDownMotionEvent(e1);
                    Log.d("FVMainActivity", "一个手指   滑动   滑动   滑动   滑动");
                    Log.d("FVMainActivity", "x坐标：" + String.valueOf(e1.getX()) + "," + String.valueOf(e2.getX()));
                    Log.d("FVMainActivity", "x坐标差值:" + String.valueOf(e1.getX() - e2.getX()));
                    Log.d("FVMainActivity", "y坐标：" + String.valueOf(e1.getY()) + "," + String.valueOf(e2.getY()));
                    Log.d("FVMainActivity", "y坐标差值:" + String.valueOf(e1.getY() - e2.getY()));
                    FVMainActivity.this.boTop = false;
                    FVMainActivity.this.boDown = false;
                    FVMainActivity.this.boLeft = false;
                    FVMainActivity.this.boRight = false;
                    FVMainActivity.this.rangeTop = 0.0f;
                    FVMainActivity.this.rangeDown = 0.0f;
                    FVMainActivity.this.rangeLeft = 0.0f;
                    FVMainActivity.this.rangeRight = 0.0f;
                    if (e1.getY() - e2.getY() > 10.0f) {
                        Log.d("FVMainActivity", "向上滑动  向上滑动  向上滑动 ");
                        FVMainActivity.this.boTop = true;
                        FVMainActivity.this.rangeTop = e1.getY() - e2.getY();
                    }
                    if (e2.getY() - e1.getY() > 10.0f) {
                        Log.d("FVMainActivity", "向下滑动  向下滑动  向下滑动 ");
                        FVMainActivity.this.boDown = true;
                        FVMainActivity.this.rangeDown = e2.getY() - e1.getY();
                    }
                    if (e1.getX() - e2.getX() > 10.0f) {
                        Log.d("FVMainActivity", "向左滑动  向左滑动  向左滑动 ");
                        FVMainActivity.this.boLeft = true;
                        FVMainActivity.this.rangeLeft = e1.getX() - e2.getX();
                    }
                    if (e2.getX() - e1.getX() > 10.0f) {
                        Log.d("FVMainActivity", "向右滑动  向右滑动  向右滑动 ");
                        FVMainActivity.this.boRight = true;
                        FVMainActivity.this.rangeRight = e2.getX() - e1.getX();
                    }
                    if (FVMainActivity.this.boTop) {
                        if (FVMainActivity.this.rangeLeft == 0.0f) {
                            if (FVMainActivity.this.rangeTop > FVMainActivity.this.rangeRight) {
                                Log.d("FVMainActivity", "向上滑动  向上滑动  向上滑动   最终  最终  最终");
                                Util.sendIntEventMessge(107406);
                                return false;
                            }
                            Log.d("FVMainActivity", "向右滑动  向右滑动  向右滑动   最终  最终  最终");
                            Util.sendIntEventMessge(107409);
                            return false;
                        }
                        if (FVMainActivity.this.rangeTop > FVMainActivity.this.rangeLeft) {
                            Log.d("FVMainActivity", "向上滑动  向上滑动  向上滑动   最终  最终  最终");
                            Util.sendIntEventMessge(107406);
                            return false;
                        }
                        Log.d("FVMainActivity", "向左滑动  向左滑动  向左滑动   最终  最终  最终");
                        Util.sendIntEventMessge(107408);
                        return false;
                    }
                    if (FVMainActivity.this.rangeLeft == 0.0f) {
                        if (FVMainActivity.this.rangeDown > FVMainActivity.this.rangeRight) {
                            Log.d("FVMainActivity", "向下滑动  向下滑动  向下滑动   最终  最终  最终");
                            Util.sendIntEventMessge(107407);
                            return false;
                        }
                        Log.d("FVMainActivity", "向右滑动  向右滑动  向右滑动   最终  最终  最终");
                        Util.sendIntEventMessge(107409);
                        return false;
                    }
                    if (FVMainActivity.this.rangeDown > FVMainActivity.this.rangeLeft) {
                        Log.d("FVMainActivity", "向下滑动  向下滑动  向下滑动   最终  最终  最终");
                        Util.sendIntEventMessge(107407);
                        return false;
                    }
                    Log.d("FVMainActivity", "向左滑动  向左滑动  向左滑动   最终  最终  最终");
                    Util.sendIntEventMessge(107408);
                    return false;
                }
                return false;
            }
            return false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (!CameraUtils.getCameraHandModel()) {
                Util.sendIntEventMessge(107402, motionEvent);
            }
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent1, float v, float v1) {
            return false;
        }
    }

    private int checkScreenRotate() {
        try {
            int screenChange = Settings.System.getInt(getContentResolver(), "accelerometer_rotation");
            return screenChange;
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private void initView() {
        getSupportFragmentManager().beginTransaction().replace(2131755126, new FVMainFragment(), "mainFragment").commit();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        getResources().getConfiguration();
        if (i == 1) {
            setRequestedOrientation(0);
            return;
        }
        int i2 = newConfig.orientation;
        getResources().getConfiguration();
        if (i2 == 2) {
            setRequestedOrientation(0);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        CameraUtils.setBosIsResume(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initData() {
        this.customToast = new CustomToast(this);
        this.connected = ViseBluetooth.getInstance().isConnected();
        if (this.connected) {
            initSet();
            this.mHandler.postDelayed(this.runnable, 50L);
        }
    }

    private void initSet() {
        this.constantSet = new TreeSet<>();
        this.changeSet = new TreeSet<>();
        this.requreSet = new TreeSet<>();
        this.constantSet.add((byte) 28);
        this.constantSet.add((byte) 29);
        this.constantSet.add((byte) 30);
        this.constantSet.add((byte) 37);
        this.constantSet.add((byte) 58);
        this.constantSet.add((byte) 59);
        this.dataInfoQueue = splitQueue(this.constantSet);
        BleByteUtil.getPTZSingleParameters((byte) 26);
        BleByteUtil.getPTZSingleParameters((byte) 27);
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity
    protected boolean isRegisterEventBus() {
        return true;
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity
    protected void receiveEvent(Event event) {
        switch (event.getCode()) {
            case 19:
                setScreenBrightnessTimeToDark();
                break;
            case 20:
                stopScreenBrightnessTimeToDark();
                break;
            case 21:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296583), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296583), 2130903352, 2131427745, 0);
                }
                break;
            case 34:
                this.connected = false;
                if (CameraUtils.getCurrentPageIndex() == 1 || this.selfDialog == null || !this.selfDialog.isShowing()) {
                    Toast.makeText(this, getResources().getString(2131296657), 0).show();
                } else {
                    this.selfDialog.dismiss();
                }
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    toastAboutMarkPointCancelTV();
                }
                CameraUtils.setFullShotIng(false);
                if (CameraUtils.getBosIsResume()) {
                    Util.sendIntEventMessge(10127);
                }
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraTrackingStart() == 1) {
                    if (this.connected) {
                        BleByteUtil.actPTZSettingChange((byte) 16);
                    }
                    boolean followIng = CameraUtils.isFollowIng();
                    if (followIng) {
                        Util.sendIntEventMessge(106407);
                    }
                }
                if (CameraUtils.getCurrentPageIndex() == 1) {
                    EventBusUtil.sendEvent(new Event(129));
                }
                BlePtzParasConstant.restoreFactorySettings();
                if (this.selfDialog != null && this.selfDialog.isShowing() && this.selfDialog.mProgressbar.getProgress() != 0) {
                    this.selfDialog.dismiss();
                    break;
                }
                break;
            case 49:
                if (this.activateVerify != null) {
                    affirmActivate("10");
                }
                break;
            case 50:
            case 53:
                if (this.activateVerify != null) {
                    affirmActivate("30");
                }
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                if ((value[1] & 255) != 31) {
                    this.notifyCount++;
                    if (this.notifyCount == 5) {
                        BleNotifyDataUtil.getInstance();
                        BleNotifyDataUtil.resetMap();
                        this.notifyCount = 0;
                    }
                    ViseLog.m1222e("mainActivity:byte[]:" + Arrays.toString(value) + " ,hex: " + HexUtil.encodeHexStr(value));
                }
                if ((value[0] & 255) == 163) {
                    getAllParaAndCheck(value);
                    if ((value[1] & 255) == 37) {
                        EventBusUtil.sendEvent(new Event(136));
                    }
                }
                if ((value[0] & 255) == 165) {
                    settingAndToastFromPhone(value);
                }
                if ((value[0] & 255) == 90) {
                    settingAndActFromPtz(value);
                }
                if ((value[0] & 255) == 85) {
                    ptzStatuChangeAndToast(value);
                }
                if ((value[1] & 255) == 31 || (value[0] & 255) == 90) {
                }
                if ((value[0] & 255) == 90) {
                    if ((value[1] & 255) == 25) {
                        if ((value[2] & 255) == 0) {
                            if (this.customToast != null) {
                                this.customToast.hide();
                                this.customToast.customToast(getString(2131296760), 2130903352, 2131427745, 0);
                            } else {
                                this.customToast.customToast(getString(2131296760), 2130903352, 2131427745, 0);
                            }
                        } else if ((value[2] & 255) == 1) {
                            if (this.customToast != null) {
                                this.customToast.hide();
                                this.customToast.customToast(getString(2131296767), 2130903352, 2131427745, 0);
                            } else {
                                this.customToast.customToast(getString(2131296767), 2130903352, 2131427745, 0);
                            }
                        } else if ((value[2] & 255) == 2) {
                            if (this.customToast != null) {
                                this.customToast.hide();
                                this.customToast.customToast(getString(2131296766), 2130903352, 2131427745, 0);
                            } else {
                                this.customToast.customToast(getString(2131296766), 2130903352, 2131427745, 0);
                            }
                        }
                    }
                    break;
                } else if ((value[0] & 255) == 165 && (value[1] & 255) == 25) {
                    if ((value[2] & 255) == 0) {
                        if (this.customToast != null) {
                            this.customToast.hide();
                            this.customToast.customToast(getString(2131296760), 2130903352, 2131427745, 0);
                        } else {
                            this.customToast.customToast(getString(2131296760), 2130903352, 2131427745, 0);
                        }
                    } else if ((value[2] & 255) == 1) {
                        if (this.customToast != null) {
                            this.customToast.hide();
                            this.customToast.customToast(getString(2131296767), 2130903352, 2131427745, 0);
                        } else {
                            this.customToast.customToast(getString(2131296767), 2130903352, 2131427745, 0);
                        }
                    } else if ((value[2] & 255) == 2) {
                        if (this.customToast != null) {
                            this.customToast.hide();
                            this.customToast.customToast(getString(2131296766), 2130903352, 2131427745, 0);
                        } else {
                            this.customToast.customToast(getString(2131296766), 2130903352, 2131427745, 0);
                        }
                    }
                    break;
                }
                break;
            case 120:
                ViseLog.m1222e("主控界面已连接");
                this.connected = true;
                initSet();
                this.mHandler.postDelayed(this.runnable, 50L);
                break;
            case 131:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296460), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296460), 2130903352, 2131427745, 0);
                }
                break;
            case 132:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296456), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296456), 2130903352, 2131427745, 0);
                }
                break;
            case 133:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296461), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296461), 2130903352, 2131427745, 0);
                }
                break;
            case 134:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296458), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296458), 2130903352, 2131427745, 0);
                }
                break;
            case 137:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296457), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296457), 2130903352, 2131427745, 0);
                }
                break;
            case 144:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296455), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296455), 2130903352, 2131427745, 0);
                }
                break;
            case 145:
                Util.sendIntEventMessge(107749);
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296495), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296495), 2130903352, 2131427745, 0);
                }
                break;
            case 146:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296462), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296462), 2130903352, 2131427745, 0);
                }
                break;
            case 147:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296459), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296459), 2130903352, 2131427745, 0);
                }
                break;
            case 148:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296470), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296470), 2130903352, 2131427745, 0);
                }
                break;
            case 149:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296471), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296471), 2130903352, 2131427745, 0);
                }
                break;
            case 150:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296455), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296455), 2130903352, 2131427745, 0);
                }
                break;
            case 151:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296454), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296454), 2130903352, 2131427745, 0);
                }
                break;
            case 152:
                if (this.customToast != null) {
                    this.customToast.hide();
                    this.customToast.customToast(getString(2131296452), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296452), 2130903352, 2131427745, 0);
                }
                break;
            case 153:
                if (CameraUtils.getCurrentPageIndex() == 1) {
                    if (this.mHandlerDialog != null) {
                        while (this.mHandlerDialog.hasMessages(101)) {
                            this.mHandlerDialog.removeMessages(101);
                        }
                        while (this.mHandlerDialog.hasMessages(102)) {
                            this.mHandlerDialog.removeMessages(102);
                        }
                    }
                    this.mHandlerDialog.sendEmptyMessage(101);
                } else if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (this.mHandlerDialog != null) {
                        while (this.mHandlerDialog.hasMessages(105)) {
                            this.mHandlerDialog.removeMessages(105);
                        }
                        while (this.mHandlerDialog.hasMessages(104)) {
                            this.mHandlerDialog.removeMessages(104);
                        }
                    }
                    this.mHandlerDialog.sendEmptyMessage(105);
                } else {
                    if (this.mHandlerDialog != null) {
                        while (this.mHandlerDialog.hasMessages(103)) {
                            this.mHandlerDialog.removeMessages(103);
                        }
                    }
                    this.mHandlerDialog.sendEmptyMessage(103);
                }
                break;
        }
    }

    private void ptzStatuChangeAndToast(byte[] value) {
        Map<Byte, Boolean> map = BleNotifyDataUtil.getInstance().setPtzStatusSyncNotifyData(value);
        if (map != null) {
            if (map.containsKey((byte) 1)) {
                Boolean aBoolean = map.get((byte) 1);
                if (aBoolean.booleanValue()) {
                }
                return;
            }
            if (map.containsKey((byte) 2)) {
                Boolean aBoolean2 = map.get((byte) 2);
                if (aBoolean2.booleanValue()) {
                    this.customToast.customToast(getString(2131296693), 2130903397, 2131427745, 0);
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 3)) {
                Boolean aBoolean3 = map.get((byte) 3);
                if (aBoolean3.booleanValue()) {
                    if (CameraUtils.getCurrentPageIndex() == 1) {
                        this.customToast.customToast(getString(2131296700), 2130903352, 2131427745, 0);
                        return;
                    } else {
                        this.customToast.customToast(getString(2131296698), 2130903352, 2131427745, 0);
                        return;
                    }
                }
                return;
            }
            if (map.containsKey((byte) 4)) {
                Boolean aBoolean4 = map.get((byte) 4);
                if (aBoolean4.booleanValue()) {
                    this.customToast.customToast(getString(2131296701), 2130903352, 2131427745, 0);
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 5)) {
                map.get((byte) 5);
                this.customToast.customToast(getString(2131296702), 2130903397, 2131427745, 0);
                return;
            }
            if (map.containsKey((byte) 6)) {
                Boolean aBoolean5 = map.get((byte) 6);
                if (aBoolean5.booleanValue()) {
                    this.customToast.customToast(getString(2131296703), 2130903397, 2131427745, 0);
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 7)) {
                Boolean aBoolean6 = map.get((byte) 7);
                if (aBoolean6.booleanValue()) {
                    this.customToast.customToast(getString(2131296704), 2130903397, 2131427745, 0);
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 8)) {
                Boolean aBoolean7 = map.get((byte) 8);
                if (aBoolean7.booleanValue()) {
                    this.customToast.customToast(getString(2131296705), 2130903069, 2131427745, 0);
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 9)) {
                Boolean aBoolean8 = map.get((byte) 9);
                if (aBoolean8.booleanValue()) {
                    this.customToast.customToast(getString(2131296706), 2130903069, 2131427745, 0);
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 10)) {
                Boolean aBoolean9 = map.get((byte) 10);
                if (aBoolean9.booleanValue()) {
                    this.customToast.customToast(getString(2131296707), 2130903069, 2131427745, 0);
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 11)) {
                Boolean aBoolean10 = map.get((byte) 11);
                if (aBoolean10.booleanValue()) {
                }
                return;
            }
            if (map.containsKey((byte) 12)) {
                Boolean aBoolean11 = map.get((byte) 12);
                ViseLog.m1222e("0x0c boolean :" + aBoolean11);
                if (aBoolean11.booleanValue()) {
                    this.customToast.customToast(getString(2131296695), 2130903069, 2131427745, 0);
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 13)) {
                Boolean aBoolean12 = map.get((byte) 13);
                if (aBoolean12.booleanValue()) {
                }
                return;
            }
            if (map.containsKey((byte) 14)) {
                Boolean aBoolean13 = map.get((byte) 14);
                if (aBoolean13.booleanValue()) {
                }
                return;
            }
            if (map.containsKey((byte) 15)) {
                Boolean aBoolean14 = map.get((byte) 15);
                if (aBoolean14.booleanValue() && !this.mIsLeftDisplayed) {
                    if (CameraUtils.getCurrentPageIndex() == 1) {
                        showToastDialog(2130903403, getString(2131296331), getString(2131296632));
                    } else if (CameraUtils.getCurrentPageIndex() == 2) {
                        showToastDialog(2130903402, getString(2131296331), getString(2131296632));
                    } else {
                        showToastDialog(2130903401, getString(2131296331), getString(2131296632));
                    }
                    this.mIsLeftDisplayed = true;
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 16)) {
                Boolean aBoolean15 = map.get((byte) 16);
                if (aBoolean15.booleanValue() && !this.mIsRightDisplayed) {
                    if (CameraUtils.getCurrentPageIndex() == 1) {
                        showToastDialog(2130903400, getString(2131296331), getString(2131296632));
                    } else if (CameraUtils.getCurrentPageIndex() == 2) {
                        showToastDialog(2130903399, getString(2131296331), getString(2131296632));
                    } else {
                        showToastDialog(2130903398, getString(2131296331), getString(2131296632));
                    }
                    this.mIsRightDisplayed = true;
                    return;
                }
                return;
            }
            if (map.containsKey((byte) 17)) {
                if (CameraUtils.getCurrentPageIndex() == 1) {
                    if (this.mHandlerDialog != null) {
                        while (this.mHandlerDialog.hasMessages(101)) {
                            this.mHandlerDialog.removeMessages(101);
                        }
                        while (this.mHandlerDialog.hasMessages(102)) {
                            this.mHandlerDialog.removeMessages(102);
                        }
                    }
                    this.mHandlerDialog.sendEmptyMessageDelayed(102, 2000L);
                    return;
                }
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (this.mHandlerDialog != null) {
                        while (this.mHandlerDialog.hasMessages(105)) {
                            this.mHandlerDialog.removeMessages(105);
                        }
                        while (this.mHandlerDialog.hasMessages(104)) {
                            this.mHandlerDialog.removeMessages(104);
                        }
                    }
                    this.mHandlerDialog.sendEmptyMessageDelayed(104, 2000L);
                    return;
                }
                showToastForceDialog(getString(2131296612), getString(2131296609));
            }
        }
    }

    private void toastAboutMarkPointCancelTV() {
        if (CameraUtils.getCurrentPageIndex() == 2 && CameraUtils.getMarkPointUIIsVisible()) {
            EventBusUtil.sendEvent(new Event(145));
        }
    }

    private void showToastDialog(int image, String messageStr, String yesStr) {
        if (this.myDialogToast != null) {
            this.myDialogToast.dismiss();
        }
        this.myDialogToast = new ToastDialog(this);
        Window window = this.myDialogToast.getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.width = -1;
        lp.height = -2;
        window.setAttributes(lp);
        this.myDialogToast.setImage(image);
        this.myDialogToast.setMessage(messageStr);
        this.myDialogToast.setDialogCancleable(false);
        this.myDialogToast.setDialogOutsideCancleable(false);
        this.myDialogToast.setYesOnclickListener(yesStr, new C06178());
        this.myDialogToast.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$8 */
    class C06178 implements ToastDialog.onYesOnclickListener {
        C06178() {
        }

        @Override // com.freevisiontech.fvmobile.widget.ToastDialog.onYesOnclickListener
        public void onYesClick() {
            FVMainActivity.this.myDialogToast.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showToastForceDialog(String titleStr, String bodyStr) {
        if (this.toastForceDialog == null || !this.toastForceDialog.isShowing()) {
            this.toastForceDialog = new ToastForceDialog(this);
            Window window = this.toastForceDialog.getWindow();
            WindowManager.LayoutParams lp = window.getAttributes();
            lp.width = -1;
            lp.height = -2;
            window.setAttributes(lp);
            this.toastForceDialog.setDialogCancleable(false);
            this.toastForceDialog.setDialogOutsideCancleable(false);
            this.toastForceDialog.setYesOnclickListener(new C06189());
            this.toastForceDialog.show();
            this.toastForceDialog.setTitleAndBodyText(titleStr, bodyStr);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$9 */
    class C06189 implements ToastForceDialog.onYesOnclickListener {
        C06189() {
        }

        @Override // com.freevisiontech.fvmobile.widget.ToastForceDialog.onYesOnclickListener
        public void onYesClick() {
            FVMainActivity.this.toastForceDialog.dismiss();
        }
    }

    private void settingAndActFromPtz(byte[] value) {
        byte settingnotifydata = BleNotifyDataUtil.getInstance().setPtzSettingParametersNotifyData(value);
        if (settingnotifydata == 5) {
            if ((value[2] & 255) != 0 && (value[2] & 255) != 1) {
            }
            boolean connected = ViseBluetooth.getInstance().isConnected();
            if (connected) {
                BleByteUtil.actPTZSettingChange(settingnotifydata);
                return;
            }
            return;
        }
        if (settingnotifydata == 25) {
            if ((value[2] & 255) != 0 && (value[2] & 255) != 1 && (value[2] & 255) == 2) {
            }
            boolean connected2 = ViseBluetooth.getInstance().isConnected();
            if (connected2) {
                BleByteUtil.actPTZSettingChange(settingnotifydata);
                return;
            }
            return;
        }
        if (settingnotifydata == 16) {
            boolean connected3 = ViseBluetooth.getInstance().isConnected();
            if ((value[2] & 255) == 0) {
                if (connected3) {
                    BleByteUtil.actPTZSettingChange(settingnotifydata);
                }
                if (this.customToast != null) {
                    this.customToast.hide();
                }
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setCameraFvShareSleep(0);
                if (CameraUtils.getCurrentPageIndex() == 1) {
                    if (this.mHandlerDialog != null) {
                        while (this.mHandlerDialog.hasMessages(101)) {
                            this.mHandlerDialog.removeMessages(101);
                        }
                        while (this.mHandlerDialog.hasMessages(102)) {
                            this.mHandlerDialog.removeMessages(102);
                        }
                    }
                    if (this.toastForceDialog != null && this.toastForceDialog.isShowing()) {
                        this.toastForceDialog.dismiss();
                        return;
                    }
                    return;
                }
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (this.mHandlerDialog != null) {
                        while (this.mHandlerDialog.hasMessages(105)) {
                            this.mHandlerDialog.removeMessages(105);
                        }
                        while (this.mHandlerDialog.hasMessages(104)) {
                            this.mHandlerDialog.removeMessages(104);
                        }
                    }
                    if (this.toastForceDialog != null && this.toastForceDialog.isShowing()) {
                        this.toastForceDialog.dismiss();
                        return;
                    }
                    return;
                }
                if (this.mHandlerDialog != null) {
                    while (this.mHandlerDialog.hasMessages(103)) {
                        this.mHandlerDialog.removeMessages(103);
                    }
                }
                if (this.toastForceDialog != null && this.toastForceDialog.isShowing()) {
                    this.toastForceDialog.dismiss();
                    return;
                }
                return;
            }
            if ((value[2] & 255) == 1) {
                MoveTimelapseUtil.getInstance();
                MoveTimelapseUtil.setCameraFvShareSleep(1);
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraTrackingStart() == 1) {
                    if (connected3) {
                        BleByteUtil.actPTZSettingChange(settingnotifydata);
                    }
                    boolean followIng = CameraUtils.isFollowIng();
                    if (followIng) {
                        Util.sendIntEventMessge(106404);
                    }
                }
                MoveTimelapseUtil.getInstance();
                if (MoveTimelapseUtil.getCameraVideoSymbolStart() == 1) {
                    new Handler().postDelayed(new RunnableC059910(), 1500L);
                }
                if (CameraUtils.isFullShotIng()) {
                    if (connected3) {
                        BleByteUtil.actPTZSettingChange(settingnotifydata);
                    }
                    CameraUtils.setFullCameraErrorCode("2");
                    Util.sendIntEventMessge(106406);
                }
                if (CameraUtils.getCurrentPageIndex() == 1) {
                    if (this.mHandlerDialog != null) {
                        while (this.mHandlerDialog.hasMessages(101)) {
                            this.mHandlerDialog.removeMessages(101);
                        }
                        while (this.mHandlerDialog.hasMessages(102)) {
                            this.mHandlerDialog.removeMessages(102);
                        }
                    }
                    this.mHandlerDialog.sendEmptyMessageDelayed(101, 2000L);
                    return;
                }
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    if (this.mHandlerDialog != null) {
                        while (this.mHandlerDialog.hasMessages(105)) {
                            this.mHandlerDialog.removeMessages(105);
                        }
                        while (this.mHandlerDialog.hasMessages(104)) {
                            this.mHandlerDialog.removeMessages(104);
                        }
                    }
                    this.mHandlerDialog.sendEmptyMessageDelayed(105, 2000L);
                    return;
                }
                if (this.mHandlerDialog != null) {
                    while (this.mHandlerDialog.hasMessages(103)) {
                        this.mHandlerDialog.removeMessages(103);
                    }
                }
                this.mHandlerDialog.sendEmptyMessage(103);
                return;
            }
            if (connected3) {
                BleByteUtil.actPTZSettingChange(settingnotifydata);
                return;
            }
            return;
        }
        if (settingnotifydata == 17) {
            boolean connected4 = ViseBluetooth.getInstance().isConnected();
            if ((value[2] & 255) == 17 && connected4) {
                showToastForceDialog(getString(2131296612), getString(2131296609));
                return;
            }
            return;
        }
        if (settingnotifydata == 3) {
            boolean connected5 = ViseBluetooth.getInstance().isConnected();
            if ((value[2] & 255) == 3 && connected5) {
                if (CameraUtils.getCurrentPageIndex() == 1) {
                    this.customToast.customToast(getString(2131296700), 2130903352, 2131427745, 0);
                } else {
                    this.customToast.customToast(getString(2131296698), 2130903352, 2131427745, 0);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$10 */
    class RunnableC059910 implements Runnable {
        RunnableC059910() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ViseBluetooth.getInstance().isConnected()) {
                BleByteUtil.actPTZSettingChange((byte) 16);
            }
            Util.sendIntEventMessge(106405);
        }
    }

    private void settingAndToastFromPhone(byte[] value) {
        byte settingnotifydata = BleNotifyDataUtil.getInstance().setPtzSettingParametersNotifyData(value);
        if (settingnotifydata != 5 ? settingnotifydata != 25 ? settingnotifydata != 44 ? settingnotifydata != 18 || (value[2] & 255) == 0 || (value[2] & 255) == 1 : (value[2] & 255) == 1 || (value[2] & 255) == 2 : (value[2] & 255) == 1 || (value[2] & 255) == 2 : (value[2] & 255) != 0 && (value[2] & 255) == 1) {
        }
        if ((value[1] & 255) == 58) {
            if ((value[2] & 255) == 1) {
                EventBusUtil.sendEvent(new Event(49));
            } else if ((value[2] & 255) == 2) {
                EventBusUtil.sendEvent(new Event(50));
            } else if ((value[2] & 255) == 3) {
                EventBusUtil.sendEvent(new Event(53));
            }
        }
    }

    private void getAllParaAndCheck(byte[] bArr) {
        int i;
        byte getnotifyData = BleNotifyDataUtil.getInstance().setPtzGetParametersNotifyData(bArr);
        if (this.changeSet != null) {
            if (getnotifyData == 28 || getnotifyData == 29 || getnotifyData == 30 || getnotifyData == 37) {
                this.changeSet.add(Byte.valueOf(getnotifyData));
                int count = ((bArr[18] << 0) & 255) + ((bArr[19] << 8) & 65280);
                int mcount = 0;
                for (int i2 = 0; i2 < bArr.length - 2; i2++) {
                    if ((bArr[i2] & 255) >= 0) {
                        i = bArr[i2] & 255;
                    } else {
                        i = bArr[i2];
                    }
                    mcount += i;
                }
                if (mcount != count) {
                    this.requreSet.add(Byte.valueOf(getnotifyData));
                }
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1) {
            if (requestCode == 3) {
                EventBusUtil.sendEvent(new Event(121));
            }
        } else if (resultCode == 0 && requestCode == 3) {
            EventBusUtil.sendEvent(new Event(128));
        }
    }

    private void checkVersion(int type) throws Throwable {
        String ptzType = MyApplication.CURRENT_PTZ_TYPE;
        this.imuServerVersion = SPUtil.getParam(this, ptzType + "imuVersion", "").toString();
        this.gmuServerVersion = SPUtil.getParam(this, ptzType + "gmuVersion", "").toString();
        if (isPtzVersionValid()) {
            if (!SPUtil.isEmpty(this.gmuServerVersion) && !SPUtil.isEmpty(this.imuServerVersion)) {
                if (this.gmuServerVersion.compareTo(BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING) > 0) {
                    if (BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING.equals("00.00.00.00") && !ptzType.equals("")) {
                        SPUtil.setParam(this, ptzType + "gmuIsforce", "1");
                    }
                    compare2ServerAndFirmwareVersion(BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING, 1);
                    return;
                }
                if (this.imuServerVersion.compareTo(BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING) > 0) {
                    if (BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING.equals("00.00.00.00") && !ptzType.equals("")) {
                        SPUtil.setParam(this, ptzType + "imuIsforce", "1");
                    }
                    compare2ServerAndFirmwareVersion(BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING, 2);
                    return;
                }
                return;
            }
            BleUpgradeFromAssetsUtil util = new BleUpgradeFromAssetsUtil(this);
            String assetsupdateinfoname = "updateinfo.json";
            if (ptzType.equals("")) {
                assetsupdateinfoname = "updateinfo.json";
            } else if (ptzType.equals("VILTA_MOBILE_FM300")) {
                assetsupdateinfoname = "updateinfo_fm300.json";
            } else if (ptzType.equals("VILTA_MOBILE_FM210")) {
                assetsupdateinfoname = "updateinfo_fm210.json";
            }
            String assetsResource = util.ReadAssertResource(assetsupdateinfoname);
            UpgradeFromAssetsBean upgradeFromAssetsBean = (UpgradeFromAssetsBean) JsonUtiCls.fromJson(assetsResource, UpgradeFromAssetsBean.class);
            List<UpgradeFromAssetsBean.UpdateinfoBean> updateinfo = null;
            if (upgradeFromAssetsBean != null && (updateinfo = upgradeFromAssetsBean.getUpdateinfo()) != null && updateinfo.size() > 0) {
                this.imuAssetsVersion = updateinfo.get(0).getVersion();
                this.gmuAssetsVersion = updateinfo.get(1).getVersion();
            }
            if (this.gmuAssetsVersion.compareTo(BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING) > 0) {
                String isForce = updateinfo.get(1).getIsforce();
                String verifycode = updateinfo.get(1).getVerifycode();
                String releasenotes = updateinfo.get(1).getReleasenotes();
                SPUtils.put(this, ptzType + "gmuAssetsReleasenotes", releasenotes);
                if (!SPUtil.isEmpty(isForce) && !SPUtil.isEmpty(verifycode) && !SPUtil.isEmpty(releasenotes)) {
                    byte[] assetsContents = util.getGMUBinaryFromAssert();
                    if (assetsContents == null) {
                        Toast.makeText(this, "升级文件不存在", 0).show();
                        return;
                    } else {
                        showAssetsUpdateDialog(assetsContents, 1, verifycode, this.gmuAssetsVersion, Integer.parseInt(isForce));
                        return;
                    }
                }
                return;
            }
            if (this.imuAssetsVersion.compareTo(BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING) > 0) {
                String isForce2 = updateinfo.get(0).getIsforce();
                String verifycode2 = updateinfo.get(0).getVerifycode();
                String releasenotes2 = updateinfo.get(0).getReleasenotes();
                SPUtils.put(this, ptzType + "imuAssetsReleasenotes", releasenotes2);
                if (!SPUtil.isEmpty(isForce2) && !SPUtil.isEmpty(verifycode2) && !SPUtil.isEmpty(releasenotes2)) {
                    byte[] assetsContents2 = util.getIMUBinaryFromAssert();
                    if (assetsContents2 == null) {
                        Toast.makeText(this, "升级文件不存在", 0).show();
                    } else {
                        showAssetsUpdateDialog(assetsContents2, 2, verifycode2, this.imuAssetsVersion, Integer.parseInt(isForce2));
                    }
                }
            }
        }
    }

    private boolean isPtzVersionValid() {
        if (BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING == null || BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING == null || SPUtil.isEmpty(BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING) || SPUtil.isEmpty(BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING)) {
            return false;
        }
        return true;
    }

    private void compare2ServerAndFirmwareVersion(String version, int type) {
        String currentServerVersion;
        String isForce;
        String currentCrc;
        String filePath;
        byte[] contents;
        String ptzType = MyApplication.CURRENT_PTZ_TYPE;
        if (type == 1) {
            currentServerVersion = SPUtil.getParam(this, ptzType + "gmuVersion", "").toString();
            this.gmuServerVersion = currentServerVersion;
            isForce = SPUtil.getParam(this, ptzType + "gmuIsforce", "").toString();
            currentCrc = SPUtil.getParam(this, ptzType + "gmuVerifycode", "").toString();
        } else {
            currentServerVersion = SPUtil.getParam(this, ptzType + "imuVersion", "").toString();
            this.imuServerVersion = currentServerVersion;
            isForce = SPUtil.getParam(this, ptzType + "imuIsforce", "").toString();
            currentCrc = SPUtil.getParam(this, ptzType + "imuVerifycode", "").toString();
        }
        if (!isForce.equals("") && !currentServerVersion.equals("") && !currentCrc.equals("")) {
            if (currentServerVersion.compareTo(version) > 0) {
                int isforce = Integer.parseInt(isForce);
                if (type == 1) {
                    filePath = BleUpgradeUtil.getInstance().getFirmwarePath(BleUpgradeUtil.getInstance().getGmuImuName(1));
                } else {
                    filePath = BleUpgradeUtil.getInstance().getFirmwarePath(BleUpgradeUtil.getInstance().getGmuImuName(2));
                }
                File gmuFile = new File(filePath);
                if (gmuFile.exists()) {
                    if (type == 1) {
                        contents = BleUpgradeUtil.getInstance().getGMUBinaryFromSDCard();
                    } else {
                        contents = BleUpgradeUtil.getInstance().getIMUBinaryFromSDCard();
                    }
                    if (contents != null) {
                        if (type == 1) {
                            if (isforce == 0) {
                                if (ptzType.equals("")) {
                                    showMyDialogKnow(contents, type, currentCrc, currentServerVersion, 0);
                                    return;
                                } else {
                                    if ((ptzType.equals("VILTA_MOBILE_FM300") || ptzType.equals("VILTA_MOBILE_FM210")) && BlePtzParasConstant.GET_PTZ_ACTIVATE_STATUS != 2) {
                                        showMyDialogKnow(contents, type, currentCrc, currentServerVersion, 0);
                                        return;
                                    }
                                    return;
                                }
                            }
                            if (ptzType.equals("")) {
                                showMyDialog(contents, type, currentCrc, currentServerVersion, isforce);
                                return;
                            } else {
                                if ((ptzType.equals("VILTA_MOBILE_FM300") || ptzType.equals("VILTA_MOBILE_FM210")) && BlePtzParasConstant.GET_PTZ_ACTIVATE_STATUS != 2) {
                                    showMyDialog(contents, type, currentCrc, currentServerVersion, isforce);
                                    return;
                                }
                                return;
                            }
                        }
                        if (isforce == 0) {
                            if (ptzType.equals("")) {
                                showMyDialogKnow(contents, type, currentCrc, currentServerVersion, 0);
                                return;
                            } else {
                                if ((ptzType.equals("VILTA_MOBILE_FM300") || ptzType.equals("VILTA_MOBILE_FM210")) && BlePtzParasConstant.GET_PTZ_ACTIVATE_STATUS != 2) {
                                    showMyDialogKnow(contents, type, currentCrc, currentServerVersion, 0);
                                    return;
                                }
                                return;
                            }
                        }
                        if (ptzType.equals("")) {
                            showMyDialog(contents, type, currentCrc, currentServerVersion, isforce);
                            return;
                        } else {
                            if ((ptzType.equals("VILTA_MOBILE_FM300") || ptzType.equals("VILTA_MOBILE_FM210")) && BlePtzParasConstant.GET_PTZ_ACTIVATE_STATUS != 2) {
                                showMyDialog(contents, type, currentCrc, currentServerVersion, isforce);
                                return;
                            }
                            return;
                        }
                    }
                    continueCompareImuVersion(type);
                    return;
                }
                continueCompareImuVersion(type);
                return;
            }
            continueCompareImuVersion(type);
            return;
        }
        continueCompareImuVersion(type);
    }

    private void continueCompareImuVersion(int type) {
        if (type == 1 && !this.mImuFirmwareVersion.equals("")) {
            compare2ServerAndFirmwareVersion(this.mImuFirmwareVersion, 2);
        }
    }

    public void showMyDialog(byte[] contents, int type, String crc, String version, int isForce) {
        String releasenotes;
        Log.e("FVMainActivity", "getResultStatus: 弹框");
        this.mUpgradeType = type;
        String ptzType = MyApplication.CURRENT_PTZ_TYPE;
        if (type == 1) {
            releasenotes = SPUtil.getParam(this, ptzType + "gmuReleasenotes", "").toString();
        } else {
            releasenotes = SPUtil.getParam(this, ptzType + "imuReleasenotes", "").toString();
        }
        if (this.selfDialog != null) {
            this.selfDialog.dismiss();
        }
        if (this.selfDialogKnow != null) {
            this.selfDialogKnow.dismiss();
        }
        this.selfDialog = new SelfDialog(this, contents, type, crc, version, isForce);
        Window window = this.selfDialog.getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.width = -1;
        lp.height = -2;
        window.setAttributes(lp);
        this.selfDialog.setDialogCancleable(false);
        this.selfDialog.setDialogOutsideCancleable(false);
        this.selfDialog.setUpgradePoint(releasenotes);
        this.selfDialog.setYesOnclickListener(getResources().getString(2131296790), new C060011());
        this.selfDialog.setNoOnclickListener(getResources().getString(2131296783), new C060112());
        this.selfDialog.setFinishOnclickListener(getResources().getString(2131296391), new C060213());
        this.selfDialog.show();
        this.selfDialog.setForcedToUpgrade();
        if (type == 1) {
            SPUtil.setParam(this, ptzType + "gmuIsforce", "0");
        } else {
            SPUtil.setParam(this, ptzType + "imuIsforce", "0");
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$11 */
    class C060011 implements SelfDialog.onYesOnclickListener {
        C060011() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onYesOnclickListener
        public void onYesClick() {
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$12 */
    class C060112 implements SelfDialog.onNoOnclickListener {
        C060112() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onNoOnclickListener
        public void onNoClick() {
            FVMainActivity.this.selfDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$13 */
    class C060213 implements SelfDialog.onFinishOnclickListener {
        C060213() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onFinishOnclickListener
        public void onFinishClick(boolean isUpgradeSuccess) {
            FVMainActivity.this.selfDialog.dismiss();
            if (isUpgradeSuccess) {
                if (FVMainActivity.this.mUpgradeType == 1) {
                    BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING = FVMainActivity.this.gmuServerVersion;
                } else {
                    BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING = FVMainActivity.this.imuServerVersion;
                }
            }
        }
    }

    public void showAssetsUpdateDialog(byte[] contents, int type, String crc, String version, int isForce) {
        String releasenotes;
        String ptzType = MyApplication.CURRENT_PTZ_TYPE;
        String gmuReleasenotes = SPUtils.get(this, ptzType + "gmuAssetsReleasenotes", "").toString();
        String imuReleasenotes = SPUtils.get(this, ptzType + "imuAssetsReleasenotes", "").toString();
        if (type == 1) {
            releasenotes = gmuReleasenotes;
        } else {
            releasenotes = imuReleasenotes;
        }
        ViseLog.m1222e("升级更新点" + releasenotes);
        this.selfDialog = new SelfDialog(this, contents, type, crc, version, isForce);
        Window window = this.selfDialog.getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.width = -1;
        lp.height = -2;
        window.setAttributes(lp);
        this.selfDialog.setDialogCancleable(false);
        this.selfDialog.setDialogOutsideCancleable(false);
        this.selfDialog.setUpgradePoint(releasenotes);
        this.selfDialog.setYesOnclickListener(getResources().getString(2131296790), new C060314());
        if (!isNeedForceUpdate(ptzType)) {
            this.selfDialog.setNoOnclickListener(getResources().getString(2131296783), new C060415());
        }
        this.selfDialog.setFinishOnclickListener(getResources().getString(2131296391), new C060516());
        this.selfDialog.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$14 */
    class C060314 implements SelfDialog.onYesOnclickListener {
        C060314() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onYesOnclickListener
        public void onYesClick() {
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$15 */
    class C060415 implements SelfDialog.onNoOnclickListener {
        C060415() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onNoOnclickListener
        public void onNoClick() {
            FVMainActivity.this.selfDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$16 */
    class C060516 implements SelfDialog.onFinishOnclickListener {
        C060516() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onFinishOnclickListener
        public void onFinishClick(boolean isUpgradeSuccess) {
            FVMainActivity.this.selfDialog.dismiss();
            if (isUpgradeSuccess) {
                BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING = FVMainActivity.this.gmuAssetsVersion;
                BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING = FVMainActivity.this.imuAssetsVersion;
            }
        }
    }

    private boolean isNeedForceUpdate(String ptzType) {
        if (!BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING.equals("00.00.00.00") && !BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING.equals("00.00.00.00")) {
            return false;
        }
        if ((!ptzType.equals("VILTA_MOBILE_FM300") && !ptzType.equals("VILTA_MOBILE_FM210")) || BlePtzParasConstant.GET_PTZ_ACTIVATE_STATUS == 2) {
            return false;
        }
        return true;
    }

    public void showMyDialogKnow(byte[] contents, int type, String crc, String version, int isForce) {
        String releasenotes;
        String ptzType = MyApplication.CURRENT_PTZ_TYPE;
        if (type == 1) {
            releasenotes = SPUtil.getParam(this, ptzType + "gmuReleasenotes", "").toString();
        } else {
            releasenotes = SPUtil.getParam(this, ptzType + "imuReleasenotes", "").toString();
        }
        ViseLog.m1222e("升级更新点" + releasenotes);
        this.selfDialog = new SelfDialog(this, contents, type, crc, version, isForce);
        Window window = this.selfDialog.getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.width = -1;
        lp.height = -2;
        window.setAttributes(lp);
        this.selfDialog.setDialogCancleable(false);
        this.selfDialog.setDialogOutsideCancleable(false);
        this.selfDialog.setUpgradePoint(releasenotes);
        this.selfDialog.setYesOnclickListener(getResources().getString(2131296790), new C060617());
        this.selfDialog.setNoOnclickListener(getResources().getString(2131296783), new C060718());
        this.selfDialog.setFinishOnclickListener(getResources().getString(2131296391), new C060819());
        this.selfDialog.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$17 */
    class C060617 implements SelfDialog.onYesOnclickListener {
        C060617() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onYesOnclickListener
        public void onYesClick() {
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$18 */
    class C060718 implements SelfDialog.onNoOnclickListener {
        C060718() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onNoOnclickListener
        public void onNoClick() {
            FVMainActivity.this.selfDialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$19 */
    class C060819 implements SelfDialog.onFinishOnclickListener {
        C060819() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialog.onFinishOnclickListener
        public void onFinishClick(boolean isUpgradeSuccess) {
            FVMainActivity.this.selfDialog.dismiss();
            if (isUpgradeSuccess) {
                if (FVMainActivity.this.connected) {
                    if (FVMainActivity.this.mUpgradeType == 1) {
                        BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING = FVMainActivity.this.gmuServerVersion;
                        return;
                    } else {
                        BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING = FVMainActivity.this.imuServerVersion;
                        return;
                    }
                }
                if (FVMainActivity.this.mUpgradeType == 1) {
                    BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING = FVMainActivity.this.gmuServerVersion;
                } else {
                    BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING = FVMainActivity.this.imuServerVersion;
                }
            }
        }
    }

    private void showGuideView(int leftPosition, int rightPosition) {
        this.guideView = new GuideView(this);
        this.guideView.setLeftHintPosition(leftPosition);
        this.guideView.setRightHintPosition(rightPosition);
        new Handler().postDelayed(new RunnableC061020(leftPosition, this), 500L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$20 */
    class RunnableC061020 implements Runnable {
        final /* synthetic */ int val$leftPosition;
        final /* synthetic */ Activity val$thisActivity;

        RunnableC061020(int i, Activity activity) {
            this.val$leftPosition = i;
            this.val$thisActivity = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 1000, 24, -3);
            layoutParams.flags |= 1024;
            WindowManager mWindowManager = FVMainActivity.this.getWindowManager();
            RelativeLayout ll_root = (RelativeLayout) FVMainActivity.this.findViewById(2131755795);
            LinearLayout ll_layout = (LinearLayout) FVMainActivity.this.findViewById(2131755630);
            FVMainActivity.this.guideView.setLeftContainer(ll_root);
            FVMainActivity.this.guideView.setRightContainer(ll_layout);
            if (this.val$leftPosition == 2) {
                FVMainActivity.this.guideView.setLeftHint(2130903091);
                FVMainActivity.this.guideView.setRightHint(2130903098);
                CameraUtils.setLabelTopBarSelectMemory(1);
                CameraUtils.setLabelTopBarSelect(1);
                CameraUtils.setBtnSettingBgColorIsYellow(true);
                CameraUtils.setBtnCameraBgColorIsYellow(false);
                CameraUtils.setBtnViltaBgColorIsYellow(false);
                CameraUtils.setBtnBackBgColorIsYellow(false);
                Util.sendIntEventMessge(107743);
            } else if (this.val$leftPosition == 1) {
                FVMainActivity.this.guideView.setLeftHint(2130903096);
                FVMainActivity.this.guideView.setRightHint(2130903093);
                CameraUtils.setLabelTopBarSelectMemory(2);
                CameraUtils.setLabelTopBarSelect(2);
                CameraUtils.setBtnSettingBgColorIsYellow(false);
                CameraUtils.setBtnCameraBgColorIsYellow(false);
                CameraUtils.setBtnViltaBgColorIsYellow(true);
                CameraUtils.setBtnBackBgColorIsYellow(false);
                Util.sendIntEventMessge(107743);
            } else {
                FVMainActivity.this.guideView.setLeftHint(2130903092);
                FVMainActivity.this.guideView.setRightHint(2130903097);
                CameraUtils.setLabelTopBarSelectMemory(3);
                CameraUtils.setLabelTopBarSelect(3);
                CameraUtils.setBtnSettingBgColorIsYellow(false);
                CameraUtils.setBtnCameraBgColorIsYellow(true);
                CameraUtils.setBtnViltaBgColorIsYellow(false);
                CameraUtils.setBtnBackBgColorIsYellow(false);
                Util.sendIntEventMessge(107743);
            }
            FVMainActivity.this.guideView.setSystemUiVisibility(4102);
            WindowManager.LayoutParams params = new WindowManager.LayoutParams();
            FVMainActivity.this.btn_next_page = new Button(this.val$thisActivity);
            FVMainActivity.this.btn_next_page.setOnClickListener(new AnonymousClass1());
            if (this.val$leftPosition != 0) {
                FVMainActivity.this.btn_next_page.setBackgroundResource(2130903094);
            } else {
                FVMainActivity.this.btn_next_page.setBackgroundResource(2130903095);
            }
            FVMainActivity.this.btn_next_page.setSystemUiVisibility(4102);
            params.width = -2;
            params.height = -2;
            params.gravity = 17;
            params.format = -3;
            params.type = 1002;
            mWindowManager.addView(FVMainActivity.this.btn_next_page, params);
            mWindowManager.addView(FVMainActivity.this.guideView, layoutParams);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$20$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                ViseLog.m1222e("nextStepOnClick");
                if (FVMainActivity.this.guideStep == 0) {
                    FVMainActivity.this.guideView.setLeftHintPosition(1);
                    FVMainActivity.this.guideView.setRightHintPosition(1);
                    FVMainActivity.this.guideView.setLeftHint(2130903096);
                    FVMainActivity.this.guideView.setRightHint(2130903093);
                    FVMainActivity.this.btn_next_page.setBackgroundResource(2130903094);
                    FVMainActivity.this.guideView.setDrawNew(true);
                    FVMainActivity.this.guideView.invalidate();
                    FVMainActivity.access$2408(FVMainActivity.this);
                    CameraUtils.setLabelTopBarSelectMemory(2);
                    CameraUtils.setLabelTopBarSelect(2);
                    CameraUtils.setBtnSettingBgColorIsYellow(false);
                    CameraUtils.setBtnCameraBgColorIsYellow(false);
                    CameraUtils.setBtnViltaBgColorIsYellow(true);
                    CameraUtils.setBtnBackBgColorIsYellow(false);
                    Util.sendIntEventMessge(107743);
                    return;
                }
                if (FVMainActivity.this.guideStep == 1) {
                    FVMainActivity.this.guideView.setLeftHintPosition(0);
                    FVMainActivity.this.guideView.setRightHintPosition(3);
                    FVMainActivity.this.guideView.setLeftHint(2130903092);
                    FVMainActivity.this.guideView.setRightHint(2130903097);
                    FVMainActivity.this.btn_next_page.setBackgroundResource(2130903095);
                    FVMainActivity.this.guideView.setDrawNew(true);
                    FVMainActivity.this.guideView.invalidate();
                    FVMainActivity.access$2408(FVMainActivity.this);
                    CameraUtils.setLabelTopBarSelectMemory(3);
                    CameraUtils.setLabelTopBarSelect(3);
                    CameraUtils.setBtnSettingBgColorIsYellow(false);
                    CameraUtils.setBtnCameraBgColorIsYellow(true);
                    CameraUtils.setBtnViltaBgColorIsYellow(false);
                    CameraUtils.setBtnBackBgColorIsYellow(false);
                    Util.sendIntEventMessge(107743);
                    return;
                }
                WindowManager mWindowManager = FVMainActivity.this.getWindowManager();
                mWindowManager.removeView(FVMainActivity.this.btn_next_page);
                mWindowManager.removeView(FVMainActivity.this.guideView);
                SPUtil.setParam(RunnableC061020.this.val$thisActivity, "isFirstLaunch", false);
                CameraUtils.setLabelTopBarSelectMemory(-1);
                CameraUtils.setLabelTopBarSelect(-1);
                CameraUtils.setBtnSettingBgColorIsYellow(false);
                CameraUtils.setBtnCameraBgColorIsYellow(false);
                CameraUtils.setBtnViltaBgColorIsYellow(false);
                CameraUtils.setBtnBackBgColorIsYellow(false);
                Util.sendIntEventMessge(107743);
            }
        }
    }

    private void removeGuideView() {
        WindowManager mWindowManager = getWindowManager();
        mWindowManager.removeView(this.btn_next_page);
        mWindowManager.removeView(this.guideView);
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        CameraUtils.setBosIsResume(true);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        CameraUtils.setBosIsResume(true);
        if (this.customToast != null) {
            this.customToast.setNeedToast(true);
        }
        MobclickAgent.onResume(this);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (getSupportState() == 0) {
                checkIsWirelessChargeSupport();
                return;
            } else {
                showGuide();
                return;
            }
        }
        showGuide();
    }

    private int getSupportState() {
        return ((Integer) SPUtil.getParam(this.activity, "save_storage_path", 0)).intValue();
    }

    private void checkIsWirelessChargeSupport() {
        WirelessChargeSupportDialog dialog = new WirelessChargeSupportDialog(this.activity);
        dialog.show();
        dialog.setOnDismissListener(new DialogInterfaceOnDismissListenerC061121());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVMainActivity$21 */
    class DialogInterfaceOnDismissListenerC061121 implements DialogInterface.OnDismissListener {
        DialogInterfaceOnDismissListenerC061121() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialog) {
            FVMainActivity.this.showGuide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGuide() {
        boolean isFirstLaunch = ((Boolean) SPUtil.getParam(this, "isFirstLaunch", true)).booleanValue();
        if (isFirstLaunch) {
            if (this.guideView == null) {
                ViseLog.m1222e("FVMainActivityonResume guideview==null");
                showGuideView(2, 0);
            } else {
                ViseLog.m1222e("FVMainActivityonResume guideview!=null");
                removeGuideView();
                showGuideView(this.guideView.getLeftHintPosition(), this.guideView.getRightHintPosition());
            }
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        CameraUtils.setBosIsResume(false);
        if (this.customToast != null) {
            this.customToast.setNeedToast(false);
            this.customToast.cancel();
        }
        MobclickAgent.onPause(this);
        ViseLog.m1222e("FVMainActivityonPause guideview!=null: " + (this.guideView != null));
        MoveTimelapseUtil.getInstance();
        if (MoveTimelapseUtil.getCameraTrackingStart() == 1) {
            if (this.connected) {
                BleByteUtil.actPTZSettingChange((byte) 16);
            }
            boolean followIng = CameraUtils.isFollowIng();
            if (followIng) {
                Util.sendIntEventMessge(106404);
            }
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
    }

    @Override // com.freevisiontech.fvmobile.activity.BaseActivity, android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ViseLog.m1222e("MainActivity onDestroy");
        if (this.mHandler != null) {
            this.mHandler.removeCallbacksAndMessages(null);
        }
        if (this.mHandlerDialog != null) {
            this.mHandlerDialog.removeCallbacksAndMessages(null);
        }
        EventBusUtil.unregister(this);
        ButterKnife.unbind(this);
        CameraUtils.clearData();
        stopScreenBrightnessTimeToDark();
    }

    private String[] setReleasenotesText(String s) {
        if (s.equals("")) {
            return null;
        }
        String substring = s.substring(3, s.length());
        Log.e("FVMainActivity", "setReleasenotesText: " + substring);
        return substring.split("##");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        setScreenBrightnessTimeToDark();
        boolean interceptor = ((Boolean) SPUtils.get(this, "pop_show_outside_click_interceptor", false)).booleanValue();
        if (interceptor) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
    }

    private void stopScreenBrightnessTimeToDark() {
        int permSystemSetting = ((Integer) SPUtil.getParam(this.activity, "permission_system_setting", 107768)).intValue();
        int timeLapseLongLight = ((Integer) SPUtil.getParam(this.activity, "time_lapse_recording_long_light", 107770)).intValue();
        if (permSystemSetting == 107768 && timeLapseLongLight == 107770 && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 0) {
            setScrennAutomaticMode();
            saveScreenBrightnessNum(this.screenBrightness);
            if (this.mHandlerDialog != null) {
                while (this.mHandlerDialog.hasMessages(106)) {
                    this.mHandlerDialog.removeMessages(106);
                }
            }
        }
    }

    private void setScreenBrightnessTimeToDark() {
        int permSystemSetting = ((Integer) SPUtil.getParam(this.activity, "permission_system_setting", 107768)).intValue();
        int timeLapseLongLight = ((Integer) SPUtil.getParam(this.activity, "time_lapse_recording_long_light", 107770)).intValue();
        if (permSystemSetting == 107768 && timeLapseLongLight == 107770 && MoveTimelapseUtil.getInstance().getCameraProgressLinear() != 0 && Build.VERSION.SDK_INT >= 23 && Settings.System.canWrite(this.activity)) {
            setScrennManualMode();
            saveScreenBrightnessNum(this.screenBrightness);
            if (this.mHandlerDialog != null) {
                while (this.mHandlerDialog.hasMessages(106)) {
                    this.mHandlerDialog.removeMessages(106);
                }
                this.mHandlerDialog.sendEmptyMessageDelayed(106, 10000L);
            }
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4 && event.getAction() == 0) {
            return false;
        }
        if (keyCode == 25 || keyCode == 24) {
            return true;
        }
        return super.onKeyDown(keyCode, event);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        if (BlePtzParasConstant.isFirmwareUpgrading) {
            Toast.makeText(this, getString(2131296793), 1).show();
        } else {
            super.onBackPressed();
        }
    }
}
