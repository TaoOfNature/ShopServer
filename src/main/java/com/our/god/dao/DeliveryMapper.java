package com.our.god.dao;

import com.our.god.model.Delivery;

import java.util.List;

public interface DeliveryMapper {
    int deleteByPrimaryKey(String deliveryId);

    int insert(Delivery record);

    List<Delivery> selectByRoom(String roomId);

    int updateByPrimaryKey(Delivery record);

}