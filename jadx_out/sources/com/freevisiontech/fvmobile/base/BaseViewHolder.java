package com.freevisiontech.fvmobile.base;

import android.graphics.Bitmap;
import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;

/* JADX INFO: loaded from: classes33.dex */
public class BaseViewHolder extends RecyclerView.ViewHolder {
    private View mConvertView;
    private SparseArray<View> mViews;

    public BaseViewHolder(View view) {
        super(view);
        this.mViews = new SparseArray<>();
        this.mViews = new SparseArray<>();
        this.mConvertView = this.itemView;
        this.mConvertView.setTag(this.mViews);
    }

    public <T extends View> T getView(int i) {
        T t = (T) this.mViews.get(i);
        if (t == null) {
            T t2 = (T) this.mConvertView.findViewById(i);
            this.mViews.put(i, t2);
            return t2;
        }
        return t;
    }

    public ImageView getImageView(int id) {
        return (ImageView) getView(id);
    }

    public TextView getTextView(int id) {
        return (TextView) getView(id);
    }

    public Button getButton(int id) {
        return (Button) getView(id);
    }

    public void setImageResource(int id, int resId) {
        getImageView(id).setImageResource(resId);
    }

    public void setImageResource(int id, Bitmap bmp) {
        getImageView(id).setImageBitmap(bmp);
    }

    public void setTextView(int id, CharSequence charSequence) {
        getTextView(id).setText(((Object) charSequence) + "");
    }

    public void setVisibility(int id, boolean isVisibility) {
        getView(id).setVisibility(isVisibility ? 0 : 8);
    }

    public void setCheckStats(int id, boolean isCheck) {
        if (getView(id) instanceof CheckBox) {
            ((CheckBox) getView(id)).setChecked(isCheck);
        } else if (getView(id) instanceof RadioButton) {
            ((RadioButton) getView(id)).setChecked(isCheck);
        }
    }
}
