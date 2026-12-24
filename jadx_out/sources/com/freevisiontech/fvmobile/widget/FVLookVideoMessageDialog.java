package com.freevisiontech.fvmobile.widget;

import android.app.Dialog;
import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.widget.TextView;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import java.io.IOException;

/* JADX INFO: loaded from: classes33.dex */
public class FVLookVideoMessageDialog extends Dialog {
    private static final int VIDEO_UPDATE = 2;
    private Context context;
    private TextView dialog_fvlook_photo_msg_date;
    private TextView dialog_fvlook_photo_msg_path;
    private TextView dialog_fvlook_photo_msg_size;
    private Handler mUiHandler;
    private String path;

    public FVLookVideoMessageDialog(Context context, String path) {
        super(context);
        this.mUiHandler = new Handler(new C10561());
        this.context = context;
        this.path = path;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) throws IOException {
        super.onCreate(savedInstanceState);
        setContentView(2130968690);
        this.dialog_fvlook_photo_msg_size = (TextView) findViewById(2131755596);
        this.dialog_fvlook_photo_msg_date = (TextView) findViewById(2131755595);
        this.dialog_fvlook_photo_msg_path = (TextView) findViewById(2131755597);
        getWindow().setBackgroundDrawableResource(17170445);
        updateInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateInfo() throws IOException {
        String basePath;
        String parentPath = (String) SPUtils.get(this.context, "save_storage_sd_card_path", IntentKey.FILE_PATH);
        if (!parentPath.contains("-")) {
            basePath = IntentKey.FILE_PATH;
        } else {
            basePath = Util.getParentPath(this.context);
        }
        this.dialog_fvlook_photo_msg_path.setText(basePath + this.path);
        if (Util.isZh(this.context)) {
            if (this.path.substring(3, 7) != null && this.path.substring(7, 9) != null && this.path.substring(9, 11) != null) {
                this.dialog_fvlook_photo_msg_date.setText(this.path.substring(3, 7) + "年" + this.path.substring(7, 9) + "月" + this.path.substring(9, 11) + "日");
            }
        } else {
            this.dialog_fvlook_photo_msg_date.setText(Util.zhToEnglishMonth(Integer.valueOf(this.path.substring(7, 9)).intValue(), this.context) + " " + this.path.substring(9, 11) + "," + this.path.substring(3, 7));
        }
        MediaMetadataRetriever mmr = new MediaMetadataRetriever();
        try {
            mmr.setDataSource(basePath + this.path);
            String width = mmr.extractMetadata(18);
            String height = mmr.extractMetadata(19);
            this.dialog_fvlook_photo_msg_size.setText(width + "x" + height);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            mmr.release();
        }
    }

    public void updatePath(String newPath) {
        this.path = newPath;
        this.mUiHandler.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVLookVideoMessageDialog$1 */
    class C10561 implements Handler.Callback {
        C10561() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) throws IOException {
            switch (msg.what) {
                case 2:
                    FVLookVideoMessageDialog.this.updateInfo();
                    break;
            }
            return false;
        }
    }
}
