package org.xutils.view;

import android.app.Activity;
import android.view.View;

/* JADX INFO: loaded from: classes51.dex */
final class ViewFinder {
    private Activity activity;
    private View view;

    public ViewFinder(View view) {
        this.view = view;
    }

    public ViewFinder(Activity activity) {
        this.activity = activity;
    }

    public View findViewById(int id) {
        if (this.view != null) {
            return this.view.findViewById(id);
        }
        if (this.activity != null) {
            return this.activity.findViewById(id);
        }
        return null;
    }

    public View findViewByInfo(ViewInfo info) {
        return findViewById(info.value, info.parentId);
    }

    public View findViewById(int id, int pid) {
        View pView = null;
        if (pid > 0) {
            pView = findViewById(pid);
        }
        if (pView != null) {
            View view = pView.findViewById(id);
            return view;
        }
        View view2 = findViewById(id);
        return view2;
    }
}
