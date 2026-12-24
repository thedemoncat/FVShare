package cn.jzvd;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes22.dex */
public class JZVideoPlayerStandard extends JZVideoPlayer {
    protected static Timer DISMISS_CONTROL_VIEW_TIMER;
    public ImageView backButton;
    private BroadcastReceiver battertReceiver;
    public ImageView batteryLevel;
    public TextView clarity;
    public PopupWindow clarityPopWindow;
    public ProgressBar loadingProgressBar;
    protected Dialog mBrightnessDialog;
    protected ProgressBar mDialogBrightnessProgressBar;
    protected TextView mDialogBrightnessTextView;
    protected ImageView mDialogIcon;
    protected ProgressBar mDialogProgressBar;
    protected TextView mDialogSeekTime;
    protected TextView mDialogTotalTime;
    protected ImageView mDialogVolumeImageView;
    protected ProgressBar mDialogVolumeProgressBar;
    protected TextView mDialogVolumeTextView;
    protected DismissControlViewTimerTask mDismissControlViewTimerTask;
    protected Dialog mProgressDialog;
    public TextView mRetryBtn;
    public LinearLayout mRetryLayout;
    protected Dialog mVolumeDialog;
    public TextView replayTextView;
    public ImageView thumbImageView;
    public ImageView tinyBackImageView;
    public TextView titleTextView;
    public TextView videoCurrentTime;
    public static long LAST_GET_BATTERYLEVEL_TIME = 0;
    public static int LAST_GET_BATTERYLEVEL_PERCENT = 70;

    /* JADX INFO: renamed from: cn.jzvd.JZVideoPlayerStandard$1 */
    class C04121 extends BroadcastReceiver {
        C04121() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if ("android.intent.action.BATTERY_CHANGED".equals(action)) {
                int level = intent.getIntExtra("level", 0);
                int scale = intent.getIntExtra("scale", 100);
                int percent = (level * 100) / scale;
                JZVideoPlayerStandard.LAST_GET_BATTERYLEVEL_PERCENT = percent;
                JZVideoPlayerStandard.this.setBatteryLevel();
                JZVideoPlayerStandard.this.getContext().unregisterReceiver(JZVideoPlayerStandard.this.battertReceiver);
            }
        }
    }

    public JZVideoPlayerStandard(Context context) {
        super(context);
        this.battertReceiver = new C04121();
    }

    public JZVideoPlayerStandard(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.battertReceiver = new C04121();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void init(Context context) {
        super.init(context);
        this.titleTextView = (TextView) findViewById(C0418R.id.title);
        this.backButton = (ImageView) findViewById(C0418R.id.back);
        this.thumbImageView = (ImageView) findViewById(C0418R.id.thumb);
        this.loadingProgressBar = (ProgressBar) findViewById(C0418R.id.loading);
        this.tinyBackImageView = (ImageView) findViewById(C0418R.id.back_tiny);
        this.batteryLevel = (ImageView) findViewById(C0418R.id.battery_level);
        this.videoCurrentTime = (TextView) findViewById(C0418R.id.video_current_time);
        this.replayTextView = (TextView) findViewById(C0418R.id.replay_text);
        this.clarity = (TextView) findViewById(C0418R.id.clarity);
        this.mRetryBtn = (TextView) findViewById(C0418R.id.retry_btn);
        this.mRetryLayout = (LinearLayout) findViewById(C0418R.id.retry_layout);
        this.thumbImageView.setOnClickListener(this);
        this.backButton.setOnClickListener(this);
        this.tinyBackImageView.setOnClickListener(this);
        this.clarity.setOnClickListener(this);
        this.mRetryBtn.setOnClickListener(this);
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void setUp(Object[] dataSourceObjects, int defaultUrlMapIndex, int screen, Object... objects) {
        super.setUp(dataSourceObjects, defaultUrlMapIndex, screen, objects);
        if (objects.length != 0) {
            this.titleTextView.setText(objects[0].toString());
        }
        if (this.currentScreen == 2) {
            this.fullscreenButton.setImageResource(C0418R.drawable.jz_shrink);
            this.backButton.setVisibility(0);
            this.tinyBackImageView.setVisibility(4);
            if (((LinkedHashMap) dataSourceObjects[0]).size() == 1) {
                this.clarity.setVisibility(8);
            } else {
                this.clarity.setText(JZUtils.getKeyFromDataSource(dataSourceObjects, this.currentUrlMapIndex));
                this.clarity.setVisibility(0);
            }
            changeStartButtonSize((int) getResources().getDimension(C0418R.dimen.jz_start_button_w_h_fullscreen));
        } else if (this.currentScreen == 0 || this.currentScreen == 1) {
            this.fullscreenButton.setImageResource(C0418R.drawable.jz_enlarge);
            this.backButton.setVisibility(8);
            this.tinyBackImageView.setVisibility(4);
            changeStartButtonSize((int) getResources().getDimension(C0418R.dimen.jz_start_button_w_h_normal));
            this.clarity.setVisibility(8);
        } else if (this.currentScreen == 3) {
            this.tinyBackImageView.setVisibility(0);
            setAllControlsVisiblity(4, 4, 4, 4, 4, 4, 4);
            this.clarity.setVisibility(8);
        }
        setSystemTimeAndBattery();
        if (this.tmp_test_back) {
            this.tmp_test_back = false;
            JZVideoPlayerManager.setFirstFloor(this);
            backPress();
        }
    }

    public void changeStartButtonSize(int size) {
        ViewGroup.LayoutParams lp = this.startButton.getLayoutParams();
        lp.height = size;
        lp.width = size;
        ViewGroup.LayoutParams lp2 = this.loadingProgressBar.getLayoutParams();
        lp2.height = size;
        lp2.width = size;
    }

    @Override // cn.jzvd.JZVideoPlayer
    public int getLayoutId() {
        return C0418R.layout.jz_layout_standard;
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void onStateNormal() {
        super.onStateNormal();
        changeUiToNormal();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void onStatePreparing() {
        super.onStatePreparing();
        changeUiToPreparing();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void onStatePreparingChangingUrl(int urlMapIndex, long seekToInAdvance) {
        super.onStatePreparingChangingUrl(urlMapIndex, seekToInAdvance);
        this.loadingProgressBar.setVisibility(0);
        this.startButton.setVisibility(4);
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void onStatePlaying() {
        super.onStatePlaying();
        changeUiToPlayingClear();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void onStatePause() {
        super.onStatePause();
        changeUiToPauseShow();
        cancelDismissControlViewTimer();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void onStateError() {
        super.onStateError();
        changeUiToError();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void onStateAutoComplete() {
        super.onStateAutoComplete();
        changeUiToComplete();
        cancelDismissControlViewTimer();
    }

    @Override // cn.jzvd.JZVideoPlayer, android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        int id = v.getId();
        if (id == C0418R.id.surface_container) {
            switch (event.getAction()) {
                case 1:
                    startDismissControlViewTimer();
                    if (this.mChangePosition) {
                        long duration = getDuration();
                        long j = this.mSeekTimePosition * 100;
                        if (duration == 0) {
                            duration = 1;
                        }
                    }
                    if (!this.mChangePosition && !this.mChangeVolume) {
                        onEvent(102);
                        onClickUiToggle();
                    }
                    break;
            }
        } else if (id == C0418R.id.bottom_seek_progress) {
            switch (event.getAction()) {
                case 0:
                    cancelDismissControlViewTimer();
                    break;
                case 1:
                    startDismissControlViewTimer();
                    break;
            }
        }
        return super.onTouch(v, event);
    }

    @Override // cn.jzvd.JZVideoPlayer, android.view.View.OnClickListener
    public void onClick(View v) {
        super.onClick(v);
        int i = v.getId();
        if (i == C0418R.id.thumb) {
            if (this.dataSourceObjects == null || JZUtils.getCurrentFromDataSource(this.dataSourceObjects, this.currentUrlMapIndex) == null) {
                Toast.makeText(getContext(), getResources().getString(C0418R.string.no_url), 0).show();
                return;
            }
            if (this.currentState == 0) {
                if (!JZUtils.getCurrentFromDataSource(this.dataSourceObjects, this.currentUrlMapIndex).toString().startsWith("file") && !JZUtils.getCurrentFromDataSource(this.dataSourceObjects, this.currentUrlMapIndex).toString().startsWith("/") && !JZUtils.isWifiConnected(getContext()) && !WIFI_TIP_DIALOG_SHOWED) {
                    showWifiDialog();
                    return;
                } else {
                    startVideo();
                    onEvent(101);
                    return;
                }
            }
            if (this.currentState == 6) {
                onClickUiToggle();
                return;
            }
            return;
        }
        if (i == C0418R.id.surface_container) {
            startDismissControlViewTimer();
            return;
        }
        if (i == C0418R.id.back) {
            backPress();
            return;
        }
        if (i == C0418R.id.back_tiny) {
            if (JZVideoPlayerManager.getFirstFloor().currentScreen == 1) {
                quitFullscreenOrTinyWindow();
                return;
            } else {
                backPress();
                return;
            }
        }
        if (i == C0418R.id.clarity) {
            LayoutInflater inflater = (LayoutInflater) getContext().getSystemService("layout_inflater");
            LinearLayout layout = (LinearLayout) inflater.inflate(C0418R.layout.jz_layout_clarity, (ViewGroup) null);
            View.OnClickListener mQualityListener = new ViewOnClickListenerC04132(layout);
            for (int j = 0; j < ((LinkedHashMap) this.dataSourceObjects[0]).size(); j++) {
                String key = JZUtils.getKeyFromDataSource(this.dataSourceObjects, j);
                TextView clarityItem = (TextView) View.inflate(getContext(), C0418R.layout.jz_layout_clarity_item, null);
                clarityItem.setText(key);
                clarityItem.setTag(Integer.valueOf(j));
                layout.addView(clarityItem, j);
                clarityItem.setOnClickListener(mQualityListener);
                if (j == this.currentUrlMapIndex) {
                    clarityItem.setTextColor(Color.parseColor("#fff85959"));
                }
            }
            this.clarityPopWindow = new PopupWindow((View) layout, -2, -2, true);
            this.clarityPopWindow.setContentView(layout);
            this.clarityPopWindow.showAsDropDown(this.clarity);
            layout.measure(0, 0);
            int offsetX = this.clarity.getMeasuredWidth() / 3;
            int offsetY = this.clarity.getMeasuredHeight() / 3;
            this.clarityPopWindow.update(this.clarity, -offsetX, -offsetY, Math.round(layout.getMeasuredWidth() * 2), layout.getMeasuredHeight());
            return;
        }
        if (i == C0418R.id.retry_btn) {
            if (this.dataSourceObjects == null || JZUtils.getCurrentFromDataSource(this.dataSourceObjects, this.currentUrlMapIndex) == null) {
                Toast.makeText(getContext(), getResources().getString(C0418R.string.no_url), 0).show();
                return;
            }
            if (!JZUtils.getCurrentFromDataSource(this.dataSourceObjects, this.currentUrlMapIndex).toString().startsWith("file") && !JZUtils.getCurrentFromDataSource(this.dataSourceObjects, this.currentUrlMapIndex).toString().startsWith("/") && !JZUtils.isWifiConnected(getContext()) && !WIFI_TIP_DIALOG_SHOWED) {
                showWifiDialog();
                return;
            }
            initTextureView();
            addTextureView();
            JZMediaManager.setDataSource(this.dataSourceObjects);
            JZMediaManager.setCurrentDataSource(JZUtils.getCurrentFromDataSource(this.dataSourceObjects, this.currentUrlMapIndex));
            onStatePreparing();
            onEvent(1);
        }
    }

    /* JADX INFO: renamed from: cn.jzvd.JZVideoPlayerStandard$2 */
    class ViewOnClickListenerC04132 implements View.OnClickListener {
        final /* synthetic */ LinearLayout val$layout;

        ViewOnClickListenerC04132(LinearLayout linearLayout) {
            this.val$layout = linearLayout;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            int index = ((Integer) v.getTag()).intValue();
            JZVideoPlayerStandard.this.onStatePreparingChangingUrl(index, JZVideoPlayerStandard.this.getCurrentPositionWhenPlaying());
            JZVideoPlayerStandard.this.clarity.setText(JZUtils.getKeyFromDataSource(JZVideoPlayerStandard.this.dataSourceObjects, JZVideoPlayerStandard.this.currentUrlMapIndex));
            for (int j = 0; j < this.val$layout.getChildCount(); j++) {
                if (j == JZVideoPlayerStandard.this.currentUrlMapIndex) {
                    ((TextView) this.val$layout.getChildAt(j)).setTextColor(Color.parseColor("#fff85959"));
                } else {
                    ((TextView) this.val$layout.getChildAt(j)).setTextColor(Color.parseColor("#ffffff"));
                }
            }
            if (JZVideoPlayerStandard.this.clarityPopWindow != null) {
                JZVideoPlayerStandard.this.clarityPopWindow.dismiss();
            }
        }
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void showWifiDialog() {
        super.showWifiDialog();
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setMessage(getResources().getString(C0418R.string.tips_not_wifi));
        builder.setPositiveButton(getResources().getString(C0418R.string.tips_not_wifi_confirm), new DialogInterfaceOnClickListenerC04143());
        builder.setNegativeButton(getResources().getString(C0418R.string.tips_not_wifi_cancel), new DialogInterfaceOnClickListenerC04154());
        builder.setOnCancelListener(new DialogInterfaceOnCancelListenerC04165());
        builder.create().show();
    }

    /* JADX INFO: renamed from: cn.jzvd.JZVideoPlayerStandard$3 */
    class DialogInterfaceOnClickListenerC04143 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC04143() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            JZVideoPlayerStandard.this.onEvent(103);
            JZVideoPlayerStandard.this.startVideo();
            JZVideoPlayer.WIFI_TIP_DIALOG_SHOWED = true;
        }
    }

    /* JADX INFO: renamed from: cn.jzvd.JZVideoPlayerStandard$4 */
    class DialogInterfaceOnClickListenerC04154 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC04154() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            JZVideoPlayerStandard.this.clearFloatScreen();
        }
    }

    /* JADX INFO: renamed from: cn.jzvd.JZVideoPlayerStandard$5 */
    class DialogInterfaceOnCancelListenerC04165 implements DialogInterface.OnCancelListener {
        DialogInterfaceOnCancelListenerC04165() {
        }

        @Override // android.content.DialogInterface.OnCancelListener
        public void onCancel(DialogInterface dialog) {
            dialog.dismiss();
        }
    }

    @Override // cn.jzvd.JZVideoPlayer, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStartTrackingTouch(SeekBar seekBar) {
        super.onStartTrackingTouch(seekBar);
        cancelDismissControlViewTimer();
    }

    @Override // cn.jzvd.JZVideoPlayer, android.widget.SeekBar.OnSeekBarChangeListener
    public void onStopTrackingTouch(SeekBar seekBar) {
        super.onStopTrackingTouch(seekBar);
        if (this.currentState == 3) {
            dissmissControlView();
        } else {
            startDismissControlViewTimer();
        }
    }

    public void onClickUiToggle() {
        if (this.bottomContainer.getVisibility() != 0) {
            setSystemTimeAndBattery();
            this.clarity.setText(JZUtils.getKeyFromDataSource(this.dataSourceObjects, this.currentUrlMapIndex));
        }
        if (this.currentState == 1) {
            changeUiToPreparing();
            if (this.bottomContainer.getVisibility() != 0) {
                setSystemTimeAndBattery();
                return;
            }
            return;
        }
        if (this.currentState == 3) {
            if (this.bottomContainer.getVisibility() == 0) {
                changeUiToPlayingClear();
                return;
            } else {
                changeUiToPlayingShow();
                return;
            }
        }
        if (this.currentState == 5) {
            if (this.bottomContainer.getVisibility() == 0) {
                changeUiToPauseClear();
            } else {
                changeUiToPauseShow();
            }
        }
    }

    public void setSystemTimeAndBattery() {
        SimpleDateFormat dateFormater = new SimpleDateFormat("HH:mm");
        Date date = new Date();
        this.videoCurrentTime.setText(dateFormater.format(date));
        if (System.currentTimeMillis() - LAST_GET_BATTERYLEVEL_TIME > 30000) {
            LAST_GET_BATTERYLEVEL_TIME = System.currentTimeMillis();
            getContext().registerReceiver(this.battertReceiver, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } else {
            setBatteryLevel();
        }
    }

    public void setBatteryLevel() {
        int percent = LAST_GET_BATTERYLEVEL_PERCENT;
        if (percent < 15) {
            this.batteryLevel.setBackgroundResource(C0418R.drawable.jz_battery_level_10);
            return;
        }
        if (percent >= 15 && percent < 40) {
            this.batteryLevel.setBackgroundResource(C0418R.drawable.jz_battery_level_30);
            return;
        }
        if (percent >= 40 && percent < 60) {
            this.batteryLevel.setBackgroundResource(C0418R.drawable.jz_battery_level_50);
            return;
        }
        if (percent >= 60 && percent < 80) {
            this.batteryLevel.setBackgroundResource(C0418R.drawable.jz_battery_level_70);
            return;
        }
        if (percent >= 80 && percent < 95) {
            this.batteryLevel.setBackgroundResource(C0418R.drawable.jz_battery_level_90);
        } else if (percent >= 95 && percent <= 100) {
            this.batteryLevel.setBackgroundResource(C0418R.drawable.jz_battery_level_100);
        }
    }

    public void onCLickUiToggleToClear() {
        if (this.currentState == 1) {
            if (this.bottomContainer.getVisibility() == 0) {
                changeUiToPreparing();
            }
        } else if (this.currentState == 3) {
            if (this.bottomContainer.getVisibility() == 0) {
                changeUiToPlayingClear();
            }
        } else if (this.currentState == 5) {
            if (this.bottomContainer.getVisibility() == 0) {
                changeUiToPauseClear();
            }
        } else if (this.currentState == 6 && this.bottomContainer.getVisibility() == 0) {
            changeUiToComplete();
        }
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void setProgressAndText(int progress, long position, long duration) {
        super.setProgressAndText(progress, position, duration);
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void setBufferProgress(int bufferProgress) {
        super.setBufferProgress(bufferProgress);
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void resetProgressAndTime() {
        super.resetProgressAndTime();
    }

    public void changeUiToNormal() {
        switch (this.currentScreen) {
            case 0:
            case 1:
                setAllControlsVisiblity(0, 4, 0, 4, 0, 4, 4);
                updateStartImage();
                break;
            case 2:
                setAllControlsVisiblity(0, 4, 0, 4, 0, 4, 4);
                updateStartImage();
                break;
        }
    }

    public void changeUiToPreparing() {
        switch (this.currentScreen) {
            case 0:
            case 1:
                setAllControlsVisiblity(4, 4, 4, 0, 0, 4, 4);
                updateStartImage();
                break;
            case 2:
                setAllControlsVisiblity(4, 4, 4, 0, 0, 4, 4);
                updateStartImage();
                break;
        }
    }

    public void changeUiToPlayingShow() {
        switch (this.currentScreen) {
            case 0:
            case 1:
                setAllControlsVisiblity(0, 0, 0, 4, 4, 4, 4);
                updateStartImage();
                break;
            case 2:
                setAllControlsVisiblity(0, 0, 0, 4, 4, 4, 4);
                updateStartImage();
                break;
        }
    }

    public void changeUiToPlayingClear() {
        switch (this.currentScreen) {
            case 0:
            case 1:
                setAllControlsVisiblity(4, 4, 4, 4, 4, 0, 4);
                break;
            case 2:
                setAllControlsVisiblity(4, 4, 4, 4, 4, 0, 4);
                break;
        }
    }

    public void changeUiToPauseShow() {
        switch (this.currentScreen) {
            case 0:
            case 1:
                setAllControlsVisiblity(0, 0, 0, 4, 4, 4, 4);
                updateStartImage();
                break;
            case 2:
                setAllControlsVisiblity(0, 0, 0, 4, 4, 4, 4);
                updateStartImage();
                break;
        }
    }

    public void changeUiToPauseClear() {
        switch (this.currentScreen) {
            case 0:
            case 1:
                setAllControlsVisiblity(4, 4, 4, 4, 4, 0, 4);
                break;
            case 2:
                setAllControlsVisiblity(4, 4, 4, 4, 4, 0, 4);
                break;
        }
    }

    public void changeUiToComplete() {
        switch (this.currentScreen) {
            case 0:
            case 1:
                setAllControlsVisiblity(0, 4, 0, 4, 0, 4, 4);
                updateStartImage();
                break;
            case 2:
                setAllControlsVisiblity(0, 4, 0, 4, 0, 4, 4);
                updateStartImage();
                break;
        }
    }

    public void changeUiToError() {
        switch (this.currentScreen) {
            case 0:
            case 1:
                setAllControlsVisiblity(4, 4, 0, 4, 4, 4, 0);
                updateStartImage();
                break;
            case 2:
                setAllControlsVisiblity(0, 4, 0, 4, 4, 4, 0);
                updateStartImage();
                break;
        }
    }

    public void setAllControlsVisiblity(int topCon, int bottomCon, int startBtn, int loadingPro, int thumbImg, int bottomPro, int retryLayout) {
        this.bottomContainer.setVisibility(bottomCon);
        this.startButton.setVisibility(startBtn);
        this.loadingProgressBar.setVisibility(loadingPro);
        this.thumbImageView.setVisibility(thumbImg);
        this.mRetryLayout.setVisibility(retryLayout);
    }

    public void updateStartImage() {
        if (this.currentState == 3) {
            this.startButton.setVisibility(0);
            this.startButton.setImageResource(C0418R.drawable.jz_pause_mid);
            this.replayTextView.setVisibility(4);
        } else if (this.currentState == 7) {
            this.startButton.setVisibility(4);
            this.replayTextView.setVisibility(4);
        } else if (this.currentState == 6) {
            this.startButton.setVisibility(0);
            this.startButton.setImageResource(C0418R.drawable.jz_click_replay_selector);
            this.replayTextView.setVisibility(0);
        } else {
            this.startButton.setImageResource(C0418R.drawable.jz_play_mid);
            this.replayTextView.setVisibility(4);
        }
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void showProgressDialog(float deltaX, String seekTime, long seekTimePosition, String totalTime, long totalTimeDuration) {
        super.showProgressDialog(deltaX, seekTime, seekTimePosition, totalTime, totalTimeDuration);
        if (this.mProgressDialog == null) {
            View localView = LayoutInflater.from(getContext()).inflate(C0418R.layout.jz_dialog_progress, (ViewGroup) null);
            this.mDialogProgressBar = (ProgressBar) localView.findViewById(C0418R.id.duration_progressbar);
            this.mDialogSeekTime = (TextView) localView.findViewById(C0418R.id.tv_current);
            this.mDialogTotalTime = (TextView) localView.findViewById(C0418R.id.tv_duration);
            this.mDialogIcon = (ImageView) localView.findViewById(C0418R.id.duration_image_tip);
            this.mProgressDialog = createDialogWithView(localView);
        }
        if (!this.mProgressDialog.isShowing()) {
            this.mProgressDialog.show();
        }
        this.mDialogSeekTime.setText(seekTime);
        this.mDialogTotalTime.setText(totalTime);
        this.mDialogProgressBar.setProgress(totalTimeDuration <= 0 ? 0 : (int) ((100 * seekTimePosition) / totalTimeDuration));
        if (deltaX > 0.0f) {
            this.mDialogIcon.setBackgroundResource(C0418R.drawable.jz_forward_icon);
        } else {
            this.mDialogIcon.setBackgroundResource(C0418R.drawable.jz_backward_icon);
        }
        onCLickUiToggleToClear();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void dismissProgressDialog() {
        super.dismissProgressDialog();
        if (this.mProgressDialog != null) {
            this.mProgressDialog.dismiss();
        }
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void showVolumeDialog(float deltaY, int volumePercent) {
        super.showVolumeDialog(deltaY, volumePercent);
        if (this.mVolumeDialog == null) {
            View localView = LayoutInflater.from(getContext()).inflate(C0418R.layout.jz_dialog_volume, (ViewGroup) null);
            this.mDialogVolumeImageView = (ImageView) localView.findViewById(C0418R.id.volume_image_tip);
            this.mDialogVolumeTextView = (TextView) localView.findViewById(C0418R.id.tv_volume);
            this.mDialogVolumeProgressBar = (ProgressBar) localView.findViewById(C0418R.id.volume_progressbar);
            this.mVolumeDialog = createDialogWithView(localView);
        }
        if (!this.mVolumeDialog.isShowing()) {
            this.mVolumeDialog.show();
        }
        if (volumePercent <= 0) {
            this.mDialogVolumeImageView.setBackgroundResource(C0418R.drawable.jz_close_volume);
        } else {
            this.mDialogVolumeImageView.setBackgroundResource(C0418R.drawable.jz_add_volume);
        }
        if (volumePercent > 100) {
            volumePercent = 100;
        } else if (volumePercent < 0) {
            volumePercent = 0;
        }
        this.mDialogVolumeTextView.setText(volumePercent + "%");
        this.mDialogVolumeProgressBar.setProgress(volumePercent);
        onCLickUiToggleToClear();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void dismissVolumeDialog() {
        super.dismissVolumeDialog();
        if (this.mVolumeDialog != null) {
            this.mVolumeDialog.dismiss();
        }
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void showBrightnessDialog(int brightnessPercent) {
        super.showBrightnessDialog(brightnessPercent);
        if (this.mBrightnessDialog == null) {
            View localView = LayoutInflater.from(getContext()).inflate(C0418R.layout.jz_dialog_brightness, (ViewGroup) null);
            this.mDialogBrightnessTextView = (TextView) localView.findViewById(C0418R.id.tv_brightness);
            this.mDialogBrightnessProgressBar = (ProgressBar) localView.findViewById(C0418R.id.brightness_progressbar);
            this.mBrightnessDialog = createDialogWithView(localView);
        }
        if (!this.mBrightnessDialog.isShowing()) {
            this.mBrightnessDialog.show();
        }
        if (brightnessPercent > 100) {
            brightnessPercent = 100;
        } else if (brightnessPercent < 0) {
            brightnessPercent = 0;
        }
        this.mDialogBrightnessTextView.setText(brightnessPercent + "%");
        this.mDialogBrightnessProgressBar.setProgress(brightnessPercent);
        onCLickUiToggleToClear();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void dismissBrightnessDialog() {
        super.dismissBrightnessDialog();
        if (this.mBrightnessDialog != null) {
            this.mBrightnessDialog.dismiss();
        }
    }

    public Dialog createDialogWithView(View localView) {
        Dialog dialog = new Dialog(getContext(), C0418R.style.jz_style_dialog_progress);
        dialog.setContentView(localView);
        Window window = dialog.getWindow();
        window.addFlags(8);
        window.addFlags(32);
        window.addFlags(16);
        window.setLayout(-2, -2);
        WindowManager.LayoutParams localLayoutParams = window.getAttributes();
        localLayoutParams.gravity = 17;
        window.setAttributes(localLayoutParams);
        return dialog;
    }

    public void startDismissControlViewTimer() {
        cancelDismissControlViewTimer();
        DISMISS_CONTROL_VIEW_TIMER = new Timer();
        this.mDismissControlViewTimerTask = new DismissControlViewTimerTask();
        DISMISS_CONTROL_VIEW_TIMER.schedule(this.mDismissControlViewTimerTask, 2500L);
    }

    public void cancelDismissControlViewTimer() {
        if (DISMISS_CONTROL_VIEW_TIMER != null) {
            DISMISS_CONTROL_VIEW_TIMER.cancel();
        }
        if (this.mDismissControlViewTimerTask != null) {
            this.mDismissControlViewTimerTask.cancel();
        }
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void onAutoCompletion() {
        super.onAutoCompletion();
        cancelDismissControlViewTimer();
    }

    @Override // cn.jzvd.JZVideoPlayer
    public void onCompletion() {
        super.onCompletion();
        cancelDismissControlViewTimer();
        if (this.clarityPopWindow != null) {
            this.clarityPopWindow.dismiss();
        }
    }

    public void dissmissControlView() {
        if (this.currentState != 0 && this.currentState != 7 && this.currentState != 6) {
            post(new RunnableC04176());
        }
    }

    /* JADX INFO: renamed from: cn.jzvd.JZVideoPlayerStandard$6 */
    class RunnableC04176 implements Runnable {
        RunnableC04176() {
        }

        @Override // java.lang.Runnable
        public void run() {
            JZVideoPlayerStandard.this.bottomContainer.setVisibility(4);
            JZVideoPlayerStandard.this.startButton.setVisibility(4);
            if (JZVideoPlayerStandard.this.clarityPopWindow != null) {
                JZVideoPlayerStandard.this.clarityPopWindow.dismiss();
            }
            if (JZVideoPlayerStandard.this.currentScreen != 3) {
            }
        }
    }

    public class DismissControlViewTimerTask extends TimerTask {
        public DismissControlViewTimerTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            JZVideoPlayerStandard.this.dissmissControlView();
        }
    }
}
