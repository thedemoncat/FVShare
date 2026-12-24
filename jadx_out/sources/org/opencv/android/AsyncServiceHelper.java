package org.opencv.android;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.io.File;
import java.util.StringTokenizer;
import org.opencv.core.Core;
import org.opencv.engine.OpenCVEngineInterface;

/* JADX INFO: loaded from: classes33.dex */
class AsyncServiceHelper {
    protected static final int MINIMUM_ENGINE_VERSION = 2;
    protected static final String OPEN_CV_SERVICE_URL = "market://details?id=org.opencv.engine";
    protected static final String TAG = "OpenCVManager/Helper";
    protected Context mAppContext;
    protected OpenCVEngineInterface mEngineService;
    protected String mOpenCVersion;
    protected ServiceConnection mServiceConnection = new ServiceConnectionC17763();
    protected LoaderCallbackInterface mUserAppCallback;
    protected static boolean mServiceInstallationProgress = false;
    protected static boolean mLibraryInstallationProgress = false;

    public static boolean initOpenCV(String Version, Context AppContext, LoaderCallbackInterface Callback) {
        AsyncServiceHelper helper = new AsyncServiceHelper(Version, AppContext, Callback);
        Intent intent = new Intent("org.opencv.engine.BIND");
        intent.setPackage("org.opencv.engine");
        if (AppContext.bindService(intent, helper.mServiceConnection, 1)) {
            return true;
        }
        AppContext.unbindService(helper.mServiceConnection);
        InstallService(AppContext, Callback);
        return false;
    }

    protected AsyncServiceHelper(String Version, Context AppContext, LoaderCallbackInterface Callback) {
        this.mOpenCVersion = Version;
        this.mUserAppCallback = Callback;
        this.mAppContext = AppContext;
    }

    protected static boolean InstallServiceQuiet(Context context) {
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("market://details?id=org.opencv.engine"));
            intent.addFlags(268435456);
            context.startActivity(intent);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    protected static void InstallService(Context AppContext, LoaderCallbackInterface Callback) {
        if (!mServiceInstallationProgress) {
            Log.d("OpenCVManager/Helper", "Request new service installation");
            InstallCallbackInterface InstallQuery = new C17741(Callback, AppContext);
            Callback.onPackageInstall(0, InstallQuery);
        } else {
            Log.d("OpenCVManager/Helper", "Waiting current installation process");
            InstallCallbackInterface WaitQuery = new C17752(Callback, AppContext);
            Callback.onPackageInstall(1, WaitQuery);
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.AsyncServiceHelper$1 */
    static class C17741 implements InstallCallbackInterface {
        private LoaderCallbackInterface mUserAppCallback;
        final /* synthetic */ Context val$AppContext;
        final /* synthetic */ LoaderCallbackInterface val$Callback;

        C17741(LoaderCallbackInterface loaderCallbackInterface, Context context) {
            this.val$Callback = loaderCallbackInterface;
            this.val$AppContext = context;
            this.mUserAppCallback = this.val$Callback;
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public String getPackageName() {
            return "OpenCV Manager";
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void install() {
            Log.d("OpenCVManager/Helper", "Trying to install OpenCV Manager via Google Play");
            boolean result = AsyncServiceHelper.InstallServiceQuiet(this.val$AppContext);
            if (result) {
                AsyncServiceHelper.mServiceInstallationProgress = true;
                Log.d("OpenCVManager/Helper", "Package installation started");
                return;
            }
            Log.d("OpenCVManager/Helper", "OpenCV package was not installed!");
            Log.d("OpenCVManager/Helper", "Init finished with status 2");
            Log.d("OpenCVManager/Helper", "Unbind from service");
            Log.d("OpenCVManager/Helper", "Calling using callback");
            this.mUserAppCallback.onManagerConnected(2);
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void cancel() {
            Log.d("OpenCVManager/Helper", "OpenCV library installation was canceled");
            Log.d("OpenCVManager/Helper", "Init finished with status 3");
            Log.d("OpenCVManager/Helper", "Calling using callback");
            this.mUserAppCallback.onManagerConnected(3);
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void wait_install() {
            Log.e("OpenCVManager/Helper", "Instalation was not started! Nothing to wait!");
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.AsyncServiceHelper$2 */
    static class C17752 implements InstallCallbackInterface {
        private LoaderCallbackInterface mUserAppCallback;
        final /* synthetic */ Context val$AppContext;
        final /* synthetic */ LoaderCallbackInterface val$Callback;

        C17752(LoaderCallbackInterface loaderCallbackInterface, Context context) {
            this.val$Callback = loaderCallbackInterface;
            this.val$AppContext = context;
            this.mUserAppCallback = this.val$Callback;
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public String getPackageName() {
            return "OpenCV Manager";
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void install() {
            Log.e("OpenCVManager/Helper", "Nothing to install we just wait current installation");
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void cancel() {
            Log.d("OpenCVManager/Helper", "Wating for OpenCV canceled by user");
            AsyncServiceHelper.mServiceInstallationProgress = false;
            Log.d("OpenCVManager/Helper", "Init finished with status 3");
            Log.d("OpenCVManager/Helper", "Calling using callback");
            this.mUserAppCallback.onManagerConnected(3);
        }

        @Override // org.opencv.android.InstallCallbackInterface
        public void wait_install() {
            AsyncServiceHelper.InstallServiceQuiet(this.val$AppContext);
        }
    }

    /* JADX INFO: renamed from: org.opencv.android.AsyncServiceHelper$3 */
    class ServiceConnectionC17763 implements ServiceConnection {
        ServiceConnectionC17763() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName className, IBinder service) {
            int status;
            Log.d("OpenCVManager/Helper", "Service connection created");
            AsyncServiceHelper.this.mEngineService = OpenCVEngineInterface.Stub.asInterface(service);
            if (AsyncServiceHelper.this.mEngineService == null) {
                Log.d("OpenCVManager/Helper", "OpenCV Manager Service connection fails. May be service was not installed?");
                AsyncServiceHelper.InstallService(AsyncServiceHelper.this.mAppContext, AsyncServiceHelper.this.mUserAppCallback);
                return;
            }
            AsyncServiceHelper.mServiceInstallationProgress = false;
            try {
                if (AsyncServiceHelper.this.mEngineService.getEngineVersion() < 2) {
                    Log.d("OpenCVManager/Helper", "Init finished with status 4");
                    Log.d("OpenCVManager/Helper", "Unbind from service");
                    AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                    Log.d("OpenCVManager/Helper", "Calling using callback");
                    AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(4);
                    return;
                }
                Log.d("OpenCVManager/Helper", "Trying to get library path");
                String path = AsyncServiceHelper.this.mEngineService.getLibPathByVersion(AsyncServiceHelper.this.mOpenCVersion);
                if (path == null || path.length() == 0) {
                    if (!AsyncServiceHelper.mLibraryInstallationProgress) {
                        InstallCallbackInterface InstallQuery = new AnonymousClass1();
                        AsyncServiceHelper.this.mUserAppCallback.onPackageInstall(0, InstallQuery);
                        return;
                    } else {
                        InstallCallbackInterface WaitQuery = new AnonymousClass2();
                        AsyncServiceHelper.this.mUserAppCallback.onPackageInstall(1, WaitQuery);
                        return;
                    }
                }
                Log.d("OpenCVManager/Helper", "Trying to get library list");
                AsyncServiceHelper.mLibraryInstallationProgress = false;
                String libs = AsyncServiceHelper.this.mEngineService.getLibraryList(AsyncServiceHelper.this.mOpenCVersion);
                Log.d("OpenCVManager/Helper", "Library list: \"" + libs + "\"");
                Log.d("OpenCVManager/Helper", "First attempt to load libs");
                if (AsyncServiceHelper.this.initOpenCVLibs(path, libs)) {
                    Log.d("OpenCVManager/Helper", "First attempt to load libs is OK");
                    String eol = System.getProperty("line.separator");
                    for (String str : Core.getBuildInformation().split(eol)) {
                        Log.i("OpenCVManager/Helper", str);
                    }
                    status = 0;
                } else {
                    Log.d("OpenCVManager/Helper", "First attempt to load libs fails");
                    status = 255;
                }
                Log.d("OpenCVManager/Helper", "Init finished with status " + status);
                Log.d("OpenCVManager/Helper", "Unbind from service");
                AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                Log.d("OpenCVManager/Helper", "Calling using callback");
                AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(status);
            } catch (RemoteException e) {
                e.printStackTrace();
                Log.d("OpenCVManager/Helper", "Init finished with status 255");
                Log.d("OpenCVManager/Helper", "Unbind from service");
                AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                Log.d("OpenCVManager/Helper", "Calling using callback");
                AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(255);
            }
        }

        /* JADX INFO: renamed from: org.opencv.android.AsyncServiceHelper$3$1, reason: invalid class name */
        class AnonymousClass1 implements InstallCallbackInterface {
            AnonymousClass1() {
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public String getPackageName() {
                return "OpenCV library";
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void install() {
                Log.d("OpenCVManager/Helper", "Trying to install OpenCV lib via Google Play");
                try {
                    if (AsyncServiceHelper.this.mEngineService.installVersion(AsyncServiceHelper.this.mOpenCVersion)) {
                        AsyncServiceHelper.mLibraryInstallationProgress = true;
                        Log.d("OpenCVManager/Helper", "Package installation statred");
                        Log.d("OpenCVManager/Helper", "Unbind from service");
                        AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                    } else {
                        Log.d("OpenCVManager/Helper", "OpenCV package was not installed!");
                        Log.d("OpenCVManager/Helper", "Init finished with status 2");
                        Log.d("OpenCVManager/Helper", "Unbind from service");
                        AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                        Log.d("OpenCVManager/Helper", "Calling using callback");
                        AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(2);
                    }
                } catch (RemoteException e) {
                    e.printStackTrace();
                    Log.d("OpenCVManager/Helper", "Init finished with status 255");
                    Log.d("OpenCVManager/Helper", "Unbind from service");
                    AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                    Log.d("OpenCVManager/Helper", "Calling using callback");
                    AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(255);
                }
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void cancel() {
                Log.d("OpenCVManager/Helper", "OpenCV library installation was canceled");
                Log.d("OpenCVManager/Helper", "Init finished with status 3");
                Log.d("OpenCVManager/Helper", "Unbind from service");
                AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                Log.d("OpenCVManager/Helper", "Calling using callback");
                AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(3);
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void wait_install() {
                Log.e("OpenCVManager/Helper", "Instalation was not started! Nothing to wait!");
            }
        }

        /* JADX INFO: renamed from: org.opencv.android.AsyncServiceHelper$3$2, reason: invalid class name */
        class AnonymousClass2 implements InstallCallbackInterface {
            AnonymousClass2() {
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public String getPackageName() {
                return "OpenCV library";
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void install() {
                Log.e("OpenCVManager/Helper", "Nothing to install we just wait current installation");
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void cancel() {
                Log.d("OpenCVManager/Helper", "OpenCV library installation was canceled");
                AsyncServiceHelper.mLibraryInstallationProgress = false;
                Log.d("OpenCVManager/Helper", "Init finished with status 3");
                Log.d("OpenCVManager/Helper", "Unbind from service");
                AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                Log.d("OpenCVManager/Helper", "Calling using callback");
                AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(3);
            }

            @Override // org.opencv.android.InstallCallbackInterface
            public void wait_install() {
                Log.d("OpenCVManager/Helper", "Waiting for current installation");
                try {
                    if (!AsyncServiceHelper.this.mEngineService.installVersion(AsyncServiceHelper.this.mOpenCVersion)) {
                        Log.d("OpenCVManager/Helper", "OpenCV package was not installed!");
                        Log.d("OpenCVManager/Helper", "Init finished with status 2");
                        Log.d("OpenCVManager/Helper", "Calling using callback");
                        AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(2);
                    } else {
                        Log.d("OpenCVManager/Helper", "Wating for package installation");
                    }
                    Log.d("OpenCVManager/Helper", "Unbind from service");
                    AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                } catch (RemoteException e) {
                    e.printStackTrace();
                    Log.d("OpenCVManager/Helper", "Init finished with status 255");
                    Log.d("OpenCVManager/Helper", "Unbind from service");
                    AsyncServiceHelper.this.mAppContext.unbindService(AsyncServiceHelper.this.mServiceConnection);
                    Log.d("OpenCVManager/Helper", "Calling using callback");
                    AsyncServiceHelper.this.mUserAppCallback.onManagerConnected(255);
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName className) {
            AsyncServiceHelper.this.mEngineService = null;
        }
    }

    private boolean loadLibrary(String AbsPath) {
        Log.d("OpenCVManager/Helper", "Trying to load library " + AbsPath);
        try {
            System.load(AbsPath);
            Log.d("OpenCVManager/Helper", "OpenCV libs init was ok!");
            return true;
        } catch (UnsatisfiedLinkError e) {
            Log.d("OpenCVManager/Helper", "Cannot load library \"" + AbsPath + "\"");
            e.printStackTrace();
            boolean result = true & false;
            return result;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean initOpenCVLibs(String Path, String Libs) {
        Log.d("OpenCVManager/Helper", "Trying to init OpenCV libs");
        if (Path != null && Path.length() != 0) {
            boolean result = true;
            if (Libs != null && Libs.length() != 0) {
                Log.d("OpenCVManager/Helper", "Trying to load libs by dependency list");
                StringTokenizer splitter = new StringTokenizer(Libs, ";");
                while (splitter.hasMoreTokens()) {
                    String AbsLibraryPath = Path + File.separator + splitter.nextToken();
                    result &= loadLibrary(AbsLibraryPath);
                }
                return result;
            }
            String AbsLibraryPath2 = Path + File.separator + "libopencv_java3.so";
            boolean result2 = true & loadLibrary(AbsLibraryPath2);
            return result2;
        }
        Log.d("OpenCVManager/Helper", "Library path \"" + Path + "\" is empty");
        return false;
    }
}
