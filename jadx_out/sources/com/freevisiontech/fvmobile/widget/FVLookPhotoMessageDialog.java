package com.freevisiontech.fvmobile.widget;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.support.v7.app.AlertDialog;
import android.widget.TextView;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.widget.view.IntentKey;

/* JADX INFO: loaded from: classes33.dex */
public class FVLookPhotoMessageDialog extends AlertDialog {
    private static final int PHOTO_UPDATE = 1;
    private Context context;
    private TextView dialog_fvlook_photo_msg_date;
    private TextView dialog_fvlook_photo_msg_path;
    private TextView dialog_fvlook_photo_msg_size;
    private Handler mUiHandler;
    private String path;

    public FVLookPhotoMessageDialog(Context context, String path) {
        super(context);
        this.mUiHandler = new Handler(new C10551());
        this.context = context;
        this.path = path;
    }

    @Override // android.support.v7.app.AlertDialog, android.support.v7.app.AppCompatDialog, android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968690);
        this.dialog_fvlook_photo_msg_size = (TextView) findViewById(2131755596);
        this.dialog_fvlook_photo_msg_date = (TextView) findViewById(2131755595);
        this.dialog_fvlook_photo_msg_path = (TextView) findViewById(2131755597);
        getWindow().setBackgroundDrawableResource(17170445);
        updateInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateInfo() {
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
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(basePath + this.path, options);
        this.dialog_fvlook_photo_msg_size.setText(options.outWidth + "x" + options.outHeight);
    }

    public void updatePath(String newPath) {
        this.path = newPath;
        this.mUiHandler.sendEmptyMessage(1);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVLookPhotoMessageDialog$1 */
    class C10551 implements Handler.Callback {
        C10551() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message msg) {
            switch (msg.what) {
                case 1:
                    FVLookPhotoMessageDialog.this.updateInfo();
                    break;
            }
            return false;
        }
    }
}
