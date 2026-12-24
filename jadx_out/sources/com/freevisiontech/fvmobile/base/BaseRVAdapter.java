package com.freevisiontech.fvmobile.base;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.GridLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public abstract class BaseRVAdapter<T> extends RecyclerView.Adapter<BaseViewHolder> {
    public static final int TYPE_FOOTER = -1;
    public static final int TYPE_HEADER = 1;
    public static final int TYPE_NORMAL = 0;
    public boolean isCloseItemAnim;
    public boolean isMainItem;
    public Context mContext;
    public List<T> mList;
    private OnItemClickListener mOnItemClickListener;
    public int mSpanIndex;
    public List<View> mHeaderViews = new ArrayList();
    public List<View> mFooterViews = new ArrayList();

    public interface OnItemClickListener {
        void itemSelect(int i);
    }

    public abstract int getLayoutId(int i);

    public abstract void onBind(BaseViewHolder baseViewHolder, int i);

    public BaseRVAdapter(Context context, @NonNull List<T> list) {
        this.mList = new ArrayList();
        this.mList = list;
        this.mContext = context;
    }

    public T getData(int position) {
        return this.mList.get(position);
    }

    public void updateAdapter(@NonNull List<T> list) {
        this.mList.clear();
        this.mList.addAll(list);
        notifyDataSetChanged();
    }

    public void updateData(int position, T object) {
        this.mList.set(position, object);
        if (this.isCloseItemAnim) {
            notifyDataSetChanged();
            return;
        }
        int updateIndex = startIndex(position);
        notifyItemChanged(updateIndex);
        notifyItemRangeChanged(updateIndex, this.mList.size());
    }

    public void cleanData() {
        if (!this.isCloseItemAnim) {
            this.mList.clear();
            notifyDataSetChanged();
        } else {
            int cleanIndex = this.mHeaderViews.size();
            notifyItemRangeRemoved(cleanIndex, this.mList.size());
            this.mList.clear();
            notifyItemRangeChanged(cleanIndex, this.mList.size());
        }
    }

    public void removeData(int position) {
        if (this.mList.size() > position) {
            if (this.isCloseItemAnim) {
                this.mList.remove(position);
                notifyDataSetChanged();
            } else {
                notifyItemRemoved(startIndex(position));
                this.mList.remove(position);
                notifyItemRangeChanged(startIndex(position), this.mList.size());
            }
        }
    }

    public void addDataLs(int position, @NonNull List<T> list) {
        this.mList.addAll(position, list);
        if (this.isCloseItemAnim) {
            notifyDataSetChanged();
            return;
        }
        int addIndex = startIndex(position);
        notifyItemRangeInserted(addIndex, list.size());
        notifyItemRangeChanged(addIndex, this.mList.size());
    }

    public void addDataLs(@NonNull List<T> list) {
        addDataLs(startIndex(this.mList.size()), list);
    }

    public void addData(int position, T object) {
        int startIndex = startIndex(position);
        this.mList.add(position, object);
        if (this.isCloseItemAnim) {
            notifyDataSetChanged();
        } else {
            notifyItemInserted(startIndex);
            notifyItemRangeChanged(startIndex, this.mList.size());
        }
    }

    public void addData(T object) {
        addData(startIndex(this.mList.size()), object);
    }

    public void addHeaderViews(@NonNull List<View> headerViews) {
        this.mHeaderViews.addAll(headerViews);
        notifyDataSetChanged();
    }

    public void addHeaderView(@NonNull View headerView) {
        this.mHeaderViews.add(headerView);
        notifyDataSetChanged();
    }

    public void addFooterViews(@NonNull List<View> footerViews) {
        this.mFooterViews.addAll(footerViews);
        notifyDataSetChanged();
    }

    public void addFooterView(@NonNull View footerView) {
        this.mFooterViews.add(footerView);
        notifyDataSetChanged();
    }

    private int startIndex(int doneIndex) {
        return this.mHeaderViews.size() + doneIndex;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        if (!this.mHeaderViews.isEmpty() && position < this.mHeaderViews.size()) {
            return position + 1;
        }
        if (!this.mFooterViews.isEmpty() && position >= this.mHeaderViews.size() + this.mList.size()) {
            int beforeSize = this.mHeaderViews.size() + this.mList.size();
            return (-1) - (position - beforeSize);
        }
        return 0;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.mList == null || this.mList.isEmpty()) {
            if (this.mHeaderViews == null) {
                return 0;
            }
            return (this.mFooterViews != null ? this.mFooterViews.size() : 0) + this.mHeaderViews.size();
        }
        return this.mHeaderViews.size() + this.mList.size() + this.mFooterViews.size();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public BaseViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        if (!this.mHeaderViews.isEmpty() && viewType > 0) {
            return new BaseViewHolder(this.mHeaderViews.get(viewType - 1));
        }
        if (!this.mFooterViews.isEmpty() && viewType <= -1) {
            return new BaseViewHolder(this.mFooterViews.get((-viewType) - 1));
        }
        View view = LayoutInflater.from(this.mContext).inflate(getLayoutId(viewType), parent, false);
        return new BaseViewHolder(view);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(BaseViewHolder holder, int position) {
        if (getItemViewType(position) == 0) {
            onBind(holder, position - this.mHeaderViews.size());
            if (this.mOnItemClickListener != null) {
                holder.itemView.setOnClickListener(new ViewOnClickListenerC06841(holder));
            }
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.base.BaseRVAdapter$1 */
    class ViewOnClickListenerC06841 implements View.OnClickListener {
        final /* synthetic */ BaseViewHolder val$holder;

        ViewOnClickListenerC06841(BaseViewHolder baseViewHolder) {
            this.val$holder = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseRVAdapter.this.mOnItemClickListener.itemSelect(this.val$holder.getAdapterPosition() - BaseRVAdapter.this.mHeaderViews.size());
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewRecycled(BaseViewHolder holder) {
        super.onViewRecycled(holder);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager manager = recyclerView.getLayoutManager();
        if (manager instanceof GridLayoutManager) {
            GridLayoutManager gridManager = (GridLayoutManager) manager;
            gridManager.setSpanSizeLookup(new C06852(gridManager));
        }
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.base.BaseRVAdapter$2 */
    class C06852 extends GridLayoutManager.SpanSizeLookup {
        final /* synthetic */ GridLayoutManager val$gridManager;

        C06852(GridLayoutManager gridLayoutManager) {
            this.val$gridManager = gridLayoutManager;
        }

        @Override // android.support.v7.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int position) {
            if (BaseRVAdapter.this.getItemViewType(position) != 0) {
                return this.val$gridManager.getSpanCount();
            }
            return 1;
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(BaseViewHolder holder) {
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams lp = holder.itemView.getLayoutParams();
        if (lp != null) {
            this.isMainItem = getItemViewType(holder.getLayoutPosition()) == 0;
            if (lp instanceof GridLayoutManager.LayoutParams) {
                this.mSpanIndex = ((GridLayoutManager.LayoutParams) lp).getSpanIndex();
            } else if (lp instanceof StaggeredGridLayoutManager.LayoutParams) {
                StaggeredGridLayoutManager.LayoutParams p = (StaggeredGridLayoutManager.LayoutParams) lp;
                this.mSpanIndex = p.getSpanIndex();
                p.setFullSpan(this.isMainItem ? false : true);
            }
        }
    }

    public void addItemClickListener(OnItemClickListener listener) {
        this.mOnItemClickListener = listener;
    }
}
