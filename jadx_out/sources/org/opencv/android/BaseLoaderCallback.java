package org.opencv.android;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.util.Log;

/* JADX INFO: loaded from: classes33.dex */
public abstract class BaseLoaderCallback implements LoaderCallbackInterface {
    private static final String TAG = "OpenCVLoader/BaseLoaderCallback";
    protected Context mAppContext;

    public BaseLoaderCallback(Context AppContext) {
        this.mAppContext = AppContext;
    }

    @Override // org.opencv.android.LoaderCallbackInterface
    public void onManagerConnected(int status) {
        switch (status) {
            case 0:
                break;
            case 1:
            default:
                Log.e("OpenCVLoader/BaseLoaderCallback", "OpenCV loading failed!");
                AlertDialog InitFailedDialog = new AlertDialog.Builder(this.mAppContext).create();
                InitFailedDialog.setTitle("OpenCV error");
                InitFailedDialog.setMessage("OpenCV was not initialised correctly. Application will be shut down");
                InitFailedDialog.setCancelable(false);
                InitFailedDialog.setButton(-1, "OK", new DialogInterfaceOnClickListenerC17793());
                InitFailedDialog.show();
                break;
            case 2:
                Log.e("OpenCVLoader/BaseLoaderCallback", "Package installation failed!");
                AlertDialog MarketErrorMessage = new AlertDialog.Builder(this.mAppContext).create();
                MarketErrorMessage.setTitle("OpenCV Manager");
                MarketErrorMessage.setMessage("Package installation failed!");
                MarketErrorMessage.setCancelable(false);
                MarketErrorMessage.setButton(-1, "OK", new DialogInterfaceOnClickListenerC17771());
                MarketErrorMessage.show();
                break;
            case 3:
                Log.d("OpenCVLoader/BaseLoaderCallback", "OpenCV library instalation was canceled by user");
                finish();
                break;
            case 4:
                Log.d("OpenCVLoader/BaseLoaderCallback", "OpenCV Manager Service is uncompatible with this app!");
                AlertDialog IncomatibilityMessage = new AlertDialog.Builder(this.mAppContext).create();
                IncomatibilityMessage.setTitle("OpenCV Manager");
                IncomatibilityMessage.setMessage("OpenCV Manager service is incompatible with this app. Try to update it via Google Play.");
                IncomatibilityMessage.setCancelable(false);
                IncomatibilityMessage.setButton(-1, "OK", new DialogInterfaceOnClickListenerC17782());
                IncomatibilityMessage.show();
                break;
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.BaseLoaderCallback$1 */
    class DialogInterfaceOnClickListenerC17771 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC17771() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BaseLoaderCallback.this.finish();
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.BaseLoaderCallback$2 */
    class DialogInterfaceOnClickListenerC17782 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC17782() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BaseLoaderCallback.this.finish();
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.BaseLoaderCallback$3 */
    class DialogInterfaceOnClickListenerC17793 implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC17793() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            BaseLoaderCallback.this.finish();
        }
    }

    @Override // org.opencv.android.LoaderCallbackInterface
    public void onPackageInstall(int operation, InstallCallbackInterface callback) {
        switch (operation) {
            case 0:
                AlertDialog InstallMessage = new AlertDialog.Builder(this.mAppContext).create();
                InstallMessage.setTitle("Package not found");
                InstallMessage.setMessage(callback.getPackageName() + " package was not found! Try to install it?");
                InstallMessage.setCancelable(false);
                InstallMessage.setButton(-1, "Yes", new DialogInterfaceOnClickListenerC17804(callback));
                InstallMessage.setButton(-2, "No", new DialogInterfaceOnClickListenerC17815(callback));
                InstallMessage.show();
                break;
            case 1:
                AlertDialog WaitMessage = new AlertDialog.Builder(this.mAppContext).create();
                WaitMessage.setTitle("OpenCV is not ready");
                WaitMessage.setMessage("Installation is in progress. Wait or exit?");
                WaitMessage.setCancelable(false);
                WaitMessage.setButton(-1, "Wait", new DialogInterfaceOnClickListenerC17826(callback));
                WaitMessage.setButton(-2, "Exit", new DialogInterfaceOnClickListenerC17837(callback));
                WaitMessage.show();
                break;
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.BaseLoaderCallback$4 */
    class DialogInterfaceOnClickListenerC17804 implements DialogInterface.OnClickListener {
        final /* synthetic */ InstallCallbackInterface val$callback;

        DialogInterfaceOnClickListenerC17804(InstallCallbackInterface installCallbackInterface) {
            this.val$callback = installCallbackInterface;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.val$callback.install();
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.BaseLoaderCallback$5 */
    class DialogInterfaceOnClickListenerC17815 implements DialogInterface.OnClickListener {
        final /* synthetic */ InstallCallbackInterface val$callback;

        DialogInterfaceOnClickListenerC17815(InstallCallbackInterface installCallbackInterface) {
            this.val$callback = installCallbackInterface;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.val$callback.cancel();
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.BaseLoaderCallback$6 */
    class DialogInterfaceOnClickListenerC17826 implements DialogInterface.OnClickListener {
        final /* synthetic */ InstallCallbackInterface val$callback;

        DialogInterfaceOnClickListenerC17826(InstallCallbackInterface installCallbackInterface) {
            this.val$callback = installCallbackInterface;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.val$callback.wait_install();
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.BaseLoaderCallback$7 */
    class DialogInterfaceOnClickListenerC17837 implements DialogInterface.OnClickListener {
        final /* synthetic */ InstallCallbackInterface val$callback;

        DialogInterfaceOnClickListenerC17837(InstallCallbackInterface installCallbackInterface) {
            this.val$callback = installCallbackInterface;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.val$callback.cancel();
        }
    }

    void finish() {
        ((Activity) this.mAppContext).finish();
    }
}
