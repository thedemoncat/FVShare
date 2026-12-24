package com.freevisiontech.fvmobile.activity;

import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.freevisiontech.fvmobile.adapter.TeachingVideoRvAdapter;
import com.freevisiontech.fvmobile.bean.TeachingVideo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class FVTeachingVideoActivity extends AppCompatActivity implements View.OnClickListener {

    @Bind({2131755249})
    ImageView mBackIv;
    private List<TeachingVideo> mData;
    private RecyclerView.LayoutManager mLayoutManager;

    @Bind({2131756129})
    ImageView mRightIv;

    @Bind({2131756128})
    TextView mRightTv;
    private TeachingVideoRvAdapter mRvAdaper;

    @Bind({2131756127})
    TextView mTitleTv;

    @Bind({2131755514})
    RecyclerView mVideosRv;

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968662);
        ButterKnife.bind(this);
        initData();
        initView();
    }

    private void initData() {
        this.mData = new ArrayList();
        this.mData.add(new TeachingVideo(getString(2131296689), getString(2131296690)));
        this.mData.add(new TeachingVideo(getString(2131296325), getString(2131296326)));
        this.mData.add(new TeachingVideo(getString(2131296316), getString(2131296317)));
        this.mData.add(new TeachingVideo(getString(2131296305), getString(2131296306)));
        this.mData.add(new TeachingVideo(getString(2131296668), getString(2131296669)));
        this.mData.add(new TeachingVideo(getString(2131296775), getString(2131296776)));
        this.mData.add(new TeachingVideo(getString(2131296672), getString(2131296673)));
        this.mData.add(new TeachingVideo(getString(2131296432), getString(2131296433)));
        this.mData.add(new TeachingVideo(getString(2131296670), getString(2131296671)));
    }

    private void initView() {
        this.mBackIv.setVisibility(0);
        this.mBackIv.setImageResource(2130903072);
        this.mTitleTv.setVisibility(0);
        this.mTitleTv.setText("VILTA-M" + getResources().getString(2131296753));
        this.mRightTv.setVisibility(8);
        this.mRightIv.setVisibility(8);
        this.mBackIv.setOnClickListener(this);
        this.mRvAdaper = new TeachingVideoRvAdapter(this.mData);
        this.mVideosRv.setAdapter(this.mRvAdaper);
        this.mLayoutManager = new LinearLayoutManager(this);
        this.mVideosRv.setLayoutManager(this.mLayoutManager);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755249:
                finish();
                break;
        }
    }
}
