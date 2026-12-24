package com.freevisiontech.fvmobile.fragment;

import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import butterknife.Bind;
import butterknife.ButterKnife;

/* JADX INFO: loaded from: classes33.dex */
public class FVHomeFragment extends Fragment {

    @Bind({2131755266})
    FrameLayout flBottomBar;

    @Bind({2131755264})
    FrameLayout flContent;

    @Bind({2131755265})
    FrameLayout flTopBar;

    @Override // android.support.v4.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(2130968715, container, false);
        ButterKnife.bind(this, view);
        initChild();
        return view;
    }

    private void initChild() {
        getActivity().getSupportFragmentManager().beginTransaction().replace(2131755265, new FVTopBarFragment()).commit();
        getActivity().getSupportFragmentManager().beginTransaction().replace(2131755264, new FVContentFragment()).commit();
        getActivity().getSupportFragmentManager().beginTransaction().replace(2131755266, new FVBottomBarFragment()).commit();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        ButterKnife.unbind(this);
    }
}
