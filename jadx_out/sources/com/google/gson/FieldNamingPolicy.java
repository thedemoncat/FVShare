package com.google.gson;

import java.lang.reflect.Field;
import java.util.Locale;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public abstract class FieldNamingPolicy implements FieldNamingStrategy {
    public static final FieldNamingPolicy IDENTITY = new C12631("IDENTITY", 0);
    public static final FieldNamingPolicy UPPER_CAMEL_CASE = new C12642("UPPER_CAMEL_CASE", 1);
    public static final FieldNamingPolicy UPPER_CAMEL_CASE_WITH_SPACES = new C12653("UPPER_CAMEL_CASE_WITH_SPACES", 2);
    public static final FieldNamingPolicy LOWER_CASE_WITH_UNDERSCORES = new C12664("LOWER_CASE_WITH_UNDERSCORES", 3);
    public static final FieldNamingPolicy LOWER_CASE_WITH_DASHES = new C12675("LOWER_CASE_WITH_DASHES", 4);
    private static final /* synthetic */ FieldNamingPolicy[] $VALUES = {IDENTITY, UPPER_CAMEL_CASE, UPPER_CAMEL_CASE_WITH_SPACES, LOWER_CASE_WITH_UNDERSCORES, LOWER_CASE_WITH_DASHES};

    private FieldNamingPolicy(String str, int i) {
        super(str, i);
    }

    /* synthetic */ FieldNamingPolicy(String x0, int x1, C12631 x2) {
        this(x0, x1);
    }

    public static FieldNamingPolicy valueOf(String name) {
        return (FieldNamingPolicy) Enum.valueOf(FieldNamingPolicy.class, name);
    }

    public static FieldNamingPolicy[] values() {
        return (FieldNamingPolicy[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: com.google.gson.FieldNamingPolicy$1 */
    static enum C12631 extends FieldNamingPolicy {
        C12631(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field f) {
            return f.getName();
        }
    }

    /* JADX INFO: renamed from: com.google.gson.FieldNamingPolicy$2 */
    static enum C12642 extends FieldNamingPolicy {
        C12642(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field f) {
            return upperCaseFirstLetter(f.getName());
        }
    }

    /* JADX INFO: renamed from: com.google.gson.FieldNamingPolicy$3 */
    static enum C12653 extends FieldNamingPolicy {
        C12653(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field f) {
            return upperCaseFirstLetter(separateCamelCase(f.getName(), " "));
        }
    }

    /* JADX INFO: renamed from: com.google.gson.FieldNamingPolicy$4 */
    static enum C12664 extends FieldNamingPolicy {
        C12664(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field f) {
            return separateCamelCase(f.getName(), "_").toLowerCase(Locale.ENGLISH);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.FieldNamingPolicy$5 */
    static enum C12675 extends FieldNamingPolicy {
        C12675(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.FieldNamingStrategy
        public String translateName(Field f) {
            return separateCamelCase(f.getName(), "-").toLowerCase(Locale.ENGLISH);
        }
    }

    static String separateCamelCase(String name, String separator) {
        StringBuilder translation = new StringBuilder();
        for (int i = 0; i < name.length(); i++) {
            char character = name.charAt(i);
            if (Character.isUpperCase(character) && translation.length() != 0) {
                translation.append(separator);
            }
            translation.append(character);
        }
        return translation.toString();
    }

    static String upperCaseFirstLetter(String name) {
        StringBuilder fieldNameBuilder = new StringBuilder();
        int index = 0;
        char firstCharacter = name.charAt(0);
        while (index < name.length() - 1 && !Character.isLetter(firstCharacter)) {
            fieldNameBuilder.append(firstCharacter);
            index++;
            firstCharacter = name.charAt(index);
        }
        if (index == name.length()) {
            return fieldNameBuilder.toString();
        }
        if (!Character.isUpperCase(firstCharacter)) {
            String modifiedTarget = modifyString(Character.toUpperCase(firstCharacter), name, index + 1);
            return fieldNameBuilder.append(modifiedTarget).toString();
        }
        return name;
    }

    private static String modifyString(char firstCharacter, String srcString, int indexOfSubstring) {
        if (indexOfSubstring < srcString.length()) {
            return firstCharacter + srcString.substring(indexOfSubstring);
        }
        return String.valueOf(firstCharacter);
    }
}
