package org.mp4parser.aspectj.lang.reflect;

/* JADX INFO: loaded from: classes16.dex */
public interface DeclareSoft {
    AjType getDeclaringType();

    PointcutExpression getPointcutExpression();

    AjType getSoftenedExceptionType() throws ClassNotFoundException;
}
