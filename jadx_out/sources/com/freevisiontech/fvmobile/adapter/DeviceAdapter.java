package com.freevisiontech.fvmobile.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.freevisiontech.fvmobile.ViseBluetooth;
import com.freevisiontech.fvmobile.common.BleConstant;
import com.freevisiontech.fvmobile.model.BluetoothLeDevice;
import com.freevisiontech.fvmobile.utils.BlePtzParasConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class DeviceAdapter extends BaseAdapter {
    private BluetoothLeDevice connDevice;
    private Context context;
    private List<BluetoothLeDevice> deviceList = new ArrayList();

    public BluetoothLeDevice getConnDevice() {
        return this.connDevice;
    }

    public void setConnDevice(BluetoothLeDevice connDevice) {
        this.connDevice = connDevice;
    }

    public DeviceAdapter(Context context) {
        this.context = context;
    }

    public DeviceAdapter setDeviceList(List<BluetoothLeDevice> mDeviceList) {
        if (this.deviceList != null) {
            this.deviceList.clear();
        }
        if (ViseBluetooth.getInstance().isConnected() && BleConstant.SERVICE_UUID_CONFIG != null && BlePtzParasConstant.GET_CURRENT_PTZ_UUID.equals(BleConstant.SERVICE_UUID_CONFIG)) {
            this.deviceList.add(this.connDevice);
        }
        if (this.deviceList != null) {
            this.deviceList.addAll(mDeviceList);
        } else {
            this.deviceList = mDeviceList;
        }
        notifyDataSetChanged();
        return this;
    }

    public List<BluetoothLeDevice> getDeviceList() {
        return this.deviceList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.deviceList != null) {
            return this.deviceList.size();
        }
        return 0;
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        if (this.deviceList != null) {
            return this.deviceList.get(position);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder viewHolder;
        if (convertView == null) {
            viewHolder = new ViewHolder();
            convertView = LayoutInflater.from(this.context).inflate(2130968727, (ViewGroup) null);
            viewHolder.deviceName = (TextView) convertView.findViewById(2131755352);
            viewHolder.deviceMac = (TextView) convertView.findViewById(2131755820);
            viewHolder.deviceRssi = (ImageView) convertView.findViewById(2131755818);
            viewHolder.deviceConnect = (ImageView) convertView.findViewById(2131755819);
            viewHolder.deviceScanRecord = (TextView) convertView.findViewById(2131755821);
            convertView.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) convertView.getTag();
        }
        if (this.deviceList != null && this.deviceList.get(position) != null && this.deviceList.get(position).getDevice() != null) {
            String deviceName = this.deviceList.get(position).getDevice().getName();
            if (deviceName != null && !deviceName.isEmpty()) {
                viewHolder.deviceName.setText(deviceName);
            } else {
                viewHolder.deviceName.setText("");
            }
            viewHolder.deviceMac.setText(this.deviceList.get(position).getDevice().getAddress());
            int rssi = this.deviceList.get(position).getRssi();
            int correctRssi = rssi + 150;
            if (correctRssi < 0) {
                correctRssi = 0;
            }
            if (correctRssi > 100) {
                correctRssi = 100;
            }
            if (correctRssi >= 0 && correctRssi < 25) {
                viewHolder.deviceRssi.setImageResource(2130903374);
            } else if (correctRssi >= 25 && correctRssi < 50) {
                viewHolder.deviceRssi.setImageResource(2130903375);
            } else if (correctRssi >= 50 && correctRssi < 75) {
                viewHolder.deviceRssi.setImageResource(2130903376);
            } else {
                viewHolder.deviceRssi.setImageResource(2130903377);
            }
            if (this.deviceList.get(position).isConnected()) {
                viewHolder.deviceConnect.setVisibility(0);
            } else {
                viewHolder.deviceConnect.setVisibility(8);
            }
        }
        return convertView;
    }

    class ViewHolder {
        ImageView deviceConnect;
        TextView deviceMac;
        TextView deviceName;
        ImageView deviceRssi;
        TextView deviceScanRecord;

        ViewHolder() {
        }
    }
}
