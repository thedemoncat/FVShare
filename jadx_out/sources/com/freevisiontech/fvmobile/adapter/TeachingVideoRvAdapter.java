package com.freevisiontech.fvmobile.adapter;

import android.graphics.Color;
import android.support.v7.widget.RecyclerView;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.freevisiontech.fvmobile.bean.TeachingVideo;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class TeachingVideoRvAdapter extends RecyclerView.Adapter<VideoViewHolder> {
    private List<TeachingVideo> mData;

    public TeachingVideoRvAdapter(List<TeachingVideo> mData) {
        this.mData = mData;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public VideoViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        View itemView = inflater.inflate(2130968728, parent, false);
        return new VideoViewHolder(itemView);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(VideoViewHolder holder, int position) {
        holder.itemTitleTv.setText(this.mData.get(position).getVideoTitle());
        holder.itemContentTv.setText(this.mData.get(position).getVideoContent());
        holder.itemContentTv.setLinkTextColor(Color.parseColor("#3b44fe"));
        holder.itemContentTv.setMovementMethod(LinkMovementMethod.getInstance());
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.mData.size();
    }

    class VideoViewHolder extends RecyclerView.ViewHolder {
        TextView itemContentTv;
        TextView itemTitleTv;

        public VideoViewHolder(View itemView) {
            super(itemView);
            this.itemTitleTv = (TextView) itemView.findViewById(2131755822);
            this.itemContentTv = (TextView) itemView.findViewById(2131755823);
        }
    }
}
