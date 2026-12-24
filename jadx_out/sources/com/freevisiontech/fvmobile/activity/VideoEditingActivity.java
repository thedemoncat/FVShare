package com.freevisiontech.fvmobile.activity;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.Nullable;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.MediaController;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.freevisiontech.fvmobile.C0524R;
import com.freevisiontech.fvmobile.base.BaseRVAdapter;
import com.freevisiontech.fvmobile.base.BaseViewHolder;
import com.freevisiontech.fvmobile.bean.VideoEditingBean;
import com.freevisiontech.fvmobile.bean.VideoEditingRangSeekBar;
import com.freevisiontech.fvmobile.utility.BackgroundMusic;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.LocalResourceManager;
import com.freevisiontech.fvmobile.widget.FVKcfFreeStyleDialog;
import com.freevisiontech.fvmobile.widget.RangeSeekBar;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import com.freevisiontech.mediaproclib.Mp4ParseUtil;
import com.freevisiontech.mediaproclib.VideoClip;
import com.vise.log.ViseLog;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes33.dex */
public class VideoEditingActivity extends Activity implements View.OnClickListener {

    @Bind({2131755526})
    ImageView act_edit_video_button_lvjing_dismiss;

    @Bind({2131756221})
    ImageView act_edit_video_button_music_dismiss;

    @Bind({2131755518})
    TextView act_video_editing_all_time;

    @Bind({2131755523})
    ImageView act_video_editing_bofang;

    @Bind({2131755535})
    LinearLayout act_video_editing_layout_buttom;

    @Bind({2131755524})
    ImageView act_video_editing_lvjing;

    @Bind({2131755525})
    LinearLayout act_video_editing_lvjing_mokuai;

    @Bind({2131755521})
    ImageView act_video_editing_music;

    @Bind({2131756223})
    RecyclerView act_video_editing_music_check_recycler;

    @Bind({2131756220})
    LinearLayout act_video_editing_music_mokuai;

    @Bind({2131756222})
    TextView act_video_editing_music_name;

    @Bind({2131755517})
    TextView act_video_editing_one_time;

    @Bind({2131755537})
    RecyclerView act_video_editing_recycler;

    @Bind({2131755536})
    LinearLayout act_video_editing_recycler_buttom;

    @Bind({2131755520})
    RecyclerView act_video_editing_seekbar_recycle;

    @Bind({2131755538})
    ImageView act_video_editing_tianjia;

    @Bind({2131755522})
    ImageView act_video_editing_zhanting;
    private Activity activity;
    private BaseRVAdapter adapter;
    private BaseRVAdapter adapterMusic;
    private String basePath;
    private boolean checkMusic;

    @Bind({2131755519})
    SeekBar edit_edit_view_seekbar;

    @Bind({2131756231})
    SeekBar edit_video_music_volume_seekbar;

    @Bind({2131756232})
    TextView edit_video_music_volume_value;
    private FVKcfFreeStyleDialog fVKcfFreeStyleDialog;

    @Bind({2131756214})
    ImageView img_video_editing_back;
    private List<ImageView> mClcikImgList;
    private MediaController mController;
    private PopWindowOnClick mPopWindowOnClick;
    private AlertDialog mProgressDialog;
    private List musicRecommend;
    private List musicRecommendName;
    private String pathMusic;
    private PopupWindow popupWindow;
    private long progressSeekTime;

    @Bind({2131756226})
    RadioButton rb_classic;

    @Bind({2131756229})
    RadioButton rb_hip_hop;

    @Bind({2131756227})
    RadioButton rb_jazz;

    @Bind({2131756228})
    RadioButton rb_popular;

    @Bind({2131756225})
    RadioButton rb_recommend;

    @Bind({2131756230})
    RadioButton rb_rock;
    private int recycleViewWidth;

    @Bind({2131756224})
    RadioGroup rg_bgm_types;
    private List seekBarItemList;
    private long startVideoTime;

    @Bind({2131756216})
    TextView tv_video_editing_all_baocun;

    @Bind({2131756217})
    TextView tv_video_editing_right_share;
    private List videoHeBingList;
    private List videoList;
    private List<String> videoPaths;
    private List<String> videoSaveList;
    private VideoThreed videoThreed;
    private List videoTimeBiLi;
    private List videoTimeList;
    private int videoTimePosition;
    private int videoTimePosition2;

    @Bind({2131755516})
    VideoView vv_video;
    private final int PHOTOPATHSRESULT = 20;
    int pos = 1000;
    private int videoPosition = 0;
    private long allVideoTime = 0;
    private long progressTime = 0;
    private boolean touchSeekBar = false;
    private Boolean startVideoThread = true;
    private HashMap<String, ArrayList> bgms = new HashMap<>();
    private ArrayList<String> curBGMs = new ArrayList<>();
    private ArrayList<String> bgmTypes = new ArrayList<>();
    private int curBgmTypeIndex = 0;
    private String playingBgmName = "";
    private int playingBgmPosistion = 0;
    private float musicVideoVolume = 0.5f;
    private String musicForbid = "";
    private final int PROGRESS_CHANGED = 10;
    Handler myHandler = new HandlerC06769();
    Handler handler = new HandlerC066811();

    public static Intent createIntent(Context context, List<String> listVideo) {
        Intent intent = new Intent(context, (Class<?>) VideoEditingActivity.class);
        intent.putStringArrayListExtra("videos_path", (ArrayList) listVideo);
        return intent;
    }

    private void parseIntent() {
        Intent intent = getIntent();
        this.videoPaths = intent.getStringArrayListExtra("videos_path");
    }

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968663);
        ButterKnife.bind(this);
        this.activity = this;
        initBasePath();
        parseIntent();
        initBgmTypes();
        initBgms();
        setCurBgms(this.curBgmTypeIndex);
        this.videoList = new ArrayList();
        this.videoList.addAll(this.videoPaths);
        this.seekBarItemList = new ArrayList();
        for (int w = 0; w < this.videoPaths.size(); w++) {
            this.seekBarItemList.add(w + ":min=0max=1");
        }
        this.videoSaveList = new ArrayList();
        this.videoHeBingList = new ArrayList();
        initView();
        this.mController = new MediaController(this);
        playEditingVideoFirst(this.videoPosition, 0);
        initRecycler();
        BackgroundMusic.getInstance(this.activity).setBackgroundVolume(0.5f);
        this.videoTimeBiLi = new ArrayList();
        ViewTreeObserver vto2 = this.act_video_editing_seekbar_recycle.getViewTreeObserver();
        vto2.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC06661());
        setSeekBar();
        setVideoEditingMusicRecycle();
        setMusicVideoSeekBar();
        this.videoThreed = new VideoThreed();
        this.videoThreed.start();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$1 */
    class ViewTreeObserverOnGlobalLayoutListenerC06661 implements ViewTreeObserver.OnGlobalLayoutListener {
        ViewTreeObserverOnGlobalLayoutListenerC06661() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            VideoEditingActivity.this.act_video_editing_seekbar_recycle.getViewTreeObserver().removeGlobalOnLayoutListener(this);
            VideoEditingActivity.this.recycleViewWidth = VideoEditingActivity.this.act_video_editing_seekbar_recycle.getWidth();
            for (int x = 0; x < VideoEditingActivity.this.videoTimeList.size(); x++) {
                long videoOneTime = Long.parseLong(VideoEditingActivity.this.videoTimeList.get(x).toString());
                Double videoOneTimeNums = Double.valueOf(videoOneTime / VideoEditingActivity.this.allVideoTime);
                VideoEditingActivity.this.videoTimeBiLi.add(videoOneTimeNums);
            }
            VideoEditingActivity.this.initSeekBarRecycler();
        }
    }

    private void initBasePath() {
        String parentPath = (String) SPUtils.get(this.activity, "save_storage_sd_card_path", IntentKey.FILE_PATH);
        if (!parentPath.contains("-")) {
            this.basePath = Util.getParentPath(this.activity);
        } else {
            this.basePath = IntentKey.FILE_PATH;
        }
    }

    private void initBgms() {
        ArrayList<String> recommend = new ArrayList<>();
        recommend.add(null);
        recommend.add("cold_sober.m4a");
        recommend.add("gymnopedie_no3.m4a");
        recommend.add("happy_alley.m4a");
        recommend.add("pyro_flow.m4a");
        recommend.add("tech_live.m4a");
        this.bgms.put("recommend", recommend);
        ArrayList<String> classic = new ArrayList<>();
        classic.add(null);
        classic.add("amazing_grace2011.m4a");
        classic.add("gymnopedie_no3.m4a");
        classic.add("ranzdes_vaches.m4a");
        classic.add("relent.m4a");
        classic.add("sunshine_a.m4a");
        this.bgms.put("classic", classic);
        ArrayList<String> jazz = new ArrayList<>();
        jazz.add(null);
        jazz.add("bumminon_tremelo.m4a");
        jazz.add("cold_sober.m4a");
        jazz.add("sunday_dub.m4a");
        jazz.add("zazie.m4a");
        this.bgms.put("jazz", jazz);
        ArrayList<String> popular = new ArrayList<>();
        popular.add(null);
        popular.add("basic_implosion.m4a");
        popular.add("cheery_monday.m4a");
        popular.add("clear_air.m4a");
        popular.add("happy_alley.m4a");
        popular.add("industrious_ferret.m4a");
        popular.add("life_of_riley.m4a");
        popular.add("somewhere_sunny.m4a");
        this.bgms.put("popular", popular);
        ArrayList<String> hip_hop = new ArrayList<>();
        hip_hop.add(null);
        hip_hop.add("gutsand_bourbon.m4a");
        hip_hop.add("tech_live.m4a");
        this.bgms.put("hip_hop", hip_hop);
        ArrayList<String> rock = new ArrayList<>();
        rock.add(null);
        rock.add("broken_reality.m4a");
        rock.add("exhilarate.m4a");
        rock.add("happy_bee.m4a");
        rock.add("i_feel_you.m4a");
        rock.add("motherlode.m4a");
        rock.add("pyro_flow.m4a");
        rock.add("ready_aim_fire.m4a");
        this.bgms.put("rock", rock);
    }

    private void initBgmTypes() {
        this.bgmTypes.add("recommend");
        this.bgmTypes.add("classic");
        this.bgmTypes.add("jazz");
        this.bgmTypes.add("popular");
        this.bgmTypes.add("hip_hop");
        this.bgmTypes.add("rock");
    }

    private void setCurBgms(int index) {
        this.curBgmTypeIndex = index;
        String curBgmType = this.bgmTypes.get(this.curBgmTypeIndex);
        this.curBGMs.clear();
        ArrayList selectedBgms = this.bgms.get(curBgmType);
        ViseLog.m1222e("curBGMs selectedBgms: " + selectedBgms);
        this.curBGMs.addAll(selectedBgms);
        ViseLog.m1222e("curBGMs: " + this.curBGMs);
    }

    private String createBgmPlayPath(String bgmName) {
        return "";
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$2 */
    class C06692 implements SeekBar.OnSeekBarChangeListener {
        private int sss;

        C06692() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            VideoEditingActivity.this.edit_video_music_volume_seekbar.setProgress(progress);
            VideoEditingActivity.this.edit_video_music_volume_value.setText(progress + "%");
            float volume = progress / 100.0f;
            BackgroundMusic.getInstance(VideoEditingActivity.this.activity).setBackgroundVolume(volume);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    private void setMusicVideoSeekBar() {
        this.edit_video_music_volume_seekbar.setMax(100);
        this.edit_video_music_volume_seekbar.setOnSeekBarChangeListener(new C06692());
    }

    private void setVideoEditingMusicRecycle() {
        this.act_video_editing_music_check_recycler.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
        this.adapterMusic = new C06703(this.activity, this.curBGMs);
        this.act_video_editing_music_check_recycler.setAdapter(this.adapterMusic);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$3 */
    class C06703 extends BaseRVAdapter {
        C06703(Context context, List list) {
            super(context, list);
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968666;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            ImageView act_video_editing_music_recycle_item_check_no = (ImageView) holder.getView(2131755552);
            ImageView act_video_editing_music_recycle_item_check_ok = (ImageView) holder.getView(2131755553);
            if (position != 0) {
                try {
                    String filename = ((String) VideoEditingActivity.this.curBGMs.get(position)).replace(".m4a", "");
                    Field picFiled = C0524R.mipmap.class.getField(filename);
                    try {
                        int picId = picFiled.getInt(picFiled.getName());
                        act_video_editing_music_recycle_item_check_no.setBackgroundResource(picId);
                        act_video_editing_music_recycle_item_check_ok.setBackgroundResource(picId);
                    } catch (IllegalAccessException e) {
                        e.printStackTrace();
                    }
                } catch (NoSuchFieldException e2) {
                    e2.printStackTrace();
                }
            } else {
                act_video_editing_music_recycle_item_check_no.setBackgroundResource(2130903438);
                act_video_editing_music_recycle_item_check_ok.setBackgroundResource(2130903438);
            }
            if (position == VideoEditingActivity.this.playingBgmPosistion && VideoEditingActivity.this.curBGMs.contains(VideoEditingActivity.this.playingBgmName + ".m4a")) {
                act_video_editing_music_recycle_item_check_no.setVisibility(8);
                act_video_editing_music_recycle_item_check_ok.setVisibility(0);
            } else {
                act_video_editing_music_recycle_item_check_no.setVisibility(0);
                act_video_editing_music_recycle_item_check_ok.setVisibility(8);
            }
            act_video_editing_music_recycle_item_check_no.setOnClickListener(new AnonymousClass1(position));
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$3$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ int val$position;

            AnonymousClass1(int i) {
                this.val$position = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                VideoEditingActivity.this.playingBgmPosistion = this.val$position;
                VideoEditingActivity.this.adapterMusic.notifyDataSetChanged();
                if (this.val$position == 0) {
                    VideoEditingActivity.this.act_video_editing_music_name.setText("");
                    VideoEditingActivity.this.pathMusic = null;
                    BackgroundMusic.getInstance(VideoEditingActivity.this.activity).end();
                } else {
                    VideoEditingActivity.this.playingBgmName = ((String) VideoEditingActivity.this.curBGMs.get(this.val$position)).toString().replace(".m4a", "");
                    VideoEditingActivity.this.act_video_editing_music_name.setText(VideoEditingActivity.this.firstUpperCase(VideoEditingActivity.this.playingBgmName));
                    VideoEditingActivity.this.pathMusic = ((String) VideoEditingActivity.this.curBGMs.get(this.val$position)).toString();
                    BackgroundMusic.getInstance(VideoEditingActivity.this.activity).playBackgroundMusic(VideoEditingActivity.this.pathMusic, true);
                }
                ViseLog.m1222e("VideoEditingActivity position: " + VideoEditingActivity.this.playingBgmPosistion);
                ViseLog.m1222e("VideoEditingActivity pathMusic: " + VideoEditingActivity.this.pathMusic);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String firstUpperCase(String name) {
        StringBuilder result = new StringBuilder();
        if (name == null || name.isEmpty()) {
            return "";
        }
        if (!name.contains("_")) {
            return name.substring(0, 1).toUpperCase() + name.substring(1);
        }
        String[] targets = name.split("_");
        for (String target : targets) {
            if (!target.isEmpty()) {
                result.append(target.substring(0, 1).toUpperCase());
                result.append(target.substring(1).toLowerCase());
            }
        }
        return result.toString();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$4 */
    class C06714 implements SeekBar.OnSeekBarChangeListener {
        private int sss;

        C06714() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            if (progress != 0) {
                VideoEditingActivity.this.edit_edit_view_seekbar.setProgress(progress);
            }
            if (VideoEditingActivity.this.touchSeekBar) {
                long durationNew = VideoEditingActivity.this.allVideoTime;
                long readTime = (((long) progress) * durationNew) / 100;
                VideoEditingActivity.this.progressTime = 0L;
                VideoEditingActivity.this.progressSeekTime = 0L;
                this.sss = 0;
                for (int s = 0; s < VideoEditingActivity.this.videoTimeList.size(); s++) {
                    if (readTime > VideoEditingActivity.this.progressTime) {
                        this.sss = s;
                        VideoEditingActivity.this.progressSeekTime = readTime - VideoEditingActivity.this.progressTime;
                    }
                    VideoEditingActivity.this.progressTime += Long.parseLong(VideoEditingActivity.this.videoTimeList.get(s).toString());
                }
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            VideoEditingActivity.this.touchSeekBar = true;
            VideoEditingActivity.this.act_video_editing_zhanting.setVisibility(0);
            VideoEditingActivity.this.act_video_editing_bofang.setVisibility(8);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            VideoEditingActivity.this.touchSeekBar = false;
            VideoEditingActivity.this.videoPosition = this.sss;
            VideoEditingActivity.this.playEditingVideoFirst(this.sss, (int) VideoEditingActivity.this.progressSeekTime);
            if (VideoEditingActivity.this.pathMusic != null) {
                BackgroundMusic.getInstance(VideoEditingActivity.this.activity).playBackgroundMusic(VideoEditingActivity.this.pathMusic, true);
            }
        }
    }

    private void setSeekBar() {
        this.edit_edit_view_seekbar.setMax(100);
        this.edit_edit_view_seekbar.setOnSeekBarChangeListener(new C06714());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playEditingVideoFirst(int position, int startTime) {
        this.videoTimeList.get(position).toString();
        this.startVideoTime = 0L;
        for (int e = 0; e < position; e++) {
            this.startVideoTime += Long.parseLong(this.videoTimeList.get(e).toString());
        }
        String videoPath = this.videoList.get(position).toString();
        File file = new File(videoPath);
        if (file.exists()) {
            this.vv_video.setVideoPath(file.getAbsolutePath());
            this.mController.setMediaPlayer(this.vv_video);
            this.vv_video.seekTo(startTime);
            this.vv_video.start();
            this.vv_video.setOnCompletionListener(new C06725());
            if (this.videoThreed != null) {
            }
            this.startVideoThread = true;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$5 */
    class C06725 implements MediaPlayer.OnCompletionListener {
        C06725() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            if (VideoEditingActivity.this.videoPosition == VideoEditingActivity.this.videoList.size() - 1) {
                VideoEditingActivity.this.videoPosition++;
                VideoEditingActivity.this.edit_edit_view_seekbar.setProgress(100);
                VideoEditingActivity.this.act_video_editing_zhanting.setVisibility(8);
                VideoEditingActivity.this.act_video_editing_bofang.setVisibility(0);
                if (VideoEditingActivity.this.pathMusic != null) {
                    BackgroundMusic.getInstance(VideoEditingActivity.this.activity).end();
                }
            }
            if (VideoEditingActivity.this.videoPosition < VideoEditingActivity.this.videoList.size() - 1) {
                VideoEditingActivity.this.videoPosition++;
                VideoEditingActivity.this.playEditingVideoFirst(VideoEditingActivity.this.videoPosition, 0);
            }
        }
    }

    private void playEditingVideo(int position) {
        String videoPath = this.videoList.get(position).toString();
        File file = new File(videoPath);
        if (file.exists()) {
            this.vv_video.setVideoPath(file.getAbsolutePath());
            this.mController.setMediaPlayer(this.vv_video);
            this.vv_video.start();
            this.vv_video.seekTo(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initSeekBarRecycler() {
        LinearLayoutManager ll = new LinearLayoutManager(this.activity, 0, false);
        this.act_video_editing_seekbar_recycle.setLayoutManager(ll);
        BaseRVAdapter adapter = new C06736(this.activity, this.videoList);
        this.act_video_editing_seekbar_recycle.setAdapter(adapter);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$6 */
    class C06736 extends BaseRVAdapter {
        C06736(Context context, List list) {
            super(context, list);
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968612;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            TextView recycler_seekbar_item_view = (TextView) holder.getView(2131755196);
            ImageView recycler_seekbar_item_imageview = (ImageView) holder.getView(2131755197);
            if (position == VideoEditingActivity.this.videoList.size() - 1) {
                recycler_seekbar_item_imageview.setVisibility(8);
            }
            String aaaa = String.valueOf(((((double) VideoEditingActivity.this.recycleViewWidth) * Double.parseDouble(VideoEditingActivity.this.videoTimeBiLi.get(position).toString())) - 6.0d) + ((double) (6 / VideoEditingActivity.this.videoList.size())));
            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) recycler_seekbar_item_view.getLayoutParams();
            params.width = Integer.parseInt(aaaa.substring(0, aaaa.indexOf(".")));
            recycler_seekbar_item_view.setLayoutParams(params);
        }
    }

    private void initRecycler() {
        LinearLayoutManager ll = new LinearLayoutManager(this.activity, 1, false);
        this.act_video_editing_recycler.setLayoutManager(ll);
        this.adapter = new C06747(this.activity, this.videoList);
        this.act_video_editing_recycler.setAdapter(this.adapter);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$7 */
    class C06747 extends BaseRVAdapter {
        C06747(Context context, List list) {
            super(context, list);
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public int getLayoutId(int viewType) {
            return 2130968611;
        }

        @Override // com.freevisiontech.fvmobile.base.BaseRVAdapter
        public void onBind(BaseViewHolder holder, int position) {
            ImageView recycler_item_image = (ImageView) holder.getView(2131755191);
            Glide.with(VideoEditingActivity.this.activity).load(VideoEditingActivity.this.videoList.get(position)).asBitmap().centerCrop().into(recycler_item_image);
            TextView act_video_editing_recycler_item_xuan_video = (TextView) holder.getView(2131755190);
            LinearLayout act_video_editing_recycler_item_left_top_gone = (LinearLayout) holder.getView(2131755188);
            LinearLayout act_video_editing_recycler_item_left_top = (LinearLayout) holder.getView(2131755189);
            act_video_editing_recycler_item_left_top.setVisibility(0);
            act_video_editing_recycler_item_left_top_gone.setVisibility(8);
            act_video_editing_recycler_item_xuan_video.setVisibility(8);
            if (position == 0) {
                act_video_editing_recycler_item_left_top.setVisibility(8);
                act_video_editing_recycler_item_left_top_gone.setVisibility(0);
                act_video_editing_recycler_item_xuan_video.setVisibility(0);
            }
            RelativeLayout recycler_item_buttom = (RelativeLayout) holder.getView(2131755193);
            recycler_item_buttom.setVisibility(8);
            if (VideoEditingActivity.this.pos == position) {
                recycler_item_buttom.setVisibility(0);
            }
            recycler_item_image.setOnClickListener(new AnonymousClass1(position));
            ImageView recycler_item_buttom_delete = (ImageView) holder.getView(2131755195);
            recycler_item_buttom_delete.setOnClickListener(new AnonymousClass2(position));
            ImageView item_buttom_tiaojie = (ImageView) holder.getView(2131755194);
            item_buttom_tiaojie.setOnClickListener(new AnonymousClass3(position));
            RangeSeekBar rsb4 = (RangeSeekBar) holder.getView(2131755192);
            String aaa = VideoEditingActivity.this.seekBarItemList.get(position).toString();
            String ddd = aaa.substring(aaa.indexOf("min=") + 4, aaa.indexOf("max="));
            String fff = aaa.substring(aaa.indexOf("max=") + 4, aaa.length());
            rsb4.setValue(Float.valueOf(ddd).floatValue(), Float.valueOf(fff).floatValue());
            rsb4.setOnRangeChangedListener(new AnonymousClass4(position));
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$7$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            final /* synthetic */ int val$position;

            AnonymousClass1(int i) {
                this.val$position = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                VideoEditingActivity.this.pos = this.val$position;
                VideoEditingActivity.this.adapter.notifyDataSetChanged();
                VideoEditingActivity.this.videoPosition = this.val$position;
                VideoEditingActivity.this.act_video_editing_zhanting.setVisibility(0);
                VideoEditingActivity.this.act_video_editing_bofang.setVisibility(8);
                VideoEditingActivity.this.playEditingVideoFirst(VideoEditingActivity.this.videoPosition, 0);
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$7$2, reason: invalid class name */
        class AnonymousClass2 implements View.OnClickListener {
            final /* synthetic */ int val$position;

            AnonymousClass2(int i) {
                this.val$position = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (VideoEditingActivity.this.videoList.size() > 1) {
                    VideoEditingActivity.this.videoList.remove(this.val$position);
                    VideoEditingActivity.this.seekBarItemList.remove(this.val$position);
                    VideoEditingActivity.this.pos = 1000;
                    VideoEditingActivity.this.adapter.notifyDataSetChanged();
                    VideoEditingActivity.this.notifyDataSeekBar();
                    VideoEditingActivity.this.playEditingVideoFirst(0, 0);
                    return;
                }
                VideoEditingActivity.this.startVideoThread = false;
                VideoEditingActivity.this.finish();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$7$3, reason: invalid class name */
        class AnonymousClass3 implements View.OnClickListener {
            final /* synthetic */ int val$position;

            AnonymousClass3(int i) {
                this.val$position = i;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                String eachPath = VideoEditingActivity.this.videoList.get(this.val$position).toString();
                VideoEditingActivity.this.startActivity(VideoEditingItemEachActivity.createIntent(VideoEditingActivity.this.activity, eachPath));
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$7$4, reason: invalid class name */
        class AnonymousClass4 implements RangeSeekBar.OnRangeChangedListener {
            final /* synthetic */ int val$position;

            AnonymousClass4(int i) {
                this.val$position = i;
            }

            @Override // com.freevisiontech.fvmobile.widget.RangeSeekBar.OnRangeChangedListener
            public void onRangeChanged(RangeSeekBar view, float min, float max) {
                for (int a = 0; a < VideoEditingActivity.this.seekBarItemList.size(); a++) {
                    if (this.val$position == a) {
                        String ccc = this.val$position + ":min=" + min + "max=" + max;
                        VideoEditingActivity.this.seekBarItemList.set(a, ccc);
                    }
                }
            }
        }
    }

    private void initView() {
        this.tv_video_editing_right_share.setOnClickListener(this);
        this.tv_video_editing_all_baocun.setOnClickListener(this);
        this.img_video_editing_back.setOnClickListener(this);
        this.act_video_editing_music.setOnClickListener(this);
        this.act_video_editing_bofang.setOnClickListener(this);
        this.act_video_editing_zhanting.setOnClickListener(this);
        this.act_video_editing_tianjia.setOnClickListener(this);
        this.rb_recommend.setOnClickListener(this);
        this.rb_classic.setOnClickListener(this);
        this.rb_jazz.setOnClickListener(this);
        this.rb_popular.setOnClickListener(this);
        this.rb_hip_hop.setOnClickListener(this);
        this.rb_rock.setOnClickListener(this);
        this.act_edit_video_button_music_dismiss.setOnClickListener(this);
        this.act_video_editing_lvjing.setOnClickListener(this);
        this.act_edit_video_button_lvjing_dismiss.setOnClickListener(this);
        this.vv_video.setOnTouchListener(new ViewOnTouchListenerC06758());
        this.videoTimeList = new ArrayList();
        for (int i = 0; i < this.videoList.size(); i++) {
            MediaMetadataRetriever mmr = new MediaMetadataRetriever();
            String videoPath = this.videoList.get(i).toString();
            mmr.setDataSource(videoPath);
            String duration = mmr.extractMetadata(9);
            this.videoTimeList.add(duration);
            long videoTime = Long.parseLong(duration);
            this.allVideoTime += videoTime;
        }
        String sDateTime = getVideoFormatTime(this.allVideoTime);
        this.act_video_editing_all_time.setText("/" + sDateTime);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$8 */
    class ViewOnTouchListenerC06758 implements View.OnTouchListener {
        ViewOnTouchListenerC06758() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v, MotionEvent event) {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getVideoFormatTime(long allVideoTime) {
        String timeFormat;
        if (allVideoTime / 1000 < 60) {
            timeFormat = "ss";
        } else if (allVideoTime / 1000 < 3600) {
            timeFormat = "mm:ss";
        } else {
            timeFormat = "HH:mm:ss";
        }
        SimpleDateFormat sdf = new SimpleDateFormat(timeFormat);
        Date dt = new java.sql.Date(allVideoTime);
        String sDateTime = sdf.format(dt);
        if (timeFormat.equals("HH:mm:ss")) {
            long aaa = allVideoTime / 3600000;
            sDateTime = aaa + sDateTime.substring(sDateTime.length() - 6, sDateTime.length());
        }
        if (timeFormat.equals("ss")) {
            return "00:" + sDateTime;
        }
        return sDateTime;
    }

    class VideoThreed extends Thread {
        VideoThreed() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (!Thread.currentThread().isInterrupted()) {
                if (VideoEditingActivity.this.startVideoThread.booleanValue()) {
                    Message message = new Message();
                    message.what = 10;
                    VideoEditingActivity.this.myHandler.sendMessage(message);
                    try {
                        Thread.sleep(1000L);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$9 */
    class HandlerC06769 extends Handler {
        HandlerC06769() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    if (!VideoEditingActivity.this.touchSeekBar) {
                        VideoEditingActivity.this.videoTimePosition = VideoEditingActivity.this.vv_video.getCurrentPosition();
                        long currentPosition = Long.parseLong(String.valueOf(VideoEditingActivity.this.vv_video.getCurrentPosition())) + VideoEditingActivity.this.startVideoTime;
                        long duration = VideoEditingActivity.this.allVideoTime;
                        int time = (int) ((100 * currentPosition) / duration);
                        if (time < 99) {
                            if (!VideoEditingActivity.this.touchSeekBar) {
                                VideoEditingActivity.this.edit_edit_view_seekbar.setProgress(time);
                                VideoEditingActivity.this.act_video_editing_one_time.setText(VideoEditingActivity.this.getVideoFormatTime(currentPosition));
                            }
                        } else {
                            VideoEditingActivity.this.edit_edit_view_seekbar.setProgress(100);
                        }
                    }
                    break;
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755521:
                filter(v);
                break;
            case 2131755522:
                this.act_video_editing_zhanting.setVisibility(8);
                this.act_video_editing_bofang.setVisibility(0);
                this.videoTimePosition2 = this.vv_video.getCurrentPosition();
                this.touchSeekBar = true;
                this.vv_video.stopPlayback();
                if (this.pathMusic != null) {
                    BackgroundMusic.getInstance(this.activity).end();
                }
                break;
            case 2131755523:
                this.act_video_editing_zhanting.setVisibility(0);
                this.act_video_editing_bofang.setVisibility(8);
                if (this.videoPosition == this.videoList.size()) {
                    this.videoPosition = 0;
                    playEditingVideoFirst(this.videoPosition, 0);
                } else {
                    playEditingVideoFirst(this.videoPosition, this.videoTimePosition2);
                }
                this.touchSeekBar = false;
                if (this.pathMusic != null) {
                    BackgroundMusic.getInstance(this.activity).playBackgroundMusic(this.pathMusic, true);
                }
                break;
            case 2131755526:
                this.act_video_editing_recycler_buttom.setVisibility(0);
                this.act_video_editing_lvjing_mokuai.setVisibility(8);
                break;
            case 2131755538:
                Intent intent = new Intent(this.activity, (Class<?>) SelectVideoEditingActivity.class);
                startActivityForResult(intent, 20);
                break;
            case 2131756214:
                this.startVideoThread = false;
                finish();
                break;
            case 2131756216:
                BackgroundMusic.getInstance(this.activity).end();
                showProgress(getString(2131296590));
                new Handler().postDelayed(new RunnableC066710(), 100L);
                break;
            case 2131756217:
                this.startVideoThread = false;
                break;
            case 2131756221:
                this.act_video_editing_recycler_buttom.setVisibility(0);
                this.act_video_editing_music_mokuai.setVisibility(8);
                this.pathMusic = null;
                BackgroundMusic.getInstance(this.activity).end();
                this.playingBgmPosistion = 0;
                this.adapterMusic.notifyDataSetChanged();
                updateUIRestart();
                break;
            case 2131756225:
                setCurBgms(0);
                this.adapterMusic.notifyDataSetChanged();
                break;
            case 2131756226:
                setCurBgms(1);
                this.adapterMusic.notifyDataSetChanged();
                break;
            case 2131756227:
                setCurBgms(2);
                this.adapterMusic.notifyDataSetChanged();
                break;
            case 2131756228:
                setCurBgms(3);
                this.adapterMusic.notifyDataSetChanged();
                break;
            case 2131756229:
                setCurBgms(4);
                this.adapterMusic.notifyDataSetChanged();
                break;
            case 2131756230:
                setCurBgms(5);
                this.adapterMusic.notifyDataSetChanged();
                break;
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$10 */
    class RunnableC066710 implements Runnable {
        RunnableC066710() {
        }

        @Override // java.lang.Runnable
        public void run() {
            VideoEditingActivity.this.videoTimePosition = VideoEditingActivity.this.vv_video.getCurrentPosition();
            VideoEditingActivity.this.vv_video.stopPlayback();
            VideoEditingActivity.this.startVideoThread = false;
            VideoEditingActivity.this.videoSaveList.clear();
            for (int i = 0; i < VideoEditingActivity.this.seekBarItemList.size(); i++) {
                String aaa = VideoEditingActivity.this.seekBarItemList.get(i).toString();
                Double bbb = Double.valueOf(Double.valueOf(aaa.substring(aaa.indexOf("min=") + 4, aaa.indexOf("max="))).doubleValue() / 1000.0d);
                Double ccc = Double.valueOf(Double.valueOf(aaa.substring(aaa.indexOf("max=") + 4, aaa.length())).doubleValue() / 1000.0d);
                Double ddd = Double.valueOf(Long.parseLong(VideoEditingActivity.this.videoTimeList.get(i).toString()) * bbb.doubleValue());
                Double eee = Double.valueOf(Long.parseLong(VideoEditingActivity.this.videoTimeList.get(i).toString()) * ccc.doubleValue());
                File mediaStorageDir = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
                String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
                String hhh = mediaStorageDir.getPath() + File.separator + "VID" + timeStamp + "Edit.mp4";
                VideoEditingBean videoEditingBean = new VideoEditingBean();
                videoEditingBean.setStartTime(ddd.doubleValue());
                videoEditingBean.setEndTime(eee.doubleValue());
                videoEditingBean.setVideoStartPath(VideoEditingActivity.this.videoList.get(i).toString());
                videoEditingBean.setVideoEndPath(hhh);
                VideoEditingActivity.this.videoSaveList.add(hhh);
                VideoEditingActivity.this.sendToHandler(1, videoEditingBean);
            }
            try {
                Timer timer = new Timer();
                TimerTask timerTask = new AnonymousClass1();
                timer.schedule(timerTask, 2000L);
            } catch (Exception e) {
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$10$1, reason: invalid class name */
        class AnonymousClass1 extends TimerTask {
            AnonymousClass1() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                VideoEditingActivity.this.sendToHandler(2, "video");
            }
        }
    }

    public void updateUIRestart() {
        int size = this.mClcikImgList.size();
        for (int i = 0; i < size; i++) {
            this.mClcikImgList.get(i).setImageResource(2130903064);
        }
    }

    @SuppressLint({"InflateParams"})
    private void filter(View view) {
        if (this.popupWindow == null) {
            this.mClcikImgList = new ArrayList();
            int width = getScreenDispaly(this)[0];
            View rootView = getLayoutInflater().inflate(2130968809, (ViewGroup) null);
            this.popupWindow = new PopupWindow(view, width / 3, -2, true);
            this.mPopWindowOnClick = new PopWindowOnClick(this.popupWindow);
            rootView.findViewById(2131756255).setOnClickListener(this.mPopWindowOnClick);
            rootView.findViewById(2131756257).setOnClickListener(this.mPopWindowOnClick);
            this.mClcikImgList.add((ImageView) rootView.findViewById(2131756256));
            this.mClcikImgList.add((ImageView) rootView.findViewById(2131756259));
            this.popupWindow.setContentView(rootView);
            ColorDrawable dw = new ColorDrawable(-1879048192);
            this.popupWindow.setBackgroundDrawable(dw);
            this.popupWindow.setAnimationStyle(2131427565);
            this.popupWindow.setOutsideTouchable(true);
        }
        this.popupWindow.showAsDropDown(view);
    }

    public static int[] getScreenDispaly(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        int width = windowManager.getDefaultDisplay().getWidth();
        int height = windowManager.getDefaultDisplay().getHeight();
        int[] result = {width, height};
        return result;
    }

    private class PopWindowOnClick implements View.OnClickListener {
        private PopupWindow popupWindow;

        public PopWindowOnClick(PopupWindow popupWindow) {
            this.popupWindow = popupWindow;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            switch (v.getId()) {
                case 2131756255:
                    updateUI(0);
                    VideoEditingActivity.this.musicForbid = "2";
                    VideoEditingActivity.this.act_video_editing_music.setBackgroundResource(2130903337);
                    VideoEditingActivity.this.act_video_editing_recycler_buttom.setVisibility(0);
                    VideoEditingActivity.this.act_video_editing_music_mokuai.setVisibility(8);
                    VideoEditingActivity.this.pathMusic = null;
                    BackgroundMusic.getInstance(VideoEditingActivity.this.activity).end();
                    VideoEditingActivity.this.playingBgmPosistion = 0;
                    VideoEditingActivity.this.adapterMusic.notifyDataSetChanged();
                    break;
                case 2131756257:
                    updateUI(1);
                    VideoEditingActivity.this.act_video_editing_recycler_buttom.setVisibility(8);
                    VideoEditingActivity.this.act_video_editing_music_mokuai.setVisibility(0);
                    VideoEditingActivity.this.act_video_editing_music.setBackgroundResource(2130903340);
                    VideoEditingActivity.this.musicForbid = "1";
                    break;
            }
            if (this.popupWindow != null) {
                this.popupWindow.dismiss();
            }
        }

        public void updateUI(int position) {
            int size = VideoEditingActivity.this.mClcikImgList.size();
            for (int i = 0; i < size; i++) {
                ((ImageView) VideoEditingActivity.this.mClcikImgList.get(i)).setImageResource(2130903064);
            }
            ((ImageView) VideoEditingActivity.this.mClcikImgList.get(position)).setImageResource(2130903065);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$11 */
    class HandlerC066811 extends Handler {
        HandlerC066811() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            switch (msg.what) {
                case 1:
                    VideoEditingBean videoEditingBean = (VideoEditingBean) msg.obj;
                    File mediaStorageDir5 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
                    String timeStamp5 = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
                    if (videoEditingBean.getStartTime() < videoEditingBean.getEndTime()) {
                        VideoClip.clip(videoEditingBean.getVideoStartPath(), mediaStorageDir5.getPath() + File.separator, "VID" + timeStamp5 + "Edit.mp4", videoEditingBean.getStartTime(), videoEditingBean.getEndTime());
                        File file66 = new File(VideoEditingActivity.this.basePath + "VID" + timeStamp5 + "Edit.mp4");
                        if (file66 != null && file66.exists()) {
                            VideoEditingActivity.this.videoHeBingList.add(VideoEditingActivity.this.basePath + "VID" + timeStamp5 + "Edit.mp4");
                            break;
                        }
                    }
                    break;
                case 2:
                    if (VideoEditingActivity.this.videoHeBingList.size() == 0) {
                        VideoEditingActivity.this.hideProgress();
                        Toast.makeText(VideoEditingActivity.this.activity, 2131296798, 0).show();
                    } else {
                        new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
                        String timeStamp = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
                        Mp4ParseUtil.appendMp4List(VideoEditingActivity.this.videoHeBingList, VideoEditingActivity.this.basePath + "VID" + timeStamp + "Edit.mp4");
                        for (int i = 0; i < VideoEditingActivity.this.videoHeBingList.size(); i++) {
                            File file = new File(VideoEditingActivity.this.videoHeBingList.get(i).toString());
                            if (file != null) {
                                file.delete();
                            }
                        }
                        File file33 = new File(VideoEditingActivity.this.basePath + "VID" + timeStamp + "Edit.mp4");
                        if (file33.exists()) {
                            if (VideoEditingActivity.this.playingBgmPosistion > 0) {
                                VideoEditingActivity.this.checkMusic = true;
                            } else {
                                VideoEditingActivity.this.checkMusic = false;
                            }
                            if (VideoEditingActivity.this.checkMusic) {
                                try {
                                    InputStream is = LocalResourceManager.getLocalResourceStream(VideoEditingActivity.this.getApplicationContext(), VideoEditingActivity.this.pathMusic);
                                    FileOutputStream fos = new FileOutputStream(VideoEditingActivity.this.basePath + "video_20171008114555.m4a");
                                    byte[] buffer = new byte[8192];
                                    while (true) {
                                        int count = is.read(buffer);
                                        if (count > 0) {
                                            fos.write(buffer, 0, count);
                                        } else {
                                            fos.close();
                                            is.close();
                                        }
                                        MediaMetadataRetriever longMusicM4a = new MediaMetadataRetriever();
                                        longMusicM4a.setDataSource(VideoEditingActivity.this.basePath + "video_20171008114555.m4a");
                                        String timeLongMusicM4a = longMusicM4a.extractMetadata(9);
                                        MediaMetadataRetriever longMp4 = new MediaMetadataRetriever();
                                        File file2 = new File(VideoEditingActivity.this.basePath + "VID" + timeStamp + "Edit.mp4");
                                        if (file2 != null) {
                                            longMp4.setDataSource(VideoEditingActivity.this.basePath + "VID" + timeStamp + "Edit.mp4");
                                            String timeLongMp4 = longMp4.extractMetadata(9);
                                            if (Float.valueOf(timeLongMp4).floatValue() > Float.valueOf(timeLongMusicM4a).floatValue()) {
                                                List list = new ArrayList();
                                                int aaa = Integer.valueOf(timeLongMp4).intValue();
                                                int n = (aaa / Integer.valueOf(timeLongMusicM4a).intValue()) + 1;
                                                for (int i2 = 0; i2 < n; i2++) {
                                                    list.add(VideoEditingActivity.this.basePath + "video_20171008114555.m4a");
                                                }
                                                Mp4ParseUtil.appendMp4List(list, VideoEditingActivity.this.basePath + "video_20171008114555OK.m4a");
                                                try {
                                                    Timer timer = new Timer();
                                                    TimerTask timerTask = new AnonymousClass1(timeStamp);
                                                    timer.schedule(timerTask, 1000L);
                                                } catch (Exception e) {
                                                    return;
                                                }
                                            } else {
                                                try {
                                                    Timer timer2 = new Timer();
                                                    TimerTask timerTask2 = new AnonymousClass2(timeStamp);
                                                    timer2.schedule(timerTask2, 1000L);
                                                } catch (Exception e2) {
                                                    return;
                                                }
                                            }
                                        }
                                    }
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                                break;
                            } else if (!"2".equals(VideoEditingActivity.this.musicForbid)) {
                                VideoEditingActivity.this.startActivity(VideoEditingEndActivity.createIntent(VideoEditingActivity.this.activity, "VID" + timeStamp + "Edit.mp4"));
                                VideoEditingActivity.this.finish();
                            } else {
                                String timeStampNew = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
                                Mp4ParseUtil.splitMp4(VideoEditingActivity.this.basePath + "VID" + timeStamp + "Edit.mp4", VideoEditingActivity.this.basePath + "VID" + timeStampNew + "Edit.mp4");
                                File file3 = new File(VideoEditingActivity.this.basePath + "VID" + timeStamp + "Edit.mp4");
                                file3.delete();
                                VideoEditingActivity.this.startActivity(VideoEditingEndActivity.createIntent(VideoEditingActivity.this.activity, "VID" + timeStampNew + "Edit.mp4"));
                                VideoEditingActivity.this.finish();
                            }
                        } else {
                            VideoEditingActivity.this.hideProgress();
                            Toast.makeText(VideoEditingActivity.this.activity, 2131296799, 0).show();
                        }
                    }
                    break;
                case 3:
                    String heChengEndPath = (String) msg.obj;
                    File mediaStorageDir4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
                    String timeStamp4 = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
                    try {
                        Mp4ParseUtil.muxM4AMp4(VideoEditingActivity.this.basePath + "video_20171008114555.m4a", VideoEditingActivity.this.basePath + heChengEndPath, mediaStorageDir4.getPath() + File.separator + "VID" + timeStamp4 + "Edit.mp4");
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    File mediaStorageDir6 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
                    String timeStamp6 = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
                    MediaMetadataRetriever mmr = new MediaMetadataRetriever();
                    mmr.setDataSource(VideoEditingActivity.this.basePath + heChengEndPath);
                    String duration = mmr.extractMetadata(9);
                    try {
                        Timer timer3 = new Timer();
                        TimerTask timerTask3 = new AnonymousClass3(timeStamp4, mediaStorageDir6, timeStamp6, duration, heChengEndPath);
                        timer3.schedule(timerTask3, 1000L);
                    } catch (Exception e5) {
                        return;
                    }
                    break;
                case 4:
                    String heChengEndPathLong = (String) msg.obj;
                    File mediaStorageDirLong4 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
                    String timeStampLong4 = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
                    try {
                        Mp4ParseUtil.muxM4AMp4(VideoEditingActivity.this.basePath + "video_20171008114555OK.m4a", VideoEditingActivity.this.basePath + heChengEndPathLong, mediaStorageDirLong4.getPath() + File.separator + "VID" + timeStampLong4 + "Edit.mp4");
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                    File mediaStorageDirLong6 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "fvmobile");
                    String timeStampLong6 = new SimpleDateFormat("yyyyMMddHHmmssSSS").format(new Date());
                    MediaMetadataRetriever mmrLong = new MediaMetadataRetriever();
                    mmrLong.setDataSource(VideoEditingActivity.this.basePath + heChengEndPathLong);
                    String durationLong = mmrLong.extractMetadata(9);
                    try {
                        Timer timer4 = new Timer();
                        TimerTask timerTask4 = new AnonymousClass4(timeStampLong4, mediaStorageDirLong6, timeStampLong6, durationLong, heChengEndPathLong);
                        timer4.schedule(timerTask4, 1000L);
                    } catch (Exception e7) {
                        return;
                    }
                    break;
                case 11:
                    VideoEditingRangSeekBar videoEditingRangSeekBar = (VideoEditingRangSeekBar) msg.obj;
                    for (int a = 0; a < VideoEditingActivity.this.seekBarItemList.size(); a++) {
                        if (videoEditingRangSeekBar.getPosition() == a) {
                            VideoEditingActivity.this.seekBarItemList.set(a, videoEditingRangSeekBar.getPosition() + ":min=" + videoEditingRangSeekBar.getMin() + "max=" + videoEditingRangSeekBar.getMax());
                        }
                    }
                    break;
                case 12:
                    String ccc = (String) msg.obj;
                    int a2 = Integer.valueOf(ccc.substring(0, ccc.indexOf(":min"))).intValue();
                    VideoEditingActivity.this.seekBarItemList.set(a2, ccc);
                    break;
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$11$1, reason: invalid class name */
        class AnonymousClass1 extends TimerTask {
            final /* synthetic */ String val$timeStamp;

            AnonymousClass1(String str) {
                this.val$timeStamp = str;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                VideoEditingActivity.this.sendToHandler(4, "VID" + this.val$timeStamp + "Edit.mp4");
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$11$2, reason: invalid class name */
        class AnonymousClass2 extends TimerTask {
            final /* synthetic */ String val$timeStamp;

            AnonymousClass2(String str) {
                this.val$timeStamp = str;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                VideoEditingActivity.this.sendToHandler(3, "VID" + this.val$timeStamp + "Edit.mp4");
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$11$3, reason: invalid class name */
        class AnonymousClass3 extends TimerTask {
            final /* synthetic */ String val$duration;
            final /* synthetic */ String val$heChengEndPath;
            final /* synthetic */ File val$mediaStorageDir6;
            final /* synthetic */ String val$timeStamp4;
            final /* synthetic */ String val$timeStamp6;

            AnonymousClass3(String str, File file, String str2, String str3, String str4) {
                this.val$timeStamp4 = str;
                this.val$mediaStorageDir6 = file;
                this.val$timeStamp6 = str2;
                this.val$duration = str3;
                this.val$heChengEndPath = str4;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                VideoClip.clip(VideoEditingActivity.this.basePath + "VID" + this.val$timeStamp4 + "Edit.mp4", this.val$mediaStorageDir6.getPath() + File.separator, "VID" + this.val$timeStamp6 + "Edit.mp4", 0.0d, Double.parseDouble(this.val$duration));
                File file1 = new File(VideoEditingActivity.this.basePath + "VID" + this.val$timeStamp4 + "Edit.mp4");
                if (file1 != null) {
                    file1.delete();
                }
                file1.delete();
                File file2 = new File(VideoEditingActivity.this.basePath + this.val$heChengEndPath);
                if (file2 != null) {
                    file2.delete();
                }
                VideoEditingActivity.this.startActivity(VideoEditingEndActivity.createIntent(VideoEditingActivity.this.activity, "VID" + this.val$timeStamp6 + "Edit.mp4"));
                VideoEditingActivity.this.finish();
            }
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.VideoEditingActivity$11$4, reason: invalid class name */
        class AnonymousClass4 extends TimerTask {
            final /* synthetic */ String val$durationLong;
            final /* synthetic */ String val$heChengEndPathLong;
            final /* synthetic */ File val$mediaStorageDirLong6;
            final /* synthetic */ String val$timeStampLong4;
            final /* synthetic */ String val$timeStampLong6;

            AnonymousClass4(String str, File file, String str2, String str3, String str4) {
                this.val$timeStampLong4 = str;
                this.val$mediaStorageDirLong6 = file;
                this.val$timeStampLong6 = str2;
                this.val$durationLong = str3;
                this.val$heChengEndPathLong = str4;
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                VideoClip.clip(VideoEditingActivity.this.basePath + "VID" + this.val$timeStampLong4 + "Edit.mp4", this.val$mediaStorageDirLong6.getPath() + File.separator, "VID" + this.val$timeStampLong6 + "Edit.mp4", 0.0d, Double.parseDouble(this.val$durationLong));
                File fileLong1 = new File(VideoEditingActivity.this.basePath + "VID" + this.val$timeStampLong4 + "Edit.mp4");
                if (fileLong1 != null) {
                    fileLong1.delete();
                }
                fileLong1.delete();
                File fileLong2 = new File(VideoEditingActivity.this.basePath + this.val$heChengEndPathLong);
                if (fileLong2 != null) {
                    fileLong2.delete();
                }
                if (VideoEditingActivity.this.fVKcfFreeStyleDialog != null) {
                    VideoEditingActivity.this.fVKcfFreeStyleDialog.finish();
                }
                VideoEditingActivity.this.startActivity(VideoEditingEndActivity.createIntent(VideoEditingActivity.this.activity, "VID" + this.val$timeStampLong6 + "Edit.mp4"));
                VideoEditingActivity.this.finish();
            }
        }
    }

    public void sendToHandler(int what, Object obj) {
        Message me2 = new Message();
        me2.what = what;
        me2.obj = obj;
        this.handler.sendMessage(me2);
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        this.act_video_editing_zhanting.setVisibility(0);
        this.act_video_editing_bofang.setVisibility(8);
        this.videoPosition = 0;
        playEditingVideoFirst(this.videoPosition, 0);
        if (this.pathMusic != null) {
            BackgroundMusic.getInstance(this.activity).playBackgroundMusic(this.pathMusic, true);
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 20:
                if (resultCode == -1 && data != null) {
                    List list = new ArrayList();
                    list.clear();
                    list.addAll(data.getStringArrayListExtra("videos_path"));
                    this.videoList.addAll(data.getStringArrayListExtra("videos_path"));
                    for (int w = 0; w < list.size(); w++) {
                        this.seekBarItemList.add(w + ":min=0max=1");
                    }
                    this.adapter.notifyDataSetChanged();
                    notifyDataSeekBar();
                    break;
                }
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDataSeekBar() {
        this.videoTimeList.clear();
        this.allVideoTime = 0L;
        for (int a = 0; a < this.videoList.size(); a++) {
            MediaMetadataRetriever mmr = new MediaMetadataRetriever();
            mmr.setDataSource(this.videoList.get(a).toString());
            String duration = mmr.extractMetadata(9);
            this.videoTimeList.add(duration);
            long videoTime = Long.parseLong(duration);
            this.allVideoTime += videoTime;
        }
        String sDateTime = getVideoFormatTime(this.allVideoTime);
        this.act_video_editing_all_time.setText("/" + sDateTime);
        this.videoTimeBiLi.clear();
        for (int x = 0; x < this.videoTimeList.size(); x++) {
            long videoOneTime = Long.parseLong(this.videoTimeList.get(x).toString());
            Double videoOneTimeNums = Double.valueOf(videoOneTime / this.allVideoTime);
            this.videoTimeBiLi.add(videoOneTimeNums);
        }
        initSeekBarRecycler();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.vv_video.stopPlayback();
        BackgroundMusic.getInstance(this.activity).end();
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
        hideProgress();
        File fileOneMusicDelete = new File(this.basePath + "video_20171008114555.m4a");
        if (fileOneMusicDelete != null) {
            fileOneMusicDelete.delete();
        }
        File fileTwoMusicDelete = new File(this.basePath + "video_20171008114555OK.m4a");
        if (fileTwoMusicDelete != null) {
            fileTwoMusicDelete.delete();
        }
        BackgroundMusic.getInstance(this.activity).end();
    }

    public void showProgress(String msg) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new LoadingView(this.activity);
            this.mProgressDialog.setCancelable(false);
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

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4 || event.getAction() != 0) {
            return super.onKeyDown(keyCode, event);
        }
        this.startVideoThread = false;
        finish();
        return true;
    }
}
