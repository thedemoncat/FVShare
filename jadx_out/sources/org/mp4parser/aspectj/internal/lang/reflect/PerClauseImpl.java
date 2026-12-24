package org.mp4parser.aspectj.internal.lang.reflect;

import org.mp4parser.aspectj.lang.reflect.PerClause;
import org.mp4parser.aspectj.lang.reflect.PerClauseKind;

/* JADX INFO: loaded from: classes16.dex */
public class PerClauseImpl implements PerClause {
    private final PerClauseKind kind;

    protected PerClauseImpl(PerClauseKind kind) {
        this.kind = kind;
    }

    @Override // org.mp4parser.aspectj.lang.reflect.PerClause
    public PerClauseKind getKind() {
        return this.kind;
    }

    public String toString() {
        return "issingleton()";
    }
}
