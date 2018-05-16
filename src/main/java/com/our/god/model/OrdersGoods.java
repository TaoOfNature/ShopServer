package com.our.god.model;

public class OrdersGoods {
    private String ogid;

    private String gid;

    private String oid;

    private Integer ogamount;

    public String getOgid() {
        return ogid;
    }

    public void setOgid(String ogid) {
        this.ogid = ogid == null ? "" : ogid.trim();
    }

    public String getGid() {
        return gid;
    }

    public void setGid(String gid) {
        this.gid = gid == null ? "" : gid.trim();
    }

    public String getOid() {
        return oid;
    }

    public void setOid(String oid) {
        this.oid = oid == null ? "" : oid.trim();
    }

    public Integer getOgamount() {
        return ogamount;
    }

    public void setOgamount(Integer ogamount) {
        this.ogamount = ogamount;
    }
}