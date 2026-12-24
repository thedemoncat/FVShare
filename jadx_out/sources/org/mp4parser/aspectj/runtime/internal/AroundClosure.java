package org.mp4parser.aspectj.runtime.internal;

import org.mp4parser.aspectj.lang.ProceedingJoinPoint;

/* JADX INFO: loaded from: classes16.dex */
public abstract class AroundClosure {
    protected int bitflags = 1048576;
    protected Object[] preInitializationState;
    protected Object[] state;

    public abstract Object run(Object[] objArr) throws Throwable;

    public AroundClosure() {
    }

    public AroundClosure(Object[] state) {
        this.state = state;
    }

    public int getFlags() {
        return this.bitflags;
    }

    public Object[] getState() {
        return this.state;
    }

    public Object[] getPreInitializationState() {
        return this.preInitializationState;
    }

    public ProceedingJoinPoint linkClosureAndJoinPoint() {
        ProceedingJoinPoint jp2 = (ProceedingJoinPoint) this.state[this.state.length - 1];
        jp2.set$AroundClosure(this);
        return jp2;
    }

    public ProceedingJoinPoint linkClosureAndJoinPoint(int flags) {
        ProceedingJoinPoint jp2 = (ProceedingJoinPoint) this.state[this.state.length - 1];
        jp2.set$AroundClosure(this);
        this.bitflags = flags;
        return jp2;
    }
}
