package com.freevisiontech.fvmobile.bean;

import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class FVUpgradeBean {
    private List<RowsBean> rows;
    private int total;

    public int getTotal() {
        return this.total;
    }

    public void setTotal(int total) {
        this.total = total;
    }

    public List<RowsBean> getRows() {
        return this.rows;
    }

    public void setRows(List<RowsBean> rows) {
        this.rows = rows;
    }

    public static class RowsBean {
        private String apppath;
        private String apptype;
        private String appver;
        private String encodetype;
        private String isforce;
        private String releasedate;
        private String releasenotes;
        private String verifycode;

        public String getApppath() {
            return this.apppath;
        }

        public void setApppath(String apppath) {
            this.apppath = apppath;
        }

        public String getApptype() {
            return this.apptype;
        }

        public void setApptype(String apptype) {
            this.apptype = apptype;
        }

        public String getAppver() {
            return this.appver;
        }

        public void setAppver(String appver) {
            this.appver = appver;
        }

        public String getEncodetype() {
            return this.encodetype;
        }

        public void setEncodetype(String encodetype) {
            this.encodetype = encodetype;
        }

        public String getIsforce() {
            return this.isforce;
        }

        public void setIsforce(String isforce) {
            this.isforce = isforce;
        }

        public String getReleasedate() {
            return this.releasedate;
        }

        public void setReleasedate(String releasedate) {
            this.releasedate = releasedate;
        }

        public String getReleasenotes() {
            return this.releasenotes;
        }

        public void setReleasenotes(String releasenotes) {
            this.releasenotes = releasenotes;
        }

        public String getVerifycode() {
            return this.verifycode;
        }

        public void setVerifycode(String verifycode) {
            this.verifycode = verifycode;
        }

        public String toString() {
            return "RowsBean{apppath='" + this.apppath + "', apptype='" + this.apptype + "', appver='" + this.appver + "', encodetype='" + this.encodetype + "', isforce='" + this.isforce + "', releasedate='" + this.releasedate + "', releasenotes='" + this.releasenotes + "', verifycode='" + this.verifycode + "'}";
        }
    }

    public String toString() {
        return "FVUpgradeBean{total=" + this.total + ", rows=" + this.rows + '}';
    }
}
