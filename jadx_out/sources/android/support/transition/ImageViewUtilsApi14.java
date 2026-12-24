package android.support.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Matrix;
import android.support.annotation.RequiresApi;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes49.dex */
@RequiresApi(14)
class ImageViewUtilsApi14 implements ImageViewUtilsImpl {
    ImageViewUtilsApi14() {
    }

    @Override // android.support.transition.ImageViewUtilsImpl
    public void startAnimateTransform(ImageView view) {
        ImageView.ScaleType scaleType = view.getScaleType();
        view.setTag(C0096R.id.save_scale_type, scaleType);
        if (scaleType == ImageView.ScaleType.MATRIX) {
            view.setTag(C0096R.id.save_image_matrix, view.getImageMatrix());
        } else {
            view.setScaleType(ImageView.ScaleType.MATRIX);
        }
        view.setImageMatrix(MatrixUtils.IDENTITY_MATRIX);
    }

    @Override // android.support.transition.ImageViewUtilsImpl
    public void animateTransform(ImageView view, Matrix matrix) {
        view.setImageMatrix(matrix);
    }

    /* JADX INFO: renamed from: android.support.transition.ImageViewUtilsApi14$1 */
    class C00941 extends AnimatorListenerAdapter {
        final /* synthetic */ ImageView val$view;

        C00941(ImageView imageView) {
            this.val$view = imageView;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            ImageView.ScaleType scaleType = (ImageView.ScaleType) this.val$view.getTag(C0096R.id.save_scale_type);
            this.val$view.setScaleType(scaleType);
            this.val$view.setTag(C0096R.id.save_scale_type, null);
            if (scaleType == ImageView.ScaleType.MATRIX) {
                this.val$view.setImageMatrix((Matrix) this.val$view.getTag(C0096R.id.save_image_matrix));
                this.val$view.setTag(C0096R.id.save_image_matrix, null);
            }
            animation.removeListener(this);
        }
    }

    @Override // android.support.transition.ImageViewUtilsImpl
    public void reserveEndAnimateTransform(ImageView view, Animator animator) {
        animator.addListener(new C00941(view));
    }
}
