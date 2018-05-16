package com.our.god.dao;

import com.our.god.model.OrdersGoods;

import java.util.List;

public interface OrdersGoodsMapper {

    int insert(OrdersGoods record);

    List<OrdersGoods> selectByoId(String oid);

    int insertList(List<OrdersGoods> list);
}