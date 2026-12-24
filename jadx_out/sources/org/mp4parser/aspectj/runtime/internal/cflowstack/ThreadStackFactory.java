package org.mp4parser.aspectj.runtime.internal.cflowstack;

/* JADX INFO: loaded from: classes16.dex */
public interface ThreadStackFactory {
    ThreadCounter getNewThreadCounter();

    ThreadStack getNewThreadStack();
}
