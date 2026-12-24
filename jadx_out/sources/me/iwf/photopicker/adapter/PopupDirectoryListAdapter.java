package me.iwf.photopicker.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.RequestManager;
import java.util.ArrayList;
import java.util.List;
import me.iwf.photopicker.C1695R;
import me.iwf.photopicker.entity.PhotoDirectory;

/* JADX INFO: loaded from: classes50.dex */
public class PopupDirectoryListAdapter extends BaseAdapter {
    private List<PhotoDirectory> directories;
    private RequestManager glide;

    public PopupDirectoryListAdapter(RequestManager glide, List<PhotoDirectory> directories) {
        this.directories = new ArrayList();
        this.directories = directories;
        this.glide = glide;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.directories.size();
    }

    @Override // android.widget.Adapter
    public PhotoDirectory getItem(int position) {
        return this.directories.get(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return this.directories.get(position).hashCode();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            LayoutInflater mLayoutInflater = LayoutInflater.from(parent.getContext());
            convertView = mLayoutInflater.inflate(C1695R.layout.__picker_item_directory, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }
        holder.bindData(this.directories.get(position));
        return convertView;
    }

    private class ViewHolder {
        public ImageView ivCover;
        public TextView tvCount;
        public TextView tvName;

        public ViewHolder(View rootView) {
            this.ivCover = (ImageView) rootView.findViewById(C1695R.id.iv_dir_cover);
            this.tvName = (TextView) rootView.findViewById(C1695R.id.tv_dir_name);
            this.tvCount = (TextView) rootView.findViewById(C1695R.id.tv_dir_count);
        }

        public void bindData(PhotoDirectory directory) {
            PopupDirectoryListAdapter.this.glide.load(directory.getCoverPath()).dontAnimate().thumbnail(0.1f).into(this.ivCover);
            this.tvName.setText(directory.getName());
            this.tvCount.setText(this.tvCount.getContext().getString(C1695R.string.__picker_image_count, Integer.valueOf(directory.getPhotos().size())));
        }
    }
}
