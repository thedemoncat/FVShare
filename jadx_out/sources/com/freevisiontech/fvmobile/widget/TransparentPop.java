package com.freevisiontech.fvmobile.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes33.dex */
public class TransparentPop extends PopupWindow {
    private View contentView;
    private boolean defineHeight;
    private boolean defineWidth;
    private DismissListener dismissListener;
    private boolean hasAnimation;
    private Animation inAnimation;
    private Context mContext;
    private int mHeight;
    private InvokeListener mInvokeListener;
    private int mWidth;
    private Animation outAnimation;
    private LinearLayout parent;

    public interface DismissListener {
        void dismiss();
    }

    public interface InvokeListener {
        void invokeView(LinearLayout linearLayout);
    }

    public TransparentPop(Context context, InvokeListener listener) {
        this(context, -1, -1, listener);
    }

    public TransparentPop(Context context, int width, int height, InvokeListener listener) {
        super(context);
        this.defineWidth = false;
        this.defineHeight = false;
        this.hasAnimation = true;
        this.mContext = context;
        this.mInvokeListener = listener;
        if (width > 0) {
            this.defineWidth = true;
            this.mWidth = width;
        }
        if (height > 0) {
            this.defineHeight = true;
            this.mHeight = height;
        }
        init();
    }

    private void init() {
        this.contentView = LayoutInflater.from(this.mContext).inflate(2130968788, (ViewGroup) new LinearLayout(this.mContext), false);
        this.parent = (LinearLayout) this.contentView.findViewById(2131756213);
        if (this.mInvokeListener != null) {
            this.mInvokeListener.invokeView(this.parent);
        }
        if (this.defineWidth) {
            setWidth(this.mWidth);
        } else {
            setWidth(-1);
        }
        if (this.defineHeight) {
            setHeight(this.mHeight);
        } else {
            setHeight(-1);
        }
        setContentView(this.contentView);
        setFocusable(true);
        setOutsideTouchable(true);
        setBackgroundDrawable(new ColorDrawable());
        this.inAnimation = AnimationUtils.loadAnimation(this.mContext, 2131034130);
        this.outAnimation = AnimationUtils.loadAnimation(this.mContext, 2131034132);
        initListener();
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.TransparentPop$1 */
    class C11701 implements PopupWindow.OnDismissListener {
        C11701() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            if (TransparentPop.this.dismissListener != null) {
                TransparentPop.this.dismissListener.dismiss();
            }
        }
    }

    private void initListener() {
        initOutAnimationListener();
        setOnDismissListener(new C11701());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.TransparentPop$2 */
    class AnimationAnimationListenerC11712 implements Animation.AnimationListener {
        AnimationAnimationListenerC11712() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.TransparentPop$2$1, reason: invalid class name */
        class AnonymousClass1 implements Runnable {
            AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() {
                TransparentPop.this.dismiss();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            TransparentPop.this.contentView.post(new AnonymousClass1());
        }
    }

    private void initOutAnimationListener() {
        this.outAnimation.setAnimationListener(new AnimationAnimationListenerC11712());
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.TransparentPop$3 */
    class ViewOnClickListenerC11723 implements View.OnClickListener {
        ViewOnClickListenerC11723() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransparentPop.this.dismiss(TransparentPop.this.hasAnimation);
        }
    }

    public void dismissFromOut() {
        this.contentView.setOnClickListener(new ViewOnClickListenerC11723());
    }

    public void show(View reference) {
        show(reference, true);
    }

    public void show(View reference, boolean hasAnimation) {
        show(reference, 0, 0, hasAnimation);
    }

    public void show(View reference, int width, int height, boolean hasAnimation) {
        if (hasAnimation) {
            this.parent.startAnimation(this.inAnimation);
        }
        showAtLocation(reference, 17, width, height);
    }

    public void dismiss(boolean hasAnimation) {
        if (hasAnimation) {
            this.parent.startAnimation(this.outAnimation);
            dismiss();
        } else {
            dismiss();
        }
    }

    public void setInAnimation(Animation inAnimation) {
        this.inAnimation = inAnimation;
    }

    public void setOutAnimation(Animation outAnimation) {
        this.outAnimation = outAnimation;
        initOutAnimationListener();
    }

    public void setBackGroundResource(int id) {
        if (this.contentView != null) {
            this.contentView.setBackgroundResource(id);
        }
    }

    public void setDismissListener(DismissListener dismissListener) {
        this.dismissListener = dismissListener;
    }
}
