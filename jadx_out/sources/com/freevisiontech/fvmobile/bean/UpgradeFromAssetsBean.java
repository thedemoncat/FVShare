package com.freevisiontech.fvmobile.bean;

import java.util.List;

/* JADX INFO: loaded from: classes33.dex */
public class UpgradeFromAssetsBean {
    private List<UpdateinfoBean> updateinfo;

    public List<UpdateinfoBean> getUpdateinfo() {
        return this.updateinfo;
    }

    public void setUpdateinfo(List<UpdateinfoBean> updateinfo) {
        this.updateinfo = updateinfo;
    }

    public static class UpdateinfoBean {
        private String fwname;
        private String fwtype;
        private String isforce;
        private String releasenotes;
        private String verifycode;
        private String version;

        public String getFwtype() {
            return this.fwtype;
        }

        public void setFwtype(String fwtype) {
            this.fwtype = fwtype;
        }

        public String getVersion() {
            return this.version;
        }

        public void setVersion(String version) {
            this.version = version;
        }

        public String getVerifycode() {
            return this.verifycode;
        }

        public void setVerifycode(String verifycode) {
            this.verifycode = verifycode;
        }

        public String getIsforce() {
            return this.isforce;
        }

        public void setIsforce(String isforce) {
            this.isforce = isforce;
        }

        public String getReleasenotes() {
            return this.releasenotes;
        }

        public void setReleasenotes(String releasenotes) {
            this.releasenotes = releasenotes;
        }

        public String getFwname() {
            return this.fwname;
        }

        public void setFwname(String fwname) {
            this.fwname = fwname;
        }

        public String toString() {
            return "UpdateinfoBean{fwtype='" + this.fwtype + "', version='" + this.version + "', verifycode='" + this.verifycode + "', isforce='" + this.isforce + "', releasenotes='" + this.releasenotes + "', fwname='" + this.fwname + "'}";
        }
    }
}
