package com.freevisiontech.fvmobile.fragment;

import android.app.AlertDialog;
import android.content.Context;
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
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.BitmapImageViewTarget;
import com.freevisiontech.fvmobile.activity.VideoEditingActivity;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.base.recyclerview.base.BaseRecyclerAdapter;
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
import java.util.Iterator;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;

/* JADX INFO: loaded from: classes33.dex */
public class FVShiPingWriteFragment extends Fragment implements View.OnClickListener, OnDataChangeObserver {
    private static final int REFRESH_ADAPTER = 7;
    private BaseRVAdapter adapterOut;
    private FilePhotoModel filePhotoModel;

    @Bind({2131755769})
    LinearLayout file_paint_to_activity;

    @Bind({2131755509})
    LinearLayout fragment_file_shiping_create;

    @Bind({2131755772})
    RelativeLayout fragment_file_shiping_write_none;

    @Bind({2131755508})
    RecyclerView fragment_recycler_shiping;
    private List<FilePhotoModel.DateBean> listFileModel;
    private List<String> listPath;
    private Context mContext;
    private AlertDialog mProgressDialog;
    private int phoneHeight;
    private int phoneWidth;
    private BaseRecyclerAdapter recyclerAdapter;

    @Bind({2131755773})
    TextView video_edit_to_create;
    private List videosPath;
    private boolean onSelect = true;
    private Boolean onSelectAll = false;
    private Handler mUiHandler = new Handler(new C08593());

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(2130968711, container, false);
        ButterKnife.bind(this, view);
        this.mContext = getActivity();
        initData();
        initView();
        init();
        setListener();
        return view;
    }

    private void setListener() {
        this.fragment_file_shiping_create.setOnClickListener(this);
        this.fragment_recycler_shiping.addOnScrollListener(new C08571());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment$1 */
    class C08571 extends RecyclerView.OnScrollListener {
        C08571() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0 || newState == 1) {
                Glide.with(FVShiPingWriteFragment.this.mContext).resumeRequests();
            } else {
                Glide.with(FVShiPingWriteFragment.this.mContext).pauseRequests();
            }
        }
    }

    private void init() {
        upDatePhotoMpdel();
    }

    private void initData() {
        this.file_paint_to_activity.setVisibility(8);
        this.file_paint_to_activity.setOnClickListener(this);
        this.videosPath = new ArrayList();
        this.listPath = new ArrayList();
        this.listFileModel = new ArrayList();
        this.fragment_file_shiping_create.setBackgroundResource(2131624133);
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

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment$2 */
    class C08582 extends Thread {
        C08582() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            FVShiPingWriteFragment.this.listPath.clear();
            FVShiPingWriteFragment.this.listPath.addAll(CameraPaths.getVideoPathFromSD(FVShiPingWriteFragment.this.mContext));
            Iterator<String> sListIterator = FVShiPingWriteFragment.this.listPath.iterator();
            while (sListIterator.hasNext()) {
                String e = sListIterator.next();
                if (e.substring(e.length() - 10, e.length() - 4).equals("bianji") || e.substring(e.length() - 10, e.length() - 4).equals("yidong") || e.substring(e.length() - 13, e.length() - 4).equals("TimeLapse") || e.substring(e.length() - 8, e.length() - 4).equals("Edit")) {
                    sListIterator.remove();
                }
            }
            Gson gson = new Gson();
            String json = String.valueOf(GsonPhotoModelUtils.getPhotoModelGson(FVShiPingWriteFragment.this.listPath));
            FVShiPingWriteFragment.this.filePhotoModel = (FilePhotoModel) gson.fromJson(json, FilePhotoModel.class);
            FVShiPingWriteFragment.this.listFileModel.clear();
            FVShiPingWriteFragment.this.listFileModel.addAll(FVShiPingWriteFragment.this.filePhotoModel.getDate());
            FVShiPingWriteFragment.this.mUiHandler.sendEmptyMessage(7);
        }
    }

    private void upDatePhotoMpdel() {
        showProgress(getString(2131296382));
        new C08582().start();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment$3 */
    class C08593 implements Handler.Callback {
        C08593() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            switch (msg.what) {
                case 7:
                    FVShiPingWriteFragment.this.refreshAdapter();
                    break;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAdapter() {
        if (this.listPath.size() > 0) {
            this.fragment_recycler_shiping.setVisibility(0);
            this.fragment_file_shiping_write_none.setVisibility(8);
        } else {
            this.fragment_recycler_shiping.setVisibility(8);
            this.fragment_file_shiping_write_none.setVisibility(0);
        }
        this.adapterOut.notifyDataSetChanged();
        hideProgress();
    }

    private void initView() {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        this.fragment_recycler_shiping.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.adapterOut = new C08604(this.mContext, this.listFileModel, timeStamp);
        this.fragment_recycler_shiping.setAdapter(this.adapterOut);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment$4 */
    class C08604 extends BaseRVAdapter {
        final /* synthetic */ String val$timeStamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08604(Context context, List list, String str) {
            super(context, list);
            this.val$timeStamp = str;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968817;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            int aaa = ((FVShiPingWriteFragment.this.phoneWidth - Util.dip2px(this.mContext, 300.0f)) - Util.dip2px(this.mContext, 4.0f)) - Util.dip2px(this.mContext, 37.0f);
            LinearLayout recycle_item_zhaopian_recycle = (LinearLayout) holder.getView(2131756282);
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) recycle_item_zhaopian_recycle.getLayoutParams();
            lps.rightMargin = aaa;
            recycle_item_zhaopian_recycle.setLayoutParams(lps);
            View recycler_item_zhaopian_view_top = holder.getView(2131756281);
            if (position == 0) {
                recycler_item_zhaopian_view_top.setBackgroundColor(this.mContext.getResources().getColor(2131624115));
            }
            TextView item_date_text_view = (TextView) holder.getView(2131756283);
            if (Util.isZh(this.mContext)) {
                if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(0, 4))) {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().length()) + "日");
                } else {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(0, 4) + "年" + ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().length()) + "日");
                }
            } else if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(0, 4))) {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().length()));
            } else {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().length()) + "," + ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getTime().substring(0, 4));
            }
            RecyclerView recyclerView = (RecyclerView) holder.getView(2131756284);
            recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 10);
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
            List<FilePhotoModel.DateBean.ContentBean> listaa = ((FilePhotoModel.DateBean) FVShiPingWriteFragment.this.listFileModel.get(position)).getContent();
            BaseRVAdapter adapterInt = new AnonymousClass1(this.mContext, listaa, listaa);
            recyclerView.setAdapter(adapterInt);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment$4$1, reason: invalid class name */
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
                item_image_bianji.setVisibility(8);
                String parentPath = (String) SPUtils.get(this.mContext, "save_storage_sd_card_path", IntentKey.FILE_PATH);
                if (!parentPath.contains("-")) {
                    path = IntentKey.FILE_PATH + ((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath();
                } else {
                    path = Util.getParentPath(this.mContext) + ((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath();
                }
                if (FVShiPingWriteFragment.this.videosPath.contains(path)) {
                    iv_file_item_pho_ll.setVisibility(0);
                    iv_file_item_pho_gou.setVisibility(0);
                } else {
                    iv_file_item_pho_ll.setVisibility(8);
                    iv_file_item_pho_gou.setVisibility(8);
                }
                if (path.substring(path.indexOf(".") - 6, path.indexOf(".")).equals("bianji") || path.substring(path.indexOf(".") - 4, path.indexOf(".")).equals("Edit")) {
                    item_image_bianji.setVisibility(0);
                    item_image_yuanpian.setVisibility(8);
                }
                FVShiPingWriteFragment.this.displayImageTarget(itemImage, path, FVShiPingWriteFragment.this.getTarget(itemImage, path, position));
                if (FVShiPingWriteFragment.this.onSelectAll.booleanValue()) {
                    iv_file_item_pho_ll.setVisibility(0);
                    iv_file_item_pho_gou.setVisibility(0);
                } else {
                    iv_file_item_pho_ll.setVisibility(8);
                    iv_file_item_pho_gou.setVisibility(8);
                }
                itemImage.setOnClickListener(new ViewOnClickListenerC18631(iv_file_item_pho_ll, iv_file_item_pho_gou, path));
                iv_file_item_pho_ll.setOnClickListener(new AnonymousClass2(iv_file_item_pho_ll, iv_file_item_pho_gou, path));
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment$4$1$1, reason: invalid class name and collision with other inner class name */
            class ViewOnClickListenerC18631 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ String val$path;

                ViewOnClickListenerC18631(LinearLayout linearLayout, ImageView imageView, String str) {
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                    this.val$path = str;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    this.val$iv_file_item_pho_ll.setVisibility(0);
                    this.val$iv_file_item_pho_gou.setVisibility(0);
                    FVShiPingWriteFragment.this.videosPath.add(this.val$path);
                    FVShiPingWriteFragment.this.video_edit_to_create.setAlpha(1.0f);
                }
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment$4$1$2, reason: invalid class name */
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
                    Iterator<String> sListIterator = FVShiPingWriteFragment.this.videosPath.iterator();
                    while (sListIterator.hasNext()) {
                        String e = sListIterator.next();
                        if (e.equals(this.val$path)) {
                            sListIterator.remove();
                        }
                    }
                    if (FVShiPingWriteFragment.this.videosPath.size() == 0) {
                        FVShiPingWriteFragment.this.video_edit_to_create.setAlpha(0.2f);
                    } else {
                        FVShiPingWriteFragment.this.video_edit_to_create.setAlpha(1.0f);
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
                    Toast.makeText(this.mContext, 2131296381, 0).show();
                } else {
                    startActivity(VideoEditingActivity.createIntent(this.mContext, this.videosPath));
                }
                break;
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.filePhotoModel = null;
        DataChangeNotification.getInstance().removeObserver(this);
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
    }

    public void displayImageTarget(ImageView imageView, String url, BitmapImageViewTarget target) {
        Glide.get(imageView.getContext());
        Glide.with(imageView.getContext()).load(url).asBitmap().centerCrop().thumbnail(0.4f).diskCacheStrategy(DiskCacheStrategy.RESULT).into(target);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingWriteFragment$5 */
    class C08615 extends BitmapImageViewTarget {
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08615(ImageView x0, String str) {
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
        return new C08615(imageView, url);
    }
}
