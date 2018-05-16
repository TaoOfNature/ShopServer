package com.our.god.dao;

import com.our.god.model.Shops;

import java.util.List;

public interface ShopsMapper {
    int delete(String shopId);

    int insert(Shops record);

    int update(Shops record);

    List<Shops> select();
}