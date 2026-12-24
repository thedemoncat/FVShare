package me.iwf.photopicker.fragment;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.os.Bundle;
import android.support.annotation.Nullable;
import android.support.v4.app.Fragment;
import android.support.v4.view.ViewPager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.bumptech.glide.Glide;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.ObjectAnimator;
import com.nineoldandroids.view.ViewHelper;
import com.nineoldandroids.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import me.iwf.photopicker.C1695R;
import me.iwf.photopicker.adapter.PhotoPagerAdapter;
import me.iwf.photopicker.utils.PpEvent;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* JADX INFO: loaded from: classes50.dex */
public class ImagePagerFragment extends Fragment {
    public static final long ANIM_DURATION = 200;
    public static final String ARG_CURRENT_ITEM = "ARG_CURRENT_ITEM";
    public static final String ARG_HAS_ANIM = "HAS_ANIM";
    public static final String ARG_PATH = "PATHS";
    public static final String ARG_THUMBNAIL_HEIGHT = "THUMBNAIL_HEIGHT";
    public static final String ARG_THUMBNAIL_LEFT = "THUMBNAIL_LEFT";
    public static final String ARG_THUMBNAIL_TOP = "THUMBNAIL_TOP";
    public static final String ARG_THUMBNAIL_WIDTH = "THUMBNAIL_WIDTH";
    private PhotoPagerAdapter mPagerAdapter;
    private ViewPager mViewPager;
    private ArrayList<String> paths;
    private int thumbnailTop = 0;
    private int thumbnailLeft = 0;
    private int thumbnailWidth = 0;
    private int thumbnailHeight = 0;
    private boolean hasAnim = false;
    private final ColorMatrix colorizerMatrix = new ColorMatrix();
    private int currentItem = 0;

    public static ImagePagerFragment newInstance(List<String> paths, int currentItem) {
        ImagePagerFragment f = new ImagePagerFragment();
        Bundle args = new Bundle();
        args.putStringArray("PATHS", (String[]) paths.toArray(new String[paths.size()]));
        args.putInt("ARG_CURRENT_ITEM", currentItem);
        args.putBoolean("HAS_ANIM", false);
        f.setArguments(args);
        return f;
    }

    public static ImagePagerFragment newInstance(List<String> paths, int currentItem, int[] screenLocation, int thumbnailWidth, int thumbnailHeight) {
        ImagePagerFragment f = newInstance(paths, currentItem);
        f.getArguments().putInt("THUMBNAIL_LEFT", screenLocation[0]);
        f.getArguments().putInt("THUMBNAIL_TOP", screenLocation[1]);
        f.getArguments().putInt("THUMBNAIL_WIDTH", thumbnailWidth);
        f.getArguments().putInt("THUMBNAIL_HEIGHT", thumbnailHeight);
        f.getArguments().putBoolean("HAS_ANIM", true);
        return f;
    }

    public void setPhotos(List<String> paths, int currentItem) {
        this.paths.clear();
        this.paths.addAll(paths);
        this.currentItem = currentItem;
        this.mViewPager.setCurrentItem(currentItem);
        this.mViewPager.getAdapter().notifyDataSetChanged();
    }

    @Override // android.support.v4.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.paths = new ArrayList<>();
        Bundle bundle = getArguments();
        if (bundle != null) {
            String[] pathArr = bundle.getStringArray("PATHS");
            this.paths.clear();
            if (pathArr != null) {
                this.paths = new ArrayList<>(Arrays.asList(pathArr));
            }
            this.hasAnim = bundle.getBoolean("HAS_ANIM");
            this.currentItem = bundle.getInt("ARG_CURRENT_ITEM");
            this.thumbnailTop = bundle.getInt("THUMBNAIL_TOP");
            this.thumbnailLeft = bundle.getInt("THUMBNAIL_LEFT");
            this.thumbnailWidth = bundle.getInt("THUMBNAIL_WIDTH");
            this.thumbnailHeight = bundle.getInt("THUMBNAIL_HEIGHT");
        }
        this.mPagerAdapter = new PhotoPagerAdapter(Glide.with(this), this.paths, getActivity());
        EventBus.getDefault().register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEventBusCome(PpEvent event) {
        if (event != null) {
            receiveEvent(event);
        }
    }

    protected void receiveEvent(PpEvent event) {
        switch (event.getCode()) {
            case 2184:
                this.mPagerAdapter.playByPtz();
                break;
        }
    }

    @Override // android.support.v4.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View rootView = inflater.inflate(C1695R.layout.__picker_picker_fragment_image_pager, container, false);
        this.mViewPager = (ViewPager) rootView.findViewById(C1695R.id.vp_photos);
        this.mViewPager.setAdapter(this.mPagerAdapter);
        this.mViewPager.setCurrentItem(this.currentItem);
        this.mViewPager.setOffscreenPageLimit(5);
        if (savedInstanceState == null && this.hasAnim) {
            ViewTreeObserver observer = this.mViewPager.getViewTreeObserver();
            observer.addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC17011());
        }
        this.mViewPager.addOnPageChangeListener(new C17022());
        return rootView;
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.fragment.ImagePagerFragment$1 */
    class ViewTreeObserverOnPreDrawListenerC17011 implements ViewTreeObserver.OnPreDrawListener {
        ViewTreeObserverOnPreDrawListenerC17011() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ImagePagerFragment.this.mViewPager.getViewTreeObserver().removeOnPreDrawListener(this);
            int[] screenLocation = new int[2];
            ImagePagerFragment.this.mViewPager.getLocationOnScreen(screenLocation);
            ImagePagerFragment.this.thumbnailLeft -= screenLocation[0];
            ImagePagerFragment.this.thumbnailTop -= screenLocation[1];
            ImagePagerFragment.this.runEnterAnimation();
            return true;
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.fragment.ImagePagerFragment$2 */
    class C17022 implements ViewPager.OnPageChangeListener {
        C17022() {
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
            EventBus.getDefault().post(new PpEvent(546));
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int position) {
            ImagePagerFragment.this.hasAnim = ImagePagerFragment.this.currentItem == position;
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int state) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void runEnterAnimation() {
        ViewHelper.setPivotX(this.mViewPager, 0.0f);
        ViewHelper.setPivotY(this.mViewPager, 0.0f);
        ViewHelper.setScaleX(this.mViewPager, this.thumbnailWidth / this.mViewPager.getWidth());
        ViewHelper.setScaleY(this.mViewPager, this.thumbnailHeight / this.mViewPager.getHeight());
        ViewHelper.setTranslationX(this.mViewPager, this.thumbnailLeft);
        ViewHelper.setTranslationY(this.mViewPager, this.thumbnailTop);
        ViewPropertyAnimator.animate(this.mViewPager).setDuration(200L).scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setInterpolator(new DecelerateInterpolator());
        ObjectAnimator bgAnim = ObjectAnimator.ofInt(this.mViewPager.getBackground(), "alpha", 0, 255);
        bgAnim.setDuration(200L);
        bgAnim.start();
        ObjectAnimator colorizer = ObjectAnimator.ofFloat(this, "saturation", 0.0f, 1.0f);
        colorizer.setDuration(200L);
        colorizer.start();
    }

    public void runExitAnimation(Runnable endAction) {
        if (!getArguments().getBoolean("HAS_ANIM", false) || !this.hasAnim) {
            endAction.run();
            return;
        }
        ViewPropertyAnimator.animate(this.mViewPager).setDuration(200L).setInterpolator(new AccelerateInterpolator()).scaleX(this.thumbnailWidth / this.mViewPager.getWidth()).scaleY(this.thumbnailHeight / this.mViewPager.getHeight()).translationX(this.thumbnailLeft).translationY(this.thumbnailTop).setListener(new C17033(endAction));
        ObjectAnimator bgAnim = ObjectAnimator.ofInt(this.mViewPager.getBackground(), "alpha", 0);
        bgAnim.setDuration(200L);
        bgAnim.start();
        ObjectAnimator colorizer = ObjectAnimator.ofFloat(this, "saturation", 1.0f, 0.0f);
        colorizer.setDuration(200L);
        colorizer.start();
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.fragment.ImagePagerFragment$3 */
    class C17033 implements Animator.AnimatorListener {
        final /* synthetic */ Runnable val$endAction;

        C17033(Runnable runnable) {
            this.val$endAction = runnable;
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animation) {
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            this.val$endAction.run();
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animation) {
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animation) {
        }
    }

    public void setSaturation(float value) {
        this.colorizerMatrix.setSaturation(value);
        ColorMatrixColorFilter colorizerFilter = new ColorMatrixColorFilter(this.colorizerMatrix);
        this.mViewPager.getBackground().setColorFilter(colorizerFilter);
    }

    public ViewPager getViewPager() {
        return this.mViewPager;
    }

    public ArrayList<String> getPaths() {
        return this.paths;
    }

    public int getCurrentItem() {
        return this.mViewPager.getCurrentItem();
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.paths.clear();
        this.paths = null;
        if (this.mViewPager != null) {
            this.mViewPager.setAdapter(null);
        }
        EventBus.getDefault().unregister(this);
    }
}
