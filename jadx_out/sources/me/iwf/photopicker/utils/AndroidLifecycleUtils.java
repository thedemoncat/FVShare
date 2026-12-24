package me.iwf.photopicker.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;

/* JADX INFO: loaded from: classes50.dex */
public class AndroidLifecycleUtils {
    public static boolean canLoadImage(Fragment fragment) {
        if (fragment == null) {
            return true;
        }
        FragmentActivity activity = fragment.getActivity();
        return canLoadImage((Activity) activity);
    }

    public static boolean canLoadImage(Context context) {
        if (context == null || !(context instanceof Activity)) {
            return true;
        }
        Activity activity = (Activity) context;
        return canLoadImage(activity);
    }

    public static boolean canLoadImage(Activity activity) {
        if (activity == null) {
            return true;
        }
        boolean destroyed = Build.VERSION.SDK_INT >= 17 && activity.isDestroyed();
        return (destroyed || activity.isFinishing()) ? false : true;
    }
}
