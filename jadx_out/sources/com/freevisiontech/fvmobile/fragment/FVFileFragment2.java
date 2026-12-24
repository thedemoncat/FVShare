package com.freevisiontech.fvmobile.fragment;

import android.content.Context;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.freevisiontech.fvmobile.activity.FVHomeActivity;
import com.freevisiontech.fvmobile.activity.FileWriteActivity;
import com.freevisiontech.fvmobile.adapter.ActivityFileAdapter;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;

/* JADX INFO: loaded from: classes33.dex */
public class FVFileFragment2 extends Fragment implements View.OnClickListener, ViewPager.OnPageChangeListener, OnDataChangeObserver {
    public static final int SHIPING = 1;
    public static final int ZHAOPIAN = 0;
    private ViewPager fileViewPager;
    private LinearLayout file_paint_home_to_activity;
    private Context mContext;
    private TextView right_cancel;
    private TextView right_select;
    private int textColorCli;
    private int textColorNor;
    private TextView title_photo;
    private TextView title_video;
    private TextView tv_all_right;
    private RelativeLayout tv_all_right_cancel_select;
    private TextView tv_center_title;
    private View view;
    private List<TextView> textViews = new ArrayList();
    private Boolean paintShow = true;

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        this.view = inflater.inflate(2130968708, container, false);
        ininTitle();
        ininview();
        this.mContext = getActivity();
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_SELECT_CHECK, this);
        this.paintShow = true;
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_PHOTO_HAVE_OR_NONE, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_PHOTO_DELETE_END, this);
        return this.view;
    }

    private void ininTitle() {
        this.tv_center_title = (TextView) this.view.findViewById(2131756086);
        this.tv_all_right = (TextView) this.view.findViewById(2131756088);
        this.right_cancel = (TextView) this.view.findViewById(2131756089);
        this.right_select = (TextView) this.view.findViewById(2131756090);
        this.tv_center_title.setText(2131296425);
        this.tv_center_title.getPaint().setFakeBoldText(true);
        this.tv_all_right.setOnClickListener(this);
        this.right_cancel.setOnClickListener(this);
        this.right_select.setOnClickListener(this);
        this.title_photo = (TextView) this.view.findViewById(2131756091);
        this.title_video = (TextView) this.view.findViewById(2131756092);
        this.textViews.add(this.title_photo);
        this.textViews.add(this.title_video);
        this.textColorNor = getResources().getColor(2131623999);
        this.textColorCli = getResources().getColor(2131623986);
        this.title_photo.setOnClickListener(this);
        this.title_video.setOnClickListener(this);
        this.file_paint_home_to_activity = (LinearLayout) this.view.findViewById(2131755767);
        this.file_paint_home_to_activity.setOnClickListener(this);
        this.tv_all_right_cancel_select = (RelativeLayout) this.view.findViewById(2131756087);
        getActivity().getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
    }

    private void ininview() {
        this.fileViewPager = (ViewPager) this.view.findViewById(2131755246);
        ActivityFileAdapter adapter = new ActivityFileAdapter(getActivity().getSupportFragmentManager());
        this.fileViewPager.setAdapter(adapter);
        this.fileViewPager.addOnPageChangeListener(this);
        boolean isImageSelected = ((Boolean) SPUtils.get(getActivity(), "last_tab_image_selected", false)).booleanValue();
        if (isImageSelected) {
            this.fileViewPager.setCurrentItem(0);
            this.title_photo.setTextColor(this.textColorCli);
            this.title_video.setTextColor(this.textColorNor);
        } else {
            this.fileViewPager.setCurrentItem(1);
            this.title_photo.setTextColor(this.textColorNor);
            this.title_video.setTextColor(this.textColorCli);
        }
        adapter.notifyDataSetChanged();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755767:
                String look = getActivity().getSharedPreferences("user", 0).getString("camera", "");
                if (look.equals("0")) {
                    startActivity(FileWriteActivity.createIntent(this.mContext, "photo"));
                } else if (look.equals("1")) {
                    startActivity(FileWriteActivity.createIntent(this.mContext, "shiping"));
                }
                break;
            case 2131756088:
                String camera = getActivity().getSharedPreferences("user", 0).getString("camera", "");
                if (camera.equals("0")) {
                    DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_CHECK_ALL);
                } else if (camera.equals("1")) {
                    DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_CHECK_ALL);
                }
                break;
            case 2131756089:
                this.tv_all_right.setVisibility(8);
                this.right_cancel.setVisibility(8);
                this.right_select.setVisibility(0);
                ((FVHomeActivity) this.mContext).dateCancelChange();
                this.paintShow = true;
                this.file_paint_home_to_activity.setVisibility(0);
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_CHECK_LOOK);
                break;
            case 2131756090:
                this.tv_all_right.setVisibility(0);
                this.right_cancel.setVisibility(0);
                this.right_select.setVisibility(8);
                ((FVHomeActivity) this.mContext).dateSelectChange();
                this.paintShow = false;
                this.file_paint_home_to_activity.setVisibility(8);
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_CHECK_OK);
                CameraUtils.setPhotoSelectNums(0);
                CameraUtils.setVideoSelectNums(0);
                break;
            case 2131756091:
                this.fileViewPager.setCurrentItem(0);
                getActivity().getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
                SPUtils.put(getActivity(), "last_tab_image_selected", true);
                break;
            case 2131756092:
                this.fileViewPager.setCurrentItem(1);
                getActivity().getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
                SPUtils.put(getActivity(), "last_tab_image_selected", false);
                break;
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int position) {
        switch (position) {
            case 0:
                this.title_photo.setTextColor(this.textColorCli);
                this.title_video.setTextColor(this.textColorNor);
                getActivity().getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
                SPUtils.put(getActivity(), "last_tab_image_selected", true);
                break;
            case 1:
                this.title_photo.setTextColor(this.textColorNor);
                this.title_video.setTextColor(this.textColorCli);
                getActivity().getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
                SPUtils.put(getActivity(), "last_tab_image_selected", false);
                break;
        }
    }

    @Override // android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int state) {
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        if (issue.equals(IssueKey.VIDEO_SELECT_CHECK)) {
            this.fileViewPager.setCurrentItem(1);
            getActivity().getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
            return;
        }
        if (issue.equals(IssueKey.VIDEO_PHOTO_HAVE_OR_NONE)) {
            if (CameraUtils.getPhotoNums() == 0 && CameraUtils.getVideoNums() == 0) {
                this.file_paint_home_to_activity.setVisibility(8);
                this.tv_all_right.setVisibility(8);
                this.right_cancel.setVisibility(8);
                this.right_select.setVisibility(0);
                this.paintShow = true;
                this.tv_all_right_cancel_select.setVisibility(8);
                ((FVHomeActivity) this.mContext).dateCancelChange();
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_CHECK_LOOK);
                return;
            }
            if (this.paintShow.booleanValue()) {
                this.file_paint_home_to_activity.setVisibility(0);
            }
            this.tv_all_right_cancel_select.setVisibility(0);
            return;
        }
        if (issue.equals(IssueKey.VIDEO_PHOTO_DELETE_END) && CameraUtils.getPhotoSelectNums() == 0 && CameraUtils.getVideoSelectNums() == 0) {
            this.tv_all_right.setVisibility(8);
            this.right_cancel.setVisibility(8);
            this.right_select.setVisibility(0);
            ((FVHomeActivity) this.mContext).dateCancelChange();
            this.paintShow = true;
            this.file_paint_home_to_activity.setVisibility(0);
            DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_CHECK_LOOK);
        }
    }
}
