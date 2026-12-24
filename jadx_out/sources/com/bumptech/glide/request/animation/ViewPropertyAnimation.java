package com.bumptech.glide.request.animation;

import android.view.View;

/* JADX INFO: loaded from: classes43.dex */
public class ViewPropertyAnimation<R> implements GlideAnimation<R> {
    private final Animator animator;

    public interface Animator {
        void animate(View view);
    }

    public ViewPropertyAnimation(Animator animator) {
        this.animator = animator;
    }

    @Override // com.bumptech.glide.request.animation.GlideAnimation
    public boolean animate(R current, GlideAnimation.ViewAdapter adapter) {
        View view = adapter.getView();
        if (view != null) {
            this.animator.animate(adapter.getView());
            return false;
        }
        return false;
    }
}
