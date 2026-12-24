package me.iwf.photopicker.event;

import me.iwf.photopicker.entity.Photo;

/* JADX INFO: loaded from: classes50.dex */
public interface Selectable {
    void clearSelection();

    int getSelectedItemCount();

    boolean isSelected(Photo photo);

    void toggleSelection(Photo photo);
}
