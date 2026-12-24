package com.google.gson;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LongSerializationPolicy {
    public static final LongSerializationPolicy DEFAULT = new C12741("DEFAULT", 0);
    public static final LongSerializationPolicy STRING = new C12752("STRING", 1);
    private static final /* synthetic */ LongSerializationPolicy[] $VALUES = {DEFAULT, STRING};

    public abstract JsonElement serialize(Long l);

    private LongSerializationPolicy(String str, int i) {
        super(str, i);
    }

    /* synthetic */ LongSerializationPolicy(String x0, int x1, C12741 x2) {
        this(x0, x1);
    }

    public static LongSerializationPolicy valueOf(String name) {
        return (LongSerializationPolicy) Enum.valueOf(LongSerializationPolicy.class, name);
    }

    public static LongSerializationPolicy[] values() {
        return (LongSerializationPolicy[]) $VALUES.clone();
    }

    /* JADX INFO: renamed from: com.google.gson.LongSerializationPolicy$1 */
    static enum C12741 extends LongSerializationPolicy {
        C12741(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long value) {
            return new JsonPrimitive((Number) value);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.LongSerializationPolicy$2 */
    static enum C12752 extends LongSerializationPolicy {
        C12752(String str, int i) {
            super(str, i, null);
        }

        @Override // com.google.gson.LongSerializationPolicy
        public JsonElement serialize(Long value) {
            return new JsonPrimitive(String.valueOf(value));
        }
    }
}
