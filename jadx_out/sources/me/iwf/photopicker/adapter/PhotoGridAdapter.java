package me.iwf.photopicker.adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.C1695R;
import me.iwf.photopicker.entity.Photo;
import me.iwf.photopicker.entity.PhotoDirectory;
import me.iwf.photopicker.event.OnItemCheckListener;
import me.iwf.photopicker.event.OnPhotoClickListener;
import me.iwf.photopicker.utils.AndroidLifecycleUtils;

/* JADX INFO: loaded from: classes50.dex */
public class PhotoGridAdapter extends SelectableAdapter<PhotoViewHolder> {
    private static final int COL_NUMBER_DEFAULT = 3;
    public static final int ITEM_TYPE_CAMERA = 100;
    public static final int ITEM_TYPE_PHOTO = 101;
    private int columnNumber;
    private RequestManager glide;
    private boolean hasCamera;
    private int imageSize;
    private View.OnClickListener onCameraClickListener;
    private OnItemCheckListener onItemCheckListener;
    private OnPhotoClickListener onPhotoClickListener;
    private boolean previewEnable;

    public PhotoGridAdapter(Context context, RequestManager requestManager, List<PhotoDirectory> photoDirectories) {
        this.onItemCheckListener = null;
        this.onPhotoClickListener = null;
        this.onCameraClickListener = null;
        this.hasCamera = true;
        this.previewEnable = true;
        this.columnNumber = 3;
        this.photoDirectories = photoDirectories;
        this.glide = requestManager;
        setColumnNumber(context, this.columnNumber);
    }

    public PhotoGridAdapter(Context context, RequestManager requestManager, List<PhotoDirectory> photoDirectories, ArrayList<String> orginalPhotos, int colNum) {
        this(context, requestManager, photoDirectories);
        setColumnNumber(context, colNum);
        this.selectedPhotos = new ArrayList();
        if (orginalPhotos != null) {
            this.selectedPhotos.addAll(orginalPhotos);
        }
    }

    private void setColumnNumber(Context context, int columnNumber) {
        this.columnNumber = columnNumber;
        WindowManager wm = (WindowManager) context.getSystemService("window");
        DisplayMetrics metrics = new DisplayMetrics();
        wm.getDefaultDisplay().getMetrics(metrics);
        int widthPixels = metrics.widthPixels;
        this.imageSize = widthPixels / columnNumber;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return (showCamera() && position == 0) ? 100 : 101;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public PhotoViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext()).inflate(C1695R.layout.__picker_item_photo, parent, false);
        PhotoViewHolder holder = new PhotoViewHolder(itemView);
        if (viewType == 100) {
            holder.vSelected.setVisibility(8);
            holder.ivPhoto.setScaleType(ImageView.ScaleType.CENTER);
            holder.ivPhoto.setOnClickListener(new ViewOnClickListenerC16961());
        }
        return holder;
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.adapter.PhotoGridAdapter$1 */
    class ViewOnClickListenerC16961 implements View.OnClickListener {
        ViewOnClickListenerC16961() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PhotoGridAdapter.this.onCameraClickListener != null) {
                PhotoGridAdapter.this.onCameraClickListener.onClick(view);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(PhotoViewHolder holder, int position) {
        Photo photo;
        if (getItemViewType(position) == 101) {
            List<Photo> photos = getCurrentPhotos();
            if (showCamera()) {
                photo = photos.get(position - 1);
            } else {
                photo = photos.get(position);
            }
            boolean canLoadImage = AndroidLifecycleUtils.canLoadImage(holder.ivPhoto.getContext());
            if (canLoadImage) {
                this.glide.load(new File(photo.getPath())).centerCrop().dontAnimate().thumbnail(0.5f).override(this.imageSize, this.imageSize).placeholder(C1695R.drawable.__picker_ic_photo_black_48dp).error(C1695R.drawable.__picker_ic_broken_image_black_48dp).into(holder.ivPhoto);
            }
            boolean isChecked = isSelected(photo);
            holder.vSelected.setSelected(isChecked);
            holder.ivPhoto.setSelected(isChecked);
            holder.ivPhoto.setOnClickListener(new ViewOnClickListenerC16972(holder));
            holder.vSelected.setOnClickListener(new ViewOnClickListenerC16983(holder, photo));
            return;
        }
        holder.ivPhoto.setImageResource(C1695R.drawable.__picker_camera);
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.adapter.PhotoGridAdapter$2 */
    class ViewOnClickListenerC16972 implements View.OnClickListener {
        final /* synthetic */ PhotoViewHolder val$holder;

        ViewOnClickListenerC16972(PhotoViewHolder photoViewHolder) {
            this.val$holder = photoViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (PhotoGridAdapter.this.onPhotoClickListener != null) {
                int pos = this.val$holder.getAdapterPosition();
                if (PhotoGridAdapter.this.previewEnable) {
                    PhotoGridAdapter.this.onPhotoClickListener.onClick(view, pos, PhotoGridAdapter.this.showCamera());
                } else {
                    this.val$holder.vSelected.performClick();
                }
            }
        }
    }

    /* JADX INFO: renamed from: me.iwf.photopicker.adapter.PhotoGridAdapter$3 */
    class ViewOnClickListenerC16983 implements View.OnClickListener {
        final /* synthetic */ PhotoViewHolder val$holder;
        final /* synthetic */ Photo val$photo;

        ViewOnClickListenerC16983(PhotoViewHolder photoViewHolder, Photo photo) {
            this.val$holder = photoViewHolder;
            this.val$photo = photo;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int pos = this.val$holder.getAdapterPosition();
            boolean isEnable = true;
            if (PhotoGridAdapter.this.onItemCheckListener != null) {
                isEnable = PhotoGridAdapter.this.onItemCheckListener.onItemCheck(pos, this.val$photo, (PhotoGridAdapter.this.isSelected(this.val$photo) ? -1 : 1) + PhotoGridAdapter.this.getSelectedPhotos().size());
            }
            if (isEnable) {
                PhotoGridAdapter.this.toggleSelection(this.val$photo);
                PhotoGridAdapter.this.notifyItemChanged(pos);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int photosCount = this.photoDirectories.size() == 0 ? 0 : getCurrentPhotos().size();
        if (showCamera()) {
            return photosCount + 1;
        }
        return photosCount;
    }

    public static class PhotoViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivPhoto;
        private View vSelected;

        public PhotoViewHolder(View itemView) {
            super(itemView);
            this.ivPhoto = (ImageView) itemView.findViewById(C1695R.id.iv_photo);
            this.vSelected = itemView.findViewById(C1695R.id.v_selected);
        }
    }

    public void setOnItemCheckListener(OnItemCheckListener onItemCheckListener) {
        this.onItemCheckListener = onItemCheckListener;
    }

    public void setOnPhotoClickListener(OnPhotoClickListener onPhotoClickListener) {
        this.onPhotoClickListener = onPhotoClickListener;
    }

    public void setOnCameraClickListener(View.OnClickListener onCameraClickListener) {
        this.onCameraClickListener = onCameraClickListener;
    }

    public ArrayList<String> getSelectedPhotoPaths() {
        ArrayList<String> selectedPhotoPaths = new ArrayList<>(getSelectedItemCount());
        for (String photo : this.selectedPhotos) {
            selectedPhotoPaths.add(photo);
        }
        return selectedPhotoPaths;
    }

    public void setShowCamera(boolean hasCamera) {
        this.hasCamera = hasCamera;
    }

    public void setPreviewEnable(boolean previewEnable) {
        this.previewEnable = previewEnable;
    }

    public boolean showCamera() {
        return this.hasCamera && this.currentDirectoryIndex == 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(PhotoViewHolder holder) {
        Glide.clear(holder.ivPhoto);
        super.onViewRecycled(holder);
    }
}
