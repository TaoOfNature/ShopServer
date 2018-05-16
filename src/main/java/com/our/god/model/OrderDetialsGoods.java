package com.our.god.model;

public class OrderDetialsGoods {
    private String gname;
    private String gimage;
    private Float price;
    private int ogamount;

    public String getGname() {
        return gname;
    }

    public void setGname(String gname) {
        this.gname = gname;
    }

    public String getGimage() {
        return gimage;
    }

    public void setGimage(String gimage) {
        this.gimage = gimage;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public int getOgamount() {
        return ogamount;
    }

    public void setOgamount(int ogamount) {
        this.ogamount = ogamount;
    }
}
