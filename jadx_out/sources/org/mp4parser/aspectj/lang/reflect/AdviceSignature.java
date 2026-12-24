package org.mp4parser.aspectj.lang.reflect;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes16.dex */
public interface AdviceSignature extends CodeSignature {
    Method getAdvice();

    Class getReturnType();
}
