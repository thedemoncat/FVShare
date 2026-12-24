package com.freevisiontech.fvmobile.bean.network;

import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class WirelessModelList {
    private String code;
    private List<DataBean> data;

    public String getCode() {
        return this.code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public List<DataBean> getData() {
        return this.data;
    }

    public void setData(List<DataBean> data) {
        this.data = data;
    }

    public static class DataBean {
        private String brand;
        private String model;

        public DataBean() {
        }

        public DataBean(String brand, String model) {
            this.brand = brand;
            this.model = model;
        }

        public String getModel() {
            return this.model;
        }

        public void setModel(String model) {
            this.model = model;
        }

        public String getBrand() {
            return this.brand;
        }

        public void setBrand(String brand) {
            this.brand = brand;
        }
    }
}
