package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.support.annotation.NonNull;
import android.support.v4.view.ViewCompat;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes49.dex */
public class ChangeClipBounds extends Transition {
    private static final String PROPNAME_BOUNDS = "android:clipBounds:bounds";
    private static final String PROPNAME_CLIP = "android:clipBounds:clip";
    private static final String[] sTransitionProperties = {"android:clipBounds:clip"};

    @Override // android.support.transition.Transition
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    private void captureValues(TransitionValues values) {
        View view = values.view;
        if (view.getVisibility() != 8) {
            Rect clip = ViewCompat.getClipBounds(view);
            values.values.put("android:clipBounds:clip", clip);
            if (clip == null) {
                Rect bounds = new Rect(0, 0, view.getWidth(), view.getHeight());
                values.values.put("android:clipBounds:bounds", bounds);
            }
        }
    }

    @Override // android.support.transition.Transition
    public void captureStartValues(@NonNull TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // android.support.transition.Transition
    public void captureEndValues(@NonNull TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // android.support.transition.Transition
    public Animator createAnimator(@NonNull ViewGroup sceneRoot, TransitionValues startValues, TransitionValues endValues) {
        ObjectAnimator animator = null;
        if (startValues != null && endValues != null && startValues.values.containsKey("android:clipBounds:clip") && endValues.values.containsKey("android:clipBounds:clip")) {
            Rect start = (Rect) startValues.values.get("android:clipBounds:clip");
            Rect end = (Rect) endValues.values.get("android:clipBounds:clip");
            boolean endIsNull = end == null;
            if (start != null || end != null) {
                if (start == null) {
                    start = (Rect) startValues.values.get("android:clipBounds:bounds");
                } else if (end == null) {
                    end = (Rect) endValues.values.get("android:clipBounds:bounds");
                }
                if (!start.equals(end)) {
                    ViewCompat.setClipBounds(endValues.view, start);
                    RectEvaluator evaluator = new RectEvaluator(new Rect());
                    animator = ObjectAnimator.ofObject(endValues.view, (Property<View, V>) ViewUtils.CLIP_BOUNDS, (TypeEvaluator) evaluator, (Object[]) new Rect[]{start, end});
                    if (endIsNull) {
                        View endView = endValues.view;
                        animator.addListener(new C00841(endView));
                    }
                }
            }
        }
        return animator;
    }

    /* JADX INFO: renamed from: android.support.transition.ChangeClipBounds$1 */
    class C00841 extends AnimatorListenerAdapter {
        final /* synthetic */ View val$endView;

        C00841(View view) {
            this.val$endView = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            ViewCompat.setClipBounds(this.val$endView, null);
        }
    }
}
