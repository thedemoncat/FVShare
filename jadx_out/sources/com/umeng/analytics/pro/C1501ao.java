package com.umeng.analytics.pro;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.umeng.analytics.pro.ao */
/* JADX INFO: compiled from: AutoViewPageTracker.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1501ao {

    /* JADX INFO: renamed from: a */
    public static String f354a = null;

    /* JADX INFO: renamed from: d */
    private static JSONObject f355d = new JSONObject();

    /* JADX INFO: renamed from: e */
    private Application f358e;

    /* JADX INFO: renamed from: c */
    private final Map<String, Long> f357c = new HashMap();

    /* JADX INFO: renamed from: b */
    Application.ActivityLifecycleCallbacks f356b = new AnonymousClass1();

    public C1501ao(Activity activity) {
        this.f358e = null;
        if (activity != null) {
            this.f358e = activity.getApplication();
            m227a(activity);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m227a(Activity activity) {
        this.f358e.registerActivityLifecycleCallbacks(this.f356b);
        if (f354a == null) {
            m230b(activity);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m233a() {
        if (this.f358e != null) {
            this.f358e.unregisterActivityLifecycleCallbacks(this.f356b);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m234b() {
        m232c(null);
        m233a();
    }

    /* JADX INFO: renamed from: a */
    public static void m228a(Context context) {
        JSONObject jSONObject = null;
        try {
            synchronized (f355d) {
                if (f355d.length() > 0) {
                    jSONObject = new JSONObject(f355d.toString());
                    f355d = new JSONObject();
                }
            }
            if (jSONObject != null && jSONObject.length() > 0) {
                C1606w.m1174a(context).m1185a(C1515bb.m325a(), jSONObject, C1606w.a.AUTOPAGE);
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.ao$1, reason: invalid class name */
    /* JADX INFO: compiled from: AutoViewPageTracker.java */
    class AnonymousClass1 implements Application.ActivityLifecycleCallbacks {
        AnonymousClass1() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            C1501ao.this.m230b(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            C1501ao.this.m232c(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m230b(Activity activity) {
        f354a = activity.getPackageName() + "." + activity.getLocalClassName();
        synchronized (this.f357c) {
            this.f357c.put(f354a, Long.valueOf(System.currentTimeMillis()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m232c(Activity activity) {
        long jCurrentTimeMillis = 0;
        try {
            synchronized (this.f357c) {
                if (this.f357c.containsKey(f354a)) {
                    jCurrentTimeMillis = System.currentTimeMillis() - this.f357c.get(f354a).longValue();
                    this.f357c.remove(f354a);
                }
            }
            synchronized (f355d) {
                try {
                    f355d = new JSONObject();
                    f355d.put("page_name", f354a);
                    f355d.put("duration", jCurrentTimeMillis);
                } catch (Throwable th) {
                }
            }
        } catch (Throwable th2) {
        }
    }
}
