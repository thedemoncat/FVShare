package org.mp4parser.aspectj.lang.reflect;

/* JADX INFO: loaded from: classes16.dex */
public interface SourceLocation {
    int getColumn();

    String getFileName();

    int getLine();

    Class getWithinType();
}
