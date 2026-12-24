package com.umeng.analytics.pro;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bx */
/* JADX INFO: compiled from: QueuedWork.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1537bx {

    /* JADX INFO: renamed from: a */
    private static List<WeakReference<ScheduledFuture<?>>> f680a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private static ExecutorService f681b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: c */
    private static long f682c = 5;

    /* JADX INFO: renamed from: d */
    private static ScheduledExecutorService f683d = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: a */
    public static void m785a(Runnable runnable) {
        if (f681b.isShutdown()) {
            f681b = Executors.newSingleThreadExecutor();
        }
        f681b.execute(runnable);
    }

    /* JADX INFO: renamed from: a */
    public static void m784a() {
        try {
            Iterator<WeakReference<ScheduledFuture<?>>> it = f680a.iterator();
            while (it.hasNext()) {
                ScheduledFuture<?> scheduledFuture = it.next().get();
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
            }
            f680a.clear();
            if (!f681b.isShutdown()) {
                f681b.shutdown();
            }
            if (!f683d.isShutdown()) {
                f683d.shutdown();
            }
            f681b.awaitTermination(f682c, TimeUnit.SECONDS);
            f683d.awaitTermination(f682c, TimeUnit.SECONDS);
        } catch (Exception e) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m787b(Runnable runnable) {
        if (f683d.isShutdown()) {
            f683d = Executors.newSingleThreadScheduledExecutor();
        }
        f683d.execute(runnable);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m786a(Runnable runnable, long j) {
        if (f683d.isShutdown()) {
            f683d = Executors.newSingleThreadScheduledExecutor();
        }
        f680a.add(new WeakReference<>(f683d.schedule(runnable, j, TimeUnit.MILLISECONDS)));
    }

    /* JADX INFO: renamed from: c */
    public static synchronized void m788c(Runnable runnable) {
        if (f683d.isShutdown()) {
            f683d = Executors.newSingleThreadScheduledExecutor();
        }
        try {
            f683d.submit(runnable).get(5L, TimeUnit.SECONDS);
        } catch (Exception e) {
        }
    }
}
