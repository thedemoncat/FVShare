package com.freevisiontech.fvmobile.base.recyclerview.base;

import android.util.SparseArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class ViewHolder {
    private View view;
    private SparseArray<View> viewHolder = new SparseArray<>();

    public static ViewHolder getViewHolder(View view) {
        ViewHolder viewHolder = (ViewHolder) view.getTag();
        if (viewHolder == null) {
            ViewHolder viewHolder2 = new ViewHolder(view);
            view.setTag(viewHolder2);
            return viewHolder2;
        }
        return viewHolder;
    }

    private ViewHolder(View view) {
        this.view = view;
        view.setTag(this.viewHolder);
    }

    public <T extends View> T get(int i) {
        T t = (T) this.viewHolder.get(i);
        if (t == null) {
            T t2 = (T) this.view.findViewById(i);
            this.viewHolder.put(i, t2);
            return t2;
        }
        return t;
    }

    public View getConvertView() {
        return this.view;
    }

    public TextView getTextView(int id) {
        return (TextView) get(id);
    }

    public Button getButton(int id) {
        return (Button) get(id);
    }

    public ImageView getImageView(int id) {
        return (ImageView) get(id);
    }

    public void setTextView(int id, CharSequence charSequence) {
        getTextView(id).setText(charSequence);
    }
}
