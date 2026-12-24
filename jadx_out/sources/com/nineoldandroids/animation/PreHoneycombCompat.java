package com.nineoldandroids.animation;

import android.view.View;
import com.nineoldandroids.util.FloatProperty;
import com.nineoldandroids.util.IntProperty;
import com.nineoldandroids.util.Property;
import com.nineoldandroids.view.animation.AnimatorProxy;

/* JADX INFO: loaded from: classes34.dex */
final class PreHoneycombCompat {
    static Property<View, Float> ALPHA = new C14141("alpha");
    static Property<View, Float> PIVOT_X = new C14202("pivotX");
    static Property<View, Float> PIVOT_Y = new C14213("pivotY");
    static Property<View, Float> TRANSLATION_X = new C14224("translationX");
    static Property<View, Float> TRANSLATION_Y = new C14235("translationY");
    static Property<View, Float> ROTATION = new C14246("rotation");
    static Property<View, Float> ROTATION_X = new C14257("rotationX");
    static Property<View, Float> ROTATION_Y = new C14268("rotationY");
    static Property<View, Float> SCALE_X = new C14279("scaleX");
    static Property<View, Float> SCALE_Y = new C141510("scaleY");
    static Property<View, Integer> SCROLL_X = new C141611("scrollX");
    static Property<View, Integer> SCROLL_Y = new C141712("scrollY");

    /* JADX INFO: renamed from: X */
    static Property<View, Float> f155X = new C141813("x");

    /* JADX INFO: renamed from: Y */
    static Property<View, Float> f156Y = new C141914("y");

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$1 */
    static class C14141 extends FloatProperty<View> {
        C14141(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setAlpha(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getAlpha());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$2 */
    static class C14202 extends FloatProperty<View> {
        C14202(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setPivotX(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getPivotX());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$3 */
    static class C14213 extends FloatProperty<View> {
        C14213(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setPivotY(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getPivotY());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$4 */
    static class C14224 extends FloatProperty<View> {
        C14224(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setTranslationX(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getTranslationX());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$5 */
    static class C14235 extends FloatProperty<View> {
        C14235(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setTranslationY(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getTranslationY());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$6 */
    static class C14246 extends FloatProperty<View> {
        C14246(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setRotation(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getRotation());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$7 */
    static class C14257 extends FloatProperty<View> {
        C14257(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setRotationX(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getRotationX());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$8 */
    static class C14268 extends FloatProperty<View> {
        C14268(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setRotationY(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getRotationY());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$9 */
    static class C14279 extends FloatProperty<View> {
        C14279(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setScaleX(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getScaleX());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$10 */
    static class C141510 extends FloatProperty<View> {
        C141510(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setScaleY(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getScaleY());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$11 */
    static class C141611 extends IntProperty<View> {
        C141611(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.IntProperty
        public void setValue(View object, int value) {
            AnimatorProxy.wrap(object).setScrollX(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Integer get(View object) {
            return Integer.valueOf(AnimatorProxy.wrap(object).getScrollX());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$12 */
    static class C141712 extends IntProperty<View> {
        C141712(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.IntProperty
        public void setValue(View object, int value) {
            AnimatorProxy.wrap(object).setScrollY(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Integer get(View object) {
            return Integer.valueOf(AnimatorProxy.wrap(object).getScrollY());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$13 */
    static class C141813 extends FloatProperty<View> {
        C141813(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setX(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getX());
        }
    }

    /* JADX INFO: renamed from: com.nineoldandroids.animation.PreHoneycombCompat$14 */
    static class C141914 extends FloatProperty<View> {
        C141914(String x0) {
            super(x0);
        }

        @Override // com.nineoldandroids.util.FloatProperty
        public void setValue(View object, float value) {
            AnimatorProxy.wrap(object).setY(value);
        }

        @Override // com.nineoldandroids.util.Property
        public Float get(View object) {
            return Float.valueOf(AnimatorProxy.wrap(object).getY());
        }
    }

    private PreHoneycombCompat() {
    }
}
