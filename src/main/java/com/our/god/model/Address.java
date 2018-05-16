package com.our.god.model;

public class Address {
    private String addrId;

    private String room;

    private String detials;

    private String isdefault;

    private String uid;

    private String pname;

    private String pphone;

    public String getAddrId() {
        return addrId;
    }

    public void setAddrId(String addrId) {
        this.addrId = addrId == null ? "" : addrId.trim();
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room == null ? "" : room.trim();
    }

    public String getDetials() {
        return detials;
    }

    public void setDetials(String detials) {
        this.detials = detials == null ? "" : detials.trim();
    }

    public String getIsdefault() {
        return isdefault;
    }

    public void setIsdefault(String isdefault) {
        this.isdefault = isdefault == null ? "" : isdefault.trim();
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid == null ? "" : uid.trim();
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String name) {
        this.pname = name == null ? "" : name;
    }

    public String getPphone() {
        return pphone;
    }

    public void setPphone(String phone) {
        this.pphone = phone == null ? "" : phone;
    }
}