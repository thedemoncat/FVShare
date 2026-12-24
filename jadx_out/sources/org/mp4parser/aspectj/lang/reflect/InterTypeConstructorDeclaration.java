package org.mp4parser.aspectj.lang.reflect;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes16.dex */
public interface InterTypeConstructorDeclaration extends InterTypeDeclaration {
    AjType<?>[] getExceptionTypes();

    Type[] getGenericParameterTypes();

    AjType<?>[] getParameterTypes();
}
