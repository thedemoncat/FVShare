package com.freevisiontech.fvmobile.base.recyclerview.base;

import android.support.v7.widget.RecyclerView;
import android.view.View;

/* JADX INFO: loaded from: classes33.dex */
public class RVHolder extends RecyclerView.ViewHolder {
    private ViewHolder viewHolder;

    public RVHolder(View itemView) {
        super(itemView);
        this.viewHolder = ViewHolder.getViewHolder(itemView);
    }

    public ViewHolder getViewHolder() {
        return this.viewHolder;
    }
}
