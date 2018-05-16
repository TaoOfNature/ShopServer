package com.our.god.model;

import com.our.god.model.Goods;
import com.our.god.model.GoodsType;

import java.util.List;

public class GoodsTypeGoods extends GoodsType {
    private List<Goods> goods;

    public List<Goods> getGoods() {
        return goods;
    }

    public void setGoods(List<Goods> goods) {
        this.goods = goods;
    }
}
