package com.freevisiontech.fvmobile.adapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.freevisiontech.fvmobile.widget.view.IntentKey;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class FVShiPingFragItemRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private List<String> list;
    private LayoutInflater mLayoutInflater;
    private String worth;

    public FVShiPingFragItemRecyclerAdapter(Context context, List<String> list) {
        this.context = context;
        this.list = list;
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    public FVShiPingFragItemRecyclerAdapter(Context context) {
        this.context = context;
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View convertview = this.mLayoutInflater.inflate(2130968813, parent, false);
        return new MyViewHolder(convertview);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder hd, int position) {
        MyViewHolder holder = (MyViewHolder) hd;
        String path = IntentKey.FILE_PATH + this.list.get(position);
        Glide.with(this.context).load(path).into(holder.recycler_item_image);
    }

    public void setData(List<String> list) {
        this.list = list;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.list == null) {
            return 0;
        }
        return this.list.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder {
        private final ImageView recycler_item_image;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.recycler_item_image = (ImageView) itemView.findViewById(2131756265);
        }
    }
}
