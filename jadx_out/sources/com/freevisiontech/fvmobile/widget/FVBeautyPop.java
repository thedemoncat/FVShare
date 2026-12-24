package com.freevisiontech.fvmobile.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.SeekBar;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleByteUtil;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVBeautyPop {
    private CheckButtonOnclick buttonListener;
    private FVCameraManager cameraManager;
    private Context context;
    private LinearLayout layout_beauty_pop_top_linear;
    private View parent;
    private PopupWindow pop;
    private SeekBar seekBar;
    private View view;

    public interface CheckButtonOnclick {
        void onClick(View view);
    }

    public void init(Context context, View parent, FVCameraManager fvCameraManager) {
        this.context = context;
        this.parent = parent;
        this.cameraManager = fvCameraManager;
        this.view = LayoutInflater.from(context).inflate(2130968740, (ViewGroup) null);
        int preValue = ((Integer) SPUtils.get(context, "beauty_value", 50)).intValue();
        this.layout_beauty_pop_top_linear = (LinearLayout) this.view.findViewById(2131756066);
        this.layout_beauty_pop_top_linear.setOnClickListener(new ViewOnClickListenerC09311());
        this.seekBar = (SeekBar) this.view.findViewById(2131756065);
        this.seekBar.setProgress(preValue);
        initListener();
        CameraUtils.setFrameLayerNumber(9);
        if (CameraUtils.getCurrentPageIndex() == 2) {
            Util.sendIntEventMessge(107742);
            this.seekBar.setProgressDrawable(context.getResources().getDrawable(2130837755));
            this.seekBar.setThumb(context.getResources().getDrawable(2130903312));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVBeautyPop$1 */
    class ViewOnClickListenerC09311 implements View.OnClickListener {
        ViewOnClickListenerC09311() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVBeautyPop.this.buttonListener.onClick(v);
        }
    }

    private void initListener() {
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.seekBar.setOnSeekBarChangeListener(new C09322());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVBeautyPop$2 */
    class C09322 implements SeekBar.OnSeekBarChangeListener {
        C09322() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (FVBeautyPop.this.cameraManager != null) {
                SPUtils.put(FVBeautyPop.this.context, "beauty_value", Integer.valueOf(progress));
                FVBeautyPop.this.cameraManager.changeFilterIntensity(progress);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 106900:
                if (this.pop != null) {
                    this.pop.dismiss();
                    CameraUtils.setFrameLayerNumber(0);
                }
                break;
            case 107701:
                if (CameraUtils.getFrameLayerNumber() == 9 && this.pop != null) {
                    setBeautyProBar(true);
                    break;
                }
                break;
            case 107702:
                if (CameraUtils.getFrameLayerNumber() == 9 && this.pop != null) {
                    setBeautyProBar(false);
                    break;
                }
                break;
            case 107703:
                BleByteUtil.ackPTZPanorama((byte) 70, (byte) 3);
                if (CameraUtils.getFrameLayerNumber() == 9) {
                    if (this.pop != null) {
                        Util.sendIntEventMessge(107743);
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                    }
                    EventBus.getDefault().unregister(this);
                }
                break;
            case 107704:
                if (CameraUtils.getFrameLayerNumber() == 9) {
                    if (this.pop != null) {
                        Util.sendIntEventMessge(107743);
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                    }
                    CameraUtils.setMoveTimelapseIng(false);
                    EventBus.getDefault().unregister(this);
                }
                break;
            case 107705:
                if (CameraUtils.getFrameLayerNumber() == 9) {
                    if (this.pop != null) {
                        Util.sendIntEventMessge(107743);
                        this.pop.dismiss();
                        CameraUtils.setFrameLayerNumber(0);
                    }
                    CameraUtils.setMoveTimelapseIng(false);
                    EventBus.getDefault().unregister(this);
                    CameraUtils.setFrameLayerNumber(0);
                }
                break;
        }
    }

    private void setBeautyProBar(boolean boo) {
        int progress;
        int progress2 = this.seekBar.getProgress();
        if (!boo) {
            progress = progress2 - 5;
            if (progress < 0) {
                progress = 0;
            }
        } else {
            progress = progress2 + 5;
            if (progress > 100) {
                progress = 100;
            }
        }
        this.seekBar.setProgress(progress);
    }

    public void setPop(PopupWindow pop, FVBeautyPop fvBeautyPop) {
        this.pop = pop;
        CameraUtils.setFrameLayerNumber(9);
        if (pop != null) {
            pop.setOnDismissListener(new C09333(fvBeautyPop));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVBeautyPop$3 */
    class C09333 implements PopupWindow.OnDismissListener {
        final /* synthetic */ FVBeautyPop val$fvBeautyPop;

        C09333(FVBeautyPop fVBeautyPop) {
            this.val$fvBeautyPop = fVBeautyPop;
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            Util.sendIntEventMessge(107743);
            EventBus.getDefault().unregister(this.val$fvBeautyPop);
            CameraUtils.setFrameLayerNumber(0);
        }
    }

    public void setButtonOnClick(CheckButtonOnclick buttonListener) {
        this.buttonListener = buttonListener;
    }

    public View getView() {
        return this.view;
    }
}
