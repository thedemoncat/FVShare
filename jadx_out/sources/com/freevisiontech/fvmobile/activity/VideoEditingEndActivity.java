package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import com.makeramen.roundedimageview.RoundedImageView;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;

/* JADX INFO: loaded from: classes33.dex */
public class VideoEditingEndActivity extends Activity implements View.OnClickListener {

    @Bind({2131755539})
    RoundedImageView act_video_editing_end_image;

    @Bind({2131755540})
    ImageView act_video_editing_end_to_play_video;
    private Activity activity;

    @Bind({2131756085})
    ImageView img_file_back;
    private List paths;

    @Bind({2131756090})
    TextView tv_file_right_select;
    private String videoHeChengPath;

    public static Intent createIntent(Context context, String videoHeChengPath) {
        Intent intent = new Intent(context, (Class<?>) VideoEditingEndActivity.class);
        intent.putExtra("videoHeChengPath", videoHeChengPath);
        return intent;
    }

    private void parseIntent() {
        Intent intent = getIntent();
        this.videoHeChengPath = intent.getStringExtra("videoHeChengPath");
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968664);
        ButterKnife.bind(this);
        this.activity = this;
        parseIntent();
        initView();
        this.paths = new ArrayList();
        this.paths.add(getBasePath() + this.videoHeChengPath);
        Util.updateGalleryForVideo(this, getBasePath() + this.videoHeChengPath);
    }

    private String getBasePath() {
        String parentPath = (String) SPUtils.get(this.activity, "save_storage_sd_card_path", IntentKey.FILE_PATH);
        if (!parentPath.contains("-")) {
            String basePath = Util.getParentPath(this.activity);
            return basePath;
        }
        String basePath2 = IntentKey.FILE_PATH;
        return basePath2;
    }

    private void initView() {
        this.img_file_back.setVisibility(0);
        this.tv_file_right_select.setText(2131296425);
        this.img_file_back.setOnClickListener(this);
        this.tv_file_right_select.setOnClickListener(this);
        this.act_video_editing_end_to_play_video.setOnClickListener(this);
        Glide.with(this.activity).load(getBasePath() + this.videoHeChengPath).asBitmap().centerCrop().into(this.act_video_editing_end_image);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755540:
                startActivity(ControllerActivity.createIntent(this, this.paths, String.valueOf(0)));
                break;
            case 2131756085:
                finish();
                break;
            case 2131756090:
                BaseActivityManager.getActivityManager().popActivityOne(PlayVideoActivity.class);
                BaseActivityManager.getActivityManager().popActivityOne(FileWriteActivity.class);
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_SELECT_CHECK);
                finish();
                break;
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_VIDEO_DEIETE);
    }

    @Override // android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }
}
