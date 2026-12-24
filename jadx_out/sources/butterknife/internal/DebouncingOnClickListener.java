package butterknife.internal;

import android.view.View;

/* JADX INFO: loaded from: classes53.dex */
public abstract class DebouncingOnClickListener implements View.OnClickListener {
    private static boolean enabled = true;
    private static final Runnable ENABLE_AGAIN = new RunnableC04021();

    public abstract void doClick(View view);

    /* JADX INFO: renamed from: butterknife.internal.DebouncingOnClickListener$1 */
    static class RunnableC04021 implements Runnable {
        RunnableC04021() {
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean unused = DebouncingOnClickListener.enabled = true;
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v) {
        if (enabled) {
            enabled = false;
            v.post(ENABLE_AGAIN);
            doClick(v);
        }
    }
}
