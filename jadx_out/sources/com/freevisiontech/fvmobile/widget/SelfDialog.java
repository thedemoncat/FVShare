package com.freevisiontech.fvmobile.widget;

import android.app.Dialog;
import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BleFirmWareUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.NumberProgressBar;
import com.vise.log.ViseLog;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class SelfDialog extends Dialog {
    private BleFirmWareUtil bleFirmWareUtil;
    private byte[] content;
    private String crc32;
    private Button finish;
    private onFinishOnclickListener finishOnclickListener;
    private String finishStr;
    private int imageView;
    private boolean isFirmwareUpgradeSuccess;
    private int isforce;
    private ImageView iv_gif;
    private Context mContext;
    private BleFirmWareUtil.OnProgressCallback mProgressCallback;
    public NumberProgressBar mProgressbar;
    private String messagePointStr1;
    private String messagePointStr2;
    private String messagePointStr3;
    private String messagePointStr4;
    private String messageStr;
    private TextView messageTv;
    private BleFirmWareUtil.FirmwareUpgradeStateListener mlistenergmu;
    private BleFirmWareUtil.FirmwareUpgradeStateListener mlistenerimu;
    private int myType;

    /* JADX INFO: renamed from: no */
    private Button f99no;
    private onNoOnclickListener noOnclickListener;
    private String noStr;
    private int powerPercent;
    private LinearLayout rl_finish;
    private RelativeLayout rl_upgrade_ing;
    private RelativeLayout rl_upgrade_pre;
    private String titleStr;
    private TextView titleTv;
    private ImageView track_img;
    private TextView tv_upgrade_ing;
    private TextView tv_upgrade_pre1;
    private TextView tv_upgrade_pre2;
    private TextView tv_upgrade_pre3;
    private TextView tv_upgrade_pre4;
    private int type;
    private View upgrade_view;
    private int upgradingFailCount;
    private String version;
    private Button yes;
    private onYesOnclickListener yesOnclickListener;
    private String yesStr;

    public interface onFinishOnclickListener {
        void onFinishClick(boolean z);
    }

    public interface onNoOnclickListener {
        void onNoClick();
    }

    public interface onYesOnclickListener {
        void onYesClick();
    }

    public SelfDialog(Context context, byte[] contents, int type, String crc, String version, int isForce) {
        super(context, 2131427652);
        this.myType = 2;
        this.upgradingFailCount = 0;
        this.isFirmwareUpgradeSuccess = false;
        this.powerPercent = -1;
        this.mlistenergmu = new C11593();
        this.mlistenerimu = new C11604();
        this.mProgressCallback = new C11615();
        this.content = contents;
        this.type = type;
        this.crc32 = crc;
        this.version = version;
        this.isforce = isForce;
        this.mContext = context;
    }

    public void unRegisterEvent() {
        EventBusUtil.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    protected void receiveEvent(Event event) {
        switch (event.getCode()) {
            case 17:
                ViseLog.m1222e("GMU CONNECTED");
                BluetoothGatt bluetoothGatt = (BluetoothGatt) event.getData();
                ViseBluetooth.getInstance().setBluetoothGatt(bluetoothGatt);
                new Handler().postDelayed(new RunnableC11571(), 1000L);
                if (!this.bleFirmWareUtil.isGmuInBooter()) {
                    new Handler().postDelayed(new RunnableC11582(), 1500L);
                }
                break;
            case 34:
                ViseLog.m1222e("!BleUpgradeUtil.getInstance().isGmuInBooter(): " + (!this.bleFirmWareUtil.isGmuInBooter()));
                if (!this.bleFirmWareUtil.isGmuInBooter()) {
                    ViseLog.m1222e("GMU INITIATIVE DISCONNECT");
                    ViseBluetooth.getInstance().reconnectByName();
                } else if (BlePtzParasConstant.isFirmwareUpgrading) {
                    BlePtzParasConstant.isFirmwareUpgrading = false;
                    if (isShowing()) {
                        setStepThreee(this.mContext.getResources().getString(2131296784));
                    }
                }
                break;
            case 85:
                if (BlePtzParasConstant.isFirmwareUpgrading) {
                    this.upgradingFailCount = 0;
                    this.bleFirmWareUtil.writeCallbackSuccess();
                }
                break;
            case 102:
                int data = ((Integer) event.getData()).intValue();
                if (data == 97) {
                    ViseLog.m1222e("write data timeout");
                    if (BlePtzParasConstant.isFirmwareUpgrading) {
                        this.upgradingFailCount++;
                        if (this.upgradingFailCount <= 3) {
                            this.bleFirmWareUtil.reSend();
                        } else {
                            ViseLog.m1222e("写入失败后,重发3次失败");
                            this.upgradingFailCount = 0;
                            BlePtzParasConstant.isFirmwareUpgrading = false;
                            this.isFirmwareUpgradeSuccess = false;
                            setStepThreee(this.mContext.getResources().getString(2131296785));
                        }
                    }
                } else if (data == 98) {
                    ViseLog.m1222e("characteristic is null");
                } else if (data == 99) {
                    ViseLog.m1222e("write data return false");
                    if (BlePtzParasConstant.isFirmwareUpgrading) {
                        this.upgradingFailCount++;
                        if (this.upgradingFailCount <= 3) {
                            this.bleFirmWareUtil.reSend();
                        } else {
                            ViseLog.m1222e("写入失败后,重发3次失败");
                            this.upgradingFailCount = 0;
                            BlePtzParasConstant.isFirmwareUpgrading = false;
                            this.isFirmwareUpgradeSuccess = false;
                            setStepThreee(this.mContext.getResources().getString(2131296785));
                        }
                    }
                }
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                if ((value[0] & 255) == 91 || (value[0] & 255) == 92) {
                    this.bleFirmWareUtil.upgradeInfo(value);
                } else if ((value[0] & 255) == 94 || (value[0] & 255) == 76) {
                    this.bleFirmWareUtil.upgradeInfo(value);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialog$1 */
    class RunnableC11571 implements Runnable {
        RunnableC11571() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViseBluetooth.getInstance().getGattSerAndChaAndNotify(ViseBluetooth.getInstance().getSupportedGattServices());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialog$2 */
    class RunnableC11582 implements Runnable {
        RunnableC11582() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SelfDialog.this.bleFirmWareUtil.sendGmuJumpToBootCommand();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialog$3 */
    class C11593 implements BleFirmWareUtil.FirmwareUpgradeStateListener {
        C11593() {
        }

        @Override // com.freevisiontech.fvmobile.utils.BleFirmWareUtil.FirmwareUpgradeStateListener
        public void onSuccess() {
            BlePtzParasConstant.isFirmwareUpgrading = false;
            SelfDialog.this.isFirmwareUpgradeSuccess = true;
            SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296791));
            SelfDialog.this.mProgressbar.setVisibility(8);
            BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING = SelfDialog.this.version;
        }

        @Override // com.freevisiontech.fvmobile.utils.BleFirmWareUtil.FirmwareUpgradeStateListener
        public void onFailed(int result) {
            String errorCode = " G:" + result;
            if (result == 2) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.isFirmwareUpgradeSuccess = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296785) + errorCode);
                return;
            }
            if (result == 3) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296307) + errorCode);
                return;
            }
            if (result == 4) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296785) + errorCode);
                return;
            }
            if (result == 7) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296785) + errorCode);
            } else if (result == 8) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296785) + errorCode);
            } else if (result == 14) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296785) + errorCode);
            } else {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296787) + errorCode);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialog$4 */
    class C11604 implements BleFirmWareUtil.FirmwareUpgradeStateListener {
        C11604() {
        }

        @Override // com.freevisiontech.fvmobile.utils.BleFirmWareUtil.FirmwareUpgradeStateListener
        public void onSuccess() {
            BlePtzParasConstant.isFirmwareUpgrading = false;
            SelfDialog.this.isFirmwareUpgradeSuccess = true;
            SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296792));
            SelfDialog.this.mProgressbar.setVisibility(8);
            BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING = SelfDialog.this.version;
        }

        @Override // com.freevisiontech.fvmobile.utils.BleFirmWareUtil.FirmwareUpgradeStateListener
        public void onFailed(int result) {
            String errorCode = " I:" + result;
            if (result == 2) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
                return;
            }
            if (result == 3) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296307) + errorCode);
                return;
            }
            if (result == 4) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
                return;
            }
            if (result == 6) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
                return;
            }
            if (result == 7) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
                return;
            }
            if (result == 8) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
                return;
            }
            if (result == 9) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
                return;
            }
            if (result == 10) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
                return;
            }
            if (result == 12) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
            } else if (result == 13) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
            } else if (result == 14) {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
            } else {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296786) + errorCode);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialog$5 */
    class C11615 implements BleFirmWareUtil.OnProgressCallback {
        C11615() {
        }

        @Override // com.freevisiontech.fvmobile.utils.BleFirmWareUtil.OnProgressCallback
        public void onProgressChanging(int progress) {
            SelfDialog.this.mProgressbar.setProgress(progress);
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968840);
        EventBusUtil.register(this);
        initView();
        initData();
        initEvent();
        this.bleFirmWareUtil = new BleFirmWareUtil(this.mContext);
        this.bleFirmWareUtil.init(BleByteUtil.getWriteCharacteristic());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialog$6 */
    class ViewOnClickListenerC11626 implements View.OnClickListener {
        ViewOnClickListenerC11626() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            SelfDialog.this.setStepTwo();
            SelfDialog.this.displayGif();
            SelfDialog.this.powerPercent = BlePtzParasConstant.GET_PTZ_BATTERY_SURPLUS_CAPACITY_PERCENTAGE;
            if (SelfDialog.this.powerPercent <= 15 && SelfDialog.this.powerPercent > 0) {
                SelfDialog.this.setStepThreee(SelfDialog.this.mContext.getResources().getString(2131296692));
            } else {
                BlePtzParasConstant.isFirmwareUpgrading = false;
                ViseLog.m1222e(" yes onClick content  :" + SelfDialog.this.content);
                if (SelfDialog.this.type == 1) {
                    SelfDialog.this.bleFirmWareUtil.requireIntoUpdateMode(SelfDialog.this.content, SelfDialog.this.type, SelfDialog.this.crc32, SelfDialog.this.version, SelfDialog.this.mlistenergmu, SelfDialog.this.mProgressCallback);
                } else {
                    SelfDialog.this.bleFirmWareUtil.requireIntoUpdateMode(SelfDialog.this.content, SelfDialog.this.type, SelfDialog.this.crc32, SelfDialog.this.version, SelfDialog.this.mlistenerimu, SelfDialog.this.mProgressCallback);
                }
            }
            if (SelfDialog.this.yesOnclickListener != null) {
                SelfDialog.this.yesOnclickListener.onYesClick();
            }
        }
    }

    private void initEvent() {
        this.yes.setOnClickListener(new ViewOnClickListenerC11626());
        this.f99no.setOnClickListener(new ViewOnClickListenerC11637());
        this.finish.setOnClickListener(new ViewOnClickListenerC11648());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialog$7 */
    class ViewOnClickListenerC11637 implements View.OnClickListener {
        ViewOnClickListenerC11637() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (SelfDialog.this.noOnclickListener != null) {
                SelfDialog.this.noOnclickListener.onNoClick();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.SelfDialog$8 */
    class ViewOnClickListenerC11648 implements View.OnClickListener {
        ViewOnClickListenerC11648() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SelfDialog.this.finishOnclickListener != null) {
                SelfDialog.this.finishOnclickListener.onFinishClick(SelfDialog.this.isFirmwareUpgradeSuccess);
            }
        }
    }

    private void initData() {
        if (this.titleStr != null) {
        }
        if (this.messageStr != null) {
        }
        if (this.messagePointStr1 != null) {
            String gmuVersion = BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING;
            if (!"00.00.00.00".equals(gmuVersion)) {
                this.tv_upgrade_pre1.setText(this.messagePointStr1);
                setReleasenotesText(this.messagePointStr1);
                if (this.messagePointStr1.contains("$$") && this.messagePointStr1.contains("cn=") && this.messagePointStr1.contains("en=")) {
                    String[] languageSp = this.messagePointStr1.split("\\$\\$");
                    ViseLog.m1222e("onCreate: " + languageSp.length);
                    String aaa = "";
                    String bbb = "";
                    for (int i = 0; i < languageSp.length; i++) {
                        ViseLog.m1222e("鎴? " + languageSp[i]);
                        if (languageSp[i].substring(0, 3).equals("cn=")) {
                            aaa = languageSp[i];
                        } else {
                            bbb = languageSp[i];
                        }
                    }
                    if (!this.messagePointStr1.equals("")) {
                        if (Util.isZh(this.mContext)) {
                            setReleasenotesText(aaa);
                        } else {
                            setReleasenotesText(bbb);
                        }
                    }
                } else {
                    this.tv_upgrade_pre1.setText(this.messagePointStr1);
                }
            } else {
                this.tv_upgrade_pre1.setText(this.mContext.getString(2131296782));
            }
        }
        if (this.messagePointStr2 != null) {
            this.tv_upgrade_pre2.setText(this.messagePointStr2);
        }
        if (this.messagePointStr3 != null) {
            this.tv_upgrade_pre3.setText(this.messagePointStr3);
        }
        if (this.messagePointStr4 != null) {
            this.tv_upgrade_pre4.setText(this.messagePointStr4);
        }
        if (this.yesStr != null) {
            this.yes.setText(this.yesStr);
        } else {
            this.yes.setVisibility(8);
        }
        if (this.noStr != null) {
            this.f99no.setText(this.noStr);
        } else {
            this.f99no.setVisibility(8);
        }
        if (this.finishStr != null) {
            this.finish.setText(this.finishStr);
        }
        if (this.imageView != 0) {
        }
    }

    private void setReleasenotesText(String s) {
        if (s.length() >= 4) {
            String substring = s.substring(3, s.length());
            ViseLog.m1222e("setReleasenotesText: " + substring);
            String[] split = substring.split("##");
            String content = "";
            for (int i = 0; i < split.length; i++) {
                ViseLog.m1222e("onCreate: " + split[i]);
                content = content + split[i] + "\n";
            }
            this.tv_upgrade_pre1.setText(content);
        }
    }

    public void displayGif() {
        Glide.with(this.mContext).load("file:///android_asset/upgrade_loading.gif").asGif().error(2130903426).placeholder(2130903426).into(this.iv_gif);
    }

    private void initView() {
        this.yes = (Button) findViewById(2131755601);
        this.f99no = (Button) findViewById(2131756352);
        this.upgrade_view = findViewById(2131756353);
        this.tv_upgrade_pre1 = (TextView) findViewById(2131756348);
        this.tv_upgrade_pre2 = (TextView) findViewById(2131756349);
        this.tv_upgrade_pre3 = (TextView) findViewById(2131756350);
        this.tv_upgrade_pre4 = (TextView) findViewById(2131756351);
        this.rl_upgrade_pre = (RelativeLayout) findViewById(2131755599);
        this.rl_upgrade_ing = (RelativeLayout) findViewById(2131756354);
        this.rl_finish = (LinearLayout) findViewById(2131756360);
        this.tv_upgrade_ing = (TextView) findViewById(2131756357);
        this.iv_gif = (ImageView) findViewById(2131756359);
        this.finish = (Button) findViewById(2131756361);
        this.mProgressbar = (NumberProgressBar) findViewById(2131756358);
    }

    public void setUpgradePoint(String strings) {
        this.messagePointStr1 = strings;
    }

    public void setForcedToUpgrade() {
        this.f99no.setVisibility(8);
        this.upgrade_view.setVisibility(8);
    }

    public void setStepTwo() {
        this.rl_upgrade_pre.setVisibility(8);
        this.rl_upgrade_ing.setVisibility(0);
    }

    public void setStepThreee(String text) {
        this.tv_upgrade_ing.setText(text);
        this.iv_gif.setVisibility(8);
        this.rl_finish.setVisibility(0);
    }

    public void setTitle(String title) {
        this.titleStr = title;
    }

    public void setMessage(String message) {
        this.messageStr = message;
    }

    public void setImage(int image) {
        this.imageView = image;
    }

    public void setDialogCancleable(boolean cancleable) {
        setCancelable(cancleable);
    }

    public void setDialogOutsideCancleable(boolean outsideCancleable) {
        setCanceledOnTouchOutside(outsideCancleable);
    }

    public void setYesOnclickListener(String str, onYesOnclickListener onYesOnclickListener2) {
        if (str != null) {
            this.yesStr = str;
        }
        this.yesOnclickListener = onYesOnclickListener2;
    }

    public void setNoOnclickListener(String str, onNoOnclickListener onNoOnclickListener2) {
        if (str != null) {
            this.noStr = str;
        }
        this.noOnclickListener = onNoOnclickListener2;
    }

    public void setFinishOnclickListener(String str, onFinishOnclickListener onFinishOnclickListener2) {
        if (str != null) {
            this.finishStr = str;
        }
        this.finishOnclickListener = onFinishOnclickListener2;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        unRegisterEvent();
    }
}
