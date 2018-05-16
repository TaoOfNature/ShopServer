package com.our.god.dao;

import com.our.god.model.Goods;
import com.our.god.model.GoodsType;

import java.util.List;

public interface GoodsMapper {
    int deleteByPrimaryKey(String goodsId);

    int insertSelective(Goods record);

    int updateByPrimaryKey(Goods record);

    List<Goods> selectByTypeId(String tid);

    List<Goods> selectBygId(String goodsId);

    List<Goods> selectList();

}