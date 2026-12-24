package com.freevisiontech.fvmobile.bean;

/* JADX INFO: loaded from: classes33.dex */
public class CameraSecondItem {
    public int ItemType;
    public int iconID;
    public boolean isItemSelect;
    public int itemID;
    public String textID;
    public int type;

    public CameraSecondItem(int itemID, int itemType, boolean isItemSelect) {
        this(0, itemID, itemType, isItemSelect);
    }

    public CameraSecondItem(int type, int itemID, int itemType, boolean isItemSelect) {
        this.type = type;
        this.itemID = itemID;
        this.ItemType = itemType;
        this.isItemSelect = isItemSelect;
    }

    public CameraSecondItem(int type, String textID, int iconID, boolean isItemSelect) {
        this.type = type;
        this.textID = textID;
        this.iconID = iconID;
        this.isItemSelect = isItemSelect;
    }
}
