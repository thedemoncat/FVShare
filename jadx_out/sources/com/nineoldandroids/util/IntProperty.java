package com.nineoldandroids.util;

/* JADX INFO: loaded from: classes34.dex */
public abstract class IntProperty<T> extends Property<T, Integer> {
    public abstract void setValue(T t, int i);

    public IntProperty(String name) {
        super(Integer.class, name);
    }

    @Override // com.nineoldandroids.util.Property
    public final void set(T object, Integer value) {
        set((Object) object, Integer.valueOf(value.intValue()));
    }
}
