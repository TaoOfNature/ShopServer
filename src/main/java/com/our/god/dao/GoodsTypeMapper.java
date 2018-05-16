package com.our.god.dao;

import com.our.god.model.GoodsType;
import com.our.god.model.GoodsTypeGoods;

import java.util.List;

public interface GoodsTypeMapper {
    int deleteByPrimaryKey(String typeId);

    int insert(GoodsType record);

    int updateByPrimaryKey(GoodsType record);

    List<GoodsType> select();

    List<GoodsTypeGoods> selectList();
}