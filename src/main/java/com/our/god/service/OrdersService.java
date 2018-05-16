package com.our.god.service;

import java.util.Map;

public interface OrdersService {
    Map<String, String> insertSelective(String[] gid, Integer[] amount, String money, String addr, String token);

    Map<String, String> updateByPrimaryKey(String orderId, String payType, String payNum, String token);

    Map<String, String> updateByOrderId(String orderId, String token);

    Map<String, Object> selectOrderByState(String state, Integer page, String token);

    Map<String, Object> selectOrderDetilasByOrderId(String oid, String token);

    Map<String, Object> selectWaitPayOrderDetilasByOrderId(String oid, String token);

}
