package com.freevisiontech.fvmobile.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import com.alanapi.switchbutton.SwitchButton;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import com.freevisiontech.fvmobile.utils.BleNotifyDataUtil;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.EventBusUtil;
import com.freevisiontech.fvmobile.utils.HexUtil;
import com.freevisiontech.utils.ScreenOrientationUtil;
import com.vise.log.ViseLog;
import java.util.Arrays;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVPTZSettingPop implements View.OnClickListener {
    private OrientationBroadPopup broad;
    private ImageView btn_back;
    private FVCameraManager cameraManager;
    private Context context;
    private int height;
    private LinearLayout imagin_action_linear;
    private SwitchButton imagin_action_switchButton;
    private ImageView iv_all_follow_select;
    private ImageView iv_custom_select;
    private ImageView iv_fpv_follow_select;
    private ImageView iv_half_follow_select;
    private ImageView iv_no_follow_select;
    private ImageView iv_sport_select;
    private ImageView iv_walk_select;
    private ImageView iv_wheel_heading_axis_select;
    private ImageView iv_wheel_heel_focus_select;
    private ImageView iv_wheel_pitch_axis_select;
    private ImageView iv_wheel_roll_axis_select;
    private ImageView iv_wheel_zoom_select;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private ScrollView ll_contextual_model;
    private LinearLayout ll_ptz;
    private LinearLayout manual_model_linear;
    private View parentView;
    private PopupWindow pop;
    private RelativeLayout rl_all_follow_mode;
    private RelativeLayout rl_contextual_mode;
    private RelativeLayout rl_contextual_model;
    private RelativeLayout rl_custom_isvisible;
    private RelativeLayout rl_custom_model;
    private RelativeLayout rl_focusing_wheel_out_item;
    private View rl_focusing_wheel_view;
    private RelativeLayout rl_follow_mode;
    private RelativeLayout rl_fpv_follow_mode;
    private RelativeLayout rl_half_follow_mode;
    private RelativeLayout rl_label_focusing_wheel_mode;
    private RelativeLayout rl_no_follow_mode;
    private RelativeLayout rl_pitch_axis_lock;
    private RelativeLayout rl_pitch_spped;
    private RelativeLayout rl_roll_speed;
    private RelativeLayout rl_sport_model;
    private RelativeLayout rl_walk_model;
    private RelativeLayout rl_wheel_heading_axis;
    private RelativeLayout rl_wheel_heel_focus;
    private RelativeLayout rl_wheel_pitch_axis;
    private RelativeLayout rl_wheel_roll_axis;
    private RelativeLayout rl_wheel_zoom;
    private RelativeLayout rl_yaw_speed;
    private ScrollView scrollView;
    private SeekBar seekbar_pitch_speed;
    private SeekBar seekbar_roll_speed;
    private SeekBar seekbar_yaw_speed;
    private SelfDialogKnowTwo selfDialogKnowTwo;
    private SwitchButton swCharging;
    private SwitchButton switchButton;
    private TextView title;
    private TextView tv_pitch_pg_speed;
    private TextView tv_roll_pg_speed;
    private TextView tv_yaw_pg_speed;
    private View view;
    private int whoIsSelect = 0;
    private int stirPosition = -1;
    private boolean scaleSlide = false;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC11045();

    public void init(Context context, View parent) {
        this.context = context;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.parentView = parent;
        this.view = LayoutInflater.from(context).inflate(2130968773, (ViewGroup) null);
        this.scrollView = (ScrollView) this.view.findViewById(2131755153);
        initPop(this.view);
        EventBusUtil.register(this);
        this.height = Util.getDeviceSize(context).y - Util.dip2px(context, 30.0f);
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (LinearLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        this.broad = new OrientationBroadPopup(this, null);
        IntentFilter filter = new IntentFilter();
        filter.addAction("com.freevison.Orientation");
        context.registerReceiver(this.broad, filter);
        int orientation = ScreenOrientationUtil.getInstance().getOrientation();
        if (orientation != -1) {
            if (orientation == 0) {
                sendToHandler(10);
            } else if (orientation == 90) {
                sendToHandler(11);
            } else if (orientation == 180) {
                sendToHandler(12);
            } else if (orientation == 270) {
                sendToHandler(13);
            }
        }
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC10921());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC11012());
        CameraUtils.setFrameLayerNumber(1);
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            this.stirPosition = 0;
            if (this.stirPosition == 0) {
                setBackgroundColorSelectOne();
                this.rl_contextual_model.setBackgroundColor(context.getResources().getColor(2131623962));
            }
        }
        if (CameraUtils.getCurrentPageIndex() == 2) {
            if (this.cameraManager.getCameraManagerType() == 2) {
                int cameraLevel = FVCameraManager.GetCameraLevel(context);
                if (cameraLevel == 2) {
                    this.rl_wheel_zoom.setVisibility(8);
                } else {
                    this.rl_wheel_zoom.setVisibility(0);
                }
            } else {
                this.rl_wheel_zoom.setVisibility(8);
            }
        }
        BleByteUtil.setPTZParameters((byte) 71, (byte) 1);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$1 */
    class ViewOnClickListenerC10921 implements View.OnClickListener {
        ViewOnClickListenerC10921() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVPTZSettingPop.this.pop != null) {
                FVPTZSettingPop.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$2 */
    class ViewOnClickListenerC11012 implements View.OnClickListener {
        ViewOnClickListenerC11012() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVPTZSettingPop.this.pop != null) {
                FVPTZSettingPop.this.pop.dismiss();
                CameraUtils.setFrameLayerNumber(0);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
                    if (this.title.getText().toString().equals(this.context.getString(2131296427))) {
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向下   向下   向下    FVPTZSettingPop     第一界面   第一界面");
                    } else if (this.rl_contextual_mode.getVisibility() == 0) {
                        if (this.stirPosition == 3) {
                            this.seekbar_pitch_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837755));
                            this.seekbar_pitch_speed.setThumb(this.context.getResources().getDrawable(2130903312));
                        } else if (this.stirPosition == 4) {
                            this.seekbar_yaw_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837755));
                            this.seekbar_yaw_speed.setThumb(this.context.getResources().getDrawable(2130903312));
                        } else if (this.stirPosition == 5) {
                            this.seekbar_roll_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837755));
                            this.seekbar_roll_speed.setThumb(this.context.getResources().getDrawable(2130903312));
                        }
                        if (this.stirPosition == 3) {
                            int progress = this.seekbar_pitch_speed.getProgress() + 5;
                            if (progress > 100) {
                                progress = 100;
                            }
                            this.tv_pitch_pg_speed.setText(progress + "");
                            this.seekbar_pitch_speed.setProgress(progress);
                            boolean conn_custom_pitch = ViseBluetooth.getInstance().isConnected();
                            if (conn_custom_pitch) {
                                BleByteUtil.setPTZParameters((byte) 9, (byte) progress, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                            } else {
                                Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                            }
                            Log.e("---------------", "---------  5555   4444   8888  --------   rl_pitch_spped " + progress);
                        } else if (this.stirPosition == 4) {
                            int progress2 = this.seekbar_yaw_speed.getProgress() + 5;
                            if (progress2 > 100) {
                                progress2 = 100;
                            }
                            this.tv_yaw_pg_speed.setText(progress2 + "");
                            this.seekbar_yaw_speed.setProgress(progress2);
                            boolean conn_custom_yaw = ViseBluetooth.getInstance().isConnected();
                            if (conn_custom_yaw) {
                                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress2);
                            } else {
                                Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                            }
                            Log.e("---------------", "---------  5555   4444   8888  --------   rl_yaw_speed " + progress2);
                        } else if (this.stirPosition == 5) {
                            int progress3 = this.seekbar_roll_speed.getProgress() + 5;
                            if (progress3 > 100) {
                                progress3 = 100;
                            }
                            this.tv_roll_pg_speed.setText(progress3 + "");
                            this.seekbar_roll_speed.setProgress(progress3);
                            boolean conn_custom_yaw2 = ViseBluetooth.getInstance().isConnected();
                            if (conn_custom_yaw2) {
                                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress3, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                            } else {
                                Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                            }
                            Log.e("---------------", "---------  5555   4444   8888  --------   rl_roll_speed " + progress3);
                        }
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向下   向下   向下    FVPTZSettingPop     情景模式设置   情景模式设置");
                    } else if (this.rl_follow_mode.getVisibility() == 0) {
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向下   向下   向下    FVPTZSettingPop     跟随模式设置   跟随模式设置");
                    } else if (this.rl_label_focusing_wheel_mode.getVisibility() == 0) {
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向下   向下   向下    FVPTZSettingPop     调焦拨轮功能   调焦拨轮功能");
                    }
                    break;
                }
                break;
            case 107702:
                if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
                    if (this.title.getText().toString().equals(this.context.getString(2131296427))) {
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     第一界面   第一界面");
                    } else if (this.rl_contextual_mode.getVisibility() == 0) {
                        if (this.stirPosition == 3) {
                            this.seekbar_pitch_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837755));
                            this.seekbar_pitch_speed.setThumb(this.context.getResources().getDrawable(2130903312));
                        } else if (this.stirPosition == 4) {
                            this.seekbar_yaw_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837755));
                            this.seekbar_yaw_speed.setThumb(this.context.getResources().getDrawable(2130903312));
                        } else if (this.stirPosition == 5) {
                            this.seekbar_roll_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837755));
                            this.seekbar_roll_speed.setThumb(this.context.getResources().getDrawable(2130903312));
                        }
                        if (this.stirPosition == 3) {
                            Log.e("---------------", "---------  5555   4444   8888  --------   rl_pitch_spped ");
                            int progress4 = this.seekbar_pitch_speed.getProgress() - 5;
                            if (progress4 < 0) {
                                progress4 = 0;
                            }
                            this.tv_pitch_pg_speed.setText(progress4 + "");
                            this.seekbar_pitch_speed.setProgress(progress4);
                            boolean conn_custom_pitch2 = ViseBluetooth.getInstance().isConnected();
                            if (conn_custom_pitch2) {
                                BleByteUtil.setPTZParameters((byte) 9, (byte) progress4, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                            } else {
                                Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                            }
                        } else if (this.stirPosition == 4) {
                            Log.e("---------------", "---------  5555   4444   8888  --------   rl_yaw_speed ");
                            int progress5 = this.seekbar_yaw_speed.getProgress() - 5;
                            if (progress5 < 0) {
                                progress5 = 0;
                            }
                            this.tv_yaw_pg_speed.setText(progress5 + "");
                            this.seekbar_yaw_speed.setProgress(progress5);
                            boolean conn_custom_yaw3 = ViseBluetooth.getInstance().isConnected();
                            if (conn_custom_yaw3) {
                                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress5);
                            } else {
                                Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                            }
                        } else if (this.stirPosition == 5) {
                            Log.e("---------------", "---------  5555   4444   8888  --------   rl_roll_speed ");
                            int progress6 = this.seekbar_roll_speed.getProgress() - 5;
                            if (progress6 < 0) {
                                progress6 = 0;
                            }
                            this.tv_roll_pg_speed.setText(progress6 + "");
                            this.seekbar_roll_speed.setProgress(progress6);
                            boolean conn_custom_yaw4 = ViseBluetooth.getInstance().isConnected();
                            if (conn_custom_yaw4) {
                                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress6, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                            } else {
                                Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                            }
                        }
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     情景模式设置   情景模式设置");
                    } else if (this.rl_follow_mode.getVisibility() == 0) {
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     跟随模式设置   跟随模式设置");
                    } else if (this.rl_label_focusing_wheel_mode.getVisibility() == 0) {
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     调焦拨轮功能   调焦拨轮功能");
                    }
                    break;
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
                    if (this.title.getText().toString().equals(this.context.getString(2131296427))) {
                        setBackgroundColorSettingPopSelect(this.stirPosition);
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 OK键  OK键  OK键    FVPTZSettingPop     第一界面   第一界面");
                    } else if (this.rl_contextual_mode.getVisibility() == 0) {
                        if (this.rl_custom_isvisible.getVisibility() != 0 || this.stirPosition <= 2) {
                            setBackgroundColorSceneModeSettingSelect(this.stirPosition);
                        }
                        Log.e("-----------------", "----------  7777  8888  9999   -------  210 OK键  OK键  OK键    FVPTZSettingPop     情景模式设置   情景模式设置");
                    } else if (this.rl_follow_mode.getVisibility() == 0) {
                        new Handler().postDelayed(new RunnableC11023(), 50L);
                    } else if (this.rl_label_focusing_wheel_mode.getVisibility() == 0) {
                        new Handler().postDelayed(new RunnableC11034(), 50L);
                    }
                    break;
                }
                break;
            case 107704:
                if (CameraUtils.getFrameLayerNumber() == 1) {
                    if (this.title.getText().toString().equals(this.context.getString(2131296427))) {
                        if (this.pop != null) {
                            this.pop.dismiss();
                            CameraUtils.setFrameLayerNumber(0);
                        }
                    } else {
                        this.title.setText(this.context.getString(2131296427));
                        this.btn_back.setVisibility(8);
                        this.ll_contextual_model.setVisibility(8);
                        this.ll_ptz.setVisibility(0);
                        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
                            this.stirPosition = 0;
                            if (this.stirPosition == 0) {
                                setBackgroundColorSelectOne();
                                this.rl_contextual_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                            }
                        }
                        this.scaleSlide = false;
                        this.seekbar_pitch_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                        this.seekbar_pitch_speed.setThumb(this.context.getResources().getDrawable(2130903313));
                        this.seekbar_yaw_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                        this.seekbar_yaw_speed.setThumb(this.context.getResources().getDrawable(2130903313));
                        this.seekbar_roll_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                        this.seekbar_roll_speed.setThumb(this.context.getResources().getDrawable(2130903313));
                    }
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                    break;
                }
                break;
            case 107757:
                if (CameraUtils.getFrameLayerNumber() == 1) {
                    FM210labelCameraStirUp();
                    if (this.pop != null) {
                        if (this.title.getText().toString().equals(this.context.getString(2131296427))) {
                            Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     第一界面   第一界面");
                            break;
                        } else if (this.rl_contextual_mode.getVisibility() == 0 && this.stirPosition >= 3 && this.stirPosition <= 5) {
                            this.seekbar_pitch_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                            this.seekbar_pitch_speed.setThumb(this.context.getResources().getDrawable(2130903313));
                            this.seekbar_yaw_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                            this.seekbar_yaw_speed.setThumb(this.context.getResources().getDrawable(2130903313));
                            this.seekbar_roll_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                            this.seekbar_roll_speed.setThumb(this.context.getResources().getDrawable(2130903313));
                            break;
                        }
                    }
                }
                break;
            case 107758:
                if (CameraUtils.getFrameLayerNumber() == 1) {
                    FM210labelCameraStirDown();
                    if (this.pop != null) {
                        if (this.title.getText().toString().equals(this.context.getString(2131296427))) {
                            Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     第一界面   第一界面");
                            break;
                        } else if (this.rl_contextual_mode.getVisibility() == 0 && this.stirPosition >= 3 && this.stirPosition <= 5) {
                            this.seekbar_pitch_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                            this.seekbar_pitch_speed.setThumb(this.context.getResources().getDrawable(2130903313));
                            this.seekbar_yaw_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                            this.seekbar_yaw_speed.setThumb(this.context.getResources().getDrawable(2130903313));
                            this.seekbar_roll_speed.setProgressDrawable(this.context.getResources().getDrawable(2130837753));
                            this.seekbar_roll_speed.setThumb(this.context.getResources().getDrawable(2130903313));
                            break;
                        }
                    }
                }
                break;
            case 107759:
                if (CameraUtils.getFrameLayerNumber() == 1 && !this.title.getText().toString().equals(this.context.getString(2131296427)) && this.rl_label_focusing_wheel_mode.getVisibility() == 0) {
                    setBackgroundColorSettingPopSelect(2);
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$3 */
    class RunnableC11023 implements Runnable {
        RunnableC11023() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVPTZSettingPop.this.setBackgroundColorFollowModeSelect(FVPTZSettingPop.this.stirPosition);
            Log.e("-----------------", "----------  7777  8888  9999   -------  210 OK键  OK键  OK键    FVPTZSettingPop     跟随模式设置   跟随模式设置");
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$4 */
    class RunnableC11034 implements Runnable {
        RunnableC11034() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVPTZSettingPop.this.setBackgroundColorFocusingWheelModeSelect(FVPTZSettingPop.this.stirPosition);
        }
    }

    private void controlTriaxial(int index) {
        byte data = 0;
        switch (index) {
            case 0:
                data = 0;
                break;
            case 1:
                data = 1;
                break;
            case 2:
                data = 2;
                break;
            case 3:
                data = 3;
                break;
            case 4:
                data = 4;
                break;
        }
        BleByteUtil.setPTZParameters((byte) 86, data);
    }

    private void FM210labelCameraStirUp() {
        if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
            if (this.title.getText().toString().equals(this.context.getString(2131296427))) {
                this.stirPosition--;
                if (this.stirPosition < 0) {
                    this.stirPosition = 0;
                }
                if (this.stirPosition == 0) {
                    setBackgroundColorSelectOne();
                    this.rl_contextual_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 1) {
                    setBackgroundColorSelectOne();
                    this.rl_pitch_axis_lock.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 2) {
                    setBackgroundColorSelectOne();
                    this.rl_focusing_wheel_out_item.setBackgroundColor(this.context.getResources().getColor(2131623962));
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     第一界面   第一界面");
                return;
            }
            if (this.rl_contextual_mode.getVisibility() == 0) {
                if (this.scaleSlide) {
                    if (this.stirPosition == 3) {
                        Log.e("---------------", "---------  5555   4444   8888  --------   rl_pitch_spped ");
                        int progress = this.seekbar_pitch_speed.getProgress() - 5;
                        if (progress < 0) {
                            progress = 0;
                        }
                        this.tv_pitch_pg_speed.setText(progress + "");
                        this.seekbar_pitch_speed.setProgress(progress);
                        boolean conn_custom_pitch = ViseBluetooth.getInstance().isConnected();
                        if (conn_custom_pitch) {
                            BleByteUtil.setPTZParameters((byte) 9, (byte) progress, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                        } else {
                            Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                        }
                    } else if (this.stirPosition == 4) {
                        Log.e("---------------", "---------  5555   4444   8888  --------   rl_yaw_speed ");
                        int progress2 = this.seekbar_yaw_speed.getProgress() - 5;
                        if (progress2 < 0) {
                            progress2 = 0;
                        }
                        this.tv_yaw_pg_speed.setText(progress2 + "");
                        this.seekbar_yaw_speed.setProgress(progress2);
                        boolean conn_custom_yaw = ViseBluetooth.getInstance().isConnected();
                        if (conn_custom_yaw) {
                            BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress2);
                        } else {
                            Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                        }
                    } else if (this.stirPosition == 5) {
                        Log.e("---------------", "---------  5555   4444   8888  --------   rl_roll_speed ");
                        int progress3 = this.seekbar_roll_speed.getProgress() - 5;
                        if (progress3 < 0) {
                            progress3 = 0;
                        }
                        this.tv_roll_pg_speed.setText(progress3 + "");
                        this.seekbar_roll_speed.setProgress(progress3);
                        boolean conn_custom_yaw2 = ViseBluetooth.getInstance().isConnected();
                        if (conn_custom_yaw2) {
                            BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress3, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                        } else {
                            Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                        }
                    }
                } else {
                    this.stirPosition--;
                    if (this.stirPosition < 0) {
                        this.stirPosition = 0;
                    }
                    if (this.stirPosition == 0) {
                        setBackgroundColorSelectOne();
                        this.rl_walk_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                    } else if (this.stirPosition == 1) {
                        setBackgroundColorSelectOne();
                        this.rl_sport_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                    } else if (this.stirPosition == 2) {
                        setBackgroundColorSelectOne();
                        this.rl_custom_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                    }
                    if (this.rl_custom_isvisible.getVisibility() == 0) {
                        if (this.stirPosition == 3) {
                            setBackgroundColorSelectOne();
                            this.rl_pitch_spped.setBackgroundColor(this.context.getResources().getColor(2131623962));
                        } else if (this.stirPosition == 4) {
                            setBackgroundColorSelectOne();
                            this.rl_yaw_speed.setBackgroundColor(this.context.getResources().getColor(2131623962));
                        } else if (this.stirPosition == 5) {
                            setBackgroundColorSelectOne();
                            this.rl_roll_speed.setBackgroundColor(this.context.getResources().getColor(2131623962));
                        }
                    }
                    if (this.stirPosition >= 0 && this.stirPosition <= 5) {
                        scrollViewMoveToTopDistance(this.stirPosition);
                    }
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     情景模式设置   情景模式设置");
                return;
            }
            if (this.rl_follow_mode.getVisibility() == 0) {
                this.stirPosition--;
                if (this.stirPosition < 0) {
                    this.stirPosition = 0;
                }
                if (this.stirPosition == 0) {
                    setBackgroundColorSelectOne();
                    this.rl_all_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 1) {
                    setBackgroundColorSelectOne();
                    this.rl_half_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 2) {
                    setBackgroundColorSelectOne();
                    this.rl_no_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 3) {
                    setBackgroundColorSelectOne();
                    this.rl_fpv_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131623962));
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     跟随模式设置   跟随模式设置");
                return;
            }
            if (this.rl_label_focusing_wheel_mode.getVisibility() == 0) {
                this.stirPosition--;
                if (this.stirPosition < 0) {
                    this.stirPosition = 0;
                }
                if (this.cameraManager.getCameraManagerType() == 2) {
                    int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
                    if (cameraLevel == 2 && this.stirPosition == 1) {
                        this.stirPosition = 0;
                    }
                } else if (this.stirPosition == 1) {
                    this.stirPosition = 0;
                }
                if (this.stirPosition == 0) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_heel_focus.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 1) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_zoom.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 2) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_roll_axis.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 3) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_heading_axis.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 4) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_pitch_axis.setBackgroundColor(this.context.getResources().getColor(2131623962));
                }
                if (this.stirPosition >= 0 && this.stirPosition <= 5) {
                    scrollViewMoveToTopfocusWheelDistance(this.stirPosition);
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向上   向上   向上    FVPTZSettingPop     调焦拨轮功能   调焦拨轮功能");
            }
        }
    }

    private void FM210labelCameraStirDown() {
        if (CameraUtils.getFrameLayerNumber() == 1 && this.pop != null) {
            if (this.title.getText().toString().equals(this.context.getString(2131296427))) {
                this.stirPosition++;
                if (this.stirPosition > 2) {
                    this.stirPosition = 2;
                }
                if (this.stirPosition == 0) {
                    setBackgroundColorSelectOne();
                    this.rl_contextual_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 1) {
                    setBackgroundColorSelectOne();
                    this.rl_pitch_axis_lock.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 2) {
                    setBackgroundColorSelectOne();
                    this.rl_focusing_wheel_out_item.setBackgroundColor(this.context.getResources().getColor(2131623962));
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向下   向下   向下    FVPTZSettingPop     第一界面   第一界面");
                return;
            }
            if (this.rl_contextual_mode.getVisibility() == 0) {
                if (this.scaleSlide) {
                    if (this.stirPosition == 3) {
                        int progress = this.seekbar_pitch_speed.getProgress() + 5;
                        if (progress > 100) {
                            progress = 100;
                        }
                        this.tv_pitch_pg_speed.setText(progress + "");
                        this.seekbar_pitch_speed.setProgress(progress);
                        boolean conn_custom_pitch = ViseBluetooth.getInstance().isConnected();
                        if (conn_custom_pitch) {
                            BleByteUtil.setPTZParameters((byte) 9, (byte) progress, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                        } else {
                            Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                        }
                        Log.e("---------------", "---------  5555   4444   8888  --------   rl_pitch_spped " + progress);
                    } else if (this.stirPosition == 4) {
                        int progress2 = this.seekbar_yaw_speed.getProgress() + 5;
                        if (progress2 > 100) {
                            progress2 = 100;
                        }
                        this.tv_yaw_pg_speed.setText(progress2 + "");
                        this.seekbar_yaw_speed.setProgress(progress2);
                        boolean conn_custom_yaw = ViseBluetooth.getInstance().isConnected();
                        if (conn_custom_yaw) {
                            BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress2);
                        } else {
                            Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                        }
                        Log.e("---------------", "---------  5555   4444   8888  --------   rl_yaw_speed " + progress2);
                    } else if (this.stirPosition == 5) {
                        int progress3 = this.seekbar_roll_speed.getProgress() + 5;
                        if (progress3 > 100) {
                            progress3 = 100;
                        }
                        this.tv_roll_pg_speed.setText(progress3 + "");
                        this.seekbar_roll_speed.setProgress(progress3);
                        boolean conn_custom_yaw2 = ViseBluetooth.getInstance().isConnected();
                        if (conn_custom_yaw2) {
                            BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress3, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                        } else {
                            Toast.makeText(this.context, this.context.getResources().getString(2131296491), 0).show();
                        }
                        Log.e("---------------", "---------  5555   4444   8888  --------   rl_roll_speed " + progress3);
                    }
                } else {
                    this.stirPosition++;
                    if (this.rl_custom_isvisible.getVisibility() == 0) {
                        if (this.stirPosition > 5) {
                            this.stirPosition = 5;
                        }
                    } else if (this.stirPosition > 2) {
                        this.stirPosition = 2;
                    }
                    if (this.stirPosition == 0) {
                        setBackgroundColorSelectOne();
                        this.rl_walk_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                    } else if (this.stirPosition == 1) {
                        setBackgroundColorSelectOne();
                        this.rl_sport_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                    } else if (this.stirPosition == 2) {
                        setBackgroundColorSelectOne();
                        this.rl_custom_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                    }
                    if (this.rl_custom_isvisible.getVisibility() == 0) {
                        if (this.stirPosition == 3) {
                            setBackgroundColorSelectOne();
                            this.rl_pitch_spped.setBackgroundColor(this.context.getResources().getColor(2131623962));
                        } else if (this.stirPosition == 4) {
                            setBackgroundColorSelectOne();
                            this.rl_yaw_speed.setBackgroundColor(this.context.getResources().getColor(2131623962));
                        } else if (this.stirPosition == 5) {
                            setBackgroundColorSelectOne();
                            this.rl_roll_speed.setBackgroundColor(this.context.getResources().getColor(2131623962));
                        }
                    }
                    if (this.stirPosition >= 0 && this.stirPosition <= 5) {
                        scrollViewMoveToTopDistance(this.stirPosition);
                    }
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向下   向下   向下    FVPTZSettingPop     情景模式设置   情景模式设置");
                return;
            }
            if (this.rl_follow_mode.getVisibility() == 0) {
                this.stirPosition++;
                if (this.stirPosition > 3) {
                    this.stirPosition = 3;
                }
                if (this.stirPosition == 0) {
                    setBackgroundColorSelectOne();
                    this.rl_all_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 1) {
                    setBackgroundColorSelectOne();
                    this.rl_half_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 2) {
                    setBackgroundColorSelectOne();
                    this.rl_no_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 3) {
                    setBackgroundColorSelectOne();
                    this.rl_fpv_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131623962));
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向下   向下   向下    FVPTZSettingPop     跟随模式设置   跟随模式设置");
                return;
            }
            if (this.rl_label_focusing_wheel_mode.getVisibility() == 0) {
                this.stirPosition++;
                if (this.stirPosition > 4) {
                    this.stirPosition = 4;
                }
                if (this.cameraManager.getCameraManagerType() == 2) {
                    int cameraLevel = FVCameraManager.GetCameraLevel(this.context);
                    if (cameraLevel == 2 && this.stirPosition == 1) {
                        this.stirPosition = 2;
                    }
                } else if (this.stirPosition == 1) {
                    this.stirPosition = 2;
                }
                if (this.stirPosition == 0) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_heel_focus.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 1) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_zoom.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 2) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_roll_axis.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 3) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_heading_axis.setBackgroundColor(this.context.getResources().getColor(2131623962));
                } else if (this.stirPosition == 4) {
                    setBackgroundColorSelectOne();
                    this.rl_wheel_pitch_axis.setBackgroundColor(this.context.getResources().getColor(2131623962));
                }
                if (this.stirPosition >= 0 && this.stirPosition <= 5) {
                    scrollViewMoveToTopfocusWheelDistance(this.stirPosition);
                }
                Log.e("-----------------", "----------  7777  8888  9999   -------  210 波轮拨动向下   向下   向下    FVPTZSettingPop     调焦拨轮功能   调焦拨轮功能");
            }
        }
    }

    private void scrollViewMoveToTopDistance(int stirPos) {
        if (stirPos == 0) {
            int stP = this.rl_walk_model.getTop();
            this.ll_contextual_model.scrollTo(0, stP);
            return;
        }
        if (stirPos == 1) {
            int stP2 = this.rl_sport_model.getTop();
            this.ll_contextual_model.scrollTo(0, stP2);
            return;
        }
        if (stirPos == 2) {
            int stP3 = this.rl_custom_model.getTop();
            this.ll_contextual_model.scrollTo(0, stP3);
            return;
        }
        if (stirPos == 3) {
            int stP4 = this.rl_pitch_spped.getTop() + this.rl_custom_model.getTop();
            this.ll_contextual_model.scrollTo(0, stP4);
        } else if (stirPos == 4) {
            int stP5 = this.rl_yaw_speed.getTop() + this.rl_custom_model.getTop();
            this.ll_contextual_model.scrollTo(0, stP5);
        } else if (stirPos == 5) {
            int stP6 = this.rl_roll_speed.getTop() + this.rl_custom_model.getTop();
            this.ll_contextual_model.scrollTo(0, stP6);
        }
    }

    private void scrollViewMoveToTopfocusWheelDistance(int stirPos) {
        if (stirPos == 0) {
            int stP = this.rl_wheel_heel_focus.getTop();
            this.ll_contextual_model.scrollTo(0, stP);
            return;
        }
        if (stirPos == 1) {
            int stP2 = this.rl_wheel_zoom.getTop();
            this.ll_contextual_model.scrollTo(0, stP2);
            return;
        }
        if (stirPos == 2) {
            int stP3 = this.rl_wheel_roll_axis.getTop();
            this.ll_contextual_model.scrollTo(0, stP3);
        } else if (stirPos == 3) {
            int stP4 = this.rl_wheel_heading_axis.getTop();
            this.ll_contextual_model.scrollTo(0, stP4);
        } else if (stirPos == 4) {
            int stP5 = this.rl_wheel_pitch_axis.getTop();
            this.ll_contextual_model.scrollTo(0, stP5);
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVPTZSettingPop x0, ViewOnClickListenerC10921 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVPTZSettingPop.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVPTZSettingPop.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVPTZSettingPop.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVPTZSettingPop.this.sendToHandler(13);
                }
            }
        }
    }

    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$5 */
    class HandlerC11045 extends Handler {
        HandlerC11045() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVPTZSettingPop.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVPTZSettingPop.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVPTZSettingPop.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVPTZSettingPop.this.setHorUiNinety270();
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero180() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(8);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(0);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(0);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = this.height;
        linearParams.width = (this.height * 2) / 3;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height;
        linearParams2.width = this.height / 3;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height;
        linearParams3.width = this.height / 3;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        this.layout_camera_shortcut_pop_out_linear.setRotation(180.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(0);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = this.height;
        linearParams.width = (this.height * 2) / 3;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height;
        linearParams2.width = this.height / 3;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = (this.height * 2) / 3;
        linearParams.width = this.height;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height / 3;
        linearParams2.width = this.height;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(-90.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety270() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(8);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(0);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = (this.height * 2) / 3;
        linearParams.width = this.height;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height / 3;
        linearParams2.width = this.height;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height / 3;
        linearParams3.width = this.height;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        this.layout_camera_shortcut_pop_out_linear.setRotation(90.0f);
    }

    public View getView() {
        return this.view;
    }

    public void setPop(PopupWindow pop) {
        this.pop = pop;
        if (pop != null) {
            pop.setOnDismissListener(new C11056());
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$6 */
    class C11056 implements PopupWindow.OnDismissListener {
        C11056() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            FVPTZSettingPop.this.context.unregisterReceiver(FVPTZSettingPop.this.broad);
            EventBus.getDefault().unregister(this);
            CameraUtils.setFrameLayerNumber(0);
        }
    }

    public void unRegisterEvent() {
        if (this.broad != null) {
            this.context.unregisterReceiver(this.broad);
        }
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
            case 34:
                if (BlePtzParasConstant.SET_MANUAL_MODE_SWITCH == 0) {
                    if (this.switchButton != null) {
                        this.switchButton.setChecked(false);
                    }
                } else if (this.switchButton != null) {
                    this.switchButton.setChecked(true);
                }
                break;
            case 119:
                byte[] value = (byte[]) event.getData();
                if ((value[1] & 255) != 31) {
                    ViseLog.m1222e("upgrade receive data :byte[]:" + Arrays.toString(value) + " ,hex: " + HexUtil.encodeHexStr(value));
                }
                if ((value[0] & 255) == 90) {
                    if ((value[1] & 255) == 5) {
                        clearEnableFollow();
                        if ((value[2] & 255) == 0) {
                            setEnableTrueOrfalse(this.iv_half_follow_select, this.rl_half_follow_mode);
                        } else if ((value[2] & 255) == 1) {
                            setEnableTrueOrfalse(this.iv_all_follow_select, this.rl_all_follow_mode);
                        } else if ((value[2] & 255) == 2) {
                            setEnableTrueOrfalse(this.iv_no_follow_select, this.rl_no_follow_mode);
                        } else {
                            String ptzType = (String) SPUtils.get(this.context, "current_ptz_type", "");
                            if (ptzType.equals("VILTA_MOBILE_FM300")) {
                                if (BlePtzParasConstant.SET_FM300_KALEIDOSCOPE_MODE_SWITCH != 0) {
                                    Toast.makeText(this.context, 2131296687, 0).show();
                                    setEnableTrueOrfalse(this.iv_fpv_follow_select, this.rl_fpv_follow_mode);
                                    this.imagin_action_switchButton.setChecked(false);
                                    BlePtzParasConstant.SET_FM300_KALEIDOSCOPE_MODE_SWITCH = 0;
                                } else {
                                    setEnableTrueOrfalse(this.iv_fpv_follow_select, this.rl_fpv_follow_mode);
                                }
                            } else {
                                setEnableTrueOrfalse(this.iv_fpv_follow_select, this.rl_fpv_follow_mode);
                            }
                        }
                    } else if ((value[1] & 255) == 25) {
                        clearEnableContextual();
                        if ((value[2] & 255) == 0) {
                            this.iv_custom_select.setVisibility(0);
                        } else if ((value[2] & 255) == 1) {
                            setEnableTrueOrfalse(this.iv_walk_select, this.rl_walk_model);
                        } else if ((value[2] & 255) == 2) {
                            setEnableTrueOrfalse(this.iv_sport_select, this.rl_sport_model);
                        }
                    }
                    break;
                } else if ((value[0] & 255) == 165) {
                    byte settingnotifydata = BleNotifyDataUtil.getInstance().setPtzSettingParametersNotifyData(value);
                    if (settingnotifydata == 9) {
                    }
                }
                break;
            case 129:
                if (this.pop != null) {
                    this.pop.dismiss();
                }
                break;
        }
    }

    private void initPop(View view) {
        this.title = (TextView) view.findViewById(2131755030);
        this.btn_back = (ImageView) view.findViewById(2131755796);
        this.ll_ptz = (LinearLayout) view.findViewById(2131756130);
        this.rl_contextual_model = (RelativeLayout) view.findViewById(2131756131);
        this.rl_pitch_axis_lock = (RelativeLayout) view.findViewById(2131756134);
        this.switchButton = (SwitchButton) view.findViewById(2131756011);
        this.swCharging = (SwitchButton) view.findViewById(2131756157);
        this.ll_contextual_model = (ScrollView) view.findViewById(2131756136);
        this.rl_contextual_mode = (RelativeLayout) view.findViewById(2131756137);
        this.rl_walk_model = (RelativeLayout) view.findViewById(2131755971);
        this.rl_sport_model = (RelativeLayout) view.findViewById(2131755973);
        this.rl_custom_model = (RelativeLayout) view.findViewById(2131755975);
        this.iv_walk_select = (ImageView) view.findViewById(2131755972);
        this.iv_sport_select = (ImageView) view.findViewById(2131755974);
        this.iv_custom_select = (ImageView) view.findViewById(2131755976);
        this.rl_follow_mode = (RelativeLayout) view.findViewById(2131756138);
        this.rl_all_follow_mode = (RelativeLayout) view.findViewById(2131756139);
        this.rl_half_follow_mode = (RelativeLayout) view.findViewById(2131756141);
        this.rl_fpv_follow_mode = (RelativeLayout) view.findViewById(2131756159);
        this.rl_no_follow_mode = (RelativeLayout) view.findViewById(2131756143);
        this.iv_all_follow_select = (ImageView) view.findViewById(2131756140);
        this.iv_half_follow_select = (ImageView) view.findViewById(2131756142);
        this.iv_fpv_follow_select = (ImageView) view.findViewById(2131756160);
        this.iv_no_follow_select = (ImageView) view.findViewById(2131756144);
        this.rl_custom_isvisible = (RelativeLayout) view.findViewById(2131755978);
        this.seekbar_pitch_speed = (SeekBar) view.findViewById(2131755980);
        this.tv_pitch_pg_speed = (TextView) view.findViewById(2131755981);
        this.seekbar_yaw_speed = (SeekBar) view.findViewById(2131755983);
        this.tv_yaw_pg_speed = (TextView) view.findViewById(2131755984);
        this.seekbar_roll_speed = (SeekBar) view.findViewById(2131756158);
        this.tv_roll_pg_speed = (TextView) view.findViewById(2131755987);
        this.rl_pitch_spped = (RelativeLayout) view.findViewById(2131755979);
        this.rl_yaw_speed = (RelativeLayout) view.findViewById(2131755982);
        this.rl_roll_speed = (RelativeLayout) view.findViewById(2131755985);
        this.imagin_action_linear = (LinearLayout) view.findViewById(2131756148);
        this.imagin_action_switchButton = (SwitchButton) view.findViewById(2131756151);
        this.imagin_action_linear.setVisibility(8);
        String ptzType = (String) SPUtils.get(this.context, "current_ptz_type", "");
        boolean connected = ViseBluetooth.getInstance().isConnected();
        if (ptzType.equals("VILTA_MOBILE_FM300") && connected) {
            this.imagin_action_linear.setVisibility(0);
        } else {
            this.imagin_action_linear.setVisibility(8);
        }
        this.manual_model_linear = (LinearLayout) view.findViewById(2131756152);
        this.manual_model_linear.setVisibility(8);
        if (ptzType.equals("") && CameraUtils.getCurrentPageIndex() == 0) {
            this.manual_model_linear.setVisibility(0);
        } else {
            this.manual_model_linear.setVisibility(8);
        }
        this.rl_walk_model.setOnClickListener(this);
        this.rl_sport_model.setOnClickListener(this);
        this.rl_custom_model.setOnClickListener(this);
        this.rl_all_follow_mode.setOnClickListener(this);
        this.rl_half_follow_mode.setOnClickListener(this);
        this.rl_no_follow_mode.setOnClickListener(this);
        this.rl_fpv_follow_mode.setOnClickListener(this);
        this.rl_focusing_wheel_out_item = (RelativeLayout) view.findViewById(2131756145);
        this.rl_label_focusing_wheel_mode = (RelativeLayout) view.findViewById(2131756161);
        this.rl_wheel_heel_focus = (RelativeLayout) view.findViewById(2131756162);
        this.rl_wheel_zoom = (RelativeLayout) view.findViewById(2131756164);
        this.rl_wheel_roll_axis = (RelativeLayout) view.findViewById(2131756166);
        this.rl_wheel_heading_axis = (RelativeLayout) view.findViewById(2131756168);
        this.rl_wheel_pitch_axis = (RelativeLayout) view.findViewById(2131756170);
        this.rl_focusing_wheel_view = view.findViewById(2131756147);
        this.iv_wheel_heel_focus_select = (ImageView) view.findViewById(2131756163);
        this.iv_wheel_zoom_select = (ImageView) view.findViewById(2131756165);
        this.iv_wheel_roll_axis_select = (ImageView) view.findViewById(2131756167);
        this.iv_wheel_heading_axis_select = (ImageView) view.findViewById(2131756169);
        this.iv_wheel_pitch_axis_select = (ImageView) view.findViewById(2131756171);
        this.rl_wheel_heel_focus.setOnClickListener(this);
        this.rl_wheel_zoom.setOnClickListener(this);
        this.rl_wheel_roll_axis.setOnClickListener(this);
        this.rl_wheel_heading_axis.setOnClickListener(this);
        this.rl_wheel_pitch_axis.setOnClickListener(this);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            this.rl_focusing_wheel_out_item.setVisibility(0);
            this.rl_focusing_wheel_view.setVisibility(0);
        }
        this.title.setText(this.context.getString(2131296427));
        this.btn_back.setVisibility(8);
        ViseLog.m1222e("手动模式开关初始值" + BlePtzParasConstant.SET_MANUAL_MODE_SWITCH);
        if (BlePtzParasConstant.SET_MANUAL_MODE_SWITCH == 0) {
            this.switchButton.setChecked(false);
            Log.e("----------------", "---------  888888  -----  setCheck  false  false  false  false  -------");
        } else {
            this.switchButton.setChecked(true);
            Log.e("----------------", "---------  888888  -----  setCheck  true  true  true  true  -------");
        }
        if (BlePtzParasConstant.SET_FM300_KALEIDOSCOPE_MODE_SWITCH == 0) {
            this.imagin_action_switchButton.setChecked(false);
        } else {
            this.imagin_action_switchButton.setChecked(true);
        }
        if (BlePtzParasConstant.SET_PHONE_BATTERY_CHARGING_SWITCH == 0) {
            this.swCharging.setChecked(false);
        } else {
            this.swCharging.setChecked(true);
        }
        this.rl_contextual_model.setOnClickListener(new ViewOnClickListenerC11067());
        this.rl_pitch_axis_lock.setOnClickListener(new ViewOnClickListenerC11078());
        this.rl_focusing_wheel_out_item.setOnClickListener(new ViewOnClickListenerC11089());
        this.imagin_action_switchButton.setOnCheckedChangeListener(new C109310());
        this.switchButton.setOnCheckedChangeListener(new C109411());
        this.swCharging.setOnCheckedChangeListener(new C109512());
        this.seekbar_pitch_speed.setOnSeekBarChangeListener(new C109613());
        this.seekbar_yaw_speed.setOnSeekBarChangeListener(new C109714());
        this.seekbar_roll_speed.setOnSeekBarChangeListener(new C109815());
        this.btn_back.setOnClickListener(new ViewOnClickListenerC109916());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$7 */
    class ViewOnClickListenerC11067 implements View.OnClickListener {
        ViewOnClickListenerC11067() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FVPTZSettingPop.this.setBackgroundColorSettingPopSelect(0);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$8 */
    class ViewOnClickListenerC11078 implements View.OnClickListener {
        ViewOnClickListenerC11078() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FVPTZSettingPop.this.setBackgroundColorSettingPopSelect(1);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$9 */
    class ViewOnClickListenerC11089 implements View.OnClickListener {
        ViewOnClickListenerC11089() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVPTZSettingPop.this.setBackgroundColorSettingPopSelect(2);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$10 */
    class C109310 implements CompoundButton.OnCheckedChangeListener {
        C109310() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
            boolean connected = ViseBluetooth.getInstance().isConnected();
            if (isChecked) {
                if (!connected) {
                    Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296491), 0).show();
                    return;
                } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 3) {
                    Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296687), 0).show();
                    FVPTZSettingPop.this.imagin_action_switchButton.setChecked(false);
                    return;
                } else {
                    BleByteUtil.setPTZParameters((byte) 49, (byte) 1);
                    return;
                }
            }
            if (!connected) {
                Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296491), 0).show();
            } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 3) {
                Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296687), 0).show();
                FVPTZSettingPop.this.imagin_action_switchButton.setChecked(false);
            } else {
                BleByteUtil.setPTZParameters((byte) 49, (byte) 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$11 */
    class C109411 implements CompoundButton.OnCheckedChangeListener {
        C109411() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean isChecked) {
            boolean connected = ViseBluetooth.getInstance().isConnected();
            if (isChecked) {
                if (!connected) {
                    Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296491), 0).show();
                    return;
                } else {
                    ViseLog.m1222e("打开手动开关");
                    BleByteUtil.setPTZParameters((byte) 18, (byte) 1);
                    return;
                }
            }
            if (!connected) {
                Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296491), 0).show();
            } else {
                ViseLog.m1222e("关闭手动开关");
                BleByteUtil.setPTZParameters((byte) 18, (byte) 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$12 */
    class C109512 implements CompoundButton.OnCheckedChangeListener {
        C109512() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            boolean connected = ViseBluetooth.getInstance().isConnected();
            if (isChecked) {
                if (!connected) {
                    Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296491), 0).show();
                    return;
                } else {
                    BleByteUtil.setPTZParameters((byte) 24, (byte) 1);
                    return;
                }
            }
            if (!connected) {
                Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296491), 0).show();
            } else {
                BleByteUtil.setPTZParameters((byte) 24, (byte) 0);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$13 */
    class C109613 implements SeekBar.OnSeekBarChangeListener {
        C109613() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            int progress = seekBar.getProgress();
            FVPTZSettingPop.this.tv_pitch_pg_speed.setText(progress + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            Log.e("---------------", "--------  6666   7777   8888   onStopTrackingTouch  -------");
            int progress = seekBar.getProgress();
            FVPTZSettingPop.this.tv_pitch_pg_speed.setText(progress + "");
            boolean conn_custom_pitch = ViseBluetooth.getInstance().isConnected();
            if (!conn_custom_pitch) {
                Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296491), 0).show();
            } else {
                BleByteUtil.setPTZParameters((byte) 9, (byte) progress, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$14 */
    class C109714 implements SeekBar.OnSeekBarChangeListener {
        C109714() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            int progress = seekBar.getProgress();
            FVPTZSettingPop.this.tv_yaw_pg_speed.setText(progress + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            FVPTZSettingPop.this.tv_yaw_pg_speed.setText(progress + "");
            boolean conn_custom_yaw = ViseBluetooth.getInstance().isConnected();
            if (!conn_custom_yaw) {
                Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296491), 0).show();
            } else {
                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$15 */
    class C109815 implements SeekBar.OnSeekBarChangeListener {
        C109815() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean b) {
            int progress = seekBar.getProgress();
            FVPTZSettingPop.this.tv_roll_pg_speed.setText(progress + "");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            int progress = seekBar.getProgress();
            FVPTZSettingPop.this.tv_roll_pg_speed.setText(progress + "");
            boolean conn_custom_yaw = ViseBluetooth.getInstance().isConnected();
            if (!conn_custom_yaw) {
                Toast.makeText(FVPTZSettingPop.this.context, FVPTZSettingPop.this.context.getResources().getString(2131296491), 0).show();
            } else {
                BleByteUtil.setPTZParameters((byte) 9, (byte) BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR, (byte) progress, (byte) BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$16 */
    class ViewOnClickListenerC109916 implements View.OnClickListener {
        ViewOnClickListenerC109916() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FVPTZSettingPop.this.title.setText(FVPTZSettingPop.this.context.getString(2131296427));
            FVPTZSettingPop.this.btn_back.setVisibility(8);
            FVPTZSettingPop.this.ll_contextual_model.setVisibility(8);
            FVPTZSettingPop.this.ll_ptz.setVisibility(0);
            Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
            if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
                FVPTZSettingPop.this.stirPosition = 0;
                if (FVPTZSettingPop.this.stirPosition == 0) {
                    FVPTZSettingPop.this.setBackgroundColorSelectOne();
                    FVPTZSettingPop.this.rl_contextual_model.setBackgroundColor(FVPTZSettingPop.this.context.getResources().getColor(2131623962));
                }
            }
        }
    }

    private void setEnableTrueOrfalse(ImageView image, RelativeLayout rllayout) {
        image.setVisibility(0);
        rllayout.setEnabled(false);
    }

    private void clearEnableContextual() {
        this.iv_walk_select.setVisibility(8);
        this.iv_sport_select.setVisibility(8);
        this.iv_custom_select.setVisibility(8);
        this.rl_walk_model.setEnabled(true);
        this.rl_sport_model.setEnabled(true);
        this.rl_custom_model.setEnabled(true);
    }

    private void clearEnableFollow() {
        this.iv_all_follow_select.setVisibility(8);
        this.iv_half_follow_select.setVisibility(8);
        this.iv_no_follow_select.setVisibility(8);
        this.iv_fpv_follow_select.setVisibility(8);
        this.rl_all_follow_mode.setEnabled(true);
        this.rl_half_follow_mode.setEnabled(true);
        this.rl_no_follow_mode.setEnabled(true);
        this.rl_fpv_follow_mode.setEnabled(true);
    }

    private void clearFocusingWheelMode() {
        this.iv_wheel_heel_focus_select.setVisibility(8);
        this.iv_wheel_zoom_select.setVisibility(8);
        this.iv_wheel_roll_axis_select.setVisibility(8);
        this.iv_wheel_heading_axis_select.setVisibility(8);
        this.iv_wheel_pitch_axis_select.setVisibility(8);
        this.rl_wheel_heel_focus.setEnabled(true);
        this.rl_wheel_zoom.setEnabled(true);
        this.rl_wheel_roll_axis.setEnabled(true);
        this.rl_wheel_heading_axis.setEnabled(true);
        this.rl_wheel_pitch_axis.setEnabled(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131755971:
                clearEnableContextual();
                this.rl_custom_isvisible.setVisibility(8);
                boolean conn_walk = ViseBluetooth.getInstance().isConnected();
                if (conn_walk) {
                    setEnableTrueOrfalse(this.iv_walk_select, this.rl_walk_model);
                    BleByteUtil.setPTZParameters((byte) 25, (byte) 1);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131755973:
                clearEnableContextual();
                this.rl_custom_isvisible.setVisibility(8);
                boolean connsport = ViseBluetooth.getInstance().isConnected();
                if (connsport) {
                    setEnableTrueOrfalse(this.iv_sport_select, this.rl_sport_model);
                    BleByteUtil.setPTZParameters((byte) 25, (byte) 2);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131755975:
                clearEnableContextual();
                this.rl_custom_isvisible.setVisibility(0);
                boolean connected = ViseBluetooth.getInstance().isConnected();
                if (connected) {
                    setEnableTrueOrfalse(this.iv_custom_select, this.rl_custom_model);
                    BleByteUtil.setPTZParameters((byte) 25, (byte) 0);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131756139:
                clearEnableFollow();
                boolean conn_all_follow = ViseBluetooth.getInstance().isConnected();
                if (conn_all_follow) {
                    setEnableTrueOrfalse(this.iv_all_follow_select, this.rl_all_follow_mode);
                    BleByteUtil.setPTZParameters((byte) 5, (byte) 1);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131756141:
                clearEnableFollow();
                boolean conn_half_follow = ViseBluetooth.getInstance().isConnected();
                if (conn_half_follow) {
                    setEnableTrueOrfalse(this.iv_half_follow_select, this.rl_half_follow_mode);
                    BleByteUtil.setPTZParameters((byte) 5, (byte) 0);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131756143:
                clearEnableFollow();
                boolean conn_no_follow = ViseBluetooth.getInstance().isConnected();
                if (conn_no_follow) {
                    setEnableTrueOrfalse(this.iv_no_follow_select, this.rl_no_follow_mode);
                    BleByteUtil.setPTZParameters((byte) 5, (byte) 2);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131756159:
                String gmuVersion = BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING;
                String imuVersion = BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING;
                boolean conn_fpv_follow = ViseBluetooth.getInstance().isConnected();
                if (conn_fpv_follow) {
                    String ptzType = (String) SPUtils.get(this.context, "current_ptz_type", "");
                    if (ptzType.equals("")) {
                        if (compareVersion(gmuVersion, "01.00.00.35") && compareVersion(imuVersion, "1.0.0.30")) {
                            clearEnableFollow();
                            setEnableTrueOrfalse(this.iv_fpv_follow_select, this.rl_fpv_follow_mode);
                            BleByteUtil.setPTZParameters((byte) 5, (byte) 3);
                        } else {
                            showMyDialogKnow();
                        }
                    } else if (ptzType.equals("VILTA_MOBILE_FM300") && BlePtzParasConstant.SET_FM300_KALEIDOSCOPE_MODE_SWITCH != 0) {
                        Toast.makeText(this.context, this.context.getResources().getString(2131296431), 0).show();
                    } else {
                        clearEnableFollow();
                        setEnableTrueOrfalse(this.iv_fpv_follow_select, this.rl_fpv_follow_mode);
                        BleByteUtil.setPTZParameters((byte) 5, (byte) 3);
                    }
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131756162:
                clearFocusingWheelMode();
                boolean conn_heel_focus = ViseBluetooth.getInstance().isConnected();
                if (conn_heel_focus) {
                    setEnableTrueOrfalse(this.iv_wheel_heel_focus_select, this.rl_wheel_heel_focus);
                    controlTriaxial(0);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131756164:
                clearFocusingWheelMode();
                boolean conn_zoom = ViseBluetooth.getInstance().isConnected();
                if (conn_zoom) {
                    setEnableTrueOrfalse(this.iv_wheel_zoom_select, this.rl_wheel_zoom);
                    controlTriaxial(1);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131756166:
                clearFocusingWheelMode();
                boolean conn_roll_axis = ViseBluetooth.getInstance().isConnected();
                if (conn_roll_axis) {
                    setEnableTrueOrfalse(this.iv_wheel_roll_axis_select, this.rl_wheel_roll_axis);
                    controlTriaxial(2);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131756168:
                clearFocusingWheelMode();
                boolean conn_heading_axis = ViseBluetooth.getInstance().isConnected();
                if (conn_heading_axis) {
                    setEnableTrueOrfalse(this.iv_wheel_heading_axis_select, this.rl_wheel_heading_axis);
                    controlTriaxial(3);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2131756170:
                clearFocusingWheelMode();
                boolean conn_pitch_axis = ViseBluetooth.getInstance().isConnected();
                if (conn_pitch_axis) {
                    setEnableTrueOrfalse(this.iv_wheel_pitch_axis_select, this.rl_wheel_pitch_axis);
                    controlTriaxial(4);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBackgroundColorSettingPopSelect(int select) {
        switch (select) {
            case 0:
                this.title.setText(this.context.getString(2131296318));
                this.btn_back.setVisibility(0);
                this.ll_ptz.setVisibility(8);
                this.ll_contextual_model.setVisibility(0);
                this.rl_contextual_mode.setVisibility(0);
                this.rl_follow_mode.setVisibility(8);
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    this.rl_label_focusing_wheel_mode.setVisibility(8);
                }
                clearEnableContextual();
                this.iv_custom_select.setVisibility(8);
                if (BlePtzParasConstant.SET_CONTEXTUAL_MODEL == 0) {
                    setEnableTrueOrfalse(this.iv_custom_select, this.rl_custom_model);
                    this.rl_custom_isvisible.setVisibility(0);
                    this.seekbar_pitch_speed.setProgress(BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR);
                    this.seekbar_yaw_speed.setProgress(BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR);
                    this.seekbar_roll_speed.setProgress(BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR);
                    this.tv_pitch_pg_speed.setText(BlePtzParasConstant.SET_PITCH_OF_FOLLOW_SPEED_SETTING_FOR + "");
                    this.tv_yaw_pg_speed.setText(BlePtzParasConstant.SET_YAW_OF_FOLLOW_SPEED_SETTING_FOR + "");
                    this.tv_roll_pg_speed.setText(BlePtzParasConstant.SET_ROLL_OF_FOLLOW_SPEED_SETTING_FOR + "");
                } else if (BlePtzParasConstant.SET_CONTEXTUAL_MODEL == 1) {
                    setEnableTrueOrfalse(this.iv_walk_select, this.rl_walk_model);
                    this.rl_custom_isvisible.setVisibility(8);
                } else if (BlePtzParasConstant.SET_CONTEXTUAL_MODEL == 2) {
                    setEnableTrueOrfalse(this.iv_sport_select, this.rl_sport_model);
                    this.rl_custom_isvisible.setVisibility(8);
                }
                Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
                    this.stirPosition = 0;
                    if (this.stirPosition == 0) {
                        setBackgroundColorSelectOne();
                        this.rl_walk_model.setBackgroundColor(this.context.getResources().getColor(2131623962));
                    }
                    break;
                }
                break;
            case 1:
                this.title.setText(this.context.getString(2131296405));
                this.btn_back.setVisibility(0);
                this.ll_ptz.setVisibility(8);
                this.ll_contextual_model.setVisibility(0);
                this.rl_contextual_mode.setVisibility(8);
                this.rl_follow_mode.setVisibility(0);
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    this.rl_label_focusing_wheel_mode.setVisibility(8);
                }
                clearEnableFollow();
                if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 0) {
                    setEnableTrueOrfalse(this.iv_half_follow_select, this.rl_half_follow_mode);
                } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 1) {
                    setEnableTrueOrfalse(this.iv_all_follow_select, this.rl_all_follow_mode);
                } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 2) {
                    setEnableTrueOrfalse(this.iv_no_follow_select, this.rl_no_follow_mode);
                } else if (BlePtzParasConstant.SET_PTZ_FOLLOW_MODE == 3) {
                    setEnableTrueOrfalse(this.iv_fpv_follow_select, this.rl_fpv_follow_mode);
                }
                Boolean isConnectedFm = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                if (CameraUtils.getCurrentPageIndex() == 2 && isConnectedFm.booleanValue()) {
                    this.stirPosition = 0;
                    if (this.stirPosition == 0) {
                        setBackgroundColorSelectOne();
                        this.rl_all_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131623962));
                    }
                    break;
                }
                break;
            case 2:
                this.title.setText(this.context.getString(2131296514));
                this.btn_back.setVisibility(0);
                this.ll_ptz.setVisibility(8);
                this.ll_contextual_model.setVisibility(0);
                this.rl_contextual_mode.setVisibility(8);
                this.rl_follow_mode.setVisibility(8);
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    this.rl_label_focusing_wheel_mode.setVisibility(0);
                }
                clearFocusingWheelMode();
                if (BlePtzParasConstant.SET_FOCUS_KNOB_FUNCTION == 0) {
                    setEnableTrueOrfalse(this.iv_wheel_heel_focus_select, this.rl_wheel_heel_focus);
                } else if (BlePtzParasConstant.SET_FOCUS_KNOB_FUNCTION == 1) {
                    setEnableTrueOrfalse(this.iv_wheel_zoom_select, this.rl_wheel_zoom);
                } else if (BlePtzParasConstant.SET_FOCUS_KNOB_FUNCTION == 2) {
                    setEnableTrueOrfalse(this.iv_wheel_roll_axis_select, this.rl_wheel_roll_axis);
                } else if (BlePtzParasConstant.SET_FOCUS_KNOB_FUNCTION == 3) {
                    setEnableTrueOrfalse(this.iv_wheel_heading_axis_select, this.rl_wheel_heading_axis);
                } else if (BlePtzParasConstant.SET_FOCUS_KNOB_FUNCTION == 4) {
                    setEnableTrueOrfalse(this.iv_wheel_pitch_axis_select, this.rl_wheel_pitch_axis);
                }
                Boolean isConnected3 = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
                if (CameraUtils.getCurrentPageIndex() == 2 && isConnected3.booleanValue()) {
                    this.stirPosition = 0;
                    if (this.stirPosition == 0) {
                        setBackgroundColorSelectOne();
                        this.rl_wheel_heel_focus.setBackgroundColor(this.context.getResources().getColor(2131623962));
                    }
                    break;
                }
                break;
        }
    }

    private void setBackgroundColorSceneModeSettingSelect(int select) {
        switch (select) {
            case 0:
                clearEnableContextual();
                this.rl_custom_isvisible.setVisibility(8);
                boolean conn_walk = ViseBluetooth.getInstance().isConnected();
                if (conn_walk) {
                    setEnableTrueOrfalse(this.iv_walk_select, this.rl_walk_model);
                    BleByteUtil.setPTZParameters((byte) 25, (byte) 1);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 1:
                clearEnableContextual();
                this.rl_custom_isvisible.setVisibility(8);
                boolean connsport = ViseBluetooth.getInstance().isConnected();
                if (connsport) {
                    setEnableTrueOrfalse(this.iv_sport_select, this.rl_sport_model);
                    BleByteUtil.setPTZParameters((byte) 25, (byte) 2);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2:
                clearEnableContextual();
                this.rl_custom_isvisible.setVisibility(0);
                boolean connected = ViseBluetooth.getInstance().isConnected();
                if (connected) {
                    setEnableTrueOrfalse(this.iv_custom_select, this.rl_custom_model);
                    BleByteUtil.setPTZParameters((byte) 25, (byte) 0);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBackgroundColorFocusingWheelModeSelect(int select) {
        switch (select) {
            case 0:
                clearFocusingWheelMode();
                boolean conn_heel_focus = ViseBluetooth.getInstance().isConnected();
                if (conn_heel_focus) {
                    setEnableTrueOrfalse(this.iv_wheel_heel_focus_select, this.rl_wheel_heel_focus);
                    controlTriaxial(0);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 1:
                clearFocusingWheelMode();
                boolean conn_zoom = ViseBluetooth.getInstance().isConnected();
                if (conn_zoom) {
                    setEnableTrueOrfalse(this.iv_wheel_zoom_select, this.rl_wheel_zoom);
                    controlTriaxial(1);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2:
                clearFocusingWheelMode();
                boolean conn_roll_axis = ViseBluetooth.getInstance().isConnected();
                if (conn_roll_axis) {
                    setEnableTrueOrfalse(this.iv_wheel_roll_axis_select, this.rl_wheel_roll_axis);
                    controlTriaxial(2);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 3:
                clearFocusingWheelMode();
                boolean conn_heading_axis = ViseBluetooth.getInstance().isConnected();
                if (conn_heading_axis) {
                    setEnableTrueOrfalse(this.iv_wheel_heading_axis_select, this.rl_wheel_heading_axis);
                    controlTriaxial(3);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 4:
                clearFocusingWheelMode();
                boolean conn_pitch_axis = ViseBluetooth.getInstance().isConnected();
                if (conn_pitch_axis) {
                    setEnableTrueOrfalse(this.iv_wheel_pitch_axis_select, this.rl_wheel_pitch_axis);
                    controlTriaxial(4);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBackgroundColorFollowModeSelect(int select) {
        switch (select) {
            case 0:
                clearEnableFollow();
                boolean conn_all_follow = ViseBluetooth.getInstance().isConnected();
                if (conn_all_follow) {
                    setEnableTrueOrfalse(this.iv_all_follow_select, this.rl_all_follow_mode);
                    BleByteUtil.setPTZParameters((byte) 5, (byte) 1);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 1:
                clearEnableFollow();
                boolean conn_half_follow = ViseBluetooth.getInstance().isConnected();
                if (conn_half_follow) {
                    setEnableTrueOrfalse(this.iv_half_follow_select, this.rl_half_follow_mode);
                    BleByteUtil.setPTZParameters((byte) 5, (byte) 0);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 2:
                clearEnableFollow();
                boolean conn_no_follow = ViseBluetooth.getInstance().isConnected();
                if (conn_no_follow) {
                    setEnableTrueOrfalse(this.iv_no_follow_select, this.rl_no_follow_mode);
                    BleByteUtil.setPTZParameters((byte) 5, (byte) 2);
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
            case 3:
                String gmuVersion = BlePtzParasConstant.GET_GMU_FIRMWARE_APP_VERSION_STRING;
                String imuVersion = BlePtzParasConstant.GET_IMU_FIRMWARE_APP_VERSION_STRING;
                boolean conn_fpv_follow = ViseBluetooth.getInstance().isConnected();
                if (conn_fpv_follow) {
                    String ptzType = (String) SPUtils.get(this.context, "current_ptz_type", "");
                    if (ptzType.equals("")) {
                        if (compareVersion(gmuVersion, "01.00.00.35") && compareVersion(imuVersion, "1.0.0.30")) {
                            clearEnableFollow();
                            setEnableTrueOrfalse(this.iv_fpv_follow_select, this.rl_fpv_follow_mode);
                            BleByteUtil.setPTZParameters((byte) 5, (byte) 3);
                        } else {
                            showMyDialogKnow();
                        }
                    } else if (ptzType.equals("VILTA_MOBILE_FM300") && BlePtzParasConstant.SET_FM300_KALEIDOSCOPE_MODE_SWITCH != 0) {
                        Toast.makeText(this.context, this.context.getResources().getString(2131296431), 0).show();
                    } else {
                        clearEnableFollow();
                        setEnableTrueOrfalse(this.iv_fpv_follow_select, this.rl_fpv_follow_mode);
                        BleByteUtil.setPTZParameters((byte) 5, (byte) 3);
                    }
                } else {
                    Toast.makeText(this.context, this.context.getString(2131296491), 1).show();
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBackgroundColorSelectOne() {
        this.rl_contextual_model.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_pitch_axis_lock.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.manual_model_linear.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_walk_model.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_sport_model.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_custom_model.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_custom_isvisible.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_pitch_spped.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_yaw_speed.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_roll_speed.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_all_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_half_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_no_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_fpv_follow_mode.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_wheel_heel_focus.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_wheel_zoom.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_wheel_roll_axis.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_wheel_heading_axis.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_wheel_pitch_axis.setBackgroundColor(this.context.getResources().getColor(2131624115));
        this.rl_focusing_wheel_out_item.setBackgroundColor(this.context.getResources().getColor(2131624115));
    }

    public static boolean compareVersion(String version1, String version2) {
        if (version1 == null || "".equals(version1) || version1.equals(version2)) {
            return false;
        }
        String[] version1Array = version1.split("\\.");
        String[] version2Array = version2.split("\\.");
        int index = 0;
        int minLen = Math.min(version1Array.length, version2Array.length);
        int diff = 0;
        while (index < minLen) {
            diff = Integer.parseInt(version1Array[index]) - Integer.parseInt(version2Array[index]);
            if (diff != 0) {
                break;
            }
            index++;
        }
        if (diff == 0) {
            for (int i = index; i < version1Array.length; i++) {
                if (Integer.parseInt(version1Array[i]) > 0) {
                    return true;
                }
            }
            for (int i2 = index; i2 < version2Array.length && Integer.parseInt(version2Array[i2]) <= 0; i2++) {
            }
            return false;
        }
        return diff > 0;
    }

    public void showMyDialogKnow() {
        if (this.selfDialogKnowTwo != null) {
            this.selfDialogKnowTwo.dismiss();
        }
        this.selfDialogKnowTwo = new SelfDialogKnowTwo(this.context);
        Window window = this.selfDialogKnowTwo.getWindow();
        WindowManager.LayoutParams lp = window.getAttributes();
        lp.width = -1;
        lp.height = -2;
        window.setAttributes(lp);
        this.selfDialogKnowTwo.setButtonOnClick(new C110017());
        this.selfDialogKnowTwo.show();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVPTZSettingPop$17 */
    class C110017 implements SelfDialogKnowTwo.CheckButtonOnclick {
        C110017() {
        }

        @Override // com.freevisiontech.fvmobile.widget.SelfDialogKnowTwo.CheckButtonOnclick
        public void onClick(View view) {
            FVPTZSettingPop.this.selfDialogKnowTwo.dismiss();
        }
    }
}
