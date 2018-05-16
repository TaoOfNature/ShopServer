package com.our.god.service;

import java.util.Map;

public interface OrdersGoodsService {

    Map<String, String> insert(String gid, String oid, int amount, String token);

    Map<String, Object> selectByoId(String oid, String token);
}
