package com.umeng.analytics;

import com.umeng.analytics.pro.EnumC1521bh;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public class Gender {
    public int value;
    public static final Gender Male = new C14761("Male", 0, 1);
    public static final Gender Female = new C14772("Female", 1, 2);
    public static final Gender Unknown = new C14783("Unknown", 2, 0);

    /* JADX INFO: renamed from: a */
    private static final /* synthetic */ Gender[] f168a = {Male, Female, Unknown};

    /* JADX INFO: renamed from: com.umeng.analytics.Gender$1 */
    static enum C14761 extends Gender {
        C14761(String str, int i, int i2) {
            super(str, i, i2, null);
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format(Locale.US, "Male:%d", Integer.valueOf(this.value));
        }
    }

    /* synthetic */ Gender(String str, int i, int i2, C14761 c14761) {
        this(str, i, i2);
    }

    public static Gender valueOf(String str) {
        return (Gender) Enum.valueOf(Gender.class, str);
    }

    public static Gender[] values() {
        return (Gender[]) f168a.clone();
    }

    /* JADX INFO: renamed from: com.umeng.analytics.Gender$2 */
    static enum C14772 extends Gender {
        C14772(String str, int i, int i2) {
            super(str, i, i2, null);
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format(Locale.US, "Female:%d", Integer.valueOf(this.value));
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.Gender$3 */
    static enum C14783 extends Gender {
        C14783(String str, int i, int i2) {
            super(str, i, i2, null);
        }

        @Override // java.lang.Enum
        public String toString() {
            return String.format(Locale.US, "Unknown:%d", Integer.valueOf(this.value));
        }
    }

    private Gender(String str, int i, int i2) {
        super(str, i);
        this.value = i2;
    }

    public int value() {
        return this.value;
    }

    public static Gender getGender(int i) {
        switch (i) {
            case 1:
                return Male;
            case 2:
                return Female;
            default:
                return Unknown;
        }
    }

    /* JADX INFO: renamed from: com.umeng.analytics.Gender$4 */
    static /* synthetic */ class C14794 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f169a = new int[Gender.values().length];

        static {
            try {
                f169a[Gender.Male.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                f169a[Gender.Female.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                f169a[Gender.Unknown.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
        }
    }

    public static EnumC1521bh transGender(Gender gender) {
        switch (C14794.f169a[gender.ordinal()]) {
            case 1:
                return EnumC1521bh.MALE;
            case 2:
                return EnumC1521bh.FEMALE;
            default:
                return EnumC1521bh.UNKNOWN;
        }
    }
}
