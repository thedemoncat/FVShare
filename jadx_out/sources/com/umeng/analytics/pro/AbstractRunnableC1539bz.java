package com.umeng.analytics.pro;

/* JADX INFO: renamed from: com.umeng.analytics.pro.bz */
/* JADX INFO: compiled from: SafeRunnable.java */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractRunnableC1539bz implements Runnable {
    /* JADX INFO: renamed from: a */
    public abstract void mo99a();

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo99a();
        } catch (Throwable th) {
            if (th != null) {
                th.printStackTrace();
            }
        }
    }
}
