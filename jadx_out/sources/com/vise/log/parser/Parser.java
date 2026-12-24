package com.vise.log.parser;

import com.vise.log.common.LogConstant;

/* JADX INFO: loaded from: classes3.dex */
public interface Parser<T> {
    public static final String LINE_SEPARATOR = LogConstant.f1180BR;

    Class<T> parseClassType();

    String parseString(T t);
}
