package com.freevisiontech.fvmobile.utils;

import android.util.SparseArray;
import com.freevisiontech.fvmobile.model.adrecord.AdRecord;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class BleAdRecordUtil {
    private BleAdRecordUtil() {
    }

    public static String getRecordDataAsString(AdRecord nameRecord) {
        return nameRecord == null ? "" : new String(nameRecord.getData());
    }

    public static byte[] getServiceData(AdRecord serviceData) {
        if (serviceData == null || serviceData.getType() != 22) {
            return null;
        }
        byte[] raw = serviceData.getData();
        return Arrays.copyOfRange(raw, 2, raw.length);
    }

    public static int getServiceDataUuid(AdRecord serviceData) {
        if (serviceData == null || serviceData.getType() != 22) {
            return -1;
        }
        byte[] raw = serviceData.getData();
        int uuid = (raw[1] & 255) << 8;
        return uuid + (raw[0] & 255);
    }

    public static List<AdRecord> parseScanRecordAsList(byte[] scanRecord) {
        int type;
        List<AdRecord> records = new ArrayList<>();
        int index = 0;
        while (index < scanRecord.length) {
            int index2 = index + 1;
            int length = scanRecord[index];
            if (length == 0 || (type = BleConvertUtil.getIntFromByte(scanRecord[index2])) == 0) {
                break;
                break;
            }
            byte[] data = Arrays.copyOfRange(scanRecord, index2 + 1, index2 + length);
            records.add(new AdRecord(length, type, data));
            index = index2 + length;
        }
        return Collections.unmodifiableList(records);
    }

    public static Map<Integer, AdRecord> parseScanRecordAsMap(byte[] scanRecord) {
        int type;
        Map<Integer, AdRecord> records = new HashMap<>();
        int index = 0;
        while (index < scanRecord.length) {
            int index2 = index + 1;
            int length = scanRecord[index];
            if (length == 0 || (type = BleConvertUtil.getIntFromByte(scanRecord[index2])) == 0) {
                break;
                break;
            }
            byte[] data = Arrays.copyOfRange(scanRecord, index2 + 1, index2 + length);
            records.put(Integer.valueOf(type), new AdRecord(length, type, data));
            index = index2 + length;
        }
        return Collections.unmodifiableMap(records);
    }

    public static SparseArray<AdRecord> parseScanRecordAsSparseArray(byte[] scanRecord) {
        int type;
        SparseArray<AdRecord> records = new SparseArray<>();
        int index = 0;
        while (index < scanRecord.length) {
            int index2 = index + 1;
            int length = scanRecord[index];
            if (length == 0 || (type = BleConvertUtil.getIntFromByte(scanRecord[index2])) == 0) {
                break;
                break;
            }
            byte[] data = Arrays.copyOfRange(scanRecord, index2 + 1, index2 + length);
            records.put(type, new AdRecord(length, type, data));
            index = index2 + length;
        }
        return records;
    }
}
