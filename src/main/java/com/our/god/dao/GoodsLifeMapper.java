package com.our.god.dao;

import com.our.god.model.GoodsLife;

import java.util.List;

public interface GoodsLifeMapper {
    int deleteByPrimaryKey(String lifeId);

    int insert(GoodsLife record);

    int updateByPrimaryKey(GoodsLife record);

    List<GoodsLife> selectByShopId(String sid);
}