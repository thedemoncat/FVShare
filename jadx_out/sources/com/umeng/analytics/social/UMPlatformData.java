package com.umeng.analytics.social;

import android.text.TextUtils;
import com.umeng.analytics.pro.C1536bw;
import java.util.Locale;

/* JADX INFO: loaded from: classes10.dex */
public class UMPlatformData {

    /* JADX INFO: renamed from: a */
    private UMedia f1140a;

    /* JADX INFO: renamed from: b */
    private String f1141b;

    /* JADX INFO: renamed from: c */
    private String f1142c = "";

    /* JADX INFO: renamed from: d */
    private String f1143d;

    /* JADX INFO: renamed from: e */
    private GENDER f1144e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static class UMedia {
        public static final UMedia SINA_WEIBO = new C16131("SINA_WEIBO", 0);
        public static final UMedia TENCENT_WEIBO = new C16142("TENCENT_WEIBO", 1);
        public static final UMedia TENCENT_QZONE = new C16153("TENCENT_QZONE", 2);
        public static final UMedia TENCENT_QQ = new C16164("TENCENT_QQ", 3);
        public static final UMedia WEIXIN_FRIENDS = new C16175("WEIXIN_FRIENDS", 4);
        public static final UMedia WEIXIN_CIRCLE = new C16186("WEIXIN_CIRCLE", 5);
        public static final UMedia RENREN = new C16197("RENREN", 6);
        public static final UMedia DOUBAN = new C16208("DOUBAN", 7);

        /* JADX INFO: renamed from: a */
        private static final /* synthetic */ UMedia[] f1146a = {SINA_WEIBO, TENCENT_WEIBO, TENCENT_QZONE, TENCENT_QQ, WEIXIN_FRIENDS, WEIXIN_CIRCLE, RENREN, DOUBAN};

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$UMedia$1 */
        static enum C16131 extends UMedia {
            C16131(String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "sina";
            }
        }

        private UMedia(String str, int i) {
            super(str, i);
        }

        /* synthetic */ UMedia(String str, int i, C16101 c16101) {
            this(str, i);
        }

        public static UMedia valueOf(String str) {
            return (UMedia) Enum.valueOf(UMedia.class, str);
        }

        public static UMedia[] values() {
            return (UMedia[]) f1146a.clone();
        }

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$UMedia$2 */
        static enum C16142 extends UMedia {
            C16142(String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "tencent";
            }
        }

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$UMedia$3 */
        static enum C16153 extends UMedia {
            C16153(String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "qzone";
            }
        }

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$UMedia$4 */
        static enum C16164 extends UMedia {
            C16164(String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "qq";
            }
        }

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$UMedia$5 */
        static enum C16175 extends UMedia {
            C16175(String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "wxsesion";
            }
        }

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$UMedia$6 */
        static enum C16186 extends UMedia {
            C16186(String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "wxtimeline";
            }
        }

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$UMedia$7 */
        static enum C16197 extends UMedia {
            C16197(String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "renren";
            }
        }

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$UMedia$8 */
        static enum C16208 extends UMedia {
            C16208(String str, int i) {
                super(str, i, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return "douban";
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static class GENDER {
        public int value;
        public static final GENDER MALE = new C16111("MALE", 0, 0);
        public static final GENDER FEMALE = new C16122("FEMALE", 1, 1);

        /* JADX INFO: renamed from: a */
        private static final /* synthetic */ GENDER[] f1145a = {MALE, FEMALE};

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$GENDER$1 */
        static enum C16111 extends GENDER {
            C16111(String str, int i, int i2) {
                super(str, i, i2, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return String.format(Locale.US, "Male:%d", Integer.valueOf(this.value));
            }
        }

        /* synthetic */ GENDER(String str, int i, int i2, C16101 c16101) {
            this(str, i, i2);
        }

        public static GENDER valueOf(String str) {
            return (GENDER) Enum.valueOf(GENDER.class, str);
        }

        public static GENDER[] values() {
            return (GENDER[]) f1145a.clone();
        }

        /* JADX INFO: renamed from: com.umeng.analytics.social.UMPlatformData$GENDER$2 */
        static enum C16122 extends GENDER {
            C16122(String str, int i, int i2) {
                super(str, i, i2, null);
            }

            @Override // java.lang.Enum
            public String toString() {
                return String.format(Locale.US, "Female:%d", Integer.valueOf(this.value));
            }
        }

        private GENDER(String str, int i, int i2) {
            super(str, i);
            this.value = i2;
        }
    }

    public UMPlatformData(UMedia uMedia, String str) throws Throwable {
        this.f1141b = "";
        if (uMedia == null || TextUtils.isEmpty(str)) {
            C1536bw.m777e("parameter is not valid");
        } else {
            this.f1140a = uMedia;
            this.f1141b = str;
        }
    }

    public String getWeiboId() {
        return this.f1142c;
    }

    public void setWeiboId(String str) {
        this.f1142c = str;
    }

    public UMedia getMeida() {
        return this.f1140a;
    }

    public String getUsid() {
        return this.f1141b;
    }

    public String getName() {
        return this.f1143d;
    }

    public void setName(String str) {
        this.f1143d = str;
    }

    public GENDER getGender() {
        return this.f1144e;
    }

    public void setGender(GENDER gender) {
        this.f1144e = gender;
    }

    public boolean isValid() {
        return (this.f1140a == null || TextUtils.isEmpty(this.f1141b)) ? false : true;
    }

    public String toString() {
        return "UMPlatformData [meida=" + this.f1140a + ", usid=" + this.f1141b + ", weiboId=" + this.f1142c + ", name=" + this.f1143d + ", gender=" + this.f1144e + "]";
    }
}
