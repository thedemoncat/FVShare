package com.freevisiontech.fvmobile.model.adrecord;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import com.freevisiontech.fvmobile.utils.BleAdRecordUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes33.dex */
public class AdRecordStore implements Parcelable {
    public static final Parcelable.Creator<AdRecordStore> CREATOR = new C08991();
    private static final String LOCAL_NAME_COMPLETE = "local_name_complete";
    private static final String LOCAL_NAME_SHORT = "local_name_short";
    private static final String RECORDS_ARRAY = "records_array";
    private final SparseArray<AdRecord> mAdRecords;
    private final String mLocalNameComplete;
    private final String mLocalNameShort;

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.model.adrecord.AdRecordStore$1 */
    static class C08991 implements Parcelable.Creator<AdRecordStore> {
        C08991() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdRecordStore createFromParcel(Parcel in) {
            return new AdRecordStore(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AdRecordStore[] newArray(int size) {
            return new AdRecordStore[size];
        }
    }

    public AdRecordStore(Parcel in) {
        Bundle b = in.readBundle(getClass().getClassLoader());
        this.mAdRecords = b.getSparseParcelableArray("records_array");
        this.mLocalNameComplete = b.getString("local_name_complete");
        this.mLocalNameShort = b.getString("local_name_short");
    }

    public AdRecordStore(SparseArray<AdRecord> adRecords) {
        this.mAdRecords = adRecords;
        this.mLocalNameComplete = BleAdRecordUtil.getRecordDataAsString(this.mAdRecords.get(9));
        this.mLocalNameShort = BleAdRecordUtil.getRecordDataAsString(this.mAdRecords.get(8));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getLocalNameComplete() {
        return this.mLocalNameComplete;
    }

    public String getLocalNameShort() {
        return this.mLocalNameShort;
    }

    public AdRecord getRecord(int record) {
        return this.mAdRecords.get(record);
    }

    public String getRecordDataAsString(int record) {
        return BleAdRecordUtil.getRecordDataAsString(this.mAdRecords.get(record));
    }

    public Collection<AdRecord> getRecordsAsCollection() {
        return Collections.unmodifiableCollection(asList(this.mAdRecords));
    }

    public boolean isRecordPresent(int record) {
        return this.mAdRecords.indexOfKey(record) >= 0;
    }

    public String toString() {
        return "AdRecordStore [mLocalNameComplete=" + this.mLocalNameComplete + ", mLocalNameShort=" + this.mLocalNameShort + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int arg1) {
        Bundle b = new Bundle();
        b.putString("local_name_complete", this.mLocalNameComplete);
        b.putString("local_name_short", this.mLocalNameShort);
        b.putSparseParcelableArray("records_array", this.mAdRecords);
        parcel.writeBundle(b);
    }

    public static <C> Collection<C> asList(SparseArray<C> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        Collection<C> arrayList = new ArrayList<>(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            arrayList.add(sparseArray.valueAt(i));
        }
        return arrayList;
    }
}
