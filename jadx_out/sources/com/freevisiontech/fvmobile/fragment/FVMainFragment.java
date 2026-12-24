package com.freevisiontech.fvmobile.fragment;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.vise.log.ViseLog;

/* JADX INFO: loaded from: classes33.dex */
public class FVMainFragment extends Fragment {

    @Bind({2131755266})
    FrameLayout flBottomBar;

    @Bind({2131755264})
    FrameLayout flContent;

    @Bind({2131755265})
    FrameLayout flTopBar;

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(2130968719, container, false);
        ButterKnife.bind(this, view);
        initStatusSetting();
        initChild();
        return view;
    }

    private void initChild() {
        getActivity().getSupportFragmentManager().beginTransaction().replace(2131755265, new FVTopBarFragment(), "topFragment").commit();
        getActivity().getSupportFragmentManager().beginTransaction().replace(2131755264, new FVContentFragment(), "contentFragment").commit();
        getActivity().getSupportFragmentManager().beginTransaction().replace(2131755266, new FVBottomBarFragment(), "bottomFragment").commit();
    }

    private void initStatusSetting() {
        SPUtils.put(getActivity(), "delay_take_photo_mode", 100011);
        SPUtils.put(getActivity(), "full_shot", 10024);
        SPUtils.put(getActivity(), "long_exposure_mode", 106205);
        SPUtils.put(getActivity(), "filter_mode", 10300);
        SPUtils.put(getActivity(), "beauty_mode", 10401);
        SPUtils.put(getContext(), "beauty_value", 50);
        SPUtils.put(getActivity(), "hdr_mode", 106100);
        SPUtils.put(getActivity(), "wb_mode", 10019);
        SPUtils.put(getActivity(), "camera_mode", 10001);
        SPUtils.put(getActivity(), "flash_mode", 10003);
        SPUtils.put(getActivity(), "camera_lens_mode", 10102);
        SPUtils.put(getActivity(), "pop_show_outside_click_interceptor", false);
        SPUtils.put(getActivity(), "camera_focus_lock_or_move", 107040);
        SPUtils.put(getActivity(), "label_camera_hand_model", 107212);
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        ViseLog.m1222e("MainFragment onDestroy");
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ButterKnife.unbind(this);
        initStatusSetting();
        ViseLog.m1222e("MainFragment onDestroyView");
    }
}
