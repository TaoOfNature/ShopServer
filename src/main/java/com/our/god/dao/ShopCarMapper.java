package com.our.god.dao;

import com.our.god.model.ShopCar;

public interface ShopCarMapper {
    int deleteByPrimaryKey(String carId);

    int insert(ShopCar record);

    int insertSelective(ShopCar record);

    ShopCar selectByPrimaryKey(String carId);

    int updateByPrimaryKeySelective(ShopCar record);

    int updateByPrimaryKey(ShopCar record);
}