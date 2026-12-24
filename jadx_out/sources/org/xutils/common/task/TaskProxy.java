package org.xutils.common.task;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.Executor;
import org.xutils.C1821x;
import org.xutils.common.Callback;
import org.xutils.common.util.LogUtil;

/* JADX INFO: loaded from: classes51.dex */
class TaskProxy<ResultType> extends AbsTask<ResultType> {
    private static final int MSG_WHAT_BASE = 1000000000;
    private static final int MSG_WHAT_ON_CANCEL = 1000000006;
    private static final int MSG_WHAT_ON_ERROR = 1000000004;
    private static final int MSG_WHAT_ON_FINISHED = 1000000007;
    private static final int MSG_WHAT_ON_START = 1000000002;
    private static final int MSG_WHAT_ON_SUCCESS = 1000000003;
    private static final int MSG_WHAT_ON_UPDATE = 1000000005;
    private static final int MSG_WHAT_ON_WAITING = 1000000001;
    private volatile boolean callOnCanceled;
    private volatile boolean callOnFinished;
    private final Executor executor;
    private final AbsTask<ResultType> task;
    static final InternalHandler sHandler = new InternalHandler(null);
    static final PriorityExecutor sDefaultExecutor = new PriorityExecutor(true);

    TaskProxy(AbsTask<ResultType> task) {
        super(task);
        this.callOnCanceled = false;
        this.callOnFinished = false;
        this.task = task;
        this.task.setTaskProxy(this);
        setTaskProxy(null);
        Executor taskExecutor = task.getExecutor();
        this.executor = taskExecutor == null ? sDefaultExecutor : taskExecutor;
    }

    @Override // org.xutils.common.task.AbsTask
    protected final ResultType doBackground() throws Throwable {
        onWaiting();
        PriorityRunnable runnable = new PriorityRunnable(this.task.getPriority(), new RunnableC18001());
        this.executor.execute(runnable);
        return null;
    }

    /* JADX INFO: renamed from: org.xutils.common.task.TaskProxy$1 */
    class RunnableC18001 implements Runnable {
        RunnableC18001() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (TaskProxy.this.callOnCanceled || TaskProxy.this.isCancelled()) {
                        throw new Callback.CancelledException("");
                    }
                    TaskProxy.this.onStarted();
                    if (TaskProxy.this.isCancelled()) {
                        throw new Callback.CancelledException("");
                    }
                    TaskProxy.this.task.setResult(TaskProxy.this.task.doBackground());
                    TaskProxy.this.setResult(TaskProxy.this.task.getResult());
                    if (TaskProxy.this.isCancelled()) {
                        throw new Callback.CancelledException("");
                    }
                    TaskProxy.this.onSuccess(TaskProxy.this.task.getResult());
                    TaskProxy.this.onFinished();
                } catch (Callback.CancelledException cex) {
                    TaskProxy.this.onCancelled(cex);
                    TaskProxy.this.onFinished();
                } catch (Throwable ex) {
                    TaskProxy.this.onError(ex, false);
                    TaskProxy.this.onFinished();
                }
            } catch (Throwable th) {
                TaskProxy.this.onFinished();
                throw th;
            }
        }
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onWaiting() {
        setState(AbsTask.State.WAITING);
        sHandler.obtainMessage(1000000001, this).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onStarted() {
        setState(AbsTask.State.STARTED);
        sHandler.obtainMessage(1000000002, this).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onSuccess(ResultType result) {
        setState(AbsTask.State.SUCCESS);
        sHandler.obtainMessage(1000000003, this).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onError(Throwable ex, boolean isCallbackError) {
        setState(AbsTask.State.ERROR);
        sHandler.obtainMessage(1000000004, new ArgsObj(this, ex)).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onUpdate(int flag, Object... args) {
        sHandler.obtainMessage(1000000005, flag, flag, new ArgsObj(this, args)).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onCancelled(Callback.CancelledException cex) {
        setState(AbsTask.State.CANCELLED);
        sHandler.obtainMessage(1000000006, new ArgsObj(this, cex)).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    protected void onFinished() {
        sHandler.obtainMessage(1000000007, this).sendToTarget();
    }

    @Override // org.xutils.common.task.AbsTask
    final void setState(AbsTask.State state) {
        super.setState(state);
        this.task.setState(state);
    }

    @Override // org.xutils.common.task.AbsTask
    public final Priority getPriority() {
        return this.task.getPriority();
    }

    @Override // org.xutils.common.task.AbsTask
    public final Executor getExecutor() {
        return this.executor;
    }

    private static class ArgsObj {
        final Object[] args;
        final TaskProxy taskProxy;

        public ArgsObj(TaskProxy taskProxy, Object... args) {
            this.taskProxy = taskProxy;
            this.args = args;
        }
    }

    static final class InternalHandler extends Handler {
        static final /* synthetic */ boolean $assertionsDisabled;

        static {
            $assertionsDisabled = !TaskProxy.class.desiredAssertionStatus();
        }

        /* synthetic */ InternalHandler(RunnableC18001 x0) {
            this();
        }

        private InternalHandler() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.obj == null) {
                throw new IllegalArgumentException("msg must not be null");
            }
            TaskProxy taskProxy = null;
            Object[] args = null;
            if (msg.obj instanceof TaskProxy) {
                taskProxy = (TaskProxy) msg.obj;
            } else if (msg.obj instanceof ArgsObj) {
                ArgsObj argsObj = (ArgsObj) msg.obj;
                taskProxy = argsObj.taskProxy;
                args = argsObj.args;
            }
            if (taskProxy != null) {
                try {
                    switch (msg.what) {
                        case 1000000001:
                            taskProxy.task.onWaiting();
                            return;
                        case 1000000002:
                            taskProxy.task.onStarted();
                            return;
                        case 1000000003:
                            taskProxy.task.onSuccess(taskProxy.getResult());
                            return;
                        case 1000000004:
                            if (!$assertionsDisabled && args == null) {
                                throw new AssertionError();
                            }
                            Throwable throwable = (Throwable) args[0];
                            LogUtil.m1252d(throwable.getMessage(), throwable);
                            taskProxy.task.onError(throwable, false);
                            return;
                        case 1000000005:
                            taskProxy.task.onUpdate(msg.arg1, args);
                            return;
                        case 1000000006:
                            if (!taskProxy.callOnCanceled) {
                                taskProxy.callOnCanceled = true;
                                if (!$assertionsDisabled && args == null) {
                                    throw new AssertionError();
                                }
                                taskProxy.task.onCancelled((Callback.CancelledException) args[0]);
                                return;
                            }
                            return;
                        case 1000000007:
                            if (!taskProxy.callOnFinished) {
                                taskProxy.callOnFinished = true;
                                taskProxy.task.onFinished();
                                return;
                            }
                            return;
                        default:
                            return;
                    }
                } catch (Throwable ex) {
                    taskProxy.setState(AbsTask.State.ERROR);
                    if (msg.what != 1000000004) {
                        taskProxy.task.onError(ex, true);
                        return;
                    } else {
                        if (C1821x.isDebug()) {
                            throw new RuntimeException(ex);
                        }
                        return;
                    }
                }
            }
            throw new RuntimeException("msg.obj not instanceof TaskProxy");
        }
    }
}
