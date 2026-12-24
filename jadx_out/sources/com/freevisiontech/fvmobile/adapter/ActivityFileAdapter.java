package com.freevisiontech.fvmobile.adapter;

import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentPagerAdapter;
import com.freevisiontech.fvmobile.fragment.FVShiPingFragment;
import com.freevisiontech.fvmobile.fragment.FVZhaoPianFragment;

/* JADX INFO: loaded from: classes33.dex */
public class ActivityFileAdapter extends FragmentPagerAdapter {
    public static final int TAB_COUNT = 2;

    public ActivityFileAdapter(FragmentManager fm) {
        super(fm);
    }

    @Override // android.support.v4.app.FragmentPagerAdapter
    public Fragment getItem(int id) {
        switch (id) {
            case 0:
                return new FVZhaoPianFragment();
            case 1:
                FVShiPingFragment shiPingFragment = new FVShiPingFragment();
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
