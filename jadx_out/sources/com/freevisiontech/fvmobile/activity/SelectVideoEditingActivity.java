package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.ActivityCompat;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.model.FilePhotoModel;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.CameraPaths;
import com.freevisiontech.fvmobile.utils.GsonPhotoModelUtils;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import com.google.gson.Gson;
import com.umeng.analytics.MobclickAgent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class SelectVideoEditingActivity extends FragmentActivity implements View.OnClickListener {
    private static String[] PERMISSIONS_STORAGE = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private Activity activity;
    private BaseRVAdapter adapterOut;
    private String biaozi;
    private FilePhotoModel filePhotoModel;

    @Bind({2131755509})
    LinearLayout fragment_file_shiping_create;

    @Bind({2131755508})
    RecyclerView fragment_recycler_shiping;

    @Bind({2131756085})
    ImageView img_file_back;
    private List<String> listPath;

    @Bind({2131756088})
    TextView tv_all_right;

    @Bind({2131755510})
    TextView tv_confirm;

    @Bind({2131756086})
    TextView tv_file_center_title;

    @Bind({2131756089})
    TextView tv_file_right_cancel;

    @Bind({2131756090})
    TextView tv_file_right_select;
    private List videosPath;

    public static Intent createIntent(Context context, String biaozi) {
        Intent intent = new Intent(context, (Class<?>) VideoEditingActivity.class);
        intent.putExtra("baiozi", biaozi);
        return intent;
    }

    private void parseIntent() {
        Intent intent = getIntent();
        this.biaozi = intent.getStringExtra("baiozi");
    }

    @Override // android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968660);
        ButterKnife.bind(this);
        this.activity = this;
        parseIntent();
        initTitleView();
        verifyStoragePermissions(this.activity);
        initData();
        initView();
    }

    private void initData() {
        this.videosPath = new ArrayList();
        this.listPath = new ArrayList();
        this.listPath.addAll(CameraPaths.getVideoPathFromSD(this.activity));
        Iterator<String> sListIterator = this.listPath.iterator();
        while (sListIterator.hasNext()) {
            String e = sListIterator.next();
            if (e.substring(e.length() - 10, e.length() - 4).equals("bianji") || e.substring(e.length() - 10, e.length() - 4).equals("yidong") || e.substring(e.length() - 13, e.length() - 4).equals("TimeLapse") || e.substring(e.length() - 8, e.length() - 4).equals("Edit")) {
                sListIterator.remove();
            }
        }
        this.fragment_file_shiping_create.setOnClickListener(this);
        this.fragment_file_shiping_create.setBackgroundResource(2131624133);
        Gson gson = new Gson();
        String json = String.valueOf(GsonPhotoModelUtils.getPhotoModelGson(this.listPath));
        this.filePhotoModel = (FilePhotoModel) gson.fromJson(json, FilePhotoModel.class);
    }

    private void initTitleView() {
        this.img_file_back.setVisibility(0);
        this.tv_file_center_title.setVisibility(0);
        this.tv_all_right.setVisibility(8);
        this.tv_file_right_cancel.setVisibility(8);
        this.tv_file_right_select.setVisibility(8);
        this.tv_file_center_title.setText(getString(2131296640));
        this.img_file_back.setOnClickListener(this);
    }

    private void initView() {
        this.fragment_recycler_shiping.setLayoutManager(new LinearLayoutManager(this.activity, 1, false));
        this.adapterOut = new C06651(this.activity, this.filePhotoModel.getDate());
        this.fragment_recycler_shiping.setAdapter(this.adapterOut);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.SelectVideoEditingActivity$1 */
    class C06651 extends BaseRVAdapter {
        C06651(Context context, List list) {
            super(context, list);
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968817;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            TextView item_date_text_view = (TextView) holder.getView(2131756283);
            item_date_text_view.setText(SelectVideoEditingActivity.this.filePhotoModel.getDate().get(position).getTime());
            RecyclerView recyclerView = (RecyclerView) holder.getView(2131756284);
            recyclerView.setLayoutManager(new GridLayoutManager(SelectVideoEditingActivity.this.activity, 3));
            List<FilePhotoModel.DateBean.ContentBean> listaa = SelectVideoEditingActivity.this.filePhotoModel.getDate().get(position).getContent();
            BaseRVAdapter adapterInt = new AnonymousClass1(SelectVideoEditingActivity.this.activity, listaa, listaa);
            recyclerView.setAdapter(adapterInt);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.SelectVideoEditingActivity$1$1, reason: invalid class name */
        class AnonymousClass1 extends BaseRVAdapter {
            final /* synthetic */ List val$listaa;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Context context, List list, List list2) {
                super(context, list);
                this.val$listaa = list2;
            }

            @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
            public int getLayoutId(int viewType) {
                return 2130968813;
            }

            @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
            public void onBind(BaseViewHolder holder, int position) {
                String basePath;
                ImageView itemImage = (ImageView) holder.getView(2131756265);
                LinearLayout iv_file_item_pho_ll = (LinearLayout) holder.getView(2131756268);
                ImageView iv_file_item_pho_gou = (ImageView) holder.getView(2131756269);
                String parentPath = (String) SPUtils.get(this.mContext, "save_storage_sd_card_path", IntentKey.FILE_PATH);
                if (!parentPath.contains("-")) {
                    basePath = IntentKey.FILE_PATH;
                } else {
                    basePath = Util.getParentPath(this.mContext);
                }
                String path = basePath + ((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath();
                Glide.with(SelectVideoEditingActivity.this.activity).load(path).asBitmap().centerCrop().into(itemImage);
                itemImage.setOnClickListener(new ViewOnClickListenerC18551(iv_file_item_pho_ll, iv_file_item_pho_gou, path));
                iv_file_item_pho_ll.setOnClickListener(new AnonymousClass2(iv_file_item_pho_ll, iv_file_item_pho_gou, path));
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.SelectVideoEditingActivity$1$1$1, reason: invalid class name and collision with other inner class name */
            class ViewOnClickListenerC18551 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ String val$path;

                ViewOnClickListenerC18551(LinearLayout linearLayout, ImageView imageView, String str) {
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                    this.val$path = str;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    this.val$iv_file_item_pho_ll.setVisibility(0);
                    this.val$iv_file_item_pho_gou.setVisibility(0);
                    SelectVideoEditingActivity.this.videosPath.add(this.val$path);
                    SelectVideoEditingActivity.this.tv_confirm.setAlpha(1.0f);
                }
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.SelectVideoEditingActivity$1$1$2, reason: invalid class name */
            class AnonymousClass2 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ String val$path;

                AnonymousClass2(LinearLayout linearLayout, ImageView imageView, String str) {
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                    this.val$path = str;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    this.val$iv_file_item_pho_ll.setVisibility(8);
                    this.val$iv_file_item_pho_gou.setVisibility(8);
                    Iterator<String> sListIterator = SelectVideoEditingActivity.this.videosPath.iterator();
                    while (sListIterator.hasNext()) {
                        String e = sListIterator.next();
                        if (e.equals(this.val$path)) {
                            sListIterator.remove();
                        }
                    }
                    if (SelectVideoEditingActivity.this.videosPath.size() == 0) {
                        SelectVideoEditingActivity.this.tv_confirm.setAlpha(0.2f);
                    } else {
                        SelectVideoEditingActivity.this.tv_confirm.setAlpha(1.0f);
                    }
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755509:
                if (this.videosPath.size() == 0) {
                    Toast.makeText(this.activity, getString(2131296381), 0).show();
                } else {
                    Intent intent = new Intent();
                    intent.putStringArrayListExtra("videos_path", (ArrayList) this.videosPath);
                    setResult(-1, intent);
                    finish();
                }
                break;
            case 2131756085:
                finish();
                break;
        }
    }

    public static void verifyStoragePermissions(Activity activity) {
        int permission = ActivityCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE");
        if (permission != 0) {
            ActivityCompat.requestPermissions(activity, PERMISSIONS_STORAGE, 1);
        }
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
