package com.freevisiontech.fvmobile.activity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.provider.MediaStore;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import butterknife.Bind;
import butterknife.ButterKnife;
import com.bumptech.glide.Glide;
import com.freevisiontech.fvmobile.utility.BaseActivityManager;
import com.freevisiontech.fvmobile.utility.Util;
import com.freevisiontech.fvmobile.utils.LoadingView;
import com.freevisiontech.fvmobile.utils.PhotoEditUtils;
import com.umeng.analytics.MobclickAgent;
import com.vise.log.ViseLog;
import com.yalantis.ucrop.UCrop;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;

/* JADX INFO: loaded from: classes33.dex */
public class PhotoEditActivity extends Activity implements View.OnClickListener {
    private static final int REQUEST_SELECT_PICTURE = 1;
    private static final String SAMPLE_CROPPED_IMAGE_NAME = "tupian";
    private static final String TAG = "PhotoEditActivity";

    @Bind({2131755403})
    LinearLayout act_edit_buttom;

    @Bind({2131755421})
    TextView act_edit_buttom_caijian_btCai;

    @Bind({2131755422})
    TextView act_edit_buttom_caijian_btXuan;

    @Bind({2131755420})
    ImageView act_edit_buttom_caijian_dismiss;

    @Bind({2131755410})
    LinearLayout act_edit_buttom_caijian_layout;

    @Bind({2131755411})
    LinearLayout act_edit_buttom_caijian_layout_caijian;

    @Bind({2131755445})
    ImageView act_edit_buttom_lvjing_dismiss;

    @Bind({2131755423})
    LinearLayout act_edit_buttom_lvjing_layout;

    @Bind({2131755463})
    ImageView act_edit_buttom_masaike_dismiss;

    @Bind({2131755447})
    LinearLayout act_edit_buttom_masaike_layout;

    @Bind({2131755466})
    ImageView act_edit_buttom_meiyan_dismiss;

    @Bind({2131755465})
    LinearLayout act_edit_buttom_meiyan_layout;

    @Bind({2131755477})
    ImageView act_edit_buttom_paint_dismiss;

    @Bind({2131755468})
    LinearLayout act_edit_buttom_paint_layout;

    @Bind({2131755483})
    ImageView act_edit_buttom_tiaojie_dismiss;

    @Bind({2131755479})
    LinearLayout act_edit_buttom_tiaojie_layout;

    @Bind({2131755419})
    LinearLayout act_edit_buttom_xuanzhuan_layout;

    @Bind({2131755383})
    LinearLayout act_edit_over;

    @Bind({2131755382})
    LinearLayout act_edit_return;

    @Bind({2131755380})
    LinearLayout act_ic_edit_left;

    @Bind({2131755381})
    LinearLayout act_ic_edit_right;

    @Bind({2131755378})
    ImageView act_photo_edit_imageview;

    @Bind({2131755384})
    TextView act_photo_edit_jiazai;

    @Bind({2131755379})
    RelativeLayout act_photo_edit_return_and_go;
    private Activity activity;

    @Bind({2131755404})
    LinearLayout edit_lvjing_button;

    @Bind({2131755407})
    LinearLayout edit_masaike_button;

    @Bind({2131755405})
    LinearLayout edit_meirong_button;

    @Bind({2131755409})
    LinearLayout edit_paint_button;

    @Bind({2131755406})
    LinearLayout edit_tiaojie_button;

    @Bind({2131755408})
    LinearLayout edit_xuanzhuan_button;
    private double fileSizeM;
    private CheckBox mCheckBoxFreeStyleCrop;
    private CheckBox mCheckBoxHideBottomControls;
    private CheckBox mCheckBoxMaxSize;
    private EditText mEditTextMaxHeight;
    private EditText mEditTextMaxWidth;
    private EditText mEditTextRatioX;
    private EditText mEditTextRatioY;
    private MyCountDownTimer mMyCountDownTimer;
    private AlertDialog mProgressDialog;
    private RadioGroup mRadioGroupAspectRatio;
    private RadioGroup mRadioGroupCompressionSettings;
    private SeekBar mSeekBarQuality;
    private TextView mTextViewQuality;
    private List photoEditList;
    private List photoEditListAll;
    private String photo_edit_path;
    private String photo_path;
    private List<String> paths = new ArrayList();
    private final int PHOTOEDITSIX = 21;
    private final int PHOTOEDITONE = 22;
    private final int PHOTOEDITTWO = 23;
    private final int PHOTOEDITTHREE = 24;
    private final int PHOTOEDITFOUR = 25;
    private int position = 0;
    private TextWatcher mAspectRatioTextWatcher = new C06393();

    @Override // android.app.Activity
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(2130968644);
        ButterKnife.bind(this);
        this.activity = this;
        this.photo_edit_path = getIntent().getStringExtra("photo_edit_path");
        this.photo_path = this.photo_edit_path;
        Glide.with(this.activity).load(this.photo_edit_path).into(this.act_photo_edit_imageview);
        Util.getOutputMediaFile(1, 2, this);
        showProgress(getString(2131296382));
        this.photoEditListAll = new ArrayList();
        this.photoEditList = new ArrayList();
        initview();
        if (this.mMyCountDownTimer != null) {
            this.mMyCountDownTimer.cancel();
            this.mMyCountDownTimer = new MyCountDownTimer(1000L, 1000L);
            this.mMyCountDownTimer.start();
        } else {
            this.mMyCountDownTimer = new MyCountDownTimer(1000L, 1000L);
            this.mMyCountDownTimer.start();
        }
    }

    class MyCountDownTimer extends CountDownTimer {
        public MyCountDownTimer(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            String pathBitNew;
            ViseLog.m1222e("MyCountDownTimer onFinish");
            File file = new File(PhotoEditActivity.this.photo_edit_path);
            double fileSize = file.length();
            PhotoEditActivity.this.fileSizeM = (fileSize / 1024.0d) / 1024.0d;
            ViseLog.m1222e("fileSizeM:" + PhotoEditActivity.this.fileSizeM + "MB");
            if (PhotoEditActivity.this.fileSizeM > 0.5d) {
                Bitmap bitmap = PhotoEditActivity.this.getImage(PhotoEditActivity.this.photo_edit_path);
                String editMosaicPhotoOver = PhotoEditActivity.this.photo_edit_path;
                String sssOver = editMosaicPhotoOver.substring(editMosaicPhotoOver.length() - 10, editMosaicPhotoOver.length() - 4);
                if (sssOver.equals("mosaic")) {
                    pathBitNew = PhotoEditUtils.saveBitmapToDrawableMosaicCameraCatch(bitmap, PhotoEditActivity.this);
                } else {
                    pathBitNew = PhotoEditUtils.saveBitmapToDrawableCameraCatch(bitmap, PhotoEditActivity.this);
                }
                Log.e("------------", "--------  pathBitNew ----" + pathBitNew);
                PhotoEditActivity.this.photo_edit_path = pathBitNew;
            }
            PhotoEditActivity.this.act_photo_edit_return_and_go.setVisibility(8);
            PhotoEditActivity.this.photoEditList.add(PhotoEditActivity.this.photo_edit_path);
            PhotoEditActivity.this.setupUI();
            PhotoEditActivity.this.hideProgress();
        }
    }

    private void initview() {
        this.act_edit_return.setOnClickListener(this);
        this.act_ic_edit_left.setOnClickListener(this);
        this.act_ic_edit_right.setOnClickListener(this);
        this.edit_xuanzhuan_button.setOnClickListener(this);
        this.act_edit_buttom_caijian_dismiss.setOnClickListener(this);
        this.act_edit_buttom_caijian_btXuan.setOnClickListener(this);
        this.act_edit_buttom_caijian_btCai.setOnClickListener(this);
        this.edit_tiaojie_button.setOnClickListener(this);
        this.act_edit_buttom_tiaojie_dismiss.setOnClickListener(this);
        this.act_edit_buttom_paint_dismiss.setOnClickListener(this);
        this.edit_paint_button.setOnClickListener(this);
        this.edit_meirong_button.setOnClickListener(this);
        this.act_edit_buttom_meiyan_dismiss.setOnClickListener(this);
        this.edit_lvjing_button.setOnClickListener(this);
        this.act_edit_buttom_lvjing_dismiss.setOnClickListener(this);
        this.act_edit_buttom_masaike_dismiss.setOnClickListener(this);
        this.edit_masaike_button.setOnClickListener(this);
        this.act_edit_over.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        String savePath;
        switch (v.getId()) {
            case 2131755380:
                if (this.position == 0) {
                    Toast.makeText(this, 2131296383, 0).show();
                    break;
                } else if (this.position >= 0 && this.position < this.photoEditList.size()) {
                    int pos = this.position - 1;
                    this.position = pos;
                    Glide.with(this.activity).load(this.photoEditList.get(pos)).into(this.act_photo_edit_imageview);
                    break;
                }
                break;
            case 2131755381:
                if (this.position == this.photoEditList.size() - 1) {
                    Toast.makeText(this, 2131296384, 0).show();
                    break;
                } else if (this.position >= 0 && this.position < this.photoEditList.size()) {
                    int pos2 = this.position + 1;
                    this.position = pos2;
                    Glide.with(this.activity).load(this.photoEditList.get(pos2)).into(this.act_photo_edit_imageview);
                    break;
                }
                break;
            case 2131755382:
                if (this.photoEditListAll.size() > 0) {
                    for (int a = 0; a < this.photoEditListAll.size(); a++) {
                        File file = new File(this.photoEditListAll.get(a).toString());
                        file.delete();
                    }
                }
                finish();
                break;
            case 2131755383:
                BaseActivityManager.getActivityManager().popActivityOne(LookPhotoActivity.class);
                showProgress(getString(2131296379));
                Bitmap bitmap = BitmapFactory.decodeFile(this.photoEditList.get(this.position).toString());
                String editMosaicPhotoOver = this.photoEditList.get(this.position).toString();
                Log.e("-------------", "--------  editMosaicPhotoOver -------" + editMosaicPhotoOver);
                String sssOver = editMosaicPhotoOver.substring(editMosaicPhotoOver.length() - 10, editMosaicPhotoOver.length() - 4);
                if (sssOver.equals("mosaic")) {
                    savePath = PhotoEditUtils.saveBitmapToDrawableMosaicCamera(bitmap, this.activity);
                } else {
                    savePath = PhotoEditUtils.saveBitmapToDrawableCamera(bitmap, this.activity);
                }
                Util.updateGallery(this, savePath, "image/jpeg");
                if (this.photoEditListAll.size() > 0) {
                    for (int a2 = 0; a2 < this.photoEditListAll.size(); a2++) {
                        File file2 = new File(this.photoEditListAll.get(a2).toString());
                        file2.delete();
                    }
                }
                DataChangeNotification.getInstance().notifyDataChanged(IssueKey.PHOTO_VIDEO_DEIETE);
                hideProgress();
                finish();
                break;
            case 2131755404:
                Intent intent = new Intent(this.activity, (Class<?>) PhotoEditOneActivity.class);
                intent.putExtra("photo_edit_path", this.photoEditList.get(this.position).toString());
                startActivityForResult(intent, 22);
                break;
            case 2131755405:
                Intent intent2 = new Intent(this.activity, (Class<?>) PhotoEditTwoActivity.class);
                intent2.putExtra("photo_edit_path", this.photoEditList.get(this.position).toString());
                startActivityForResult(intent2, 23);
                break;
            case 2131755406:
                Intent intent3 = new Intent(this.activity, (Class<?>) PhotoEditThreeActivity.class);
                intent3.putExtra("photo_edit_path", this.photoEditList.get(this.position).toString());
                startActivityForResult(intent3, 24);
                break;
            case 2131755407:
                String editMosaicPhoto = this.photoEditList.get(this.position).toString();
                String sss = editMosaicPhoto.substring(editMosaicPhoto.length() - 10, editMosaicPhoto.length() - 4);
                if (sss.equals("mosaic")) {
                    Toast.makeText(this.activity, getString(2131296347), 0).show();
                } else {
                    Intent intent4 = new Intent(this.activity, (Class<?>) PhotoEditFourActivity.class);
                    intent4.putExtra("photo_edit_path", this.photoEditList.get(this.position).toString());
                    startActivityForResult(intent4, 25);
                }
                break;
            case 2131755408:
                String path = this.photoEditList.get(this.position).toString();
                Uri mInputUri = Uri.fromFile(new File(path));
                startCropActivity(mInputUri);
                break;
            case 2131755409:
                Intent intent6 = new Intent(this.activity, (Class<?>) PhotoEditSixActivity.class);
                intent6.putExtra("photo_edit_path", this.photoEditList.get(this.position).toString());
                startActivityForResult(intent6, 21);
                break;
            case 2131755420:
                this.act_edit_buttom_caijian_layout.setVisibility(8);
                break;
            case 2131755421:
                this.act_edit_buttom_caijian_layout_caijian.setVisibility(0);
                this.act_edit_buttom_xuanzhuan_layout.setVisibility(8);
                break;
            case 2131755422:
                this.act_edit_buttom_xuanzhuan_layout.setVisibility(0);
                this.act_edit_buttom_caijian_layout_caijian.setVisibility(8);
                break;
            case 2131755445:
                this.act_edit_buttom_lvjing_layout.setVisibility(8);
                break;
            case 2131755463:
                this.act_edit_buttom_masaike_layout.setVisibility(8);
                break;
            case 2131755466:
                this.act_edit_buttom_meiyan_layout.setVisibility(8);
                break;
            case 2131755477:
                this.act_edit_buttom_paint_layout.setVisibility(8);
                break;
            case 2131755483:
                this.act_edit_buttom_tiaojie_layout.setVisibility(8);
                break;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap getImage(String path) {
        BitmapFactory.Options newOpts = new BitmapFactory.Options();
        newOpts.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(path, newOpts);
        newOpts.inJustDecodeBounds = false;
        int w = newOpts.outWidth;
        int h = newOpts.outHeight;
        int be = 1;
        if (w > h && w > 480.0f) {
            be = (int) (newOpts.outWidth / 480.0f);
        } else if (w < h && h > 800.0f) {
            be = (int) (newOpts.outHeight / 800.0f);
        }
        if (be <= 0) {
            be = 1;
        }
        newOpts.inSampleSize = be;
        Bitmap bitmap = BitmapFactory.decodeFile(path, newOpts);
        return compressImage(bitmap);
    }

    private Bitmap compressImage(Bitmap bmp) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        int options = 90;
        bmp.compress(Bitmap.CompressFormat.JPEG, 90, baos);
        while (baos.toByteArray().length / 1024 > 800) {
            baos.reset();
            options--;
            bmp.compress(Bitmap.CompressFormat.JPEG, options, baos);
        }
        ByteArrayInputStream isBm = new ByteArrayInputStream(baos.toByteArray());
        ViseLog.m1222e("after compress: " + (baos.toByteArray().length / 1024) + "KB");
        Bitmap bitmap = BitmapFactory.decodeStream(isBm, null, null);
        return bitmap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupUI() {
        this.mRadioGroupAspectRatio = (RadioGroup) findViewById(2131755387);
        this.mRadioGroupCompressionSettings = (RadioGroup) findViewById(2131755397);
        this.mCheckBoxMaxSize = (CheckBox) findViewById(2131755394);
        this.mEditTextRatioX = (EditText) findViewById(2131755392);
        this.mEditTextRatioY = (EditText) findViewById(2131755393);
        this.mEditTextMaxWidth = (EditText) findViewById(2131755395);
        this.mEditTextMaxHeight = (EditText) findViewById(2131755396);
        this.mSeekBarQuality = (SeekBar) findViewById(2131755401);
        this.mTextViewQuality = (TextView) findViewById(2131755400);
        this.mCheckBoxHideBottomControls = (CheckBox) findViewById(2131755402);
        this.mCheckBoxFreeStyleCrop = (CheckBox) findViewById(2131755388);
        this.mRadioGroupAspectRatio.check(2131755389);
        this.mEditTextRatioX.addTextChangedListener(this.mAspectRatioTextWatcher);
        this.mEditTextRatioY.addTextChangedListener(this.mAspectRatioTextWatcher);
        this.mRadioGroupCompressionSettings.setOnCheckedChangeListener(new C06371());
        this.mRadioGroupCompressionSettings.check(2131755398);
        this.mSeekBarQuality.setProgress(90);
        this.mTextViewQuality.setText(String.format(getString(2131296409), Integer.valueOf(this.mSeekBarQuality.getProgress())));
        this.mSeekBarQuality.setOnSeekBarChangeListener(new C06382());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditActivity$1 */
    class C06371 implements RadioGroup.OnCheckedChangeListener {
        C06371() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup group, int checkedId) {
            PhotoEditActivity.this.mSeekBarQuality.setEnabled(checkedId == 2131755398);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditActivity$2 */
    class C06382 implements SeekBar.OnSeekBarChangeListener {
        C06382() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            PhotoEditActivity.this.mTextViewQuality.setText(String.format(PhotoEditActivity.this.getString(2131296409), Integer.valueOf(progress)));
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.PhotoEditActivity$3 */
    class C06393 implements TextWatcher {
        C06393() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            PhotoEditActivity.this.mRadioGroupAspectRatio.clearCheck();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }
    }

    private void startCropActivity(@NonNull Uri uri) {
        long time = System.currentTimeMillis();
        String destinationFileName = "tupian" + time;
        switch (this.mRadioGroupCompressionSettings.getCheckedRadioButtonId()) {
            case 2131755398:
                destinationFileName = destinationFileName + ".jpg";
                break;
            case 2131755399:
                destinationFileName = destinationFileName + ".png";
                break;
        }
        UCrop uCrop = UCrop.m1240of(uri, Uri.fromFile(new File(getCacheDir(), destinationFileName)));
        advancedConfig(basisConfig(uCrop)).start(this);
    }

    private UCrop basisConfig(@NonNull UCrop uCrop) {
        switch (this.mRadioGroupAspectRatio.getCheckedRadioButtonId()) {
            case 2131755389:
                break;
            case 2131755390:
                uCrop = uCrop.useSourceImageAspectRatio();
                break;
            case 2131755391:
                uCrop = uCrop.withAspectRatio(1.0f, 1.0f);
                break;
            default:
                try {
                    float ratioX = Float.valueOf(this.mEditTextRatioX.getText().toString().trim()).floatValue();
                    float ratioY = Float.valueOf(this.mEditTextRatioY.getText().toString().trim()).floatValue();
                    if (ratioX > 0.0f && ratioY > 0.0f) {
                        uCrop = uCrop.withAspectRatio(ratioX, ratioY);
                    }
                } catch (NumberFormatException e) {
                    Log.i("PhotoEditActivity", String.format("Number please: %s", e.getMessage()));
                }
                break;
        }
        if (this.mCheckBoxMaxSize.isChecked()) {
            try {
                int maxWidth = Integer.valueOf(this.mEditTextMaxWidth.getText().toString().trim()).intValue();
                int maxHeight = Integer.valueOf(this.mEditTextMaxHeight.getText().toString().trim()).intValue();
                if (maxWidth > 0 && maxHeight > 0) {
                    return uCrop.withMaxResultSize(maxWidth, maxHeight);
                }
                return uCrop;
            } catch (NumberFormatException e2) {
                Log.e("PhotoEditActivity", "Number please", e2);
                return uCrop;
            }
        }
        return uCrop;
    }

    private UCrop advancedConfig(@NonNull UCrop uCrop) {
        UCrop.Options options = new UCrop.Options();
        switch (this.mRadioGroupCompressionSettings.getCheckedRadioButtonId()) {
            case 2131755399:
                options.setCompressionFormat(Bitmap.CompressFormat.PNG);
                break;
            default:
                options.setCompressionFormat(Bitmap.CompressFormat.JPEG);
                break;
        }
        options.setCompressionQuality(this.mSeekBarQuality.getProgress());
        options.setHideBottomControls(this.mCheckBoxHideBottomControls.isChecked());
        options.setFreeStyleCropEnabled(this.mCheckBoxFreeStyleCrop.isChecked());
        return uCrop.withOptions(options);
    }

    private void handleCropResult(@NonNull Intent result) {
        Uri resultUri = UCrop.getOutput(result);
        if (resultUri != null) {
            ContentResolver resolver = getContentResolver();
            try {
                Bitmap photo = MediaStore.Images.Media.getBitmap(resolver, resultUri);
                String pathOne = PhotoEditUtils.saveBitmapToDrawable(photo);
                removeNumsItem(this.photoEditList, this.position + 1);
                this.photo_edit_path = pathOne;
                this.photoEditListAll.add(this.photo_edit_path);
                this.photoEditList.add(this.photo_edit_path);
                this.position = this.photoEditList.size() - 1;
                Log.e("-------------", "----------photoEditList------" + this.photoEditList);
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            Glide.with(this.activity).load(resultUri).into(this.act_photo_edit_imageview);
            getRealFilePath(this.activity, resultUri);
        }
    }

    public static String getRealFilePath(Context context, Uri uri) {
        Cursor cursor;
        int index;
        if (uri == null) {
            return null;
        }
        String scheme = uri.getScheme();
        String data = null;
        if (scheme == null || "file".equals(scheme)) {
            data = uri.getPath();
        } else if ("content".equals(scheme) && (cursor = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null)) != null) {
            if (cursor.moveToFirst() && (index = cursor.getColumnIndex("_data")) > -1) {
                data = cursor.getString(index);
            }
            cursor.close();
        }
        return data;
    }

    public String saveMyBitmap(Bitmap bmp) {
        long time = System.currentTimeMillis();
        String paintPath = "/sdcard/tupian" + time + ".jpg";
        File f = new File(paintPath);
        FileOutputStream fOut = null;
        try {
            FileOutputStream fOut2 = new FileOutputStream(f);
            fOut = fOut2;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        bmp.compress(Bitmap.CompressFormat.JPEG, 100, fOut);
        try {
            fOut.flush();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        try {
            fOut.close();
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        return paintPath;
    }

    private void handleCropError(@NonNull Intent result) {
        Throwable cropError = UCrop.getError(result);
        if (cropError != null) {
            Log.e("PhotoEditActivity", "handleCropError: ", cropError);
            Toast.makeText(this, cropError.getMessage(), 1).show();
        } else {
            Toast.makeText(this, 2131296777, 0).show();
        }
    }

    @Override // android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 21:
                if (resultCode == -1 && data != null) {
                    this.act_photo_edit_return_and_go.setVisibility(0);
                    String paintPath = data.getStringExtra("paint_path");
                    Glide.with(this.activity).load(paintPath).into(this.act_photo_edit_imageview);
                    removeNumsItem(this.photoEditList, this.position + 1);
                    this.photo_edit_path = paintPath;
                    this.photoEditListAll.add(this.photo_edit_path);
                    this.photoEditList.add(this.photo_edit_path);
                    this.position = this.photoEditList.size() - 1;
                    Log.e("-------------", "----------photoEditList------" + this.photoEditList);
                    break;
                }
                break;
            case 22:
                if (resultCode == -1 && data != null) {
                    this.act_photo_edit_return_and_go.setVisibility(0);
                    String paintPath2 = data.getStringExtra("paint_path");
                    Glide.with(this.activity).load(paintPath2).into(this.act_photo_edit_imageview);
                    removeNumsItem(this.photoEditList, this.position + 1);
                    this.photo_edit_path = paintPath2;
                    this.photoEditListAll.add(this.photo_edit_path);
                    this.photoEditList.add(this.photo_edit_path);
                    this.position = this.photoEditList.size() - 1;
                    Log.e("-------------", "----------photoEditList------" + this.photoEditList);
                    break;
                }
                break;
            case 23:
                if (resultCode == -1 && data != null) {
                    this.act_photo_edit_return_and_go.setVisibility(0);
                    String paintPath3 = data.getStringExtra("paint_path");
                    Glide.with(this.activity).load(paintPath3).into(this.act_photo_edit_imageview);
                    removeNumsItem(this.photoEditList, this.position + 1);
                    this.photo_edit_path = paintPath3;
                    this.photoEditListAll.add(this.photo_edit_path);
                    this.photoEditList.add(this.photo_edit_path);
                    this.position = this.photoEditList.size() - 1;
                    Log.e("-------------", "----------photoEditList------" + this.photoEditList);
                    break;
                }
                break;
            case 24:
                if (resultCode == -1 && data != null) {
                    this.act_photo_edit_return_and_go.setVisibility(0);
                    String paintPath4 = data.getStringExtra("paint_path");
                    Glide.with(this.activity).load(paintPath4).into(this.act_photo_edit_imageview);
                    removeNumsItem(this.photoEditList, this.position + 1);
                    this.photo_edit_path = paintPath4;
                    this.photoEditListAll.add(this.photo_edit_path);
                    this.photoEditList.add(this.photo_edit_path);
                    this.position = this.photoEditList.size() - 1;
                    Log.e("-------------", "----------photoEditList------" + this.photoEditList);
                    break;
                }
                break;
            case 25:
                if (resultCode == -1 && data != null) {
                    this.act_photo_edit_return_and_go.setVisibility(0);
                    String paintPath5 = data.getStringExtra("paint_path");
                    Glide.with(this.activity).load(paintPath5).into(this.act_photo_edit_imageview);
                    removeNumsItem(this.photoEditList, this.position + 1);
                    this.photo_edit_path = paintPath5;
                    this.photoEditListAll.add(this.photo_edit_path);
                    this.photoEditList.add(this.photo_edit_path);
                    this.position = this.photoEditList.size() - 1;
                    Log.e("-------------", "----------photoEditList------" + this.photoEditList);
                    break;
                }
                break;
            case 69:
                if (resultCode == -1) {
                    this.act_photo_edit_return_and_go.setVisibility(0);
                    handleCropResult(data);
                }
                break;
            case 96:
                handleCropError(data);
                break;
        }
    }

    private List removeNumsItem(List list, int saveCount) {
        if (list != null) {
            int size = list.size();
            if (list.size() > saveCount) {
                for (int i = size; i > saveCount; i--) {
                    list.remove(i - 1);
                }
            }
        }
        return list;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode != 4 || event.getAction() != 0) {
            return super.onKeyDown(keyCode, event);
        }
        if (this.photoEditListAll.size() > 0) {
            for (int a = 0; a < this.photoEditListAll.size(); a++) {
                File file = new File(this.photoEditListAll.get(a).toString());
                file.delete();
            }
        }
        finish();
        return true;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ButterKnife.unbind(this);
    }

    public void showProgress(String msg) {
        if (this.mProgressDialog == null) {
            this.mProgressDialog = new LoadingView(this.activity);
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

    @Override // android.app.Activity
    protected void onResume() throws Throwable {
        super.onResume();
        MobclickAgent.onResume(this);
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        MobclickAgent.onPause(this);
    }
}
