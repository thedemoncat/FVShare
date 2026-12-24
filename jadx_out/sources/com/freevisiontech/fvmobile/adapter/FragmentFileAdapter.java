package com.freevisiontech.fvmobile.adapter;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment;
import com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FragmentFileAdapter extends FragmentPagerAdapter {
    public static final int TAB_COUNT = 2;

    public FragmentFileAdapter(FragmentManager fm) {
        super(fm);
    }

    @Override // android.support.v4.app.FragmentPagerAdapter
    public Fragment getItem(int id) {
        switch (id) {
            case 0:
                return new FVZhaoPianCameraFragment();
            case 1:
                FVShiPingCameraFragment shiPingFragment = new FVShiPingCameraFragment();
                return shiPingFragment;
            default:
                return null;
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return 2;
    }
}
