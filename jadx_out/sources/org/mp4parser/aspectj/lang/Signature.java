package org.mp4parser.aspectj.lang;

/* JADX INFO: loaded from: classes16.dex */
public interface Signature {
    Class getDeclaringType();

    String getDeclaringTypeName();

    int getModifiers();

    String getName();

    String toLongString();

    String toShortString();

    String toString();
}
