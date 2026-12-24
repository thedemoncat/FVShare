package org.xutils.common.task;

import java.util.Comparator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes51.dex */
public class PriorityExecutor implements Executor {
    private static final int CORE_POOL_SIZE = 5;
    private static final int KEEP_ALIVE = 1;
    private static final int MAXIMUM_POOL_SIZE = 256;
    private final ThreadPoolExecutor mThreadPoolExecutor;
    private static final AtomicLong SEQ_SEED = new AtomicLong(0);
    private static final ThreadFactory sThreadFactory = new ThreadFactoryC17941();
    private static final Comparator<Runnable> FIFO_CMP = new C17952();
    private static final Comparator<Runnable> FILO_CMP = new C17963();

    /* JADX INFO: renamed from: org.xutils.common.task.PriorityExecutor$1 */
    static class ThreadFactoryC17941 implements ThreadFactory {
        private final AtomicInteger mCount = new AtomicInteger(1);

        ThreadFactoryC17941() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "xTID#" + this.mCount.getAndIncrement());
        }
    }

    /* JADX INFO: renamed from: org.xutils.common.task.PriorityExecutor$2 */
    static class C17952 implements Comparator<Runnable> {
        C17952() {
        }

        @Override // java.util.Comparator
        public int compare(Runnable lhs, Runnable rhs) {
            if (!(lhs instanceof PriorityRunnable) || !(rhs instanceof PriorityRunnable)) {
                return 0;
            }
            PriorityRunnable lpr = (PriorityRunnable) lhs;
            PriorityRunnable rpr = (PriorityRunnable) rhs;
            int result = lpr.priority.ordinal() - rpr.priority.ordinal();
            return result == 0 ? (int) (lpr.SEQ - rpr.SEQ) : result;
        }
    }

    /* JADX INFO: renamed from: org.xutils.common.task.PriorityExecutor$3 */
    static class C17963 implements Comparator<Runnable> {
        C17963() {
        }

        @Override // java.util.Comparator
        public int compare(Runnable lhs, Runnable rhs) {
            if (!(lhs instanceof PriorityRunnable) || !(rhs instanceof PriorityRunnable)) {
                return 0;
            }
            PriorityRunnable lpr = (PriorityRunnable) lhs;
            PriorityRunnable rpr = (PriorityRunnable) rhs;
            int result = lpr.priority.ordinal() - rpr.priority.ordinal();
            return result == 0 ? (int) (rpr.SEQ - lpr.SEQ) : result;
        }
    }

    public PriorityExecutor(boolean fifo) {
        this(5, fifo);
    }

    public PriorityExecutor(int poolSize, boolean fifo) {
        BlockingQueue<Runnable> mPoolWorkQueue = new PriorityBlockingQueue<>(256, fifo ? FIFO_CMP : FILO_CMP);
        this.mThreadPoolExecutor = new ThreadPoolExecutor(poolSize, 256, 1L, TimeUnit.SECONDS, mPoolWorkQueue, sThreadFactory);
    }

    public int getPoolSize() {
        return this.mThreadPoolExecutor.getCorePoolSize();
    }

    public void setPoolSize(int poolSize) {
        if (poolSize > 0) {
            this.mThreadPoolExecutor.setCorePoolSize(poolSize);
        }
    }

    public ThreadPoolExecutor getThreadPoolExecutor() {
        return this.mThreadPoolExecutor;
    }

    public boolean isBusy() {
        return this.mThreadPoolExecutor.getActiveCount() >= this.mThreadPoolExecutor.getCorePoolSize();
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable instanceof PriorityRunnable) {
            ((PriorityRunnable) runnable).SEQ = SEQ_SEED.getAndIncrement();
        }
        this.mThreadPoolExecutor.execute(runnable);
    }
}
