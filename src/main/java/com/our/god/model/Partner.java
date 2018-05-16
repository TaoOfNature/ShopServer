package com.our.god.model;

public class Partner {
    private String partnerId;

    private String pname;

    private String pphone;

    private String sid;

    private String onduty;

    public Partner(String partnerId, String pname, String pphone, String sid, String onduty) {
        this.partnerId = partnerId;
        this.pname = pname;
        this.pphone = pphone;
        this.sid = sid;
        this.onduty = onduty;
    }

    public Partner() {
    }

    public String getPartnerId() {
        return partnerId;
    }

    public void setPartnerId(String partnerId) {
        this.partnerId = partnerId == null ? "" : partnerId.trim();
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname == null ? "" : pname.trim();
    }

    public String getPphone() {
        return pphone;
    }

    public void setPphone(String pphone) {
        this.pphone = pphone == null ? "" : pphone.trim();
    }

    public String getSid() {
        return sid;
    }

    public void setSid(String sid) {
        this.sid = sid == null ? "" : sid.trim();
    }

    public String getOnduty() {
        return onduty;
    }

    public void setOnduty(String onduty) {
        this.onduty = onduty == null ? "" : onduty.trim();
    }
}