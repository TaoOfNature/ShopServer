package com.our.god.service;

import java.util.Map;

public interface DeliveryService {
    Map<String, String> insert(String did, String name, String rid, String phone, String token);

    Map<String, String> updateByPrimaryKey(String did, String name, String rid, String phone, String token);

    Map<String, String> deleteByPrimaryKey(String did, String token);

    Map<String, Object> selectByRoom(String rid, String token);

}
