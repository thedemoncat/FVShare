package com.umeng.analytics.pro;

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.umeng.analytics.pro.d */
/* JADX INFO: compiled from: UMCCDBUtils.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1567d {

    /* JADX INFO: renamed from: a */
    public static final String f819a = "/data/data/";

    /* JADX INFO: renamed from: b */
    public static final String f820b = "/databases/cc/";

    /* JADX INFO: renamed from: c */
    public static final String f821c = "cc.db";

    /* JADX INFO: renamed from: d */
    public static final int f822d = 1;

    /* JADX INFO: renamed from: e */
    public static final String f823e = "Id";

    /* JADX INFO: renamed from: f */
    public static final String f824f = "INTEGER";

    /* JADX INFO: renamed from: com.umeng.analytics.pro.d$a */
    /* JADX INFO: compiled from: UMCCDBUtils.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final String f825a = "aggregated";

        /* JADX INFO: renamed from: b */
        public static final String f826b = "aggregated_cache";

        /* JADX INFO: renamed from: com.umeng.analytics.pro.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UMCCDBUtils.java */
        public static class C1869a {

            /* JADX INFO: renamed from: a */
            public static final String f827a = "key";

            /* JADX INFO: renamed from: b */
            public static final String f828b = "totalTimestamp";

            /* JADX INFO: renamed from: c */
            public static final String f829c = "value";

            /* JADX INFO: renamed from: d */
            public static final String f830d = "count";

            /* JADX INFO: renamed from: e */
            public static final String f831e = "label";

            /* JADX INFO: renamed from: f */
            public static final String f832f = "timeWindowNum";
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.d$a$b */
        /* JADX INFO: compiled from: UMCCDBUtils.java */
        public static class b {

            /* JADX INFO: renamed from: a */
            public static final String f833a = "TEXT";

            /* JADX INFO: renamed from: b */
            public static final String f834b = "TEXT";

            /* JADX INFO: renamed from: c */
            public static final String f835c = "INTEGER";

            /* JADX INFO: renamed from: d */
            public static final String f836d = "INTEGER";

            /* JADX INFO: renamed from: e */
            public static final String f837e = "TEXT";

            /* JADX INFO: renamed from: f */
            public static final String f838f = "TEXT";
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.d$b */
    /* JADX INFO: compiled from: UMCCDBUtils.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final String f839a = "limitedck";

        /* JADX INFO: renamed from: com.umeng.analytics.pro.d$b$a */
        /* JADX INFO: compiled from: UMCCDBUtils.java */
        public static class a {

            /* JADX INFO: renamed from: a */
            public static final String f840a = "ck";
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.d$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: UMCCDBUtils.java */
        public static class C1870b {

            /* JADX INFO: renamed from: a */
            public static final String f841a = "TEXT";
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.pro.d$c */
    /* JADX INFO: compiled from: UMCCDBUtils.java */
    public static class c {

        /* JADX INFO: renamed from: a */
        public static final String f842a = "system";

        /* JADX INFO: renamed from: com.umeng.analytics.pro.d$c$a */
        /* JADX INFO: compiled from: UMCCDBUtils.java */
        public static class a {

            /* JADX INFO: renamed from: a */
            public static final String f843a = "key";

            /* JADX INFO: renamed from: b */
            public static final String f844b = "timeStamp";

            /* JADX INFO: renamed from: c */
            public static final String f845c = "count";

            /* JADX INFO: renamed from: d */
            public static final String f846d = "label";
        }

        /* JADX INFO: renamed from: com.umeng.analytics.pro.d$c$b */
        /* JADX INFO: compiled from: UMCCDBUtils.java */
        public static class b {

            /* JADX INFO: renamed from: a */
            public static final String f847a = "TEXT";

            /* JADX INFO: renamed from: b */
            public static final String f848b = "INTEGER";

            /* JADX INFO: renamed from: c */
            public static final String f849c = "INTEGER";

            /* JADX INFO: renamed from: d */
            public static final String f850d = "TEXT";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m996a(Context context) {
        return "/data/data/" + context.getPackageName() + "/databases/cc/";
    }

    /* JADX INFO: renamed from: a */
    public static String m997a(List<String> list) {
        return TextUtils.join("!", list);
    }

    /* JADX INFO: renamed from: a */
    public static JSONArray m998a(String str) {
        String[] strArrSplit = str.split("!");
        JSONArray jSONArray = new JSONArray();
        for (String str2 : strArrSplit) {
            jSONArray.put(str2);
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m999b(String str) {
        return new ArrayList(Arrays.asList(str.split("!")));
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m1000b(List<String> list) {
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : list) {
                if (Collections.frequency(arrayList, str) < 1) {
                    arrayList.add(str);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }
}
