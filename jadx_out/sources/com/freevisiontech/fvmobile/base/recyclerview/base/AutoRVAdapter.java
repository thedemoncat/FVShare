package com.freevisiontech.fvmobile.base.recyclerview.base;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public abstract class AutoRVAdapter extends RecyclerView.Adapter<RVHolder> {
    private Context context;
    public List<?> list;
    private AdapterView.OnItemClickListener onItemClickListener;

    public abstract void onBindViewHolder(ViewHolder viewHolder, int i);

    public abstract int onCreateViewLayoutID(int i);

    public AutoRVAdapter(Context context, List<?> list) {
        this.context = context;
        this.list = list;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RVHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(this.context).inflate(onCreateViewLayoutID(viewType), (ViewGroup) null);
        return new RVHolder(view);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(RVHolder holder) {
        super.onViewRecycled(holder);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RVHolder holder, int position) {
        onBindViewHolder(holder.getViewHolder(), position);
        if (this.onItemClickListener != null) {
            holder.itemView.setOnClickListener(new ViewOnClickListenerC06861(holder));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.base.recyclerview.base.AutoRVAdapter$1 */
    class ViewOnClickListenerC06861 implements View.OnClickListener {
        final /* synthetic */ RVHolder val$holder;

        ViewOnClickListenerC06861(RVHolder rVHolder) {
            this.val$holder = rVHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            AutoRVAdapter.this.onItemClickListener.onItemClick(null, v, this.val$holder.getLayoutPosition(), this.val$holder.getItemId());
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.list == null) {
            return 0;
        }
        return this.list.size();
    }

    public AdapterView.OnItemClickListener getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public void setOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
    }
}
