package com.freevisiontech.fvmobile.widget;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Message;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.freevisiontech.cameralib.FVCameraManager;
import com.freevisiontech.fvmobile.activity.FVMainActivity;
import com.freevisiontech.fvmobile.base.recyclerview.RecycleViewDivider;
import com.freevisiontech.fvmobile.bean.SceneModeBean;
import com.freevisiontech.fvmobile.fragment.FVContentFragment;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.utils.ScreenOrientationUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class FVCameraSceneModeShortcut extends FVCameraShortcutPopNext {
    private OrientationBroadPopup broad;
    private FVCameraManager cameraManager;
    private Context context;
    private List<SceneModeBean> datas;
    private int height;
    private LinearLayout layout_camera_shortcut_pop_horizontal_bottom;
    private LinearLayout layout_camera_shortcut_pop_int_linear;
    private LinearLayout layout_camera_shortcut_pop_out_linear;
    private LinearLayout layout_camera_shortcut_pop_vertical_bottom_top;
    private PopupWindow pop;
    private RecyclerView rv_scene_mode_shortcut;
    private View view;
    private int selectPosition = -1;
    private final int CAMERA_POPUP_ZARO = 10;
    private final int CAMERA_POPUP_NINTY = 11;
    private final int CAMERA_POPUP_HUN_EIGHTY = 12;
    private final int CAMERA_POPUP_TWO_SERTY = 13;
    Handler myHandler = new HandlerC09454();

    public void init(Context context, List<SceneModeBean> datas) {
        this.context = context;
        FVMainActivity fvMainActivity = (FVMainActivity) context;
        FVContentFragment contentFragment = (FVContentFragment) fvMainActivity.getSupportFragmentManager().findFragmentByTag("contentFragment");
        this.cameraManager = contentFragment.getCameraManager();
        this.view = LayoutInflater.from(context).inflate(2130968785, (ViewGroup) null);
        this.datas = datas;
        View btnBack = this.view.findViewById(2131755796);
        btnBack.setVisibility(0);
        btnBack.setOnClickListener(new ViewOnClickListenerC09421());
        this.rv_scene_mode_shortcut = (RecyclerView) this.view.findViewById(2131756197);
        this.rv_scene_mode_shortcut.addItemDecoration(new RecycleViewDivider(context, 0));
        this.rv_scene_mode_shortcut.setLayoutManager(new LinearLayoutManager(context));
        this.rv_scene_mode_shortcut.setAdapter(new SceneModeAdapter(context, datas));
        this.height = Util.getDeviceSize(context).y - Util.dip2px(context, 30.0f);
        this.layout_camera_shortcut_pop_out_linear = (LinearLayout) this.view.findViewById(2131755613);
        this.layout_camera_shortcut_pop_int_linear = (LinearLayout) this.view.findViewById(2131755615);
        this.layout_camera_shortcut_pop_horizontal_bottom = (LinearLayout) this.view.findViewById(2131755616);
        this.layout_camera_shortcut_pop_vertical_bottom_top = (LinearLayout) this.view.findViewById(2131755614);
        this.broad = new OrientationBroadPopup(this, null);
        IntentFilter filter = new IntentFilter();
        filter.addAction("com.freevison.Orientation");
        context.registerReceiver(this.broad, filter);
        int orientation = ScreenOrientationUtil.getInstance().getOrientation();
        if (orientation != -1) {
            if (orientation == 0) {
                sendToHandler(10);
            } else if (orientation == 90) {
                sendToHandler(11);
            } else if (orientation == 180) {
                sendToHandler(12);
            } else if (orientation == 270) {
                sendToHandler(13);
            }
        }
        this.layout_camera_shortcut_pop_horizontal_bottom.setOnClickListener(new ViewOnClickListenerC09432());
        this.layout_camera_shortcut_pop_vertical_bottom_top.setOnClickListener(new ViewOnClickListenerC09443());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraSceneModeShortcut$1 */
    class ViewOnClickListenerC09421 implements View.OnClickListener {
        ViewOnClickListenerC09421() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraSceneModeShortcut.this.pop != null) {
                FVCameraSceneModeShortcut.this.pop.dismiss();
                Util.sendIntEventMessge(10007);
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraSceneModeShortcut$2 */
    class ViewOnClickListenerC09432 implements View.OnClickListener {
        ViewOnClickListenerC09432() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraSceneModeShortcut.this.pop != null) {
                FVCameraSceneModeShortcut.this.pop.dismiss();
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraSceneModeShortcut$3 */
    class ViewOnClickListenerC09443 implements View.OnClickListener {
        ViewOnClickListenerC09443() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (FVCameraSceneModeShortcut.this.pop != null) {
                FVCameraSceneModeShortcut.this.pop.dismiss();
            }
        }
    }

    private class OrientationBroadPopup extends BroadcastReceiver {
        private Message message;

        private OrientationBroadPopup() {
        }

        /* synthetic */ OrientationBroadPopup(FVCameraSceneModeShortcut x0, ViewOnClickListenerC09421 x1) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int orientation = intent.getIntExtra("Orientation", -1);
            Log.e("-------------", "----------888-- orientation --" + orientation);
            if (orientation != -1) {
                if (orientation == 0) {
                    FVCameraSceneModeShortcut.this.sendToHandler(10);
                    return;
                }
                if (orientation == 90) {
                    FVCameraSceneModeShortcut.this.sendToHandler(11);
                } else if (orientation == 180) {
                    FVCameraSceneModeShortcut.this.sendToHandler(12);
                } else if (orientation == 270) {
                    FVCameraSceneModeShortcut.this.sendToHandler(13);
                }
            }
        }
    }

    @Override // com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext
    public void sendToHandler(int what) {
        Message me2 = new Message();
        me2.what = what;
        this.myHandler.sendMessage(me2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraSceneModeShortcut$4 */
    class HandlerC09454 extends Handler {
        HandlerC09454() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            switch (msg.what) {
                case 10:
                    Log.e("------------", "--------收到消息 0-----");
                    FVCameraSceneModeShortcut.this.setHorUiZero();
                    break;
                case 11:
                    Log.e("------------", "--------收到消息  90-------------");
                    FVCameraSceneModeShortcut.this.setHorUiNinety();
                    break;
                case 12:
                    Log.e("------------", "--------收到消息  180-------------");
                    FVCameraSceneModeShortcut.this.setHorUiZero180();
                    break;
                case 13:
                    Log.e("------------", "--------收到消息  270-------------");
                    FVCameraSceneModeShortcut.this.setHorUiNinety270();
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero180() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(8);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(0);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(0);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = this.height;
        linearParams.width = (this.height * 2) / 3;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height;
        linearParams2.width = this.height / 3;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height;
        linearParams3.width = this.height / 3;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        this.layout_camera_shortcut_pop_out_linear.setRotation(180.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiZero() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(0);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = this.height;
        linearParams.width = (this.height * 2) / 3;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height;
        linearParams2.width = this.height / 3;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(0);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(8);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = (this.height * 2) / 3;
        linearParams.width = this.height;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height / 3;
        linearParams2.width = this.height;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        this.layout_camera_shortcut_pop_out_linear.setRotation(-90.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHorUiNinety270() {
        this.layout_camera_shortcut_pop_horizontal_bottom.setVisibility(8);
        this.layout_camera_shortcut_pop_vertical_bottom_top.setVisibility(0);
        this.layout_camera_shortcut_pop_out_linear.setOrientation(1);
        LinearLayout.LayoutParams linearParamsAll = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_out_linear.getLayoutParams();
        linearParamsAll.height = this.height;
        linearParamsAll.width = this.height;
        this.layout_camera_shortcut_pop_out_linear.setLayoutParams(linearParamsAll);
        LinearLayout.LayoutParams linearParams = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_int_linear.getLayoutParams();
        linearParams.height = (this.height * 2) / 3;
        linearParams.width = this.height;
        this.layout_camera_shortcut_pop_int_linear.setLayoutParams(linearParams);
        LinearLayout.LayoutParams linearParams2 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_horizontal_bottom.getLayoutParams();
        linearParams2.height = this.height / 3;
        linearParams2.width = this.height;
        this.layout_camera_shortcut_pop_horizontal_bottom.setLayoutParams(linearParams2);
        LinearLayout.LayoutParams linearParams3 = (LinearLayout.LayoutParams) this.layout_camera_shortcut_pop_vertical_bottom_top.getLayoutParams();
        linearParams3.height = this.height / 3;
        linearParams3.width = this.height;
        this.layout_camera_shortcut_pop_vertical_bottom_top.setLayoutParams(linearParams3);
        this.layout_camera_shortcut_pop_out_linear.setRotation(90.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeSceneMode(String sceneMode) {
        this.cameraManager.setSceneMode(sceneMode);
    }

    public void setPop(PopupWindow pop) {
        this.pop = pop;
    }

    @Override // com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext
    public void unRegisterListener() {
        if (this.broad != null) {
            this.context.unregisterReceiver(this.broad);
        }
    }

    @Override // com.freevisiontech.fvmobile.widget.FVCameraShortcutPopNext
    public View getView() {
        return this.view;
    }

    public class SceneModeAdapter extends RecyclerView.Adapter<SceneModeHolder> {
        private List<SceneModeBean> datas;
        private Context mContext;

        public SceneModeAdapter(Context context, List<SceneModeBean> datas) {
            this.datas = new ArrayList();
            this.datas = datas;
            this.mContext = context;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public SceneModeHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            View itemView = LayoutInflater.from(this.mContext).inflate(2130968818, (ViewGroup) null);
            SceneModeHolder sceneModeHolder = new SceneModeHolder(itemView);
            return sceneModeHolder;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(SceneModeHolder holder, int position) {
            SceneModeBean curCameraSecondItem = this.datas.get(position);
            holder.tv_scene_mode_name.setText(curCameraSecondItem.getSceneName());
            holder.iv_scene_mode_icon.setImageResource(curCameraSecondItem.getResourceId());
            holder.sceneMode = curCameraSecondItem.getSceneMode();
            holder.position = position;
            if (FVCameraSceneModeShortcut.this.cameraManager.getSceneMode().equals(holder.sceneMode)) {
                holder.btn_select.setVisibility(0);
                curCameraSecondItem.setChecked(true);
            } else {
                holder.btn_select.setVisibility(4);
                curCameraSecondItem.setChecked(false);
            }
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.datas.size();
        }

        public class SceneModeHolder extends RecyclerView.ViewHolder {
            private ImageView btn_select;
            private ImageView iv_scene_mode_icon;
            private int position;
            private String sceneMode;
            private TextView tv_scene_mode_name;

            public SceneModeHolder(View itemView) {
                super(itemView);
                this.iv_scene_mode_icon = (ImageView) itemView.findViewById(2131756285);
                this.tv_scene_mode_name = (TextView) itemView.findViewById(2131756286);
                this.btn_select = (ImageView) itemView.findViewById(2131756081);
                itemView.setOnClickListener(new ViewOnClickListenerC09461(SceneModeAdapter.this));
            }

            /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVCameraSceneModeShortcut$SceneModeAdapter$SceneModeHolder$1 */
            class ViewOnClickListenerC09461 implements View.OnClickListener {
                final /* synthetic */ SceneModeAdapter val$this$1;

                ViewOnClickListenerC09461(SceneModeAdapter sceneModeAdapter) {
                    this.val$this$1 = sceneModeAdapter;
                }

                @Override // android.view.View.OnClickListener
                public void onClick(View v) {
                    SceneModeBean curCameraSecondItem = (SceneModeBean) SceneModeAdapter.this.datas.get(SceneModeHolder.this.position);
                    curCameraSecondItem.setChecked(true);
                    FVCameraSceneModeShortcut.this.changeSceneMode(SceneModeHolder.this.sceneMode);
                    SceneModeAdapter.this.notifyDataSetChanged();
                }
            }
        }
    }
}
