package org.mp4parser.aspectj.runtime.internal.cflowstack;

/* JADX INFO: loaded from: classes16.dex */
public interface ThreadCounter {
    void dec();

    void inc();

    boolean isNotZero();

    void removeThreadCounter();
}
