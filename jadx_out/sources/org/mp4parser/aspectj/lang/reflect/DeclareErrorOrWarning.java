package org.mp4parser.aspectj.lang.reflect;

/* JADX INFO: loaded from: classes16.dex */
public interface DeclareErrorOrWarning {
    AjType getDeclaringType();

    String getMessage();

    PointcutExpression getPointcutExpression();

    boolean isError();
}
