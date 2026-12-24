package com.freevisiontech.fvmobile.adapter;

import android.content.Context;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.freevisiontech.fvmobile.base.recyclerview.base.BaseRecyclerAdapter;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class FVShiPingFragRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private Context context;
    private List<String> list;
    private LayoutInflater mLayoutInflater;
    private String worth;

    public FVShiPingFragRecyclerAdapter(Context context, List<String> list) {
        this.context = context;
        this.list = list;
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    public FVShiPingFragRecyclerAdapter(Context context) {
        this.context = context;
        this.mLayoutInflater = LayoutInflater.from(context);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View convertview = this.mLayoutInflater.inflate(2130968817, parent, false);
        return new MyViewHolder(convertview);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder hd, int position) {
        MyViewHolder holder = (MyViewHolder) hd;
        holder.recycler_item.setLayoutManager(new GridLayoutManager(holder.recycler_item.getContext(), 3));
        FVShiPingFragItemRecyclerAdapter adapter = new FVShiPingFragItemRecyclerAdapter(holder.recycler_item.getContext());
        BaseRecyclerAdapter recyclerAdapter = new BaseRecyclerAdapter(adapter);
        holder.recycler_item.setAdapter(recyclerAdapter);
        adapter.setData(this.list);
        adapter.notifyDataSetChanged();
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
        private final RecyclerView recycler_item;

        public MyViewHolder(View itemView) {
            super(itemView);
            this.recycler_item = (RecyclerView) itemView.findViewById(2131756284);
        }
    }
}
