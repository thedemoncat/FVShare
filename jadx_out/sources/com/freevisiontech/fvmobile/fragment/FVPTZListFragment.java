package com.freevisiontech.fvmobile.fragment;

import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.PagerAdapter;
import android.support.v4.view.ViewPager;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.activity.FVAppUpgradeActivity;
import com.freevisiontech.fvmobile.activity.FVHelpActivity;
import com.freevisiontech.fvmobile.activity.FVHomeActivity;
import com.freevisiontech.fvmobile.application.MyApplication;
import com.freevisiontech.fvmobile.bean.FVPTZBean;
import com.freevisiontech.fvmobile.common.BleConstant;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.BleUpgradeUtil;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.PermissionSystemSettingDialog;
import com.freevisiontech.fvmobile.utils.SPUtil;
import com.freevisiontech.fvmobile.utils.ScaleInTransformer;
import com.vise.log.ViseLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes33.dex */
public class FVPTZListFragment extends Fragment implements View.OnClickListener {
    private int cardWidth;

    @Bind({2131755249})
    ImageView img_back;

    @Bind({2131756129})
    ImageView img_right;

    @Bind({2131756193})
    ImageView indicator_0;

    @Bind({2131756194})
    ImageView indicator_1;

    @Bind({2131756195})
    ImageView indicator_2;

    @Bind({2131756212})
    ImageView iv_ptz_title;
    private LoadingView mConnLoadingProgress;
    private Context mContext;
    private PagerAdapter pagerAdapter;

    @Bind({2131756127})
    TextView tv_center_title;

    @Bind({2131756128})
    TextView tv_right;

    /* JADX INFO: renamed from: vp */
    private ViewPager f87vp;
    public boolean isAppNeedUpgrade = false;
    private ArrayList<View> ptzFragments = new ArrayList<>();
    private ArrayList<ImageView> indicatorList = new ArrayList<>();
    private ArrayList<FVPTZBean> ptzBeans = new ArrayList<>();
    private int DEVICE_SUM = 3;
    private int MAX_INDEX = this.DEVICE_SUM - 1;
    private int currentItem = 0;
    private String mPtzHelpType = "";
    private BleUpgradeUtil.AppVersionUpgradeListener upgradeListener = new C08381();

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(2130968784, container, false);
        ButterKnife.bind(this, view);
        this.mContext = getActivity();
        initViews(view);
        initTitle();
        BleUpgradeUtil.getInstance().init(getActivity());
        return view;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZListFragment$1 */
    class C08381 implements BleUpgradeUtil.AppVersionUpgradeListener {
        C08381() {
        }

        @Override // com.freevisiontech.fvmobile.utils.BleUpgradeUtil.AppVersionUpgradeListener
        public void isAppNeedDownload(boolean result) {
            ViseLog.m1222e("isAppNeedDownload");
            FVPTZListFragment.this.isAppNeedUpgrade = result;
            String ptzType = MyApplication.CURRENT_PTZ_TYPE;
            if (result) {
                ViseLog.m1222e("isAppNeedDownload result true");
                Log.i("Kbein", "isAppNeedDownload:  isAppNeedDownload result true");
                Intent intent1 = new Intent(FVPTZListFragment.this.getActivity(), (Class<?>) FVAppUpgradeActivity.class);
                FVPTZListFragment.this.startActivityForResult(intent1, 0);
            } else {
                ViseLog.m1222e("isAppNeedDownload result false");
                Log.i("KBein", "FVPTZListFragment.isAppNeedDownload():--ptzType--" + ptzType);
                ((FVHomeActivity) FVPTZListFragment.this.getActivity()).ptzMenuSwitcher.checkAutoConnect(ptzType);
            }
            FVPTZListFragment.this.mConnLoadingProgress.dismiss();
        }

        @Override // com.freevisiontech.fvmobile.utils.BleUpgradeUtil.AppVersionUpgradeListener
        public void isGmuNeedDownoad(boolean gmuResult) {
            ViseLog.m1222e("isGmuNeedDownoad");
            if (gmuResult) {
                BleUpgradeUtil.getInstance().whatDownload(2);
            }
        }

        @Override // com.freevisiontech.fvmobile.utils.BleUpgradeUtil.AppVersionUpgradeListener
        public void isImuNeedDownoad(boolean imuResult) {
            ViseLog.m1222e("isImuNeedDownoad");
            if (imuResult) {
                BleUpgradeUtil.getInstance().whatDownload(3);
            }
        }
    }

    private void initViews(View root) {
        this.f87vp = (ViewPager) root.findViewById(2131756196);
        this.f87vp.setPageMargin(getResources().getDimensionPixelSize(2131362005));
        int camera_device_sum = ((Integer) SPUtil.getParam(getActivity(), "ptz_list_camera_device_sum", 0)).intValue();
        if (camera_device_sum != 0) {
            this.DEVICE_SUM = camera_device_sum;
        }
        if (this.DEVICE_SUM == 1) {
            this.indicator_2.setVisibility(8);
            this.indicator_1.setVisibility(8);
            this.indicator_0.setImageResource(2130903349);
        } else if (this.DEVICE_SUM == 2) {
            this.indicator_2.setVisibility(8);
            this.indicator_0.setImageResource(2130903349);
        }
        this.mConnLoadingProgress = new LoadingView(getActivity());
        this.mConnLoadingProgress.setMessage(getString(2131296382));
        this.ptzBeans = new ArrayList<>();
        FVPTZBean bean1 = new FVPTZBean();
        bean1.setDeviceTypeName("");
        bean1.setDeviceDisplayName("VILTA-M");
        bean1.setDeviceServiceUUID("18A50001-11A1-49FC-B05B-BE7EDE642DC7");
        FVPTZBean bean2 = new FVPTZBean();
        bean2.setDeviceTypeName("VILTA_MOBILE_FM300");
        bean2.setDeviceDisplayName("VILTA-S / SE");
        bean2.setDeviceServiceUUID("1F050001-9AA7-4B28-A611-E20AF1F9DD79");
        FVPTZBean bean3 = new FVPTZBean();
        bean3.setDeviceTypeName("VILTA_MOBILE_FM210");
        bean3.setDeviceDisplayName("VILTA-M Pro");
        bean3.setDeviceServiceUUID("2DAA0001-B4BB-4D15-9778-54A69AFC8ECF");
        this.ptzBeans.add(bean1);
        this.ptzBeans.add(bean2);
        this.ptzBeans.add(bean3);
        for (int i = 0; i < this.DEVICE_SUM; i++) {
            View view = LayoutInflater.from(getActivity()).inflate(2130968810, (ViewGroup) null);
            changePtzImg((ImageView) view.findViewById(2131756260), this.MAX_INDEX - i, false);
            int screenRatio = 1;
            DisplayMetrics displayMetrics = Util.getDisplayMetrics(getActivity());
            if (displayMetrics.heightPixels / displayMetrics.widthPixels >= 2) {
                screenRatio = 2;
            }
            if (screenRatio >= 2) {
                view = LayoutInflater.from(getActivity()).inflate(2130968811, (ViewGroup) null);
                changePtzImg((ImageView) view.findViewById(2131756260), this.MAX_INDEX - i, true);
            }
            FVPTZBean bean = this.ptzBeans.get(this.MAX_INDEX - i);
            TextView textView = (TextView) view.findViewById(2131756261);
            AssetManager mgr = getActivity().getAssets();
            Typeface tf = Typeface.createFromAsset(mgr, "britannic_bold.ttf");
            textView.setTextSize(Util.px2sp(38.0f, 1.6f));
            textView.setTypeface(tf);
            textView.setText(bean.getDeviceDisplayName());
            Button button = (Button) view.findViewById(2131755785);
            button.setOnClickListener(new ViewOnClickListenerC08392());
            this.ptzFragments.add(view);
        }
        this.indicatorList.add(this.indicator_0);
        this.indicatorList.add(this.indicator_1);
        this.indicatorList.add(this.indicator_2);
        this.pagerAdapter = new C08403();
        this.f87vp.addOnPageChangeListener(new C08414());
        this.f87vp.setAdapter(this.pagerAdapter);
        int index = ((Integer) SPUtils.get(getActivity(), "last_ptz_type_entrance", 0)).intValue();
        this.f87vp.setCurrentItem(index);
        this.f87vp.setPageTransformer(true, new ScaleInTransformer());
        this.img_right.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZListFragment$2 */
    class ViewOnClickListenerC08392 implements View.OnClickListener {
        ViewOnClickListenerC08392() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            int permSystemSetting = ((Integer) SPUtil.getParam(FVPTZListFragment.this.mContext, "permission_system_setting", 107768)).intValue();
            if (Build.VERSION.SDK_INT < 23 || permSystemSetting != 107768) {
                FVPTZListFragment.this.mConnLoadingProgress.show();
                FVPTZBean curBean = (FVPTZBean) FVPTZListFragment.this.ptzBeans.get(FVPTZListFragment.this.MAX_INDEX - FVPTZListFragment.this.currentItem);
                BleConstant.SERVICE_UUID_CONFIG = curBean.getDeviceServiceUUID();
                SPUtils.put(FVPTZListFragment.this.getActivity(), "is_switch_ptz_type", true);
                SPUtils.put(FVPTZListFragment.this.getActivity(), "current_ptz_type", curBean.getDeviceTypeName());
                MyApplication.CURRENT_PTZ_TYPE = curBean.getDeviceTypeName();
                SPUtils.put(FVPTZListFragment.this.getActivity(), "current_ptz_display_name", curBean.getDeviceDisplayName());
                BleUpgradeUtil.getInstance().checkWhatNeedUpgrade(FVPTZListFragment.this.upgradeListener);
                BleUpgradeUtil.getInstance().getCanChargeByWirelessList();
                return;
            }
            if (!Settings.System.canWrite(FVPTZListFragment.this.getActivity())) {
                FVPTZListFragment.this.permissionSystemWriteSetting();
                return;
            }
            FVPTZListFragment.this.mConnLoadingProgress.show();
            FVPTZBean curBean2 = (FVPTZBean) FVPTZListFragment.this.ptzBeans.get(FVPTZListFragment.this.MAX_INDEX - FVPTZListFragment.this.currentItem);
            BleConstant.SERVICE_UUID_CONFIG = curBean2.getDeviceServiceUUID();
            SPUtils.put(FVPTZListFragment.this.getActivity(), "is_switch_ptz_type", true);
            SPUtils.put(FVPTZListFragment.this.getActivity(), "current_ptz_type", curBean2.getDeviceTypeName());
            MyApplication.CURRENT_PTZ_TYPE = curBean2.getDeviceTypeName();
            SPUtils.put(FVPTZListFragment.this.getActivity(), "current_ptz_display_name", curBean2.getDeviceDisplayName());
            BleUpgradeUtil.getInstance().checkWhatNeedUpgrade(FVPTZListFragment.this.upgradeListener);
            BleUpgradeUtil.getInstance().getCanChargeByWirelessList();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZListFragment$3 */
    class C08403 extends PagerAdapter {
        C08403() {
        }

        @Override // android.support.v4.view.PagerAdapter
        public int getCount() {
            return FVPTZListFragment.this.DEVICE_SUM;
        }

        @Override // android.support.v4.view.PagerAdapter
        public boolean isViewFromObject(View arg0, Object arg1) {
            return arg0 == arg1;
        }

        @Override // android.support.v4.view.PagerAdapter
        public void destroyItem(ViewGroup container, int position, Object object) {
            ViseLog.m1222e("destroyItem position:" + position);
            container.removeView(container);
        }

        @Override // android.support.v4.view.PagerAdapter
        public Object instantiateItem(ViewGroup container, int position) {
            ViseLog.m1222e("instantiateItem position : " + position);
            ViseLog.m1222e("instantiateItem position % ptzFragments.size() : " + (position % FVPTZListFragment.this.ptzFragments.size()));
            View currentItem = (View) FVPTZListFragment.this.ptzFragments.get(position);
            if (currentItem.getParent() != null) {
                ((ViewGroup) currentItem.getParent()).removeView(currentItem);
            }
            container.addView(currentItem, 0);
            return currentItem;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVPTZListFragment$4 */
    class C08414 implements ViewPager.OnPageChangeListener {
        C08414() {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            ViseLog.m1222e("onPageScrolled position: " + position);
            ViseLog.m1222e("onPageScrolled positionOffset: " + positionOffset);
            ViseLog.m1222e("onPageScrolled positionOffsetPixels: " + positionOffsetPixels);
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            ViseLog.m1222e("onPageSelected position: " + position);
            ((ImageView) FVPTZListFragment.this.indicatorList.get(FVPTZListFragment.this.currentItem)).setImageResource(2130903350);
            FVPTZListFragment.this.currentItem = position;
            ((ImageView) FVPTZListFragment.this.indicatorList.get(FVPTZListFragment.this.currentItem)).setImageResource(2130903349);
            switch (position) {
                case 0:
                    if (FVPTZListFragment.this.DEVICE_SUM == 3) {
                        FVPTZListFragment.this.mPtzHelpType = "VILTA_MOBILE_FM210";
                    } else if (FVPTZListFragment.this.DEVICE_SUM == 2) {
                        FVPTZListFragment.this.mPtzHelpType = "VILTA_MOBILE_FM300";
                    } else if (FVPTZListFragment.this.DEVICE_SUM == 1) {
                        FVPTZListFragment.this.mPtzHelpType = "";
                    }
                    break;
                case 1:
                    if (FVPTZListFragment.this.DEVICE_SUM == 3) {
                        FVPTZListFragment.this.mPtzHelpType = "VILTA_MOBILE_FM300";
                    } else if (FVPTZListFragment.this.DEVICE_SUM == 2) {
                        FVPTZListFragment.this.mPtzHelpType = "";
                    }
                    break;
                case 2:
                    if (FVPTZListFragment.this.DEVICE_SUM == 3) {
                        FVPTZListFragment.this.mPtzHelpType = "";
                    }
                    break;
            }
            CameraUtils.setCurrentPageIndex(FVPTZListFragment.this.MAX_INDEX - position);
            SPUtils.put(FVPTZListFragment.this.getActivity(), "last_ptz_type_entrance", Integer.valueOf(position));
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
            switch (state) {
                case 0:
                    ViseLog.m1222e("onPageScrollStateChanged vp currentItem: " + FVPTZListFragment.this.f87vp.getCurrentItem());
                    ViseLog.m1223e("MainActivity", "--CurrentItem:" + FVPTZListFragment.this.f87vp.getCurrentItem());
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void permissionSystemWriteSetting() {
        PermissionSystemSettingDialog OpenBleOrGpsDialog = new PermissionSystemSettingDialog(this.mContext);
        OpenBleOrGpsDialog.show();
        WindowManager manager = getActivity().getWindowManager();
        Display d = manager.getDefaultDisplay();
        Window window = OpenBleOrGpsDialog.getWindow();
        WindowManager.LayoutParams params = window.getAttributes();
        params.width = (int) (((double) d.getWidth()) * 0.6d);
        params.height = (int) (((double) d.getHeight()) * 0.25d);
        params.gravity = 1;
        params.gravity = 16;
        OpenBleOrGpsDialog.getWindow().setAttributes(params);
    }

    private void changePtzImg(ImageView ptzIv, int i, boolean isLong) {
        int ptzMImgId;
        int ptzSImgId;
        int ptzXImgId;
        if (!isLong) {
            ptzMImgId = 2130903047;
            ptzSImgId = 2130903050;
            ptzXImgId = 2130903053;
        } else {
            ptzMImgId = 2130903049;
            ptzSImgId = 2130903052;
            ptzXImgId = 2130903055;
        }
        switch (i) {
            case 0:
                ptzIv.setImageResource(ptzMImgId);
                break;
            case 1:
                ptzIv.setImageResource(ptzSImgId);
                break;
            case 2:
                ptzIv.setImageResource(ptzXImgId);
                break;
        }
    }

    private void initTitle() {
        this.img_back.setVisibility(8);
        this.tv_right.setVisibility(8);
        this.img_right.setVisibility(0);
        this.img_right.setImageResource(2130903265);
        this.iv_ptz_title.setVisibility(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case 2131756129:
                Intent intent = new Intent(getActivity(), (Class<?>) FVHelpActivity.class);
                intent.putExtra("help_ptz_type", this.mPtzHelpType);
                startActivity(intent);
                break;
        }
    }
}
