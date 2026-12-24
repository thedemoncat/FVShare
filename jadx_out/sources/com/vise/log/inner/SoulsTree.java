package com.vise.log.inner;

/* JADX INFO: loaded from: classes3.dex */
public class SoulsTree extends Tree {
    private volatile Tree[] forestAsArray = new Tree[0];

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    public void wtf(String message, Object... args) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.wtf(message, args);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    public void wtf(Object object) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.wtf(object);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: e */
    public void mo1233e(String message, Object... args) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1233e(message, args);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: e */
    public void mo1232e(Object object) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1232e(object);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: w */
    public void mo1239w(String message, Object... args) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1239w(message, args);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: w */
    public void mo1238w(Object object) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1238w(object);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: d */
    public void mo1231d(String message, Object... args) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1231d(message, args);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: d */
    public void mo1230d(Object object) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1230d(object);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: i */
    public void mo1235i(String message, Object... args) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1235i(message, args);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: i */
    public void mo1234i(Object object) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1234i(object);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: v */
    public void mo1237v(String message, Object... args) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1237v(message, args);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    /* JADX INFO: renamed from: v */
    public void mo1236v(Object object) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.mo1236v(object);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    public void json(String json) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.json(json);
        }
    }

    @Override // com.vise.log.inner.Tree, com.vise.log.inner.ITree
    public void xml(String xml) {
        Tree[] forest = this.forestAsArray;
        for (Tree tree : forest) {
            tree.xml(xml);
        }
    }

    @Override // com.vise.log.inner.Tree
    protected void log(int type, String tag, String message) {
        throw new AssertionError("Missing override for log method.");
    }

    public Tree[] getForestAsArray() {
        return this.forestAsArray;
    }

    public void setForestAsArray(Tree[] forestAsArray) {
        this.forestAsArray = forestAsArray;
    }
}
