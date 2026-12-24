package com.freevisiontech.fvmobile.base.recyclerview.base;

import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class BaseRecyclerAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int TYPE_FOOTER = 7899;
    public static final int TYPE_HEADER = 7898;
    public static final int TYPE_MANAGER_GRID = 2;
    public static final int TYPE_MANAGER_LINEAR = 1;
    public static final int TYPE_MANAGER_OTHER = 0;
    public static final int TYPE_MANAGER_STAGGERED_GRID = 3;
    private RecyclerView.Adapter<RecyclerView.ViewHolder> mAdapter;
    private int mManagerType;
    private OnItemClickListener onItemClickListener;
    private OnItemLongClickListener onItemLongClickListener;
    private List<View> mHeaders = new ArrayList();
    private List<View> mFooters = new ArrayList();
    private RecyclerView.AdapterDataObserver adapterDataObserver = new C06871();

    public interface OnItemClickListener {
        void onItemClick(BaseRecyclerAdapter baseRecyclerAdapter, RecyclerView.ViewHolder viewHolder, int i);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(BaseRecyclerAdapter baseRecyclerAdapter, RecyclerView.ViewHolder viewHolder, int i);
    }

    public int getHeadSize() {
        return this.mHeaders.size();
    }

    public int getFootSize() {
        return this.mFooters.size();
    }

    public int getManagerType() {
        return this.mManagerType;
    }

    public void notifyDataSetChangedHF() {
        notifyDataSetChanged();
    }

    public void notifyItemChangedHF(int position) {
        notifyItemChanged(getRealPosition(position));
    }

    public void notifyItemMovedHF(int fromPosition, int toPosition) {
        notifyItemMovedHF(getRealPosition(fromPosition), getRealPosition(toPosition));
    }

    public void notifyItemRangeChangedHF(int positionStart, int itemCount) {
        notifyItemRangeChanged(getRealPosition(positionStart), itemCount);
    }

    public void notifyItemRangeRemovedHF(int positionStart, int itemCount) {
        notifyItemRangeRemoved(getRealPosition(positionStart), itemCount);
    }

    public void notifyItemRemovedHF(int position) {
        notifyItemRemoved(getRealPosition(position));
    }

    public void notifyItemInsertedHF(int position) {
        notifyItemInserted(getRealPosition(position));
    }

    public void notifyItemRangeInsertedHF(int positionStart, int itemCount) {
        notifyItemRangeInserted(getRealPosition(positionStart), itemCount);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final long getItemId(int position) {
        return getItemIdHF(getRealPosition(position));
    }

    public long getItemIdHF(int position) {
        return this.mAdapter.getItemId(position);
    }

    public RecyclerView.ViewHolder onCreateViewHolderHF(ViewGroup viewGroup, int type) {
        return this.mAdapter.onCreateViewHolder(viewGroup, type);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int type) {
        if (type != 7898 && type != 7899) {
            return onCreateViewHolderHF(viewGroup, type);
        }
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        return new HeaderFooterViewHolder(frameLayout);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder vh, int position) {
        if (isHeader(position)) {
            View v = this.mHeaders.get(position);
            prepareHeaderFooter((HeaderFooterViewHolder) vh, v);
        } else if (isFooter(position)) {
            View v2 = this.mFooters.get((position - getItemCountHF()) - this.mHeaders.size());
            prepareHeaderFooter((HeaderFooterViewHolder) vh, v2);
        } else {
            vh.itemView.setOnClickListener(new MyOnClickListener(vh));
            vh.itemView.setOnLongClickListener(new MyOnLongClickListener(vh));
            onBindViewHolderHF(vh, getRealPosition(position));
        }
    }

    public int getRealPosition(int position) {
        return position - this.mHeaders.size();
    }

    public void onBindViewHolderHF(RecyclerView.ViewHolder vh, int position) {
        this.mAdapter.onBindViewHolder(vh, position);
    }

    private void prepareHeaderFooter(HeaderFooterViewHolder vh, View view) {
        if (this.mManagerType == 3) {
            StaggeredGridLayoutManager.LayoutParams layoutParams = new StaggeredGridLayoutManager.LayoutParams(-1, -1);
            layoutParams.setFullSpan(true);
            vh.itemView.setLayoutParams(layoutParams);
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        vh.base.removeAllViews();
        vh.base.addView(view);
    }

    private boolean isHeader(int position) {
        return position < this.mHeaders.size();
    }

    private boolean isFooter(int position) {
        return position >= this.mHeaders.size() + getItemCountHF();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.mHeaders.size() + getItemCountHF() + this.mFooters.size();
    }

    public int getItemCountHF() {
        return this.mAdapter.getItemCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public final int getItemViewType(int position) {
        if (isHeader(position)) {
            return 7898;
        }
        if (isFooter(position)) {
            return 7899;
        }
        int type = getItemViewTypeHF(getRealPosition(position));
        if (type == 7898 || type == 7899) {
            throw new IllegalArgumentException("Item type cannot equal 7898 or 7899");
        }
        return type;
    }

    public int getItemViewTypeHF(int position) {
        return this.mAdapter.getItemViewType(position);
    }

    public void addHeader(View header) {
        if (!this.mHeaders.contains(header)) {
            this.mHeaders.add(header);
            notifyItemInserted(this.mHeaders.size() - 1);
        }
    }

    public void removeHeader(View header) {
        if (this.mHeaders.contains(header)) {
            notifyItemRemoved(this.mHeaders.indexOf(header));
            this.mHeaders.remove(header);
        }
    }

    public void addFooter(View footer) {
        if (!this.mFooters.contains(footer)) {
            this.mFooters.add(footer);
            notifyItemInserted(((this.mHeaders.size() + getItemCountHF()) + this.mFooters.size()) - 1);
        }
    }

    public void removeFooter(View footer) {
        if (this.mFooters.contains(footer)) {
            notifyItemRemoved(this.mHeaders.size() + getItemCountHF() + this.mFooters.indexOf(footer));
            this.mFooters.remove(footer);
        }
    }

    public static class HeaderFooterViewHolder extends RecyclerView.ViewHolder {
        FrameLayout base;

        public HeaderFooterViewHolder(View itemView) {
            super(itemView);
            this.base = (FrameLayout) itemView;
        }
    }

    public OnItemClickListener getOnItemClickListener() {
        return this.onItemClickListener;
    }

    public void setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.onItemClickListener = onItemClickListener;
        Log.d("eeee", "setOnItemClickListener " + this.onItemClickListener);
    }

    public OnItemLongClickListener getOnItemLongClickListener() {
        return this.onItemLongClickListener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener onItemLongClickListener) {
        this.onItemLongClickListener = onItemLongClickListener;
    }

    private class MyOnClickListener implements View.OnClickListener {

        /* JADX INFO: renamed from: vh */
        private RecyclerView.ViewHolder f82vh;

        public MyOnClickListener(RecyclerView.ViewHolder vh) {
            this.f82vh = vh;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            int position = BaseRecyclerAdapter.this.getRealPosition(this.f82vh.getLayoutPosition());
            if (BaseRecyclerAdapter.this.onItemClickListener != null) {
                BaseRecyclerAdapter.this.onItemClickListener.onItemClick(BaseRecyclerAdapter.this, this.f82vh, position);
            }
            BaseRecyclerAdapter.this.onItemClick(this.f82vh, position);
        }
    }

    private class MyOnLongClickListener implements View.OnLongClickListener {

        /* JADX INFO: renamed from: vh */
        private RecyclerView.ViewHolder f83vh;

        public MyOnLongClickListener(RecyclerView.ViewHolder vh) {
            this.f83vh = vh;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View v) {
            int position = BaseRecyclerAdapter.this.getRealPosition(this.f83vh.getLayoutPosition());
            if (BaseRecyclerAdapter.this.onItemLongClickListener != null) {
                BaseRecyclerAdapter.this.onItemLongClickListener.onItemLongClick(BaseRecyclerAdapter.this, this.f83vh, position);
            }
            BaseRecyclerAdapter.this.onItemLongClick(this.f83vh, position);
            return true;
        }
    }

    protected void onItemClick(RecyclerView.ViewHolder vh, int position) {
    }

    protected void onItemLongClick(RecyclerView.ViewHolder vh, int position) {
    }

    public BaseRecyclerAdapter(RecyclerView.Adapter<RecyclerView.ViewHolder> adapter) {
        this.mAdapter = adapter;
        adapter.registerAdapterDataObserver(this.adapterDataObserver);
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.base.recyclerview.base.BaseRecyclerAdapter$1 */
    class C06871 extends RecyclerView.AdapterDataObserver {
        C06871() {
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            BaseRecyclerAdapter.this.notifyDataSetChanged();
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int positionStart, int itemCount) {
            BaseRecyclerAdapter.this.notifyItemRangeChanged(BaseRecyclerAdapter.this.getHeadSize() + positionStart, itemCount);
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int positionStart, int itemCount) {
            BaseRecyclerAdapter.this.notifyItemRangeInserted(BaseRecyclerAdapter.this.getHeadSize() + positionStart, itemCount);
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int positionStart, int itemCount) {
            BaseRecyclerAdapter.this.notifyItemRangeRemoved(BaseRecyclerAdapter.this.getHeadSize() + positionStart, itemCount);
        }

        @Override // android.support.v7.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int fromPosition, int toPosition, int itemCount) {
            BaseRecyclerAdapter.this.notifyItemMoved(BaseRecyclerAdapter.this.getHeadSize() + fromPosition, BaseRecyclerAdapter.this.getHeadSize() + toPosition);
        }
    }
}
