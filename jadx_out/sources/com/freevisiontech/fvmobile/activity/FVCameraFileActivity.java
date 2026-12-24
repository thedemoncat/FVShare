package com.freevisiontech.fvmobile.activity;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment;
import com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;

/* JADX INFO: loaded from: classes33.dex */
public class FVCameraFileActivity extends FragmentActivity implements View.OnClickListener {
    private List<Fragment> fragmentList;
    private FragmentManager fragmentManager;
    private ImageView img_file_back;
    private RelativeLayout main_share_delete;
    private TextView right_cancel;
    private TextView right_select;
    private int textColorCli;
    private int textColorNor;
    private List<TextView> textViews = new ArrayList();
    private ImageButton text_main_delete;
    private TextView title_photo;
    private TextView title_video;
    private FragmentTransaction transaction;
    private TextView tv_all_right;
    private TextView tv_center_title;
    private View view;

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968619);
        this.text_main_delete = (ImageButton) findViewById(2131755245);
        this.text_main_delete.setOnClickListener(this);
        this.main_share_delete = (RelativeLayout) findViewById(2131755242);
        this.main_share_delete.setVisibility(8);
        initTitle();
        ininview();
    }

    private void initTitle() {
        this.img_file_back = (ImageView) findViewById(2131756085);
        this.tv_center_title = (TextView) findViewById(2131756086);
        this.tv_all_right = (TextView) findViewById(2131756088);
        this.right_cancel = (TextView) findViewById(2131756089);
        this.right_select = (TextView) findViewById(2131756090);
        this.tv_center_title.setText(2131296425);
        this.img_file_back.setVisibility(0);
        this.title_photo = (TextView) findViewById(2131756091);
        this.title_video = (TextView) findViewById(2131756092);
        this.textViews.add(this.title_photo);
        this.textViews.add(this.title_video);
        this.textColorNor = getResources().getColor(2131623999);
        this.textColorCli = getResources().getColor(2131623986);
        this.fragmentList = new ArrayList();
        this.tv_all_right.setOnClickListener(this);
        this.right_cancel.setOnClickListener(this);
        this.right_select.setOnClickListener(this);
        this.img_file_back.setOnClickListener(this);
        this.title_photo.setOnClickListener(this);
        this.title_video.setOnClickListener(this);
        getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
    }

    private void ininview() {
        FVZhaoPianCameraFragment fragment1 = new FVZhaoPianCameraFragment();
        FVShiPingCameraFragment fragment2 = new FVShiPingCameraFragment();
        this.fragmentList.add(fragment1);
        this.fragmentList.add(fragment2);
        this.fragmentManager = getSupportFragmentManager();
        this.transaction = this.fragmentManager.beginTransaction();
        this.transaction.add(2131755241, fragment1);
        this.transaction.add(2131755241, fragment2);
        this.transaction.hide(fragment1);
        this.transaction.hide(fragment2);
        this.transaction.commit();
        hideFragment(0);
    }

    private void hideFragment(int index) {
        this.fragmentManager = getSupportFragmentManager();
        FragmentTransaction transaction = this.fragmentManager.beginTransaction();
        for (int i = 0; i < this.fragmentList.size(); i++) {
            if (i == index) {
                transaction.show(this.fragmentList.get(i));
                this.textViews.get(i).setTextColor(this.textColorCli);
            } else {
                transaction.hide(this.fragmentList.get(i));
                this.textViews.get(i).setTextColor(this.textColorNor);
            }
        }
        transaction.commit();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755245:
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_VIDEO_CAMERA_DEIETE);
                break;
            case 2131756085:
                finish();
                break;
            case 2131756088:
                String camera = getSharedPreferences("user", 0).getString("camera", "");
                if (camera.equals("0")) {
                    DataChangeNotification.getInstance().notifyDataChanged(IssueKey.CAMERA_CHECK_ALL);
                } else if (camera.equals("1")) {
                    DataChangeNotification.getInstance().notifyDataChanged(IssueKey.CAMERA_VIDEO_CHECK_ALL);
                }
                break;
            case 2131756089:
                this.tv_all_right.setVisibility(8);
                this.right_cancel.setVisibility(8);
                this.right_select.setVisibility(0);
                this.main_share_delete.setVisibility(8);
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.CAMERA_CHECK_LOOK);
                break;
            case 2131756090:
                this.tv_all_right.setVisibility(0);
                this.right_cancel.setVisibility(0);
                this.right_select.setVisibility(8);
                this.main_share_delete.setVisibility(0);
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.CAMERA_CHECK_OK);
                break;
            case 2131756091:
                hideFragment(0);
                getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
                break;
            case 2131756092:
                hideFragment(1);
                getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
                break;
        }
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        CameraUtils.setLabelTopBarSelect(-1);
    }
}
