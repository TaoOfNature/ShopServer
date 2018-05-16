package com.our.god.model;

public class Delivery {
    private String deliveryId;

    private String dname;

    private String dphone;

    private String droom;

    private String dimage;

    public Delivery(String deliveryId, String dname, String dphone, String droom) {
        this.deliveryId = deliveryId;
        this.dname = dname;
        this.dphone = dphone;
        this.droom = droom;
    }

    public String getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(String deliveryId) {
        this.deliveryId = deliveryId == null ? "" : deliveryId.trim();
    }

    public String getDname() {
        return dname;
    }

    public void setDname(String dname) {
        this.dname = dname == null ? "" : dname.trim();
    }

    public String getDphone() {
        return dphone;
    }

    public void setDphone(String dphone) {
        this.dphone = dphone == null ? "" : dphone.trim();
    }

    public String getDroom() {
        return droom;
    }

    public void setDroom(String droom) {
        this.droom = droom == null ? "" : droom.trim();
    }

    public String getDimage() {
        return dimage;
    }

    public void setDimage(String dimage) {
        this.dimage = dimage == null ? "" : dimage.trim();
    }
}