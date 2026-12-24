package org.mp4parser.aspectj.lang.reflect;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes16.dex */
public interface MethodSignature extends CodeSignature {
    Method getMethod();

    Class getReturnType();
}
