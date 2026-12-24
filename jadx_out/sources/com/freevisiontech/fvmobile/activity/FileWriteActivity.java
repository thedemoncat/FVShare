package com.freevisiontech.fvmobile.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment;
import com.freevisiontech.fvmobile.fragment.FVZhaoPianWriteFragment;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class FileWriteActivity extends FragmentActivity implements View.OnClickListener {
    public static final int SHIPING = 1;
    public static final int ZHAOPIAN = 0;
    private String fragSelect;
    private List<Fragment> fragmentList;
    private FragmentManager fragmentManager;

    @Bind({2131756085})
    ImageView img_file_back;
    private int textColorCli;
    private int textColorNor;
    private List<TextView> textViews = new ArrayList();
    private TextView title_photo;
    private TextView title_video;
    private FragmentTransaction transaction;

    @Bind({2131756088})
    TextView tv_all_right;

    @Bind({2131756086})
    TextView tv_file_center_title;

    @Bind({2131756089})
    TextView tv_file_right_cancel;

    @Bind({2131756090})
    TextView tv_file_right_select;
    private View view;

    public static Intent createIntent(Context context, String fragSelect) {
        Intent intent = new Intent(context, (Class<?>) FileWriteActivity.class);
        intent.putExtra("fragSelect", fragSelect);
        return intent;
    }

    private void parseIntent() {
        Intent intent = getIntent();
        this.fragSelect = intent.getStringExtra("fragSelect");
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968623);
        ButterKnife.bind(this);
        parseIntent();
        BaseActivityManager.getActivityManager().pushActivity(this);
        initView();
        ininview();
    }

    private void initView() {
        this.img_file_back.setVisibility(0);
        this.tv_file_center_title.setVisibility(0);
        this.tv_all_right.setVisibility(8);
        this.tv_file_right_cancel.setVisibility(8);
        this.tv_file_right_select.setVisibility(8);
        this.tv_file_center_title.setText(getString(2131296380));
        this.img_file_back.setOnClickListener(this);
    }

    private void ininview() {
        this.title_photo = (TextView) findViewById(2131756091);
        this.title_video = (TextView) findViewById(2131756092);
        this.textViews.add(this.title_photo);
        this.textViews.add(this.title_video);
        this.textColorNor = getResources().getColor(2131623999);
        this.textColorCli = getResources().getColor(2131623986);
        this.title_photo.setOnClickListener(this);
        this.title_video.setOnClickListener(this);
        this.fragmentList = new ArrayList();
        FVZhaoPianWriteFragment fragment1 = new FVZhaoPianWriteFragment();
        FVShiPingWriteFragment fragment2 = new FVShiPingWriteFragment();
        this.fragmentList.add(fragment1);
        this.fragmentList.add(fragment2);
        this.fragmentManager = getSupportFragmentManager();
        this.transaction = this.fragmentManager.beginTransaction();
        this.transaction.add(2131755241, fragment1);
        this.transaction.add(2131755241, fragment2);
        this.transaction.hide(fragment1);
        this.transaction.hide(fragment2);
        this.transaction.commit();
        if (this.fragSelect.equals("photo")) {
            hideFragment(0);
            getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
        } else if (this.fragSelect.equals("shiping")) {
            hideFragment(1);
            getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
        } else {
            hideFragment(0);
            getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
        }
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
            case 2131756085:
                finish();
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

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onSaveInstanceState(Bundle outState) {
    }

    @Override // android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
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
}
