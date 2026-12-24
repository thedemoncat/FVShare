package com.umeng.analytics.game;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.C1509aw;
import com.umeng.analytics.pro.C1512az;
import java.io.Serializable;

/* JADX INFO: renamed from: com.umeng.analytics.game.b */
/* JADX INFO: compiled from: GameState.java */
/* JADX INFO: loaded from: classes10.dex */
public class C1484b {

    /* JADX INFO: renamed from: a */
    public String f235a;

    /* JADX INFO: renamed from: b */
    public String f236b;

    /* JADX INFO: renamed from: c */
    private Context f237c;

    /* JADX INFO: renamed from: d */
    private final String f238d = "um_g_cache";

    /* JADX INFO: renamed from: e */
    private final String f239e = "single_level";

    /* JADX INFO: renamed from: f */
    private final String f240f = "stat_player_level";

    /* JADX INFO: renamed from: g */
    private final String f241g = "stat_game_level";

    /* JADX INFO: renamed from: h */
    private a f242h = null;

    public C1484b(Context context) {
        this.f237c = context;
    }

    /* JADX INFO: renamed from: a */
    public a m105a(String str) {
        this.f242h = new a(str);
        this.f242h.m109a();
        return this.f242h;
    }

    /* JADX INFO: renamed from: a */
    public void m106a() {
        if (this.f242h != null) {
            this.f242h.m111b();
            SharedPreferences.Editor editorEdit = this.f237c.getSharedPreferences("um_g_cache", 0).edit();
            editorEdit.putString("single_level", C1509aw.m300a(this.f242h));
            editorEdit.putString("stat_player_level", this.f236b);
            editorEdit.putString("stat_game_level", this.f235a);
            editorEdit.commit();
        }
    }

    /* JADX INFO: renamed from: b */
    public void m108b() {
        SharedPreferences sharedPreferencesM304a = C1512az.m304a(this.f237c, "um_g_cache");
        String string = sharedPreferencesM304a.getString("single_level", null);
        if (!TextUtils.isEmpty(string)) {
            this.f242h = (a) C1509aw.m299a(string);
            if (this.f242h != null) {
                this.f242h.m112c();
            }
        }
        if (TextUtils.isEmpty(this.f236b)) {
            this.f236b = sharedPreferencesM304a.getString("stat_player_level", null);
            if (this.f236b == null) {
                SharedPreferences sharedPreferencesM303a = C1512az.m303a(this.f237c);
                if (sharedPreferencesM303a != null) {
                    this.f236b = sharedPreferencesM303a.getString("userlevel", null);
                } else {
                    return;
                }
            }
        }
        if (this.f235a == null) {
            this.f235a = sharedPreferencesM304a.getString("stat_game_level", null);
        }
    }

    /* JADX INFO: renamed from: b */
    public a m107b(String str) {
        if (this.f242h != null) {
            this.f242h.m113d();
            if (this.f242h.m110a(str)) {
                a aVar = this.f242h;
                this.f242h = null;
                return aVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: com.umeng.analytics.game.b$a */
    /* JADX INFO: compiled from: GameState.java */
    static class a implements Serializable {

        /* JADX INFO: renamed from: a */
        private static final long f243a = 20140327;

        /* JADX INFO: renamed from: b */
        private String f244b;

        /* JADX INFO: renamed from: c */
        private long f245c;

        /* JADX INFO: renamed from: d */
        private long f246d;

        public a(String str) {
            this.f244b = str;
        }

        /* JADX INFO: renamed from: a */
        public boolean m110a(String str) {
            return this.f244b.equals(str);
        }

        /* JADX INFO: renamed from: a */
        public void m109a() {
            this.f246d = System.currentTimeMillis();
        }

        /* JADX INFO: renamed from: b */
        public void m111b() {
            this.f245c += System.currentTimeMillis() - this.f246d;
            this.f246d = 0L;
        }

        /* JADX INFO: renamed from: c */
        public void m112c() {
            m109a();
        }

        /* JADX INFO: renamed from: d */
        public void m113d() {
            m111b();
        }

        /* JADX INFO: renamed from: e */
        public long m114e() {
            return this.f245c;
        }

        /* JADX INFO: renamed from: f */
        public String m115f() {
            return this.f244b;
        }
    }
}
