package com.freevisiontech.fvmobile.utils;

import android.content.Context;
import com.freevisiontech.fvmobile.model.BluetoothLeDevice;
import com.freevisiontech.fvmobile.utility.SPUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.vise.log.ViseLog;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class BlueToothHistoryUtil {
    public static int findLastDeviceByTypeName(Context mContext, List<BluetoothLeDevice> devices, String ptzTypeName) {
        Gson gson = new Gson();
        String savedDevicesStr = String.valueOf(SPUtils.get(mContext, ptzTypeName + "_saved_devices", ""));
        if (!"".equals(savedDevicesStr)) {
            List<BleDeviceBean> savedDevices = (List) gson.fromJson(savedDevicesStr, new C09131().getType());
            ViseLog.m1222e("FVMainActivity checkAutoConnect: " + savedDevices);
            for (int i = savedDevices.size() - 1; i >= 0; i--) {
                BleDeviceBean curDevice = savedDevices.get(i);
                String lastDeviceName = curDevice.getBleName();
                ViseLog.m1222e("FVMainActivity lastDeviceName: " + lastDeviceName);
                for (BluetoothLeDevice currentBleDevice : devices) {
                    ViseLog.m1222e("FVMainActivity currentBleDevice.getName(): " + currentBleDevice.getName());
                    if (currentBleDevice.getName().equals(lastDeviceName)) {
                        int deviceOnline = devices.indexOf(currentBleDevice);
                        ViseLog.m1222e("FVMainActivity onlineDevice: " + devices.get(deviceOnline).getName());
                        return deviceOnline;
                    }
                }
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.BlueToothHistoryUtil$1 */
    static class C09131 extends TypeToken<ArrayList<BleDeviceBean>> {
        C09131() {
        }
    }

    public static boolean isEmpty(Context mContext, String ptzType) {
        boolean isEmpty = false;
        String savedDevicesStr = String.valueOf(SPUtils.get(mContext, ptzType + "_saved_devices", ""));
        if ("".equals(savedDevicesStr)) {
            isEmpty = true;
        }
        ViseLog.m1222e("isEmpty ptzType: " + ptzType);
        ViseLog.m1222e("isEmpty: " + isEmpty);
        return isEmpty;
    }

    public static void saveConnectedDevice(Context mContext, BleDeviceBean bleDeviceBean, String ptzType) {
        List<BleDeviceBean> devices;
        System.currentTimeMillis();
        Gson gson = new Gson();
        String savedDevicesStr = String.valueOf(SPUtils.get(mContext, ptzType + "_saved_devices", ""));
        if (!isEmpty(mContext, ptzType)) {
            devices = (List) gson.fromJson(savedDevicesStr, new C09142().getType());
        } else {
            devices = new ArrayList<>();
        }
        for (int i = 0; i < devices.size(); i++) {
            if (devices.get(i).getBleName().equals(bleDeviceBean.getBleName())) {
                devices.remove(i);
            }
        }
        devices.add(bleDeviceBean);
        SPUtils.put(mContext, ptzType + "_saved_devices", gson.toJson(devices));
        ViseLog.m1222e("FVMainActivity saved Devices:" + SPUtils.get(mContext, ptzType + "_saved_devices", ""));
    }

    /* JADX INFO: renamed from: com.freevisiontech.fvmobile.utils.BlueToothHistoryUtil$2 */
    static class C09142 extends TypeToken<ArrayList<BleDeviceBean>> {
        C09142() {
        }
    }

    static class SortByTime implements Comparator {
        SortByTime() {
        }

        @Override // java.util.Comparator
        public int compare(Object o1, Object o2) {
            BleDeviceBean bleDeviceBean1 = (BleDeviceBean) o1;
            BleDeviceBean bleDeviceBean2 = (BleDeviceBean) o2;
            return bleDeviceBean1.getTime() > bleDeviceBean2.getTime() ? 1 : -1;
        }
    }
}
