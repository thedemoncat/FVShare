package com.freevisiontech.fvmobile.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.support.v4.app.FragmentManager;
import android.support.v4.app.FragmentTransaction;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.BitmapImageViewTarget;
import com.freevisiontech.fvmobile.utils.LruCacheUtils;
import java.util.List;
import me.iwf.photopicker.fragment.ImagePagerFragment;

/* JADX INFO: loaded from: classes33.dex */
public class FVLookAllSceneryPhotoDialog extends BaseDialog implements View.OnClickListener {
    private ImageView act_look_all_scenery_photo_close;

    /* JADX INFO: renamed from: fm */
    private FragmentManager f96fm;

    /* JADX INFO: renamed from: ft */
    private FragmentTransaction f97ft;
    private ImagePagerFragment imagePagerFragment;
    private Context mContext;
    private LinearLayout photoPagerFragment;
    private final ImageView photo_pager_image_view;
    private List<String> strings;
    private View viewScale;

    public FVLookAllSceneryPhotoDialog(Context context, List list) {
        super(context, 2130968691);
        getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new ViewOnSystemUiVisibilityChangeListenerC10531());
        this.mContext = context;
        getWindow().setLayout(-1, -1);
        setDialogAttributes(context);
        this.strings = list;
        this.photo_pager_image_view = (ImageView) findViewById(2131755598);
        String path = this.strings.get(0);
        Bitmap bitmap = LruCacheUtils.getInstance().getBitmapFromMemCache(path);
        if (bitmap != null) {
            this.photo_pager_image_view.setImageBitmap(bitmap);
        } else {
            displayImageTarget(this.photo_pager_image_view, path, getTarget(this.photo_pager_image_view, path));
        }
        this.act_look_all_scenery_photo_close = (ImageView) findViewById(2131755360);
        this.act_look_all_scenery_photo_close.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVLookAllSceneryPhotoDialog$1 */
    class ViewOnSystemUiVisibilityChangeListenerC10531 implements View.OnSystemUiVisibilityChangeListener {
        ViewOnSystemUiVisibilityChangeListenerC10531() {
        }

        @Override // android.view.View.OnSystemUiVisibilityChangeListener
        public void onSystemUiVisibilityChange(int visibility) {
            int uiOptions;
            if (Build.VERSION.SDK_INT >= 19) {
                uiOptions = 1798 | 4096;
            } else {
                uiOptions = 1798 | 1;
            }
            FVLookAllSceneryPhotoDialog.this.getWindow().getDecorView().setSystemUiVisibility(uiOptions);
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.widget.FVLookAllSceneryPhotoDialog$2 */
    class C10542 extends BitmapImageViewTarget {
        final /* synthetic */ String val$url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C10542(ImageView x0, String str) {
            super(x0);
            this.val$url = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bumptech.glide.request.target.BitmapImageViewTarget, com.bumptech.glide.request.target.ImageViewTarget
        public void setResource(Bitmap resource) {
            super.setResource(resource);
            LruCacheUtils.getInstance().addBitmapToMemoryCache(this.val$url, resource);
        }
    }

    private BitmapImageViewTarget getTarget(ImageView imageView, String url) {
        return new C10542(imageView, url);
    }

    public void displayImageTarget(ImageView imageView, String url, BitmapImageViewTarget target) {
        Glide.get(imageView.getContext());
        Glide.with(imageView.getContext()).load(url).asBitmap().diskCacheStrategy(DiskCacheStrategy.NONE).into(target);
    }

    private void setDialogAttributes(Context context) {
        Window dialogWindow = getWindow();
        WindowManager.LayoutParams lp = dialogWindow.getAttributes();
        lp.width = -1;
        lp.height = -1;
        dialogWindow.setGravity(80);
        dialogWindow.setAttributes(lp);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        switch (v.getId()) {
            case 2131755360:
                dismiss();
                break;
        }
    }
}
