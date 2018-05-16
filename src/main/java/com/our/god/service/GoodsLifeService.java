package com.our.god.service;


import java.util.List;
import java.util.Map;

public interface GoodsLifeService {


    Map<String, Object> selectByShopId(String sid, String token);

    Map<String, String> deleteByPrimaryKey(String lifeId, String token);

    Map<String, String> insert(String outputTime,
                               String lifeTime,
                               String gid,
                               String sid,
                               String isclosed, String token);

    Map<String, String> updateByPrimaryKey(String lifeId,
                                           String outputTime,
                                           String lifeTime,
                                           String pid,
                                           String isclosed, String token);
}
