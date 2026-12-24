package com.freevisiontech.fvmobile.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.BitmapImageViewTarget;
import com.freevisiontech.fvmobile.activity.PhotoEditActivity;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.model.FilePhotoModel;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.CameraPaths;
import com.freevisiontech.fvmobile.utils.GsonPhotoModelUtils;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.LruCacheUtils;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import com.google.gson.Gson;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;

/* JADX INFO: loaded from: classes33.dex */
public class FVZhaoPianWriteFragment extends Fragment implements View.OnClickListener, OnDataChangeObserver {
    private static final int REFRESH_ADAPTER = 7;
    private BaseRVAdapter adapterOut;
    private FilePhotoModel filePhotoModel;

    @Bind({2131755777})
    RelativeLayout fragment_file_zhaopian_write_none;

    @Bind({2131755774})
    RecyclerView fragment_recycler_zhaopian;
    private List<FilePhotoModel.DateBean> listFileModel;
    private List<String> listPath;
    private Context mContext;
    private LoadingView mProgressDialog;
    private int phoneHeight;
    private int phoneWidth;
    private boolean onSelect = true;
    private Boolean onSelectAll = false;
    private Handler mUiHandler = new Handler(new C08933());

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(2130968714, container, false);
        ButterKnife.bind(this, view);
        this.mContext = getActivity();
        initData();
        initView();
        init();
        setListener();
        return view;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianWriteFragment$1 */
    class C08911 extends RecyclerView.OnScrollListener {
        C08911() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0 || newState == 1) {
                Glide.with(FVZhaoPianWriteFragment.this.mContext).resumeRequests();
            } else {
                Glide.with(FVZhaoPianWriteFragment.this.mContext).pauseRequests();
            }
        }
    }

    private void setListener() {
        this.fragment_recycler_zhaopian.addOnScrollListener(new C08911());
    }

    private void init() {
        upDatePhotoMpdel();
    }

    private void initData() {
        this.listPath = new ArrayList();
        this.listFileModel = new ArrayList();
        DataChangeNotification.getInstance().addObserver(IssueKey.PHOTO_VIDEO_DEIETE, this);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        DisplayMetrics dm = new DisplayMetrics();
        getActivity().getWindowManager().getDefaultDisplay().getRealMetrics(dm);
        int width = dm.widthPixels;
        int height = dm.heightPixels;
        if (width > height) {
            this.phoneWidth = height;
            this.phoneHeight = width;
        } else {
            this.phoneWidth = width;
            this.phoneHeight = height;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianWriteFragment$2 */
    class C08922 extends Thread {
        C08922() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            FVZhaoPianWriteFragment.this.listPath.clear();
            FVZhaoPianWriteFragment.this.listPath.addAll(CameraPaths.getImagePathFromSD(FVZhaoPianWriteFragment.this.mContext));
            Gson gson = new Gson();
            String json = String.valueOf(GsonPhotoModelUtils.getPhotoModelGson(FVZhaoPianWriteFragment.this.listPath));
            FVZhaoPianWriteFragment.this.filePhotoModel = (FilePhotoModel) gson.fromJson(json, FilePhotoModel.class);
            FVZhaoPianWriteFragment.this.listFileModel.clear();
            FVZhaoPianWriteFragment.this.listFileModel.addAll(FVZhaoPianWriteFragment.this.filePhotoModel.getDate());
            FVZhaoPianWriteFragment.this.mUiHandler.sendEmptyMessage(7);
        }
    }

    private void upDatePhotoMpdel() {
        showProgress(getString(2131296382));
        new C08922().start();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianWriteFragment$3 */
    class C08933 implements Handler.Callback {
        C08933() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            switch (msg.what) {
                case 7:
                    FVZhaoPianWriteFragment.this.refreshAdapter();
                    break;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAdapter() {
        if (this.listPath.size() > 0) {
            this.fragment_recycler_zhaopian.setVisibility(0);
            this.fragment_file_zhaopian_write_none.setVisibility(8);
        } else {
            this.fragment_recycler_zhaopian.setVisibility(8);
            this.fragment_file_zhaopian_write_none.setVisibility(0);
        }
        this.adapterOut.notifyDataSetChanged();
        hideProgress();
    }

    private void initView() {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        this.fragment_recycler_zhaopian.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.adapterOut = new C08944(this.mContext, this.listFileModel, timeStamp);
        this.fragment_recycler_zhaopian.setAdapter(this.adapterOut);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianWriteFragment$4 */
    class C08944 extends BaseRVAdapter {
        final /* synthetic */ String val$timeStamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08944(Context context, List list, String str) {
            super(context, list);
            this.val$timeStamp = str;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968817;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            int aaa = ((FVZhaoPianWriteFragment.this.phoneWidth - Util.dip2px(this.mContext, 300.0f)) - Util.dip2px(this.mContext, 4.0f)) - Util.dip2px(this.mContext, 37.0f);
            LinearLayout recycle_item_zhaopian_recycle = (LinearLayout) holder.getView(2131756282);
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) recycle_item_zhaopian_recycle.getLayoutParams();
            lps.rightMargin = aaa;
            recycle_item_zhaopian_recycle.setLayoutParams(lps);
            View recycler_item_zhaopian_view_top = holder.getView(2131756281);
            if (position == 0) {
                recycler_item_zhaopian_view_top.setBackgroundColor(FVZhaoPianWriteFragment.this.getResources().getColor(2131624115));
            }
            TextView item_date_text_view = (TextView) holder.getView(2131756283);
            if (Util.isZh(this.mContext)) {
                if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(0, 4))) {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().length()) + "日");
                } else {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(0, 4) + "年" + ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().length()) + "日");
                }
            } else if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(0, 4))) {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().length()));
            } else {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().length()) + "," + ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getTime().substring(0, 4));
            }
            RecyclerView recyclerView = (RecyclerView) holder.getView(2131756284);
            recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 10);
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
            List<FilePhotoModel.DateBean.ContentBean> listaa = ((FilePhotoModel.DateBean) FVZhaoPianWriteFragment.this.listFileModel.get(position)).getContent();
            BaseRVAdapter adapterInt = new AnonymousClass1(this.mContext, listaa, listaa);
            recyclerView.setAdapter(adapterInt);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianWriteFragment$4$1, reason: invalid class name */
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
                String path;
                ImageView itemImage = (ImageView) holder.getView(2131756265);
                LinearLayout iv_file_item_pho_ll = (LinearLayout) holder.getView(2131756268);
                ImageView iv_file_item_pho_gou = (ImageView) holder.getView(2131756269);
                TextView item_image_yuanpian = (TextView) holder.getView(2131756266);
                TextView item_image_bianji = (TextView) holder.getView(2131756267);
                item_image_yuanpian.setVisibility(0);
                item_image_yuanpian.setText(FVZhaoPianWriteFragment.this.getString(2131296353));
                item_image_bianji.setVisibility(8);
                String parentPath = (String) SPUtils.get(this.mContext, "save_storage_sd_card_path", IntentKey.FILE_PATH);
                if (!parentPath.contains("-")) {
                    path = IntentKey.FILE_PATH + ((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath();
                } else {
                    path = Util.getParentPath(this.mContext) + ((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath();
                }
                if (path.substring(path.indexOf(".") - 6, path.indexOf(".")).equals("bianji") || path.substring(path.indexOf(".") - 6, path.indexOf(".")).equals("mosaic") || path.substring(path.indexOf(".") - 4, path.indexOf(".")).equals("Edit")) {
                    item_image_bianji.setVisibility(0);
                    item_image_yuanpian.setVisibility(8);
                }
                FVZhaoPianWriteFragment.this.displayImageTarget(itemImage, path, FVZhaoPianWriteFragment.this.getTarget(itemImage, path, position));
                if (FVZhaoPianWriteFragment.this.onSelectAll.booleanValue()) {
                    iv_file_item_pho_ll.setVisibility(0);
                    iv_file_item_pho_gou.setVisibility(0);
                } else {
                    iv_file_item_pho_ll.setVisibility(8);
                    iv_file_item_pho_gou.setVisibility(8);
                }
                itemImage.setOnClickListener(new ViewOnClickListenerC18671(position, iv_file_item_pho_ll, iv_file_item_pho_gou));
                iv_file_item_pho_ll.setOnClickListener(new AnonymousClass2(iv_file_item_pho_ll, iv_file_item_pho_gou));
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianWriteFragment$4$1$1, reason: invalid class name and collision with other inner class name */
            class ViewOnClickListenerC18671 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ int val$position;

                ViewOnClickListenerC18671(int i, LinearLayout linearLayout, ImageView imageView) {
                    this.val$position = i;
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    String basePath;
                    if (FVZhaoPianWriteFragment.this.onSelect) {
                        List listItemPath = new ArrayList();
                        listItemPath.clear();
                        for (int s = 0; s < AnonymousClass1.this.val$listaa.size(); s++) {
                            listItemPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(s)).getPath());
                        }
                        Intent intent = new Intent(AnonymousClass1.this.mContext, (Class<?>) PhotoEditActivity.class);
                        String parentPath = (String) SPUtils.get(AnonymousClass1.this.mContext, "save_storage_sd_card_path", IntentKey.FILE_PATH);
                        if (!parentPath.contains("-")) {
                            basePath = IntentKey.FILE_PATH;
                        } else {
                            basePath = Util.getParentPath(AnonymousClass1.this.mContext);
                        }
                        intent.putExtra("photo_edit_path", basePath + ((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath());
                        AnonymousClass1.this.mContext.startActivity(intent);
                        return;
                    }
                    this.val$iv_file_item_pho_ll.setVisibility(0);
                    this.val$iv_file_item_pho_gou.setVisibility(0);
                }
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianWriteFragment$4$1$2, reason: invalid class name */
            class AnonymousClass2 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;

                AnonymousClass2(LinearLayout linearLayout, ImageView imageView) {
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    this.val$iv_file_item_pho_ll.setVisibility(8);
                    this.val$iv_file_item_pho_gou.setVisibility(8);
                }
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.filePhotoModel = null;
        DataChangeNotification.getInstance().removeObserver(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        v.getId();
    }

    public static void MoveToPosition(LinearLayoutManager manager, int n) {
        manager.scrollToPositionWithOffset(n, 0);
        manager.setStackFromEnd(true);
    }

    public void showProgress(String msg) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new LoadingView(getActivity().getWindow().getContext());
            this.mProgressDialog.setCancelable(true);
            this.mProgressDialog.setCanceledOnTouchOutside(false);
        }
        this.mProgressDialog.setMessage(msg);
        this.mProgressDialog.show();
    }

    public void hideProgress() {
        if (this.mProgressDialog != null) {
            this.mProgressDialog.dismiss();
        }
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        showProgress(getString(2131296382));
        upDatePhotoMpdel();
    }

    public void displayImageTarget(ImageView imageView, String url, BitmapImageViewTarget target) {
        Glide.get(imageView.getContext());
        Glide.with(imageView.getContext()).load(url).asBitmap().centerCrop().thumbnail(0.4f).diskCacheStrategy(DiskCacheStrategy.RESULT).into(target);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianWriteFragment$5 */
    class C08955 extends BitmapImageViewTarget {
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08955(ImageView x0, String str) {
            super(x0);
            this.val$url = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.request.target.BitmapImageViewTarget, com.bumptech.glide.request.target.ImageViewTarget
        public void setResource(Bitmap resource) {
            super.setResource(resource);
            LruCacheUtils.getInstance().addBitmapToMemoryCache(this.val$url, resource);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BitmapImageViewTarget getTarget(ImageView imageView, String url, int position) {
        return new C08955(imageView, url);
    }
}
