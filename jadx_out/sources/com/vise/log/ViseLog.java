package com.vise.log;

import com.vise.log.config.LogConfig;
import com.vise.log.config.LogDefaultConfig;
import com.vise.log.inner.SoulsTree;
import com.vise.log.inner.Tree;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ViseLog {
    private static final List<Tree> FOREST = new ArrayList();
    private static final Tree TREE_OF_SOULS = new SoulsTree();
    private static final LogDefaultConfig LOG_DEFAULT_CONFIG = LogDefaultConfig.getInstance();

    private ViseLog() {
        throw new AssertionError("No instances.");
    }

    public static void wtf(String message, Object... args) {
        TREE_OF_SOULS.wtf(message, args);
    }

    public static void wtf(Object object) {
        TREE_OF_SOULS.wtf(object);
    }

    /* JADX INFO: renamed from: e */
    public static void m1223e(String message, Object... args) {
        TREE_OF_SOULS.mo1233e(message, args);
    }

    /* JADX INFO: renamed from: e */
    public static void m1222e(Object object) {
        TREE_OF_SOULS.mo1232e(object);
    }

    /* JADX INFO: renamed from: w */
    public static void m1229w(String message, Object... args) {
        TREE_OF_SOULS.mo1239w(message, args);
    }

    /* JADX INFO: renamed from: w */
    public static void m1228w(Object object) {
        TREE_OF_SOULS.mo1238w(object);
    }

    /* JADX INFO: renamed from: d */
    public static void m1221d(String message, Object... args) {
        TREE_OF_SOULS.mo1231d(message, args);
    }

    /* JADX INFO: renamed from: d */
    public static void m1220d(Object object) {
        TREE_OF_SOULS.mo1230d(object);
    }

    /* JADX INFO: renamed from: i */
    public static void m1225i(String message, Object... args) {
        TREE_OF_SOULS.mo1235i(message, args);
    }

    /* JADX INFO: renamed from: i */
    public static void m1224i(Object object) {
        TREE_OF_SOULS.mo1234i(object);
    }

    /* JADX INFO: renamed from: v */
    public static void m1227v(String message, Object... args) {
        TREE_OF_SOULS.mo1237v(message, args);
    }

    /* JADX INFO: renamed from: v */
    public static void m1226v(Object object) {
        TREE_OF_SOULS.mo1236v(object);
    }

    public static void json(String json) {
        TREE_OF_SOULS.json(json);
    }

    public static void xml(String xml) {
        TREE_OF_SOULS.xml(xml);
    }

    public static Tree asTree() {
        return TREE_OF_SOULS;
    }

    public static LogConfig getLogConfig() {
        return LOG_DEFAULT_CONFIG;
    }

    public static Tree setTag(String tag) {
        Tree[] forest = ((SoulsTree) TREE_OF_SOULS).getForestAsArray();
        for (Tree tree : forest) {
            tree.setTag(tag);
        }
        return TREE_OF_SOULS;
    }

    public static void plant(Tree tree) {
        if (tree == null) {
            throw new NullPointerException("tree == null");
        }
        if (tree == TREE_OF_SOULS) {
            throw new IllegalArgumentException("Cannot plant Timber into itself.");
        }
        synchronized (FOREST) {
            FOREST.add(tree);
            ((SoulsTree) TREE_OF_SOULS).setForestAsArray((Tree[]) FOREST.toArray(new Tree[FOREST.size()]));
        }
    }

    public static void plant(Tree... trees) {
        if (trees == null) {
            throw new NullPointerException("trees == null");
        }
        for (Tree tree : trees) {
            if (tree == null) {
                throw new NullPointerException("trees contains null");
            }
            if (tree == TREE_OF_SOULS) {
                throw new IllegalArgumentException("Cannot plant Timber into itself.");
            }
        }
        synchronized (FOREST) {
            Collections.addAll(FOREST, trees);
            ((SoulsTree) TREE_OF_SOULS).setForestAsArray((Tree[]) FOREST.toArray(new Tree[FOREST.size()]));
        }
    }

    public static void uproot(Tree tree) {
        synchronized (FOREST) {
            if (!FOREST.remove(tree)) {
                throw new IllegalArgumentException("Cannot uproot tree which is not planted: " + tree);
            }
            ((SoulsTree) TREE_OF_SOULS).setForestAsArray((Tree[]) FOREST.toArray(new Tree[FOREST.size()]));
        }
    }

    public static void uprootAll() {
        synchronized (FOREST) {
            FOREST.clear();
            ((SoulsTree) TREE_OF_SOULS).setForestAsArray(new Tree[0]);
        }
    }

    public static List<Tree> forest() {
        List<Tree> listUnmodifiableList;
        synchronized (FOREST) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList(FOREST));
        }
        return listUnmodifiableList;
    }

    public static int treeCount() {
        int size;
        synchronized (FOREST) {
            size = FOREST.size();
        }
        return size;
    }
}
