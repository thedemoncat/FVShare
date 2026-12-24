package com.freevisiontech.fvmobile.fragment;

import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.provider.MediaStore;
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
import com.freevisiontech.fvmobile.activity.LookPhotoActivity;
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
public class FVZhaoPianCameraFragment extends Fragment implements OnDataChangeObserver {
    private static final int REFRESH_ADAPTER = 7;
    private BaseRVAdapter adapterInt;
    private BaseRVAdapter adapterOut;
    private FilePhotoModel filePhotoModel;

    @Bind({2131755769})
    LinearLayout file_paint_to_activity;

    @Bind({2131755775})
    RelativeLayout fragment_file_zhaopian_none;

    @Bind({2131755774})
    RecyclerView fragment_recycler_zhaopian;
    private int horizontalItemNum;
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
    private int mCurrentSelectPosition = 0;
    private int mListmodelPosition = 0;
    private int mOperand = 3;
    private boolean mIsFM210ButtonsEnable = true;
    private Handler mUiHandler = new Handler(new C08849());

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(2130968712, container, false);
        ButterKnife.bind(this, view);
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        this.mContext = getActivity();
        initData();
        init();
        return view;
    }

    private void initData() {
        this.listPath = new ArrayList();
        this.listFileModel = new ArrayList();
        this.listSelectPath = new ArrayList();
        this.listItemPathLook = new ArrayList();
        this.file_paint_to_activity.setVisibility(8);
        Configuration cf = getResources().getConfiguration();
        int ori = cf.orientation;
        if (ori == 2) {
            initViewHorizontal();
        } else if (ori == 1) {
            initView();
        }
    }

    private void init() {
        DataChangeNotification.getInstance().addObserver(IssueKey.CAMERA_CHECK, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.CAMERA_CHECK_OK, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.CAMERA_CHECK_LOOK, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.CAMERA_CHECK_ALL, this);
        DataChangeNotification.getInstance().addObserver(IssueKey.PHOTO_VIDEO_DEIETE, this);
        upDateFiles();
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
        this.horizontalItemNum = (this.phoneHeight - Util.dip2px(this.mContext, 37.0f)) / Util.dip2px(this.mContext, 102.0f);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$1 */
    class RunnableC08761 implements Runnable {
        RunnableC08761() {
        }

        @Override // java.lang.Runnable
        public void run() {
            FVZhaoPianCameraFragment.this.listPath.clear();
            FVZhaoPianCameraFragment.this.listPath.addAll(CameraPaths.getImagePathFromSD(FVZhaoPianCameraFragment.this.getActivity()));
            Gson gson = new Gson();
            String json = String.valueOf(GsonPhotoModelUtils.getPhotoModelGson(FVZhaoPianCameraFragment.this.listPath));
            Log.i("KBein", "FVZhaoPianCameraFragment.run(): json -->" + json);
            FVZhaoPianCameraFragment.this.filePhotoModel = (FilePhotoModel) gson.fromJson(json, FilePhotoModel.class);
            FVZhaoPianCameraFragment.this.listFileModel.clear();
            FVZhaoPianCameraFragment.this.listFileModel.addAll(FVZhaoPianCameraFragment.this.filePhotoModel.getDate());
            FVZhaoPianCameraFragment.this.mUiHandler.sendEmptyMessage(7);
        }
    }

    private void upDateFiles() {
        showProgress(getString(2131296382));
        new Thread(new RunnableC08761()).start();
    }

    @Override // android.support.v4.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        super.onConfigurationChanged(newConfig);
        int i = newConfig.orientation;
        this.mContext.getResources().getConfiguration();
        if (i == 1) {
            initView();
            return;
        }
        int i2 = newConfig.orientation;
        this.mContext.getResources().getConfiguration();
        if (i2 == 2) {
            initViewHorizontal();
        }
    }

    private void initView() {
        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        this.mLinearLayoutManager = new LinearLayoutManager(this.mContext, 1, false);
        this.fragment_recycler_zhaopian.setLayoutManager(this.mLinearLayoutManager);
        this.adapterOut = new C08772(this.mContext, this.listFileModel, timeStamp);
        this.fragment_recycler_zhaopian.setAdapter(this.adapterOut);
        this.fragment_recycler_zhaopian.addOnScrollListener(new C08783());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$2 */
    class C08772 extends BaseRVAdapter {
        final /* synthetic */ String val$timeStamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08772(Context context, List list, String str) {
            super(context, list);
            this.val$timeStamp = str;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968817;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int pos) {
            int aaa = ((FVZhaoPianCameraFragment.this.phoneWidth - Util.dip2px(this.mContext, 300.0f)) - Util.dip2px(this.mContext, 4.0f)) - Util.dip2px(this.mContext, 37.0f);
            LinearLayout recycle_item_zhaopian_recycle = (LinearLayout) holder.getView(2131756282);
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) recycle_item_zhaopian_recycle.getLayoutParams();
            lps.width = (FVZhaoPianCameraFragment.this.phoneWidth - aaa) - Util.dip2px(this.mContext, 37.0f);
            recycle_item_zhaopian_recycle.setLayoutParams(lps);
            View recycler_item_zhaopian_view_top = holder.getView(2131756281);
            if (pos == 0) {
                recycler_item_zhaopian_view_top.setBackgroundColor(FVZhaoPianCameraFragment.this.getResources().getColor(2131624115));
            }
            TextView item_date_text_view = (TextView) holder.getView(2131756283);
            if (Util.isZh(this.mContext)) {
                if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                } else {
                    item_date_text_view.setText(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4) + "年" + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                }
            } else if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().length()));
            } else {
                item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "," + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4));
            }
            RecyclerView recyclerView = (RecyclerView) holder.getView(2131756284);
            recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 10);
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, 3));
            FVZhaoPianCameraFragment.this.mOperand = 3;
            List<FilePhotoModel.DateBean.ContentBean> listaa = ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getContent();
            List listItemPath = new ArrayList();
            listItemPath.clear();
            for (int s = 0; s < listaa.size(); s++) {
                listItemPath.add(listaa.get(s).getPath());
            }
            FVZhaoPianCameraFragment.this.adapterInt = new AnonymousClass1(this.mContext, listaa, listaa, pos);
            recyclerView.setAdapter(FVZhaoPianCameraFragment.this.adapterInt);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$2$1, reason: invalid class name */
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
                item_image_yuanpian.setText(FVZhaoPianCameraFragment.this.getString(2131296353));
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
                if (FVZhaoPianCameraFragment.this.isListFileModelNotNull()) {
                    ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(FVZhaoPianCameraFragment.this.mListmodelPosition)).getContent().get(FVZhaoPianCameraFragment.this.mCurrentSelectPosition).setSelected(true);
                }
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    itemImage.setSelected(((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).isSelected());
                }
                FVZhaoPianCameraFragment.this.displayImageTarget(itemImage, path, FVZhaoPianCameraFragment.this.getTarget(itemImage, path, position));
                if (FVZhaoPianCameraFragment.this.listSelectPath.contains(((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath())) {
                    iv_file_item_pho_ll.setVisibility(0);
                    iv_file_item_pho_gou.setVisibility(0);
                } else {
                    iv_file_item_pho_ll.setVisibility(8);
                    iv_file_item_pho_gou.setVisibility(8);
                }
                itemImage.setOnClickListener(new ViewOnClickListenerC18641(position, iv_file_item_pho_ll, iv_file_item_pho_gou));
                iv_file_item_pho_ll.setOnClickListener(new AnonymousClass2(iv_file_item_pho_ll, iv_file_item_pho_gou, position));
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$2$1$1, reason: invalid class name and collision with other inner class name */
            class ViewOnClickListenerC18641 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ int val$position;

                ViewOnClickListenerC18641(int i, LinearLayout linearLayout, ImageView imageView) {
                    this.val$position = i;
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (FVZhaoPianCameraFragment.this.onSelect) {
                        List listItemPath = new ArrayList();
                        listItemPath.clear();
                        for (int s = 0; s < AnonymousClass1.this.val$listaa.size(); s++) {
                            listItemPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(s)).getPath());
                        }
                        int aaa = 0;
                        for (int s2 = 0; s2 < AnonymousClass1.this.val$pos; s2++) {
                            aaa += ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(s2)).getContent().size();
                        }
                        AnonymousClass1.this.mContext.getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
                        Intent intent = new Intent(AnonymousClass1.this.mContext, (Class<?>) LookPhotoActivity.class);
                        intent.putStringArrayListExtra("class_json", (ArrayList) FVZhaoPianCameraFragment.this.listItemPathLook);
                        intent.putExtra("class_posion", this.val$position + aaa);
                        AnonymousClass1.this.mContext.startActivity(intent);
                        return;
                    }
                    this.val$iv_file_item_pho_ll.setVisibility(0);
                    this.val$iv_file_item_pho_gou.setVisibility(0);
                    FVZhaoPianCameraFragment.this.listSelectPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath());
                    CameraUtils.setPhotoSelectNums(FVZhaoPianCameraFragment.this.listSelectPath.size());
                    if (FVZhaoPianCameraFragment.this.listSelectPath.size() == 1) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA);
                    }
                }
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$2$1$2, reason: invalid class name */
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
                    Iterator<String> sListIterator = FVZhaoPianCameraFragment.this.listSelectPath.iterator();
                    while (sListIterator.hasNext()) {
                        String e = sListIterator.next();
                        if (e.equals(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath())) {
                            sListIterator.remove();
                        }
                    }
                    CameraUtils.setPhotoSelectNums(FVZhaoPianCameraFragment.this.listSelectPath.size());
                    if (FVZhaoPianCameraFragment.this.listSelectPath.size() == 0) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$3 */
    class C08783 extends RecyclerView.OnScrollListener {
        C08783() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0 || newState == 1) {
                Glide.with(FVZhaoPianCameraFragment.this.mContext).resumeRequests();
            } else {
                Glide.with(FVZhaoPianCameraFragment.this.mContext).pauseRequests();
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
        this.mLinearLayoutManager = new LinearLayoutManager(this.mContext, 1, false);
        this.fragment_recycler_zhaopian.setLayoutManager(this.mLinearLayoutManager);
        this.adapterOut = new C08794(this.mContext, this.listFileModel, timeStamp);
        this.fragment_recycler_zhaopian.setAdapter(this.adapterOut);
        this.fragment_recycler_zhaopian.addOnScrollListener(new C08805());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$4 */
    class C08794 extends BaseRVAdapter {
        final /* synthetic */ String val$timeStamp;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08794(Context context, List list, String str) {
            super(context, list);
            this.val$timeStamp = str;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968817;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int pos) {
            int aaa = ((FVZhaoPianCameraFragment.this.phoneHeight - Util.dip2px(this.mContext, FVZhaoPianCameraFragment.this.horizontalItemNum * 100)) - Util.dip2px(this.mContext, (FVZhaoPianCameraFragment.this.horizontalItemNum * 2) - 2)) - Util.dip2px(this.mContext, 37.0f);
            LinearLayout recycle_item_zhaopian_recycle = (LinearLayout) holder.getView(2131756282);
            LinearLayout.LayoutParams lps = (LinearLayout.LayoutParams) recycle_item_zhaopian_recycle.getLayoutParams();
            lps.width = (FVZhaoPianCameraFragment.this.phoneHeight - aaa) - Util.dip2px(this.mContext, 37.0f);
            recycle_item_zhaopian_recycle.setLayoutParams(lps);
            View recycler_item_zhaopian_view_top = holder.getView(2131756281);
            if (pos == 0) {
                recycler_item_zhaopian_view_top.setBackgroundColor(FVZhaoPianCameraFragment.this.getResources().getColor(2131624115));
            }
            TextView item_date_text_view = (TextView) holder.getView(2131756283);
            if (Util.isZh(this.mContext)) {
                if (FVZhaoPianCameraFragment.this.listFileModel.size() != 0) {
                    if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                        item_date_text_view.setText(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                    } else {
                        item_date_text_view.setText(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4) + "年" + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6) + "月" + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "日");
                    }
                }
            } else if (FVZhaoPianCameraFragment.this.listFileModel.size() != 0) {
                if (this.val$timeStamp.substring(0, 4).equals(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4))) {
                    item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().length()));
                } else {
                    item_date_text_view.setText(Util.zhToEnglishMonth(Integer.valueOf(((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(4, 6)).intValue(), this.mContext) + " " + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(6, ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().length()) + "," + ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getTime().substring(0, 4));
                }
            }
            RecyclerView recyclerView = (RecyclerView) holder.getView(2131756284);
            recyclerView.getRecycledViewPool().setMaxRecycledViews(0, 10);
            recyclerView.setLayoutManager(new GridLayoutManager(this.mContext, FVZhaoPianCameraFragment.this.horizontalItemNum));
            FVZhaoPianCameraFragment.this.mOperand = FVZhaoPianCameraFragment.this.horizontalItemNum;
            List<FilePhotoModel.DateBean.ContentBean> listaa = ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(pos)).getContent();
            List listItemPath = new ArrayList();
            listItemPath.clear();
            for (int s = 0; s < listaa.size(); s++) {
                listItemPath.add(listaa.get(s).getPath());
            }
            FVZhaoPianCameraFragment.this.adapterInt = new AnonymousClass1(this.mContext, listaa, listaa, pos);
            recyclerView.setAdapter(FVZhaoPianCameraFragment.this.adapterInt);
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$4$1, reason: invalid class name */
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
                item_image_yuanpian.setText(FVZhaoPianCameraFragment.this.getString(2131296353));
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
                if (FVZhaoPianCameraFragment.this.isListFileModelNotNull()) {
                    ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(FVZhaoPianCameraFragment.this.mListmodelPosition)).getContent().get(FVZhaoPianCameraFragment.this.mCurrentSelectPosition).setSelected(true);
                }
                if (CameraUtils.getCurrentPageIndex() == 2) {
                    itemImage.setSelected(((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).isSelected());
                }
                FVZhaoPianCameraFragment.this.displayImageTarget(itemImage, path, FVZhaoPianCameraFragment.this.getTarget(itemImage, path, position));
                if (FVZhaoPianCameraFragment.this.listSelectPath.contains(((FilePhotoModel.DateBean.ContentBean) this.val$listaa.get(position)).getPath())) {
                    iv_file_item_pho_ll.setVisibility(0);
                    iv_file_item_pho_gou.setVisibility(0);
                } else {
                    iv_file_item_pho_ll.setVisibility(8);
                    iv_file_item_pho_gou.setVisibility(8);
                }
                itemImage.setOnClickListener(new ViewOnClickListenerC18651(position, iv_file_item_pho_ll, iv_file_item_pho_gou));
                iv_file_item_pho_ll.setOnClickListener(new AnonymousClass2(iv_file_item_pho_ll, iv_file_item_pho_gou, position));
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$4$1$1, reason: invalid class name and collision with other inner class name */
            class ViewOnClickListenerC18651 implements View.OnClickListener {
                final /* synthetic */ ImageView val$iv_file_item_pho_gou;
                final /* synthetic */ LinearLayout val$iv_file_item_pho_ll;
                final /* synthetic */ int val$position;

                ViewOnClickListenerC18651(int i, LinearLayout linearLayout, ImageView imageView) {
                    this.val$position = i;
                    this.val$iv_file_item_pho_ll = linearLayout;
                    this.val$iv_file_item_pho_gou = imageView;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    if (FVZhaoPianCameraFragment.this.onSelect) {
                        List listItemPath = new ArrayList();
                        listItemPath.clear();
                        for (int s = 0; s < AnonymousClass1.this.val$listaa.size(); s++) {
                            listItemPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(s)).getPath());
                        }
                        int aaa = 0;
                        for (int s2 = 0; s2 < AnonymousClass1.this.val$pos; s2++) {
                            aaa += ((FilePhotoModel.DateBean) FVZhaoPianCameraFragment.this.listFileModel.get(s2)).getContent().size();
                        }
                        AnonymousClass1.this.mContext.getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
                        Intent intent = new Intent(AnonymousClass1.this.mContext, (Class<?>) LookPhotoActivity.class);
                        intent.putStringArrayListExtra("class_json", (ArrayList) FVZhaoPianCameraFragment.this.listItemPathLook);
                        intent.putExtra("class_posion", this.val$position + aaa);
                        AnonymousClass1.this.mContext.startActivity(intent);
                        return;
                    }
                    this.val$iv_file_item_pho_ll.setVisibility(0);
                    this.val$iv_file_item_pho_gou.setVisibility(0);
                    FVZhaoPianCameraFragment.this.listSelectPath.add(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath());
                    Log.e("----------", "----------  listSelectPath  Size  333 ---" + FVZhaoPianCameraFragment.this.listSelectPath.size());
                    CameraUtils.setPhotoSelectNums(FVZhaoPianCameraFragment.this.listSelectPath.size());
                    if (FVZhaoPianCameraFragment.this.listSelectPath.size() == 1) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA);
                    }
                }
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$4$1$2, reason: invalid class name */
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
                    Iterator<String> sListIterator = FVZhaoPianCameraFragment.this.listSelectPath.iterator();
                    while (sListIterator.hasNext()) {
                        String e = sListIterator.next();
                        if (e.equals(((FilePhotoModel.DateBean.ContentBean) AnonymousClass1.this.val$listaa.get(this.val$position)).getPath())) {
                            sListIterator.remove();
                        }
                    }
                    CameraUtils.setPhotoSelectNums(FVZhaoPianCameraFragment.this.listSelectPath.size());
                    if (FVZhaoPianCameraFragment.this.listSelectPath.size() == 0) {
                        DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE);
                    }
                    Log.e("----------", "----------  listSelectPath  Size  000 ---" + FVZhaoPianCameraFragment.this.listSelectPath.size());
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$5 */
    class C08805 extends RecyclerView.OnScrollListener {
        C08805() {
        }

        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            if (newState == 0 || newState == 1) {
                Log.i("KBein", "FVZhaoPianCameraFragment.onScrollStateChanged(): --->" + newState);
                Glide.with(FVZhaoPianCameraFragment.this.mContext).resumeRequests();
            } else {
                Log.i("KBein", "FVZhaoPianCameraFragment.onScrollStateChanged(): ===>" + newState);
                Glide.with(FVZhaoPianCameraFragment.this.mContext).pauseRequests();
            }
        }
    }

    @Override // me.iwf.photopicker.widget.control.OnDataChangeObserver
    public void onDataChanged(IssueKey issue, Object o) {
        if (!IssueKey.CAMERA_CHECK.equals(issue)) {
            if (IssueKey.CAMERA_CHECK_OK.equals(issue)) {
                this.onSelect = false;
                return;
            }
            if (IssueKey.CAMERA_CHECK_LOOK.equals(issue)) {
                this.onSelectAll = false;
                this.onSelect = true;
                this.listSelectPath.clear();
                this.adapterOut.notifyDataSetChanged();
                CameraUtils.setPhotoSelectNums(this.listSelectPath.size());
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_CHECK_HAVA_NONE);
                return;
            }
            if (IssueKey.CAMERA_CHECK_ALL.equals(issue)) {
                this.onSelectAll = true;
                this.onSelect = false;
                this.listSelectPath.clear();
                this.listSelectPath.addAll(this.listPath);
                this.adapterOut.notifyDataSetChanged();
                CameraUtils.setPhotoSelectNums(this.listSelectPath.size());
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
        Log.i("KBein", "FVZhaoPianCameraFragment.onDataChanged():--收到的删除消息--" + Thread.currentThread().getName());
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
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                ContentResolver mContentResolver = this.mContext.getContentResolver();
                String filePath = basePath + this.listSelectPath.get(a).toString();
                String where = "_data='" + filePath + "'";
                mContentResolver.delete(uri, where, null);
            }
            this.listSelectPath.clear();
            CameraUtils.setPhotoSelectNums(this.listSelectPath.size());
            Toast.makeText(this.mContext, 2131296678, 0).show();
            DataChangeNotification.getInstance().notifyDataChanged(IssueKey.VIDEO_PHOTO_CAMERA_DELETE_END);
        }
        upDateFiles();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.filePhotoModel = null;
        DataChangeNotification.getInstance().removeObserver(this);
        EventBus.getDefault().unregister(this);
    }

    public void displayImageTarget(ImageView imageView, String url, BitmapImageViewTarget target) {
        Glide.get(imageView.getContext());
        Glide.with(imageView.getContext()).load(url).asBitmap().centerCrop().thumbnail(0.4f).diskCacheStrategy(DiskCacheStrategy.RESULT).into(target);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$6 */
    class C08816 extends BitmapImageViewTarget {
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08816(ImageView x0, String str) {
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
        return new C08816(imageView, url);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$7 */
    class RunnableC08827 implements Runnable {
        final /* synthetic */ String val$msg;

        RunnableC08827(String str) {
            this.val$msg = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVZhaoPianCameraFragment.this.mProgressDialog == null && FVZhaoPianCameraFragment.this.mContext != null) {
                FVZhaoPianCameraFragment.this.mProgressDialog = new LoadingView(FVZhaoPianCameraFragment.this.getActivity().getWindow().getContext());
                FVZhaoPianCameraFragment.this.mProgressDialog.setCancelable(true);
                FVZhaoPianCameraFragment.this.mProgressDialog.setCanceledOnTouchOutside(false);
            }
            FVZhaoPianCameraFragment.this.mProgressDialog.setMessage(this.val$msg);
            FVZhaoPianCameraFragment.this.mProgressDialog.show();
        }
    }

    public void showProgress(String msg) {
        getActivity().runOnUiThread(new RunnableC08827(msg));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$8 */
    class RunnableC08838 implements Runnable {
        RunnableC08838() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FVZhaoPianCameraFragment.this.mProgressDialog != null) {
                FVZhaoPianCameraFragment.this.mProgressDialog.dismiss();
            }
        }
    }

    public void hideProgress() {
        getActivity().runOnUiThread(new RunnableC08838());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(Event event) {
        if (event != null && this.mIsFM210ButtonsEnable) {
            receiveEvent(event);
        }
    }

    protected void receiveEvent(Event event) {
        if (isListFileModelNotNull()) {
            switch (event.getCode()) {
                case 64:
                    updateSelectorUp();
                    break;
                case 65:
                    updateSelectorDown();
                    break;
                case 66:
                    updateSelectorLeft();
                    break;
                case 67:
                    updateSelectorRight();
                    break;
                case 80:
                    openImage();
                    break;
            }
        }
    }

    private void openImage() {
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
            this.mContext.getSharedPreferences("user", 0).edit().putString("camera", "0").commit();
            Intent intent = new Intent(this.mContext, (Class<?>) LookPhotoActivity.class);
            intent.putStringArrayListExtra("class_json", (ArrayList) this.listItemPathLook);
            intent.putExtra("class_posion", this.mCurrentSelectPosition + beforeCount);
            this.mContext.startActivity(intent);
        }
    }

    private void smoothScroll(int length) {
        this.fragment_recycler_zhaopian.smoothScrollBy(0, Util.dip2px(this.mContext, length));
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

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.fragment.FVZhaoPianCameraFragment$9 */
    class C08849 implements Handler.Callback {
        C08849() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            switch (msg.what) {
                case 7:
                    Log.i("KBein", "FVZhaoPianCameraFragment.handleMessage():--刷新Adapter--");
                    FVZhaoPianCameraFragment.this.refreshAdapter();
                    break;
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAdapter() {
        Log.i("KBein", "FVZhaoPianCameraFragment.refreshAdapter():--listPath--");
        if (this.listPath.size() > 0) {
            CameraUtils.setPhotoNums(this.listPath.size());
            CameraPaths.CameraFiratPath(this.filePhotoModel.getDate().get(0).getContent().get(0).getPath());
            this.fragment_recycler_zhaopian.setVisibility(0);
            this.fragment_file_zhaopian_none.setVisibility(8);
        } else {
            CameraUtils.setPhotoNums(this.listPath.size());
            CameraPaths.CameraFiratPath(null);
            this.fragment_recycler_zhaopian.setVisibility(8);
            this.fragment_file_zhaopian_none.setVisibility(0);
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
