package com.our.god.model;

public class GoodsType {
    private String typeId;

    private String tname;

    public String getTypeId() {
        return typeId;
    }

    public void setTypeId(String typeId) {
        this.typeId = typeId == null ? "" : typeId.trim();
    }

    public String getTname() {
        return tname;
    }

    public void setTname(String tname) {
        this.tname = tname == null ? "" : tname.trim();
    }
}