package com.freevisiontech.fvmobile.fragment;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.widget.SwipeRefreshLayout;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.BitmapImageViewTarget;
import com.freevisiontech.fvmobile.activity.FileWriteActivity;
import com.freevisiontech.fvmobile.activity.PlayVideoActivity;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.model.FilePhotoModel;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.CameraPaths;
import com.freevisiontech.fvmobile.utils.GsonPhotoModelUtils;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.LruCacheUtils;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import com.google.gson.Gson;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;

/* JADX INFO: loaded from: classes33.dex */
public class FVShiPingFragment extends Fragment implements View.OnClickListener, OnDataChangeObserver {
    private static final int REFRESH_ADAPTER = 7;
    private BaseRVAdapter adapterOut;
    private FilePhotoModel filePhotoModel;
    private LinearLayout file_paint_to_activity;
    private RelativeLayout fragment_file_shiping_home_none;
    private RecyclerView fragment_recycler_shiping;
    private List<FilePhotoModel.DateBean> listFileModel;
    private List listItemPathLook;
    private List<String> listPath;
    private List listSelectPath;
    private Context mContext;
    private LoadingView mProgressDialog;
    private int phoneWidth;
    private SwipeRefreshLayout swipe_refresh;
    private View view;
    private boolean onSelect = true;
    private Handler mUiHandler = new Handler(new C08566());

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        this.view = inflater.inflate(2130968710, container, false);
        this.mContext = getActivity();
        initData();
        initView();
        init();
        setListener();
        return this.view;
    }

    private void setListener() {
        this.file_paint_to_activity.setVisibility(8);
        this.file_paint_to_activity.setOnClickListener(this);
        this.swipe_refresh.setColorSchemeResources(17170459, 17170452, 17170456, 17170454);
        this.swipe_refresh.setOnRefreshListener(new C08511());
        this.fragment_recycler_shiping.addOnScrollListener(new C08522());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingFragment$1 */
    class C08511 implements SwipeRefreshLayout.OnRefreshListener {
        C08511() {
        }

        @Override // android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
        public void onRefresh() {
            FVShiPingFragment.this.upDateFiles();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingFragment$2 */
    class C08522 extends RecyclerView.OnScrollListener {
        C08522() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0 || newState == 1) {
                Glide.with(FVShiPingFragment.this.mContext).resumeRequests();
            } else {
                Glide.with(FVShiPingFragment.this.mContext).pauseRequests();
            }
        }
    }

    private void initData() {
        this.listPath = new ArrayList();
        this.listFileModel = new ArrayList();
        this.listSelectPath = new ArrayList();
        this.listItemPathLook = new ArrayList();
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
        } else {
            this.phoneWidth = width;
        }
    }

    private void init() {
        DataChangeNotification.getInstance().addObserver(IssueKey.PHOTO_CHECK, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.PHOTO_CHECK_OK, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.PHOTO_CHECK_LOOK, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.VIDEO_CHECK_ALL, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.PHOTO_VIDEO_DEIETE, this);
        upDateFiles();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingFragment$3 */
    class RunnableC08533 implements Runnable {
        RunnableC08533() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVShiPingFragment.this.listPath.clear();
            FVShiPingFragment.this.listPath.addAll(CameraPaths.getVideoPathFromSD(FVShiPingFragment.this.mContext));
            Gson gson = new Gson();
            String json = String.valueOf(GsonPhotoModelUtils.getPhotoModelGson(FVShiPingFragment.this.listPath));
            Log.i("KBein", "FVShiPingFragment.run(): json --->" + json);
            FVShiPingFragment.this.filePhotoModel = (FilePhotoModel) gson.fromJson(json, FilePhotoModel.class);
            FVShiPingFragment.this.listFileModel.clear();
            FVShiPingFragment.this.listFileModel.addAll(FVShiPingFragment.this.filePhotoModel.getDate());
            FVShiPingFragment.this.mUiHandler.sendEmptyMessage(7);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void upDateFiles() {
        showProgress(getString(2131296382));
        new Thread(new RunnableC08533()).start();
    }

    private void initView() {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        this.fragment_recycler_shiping = (RecyclerView) this.view.findViewById(2131755508);
        this.file_paint_to_activity = (LinearLayout) this.view.findViewById(2131755769);
        this.swipe_refresh = (SwipeRefreshLayout) this.view.findViewById(2131755770);
        this.fragment_file_shiping_home_none = (RelativeLayout) this.view.findViewById(2131755771);
        this.fragment_recycler_shiping.setLayoutManager(new LinearLayoutManager(this.mContext, 1, false));
        this.adapterOut = new C08544(this.mContext, this.listFileModel, timeStamp);
        this.fragment_recycler_shiping.setAdapter(this.adapterOut);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingFragment$4 */
    class C08544 extends BaseRVAdapter {
        final /* synthetic */ String val$timeStamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08544(Context context, List list, String str) {
            super(context, list);
            this.val$timeStamp = str;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968817;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int pos) {
            int aaa = ((FVShiPingFragment.this.phoneWidth - Util.dip2px(this.mContext, 300.0f)) - Util.dip2px(this.mContext, 4.0f)) - Util.dip2px(this.mContext, 37.0f);
            LinearLayout recycle_item_zhaopian_recycle = (LinearLayout) holder.getView(2131756282);
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) recycle_item_zhaopian_recycle.getLayoutParams();
            lps.rightMargin = aaa;
            recycle_item_zhaopian_recycle.setLayoutParams(lps);
            View recycler_item_zhaopian_view_top = holder.getView(2131756281);
            if (pos == 0) {
                recycler_item_zhaopian_view_top.setBackgroundColor(FVShiPingFragment.this.getResources().getColor(2131624115));
            }
            TextView item_date_text_view = (TextView) holder.getView(2131756283);
            if (Util.isZh(this.mContext)) {
                if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                } else {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(0, 4) + "年" + ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                }
            } else if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().length()));
            } else {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().length()) + "," + ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getTime().substring(0, 4));
            }
            RecyclerView recyclerView = (RecyclerView) holder.getView(2131756284);
            recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 10);
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
            List<FilePhotoModel.DateBean.ContentBean> listaa = ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(pos)).getContent();
            BaseRVAdapter adapterInt = new AnonymousClass1(this.mContext, listaa, listaa, pos);
            recyclerView.setAdapter(adapterInt);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingFragment$4$1, reason: invalid class name */
        class AnonymousClass1 extends BaseRVAdapter {
            final /* synthetic */ List val$listaa;
            final /* synthetic */ int val$pos;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Context context, List list, List list2, int i) {
                super(context, list);
                this.val$listaa = list2;
                this.val$pos = i;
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
                if (path.substring(path.indexOf(".") - 6, path.indexOf(".")).equals("bianji") || path.substring(path.indexOf(".") - 4, path.indexOf(".")).equals("Edit")) {
                    item_image_bianji.setVisibility(0);
                    item_image_yuanpian.setVisibility(8);
                }
                FVShiPingFragment.this.displayImageTarget(itemImage, path, FVShiPingFragment.this.getTarget(itemImage, path, position));
                if (FVShiPingFragment.this.listSelectPath.contains(((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath())) {
                    iv_file_item_pho_ll.setVisibility(0);
                    iv_file_item_pho_gou.setVisibility(0);
                } else {
                    iv_file_item_pho_ll.setVisibility(8);
                    iv_file_item_pho_gou.setVisibility(8);
                }
                itemImage.setOnClickListener(new ViewOnClickListenerC18621(position, iv_file_item_pho_ll, iv_file_item_pho_gou));
                iv_file_item_pho_ll.setOnClickListener(new AnonymousClass2(iv_file_item_pho_ll, iv_file_item_pho_gou, position));
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingFragment$4$1$1, reason: invalid class name and collision with other inner class name */
            class ViewOnClickListenerC18621 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ int val$position;

                ViewOnClickListenerC18621(int i, LinearLayout linearLayout, ImageView imageView) {
                    this.val$position = i;
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (FVShiPingFragment.this.onSelect) {
                        List listItemPath = new ArrayList();
                        listItemPath.clear();
                        for (int s = 0; s < AnonymousClass1.this.val$listaa.size(); s++) {
                            listItemPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(s)).getPath());
                        }
                        int aaa = 0;
                        for (int s2 = 0; s2 < AnonymousClass1.this.val$pos; s2++) {
                            aaa += ((FilePhotoModel.DateBean) FVShiPingFragment.this.listFileModel.get(s2)).getContent().size();
                        }
                        AnonymousClass1.this.mContext.getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
                        Intent intent = new Intent(AnonymousClass1.this.mContext, (Class<?>) PlayVideoActivity.class);
                        intent.putStringArrayListExtra("class_json", (ArrayList) FVShiPingFragment.this.listItemPathLook);
                        intent.putExtra("class_posion", this.val$position + aaa);
                        AnonymousClass1.this.mContext.startActivity(intent);
                        return;
                    }
                    this.val$iv_file_item_pho_ll.setVisibility(0);
                    this.val$iv_file_item_pho_gou.setVisibility(0);
                    FVShiPingFragment.this.listSelectPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath());
                    CameraUtils.setVideoSelectNums(FVShiPingFragment.this.listSelectPath.size());
                    if (FVShiPingFragment.this.listSelectPath.size() == 1) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA);
                    }
                }
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingFragment$4$1$2, reason: invalid class name */
            class AnonymousClass2 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ int val$position;

                AnonymousClass2(LinearLayout linearLayout, ImageView imageView, int i) {
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                    this.val$position = i;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    this.val$iv_file_item_pho_ll.setVisibility(8);
                    this.val$iv_file_item_pho_gou.setVisibility(8);
                    Iterator<String> sListIterator = FVShiPingFragment.this.listSelectPath.iterator();
                    while (sListIterator.hasNext()) {
                        String e = sListIterator.next();
                        if (e.equals(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath())) {
                            sListIterator.remove();
                        }
                    }
                    CameraUtils.setVideoSelectNums(FVShiPingFragment.this.listSelectPath.size());
                    if (FVShiPingFragment.this.listSelectPath.size() == 0) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE);
                    }
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755769:
                startActivity(FileWriteActivity.createIntent(this.mContext, "shiping"));
                break;
        }
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        if (!IssueKey.PHOTO_CHECK.equals(issue)) {
            if (IssueKey.PHOTO_CHECK_OK.equals(issue)) {
                this.onSelect = false;
                return;
            }
            if (IssueKey.PHOTO_CHECK_LOOK.equals(issue)) {
                this.onSelect = true;
                this.listSelectPath.clear();
                this.adapterOut.notifyDataSetChanged();
                CameraUtils.setVideoSelectNums(this.listSelectPath.size());
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE);
                return;
            }
            if (IssueKey.VIDEO_CHECK_ALL.equals(issue)) {
                this.onSelect = false;
                this.listSelectPath.clear();
                this.listSelectPath.addAll(this.listPath);
                this.adapterOut.notifyDataSetChanged();
                CameraUtils.setVideoSelectNums(this.listSelectPath.size());
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA);
                return;
            }
            if (IssueKey.PHOTO_VIDEO_DEIETE.equals(issue)) {
                deleteData();
            }
        }
    }

    private void deleteData() {
        String basePath;
        Log.i("KBein", "FVShiPingFragment.run(): 删除 ---> " + Thread.currentThread().getName());
        if (this.listSelectPath.size() != 0) {
            for (int a = 0; a < this.listSelectPath.size(); a++) {
                String parentPath = (String) SPUtils.get(this.mContext, "save_storage_sd_card_path", IntentKey.FILE_PATH);
                if (!parentPath.contains("-")) {
                    basePath = IntentKey.FILE_PATH;
                } else {
                    basePath = Util.getParentPath(this.mContext);
                }
                File file = new File(basePath + this.listSelectPath.get(a).toString());
                if (file != null) {
                    file.delete();
                }
                Util.updataMediaStore(this.mContext, file);
            }
            this.listSelectPath.clear();
            CameraUtils.setVideoSelectNums(this.listSelectPath.size());
            Toast.makeText(this.mContext, 2131296678, 0).show();
            DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_DELETE_END);
        }
        upDateFiles();
    }

    public void displayImageTarget(ImageView imageView, String url, BitmapImageViewTarget target) {
        Glide.get(imageView.getContext());
        Glide.with(imageView.getContext()).load(url).asBitmap().centerCrop().thumbnail(0.4f).diskCacheStrategy(DiskCacheStrategy.RESULT).into(target);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingFragment$5 */
    class C08555 extends BitmapImageViewTarget {
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08555(ImageView x0, String str) {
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
        return new C08555(imageView, url);
    }

    public void showProgress(String msg) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new LoadingView(this.mContext);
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

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingFragment$6 */
    class C08566 implements Handler.Callback {
        C08566() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            switch (msg.what) {
                case 7:
                    FVShiPingFragment.this.refreshAdapter();
                    break;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAdapter() {
        if (this.listPath.size() > 0) {
            CameraUtils.setPhotoNums(this.listPath.size());
            CameraPaths.CameraFiratPath(this.filePhotoModel.getDate().get(0).getContent().get(0).getPath());
            this.fragment_recycler_shiping.setVisibility(0);
            this.fragment_file_shiping_home_none.setVisibility(8);
        } else {
            CameraUtils.setPhotoNums(this.listPath.size());
            CameraPaths.CameraFiratPath(null);
            this.fragment_recycler_shiping.setVisibility(8);
            this.fragment_file_shiping_home_none.setVisibility(0);
        }
        this.listItemPathLook.clear();
        for (int a = 0; a < this.filePhotoModel.getDate().size(); a++) {
            List<FilePhotoModel.DateBean.ContentBean> listaa = this.listFileModel.get(a).getContent();
            for (int s = 0; s < listaa.size(); s++) {
                this.listItemPathLook.add(listaa.get(s).getPath());
            }
        }
        this.adapterOut.notifyDataSetChanged();
        this.swipe_refresh.setRefreshing(false);
        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_HAVE_OR_NONE);
        hideProgress();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        DataChangeNotification.getInstance().removeObserver(this);
    }
}
