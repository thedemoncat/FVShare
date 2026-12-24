package com.p004ny.ijk.upplayer.media;

import android.content.Context;
import android.support.v7.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TableLayout;
import android.widget.TextView;
import com.p004ny.ijk.upplayer.C1437R;

/* JADX INFO: loaded from: classes39.dex */
public class TableLayoutBinder {
    private Context mContext;
    public TableLayout mTableLayout;
    public ViewGroup mTableView;

    public TableLayoutBinder(Context context) {
        this(context, C1437R.layout.table_media_info);
    }

    public TableLayoutBinder(Context context, int layoutResourceId) {
        this.mContext = context;
        this.mTableView = (ViewGroup) LayoutInflater.from(this.mContext).inflate(layoutResourceId, (ViewGroup) null);
        this.mTableLayout = (TableLayout) this.mTableView.findViewById(C1437R.id.table);
    }

    public TableLayoutBinder(Context context, TableLayout tableLayout) {
        this.mContext = context;
        this.mTableView = tableLayout;
        this.mTableLayout = tableLayout;
    }

    public View appendRow1(String name, String value) {
        return appendRow(C1437R.layout.table_media_info_row1, name, value);
    }

    public View appendRow1(int nameId, String value) {
        return appendRow1(this.mContext.getString(nameId), value);
    }

    public View appendRow2(String name, String value) {
        return appendRow(C1437R.layout.table_media_info_row2, name, value);
    }

    public View appendRow2(int nameId, String value) {
        return appendRow2(this.mContext.getString(nameId), value);
    }

    public View appendSection(String name) {
        return appendRow(C1437R.layout.table_media_info_section, name, null);
    }

    public View appendSection(int nameId) {
        return appendSection(this.mContext.getString(nameId));
    }

    public View appendRow(int layoutId, String name, String value) {
        ViewGroup rowView = (ViewGroup) LayoutInflater.from(this.mContext).inflate(layoutId, (ViewGroup) this.mTableLayout, false);
        setNameValueText(rowView, name, value);
        this.mTableLayout.addView(rowView);
        return rowView;
    }

    public ViewHolder obtainViewHolder(View rowView) {
        ViewHolder viewHolder = (ViewHolder) rowView.getTag();
        if (viewHolder == null) {
            ViewHolder viewHolder2 = new ViewHolder(null);
            viewHolder2.mNameTextView = (TextView) rowView.findViewById(C1437R.id.name);
            viewHolder2.mValueTextView = (TextView) rowView.findViewById(C1437R.id.value);
            rowView.setTag(viewHolder2);
            return viewHolder2;
        }
        return viewHolder;
    }

    public void setNameValueText(View rowView, String name, String value) {
        ViewHolder viewHolder = obtainViewHolder(rowView);
        viewHolder.setName(name);
        viewHolder.setValue(value);
    }

    public void setValueText(View rowView, String value) {
        ViewHolder viewHolder = obtainViewHolder(rowView);
        viewHolder.setValue(value);
    }

    public ViewGroup buildLayout() {
        return this.mTableView;
    }

    public AlertDialog.Builder buildAlertDialogBuilder() {
        AlertDialog.Builder dlgBuilder = new AlertDialog.Builder(this.mContext);
        dlgBuilder.setView(buildLayout());
        return dlgBuilder;
    }

    private static class ViewHolder {
        public TextView mNameTextView;
        public TextView mValueTextView;

        private ViewHolder() {
        }

        /* synthetic */ ViewHolder(C14621 x0) {
            this();
        }

        public void setName(String name) {
            if (this.mNameTextView != null) {
                this.mNameTextView.setText(name);
            }
        }

        public void setValue(String value) {
            if (this.mValueTextView != null) {
                this.mValueTextView.setText(value);
            }
        }
    }
}
