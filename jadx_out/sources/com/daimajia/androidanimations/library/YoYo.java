package com.daimajia.androidanimations.library;

import android.animation.Animator;
import android.support.v4.view.ViewCompat;
import android.view.View;
import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes46.dex */
public class YoYo {
    public static final float CENTER_PIVOT = Float.MAX_VALUE;
    private static final long DURATION = 1000;
    public static final int INFINITE = -1;
    private static final long NO_DELAY = 0;
    private BaseViewAnimator animator;
    private List<Animator.AnimatorListener> callbacks;
    private long delay;
    private long duration;
    private Interpolator interpolator;
    private float pivotX;
    private float pivotY;
    private boolean repeat;
    private long repeatTimes;
    private View target;

    public interface AnimatorCallback {
        void call(Animator animator);
    }

    /* synthetic */ YoYo(AnimationComposer x0, C04631 x1) {
        this(x0);
    }

    private YoYo(AnimationComposer animationComposer) {
        this.animator = animationComposer.animator;
        this.duration = animationComposer.duration;
        this.delay = animationComposer.delay;
        this.repeat = animationComposer.repeat;
        this.repeatTimes = animationComposer.repeatTimes;
        this.interpolator = animationComposer.interpolator;
        this.pivotX = animationComposer.pivotX;
        this.pivotY = animationComposer.pivotY;
        this.callbacks = animationComposer.callbacks;
        this.target = animationComposer.target;
    }

    public static AnimationComposer with(Techniques techniques) {
        return new AnimationComposer(techniques, (C04631) null);
    }

    public static AnimationComposer with(BaseViewAnimator animator) {
        return new AnimationComposer(animator, (C04631) null);
    }

    private static class EmptyAnimatorListener implements Animator.AnimatorListener {
        private EmptyAnimatorListener() {
        }

        /* synthetic */ EmptyAnimatorListener(C04631 x0) {
            this();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }
    }

    public static final class AnimationComposer {
        private BaseViewAnimator animator;
        private List<Animator.AnimatorListener> callbacks;
        private long delay;
        private long duration;
        private Interpolator interpolator;
        private float pivotX;
        private float pivotY;
        private boolean repeat;
        private long repeatTimes;
        private View target;

        /* synthetic */ AnimationComposer(BaseViewAnimator x0, C04631 x1) {
            this(x0);
        }

        /* synthetic */ AnimationComposer(Techniques x0, C04631 x1) {
            this(x0);
        }

        private AnimationComposer(Techniques techniques) {
            this.callbacks = new ArrayList();
            this.duration = 1000L;
            this.delay = 0L;
            this.repeat = false;
            this.repeatTimes = 0L;
            this.pivotX = Float.MAX_VALUE;
            this.pivotY = Float.MAX_VALUE;
            this.animator = techniques.getAnimator();
        }

        private AnimationComposer(BaseViewAnimator animator) {
            this.callbacks = new ArrayList();
            this.duration = 1000L;
            this.delay = 0L;
            this.repeat = false;
            this.repeatTimes = 0L;
            this.pivotX = Float.MAX_VALUE;
            this.pivotY = Float.MAX_VALUE;
            this.animator = animator;
        }

        public AnimationComposer duration(long duration) {
            this.duration = duration;
            return this;
        }

        public AnimationComposer delay(long delay) {
            this.delay = delay;
            return this;
        }

        public AnimationComposer interpolate(Interpolator interpolator) {
            this.interpolator = interpolator;
            return this;
        }

        public AnimationComposer pivot(float pivotX, float pivotY) {
            this.pivotX = pivotX;
            this.pivotY = pivotY;
            return this;
        }

        public AnimationComposer pivotX(float pivotX) {
            this.pivotX = pivotX;
            return this;
        }

        public AnimationComposer pivotY(float pivotY) {
            this.pivotY = pivotY;
            return this;
        }

        public AnimationComposer repeat(int times) {
            if (times < -1) {
                throw new RuntimeException("Can not be less than -1, -1 is infinite loop");
            }
            this.repeat = times != 0;
            this.repeatTimes = times;
            return this;
        }

        public AnimationComposer withListener(Animator.AnimatorListener listener) {
            this.callbacks.add(listener);
            return this;
        }

        /* JADX INFO: renamed from: com.daimajia.androidanimations.library.YoYo$AnimationComposer$1 */
        class C04641 extends EmptyAnimatorListener {
            final /* synthetic */ AnimatorCallback val$callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C04641(AnimatorCallback animatorCallback) {
                super(null);
                this.val$callback = animatorCallback;
            }

            @Override // com.daimajia.androidanimations.library.YoYo.EmptyAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                this.val$callback.call(animation);
            }
        }

        public AnimationComposer onStart(AnimatorCallback callback) {
            this.callbacks.add(new C04641(callback));
            return this;
        }

        /* JADX INFO: renamed from: com.daimajia.androidanimations.library.YoYo$AnimationComposer$2 */
        class C04652 extends EmptyAnimatorListener {
            final /* synthetic */ AnimatorCallback val$callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C04652(AnimatorCallback animatorCallback) {
                super(null);
                this.val$callback = animatorCallback;
            }

            @Override // com.daimajia.androidanimations.library.YoYo.EmptyAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                this.val$callback.call(animation);
            }
        }

        public AnimationComposer onEnd(AnimatorCallback callback) {
            this.callbacks.add(new C04652(callback));
            return this;
        }

        /* JADX INFO: renamed from: com.daimajia.androidanimations.library.YoYo$AnimationComposer$3 */
        class C04663 extends EmptyAnimatorListener {
            final /* synthetic */ AnimatorCallback val$callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C04663(AnimatorCallback animatorCallback) {
                super(null);
                this.val$callback = animatorCallback;
            }

            @Override // com.daimajia.androidanimations.library.YoYo.EmptyAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animation) {
                this.val$callback.call(animation);
            }
        }

        public AnimationComposer onCancel(AnimatorCallback callback) {
            this.callbacks.add(new C04663(callback));
            return this;
        }

        /* JADX INFO: renamed from: com.daimajia.androidanimations.library.YoYo$AnimationComposer$4 */
        class C04674 extends EmptyAnimatorListener {
            final /* synthetic */ AnimatorCallback val$callback;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C04674(AnimatorCallback animatorCallback) {
                super(null);
                this.val$callback = animatorCallback;
            }

            @Override // com.daimajia.androidanimations.library.YoYo.EmptyAnimatorListener, android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animation) {
                this.val$callback.call(animation);
            }
        }

        public AnimationComposer onRepeat(AnimatorCallback callback) {
            this.callbacks.add(new C04674(callback));
            return this;
        }

        public YoYoString playOn(View target) {
            this.target = target;
            return new YoYoString(new YoYo(this, null).play(), this.target, null);
        }
    }

    public static final class YoYoString {
        private BaseViewAnimator animator;
        private View target;

        /* synthetic */ YoYoString(BaseViewAnimator x0, View x1, C04631 x2) {
            this(x0, x1);
        }

        private YoYoString(BaseViewAnimator animator, View target) {
            this.target = target;
            this.animator = animator;
        }

        public boolean isStarted() {
            return this.animator.isStarted();
        }

        public boolean isRunning() {
            return this.animator.isRunning();
        }

        public void stop() {
            stop(true);
        }

        public void stop(boolean reset) {
            this.animator.cancel();
            if (reset) {
                this.animator.reset(this.target);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BaseViewAnimator play() {
        this.animator.setTarget(this.target);
        if (this.pivotX == Float.MAX_VALUE) {
            ViewCompat.setPivotX(this.target, this.target.getMeasuredWidth() / 2.0f);
        } else {
            this.target.setPivotX(this.pivotX);
        }
        if (this.pivotY == Float.MAX_VALUE) {
            ViewCompat.setPivotY(this.target, this.target.getMeasuredHeight() / 2.0f);
        } else {
            this.target.setPivotY(this.pivotY);
        }
        this.animator.setDuration(this.duration).setInterpolator(this.interpolator).setStartDelay(this.delay);
        if (this.callbacks.size() > 0) {
            for (Animator.AnimatorListener callback : this.callbacks) {
                this.animator.addAnimatorListener(callback);
            }
        }
        if (this.repeat) {
            this.animator.addAnimatorListener(new C04631());
        }
        this.animator.animate();
        return this.animator;
    }

    /* JADX INFO: renamed from: com.daimajia.androidanimations.library.YoYo$1 */
    class C04631 implements Animator.AnimatorListener {
        private long currentTimes = 0;

        C04631() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
            this.currentTimes++;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (YoYo.this.repeat) {
                if (YoYo.this.repeatTimes == -1 || this.currentTimes < YoYo.this.repeatTimes) {
                    YoYo.this.animator.restart();
                }
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
            YoYo.this.repeatTimes = 0L;
            YoYo.this.repeat = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }
    }
}
