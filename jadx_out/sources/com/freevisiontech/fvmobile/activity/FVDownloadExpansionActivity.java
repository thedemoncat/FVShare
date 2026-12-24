package com.freevisiontech.fvmobile.activity;

import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Messenger;
import android.os.SystemClock;
import android.support.v7.app.AlertDialog;
import android.support.v7.app.AppCompatActivity;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.android.vending.expansion.zipfile.ZipResourceFile;
import com.freevisiontech.fvmobile.utils.DownloadExpansionService;
import com.freevisiontech.fvmobile.utils.LocalResourceManager;
import com.google.android.vending.expansion.downloader.DownloadProgressInfo;
import com.google.android.vending.expansion.downloader.DownloaderClientMarshaller;
import com.google.android.vending.expansion.downloader.DownloaderServiceMarshaller;
import com.google.android.vending.expansion.downloader.Helpers;
import com.google.android.vending.expansion.downloader.IDownloaderClient;
import com.google.android.vending.expansion.downloader.IDownloaderService;
import com.google.android.vending.expansion.downloader.IStub;
import com.google.android.vending.expansion.downloader.impl.DownloadInfo;
import com.google.android.vending.expansion.downloader.impl.DownloadsDB;
import java.io.DataInputStream;
import java.io.IOException;
import java.util.zip.CRC32;

/* JADX INFO: loaded from: classes33.dex */
public class FVDownloadExpansionActivity extends AppCompatActivity implements IDownloaderClient {
    private static final String LOG_TAG = "LVLDownloader";
    private static final float SMOOTHING_FACTOR = 0.005f;
    private TextView mAverageSpeed;
    private boolean mCancelValidation;
    private View mCellMessage;
    private View mDashboard;
    private IStub mDownloaderClientStub;
    private ProgressBar mPB;
    private Button mPauseButton;
    private TextView mProgressFraction;
    private TextView mProgressPercent;
    private IDownloaderService mRemoteService;
    private int mState;
    private boolean mStatePaused;
    private TextView mStatusText;
    private TextView mTimeRemaining;
    private Button mWiFiSettingsButton;
    private AlertDialog skipDialog;
    private Context mContext = this;
    private boolean showSkip = true;

    private void setState(int newState) {
        if (this.mState != newState) {
            this.mState = newState;
            this.mStatusText.setText(Helpers.getDownloaderStringResourceIDFromState(newState));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setButtonPausedState(boolean paused) {
        this.mStatePaused = paused;
        int stringResourceID = paused ? 2131296757 : 2131296756;
        this.mPauseButton.setText(stringResourceID);
        if (paused) {
            skipDownloadExpansion();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVDownloadExpansionActivity$1 */
    class AsyncTaskC05711 extends AsyncTask<Object, DownloadProgressInfo, Boolean> {
        AsyncTaskC05711() {
        }

        @Override // android.os.AsyncTask
        protected void onPreExecute() {
            FVDownloadExpansionActivity.this.mDashboard.setVisibility(0);
            FVDownloadExpansionActivity.this.mCellMessage.setVisibility(8);
            FVDownloadExpansionActivity.this.mStatusText.setText(2131296772);
            FVDownloadExpansionActivity.this.mPauseButton.setOnClickListener(new AnonymousClass1());
            FVDownloadExpansionActivity.this.mPauseButton.setText(2131296755);
            super.onPreExecute();
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVDownloadExpansionActivity$1$1, reason: invalid class name */
        class AnonymousClass1 implements View.OnClickListener {
            AnonymousClass1() {
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FVDownloadExpansionActivity.this.mCancelValidation = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.AsyncTask
        public Boolean doInBackground(Object... params) throws Throwable {
            DownloadsDB db = DownloadsDB.getDB(FVDownloadExpansionActivity.this.mContext);
            DownloadInfo[] infos = db.getDownloads();
            int length = infos.length;
            int i = 0;
            while (true) {
                int i2 = i;
                if (i2 >= length) {
                    return true;
                }
                DownloadInfo info = infos[i2];
                String fileName = info.mFileName;
                if (!Helpers.doesFileExist(FVDownloadExpansionActivity.this, fileName, info.mTotalBytes, false)) {
                    return false;
                }
                byte[] buf = new byte[262144];
                try {
                    ZipResourceFile zrf = new ZipResourceFile(Helpers.generateSaveFileName(FVDownloadExpansionActivity.this, fileName));
                    ZipResourceFile.ZipEntryRO[] entries = zrf.getAllEntries();
                    long totalCompressedLength = 0;
                    for (ZipResourceFile.ZipEntryRO entry : entries) {
                        totalCompressedLength += entry.mCompressedLength;
                        Log.e("getZipFileName: ", String.valueOf(entry.getAssetFileDescriptor()));
                    }
                    float averageVerifySpeed = 0.0f;
                    long totalBytesRemaining = totalCompressedLength;
                    for (ZipResourceFile.ZipEntryRO entry2 : entries) {
                        if (-1 != entry2.mCRC32) {
                            long length2 = entry2.mUncompressedLength;
                            CRC32 crc = new CRC32();
                            DataInputStream dis = null;
                            try {
                                DataInputStream dis2 = new DataInputStream(zrf.getInputStream(entry2.mFileName));
                                try {
                                    long startTime = SystemClock.uptimeMillis();
                                    while (length2 > 0) {
                                        int seek = (int) (length2 > ((long) buf.length) ? buf.length : length2);
                                        dis2.readFully(buf, 0, seek);
                                        crc.update(buf, 0, seek);
                                        length2 -= (long) seek;
                                        long currentTime = SystemClock.uptimeMillis();
                                        long timePassed = currentTime - startTime;
                                        if (timePassed > 0) {
                                            float currentSpeedSample = seek / timePassed;
                                            averageVerifySpeed = 0.0f != averageVerifySpeed ? (0.005f * currentSpeedSample) + (0.995f * averageVerifySpeed) : currentSpeedSample;
                                            totalBytesRemaining -= (long) seek;
                                            long timeRemaining = (long) (totalBytesRemaining / averageVerifySpeed);
                                            publishProgress(new DownloadProgressInfo(totalCompressedLength, totalCompressedLength - totalBytesRemaining, timeRemaining, averageVerifySpeed));
                                        }
                                        startTime = currentTime;
                                        if (FVDownloadExpansionActivity.this.mCancelValidation) {
                                            if (dis2 == null) {
                                                return true;
                                            }
                                            dis2.close();
                                            return true;
                                        }
                                    }
                                    if (crc.getValue() != entry2.mCRC32) {
                                        Log.e("LVLDL", "CRC does not match for entry: " + entry2.mFileName);
                                        Log.e("LVLDL", "In file: " + entry2.getZipFileName());
                                        if (dis2 == null) {
                                            return false;
                                        }
                                        dis2.close();
                                        return false;
                                    }
                                    if (dis2 != null) {
                                        dis2.close();
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    dis = dis2;
                                    if (dis != null) {
                                        dis.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    }
                    i = i2 + 1;
                } catch (IOException e) {
                    e.printStackTrace();
                    return false;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onProgressUpdate(DownloadProgressInfo... values) {
            FVDownloadExpansionActivity.this.onDownloadProgress(values[0]);
            super.onProgressUpdate((Object[]) values);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Boolean result) {
            if (result.booleanValue()) {
                FVDownloadExpansionActivity.this.mDashboard.setVisibility(0);
                FVDownloadExpansionActivity.this.mCellMessage.setVisibility(8);
                FVDownloadExpansionActivity.this.mStatusText.setText(2131296770);
                Intent intent1 = new Intent(FVDownloadExpansionActivity.this, (Class<?>) FVHomeActivity.class);
                FVDownloadExpansionActivity.this.startActivity(intent1);
                FVDownloadExpansionActivity.this.finish();
                FVDownloadExpansionActivity.this.mPauseButton.setText(17039370);
            } else {
                FVDownloadExpansionActivity.this.mDashboard.setVisibility(0);
                FVDownloadExpansionActivity.this.mCellMessage.setVisibility(8);
                FVDownloadExpansionActivity.this.mStatusText.setText(2131296771);
                FVDownloadExpansionActivity.this.mPauseButton.setText(17039360);
                FVDownloadExpansionActivity.this.finish();
            }
            super.onPostExecute(result);
        }
    }

    void validateXAPKZipFiles() {
        AsyncTask<Object, DownloadProgressInfo, Boolean> validationTask = new AsyncTaskC05711();
        validationTask.execute(new Object());
    }

    private void initializeDownloadUI() {
        this.mDownloaderClientStub = DownloaderClientMarshaller.CreateStub(this, DownloadExpansionService.class);
        setContentView(2130968622);
        this.mPB = (ProgressBar) findViewById(2131755232);
        this.mStatusText = (TextView) findViewById(2131755250);
        this.mProgressFraction = (TextView) findViewById(2131755252);
        this.mProgressPercent = (TextView) findViewById(2131755253);
        this.mAverageSpeed = (TextView) findViewById(2131755254);
        this.mTimeRemaining = (TextView) findViewById(2131755255);
        this.mDashboard = findViewById(2131755251);
        this.mCellMessage = findViewById(2131755258);
        this.mPauseButton = (Button) findViewById(2131755256);
        this.mWiFiSettingsButton = (Button) findViewById(2131755263);
        this.mPauseButton.setOnClickListener(new ViewOnClickListenerC05722());
        this.mWiFiSettingsButton.setOnClickListener(new ViewOnClickListenerC05733());
        Button resumeOnCell = (Button) findViewById(2131755262);
        resumeOnCell.setOnClickListener(new ViewOnClickListenerC05744());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVDownloadExpansionActivity$2 */
    class ViewOnClickListenerC05722 implements View.OnClickListener {
        ViewOnClickListenerC05722() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (FVDownloadExpansionActivity.this.mStatePaused) {
                FVDownloadExpansionActivity.this.mRemoteService.requestContinueDownload();
            } else {
                FVDownloadExpansionActivity.this.mRemoteService.requestPauseDownload();
            }
            FVDownloadExpansionActivity.this.setButtonPausedState(!FVDownloadExpansionActivity.this.mStatePaused);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVDownloadExpansionActivity$3 */
    class ViewOnClickListenerC05733 implements View.OnClickListener {
        ViewOnClickListenerC05733() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            FVDownloadExpansionActivity.this.startActivity(new Intent("android.settings.WIFI_SETTINGS"));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVDownloadExpansionActivity$4 */
    class ViewOnClickListenerC05744 implements View.OnClickListener {
        ViewOnClickListenerC05744() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            FVDownloadExpansionActivity.this.mRemoteService.setDownloadFlags(1);
            FVDownloadExpansionActivity.this.mRemoteService.requestContinueDownload();
            FVDownloadExpansionActivity.this.mCellMessage.setVisibility(8);
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.mContext = this;
        initializeDownloadUI();
        if (!LocalResourceManager.expansionFilesDelivered(this)) {
            try {
                Intent launchIntent = getIntent();
                Intent intentToLaunchThisActivityFromNotification = new Intent(this, getClass());
                intentToLaunchThisActivityFromNotification.setFlags(335544320);
                intentToLaunchThisActivityFromNotification.setAction(launchIntent.getAction());
                if (launchIntent.getCategories() != null) {
                    for (String category : launchIntent.getCategories()) {
                        intentToLaunchThisActivityFromNotification.addCategory(category);
                    }
                }
                PendingIntent pendingIntent = PendingIntent.getActivity(this, 0, intentToLaunchThisActivityFromNotification, 134217728);
                int startResult = DownloaderClientMarshaller.startDownloadServiceIfRequired(this, pendingIntent, (Class<?>) DownloadExpansionService.class);
                if (startResult != 0) {
                    initializeDownloadUI();
                    return;
                }
                return;
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("LVLDownloader", "Cannot find own package! MAYDAY!");
                e.printStackTrace();
                return;
            }
        }
        validateXAPKZipFiles();
    }

    private void skipDownloadExpansion() {
        if (this.skipDialog == null) {
            this.skipDialog = new AlertDialog.Builder(this).setTitle("Download expansion file failed.").setMessage("would you skip download it,this may cause some resource unavailable").setNegativeButton("exit app", new DialogInterfaceOnClickListenerC05766()).setPositiveButton("skip", new DialogInterfaceOnClickListenerC05755()).create();
        }
        if (this.showSkip) {
            this.skipDialog.show();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVDownloadExpansionActivity$6 */
    class DialogInterfaceOnClickListenerC05766 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC05766() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (FVDownloadExpansionActivity.this.skipDialog != null) {
                FVDownloadExpansionActivity.this.skipDialog.dismiss();
            }
            FVDownloadExpansionActivity.this.finish();
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.activity.FVDownloadExpansionActivity$5 */
    class DialogInterfaceOnClickListenerC05755 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC05755() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (FVDownloadExpansionActivity.this.skipDialog != null) {
                FVDownloadExpansionActivity.this.skipDialog.dismiss();
            }
            Intent intent = new Intent(FVDownloadExpansionActivity.this, (Class<?>) FVHomeActivity.class);
            FVDownloadExpansionActivity.this.startActivity(intent);
            FVDownloadExpansionActivity.this.finish();
        }
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        this.showSkip = true;
        if (this.mDownloaderClientStub != null) {
            this.mDownloaderClientStub.connect(this);
        }
        super.onStart();
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        this.showSkip = false;
        if (this.mDownloaderClientStub != null) {
            this.mDownloaderClientStub.disconnect(this);
        }
        super.onStop();
    }

    @Override // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onServiceConnected(Messenger m) {
        this.mRemoteService = DownloaderServiceMarshaller.CreateProxy(m);
        this.mRemoteService.onClientUpdated(this.mDownloaderClientStub.getMessenger());
    }

    @Override // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadStateChanged(int newState) {
        boolean paused;
        boolean indeterminate;
        setState(newState);
        boolean showDashboard = true;
        boolean showCellMessage = false;
        switch (newState) {
            case 1:
                paused = false;
                indeterminate = true;
                break;
            case 2:
            case 3:
                showDashboard = true;
                paused = false;
                indeterminate = true;
                break;
            case 4:
                paused = false;
                showDashboard = true;
                indeterminate = false;
                break;
            case 5:
                validateXAPKZipFiles();
                return;
            case 6:
            case 10:
            case 11:
            case 13:
            case 17:
            default:
                paused = true;
                indeterminate = true;
                showDashboard = true;
                break;
            case 7:
                paused = true;
                indeterminate = false;
                break;
            case 8:
            case 9:
                showDashboard = false;
                paused = true;
                indeterminate = false;
                showCellMessage = true;
                break;
            case 12:
            case 14:
                paused = true;
                indeterminate = false;
                break;
            case 15:
            case 16:
            case 18:
            case 19:
                paused = true;
                showDashboard = false;
                indeterminate = false;
                break;
        }
        int newDashboardVisibility = showDashboard ? 0 : 8;
        if (this.mDashboard.getVisibility() != newDashboardVisibility) {
            this.mDashboard.setVisibility(newDashboardVisibility);
        }
        int cellMessageVisibility = showCellMessage ? 0 : 8;
        if (this.mCellMessage.getVisibility() != cellMessageVisibility) {
            this.mCellMessage.setVisibility(cellMessageVisibility);
        }
        this.mPB.setIndeterminate(indeterminate);
        setButtonPausedState(paused);
    }

    @Override // com.google.android.vending.expansion.downloader.IDownloaderClient
    public void onDownloadProgress(DownloadProgressInfo progress) {
        this.mAverageSpeed.setText(getString(2131296912, new Object[]{Helpers.getSpeedString(progress.mCurrentSpeed)}));
        this.mTimeRemaining.setText(getString(2131297016, new Object[]{Helpers.getTimeRemaining(progress.mTimeRemaining)}));
        progress.mOverallTotal = progress.mOverallTotal;
        this.mPB.setMax((int) (progress.mOverallTotal >> 8));
        this.mPB.setProgress((int) (progress.mOverallProgress >> 8));
        this.mProgressPercent.setText(Long.toString((progress.mOverallProgress * 100) / progress.mOverallTotal) + "%");
        this.mProgressFraction.setText(Helpers.getDownloadProgressString(progress.mOverallProgress, progress.mOverallTotal));
    }

    @Override // android.support.v7.app.AppCompatActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        this.mCancelValidation = true;
        super.onDestroy();
    }
}
