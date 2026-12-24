package com.freevisiontech.fvmobile.fragment;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.activity.FVAboutAppActivity;
import com.freevisiontech.fvmobile.activity.FVAboutPtzActivity;
import com.freevisiontech.fvmobile.activity.FVHelpActivity;
import com.freevisiontech.fvmobile.activity.FVPtzBatteryInfoActivity;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.bean.FVModeSelectEvent;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVAdvancedSetInfoFragment extends Fragment implements View.OnClickListener {
    public static final String TAG = "AdvancedSetInfo";
    private List itemVisibleSort;
    private Context mContext;

    @Bind({2131755961})
    RelativeLayout rl_about_app;

    @Bind({2131755955})
    RelativeLayout rl_about_ptz;

    @Bind({2131755953})
    RelativeLayout rl_battery_info;

    @Bind({2131755957})
    RelativeLayout rl_help;

    @Bind({2131755963})
    RelativeLayout rl_live;

    @Bind({2131755959})
    RelativeLayout rl_teach_video;

    @Bind({2131755203})
    ScrollView scrollview;
    private String mPtzHelpType = "";
    private int stirPosition = -1;
    private boolean scaleSlide = false;
    private Runnable runnable = new RunnableC07042();

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(2130968736, container, false);
        ButterKnife.bind(this, view);
        this.mContext = getActivity();
        this.mPtzHelpType = MyApplication.CURRENT_PTZ_TYPE;
        initView();
        this.itemVisibleSort = new ArrayList(Arrays.asList("rl_battery_info", "rl_about_ptz", "rl_help", "rl_teach_video", "rl_about_app"));
        CameraUtils.setFrameLayerNumber(22);
        Boolean isConnected = Boolean.valueOf(ViseBluetooth.getInstance().isConnected());
        if (CameraUtils.getCurrentPageIndex() == 2 && isConnected.booleanValue()) {
            if (!EventBus.getDefault().isRegistered(this)) {
                EventBus.getDefault().register(this);
            }
            new Handler().postDelayed(new RunnableC07031(), 100L);
        }
        return view;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetInfoFragment$1 */
    class RunnableC07031 implements Runnable {
        RunnableC07031() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVAdvancedSetInfoFragment.this.stirPosition = 0;
            FVAdvancedSetInfoFragment.this.setControlOnClickItemBlackgroundColor(FVAdvancedSetInfoFragment.this.controlItemStringToView(FVAdvancedSetInfoFragment.this.itemVisibleSort.get(FVAdvancedSetInfoFragment.this.stirPosition).toString()));
        }
    }

    private void initView() {
        this.rl_battery_info.setOnClickListener(this);
        this.rl_about_ptz.setOnClickListener(this);
        this.rl_about_app.setOnClickListener(this);
        this.rl_live.setOnClickListener(this);
        this.rl_help.setOnClickListener(this);
        this.rl_teach_video.setOnClickListener(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onModeSwitch(FVModeSelectEvent fvModeSelectEvent) {
        switch (fvModeSelectEvent.getMode()) {
            case 107708:
                if (CameraUtils.getFrameLayerNumber() == 22) {
                    Log.e("-----------------", "----------  7777  8888  9999   -------  OK 键  OK键  OK键  OK键" + this.stirPosition);
                    setControlOnClickItemDown(controlItemStringToSeekBarView(this.itemVisibleSort.get(this.stirPosition).toString()));
                }
                break;
            case 107710:
                if (CameraUtils.getFrameLayerNumber() == 22) {
                    this.stirPosition--;
                    if (this.stirPosition < 0) {
                        this.stirPosition = 0;
                    }
                    Log.e("-----------------", "----------  7777  8888  9999   -------  210 摇杆拨动向上   向上   向上 " + this.stirPosition);
                    setControlOnClickItemBlackgroundColor(controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()));
                }
                break;
            case 107711:
                if (CameraUtils.getFrameLayerNumber() == 22) {
                    this.stirPosition++;
                    if (this.stirPosition > this.itemVisibleSort.size() - 1) {
                        this.stirPosition = this.itemVisibleSort.size() - 1;
                    }
                    Log.e("-----------------", "----------  7777  8888  9999   -------  摇杆拨动向下   向下   向下" + this.stirPosition);
                    setControlOnClickItemBlackgroundColor(controlItemStringToView(this.itemVisibleSort.get(this.stirPosition).toString()));
                }
                break;
        }
    }

    public void setControlOnClickItemDown(View view) {
        if (view == this.rl_battery_info) {
            Intent batteryinfo = new Intent(getActivity(), (Class<?>) FVPtzBatteryInfoActivity.class);
            startActivity(batteryinfo);
            return;
        }
        if (view == this.rl_about_ptz) {
            Intent ptzinfo = new Intent(getActivity(), (Class<?>) FVAboutPtzActivity.class);
            startActivity(ptzinfo);
            return;
        }
        if (view == this.rl_help) {
            Intent helpIntent = new Intent(getActivity(), (Class<?>) FVHelpActivity.class);
            helpIntent.putExtra("help_ptz_type", this.mPtzHelpType);
            startActivity(helpIntent);
        } else if (view == this.rl_teach_video) {
            openBrowser(getActivity(), "");
        } else if (view == this.rl_about_app) {
            Intent aboutapp = new Intent(getActivity(), (Class<?>) FVAboutAppActivity.class);
            startActivity(aboutapp);
        }
    }

    public View controlItemStringToSeekBarView(String str) {
        if (str.equals("rl_battery_info")) {
            return this.rl_battery_info;
        }
        if (str.equals("rl_about_ptz")) {
            return this.rl_about_ptz;
        }
        if (str.equals("rl_help")) {
            return this.rl_help;
        }
        if (str.equals("rl_teach_video")) {
            return this.rl_teach_video;
        }
        return this.rl_about_app;
    }

    public void setControlOnClickItemBlackgroundColor(View view) {
        this.rl_battery_info.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_about_ptz.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_help.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_teach_video.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        this.rl_about_app.setBackgroundColor(this.mContext.getResources().getColor(2131624013));
        view.setBackgroundColor(this.mContext.getResources().getColor(2131623962));
        Handler handler = new Handler();
        handler.postDelayed(this.runnable, 200L);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVAdvancedSetInfoFragment$2 */
    class RunnableC07042 implements Runnable {
        RunnableC07042() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVAdvancedSetInfoFragment.this.scrollview != null) {
                FVAdvancedSetInfoFragment.this.scrollview.scrollTo(0, FVAdvancedSetInfoFragment.this.stirPosition * 150);
            }
        }
    }

    public View controlItemStringToView(String str) {
        if (str.equals("rl_battery_info")) {
            return this.rl_battery_info;
        }
        if (str.equals("rl_about_ptz")) {
            return this.rl_about_ptz;
        }
        if (str.equals("rl_help")) {
            return this.rl_help;
        }
        if (str.equals("rl_teach_video")) {
            return this.rl_teach_video;
        }
        return this.rl_about_app;
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131755953:
                Intent batteryinfo = new Intent(getActivity(), (Class<?>) FVPtzBatteryInfoActivity.class);
                startActivity(batteryinfo);
                break;
            case 2131755955:
                Intent ptzinfo = new Intent(getActivity(), (Class<?>) FVAboutPtzActivity.class);
                startActivity(ptzinfo);
                break;
            case 2131755957:
                Intent helpIntent = new Intent(getActivity(), (Class<?>) FVHelpActivity.class);
                helpIntent.putExtra("help_ptz_type", this.mPtzHelpType);
                startActivity(helpIntent);
                break;
            case 2131755959:
                openBrowser(getActivity(), "");
                break;
            case 2131755961:
                Intent aboutapp = new Intent(getActivity(), (Class<?>) FVAboutAppActivity.class);
                startActivity(aboutapp);
                break;
            case 2131755963:
                Toast.makeText(getActivity(), getActivity().getResources().getString(2131296662), 0).show();
                break;
        }
    }

    public static void openBrowser(Context context, String url) {
        String url2;
        if (Util.isZh(context)) {
            if (Util.isZhFanTi(context)) {
                url2 = "http://www.freevisiontech.com/oss/help/SelectModelFanti.html";
            } else {
                url2 = "http://www.freevisiontech.com/oss/help/SelectModel.html";
            }
        } else {
            url2 = "http://www.freevisiontech.com/oss/help/SelectModelEnglish.html";
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(url2));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            intent.resolveActivity(context.getPackageManager());
            context.startActivity(Intent.createChooser(intent, context.getString(2131296450)));
        } else {
            Toast.makeText(context.getApplicationContext(), context.getString(2131296449), 0).show();
        }
    }
}
