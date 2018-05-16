package com.our.god.service;

import com.our.god.model.GoodsType;

import java.util.List;
import java.util.Map;

public interface GoodsTypeService {
    Map<String, String> deleteByPrimaryKey(String typeId, String token);

    Map<String, String> insert(String name, String token);

    Map<String, String> updateByPrimaryKey(String id, String name, String token);

    Map<String, Object> select(String token);
    Map<String, Object> selectList(String token);
}
