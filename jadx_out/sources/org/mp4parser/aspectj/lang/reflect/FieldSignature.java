package org.mp4parser.aspectj.lang.reflect;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes16.dex */
public interface FieldSignature extends MemberSignature {
    Field getField();

    Class getFieldType();
}
