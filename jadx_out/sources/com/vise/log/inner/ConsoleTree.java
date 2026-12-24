package com.vise.log.inner;

/* JADX INFO: loaded from: classes3.dex */
public class ConsoleTree extends Tree {
    @Override // com.vise.log.inner.Tree
    protected void log(int type, String tag, String message) {
        System.out.println(tag + "\t" + message);
    }
}
