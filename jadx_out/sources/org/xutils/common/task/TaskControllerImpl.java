package org.xutils.common.task;

import android.os.Looper;
import java.util.concurrent.atomic.AtomicInteger;
import org.xutils.C1821x;
import org.xutils.common.Callback;
import org.xutils.common.TaskController;
import org.xutils.common.util.LogUtil;

/* JADX INFO: loaded from: classes51.dex */
public final class TaskControllerImpl implements TaskController {
    private static volatile TaskController instance;

    private TaskControllerImpl() {
    }

    public static void registerInstance() {
        if (instance == null) {
            synchronized (TaskController.class) {
                if (instance == null) {
                    instance = new TaskControllerImpl();
                }
            }
        }
        C1821x.Ext.setTaskController(instance);
    }

    @Override // org.xutils.common.TaskController
    public <T> AbsTask<T> start(AbsTask<T> task) {
        TaskProxy<T> proxy;
        if (task instanceof TaskProxy) {
            proxy = (TaskProxy) task;
        } else {
            proxy = new TaskProxy<>(task);
        }
        try {
            proxy.doBackground();
        } catch (Throwable ex) {
            LogUtil.m1254e(ex.getMessage(), ex);
        }
        return proxy;
    }

    @Override // org.xutils.common.TaskController
    public <T> T startSync(AbsTask<T> task) throws Throwable {
        T result = null;
        try {
            try {
                try {
                    task.onWaiting();
                    task.onStarted();
                    result = task.doBackground();
                    task.onSuccess(result);
                    task.onFinished();
                } catch (Throwable ex) {
                    task.onError(ex, false);
                    throw ex;
                }
            } catch (Callback.CancelledException cex) {
                task.onCancelled(cex);
                task.onFinished();
            }
            return result;
        } catch (Throwable th) {
            task.onFinished();
            throw th;
        }
    }

    @Override // org.xutils.common.TaskController
    public <T extends AbsTask<?>> Callback.Cancelable startTasks(Callback.GroupCallback<T> groupCallback, T... tasks) {
        if (tasks == null) {
            throw new IllegalArgumentException("task must not be null");
        }
        Runnable callIfOnAllFinished = new RunnableC17971(tasks, groupCallback);
        for (T task : tasks) {
            start(new C17982(task, groupCallback, task, callIfOnAllFinished));
        }
        return new C17993(tasks);
    }

    /* JADX INFO: renamed from: org.xutils.common.task.TaskControllerImpl$1 */
    class RunnableC17971 implements Runnable {
        private final AtomicInteger count = new AtomicInteger(0);
        private final int total;
        final /* synthetic */ Callback.GroupCallback val$groupCallback;
        final /* synthetic */ AbsTask[] val$tasks;

        RunnableC17971(AbsTask[] absTaskArr, Callback.GroupCallback groupCallback) {
            this.val$tasks = absTaskArr;
            this.val$groupCallback = groupCallback;
            this.total = this.val$tasks.length;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.count.incrementAndGet() == this.total && this.val$groupCallback != null) {
                this.val$groupCallback.onAllFinished();
            }
        }
    }

    /* JADX INFO: renamed from: org.xutils.common.task.TaskControllerImpl$2 */
    class C17982 extends TaskProxy {
        final /* synthetic */ Runnable val$callIfOnAllFinished;
        final /* synthetic */ Callback.GroupCallback val$groupCallback;
        final /* synthetic */ AbsTask val$task;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C17982(AbsTask task, Callback.GroupCallback groupCallback, AbsTask absTask, Runnable runnable) {
            super(task);
            this.val$groupCallback = groupCallback;
            this.val$task = absTask;
            this.val$callIfOnAllFinished = runnable;
        }

        /* JADX INFO: renamed from: org.xutils.common.task.TaskControllerImpl$2$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C17982.this.val$groupCallback != null) {
                    C17982.this.val$groupCallback.onSuccess(C17982.this.val$task);
                }
            }
        }

        @Override // org.xutils.common.task.TaskProxy, org.xutils.common.task.AbsTask
        protected void onSuccess(Object result) {
            super.onSuccess(result);
            TaskControllerImpl.this.post(new AnonymousClass1());
        }

        /* JADX INFO: renamed from: org.xutils.common.task.TaskControllerImpl$2$2, reason: invalid class name */
        class AnonymousClass2 implements Runnable {
            final /* synthetic */ Callback.CancelledException val$cex;

            AnonymousClass2(Callback.CancelledException cancelledException) {
                this.val$cex = cancelledException;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C17982.this.val$groupCallback != null) {
                    C17982.this.val$groupCallback.onCancelled(C17982.this.val$task, this.val$cex);
                }
            }
        }

        @Override // org.xutils.common.task.TaskProxy, org.xutils.common.task.AbsTask
        protected void onCancelled(Callback.CancelledException cex) {
            super.onCancelled(cex);
            TaskControllerImpl.this.post(new AnonymousClass2(cex));
        }

        /* JADX INFO: renamed from: org.xutils.common.task.TaskControllerImpl$2$3, reason: invalid class name */
        class AnonymousClass3 implements Runnable {
            final /* synthetic */ Throwable val$ex;
            final /* synthetic */ boolean val$isCallbackError;

            AnonymousClass3(Throwable th, boolean z) {
                this.val$ex = th;
                this.val$isCallbackError = z;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C17982.this.val$groupCallback != null) {
                    C17982.this.val$groupCallback.onError(C17982.this.val$task, this.val$ex, this.val$isCallbackError);
                }
            }
        }

        @Override // org.xutils.common.task.TaskProxy, org.xutils.common.task.AbsTask
        protected void onError(Throwable ex, boolean isCallbackError) {
            super.onError(ex, isCallbackError);
            TaskControllerImpl.this.post(new AnonymousClass3(ex, isCallbackError));
        }

        /* JADX INFO: renamed from: org.xutils.common.task.TaskControllerImpl$2$4, reason: invalid class name */
        class AnonymousClass4 implements Runnable {
            AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (C17982.this.val$groupCallback != null) {
                    C17982.this.val$groupCallback.onFinished(C17982.this.val$task);
                }
                C17982.this.val$callIfOnAllFinished.run();
            }
        }

        @Override // org.xutils.common.task.TaskProxy, org.xutils.common.task.AbsTask
        protected void onFinished() {
            super.onFinished();
            TaskControllerImpl.this.post(new AnonymousClass4());
        }
    }

    /* JADX INFO: renamed from: org.xutils.common.task.TaskControllerImpl$3 */
    class C17993 implements Callback.Cancelable {
        final /* synthetic */ AbsTask[] val$tasks;

        C17993(AbsTask[] absTaskArr) {
            this.val$tasks = absTaskArr;
        }

        @Override // org.xutils.common.Callback.Cancelable
        public void cancel() {
            for (AbsTask absTask : this.val$tasks) {
                absTask.cancel();
            }
        }

        @Override // org.xutils.common.Callback.Cancelable
        public boolean isCancelled() {
            boolean isCancelled = true;
            for (AbsTask absTask : this.val$tasks) {
                if (!absTask.isCancelled()) {
                    isCancelled = false;
                }
            }
            return isCancelled;
        }
    }

    @Override // org.xutils.common.TaskController
    public void autoPost(Runnable runnable) {
        if (runnable != null) {
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                TaskProxy.sHandler.post(runnable);
            }
        }
    }

    @Override // org.xutils.common.TaskController
    public void post(Runnable runnable) {
        if (runnable != null) {
            TaskProxy.sHandler.post(runnable);
        }
    }

    @Override // org.xutils.common.TaskController
    public void postDelayed(Runnable runnable, long delayMillis) {
        if (runnable != null) {
            TaskProxy.sHandler.postDelayed(runnable, delayMillis);
        }
    }

    @Override // org.xutils.common.TaskController
    public void run(Runnable runnable) {
        if (!TaskProxy.sDefaultExecutor.isBusy()) {
            TaskProxy.sDefaultExecutor.execute(runnable);
        } else {
            new Thread(runnable).start();
        }
    }

    @Override // org.xutils.common.TaskController
    public void removeCallbacks(Runnable runnable) {
        TaskProxy.sHandler.removeCallbacks(runnable);
    }
}
