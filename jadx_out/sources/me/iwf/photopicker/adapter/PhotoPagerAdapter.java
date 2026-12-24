package me.iwf.photopicker.adapter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.v4.view.PagerAdapter;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.p004ny.ijk.upplayer.p005ui.PlayActivity;
import java.io.File;
import java.util.ArrayList;
import me.iwf.photopicker.C1695R;
import me.iwf.photopicker.utils.AndroidLifecycleUtils;
import me.iwf.photopicker.utils.PpEventConstant;
import me.iwf.photopicker.widget.control.DataChangeNotification;
import me.iwf.photopicker.widget.control.IssueKey;

/* JADX INFO: loaded from: classes50.dex */
public class PhotoPagerAdapter extends PagerAdapter {
    private ImageView act_play_video_buttom;
    private Activity activity;
    private Context context;
    private RequestManager mGlide;
    private String path;
    private ArrayList<String> paths;

    public PhotoPagerAdapter(RequestManager glide, ArrayList<String> paths, Activity activity) {
        this.paths = new ArrayList<>();
        this.paths = paths;
        this.mGlide = glide;
        this.activity = activity;
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup container, int position) {
        Uri uri;
        this.context = container.getContext();
        View itemView = LayoutInflater.from(this.context).inflate(C1695R.layout.__picker_picker_item_pager, container, false);
        ImageView imageView = (ImageView) itemView.findViewById(C1695R.id.iv_pager);
        this.act_play_video_buttom = (ImageView) itemView.findViewById(C1695R.id.act_play_video_buttom);
        String camera = this.context.getSharedPreferences("user", 0).getString("camera", "");
        if (camera.equals("0")) {
            this.act_play_video_buttom.setVisibility(8);
        } else if (camera.equals("1")) {
            this.act_play_video_buttom.setVisibility(0);
        }
        this.path = this.paths.get(position);
        if (this.path.startsWith("http")) {
            uri = Uri.parse(this.path);
        } else {
            uri = Uri.fromFile(new File(this.path));
        }
        boolean canLoadImage = AndroidLifecycleUtils.canLoadImage(this.context);
        if (canLoadImage) {
            this.mGlide.load(uri).placeholder(C1695R.drawable.__picker_ic_photo_black_48dp).error(C1695R.drawable.__picker_ic_broken_image_black_48dp).into(imageView);
        }
        imageView.setOnClickListener(new ViewOnClickListenerC16991());
        this.act_play_video_buttom.setOnClickListener(new ViewOnClickListenerC17002(position));
        container.addView(itemView);
        return itemView;
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.adapter.PhotoPagerAdapter$1 */
    class ViewOnClickListenerC16991 implements View.OnClickListener {
        ViewOnClickListenerC16991() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if ((PhotoPagerAdapter.this.context instanceof Activity) && !((Activity) PhotoPagerAdapter.this.context).isFinishing()) {
                String look = PhotoPagerAdapter.this.context.getSharedPreferences("user", 0).getString("camera", "");
                if (look.equals("0")) {
                    DataChangeNotification.getInstance().notifyDataChanged(IssueKey.LOOK_PHOTO_TOP_BUTTOM);
                } else if (look.equals("1")) {
                    DataChangeNotification.getInstance().notifyDataChanged(IssueKey.LOOK_VIDEO_TOP_BUTTOM);
                }
            }
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.adapter.PhotoPagerAdapter$2 */
    class ViewOnClickListenerC17002 implements View.OnClickListener {
        final /* synthetic */ int val$position;

        ViewOnClickListenerC17002(int i) {
            this.val$position = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            Intent intent = new Intent(new Intent(PhotoPagerAdapter.this.activity, (Class<?>) PlayActivity.class));
            intent.putStringArrayListExtra("urls", PhotoPagerAdapter.this.paths);
            intent.putExtra("position", this.val$position);
            PhotoPagerAdapter.this.activity.startActivity(intent);
        }
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return this.paths.size();
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object object) {
        return view == object;
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup container, int position, Object object) {
        container.removeView((View) object);
        Glide.clear((View) object);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object object) {
        return -2;
    }

    public void playByPtz() {
        Log.e("ViltaX", "--case STATUS_PLAY:");
        Intent intent = new Intent(new Intent(this.activity, (Class<?>) PlayActivity.class));
        intent.putStringArrayListExtra("urls", this.paths);
        intent.putExtra("position", PpEventConstant.FM210_VIDEO_POSITION);
        this.activity.startActivity(intent);
    }
}
