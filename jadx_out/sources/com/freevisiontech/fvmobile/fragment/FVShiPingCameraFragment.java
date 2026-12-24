package com.freevisiontech.fvmobile.fragment;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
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
import android.util.Log;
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
import com.freevisiontech.fvmobile.activity.PlayVideoActivity;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.model.FilePhotoModel;
import com.freevisiontech.fvmobile.utility.CameraUtils;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.CameraPaths;
import com.freevisiontech.fvmobile.utils.Event;
import com.freevisiontech.fvmobile.utils.GsonPhotoModelUtils;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.LruCacheUtils;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import com.google.gson.Gson;
import com.vise.log.ViseLog;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;
import me.iwf.photopicker.widget.control.OnDataChangeObserver;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes33.dex */
public class FVShiPingCameraFragment extends Fragment implements OnDataChangeObserver {
    private static final int REFRESH_ADAPTER = 7;
    private BaseRVAdapter adapterOut;
    private FilePhotoModel filePhotoModel;

    @Bind({2131755769})
    LinearLayout file_paint_to_activity;

    @Bind({2131755768})
    RelativeLayout fragment_file_shiping_none;

    @Bind({2131755508})
    RecyclerView fragment_recycler_shiping;
    private List<FilePhotoModel.DateBean> listFileModel;
    private List listItemPathLook;
    private List<String> listPath;
    private List listSelectPath;
    private Context mContext;
    private LinearLayoutManager mLinearLayoutManager;
    private AlertDialog mProgressDialog;
    private int phoneHeight;
    private int phoneWidth;
    private static int LENGTH_LINE = 102;
    private static int LENGTH_DAY = 151;
    private boolean onSelect = true;
    private Boolean onSelectAll = false;
    private int horizontalItemNum = 5;
    private int mCurrentSelectPosition = 0;
    private int mListmodelPosition = 0;
    private int mOperand = 3;
    private Handler mUiHandler = new Handler(new C08507());

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(2130968709, container, false);
        ButterKnife.bind(this, view);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mContext = getActivity();
        initData();
        init();
        return view;
    }

    private void init() {
        DataChangeNotification.getInstance().addObserver(IssueKey.CAMERA_CHECK, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.CAMERA_CHECK_OK, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.CAMERA_CHECK_LOOK, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.CAMERA_VIDEO_CHECK_ALL, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.PHOTO_VIDEO_DEIETE, this);
        upDateFiles();
    }

    private void initData() {
        this.file_paint_to_activity.setVisibility(8);
        this.listPath = new ArrayList();
        this.listFileModel = new ArrayList();
        this.listSelectPath = new ArrayList();
        this.listItemPathLook = new ArrayList();
        Configuration cf = getResources().getConfiguration();
        int ori = cf.orientation;
        if (ori == 2) {
            initViewHorizontal();
        } else if (ori == 1) {
            initView();
        }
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
        this.horizontalItemNum = 5;
        this.horizontalItemNum = (this.phoneHeight - Util.dip2px(getActivity(), 37.0f)) / Util.dip2px(getActivity(), 102.0f);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$1 */
    class RunnableC08441 implements Runnable {
        RunnableC08441() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVShiPingCameraFragment.this.listPath.clear();
            FVShiPingCameraFragment.this.listPath.addAll(CameraPaths.getVideoPathFromSD(FVShiPingCameraFragment.this.getActivity()));
            Gson gson = new Gson();
            String json = String.valueOf(GsonPhotoModelUtils.getPhotoModelGson(FVShiPingCameraFragment.this.listPath));
            Log.i("KBein", "FVShiPingCameraFragment.run(): json -->" + json);
            FVShiPingCameraFragment.this.filePhotoModel = (FilePhotoModel) gson.fromJson(json, FilePhotoModel.class);
            FVShiPingCameraFragment.this.listFileModel.clear();
            FVShiPingCameraFragment.this.listFileModel.addAll(FVShiPingCameraFragment.this.filePhotoModel.getDate());
            FVShiPingCameraFragment.this.mUiHandler.sendEmptyMessage(7);
        }
    }

    private void upDateFiles() {
        showProgress(getString(2131296382));
        new Thread(new RunnableC08441()).start();
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        getResources().getConfiguration();
        if (i == 1) {
            initView();
            return;
        }
        int i2 = newConfig.orientation;
        getResources().getConfiguration();
        if (i2 == 2) {
            initViewHorizontal();
        }
    }

    private void initView() {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        this.mLinearLayoutManager = new LinearLayoutManager(getActivity(), 1, false);
        this.fragment_recycler_shiping.setLayoutManager(this.mLinearLayoutManager);
        this.adapterOut = new C08452(getActivity(), this.listFileModel, timeStamp);
        this.fragment_recycler_shiping.setAdapter(this.adapterOut);
        this.fragment_recycler_shiping.addOnScrollListener(new C08463());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$2 */
    class C08452 extends BaseRVAdapter {
        final /* synthetic */ String val$timeStamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08452(Context context, List list, String str) {
            super(context, list);
            this.val$timeStamp = str;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968817;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int pos) {
            int aaa = ((FVShiPingCameraFragment.this.phoneWidth - Util.dip2px(this.mContext, 300.0f)) - Util.dip2px(this.mContext, 4.0f)) - Util.dip2px(this.mContext, 37.0f);
            LinearLayout recycle_item_zhaopian_recycle = (LinearLayout) holder.getView(2131756282);
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) recycle_item_zhaopian_recycle.getLayoutParams();
            lps.width = (FVShiPingCameraFragment.this.phoneWidth - aaa) - Util.dip2px(this.mContext, 37.0f);
            recycle_item_zhaopian_recycle.setLayoutParams(lps);
            View recycler_item_zhaopian_view_top = holder.getView(2131756281);
            if (pos == 0) {
                recycler_item_zhaopian_view_top.setBackgroundColor(FVShiPingCameraFragment.this.getResources().getColor(2131624115));
            }
            TextView item_date_text_view = (TextView) holder.getView(2131756283);
            if (Util.isZh(FVShiPingCameraFragment.this.getActivity())) {
                if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                } else {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4) + "年" + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                }
            } else if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().length()));
            } else {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "," + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4));
            }
            RecyclerView recyclerView = (RecyclerView) holder.getView(2131756284);
            recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 10);
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
            FVShiPingCameraFragment.this.mOperand = 3;
            List<FilePhotoModel.DateBean.ContentBean> listaa = ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getContent();
            BaseRVAdapter adapterInt = new AnonymousClass1(this.mContext, listaa, listaa, pos);
            recyclerView.setAdapter(adapterInt);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$2$1, reason: invalid class name */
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
                if (FVShiPingCameraFragment.this.isListFileModelNotNull()) {
                    ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(FVShiPingCameraFragment.this.mListmodelPosition)).getContent().get(FVShiPingCameraFragment.this.mCurrentSelectPosition).setSelected(true);
                }
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    itemImage.setSelected(((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).isSelected());
                }
                FVShiPingCameraFragment.this.displayImageTarget(itemImage, path, FVShiPingCameraFragment.this.getTarget(itemImage, path, position));
                if (FVShiPingCameraFragment.this.listSelectPath.contains(((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath())) {
                    iv_file_item_pho_ll.setVisibility(0);
                    iv_file_item_pho_gou.setVisibility(0);
                } else {
                    iv_file_item_pho_ll.setVisibility(8);
                    iv_file_item_pho_gou.setVisibility(8);
                }
                itemImage.setOnClickListener(new ViewOnClickListenerC18601(position, iv_file_item_pho_ll, iv_file_item_pho_gou));
                iv_file_item_pho_ll.setOnClickListener(new AnonymousClass2(iv_file_item_pho_ll, iv_file_item_pho_gou, position));
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$2$1$1, reason: invalid class name and collision with other inner class name */
            class ViewOnClickListenerC18601 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ int val$position;

                ViewOnClickListenerC18601(int i, LinearLayout linearLayout, ImageView imageView) {
                    this.val$position = i;
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (FVShiPingCameraFragment.this.onSelect) {
                        List listItemPath = new ArrayList();
                        listItemPath.clear();
                        for (int s = 0; s < AnonymousClass1.this.val$listaa.size(); s++) {
                            listItemPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(s)).getPath());
                        }
                        int aaa = 0;
                        for (int s2 = 0; s2 < AnonymousClass1.this.val$pos; s2++) {
                            aaa += ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(s2)).getContent().size();
                        }
                        AnonymousClass1.this.mContext.getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
                        Intent intent = new Intent(AnonymousClass1.this.mContext, (Class<?>) PlayVideoActivity.class);
                        intent.putStringArrayListExtra("class_json", (ArrayList) FVShiPingCameraFragment.this.listItemPathLook);
                        intent.putExtra("class_posion", this.val$position + aaa);
                        AnonymousClass1.this.mContext.startActivity(intent);
                        return;
                    }
                    this.val$iv_file_item_pho_ll.setVisibility(0);
                    this.val$iv_file_item_pho_gou.setVisibility(0);
                    FVShiPingCameraFragment.this.listSelectPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath());
                    CameraUtils.setVideoSelectNums(FVShiPingCameraFragment.this.listSelectPath.size());
                    if (FVShiPingCameraFragment.this.listSelectPath.size() == 1) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA);
                    }
                }
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$2$1$2, reason: invalid class name */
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
                    Iterator<String> sListIterator = FVShiPingCameraFragment.this.listSelectPath.iterator();
                    while (sListIterator.hasNext()) {
                        String e = sListIterator.next();
                        if (e.equals(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath())) {
                            sListIterator.remove();
                        }
                    }
                    CameraUtils.setVideoSelectNums(FVShiPingCameraFragment.this.listSelectPath.size());
                    if (FVShiPingCameraFragment.this.listSelectPath.size() == 0) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$3 */
    class C08463 extends RecyclerView.OnScrollListener {
        C08463() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0 || newState == 1) {
                Log.i("KBein", "FVShiPingCameraFragment.onScrollStateChanged(): --->" + newState);
                Glide.with(FVShiPingCameraFragment.this.mContext).resumeRequests();
            } else {
                Log.i("KBein", "FVShiPingCameraFragment.onScrollStateChanged(): ===>" + newState);
                Glide.with(FVShiPingCameraFragment.this.mContext).pauseRequests();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isListFileModelNotNull() {
        if (this.listFileModel == null) {
            return false;
        }
        int listFileModelSize = this.listFileModel.size();
        if (this.mListmodelPosition >= listFileModelSize) {
            return false;
        }
        int filesSize = this.listFileModel.get(this.mListmodelPosition).getContent().size();
        if (this.mCurrentSelectPosition >= filesSize) {
            return false;
        }
        return true;
    }

    private void initViewHorizontal() {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        this.mLinearLayoutManager = new LinearLayoutManager(getActivity(), 1, false);
        this.fragment_recycler_shiping.setLayoutManager(this.mLinearLayoutManager);
        this.adapterOut = new C08474(getActivity(), this.listFileModel, timeStamp);
        this.fragment_recycler_shiping.setAdapter(this.adapterOut);
        this.fragment_recycler_shiping.addOnScrollListener(new C08485());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$4 */
    class C08474 extends BaseRVAdapter {
        final /* synthetic */ String val$timeStamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08474(Context context, List list, String str) {
            super(context, list);
            this.val$timeStamp = str;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968817;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int pos) {
            int aaa = ((FVShiPingCameraFragment.this.phoneHeight - Util.dip2px(this.mContext, FVShiPingCameraFragment.this.horizontalItemNum * 100)) - Util.dip2px(this.mContext, (FVShiPingCameraFragment.this.horizontalItemNum * 2) - 2)) - Util.dip2px(this.mContext, 37.0f);
            LinearLayout recycle_item_zhaopian_recycle = (LinearLayout) holder.getView(2131756282);
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) recycle_item_zhaopian_recycle.getLayoutParams();
            lps.width = (FVShiPingCameraFragment.this.phoneHeight - aaa) - Util.dip2px(this.mContext, 37.0f);
            recycle_item_zhaopian_recycle.setLayoutParams(lps);
            View recycler_item_zhaopian_view_top = holder.getView(2131756281);
            if (pos == 0) {
                recycler_item_zhaopian_view_top.setBackgroundColor(FVShiPingCameraFragment.this.getResources().getColor(2131624115));
            }
            TextView item_date_text_view = (TextView) holder.getView(2131756283);
            if (Util.isZh(this.mContext)) {
                if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                } else {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4) + "年" + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                }
            } else if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().length()));
            } else {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "," + ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4));
            }
            RecyclerView recyclerView = (RecyclerView) holder.getView(2131756284);
            recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 10);
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, FVShiPingCameraFragment.this.horizontalItemNum));
            FVShiPingCameraFragment.this.mOperand = FVShiPingCameraFragment.this.horizontalItemNum;
            List<FilePhotoModel.DateBean.ContentBean> listaa = ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(pos)).getContent();
            BaseRVAdapter adapterInt = new AnonymousClass1(this.mContext, listaa, listaa, pos);
            recyclerView.setAdapter(adapterInt);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$4$1, reason: invalid class name */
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
                if (FVShiPingCameraFragment.this.isListFileModelNotNull()) {
                    ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(FVShiPingCameraFragment.this.mListmodelPosition)).getContent().get(FVShiPingCameraFragment.this.mCurrentSelectPosition).setSelected(true);
                }
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    itemImage.setSelected(((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).isSelected());
                }
                FVShiPingCameraFragment.this.displayImageTarget(itemImage, path, FVShiPingCameraFragment.this.getTarget(itemImage, path, position));
                if (FVShiPingCameraFragment.this.listSelectPath.contains(((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath())) {
                    iv_file_item_pho_ll.setVisibility(0);
                    iv_file_item_pho_gou.setVisibility(0);
                } else {
                    iv_file_item_pho_ll.setVisibility(8);
                    iv_file_item_pho_gou.setVisibility(8);
                }
                itemImage.setOnClickListener(new ViewOnClickListenerC18611(position, iv_file_item_pho_ll, iv_file_item_pho_gou));
                iv_file_item_pho_ll.setOnClickListener(new AnonymousClass2(iv_file_item_pho_ll, iv_file_item_pho_gou, position));
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$4$1$1, reason: invalid class name and collision with other inner class name */
            class ViewOnClickListenerC18611 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ int val$position;

                ViewOnClickListenerC18611(int i, LinearLayout linearLayout, ImageView imageView) {
                    this.val$position = i;
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (FVShiPingCameraFragment.this.onSelect) {
                        List listItemPath = new ArrayList();
                        listItemPath.clear();
                        for (int s = 0; s < AnonymousClass1.this.val$listaa.size(); s++) {
                            listItemPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(s)).getPath());
                        }
                        int aaa = 0;
                        for (int s2 = 0; s2 < AnonymousClass1.this.val$pos; s2++) {
                            aaa += ((FilePhotoModel.DateBean) FVShiPingCameraFragment.this.listFileModel.get(s2)).getContent().size();
                        }
                        Intent intent = new Intent(AnonymousClass1.this.mContext, (Class<?>) PlayVideoActivity.class);
                        intent.putStringArrayListExtra("class_json", (ArrayList) FVShiPingCameraFragment.this.listItemPathLook);
                        intent.putExtra("class_posion", this.val$position + aaa);
                        AnonymousClass1.this.mContext.startActivity(intent);
                        return;
                    }
                    this.val$iv_file_item_pho_ll.setVisibility(0);
                    this.val$iv_file_item_pho_gou.setVisibility(0);
                    FVShiPingCameraFragment.this.listSelectPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath());
                    CameraUtils.setVideoSelectNums(FVShiPingCameraFragment.this.listSelectPath.size());
                    if (FVShiPingCameraFragment.this.listSelectPath.size() == 1) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA);
                    }
                }
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$4$1$2, reason: invalid class name */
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
                    Iterator<String> sListIterator = FVShiPingCameraFragment.this.listSelectPath.iterator();
                    while (sListIterator.hasNext()) {
                        String e = sListIterator.next();
                        if (e.equals(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath())) {
                            sListIterator.remove();
                        }
                    }
                    CameraUtils.setVideoSelectNums(FVShiPingCameraFragment.this.listSelectPath.size());
                    if (FVShiPingCameraFragment.this.listSelectPath.size() == 0) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$5 */
    class C08485 extends RecyclerView.OnScrollListener {
        C08485() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0 || newState == 1) {
                Glide.with(FVShiPingCameraFragment.this.mContext).resumeRequests();
            } else {
                Glide.with(FVShiPingCameraFragment.this.mContext).pauseRequests();
            }
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.filePhotoModel = null;
        DataChangeNotification.getInstance().removeObserver(this);
        EventBus.getDefault().unregister(this);
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        if (IssueKey.CAMERA_CHECK.equals(issue)) {
            Log.e("----------", "----------观察者启动了-----");
            return;
        }
        if (IssueKey.CAMERA_CHECK_OK.equals(issue)) {
            Log.e("---------------", "-----------onSelect = false------");
            this.onSelect = false;
            return;
        }
        if (IssueKey.CAMERA_CHECK_LOOK.equals(issue)) {
            Log.e("---------------", "-----------onSelect = true-------------");
            this.onSelectAll = false;
            this.onSelect = true;
            this.listSelectPath.clear();
            this.adapterOut.notifyDataSetChanged();
            CameraUtils.setVideoSelectNums(this.listSelectPath.size());
            DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE);
            return;
        }
        if (IssueKey.CAMERA_VIDEO_CHECK_ALL.equals(issue)) {
            this.onSelectAll = true;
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

    private void deleteData() {
        String basePath;
        if (this.listSelectPath.size() != 0) {
            Log.i("KBein", "FVShiPingCameraFragment.deleteData(): 删除 ");
            for (int a = 0; a < this.listSelectPath.size(); a++) {
                String parentPath = (String) SPUtils.get(getActivity(), "save_storage_sd_card_path", IntentKey.FILE_PATH);
                if (!parentPath.contains("-")) {
                    basePath = IntentKey.FILE_PATH;
                } else {
                    basePath = Util.getParentPath(getActivity());
                }
                File file = new File(basePath + this.listSelectPath.get(a).toString());
                if (file != null) {
                    file.delete();
                }
                Util.updataMediaStore(getActivity(), file);
            }
            this.listSelectPath.clear();
            CameraUtils.setVideoSelectNums(this.listSelectPath.size());
            Toast.makeText(getActivity(), 2131296678, 0).show();
            DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_END);
        }
        upDateFiles();
    }

    public void displayImageTarget(ImageView imageView, String url, BitmapImageViewTarget target) {
        Glide.get(imageView.getContext());
        Glide.with(imageView.getContext()).load(url).asBitmap().centerCrop().thumbnail(0.4f).diskCacheStrategy(DiskCacheStrategy.RESULT).into(target);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$6 */
    class C08496 extends BitmapImageViewTarget {
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08496(ImageView x0, String str) {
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
        return new C08496(imageView, url);
    }

    public void showProgress(String msg) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new LoadingView(getActivity());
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    protected void receiveEvent(Event event) {
        if (isListFileModelNotNull()) {
            switch (event.getCode()) {
                case 68:
                    updateSelectorUp();
                    break;
                case 69:
                    updateSelectorDown();
                    break;
                case 70:
                    updateSelectorLeft();
                    break;
                case 71:
                    updateSelectorRight();
                    break;
                case 81:
                    openVideo();
                    break;
            }
        }
    }

    private void openVideo() {
        List<FilePhotoModel.DateBean.ContentBean> listaa = this.listFileModel.get(this.mListmodelPosition).getContent();
        if (this.onSelect) {
            List listItemPath = new ArrayList();
            listItemPath.clear();
            for (int s = 0; s < listaa.size(); s++) {
                listItemPath.add(listaa.get(s).getPath());
            }
            int beforeCount = 0;
            for (int s2 = 0; s2 < this.mListmodelPosition; s2++) {
                beforeCount += this.listFileModel.get(s2).getContent().size();
            }
            getActivity().getSharedPreferences("user", 0).edit().putString("camera", "1").commit();
            Intent intent = new Intent(getActivity(), (Class<?>) PlayVideoActivity.class);
            intent.putStringArrayListExtra("class_json", (ArrayList) this.listItemPathLook);
            intent.putExtra("class_posion", this.mCurrentSelectPosition + beforeCount);
            getActivity().startActivity(intent);
        }
    }

    private void smoothScroll(int length) {
        this.fragment_recycler_shiping.smoothScrollBy(0, Util.dip2px(getActivity(), length));
    }

    private void updateSelectorUp() {
        boolean isFirstLine = this.mCurrentSelectPosition / this.mOperand == 0;
        if (!isFirstLine) {
            this.mCurrentSelectPosition -= this.mOperand;
            ViseLog.m1222e("ViltaX向上" + this.mCurrentSelectPosition);
            smoothScroll(-LENGTH_LINE);
            updateSelectList();
            return;
        }
        if (this.mListmodelPosition > 0) {
            int lastItemSize = this.listFileModel.get(this.mListmodelPosition - 1).getContent().size();
            int currentPosition = this.mCurrentSelectPosition + 1;
            if (this.mOperand == 3) {
                if (lastItemSize % this.mOperand == 0) {
                    this.mCurrentSelectPosition = lastItemSize - (this.mOperand - this.mCurrentSelectPosition);
                } else if (lastItemSize % this.mOperand == 2 && this.mCurrentSelectPosition == 0) {
                    this.mCurrentSelectPosition = lastItemSize - 2;
                } else {
                    this.mCurrentSelectPosition = lastItemSize - 1;
                }
            } else if (lastItemSize >= this.mOperand) {
                if (lastItemSize % this.mOperand == 0) {
                    this.mCurrentSelectPosition = (lastItemSize - this.mOperand) + this.mCurrentSelectPosition;
                } else if (lastItemSize % this.mOperand >= this.mCurrentSelectPosition) {
                    this.mCurrentSelectPosition = ((lastItemSize / this.mOperand) * this.mOperand) + this.mCurrentSelectPosition;
                } else {
                    this.mCurrentSelectPosition = lastItemSize - 1;
                }
            } else if (lastItemSize < currentPosition) {
                this.mCurrentSelectPosition = lastItemSize - 1;
            }
            ViseLog.m1222e("ViltaX选中上一天最后一张" + this.mCurrentSelectPosition);
            clearSelectStatus(this.listFileModel.get(this.mListmodelPosition).getContent());
            this.adapterOut.notifyItemChanged(this.mListmodelPosition);
            this.mListmodelPosition--;
            smoothScroll(-LENGTH_DAY);
            updateSelectList();
        }
    }

    private void updateSelectorDown() {
        int itemSize = this.listFileModel.get(this.mListmodelPosition).getContent().size();
        int daySize = this.listFileModel.size();
        boolean isLastLine = this.mCurrentSelectPosition / this.mOperand == (itemSize + (-1)) / this.mOperand;
        if (!isLastLine) {
            if (this.mCurrentSelectPosition + this.mOperand <= itemSize - 1) {
                this.mCurrentSelectPosition += this.mOperand;
                ViseLog.m1222e("ViltaX向下" + this.mCurrentSelectPosition);
                smoothScroll(LENGTH_LINE);
                updateSelectList();
                return;
            }
            if (this.mListmodelPosition < daySize - 1) {
                this.mCurrentSelectPosition = 0;
                clearSelectStatus(this.listFileModel.get(this.mListmodelPosition).getContent());
                this.adapterOut.notifyItemChanged(this.mListmodelPosition);
                this.mListmodelPosition++;
                ViseLog.m1222e("ViltaX选中下一天第一张" + this.mCurrentSelectPosition);
                smoothScroll(LENGTH_LINE + LENGTH_DAY);
                updateSelectList();
                return;
            }
            return;
        }
        ViseLog.m1222e("ViltaX--updateSelectorDown----isLastLine--" + isLastLine);
        if (this.mListmodelPosition < this.listFileModel.size() - 1) {
            int nextItemSize = this.listFileModel.get(this.mListmodelPosition + 1).getContent().size();
            int currentItemSize = this.listFileModel.get(this.mListmodelPosition).getContent().size();
            int currentPosition = this.mCurrentSelectPosition + 1;
            if (this.mOperand == 3) {
                if (nextItemSize >= 3) {
                    this.mCurrentSelectPosition %= this.mOperand;
                } else if (nextItemSize == 2) {
                    if (this.mCurrentSelectPosition % this.mOperand == 2) {
                        this.mCurrentSelectPosition = 0;
                    } else {
                        this.mCurrentSelectPosition %= this.mOperand;
                    }
                } else if (nextItemSize == 1) {
                    this.mCurrentSelectPosition = 0;
                }
            } else if (nextItemSize >= this.mOperand) {
                if (currentItemSize > this.mOperand) {
                    this.mCurrentSelectPosition %= this.mOperand;
                }
            } else if (currentItemSize <= this.mOperand) {
                if (currentPosition > nextItemSize) {
                    this.mCurrentSelectPosition = 0;
                }
            } else if (currentPosition % this.mOperand == 0) {
                if (currentPosition > nextItemSize) {
                    this.mCurrentSelectPosition = 0;
                }
            } else if (currentPosition % this.mOperand > nextItemSize) {
                this.mCurrentSelectPosition = 0;
            } else {
                this.mCurrentSelectPosition -= (currentPosition / this.mOperand) * this.mOperand;
            }
            clearSelectStatus(this.listFileModel.get(this.mListmodelPosition).getContent());
            this.adapterOut.notifyItemChanged(this.mListmodelPosition);
            this.mListmodelPosition++;
            ViseLog.m1222e("ViltaX选中下一天对应张" + this.mCurrentSelectPosition);
            smoothScroll(LENGTH_DAY);
            updateSelectList();
        }
    }

    private void updateSelectorLeft() {
        if (this.mListmodelPosition > 0 && this.mCurrentSelectPosition == 0) {
            clearSelectStatus(this.listFileModel.get(this.mListmodelPosition).getContent());
            this.adapterOut.notifyItemChanged(this.mListmodelPosition);
            this.mListmodelPosition--;
            this.mCurrentSelectPosition = this.listFileModel.get(this.mListmodelPosition).getContent().size() - 1;
            ViseLog.m1222e("ViltaX选中上一天最后一张" + this.mCurrentSelectPosition);
            updateSelectList();
            smoothScroll(-LENGTH_DAY);
            return;
        }
        if (this.mCurrentSelectPosition > 0) {
            this.mCurrentSelectPosition--;
            ViseLog.m1222e("ViltaX向左" + this.mCurrentSelectPosition);
            updateSelectList();
            if ((this.mCurrentSelectPosition + 1) % this.mOperand == 0) {
                smoothScroll(-LENGTH_LINE);
            }
        }
    }

    private void updateSelectorRight() {
        int listModelSize = this.listFileModel.size();
        int itemSize = this.listFileModel.get(this.mListmodelPosition).getContent().size();
        if (this.mListmodelPosition < listModelSize && this.mCurrentSelectPosition < itemSize) {
            if (itemSize == 1) {
                if (this.mListmodelPosition < listModelSize - 1) {
                    clearSelectStatus(this.listFileModel.get(this.mListmodelPosition).getContent());
                    this.adapterOut.notifyItemChanged(this.mListmodelPosition);
                    this.mListmodelPosition++;
                    this.mCurrentSelectPosition = 0;
                    smoothScroll(LENGTH_DAY);
                    ViseLog.m1222e("ViltaX--正常向右--有一张照片，选中下一天第一个");
                }
            } else if (this.mCurrentSelectPosition < itemSize - 1) {
                this.mCurrentSelectPosition++;
                if (this.mCurrentSelectPosition % this.mOperand == 0) {
                    smoothScroll(LENGTH_LINE);
                }
            } else if (this.mCurrentSelectPosition == itemSize - 1 && this.mListmodelPosition < listModelSize - 1) {
                clearSelectStatus(this.listFileModel.get(this.mListmodelPosition).getContent());
                this.adapterOut.notifyItemChanged(this.mListmodelPosition);
                this.mListmodelPosition++;
                this.mCurrentSelectPosition = 0;
                smoothScroll(LENGTH_DAY);
                ViseLog.m1222e("ViltaX--正常向右--有多张照片，已到当天末尾,选中下一天第一个");
            }
            updateSelectList();
        }
    }

    private void clearSelectStatus(List<FilePhotoModel.DateBean.ContentBean> contents) {
        if (contents != null) {
            for (FilePhotoModel.DateBean.ContentBean tempContent : contents) {
                tempContent.setSelected(false);
            }
        }
    }

    private void updateSelectList() {
        this.filePhotoModel.getDate().clear();
        clearSelectStatus(this.listFileModel.get(this.mListmodelPosition).getContent());
        this.listFileModel.get(this.mListmodelPosition).getContent().get(this.mCurrentSelectPosition).setSelected(true);
        this.listFileModel.addAll(this.filePhotoModel.getDate());
        this.adapterOut.notifyItemChanged(this.mListmodelPosition);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVShiPingCameraFragment$7 */
    class C08507 implements Handler.Callback {
        C08507() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            switch (msg.what) {
                case 7:
                    FVShiPingCameraFragment.this.refreshAdapter();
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
            this.fragment_file_shiping_none.setVisibility(8);
        } else {
            CameraUtils.setPhotoNums(this.listPath.size());
            CameraPaths.CameraFiratPath(null);
            this.fragment_recycler_shiping.setVisibility(8);
            this.fragment_file_shiping_none.setVisibility(0);
        }
        this.listItemPathLook.clear();
        for (int a = 0; a < this.filePhotoModel.getDate().size(); a++) {
            List<FilePhotoModel.DateBean.ContentBean> listaa = this.listFileModel.get(a).getContent();
            for (int s = 0; s < listaa.size(); s++) {
                this.listItemPathLook.add(listaa.get(s).getPath());
            }
        }
        this.adapterOut.notifyDataSetChanged();
        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_HAVE_OR_NONE);
        hideProgress();
    }
}
